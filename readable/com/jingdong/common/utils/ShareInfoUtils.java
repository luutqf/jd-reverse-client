package com.jingdong.common.utils;

import android.text.TextUtils;
import com.jingdong.common.entity.ChannelParamInfo;
import com.jingdong.common.entity.ChannelParamInfoConfig;
import com.jingdong.common.entity.ShareInfo;

/**
 * 逆向注释：`com/jingdong/common/utils/ShareInfoUtils.java`
 *
 * <p>模块：京东通用工具。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <h3>成员方法（11 个）</h3>
 * <table border="1">
 * <tr><th>#</th><th>访问</th><th>方法</th><th>参数数</th></tr>
 * <tr><td>1</td><td>private</td><td><code>parseInt</code></td><td>2</td></tr>
 * <tr><td>2</td><td>public</td><td><code>tranCommonData</code></td><td>2</td></tr>
 * <tr><td>3</td><td>public</td><td><code>tranFacebookData</code></td><td>2</td></tr>
 * <tr><td>4</td><td>public</td><td><code>tranInstagramData</code></td><td>2</td></tr>
 * <tr><td>5</td><td>public</td><td><code>tranJDMeData</code></td><td>2</td></tr>
 * <tr><td>6</td><td>public</td><td><code>tranQQData</code></td><td>2</td></tr>
 * <tr><td>7</td><td>public</td><td><code>tranQQZoneData</code></td><td>2</td></tr>
 * <tr><td>8</td><td>public</td><td><code>tranWBData</code></td><td>2</td></tr>
 * <tr><td>9</td><td>public</td><td><code>tranWhatsappData</code></td><td>2</td></tr>
 * <tr><td>10</td><td>public</td><td><code>tranWxData</code></td><td>2</td></tr>
 * <tr><td>11</td><td>public</td><td><code>tranXhsData</code></td><td>2</td></tr>
 * </table>
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class ShareInfoUtils {
    private static int parseInt(String text2, int index) {
        try {
            return Integer.parseInt(text2);
        } catch (Throwable unused) {
            return index;
        }
    }

    public static ShareInfo tranCommonData(ShareInfo shareInfo, ChannelParamInfo channelParamInfo) {
        if (shareInfo == null) {
            return null;
        }
        if (channelParamInfo != null && channelParamInfo.getChannelConfig() != null) {
            ChannelParamInfoConfig channelConfig = channelParamInfo.getChannelConfig();
            String mtaParams = channelParamInfo.getMtaParams();
            if (!TextUtils.isEmpty(mtaParams)) {
                shareInfo.setMtaParams(mtaParams);
            }
            if (!TextUtils.isEmpty(channelConfig.getSubTitle())) {
                shareInfo.setSubtitle(channelConfig.getSubTitle());
            }
            if (!TextUtils.isEmpty(channelConfig.getTitle())) {
                shareInfo.setTitle(channelConfig.getTitle());
            }
            if (!TextUtils.isEmpty(channelConfig.getContent())) {
                shareInfo.setContent(channelConfig.getContent());
            }
            String img = channelConfig.getImg();
            if (!TextUtils.isEmpty(img)) {
                shareInfo.setIconUrl(img);
            } else if (!TextUtils.isEmpty(shareInfo.getImg())) {
                img = shareInfo.getImg();
                shareInfo.setIconUrl(img);
            }
            if (TextUtils.isEmpty(shareInfo.getIconUrl())) {
                shareInfo.setIconUrl(MobileConfigSwitchUtils.getShareIconImageUrl());
            }
            String mpId = channelConfig.getMpId();
            if (!TextUtils.isEmpty(mpId)) {
                shareInfo.setMpId(mpId);
            }
            String mpPath = channelConfig.getMpPath();
            if (!TextUtils.isEmpty(mpPath)) {
                shareInfo.setMpPath(mpPath);
            }
            String mpType = channelConfig.getMpType();
            if (!TextUtils.isEmpty(mpType)) {
                shareInfo.setMpType(parseInt(mpType, 0));
            }
            String mpWithShareTicket = channelConfig.getMpWithShareTicket();
            if (!TextUtils.isEmpty(mpWithShareTicket)) {
                shareInfo.setMpWithShareTicket(mpWithShareTicket);
            }
            String mpPreTitle = channelConfig.getMpPreTitle();
            if (!TextUtils.isEmpty(mpPreTitle)) {
                shareInfo.setMpPreTitle(mpPreTitle);
            }
            String mpLocalIconPath = channelConfig.getMpLocalIconPath();
            if (!TextUtils.isEmpty(mpLocalIconPath)) {
                shareInfo.setMpLocalIconPath(mpLocalIconPath);
            }
            String mpIconUrl = channelConfig.getMpIconUrl();
            if (!TextUtils.isEmpty(mpIconUrl)) {
                shareInfo.setMpIconUrl(mpIconUrl);
            }
            if (TextUtils.isEmpty(shareInfo.getMpIconUrl())) {
                shareInfo.setMpIconUrl(MobileConfigSwitchUtils.getShareIconMpImageUrl());
            }
        }
        return shareInfo;
    }

    public static ShareInfo tranFacebookData(ShareInfo shareInfo, ChannelParamInfo channelParamInfo) {
        if (shareInfo == null) {
            return null;
        }
        if (channelParamInfo != null && channelParamInfo.getChannelConfig() != null) {
            tranCommonData(shareInfo, channelParamInfo);
            ChannelParamInfoConfig channelConfig = channelParamInfo.getChannelConfig();
            if (!TextUtils.isEmpty(channelConfig.getContent())) {
                shareInfo.setFacebookContent(channelConfig.getContent());
            }
        }
        return shareInfo;
    }

    public static ShareInfo tranInstagramData(ShareInfo shareInfo, ChannelParamInfo channelParamInfo) {
        if (shareInfo == null) {
            return null;
        }
        if (channelParamInfo != null && channelParamInfo.getChannelConfig() != null) {
            tranCommonData(shareInfo, channelParamInfo);
            ChannelParamInfoConfig channelConfig = channelParamInfo.getChannelConfig();
            if (!TextUtils.isEmpty(channelConfig.getContent())) {
                shareInfo.setInstagramContent(channelConfig.getContent());
            }
        }
        return shareInfo;
    }

    public static ShareInfo tranJDMeData(ShareInfo shareInfo, ChannelParamInfo channelParamInfo) {
        if (shareInfo == null) {
            return null;
        }
        if (channelParamInfo != null && channelParamInfo.getChannelConfig() != null) {
            tranCommonData(shareInfo, channelParamInfo);
            ChannelParamInfoConfig channelConfig = channelParamInfo.getChannelConfig();
            if (!TextUtils.isEmpty(channelConfig.getTitle())) {
                shareInfo.setJdMeTitle(channelConfig.getTitle());
            }
            if (!TextUtils.isEmpty(channelConfig.getContent())) {
                shareInfo.setJdMeContent(channelConfig.getContent());
            }
            if (!TextUtils.isEmpty(channelConfig.getSkuBigImg())) {
                shareInfo.setSkuBigImg(channelConfig.getSkuBigImg());
            }
            if (!TextUtils.isEmpty(channelConfig.getJdMeExtends())) {
                shareInfo.setJdMeExtends(channelConfig.getJdMeExtends());
            }
        }
        return shareInfo;
    }

    public static ShareInfo tranQQData(ShareInfo shareInfo, ChannelParamInfo channelParamInfo) {
        if (shareInfo == null) {
            return null;
        }
        if (channelParamInfo != null && channelParamInfo.getChannelConfig() != null) {
            tranCommonData(shareInfo, channelParamInfo);
            ChannelParamInfoConfig channelConfig = channelParamInfo.getChannelConfig();
            if (!TextUtils.isEmpty(channelConfig.getTitle())) {
                shareInfo.setQqTitle(channelConfig.getTitle());
            }
            if (!TextUtils.isEmpty(channelConfig.getContent())) {
                shareInfo.setQqContent(channelConfig.getContent());
            }
        }
        return shareInfo;
    }

    public static ShareInfo tranQQZoneData(ShareInfo shareInfo, ChannelParamInfo channelParamInfo) {
        if (shareInfo == null) {
            return null;
        }
        if (channelParamInfo != null && channelParamInfo.getChannelConfig() != null) {
            tranCommonData(shareInfo, channelParamInfo);
            ChannelParamInfoConfig channelConfig = channelParamInfo.getChannelConfig();
            if (!TextUtils.isEmpty(channelConfig.getTitle())) {
                shareInfo.setQqzoneTitle(channelConfig.getTitle());
            }
            if (!TextUtils.isEmpty(channelConfig.getContent())) {
                shareInfo.setQqZoneContent(channelConfig.getContent());
            }
        }
        return shareInfo;
    }

    public static ShareInfo tranWBData(ShareInfo shareInfo, ChannelParamInfo channelParamInfo) {
        if (shareInfo == null) {
            return null;
        }
        if (channelParamInfo != null && channelParamInfo.getChannelConfig() != null) {
            tranCommonData(shareInfo, channelParamInfo);
            ChannelParamInfoConfig channelConfig = channelParamInfo.getChannelConfig();
            if (!TextUtils.isEmpty(channelConfig.getTitle())) {
                shareInfo.setWeiboTitle(channelConfig.getTitle());
            }
            if (!TextUtils.isEmpty(channelConfig.getContent())) {
                shareInfo.setWeiboContent(channelConfig.getContent());
            }
        }
        return shareInfo;
    }

    public static ShareInfo tranWhatsappData(ShareInfo shareInfo, ChannelParamInfo channelParamInfo) {
        if (shareInfo == null) {
            return null;
        }
        if (channelParamInfo != null && channelParamInfo.getChannelConfig() != null) {
            tranCommonData(shareInfo, channelParamInfo);
            ChannelParamInfoConfig channelConfig = channelParamInfo.getChannelConfig();
            if (!TextUtils.isEmpty(channelConfig.getContent())) {
                shareInfo.setWhatsAppContent(channelConfig.getContent());
            }
        }
        return shareInfo;
    }

    public static ShareInfo tranWxData(ShareInfo shareInfo, ChannelParamInfo channelParamInfo) {
        if (shareInfo == null) {
            return null;
        }
        if (channelParamInfo != null && channelParamInfo.getChannelConfig() != null) {
            tranCommonData(shareInfo, channelParamInfo);
            ChannelParamInfoConfig channelConfig = channelParamInfo.getChannelConfig();
            if (!TextUtils.isEmpty(channelConfig.getTitle())) {
                shareInfo.setWxTitle(channelConfig.getTitle());
                shareInfo.setWxMomentsTitle(channelConfig.getTitle());
            }
            if (!TextUtils.isEmpty(channelConfig.getContent())) {
                shareInfo.setWxContent(channelConfig.getContent());
                shareInfo.setWxMomentsContent(channelConfig.getContent());
            }
            String mpId = channelConfig.getMpId();
            if (!TextUtils.isEmpty(mpId)) {
                shareInfo.setMpId(mpId);
            }
            String mpPath = channelConfig.getMpPath();
            if (!TextUtils.isEmpty(mpPath)) {
                shareInfo.setMpPath(mpPath);
            }
            String mpType = channelConfig.getMpType();
            if (!TextUtils.isEmpty(mpType)) {
                shareInfo.setMpType(parseInt(mpType, 0));
            }
            String mpWithShareTicket = channelConfig.getMpWithShareTicket();
            if (!TextUtils.isEmpty(mpWithShareTicket)) {
                shareInfo.setMpWithShareTicket(mpWithShareTicket);
            }
            String mpPreTitle = channelConfig.getMpPreTitle();
            if (!TextUtils.isEmpty(mpPreTitle)) {
                shareInfo.setMpPreTitle(mpPreTitle);
            }
            String mpLocalIconPath = channelConfig.getMpLocalIconPath();
            if (!TextUtils.isEmpty(mpLocalIconPath)) {
                shareInfo.setMpLocalIconPath(mpLocalIconPath);
            }
            String mpIconUrl = channelConfig.getMpIconUrl();
            if (!TextUtils.isEmpty(mpIconUrl)) {
                shareInfo.setMpIconUrl(mpIconUrl);
            }
        }
        return shareInfo;
    }

    public static ShareInfo tranXhsData(ShareInfo shareInfo, ChannelParamInfo channelParamInfo) {
        if (shareInfo == null) {
            return null;
        }
        if (channelParamInfo != null && channelParamInfo.getChannelConfig() != null) {
            tranCommonData(shareInfo, channelParamInfo);
        }
        return shareInfo;
    }
}
