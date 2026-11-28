package com.wangzan101.mika.task;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.safety.gate.IrrevAction;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ConfirmationNotifier.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bJ\u0016\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bJ&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/task/ConfirmationCopy;", "", "<init>", "()V", "CONTENT_MAX", "", "DETAIL_MAX", "NOTE", "", "getNOTE", "()Ljava/lang/String;", "actionLabel", "action", "Lcom/wangzan101/mika/core/safety/gate/IrrevAction;", "root", "", "r", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;", TerminalActivity.EXTRA_TITLE, "body", "appName", "detail", "fields", "", "contentMax", "INVISIBLE", "Lkotlin/text/Regex;", "SPACES", "plain", "s", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfirmationCopy {
    public static final int CONTENT_MAX = 60;
    public static final int DETAIL_MAX = 200;
    public static final ConfirmationCopy INSTANCE = new ConfirmationCopy();
    private static final Regex INVISIBLE = new Regex("[\\u061C\\u200B-\\u200F\\u202A-\\u202E\\u2060-\\u2069\\uFEFF]");
    private static final Regex SPACES = new Regex("[\\s\\u2028\\u2029\\u0085\\u00A0\\u3000]+");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ConfirmationNotifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IrrevAction.values().length];
            try {
                iArr[IrrevAction.send.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IrrevAction.pay.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IrrevAction.delete.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IrrevAction.order.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IrrevAction.submit.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IrrevAction.other.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ConfirmationCopy() {
    }

    public final String getNOTE() {
        return UiTextKt.tr(R.string.confirm_note, new Object[0]);
    }

    public final String actionLabel(IrrevAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        switch (WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
            case 1:
                return UiTextKt.tr(R.string.chat_send, new Object[0]);
            case 2:
                return UiTextKt.tr(R.string.confirm_pay, new Object[0]);
            case 3:
                return UiTextKt.tr(R.string.confirm_delete, new Object[0]);
            case 4:
                return UiTextKt.tr(R.string.confirm_order, new Object[0]);
            case 5:
                return UiTextKt.tr(R.string.confirm_submit, new Object[0]);
            case 6:
                return UiTextKt.tr(R.string.confirm_other, new Object[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final boolean root(ConfirmationRequest r) {
        return Intrinsics.areEqual(r.getApp(), "root");
    }

    public final String title(ConfirmationRequest r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return UiTextKt.tr(R.string.confirm_title, root(r) ? UiTextKt.tr(R.string.confirm_root, new Object[0]) : actionLabel(r.getAction()));
    }

    public final String body(ConfirmationRequest r, String appName) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(appName, "appName");
        return CollectionsKt.joinToString$default(fields(r, appName, 60), " · ", null, null, 0, null, null, 62, null);
    }

    public final String detail(ConfirmationRequest r, String appName) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(appName, "appName");
        return CollectionsKt.joinToString$default(fields(r, appName, root(r) ? Integer.MAX_VALUE : 200), StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    private final List<String> fields(ConfirmationRequest r, String appName, int contentMax) throws IOException {
        String strPlain;
        String strPlain2 = plain(r.getContent());
        if (strPlain2.length() > contentMax) {
            strPlain2 = StringsKt.take(strPlain2, contentMax) + "…";
        }
        String[] strArr = new String[4];
        strArr[0] = UiTextKt.tr(R.string.confirm_in_app, root(r) ? UiTextKt.tr(R.string.confirm_root_where, new Object[0]) : plain(appName));
        String strPlain3 = plain(r.getTarget());
        String strTr = null;
        if (strPlain3.length() <= 0) {
            strPlain3 = null;
        }
        strArr[1] = strPlain3 != null ? UiTextKt.tr(R.string.confirm_target, strPlain3) : null;
        if (strPlain2.length() <= 0) {
            strPlain2 = null;
        }
        strArr[2] = strPlain2 != null ? UiTextKt.tr(R.string.confirm_content, strPlain2) : null;
        String amount = r.getAmount();
        if (amount != null && (strPlain = plain(amount)) != null) {
            if (strPlain.length() <= 0) {
                strPlain = null;
            }
            if (strPlain != null) {
                strTr = UiTextKt.tr(R.string.payment_amount, strPlain);
            }
        }
        strArr[3] = strTr;
        return CollectionsKt.listOfNotNull((Object[]) strArr);
    }

    private final String plain(String s) throws IOException {
        String strReplace = SPACES.replace(INVISIBLE.replace(s, ""), StringUtils.SPACE);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strReplace.length(); i++) {
            char cCharAt = strReplace.charAt(i);
            if (!Character.isISOControl(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return StringsKt.trim((CharSequence) StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(sb.toString(), Typography.middleDot, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null), AbstractJsonLexerKt.COLON, (char) 8758, false, 4, (Object) null), (char) 65306, (char) 8758, false, 4, (Object) null)).toString();
    }
}
