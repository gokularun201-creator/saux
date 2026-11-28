package com.wangzan101.mika.cap.sandbox;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.workspace.SandboxError;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: BridgeProtocol.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005J°\u0001\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u00122*\u0010\u0014\u001a&\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182,\b\u0002\u0010\u001a\u001a&\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00152\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u0012H\u0086@¢\u0006\u0002\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000fH\u0000¢\u0006\u0002\b!J!\u0010\"\u001a\u00020\r2\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001d0\u0012¢\u0006\u0002\b%H\u0002J&\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u000f2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010)\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol;", "", "<init>", "()V", "MAX_REQUEST", "", "MAX_PROGRESS", "readLine", "Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line;", "input", "Ljava/io/InputStream;", "max", "handle", "Lcom/wangzan101/mika/cap/sandbox/BridgeReply;", "line", "", HelperHandoff.KEY_TOKEN, NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "", "share", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "info", "Lkotlin/Function0;", "Lkotlinx/serialization/json/JsonObject;", "phone", "onError", "", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanProgress", "s", "cleanProgress$app_release", "ok", "b", "Lkotlinx/serialization/json/JsonObjectBuilder;", "Lkotlin/ExtensionFunctionType;", "error", "code", "message", AppAfterTask.CLOSE, "Line", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BridgeProtocol {
    public static final int $stable = 0;
    public static final BridgeProtocol INSTANCE = new BridgeProtocol();
    public static final int MAX_PROGRESS = 300;
    public static final int MAX_REQUEST = 65536;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.BridgeProtocol$handle$1, reason: invalid class name */
    /* JADX INFO: compiled from: BridgeProtocol.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.BridgeProtocol", f = "BridgeProtocol.kt", i = {0, 1}, l = {72, 89}, m = "handle", n = {"onError", "onError"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BridgeProtocol.this.handle(null, null, null, null, null, null, null, this);
        }
    }

    private BridgeProtocol() {
    }

    /* JADX INFO: compiled from: BridgeProtocol.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line;", "", "Text", "TooLarge", "End", "Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line$End;", "Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line$Text;", "Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line$TooLarge;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Line {

        /* JADX INFO: compiled from: BridgeProtocol.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line$Text;", "Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Text implements Line {
            public static final int $stable = 0;
            private final String text;

            public Text(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                this.text = text;
            }

            public final String getText() {
                return this.text;
            }
        }

        /* JADX INFO: compiled from: BridgeProtocol.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line$TooLarge;", "Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class TooLarge implements Line {
            public static final int $stable = 0;
            public static final TooLarge INSTANCE = new TooLarge();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TooLarge)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 145239584;
            }

            public String toString() {
                return "TooLarge";
            }

            private TooLarge() {
            }
        }

        /* JADX INFO: compiled from: BridgeProtocol.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line$End;", "Lcom/wangzan101/mika/cap/sandbox/BridgeProtocol$Line;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class End implements Line {
            public static final int $stable = 0;
            public static final End INSTANCE = new End();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof End)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1163274910;
            }

            public String toString() {
                return "End";
            }

            private End() {
            }
        }
    }

    public static /* synthetic */ Line readLine$default(BridgeProtocol bridgeProtocol, InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 65536;
        }
        return bridgeProtocol.readLine(inputStream, i);
    }

    public final Line readLine(InputStream input, int max) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i = input.read();
            if (i < 0) {
                return Line.End.INSTANCE;
            }
            if (i == 10) {
                String string = byteArrayOutputStream.toString(Charsets.UTF_8.name());
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return new Line.Text(string);
            }
            if (byteArrayOutputStream.size() >= max) {
                return Line.TooLarge.INSTANCE;
            }
            byteArrayOutputStream.write(i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object handle(String str, String str2, final Function1<? super String, Boolean> function1, Function3<? super String, ? super String, ? super Continuation<? super String>, ? extends Object> function3, Function0<JsonObject> function0, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function4, Function1<? super Throwable, Unit> function2, Continuation<? super BridgeReply> continuation) {
        AnonymousClass1 anonymousClass1;
        JsonObject jsonObject;
        String content;
        String strCleanProgress$app_release;
        Function1<? super Throwable, Unit> function5;
        Function1<? super Throwable, Unit> function6;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        function6 = (Function1) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(objInvoke);
                            final String str3 = (String) objInvoke;
                            return ok(new Function1() { // from class: com.wangzan101.mika.cap.sandbox.BridgeProtocol$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BridgeProtocol.handle$lambda$5(str3, (JsonObjectBuilder) obj);
                                }
                            });
                        } catch (Exception e) {
                            e = e;
                            function6.invoke(e);
                            return error$default(this, "share_failed", null, false, 6, null);
                        }
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    function5 = (Function1) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objInvoke);
                        return new BridgeReply(((JsonObject) objInvoke).toString(), false, 2, null);
                    } catch (Exception e2) {
                        e = e2;
                        function5.invoke(e);
                        return error$default(this, "phone_failed", null, false, 6, null);
                    }
                }
                ResultKt.throwOnFailure(objInvoke);
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                if (bytes.length > 65536) {
                    return error$default(this, "too_large", null, true, 2, null);
                }
                try {
                    JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(str);
                    jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                } catch (SerializationException unused) {
                }
                if (jsonObject == null) {
                    return error$default(this, "bad_request", null, true, 2, null);
                }
                Object obj = jsonObject.get((Object) HelperHandoff.KEY_TOKEN);
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive == null) {
                    content = null;
                } else {
                    if (!jsonPrimitive.getIsString()) {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        content = jsonPrimitive.getContent();
                    } else {
                        content = null;
                    }
                }
                if (content != null) {
                    byte[] bytes2 = content.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    byte[] bytes3 = str2.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                    if (MessageDigest.isEqual(bytes2, bytes3)) {
                        Object obj2 = jsonObject.get((Object) "params");
                        JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                        if (jsonObject2 == null) {
                            jsonObject2 = new JsonObject(MapsKt.emptyMap());
                        }
                        Object obj3 = jsonObject.get((Object) "method");
                        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        String content2 = jsonPrimitive2 != null ? jsonPrimitive2.getContent() : null;
                        if (content2 != null) {
                            switch (content2.hashCode()) {
                                case -1001078227:
                                    if (content2.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                                        String strHandle$str = handle$str(jsonObject2, "text");
                                        if (strHandle$str != null && (strCleanProgress$app_release = cleanProgress$app_release(strHandle$str)) != null) {
                                            final String str4 = strCleanProgress$app_release.length() > 0 ? strCleanProgress$app_release : null;
                                            if (str4 != null) {
                                                return ok(new Function1() { // from class: com.wangzan101.mika.cap.sandbox.BridgeProtocol$$ExternalSyntheticLambda1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj4) {
                                                        return BridgeProtocol.handle$lambda$4(function1, str4, (JsonObjectBuilder) obj4);
                                                    }
                                                });
                                            }
                                        }
                                        return error$default(this, "bad_params", null, false, 6, null);
                                    }
                                    break;
                                case 3237038:
                                    if (content2.equals("info")) {
                                        return new BridgeReply(new JsonObject(MapsKt.plus(MapsKt.mapOf(TuplesKt.to("ok", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))), function0.invoke())).toString(), false, 2, null);
                                    }
                                    break;
                                case 106642798:
                                    if (content2.equals("phone")) {
                                        String strHandle$str2 = handle$str(jsonObject2, "tool");
                                        if (strHandle$str2 != null) {
                                            int length = strHandle$str2.length();
                                            if (1 > length || length >= 81) {
                                                strHandle$str2 = null;
                                            }
                                            if (strHandle$str2 != null) {
                                                Object obj4 = jsonObject2.get((Object) "args");
                                                JsonObject jsonObject3 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                                                if (jsonObject3 == null) {
                                                    return error$default(this, "bad_params", null, false, 6, null);
                                                }
                                                if (function4 == null) {
                                                    return error$default(this, LazyPhoneScreen.PHONE_UNAVAILABLE, null, false, 6, null);
                                                }
                                                try {
                                                    anonymousClass1.L$0 = function2;
                                                    anonymousClass1.label = 2;
                                                    objInvoke = function4.invoke(strHandle$str2, jsonObject3, anonymousClass1);
                                                    if (objInvoke == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    function5 = function2;
                                                    return new BridgeReply(((JsonObject) objInvoke).toString(), false, 2, null);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    function5 = function2;
                                                    function5.invoke(e);
                                                    return error$default(this, "phone_failed", null, false, 6, null);
                                                }
                                            }
                                        }
                                        return error$default(this, "bad_params", null, false, 6, null);
                                    }
                                    break;
                                case 109400031:
                                    if (content2.equals("share")) {
                                        String strHandle$str3 = handle$str(jsonObject2, "path");
                                        if (strHandle$str3 == null) {
                                            return error$default(this, "bad_params", null, false, 6, null);
                                        }
                                        try {
                                            String strHandle$str4 = handle$str(jsonObject2, "name");
                                            anonymousClass1.L$0 = function2;
                                            anonymousClass1.label = 1;
                                            objInvoke = function3.invoke(strHandle$str3, strHandle$str4, anonymousClass1);
                                            if (objInvoke == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            function6 = function2;
                                            final String str5 = (String) objInvoke;
                                            return ok(new Function1() { // from class: com.wangzan101.mika.cap.sandbox.BridgeProtocol$$ExternalSyntheticLambda2
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj5) {
                                                    return BridgeProtocol.handle$lambda$5(str5, (JsonObjectBuilder) obj5);
                                                }
                                            });
                                        } catch (Exception e4) {
                                            e = e4;
                                            function6 = function2;
                                            function6.invoke(e);
                                            return error$default(this, "share_failed", null, false, 6, null);
                                        }
                                    }
                                    break;
                            }
                        }
                        return error$default(this, "unknown_method", null, false, 6, null);
                    }
                }
                return error$default(this, "bad_token", null, true, 2, null);
            } catch (CancellationException e5) {
                throw e5;
            }
        } catch (SandboxError e6) {
            return error$default(this, e6.getCode(), e6.getMessage(), false, 4, null);
        } catch (CancellationException e7) {
            throw e7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final String handle$str(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$4(Function1 function1, String str, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "shown", (Boolean) function1.invoke(str));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$5(String str, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "savedAs", str);
        return Unit.INSTANCE;
    }

    public final String cleanProgress$app_release(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = new StringBuilder();
        int iCharCount = 0;
        int i = 0;
        while (iCharCount < s.length() && i < 300) {
            int iCodePointAt = s.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (!Character.isISOControl(iCodePointAt) && Character.getType(iCodePointAt) != 16 && iCodePointAt != 8232 && iCodePointAt != 8233) {
                sb.appendCodePoint(iCodePointAt);
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    static /* synthetic */ BridgeReply error$default(BridgeProtocol bridgeProtocol, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return bridgeProtocol.error(str, str2, z);
    }

    private final BridgeReply ok(Function1<? super JsonObjectBuilder, Unit> b) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) true);
        b.invoke(jsonObjectBuilder);
        return new BridgeReply(jsonObjectBuilder.build().toString(), false, 2, null);
    }

    private final BridgeReply error(String code, String message, boolean close) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", code);
        if (message != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", message);
        }
        return new BridgeReply(jsonObjectBuilder.build().toString(), close);
    }
}
