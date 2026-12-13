package com.jingdong.common.utils;

import android.content.Context;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Checkable;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import com.jingdong.sdk.oklog.OKLog;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * 逆向注释：`com/jingdong/common/utils/SimpleJsonAdapter.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（17 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>protected</td><td><code>performFiltering</code></td><td>1</td></tr>
 * <tr><td>2</td><td>protected</td><td><code>publishResults</code></td><td>2</td></tr>
 * <tr><td>3</td><td>private</td><td><code>bindView</code></td><td>2</td></tr>
 * <tr><td>4</td><td>private</td><td><code>createViewFromResource</code></td><td>4</td></tr>
 * <tr><td>5</td><td>public</td><td><code>getCount</code></td><td>0</td></tr>
 * <tr><td>6</td><td>public</td><td><code>getDropDownView</code></td><td>3</td></tr>
 * <tr><td>7</td><td>public</td><td><code>getFilter</code></td><td>0</td></tr>
 * <tr><td>8</td><td>public</td><td><code>getItem</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>getItemId</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>getView</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>getViewBinder</code></td><td>0</td></tr>
 * <tr><td>12</td><td>public</td><td><code>setDropDownViewResource</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>setViewBinder</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>setViewImage</code></td><td>2</td></tr>
 * <tr><td>15</td><td>public</td><td><code>setViewText</code></td><td>2</td></tr>
 * <tr><td>16</td><td>public</td><td><code>getView</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>setViewImage</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class SimpleJsonAdapter extends BaseAdapter implements Filterable {
    private JSONArray mData;
    private int mDropDownResource;
    private SimpleFilter mFilter;
    private String[] mFrom;
    private LayoutInflater mInflater;
    private int mResource;
    private int[] mTo;
    private JSONArray mUnfilteredData;
    private ViewBinder mViewBinder;
    private final WeakHashMap<View, View[]> mHolders = new WeakHashMap<>();
    private ArrayList<View> viewList = new ArrayList<>();

    private class SimpleFilter extends Filter {
        private SimpleFilter() {
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            int length;
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (SimpleJsonAdapter.this.mUnfilteredData == null) {
                SimpleJsonAdapter simpleJsonAdapter = SimpleJsonAdapter.this;
                simpleJsonAdapter.mUnfilteredData = simpleJsonAdapter.mData;
            }
            if (charSequence == null || charSequence.length() == 0) {
                JSONArray jsonArray = SimpleJsonAdapter.this.mUnfilteredData;
                filterResults.values = jsonArray;
                length = jsonArray.length();
            } else {
                String lowerCase = charSequence.toString().toLowerCase();
                JSONArray jsonArray2 = SimpleJsonAdapter.this.mUnfilteredData;
                int length2 = jsonArray2.length();
                JSONArray jsonArray3 = new JSONArray();
                for (int index = 0; index < length2; index++) {
                    try {
                        JSONObject json2 = jsonArray2.getJSONObject(index);
                        if (json2 != null) {
                            int length3 = SimpleJsonAdapter.this.mTo.length;
                            for (int index12 = 0; index12 < length3; index12++) {
                                try {
                                    for (String text : json2.getString(SimpleJsonAdapter.this.mFrom[index12]).split(" ")) {
                                        if (text.toLowerCase().startsWith(lowerCase)) {
                                            jsonArray3.put(json2);
                                            break;
                                        }
                                    }
                                } catch (JSONException error11) {
                                    throw new RuntimeException(error11);
                                }
                            }
                        }
                    } catch (JSONException error12) {
                        throw new RuntimeException(error12);
                    }
                }
                filterResults.values = jsonArray3;
                length = jsonArray3.length();
            }
            filterResults.count = length;
            return filterResults;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            SimpleJsonAdapter.this.mData = (JSONArray) filterResults.values;
            if (filterResults.count > 0) {
                SimpleJsonAdapter.this.notifyDataSetChanged();
            } else {
                SimpleJsonAdapter.this.notifyDataSetInvalidated();
            }
        }
    }

    public interface ViewBinder {
        boolean setViewValue(View view, Object obj, String text);
    }

    public SimpleJsonAdapter(Context context, JSONArray jsonArray, int index, String[] strArr, int[] iArr) {
        this.mData = jsonArray;
        this.mDropDownResource = index;
        this.mResource = index;
        this.mFrom = strArr;
        this.mTo = iArr;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void bindView(int index, View view) {
        try {
            JSONObject json2 = this.mData.getJSONObject(index);
            if (json2 == null) {
                return;
            }
            ViewBinder viewBinder = this.mViewBinder;
            View[] viewArr = this.mHolders.get(view);
            String[] strArr = this.mFrom;
            int length = this.mTo.length;
            for (int index12 = 0; index12 < length; index12++) {
                GLSurfaceView gLSurfaceView = viewArr[index12];
                if (gLSurfaceView != 0) {
                    try {
                        Object obj = json2.get(strArr[index12]);
                        String string = obj == null ? "" : obj.toString();
                        if (viewBinder != null ? viewBinder.setViewValue(gLSurfaceView, obj, string) : false) {
                            continue;
                        } else if (gLSurfaceView instanceof Checkable) {
                            if (!(obj instanceof Boolean)) {
                                throw new IllegalStateException(gLSurfaceView.getClass().getName() + " should be bound to a Boolean, not a " + obj.getClass());
                            }
                            ((Checkable) gLSurfaceView).setChecked(((Boolean) obj).booleanValue());
                        } else if (gLSurfaceView instanceof TextView) {
                            setViewText((TextView) gLSurfaceView, string);
                        } else {
                            if (!(gLSurfaceView instanceof ImageView)) {
                                throw new IllegalStateException(gLSurfaceView.getClass().getName() + " is not a  view that can be bounds by this SimpleAdapter");
                            }
                            ImageView imageView = (ImageView) gLSurfaceView;
                            if (obj instanceof Integer) {
                                setViewImage(imageView, ((Integer) obj).intValue());
                            } else {
                                setViewImage(imageView, string);
                            }
                        }
                    } catch (JSONException error11) {
                        throw new RuntimeException(error11);
                    }
                }
            }
        } catch (JSONException error12) {
            throw new RuntimeException(error12);
        }
    }

    private View createViewFromResource(int index, View view, ViewGroup viewGroup, int index12) {
        if (view == null) {
            View viewInflate = ImageUtil.inflate(index12, viewGroup, false);
            int[] iArr = this.mTo;
            int length = iArr.length;
            View[] viewArr = new View[length];
            for (int index13 = 0; index13 < length; index13++) {
                viewArr[index13] = viewInflate.findViewById(iArr[index13]);
            }
            this.mHolders.put(viewInflate, viewArr);
            this.viewList.add(viewInflate);
            view = viewInflate;
        }
        bindView(index, view);
        return view;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mData.length();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int index, View view, ViewGroup viewGroup) {
        return createViewFromResource(index, view, viewGroup, this.mDropDownResource);
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.mFilter == null) {
            this.mFilter = new SimpleFilter();
        }
        return this.mFilter;
    }

    @Override // android.widget.Adapter
    public Object getItem(int index) {
        try {
            return this.mData.get(index);
        } catch (JSONException error11) {
            throw new RuntimeException(error11);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int index) {
        return index;
    }

    public View getView(int index) {
        if (!OKLog.D) {
            return null;
        }
        OKLog.d("size", "" + this.viewList.size());
        return null;
    }

    public ViewBinder getViewBinder() {
        return this.mViewBinder;
    }

    public void setDropDownViewResource(int index) {
        this.mDropDownResource = index;
    }

    public void setViewBinder(ViewBinder viewBinder) {
        this.mViewBinder = viewBinder;
    }

    public void setViewImage(ImageView imageView, int index) {
        imageView.setImageResource(index);
    }

    public void setViewText(TextView textView, String text) {
        textView.setText(text);
    }

    @Override // android.widget.Adapter
    public View getView(int index, View view, ViewGroup viewGroup) {
        return createViewFromResource(index, view, viewGroup, this.mResource);
    }

    public void setViewImage(ImageView imageView, String text) {
        try {
            imageView.setImageResource(Integer.parseInt(text));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(text));
        }
    }
}
