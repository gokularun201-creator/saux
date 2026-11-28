package com.wangzan101.mika.core.screen.uistate;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.visual.FrameChange;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: ActionEffect.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u001e\u001a\u00020\u001fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003JW\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ActionEffect;", "", "kind", "Lcom/wangzan101/mika/core/screen/uistate/EffectKind;", "place", "Lcom/wangzan101/mika/core/screen/uistate/NewPlace;", "diff", "Lcom/wangzan101/mika/core/screen/uistate/InterfaceDiff;", "frame", "Lcom/wangzan101/mika/core/screen/visual/FrameChange;", "readback", "Lcom/wangzan101/mika/core/screen/uistate/Readback;", "loading", "", "treeBlind", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/EffectKind;Lcom/wangzan101/mika/core/screen/uistate/NewPlace;Lcom/wangzan101/mika/core/screen/uistate/InterfaceDiff;Lcom/wangzan101/mika/core/screen/visual/FrameChange;Lcom/wangzan101/mika/core/screen/uistate/Readback;ZZ)V", "getKind", "()Lcom/wangzan101/mika/core/screen/uistate/EffectKind;", "getPlace", "()Lcom/wangzan101/mika/core/screen/uistate/NewPlace;", "getDiff", "()Lcom/wangzan101/mika/core/screen/uistate/InterfaceDiff;", "getFrame", "()Lcom/wangzan101/mika/core/screen/visual/FrameChange;", "getReadback", "()Lcom/wangzan101/mika/core/screen/uistate/Readback;", "getLoading", "()Z", "getTreeBlind", "toJson", "Lkotlinx/serialization/json/JsonObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ActionEffect {
    public static final String HIDDEN = "(hidden)";
    private static final int READBACK_MAX = 200;
    private final InterfaceDiff diff;
    private final FrameChange frame;
    private final EffectKind kind;
    private final boolean loading;
    private final NewPlace place;
    private final Readback readback;
    private final boolean treeBlind;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<Verb> BLIND_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Tap, Verb.PhoneGesture});

    public static /* synthetic */ ActionEffect copy$default(ActionEffect actionEffect, EffectKind effectKind, NewPlace newPlace, InterfaceDiff interfaceDiff, FrameChange frameChange, Readback readback, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            effectKind = actionEffect.kind;
        }
        if ((i & 2) != 0) {
            newPlace = actionEffect.place;
        }
        NewPlace newPlace2 = newPlace;
        if ((i & 4) != 0) {
            interfaceDiff = actionEffect.diff;
        }
        InterfaceDiff interfaceDiff2 = interfaceDiff;
        if ((i & 8) != 0) {
            frameChange = actionEffect.frame;
        }
        FrameChange frameChange2 = frameChange;
        if ((i & 16) != 0) {
            readback = actionEffect.readback;
        }
        Readback readback2 = readback;
        if ((i & 32) != 0) {
            z = actionEffect.loading;
        }
        boolean z3 = z;
        if ((i & 64) != 0) {
            z2 = actionEffect.treeBlind;
        }
        return actionEffect.copy(effectKind, newPlace2, interfaceDiff2, frameChange2, readback2, z3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EffectKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NewPlace getPlace() {
        return this.place;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InterfaceDiff getDiff() {
        return this.diff;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FrameChange getFrame() {
        return this.frame;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Readback getReadback() {
        return this.readback;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getTreeBlind() {
        return this.treeBlind;
    }

    public final ActionEffect copy(EffectKind kind, NewPlace place, InterfaceDiff diff, FrameChange frame, Readback readback, boolean loading, boolean treeBlind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new ActionEffect(kind, place, diff, frame, readback, loading, treeBlind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionEffect)) {
            return false;
        }
        ActionEffect actionEffect = (ActionEffect) other;
        return this.kind == actionEffect.kind && Intrinsics.areEqual(this.place, actionEffect.place) && Intrinsics.areEqual(this.diff, actionEffect.diff) && Intrinsics.areEqual(this.frame, actionEffect.frame) && Intrinsics.areEqual(this.readback, actionEffect.readback) && this.loading == actionEffect.loading && this.treeBlind == actionEffect.treeBlind;
    }

    public int hashCode() {
        int iHashCode = this.kind.hashCode() * 31;
        NewPlace newPlace = this.place;
        int iHashCode2 = (iHashCode + (newPlace == null ? 0 : newPlace.hashCode())) * 31;
        InterfaceDiff interfaceDiff = this.diff;
        int iHashCode3 = (iHashCode2 + (interfaceDiff == null ? 0 : interfaceDiff.hashCode())) * 31;
        FrameChange frameChange = this.frame;
        int iHashCode4 = (iHashCode3 + (frameChange == null ? 0 : frameChange.hashCode())) * 31;
        Readback readback = this.readback;
        return ((((iHashCode4 + (readback != null ? readback.hashCode() : 0)) * 31) + Boolean.hashCode(this.loading)) * 31) + Boolean.hashCode(this.treeBlind);
    }

    public String toString() {
        return "ActionEffect(kind=" + this.kind + ", place=" + this.place + ", diff=" + this.diff + ", frame=" + this.frame + ", readback=" + this.readback + ", loading=" + this.loading + ", treeBlind=" + this.treeBlind + ")";
    }

    public ActionEffect(EffectKind kind, NewPlace newPlace, InterfaceDiff interfaceDiff, FrameChange frameChange, Readback readback, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.place = newPlace;
        this.diff = interfaceDiff;
        this.frame = frameChange;
        this.readback = readback;
        this.loading = z;
        this.treeBlind = z2;
    }

    public /* synthetic */ ActionEffect(EffectKind effectKind, NewPlace newPlace, InterfaceDiff interfaceDiff, FrameChange frameChange, Readback readback, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(effectKind, (i & 2) != 0 ? null : newPlace, (i & 4) != 0 ? null : interfaceDiff, (i & 8) != 0 ? null : frameChange, (i & 16) == 0 ? readback : null, (i & 32) != 0 ? false : z, (i & 64) == 0 ? z2 : false);
    }

    public final EffectKind getKind() {
        return this.kind;
    }

    public final NewPlace getPlace() {
        return this.place;
    }

    public final InterfaceDiff getDiff() {
        return this.diff;
    }

    public final FrameChange getFrame() {
        return this.frame;
    }

    public final Readback getReadback() {
        return this.readback;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final boolean getTreeBlind() {
        return this.treeBlind;
    }

    /* JADX INFO: compiled from: ActionEffect.kt */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015H\u0000¢\u0006\u0002\b\u0016Jb\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\fJ\\\u0010!\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\fH\u0002J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0011H\u0002J\u001a\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J.\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0019\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\fH\u0002J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ActionEffect$Companion;", "", "<init>", "()V", "HIDDEN", "", "READBACK_MAX", "", "BLIND_VERBS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "treeBlind", "", "verb", "quality", "Lcom/wangzan101/mika/core/screen/uistate/TreeQuality;", "before", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "target", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", VoiceVendors.F_REGION, "", "treeBlind$core", "classify", "Lcom/wangzan101/mika/core/screen/uistate/ActionEffect;", "after", "port", "Lcom/wangzan101/mika/core/screen/uistate/PortFacts;", "frame", "Lcom/wangzan101/mika/core/screen/visual/FrameChange;", "typed", "pressedEnter", "secret", "judge", "showsProgress", "s", "moved", "Lcom/wangzan101/mika/core/screen/uistate/NewPlace;", "readback", "Lcom/wangzan101/mika/core/screen/uistate/Readback;", "want", "norm", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ActionEffect.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TreeQuality.values().length];
                try {
                    iArr[TreeQuality.Unusable.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TreeQuality.Partial.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean treeBlind$core(Verb verb, TreeQuality quality, ScreenSnapshot before, UiElement target, List<Integer> region) {
            Intrinsics.checkNotNullParameter(verb, "verb");
            if (!ActionEffect.BLIND_VERBS.contains(verb)) {
                return false;
            }
            int i = quality == null ? -1 : WhenMappings.$EnumSwitchMapping$0[quality.ordinal()];
            if (i != 1) {
                if (i != 2 || target != null || region == null || region.size() != 4) {
                    return false;
                }
                int iIntValue = (region.get(0).intValue() + region.get(2).intValue()) / 2;
                int iIntValue2 = (region.get(1).intValue() + region.get(3).intValue()) / 2;
                List<UiElement> elements = before != null ? before.getElements() : null;
                if (elements == null) {
                    elements = CollectionsKt.emptyList();
                }
                List<UiElement> list = elements;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (UiElement uiElement : list) {
                        if (uiElement.getMeaningful() && uiElement.getBounds().size() == 4) {
                            int iIntValue3 = uiElement.getBounds().get(0).intValue();
                            if (iIntValue <= uiElement.getBounds().get(2).intValue() && iIntValue3 <= iIntValue) {
                                int iIntValue4 = uiElement.getBounds().get(1).intValue();
                                if (iIntValue2 <= uiElement.getBounds().get(3).intValue() && iIntValue4 <= iIntValue2) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }

        public final ActionEffect classify(Verb verb, ScreenSnapshot before, ScreenSnapshot after, PortFacts port, FrameChange frame, UiElement target, String typed, boolean pressedEnter, boolean secret) {
            Intrinsics.checkNotNullParameter(verb, "verb");
            Intrinsics.checkNotNullParameter(port, "port");
            String switchedTo = port.getSwitchedTo();
            if (switchedTo == null) {
                String onUserScreen = port.getOnUserScreen();
                if (onUserScreen != null) {
                    EffectKind effectKind = EffectKind.PlaceChanged;
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_PACKAGE, onUserScreen);
                    JsonElementBuildersKt.put(jsonObjectBuilder, "onUserScreen", (Boolean) true);
                    Unit unit = Unit.INSTANCE;
                    return new ActionEffect(effectKind, new NewPlace(onUserScreen, KnowledgeIndex.APP, jsonObjectBuilder.build()), null, frame, null, false, false, 116, null);
                }
                ActionEffect actionEffectJudge = judge(verb, before, after, port, frame, target, typed, pressedEnter, secret);
                if (actionEffectJudge == null) {
                    return null;
                }
                boolean z = port.getLoading() || (after != null && after.getChangedDuringRead()) || (after != null && showsProgress(after));
                if (actionEffectJudge.getKind() != EffectKind.NoEffect) {
                    return ActionEffect.copy$default(actionEffectJudge, null, null, null, null, null, z && actionEffectJudge.getKind() == EffectKind.SmallChange, false, 95, null);
                }
                if (z) {
                    return ActionEffect.copy$default(actionEffectJudge, EffectKind.SmallChange, null, null, null, null, true, false, 94, null);
                }
                return Intrinsics.areEqual((Object) port.getChanged(), (Object) true) ? ActionEffect.copy$default(actionEffectJudge, EffectKind.SmallChange, null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null) : actionEffectJudge;
            }
            EffectKind effectKind2 = EffectKind.PlaceChanged;
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, MainScreenWatch.KEY_PACKAGE, switchedTo);
            Unit unit2 = Unit.INSTANCE;
            return new ActionEffect(effectKind2, new NewPlace(switchedTo, KnowledgeIndex.APP, jsonObjectBuilder2.build()), null, frame, null, false, false, 116, null);
        }

        /* JADX WARN: Code duplicated, block: B:83:0x0119  */
        /* JADX WARN: Code duplicated, block: B:87:0x0125  */
        private final ActionEffect judge(Verb verb, ScreenSnapshot before, ScreenSnapshot after, PortFacts port, FrameChange frame, UiElement target, String typed, boolean pressedEnter, boolean secret) {
            ActionEffect actionEffect;
            Readback readback;
            EffectKind effectKind;
            int i;
            int i2 = 0;
            if (before == null || after == null) {
                if (Intrinsics.areEqual((Object) port.getChanged(), (Object) true) || (frame != null && frame.getVisible())) {
                    actionEffect = new ActionEffect(EffectKind.SmallChange, null, null, frame, null, false, false, 118, null);
                } else {
                    if (!Intrinsics.areEqual((Object) port.getChanged(), (Object) false)) {
                        return null;
                    }
                    actionEffect = new ActionEffect(EffectKind.NoEffect, null, null, frame, null, false, false, 118, null);
                }
                return actionEffect;
            }
            NewPlace newPlaceMoved = moved(before, after);
            if (newPlaceMoved != null) {
                return new ActionEffect(EffectKind.PlaceChanged, newPlaceMoved, null, frame, null, false, false, 116, null);
            }
            InterfaceDiff interfaceDiffBetween = InterfaceDiff.INSTANCE.between(before, after);
            if ((verb == Verb.TypeText || verb == Verb.ClearText) && !pressedEnter) {
                readback = readback(after, target, verb == Verb.ClearText ? "" : typed, secret);
            } else {
                readback = null;
            }
            if (readback != null && !readback.getSecret() && readback.getMatches()) {
                effectKind = EffectKind.Done;
            } else if (port.getVerified() && ((readback == null || readback.getSecret()) && !pressedEnter)) {
                effectKind = EffectKind.Done;
            } else if (readback != null && !readback.getSecret()) {
                effectKind = (!interfaceDiffBetween.getNone() || (frame != null && frame.getVisible())) ? EffectKind.SmallChange : EffectKind.NoEffect;
            } else if (interfaceDiffBetween.getMajor()) {
                effectKind = EffectKind.Done;
            } else if (!interfaceDiffBetween.getNone()) {
                effectKind = EffectKind.SmallChange;
            } else if (frame != null && frame.getLarge()) {
                List<UiElement> elements = before.getElements();
                if ((elements instanceof Collection) && elements.isEmpty()) {
                    i = 0;
                } else {
                    Iterator<T> it = elements.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (((UiElement) it.next()).getMeaningful() && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                List<UiElement> elements2 = after.getElements();
                if (!(elements2 instanceof Collection) || !elements2.isEmpty()) {
                    Iterator<T> it2 = elements2.iterator();
                    while (it2.hasNext()) {
                        if (((UiElement) it2.next()).getMeaningful() && (i2 = i2 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                if (Math.max(i, i2) < 3) {
                    effectKind = EffectKind.Done;
                } else if (frame == null) {
                    effectKind = EffectKind.NoEffect;
                } else {
                    effectKind = EffectKind.NoEffect;
                }
            } else if (frame == null && frame.getVisible()) {
                effectKind = EffectKind.SmallChange;
            } else {
                effectKind = EffectKind.NoEffect;
            }
            return new ActionEffect(effectKind, null, interfaceDiffBetween, frame, readback, false, false, 98, null);
        }

        private final boolean showsProgress(ScreenSnapshot s) {
            List<UiElement> elements = s.getElements();
            if ((elements instanceof Collection) && elements.isEmpty()) {
                return false;
            }
            for (UiElement uiElement : elements) {
                if (StringsKt.contains((CharSequence) uiElement.getRole(), (CharSequence) NotificationCompat.CATEGORY_PROGRESS, true) && !uiElement.getStates().contains(UiStates.DISABLED)) {
                    return true;
                }
            }
            return false;
        }

        private final NewPlace moved(ScreenSnapshot before, ScreenSnapshot after) {
            WebInfo web = before.getWeb();
            WebInfo web2 = after.getWeb();
            if (web == null && web2 == null) {
                String packageName = after.getPackageName();
                if (packageName == null || before.getPackageName() == null || Intrinsics.areEqual(before.getPackageName(), packageName)) {
                    return null;
                }
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_PACKAGE, packageName);
                Unit unit = Unit.INSTANCE;
                return new NewPlace(packageName, KnowledgeIndex.APP, jsonObjectBuilder.build());
            }
            if (web == null || web2 == null) {
                return null;
            }
            if (Intrinsics.areEqual(web.getTabId(), web2.getTabId()) && Intrinsics.areEqual(StringsKt.substringBefore$default(web.getUrl(), '#', (String) null, 2, (Object) null), StringsKt.substringBefore$default(web2.getUrl(), '#', (String) null, 2, (Object) null))) {
                return null;
            }
            String packageName2 = after.getPackageName();
            if (packageName2 == null) {
                packageName2 = web2.getUrl();
            }
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, ImagesContract.URL, web2.getUrl());
            JsonElementBuildersKt.put(jsonObjectBuilder2, TerminalActivity.EXTRA_TITLE, web2.getTitle());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "tabId", web2.getTabId());
            Unit unit2 = Unit.INSTANCE;
            return new NewPlace(packageName2, "web", jsonObjectBuilder2.build());
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:43:0x00be  */
        /* JADX WARN: Code duplicated, block: B:49:0x00d2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:77:0x00cc A[SYNTHETIC] */
        private final Readback readback(ScreenSnapshot after, UiElement target, String want, boolean secret) {
            Iterator it;
            Object next;
            UiElement uiElement;
            Object next2;
            if (want == null) {
                return null;
            }
            List<UiElement> elements = after.getElements();
            ArrayList arrayList = new ArrayList();
            for (Object obj : elements) {
                if (((UiElement) obj).getEditable()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (target != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    UiElement uiElement2 = (UiElement) obj2;
                    if (Intrinsics.areEqual(uiElement2.getRole(), target.getRole()) && Intrinsics.areEqual(uiElement2.getResourceId(), target.getResourceId())) {
                        arrayList3.add(obj2);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (it2.hasNext()) {
                        int iDistance = ActionEffectKt.distance((UiElement) next2, target);
                        do {
                            Object next3 = it2.next();
                            int iDistance2 = ActionEffectKt.distance((UiElement) next3, target);
                            if (iDistance > iDistance2) {
                                next2 = next3;
                                iDistance = iDistance2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next2 = null;
                }
                uiElement = (UiElement) next2;
                if (uiElement == null || ActionEffectKt.distance(uiElement, target) > 120) {
                    uiElement = null;
                }
                if (uiElement == null) {
                    it = arrayList2.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((UiElement) next).getFocused());
                    uiElement = (UiElement) next;
                    if (uiElement == null) {
                        return null;
                    }
                }
            } else {
                it = arrayList2.iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((UiElement) next).getFocused());
                uiElement = (UiElement) next;
                if (uiElement == null) {
                    return null;
                }
            }
            if (secret || uiElement.getSecret()) {
                return new Readback(null, true, false);
            }
            String name = uiElement.getHint() ? "" : uiElement.getName();
            return new Readback(name, false, Intrinsics.areEqual(norm(name), norm(want)));
        }

        private final String norm(String s) throws IOException {
            String str = s;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!CharsKt.isWhitespace(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            return sb.toString();
        }
    }

    public final JsonObject toJson() {
        String strTake;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "kind", this.kind.getWire());
        NewPlace newPlace = this.place;
        if (newPlace != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "to", newPlace.getName());
            jsonObjectBuilder.put(newPlace.getKind(), newPlace.getDetail());
        }
        InterfaceDiff interfaceDiff = this.diff;
        if (interfaceDiff != null) {
            if (interfaceDiff.getAdded() > 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "added", Integer.valueOf(interfaceDiff.getAdded()));
            }
            if (interfaceDiff.getRemoved() > 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "removed", Integer.valueOf(interfaceDiff.getRemoved()));
            }
            if (interfaceDiff.getMoved() > 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "moved", Integer.valueOf(interfaceDiff.getMoved()));
            }
            if (interfaceDiff.getEdited() > 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "edited", Integer.valueOf(interfaceDiff.getEdited()));
            }
            if (interfaceDiff.getToggled() > 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "toggled", Integer.valueOf(interfaceDiff.getToggled()));
            }
            if (interfaceDiff.getFocusMoved()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "focusMoved", (Boolean) true);
            }
        }
        FrameChange frameChange = this.frame;
        if (frameChange != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "frameChanged", Double.valueOf(((double) MathKt.roundToInt(frameChange.getWhole() * ((double) 100))) / 100.0d));
        }
        Readback readback = this.readback;
        if (readback != null) {
            if (readback.getSecret()) {
                strTake = HIDDEN;
            } else {
                String text = readback.getText();
                strTake = text != null ? StringsKt.take(text, 200) : null;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "readback", strTake);
            JsonElementBuildersKt.put(jsonObjectBuilder, "readbackMatches", Boolean.valueOf(readback.getMatches()));
        }
        if (this.loading) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "mayStillBeLoading", (Boolean) true);
        }
        if (this.treeBlind) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "treeBlind", (Boolean) true);
        }
        return jsonObjectBuilder.build();
    }
}
