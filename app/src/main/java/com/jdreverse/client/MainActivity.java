package com.jdreverse.client;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** 还原成果管理客户端：原生 Android 列表界面。 */
public class MainActivity extends Activity {

    private final DataRepository repository = new DataRepository(this);
    private final List<Entry> all = new ArrayList<>();
    private final List<Entry> shown = new ArrayList<>();
    private String filter = "all";
    private String query = "";

    private TextView statsView;
    private BaseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(16);
        root.setPadding(pad, pad, pad, 0);

        TextView title = new TextView(this);
        title.setText("JD 逆向还原管理");
        title.setTextSize(20);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(title);

        statsView = new TextView(this);
        statsView.setText("加载中…");
        statsView.setTextSize(13);
        statsView.setPadding(0, dp(6), 0, dp(6));
        root.addView(statsView);

        EditText search = new EditText(this);
        search.setHint("搜索混淆包 / 语义包");
        search.setSingleLine(true);
        root.addView(search);

        LinearLayout filters = new LinearLayout(this);
        filters.setOrientation(LinearLayout.HORIZONTAL);
        filters.setPadding(0, dp(4), 0, dp(4));
        String[][] filterDefs = {{"all", "全部"}, {"restored", "已还原"}, {"unrestored", "未还原"}};
        for (String[] def : filterDefs) {
            Button b = new Button(this);
            b.setText(def[1]);
            b.setTextSize(12);
            b.setTag(def[0]);
            b.setOnClickListener(v -> {
                filter = String.valueOf(v.getTag());
                refresh();
            });
            filters.addView(b, new LinearLayout.LayoutParams(0,
                    ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        }
        root.addView(filters);

        ListView list = new ListView(this);
        adapter = new BaseAdapter() {
            @Override
            public int getCount() {
                return shown.size();
            }

            @Override
            public Entry getItem(int position) {
                return shown.get(position);
            }

            @Override
            public long getItemId(int position) {
                return position;
            }

            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView view = convertView instanceof TextView
                        ? (TextView) convertView : new TextView(MainActivity.this);
                Entry e = getItem(position);
                String semantic = e.semantic.isEmpty() ? "（未还原）" : e.semantic;
                String status = e.restored ? ("已还原 java " + e.restoredJava) : "未还原";
                view.setText(String.format(Locale.CHINA, "%s → %s\n类 %d · %s",
                        e.obf, semantic, e.classCount, status));
                view.setTextSize(14);
                view.setPadding(dp(4), dp(10), dp(4), dp(10));
                return view;
            }
        };
        list.setAdapter(adapter);
        list.setOnItemClickListener((AdapterView<?> parent, View view, int position, long id) -> {
            Entry e = shown.get(position);
            String text = e.obf + "\n" + (e.semantic.isEmpty() ? "未还原" : e.semantic)
                    + "\n类数：" + e.classCount + "，已还原 java：" + e.restoredJava
                    + (e.desc.isEmpty() ? "" : "\n" + e.desc);
            statsView.setText(text);
        });
        root.addView(list, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        setContentView(root);
        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                query = s.toString().trim().toLowerCase(Locale.CHINA);
                refresh();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        new Thread(() -> {
            try {
                repository.load();
                runOnUiThread(() -> {
                    all.addAll(repository.entries());
                    refresh();
                });
            } catch (Exception e) {
                runOnUiThread(() -> statsView.setText("数据加载失败：" + e.getMessage()));
            }
        }).start();
    }

    private void refresh() {
        shown.clear();
        for (Entry e : all) {
            if ("restored".equals(filter) && !e.restored) {
                continue;
            }
            if ("unrestored".equals(filter) && e.restored) {
                continue;
            }
            if (!query.isEmpty()
                    && !e.obf.toLowerCase(Locale.CHINA).contains(query)
                    && !e.semantic.toLowerCase(Locale.CHINA).contains(query)) {
                continue;
            }
            shown.add(e);
        }
        adapter.notifyDataSetChanged();
        DataRepository.Stats s = repository.stats();
        if (s != null) {
            statsView.setText(String.format(Locale.CHINA,
                    "混淆包 %,d · 类 %,d · 已还原包 %d (%.2f%%) · readable Java %,d · INDEX %d",
                    s.obfPackages, s.obfClasses, s.restoredPackages, s.restoredRatio,
                    s.readableJava, s.indexRows));
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
