package com.wangzan101.mika.core.learn.teach;

import com.wangzan101.mika.core.learn.memory.SensitiveFilter;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n\u001a\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002\u001a\u001e\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0002\u001a\u0014\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0002\u001a\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018\u001a\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002\u001a\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"TEACH_MAIN_DISPLAY", "", "MAX_STEPS", "CLICK_DEDUP_MS", "", "SCROLL_MERGE_MS", "TYPE_MERGE_MS", "WINDOW_MERGE_MS", "GENERIC_CLASS", "", "", "teachGoalAccepted", "", TaskService.EXTRA_GOAL, "cleanNote", "Lcom/wangzan101/mika/core/learn/teach/Note;", "raw", "keep", "value", "secret", "specificClass", "className", "teachLine", "step", "Lcom/wangzan101/mika/core/learn/teach/TeachStep;", "plain", "s", "yaml", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TeachKt {
    private static final long CLICK_DEDUP_MS = 400;
    private static final Set<String> GENERIC_CLASS = SetsKt.setOf((Object[]) new String[]{"FrameLayout", "LinearLayout", "RelativeLayout", "View", "ViewGroup", "DecorView", "PopupDecorView"});
    private static final int MAX_STEPS = 24;
    private static final long SCROLL_MERGE_MS = 1000;
    public static final int TEACH_MAIN_DISPLAY = 0;
    private static final long TYPE_MERGE_MS = 2000;
    private static final long WINDOW_MERGE_MS = 800;

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TeachKind.values().length];
            try {
                iArr[TeachKind.Click.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TeachKind.LongClick.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TeachKind.Type.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TeachKind.Scroll.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TeachKind.Window.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean teachGoalAccepted(String goal) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        String string = StringsKt.trim((CharSequence) goal).toString();
        return string.length() > 0 && string.length() <= 200 && SensitiveFilter.INSTANCE.hit(string) == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Note cleanNote(String str) {
        String string;
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return SensitiveFilter.INSTANCE.hit(string) != null ? Note.Secret.INSTANCE : new Note.Ok(StringsKt.take(string, 200));
            }
        }
        return new Note.Ok(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String keep(String str, String str2) {
        String string;
        String strReplace$default;
        String strTake;
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null && (strReplace$default = StringsKt.replace$default(string, '\n', ' ', false, 4, (Object) null)) != null && (strTake = StringsKt.take(strReplace$default, 80)) != null) {
            if (strTake.length() <= 0) {
                strTake = null;
            }
            if (strTake != null) {
                if ((str2 == null || str2.length() < 4 || !StringsKt.contains$default((CharSequence) strTake, (CharSequence) str2, false, 2, (Object) null)) && SensitiveFilter.INSTANCE.hit(strTake) == null) {
                    return strTake;
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String specificClass(String str) {
        String strSubstringAfterLast$default;
        if (str != null && (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str, '.', (String) null, 2, (Object) null)) != null) {
            if (strSubstringAfterLast$default.length() <= 0) {
                strSubstringAfterLast$default = null;
            }
            if (strSubstringAfterLast$default == null || GENERIC_CLASS.contains(strSubstringAfterLast$default)) {
                return null;
            }
            return strSubstringAfterLast$default;
        }
        return null;
    }

    public static final String teachLine(TeachStep step) {
        String str;
        Intrinsics.checkNotNullParameter(step, "step");
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{step.getWindow(), step.getPackageName()}), " · ", null, null, 0, null, null, 62, null);
        if (StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = "未知界面";
        }
        String packageName = strJoinToString$default;
        String nodeName = step.getNodeName();
        if (nodeName == null) {
            nodeName = step.getViewId();
        }
        int i = WhenMappings.$EnumSwitchMapping$0[step.getKind().ordinal()];
        if (i == 1) {
            str = nodeName != null ? "点了「" + nodeName + "」" : "点了一下，没有可靠的界面节点";
        } else if (i == 2) {
            str = nodeName != null ? "长按了「" + nodeName + "」" : "长按了一下，没有可靠的界面节点";
        } else if (i != 3) {
            if (i == 4) {
                str = "滚动";
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                str = step.getWindow() != null ? "切到「" + step.getWindow() + "」" : "切换了界面，没有可靠的窗口信息";
            }
        } else if (step.getSensitiveOmitted()) {
            str = "在受保护的输入位置输入了内容（未保存）";
        } else if (nodeName != null) {
            str = "在「" + nodeName + "」输入了文字（文字未保存）";
        } else {
            str = "在没有名字的输入位置输入了文字（文字未保存）";
        }
        if (step.getKind() == TeachKind.Window && (packageName = step.getPackageName()) == null) {
            packageName = "";
        }
        StringBuilder sb = new StringBuilder("[观察到] ");
        sb.append(str);
        String str2 = packageName;
        if (!StringsKt.isBlank(str2) && step.getKind() != TeachKind.Window) {
            sb.append("（").append(packageName).append("）");
        }
        if (step.getKind() == TeachKind.Window && !StringsKt.isBlank(str2)) {
            sb.append("（").append(packageName).append("）");
        }
        if (step.getInsufficient()) {
            sb.append("。信息不足，不能写成坐标操作");
        }
        String correction = step.getCorrection();
        if (correction != null) {
            sb.append("。[你改成] ").append(correction);
        }
        String explanation = step.getExplanation();
        if (explanation != null) {
            sb.append("。[你说明的] ").append(explanation);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String plain(String str) {
        return StringsKt.trim((CharSequence) new Regex("\\s+").replace(StringsKt.replace$default(str, '`', '\'', false, 4, (Object) null), StringUtils.SPACE)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String yaml(String str) {
        return "\"" + StringsKt.replace$default(StringsKt.replace$default(plain(str), "\\", "\\\\", false, 4, (Object) null), "\"", "'", false, 4, (Object) null) + "\"";
    }
}
