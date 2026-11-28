package com.wangzan101.mika.core.cap.mcp;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: McpHandshake.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001at\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\fH\u0080@¢\u0006\u0002\u0010\u000e\u001ap\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u00112(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00110\u0017H\u0082@¢\u0006\u0002\u0010\u0018\u001ah\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u00112(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00110\u0017H\u0082@¢\u0006\u0002\u0010\u001a\"\u000e\u0010\u001b\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"mcpHandshake", "Lcom/wangzan101/mika/core/cap/mcp/McpHandshakeInfo;", "requestedProtocol", "", "clientName", "clientVersion", "request", "Lkotlin/Function3;", "Lkotlinx/serialization/json/JsonObject;", "Lkotlin/coroutines/Continuation;", "", "notify", "Lkotlin/Function2;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mcPages", "", ExifInterface.GPS_DIRECTION_TRUE, "method", "key", "maxPages", "", "parse", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "optionalPages", "(Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MAX_PAGES", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpHandshakeKt {
    private static final int MAX_PAGES = 20;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$mcPages$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpHandshake.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpHandshakeKt", f = "McpHandshake.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {69}, m = "mcPages", n = {"request", "method", "key", "parse", "out", "cursor", "maxPages", "pages"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpHandshakeKt.mcPages(null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$mcpHandshake$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpHandshake.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpHandshakeKt", f = "McpHandshake.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {32, 44, MotionEventCompat.AXIS_GENERIC_15, 49, BuildConfig.VERSION_CODE}, m = "mcpHandshake", n = {"requestedProtocol", "request", "notify", "request", "init", "negotiated", "serverName", "instructions", "request", "init", "negotiated", "serverName", "instructions", "request", "negotiated", "serverName", "instructions", "tools", "caps", "negotiated", "serverName", "instructions", "tools", "resources"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C12641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C12641(Continuation<? super C12641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpHandshakeKt.mcpHandshake(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$optionalPages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpHandshake.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpHandshakeKt", f = "McpHandshake.kt", i = {}, l = {86}, m = "optionalPages", n = {}, s = {})
    static final class C12651<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12651(Continuation<? super C12651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpHandshakeKt.optionalPages(null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x019c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x019d  */
    /* JADX WARN: Code duplicated, block: B:66:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01be  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01da  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0206  */
    /* JADX WARN: Code duplicated, block: B:86:0x020b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0226 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x0227  */
    /* JADX WARN: Code duplicated, block: B:91:0x0233  */
    public static final Object mcpHandshake(String str, final String str2, final String str3, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super McpHandshakeInfo> continuation) {
        C12641 c12641;
        Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function4;
        String str4;
        Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function5;
        String str5;
        String str6;
        JsonObject jsonObject;
        String contentOrNull;
        Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function6;
        String str7;
        String str8;
        List list;
        Object obj;
        JsonObject jsonObject2;
        JsonElement jsonElement;
        String str9;
        List listEmptyList;
        String str10;
        List list2;
        JsonObject jsonObject3;
        Object objOptionalPages;
        Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function7;
        JsonObject jsonObject4;
        JsonElement jsonElement2;
        List list3;
        List list4;
        List listEmptyList2;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17 = str;
        Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function8 = function3;
        if (continuation instanceof C12641) {
            c12641 = (C12641) continuation;
            if ((c12641.label & Integer.MIN_VALUE) != 0) {
                c12641.label -= Integer.MIN_VALUE;
            } else {
                c12641 = new C12641(continuation);
            }
        } else {
            c12641 = new C12641(continuation);
        }
        Object objInvoke = c12641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12641.label;
        if (i != 0) {
            if (i == 1) {
                Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function9 = (Function2) c12641.L$2;
                function8 = (Function3) c12641.L$1;
                String str18 = (String) c12641.L$0;
                ResultKt.throwOnFailure(objInvoke);
                function4 = function9;
                str17 = str18;
            } else {
                if (i == 2) {
                    str6 = (String) c12641.L$4;
                    str5 = (String) c12641.L$3;
                    str4 = (String) c12641.L$2;
                    jsonObject = (JsonObject) c12641.L$1;
                    function5 = (Function3) c12641.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                    Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpHandshakeKt.mcpHandshake$lambda$3((JsonObject) obj2);
                        }
                    };
                    c12641.L$0 = function5;
                    c12641.L$1 = jsonObject;
                    c12641.L$2 = str4;
                    c12641.L$3 = str5;
                    c12641.L$4 = str6;
                    c12641.label = 3;
                    objInvoke = mcPages(function5, "tools/list", "tools", 20, function1, c12641);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function6 = function5;
                    str7 = str4;
                    str8 = str6;
                    list = (List) objInvoke;
                    obj = jsonObject.get((Object) "capabilities");
                    if (obj instanceof JsonObject) {
                        jsonObject2 = (JsonObject) obj;
                    } else {
                        jsonObject2 = null;
                    }
                    if (jsonObject2 != null) {
                        jsonElement = (JsonElement) jsonObject2.get((Object) "resources");
                    } else {
                        jsonElement = null;
                    }
                    if (jsonElement instanceof JsonObject) {
                        Function1 function10 = new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return McpHandshakeKt.mcpHandshake$lambda$4((JsonObject) obj2);
                            }
                        };
                        c12641.L$0 = function6;
                        c12641.L$1 = str7;
                        c12641.L$2 = str5;
                        c12641.L$3 = str8;
                        c12641.L$4 = list;
                        c12641.L$5 = jsonObject2;
                        c12641.label = 4;
                        objOptionalPages = optionalPages(function6, "resources/list", "resources", function10, c12641);
                        if (objOptionalPages == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function7 = function6;
                        str9 = str7;
                        jsonObject4 = jsonObject2;
                        str10 = str5;
                        list2 = list;
                        objInvoke = objOptionalPages;
                        List list5 = (List) objInvoke;
                        function6 = function7;
                        jsonObject3 = jsonObject4;
                        listEmptyList = list5;
                    } else {
                        str9 = str7;
                        listEmptyList = CollectionsKt.emptyList();
                        JsonObject jsonObject5 = jsonObject2;
                        str10 = str5;
                        list2 = list;
                        jsonObject3 = jsonObject5;
                    }
                    if (jsonObject3 != null) {
                        jsonElement2 = (JsonElement) jsonObject3.get((Object) "prompts");
                    } else {
                        jsonElement2 = null;
                    }
                    if (jsonElement2 instanceof JsonObject) {
                        Function1 function11 = new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return McpHandshakeKt.mcpHandshake$lambda$5((JsonObject) obj2);
                            }
                        };
                        c12641.L$0 = str9;
                        c12641.L$1 = str10;
                        c12641.L$2 = str8;
                        c12641.L$3 = list2;
                        c12641.L$4 = listEmptyList;
                        c12641.L$5 = null;
                        c12641.label = 5;
                        objInvoke = optionalPages(function6, "prompts/list", "prompts", function11, c12641);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str14 = str8;
                        str15 = str10;
                        str16 = str9;
                    } else {
                        list3 = listEmptyList;
                        list4 = list2;
                        listEmptyList2 = CollectionsKt.emptyList();
                        str11 = str8;
                        str12 = str10;
                        str13 = str9;
                    }
                    return new McpHandshakeInfo(str13, str12, str11, list4, list3, listEmptyList2);
                }
                if (i == 3) {
                    str6 = (String) c12641.L$4;
                    str5 = (String) c12641.L$3;
                    str4 = (String) c12641.L$2;
                    jsonObject = (JsonObject) c12641.L$1;
                    function6 = (Function3) c12641.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                    str7 = str4;
                    str8 = str6;
                    list = (List) objInvoke;
                    obj = jsonObject.get((Object) "capabilities");
                    if (obj instanceof JsonObject) {
                        jsonObject2 = (JsonObject) obj;
                    } else {
                        jsonObject2 = null;
                    }
                    if (jsonObject2 != null) {
                        jsonElement = (JsonElement) jsonObject2.get((Object) "resources");
                    } else {
                        jsonElement = null;
                    }
                    if (jsonElement instanceof JsonObject) {
                        Function1 function12 = new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return McpHandshakeKt.mcpHandshake$lambda$4((JsonObject) obj2);
                            }
                        };
                        c12641.L$0 = function6;
                        c12641.L$1 = str7;
                        c12641.L$2 = str5;
                        c12641.L$3 = str8;
                        c12641.L$4 = list;
                        c12641.L$5 = jsonObject2;
                        c12641.label = 4;
                        objOptionalPages = optionalPages(function6, "resources/list", "resources", function12, c12641);
                        if (objOptionalPages == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function7 = function6;
                        str9 = str7;
                        jsonObject4 = jsonObject2;
                        str10 = str5;
                        list2 = list;
                        objInvoke = objOptionalPages;
                        List list6 = (List) objInvoke;
                        function6 = function7;
                        jsonObject3 = jsonObject4;
                        listEmptyList = list6;
                    } else {
                        str9 = str7;
                        listEmptyList = CollectionsKt.emptyList();
                        JsonObject jsonObject6 = jsonObject2;
                        str10 = str5;
                        list2 = list;
                        jsonObject3 = jsonObject6;
                    }
                    if (jsonObject3 != null) {
                        jsonElement2 = (JsonElement) jsonObject3.get((Object) "prompts");
                    } else {
                        jsonElement2 = null;
                    }
                    if (jsonElement2 instanceof JsonObject) {
                        Function1 function13 = new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return McpHandshakeKt.mcpHandshake$lambda$5((JsonObject) obj2);
                            }
                        };
                        c12641.L$0 = str9;
                        c12641.L$1 = str10;
                        c12641.L$2 = str8;
                        c12641.L$3 = list2;
                        c12641.L$4 = listEmptyList;
                        c12641.L$5 = null;
                        c12641.label = 5;
                        objInvoke = optionalPages(function6, "prompts/list", "prompts", function13, c12641);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str14 = str8;
                        str15 = str10;
                        str16 = str9;
                    } else {
                        list3 = listEmptyList;
                        list4 = list2;
                        listEmptyList2 = CollectionsKt.emptyList();
                        str11 = str8;
                        str12 = str10;
                        str13 = str9;
                    }
                    return new McpHandshakeInfo(str13, str12, str11, list4, list3, listEmptyList2);
                }
                if (i == 4) {
                    jsonObject4 = (JsonObject) c12641.L$5;
                    list2 = (List) c12641.L$4;
                    str8 = (String) c12641.L$3;
                    str10 = (String) c12641.L$2;
                    str9 = (String) c12641.L$1;
                    function7 = (Function3) c12641.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                    List list7 = (List) objInvoke;
                    function6 = function7;
                    jsonObject3 = jsonObject4;
                    listEmptyList = list7;
                    if (jsonObject3 != null) {
                        jsonElement2 = (JsonElement) jsonObject3.get((Object) "prompts");
                    } else {
                        jsonElement2 = null;
                    }
                    if (jsonElement2 instanceof JsonObject) {
                        Function1 function14 = new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return McpHandshakeKt.mcpHandshake$lambda$5((JsonObject) obj2);
                            }
                        };
                        c12641.L$0 = str9;
                        c12641.L$1 = str10;
                        c12641.L$2 = str8;
                        c12641.L$3 = list2;
                        c12641.L$4 = listEmptyList;
                        c12641.L$5 = null;
                        c12641.label = 5;
                        objInvoke = optionalPages(function6, "prompts/list", "prompts", function14, c12641);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str14 = str8;
                        str15 = str10;
                        str16 = str9;
                    } else {
                        list3 = listEmptyList;
                        list4 = list2;
                        listEmptyList2 = CollectionsKt.emptyList();
                        str11 = str8;
                        str12 = str10;
                        str13 = str9;
                    }
                    return new McpHandshakeInfo(str13, str12, str11, list4, list3, listEmptyList2);
                }
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                listEmptyList = (List) c12641.L$4;
                list2 = (List) c12641.L$3;
                str14 = (String) c12641.L$2;
                str15 = (String) c12641.L$1;
                str16 = (String) c12641.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            list3 = listEmptyList;
            list4 = list2;
            listEmptyList2 = (List) objInvoke;
            str13 = str16;
            str11 = str14;
            str12 = str15;
            return new McpHandshakeInfo(str13, str12, str11, list4, list3, listEmptyList2);
        }
        ResultKt.throwOnFailure(objInvoke);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "protocolVersion", str17);
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "capabilities", new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return McpHandshakeKt.mcpHandshake$lambda$2$lambda$0((JsonObjectBuilder) obj2);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "clientInfo", new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return McpHandshakeKt.mcpHandshake$lambda$2$lambda$1(str2, str3, (JsonObjectBuilder) obj2);
            }
        });
        Unit unit = Unit.INSTANCE;
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        c12641.L$0 = str17;
        c12641.L$1 = function8;
        function4 = function2;
        c12641.L$2 = function4;
        c12641.label = 1;
        objInvoke = function8.invoke("initialize", jsonObjectBuild, c12641);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        JsonObject jsonObject7 = (JsonObject) objInvoke;
        Object obj2 = jsonObject7.get((Object) "protocolVersion");
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            str17 = contentOrNull;
        }
        Object obj3 = jsonObject7.get((Object) "serverInfo");
        JsonObject jsonObject8 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        JsonElement jsonElement3 = jsonObject8 != null ? (JsonElement) jsonObject8.get((Object) "name") : null;
        JsonPrimitive jsonPrimitive2 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
        String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        Object obj4 = jsonObject7.get((Object) "instructions");
        JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        String contentOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
        c12641.L$0 = function8;
        c12641.L$1 = jsonObject7;
        c12641.L$2 = str17;
        c12641.L$3 = contentOrNull2;
        c12641.L$4 = contentOrNull3;
        c12641.label = 2;
        if (function4.invoke("notifications/initialized", c12641) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str4 = str17;
        function5 = function8;
        str5 = contentOrNull2;
        str6 = contentOrNull3;
        jsonObject = jsonObject7;
        Function1 function15 = new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj5) {
                return McpHandshakeKt.mcpHandshake$lambda$3((JsonObject) obj5);
            }
        };
        c12641.L$0 = function5;
        c12641.L$1 = jsonObject;
        c12641.L$2 = str4;
        c12641.L$3 = str5;
        c12641.L$4 = str6;
        c12641.label = 3;
        objInvoke = mcPages(function5, "tools/list", "tools", 20, function15, c12641);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        function6 = function5;
        str7 = str4;
        str8 = str6;
        list = (List) objInvoke;
        obj = jsonObject.get((Object) "capabilities");
        if (obj instanceof JsonObject) {
            jsonObject2 = (JsonObject) obj;
        } else {
            jsonObject2 = null;
        }
        if (jsonObject2 != null) {
            jsonElement = (JsonElement) jsonObject2.get((Object) "resources");
        } else {
            jsonElement = null;
        }
        if (jsonElement instanceof JsonObject) {
            Function1 function16 = new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return McpHandshakeKt.mcpHandshake$lambda$4((JsonObject) obj5);
                }
            };
            c12641.L$0 = function6;
            c12641.L$1 = str7;
            c12641.L$2 = str5;
            c12641.L$3 = str8;
            c12641.L$4 = list;
            c12641.L$5 = jsonObject2;
            c12641.label = 4;
            objOptionalPages = optionalPages(function6, "resources/list", "resources", function16, c12641);
            if (objOptionalPages == coroutine_suspended) {
                return coroutine_suspended;
            }
            function7 = function6;
            str9 = str7;
            jsonObject4 = jsonObject2;
            str10 = str5;
            list2 = list;
            objInvoke = objOptionalPages;
            List list8 = (List) objInvoke;
            function6 = function7;
            jsonObject3 = jsonObject4;
            listEmptyList = list8;
        } else {
            str9 = str7;
            listEmptyList = CollectionsKt.emptyList();
            JsonObject jsonObject9 = jsonObject2;
            str10 = str5;
            list2 = list;
            jsonObject3 = jsonObject9;
        }
        if (jsonObject3 != null) {
            jsonElement2 = (JsonElement) jsonObject3.get((Object) "prompts");
        } else {
            jsonElement2 = null;
        }
        if (jsonElement2 instanceof JsonObject) {
            Function1 function17 = new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpHandshakeKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj5) {
                    return McpHandshakeKt.mcpHandshake$lambda$5((JsonObject) obj5);
                }
            };
            c12641.L$0 = str9;
            c12641.L$1 = str10;
            c12641.L$2 = str8;
            c12641.L$3 = list2;
            c12641.L$4 = listEmptyList;
            c12641.L$5 = null;
            c12641.label = 5;
            objInvoke = optionalPages(function6, "prompts/list", "prompts", function17, c12641);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            str14 = str8;
            str15 = str10;
            str16 = str9;
            list3 = listEmptyList;
            list4 = list2;
            listEmptyList2 = (List) objInvoke;
            str13 = str16;
            str11 = str14;
            str12 = str15;
        } else {
            list3 = listEmptyList;
            list4 = list2;
            listEmptyList2 = CollectionsKt.emptyList();
            str11 = str8;
            str12 = str10;
            str13 = str9;
        }
        return new McpHandshakeInfo(str13, str12, str11, list4, list3, listEmptyList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mcpHandshake$lambda$2$lambda$0(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mcpHandshake$lambda$2$lambda$1(String str, String str2, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "name", str);
        JsonElementBuildersKt.put(putJsonObject, "version", str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final McpToolDescriptor mcpHandshake$lambda$3(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return McpProtocolKt.mcpToolDescriptor(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final McpResourceDescriptor mcpHandshake$lambda$4(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return McpProtocolKt.mcpResourceDescriptor(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final McpPromptDescriptor mcpHandshake$lambda$5(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return McpProtocolKt.mcpPromptDescriptor(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0086  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00aa -> B:22:0x00af). Please report as a decompilation issue!!! */
    public static final <T> Object mcPages(Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3, String str, String str2, int i, Function1<? super JsonObject, ? extends T> function1, Continuation<? super List<? extends T>> continuation) {
        AnonymousClass1 anonymousClass1;
        Function1<? super JsonObject, ? extends T> function2;
        List arrayList;
        AnonymousClass1 anonymousClass2;
        Ref.ObjectRef objectRef;
        int i2;
        Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function4;
        String str3;
        String str4;
        int i3;
        JsonObjectBuilder jsonObjectBuilder;
        String str5;
        Object objInvoke;
        Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function5;
        JsonArray jsonArray;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        JsonObject jsonObject;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            function2 = function1;
            arrayList = new ArrayList();
            anonymousClass2 = anonymousClass1;
            objectRef = new Ref.ObjectRef();
            i2 = 0;
            function4 = function3;
            str3 = str;
            str4 = str2;
            i3 = i;
            jsonObjectBuilder = new JsonObjectBuilder();
            str5 = (String) objectRef.element;
            if (str5 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "cursor", str5);
            }
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            anonymousClass2.L$0 = function4;
            anonymousClass2.L$1 = str3;
            anonymousClass2.L$2 = str4;
            anonymousClass2.L$3 = function2;
            anonymousClass2.L$4 = arrayList;
            anonymousClass2.L$5 = objectRef;
            anonymousClass2.I$0 = i3;
            anonymousClass2.I$1 = i2;
            anonymousClass2.label = 1;
            objInvoke = function4.invoke(str3, jsonObjectBuild, anonymousClass2);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            function5 = function4;
            obj = objInvoke;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = anonymousClass1.I$1;
            i3 = anonymousClass1.I$0;
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) anonymousClass1.L$5;
            List list = (List) anonymousClass1.L$4;
            Function1<? super JsonObject, ? extends T> function6 = (Function1) anonymousClass1.L$3;
            String str6 = (String) anonymousClass1.L$2;
            String str7 = (String) anonymousClass1.L$1;
            function5 = (Function3) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            anonymousClass2 = anonymousClass1;
            str3 = str7;
            arrayList = list;
            i2 = i5;
            str4 = str6;
            objectRef = objectRef2;
            function2 = function6;
        }
        JsonObject jsonObject2 = (JsonObject) obj;
        Object obj2 = jsonObject2.get((Object) str4);
        T t = null;
        if (obj2 instanceof JsonArray) {
            jsonArray = (JsonArray) obj2;
        } else {
            jsonArray = null;
        }
        if (jsonArray != null) {
            for (JsonElement jsonElement : jsonArray) {
                if (jsonElement instanceof JsonObject) {
                    jsonObject = (JsonObject) jsonElement;
                } else {
                    jsonObject = null;
                }
                if (jsonObject != null) {
                    arrayList.add(function2.invoke(jsonObject));
                }
            }
        }
        Object obj3 = jsonObject2.get((Object) "nextCursor");
        if (obj3 instanceof JsonPrimitive) {
            jsonPrimitive = (JsonPrimitive) obj3;
        } else {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && !StringsKt.isBlank(contentOrNull)) {
            t = (T) contentOrNull;
        }
        objectRef.element = t;
        i2++;
        if (objectRef.element != null || i2 >= i3) {
            return arrayList;
        }
        function4 = function5;
        jsonObjectBuilder = new JsonObjectBuilder();
        str5 = (String) objectRef.element;
        if (str5 != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "cursor", str5);
        }
        Unit unit2 = Unit.INSTANCE;
        JsonObject jsonObjectBuild2 = jsonObjectBuilder.build();
        anonymousClass2.L$0 = function4;
        anonymousClass2.L$1 = str3;
        anonymousClass2.L$2 = str4;
        anonymousClass2.L$3 = function2;
        anonymousClass2.L$4 = arrayList;
        anonymousClass2.L$5 = objectRef;
        anonymousClass2.I$0 = i3;
        anonymousClass2.I$1 = i2;
        anonymousClass2.label = 1;
        objInvoke = function4.invoke(str3, jsonObjectBuild2, anonymousClass2);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        function5 = function4;
        obj = objInvoke;
        JsonObject jsonObject3 = (JsonObject) obj;
        Object obj4 = jsonObject3.get((Object) str4);
        T t2 = null;
        if (obj4 instanceof JsonArray) {
            jsonArray = (JsonArray) obj4;
        } else {
            jsonArray = null;
        }
        if (jsonArray != null) {
            while (r12.hasNext()) {
                if (jsonElement instanceof JsonObject) {
                    jsonObject = (JsonObject) jsonElement;
                } else {
                    jsonObject = null;
                }
                if (jsonObject != null) {
                    arrayList.add(function2.invoke(jsonObject));
                }
            }
        }
        Object obj5 = jsonObject3.get((Object) "nextCursor");
        if (obj5 instanceof JsonPrimitive) {
            jsonPrimitive = (JsonPrimitive) obj5;
        } else {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            t2 = (T) contentOrNull;
        }
        objectRef.element = t2;
        i2++;
        if (objectRef.element != null) {
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object optionalPages(Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3, String str, String str2, Function1<? super JsonObject, ? extends T> function1, Continuation<? super List<? extends T>> continuation) {
        C12651 c12651;
        if (continuation instanceof C12651) {
            c12651 = (C12651) continuation;
            if ((c12651.label & Integer.MIN_VALUE) != 0) {
                c12651.label -= Integer.MIN_VALUE;
            } else {
                c12651 = new C12651(continuation);
            }
        } else {
            c12651 = new C12651(continuation);
        }
        C12651 c12652 = c12651;
        Object objMcPages = c12652.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12652.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objMcPages);
                c12652.label = 1;
                objMcPages = mcPages(function3, str, str2, 20, function1, c12652);
                if (objMcPages == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objMcPages);
            }
            return (List) objMcPages;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }
}
