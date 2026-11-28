package com.wangzan101.mika.personal;

import android.content.Context;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.personal.PersonalMessage;
import com.wangzan101.mika.core.personal.PersonalSystemException;
import com.wangzan101.mika.core.personal.PersonalTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PersonalSystemText.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u0016\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b\u001a\u0012\u0010\t\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u000b\u001a\u00020\u0001*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0014\u0010\r\u001a\u0004\u0018\u00010\u0001*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u000e"}, d2 = {"personalSystemText", "", "context", "Landroid/content/Context;", "type", "fallback", "personalStopErrorText", "error", "", "displayText", "Lcom/wangzan101/mika/core/personal/PersonalMessage;", "displayDetail", "Lcom/wangzan101/mika/core/personal/PersonalTask;", "displayResult", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PersonalSystemTextKt {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String personalSystemText(Context context, String str, String fallback) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        if (str != null) {
            switch (str.hashCode()) {
                case -1947652542:
                    if (str.equals("interrupted")) {
                        i = R.string.personal_system_interrupted;
                        String string = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }
                    break;
                case -1568171992:
                    if (str.equals("too_many_actions")) {
                        i = R.string.personal_system_too_many_actions;
                        String string2 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        return string2;
                    }
                    break;
                case -1313911455:
                    if (str.equals("timeout")) {
                        i = R.string.personal_system_timeout;
                        String string3 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        return string3;
                    }
                    break;
                case -1286313036:
                    if (str.equals("message_long")) {
                        i = R.string.personal_system_message_long;
                        String string4 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        return string4;
                    }
                    break;
                case -909413638:
                    if (str.equals("saving")) {
                        i = R.string.personal_system_saving;
                        String string5 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        return string5;
                    }
                    break;
                case -820105895:
                    if (str.equals("task_failed_detail")) {
                        i = R.string.personal_system_task_failed_detail;
                        String string6 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        return string6;
                    }
                    break;
                case -797531512:
                    if (str.equals("task_interrupted")) {
                        i = R.string.personal_system_task_interrupted;
                        String string7 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                        return string7;
                    }
                    break;
                case -768331523:
                    if (str.equals("task_stopped_detail")) {
                        i = R.string.personal_system_task_stopped_detail;
                        String string8 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        return string8;
                    }
                    break;
                case 113984306:
                    if (str.equals("reply_failed")) {
                        i = R.string.personal_system_reply_failed;
                        String string9 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                        return string9;
                    }
                    break;
                case 205890874:
                    if (str.equals("stop_not_ready")) {
                        i = R.string.personal_system_stop_not_ready;
                        String string10 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                        return string10;
                    }
                    break;
                case 712452799:
                    if (str.equals("wait_confirmation")) {
                        i = R.string.personal_system_wait_confirmation;
                        String string11 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                        return string11;
                    }
                    break;
                case 741472023:
                    if (str.equals("task_cancelled")) {
                        i = R.string.personal_system_task_cancelled;
                        String string12 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                        return string12;
                    }
                    break;
                case 763635220:
                    if (str.equals("history_unreadable")) {
                        i = R.string.personal_system_history_unreadable;
                        String string13 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                        return string13;
                    }
                    break;
                case 921407284:
                    if (str.equals("task_start_failed")) {
                        i = R.string.personal_system_task_start_failed;
                        String string14 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                        return string14;
                    }
                    break;
                case 988108587:
                    if (str.equals("no_model")) {
                        i = R.string.personal_system_no_model;
                        String string15 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                        return string15;
                    }
                    break;
                case 1116313165:
                    if (str.equals("waiting")) {
                        i = R.string.personal_system_waiting;
                        String string16 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                        return string16;
                    }
                    break;
                case 1116700428:
                    if (str.equals("context_long")) {
                        i = R.string.personal_system_context_long;
                        String string17 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                        return string17;
                    }
                    break;
                case 1524436344:
                    if (str.equals("empty_reply")) {
                        i = R.string.personal_system_empty_reply;
                        String string18 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                        return string18;
                    }
                    break;
                case 1557385204:
                    if (str.equals("task_done_detail")) {
                        i = R.string.personal_system_task_done_detail;
                        String string19 = context.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                        return string19;
                    }
                    break;
            }
        }
        return fallback;
    }

    public static final String personalStopErrorText(Context context, Throwable error) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(error, "error");
        PersonalSystemException personalSystemException = error instanceof PersonalSystemException ? (PersonalSystemException) error : null;
        String systemType = personalSystemException != null ? personalSystemException.getSystemType() : null;
        String message = error.getMessage();
        if (message == null) {
            message = context.getString(R.string.personal_system_stop_failed);
            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
        }
        return personalSystemText(context, systemType, message);
    }

    public static final String displayText(PersonalMessage personalMessage, Context context) {
        Intrinsics.checkNotNullParameter(personalMessage, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return personalSystemText(context, personalMessage.getSystemType(), personalMessage.getText());
    }

    public static final String displayDetail(PersonalTask personalTask, Context context) {
        Intrinsics.checkNotNullParameter(personalTask, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(personalTask.getDetailSystemType(), "task_amendment") && StringsKt.startsWith$default(personalTask.getDetail(), "补充：", false, 2, (Object) null)) {
            String string = context.getString(R.string.personal_system_task_amendment, StringsKt.removePrefix(personalTask.getDetail(), (CharSequence) "补充："));
            Intrinsics.checkNotNull(string);
            return string;
        }
        return personalSystemText(context, personalTask.getDetailSystemType(), personalTask.getDetail());
    }

    public static final String displayResult(PersonalTask personalTask, Context context) {
        Intrinsics.checkNotNullParameter(personalTask, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        String result = personalTask.getResult();
        if (result != null) {
            return personalSystemText(context, personalTask.getResultSystemType(), result);
        }
        return null;
    }
}
