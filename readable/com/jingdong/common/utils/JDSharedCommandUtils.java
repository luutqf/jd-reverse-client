package com.jingdong.common.utils;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.qrcode.QRCodeReader;
import com.jd.framework.json.JDJSON;
import com.jd.framework.json.JDJSONObject;
import com.jd.jdsdk.security.AesCbcCrypto;
import com.jd.taronative.utils.TNConstants;
import com.jingdong.common.entity.ShareInfo;
import com.jingdong.common.network.HttpGroupUtils;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.jdsdk.network.toolbox.HttpError;
import com.jingdong.jdsdk.network.toolbox.HttpGroup;
import com.jingdong.jdsdk.network.toolbox.HttpResponse;
import com.jingdong.jdsdk.network.toolbox.HttpSetting;
import com.jingdong.jdshare.sdk.Interface.ClipBoardPermissionImpl;
import com.jingdong.jdshare.sdk.ShareConfig;
import com.jingdong.jdshare.sdk.utils.Md5Encrypt;
import com.jingdong.jdshare.sdk.utils.ShareConstants;
import com.jingdong.jdshare.sdk.utils.XhsCommondUtils;
import com.jingdong.sdk.jdshare.utils.ToolUtil;
import com.jingdong.sdk.jdtoast.ToastUtils;
import com.jingdong.sdk.oklog.OKLog;
import java.lang.ref.SoftReference;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import rx.functions.Action3;

