package com.jingdong.common.deeplinkhelper.imhelper.session;

import java.util.HashMap;

/**
 * 逆向注释：`com/jingdong/common/deeplinkhelper/imhelper/session/DDMessageType.java`
 *
 * <p>模块：即时通讯深度链接。结构保留 + 中文头注释；方法名保持原样，便于与 smali/反编译对照。
 *
 * <p>公开字段（前 12）：`LOCAL_MSG_EVENTBUS_KEY`、`LOCAL_MSG_INPUT_CHANGED`、`LOCAL_MSG_KEY`、`LOCAL_MSG_RESTART_VALUE`、`LOCAL_MSG_TIMEOUT_VALUE`、`MESSAGE_CHAT`、`MESSAGE_CHAT_FRAME`、`MESSAGE_DOWN_ACK`、`MESSAGE_DOWN_ACTIVITY_NOTICE`、`MESSAGE_DOWN_ANSWER`、`MESSAGE_DOWN_AUTH`、`MESSAGE_DOWN_CHATERROR`。
 *
 *
 * <p>可读化说明：本文件为**结构注释版**（结构保留 + 中文头注释）。
 */
public class DDMessageType {
    public static String LOCAL_MSG_EVENTBUS_KEY = null;
    public static String LOCAL_MSG_INPUT_CHANGED = null;
    public static String LOCAL_MSG_KEY = null;
    public static String LOCAL_MSG_RESTART_VALUE = null;
    public static String LOCAL_MSG_TIMEOUT_VALUE = null;
    public static final String MESSAGE_CHAT = "chat_message";
    public static final String MESSAGE_CHAT_FRAME = "chat_message_frame";
    public static final String MESSAGE_DOWN_ACK = "ack";
    public static final String MESSAGE_DOWN_ACTIVITY_NOTICE = "activity_notice";
    public static final String MESSAGE_DOWN_ANSWER = "chat_message";
    public static final String MESSAGE_DOWN_AUTH = "auth_result";
    public static final String MESSAGE_DOWN_CHATERROR = "server_msg";
    public static final String MESSAGE_DOWN_CHAT_GUIDE = "chat_guide";
    public static final String MESSAGE_DOWN_CHAT_INVITE_EVALUATE = "chat_invite_evaluate";
    public static final String MESSAGE_DOWN_CHAT_MESSAGE_RESULT = "chat_message_result";
    public static final String MESSAGE_DOWN_CHAT_TRANSFER_NOTICE = "chat_transfer_notice";
    public static final String MESSAGE_DOWN_DESTROY_MESSAGES = "destroy_messages";
    public static final String MESSAGE_DOWN_EVALUATE = "chat_evaluate";
    public static final String MESSAGE_DOWN_FAILURE = "failure";
    public static final String MESSAGE_DOWN_GET_CARD = "get_card";
    public static final String MESSAGE_DOWN_GET_CHAT_INFO = "get_chat_info";
    public static final String MESSAGE_DOWN_HEARTBEAT = "client_heartbeat";
    public static final String MESSAGE_DOWN_INVESTIGATE_REQUEST = "chat_get_investigate_question";
    public static final String MESSAGE_DOWN_INVESTIGATE_SUBMIT = "chat_submit_investigate_question";
    public static final String MESSAGE_DOWN_PULL_MSG_READ_RESULT = "pull_msg_read_result";
    public static final String MESSAGE_DOWN_PULL_RESULT = "pull_result";
    public static final String MESSAGE_DOWN_READ_ACK = "msg_read_ack";
    public static final String MESSAGE_DOWN_SESSION_CLOSE = "chat_session_close";
    public static final String MESSAGE_DOWN_SESSION_OPEN = "chat_session_open";
    public static final String MESSAGE_DOWN_SYSTEM_INFO = "sys_msg";
    public static final String MESSAGE_EVENT = "event_message";
    public static final String MESSAGE_GROUP_ADMIN_SET = "group_admin_set";
    public static final String MESSAGE_GROUP_DELETE = "group_delete";
    public static final String MESSAGE_GROUP_GET = "group_get";
    public static final String MESSAGE_GROUP_GET_RESULT = "group_get_result";
    public static final String MESSAGE_GROUP_MEMBER_DELETE = "group_member_delete";
    public static final String MESSAGE_GROUP_MEMBER_IN = "group_member_in";
    public static final String MESSAGE_GROUP_OUT = "group_out";
    public static final String MESSAGE_GROUP_SET = "group_set";
    public static final int MESSAGE_GROUP_SET_CREATE_GROUP = 1;
    public static final int MESSAGE_GROUP_SET_FILED_AVATAR = 512;
    public static final int MESSAGE_GROUP_SET_FILED_NAME = 16;
    public static final int MESSAGE_GROUP_SET_FILED_NOTICE = 128;
    public static final String MESSAGE_REVOKE_MESSAGE = "revoke_message";
    public static final String MESSAGE_UP_AUTH = "auth";
    public static final String MESSAGE_UP_CONFIRM = "msg_receive_ack";
    public static final String MESSAGE_UP_CUSTOMER_LEAVE = "chat_customer_leave";
    public static final String MESSAGE_UP_DELETE_ALL_MSG = "del_session";
    public static final String MESSAGE_UP_DELETE_MSG = "del_message";
    public static final String MESSAGE_UP_EVALUATE = "chat_evaluate";
    public static final String MESSAGE_UP_GET_CARD = "get_card";
    public static final String MESSAGE_UP_GET_CHAT_INFO = "get_chat_info";
    public static final String MESSAGE_UP_HEARTBEAT = "client_heartbeat";
    public static final String MESSAGE_UP_INVESTIGATE_REQUEST = "chat_get_investigate_question";
    public static final String MESSAGE_UP_INVESTIGATE_SUBMIT = "chat_submit_investigate_question";
    public static final String MESSAGE_UP_LINE_UP = "lineup";
    public static final String MESSAGE_UP_OFFINE = "out";
    public static final String MESSAGE_UP_PULL = "pull";
    public static final String MESSAGE_UP_PULL_MSG_READ = "pull_msg_read";
    public static final String MESSAGE_UP_READ_ALL_ACK = "read_all_msg";
    public static final String MESSAGE_UP_READ_VENDER_MSG = "read_vender_msg";
    public static final String MESSAGE_UP_SEND_READ_STATE = "msg_read_ack";
    public static HashMap<String, Class<? extends DDBaseMsg>> msgDownTypeClsMap;

