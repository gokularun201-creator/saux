package com.wangzan101.mika.core.cap.web.cdp;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.CdpKey;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u0000 D2\u00020\u0001:\u0001DB#\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001cH\u0080@¢\u0006\u0004\b \u0010!J\"\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001cH\u0080@¢\u0006\u0004\b#\u0010!J@\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0080@¢\u0006\u0004\b-\u0010.J(\u0010/\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u0015H\u0080@¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\u00020%2\u0006\u00104\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b5\u00106J0\u00107\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00152\u0006\u00108\u001a\u00020\u001cH\u0080@¢\u0006\u0004\b9\u0010:J2\u0010;\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020\u00192\u0006\u0010=\u001a\u00020+2\b\u0010>\u001a\u0004\u0018\u00010\u001eH\u0080@¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020%H\u0080@¢\u0006\u0004\bB\u0010CR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;", "", "session", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "timeoutMs", "", "pacing", "Lcom/wangzan101/mika/core/cap/web/cdp/InputPacing;", "<init>", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;JLcom/wangzan101/mika/core/cap/web/cdp/InputPacing;)V", "getSession", "()Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "getPacing", "()Lcom/wangzan101/mika/core/cap/web/cdp/InputPacing;", "value", "", "mayHaveDelivered", "getMayHaveDelivered", "()Z", "pressedAt", "Lkotlin/Pair;", "", "dragging", "heldKeys", "Ljava/util/ArrayList;", "Lcom/wangzan101/mika/core/screen/uistate/CdpKey;", "Lkotlin/collections/ArrayList;", "effect", "Lkotlinx/serialization/json/JsonObject;", "method", "", "params", "effect$core", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", SearchIntents.EXTRA_QUERY, "query$core", "mouse", "", "type", "x", "y", "button", "buttons", "", "clickCount", "mouse$core", "(Ljava/lang/String;DDLjava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wheel", "deltaY", "wheel$core", "(DDDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pause", "ms", "pause$core", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drag", McpCategory.DATA, "drag$core", "(Ljava/lang/String;DDLkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "k", "modifiers", "text", "key$core", "(Ljava/lang/String;Lcom/wangzan101/mika/core/screen/uistate/CdpKey;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "release$core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InputTrack {
    public static final long RELEASE_TIMEOUT_MS = 1000;
    private boolean dragging;
    private final ArrayList<CdpKey> heldKeys;
    private boolean mayHaveDelivered;
    private final InputPacing pacing;
    private Pair<Double, Double> pressedAt;
    private final CdpSession session;
    private final long timeoutMs;

    public InputTrack(CdpSession session, long j, InputPacing pacing) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        this.session = session;
        this.timeoutMs = j;
        this.pacing = pacing;
        this.heldKeys = new ArrayList<>();
    }

    public final CdpSession getSession() {
        return this.session;
    }

    public /* synthetic */ InputTrack(CdpSession cdpSession, long j, InputPacing inputPacing, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpSession, j, (i & 4) != 0 ? InputPacing.INSTANCE.getInstant() : inputPacing);
    }

    public final InputPacing getPacing() {
        return this.pacing;
    }

    public final boolean getMayHaveDelivered() {
        return this.mayHaveDelivered;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object effect$core(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) throws CdpConnectionClosedException {
        InputTrack$effect$1 inputTrack$effect$1;
        boolean z;
        if (continuation instanceof InputTrack$effect$1) {
            inputTrack$effect$1 = (InputTrack$effect$1) continuation;
            if ((inputTrack$effect$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$effect$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$effect$1 = new InputTrack$effect$1(this, continuation);
            }
        } else {
            inputTrack$effect$1 = new InputTrack$effect$1(this, continuation);
        }
        InputTrack$effect$1 inputTrack$effect$2 = inputTrack$effect$1;
        Object objSend$default = inputTrack$effect$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = inputTrack$effect$2.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = inputTrack$effect$2.Z$0;
            try {
                ResultKt.throwOnFailure(objSend$default);
            } catch (CdpException e) {
                e = e;
                this.mayHaveDelivered = z;
                throw e;
            }
        }
        ResultKt.throwOnFailure(objSend$default);
        if (this.session.getClosed().getValue().booleanValue()) {
            throw new CdpConnectionClosedException("CDP session closed before " + str, null, 2, null);
        }
        boolean z2 = this.mayHaveDelivered;
        this.mayHaveDelivered = true;
        try {
            CdpSession cdpSession = this.session;
            long j = this.timeoutMs;
            inputTrack$effect$2.Z$0 = z2;
            inputTrack$effect$2.label = 1;
            objSend$default = CdpSession.send$default(cdpSession, str, jsonObject, null, j, inputTrack$effect$2, 4, null);
            return objSend$default == coroutine_suspended ? coroutine_suspended : objSend$default;
        } catch (CdpException e2) {
            e = e2;
            z = z2;
            this.mayHaveDelivered = z;
            throw e;
        }
    }

    public static /* synthetic */ Object query$core$default(InputTrack inputTrack, String str, JsonObject jsonObject, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        return inputTrack.query$core(str, jsonObject, continuation);
    }

    public final Object query$core(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        return CdpSession.send$default(this.session, str, jsonObject, null, this.timeoutMs, continuation, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public final Object mouse$core(String str, double d, double d2, String str2, int i, int i2, Continuation<? super Unit> continuation) {
        InputTrack$mouse$1 inputTrack$mouse$1;
        String str3 = str;
        double d3 = d;
        double d4 = d2;
        if (continuation instanceof InputTrack$mouse$1) {
            inputTrack$mouse$1 = (InputTrack$mouse$1) continuation;
            if ((inputTrack$mouse$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$mouse$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$mouse$1 = new InputTrack$mouse$1(this, continuation);
            }
        } else {
            inputTrack$mouse$1 = new InputTrack$mouse$1(this, continuation);
        }
        Object obj = inputTrack$mouse$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = inputTrack$mouse$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            double inputScale = this.session.getInputScale();
            if (Intrinsics.areEqual(str3, "mousePressed")) {
                this.pressedAt = TuplesKt.to(Boxing.boxDouble(d), Boxing.boxDouble(d2));
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", str3);
            JsonElementBuildersKt.put(jsonObjectBuilder, "x", Boxing.boxDouble(d3 * inputScale));
            JsonElementBuildersKt.put(jsonObjectBuilder, "y", Boxing.boxDouble(inputScale * d4));
            JsonElementBuildersKt.put(jsonObjectBuilder, "button", str2);
            JsonElementBuildersKt.put(jsonObjectBuilder, "buttons", Boxing.boxInt(i));
            JsonElementBuildersKt.put(jsonObjectBuilder, "clickCount", Boxing.boxInt(i2));
            JsonElementBuildersKt.put(jsonObjectBuilder, "pointerType", "mouse");
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            inputTrack$mouse$1.L$0 = str3;
            inputTrack$mouse$1.D$0 = d3;
            inputTrack$mouse$1.D$1 = d4;
            inputTrack$mouse$1.label = 1;
            if (effect$core("Input.dispatchMouseEvent", jsonObjectBuild, inputTrack$mouse$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            double d5 = inputTrack$mouse$1.D$1;
            double d6 = inputTrack$mouse$1.D$0;
            String str4 = (String) inputTrack$mouse$1.L$0;
            ResultKt.throwOnFailure(obj);
            str3 = str4;
            d3 = d6;
            d4 = d5;
        }
        this.session.setPointer(TuplesKt.to(Boxing.boxDouble(d3), Boxing.boxDouble(d4)));
        if (Intrinsics.areEqual(str3, "mouseReleased")) {
            this.pressedAt = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object wheel$core(double d, double d2, double d3, Continuation<? super Unit> continuation) {
        InputTrack$wheel$1 inputTrack$wheel$1;
        if (continuation instanceof InputTrack$wheel$1) {
            inputTrack$wheel$1 = (InputTrack$wheel$1) continuation;
            if ((inputTrack$wheel$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$wheel$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$wheel$1 = new InputTrack$wheel$1(this, continuation);
            }
        } else {
            inputTrack$wheel$1 = new InputTrack$wheel$1(this, continuation);
        }
        Object obj = inputTrack$wheel$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = inputTrack$wheel$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            double inputScale = this.session.getInputScale();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "mouseWheel");
            JsonElementBuildersKt.put(jsonObjectBuilder, "x", Boxing.boxDouble(d * inputScale));
            JsonElementBuildersKt.put(jsonObjectBuilder, "y", Boxing.boxDouble(inputScale * d2));
            JsonElementBuildersKt.put(jsonObjectBuilder, "button", ProviderStore.USE_NONE);
            JsonElementBuildersKt.put(jsonObjectBuilder, "buttons", Boxing.boxInt(0));
            JsonElementBuildersKt.put(jsonObjectBuilder, "deltaX", Boxing.boxInt(0));
            JsonElementBuildersKt.put(jsonObjectBuilder, "deltaY", Boxing.boxDouble(d3));
            JsonElementBuildersKt.put(jsonObjectBuilder, "pointerType", "mouse");
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            inputTrack$wheel$1.D$0 = d;
            inputTrack$wheel$1.D$1 = d2;
            inputTrack$wheel$1.label = 1;
            if (effect$core("Input.dispatchMouseEvent", jsonObjectBuild, inputTrack$wheel$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d2 = inputTrack$wheel$1.D$1;
            d = inputTrack$wheel$1.D$0;
            ResultKt.throwOnFailure(obj);
        }
        this.session.setPointer(TuplesKt.to(Boxing.boxDouble(d), Boxing.boxDouble(d2)));
        return Unit.INSTANCE;
    }

    public final Object pause$core(long j, Continuation<? super Unit> continuation) {
        if (j > 0) {
            Object objDelay = DelayKt.delay(j, continuation);
            return objDelay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelay : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object drag$core(String str, double d, double d2, JsonObject jsonObject, Continuation<? super Unit> continuation) {
        InputTrack$drag$1 inputTrack$drag$1;
        if (continuation instanceof InputTrack$drag$1) {
            inputTrack$drag$1 = (InputTrack$drag$1) continuation;
            if ((inputTrack$drag$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$drag$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$drag$1 = new InputTrack$drag$1(this, continuation);
            }
        } else {
            inputTrack$drag$1 = new InputTrack$drag$1(this, continuation);
        }
        Object obj = inputTrack$drag$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = inputTrack$drag$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.dragging = true;
            double inputScale = this.session.getInputScale();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", str);
            JsonElementBuildersKt.put(jsonObjectBuilder, "x", Boxing.boxDouble(d * inputScale));
            JsonElementBuildersKt.put(jsonObjectBuilder, "y", Boxing.boxDouble(d2 * inputScale));
            jsonObjectBuilder.put(McpCategory.DATA, jsonObject);
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            inputTrack$drag$1.L$0 = str;
            inputTrack$drag$1.label = 1;
            if (effect$core("Input.dispatchDragEvent", jsonObjectBuild, inputTrack$drag$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) inputTrack$drag$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (Intrinsics.areEqual(str, "drop")) {
            this.dragging = false;
            this.pressedAt = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object key$core(String str, CdpKey cdpKey, int i, String str2, Continuation<? super Unit> continuation) {
        InputTrack$key$1 inputTrack$key$1;
        if (continuation instanceof InputTrack$key$1) {
            inputTrack$key$1 = (InputTrack$key$1) continuation;
            if ((inputTrack$key$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$key$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$key$1 = new InputTrack$key$1(this, continuation);
            }
        } else {
            inputTrack$key$1 = new InputTrack$key$1(this, continuation);
        }
        Object obj = inputTrack$key$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = inputTrack$key$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(str, "keyUp")) {
                this.heldKeys.add(cdpKey);
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", str);
            if (i != 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "modifiers", Boxing.boxInt(i));
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "key", cdpKey.getKey());
            JsonElementBuildersKt.put(jsonObjectBuilder, "code", cdpKey.getCode());
            JsonElementBuildersKt.put(jsonObjectBuilder, "windowsVirtualKeyCode", Boxing.boxInt(cdpKey.getKeyCode()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "nativeVirtualKeyCode", Boxing.boxInt(cdpKey.getKeyCode()));
            if (str2 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", str2);
                JsonElementBuildersKt.put(jsonObjectBuilder, "unmodifiedText", str2);
            }
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            inputTrack$key$1.L$0 = str;
            inputTrack$key$1.L$1 = cdpKey;
            inputTrack$key$1.label = 1;
            if (effect$core("Input.dispatchKeyEvent", jsonObjectBuild, inputTrack$key$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cdpKey = (CdpKey) inputTrack$key$1.L$1;
            str = (String) inputTrack$key$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (Intrinsics.areEqual(str, "keyUp")) {
            this.heldKeys.remove(cdpKey);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[LOOP:0: B:29:0x00ec->B:39:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object release$core(Continuation<? super Unit> continuation) {
        InputTrack$release$1 inputTrack$release$1;
        Iterator it;
        JsonObject jsonObjectBuild;
        if (continuation instanceof InputTrack$release$1) {
            inputTrack$release$1 = (InputTrack$release$1) continuation;
            if ((inputTrack$release$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$release$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$release$1 = new InputTrack$release$1(this, continuation);
            }
        } else {
            inputTrack$release$1 = new InputTrack$release$1(this, continuation);
        }
        Object obj = inputTrack$release$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = inputTrack$release$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.dragging) {
                JsonObject jsonObject = new JsonObject(MapsKt.emptyMap());
                inputTrack$release$1.label = 1;
                if (release$quiet(this, "Input.cancelDragging", jsonObject, inputTrack$release$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                it = CollectionsKt.asReversedMutable(this.heldKeys).iterator();
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) inputTrack$release$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                CdpKey cdpKey = (CdpKey) it.next();
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "type", "keyUp");
                JsonElementBuildersKt.put(jsonObjectBuilder, "key", cdpKey.getKey());
                JsonElementBuildersKt.put(jsonObjectBuilder, "code", cdpKey.getCode());
                JsonElementBuildersKt.put(jsonObjectBuilder, "windowsVirtualKeyCode", Boxing.boxInt(cdpKey.getKeyCode()));
                JsonElementBuildersKt.put(jsonObjectBuilder, "nativeVirtualKeyCode", Boxing.boxInt(cdpKey.getKeyCode()));
                Unit unit = Unit.INSTANCE;
                jsonObjectBuild = jsonObjectBuilder.build();
                inputTrack$release$1.L$0 = it;
                inputTrack$release$1.label = 3;
                if (release$quiet(this, "Input.dispatchKeyEvent", jsonObjectBuild, inputTrack$release$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.pressedAt = null;
            this.dragging = false;
            this.heldKeys.clear();
            return Unit.INSTANCE;
        }
        Pair<Double, Double> pair = this.pressedAt;
        if (pair != null) {
            double dDoubleValue = pair.component1().doubleValue();
            double dDoubleValue2 = pair.component2().doubleValue();
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "mouseReleased");
            JsonElementBuildersKt.put(jsonObjectBuilder2, "x", Boxing.boxDouble(dDoubleValue * this.session.getInputScale()));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "y", Boxing.boxDouble(dDoubleValue2 * this.session.getInputScale()));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "button", "left");
            JsonElementBuildersKt.put(jsonObjectBuilder2, "buttons", Boxing.boxInt(0));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "clickCount", Boxing.boxInt(1));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "pointerType", "mouse");
            Unit unit2 = Unit.INSTANCE;
            JsonObject jsonObjectBuild2 = jsonObjectBuilder2.build();
            inputTrack$release$1.label = 2;
            if (release$quiet(this, "Input.dispatchMouseEvent", jsonObjectBuild2, inputTrack$release$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        it = CollectionsKt.asReversedMutable(this.heldKeys).iterator();
        while (it.hasNext()) {
            CdpKey cdpKey2 = (CdpKey) it.next();
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder3, "type", "keyUp");
            JsonElementBuildersKt.put(jsonObjectBuilder3, "key", cdpKey2.getKey());
            JsonElementBuildersKt.put(jsonObjectBuilder3, "code", cdpKey2.getCode());
            JsonElementBuildersKt.put(jsonObjectBuilder3, "windowsVirtualKeyCode", Boxing.boxInt(cdpKey2.getKeyCode()));
            JsonElementBuildersKt.put(jsonObjectBuilder3, "nativeVirtualKeyCode", Boxing.boxInt(cdpKey2.getKeyCode()));
            Unit unit3 = Unit.INSTANCE;
            jsonObjectBuild = jsonObjectBuilder3.build();
            inputTrack$release$1.L$0 = it;
            inputTrack$release$1.label = 3;
            if (release$quiet(this, "Input.dispatchKeyEvent", jsonObjectBuild, inputTrack$release$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.pressedAt = null;
        this.dragging = false;
        this.heldKeys.clear();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object release$quiet(InputTrack inputTrack, String str, JsonObject jsonObject, Continuation<? super Unit> continuation) {
        InputTrack$release$quiet$1 inputTrack$release$quiet$1;
        if (continuation instanceof InputTrack$release$quiet$1) {
            inputTrack$release$quiet$1 = (InputTrack$release$quiet$1) continuation;
            if ((inputTrack$release$quiet$1.label & Integer.MIN_VALUE) != 0) {
                inputTrack$release$quiet$1.label -= Integer.MIN_VALUE;
            } else {
                inputTrack$release$quiet$1 = new InputTrack$release$quiet$1(continuation);
            }
        } else {
            inputTrack$release$quiet$1 = new InputTrack$release$quiet$1(continuation);
        }
        InputTrack$release$quiet$1 inputTrack$release$quiet$2 = inputTrack$release$quiet$1;
        Object objSend$default = inputTrack$release$quiet$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = inputTrack$release$quiet$2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objSend$default);
                Result.Companion companion = Result.INSTANCE;
                CdpSession cdpSession = inputTrack.session;
                inputTrack$release$quiet$2.label = 1;
                objSend$default = CdpSession.send$default(cdpSession, str, jsonObject, null, 1000L, inputTrack$release$quiet$2, 4, null);
                if (objSend$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSend$default);
            }
            Result.m9749constructorimpl((JsonObject) objSend$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
