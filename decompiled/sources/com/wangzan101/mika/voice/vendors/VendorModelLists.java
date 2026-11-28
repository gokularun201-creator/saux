package com.wangzan101.mika.voice.vendors;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.cap.transcribe.TranscribeCapabilityKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.plugin.PluginManifest;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.ListedModel;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCredentials;
import com.wangzan101.mika.voice.model.VoiceListing;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelLister;
import com.wangzan101.mika.voice.model.VoiceService;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: VendorModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2*\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00110\u0010\"\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0011H\u0082@¢\u0006\u0002\u0010\u0012JJ\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2*\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00110\u0010\"\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0011H\u0082@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000eH\u0002J4\u0010\u0018\u001a\u0004\u0018\u0001H\u0019\"\u0004\b\u0000\u0010\u00192\u001c\u0010\u001a\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00190\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bH\u0082@¢\u0006\u0002\u0010\u001dJ\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!*\u0004\u0018\u00010\fH\u0002J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0!*\u0004\u0018\u00010\fH\u0002J\u0015\u0010$\u001a\u0004\u0018\u00010%*\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010&J'\u0010'\u001a\u0004\u0018\u00010\u000e*\u00020\"2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0010\"\u00020\u000eH\u0002¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010+\u001a\u00020\fJ.\u0010,\u001a\b\u0012\u0004\u0012\u00020-0!2\u0006\u0010+\u001a\u00020\f2\u0018\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u001bJ\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u00100\u001a\u00020\u000eJ\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u00100\u001a\u00020\u000eJ\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u00100\u001a\u00020\u000eJ\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u000eJ\u000e\u00106\u001a\u0002042\u0006\u00105\u001a\u00020\u000eJ\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020-0!2\u0006\u0010+\u001a\u00020\fJ\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e0!2\u0006\u0010+\u001a\u00020\fJ\u000e\u00107\u001a\u0002042\u0006\u00105\u001a\u00020\u000eJ\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020-0!2\u0006\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\fJ,\u0010<\u001a \u0012\u0004\u0012\u00020\u000e\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00110!0=2\u0006\u0010+\u001a\u00020\fJF\u0010A\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0=0\u00112\u0006\u0010B\u001a\u00020\u000e2\u0018\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00110!J\u000e\u00109\u001a\u0002042\u0006\u00105\u001a\u00020\u000eJ\u0014\u0010D\u001a\b\u0012\u0004\u0012\u00020-0!2\u0006\u0010+\u001a\u00020\fJ \u0010E\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00110!2\u0006\u0010+\u001a\u00020\fJ\u0010\u0010F\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\u000eJ\u0014\u0010G\u001a\b\u0012\u0004\u0012\u00020-0!2\u0006\u0010+\u001a\u00020\fJ\u0010\u0010G\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\u000eJ \u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00110!2\u0006\u0010+\u001a\u00020\fJ\u000e\u0010K\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020\u000eJ\u0006\u0010M\u001a\u000204J\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020-0!2\u0006\u0010+\u001a\u00020\fJ\u000e\u0010N\u001a\u0002042\u0006\u0010O\u001a\u00020\u000eJ*\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00110!2\u0006\u0010+\u001a\u00020\f2\b\b\u0002\u0010Q\u001a\u00020RJ\u0006\u0010S\u001a\u000204R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000e0!¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u000e\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020UX\u0082T¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/wangzan101/mika/voice/vendors/VendorModelLists;", "", "<init>", "()V", "JSON", "Lokhttp3/MediaType;", "STT", "", "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "TTS", "RT", "get", "Lkotlinx/serialization/json/JsonElement;", ImagesContract.URL, "", "headers", "", "Lkotlin/Pair;", "(Ljava/lang/String;[Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "post", "body", "(Ljava/lang/String;Ljava/lang/String;[Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "text", "optional", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bearer", "key", "array", "", "Lkotlinx/serialization/json/JsonObject;", "strings", "bool", "", "(Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Boolean;", "first", "keys", "(Lkotlinx/serialization/json/JsonObject;[Ljava/lang/String;)Ljava/lang/String;", "entries", "root", "openAiShaped", "Lcom/wangzan101/mika/voice/model/ListedModel;", "caps", "openAiCaps", "id", "groqCaps", "miniMaxCaps", "openAi", "Lcom/wangzan101/mika/voice/model/VoiceModelLister;", "base", "groq", "gemini", "geminiVoices", "siliconFlow", AudioCapabilityKt.AUDIO, "stt", "siliconFlowVoices", "", "SILICONFLOW_VOICES", "getSILICONFLOW_VOICES", "()Ljava/util/List;", "siliconFlowModelVoices", ProviderStore.USE_MODEL, "custom", "elevenLabsModels", "elevenLabsVoices", "elevenLabs", "deepgram", "DEEPGRAM_VOICE", "Lkotlin/text/Regex;", "miniMaxVoices", "hostOf", "endpoint", "miniMax", "bailian", "host", "azureVoices", "locale", "Ljava/util/Locale;", "azure", "PAGES", "", "PAGE_SIZE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VendorModelLists {
    private static final int PAGES = 10;
    private static final int PAGE_SIZE = 100;
    public static final VendorModelLists INSTANCE = new VendorModelLists();
    private static final MediaType JSON = MediaType.INSTANCE.get("application/json; charset=utf-8");
    private static final Set<VoiceCapability> STT = SetsKt.setOf(VoiceCapability.STT);
    private static final Set<VoiceCapability> TTS = SetsKt.setOf(VoiceCapability.TTS);
    private static final Set<VoiceCapability> RT = SetsKt.setOf(VoiceCapability.REALTIME);
    private static final List<String> SILICONFLOW_VOICES = CollectionsKt.listOf((Object[]) new String[]{"alex", "anna", "bella", "benjamin", "charles", "claire", "david", "diana"});
    private static final Regex DEEPGRAM_VOICE = new Regex("(.+)-[a-z]+-[a-z]{2}(?:-[a-z]+)?");
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists", f = "VendorModelLists.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "get", n = {}, s = {})
    static final class C18421 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18421(Continuation<? super C18421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendorModelLists.this.get(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$optional$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists", f = "VendorModelLists.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "optional", n = {}, s = {})
    static final class C18461<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C18461(Continuation<? super C18461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendorModelLists.this.optional(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$post$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists", f = "VendorModelLists.kt", i = {}, l = {44}, m = "post", n = {}, s = {})
    static final class C18471 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18471(Continuation<? super C18471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendorModelLists.this.post(null, null, null, this);
        }
    }

    private VendorModelLists() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object get(String str, Pair<String, String>[] pairArr, Continuation<? super JsonElement> continuation) {
        C18421 c18421;
        if (continuation instanceof C18421) {
            c18421 = (C18421) continuation;
            if ((c18421.label & Integer.MIN_VALUE) != 0) {
                c18421.label -= Integer.MIN_VALUE;
            } else {
                c18421 = new C18421(continuation);
            }
        } else {
            c18421 = new C18421(continuation);
        }
        C18421 c18422 = c18421;
        Object objText$default = c18422.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18422.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objText$default);
            Request.Builder builderUrl = new Request.Builder().url(str);
            for (Pair<String, String> pair : pairArr) {
                builderUrl.header(pair.component1(), pair.component2());
            }
            Request requestBuild = builderUrl.get().build();
            VendorHttp vendorHttp = VendorHttp.INSTANCE;
            c18422.L$0 = this;
            c18422.label = 1;
            objText$default = VendorHttp.text$default(vendorHttp, requestBuild, null, c18422, 2, null);
            if (objText$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (VendorModelLists) c18422.L$0;
            ResultKt.throwOnFailure(objText$default);
        }
        return this.parse((String) objText$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object post(String str, String str2, Pair<String, String>[] pairArr, Continuation<? super JsonElement> continuation) {
        C18471 c18471;
        if (continuation instanceof C18471) {
            c18471 = (C18471) continuation;
            if ((c18471.label & Integer.MIN_VALUE) != 0) {
                c18471.label -= Integer.MIN_VALUE;
            } else {
                c18471 = new C18471(continuation);
            }
        } else {
            c18471 = new C18471(continuation);
        }
        C18471 c18472 = c18471;
        Object objText$default = c18472.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18472.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objText$default);
            Request.Builder builderUrl = new Request.Builder().url(str);
            for (Pair<String, String> pair : pairArr) {
                builderUrl.header(pair.component1(), pair.component2());
            }
            Request requestBuild = builderUrl.post(RequestBody.INSTANCE.create(str2, JSON)).build();
            VendorHttp vendorHttp = VendorHttp.INSTANCE;
            c18472.L$0 = this;
            c18472.label = 1;
            objText$default = VendorHttp.text$default(vendorHttp, requestBuild, null, c18472, 2, null);
            if (objText$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (VendorModelLists) c18472.L$0;
            ResultKt.throwOnFailure(objText$default);
        }
        return this.parse((String) objText$default);
    }

    private final JsonElement parse(String text) throws ModelError.BadResponse {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            VendorModelLists vendorModelLists = this;
            objM9749constructorimpl = Result.m9749constructorimpl(VendorHttp.INSTANCE.getJson().parseToJsonElement(text));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl == null) {
            return (JsonElement) objM9749constructorimpl;
        }
        throw new ModelError.BadResponse("list response is not JSON", thM9752exceptionOrNullimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object optional(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C18461 c18461;
        if (continuation instanceof C18461) {
            c18461 = (C18461) continuation;
            if ((c18461.label & Integer.MIN_VALUE) != 0) {
                c18461.label -= Integer.MIN_VALUE;
            } else {
                c18461 = new C18461(continuation);
            }
        } else {
            c18461 = new C18461(continuation);
        }
        Object objInvoke = c18461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18461.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                c18461.label = 1;
                objInvoke = function1.invoke(c18461);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            return objInvoke;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, String> bearer(String key) {
        return TuplesKt.to("Authorization", "Bearer " + key);
    }

    private final List<JsonObject> array(JsonElement jsonElement) {
        ArrayList arrayList = null;
        JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (jsonArray != null) {
            ArrayList arrayList2 = new ArrayList();
            for (JsonElement jsonElement2 : jsonArray) {
                JsonObject jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                if (jsonObject != null) {
                    arrayList2.add(jsonObject);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    private final List<String> strings(JsonElement jsonElement) {
        String content;
        ArrayList arrayList = null;
        JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (jsonArray != null) {
            ArrayList arrayList2 = new ArrayList();
            for (JsonElement jsonElement2 : jsonArray) {
                JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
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
                    arrayList2.add(content);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean bool(JsonElement jsonElement) {
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getBooleanOrNull(jsonPrimitive);
        }
        return null;
    }

    private final String first(JsonObject jsonObject, String... strArr) {
        String str;
        int length = strArr.length;
        int i = 0;
        while (true) {
            str = null;
            if (i >= length) {
                break;
            }
            String strString = VendorHttp.INSTANCE.string((JsonElement) jsonObject.get((Object) strArr[i]));
            if (strString != null && !StringsKt.isBlank(strString)) {
                str = strString;
            }
            if (str != null) {
                break;
            }
            i++;
        }
        return str;
    }

    public final List<JsonObject> entries(JsonElement root) {
        List<JsonObject> list;
        Intrinsics.checkNotNullParameter(root, "root");
        if (root instanceof JsonArray) {
            return array(root);
        }
        if (!(root instanceof JsonObject)) {
            return CollectionsKt.emptyList();
        }
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{McpCategory.DATA, "models", "voices", "result"}).iterator();
        do {
            list = null;
            if (!it.hasNext()) {
                break;
            }
            List<JsonObject> listArray = INSTANCE.array((JsonElement) ((JsonObject) root).get(it.next()));
            list = listArray.isEmpty() ? null : listArray;
        } while (list == null);
        return list == null ? array(VendorHttp.INSTANCE.path(root, "output", "models")) : list;
    }

    public final List<ListedModel> openAiShaped(JsonElement root, Function1<? super String, ? extends Set<? extends VoiceCapability>> caps) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(caps, "caps");
        List<JsonObject> listEntries = entries(root);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listEntries.iterator();
        while (it.hasNext()) {
            String strFirst = INSTANCE.first((JsonObject) it.next(), "id", "model_id", ProviderStore.USE_MODEL);
            if (strFirst != null) {
                arrayList.add(strFirst);
            }
        }
        List<String> listSorted = CollectionsKt.sorted(CollectionsKt.distinct(arrayList));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
        for (String str : listSorted) {
            arrayList2.add(new ListedModel(str, str, caps.invoke(str), null, null, 24, null));
        }
        return arrayList2;
    }

    public final Set<VoiceCapability> openAiCaps(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String lowerCase = id.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "realtime", false, 2, (Object) null)) {
            return RT;
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) TranscribeCapabilityKt.TRANSCRIBE, false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "whisper", false, 2, (Object) null)) {
            return STT;
        }
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "tts", false, 2, (Object) null) ? TTS : SetsKt.emptySet();
    }

    public final Set<VoiceCapability> groqCaps(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String lowerCase = id.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "whisper", false, 2, (Object) null)) {
            return STT;
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "tts", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "orpheus", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "playai", false, 2, (Object) null)) {
            return TTS;
        }
        return SetsKt.emptySet();
    }

    public final Set<VoiceCapability> miniMaxCaps(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String lowerCase = id.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.startsWith$default(lowerCase, "speech-", false, 2, (Object) null) ? TTS : SetsKt.emptySet();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$openAi$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18451 implements VoiceModelLister {
        final /* synthetic */ String $base;

        C18451(String str) {
            this.$base = str;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$openAi$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VendorModelLists.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class C03151 extends FunctionReferenceImpl implements Function1<String, Set<? extends VoiceCapability>> {
            C03151(Object obj) {
                super(1, obj, VendorModelLists.class, "openAiCaps", "openAiCaps(Ljava/lang/String;)Ljava/util/Set;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Set<VoiceCapability> invoke(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((VendorModelLists) this.receiver).openAiCaps(p0);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.model.VoiceModelLister
        public final Object list(VoiceService voiceService, VoiceCredentials voiceCredentials, List<VoiceModel> list, Continuation<? super VoiceListing> continuation) {
            VendorModelLists$openAi$1$list$1 vendorModelLists$openAi$1$list$1;
            VendorModelLists vendorModelLists;
            if (continuation instanceof VendorModelLists$openAi$1$list$1) {
                vendorModelLists$openAi$1$list$1 = (VendorModelLists$openAi$1$list$1) continuation;
                if ((vendorModelLists$openAi$1$list$1.label & Integer.MIN_VALUE) != 0) {
                    vendorModelLists$openAi$1$list$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorModelLists$openAi$1$list$1 = new VendorModelLists$openAi$1$list$1(this, continuation);
                }
            } else {
                vendorModelLists$openAi$1$list$1 = new VendorModelLists$openAi$1$list$1(this, continuation);
            }
            Object obj = vendorModelLists$openAi$1$list$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorModelLists$openAi$1$list$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VendorModelLists vendorModelLists2 = VendorModelLists.INSTANCE;
                VendorModelLists vendorModelLists3 = VendorModelLists.INSTANCE;
                String str = StringsKt.trimEnd(this.$base, IOUtils.DIR_SEPARATOR_UNIX) + "/models";
                Pair[] pairArr = {VendorModelLists.INSTANCE.bearer(voiceCredentials.getApiKey())};
                vendorModelLists$openAi$1$list$1.L$0 = vendorModelLists2;
                vendorModelLists$openAi$1$list$1.label = 1;
                Object obj2 = vendorModelLists3.get(str, pairArr, vendorModelLists$openAi$1$list$1);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = obj2;
                vendorModelLists = vendorModelLists2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorModelLists = (VendorModelLists) vendorModelLists$openAi$1$list$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return new VoiceListing(vendorModelLists.openAiShaped((JsonElement) obj, new C03151(VendorModelLists.INSTANCE)), null, null, 6, null);
        }
    }

    public final VoiceModelLister openAi(String base) {
        Intrinsics.checkNotNullParameter(base, "base");
        return new C18451(base);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$groq$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18431 implements VoiceModelLister {
        final /* synthetic */ String $base;

        C18431(String str) {
            this.$base = str;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$groq$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VendorModelLists.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class C03141 extends FunctionReferenceImpl implements Function1<String, Set<? extends VoiceCapability>> {
            C03141(Object obj) {
                super(1, obj, VendorModelLists.class, "groqCaps", "groqCaps(Ljava/lang/String;)Ljava/util/Set;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Set<VoiceCapability> invoke(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((VendorModelLists) this.receiver).groqCaps(p0);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.model.VoiceModelLister
        public final Object list(VoiceService voiceService, VoiceCredentials voiceCredentials, List<VoiceModel> list, Continuation<? super VoiceListing> continuation) {
            VendorModelLists$groq$1$list$1 vendorModelLists$groq$1$list$1;
            VendorModelLists vendorModelLists;
            if (continuation instanceof VendorModelLists$groq$1$list$1) {
                vendorModelLists$groq$1$list$1 = (VendorModelLists$groq$1$list$1) continuation;
                if ((vendorModelLists$groq$1$list$1.label & Integer.MIN_VALUE) != 0) {
                    vendorModelLists$groq$1$list$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorModelLists$groq$1$list$1 = new VendorModelLists$groq$1$list$1(this, continuation);
                }
            } else {
                vendorModelLists$groq$1$list$1 = new VendorModelLists$groq$1$list$1(this, continuation);
            }
            Object obj = vendorModelLists$groq$1$list$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorModelLists$groq$1$list$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VendorModelLists vendorModelLists2 = VendorModelLists.INSTANCE;
                VendorModelLists vendorModelLists3 = VendorModelLists.INSTANCE;
                String str = StringsKt.trimEnd(this.$base, IOUtils.DIR_SEPARATOR_UNIX) + "/models";
                Pair[] pairArr = {VendorModelLists.INSTANCE.bearer(voiceCredentials.getApiKey())};
                vendorModelLists$groq$1$list$1.L$0 = vendorModelLists2;
                vendorModelLists$groq$1$list$1.label = 1;
                Object obj2 = vendorModelLists3.get(str, pairArr, vendorModelLists$groq$1$list$1);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = obj2;
                vendorModelLists = vendorModelLists2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorModelLists = (VendorModelLists) vendorModelLists$groq$1$list$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return new VoiceListing(vendorModelLists.openAiShaped((JsonElement) obj, new C03141(VendorModelLists.INSTANCE)), null, null, 6, null);
        }
    }

    public final VoiceModelLister groq(String base) {
        Intrinsics.checkNotNullParameter(base, "base");
        return new C18431(base);
    }

    public final List<ListedModel> gemini(JsonElement root) {
        String strRemovePrefix;
        Set<VoiceCapability> setEmptySet;
        Intrinsics.checkNotNullParameter(root, "root");
        List<JsonObject> listEntries = entries(root);
        ArrayList arrayList = new ArrayList();
        for (JsonObject jsonObject : listEntries) {
            VendorModelLists vendorModelLists = INSTANCE;
            String strFirst = vendorModelLists.first(jsonObject, "name");
            ListedModel listedModel = null;
            if (strFirst != null && (strRemovePrefix = StringsKt.removePrefix(strFirst, (CharSequence) "models/")) != null) {
                List<String> listStrings = vendorModelLists.strings((JsonElement) jsonObject.get((Object) "supportedGenerationMethods"));
                if (listStrings.isEmpty() || listStrings.contains("generateContent")) {
                    String lowerCase = strRemovePrefix.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String str = lowerCase;
                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) "tts", false, 2, (Object) null)) {
                        setEmptySet = TTS;
                    } else {
                        setEmptySet = (StringsKt.contains$default((CharSequence) str, (CharSequence) "image", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "gemma", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "embedding", false, 2, (Object) null) || !StringsKt.startsWith$default(lowerCase, "gemini", false, 2, (Object) null)) ? SetsKt.emptySet() : STT;
                    }
                    Set<VoiceCapability> set = setEmptySet;
                    String strFirst2 = vendorModelLists.first(jsonObject, "displayName");
                    listedModel = new ListedModel(strRemovePrefix, strFirst2 == null ? strRemovePrefix : strFirst2, set, null, null, 24, null);
                }
            }
            if (listedModel != null) {
                arrayList.add(listedModel);
            }
        }
        return arrayList;
    }

    public final List<String> geminiVoices(JsonElement root) {
        Intrinsics.checkNotNullParameter(root, "root");
        List<JsonObject> listEntries = entries(root);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listEntries.iterator();
        while (it.hasNext()) {
            String strFirst = INSTANCE.first((JsonObject) it.next(), "voiceName", "name", "id");
            String strSubstringAfterLast$default = strFirst != null ? StringsKt.substringAfterLast$default(strFirst, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null) : null;
            if (strSubstringAfterLast$default != null) {
                arrayList.add(strSubstringAfterLast$default);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$gemini$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18412 implements VoiceModelLister {
        final /* synthetic */ String $base;

        C18412(String str) {
            this.$base = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x007c  */
        /* JADX WARN: Code duplicated, block: B:22:0x0087  */
        /* JADX WARN: Code duplicated, block: B:23:0x0089  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x00da  */
        /* JADX WARN: Code duplicated, block: B:30:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:32:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:33:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00c1 -> B:27:0x00c4). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.wangzan101.mika.voice.model.VoiceModelLister
        public final java.lang.Object list(com.wangzan101.mika.voice.model.VoiceService r11, com.wangzan101.mika.voice.model.VoiceCredentials r12, java.util.List<com.wangzan101.mika.voice.model.VoiceModel> r13, kotlin.coroutines.Continuation<? super com.wangzan101.mika.voice.model.VoiceListing> r14) {
            /*
                Method dump skipped, instruction units count: 300
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.vendors.VendorModelLists.C18412.list(com.wangzan101.mika.voice.model.VoiceService, com.wangzan101.mika.voice.model.VoiceCredentials, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$gemini$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: VendorModelLists.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists$gemini$2$1", f = "VendorModelLists.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super List<? extends String>>, Object> {
            final /* synthetic */ String $b;
            final /* synthetic */ Pair<String, String> $key;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(String str, Pair<String, String> pair, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.$b = str;
                this.$key = pair;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.$b, this.$key, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends String>> continuation) {
                return invoke2((Continuation<? super List<String>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Continuation<? super List<String>> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                VendorModelLists vendorModelLists;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    VendorModelLists vendorModelLists2 = VendorModelLists.INSTANCE;
                    VendorModelLists vendorModelLists3 = VendorModelLists.INSTANCE;
                    String str = this.$b + "/voices";
                    Pair[] pairArr = {this.$key};
                    this.L$0 = vendorModelLists2;
                    this.label = 1;
                    Object obj2 = vendorModelLists3.get(str, pairArr, this);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = obj2;
                    vendorModelLists = vendorModelLists2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    vendorModelLists = (VendorModelLists) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return vendorModelLists.geminiVoices((JsonElement) obj);
            }
        }
    }

    public final VoiceModelLister gemini(String base) {
        Intrinsics.checkNotNullParameter(base, "base");
        return new C18412(base);
    }

    public final List<ListedModel> siliconFlow(JsonElement audio, JsonElement stt) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        Intrinsics.checkNotNullParameter(stt, "stt");
        List<JsonObject> listEntries = entries(stt);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listEntries.iterator();
        while (it.hasNext()) {
            String strFirst = INSTANCE.first((JsonObject) it.next(), "id");
            if (strFirst != null) {
                arrayList.add(strFirst);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<JsonObject> listEntries2 = entries(audio);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = listEntries2.iterator();
        while (it2.hasNext()) {
            String strFirst2 = INSTANCE.first((JsonObject) it2.next(), "id");
            if (strFirst2 != null) {
                arrayList2.add(strFirst2);
            }
        }
        List<String> listSorted = CollectionsKt.sorted(CollectionsKt.distinct(arrayList2));
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
        for (String str : listSorted) {
            arrayList3.add(new ListedModel(str, str, set.contains(str) ? STT : TTS, null, null, 24, null));
        }
        return arrayList3;
    }

    public final Map<String, List<Pair<String, String>>> siliconFlowVoices(JsonElement root) {
        Triple triple;
        Intrinsics.checkNotNullParameter(root, "root");
        List<JsonObject> listEntries = entries(root);
        ArrayList<Triple> arrayList = new ArrayList();
        for (JsonObject jsonObject : listEntries) {
            VendorModelLists vendorModelLists = INSTANCE;
            String strFirst = vendorModelLists.first(jsonObject, "uri");
            if (strFirst == null) {
                triple = null;
            } else {
                String strFirst2 = vendorModelLists.first(jsonObject, ProviderStore.USE_MODEL);
                if (strFirst2 == null) {
                    strFirst2 = "";
                }
                String strFirst3 = vendorModelLists.first(jsonObject, "customName", "name");
                if (strFirst3 == null) {
                    strFirst3 = strFirst;
                }
                triple = new Triple(strFirst2, strFirst, strFirst3);
            }
            if (triple != null) {
                arrayList.add(triple);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Triple triple2 : arrayList) {
            String str = (String) triple2.getFirst();
            Object obj = linkedHashMap.get(str);
            if (obj == null) {
                obj = (List) new ArrayList();
                linkedHashMap.put(str, obj);
            }
            ((List) obj).add(TuplesKt.to(triple2.getSecond(), triple2.getThird()));
        }
        return linkedHashMap;
    }

    public final List<String> getSILICONFLOW_VOICES() {
        return SILICONFLOW_VOICES;
    }

    public final Pair<List<String>, Map<String, String>> siliconFlowModelVoices(String model, List<Pair<String, String>> custom) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(custom, "custom");
        List<String> list = SILICONFLOW_VOICES;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(model + ":" + ((String) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        List<Pair<String, String>> list2 = custom;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add((String) ((Pair) it2.next()).getFirst());
        }
        List listPlus = CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList2);
        Map map = MapsKt.toMap(list2);
        List<String> list3 = SILICONFLOW_VOICES;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
        for (String str : list3) {
            linkedHashMap.put(model + ":" + str, str);
        }
        return TuplesKt.to(listPlus, MapsKt.plus(map, linkedHashMap));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$siliconFlow$3, reason: invalid class name */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements VoiceModelLister {
        final /* synthetic */ String $base;

        AnonymousClass3(String str) {
            this.$base = str;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00fe A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x0103  */
        /* JADX WARN: Code duplicated, block: B:35:0x0120  */
        /* JADX WARN: Code duplicated, block: B:38:0x0134  */
        /* JADX WARN: Code duplicated, block: B:40:0x0146  */
        /* JADX WARN: Code duplicated, block: B:47:0x0165 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.model.VoiceModelLister
        public final Object list(VoiceService voiceService, VoiceCredentials voiceCredentials, List<VoiceModel> list, Continuation<? super VoiceListing> continuation) {
            VendorModelLists$siliconFlow$3$list$1 vendorModelLists$siliconFlow$3$list$1;
            String strTrimEnd;
            Pair pair;
            VendorModelLists vendorModelLists;
            String str;
            JsonElement jsonElement;
            List<ListedModel> listSiliconFlow;
            Map mapEmptyMap;
            ArrayList arrayList;
            List<Pair<String, String>> listEmptyList;
            if (continuation instanceof VendorModelLists$siliconFlow$3$list$1) {
                vendorModelLists$siliconFlow$3$list$1 = (VendorModelLists$siliconFlow$3$list$1) continuation;
                if ((vendorModelLists$siliconFlow$3$list$1.label & Integer.MIN_VALUE) != 0) {
                    vendorModelLists$siliconFlow$3$list$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorModelLists$siliconFlow$3$list$1 = new VendorModelLists$siliconFlow$3$list$1(this, continuation);
                }
            } else {
                vendorModelLists$siliconFlow$3$list$1 = new VendorModelLists$siliconFlow$3$list$1(this, continuation);
            }
            Object objOptional = vendorModelLists$siliconFlow$3$list$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorModelLists$siliconFlow$3$list$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objOptional);
                strTrimEnd = StringsKt.trimEnd(this.$base, IOUtils.DIR_SEPARATOR_UNIX);
                Pair pairBearer = VendorModelLists.INSTANCE.bearer(voiceCredentials.getApiKey());
                VendorModelLists vendorModelLists2 = VendorModelLists.INSTANCE;
                vendorModelLists$siliconFlow$3$list$1.L$0 = strTrimEnd;
                vendorModelLists$siliconFlow$3$list$1.L$1 = pairBearer;
                vendorModelLists$siliconFlow$3$list$1.L$2 = vendorModelLists2;
                vendorModelLists$siliconFlow$3$list$1.label = 1;
                Object obj = VendorModelLists.INSTANCE.get(strTrimEnd + "/models?type=audio", new Pair[]{pairBearer}, vendorModelLists$siliconFlow$3$list$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pair = pairBearer;
                vendorModelLists = vendorModelLists2;
                objOptional = obj;
            } else {
                if (i == 1) {
                    VendorModelLists vendorModelLists3 = (VendorModelLists) vendorModelLists$siliconFlow$3$list$1.L$2;
                    Pair pair2 = (Pair) vendorModelLists$siliconFlow$3$list$1.L$1;
                    String str2 = (String) vendorModelLists$siliconFlow$3$list$1.L$0;
                    ResultKt.throwOnFailure(objOptional);
                    vendorModelLists = vendorModelLists3;
                    strTrimEnd = str2;
                    pair = pair2;
                } else if (i == 2) {
                    jsonElement = (JsonElement) vendorModelLists$siliconFlow$3$list$1.L$3;
                    vendorModelLists = (VendorModelLists) vendorModelLists$siliconFlow$3$list$1.L$2;
                    pair = (Pair) vendorModelLists$siliconFlow$3$list$1.L$1;
                    str = (String) vendorModelLists$siliconFlow$3$list$1.L$0;
                    ResultKt.throwOnFailure(objOptional);
                    listSiliconFlow = vendorModelLists.siliconFlow(jsonElement, (JsonElement) objOptional);
                    VendorModelLists vendorModelLists4 = VendorModelLists.INSTANCE;
                    VendorModelLists$siliconFlow$3$custom$1 vendorModelLists$siliconFlow$3$custom$1 = new VendorModelLists$siliconFlow$3$custom$1(str, pair, null);
                    vendorModelLists$siliconFlow$3$list$1.L$0 = listSiliconFlow;
                    vendorModelLists$siliconFlow$3$list$1.L$1 = null;
                    vendorModelLists$siliconFlow$3$list$1.L$2 = null;
                    vendorModelLists$siliconFlow$3$list$1.L$3 = null;
                    vendorModelLists$siliconFlow$3$list$1.label = 3;
                    objOptional = vendorModelLists4.optional(vendorModelLists$siliconFlow$3$custom$1, vendorModelLists$siliconFlow$3$list$1);
                    if (objOptional == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    listSiliconFlow = (List) vendorModelLists$siliconFlow$3$list$1.L$0;
                    ResultKt.throwOnFailure(objOptional);
                }
                mapEmptyMap = (Map) objOptional;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                List<ListedModel> list2 = listSiliconFlow;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (ListedModel listedModelCopy$default : list2) {
                    if (!listedModelCopy$default.getCaps().contains(VoiceCapability.TTS)) {
                        VendorModelLists vendorModelLists5 = VendorModelLists.INSTANCE;
                        String id = listedModelCopy$default.getId();
                        listEmptyList = (List) mapEmptyMap.get(listedModelCopy$default.getId());
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        Pair<List<String>, Map<String, String>> pairSiliconFlowModelVoices = vendorModelLists5.siliconFlowModelVoices(id, listEmptyList);
                        listedModelCopy$default = ListedModel.copy$default(listedModelCopy$default, null, null, null, pairSiliconFlowModelVoices.component1(), pairSiliconFlowModelVoices.component2(), 7, null);
                    }
                    arrayList.add(listedModelCopy$default);
                }
                return new VoiceListing(arrayList, null, null, 6, null);
            }
            JsonElement jsonElement2 = (JsonElement) objOptional;
            vendorModelLists$siliconFlow$3$list$1.L$0 = strTrimEnd;
            vendorModelLists$siliconFlow$3$list$1.L$1 = pair;
            vendorModelLists$siliconFlow$3$list$1.L$2 = vendorModelLists;
            vendorModelLists$siliconFlow$3$list$1.L$3 = jsonElement2;
            vendorModelLists$siliconFlow$3$list$1.label = 2;
            Object obj2 = VendorModelLists.INSTANCE.get(strTrimEnd + "/models?type=audio&sub_type=speech-to-text", new Pair[]{pair}, vendorModelLists$siliconFlow$3$list$1);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strTrimEnd;
            jsonElement = jsonElement2;
            objOptional = obj2;
            listSiliconFlow = vendorModelLists.siliconFlow(jsonElement, (JsonElement) objOptional);
            VendorModelLists vendorModelLists6 = VendorModelLists.INSTANCE;
            VendorModelLists$siliconFlow$3$custom$1 vendorModelLists$siliconFlow$3$custom$2 = new VendorModelLists$siliconFlow$3$custom$1(str, pair, null);
            vendorModelLists$siliconFlow$3$list$1.L$0 = listSiliconFlow;
            vendorModelLists$siliconFlow$3$list$1.L$1 = null;
            vendorModelLists$siliconFlow$3$list$1.L$2 = null;
            vendorModelLists$siliconFlow$3$list$1.L$3 = null;
            vendorModelLists$siliconFlow$3$list$1.label = 3;
            objOptional = vendorModelLists6.optional(vendorModelLists$siliconFlow$3$custom$2, vendorModelLists$siliconFlow$3$list$1);
            if (objOptional == coroutine_suspended) {
                return coroutine_suspended;
            }
            mapEmptyMap = (Map) objOptional;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            List<ListedModel> list3 = listSiliconFlow;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            while (r9.hasNext()) {
                if (!listedModelCopy$default.getCaps().contains(VoiceCapability.TTS)) {
                    VendorModelLists vendorModelLists7 = VendorModelLists.INSTANCE;
                    String id2 = listedModelCopy$default.getId();
                    listEmptyList = (List) mapEmptyMap.get(listedModelCopy$default.getId());
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    Pair<List<String>, Map<String, String>> pairSiliconFlowModelVoices2 = vendorModelLists7.siliconFlowModelVoices(id2, listEmptyList);
                    listedModelCopy$default = ListedModel.copy$default(listedModelCopy$default, null, null, null, pairSiliconFlowModelVoices2.component1(), pairSiliconFlowModelVoices2.component2(), 7, null);
                }
                arrayList.add(listedModelCopy$default);
            }
            return new VoiceListing(arrayList, null, null, 6, null);
        }
    }

    public final VoiceModelLister siliconFlow(String base) {
        Intrinsics.checkNotNullParameter(base, "base");
        return new AnonymousClass3(base);
    }

    public final List<ListedModel> elevenLabsModels(JsonElement root) {
        Intrinsics.checkNotNullParameter(root, "root");
        List<JsonObject> listEntries = entries(root);
        ArrayList arrayList = new ArrayList();
        for (JsonObject jsonObject : listEntries) {
            VendorModelLists vendorModelLists = INSTANCE;
            String strFirst = vendorModelLists.first(jsonObject, "model_id");
            ListedModel listedModel = null;
            if (strFirst != null && !Intrinsics.areEqual((Object) vendorModelLists.bool((JsonElement) jsonObject.get((Object) "can_do_text_to_speech")), (Object) false)) {
                String strFirst2 = vendorModelLists.first(jsonObject, "name");
                listedModel = new ListedModel(strFirst, strFirst2 == null ? strFirst : strFirst2, TTS, null, null, 24, null);
            }
            if (listedModel != null) {
                arrayList.add(listedModel);
            }
        }
        return arrayList;
    }

    public final List<Pair<String, String>> elevenLabsVoices(JsonElement root) {
        Pair pair;
        Intrinsics.checkNotNullParameter(root, "root");
        List<JsonObject> listEntries = entries(root);
        ArrayList arrayList = new ArrayList();
        for (JsonObject jsonObject : listEntries) {
            VendorModelLists vendorModelLists = INSTANCE;
            String strFirst = vendorModelLists.first(jsonObject, "voice_id");
            if (strFirst == null) {
                pair = null;
            } else {
                String strFirst2 = vendorModelLists.first(jsonObject, "name");
                if (strFirst2 == null) {
                    strFirst2 = strFirst;
                }
                pair = TuplesKt.to(strFirst, strFirst2);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$elevenLabs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18401 implements VoiceModelLister {
        final /* synthetic */ String $base;

        C18401(String str) {
            this.$base = str;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00c3 A[LOOP:0: B:24:0x00bd->B:26:0x00c3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.model.VoiceModelLister
        public final Object list(VoiceService voiceService, VoiceCredentials voiceCredentials, List<VoiceModel> list, Continuation<? super VoiceListing> continuation) {
            VendorModelLists$elevenLabs$1$list$1 vendorModelLists$elevenLabs$1$list$1;
            Pair pair;
            VendorModelLists vendorModelLists;
            List<ListedModel> list2;
            List list3;
            ArrayList arrayList;
            Iterator it;
            if (continuation instanceof VendorModelLists$elevenLabs$1$list$1) {
                vendorModelLists$elevenLabs$1$list$1 = (VendorModelLists$elevenLabs$1$list$1) continuation;
                if ((vendorModelLists$elevenLabs$1$list$1.label & Integer.MIN_VALUE) != 0) {
                    vendorModelLists$elevenLabs$1$list$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorModelLists$elevenLabs$1$list$1 = new VendorModelLists$elevenLabs$1$list$1(this, continuation);
                }
            } else {
                vendorModelLists$elevenLabs$1$list$1 = new VendorModelLists$elevenLabs$1$list$1(this, continuation);
            }
            Object obj = vendorModelLists$elevenLabs$1$list$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorModelLists$elevenLabs$1$list$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                pair = TuplesKt.to("xi-api-key", voiceCredentials.getApiKey());
                vendorModelLists = VendorModelLists.INSTANCE;
                vendorModelLists$elevenLabs$1$list$1.L$0 = pair;
                vendorModelLists$elevenLabs$1$list$1.L$1 = vendorModelLists;
                vendorModelLists$elevenLabs$1$list$1.label = 1;
                obj = VendorModelLists.INSTANCE.get(this.$base + "/v1/models", new Pair[]{pair}, vendorModelLists$elevenLabs$1$list$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    vendorModelLists = (VendorModelLists) vendorModelLists$elevenLabs$1$list$1.L$1;
                    pair = (Pair) vendorModelLists$elevenLabs$1$list$1.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list3 = (List) vendorModelLists$elevenLabs$1$list$1.L$1;
                    list2 = (List) vendorModelLists$elevenLabs$1$list$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                List list4 = list3;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).getFirst());
                }
                return new VoiceListing(list2, arrayList, MapsKt.toMap(list4));
            }
            List<ListedModel> listElevenLabsModels = vendorModelLists.elevenLabsModels((JsonElement) obj);
            ArrayList arrayList2 = new ArrayList();
            VendorModelLists vendorModelLists2 = VendorModelLists.INSTANCE;
            C03131 c03131 = new C03131(this.$base, pair, arrayList2, null);
            vendorModelLists$elevenLabs$1$list$1.L$0 = listElevenLabsModels;
            vendorModelLists$elevenLabs$1$list$1.L$1 = arrayList2;
            vendorModelLists$elevenLabs$1$list$1.label = 2;
            if (vendorModelLists2.optional(c03131, vendorModelLists$elevenLabs$1$list$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list2 = listElevenLabsModels;
            list3 = arrayList2;
            List list5 = list3;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            it = list5.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getFirst());
            }
            return new VoiceListing(list2, arrayList, MapsKt.toMap(list5));
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$elevenLabs$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VendorModelLists.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorModelLists$elevenLabs$1$1", f = "VendorModelLists.kt", i = {0}, l = {196}, m = "invokeSuspend", n = {HelperHandoff.KEY_TOKEN}, s = {"L$0"})
        static final class C03131 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ String $base;
            final /* synthetic */ Pair<String, String> $key;
            final /* synthetic */ List<Pair<String, String>> $voices;
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03131(String str, Pair<String, String> pair, List<Pair<String, String>> list, Continuation<? super C03131> continuation) {
                super(1, continuation);
                this.$base = str;
                this.$key = pair;
                this.$voices = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C03131(this.$base, this.$key, this.$voices, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C03131) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0049  */
            /* JADX WARN: Code duplicated, block: B:12:0x0055  */
            /* JADX WARN: Code duplicated, block: B:13:0x0057  */
            /* JADX WARN: Code duplicated, block: B:16:0x0097 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:19:0x00af  */
            /* JADX WARN: Code duplicated, block: B:20:0x00b3  */
            /* JADX WARN: Code duplicated, block: B:22:0x00b6  */
            /* JADX WARN: Code duplicated, block: B:25:0x00cd  */
            /* JADX WARN: Code duplicated, block: B:27:0x00e1  */
            /* JADX WARN: Code duplicated, block: B:30:0x00ee  */
            /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0095 -> B:17:0x0098). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    Method dump skipped, instruction units count: 247
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.vendors.VendorModelLists.C18401.C03131.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    public static /* synthetic */ VoiceModelLister elevenLabs$default(VendorModelLists vendorModelLists, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "https://api.elevenlabs.io";
        }
        return vendorModelLists.elevenLabs(str);
    }

    public final VoiceModelLister elevenLabs(String base) {
        Intrinsics.checkNotNullParameter(base, "base");
        return new C18401(base);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<ListedModel> deepgram(JsonElement root) {
        int i;
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(root, "root");
        List<JsonObject> listArray = array(VendorHttp.INSTANCE.path(root, "stt"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listArray) {
            if (!Intrinsics.areEqual((Object) INSTANCE.bool((JsonElement) ((JsonObject) obj).get((Object) "batch")), (Object) false)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            String strFirst = INSTANCE.first((JsonObject) it.next(), "canonical_name", "name");
            if (strFirst != null) {
                arrayList2.add(strFirst);
            }
        }
        List<String> listSorted = CollectionsKt.sorted(CollectionsKt.distinct(arrayList2));
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
        for (String str : listSorted) {
            arrayList3.add(new ListedModel(str, str, STT, null, null, 24, null));
        }
        ArrayList arrayList4 = arrayList3;
        List<JsonObject> listArray2 = array(VendorHttp.INSTANCE.path(root, "tts"));
        ArrayList arrayList5 = new ArrayList();
        for (JsonObject jsonObject : listArray2) {
            VendorModelLists vendorModelLists = INSTANCE;
            String strFirst2 = vendorModelLists.first(jsonObject, "canonical_name");
            Object triple = null;
            if (strFirst2 != null) {
                String strFirst3 = vendorModelLists.first(jsonObject, "architecture");
                if (strFirst3 == null) {
                    MatchResult matchResultMatchEntire = DEEPGRAM_VOICE.matchEntire(strFirst2);
                    strFirst3 = (matchResultMatchEntire == null || (groupValues = matchResultMatchEntire.getGroupValues()) == null) ? null : groupValues.get(1);
                    if (strFirst3 == null) {
                        strFirst3 = strFirst2;
                    }
                }
                String str2 = (String) CollectionsKt.firstOrNull((List) vendorModelLists.strings((JsonElement) jsonObject.get((Object) "languages")));
                String[] strArr = new String[i];
                String strFirst4 = vendorModelLists.first(jsonObject, "name");
                if (strFirst4 != null) {
                    if (strFirst4.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        String strValueOf = String.valueOf(strFirst4.charAt(0));
                        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        StringBuilder sbAppend = sb.append((Object) upperCase);
                        String strSubstring = strFirst4.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        triple = sbAppend.append(strSubstring).toString();
                    } else {
                        triple = strFirst4;
                    }
                }
                strArr[0] = triple;
                strArr[1] = str2;
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
                if (strJoinToString$default.length() == 0) {
                    strJoinToString$default = strFirst2;
                }
                triple = new Triple(strFirst3, strFirst2, strJoinToString$default);
            }
            if (triple != null) {
                arrayList5.add(triple);
            }
            i = 2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList5) {
            String str3 = (String) ((Triple) obj2).getFirst();
            Object obj3 = linkedHashMap.get(str3);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(str3, obj3);
            }
            ((List) obj3).add(obj2);
        }
        ArrayList arrayList6 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str4 = (String) entry.getKey();
            List list = (List) entry.getValue();
            Set<VoiceCapability> set = TTS;
            List<Triple> list2 = list;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList7.add((String) ((Triple) it2.next()).getSecond());
            }
            ArrayList arrayList8 = arrayList7;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            for (Triple triple2 : list2) {
                Pair pair = TuplesKt.to(triple2.getSecond(), triple2.getThird());
                linkedHashMap2.put(pair.getFirst(), pair.getSecond());
            }
            arrayList6.add(new ListedModel(str4, str4, set, arrayList8, linkedHashMap2));
        }
        return CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList6);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$deepgram$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18391 implements VoiceModelLister {
        final /* synthetic */ String $base;

        C18391(String str) {
            this.$base = str;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.model.VoiceModelLister
        public final Object list(VoiceService voiceService, VoiceCredentials voiceCredentials, List<VoiceModel> list, Continuation<? super VoiceListing> continuation) {
            VendorModelLists$deepgram$1$list$1 vendorModelLists$deepgram$1$list$1;
            VendorModelLists vendorModelLists;
            if (continuation instanceof VendorModelLists$deepgram$1$list$1) {
                vendorModelLists$deepgram$1$list$1 = (VendorModelLists$deepgram$1$list$1) continuation;
                if ((vendorModelLists$deepgram$1$list$1.label & Integer.MIN_VALUE) != 0) {
                    vendorModelLists$deepgram$1$list$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorModelLists$deepgram$1$list$1 = new VendorModelLists$deepgram$1$list$1(this, continuation);
                }
            } else {
                vendorModelLists$deepgram$1$list$1 = new VendorModelLists$deepgram$1$list$1(this, continuation);
            }
            Object obj = vendorModelLists$deepgram$1$list$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorModelLists$deepgram$1$list$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VendorModelLists vendorModelLists2 = VendorModelLists.INSTANCE;
                VendorModelLists vendorModelLists3 = VendorModelLists.INSTANCE;
                String str = this.$base + "/v1/models";
                Pair[] pairArr = {TuplesKt.to("Authorization", "Token " + voiceCredentials.getApiKey())};
                vendorModelLists$deepgram$1$list$1.L$0 = vendorModelLists2;
                vendorModelLists$deepgram$1$list$1.label = 1;
                Object obj2 = vendorModelLists3.get(str, pairArr, vendorModelLists$deepgram$1$list$1);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = obj2;
                vendorModelLists = vendorModelLists2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorModelLists = (VendorModelLists) vendorModelLists$deepgram$1$list$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return new VoiceListing(vendorModelLists.deepgram((JsonElement) obj), null, null, 6, null);
        }
    }

    public static /* synthetic */ VoiceModelLister deepgram$default(VendorModelLists vendorModelLists, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "https://api.deepgram.com";
        }
        return vendorModelLists.deepgram(str);
    }

    public final VoiceModelLister deepgram(String base) {
        Intrinsics.checkNotNullParameter(base, "base");
        return new C18391(base);
    }

    public final List<Pair<String, String>> miniMaxVoices(JsonElement root) {
        Pair pair;
        Intrinsics.checkNotNullParameter(root, "root");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"system_voice", "voice_cloning", "voice_generation"});
        ArrayList<JsonObject> arrayList = new ArrayList();
        Iterator it = listListOf.iterator();
        while (true) {
            JsonElement jsonElement = null;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            VendorModelLists vendorModelLists = INSTANCE;
            JsonObject jsonObject = root instanceof JsonObject ? (JsonObject) root : null;
            if (jsonObject != null) {
                jsonElement = (JsonElement) jsonObject.get((Object) str);
            }
            CollectionsKt.addAll(arrayList, vendorModelLists.array(jsonElement));
        }
        ArrayList arrayList2 = new ArrayList();
        for (JsonObject jsonObject2 : arrayList) {
            VendorModelLists vendorModelLists2 = INSTANCE;
            String strFirst = vendorModelLists2.first(jsonObject2, "voice_id");
            if (strFirst != null) {
                String strFirst2 = vendorModelLists2.first(jsonObject2, "voice_name");
                if (strFirst2 == null) {
                    strFirst2 = strFirst;
                }
                pair = TuplesKt.to(strFirst, strFirst2);
            } else {
                pair = null;
            }
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        return arrayList2;
    }

    public final String hostOf(String endpoint) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        try {
            Result.Companion companion = Result.INSTANCE;
            VendorModelLists vendorModelLists = this;
            URI uri = new URI(endpoint);
            objM9749constructorimpl = Result.m9749constructorimpl(uri.getScheme() + "://" + uri.getHost());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Object obj = endpoint;
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (String) obj;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$miniMax$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18441 implements VoiceModelLister {
        public static final C18441 INSTANCE = new C18441();

        C18441() {
        }

        /* JADX WARN: Code duplicated, block: B:45:0x0110 A[LOOP:0: B:43:0x010a->B:45:0x0110, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.model.VoiceModelLister
        public final Object list(VoiceService voiceService, VoiceCredentials voiceCredentials, List<VoiceModel> list, Continuation<? super VoiceListing> continuation) {
            VendorModelLists$miniMax$1$list$1 vendorModelLists$miniMax$1$list$1;
            String endpoint;
            String strHostOf;
            Pair pairBearer;
            VendorModelLists vendorModelLists;
            List list2;
            ArrayList arrayList;
            Iterator<T> it;
            if (continuation instanceof VendorModelLists$miniMax$1$list$1) {
                vendorModelLists$miniMax$1$list$1 = (VendorModelLists$miniMax$1$list$1) continuation;
                if ((vendorModelLists$miniMax$1$list$1.label & Integer.MIN_VALUE) != 0) {
                    vendorModelLists$miniMax$1$list$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorModelLists$miniMax$1$list$1 = new VendorModelLists$miniMax$1$list$1(this, continuation);
                }
            } else {
                vendorModelLists$miniMax$1$list$1 = new VendorModelLists$miniMax$1$list$1(this, continuation);
            }
            Object objOptional = vendorModelLists$miniMax$1$list$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorModelLists$miniMax$1$list$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objOptional);
                VendorModelLists vendorModelLists2 = VendorModelLists.INSTANCE;
                Iterator<T> it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        endpoint = null;
                        break;
                    }
                    TtsBinding tts = ((VoiceModel) it2.next()).getTts();
                    if (tts == null || (endpoint = tts.getEndpoint()) == null || StringsKt.isBlank(endpoint)) {
                        endpoint = null;
                    }
                } while (endpoint == null);
                if (endpoint == null) {
                    endpoint = "https://api.minimaxi.com";
                }
                strHostOf = vendorModelLists2.hostOf(endpoint);
                pairBearer = VendorModelLists.INSTANCE.bearer(voiceCredentials.getApiKey());
                VendorModelLists vendorModelLists3 = VendorModelLists.INSTANCE;
                VendorModelLists$miniMax$1$listed$1 vendorModelLists$miniMax$1$listed$1 = new VendorModelLists$miniMax$1$listed$1(strHostOf, pairBearer, null);
                vendorModelLists$miniMax$1$list$1.L$0 = strHostOf;
                vendorModelLists$miniMax$1$list$1.L$1 = pairBearer;
                vendorModelLists$miniMax$1$list$1.label = 1;
                objOptional = vendorModelLists3.optional(vendorModelLists$miniMax$1$listed$1, vendorModelLists$miniMax$1$list$1);
                if (objOptional == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    pairBearer = (Pair) vendorModelLists$miniMax$1$list$1.L$1;
                    strHostOf = (String) vendorModelLists$miniMax$1$list$1.L$0;
                    ResultKt.throwOnFailure(objOptional);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    vendorModelLists = (VendorModelLists) vendorModelLists$miniMax$1$list$1.L$1;
                    list2 = (List) vendorModelLists$miniMax$1$list$1.L$0;
                    ResultKt.throwOnFailure(objOptional);
                }
                List<Pair<String, String>> listMiniMaxVoices = vendorModelLists.miniMaxVoices((JsonElement) objOptional);
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMiniMaxVoices, 10));
                it = listMiniMaxVoices.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).getFirst());
                }
                return new VoiceListing(list2, arrayList, MapsKt.toMap(listMiniMaxVoices));
            }
            List listEmptyList = (List) objOptional;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            VendorModelLists vendorModelLists4 = VendorModelLists.INSTANCE;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "voice_type", McpCategory.ALL);
            Unit unit = Unit.INSTANCE;
            vendorModelLists$miniMax$1$list$1.L$0 = listEmptyList;
            vendorModelLists$miniMax$1$list$1.L$1 = vendorModelLists4;
            vendorModelLists$miniMax$1$list$1.label = 2;
            Object objPost = VendorModelLists.INSTANCE.post(strHostOf + "/v1/get_voice", jsonObjectBuilder.build().toString(), new Pair[]{pairBearer}, vendorModelLists$miniMax$1$list$1);
            if (objPost == coroutine_suspended) {
                return coroutine_suspended;
            }
            vendorModelLists = vendorModelLists4;
            list2 = listEmptyList;
            objOptional = objPost;
            List<Pair<String, String>> listMiniMaxVoices2 = vendorModelLists.miniMaxVoices((JsonElement) objOptional);
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMiniMaxVoices2, 10));
            it = listMiniMaxVoices2.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getFirst());
            }
            return new VoiceListing(list2, arrayList, MapsKt.toMap(listMiniMaxVoices2));
        }
    }

    public final VoiceModelLister miniMax() {
        return C18441.INSTANCE;
    }

    public final List<ListedModel> bailian(JsonElement root) {
        Intrinsics.checkNotNullParameter(root, "root");
        List<JsonObject> listEntries = entries(root);
        ArrayList arrayList = new ArrayList();
        for (JsonObject jsonObject : listEntries) {
            VendorModelLists vendorModelLists = INSTANCE;
            String strFirst = vendorModelLists.first(jsonObject, ProviderStore.USE_MODEL, "model_id", "id", "name");
            ListedModel listedModel = null;
            if (strFirst != null) {
                JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "capabilities");
                if (jsonElement == null) {
                    jsonElement = (JsonElement) jsonObject.get((Object) PluginManifest.KIND_CAPABILITY);
                }
                List<String> listStrings = vendorModelLists.strings(jsonElement);
                if (listStrings.isEmpty()) {
                    listStrings = CollectionsKt.listOfNotNull(VendorHttp.INSTANCE.string(jsonElement));
                }
                List<String> list = listStrings;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    arrayList2.add(lowerCase);
                }
                ArrayList arrayList3 = arrayList2;
                Set setCreateSetBuilder = SetsKt.createSetBuilder();
                ArrayList<String> arrayList4 = arrayList3;
                boolean z = arrayList4 instanceof Collection;
                if (!z || !arrayList4.isEmpty()) {
                    for (String str : arrayList4) {
                        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "asr", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "speech-recognition", false, 2, (Object) null)) {
                            setCreateSetBuilder.add(VoiceCapability.STT);
                            break;
                        }
                    }
                }
                if (!z || !arrayList4.isEmpty()) {
                    for (String str2 : arrayList4) {
                        if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "tts", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) "text-to-speech", false, 2, (Object) null)) {
                            setCreateSetBuilder.add(VoiceCapability.TTS);
                            break;
                        }
                    }
                }
                Set setBuild = SetsKt.build(setCreateSetBuilder);
                if (arrayList3.isEmpty() || !setBuild.isEmpty()) {
                    String strFirst2 = INSTANCE.first(jsonObject, "name", "display_name");
                    listedModel = new ListedModel(strFirst, strFirst2 == null ? strFirst : strFirst2, setBuild, null, null, 24, null);
                }
            }
            if (listedModel != null) {
                arrayList.add(listedModel);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$bailian$2, reason: invalid class name */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements VoiceModelLister {
        final /* synthetic */ String $host;

        AnonymousClass2(String str) {
            this.$host = str;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004d  */
        /* JADX WARN: Code duplicated, block: B:19:0x008b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x008c  */
        /* JADX WARN: Code duplicated, block: B:23:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008c -> B:21:0x008f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.wangzan101.mika.voice.model.VoiceModelLister
        public final java.lang.Object list(com.wangzan101.mika.voice.model.VoiceService r11, com.wangzan101.mika.voice.model.VoiceCredentials r12, java.util.List<com.wangzan101.mika.voice.model.VoiceModel> r13, kotlin.coroutines.Continuation<? super com.wangzan101.mika.voice.model.VoiceListing> r14) {
            /*
                r10 = this;
                boolean r11 = r14 instanceof com.wangzan101.mika.voice.vendors.VendorModelLists$bailian$2$list$1
                if (r11 == 0) goto L14
                r11 = r14
                com.wangzan101.mika.voice.vendors.VendorModelLists$bailian$2$list$1 r11 = (com.wangzan101.mika.voice.vendors.VendorModelLists$bailian$2$list$1) r11
                int r13 = r11.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r13 = r13 & r0
                if (r13 == 0) goto L14
                int r13 = r11.label
                int r13 = r13 - r0
                r11.label = r13
                goto L19
            L14:
                com.wangzan101.mika.voice.vendors.VendorModelLists$bailian$2$list$1 r11 = new com.wangzan101.mika.voice.vendors.VendorModelLists$bailian$2$list$1
                r11.<init>(r10, r14)
            L19:
                java.lang.Object r13 = r11.result
                java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r11.label
                r1 = 1
                if (r0 == 0) goto L3c
                if (r0 != r1) goto L34
                int r12 = r11.I$0
                java.lang.Object r0 = r11.L$1
                java.util.List r0 = (java.util.List) r0
                java.lang.Object r2 = r11.L$0
                com.wangzan101.mika.voice.model.VoiceCredentials r2 = (com.wangzan101.mika.voice.model.VoiceCredentials) r2
                kotlin.ResultKt.throwOnFailure(r13)
                goto L8f
            L34:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L3c:
                kotlin.ResultKt.throwOnFailure(r13)
                java.util.ArrayList r13 = new java.util.ArrayList
                r13.<init>()
                java.util.List r13 = (java.util.List) r13
                r0 = r13
                r13 = r12
                r12 = r1
            L49:
                r2 = 11
                if (r12 >= r2) goto Lb0
                com.wangzan101.mika.voice.vendors.VendorModelLists r2 = com.wangzan101.mika.voice.vendors.VendorModelLists.INSTANCE
                java.lang.String r3 = r10.$host
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.StringBuilder r3 = r4.append(r3)
                java.lang.String r4 = "/api/v1/models?page_no="
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.StringBuilder r3 = r3.append(r12)
                java.lang.String r4 = "&page_size=100"
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.String r3 = r3.toString()
                kotlin.Pair[] r4 = new kotlin.Pair[r1]
                com.wangzan101.mika.voice.vendors.VendorModelLists r5 = com.wangzan101.mika.voice.vendors.VendorModelLists.INSTANCE
                java.lang.String r6 = r13.getApiKey()
                kotlin.Pair r5 = com.wangzan101.mika.voice.vendors.VendorModelLists.access$bearer(r5, r6)
                r6 = 0
                r4[r6] = r5
                r11.L$0 = r13
                r11.L$1 = r0
                r11.I$0 = r12
                r11.label = r1
                java.lang.Object r2 = com.wangzan101.mika.voice.vendors.VendorModelLists.access$get(r2, r3, r4, r11)
                if (r2 != r14) goto L8c
                return r14
            L8c:
                r9 = r2
                r2 = r13
                r13 = r9
            L8f:
                kotlinx.serialization.json.JsonElement r13 = (kotlinx.serialization.json.JsonElement) r13
                com.wangzan101.mika.voice.vendors.VendorModelLists r3 = com.wangzan101.mika.voice.vendors.VendorModelLists.INSTANCE
                java.util.List r3 = r3.entries(r13)
                r4 = r0
                java.util.Collection r4 = (java.util.Collection) r4
                com.wangzan101.mika.voice.vendors.VendorModelLists r5 = com.wangzan101.mika.voice.vendors.VendorModelLists.INSTANCE
                java.util.List r13 = r5.bailian(r13)
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                kotlin.collections.CollectionsKt.addAll(r4, r13)
                int r13 = r3.size()
                r3 = 100
                if (r13 < r3) goto Lb0
                int r12 = r12 + r1
                r13 = r2
                goto L49
            Lb0:
                r4 = r0
                com.wangzan101.mika.voice.model.VoiceListing r10 = new com.wangzan101.mika.voice.model.VoiceListing
                r7 = 6
                r8 = 0
                r5 = 0
                r6 = 0
                r3 = r10
                r3.<init>(r4, r5, r6, r7, r8)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.vendors.VendorModelLists.AnonymousClass2.list(com.wangzan101.mika.voice.model.VoiceService, com.wangzan101.mika.voice.model.VoiceCredentials, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public final VoiceModelLister bailian(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return new AnonymousClass2(host);
    }

    public static /* synthetic */ List azureVoices$default(VendorModelLists vendorModelLists, JsonElement jsonElement, Locale locale, int i, Object obj) {
        if ((i & 2) != 0) {
            locale = Locale.getDefault();
        }
        return vendorModelLists.azureVoices(jsonElement, locale);
    }

    public final List<Pair<String, String>> azureVoices(JsonElement root, Locale locale) {
        Triple triple;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(locale, "locale");
        List<JsonObject> listEntries = entries(root);
        ArrayList arrayList = new ArrayList();
        for (JsonObject jsonObject : listEntries) {
            VendorModelLists vendorModelLists = INSTANCE;
            String strFirst = vendorModelLists.first(jsonObject, "ShortName");
            if (strFirst == null) {
                triple = null;
            } else {
                String strFirst2 = vendorModelLists.first(jsonObject, "Locale");
                if (strFirst2 == null) {
                    strFirst2 = "";
                }
                triple = new Triple(strFirst, strFirst2, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{vendorModelLists.first(jsonObject, "LocalName", "DisplayName"), vendorModelLists.first(jsonObject, "Locale")}), " · ", null, null, 0, null, null, 62, null));
            }
            if (triple != null) {
                arrayList.add(triple);
            }
        }
        String language = locale.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        final String lowerCase = language.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<Triple> listSortedWith = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorModelLists$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorModelLists.azureVoices$lambda$51(lowerCase, (Triple) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorModelLists$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorModelLists.azureVoices$lambda$52((Triple) obj);
            }
        }));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Triple triple2 : listSortedWith) {
            Object first = triple2.getFirst();
            CharSequence charSequence = (CharSequence) triple2.getThird();
            if (charSequence.length() == 0) {
                charSequence = (String) triple2.getFirst();
            }
            arrayList2.add(TuplesKt.to(first, charSequence));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable azureVoices$lambda$51(String str, Triple it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String lowerCase = ((String) it.getSecond()).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Boolean.valueOf(!StringsKt.startsWith$default(lowerCase, str + "-", false, 2, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable azureVoices$lambda$52(Triple it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (Comparable) it.getSecond();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorModelLists$azure$1, reason: invalid class name */
    /* JADX INFO: compiled from: VendorModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements VoiceModelLister {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.model.VoiceModelLister
        public final Object list(VoiceService voiceService, VoiceCredentials voiceCredentials, List<VoiceModel> list, Continuation<? super VoiceListing> continuation) {
            VendorModelLists$azure$1$list$1 vendorModelLists$azure$1$list$1;
            String region;
            VendorModelLists vendorModelLists;
            if (continuation instanceof VendorModelLists$azure$1$list$1) {
                vendorModelLists$azure$1$list$1 = (VendorModelLists$azure$1$list$1) continuation;
                if ((vendorModelLists$azure$1$list$1.label & Integer.MIN_VALUE) != 0) {
                    vendorModelLists$azure$1$list$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorModelLists$azure$1$list$1 = new VendorModelLists$azure$1$list$1(this, continuation);
                }
            } else {
                vendorModelLists$azure$1$list$1 = new VendorModelLists$azure$1$list$1(this, continuation);
            }
            Object obj = vendorModelLists$azure$1$list$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorModelLists$azure$1$list$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        region = null;
                        break;
                    }
                    TtsBinding tts = ((VoiceModel) it.next()).getTts();
                    if (tts == null || (region = tts.getRegion()) == null || StringsKt.isBlank(region)) {
                        region = null;
                    }
                } while (region == null);
                if (region == null) {
                    return new VoiceListing(null, null, null, 7, null);
                }
                VendorModelLists vendorModelLists2 = VendorModelLists.INSTANCE;
                Pair[] pairArr = {TuplesKt.to("Ocp-Apim-Subscription-Key", voiceCredentials.getApiKey())};
                vendorModelLists$azure$1$list$1.L$0 = vendorModelLists2;
                vendorModelLists$azure$1$list$1.label = 1;
                Object obj2 = VendorModelLists.INSTANCE.get("https://" + region + ".tts.speech.microsoft.com/cognitiveservices/voices/list", pairArr, vendorModelLists$azure$1$list$1);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vendorModelLists = vendorModelLists2;
                obj = obj2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorModelLists = (VendorModelLists) vendorModelLists$azure$1$list$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List listAzureVoices$default = VendorModelLists.azureVoices$default(vendorModelLists, (JsonElement) obj, null, 2, null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAzureVoices$default, 10));
            Iterator it2 = listAzureVoices$default.iterator();
            while (it2.hasNext()) {
                arrayList.add((String) ((Pair) it2.next()).getFirst());
            }
            return new VoiceListing(null, arrayList, MapsKt.toMap(listAzureVoices$default), 1, null);
        }
    }

    public final VoiceModelLister azure() {
        return AnonymousClass1.INSTANCE;
    }
}
