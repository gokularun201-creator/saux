package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.screen.uistate.PageDialog;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskTemplate.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u000f\u001a\u00020\fJ$\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/settings/TaskTemplate;", "", "<init>", "()V", "MAX_FIELDS", "", "NAME_MAX", "marker", "Lkotlin/text/Regex;", "validName", "", "name", "", "fields", "", PageDialog.PROMPT, "render", "values", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskTemplate {
    public static final int MAX_FIELDS = 12;
    public static final int NAME_MAX = 40;
    public static final TaskTemplate INSTANCE = new TaskTemplate();
    private static final Regex marker = new Regex("\\{\\{([^{}\\r\\n]{1,40})\\}\\}");
    public static final int $stable = 8;

    private TaskTemplate() {
    }

    public final boolean validName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = name;
        if (StringsKt.isBlank(str) || name.length() > 40) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '{' || cCharAt == '}' || cCharAt == '\r' || cCharAt == '\n') {
                return false;
            }
        }
        return true;
    }

    public final List<String> fields(String prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return SequencesKt.toList(SequencesKt.distinct(SequencesKt.filter(SequencesKt.map(Regex.findAll$default(marker, prompt, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.settings.TaskTemplate$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskTemplate.fields$lambda$1((MatchResult) obj);
            }
        }), new Function1() { // from class: com.wangzan101.mika.settings.TaskTemplate$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskTemplate.fields$lambda$2((String) obj));
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fields$lambda$1(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it.getGroupValues().get(1)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fields$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    public final String render(String prompt, final Map<String, String> values) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(values, "values");
        List<String> listFields = fields(prompt);
        if (listFields.size() > 12) {
            return null;
        }
        List<String> list = listFields;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str = values.get((String) it.next());
                if (str == null || StringsKt.isBlank(str)) {
                    return null;
                }
            }
        }
        return marker.replace(prompt, new Function1() { // from class: com.wangzan101.mika.settings.TaskTemplate$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskTemplate.render$lambda$4(values, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$4(Map map, MatchResult match) {
        String value;
        Intrinsics.checkNotNullParameter(match, "match");
        String str = (String) map.get(StringsKt.trim((CharSequence) match.getGroupValues().get(1)).toString());
        if (str == null || (value = StringsKt.trim((CharSequence) str).toString()) == null) {
            value = match.getValue();
        }
        return value;
    }
}
