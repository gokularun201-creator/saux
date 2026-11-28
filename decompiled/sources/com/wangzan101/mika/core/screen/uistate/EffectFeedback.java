package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ActionEffect.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/EffectFeedback;", "", "<init>", "()V", "hint", "", "e", "Lcom/wangzan101/mika/core/screen/uistate/ActionEffect;", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "portSwitched", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EffectFeedback {
    public static final EffectFeedback INSTANCE = new EffectFeedback();

    /* JADX INFO: compiled from: ActionEffect.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EffectKind.values().length];
            try {
                iArr[EffectKind.Done.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EffectKind.PlaceChanged.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EffectKind.SmallChange.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EffectKind.NoEffect.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private EffectFeedback() {
    }

    public final String hint(ActionEffect e, Verb verb, boolean portSwitched) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(verb, "verb");
        Readback readback = e.getReadback();
        if (readback == null || readback.getSecret() || readback.getMatches()) {
            readback = null;
        }
        if (readback != null) {
            Feedback feedback = Feedback.INSTANCE;
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            String text = readback.getText();
            if (text == null) {
                text = "";
            }
            pairArr[0] = TuplesKt.to("readback", JsonElementKt.JsonPrimitive(text).toString());
            str = feedback.format("effect.readback_differs", pairArr);
        } else {
            str = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[e.getKind().ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            if (portSwitched) {
                return null;
            }
            Feedback feedback2 = Feedback.INSTANCE;
            Pair<String, ? extends Object>[] pairArr2 = new Pair[1];
            NewPlace place = e.getPlace();
            pairArr2[0] = TuplesKt.to("to", place != null ? place.getName() : null);
            return feedback2.format("effect.place_changed", pairArr2);
        }
        if (i == 3) {
            if (str == null) {
                return Feedback.INSTANCE.get(e.getLoading() ? "effect.loading" : "effect.small_change");
            }
            return str;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String[] strArr = new String[2];
        strArr[0] = str;
        Feedback feedback3 = Feedback.INSTANCE;
        if (e.getTreeBlind()) {
            str2 = "effect.no_visible_change";
        } else if (verb == Verb.Back) {
            str2 = "effect.no_effect.back";
        } else if (verb == Verb.Scroll || verb == Verb.Swipe) {
            str2 = "effect.no_effect.scroll";
        } else {
            str2 = "effect.no_effect";
        }
        strArr[1] = feedback3.get(str2);
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null);
    }
}
