# DeepLink 路由总表（deeplinkhelper 包）

> 由 `tools/gen_deeplink_routes.py` 从 readable 结构副本自动提取，勿手改。
> 每个 `DeepLinkXxxHelper` 对应一组 `jingdong://<host>` 路由；
> 入口方法为 `start*` / `forward*`，最终经 `DeepLinkDispatch.startActivity*` 启动 Activity。

## 一、链路

```text
外部 URL / 推送 / 运营位
  → DeepLinkDispatch (com.jingdong.sdk.deeplink)
  → DeepLinkXxxHelper.start*(context, bundle)
  → 参数解析（bundle key）→ LoginUserHelper 校验登录
  → DeepLinkDispatch.startActivityDirect(ctx, "jingdong://<host>", bundle)
  → 目标 Activity（com.jd.lib.xxx / com.jingdong.xxx）
```

## 二、路由表

| # | Helper | 路由 host | 入口方法（部分） | 目标串（部分） | 参数 key（部分） |
|---|---|---|---|---|---|
| 1 | `DeepLink3DProductHelper` | — | `start3DProductDetail` | — | `ar`, `cid`, `from`, `password`, `price`, `skuId` |
| 2 | `DeepLinkAISearchHelper` | `aiSearch` | `startAiSearchActivity` | — | — |
| 3 | `DeepLinkAISearchPushTopicHelper` | `aiSearchPushTopic` | `startAiSearchPushTopicActivity` | — | — |
| 4 | `DeepLinkAISearchShoppingListHelper` | `aiSearchShoppingList` | `startAiSearchShoppingListActivity` | — | — |
| 5 | `DeepLinkAISearchShoppingListNoticeHelper` | `aiSearchShoppingListNotice` | `startAiSearchShoppingListNoticeActivity` | — | — |
| 6 | `DeepLinkAIShoppingHelper` | `aishopping` | `isFastClick`, `jumpToWaiMaiError`, `startAiShoppingActivity`, `startAiShoppingCompareDialog` | — | `loadTime`, `showAiCompareDialog` |
| 7 | `DeepLinkAddressHelper` | — | `startAddressListDynamic`, `startAddressListFormApplets`, `startAddressListFormH5`, `startEditNewEasyBuyAddressDynamic` | — | — |
| 8 | `DeepLinkAlbumHelper` | — | `openUnification`, `startAlbumActivityForResult`, `startPreviewActivityByLocalMedia`, `startPreviewActivityByPath` | `album_activity` | `tag` |
| 9 | `DeepLinkArMakeupHelper` | — | `startArMakeup` | — | `area`, `skuId` |
| 10 | `DeepLinkArVrPublicInterfaceHelper` | — | — | — | — |
| 11 | `DeepLinkBabelHelper` | `babelactivity`, `phonebabelactivity` | `startBabelActivity`, `startBabelVideoActivity` | — | `newLinkRoad`, `tttExpGroup`, `url`, `useLoadH5` |
| 12 | `DeepLinkBrowserHistoryHelper` | `browserhistory` | `startBrowserHistoryActivity`, `startBrowserHistoryActivity2` | — | — |
| 13 | `DeepLinkBusinessAddressHelper` | — | `startBusinessAddressSelectForResult`, `startBusinessMap`, `startUserCityAddressSelect` | — | — |
| 14 | `DeepLinkCartHelper` | `combineorderactivity`, `giftpoolactivity`, `shoppingcart`, `carttakecouponactivity` | `forwardCombineOrderActivityFromOthers`, `forwardCombineOrderActivityFromOthersWithBundle`, `startCartCombineOrder`, `startCartCombineOrderForResult` | `shoppingcart` | `SKU_IDS`, `freshSku`, `normalSku` |
| 15 | `DeepLinkCashierHelper` | `cashiercomplete`, `cashiercreditpay`, `cashierdynamiccomplete`, `friendpay` | `startCashierComplete`, `startCashierCreditPay`, `startCashierDynamicComplete`, `startCashierPay` | — | — |
| 16 | `DeepLinkChargeHelper` | — | `jumpToChargeJDReactNative`, `startChargeActivity`, `startFlowChargeActivity`, `startFlowChargeAgain` | — | `android.nfc.extra.TAG`, `skuId`, `urlAction`, `urlParamMap` |
| 17 | `DeepLinkCommentHelper` | `commentEditorXJ`, `evaluateReport`, `commentEditor`, `commentList` | `startCommentPage`, `startCommentPageForResult` | — | — |
| 18 | `DeepLinkCommonHelper` | `aboutkactivity`, `addresslistfold`, `addresslist`, `flightlistactivity` | `startActivity`, `startActivityDirect`, `startActivityDirectNeedLogin`, `startActivityForResult` | — | `caller`, `des`, `isPullKeyboard`, `keyword`, `realDes` |
| 19 | `DeepLinkCommuneHelper` | `buyerquiz`, `jddynamic`, `questionlist`, `questiondetail` | `jumpToXuanJiFluxCommuneAsk`, `startBuyerQuizPage`, `startBuyerQuizPageForResult`, `startCommuneCommentList` | — | `message` |
| 20 | `DeepLinkCouponCenterHelper` | `couponcenter_market` | `isDisplayCouponMarket`, `startCouponCenter`, `startCouponCenterByTab`, `startCouponCenterByTabForResult` | — | `from`, `tab` |
| 21 | `DeepLinkDcepSdkHelper` | `jdpaydcepactivity` | `startJDPayDcepActivity`, `startJDPayDcepActivityForResult` | — | — |
| 22 | `DeepLinkDiscoveryHelper` | `content_comments`, `contentDiscovery`, `xjVideoPage` | `startContentCommentsActivity`, `startContentDiscoveryActivity`, `startXJVideoPageActivity` | `content_comments`, `contentDiscovery` | — |
| 23 | `DeepLinkEnjoyBuyHelper` | — | `startEnjoyBuyActivity`, `startEnjoyBuyBrandActivity` | `bean.m.jd.com` | — |
| 24 | `DeepLinkEvaluateCenterHelper` | — | `startCommentInputActivity`, `startCommentListActivity`, `startCommentPhotoActivity`, `startCommentReportDetail` | — | `urlAction`, `urlParamMap` |
| 25 | `DeepLinkFavouritesHelper` | `favourites`, `notifyprice` | `isOpenNewFavourite`, `startFavouritesActivity`, `startFavouritesActivity2`, `startNotifyPriceActivity` | — | `title` |
| 26 | `DeepLinkFillOrderHelper` | — | `openFillOrderFromCart`, `startCompleteOrderListActivity`, `startCompleteorderactivity`, `startFillOrder` | — | `3cGiftPoolsId`, `baiTiaoNum`, `buyNum`, `buyRate`, `cartStr`, `fromDeepLink` |
| 27 | `DeepLinkFitShoesHelper` | — | `startFitShoes` | — | — |
| 28 | `DeepLinkFloatViewHelper` | `floatviewactivity` | `startFloatViewActivity` | — | — |
| 29 | `DeepLinkFollowHelper` | `follow`, `followchannel`, `followtopic`, `myfollow` | `startFollowActivity`, `startFollowChannelActivity`, `startFollowTopicActivity`, `startMyFollowActivity` | `follow`, `myfollow` | — |
| 30 | `DeepLinkHomeHelper` | — | `startHomeActivity`, `startHomeOverSeaSelectActivity` | — | `des`, `to` |
| 31 | `DeepLinkHomePageHelper` | `personalpagehomeactivity` | `startHomePageActivity`, `startHomePageActivityForResult` | — | — |
| 32 | `DeepLinkHourReachSearchHelper` | — | `startChannelProductListActivity`, `startChannelSearchActivity`, `startHourReachProductListActivity`, `startWMSearchScanFallbackActivity` | — | — |
| 33 | `DeepLinkJShopCustomHelper` | — | `startJShopCustomDetailPage`, `startJShopCustomLabelPage`, `startJShopCustomMainPage`, `startJShopCustomPraisedDynamicPage` | — | — |
| 34 | `DeepLinkJShopHomeHelper` | — | — | — | `cateJSON`, `categoryId`, `categoryName`, `jumpBottomTab`, `jumpTab`, `keyword` |
| 35 | `DeepLinkLiveHelper` | `mylive`, `liveallfollow`, `jdlivelist`, `livenewpredict` | `jump2LivePredictPage`, `startFxLiveListActivity`, `startLiveAllFollowListActivity`, `startLivePredictActivity` | `ArticlePicPreview`, `ArticleContent` | — |
| 36 | `DeepLinkLocationAddressHelper` | — | `startLocationAddressActivity` | `location_address_activity` | — |
| 37 | `DeepLinkLoginHelper` | — | `isTopActivity`, `startBusinessRegisterActivity`, `startLoginActivity`, `startLoginActivityForResult` | `busregisteractivity`, `registeractivity` | `isDirectToRegister`, `isShowMoreBtn` |
| 38 | `DeepLinkMHelper` | — | `startWebActivity`, `startWebActivityForResult`, `startWebActivityFullScreen`, `startWebHalfSheetActivity` | `WebActivityLandscape` | `urlAction`, `urlParamMap` |
| 39 | `DeepLinkMemberCodeHelper` | `MemberCodeHome` | `startActivity`, `startActivityForResult` | — | — |
| 40 | `DeepLinkMessageCenterAIChattingHelper` | `messagecenter_aichatting` | `isFastClick`, `startMessageCenterAiChattingActivity` | — | — |
| 41 | `DeepLinkMessagePush` | — | `startMessageLockScreenActivity`, `startPushService` | `messagelockscreenactivity` | — |
| 42 | `DeepLinkMiaoShaHelper` | `miaoshaactivity`, `miaoshabannerinner`, `miaoshabrandcategoryinner`, `shangoubrandinner` | `startMiaoShaBanner`, `startMiaoShaBrand`, `startMiaoShaBrandCategoryInner`, `startMiaoShaBrandInner` | — | `productId`, `url` |
| 43 | `DeepLinkMiniPdHelper` | — | `startMiniPdActivity` | — | — |
| 44 | `DeepLinkMultiAddressHelper` | — | `startMultiAddressOrderActivity`, `startMultiAddressOrderActivityForResult` | — | — |
| 45 | `DeepLinkMyCouponHelper` | — | `isOpenNewCoupon`, `startFetchListActivity`, `startMyCouponActivity`, `startMyCouponActivityForResult` | `home.m.jd.com` | — |
| 46 | `DeepLinkMyStreetHelper` | `mystreetgenerecom`, `mystreetlikemore`, `mystreet`, `recommenddetail` | `jumpToGeneRecom`, `jumpToLikeMore`, `jumpToMyStreet`, `jumpToSimilar` | `mystreet` | `form`, `fromGeneId`, `hideTab`, `isGoToGene`, `sku`, `sku_id` |
| 47 | `DeepLinkMyWalletHelper` | — | `startDegrade`, `startMobikeMView`, `startMyWalletActivity`, `startMyWalletActivity2` | `myPlatformWallet`, `platformwalletnew` | `url` |
| 48 | `DeepLinkNewProductHelper` | — | `startNewProductActivity`, `startNewProductCoreActivity`, `startNewProductDropActivity`, `startNewProductHomeTabActivity` | — | `url` |
| 49 | `DeepLinkOrderCenterHelper` | `barragehistory`, `installtrace`, `logisticsdrawabletrack`, `logisticstracklayer` | `isCircuitEnable`, `isNeedCheckMapPluginInstall`, `jumpToDetailNativeRequest`, `jumpToLogisticsNativeRequest` | — | `com.360buy:navigationDisplayFlag`, `from`, `fromNotice`, `function`, `functionId`, `msgId` |
| 50 | `DeepLinkPayCodeHelper` | `jdpaycodeactivity` | `startPayCodeAcitivityForResult`, `startPayCodeActivity` | — | — |
| 51 | `DeepLinkPersonalCommonHelper` | `cardmanageractivity`, `minipdpagenew`, `moreentrancelistactivity`, `moregameinteractionactivity` | `startCardManagerActivity`, `startMoreEntranceListActivity`, `startMoreGameInteractionActivity`, `startNewUserManagerActivity` | `usersecondactivity` | — |
| 52 | `DeepLinkPersonalHelper` | `personaltoolsactivity` | `startPersonalChannelActivity`, `startPersonalMoreChannelActivity`, `startPersonalSearchChannelActivity`, `startPersonalToolsActivity` | — | — |
| 53 | `DeepLinkPoiPageHelper` | — | `startPoiPage` | — | — |
| 54 | `DeepLinkProductListHelper` | — | `isChannelToSearch`, `startCategoryProductList`, `startChannelProductListActivity`, `startChannelSearchActivity` | `so.m.jd.com` | `global_from_channel`, `hintword`, `isNoAnimation`, `realword`, `searchinfo` |
| 55 | `DeepLinkRankHelper` | `rankhomeactivity`, `rankinglistactivity`, `rankrecommendinnerpageactivity` | `startRankHotListActivity`, `startRankRecommendInnerPageActivity`, `startRankTopicActivity`, `startToRankCateIntermediate` | `coupon.m.jd.com` | `skuId`, `url` |
| 56 | `DeepLinkRankingListHelper` | — | `startRankingListHomeActivity` | — | `url` |
| 57 | `DeepLinkRateHelper` | `rateSuccess` | `startRateCenterPage` | — | — |
| 58 | `DeepLinkScanHelper` | `imageSearch`, `scanarcapture`, `scancapturenew` | `jumpToWaiMaiError`, `startARCapterActivity`, `startArCaptureActivity`, `startCaptureActivity` | `imageSearch` | `isFromOrderScan`, `isFromSam`, `position`, `source` |
| 59 | `DeepLinkSettingHelper` | `aboutkactivity`, `feedbackactivity`, `moresettingactivity`, `newfeedbackactivity` | `startAboutActivity`, `startFeedbackActivity`, `startNewFeedBackActivity`, `startPlatformFeedBackActivity` | `aboutkactivity`, `feedbackactivity` | — |
| 60 | `DeepLinkShareOrderHelper` | — | `startCommentPhotoActivity`, `startCommentSelectionActivity`, `startXJImageSliderActivity` | — | — |
| 61 | `DeepLinkSwitch` | — | — | — | — |
| 62 | `DeepLinkTTTMultiPageHelper` | `TTTMultiPageActivity` | `startTTTMultiPageActivity` | — | `url` |
| 63 | `DeepLinkTogetherSearchHelper` | — | `startTogetherSearchActivity` | — | — |
| 64 | `DeepLinkUserManagerHelper` | `usersecondactivity`, `cardlistactivity` | `startCardListActivity`, `startInnovationLabActivity`, `startUserSecondActivity` | `cardlistactivity`, `usersecondactivity` | — |
| 65 | `DeepLinkVideoAndImageHelper` | — | `openUnification`, `openUnificationForResult`, `startImageEditorActivity`, `startImageEditorActivityForResult` | `album_activity` | `tag` |
| 66 | `DeepLinkVoiceHelper` | `jdvoiceinputactivity` | `start`, `startVoiceInput` | — | `className` |
| 67 | `DeepLinkWidgetHelper` | `WidgetEditSettingActivity` | — | — | — |
| 68 | `DeeplinkJDPayGeneralFlowSdkHelper` | `jdpaygeneralflowactivity` | `startJDPayActivity`, `startJDPayActivityForResult` | — | — |
| 69 | `DeeplinkJDpayQuickPassSdkHelper` | `jdpayquickpassactivity` | `startJDPayActivity`, `startJDPayActivityForResult` | — | — |
| 70 | `DeeplinkJDpaySdkHelper` | `jdpayactivity` | `startJDPayActivity`, `startJDPayActivityForResult` | — | — |
| 71 | `DeeplinkProductDetailHelper` | `productdetail`, `productdetail_auth_huawei`, `productdetail_bigimage`, `productdetail_bigimagenew` | `isUsePlugin`, `startHmProductDetail`, `startPDGiftShoppingGreetingActivityForResult`, `startProductAuthHuaWei` | — | `content`, `id`, `isCanScrollTop`, `isPDPop`, `pdPageStartTime`, `popBusinessType` |
| 72 | `OpenAppPersonalMultiTabJumpHandler` | — | — | — | `routerEnd` |
| 73 | `VideoPlayerDeepLinkHelper` | `video_player_activity` | `startVideoPlayer`, `startVideoPlayerForLive` | — | `sku` |

