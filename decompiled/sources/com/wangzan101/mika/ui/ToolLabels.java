package com.wangzan101.mika.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.cap.wechat.WechatOwnerCapability;
import com.wangzan101.mika.core.tool.LegacyNames;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.ToolInfo;
import com.wangzan101.mika.i18n.UiTextKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolLabels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/ui/ToolLabels;", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "legacy", "Lcom/wangzan101/mika/core/tool/LegacyNames;", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolIndex;Lcom/wangzan101/mika/core/tool/LegacyNames;)V", "label", "", "tool", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolLabels {
    private final LegacyNames legacy;
    private final ToolIndex tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Map<String, Integer> TOOL_LABELS = MapsKt.mapOf(TuplesKt.to("短信验证码登录", Integer.valueOf(R.string.sms_login_tool)), TuplesKt.to("查看已装的 App", Integer.valueOf(R.string.tool_list_apps)), TuplesKt.to("打开 App", Integer.valueOf(R.string.tool_open_app)), TuplesKt.to("分享文字到 App", Integer.valueOf(R.string.tool_share_text)), TuplesKt.to("分享音频到 App", Integer.valueOf(R.string.tool_share_audio)), TuplesKt.to("分享图片到 App", Integer.valueOf(R.string.tool_share_image)), TuplesKt.to("生成语音", Integer.valueOf(R.string.tool_audio_generate)), TuplesKt.to("保存音频", Integer.valueOf(R.string.tool_audio_save)), TuplesKt.to("转写音频", Integer.valueOf(R.string.tool_audio_transcribe)), TuplesKt.to("说话", Integer.valueOf(R.string.tool_speak)), TuplesKt.to("设闹钟", Integer.valueOf(R.string.tool_set_alarm)), TuplesKt.to("设计时器", Integer.valueOf(R.string.tool_set_timer)), TuplesKt.to("查看闹钟", Integer.valueOf(R.string.tool_show_alarms)), TuplesKt.to("添加日程", Integer.valueOf(R.string.tool_add_calendar_event)), TuplesKt.to("批量添加日程", Integer.valueOf(R.string.tool_calendar_bulk_insert)), TuplesKt.to("拨滚轮", Integer.valueOf(R.string.tool_set_wheel)), TuplesKt.to("滚动查找", Integer.valueOf(R.string.tool_scroll_find)), TuplesKt.to("等待界面条件", Integer.valueOf(R.string.tool_wait_condition)), TuplesKt.to("等待界面事件", Integer.valueOf(R.string.tool_wait_event)), TuplesKt.to("提取界面数据", Integer.valueOf(R.string.tool_extract)), TuplesKt.to("检查弹窗", Integer.valueOf(R.string.tool_check_dialog)), TuplesKt.to("多点手势", Integer.valueOf(R.string.tool_gesture)), TuplesKt.to("系统命令", Integer.valueOf(R.string.tool_shell)), TuplesKt.to("root 命令", Integer.valueOf(R.string.tool_root)), TuplesKt.to("通话状态", Integer.valueOf(R.string.calls_tool_state)), TuplesKt.to("拨打电话", Integer.valueOf(R.string.calls_tool_dial)), TuplesKt.to("AI 接听", Integer.valueOf(R.string.calls_answer)), TuplesKt.to("挂断电话", Integer.valueOf(R.string.calls_tool_hangup)), TuplesKt.to("人工接管", Integer.valueOf(R.string.calls_takeover)), TuplesKt.to("查找界面控件", Integer.valueOf(R.string.tool_find_element)), TuplesKt.to("采集多屏内容", Integer.valueOf(R.string.tool_collect)), TuplesKt.to("连续操作手机", Integer.valueOf(R.string.tool_phone_run)), TuplesKt.to("查看设备文件", Integer.valueOf(R.string.tool_list_device_files)), TuplesKt.to("搜索设备文件", Integer.valueOf(R.string.tool_search_device_files)), TuplesKt.to("复制设备文件", Integer.valueOf(R.string.tool_copy_device_file)), TuplesKt.to("处理文件", Integer.valueOf(R.string.tool_process_files)), TuplesKt.to("运行自带脚本", Integer.valueOf(R.string.tool_run_script)), TuplesKt.to("读文件", Integer.valueOf(R.string.tool_read_file)), TuplesKt.to("看图", Integer.valueOf(R.string.tool_view_image)), TuplesKt.to("写文件", Integer.valueOf(R.string.tool_write_file)), TuplesKt.to("搜索文件", Integer.valueOf(R.string.tool_search_files)), TuplesKt.to("导出文件", Integer.valueOf(R.string.tool_export_file)), TuplesKt.to("查看授权文件夹", Integer.valueOf(R.string.tool_list_folder_files)), TuplesKt.to("生成图片", Integer.valueOf(R.string.tool_image_generate)), TuplesKt.to("修改图片", Integer.valueOf(R.string.tool_image_edit)), TuplesKt.to("保存图片", Integer.valueOf(R.string.tool_image_save)), TuplesKt.to("打开网页", Integer.valueOf(R.string.tool_open_page)), TuplesKt.to("搜索网页", Integer.valueOf(R.string.web_search_action)), TuplesKt.to("切换网页标签", Integer.valueOf(R.string.tool_switch_tab)), TuplesKt.to("切换网页版本", Integer.valueOf(R.string.tool_switch_version)), TuplesKt.to("保持网页开着", Integer.valueOf(R.string.tool_keep_page)), TuplesKt.to("定下 App 做完后留着还是关掉", Integer.valueOf(R.string.tool_app_after_task)), TuplesKt.to("读网页", Integer.valueOf(R.string.tool_read_page)), TuplesKt.to("查看下载", Integer.valueOf(R.string.tool_downloads)), TuplesKt.to("查看网页收到的数据", Integer.valueOf(R.string.tool_network)), TuplesKt.to("等网页变化", Integer.valueOf(R.string.tool_wait_page)), TuplesKt.to("读取网页数据", Integer.valueOf(R.string.tool_read_script)), TuplesKt.to("运行站点命令", Integer.valueOf(R.string.tool_site_command)), TuplesKt.to("上传文件", Integer.valueOf(R.string.tool_upload)), TuplesKt.to("遇到障碍", Integer.valueOf(R.string.tool_obstacle)), TuplesKt.to("查找 App/网站知识", Integer.valueOf(R.string.tool_find_knowledge)), TuplesKt.to("查找技能", Integer.valueOf(R.string.tool_find_skill)), TuplesKt.to("查看 App/网站知识", Integer.valueOf(R.string.tool_read_knowledge)), TuplesKt.to("查看技能", Integer.valueOf(R.string.tool_read_skill)), TuplesKt.to("保存技能", Integer.valueOf(R.string.tool_save_skill)), TuplesKt.to("查找记忆", Integer.valueOf(R.string.tool_memory_search)), TuplesKt.to("写入记忆", Integer.valueOf(R.string.tool_memory_save)), TuplesKt.to("修改记忆", Integer.valueOf(R.string.tool_memory_edit)), TuplesKt.to("查看设置", Integer.valueOf(R.string.tool_list_settings)), TuplesKt.to("改设置", Integer.valueOf(R.string.tool_set_setting)), TuplesKt.to("查看自身状态", Integer.valueOf(R.string.tool_mika_status)), TuplesKt.to("Open Saux Screen", Integer.valueOf(R.string.tool_mika_open_screen)), TuplesKt.to("打开文件", Integer.valueOf(R.string.tool_mika_open_file)), TuplesKt.to("发通知", Integer.valueOf(R.string.tool_mika_notify)), TuplesKt.to("复制文字", Integer.valueOf(R.string.tool_mika_copy)), TuplesKt.to("在浏览器里打开", Integer.valueOf(R.string.tool_mika_open_in_browser)), TuplesKt.to("在浏览器里搜索", Integer.valueOf(R.string.tool_mika_search_in_browser)), TuplesKt.to("查看网站登录", Integer.valueOf(R.string.tool_mika_sites)), TuplesKt.to("查看正在看的网页", Integer.valueOf(R.string.tool_mika_user_page)), TuplesKt.to("请你登录网站", Integer.valueOf(R.string.tool_mika_login_site)), TuplesKt.to("核对登录", Integer.valueOf(R.string.tool_mika_confirm_login)), TuplesKt.to("常用网站", Integer.valueOf(R.string.tool_mika_favorites)), TuplesKt.to("说明没办成的原因", Integer.valueOf(R.string.tool_explain_failure)), TuplesKt.to("问你一个问题", Integer.valueOf(R.string.tool_ask_user)), TuplesKt.to("请你接手", Integer.valueOf(R.string.tool_takeover)), TuplesKt.to("请你同意", Integer.valueOf(R.string.tool_confirm)), TuplesKt.to("等待", Integer.valueOf(R.string.tool_wait)), TuplesKt.to("检查屏幕", Integer.valueOf(R.string.tool_diagnose)), TuplesKt.to("返回", Integer.valueOf(R.string.tool_back)), TuplesKt.to("按键", Integer.valueOf(R.string.tool_press_key)), TuplesKt.to("看屏幕", Integer.valueOf(R.string.tool_observe)), TuplesKt.to("读取界面元素", Integer.valueOf(R.string.tool_list_elements)), TuplesKt.to("截图", Integer.valueOf(R.string.tool_screenshot)), TuplesKt.to("滚动", Integer.valueOf(R.string.tool_scroll)), TuplesKt.to("滑动", Integer.valueOf(R.string.tool_swipe)), TuplesKt.to("点击", Integer.valueOf(R.string.tool_tap)), TuplesKt.to("输入文字", Integer.valueOf(R.string.tool_type)), TuplesKt.to("清空输入框", Integer.valueOf(R.string.tool_clear)), TuplesKt.to(WechatOwnerCapability.SEND_OWNER, Integer.valueOf(R.string.tool_wechat_owner)));

    public ToolLabels(ToolIndex tools, LegacyNames legacy) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(legacy, "legacy");
        this.tools = tools;
        this.legacy = legacy;
    }

    public /* synthetic */ ToolLabels(ToolIndex toolIndex, LegacyNames legacyNames, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolIndex, (i & 2) != 0 ? TaskToolsKt.legacyNames() : legacyNames);
    }

    public final String label(String tool) {
        String strTr;
        String label;
        Intrinsics.checkNotNullParameter(tool, "tool");
        ToolInfo toolInfo = this.tools.get(tool);
        if (toolInfo == null) {
            String strResolve$default = LegacyNames.resolve$default(this.legacy, tool, null, 2, null);
            toolInfo = strResolve$default != null ? this.tools.get(strResolve$default) : null;
        }
        if (toolInfo != null && (label = toolInfo.getLabel()) != null) {
            tool = label;
        }
        Integer num = TOOL_LABELS.get(tool);
        return (num == null || (strTr = UiTextKt.tr(num.intValue(), new Object[0])) == null) ? tool : strTr;
    }

    /* JADX INFO: compiled from: ToolLabels.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/ui/ToolLabels$Companion;", "", "<init>", "()V", "TOOL_LABELS", "", "", "", "getTOOL_LABELS", "()Ljava/util/Map;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<String, Integer> getTOOL_LABELS() {
            return ToolLabels.TOOL_LABELS;
        }
    }
}
