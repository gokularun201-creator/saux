package com.wangzan101.mika.core.device.access;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AppClassifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ4\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n2\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e0\rH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/device/access/AppClassifier;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "fallback", "language", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/ChatModel;Ljava/lang/String;)V", "classify", "", "Lcom/wangzan101/mika/core/device/access/AppClassification;", "apps", "", "Lkotlin/Pair;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppClassifier {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ChatModel fallback;
    private final String language;
    private final ChatModel model;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.access.AppClassifier$classify$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppClassifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.access.AppClassifier", f = "AppClassifier.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_RELATIVE_Y}, m = "classify", n = {"apps", "input"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppClassifier.this.classify(null, this);
        }
    }

    public AppClassifier(ChatModel model, ChatModel chatModel, String language) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(language, "language");
        this.model = model;
        this.fallback = chatModel;
        this.language = language;
    }

    public /* synthetic */ AppClassifier(ChatModel chatModel, ChatModel chatModel2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, (i & 2) != 0 ? null : chatModel2, (i & 4) != 0 ? "English" : str);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ab -> B:34:0x00ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object classify(final java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r10, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, com.wangzan101.mika.core.device.access.AppClassification>> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.wangzan101.mika.core.device.access.AppClassifier.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r11
            com.wangzan101.mika.core.device.access.AppClassifier$classify$1 r0 = (com.wangzan101.mika.core.device.access.AppClassifier.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            com.wangzan101.mika.core.device.access.AppClassifier$classify$1 r0 = new com.wangzan101.mika.core.device.access.AppClassifier$classify$1
            r0.<init>(r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r9 = r0.L$2
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r10 = r0.L$1
            kotlinx.serialization.json.JsonObject r10 = (kotlinx.serialization.json.JsonObject) r10
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.util.concurrent.CancellationException -> L38 java.lang.Exception -> Lb2
            goto Lae
        L38:
            r9 = move-exception
            goto Lbf
        L3b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L43:
            kotlin.ResultKt.throwOnFailure(r11)
            boolean r11 = r10.isEmpty()
            if (r11 == 0) goto L51
            java.util.Map r9 = kotlin.collections.MapsKt.emptyMap()
            return r9
        L51:
            kotlinx.serialization.json.JsonObjectBuilder r11 = new kotlinx.serialization.json.JsonObjectBuilder
            r11.<init>()
            java.lang.String r2 = "language"
            java.lang.String r5 = r9.language
            kotlinx.serialization.json.JsonElementBuildersKt.put(r11, r2, r5)
            com.wangzan101.mika.core.device.access.AppClassifier$$ExternalSyntheticLambda0 r2 = new com.wangzan101.mika.core.device.access.AppClassifier$$ExternalSyntheticLambda0
            r2.<init>()
            java.lang.String r5 = "apps"
            kotlinx.serialization.json.JsonElementBuildersKt.putJsonArray(r11, r5, r2)
            kotlinx.serialization.json.JsonObject r11 = r11.build()
            r2 = 2
            com.wangzan101.mika.core.model.ChatModel[] r2 = new com.wangzan101.mika.core.model.ChatModel[r2]
            com.wangzan101.mika.core.model.ChatModel r5 = r9.model
            r6 = 0
            r2[r6] = r5
            com.wangzan101.mika.core.model.ChatModel r9 = r9.fallback
            if (r9 == 0) goto L79
            if (r9 != r5) goto L7a
        L79:
            r9 = r4
        L7a:
            r2[r3] = r9
            java.util.List r9 = kotlin.collections.CollectionsKt.listOfNotNull(r2)
            java.util.Iterator r9 = r9.iterator()
            r8 = r11
            r11 = r10
            r10 = r8
        L87:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto Lc0
            java.lang.Object r2 = r9.next()
            com.wangzan101.mika.core.model.ChatModel r2 = (com.wangzan101.mika.core.model.ChatModel) r2
            com.wangzan101.mika.core.device.access.AppClassifier$classify$result$1 r5 = new com.wangzan101.mika.core.device.access.AppClassifier$classify$result$1     // Catch: java.util.concurrent.CancellationException -> L38 java.lang.Exception -> Lb1
            r5.<init>(r2, r10, r11, r4)     // Catch: java.util.concurrent.CancellationException -> L38 java.lang.Exception -> Lb1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5     // Catch: java.util.concurrent.CancellationException -> L38 java.lang.Exception -> Lb1
            r0.L$0 = r11     // Catch: java.util.concurrent.CancellationException -> L38 java.lang.Exception -> Lb1
            r0.L$1 = r10     // Catch: java.util.concurrent.CancellationException -> L38 java.lang.Exception -> Lb1
            r0.L$2 = r9     // Catch: java.util.concurrent.CancellationException -> L38 java.lang.Exception -> Lb1
            r0.label = r3     // Catch: java.util.concurrent.CancellationException -> L38 java.lang.Exception -> Lb1
            r6 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r2 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r6, r5, r0)     // Catch: java.util.concurrent.CancellationException -> L38 java.lang.Exception -> Lb1
            if (r2 != r1) goto Lab
            return r1
        Lab:
            r8 = r2
            r2 = r11
            r11 = r8
        Lae:
            java.util.Map r11 = (java.util.Map) r11     // Catch: java.util.concurrent.CancellationException -> L38 java.lang.Exception -> Lb2
            goto Lb3
        Lb1:
            r2 = r11
        Lb2:
            r11 = r4
        Lb3:
            if (r11 == 0) goto Lbd
            boolean r5 = r11.isEmpty()
            if (r5 == 0) goto Lbc
            goto Lbd
        Lbc:
            return r11
        Lbd:
            r11 = r2
            goto L87
        Lbf:
            throw r9
        Lc0:
            java.util.Map r9 = kotlin.collections.MapsKt.emptyMap()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.device.access.AppClassifier.classify(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit classify$lambda$3$lambda$2(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_PACKAGE, str);
            JsonElementBuildersKt.put(jsonObjectBuilder, "label", str2);
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: AppClassifier.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/device/access/AppClassifier$Companion;", "", "<init>", "()V", "parse", "", "", "Lcom/wangzan101/mika/core/device/access/AppClassification;", "raw", "packages", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00bd A[Catch: all -> 0x00ff, TryCatch #0 {all -> 0x00ff, blocks: (B:3:0x000c, B:4:0x0050, B:6:0x0056, B:8:0x006b, B:10:0x0071, B:13:0x0079, B:16:0x0080, B:18:0x008a, B:20:0x0090, B:22:0x0096, B:23:0x00a0, B:25:0x00a6, B:29:0x00b9, B:32:0x00bf, B:34:0x00cc, B:36:0x00d2, B:39:0x00da, B:31:0x00bd, B:41:0x00ed, B:42:0x00f2), top: B:51:0x000c }] */
        public final Map<String, AppClassification> parse(String raw, Set<String> packages) {
            Object objM9749constructorimpl;
            JsonPrimitive jsonPrimitive;
            String content;
            AppCategory appCategory;
            JsonPrimitive jsonPrimitive2;
            JsonPrimitive jsonPrimitive3;
            String content2;
            AppCategory next;
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(packages, "packages");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                JsonArray jsonArray = JsonElementKt.getJsonArray(Json.INSTANCE.parseToJsonElement(StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) raw).toString(), (CharSequence) "```json"), (CharSequence) "```"), (CharSequence) "```")).toString()));
                ArrayList arrayList = new ArrayList();
                Iterator<JsonElement> it = jsonArray.iterator();
                while (it.hasNext()) {
                    JsonObject jsonObject = JsonElementKt.getJsonObject(it.next());
                    JsonElement jsonElement = (JsonElement) jsonObject.get((Object) MainScreenWatch.KEY_PACKAGE);
                    Pair pair = null;
                    pair = null;
                    pair = null;
                    content = null;
                    String content3 = null;
                    pair = null;
                    if (jsonElement != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content = jsonPrimitive.getContent()) != null && packages.contains(content)) {
                        JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "category");
                        if (jsonElement2 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (content2 = jsonPrimitive3.getContent()) == null) {
                            appCategory = AppCategory.Unknown;
                        } else {
                            Iterator<AppCategory> it2 = AppCategory.getEntries().iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!Intrinsics.areEqual(next.name(), content2));
                            appCategory = next;
                            if (appCategory == null) {
                                appCategory = AppCategory.Unknown;
                            }
                        }
                        AppCategory appCategory2 = appCategory;
                        JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) HelperHandoff.KEY_REASON);
                        if (jsonElement3 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null) {
                            content3 = jsonPrimitive2.getContent();
                        }
                        if (content3 == null) {
                            content3 = "";
                        }
                        pair = TuplesKt.to(content, new AppClassification(appCategory2, StringsKt.take(content3, 240), false, 4, null));
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                objM9749constructorimpl = Result.m9749constructorimpl(MapsKt.toMap(arrayList));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Map mapEmptyMap = MapsKt.emptyMap();
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = mapEmptyMap;
            }
            return (Map) objM9749constructorimpl;
        }
    }
}