    static {
        HashMap<String, Class<? extends DDBaseMsg>> map = new HashMap<>();
        msgDownTypeClsMap = map;
        map.put("chat_message", TcpDownChatMsg.class);
        msgDownTypeClsMap.put(MESSAGE_CHAT_FRAME, TcpDownChatMsg.class);
        msgDownTypeClsMap.put("msg_read_ack", TcpDownSendMsgReadAck.class);
        msgDownTypeClsMap.put(MESSAGE_GROUP_DELETE, DDGroupSystemDownMsg.class);
        msgDownTypeClsMap.put(MESSAGE_GROUP_SET, DDGroupSystemDownMsg.class);
        msgDownTypeClsMap.put(MESSAGE_GROUP_MEMBER_IN, DDGroupSystemDownMsg.class);
        msgDownTypeClsMap.put(MESSAGE_GROUP_MEMBER_DELETE, DDGroupSystemDownMsg.class);
        msgDownTypeClsMap.put(MESSAGE_GROUP_ADMIN_SET, DDGroupSystemDownMsg.class);
        msgDownTypeClsMap.put(MESSAGE_GROUP_OUT, DDGroupSystemDownMsg.class);
        msgDownTypeClsMap.put(MESSAGE_GROUP_GET_RESULT, DDGroupSystemDownMsg.class);
        msgDownTypeClsMap.put(MESSAGE_DOWN_PULL_MSG_READ_RESULT, TcpDownChatMsg.class);
        msgDownTypeClsMap.put(MESSAGE_REVOKE_MESSAGE, TcpDownChatMsg.class);
        LOCAL_MSG_TIMEOUT_VALUE = "timeout_msg";
        LOCAL_MSG_EVENTBUS_KEY = "event_msg";
        LOCAL_MSG_KEY = "tcp_packet";
        LOCAL_MSG_RESTART_VALUE = "restart_server";
        LOCAL_MSG_INPUT_CHANGED = "input_change";
    }
}
