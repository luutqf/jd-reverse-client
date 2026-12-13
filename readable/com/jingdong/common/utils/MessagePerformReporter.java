package com.jingdong.common.utils;

import android.content.Context;
import com.jingdong.app.mall.bundle.jdattract.JdAttractCode;
import com.jingdong.app.mall.performance.PerformanceReporter;
import com.jingdong.common.messagecenter.StationMessageUtils;
import com.jingdong.common.messagecenter.model.CatRecommendModel;
import com.jingdong.common.messagecenter.model.CatchedExceptionModel;
import com.jingdong.common.messagecenter.model.CpsJumpInfoModel;
import com.jingdong.common.messagecenter.model.FirstEnterMessageCenterModel;
import com.jingdong.common.messagecenter.model.FirstEnterModel;
import com.jingdong.common.messagecenter.model.FreshRedPointModel;
import com.jingdong.common.messagecenter.model.LiveNotificationCreateModel;
import com.jingdong.common.messagecenter.model.LiveNotificationUploadModel;
import com.jingdong.common.messagecenter.model.LogisticsDDInfoModel;
import com.jingdong.common.messagecenter.model.NativeStationMsgShowModel;
import com.jingdong.common.messagecenter.model.PushInfoModel;
import com.jingdong.common.messagecenter.model.StationPreloadImgModel;
import com.jingdong.common.messagecenter.model.XviewModel;
import com.jingdong.common.messagepop.TaroConfig;
import com.jingdong.jdsdk.JdSdk;
import com.jingdong.pdj.libcore.order.OrderConstant;
import java.util.HashMap;
import performance.jd.jdreportperformance.bizmonitor.BizMonitorParam;

