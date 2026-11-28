package com.wangzan101.mika.voice;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: FunAsrProtocol.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/voice/FunAsrProtocol;", "Lcom/wangzan101/mika/voice/LiveAsrProtocol;", "language", "Lcom/wangzan101/mika/voice/AsrLanguage;", "<init>", "(Lcom/wangzan101/mika/voice/AsrLanguage;)V", "final", "", "lockedCount", "", "stitch", "Lcom/wangzan101/mika/voice/PartialStitch;", "opening", "", "closing", "read", "Lcom/wangzan101/mika/voice/LiveAsrUpdate;", "message", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FunAsrProtocol implements LiveAsrProtocol {
    public static final int DEFAULT_PORT = 10095;
    public static final String DEPLOY_GUIDE = "https://github.com/Arvindvincentz/mika-phone/blob/main/docs/dev/live-asr.md";
    private String final;
    private final AsrLanguage language;
    private int lockedCount;
    private final PartialStitch stitch;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public FunAsrProtocol() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public FunAsrProtocol(AsrLanguage language) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.language = language;
        this.stitch = new PartialStitch();
    }

    public /* synthetic */ FunAsrProtocol(AsrLanguage asrLanguage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AsrLanguage.Auto : asrLanguage);
    }

    @Override // com.wangzan101.mika.voice.LiveAsrProtocol
    public long getPacketGapMs() {
        return LiveAsrProtocol.DefaultImpls.getPacketGapMs(this);
    }

    @Override // com.wangzan101.mika.voice.LiveAsrProtocol
    public List<String> opening() {
        String[] strArr = new String[2];
        AsrLanguage asrLanguage = this.language;
        String str = null;
        if (asrLanguage == AsrLanguage.Auto) {
            asrLanguage = null;
        }
        if (asrLanguage != null) {
            str = "LANGUAGE:" + asrLanguage.getFunAsrName();
        }
        strArr[0] = str;
        strArr[1] = "START";
        return CollectionsKt.listOfNotNull((Object[]) strArr);
    }

    @Override // com.wangzan101.mika.voice.LiveAsrProtocol
    public List<String> closing() {
        return CollectionsKt.listOf("STOP");
    }

    @Override // com.wangzan101.mika.voice.LiveAsrProtocol
    public LiveAsrUpdate read(String message) {
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        JsonPrimitive jsonPrimitive2;
        String contentOrNull2;
        JsonPrimitive jsonPrimitive3;
        String contentOrNull3;
        JsonPrimitive jsonPrimitive4;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive5;
        String contentOrNull4;
        JsonPrimitive jsonPrimitive6;
        Intrinsics.checkNotNullParameter(message, "message");
        JsonObject jsonObject = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(message));
        JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) NotificationCompat.CATEGORY_EVENT);
        Long longOrNull = null;
        String contentOrNull5 = (jsonElement2 == null || (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive6);
        if (Intrinsics.areEqual(contentOrNull5, "started")) {
            return LiveAsrUpdate.Started.INSTANCE;
        }
        if (Intrinsics.areEqual(contentOrNull5, "stopped")) {
            String str = this.final;
            return new LiveAsrUpdate.Ended(str != null ? str : "");
        }
        if (contentOrNull5 != null) {
            return LiveAsrUpdate.None.INSTANCE;
        }
        Object obj = jsonObject.get((Object) "sentences");
        Iterable<JsonElement> iterableEmptyList = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement3 : iterableEmptyList) {
            JsonObject jsonObject2 = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
            String string = (jsonObject2 == null || (jsonElement = (JsonElement) jsonObject2.get((Object) "text")) == null || (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (contentOrNull4 = JsonElementKt.getContentOrNull(jsonPrimitive5)) == null) ? null : StringsKt.trim((CharSequence) contentOrNull4).toString();
            if (string != null) {
                arrayList.add(string);
            }
        }
        ArrayList arrayList2 = arrayList;
        String strJoinAsr = LiveAsrKt.joinAsr(arrayList2);
        JsonElement jsonElement4 = (JsonElement) jsonObject.get((Object) "is_final");
        if ((jsonElement4 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null) ? false : Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive4), (Object) true)) {
            this.final = strJoinAsr;
            return new LiveAsrUpdate.Text(strJoinAsr, "");
        }
        JsonElement jsonElement5 = (JsonElement) jsonObject.get((Object) "partial");
        String string2 = (jsonElement5 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement5)) == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) ? null : StringsKt.trim((CharSequence) contentOrNull3).toString();
        if (string2 == null) {
            string2 = "";
        }
        if (arrayList2.size() != this.lockedCount) {
            this.lockedCount = arrayList2.size();
            this.stitch.reset();
        }
        PartialStitch partialStitch = this.stitch;
        JsonElement jsonElement6 = (JsonElement) jsonObject.get((Object) "partial_start_ms");
        Long longOrNull2 = (jsonElement6 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement6)) == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) ? null : StringsKt.toLongOrNull(contentOrNull2);
        JsonElement jsonElement7 = (JsonElement) jsonObject.get((Object) "duration_ms");
        if (jsonElement7 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            longOrNull = StringsKt.toLongOrNull(contentOrNull);
        }
        partialStitch.feed(string2, longOrNull2, longOrNull);
        return new LiveAsrUpdate.Text(LiveAsrKt.joinAsr(CollectionsKt.listOf((Object[]) new String[]{strJoinAsr, this.stitch.getCarried()})), string2.length() == 0 ? "" : this.stitch.getTail());
    }

    /* JADX INFO: compiled from: FunAsrProtocol.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/FunAsrProtocol$Companion;", "", "<init>", "()V", "DEPLOY_GUIDE", "", "DEFAULT_PORT", "", "hostOf", ImagesContract.URL, "normalize", "input", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String hostOf(String url) {
            Object objM9749constructorimpl;
            String str;
            Intrinsics.checkNotNullParameter(url, "url");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                URI uri = new URI(url);
                String host = uri.getHost();
                if (uri.getPort() > 0) {
                    str = ":" + uri.getPort();
                } else {
                    str = "";
                }
                objM9749constructorimpl = Result.m9749constructorimpl(host + str);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Object obj = url;
            if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
                obj = objM9749constructorimpl;
            }
            return (String) obj;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
        
            if (r10.equals(androidx.webkit.ProxyConfig.MATCH_HTTPS) == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00b7, code lost:
        
            if (r10.equals(androidx.webkit.ProxyConfig.MATCH_HTTP) == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
        
            if (r10.equals("wss") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00c7, code lost:
        
            if (r10.equals("ws") != false) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00c9, code lost:
        
            r8 = "ws";
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String normalize(java.lang.String r10) {
            /*
                Method dump skipped, instruction units count: 380
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.FunAsrProtocol.Companion.normalize(java.lang.String):java.lang.String");
        }
    }
}
