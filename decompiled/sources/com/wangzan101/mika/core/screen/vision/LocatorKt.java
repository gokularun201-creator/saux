package com.wangzan101.mika.core.screen.vision;

import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Locator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"'\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\"\u001b\u0010\u0013\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LOCATE_SCREEN_CHANGE", "", "BBOX_2D", "Lkotlin/text/Regex;", "BARE_BOX", "FOUR_NUMBERS", "SEEN", "YES", "MAX_SEEN", "VISION_ATTEMPTS", "TRANSIENT_VISION", "", "", "PROMPTS", "Lkotlin/Pair;", "getPROMPTS", "()Lkotlin/Pair;", "PROMPTS$delegate", "Lkotlin/Lazy;", "DESCRIBE_PROMPT", "getDESCRIBE_PROMPT", "()Ljava/lang/String;", "DESCRIBE_PROMPT$delegate", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LocatorKt {
    public static final int LOCATE_SCREEN_CHANGE = 8;
    private static final int MAX_SEEN = 120;
    private static final int VISION_ATTEMPTS = 2;
    private static final Regex BBOX_2D = new Regex("\"?bbox_2d\"?\\s*:\\s*\\[\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*]");
    private static final Regex BARE_BOX = new Regex("^\\[\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*]$");
    private static final Regex FOUR_NUMBERS = new Regex("\\[\\s*\\d+(?:\\.\\d+)?\\s*,\\s*\\d+(?:\\.\\d+)?\\s*,\\s*\\d+(?:\\.\\d+)?\\s*,\\s*\\d+(?:\\.\\d+)?\\s*]");
    private static final Regex SEEN = new Regex("\"seen\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");
    private static final Regex YES = new Regex("^(是|yes(?![A-Za-z0-9_]))", RegexOption.IGNORE_CASE);
    private static final Set<String> TRANSIENT_VISION = SetsKt.setOf((Object[]) new String[]{"not_found", "not_confirmed", "vision_unavailable"});
    private static final Lazy PROMPTS$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.vision.LocatorKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LocatorKt.PROMPTS_delegate$lambda$0();
        }
    });
    private static final Lazy DESCRIBE_PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.vision.LocatorKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LocatorKt.DESCRIBE_PROMPT_delegate$lambda$1();
        }
    });

    public static final /* synthetic */ Regex access$getYES$p() {
        return YES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<String, String> getPROMPTS() {
        return (Pair) PROMPTS$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair PROMPTS_delegate$lambda$0() {
        List listSplit$default = StringsKt.split$default((CharSequence) Prompts.INSTANCE.role("locate"), new String[]{"<!-- confirm -->"}, false, 0, 6, (Object) null);
        return TuplesKt.to(StringsKt.trim((CharSequence) listSplit$default.get(0)).toString(), StringsKt.trim((CharSequence) listSplit$default.get(1)).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DESCRIBE_PROMPT_delegate$lambda$1() {
        return Prompts.INSTANCE.role("describe");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getDESCRIBE_PROMPT() {
        return (String) DESCRIBE_PROMPT$delegate.getValue();
    }
}