/**
 * 逆向注释：`com/jingdong/common/utils/MessagePerformReporter.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`createConfig`。
 *
 * <h3>成员方法（26 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>public</td><td><code>reportCatRecommendonitor</code></td><td>1</td></tr>
 * <tr><td>2</td><td>public</td><td><code>reportCatchedExceptionMonitor</code></td><td>1</td></tr>
 * <tr><td>3</td><td>public</td><td><code>reportCpsJumpMonitor</code></td><td>1</td></tr>
 * <tr><td>4</td><td>public</td><td><code>reportCreateTsCalcRedDots</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>reportFirstEnterMessageCenterMonitor</code></td><td>1</td></tr>
 * <tr><td>6</td><td>public</td><td><code>reportFirstEnterMonitor</code></td><td>1</td></tr>
 * <tr><td>7</td><td>public</td><td><code>reportKV</code></td><td>1</td></tr>
 * <tr><td>8</td><td>public</td><td><code>reportLiveNotificationCreateMonitor</code></td><td>1</td></tr>
 * <tr><td>9</td><td>public</td><td><code>reportLiveNotificationUploadMonitor</code></td><td>1</td></tr>
 * <tr><td>10</td><td>public</td><td><code>reportLogisticsDDMonitor</code></td><td>1</td></tr>
 * <tr><td>11</td><td>public</td><td><code>reportNativeStationMsgShowMonitor</code></td><td>1</td></tr>
 * <tr><td>12</td><td>public</td><td><code>reportPushInfoMonitor</code></td><td>1</td></tr>
 * <tr><td>13</td><td>public</td><td><code>reportPushJumpBack</code></td><td>1</td></tr>
 * <tr><td>14</td><td>public</td><td><code>reportRedpointFreshMonitor</code></td><td>1</td></tr>
 * <tr><td>15</td><td>public</td><td><code>reportStationMsgArrive</code></td><td>3</td></tr>
 * <tr><td>16</td><td>public</td><td><code>reportStationMsgExpo</code></td><td>3</td></tr>
 * <tr><td>17</td><td>public</td><td><code>reportStationMsgFail</code></td><td>3</td></tr>
 * <tr><td>18</td><td>public</td><td><code>reportStationPreloadImgMonitor</code></td><td>1</td></tr>
 * <tr><td>19</td><td>public</td><td><code>reportTnMonitorFailMsg</code></td><td>3</td></tr>
 * <tr><td>20</td><td>public</td><td><code>reportTnMonitorFindFailMsg</code></td><td>3</td></tr>
 * <tr><td>21</td><td>public</td><td><code>reportTnMonitorFindSuccessMsg</code></td><td>3</td></tr>
 * <tr><td>22</td><td>public</td><td><code>reportTnMonitorSuccessMsg</code></td><td>3</td></tr>
 * <tr><td>23</td><td>public</td><td><code>reportTsCalcRedDots</code></td><td>2</td></tr>
 * <tr><td>24</td><td>public</td><td><code>reportTsCalcRedDotsSame</code></td><td>2</td></tr>
 * <tr><td>25</td><td>public</td><td><code>reportXviewMonitor</code></td><td>1</td></tr>
 * <tr><td>26</td><td>public</td><td><code>reportPushJumpBack</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class MessagePerformReporter {
    public static String createConfig = "0";

    public static void reportCatRecommendonitor(CatRecommendModel catRecommendModel) {
        if (catRecommendModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "1061";
            bizMonitorParam.eventName = "message_cat_recommend";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, catRecommendModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportCatchedExceptionMonitor(CatchedExceptionModel catchedExceptionModel) {
        if (catchedExceptionModel == null) {
            return;
        }
        catchedExceptionModel.reportData();
    }

    public static void reportCpsJumpMonitor(CpsJumpInfoModel cpsJumpInfoModel) {
        if (cpsJumpInfoModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "767";
            bizMonitorParam.eventName = "message_cps_jump_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, cpsJumpInfoModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportCreateTsCalcRedDots(String text, String text2) {
        try {
            HashMap map = new HashMap();
            map.put("createStatus", text);
            map.put("msg", text2);
            map.put("version", "3.0.0");
            map.put("createConfig", createConfig);
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.page = StationMessageUtils.getPageId();
            bizMonitorParam.bizId = "636";
            bizMonitorParam.eventName = "tsRedDotsCalcMonitor";
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, (HashMap<String, String>) map);
        } catch (Exception unused) {
        }
    }

    public static void reportFirstEnterMessageCenterMonitor(FirstEnterMessageCenterModel firstEnterMessageCenterModel) {
        if (firstEnterMessageCenterModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "413";
            bizMonitorParam.eventName = "message_redpoint_first_enter_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, firstEnterMessageCenterModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportFirstEnterMonitor(FirstEnterModel firstEnterModel) {
        if (firstEnterModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "1144";
            bizMonitorParam.eventName = "message_first_enter_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, firstEnterModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportKV(String text) {
        try {
            HashMap map = new HashMap();
            map.put("errorMsg", text);
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.page = StationMessageUtils.getPageId();
            bizMonitorParam.bizId = "668";
            bizMonitorParam.eventName = "message_kv_monitor";
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, (HashMap<String, String>) map);
        } catch (Exception unused) {
        }
    }

    public static void reportLiveNotificationCreateMonitor(LiveNotificationCreateModel liveNotificationCreateModel) {
        if (liveNotificationCreateModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "307";
            bizMonitorParam.eventName = "message_live_notification_create";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, liveNotificationCreateModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportLiveNotificationUploadMonitor(LiveNotificationUploadModel liveNotificationUploadModel) {
        if (liveNotificationUploadModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "290";
            bizMonitorParam.eventName = "message_live_notification_upload";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, liveNotificationUploadModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportLogisticsDDMonitor(LogisticsDDInfoModel logisticsDDInfoModel) {
        if (logisticsDDInfoModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "762";
            bizMonitorParam.eventName = "message_logistics_dd_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, logisticsDDInfoModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportNativeStationMsgShowMonitor(NativeStationMsgShowModel nativeStationMsgShowModel) {
        if (nativeStationMsgShowModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "1199";
            bizMonitorParam.eventName = "message_native_stationmsg_show";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, nativeStationMsgShowModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportPushInfoMonitor(PushInfoModel pushInfoModel) {
        if (pushInfoModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "278";
            bizMonitorParam.eventName = "push_channel_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, pushInfoModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportPushJumpBack(String text) {
        reportPushJumpBack(text, "0");
    }

    public static void reportRedpointFreshMonitor(FreshRedPointModel freshRedPointModel) {
        if (freshRedPointModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "156";
            bizMonitorParam.eventName = "message_redpoint_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, freshRedPointModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportStationMsgArrive(Context context, HashMap<String, String> map) {
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = OrderConstant.STATUS_85;
            bizMonitorParam.eventName = "station_msg_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(context, bizMonitorParam, map);
        } catch (Throwable unused) {
        }
    }

    public static void reportStationMsgExpo(Context context, HashMap<String, String> map) {
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = OrderConstant.STATUS_85;
            bizMonitorParam.eventName = "station_msg_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(context, bizMonitorParam, map);
        } catch (Throwable unused) {
        }
    }

    public static void reportStationMsgFail(Context context, HashMap<String, String> map) {
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = OrderConstant.STATUS_85;
            bizMonitorParam.eventName = "station_msg_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(context, bizMonitorParam, map);
        } catch (Throwable unused) {
        }
    }

    public static void reportStationPreloadImgMonitor(StationPreloadImgModel stationPreloadImgModel) {
        if (stationPreloadImgModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "1265";
            bizMonitorParam.eventName = "message_station_preload_img";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, stationPreloadImgModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportTnMonitorFailMsg(HashMap<String, String> map, TaroConfig taroConfig) {
        if (map == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "226";
            bizMonitorParam.eventName = "message_tn_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            map.put(JdAttractCode.BusinessCode.PROCESS, "展示模版");
            map.put("result", "0");
            if (taroConfig != null) {
                String text = taroConfig.templateId;
                if (text == null) {
                    text = "";
                }
                map.put("tnTpId", text);
                String text2 = taroConfig.url;
                if (text2 == null) {
                    text2 = "";
                }
                map.put("url", text2);
                String text3 = taroConfig.md5;
                if (text3 == null) {
                    text3 = "";
                }
                map.put("md5", text3);
                String text4 = taroConfig.module;
                map.put("module", text4 != null ? text4 : "");
            }
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, map);
        } catch (Throwable unused) {
        }
    }

    public static void reportTnMonitorFindFailMsg(HashMap<String, String> map, TaroConfig taroConfig) {
        if (map == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "226";
            bizMonitorParam.eventName = "message_tn_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            map.put(JdAttractCode.BusinessCode.PROCESS, "查找模版");
            map.put("result", "0");
            if (taroConfig != null) {
                String text = taroConfig.templateId;
                if (text == null) {
                    text = "";
                }
                map.put("tnTpId", text);
                String text2 = taroConfig.url;
                if (text2 == null) {
                    text2 = "";
                }
                map.put("url", text2);
                String text3 = taroConfig.md5;
                if (text3 == null) {
                    text3 = "";
                }
                map.put("md5", text3);
                String text4 = taroConfig.module;
                map.put("module", text4 != null ? text4 : "");
            }
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, map);
        } catch (Throwable unused) {
        }
    }

    public static void reportTnMonitorFindSuccessMsg(HashMap<String, String> map, TaroConfig taroConfig) {
        if (map == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "226";
            bizMonitorParam.eventName = "message_tn_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            map.put(JdAttractCode.BusinessCode.PROCESS, "查找模版");
            map.put("result", "1");
            if (taroConfig != null) {
                String text = taroConfig.templateId;
                if (text == null) {
                    text = "";
                }
                map.put("tnTpId", text);
                String text2 = taroConfig.url;
                if (text2 == null) {
                    text2 = "";
                }
                map.put("url", text2);
                String text3 = taroConfig.md5;
                if (text3 == null) {
                    text3 = "";
                }
                map.put("md5", text3);
                String text4 = taroConfig.module;
                map.put("module", text4 != null ? text4 : "");
            }
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, map);
        } catch (Throwable unused) {
        }
    }

    public static void reportTnMonitorSuccessMsg(HashMap<String, String> map, TaroConfig taroConfig) {
        if (map == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "226";
            bizMonitorParam.eventName = "message_tn_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            map.put(JdAttractCode.BusinessCode.PROCESS, "展示模版");
            map.put("result", "1");
            if (taroConfig != null) {
                String text = taroConfig.templateId;
                if (text == null) {
                    text = "";
                }
                map.put("tnTpId", text);
                String text2 = taroConfig.url;
                if (text2 == null) {
                    text2 = "";
                }
                map.put("url", text2);
                String text3 = taroConfig.md5;
                if (text3 == null) {
                    text3 = "";
                }
                map.put("md5", text3);
                String text4 = taroConfig.module;
                map.put("module", text4 != null ? text4 : "");
            }
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, map);
        } catch (Throwable unused) {
        }
    }

    public static void reportTsCalcRedDots(String text, String text2) {
        try {
            HashMap map = new HashMap();
            map.put("status", text);
            map.put("msg", text2);
            map.put("version", "3.0.0");
            map.put("createConfig", createConfig);
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.page = StationMessageUtils.getPageId();
            bizMonitorParam.bizId = "636";
            bizMonitorParam.eventName = "tsRedDotsCalcMonitor";
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, (HashMap<String, String>) map);
        } catch (Exception unused) {
        }
    }

    public static void reportTsCalcRedDotsSame(String text, String text2) {
        try {
            HashMap map = new HashMap();
            map.put("calcStatus", text);
            map.put("msg", text2);
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.page = StationMessageUtils.getPageId();
            bizMonitorParam.bizId = "636";
            map.put("version", "3.0.0");
            map.put("createConfig", createConfig);
            bizMonitorParam.eventName = "tsRedDotsCalcMonitor";
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, (HashMap<String, String>) map);
        } catch (Exception unused) {
        }
    }

    public static void reportXviewMonitor(XviewModel xviewModel) {
        if (xviewModel == null) {
            return;
        }
        try {
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.bizId = "832";
            bizMonitorParam.eventName = "message_xview_monitor";
            bizMonitorParam.page = StationMessageUtils.getPageId();
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, xviewModel.getReportData());
        } catch (Throwable unused) {
        }
    }

    public static void reportPushJumpBack(String text, String text2) {
        try {
            HashMap map = new HashMap();
            map.put("jumpBackStatus", text);
            map.put("subType", text2);
            BizMonitorParam bizMonitorParam = new BizMonitorParam();
            bizMonitorParam.page = StationMessageUtils.getPageId();
            bizMonitorParam.bizId = "638";
            bizMonitorParam.eventName = "push_jump_back_monitor";
            PerformanceReporter.reportCustomData(JdSdk.getInstance().getApplicationContext(), bizMonitorParam, (HashMap<String, String>) map);
        } catch (Exception unused) {
        }
    }
}
