package com.wangzan101.mika.core.cap.web.cdp;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CdpCommands.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001aD\u0010\u0006\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000e\u001a<\u0010\u000f\u001a\u00020\u0003*\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0013\u001a:\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015*\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0016\u001aH\u0010\u0017\u001a\u00020\u0018*\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u001c\u001a^\u0010\u001d\u001a\u00020\u001e*\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u00112\b\b\u0002\u0010%\u001a\u00020\u00112\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010&\u001a.\u0010'\u001a\u00020\u001e*\u00020\u00072\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010(\u001a(\u0010)\u001a\u00020\u001e*\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010*¨\u0006+"}, d2 = {"mainFrameNavigated", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lkotlinx/serialization/json/JsonObject;", "frameId", "", "evaluate", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "expression", "sessionId", "awaitPromise", "returnByValue", "timeoutMs", "", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Ljava/lang/String;Ljava/lang/String;ZZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocument", "depth", "", "pierce", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;IZLjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFullAXTree", "", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Ljava/lang/Integer;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureScreenshot", "", "format", "quality", "captureBeyondViewport", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchMouseEvent", "", "type", "x", "", "y", "button", "clickCount", "modifiers", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Ljava/lang/String;DDLjava/lang/String;IILjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "click", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;DDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableNetwork", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CdpCommandsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt$captureScreenshot$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpCommands.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt", f = "CdpCommands.kt", i = {}, l = {90}, m = "captureScreenshot", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpCommandsKt.captureScreenshot(null, null, null, false, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt$click$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpCommands.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt", f = "CdpCommands.kt", i = {0, 0, 0, 0}, l = {TarConstants.PREFIXLEN_XSTAR, 132}, m = "click", n = {"$this$click", "sessionId", "x", "y"}, s = {"L$0", "L$1", "D$0", "D$1"})
    static final class C13181 extends ContinuationImpl {
        double D$0;
        double D$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13181(Continuation<? super C13181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpCommandsKt.click(null, 0.0d, 0.0d, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt$evaluate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpCommands.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt", f = "CdpCommands.kt", i = {}, l = {40}, m = "evaluate", n = {}, s = {})
    static final class C13191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13191(Continuation<? super C13191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpCommandsKt.evaluate(null, null, null, false, false, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt$getDocument$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpCommands.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt", f = "CdpCommands.kt", i = {}, l = {60}, m = "getDocument", n = {}, s = {})
    static final class C13201 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13201(Continuation<? super C13201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpCommandsKt.getDocument(null, 0, false, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt$getFullAXTree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpCommands.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt", f = "CdpCommands.kt", i = {}, l = {75}, m = "getFullAXTree", n = {}, s = {})
    static final class C13211 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13211(Continuation<? super C13211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpCommandsKt.getFullAXTree(null, null, null, 0L, this);
        }
    }

    public static final boolean mainFrameNavigated(JsonObject p, String str) {
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(p, "p");
        Object obj = p.get("frame");
        String contentOrNull = null;
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null || jsonObject.get((Object) "parentId") != null || str == null) {
            return false;
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "id");
        if (jsonElement != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null) {
            contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return Intrinsics.areEqual(contentOrNull, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object evaluate(CdpSession cdpSession, String str, String str2, boolean z, boolean z2, long j, Continuation<? super JsonObject> continuation) {
        C13191 c13191;
        JsonObject jsonObject;
        if (continuation instanceof C13191) {
            c13191 = (C13191) continuation;
            if ((c13191.label & Integer.MIN_VALUE) != 0) {
                c13191.label -= Integer.MIN_VALUE;
            } else {
                c13191 = new C13191(continuation);
            }
        } else {
            c13191 = new C13191(continuation);
        }
        C13191 c13192 = c13191;
        Object objSend = c13192.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13192.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSend);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "expression", str);
            JsonElementBuildersKt.put(jsonObjectBuilder, "awaitPromise", Boxing.boxBoolean(z));
            JsonElementBuildersKt.put(jsonObjectBuilder, "returnByValue", Boxing.boxBoolean(z2));
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            c13192.label = 1;
            objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuild, str2, j, c13192);
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSend);
        }
        JsonObject jsonObject2 = (JsonObject) objSend;
        Object obj = jsonObject2.get((Object) "exceptionDetails");
        JsonObject jsonObject3 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject3 != null) {
            throw new CdpEvaluationException(jsonObject3);
        }
        JsonElement jsonElement = (JsonElement) jsonObject2.get((Object) "result");
        return (jsonElement == null || (jsonObject = JsonElementKt.getJsonObject(jsonElement)) == null) ? new JsonObject(MapsKt.emptyMap()) : jsonObject;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object getDocument(CdpSession cdpSession, int i, boolean z, String str, long j, Continuation<? super JsonObject> continuation) {
        C13201 c13201;
        if (continuation instanceof C13201) {
            c13201 = (C13201) continuation;
            if ((c13201.label & Integer.MIN_VALUE) != 0) {
                c13201.label -= Integer.MIN_VALUE;
            } else {
                c13201 = new C13201(continuation);
            }
        } else {
            c13201 = new C13201(continuation);
        }
        C13201 c13202 = c13201;
        Object objSend = c13202.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c13202.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSend);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "depth", Boxing.boxInt(i));
            JsonElementBuildersKt.put(jsonObjectBuilder, "pierce", Boxing.boxBoolean(z));
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            c13202.label = 1;
            objSend = cdpSession.send("DOM.getDocument", jsonObjectBuild, str, j, c13202);
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSend);
        }
        return JsonElementKt.getJsonObject((JsonElement) MapsKt.getValue((Map) objSend, "root"));
    }

    public static /* synthetic */ Object getDocument$default(CdpSession cdpSession, int i, boolean z, String str, long j, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            j = 30000;
        }
        return getDocument(cdpSession, i3, z2, str2, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object getFullAXTree(CdpSession cdpSession, Integer num, String str, long j, Continuation<? super List<JsonObject>> continuation) {
        C13211 c13211;
        ArrayList arrayList;
        JsonArray jsonArray;
        if (continuation instanceof C13211) {
            c13211 = (C13211) continuation;
            if ((c13211.label & Integer.MIN_VALUE) != 0) {
                c13211.label -= Integer.MIN_VALUE;
            } else {
                c13211 = new C13211(continuation);
            }
        } else {
            c13211 = new C13211(continuation);
        }
        C13211 c13212 = c13211;
        Object objSend = c13212.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13212.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSend);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            if (num != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "depth", num);
            }
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            c13212.label = 1;
            objSend = cdpSession.send("Accessibility.getFullAXTree", jsonObjectBuild, str, j, c13212);
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSend);
        }
        JsonElement jsonElement = (JsonElement) ((JsonObject) objSend).get((Object) "nodes");
        if (jsonElement == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement)) == null) {
            arrayList = null;
        } else {
            JsonArray jsonArray2 = jsonArray;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
            Iterator<JsonElement> it = jsonArray2.iterator();
            while (it.hasNext()) {
                arrayList2.add(JsonElementKt.getJsonObject(it.next()));
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    public static /* synthetic */ Object getFullAXTree$default(CdpSession cdpSession, Integer num, String str, long j, Continuation continuation, int i, Object obj) {
        Integer num2 = (i & 1) != 0 ? null : num;
        String str2 = (i & 2) != 0 ? null : str;
        if ((i & 4) != 0) {
            j = 30000;
        }
        return getFullAXTree(cdpSession, num2, str2, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object captureScreenshot(CdpSession cdpSession, String str, Integer num, boolean z, String str2, long j, Continuation<? super byte[]> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objSend = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSend);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "format", str);
            if (num != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "quality", num);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "captureBeyondViewport", Boxing.boxBoolean(z));
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            anonymousClass2.label = 1;
            objSend = cdpSession.send("Page.captureScreenshot", jsonObjectBuild, str2, j, anonymousClass2);
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSend);
        }
        byte[] bArrDecode = Base64.getDecoder().decode(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue((JsonObject) objSend, McpCategory.DATA)).getContent());
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return bArrDecode;
    }

    public static /* synthetic */ Object dispatchMouseEvent$default(CdpSession cdpSession, String str, double d, double d2, String str2, int i, int i2, String str3, long j, Continuation continuation, int i3, Object obj) {
        return dispatchMouseEvent(cdpSession, str, d, d2, (i3 & 8) != 0 ? ProviderStore.USE_NONE : str2, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? null : str3, (i3 & 128) != 0 ? 30000L : j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object click(CdpSession cdpSession, double d, double d2, String str, Continuation<? super Unit> continuation) {
        C13181 c13181;
        double d3;
        double d4;
        String str2;
        CdpSession cdpSession2;
        if (continuation instanceof C13181) {
            c13181 = (C13181) continuation;
            if ((c13181.label & Integer.MIN_VALUE) != 0) {
                c13181.label -= Integer.MIN_VALUE;
            } else {
                c13181 = new C13181(continuation);
            }
        } else {
            c13181 = new C13181(continuation);
        }
        Object obj = c13181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13181.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c13181.L$0 = cdpSession;
            c13181.L$1 = str;
            c13181.D$0 = d;
            c13181.D$1 = d2;
            c13181.label = 1;
            coroutine_suspended = coroutine_suspended;
            if (dispatchMouseEvent$default(cdpSession, "mousePressed", d, d2, "left", 1, 0, str, 0L, c13181, 160, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            d3 = d;
            d4 = d2;
            str2 = str;
            cdpSession2 = cdpSession;
        } else {
            if (i == 1) {
                double d5 = c13181.D$1;
                d3 = c13181.D$0;
                String str3 = (String) c13181.L$1;
                CdpSession cdpSession3 = (CdpSession) c13181.L$0;
                ResultKt.throwOnFailure(obj);
                str2 = str3;
                cdpSession2 = cdpSession3;
                d4 = d5;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        c13181.L$0 = null;
        c13181.L$1 = null;
        c13181.label = 2;
        C13181 c13182 = c13181;
        Object obj2 = coroutine_suspended;
        if (dispatchMouseEvent$default(cdpSession2, "mouseReleased", d3, d4, "left", 1, 0, str2, 0L, c13182, 160, null) == obj2) {
            return obj2;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object click$default(CdpSession cdpSession, double d, double d2, String str, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return click(cdpSession, d, d2, str, continuation);
    }

    public static /* synthetic */ Object enableNetwork$default(CdpSession cdpSession, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            j = 30000;
        }
        return enableNetwork(cdpSession, str, j, continuation);
    }

    public static final Object enableNetwork(CdpSession cdpSession, String str, long j, Continuation<? super Unit> continuation) {
        Object objSend = cdpSession.send("Network.enable", new JsonObject(MapsKt.emptyMap()), str, j, continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    public static final Object dispatchMouseEvent(CdpSession cdpSession, String str, double d, double d2, String str2, int i, int i2, String str3, long j, Continuation<? super Unit> continuation) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", str);
        JsonElementBuildersKt.put(jsonObjectBuilder, "x", Boxing.boxDouble(d * cdpSession.getInputScale()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "y", Boxing.boxDouble(d2 * cdpSession.getInputScale()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "button", str2);
        JsonElementBuildersKt.put(jsonObjectBuilder, "clickCount", Boxing.boxInt(i));
        if (i2 != 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "modifiers", Boxing.boxInt(i2));
        }
        Unit unit = Unit.INSTANCE;
        Object objSend = cdpSession.send("Input.dispatchMouseEvent", jsonObjectBuilder.build(), str3, j, continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }
}
