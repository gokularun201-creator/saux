package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.prompt.PersonaPrompt;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: SystemPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u001c\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fJ\u0015\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/agent/SystemPrompt;", "", "<init>", "()V", "identity", "", "assistant", "withPersona", "base", "layer", "languageDirective", "languageTag", "withLanguage", "assemble", "sections", "", "GENERAL", "read", "name", "read$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemPrompt {
    private static final String GENERAL = "general";
    public static final SystemPrompt INSTANCE = new SystemPrompt();

    private SystemPrompt() {
    }

    public static /* synthetic */ String identity$default(SystemPrompt systemPrompt, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "Saux";
        }
        return systemPrompt.identity(str);
    }

    public final String identity(String assistant) {
        Intrinsics.checkNotNullParameter(assistant, "assistant");
        String strNickname = PersonaPrompt.INSTANCE.nickname(assistant);
        String[] strArr = new String[4];
        strArr[0] = Prompts.INSTANCE.fill(Prompts.INSTANCE.system("identity"), MapsKt.mapOf(TuplesKt.to("assistant", strNickname)));
        strArr[1] = Intrinsics.areEqual(strNickname, "Saux") ? null : Prompts.INSTANCE.fill(Prompts.INSTANCE.read("persona/renamed.md"), MapsKt.mapOf(TuplesKt.to("assistant", strNickname)));
        strArr[2] = Prompts.INSTANCE.system("principles");
        strArr[3] = read$core(GENERAL);
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "\n\n", null, null, 0, null, null, 62, null);
    }

    public final String withPersona(String base, String layer) {
        Intrinsics.checkNotNullParameter(base, "base");
        return layer == null ? base : base + "\n\n" + layer;
    }

    public final String languageDirective(String languageTag) {
        String lowerCase;
        String string;
        if (languageTag == null || (string = StringsKt.trim((CharSequence) languageTag).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase == null || lowerCase.length() == 0 || Intrinsics.areEqual(lowerCase, "system")) {
            return "## Communication & Reasoning Language\nAlways mirror the language of the user's prompt for all internal thinking, progress notes, tool call reasons, and final replies.";
        }
        if (StringsKt.startsWith$default(lowerCase, "en", false, 2, (Object) null)) {
            return "## Communication & Reasoning Language\nYou must think, formulate all progress notes, tool call reasons, and final replies in English.";
        }
        if (StringsKt.startsWith$default(lowerCase, "zh", false, 2, (Object) null)) {
            return "## 语言设定\n所有思考过程、动作用意、执行进度与最终回复均使用中文。";
        }
        if (StringsKt.startsWith$default(lowerCase, "ja", false, 2, (Object) null)) {
            return "## 言語設定\nすべての思考、進捗メモ、ツールの理由、および回答は日本語で行ってください。";
        }
        if (StringsKt.startsWith$default(lowerCase, "es", false, 2, (Object) null)) {
            return "## Directiva de idioma\nDebes pensar, formular todas las notas de progreso, motivos de llamadas a herramientas y respuestas finales en español.";
        }
        if (StringsKt.startsWith$default(lowerCase, "ko", false, 2, (Object) null)) {
            return "## 언어 설정\n모든 생각, 진행 상황 메모, 도구 호출 이유 및 최종 답변은 한국어로 작성해야 합니다.";
        }
        if (StringsKt.startsWith$default(lowerCase, ArchiveStreamFactory.AR, false, 2, (Object) null)) {
            return "## توجيه اللغة\nيجب عليك التفكير وكتابة جميع ملاحظات التقدم وأسباب استخدام الأدوات والردود النهائية باللغة العربية.";
        }
        if (StringsKt.startsWith$default(lowerCase, "fa", false, 2, (Object) null)) {
            return "## راهنمای زبان\nباید تمام افکار، یادداشت\u200cهای پیشرفت، دلایل فراخوانی ابزارها و پاسخ\u200cهای نهایی را به فارسی بنویسید.";
        }
        if (StringsKt.startsWith$default(lowerCase, "pt", false, 2, (Object) null)) {
            return "## Diretriz de idioma\nVocê deve pensar, formular todas as notas de progresso, motivos de chamada de ferramentas e respostas finais em português.";
        }
        if (StringsKt.startsWith$default(lowerCase, "id", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "in", false, 2, (Object) null)) {
            return "## Arahan Bahasa\nAnda harus berpikir, menulis semua catatan kemajuan, alasan pemanggilan alat, dan balasan akhir dalam bahasa Indonesia.";
        }
        if (StringsKt.startsWith$default(lowerCase, "ru", false, 2, (Object) null)) {
            return "## Языковая директива\nВы должны думать, формулировать все заметки о ходе выполнения, причины вызова инструментов и окончательные ответы на русском языке.";
        }
        if (!StringsKt.startsWith$default(lowerCase, "tr", false, 2, (Object) null)) {
            return "## Communication & Reasoning Language\nAlways mirror the language of the user's prompt for all internal thinking, progress notes, tool call reasons, and final replies.";
        }
        return "## Dil Yönergesi\nTüm düşünceleri, ilerleme notlarını, araç çağrı nedenlerini ve nihai yanıtları Türkçe olarak oluşturmalısınız.";
    }

    public final String withLanguage(String base, String languageTag) {
        Intrinsics.checkNotNullParameter(base, "base");
        String strLanguageDirective = languageDirective(languageTag);
        return StringsKt.isBlank(strLanguageDirective) ? base : base + "\n\n" + strLanguageDirective;
    }

    public final String assemble(String identity, List<String> sections) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(sections, "sections");
        return CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(identity), (Iterable) sections), "\n\n", null, null, 0, null, null, 62, null);
    }

    public final String read$core(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Prompts.INSTANCE.capability(name);
    }
}