总计：**73** 个 Helper。

## 三、关键路由（登录链路）

- `DeepLinkLoginHelper`（1335 行）：`HOST_LOGININ` / `HOST_SCAN_CODE_LOGIN_ACTIVITY` /
  `HOST_REGISTER_ACTIVITY` / `HOST_BUSINESS_REGISTER` 等 → `startLoginActivity` /
  `startRegisterActivity` / `startScanLoginActivity`；
- `DeepLinkCommonHelper`（455 行）：HOST_* 常量集中定义（about/web/…）；
- `DeepLinkConstant`：通用常量。

## 四、HOST 常量表（DeepLinkCommonHelper）

> 集中定义于 `DeepLinkCommonHelper`，供各 Helper 以 `jingdong://<host>` 跳转。

| # | 常量 | host |
|---|---|---|
| 1 | `HOST_ABOUT_ACTIVITY` | `aboutkactivity` |
| 2 | `HOST_ADDRESSLISTFOLD_ACTIVITY` | `addresslistfold` |
| 3 | `HOST_ADDRESSLIST_ACTIVITY` | `addresslist` |
| 4 | `HOST_AIRTICKET_FLIGHT_LIST_ACTIVITY` | `flightlistactivity` |
| 5 | `HOST_AIRTICKET_FLIGHT_ORDER_LIST_ACTIVITY` | `flightorderlistactivity` |
| 6 | `HOST_AIRTICKET_FLIGHT_SEARCH_ACTIVITY` | `flightsearchactivity` |
| 7 | `HOST_AIRTICKET_INT_FLIGHT_LIST_ACTIVITY` | `intflightlistactivity` |
| 8 | `HOST_BABEL_VIDEO_ACTIVITY` | `babelvideoactivity` |
| 9 | `HOST_BINDING_CARD_LIST_ACTIVITY` | `binding_card_list` |
| 10 | `HOST_BUYASKLIST_ACTIVITY` | `buyasklistactivity` |
| 11 | `HOST_CATEGORY_PRODUCT_LIST_ACTIVITY` | `categorylistpageactivity` |
| 12 | `HOST_CHANNELPRODUCTLIST_ACTIVITY` | `channelproductlistactivity` |
| 13 | `HOST_CHANNELSEARCH_ACTIVITY` | `channelsearchactivity` |
| 14 | `HOST_CHARGE_CITY_ACTIVITY` | `chargecityactivity` |
| 15 | `HOST_CHAT_BACKGROUND_SETTING_ACTIVITY` | `chat_background_setting_activity` |
| 16 | `HOST_COMMERCIALRULE_ACTIVITY` | `commercialruleactivity` |
| 17 | `HOST_COMPLETEORDER_ACTIVITY` | `completeorderactivity` |
| 18 | `HOST_COMPLETE_ORDER_ACTIVITY` | `completeorderactivity` |
| 19 | `HOST_COMPLETE_ORDER_LIST_ACTIVITY` | `completeOrderListActivity` |
| 20 | `HOST_COMPLETE_ORDER_LIST_FOLD_ACTIVITY` | `completeorderlistfoldactivity` |
| 21 | `HOST_CONVERGE_LIST` | `productlistConverge` |
| 22 | `HOST_COOIMAGE` | `cooimage` |
| 23 | `HOST_COUPONCENTER_ACTIVITY` | `couponcenter` |
| 24 | `HOST_CROSSCATEGORY_LIST` | `productlistCrossCategory` |
| 25 | `HOST_DOLPHIN_ACTIVITY` | `dolphinactivity` |
| 26 | `HOST_EDITNEWEASYBUYADDRESS_ACTIVITY` | `editneweasybuyaddress` |
| 27 | `HOST_EDITORDERADDRESSFOLD_ACTIVITY` | `editorderaddressfold` |
| 28 | `HOST_EDITORDERADDRESSLISTACT_ACTIVITY` | `editorderaddresslistAct` |
| 29 | `HOST_EDITORDERADDRESSLISTFLOOR_ACTIVITY` | `editorderaddresslistfloor` |
| 30 | `HOST_EDITORDERADDRESSLIST_ACTIVITY` | `editorderaddresslist` |
| 31 | `HOST_EDITORDERADDRESS_ACTIVITY` | `editorderaddress` |
| 32 | `HOST_ENJOYBUY_ACTIVITY` | `enjoybuymainactivity` |
| 33 | `HOST_ENJOYBUY_BRAND_ACTIVITY` | `enjoybuybrandactivity` |
| 34 | `HOST_EVALUATE_ACTIVITY` | `evaluateunite` |
| 35 | `HOST_EVALUATE_CENTER_MAIN` | `evaluatecentermain` |
| 36 | `HOST_EVALUATE_COMMENT_FLOOR` | `commentfloor` |
| 37 | `HOST_EVALUATE_COMMENT_INPUT` | `commentinput` |
| 38 | `HOST_EVALUATE_DETAIL_ACTIVITY` | `evaluatedetail` |
| 39 | `HOST_EVALUATE_RATE_CENTER` | `rateCenter` |
| 40 | `HOST_EVALUATE_SECOND_REPLY` | `commentsecondreply` |
| 41 | `HOST_EVALUATE_UGC_CONTENT` | `shareOrderUgcContent` |
| 42 | `HOST_FEEDBACK_ACTIVITY` | `feedbackactivity` |
| 43 | `HOST_FLIGHTSEARCH_ACTIVITY` | `flightsearchactivity` |
| 44 | `HOST_FLOAT_VIEW_ACTIVITY` | `floatviewactivity` |
| 45 | `HOST_FLOAT_VIEW_ACTIVITY_TASK` | `taskfloatviewhomeactivity` |
| 46 | `HOST_GAMECHARGEDETAIL_ACTIVITY` | `gamechargedetailAct` |
| 47 | `HOST_GAME_CHARGE_COUPON_ACTIVITY` | `gamechargecouponactivity` |
| 48 | `HOST_GIFT_POOL_ACTIVITY` | `giftpoolactivity` |
| 49 | `HOST_GIFT_SHOPPING_ACTIVITY` | `giftshoppingactivity` |
| 50 | `HOST_H5_VIDEO_PLAY_ACTIVITY` | `h5videoplayactivity` |
| 51 | `HOST_HOME_DEF_TAB_SELECT_ACTIVITY` | `homedeftabselectactivity` |
| 52 | `HOST_HOME_OVERSEA_SELECT_ACTIVITY` | `homeoverseaselectactivity` |
| 53 | `HOST_HOURREACHPRODUCTLIST_ACTIVITY` | `hourreachproductlistactivity` |
| 54 | `HOST_HOURSEARCH_ACTIVITY` | `hoursearchactivity` |
| 55 | `HOST_HYBIRD_ACTIVITY` | `hybirdactivity` |
| 56 | `HOST_IDCARDUPLOAD_ACTIVITY` | `idcarduploadactivity` |
| 57 | `HOST_IMAGE_ACTIVITY` | `imageactivity` |
| 58 | `HOST_INTELLIGENT_ASSISTANT` | `intelligent_assistant` |
| 59 | `HOST_INTELLIGENT_ASSISTANT_CHAT_TIMBRE` | `intelligent_assistant_chat_timbre` |
| 60 | `HOST_INTELLIGENT_ASSISTANT_LOGIN_GUIDE_PAGE` | `intelligent_assistant_login_guide_page` |
| 61 | `HOST_INTELLIGENT_ASSISTANT_MALL` | `intelligent_assistant_mall` |
| 62 | `HOST_INTELLIGENT_ASSISTANT_NICKNAME_MODIFICATION` | `intelligent_assistant_nickname_modification` |
| 63 | `HOST_INTELLIGENT_ASSISTANT_SETTING` | `intelligent_assistant_setting` |
| 64 | `HOST_INTELLIGENT_ASSISTANT_SKILL_INTRODUCTION` | `intelligent_assistant_skill_introduction` |
| 65 | `HOST_INTELLIGENT_ASSISTANT_VOICE_REPORT_CONTROL` | `intelligent_assistant_voice_report_control` |
| 66 | `HOST_JDGAME_ACTIVITY` | `jdgameactivity` |
| 67 | `HOST_JDMOBILE_CHANNEL_ACTIVITY` | `jdmobilechannel` |
| 68 | `HOST_JD_COMMON_DYNAMIC_ACTIVITY` | `dynamiccommonactivity` |
| 69 | `HOST_JD_READ_ACTIVITY` | `jdread` |
| 70 | `HOST_JD_TASK_CLEAR_ACTIVITY` | `jdtaskclearactivity` |
| 71 | `HOST_JD_TO_MOBIKE` | `jdToMobike` |
| 72 | `HOST_JSHOP_ACTIVITY_ACTIVITY` | `jshopActivity` |
| 73 | `HOST_JSHOP_COUPONS_LIST_ACTIVITY` | `jshopcouponslist` |
| 74 | `HOST_JSHOP_DYNAMIC_ACTIVITY` | `jshopdynamic` |
| 75 | `HOST_JSHOP_DYNAMIC_ACTIVITY_ORIGIN` | `jshopdynamic_origin` |
| 76 | `HOST_JSHOP_DYNAMIC_DETAIL` | `jshopdynamicdetail` |
| 77 | `HOST_JSHOP_DYNAMIC_MORE_PRODUCTS_ACTIVITY` | `jshopdynamicmoreproducts` |
| 78 | `HOST_JSHOP_DYNAMIC_SET_ACTIVITY` | `jshopdynamicsetactivity` |
| 79 | `HOST_JSHOP_DYNA_FRAGMENT_ACTIVITY` | `jshopdynafragmentact` |
| 80 | `HOST_JSHOP_LABEL_ACTIVITY` | `jshoplabelactivity` |
| 81 | `HOST_JSHOP_MEMBER_ACTIVITY` | `jshopmemberactivity` |
| 82 | `HOST_JSHOP_MEMBER_ACTIVITY_ORIGIN` | `jshopmemberactivity_origin` |
| 83 | `HOST_JSHOP_NEW_ACTIVITY` | `jshopnew` |
| 84 | `HOST_JSHOP_NEW_ACTIVITY_ORIGIN` | `jshopnew_origin` |
| 85 | `HOST_JSHOP_NOPAYPIN_ACTIVITY` | `jshopnopaypinactivity` |
| 86 | `HOST_JSHOP_PRAISED_DYNAMIC_ACTIVITY` | `jshoppraisedynamicactivity` |
| 87 | `HOST_JSHOP_PRODUCTLIST_ACTIVITY` | `jshopproductlist` |
| 88 | `HOST_JSHOP_PRODUCTLIST_ACTIVITY_ORIGIN` | `jshopproductlist_origin` |
| 89 | `HOST_JSHOP_PROMOTION_ACTIVITY` | `jshoppromotion` |
| 90 | `HOST_JSHOP_PROMOTION_ACTIVITY_ORIGIN` | `jshoppromotion_origin` |
| 91 | `HOST_JSHOP_RECOMMEND_PRODUCT_LIST` | `jshoprecommendproductlist` |
| 92 | `HOST_JSHOP_SEARCH_ACTIVITY` | `jshopsearchactivity` |
| 93 | `HOST_JSHOP_SEARCH_WORD_ACTIVITY` | `jshopsearchword` |
| 94 | `HOST_JSHOP_SIGNUP_ACTIVITY` | `jshopsignup` |
| 95 | `HOST_JSHOP_TAKE_COUPON_ACTIVITY` | `jshoptakecoupon` |
| 96 | `HOST_JSHOP_TOPICWARE_ACTIVITY` | `jshoptopicware` |
| 97 | `HOST_JSHOP_TOPICWARE_ACTIVITY_ORIGIN` | `jshoptopicware_origin` |
| 98 | `HOST_LOGININ` | `loginin` |
| 99 | `HOST_MAINSHOP` | `mainshop` |
| 100 | `HOST_MAINSHOP_ORIGIN` | `mainshop_origin` |
| 101 | `HOST_MARKET_HISTORY_ACTIVITY` | `markethistory` |
| 102 | `HOST_MESSAGE_CENTER_ACTIVITY` | `messagecenter_activity` |
| 103 | `HOST_MESSAGE_CENTER_SECOND_ACTIVITY` | `messagecenteraccountactivity` |
| 104 | `HOST_MESSAGE_CENTER_SETTING_ACTIVITY` | `messagecentersettingactivity` |
| 105 | `HOST_MESSAGE_CENTER_SHIELD_ACTIVITY` | `messagecentershieldsubscriptionnumberactivity` |
| 106 | `HOST_MIAOSHA_ACTIVITY` | `miaoshaactivity` |
| 107 | `HOST_MIAOSHA_BANNER_ACTIVITY` | `miaoshabannerinner` |
| 108 | `HOST_MIAOSHA_BRANDINNER_ACTIVITY` | `miaoshabrandinner` |
| 109 | `HOST_MIAOSHA_CATEGORY_ACTIVITY` | `miaoshacategory` |
| 110 | `HOST_MIAOSHA_LIANGFAN_INNER_ACTIVITY` | `liangfaninner` |
| 111 | `HOST_MIAOSHA_LIVE_PREDICT_ACTIVITY` | `miaoshalivepredict` |
| 112 | `HOST_MIAOSHA_MYCONCERN_ACTIVITY` | `miaoshamyconcern` |
| 113 | `HOST_MORESETTING_ACTIVITY` | `moresettingactivity` |
| 114 | `HOST_MOVIE_ACTIVITY` | `movieactivity` |
| 115 | `HOST_MULTISELLER_ACTIVITY` | `multiselleractivity` |
| 116 | `HOST_MULTI_ADDRESS_ORDER_ACTIVITY` | `multiaddressorder` |
| 117 | `HOST_MULTI_ADDRESS_ORDER_FOLD_ACTIVITY` | `multiaddressorderfold` |
| 118 | `HOST_MYCOUPON_ACTIVITY` | `my_coupon_activity` |
| 119 | `HOST_MY_COUPON_FETCH_LIST_ACTIVITY` | `my_coupon_fetch_list_activity` |
| 120 | `HOST_MY_GIFT_CARD_ACTIVITY` | `mygiftcardactivity` |
| 121 | `HOST_MY_MESSAGE_BOX_ACTIVITY` | `mymessagebox` |
| 122 | `HOST_MY_WALLET_ACTIVITY` | `mywalletactivity` |
| 123 | `HOST_MY_WALLET_ACTIVITY_PLATFORM` | `myPlatformWallet` |
| 124 | `HOST_MY_WALLET_ACTIVITY_PLATFORM_NEW` | `platformwalletnew` |
| 125 | `HOST_NETWORK_DIAGNOSE_ACTIVITY` | `networkdiagnoseactivity` |
| 126 | `HOST_NEWEASYBUYADDRESSLIST_ACTIVITY` | `neweasyaddresslist` |
| 127 | `HOST_NEWFILLORDER_ACTIVITY` | `newfillorderactivity` |
| 128 | `HOST_NEWFILLORDER_FOLD_ACTIVITY` | `newfillorderfoldactivity` |
| 129 | `HOST_NEW_CATEGORY_ACTIVITY` | `newcategoryactivity` |
| 130 | `HOST_NEW_FEEDBACK_ACTIVITY` | `newfeedbackactivity` |
| 131 | `HOST_ONEBOXLIST_ACTIVITY` | `oneboxlistactivity` |
| 132 | `HOST_PHONECHARGEFLOWLIST_ACTIVITY` | `phonechargeflowlistAct` |
| 133 | `HOST_PHONECHARGEFLOWORDERDETAIL_ACTIVITY` | `phonechargefloworderdetailAct` |
| 134 | `HOST_PHONECHARGEORDERDETAIL_ACTIVITY` | `phonechargeorderdetailAct` |
| 135 | `HOST_PHONECHARGEORDERLIST_ACTIVITY` | `phonechargeorderlistAct` |
| 136 | `HOST_PHONECHARGE_ACTIVITY` | `chargeactivity` |
| 137 | `HOST_PLATFORM_FEEDBACK_ACTIVITY` | `platformfeedbackactivity` |
| 138 | `HOST_POPUPNEWFILLORDER_ACTIVITY` | `popupnewfillorderactivity` |
| 139 | `HOST_POPUPNEWFILLORDER_FOLD_ACTIVITY` | `popupnewfillorderfoldactivity` |
| 140 | `HOST_POPUP_ADDRESSLISTFOLD_ACTIVITY` | `popupaddresslistfold` |
| 141 | `HOST_POPUP_ADDRESSLIST_ACTIVITY` | `popupaddresslist` |
| 142 | `HOST_POPUP_EDITORDERADDRESS_ACTIVITY` | `popupeditorderaddress` |
| 143 | `HOST_PRIVACY_POLICY_PAGE` | `privacypolicypage` |
| 144 | `HOST_PRODUCT_LIST` | `productlist` |
| 145 | `HOST_PURCHASE_LIST` | `productlistPurchase` |
| 146 | `HOST_PURCHASE_V2_LIST` | `productlistPurchaseV2` |
| 147 | `HOST_QBGAMEORDERLIST_ACTIVITY` | `qbgameorderlistAct` |
| 148 | `HOST_QB_CHARGE_ACTIVITY` | `qbchargeactivity` |
| 149 | `HOST_RANK_CATE_INTER` | `rankCateIntermediateActivity` |
| 150 | `HOST_SCAN_CODE_LOGIN_ACTIVITY` | `scancodeloginactivity` |
| 151 | `HOST_SEARCHSHOP_LIST_ORIGIN` | `jshopsearchlistactivity_origin` |
| 152 | `HOST_SEARCH_ACTIVITY` | `serachactivity` |
| 153 | `HOST_SEARCH_SCAN_RESULT_PAGE` | `scanResultPage` |
| 154 | `HOST_SELFPICKMAP_ACTIVITY` | `selfpickmapactivity` |
| 155 | `HOST_SERVICE_TERRAIN` | `serviceTerrain` |
| 156 | `HOST_SET_TEXT_SCALE_MODE_PAGE` | `settextscalemodeactivity` |
| 157 | `HOST_SET_TEXT_SCALE_MODE_TN_PAGE` | `settextscalemodetnactivity` |
| 158 | `HOST_SHARE_ORDER_COMMENT_LIST` | `commentlist` |
| 159 | `HOST_SHARE_ORDER_COMMENT_PHOTO` | `commentphoto` |
| 160 | `HOST_SHARE_ORDER_COMMENT_SELECTION` | `commentselection` |
| 161 | `HOST_SHARE_ORDER_REPORT_DETAIL` | `CommentReportDetail` |
| 162 | `HOST_SHARE_ORDER_XJ_IMAGE_SLIDER` | `ImageSlider` |
| 163 | `HOST_SHOPPINGCART` | `shoppingcart` |
| 164 | `HOST_TOGETHERSEARCHACTIVITY` | `togethersearchactivity` |
| 165 | `HOST_USER_MANAGER_ID_CARD_LIST_ACTIVITY` | `cardlistactivity` |
| 166 | `HOST_VIDEOLIVEROOM_ACTIVITY` | `videoliveroom` |
| 167 | `HOST_VOICESEARCH_ACTIVITY` | `voicesearchactivity` |
| 168 | `HOST_WEBACTIVITY` | `webactivity` |
| 169 | `HOST_WMSEARCHSCANFALLBACK_ACTIVITY` | `wmsearchscanfallbackactivity` |
| 170 | `HOST_WORTHBUYAUTHOR_ACTIVITY` | `worthbuyauthor` |
| 171 | `HOST_YCT_NFC_ACTIVITY` | `nfcactivity` |

总计：**171** 个 HOST 常量。