/**
 * 逆向注释：`com/jingdong/common/utils/JDSharedCommandUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`height`、`imgPath`、`timeStamp`、`width`、`buttonColor`、`headImg`、`img`、`jumpUrl`、`requestText`、`response`、`source`、`srv`。
 *
 * <h3>成员方法（51 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>buildPattern</code></td><td>0</td></tr>
 * <tr><td>2</td><td>private</td><td><code>checkValue</code></td><td>1</td></tr>
 * <tr><td>3</td><td>private</td><td><code>checkXhsValue</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>call</code></td><td>3</td></tr>
 * <tr><td>5</td><td>public</td><td><code>clearClipboard</code></td><td>0</td></tr>
 * <tr><td>6</td><td>private</td><td><code>convertSpecialChar</code></td><td>1</td></tr>
 * <tr><td>7</td><td>private</td><td><code>copyValueToClipboard</code></td><td>1</td></tr>
 * <tr><td>8</td><td>private</td><td><code>createRegexRules</code></td><td>1</td></tr>
 * <tr><td>9</td><td>private</td><td><code>decodeQR</code></td><td>1</td></tr>
 * <tr><td>10</td><td>private</td><td><code>encodeCn</code></td><td>2</td></tr>
 * <tr><td>11</td><td>private</td><td><code>filterByRule</code></td><td>2</td></tr>
 * <tr><td>12</td><td>private</td><td><code>findLastImg</code></td><td>1</td></tr>
 * <tr><td>13</td><td>private</td><td><code>getClipboardValue</code></td><td>0</td></tr>
 * <tr><td>14</td><td>public</td><td><code>getInstance</code></td><td>0</td></tr>
 * <tr><td>15</td><td>private</td><td><code>getLocalClipDate</code></td><td>1</td></tr>
 * <tr><td>16</td><td>private</td><td><code>getMobileConfigValue</code></td><td>0</td></tr>
 * <tr><td>17</td><td>private</td><td><code>getNewText</code></td><td>1</td></tr>
 * <tr><td>18</td><td>public</td><td><code>isInvalidCodeSwitchAvailable</code></td><td>0</td></tr>
 * <tr><td>19</td><td>private</td><td><code>isLastInvalidCode</code></td><td>1</td></tr>
 * <tr><td>20</td><td>private</td><td><code>isLastInvalidCodeForJKLDegrade</code></td><td>2</td></tr>
 * <tr><td>21</td><td>public</td><td><code>processError</code></td><td>0</td></tr>
 * <tr><td>22</td><td>public</td><td><code>processInvalidData</code></td><td>1</td></tr>
 * <tr><td>23</td><td>private</td><td><code>processJDCommand</code></td><td>1</td></tr>
 * <tr><td>24</td><td>public</td><td><code>run</code></td><td>0</td></tr>
 * <tr><td>25</td><td>public</td><td><code>processJDShare</code></td><td>0</td></tr>
 * <tr><td>26</td><td>public</td><td><code>processNullUrl</code></td><td>0</td></tr>
 * <tr><td>27</td><td>public</td><td><code>processOverdue</code></td><td>2</td></tr>
 * <tr><td>28</td><td>public</td><td><code>processSpecialPage</code></td><td>1</td></tr>
 * <tr><td>29</td><td>public</td><td><code>processValidDialog</code></td><td>0</td></tr>
 * <tr><td>30</td><td>public</td><td><code>requestServerForCommand</code></td><td>3</td></tr>
 * <tr><td>31</td><td>public</td><td><code>onEnd</code></td><td>1</td></tr>
 * <tr><td>32</td><td>public</td><td><code>onError</code></td><td>1</td></tr>
 * <tr><td>33</td><td>public</td><td><code>onReady</code></td><td>1</td></tr>
 * <tr><td>34</td><td>private</td><td><code>safeShowDialog</code></td><td>0</td></tr>
 * <tr><td>35</td><td>public</td><td><code>saveSpToLocal</code></td><td>2</td></tr>
 * <tr><td>36</td><td>private</td><td><code>scale</code></td><td>2</td></tr>
 * <tr><td>37</td><td>private</td><td><code>setJdShareCommandWaitContext</code></td><td>1</td></tr>
 * <tr><td>38</td><td>public</td><td><code>toSortedCharArray</code></td><td>1</td></tr>
 * <tr><td>39</td><td>public</td><td><code>isXhsCommand</code></td><td>0</td></tr>
 * <tr><td>40</td><td>public</td><td><code>notifyJDShareOpen</code></td><td>0</td></tr>
 * <tr><td>…</td><td>—</td><td>其余 11 个方法</td><td>—</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class JDSharedCommandUtils {
    private static final int COMMAND_TYPE_CN = 3;
    private static final int COMMAND_TYPE_EN = 0;
    private static final int COMMAND_TYPE_XHS = 11;
    private static final String JD_SHARED_FROM_LOCAL = "jd_shared_from_local";
    private static final String JD_SHARED_MYSHARE_DATA = "jd_shared_myshare_data";
    private static final String JD_SHARED_MYSHARE_LAST_SCAN_PIC = "jd_shared_myshare_last_scan_pic";
    private static final String JD_SHARED_PICTORIAL_LAST_GEN_PIC = "jd_shared_pictorial_last_gen_pic";
    private static final String JD_SHARE_JCOMM_SPOT_CH = "$,%,￥,@,！,(-),%-@,#-@,#-%,￥-%,%-!";
    private static JDSharedCommandUtils mInstance;
    private String cnRegex;
    private int commandType;
    private String engRegex;
    private String eventParamJson;
    private boolean isJKLDegrade;
    private boolean isWhiteActivity;
    private com.jingdong.jdshare.sdk.cell.c.a mBuilder;
    private String mCmdMaxLengthCn;
    private com.jingdong.jdshare.sdk.cell.c mDialog;
    private boolean mJComRecogniseSwitch;
    private JDCommandInfo mJDCommandInfo;
    private String mLastRequestCommand;
    private String mLastRequestInValidCommand;
    private char[] mOuterCharCnAft;
    private char[] mOuterCharCnPre;
    private String preCnRegex;
    private String preEngRegex;
    private String preSwitchRule;
    private ShareInfo shareInfo;
    private static final Pattern PATTERN_PURE_DIGIT = Pattern.compile("^[0-9]*$");
    private static long sCurrentClipDataTimeStamp = 0;
    private static long sLastInvalidClipDataTimeStamp = 0;
    private String key = "@L^f*R%z#t!E(";
    private String sKey = "5yKhoqodQjuHGlKZ";
    private String ivParameter = "7WwXmH2TKSCIEJQ3";
    private AtomicBoolean isJdShareWaitOutside = new AtomicBoolean(false);
    private AtomicBoolean isJdShareWaitContext = new AtomicBoolean(true);
    private SoftReference<Activity> mContextSoftReference = new SoftReference<>(null);
    private AtomicBoolean mIsRequest = new AtomicBoolean(false);
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private String regexRules = "$()*+.[?\\^{}|";
    private AtomicBoolean isDecoding = new AtomicBoolean(false);

    public static class ImgInfo {
        public int height;
        public String imgPath;
        public String timeStamp;
        public int width;
    }

    public static class JDCommandInfo {
        public String buttonColor;
        public String eventParamJson;
        public String headImg;
        public String img;
        public String jumpUrl;
        public String requestText;
        public String response;
        public String source;
        public String srv;
        public String title;
        public String userName;
    }

    class RegexInfo {
        int engLength;
        int startLength;
        String regexStart = "";
        String regexEnd = "";

        RegexInfo() {
        }
    }

    private JDSharedCommandUtils() {
    }

    private String buildPattern() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append('[');
        sb2.append(this.mOuterCharCnPre);
        sb2.append(']');
        sb2.append("[\\u4e00-\\u9fa5]{8,");
        sb2.append(this.mCmdMaxLengthCn);
        sb2.append('}');
        sb2.append('[');
        sb2.append(this.mOuterCharCnAft);
        sb2.append(']');
        return sb2.toString();
    }

    private boolean checkValue(String text2) {
        try {
            getMobileConfigValue();
            if (this.isJKLDegrade) {
                String strA = ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, "jcommSpotCh", "jcomm_spot_ch");
                if (strA != null && strA.length() < 1) {
                    return filterByRule("", text2);
                }
                String[] strArrSplit = strA.split(",");
                if (strArrSplit.length < 1) {
                    return filterByRule("", text2);
                }
                if (isLastInvalidCodeForJKLDegrade(text2, strA)) {
                    return false;
                }
                this.preSwitchRule = strA;
                for (int index = 0; index < strArrSplit.length; index++) {
                    if (!TextUtils.isEmpty(strArrSplit[index]) && filterByRule(strArrSplit[index], text2)) {
                        return true;
                    }
                }
            } else {
                if (isLastInvalidCode(text2)) {
                    return false;
                }
                String text22 = this.cnRegex;
                this.preCnRegex = text22;
                this.preEngRegex = this.engRegex;
                if (Pattern.compile(text22).matcher(text2).find()) {
                    this.commandType = 3;
                    return true;
                }
                Matcher matcher = Pattern.compile(this.engRegex).matcher(text2);
                boolean flag = false;
                while (matcher.find()) {
                    String strGroup = matcher.group();
                    if (!MobileConfigSwitchUtils.getSwitchBooleanValue("isNumberJKLValid", true) && !TextUtils.isEmpty(strGroup) && strGroup.length() > 2) {
                        if (PATTERN_PURE_DIGIT.matcher(strGroup.substring(1, strGroup.length() - 1)).find()) {
                            return false;
                        }
                    }
                    flag = true;
                }
                if (flag) {
                    this.commandType = 0;
                    return true;
                }
            }
        } catch (Exception error11) {
            error11.printStackTrace();
            OKLog.d("JDSharedCommandUtils", "本地解析口令失败" + error11.getMessage());
            ShareConfig.getMtaImpl().reportKeyShareException("customTryCatch", "", error11.getLocalizedMessage(), "");
        }
        OKLog.d("JDSharedCommandUtils", "本地过滤失败，本次不请求网络");
        processInvalidData(text2);
        return false;
    }

    private boolean checkXhsValue(String text2) {
        if (!XhsCommondUtils.enable()) {
            return false;
        }
        try {
            return XhsCommondUtils.loadXhsOriginalLink(text2, new Action3<Boolean, String, String>() { // from class: com.jingdong.common.utils.JDSharedCommandUtils.4
                @Override // rx.functions.Action3
                public void call(Boolean bool, String text22, String text3) {
                    if (TextUtils.isEmpty(text22)) {
                        return;
                    }
                    JDSharedCommandUtils.this.commandType = 11;
                    ShareConfig.getShareConfigImpl().sendEventBus(ShareUtil.KEY_SHARE_EVENT, "1");
                    ToolUtil.setSource_scene("");
                    JDSharedCommandUtils.this.requestServerForCommand(text22, true, "");
                }
            });
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void clearClipboard() {
        copyValueToClipboard("");
    }

    private String convertSpecialChar(char c11) {
        StringBuilder sb2 = new StringBuilder();
        if (this.regexRules.contains(String.valueOf(c11))) {
            sb2.append("\\");
        }
        sb2.append(String.valueOf(c11));
        return sb2.toString();
    }

    private static void copyValueToClipboard(String text2) {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) ShareConfig.getContext().getSystemService("clipboard");
            if (clipboardManager == null) {
                return;
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText("OcrText", text2));
        } catch (Exception error11) {
            error11.printStackTrace();
            OKLog.d("JDSharedCommandUtils", "获取剪贴板失败");
        }
    }

    private RegexInfo createRegexRules(String text2) {
        RegexInfo regexInfo = new RegexInfo();
        try {
            char[] charArray = text2.toCharArray();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            int index = 0;
            if (text2.contains("-")) {
                String[] strArrSplit = text2.split("-");
                if (strArrSplit.length < 2) {
                    return regexInfo;
                }
                char[] charArray2 = strArrSplit[0].toCharArray();
                char[] charArray3 = strArrSplit[1].toCharArray();
                regexInfo.startLength = charArray2.length;
                for (int index12 = 0; index12 < regexInfo.startLength; index12++) {
                    sb2.append(convertSpecialChar(charArray2[index12]));
                }
                regexInfo.engLength = charArray3.length;
                while (index < regexInfo.engLength) {
                    sb3.append(convertSpecialChar(charArray3[index]));
                    index++;
                }
            } else {
                regexInfo.startLength = charArray.length;
                regexInfo.engLength = charArray.length;
                while (index < charArray.length) {
                    sb2.append(convertSpecialChar(charArray[index]));
                    sb3.append(convertSpecialChar(charArray[index]));
                    index++;
                }
            }
            regexInfo.regexStart = sb2.toString();
            regexInfo.regexEnd = sb3.toString();
        } catch (Exception unused) {
        }
        return regexInfo;
    }

    private Result decodeQR(String text2) {
        Result resultDecode = null;
        if (TextUtils.isEmpty(text2)) {
            return null;
        }
        Hashtable hashtable = new Hashtable();
        hashtable.put(DecodeHintType.CHARACTER_SET, "utf-8");
        hashtable.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        hashtable.put(DecodeHintType.POSSIBLE_FORMATS, BarcodeFormat.QR_CODE);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(text2, options);
        int index = options.outWidth / 1080;
        options.inSampleSize = index;
        if (index <= 0) {
            options.inSampleSize = 1;
        }
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(text2, options);
        if (bitmapDecodeFile == null) {
            return null;
        }
        if (bitmapDecodeFile.getWidth() < 1080) {
            bitmapDecodeFile = scale(bitmapDecodeFile, 1080);
        }
        int[] iArr = new int[bitmapDecodeFile.getWidth() * bitmapDecodeFile.getHeight()];
        bitmapDecodeFile.getPixels(iArr, 0, bitmapDecodeFile.getWidth(), 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight());
        try {
            resultDecode = new QRCodeReader().decode(new BinaryBitmap(new HybridBinarizer(new RGBLuminanceSource(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), iArr))), hashtable);
        } catch (Exception error11) {
            error11.printStackTrace();
        }
        if (!bitmapDecodeFile.isRecycled()) {
            bitmapDecodeFile.recycle();
        }
        return resultDecode;
    }

    private String encodeCn(char c11, boolean flag) {
        char[] cArr = flag ? this.mOuterCharCnPre : this.mOuterCharCnAft;
        int iBinarySearch = Arrays.binarySearch(Md5Encrypt.DIGITS, c11);
        if (iBinarySearch != -1) {
            return String.valueOf(cArr[iBinarySearch]);
        }
        throw new RuntimeException("Failed to generate cn codes");
    }

    private boolean filterByRule(String text2, String text22) {
        String strEncodeCn;
        String strEncodeCn2;
        int index = 5;
        int index12 = 1;
        if (this.mJComRecogniseSwitch) {
            Matcher matcher = Pattern.compile(buildPattern()).matcher(text22);
            while (matcher.find()) {
                String strGroup = matcher.group();
                String strValueOf = String.valueOf(strGroup.charAt(0));
                String strValueOf2 = String.valueOf(strGroup.charAt(strGroup.length() - 1));
                StringBuilder sb2 = new StringBuilder(strGroup);
                sb2.replace(0, 1, "");
                sb2.replace(strGroup.length() - 2, strGroup.length() - 1, "");
                String strMd5 = Md5Encrypt.md5(((Object) sb2) + this.key);
                try {
                    strEncodeCn = encodeCn(strMd5.charAt(1), true);
                    try {
                        strEncodeCn2 = encodeCn(strMd5.charAt(5), false);
                    } catch (Exception error11) {
                        error = error11;
                        error.printStackTrace();
                        strEncodeCn2 = "";
                    }
                } catch (Exception error12) {
                    error = error12;
                    strEncodeCn = "";
                }
                if (strValueOf.equalsIgnoreCase(strEncodeCn) && strValueOf2.equalsIgnoreCase(strEncodeCn2)) {
                    this.commandType = 3;
                    return true;
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        RegexInfo regexInfoCreateRegexRules = createRegexRules(text2);
        String text3 = regexInfoCreateRegexRules.regexStart;
        String text4 = regexInfoCreateRegexRules.regexEnd;
        OKLog.d("JDSharedCommandUtils", "口令 : 规则 " + text3 + "---" + text4);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(text3);
        sb3.append("[a-zA-Z0-9]{6,20}");
        sb3.append(text4);
        Matcher matcher2 = Pattern.compile(sb3.toString()).matcher(text22);
        while (matcher2.find()) {
            String strGroup2 = matcher2.group();
            String strSubstring = strGroup2.substring(regexInfoCreateRegexRules.startLength, strGroup2.length() - regexInfoCreateRegexRules.engLength);
            OKLog.d("JDSharedCommandUtils", "识别到的京东口令：" + strSubstring);
            String strValueOf3 = String.valueOf(strSubstring.charAt(index12));
            String strValueOf4 = String.valueOf(strSubstring.charAt(index));
            StringBuilder sb4 = new StringBuilder(strSubstring);
            Matcher matcher3 = matcher2;
            sb4.replace(index12, 2, "");
            sb4.replace(4, 5, "");
            String strMd6 = Md5Encrypt.md5(((Object) sb4) + this.key);
            String strValueOf5 = String.valueOf(strMd6.charAt(1));
            String strValueOf6 = String.valueOf(strMd6.charAt(5));
            if (strValueOf3.toUpperCase().equals(strValueOf5.toUpperCase()) && strValueOf4.toUpperCase().equals(strValueOf6.toUpperCase())) {
                OKLog.d("JDSharedCommandUtils", "口令：" + strSubstring + "    判断成功，为京口令----京口令规则" + text3 + "---" + text4);
                StringBuilder sb5 = new StringBuilder();
                sb5.append("解析单个耗时==");
                sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
                OKLog.d("JDSharedCommandUtils", sb5.toString());
                this.commandType = 0;
                return true;
            }
            OKLog.d("JDSharedCommandUtils", "口令：" + strSubstring + "    判断失败，不为京口令");
            matcher2 = matcher3;
            index = 5;
            index12 = 1;
        }
        OKLog.d("JDSharedCommandUtils", "解析单个耗时==" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return false;
    }

    private ImgInfo findLastImg(Context context) {
        ContentResolver contentResolver;
        int index;
        ImgInfo imgInfo = new ImgInfo();
        if (context != null && (contentResolver = context.getContentResolver()) != null) {
            int index12 = 0;
            Cursor cursorQuery = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_data", "datetaken", "width", "height"}, null, null, "date_added desc limit 1");
            if (cursorQuery == null) {
                OKLog.d("JDSharedCommandUtils", "cursor = null");
                return imgInfo;
            }
            if (cursorQuery.moveToFirst()) {
                int columnIndex = cursorQuery.getColumnIndex("_data");
                int columnIndex2 = cursorQuery.getColumnIndex("datetaken");
                int columnIndex3 = cursorQuery.getColumnIndex("width");
                int columnIndex4 = cursorQuery.getColumnIndex("height");
                String string = cursorQuery.getString(columnIndex);
                long value = cursorQuery.getLong(columnIndex2);
                if (columnIndex3 < 0 || columnIndex4 < 0) {
                    index = 0;
                } else {
                    index12 = cursorQuery.getInt(columnIndex3);
                    index = cursorQuery.getInt(columnIndex4);
                }
                OKLog.d("JDSharedCommandUtils", "data: " + string + " ,dateTaken: " + value + " ,width: " + index12 + " ,height: " + index);
                imgInfo.imgPath = string;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("");
                sb2.append(value);
                imgInfo.timeStamp = sb2.toString();
                imgInfo.width = index12;
                imgInfo.height = index;
            }
            cursorQuery.close();
        }
        return imgInfo;
    }

    private String getClipboardValue() {
        ClipData primaryClip;
        ClipDescription description;
        try {
            sCurrentClipDataTimeStamp = 0L;
            ClipboardManager clipboardManager = (ClipboardManager) ShareConfig.getContext().getSystemService("clipboard");
            if (clipboardManager == null || (primaryClip = clipboardManager.getPrimaryClip()) == null) {
                return "";
            }
            if (Build.VERSION.SDK_INT >= 26 && (description = primaryClip.getDescription()) != null) {
                sCurrentClipDataTimeStamp = description.getTimestamp();
            }
            ClipData.Item itemAt = primaryClip.getItemAt(0);
            return (itemAt == null || itemAt.getText() == null) ? "" : itemAt.getText().toString();
        } catch (Exception error11) {
            error11.printStackTrace();
            OKLog.d("JDSharedCommandUtils", "获取剪贴板失败");
            return "";
        }
    }

    public static JDSharedCommandUtils getInstance() {
        if (mInstance == null) {
            synchronized (JDSharedCommandUtils.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new JDSharedCommandUtils();
                    }
                } catch (Throwable error2) {
                    throw error2;
                }
            }
        }
        return mInstance;
    }

    private String getLocalClipDate(String text2) {
        return JdSdk.getInstance().getApplication().getSharedPreferences(JD_SHARED_FROM_LOCAL, 0).getString(text2, "");
    }

    private void getMobileConfigValue() {
        boolean zEquals = TextUtils.equals("1", ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_SWITCH_J_COM_RECOGNISE_KEY, "switchType"));
        this.mJComRecogniseSwitch = zEquals;
        if (zEquals) {
            this.mCmdMaxLengthCn = ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_J_COM_RECOGNISE_KEY, ShareConstants.MOBILE_CMD_MAX_LENGTH_CN);
            this.mOuterCharCnPre = toSortedCharArray(ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_J_COM_RECOGNISE_KEY, ShareConstants.MOBILE_OUTER_CHAR_CN_PRE));
            this.mOuterCharCnAft = toSortedCharArray(ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_J_COM_RECOGNISE_KEY, ShareConstants.MOBILE_OUTER_CHAR_CN_AFT));
        }
        boolean zEquals2 = TextUtils.equals("1", ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_IS_JKL_DEGRADE, "isDegraded"));
        this.isJKLDegrade = zEquals2;
        if (zEquals2) {
            return;
        }
        this.engRegex = ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_JKL_REGEX, ShareConstants.MOBILE_ENG_REGEX);
        this.cnRegex = ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_JKL_REGEX, ShareConstants.MOBILE_CN_REGEX);
        if (TextUtils.isEmpty(this.engRegex) || TextUtils.equals(this.engRegex, TNConstants.NULL_VALUE)) {
            this.engRegex = "[$#%@(￥！][0-9A-Za-z]{6,20}[$%@!)￥！\"]";
        }
        if (TextUtils.isEmpty(this.cnRegex) || TextUtils.equals(this.cnRegex, TNConstants.NULL_VALUE)) {
            this.cnRegex = "(?:(?:[2-9]{2}[斤包袋箱]){1}[\\u4e00-\\u9fa5]{2}[☂-➾⠁-⣿]{1}){3}|(?:[\\u4e00-\\u9fa5]{4}[☂-➾⠁-⣿]{1}){3}|(?:[\\u4e00-\\u9fa5]{4}[☂-➾⠁-⣿]{1}){3}|[\\u4e00-\\u9fa5]{16}[☂-➾⠁-⣿]{1}|[☂-➾⠁-⣿]{1}[\\u4e00-\\u9fa5]{14}[☂-➾⠁-⣿]{1}|(?:[☂-➾⠁-⣿]{1}[\\u4e00-\\u9fa5]{6}){2}[☂-➾⠁-⣿]{1}|(?:[0-9A-Za-zα-ωА-Яа-яÀ-ž]{3}[\\u4e00-\\u9fa5]{2}){2}[☂-➾⠁-⣿]{1}|(?:[☂-➾⠁-⣿]{1}[0-9A-Za-zα-ωА-Яа-яÀ-ž]{2}[\\u4e00-\\u9fa5]{2}){2}[☂-➾⠁-⣿]{1}";
        }
    }

    private String getNewText(String text2) {
        StringBuilder sb2 = new StringBuilder();
        Matcher matcher = Pattern.compile(this.cnRegex).matcher(text2);
        while (matcher.find()) {
            sb2.append(matcher.group());
            sb2.append(" ");
        }
        Matcher matcher2 = Pattern.compile(this.engRegex).matcher(text2);
        while (matcher2.find()) {
            sb2.append(matcher2.group());
            sb2.append(" ");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInvalidCodeSwitchAvailable() {
        return !MobileConfigSwitchUtils.getJCommandInvalidCodeSwitch() && Build.VERSION.SDK_INT >= 26;
    }

    private boolean isLastInvalidCode(String text2) {
        if (!isInvalidCodeSwitchAvailable()) {
            if (!text2.equals(this.mLastRequestInValidCommand) || !TextUtils.equals(this.cnRegex, this.preCnRegex) || !TextUtils.equals(this.engRegex, this.preEngRegex)) {
                return false;
            }
            OKLog.d("JDSharedCommandUtils", "当前口令为上次失效口令，不请求");
            return true;
        }
        if (!text2.equals(this.mLastRequestInValidCommand)) {
            return false;
        }
        long value = sCurrentClipDataTimeStamp;
        if (value <= 0 || sLastInvalidClipDataTimeStamp != value || !TextUtils.equals(this.cnRegex, this.preCnRegex) || !TextUtils.equals(this.engRegex, this.preEngRegex)) {
            return false;
        }
        OKLog.d("JDSharedCommandUtils", "当前口令为上次失效口令，不请求");
        return true;
    }

    private boolean isLastInvalidCodeForJKLDegrade(String text2, String text22) {
        if (!isInvalidCodeSwitchAvailable()) {
            if (!text2.equals(this.mLastRequestInValidCommand) || !TextUtils.equals(text22, this.preSwitchRule)) {
                return false;
            }
            OKLog.d("JDSharedCommandUtils", "当前口令为上次失效口令，不请求");
            return true;
        }
        if (!text2.equals(this.mLastRequestInValidCommand)) {
            return false;
        }
        long value = sCurrentClipDataTimeStamp;
        if (value <= 0 || sLastInvalidClipDataTimeStamp != value || !TextUtils.equals(text22, this.preSwitchRule)) {
            return false;
        }
        OKLog.d("JDSharedCommandUtils", "当前口令为上次失效口令，不请求");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processError() {
        Activity activity = this.mContextSoftReference.get();
        if (activity != null && processSpecialPage(activity)) {
            OKLog.d("JDSharedCommandUtils", "网络错误 code===-2");
            ToastUtils.showToastInCenter((Context) activity, (byte) 1, activity.getString(oe0.f.field64297), 1);
            if (isXhsCommand()) {
                return;
            }
            clearClipboard();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processInvalidData(String text2) {
        this.mLastRequestInValidCommand = text2;
    }

    private boolean processJDCommand(String text2) {
        if (TextUtils.isEmpty(text2)) {
            text2 = getClipboardValue();
        }
        if (!TextUtils.isEmpty(text2) && text2.length() <= 500 && text2.length() >= 5) {
            if (this.mIsRequest.get() && this.mLastRequestCommand.equals(text2)) {
                return true;
            }
            if (text2.equals(getLocalClipDate(JD_SHARED_MYSHARE_DATA))) {
                this.mHandler.postDelayed(new Runnable() { // from class: com.jingdong.common.utils.JDSharedCommandUtils.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (JDSharedCommandUtils.this.isWhiteActivity) {
                            OKLog.d("JDSharedCommandUtils", "当前口令为自己分享生成的，不响应");
                            JDSharedCommandUtils.this.saveSpToLocal("", JDSharedCommandUtils.JD_SHARED_MYSHARE_DATA);
                            JDSharedCommandUtils.clearClipboard();
                        }
                    }
                }, 1000L);
                return false;
            }
            if (checkValue(text2)) {
                ShareConfig.getShareConfigImpl().sendEventBus(ShareUtil.KEY_SHARE_EVENT, "1");
                ToolUtil.setSource_scene("");
                requestServerForCommand(text2, true, "");
                return true;
            }
            if (checkXhsValue(text2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean processJDShare() {
        return processJDCommand("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processNullUrl() {
        Activity activity = this.mContextSoftReference.get();
        if (activity != null && processSpecialPage(activity)) {
            OKLog.d("JDSharedCommandUtils", "url为空,弹toast");
            ShareConfig.getMtaImpl().reportKeyShareException("jumpUrlNull", "codeException", "jumpUrl下发为空", "");
            ToastUtils.showToastInCenter((Context) activity, (byte) 1, activity.getString(oe0.f.L0), 1);
            if (isXhsCommand()) {
                return;
            }
            clearClipboard();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processOverdue(String text2, String text22) {
        Activity activity = this.mContextSoftReference.get();
        if (activity != null && processSpecialPage(activity)) {
            OKLog.d("JDSharedCommandUtils", "口令过期");
            if (TextUtils.isEmpty(text22)) {
                text22 = activity.getString(oe0.f.field64279);
            }
            ToastUtils.showToastInCenter((Context) activity, (byte) 1, text22, 1);
            ShareInfo shareInfo = this.shareInfo;
            ToolUtil.setMtaExp("ShareJingwords_Expired_Expo", text2, "", shareInfo != null ? shareInfo.getShareSource() : "");
            if (isXhsCommand()) {
                return;
            }
            clearClipboard();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean processSpecialPage(Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            String name = activity.getClass().getName();
            String strJdShareCommandBanPage = ShareConfig.getShareConfigImpl().jdShareCommandBanPage();
            TextUtils.isEmpty("");
            if (!TextUtils.isEmpty(strJdShareCommandBanPage)) {
                return !strJdShareCommandBanPage.contains(name);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processValidDialog() {
        try {
            safeShowDialog();
        } catch (Exception error11) {
            error11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestServerForCommand(final String text2, final boolean flag, final String text22) {
        String newText;
        this.mLastRequestCommand = text2;
        long jCurrentTimeMillis = 0;
        sLastInvalidClipDataTimeStamp = 0L;
        String strA = ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_SUBSTR_CONFIG_KEY, ShareConstants.MOBILE_SUBSTR_CONFIG_TYPE_1);
        if (TextUtils.equals("1", strA)) {
            newText = getNewText(text2);
            if (TextUtils.isEmpty(newText)) {
                newText = "";
            }
            OKLog.d(ShareConstants.MOBILE_SUBSTR_CONFIG_KEY, strA);
        } else {
            newText = "";
        }
        JSONObject json2 = new JSONObject();
        try {
            if (TextUtils.isEmpty(newText)) {
                newText = text2;
            }
            String strEncode = URLEncoder.encode(AesCbcCrypto.encrypt(newText, this.sKey, this.ivParameter.getBytes()), "utf-8");
            json2.put("appCode", ApplicationInfoUtils.getMetaJDShareAppCode());
            json2.put("text", strEncode);
            if (flag && sCurrentClipDataTimeStamp > 0) {
                jCurrentTimeMillis = (System.currentTimeMillis() - sCurrentClipDataTimeStamp) / 1000;
                json2.put("aliveMin", jCurrentTimeMillis);
            }
            if (this.mJComRecogniseSwitch) {
                json2.put("commandType", this.commandType);
            }
        } catch (Exception error11) {
            ShareConfig.getMtaImpl().reportKeyShareException("applyErrorResolve", "codeException", "解密失败" + error11.getMessage() + " 口令：" + text2, "");
            error11.printStackTrace();
        }
        final long value = jCurrentTimeMillis;
        HttpSetting httpSetting = new HttpSetting();
        httpSetting.setUseFastJsonParser(true);
        httpSetting.setFunctionId("jComExchange");
        httpSetting.setHost(ShareConfig.getShareConfigImpl().getPortalHost());
        httpSetting.setPost(true);
        httpSetting.setEffect(0);
        httpSetting.setConnectTimeout(5000);
        httpSetting.setCacheMode(2);
        if (!TextUtils.isEmpty(json2.toString())) {
            httpSetting.setJsonParams(com.jingdong.jdshare.sdk.utils.JsonParser.parseParamsJsonFromString(json2.toString()));
        }
        httpSetting.setListener(new HttpGroup.OnCommonListener() { // from class: com.jingdong.common.utils.JDSharedCommandUtils.5
            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnEndListener
            public void onEnd(final HttpResponse httpResponse) {
                final JDJSONObject fastJsonObject;
                JDSharedCommandUtils.this.mIsRequest.set(false);
                if (httpResponse == null || (fastJsonObject = httpResponse.getFastJsonObject()) == null) {
                    return;
                }
                JDSharedCommandUtils.this.mHandler.post(new Runnable() { // from class: com.jingdong.common.utils.JDSharedCommandUtils.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String strOptString = fastJsonObject.optString("code");
                        if ("0".equals(strOptString)) {
                            JDJSONObject json22 = fastJsonObject.getJSONObject("data");
                            if (json22 == null || json22.isEmpty()) {
                                return;
                            }
                            JDSharedCommandUtils.this.mJDCommandInfo = new JDCommandInfo();
                            JDSharedCommandUtils.this.mJDCommandInfo.jumpUrl = json22.optString("jumpUrl");
                            if (TextUtils.isEmpty(JDSharedCommandUtils.this.mJDCommandInfo.jumpUrl)) {
                                AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                if (flag) {
                                    JDSharedCommandUtils.this.processNullUrl();
                                    return;
                                }
                                return;
                            }
                            JDSharedCommandUtils.this.mJDCommandInfo.img = json22.optString("img");
                            JDSharedCommandUtils.this.mJDCommandInfo.title = json22.optString("title");
                            JDSharedCommandUtils.this.mJDCommandInfo.userName = json22.optString("userName");
                            JDSharedCommandUtils.this.mJDCommandInfo.headImg = json22.optString("headImg");
                            JDSharedCommandUtils.this.mJDCommandInfo.buttonColor = json22.optString("buttonColor");
                            JDSharedCommandUtils.this.mJDCommandInfo.eventParamJson = fastJsonObject.optString("eventParamJson");
                            JDSharedCommandUtils.this.eventParamJson = fastJsonObject.optString("eventParamJson");
                            JDCommandInfo jDCommandInfo = JDSharedCommandUtils.this.mJDCommandInfo;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(fastJsonObject.optString("srv"));
                            sb2.append(flag ? "_0" : "_1");
                            jDCommandInfo.srv = sb2.toString();
                            JDCommandInfo jDCommandInfo2 = JDSharedCommandUtils.this.mJDCommandInfo;
                            AnonymousClass5 anonymousClass6 = AnonymousClass5.this;
                            jDCommandInfo2.requestText = text2;
                            JDSharedCommandUtils.this.mJDCommandInfo.response = httpResponse.toString();
                            JDJSONObject object = JDJSON.parseObject(JDSharedCommandUtils.this.eventParamJson);
                            if (object != null) {
                                JDSharedCommandUtils.this.mJDCommandInfo.source = object.optString("source");
                                object.put("timeInterval", (Object) Long.valueOf(value));
                                JDSharedCommandUtils.this.eventParamJson = object.toJSONString();
                                JDSharedCommandUtils.this.mJDCommandInfo.eventParamJson = object.toJSONString();
                            }
                            String strA2 = ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_DIALOG_TIME_SWITCH, ShareConstants.MOBILE_EFFECT_TIME);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("time:");
                            sb3.append(value);
                            sb3.append("  effectTime：");
                            sb3.append(strA2);
                            try {
                                if (!TextUtils.isEmpty(strA2) && value > Integer.parseInt(strA2)) {
                                    ToolUtil.setMta("ShareJingwords_Intercepted_Expo", "", "", JDSharedCommandUtils.this.eventParamJson);
                                    return;
                                }
                            } catch (Exception error12) {
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append("Exception：");
                                sb4.append(error12.toString());
                            }
                            ShareConfig.getShareConfigImpl().sendEventBus(ShareUtil.KEY_SHARE_EVENT, "2");
                            JDSharedCommandUtils.this.processValidDialog();
                        } else {
                            AnonymousClass5 anonymousClass7 = AnonymousClass5.this;
                            JDSharedCommandUtils.this.processInvalidData(text2);
                            ShareConfig.getMtaImpl().reportKeyShareException("applyErrorApiData", "codeException", "口令无效 Code:" + strOptString, "");
                            OKLog.d("JDSharedCommandUtils", "口令无效 客户端不做处理");
                        }
                        AnonymousClass5 anonymousClass8 = AnonymousClass5.this;
                        if (flag) {
                            return;
                        }
                        JDSharedCommandUtils.this.saveSpToLocal(text22, JDSharedCommandUtils.JD_SHARED_MYSHARE_LAST_SCAN_PIC);
                    }
                });
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnErrorListener
            public void onError(final HttpError httpError) {
                final JDJSONObject fastJsonObject;
                JDSharedCommandUtils.this.mIsRequest.set(false);
                HttpResponse httpResponse = httpError.getHttpResponse();
                if (httpResponse == null || (fastJsonObject = httpResponse.getFastJsonObject()) == null) {
                    return;
                }
                JDSharedCommandUtils.this.mHandler.post(new Runnable() { // from class: com.jingdong.common.utils.JDSharedCommandUtils.5.2
                    @Override // java.lang.Runnable
                    public void run() {
                        int errorCode = httpError.getErrorCode();
                        int jsonCode = httpError.getJsonCode();
                        String strOptString = fastJsonObject.optString("message");
                        if (jsonCode == 3) {
                            Context context = (Context) JDSharedCommandUtils.this.mContextSoftReference.get();
                            if (TextUtils.isEmpty(strOptString)) {
                                strOptString = ShareConfig.getContext().getString(oe0.f.field64283);
                            }
                            ToastUtils.showToastInCenter(context, strOptString, 1);
                            if (!JDSharedCommandUtils.this.isXhsCommand()) {
                                JDSharedCommandUtils.clearClipboard();
                            }
                        } else if (errorCode == 3) {
                            String text3 = httpError.getJsonCode() + "";
                            if ("-2".equals(text3)) {
                                AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                if (flag) {
                                    JDSharedCommandUtils.this.processError();
                                }
                                ShareConfig.getMtaImpl().reportKeyShareException("resolveKey", "codeException", text3, text2);
                            } else if ("1003".equals(text3)) {
                                ShareConfig.getMtaImpl().reportKeyShareException("applyErrorExpired", "codeException", "口令过期 Code:" + text3, text2);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(fastJsonObject.optString("srv"));
                                sb2.append(flag ? "_0" : "_1");
                                String string = sb2.toString();
                                AnonymousClass5 anonymousClass6 = AnonymousClass5.this;
                                if (flag) {
                                    JDSharedCommandUtils.this.processOverdue(string, strOptString);
                                } else {
                                    JDSharedCommandUtils.this.saveSpToLocal(text22, JDSharedCommandUtils.JD_SHARED_MYSHARE_LAST_SCAN_PIC);
                                }
                            } else {
                                if (!TextUtils.isEmpty(strOptString)) {
                                    ToastUtils.showToastInCenter((Context) JDSharedCommandUtils.this.mContextSoftReference.get(), strOptString, 1);
                                }
                                ShareConfig.getMtaImpl().reportKeyShareException("resolveKey", "codeException", text3, text2);
                                if ("1002".equals(text3) && JDSharedCommandUtils.this.isInvalidCodeSwitchAvailable()) {
                                    AnonymousClass5 anonymousClass7 = AnonymousClass5.this;
                                    JDSharedCommandUtils.this.processInvalidData(text2, JDSharedCommandUtils.sCurrentClipDataTimeStamp);
                                }
                            }
                        } else {
                            if (!TextUtils.isEmpty(strOptString)) {
                                ToastUtils.showToastInCenter((Context) JDSharedCommandUtils.this.mContextSoftReference.get(), strOptString, 1);
                            }
                            ShareConfig.getMtaImpl().reportKeyShareException("resolveKey", "netException", errorCode + "", text2);
                        }
                        OKLog.d("JDSharedCommandUtils", "网络错误 " + httpError.getErrorCode());
                    }
                });
            }

            @Override // com.jingdong.jdsdk.network.toolbox.HttpGroup.OnReadyListener
            public void onReady(HttpGroup.HttpSettingParams httpSettingParams) {
                JDSharedCommandUtils.this.mIsRequest.set(true);
            }
        });
        HttpGroupUtils.getHttpGroupaAsynPool().add(httpSetting);
    }

    private void safeShowDialog() {
        Activity activity = this.mContextSoftReference.get();
        if (activity == null || activity.isFinishing()) {
            setJdShareCommandWaitContext(true);
            return;
        }
        if (!this.isJdShareWaitOutside.get() && processSpecialPage(activity)) {
            com.jingdong.jdshare.sdk.cell.c.a aVar = this.mBuilder;
            if (aVar != null) {
                aVar.o();
            }
            if (this.mJDCommandInfo == null || ShareConfig.getShareConfigImpl().interceptJDShareCommand(new HashMap<>())) {
                return;
            }
            com.jingdong.jdshare.sdk.cell.c.a aVarV = new com.jingdong.jdshare.sdk.cell.c.a(activity).u(this.mJDCommandInfo).v(this.shareInfo);
            this.mBuilder = aVarV;
            com.jingdong.jdshare.sdk.cell.c cVarM = aVarV.m();
            this.mDialog = cVarM;
            Window window = cVarM.getWindow();
            if (window == null) {
                return;
            }
            window.setGravity(17);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            com.jingdong.jdshare.sdk.cell.c.e();
            this.mDialog.show();
            JDJSONObject object = JDJSON.parseObject(this.eventParamJson);
            if (object != null) {
                object.put("keyid", (Object) object.optString("skuId"));
                ToolUtil.setMtaExp("ShareJingwords_OpenPanel_Expo", this.mJDCommandInfo.srv, "", ToolUtil.getEventParamJson(this.shareInfo, object.toJSONString()));
            }
            this.mJDCommandInfo = null;
            clearClipboard();
            this.mContextSoftReference.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveSpToLocal(String text2, String text22) {
        SharedPreferences.Editor editorEdit = JdSdk.getInstance().getApplication().getSharedPreferences(JD_SHARED_FROM_LOCAL, 0).edit();
        editorEdit.putString(text22, text2);
        editorEdit.apply();
    }

    private Bitmap scale(Bitmap bitmap, int index) {
        float width = (index * 1.0f) / bitmap.getWidth();
        Matrix matrix = new Matrix();
        matrix.postScale(width, width);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private void setJdShareCommandWaitContext(boolean flag) {
        this.isJdShareWaitContext.set(flag);
    }

    public static char[] toSortedCharArray(String text2) {
        if (text2 == null || text2.isEmpty()) {
            return new char[0];
        }
        char[] charArray = text2.toCharArray();
        Arrays.sort(charArray);
        return charArray;
    }

    public boolean isXhsCommand() {
        return this.commandType == 11;
    }

    public void notifyJDShareOpen() {
        if (this.isJdShareWaitOutside.get()) {
            this.isJdShareWaitOutside.set(false);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                processValidDialog();
            } else {
                this.mHandler.post(new Runnable() { // from class: com.jingdong.common.utils.JDSharedCommandUtils.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JDSharedCommandUtils.this.processValidDialog();
                    }
                });
            }
        }
    }

    public void resumeForJDCommand(final Activity activity) {
        if (ShareConfig.getShareConfigImpl().isAcceptPrivacy()) {
            if (!"true".equals(ue0.a.a(ShareConstants.MOBILE_CONFIG_NAME, ShareConstants.MOBILE_J_COM_RECOGNISE_KEY, "jcomm_exchange_switch"))) {
                ShareConfig.getMtaImpl().reportKeyShareException("applyErrorSwitch", "codeException", "开关关闭", "");
                return;
            }
            if (!ShareConfig.getShareConfigImpl().isAppForeground()) {
                OKLog.d("JDSharedCommandUtils", "isAppForeground = false");
                return;
            }
            ShareConfig.getShareConfigImpl().requestClipBoardPermission(activity, activity.getString(oe0.f.field64273), activity.getString(oe0.f.f64300w0), activity.getString(oe0.f.f64298v0), new ClipBoardPermissionImpl() { // from class: com.jingdong.common.utils.JDSharedCommandUtils.2
                @Override // com.jingdong.jdshare.sdk.Interface.ClipBoardPermissionImpl
                public void onDenied() {
                    OKLog.d("JDSharedCommandUtils", "onDenied");
                }

                @Override // com.jingdong.jdshare.sdk.Interface.ClipBoardPermissionImpl
                public void onGranted() {
                    OKLog.d("JDSharedCommandUtils", "onGranted");
                    if (JDSharedCommandUtils.this.processSpecialPage(activity)) {
                        if (Build.VERSION.SDK_INT > 28) {
                            JDSharedCommandUtils.this.mHandler.post(new Runnable() { // from class: com.jingdong.common.utils.JDSharedCommandUtils.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    JDSharedCommandUtils.this.processJDShare();
                                }
                            });
                        } else {
                            JDSharedCommandUtils.this.processJDShare();
                        }
                    }
                }
            });
        }
    }

    public void saveShareText(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        copyValueToClipboard(text2);
        saveSpToLocal(text2, JD_SHARED_MYSHARE_DATA);
    }

    public void saveShareTextToLocal(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        saveSpToLocal(text2, JD_SHARED_MYSHARE_DATA);
    }

    public boolean searchForJDCommand(Activity activity, String text2, String text22) {
        if (ShareConfig.getShareConfigImpl().isAcceptPrivacy() && ShareConfig.getShareConfigImpl().getClipPasteStatusValue() && processSpecialPage(activity)) {
            return processJDCommand(text2);
        }
        return false;
    }

    public void setJdShareCommandWaitOutside() {
        this.isJdShareWaitOutside.set(true);
    }

    public void setShareInfo(ShareInfo shareInfo) {
        this.shareInfo = shareInfo;
    }

    public void upDateLastGenPictorialImg(String text2) {
        if (TextUtils.isEmpty(text2)) {
            return;
        }
        saveSpToLocal(text2, JD_SHARED_PICTORIAL_LAST_GEN_PIC);
    }

    public void updateJDCommandContext(Activity activity) {
        SoftReference<Activity> softReference = this.mContextSoftReference;
        if (softReference != null) {
            softReference.clear();
        }
        boolean zProcessSpecialPage = processSpecialPage(activity);
        this.isWhiteActivity = zProcessSpecialPage;
        if (zProcessSpecialPage) {
            this.mContextSoftReference = new SoftReference<>(activity);
            if (!this.isJdShareWaitContext.get() || this.isJdShareWaitOutside.get()) {
                return;
            }
            notifyJDShareOpen();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processInvalidData(String text2, long value) {
        this.mLastRequestInValidCommand = text2;
        sLastInvalidClipDataTimeStamp = value;
    }
}
