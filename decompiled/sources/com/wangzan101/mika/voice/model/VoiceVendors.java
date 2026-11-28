package com.wangzan101.mika.voice.model;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.calls.OpenAiCallProtocol;
import com.wangzan101.mika.calls.VolcRealtimeConfig;
import com.wangzan101.mika.calls.VolcRealtimeProtocol;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.voice.BailianProtocol;
import com.wangzan101.mika.voice.BailianRegion;
import com.wangzan101.mika.voice.DoubaoProtocol;
import com.wangzan101.mika.voice.vendors.VendorModelLists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceVendors.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002J$\u0010$\u001a\u00020\u00052\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050&2\u0006\u0010'\u001a\u00020\u0005H\u0002J(\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,H\u0002J(\u0010-\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010+\u001a\u00020.H\u0002JT\u0010/\u001a\u0002002\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\n\b\u0002\u00101\u001a\u0004\u0018\u0001022\u0014\b\u0002\u00103\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)042\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0604H\u0002J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020)062\u0006\u0010*\u001a\u00020\u0005H\u0002J&\u00109\u001a\b\u0012\u0004\u0012\u00020)062\u0006\u0010*\u001a\u00020\u00052\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u0005H\u0002J\u001e\u0010>\u001a\b\u0012\u0004\u0012\u00020)062\u0006\u0010*\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0005H\u0002J\u001e\u0010H\u001a\b\u0012\u0004\u0012\u00020)062\u0006\u0010*\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0002J\u0016\u0010J\u001a\b\u0012\u0004\u0012\u00020)062\u0006\u0010*\u001a\u00020\u0005H\u0002J\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020)062\u0006\u0010*\u001a\u00020\u0005H\u0002J\u0010\u0010Q\u001a\u0004\u0018\u0001002\u0006\u0010\"\u001a\u00020\u0005J\u0010\u0010R\u001a\u0004\u0018\u0001002\u0006\u0010S\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020006¢\u0006\b\n\u0000\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceVendors;", "", "<init>", "()V", "F_API_KEY", "", "F_APP_ID", "F_ACCESS_TOKEN", "F_SECRET_ID", "F_SECRET_KEY", "F_API_SECRET", "F_REGION", "F_WORKSPACE", "VOLC_TTS_ENDPOINT", "VOLC_TTS_RESOURCE", "OPENAI_BASE", "GEMINI_BASE", "SILICONFLOW_BASE", "ZHIPU_BASE", "GROQ_BASE", "MINIMAX_CN", "MINIMAX_INTL", "QWEN_TTS_BEIJING", "BAILIAN_CN", "BAILIAN_INTL", "QWEN_TTS_SINGAPORE", "REGION_CN", "REGION_INTL", "REGION_BEIJING", "REGION_SINGAPORE", "key", "Lcom/wangzan101/mika/voice/model/VendorField;", "owned", "Lcom/wangzan101/mika/voice/model/VoiceService;", "id", "name", "need", "values", "", "field", "stt", "Lcom/wangzan101/mika/voice/model/VoiceModel;", NotificationCompat.CATEGORY_SERVICE, "binding", "Lcom/wangzan101/mika/voice/model/SttBinding;", "tts", "Lcom/wangzan101/mika/voice/model/TtsBinding;", "keyOnly", "Lcom/wangzan101/mika/voice/model/VoiceVendor;", "lister", "Lcom/wangzan101/mika/voice/model/VoiceModelLister;", "retarget", "Lkotlin/Function1;", "models", "", "volcModels", VoicePresets.VOLC_SERVICE, "bailianModels", VoiceVendors.F_REGION, "Lcom/wangzan101/mika/voice/BailianRegion;", VoiceVendors.F_WORKSPACE, "bailian", "miniMaxModels", "endpoint", "miniMax", "openAi", "gemini", "siliconFlow", "zhipu", "groq", "elevenLabs", "deepgram", "azureModels", "azure", "tencentModels", "tencent", "xfyunModels", "xfyun", McpCategory.ALL, "getAll", "()Ljava/util/List;", "byId", "forService", "serviceId", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceVendors {
    public static final int $stable;
    public static final String BAILIAN_CN = "https://dashscope.aliyuncs.com";
    public static final String BAILIAN_INTL = "https://dashscope-intl.aliyuncs.com";
    public static final String F_ACCESS_TOKEN = "accessToken";
    public static final String F_API_KEY = "apiKey";
    public static final String F_API_SECRET = "apiSecret";
    public static final String F_APP_ID = "appId";
    public static final String F_REGION = "region";
    public static final String F_SECRET_ID = "secretId";
    public static final String F_SECRET_KEY = "secretKey";
    public static final String F_WORKSPACE = "workspace";
    public static final String GEMINI_BASE = "https://generativelanguage.googleapis.com/v1beta";
    public static final String GROQ_BASE = "https://api.groq.com/openai/v1";
    public static final VoiceVendors INSTANCE;
    public static final String MINIMAX_CN = "https://api.minimaxi.com/v1/t2a_v2";
    public static final String MINIMAX_INTL = "https://api.minimax.io/v1/t2a_v2";
    public static final String OPENAI_BASE = "https://api.openai.com/v1";
    public static final String QWEN_TTS_BEIJING = "https://dashscope.aliyuncs.com/api/v1/services/aigc/multimodal-generation/generation";
    public static final String QWEN_TTS_SINGAPORE = "https://dashscope-intl.aliyuncs.com/api/v1/services/aigc/multimodal-generation/generation";
    public static final String REGION_BEIJING = "beijing";
    public static final String REGION_CN = "cn";
    public static final String REGION_INTL = "intl";
    public static final String REGION_SINGAPORE = "singapore";
    public static final String SILICONFLOW_BASE = "https://api.siliconflow.cn/v1";
    public static final String VOLC_TTS_ENDPOINT = "https://openspeech.bytedance.com/api/v3/tts/unidirectional";
    public static final String VOLC_TTS_RESOURCE = "seed-tts-2.0";
    public static final String ZHIPU_BASE = "https://open.bigmodel.cn/api/paas/v4";
    private static final List<VoiceVendor> all;
    private static final VoiceVendor azure;
    private static final VoiceVendor bailian;
    private static final VoiceVendor deepgram;
    private static final VoiceVendor elevenLabs;
    private static final VoiceVendor gemini;
    private static final VoiceVendor groq;
    private static final VendorField key;
    private static final VoiceVendor miniMax;
    private static final VoiceVendor openAi;
    private static final VoiceVendor siliconFlow;
    private static final VoiceVendor tencent;
    private static final VoiceVendor volc;
    private static final VoiceVendor xfyun;
    private static final VoiceVendor zhipu;

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel keyOnly$lambda$1(VoiceModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    private VoiceVendors() {
    }

    static {
        VoiceVendors voiceVendors = new VoiceVendors();
        INSTANCE = voiceVendors;
        VendorField vendorField = new VendorField(F_API_KEY, false, false, null, 14, null);
        key = vendorField;
        VoiceVendor voiceVendor = new VoiceVendor(VoicePresets.VOLC_SERVICE, "Volcano Engine", CollectionsKt.listOf((Object[]) new VendorField[]{new VendorField(F_API_KEY, false, true, null, 10, null), new VendorField(F_APP_ID, false, true, null, 8, null), new VendorField(F_ACCESS_TOKEN, false, true, null, 10, null)}), voiceVendors.volcModels(VoicePresets.VOLC_SERVICE), new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.volc$lambda$3((Map) obj);
            }
        }, null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.volc$lambda$5((VoiceModel) obj);
            }
        }, CollectionsKt.listOf("stt-doubao"), new VoiceVendors$volc$3(voiceVendors), 32, null);
        volc = voiceVendor;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Function1 function1 = null;
        VoiceVendor voiceVendor2 = new VoiceVendor("bailian", "Alibaba Cloud Bailian", CollectionsKt.listOf((Object[]) new VendorField[]{vendorField, new VendorField(F_REGION, false, false, CollectionsKt.listOf((Object[]) new String[]{REGION_BEIJING, REGION_SINGAPORE}), 4, null), new VendorField(F_WORKSPACE, false, true, null, 8, null)}), voiceVendors.bailianModels("bailian:beijing", BailianRegion.Beijing, ""), new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.bailian$lambda$7((Map) obj);
            }
        }, new VoiceModelLister() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$bailian$2
            @Override // com.wangzan101.mika.voice.model.VoiceModelLister
            public final Object list(VoiceService voiceService, VoiceCredentials voiceCredentials, List<VoiceModel> list, Continuation<? super VoiceListing> continuation) {
                return VendorModelLists.INSTANCE.bailian(StringsKt.endsWith$default(voiceService.getId(), VoiceVendors.REGION_SINGAPORE, false, 2, (Object) null) ? VoiceVendors.BAILIAN_INTL : VoiceVendors.BAILIAN_CN).list(voiceService, voiceCredentials, list, continuation);
            }
        }, function1, CollectionsKt.listOf("stt-bailian"), new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.bailian$lambda$8((String) obj);
            }
        }, 64, defaultConstructorMarker);
        bailian = voiceVendor2;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        Function1 function2 = null;
        List list = null;
        Function1 function3 = null;
        VoiceVendor voiceVendor3 = new VoiceVendor("minimax", "MiniMax", CollectionsKt.listOf((Object[]) new VendorField[]{vendorField, new VendorField(F_REGION, false, false, CollectionsKt.listOf((Object[]) new String[]{REGION_CN, REGION_INTL}), 4, null)}), voiceVendors.miniMaxModels("minimax:cn", MINIMAX_CN), new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.miniMax$lambda$10((Map) obj);
            }
        }, VendorModelLists.INSTANCE.miniMax(), function2, list, function3, 448, defaultConstructorMarker2);
        miniMax = voiceVendor3;
        VoiceVendor voiceVendorKeyOnly$default = keyOnly$default(voiceVendors, "openai", "OpenAI", VendorModelLists.INSTANCE.openAi("https://api.openai.com/v1"), null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.openAi$lambda$13((String) obj);
            }
        }, 8, null);
        openAi = voiceVendorKeyOnly$default;
        VoiceVendor voiceVendorKeyOnly$default2 = keyOnly$default(voiceVendors, "gemini", "Google Gemini", VendorModelLists.INSTANCE.gemini(GEMINI_BASE), null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.gemini$lambda$15((String) obj);
            }
        }, 8, null);
        gemini = voiceVendorKeyOnly$default2;
        VoiceVendor voiceVendorKeyOnly = voiceVendors.keyOnly("siliconflow", "SiliconFlow", VendorModelLists.INSTANCE.siliconFlow(SILICONFLOW_BASE), new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.siliconFlow$lambda$19((VoiceModel) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.siliconFlow$lambda$21((String) obj);
            }
        });
        siliconFlow = voiceVendorKeyOnly;
        VoiceVendor voiceVendorKeyOnly$default3 = keyOnly$default(voiceVendors, "zhipu", "Zhipu", null, null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.zhipu$lambda$22((String) obj);
            }
        }, 12, null);
        zhipu = voiceVendorKeyOnly$default3;
        VoiceVendor voiceVendorKeyOnly$default4 = keyOnly$default(voiceVendors, "groq", "Groq", VendorModelLists.INSTANCE.groq(GROQ_BASE), null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.groq$lambda$24((String) obj);
            }
        }, 8, null);
        groq = voiceVendorKeyOnly$default4;
        VoiceVendor voiceVendorKeyOnly$default5 = keyOnly$default(voiceVendors, "elevenlabs", "ElevenLabs", VendorModelLists.elevenLabs$default(VendorModelLists.INSTANCE, null, 1, null), null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.elevenLabs$lambda$26((String) obj);
            }
        }, 8, null);
        elevenLabs = voiceVendorKeyOnly$default5;
        VoiceVendor voiceVendorKeyOnly$default6 = keyOnly$default(voiceVendors, "deepgram", "Deepgram", VendorModelLists.deepgram$default(VendorModelLists.INSTANCE, null, 1, null), null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.deepgram$lambda$27((String) obj);
            }
        }, 8, null);
        deepgram = voiceVendorKeyOnly$default6;
        VoiceVendor voiceVendor4 = new VoiceVendor("azure", "Azure Speech", CollectionsKt.listOf((Object[]) new VendorField[]{vendorField, new VendorField(F_REGION, false, false, null, 12, null)}), voiceVendors.azureModels("azure:eastasia", "eastasia"), new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.azure$lambda$28((Map) obj);
            }
        }, VendorModelLists.INSTANCE.azure(), function1, null, null, 448, defaultConstructorMarker);
        azure = voiceVendor4;
        VoiceVendor voiceVendor5 = new VoiceVendor("tencent", "Tencent Cloud", CollectionsKt.listOf((Object[]) new VendorField[]{new VendorField(F_SECRET_ID, false, false, null, 14, null), new VendorField(F_SECRET_KEY, false, false, null, 14, null)}), voiceVendors.tencentModels("tencent"), new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.tencent$lambda$29((Map) obj);
            }
        }, null, function2, list, function3, 480, defaultConstructorMarker2);
        tencent = voiceVendor5;
        VoiceVendor voiceVendor6 = new VoiceVendor("xfyun", "iFlytek", CollectionsKt.listOf((Object[]) new VendorField[]{new VendorField(F_APP_ID, false, false, null, 12, null), new VendorField(F_API_KEY, false, false, null, 14, null), new VendorField(F_API_SECRET, false, false, null, 14, null)}), voiceVendors.xfyunModels("xfyun"), new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.xfyun$lambda$30((Map) obj);
            }
        }, null, null, null, null, 480, defaultConstructorMarker);
        xfyun = voiceVendor6;
        all = CollectionsKt.listOf((Object[]) new VoiceVendor[]{voiceVendor2, voiceVendor, voiceVendor3, voiceVendorKeyOnly, voiceVendorKeyOnly$default3, voiceVendor5, voiceVendor6, voiceVendorKeyOnly$default, voiceVendorKeyOnly$default2, voiceVendor4, voiceVendorKeyOnly$default5, voiceVendorKeyOnly$default6, voiceVendorKeyOnly$default4});
        $stable = 8;
    }

    private final VoiceService owned(String id, String name) {
        return new VoiceService(id, name, new VoiceAccount.VoiceOwned("preset:" + id));
    }

    private final String need(Map<String, String> values, String field) throws VoiceModelError.IncompleteConfig {
        String str = values.get(field);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (str2.length() != 0) {
            return str2;
        }
        throw new VoiceModelError.IncompleteConfig("Missing " + field);
    }

    private final VoiceModel stt(String service, String id, String name, SttBinding binding) {
        return new VoiceModel(service, id, name, binding, (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null);
    }

    private final VoiceModel tts(String service, String id, String name, TtsBinding binding) {
        return new VoiceModel(service, id, name, (SttBinding) null, binding, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 232, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ VoiceVendor keyOnly$default(VoiceVendors voiceVendors, String str, String str2, VoiceModelLister voiceModelLister, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            voiceModelLister = null;
        }
        VoiceModelLister voiceModelLister2 = voiceModelLister;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VoiceVendors.keyOnly$lambda$1((VoiceModel) obj2);
                }
            };
        }
        return voiceVendors.keyOnly(str, str2, voiceModelLister2, function1, function2);
    }

    private final VoiceVendor keyOnly(final String id, final String name, VoiceModelLister lister, Function1<? super VoiceModel, VoiceModel> retarget, final Function1<? super String, ? extends List<VoiceModel>> models) {
        return new VoiceVendor(id, name, CollectionsKt.listOf(key), models.invoke(id), new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendors$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendors.keyOnly$lambda$2(id, name, models, (Map) obj);
            }
        }, lister, retarget, null, models, 128, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePresetPlan keyOnly$lambda$2(String str, String str2, Function1 function1, Map values) {
        Intrinsics.checkNotNullParameter(values, "values");
        VoiceVendors voiceVendors = INSTANCE;
        return new VoicePresetPlan(voiceVendors.owned(str, str2), new VoiceCredentials(voiceVendors.need(values, F_API_KEY), null, null, 6, null), (List) function1.invoke(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<VoiceModel> volcModels(String service) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Map map = null;
        int i = 48;
        List list = null;
        return CollectionsKt.listOf((Object[]) new VoiceModel[]{stt(service, VoicePresets.VOLC_STT_MODEL, "Doubao Streaming ASR 2.0", new SttBinding(SttProtocol.DoubaoStreaming, (String) null, (String) null, DoubaoProtocol.DURATION, (String) null, (ChatInputAudioData) null, false, (String) null, 246, (DefaultConstructorMarker) null)), tts(service, VOLC_TTS_RESOURCE, "Doubao TTS 2.0", new TtsBinding(TtsProtocol.VolcSpeech, VOLC_TTS_ENDPOINT, VOLC_TTS_RESOURCE, "zh_female_vv_uranus_bigtts", list, map, i, defaultConstructorMarker)), tts(service, "seed-tts-1.0", "Doubao TTS 1.0", new TtsBinding(TtsProtocol.VolcSpeech, VOLC_TTS_ENDPOINT, "seed-tts-1.0", "zh_female_cancan_mars_bigtts", list, map, i, defaultConstructorMarker)), new VoiceModel(service, VolcRealtimeConfig.MODEL, "Doubao Realtime", (SttBinding) null, (TtsBinding) null, new RealtimeBinding(RealtimeProtocol.VolcDuplex, VolcRealtimeProtocol.ENDPOINT, VolcRealtimeConfig.DEFAULT_SPEAKER), (VoiceModelOrigin) null, false, 216, (DefaultConstructorMarker) null)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePresetPlan volc$lambda$3(Map v) throws VoiceModelError.IncompleteConfig {
        VoiceCredentials voiceCredentials;
        Intrinsics.checkNotNullParameter(v, "v");
        String str = (String) v.get(F_API_KEY);
        String str2 = str == null ? "" : str;
        String str3 = (String) v.get(F_APP_ID);
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) v.get(F_ACCESS_TOKEN);
        String str6 = str5 == null ? "" : str5;
        if (str2.length() > 0) {
            voiceCredentials = new VoiceCredentials(str2, null, null, 6, null);
        } else {
            if (str4.length() <= 0 || str6.length() <= 0) {
                throw new VoiceModelError.IncompleteConfig("Enter an API key, or both App ID and access token");
            }
            voiceCredentials = new VoiceCredentials(null, str4, str6, 1, null);
        }
        VoiceVendors voiceVendors = INSTANCE;
        return new VoicePresetPlan(voiceVendors.owned(VoicePresets.VOLC_SERVICE, "Volcano Engine"), voiceCredentials, voiceVendors.volcModels(VoicePresets.VOLC_SERVICE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel volc$lambda$5(VoiceModel m) {
        VoiceModel voiceModelCopy;
        Intrinsics.checkNotNullParameter(m, "m");
        TtsBinding tts = m.getTts();
        return (tts == null || (voiceModelCopy = m.copy((254 & 1) != 0 ? m.serviceId : null, (254 & 2) != 0 ? m.id : null, (254 & 4) != 0 ? m.displayName : null, (254 & 8) != 0 ? m.stt : null, (254 & 16) != 0 ? m.tts : TtsBinding.copy$default(tts, null, null, m.getId(), null, null, null, 59, null), (254 & 32) != 0 ? m.realtime : null, (254 & 64) != 0 ? m.origin : null, (254 & 128) != 0 ? m.guessed : false)) == null) ? m : voiceModelCopy;
    }

    private final List<VoiceModel> bailianModels(String service, BailianRegion region, String workspace) {
        List<String> listTake = CollectionsKt.take(BailianProtocol.INSTANCE.getMODELS(), 2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        for (String str : listTake) {
            arrayList.add(INSTANCE.stt(service, str, Intrinsics.areEqual(str, BailianProtocol.DEFAULT_MODEL) ? "Fun-ASR Realtime" : "Paraformer Realtime v2", new SttBinding(SttProtocol.BailianStreaming, region.endpoint(workspace), region.name(), (String) null, workspace, (ChatInputAudioData) null, false, (String) null, 232, (DefaultConstructorMarker) null)));
        }
        return CollectionsKt.plus((Collection<? extends VoiceModel>) arrayList, tts(service, "qwen3-tts-flash", "Qwen TTS Flash", new TtsBinding(TtsProtocol.BailianQwenTts, region == BailianRegion.Singapore ? QWEN_TTS_SINGAPORE : QWEN_TTS_BEIJING, (String) null, "Cherry", (List) null, (Map) null, 52, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePresetPlan bailian$lambda$7(Map v) throws VoiceModelError.IncompleteConfig {
        Intrinsics.checkNotNullParameter(v, "v");
        VoiceVendors voiceVendors = INSTANCE;
        String strNeed = voiceVendors.need(v, F_API_KEY);
        BailianRegion bailianRegion = Intrinsics.areEqual(v.get(F_REGION), REGION_SINGAPORE) ? BailianRegion.Singapore : BailianRegion.Beijing;
        BailianProtocol.Companion companion = BailianProtocol.INSTANCE;
        String str = (String) v.get(F_WORKSPACE);
        if (str == null) {
            str = "";
        }
        String strWorkspace = companion.workspace(str);
        if (strWorkspace == null) {
            throw new VoiceModelError.IncompleteConfig("Business space ID is not valid");
        }
        String lowerCase = bailianRegion.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = "bailian:" + lowerCase;
        return new VoicePresetPlan(voiceVendors.owned(str2, "Bailian " + bailianRegion.name()), new VoiceCredentials(strNeed, null, null, 6, null), voiceVendors.bailianModels(str2, bailianRegion, strWorkspace));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List bailian$lambda$8(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return INSTANCE.bailianModels(id, StringsKt.endsWith$default(id, REGION_SINGAPORE, false, 2, (Object) null) ? BailianRegion.Singapore : BailianRegion.Beijing, "");
    }

    private final List<VoiceModel> miniMaxModels(String service, String endpoint) {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"male-qn-qingse", "female-shaonv", "female-yujie", "presenter_male", "presenter_female"});
        List<Pair> listListOf2 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("speech-2.8-hd", "Speech 2.8 HD"), TuplesKt.to("speech-2.8-turbo", "Speech 2.8 Turbo"), TuplesKt.to("speech-2.6-hd", "Speech 2.6 HD"), TuplesKt.to("speech-2.6-turbo", "Speech 2.6 Turbo"), TuplesKt.to("speech-02-hd", "Speech 02 HD"), TuplesKt.to("speech-02-turbo", "Speech 02 Turbo")});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf2, 10));
        for (Pair pair : listListOf2) {
            arrayList.add(INSTANCE.tts(service, (String) pair.component1(), (String) pair.component2(), new TtsBinding(TtsProtocol.MiniMaxT2a, endpoint, (String) null, (String) CollectionsKt.first(listListOf), listListOf, (Map) null, 36, (DefaultConstructorMarker) null)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePresetPlan miniMax$lambda$10(Map v) throws VoiceModelError.IncompleteConfig {
        Intrinsics.checkNotNullParameter(v, "v");
        VoiceVendors voiceVendors = INSTANCE;
        String strNeed = voiceVendors.need(v, F_API_KEY);
        boolean zAreEqual = Intrinsics.areEqual(v.get(F_REGION), REGION_INTL);
        String str = zAreEqual ? "minimax:intl" : "minimax:cn";
        return new VoicePresetPlan(voiceVendors.owned(str, zAreEqual ? "MiniMax Global" : "MiniMax"), new VoiceCredentials(strNeed, null, null, 6, null), voiceVendors.miniMaxModels(str, zAreEqual ? MINIMAX_INTL : MINIMAX_CN));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List openAi$lambda$13(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List<String> listTts = VoiceVoices.INSTANCE.tts(TtsProtocol.OpenAiSpeech);
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"gpt-4o-transcribe", "gpt-4o-mini-transcribe", "whisper-1"});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        for (String str : listListOf) {
            arrayList.add(INSTANCE.stt(s, str, str, new SttBinding(SttProtocol.AudioTranscriptions, "https://api.openai.com/v1", (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 252, (DefaultConstructorMarker) null)));
        }
        ArrayList arrayList2 = arrayList;
        List<String> listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"gpt-4o-mini-tts", "tts-1"});
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf2, 10));
        for (String str2 : listListOf2) {
            arrayList3.add(INSTANCE.tts(s, str2, str2, new TtsBinding(TtsProtocol.OpenAiSpeech, "https://api.openai.com/v1", (String) null, "alloy", listTts, (Map) null, 36, (DefaultConstructorMarker) null)));
            listTts = listTts;
        }
        return CollectionsKt.plus((Collection<? extends VoiceModel>) CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3), new VoiceModel(s, OpenAiCallProtocol.MODEL, OpenAiCallProtocol.MODEL, (SttBinding) null, (TtsBinding) null, new RealtimeBinding(RealtimeProtocol.OpenAiRealtime, OpenAiCallProtocol.ENDPOINT, OpenAiCallProtocol.VOICE), (VoiceModelOrigin) null, false, 216, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List gemini$lambda$15(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List listListOf = CollectionsKt.listOf(INSTANCE.stt(s, "gemini-2.5-flash", "Gemini 2.5 Flash", new SttBinding(SttProtocol.GeminiInline, GEMINI_BASE, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 252, (DefaultConstructorMarker) null)));
        List listListOf2 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("gemini-3.8-flash-tts", "Gemini 3.8 Flash TTS"), TuplesKt.to("gemini-3.8-flash-lite-tts", "Gemini 3.8 Flash Lite TTS")});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf2, 10));
        for (Iterator it = listListOf2.iterator(); it.hasNext(); it = it) {
            Pair pair = (Pair) it.next();
            arrayList.add(INSTANCE.tts(s, (String) pair.component1(), (String) pair.component2(), new TtsBinding(TtsProtocol.GeminiTts, GEMINI_BASE, (String) null, "Kore", (List) null, (Map) null, 52, (DefaultConstructorMarker) null)));
        }
        return CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel siliconFlow$lambda$19(VoiceModel m) {
        TtsBinding ttsBinding;
        Intrinsics.checkNotNullParameter(m, "m");
        TtsBinding tts = m.getTts();
        if (tts != null) {
            List<String> voices = tts.getVoices();
            if (!(voices instanceof Collection) || !voices.isEmpty()) {
                Iterator<T> it = voices.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        ttsBinding = tts;
                        break;
                    }
                    if (StringsKt.startsWith$default((String) it.next(), m.getId() + ":", false, 2, (Object) null)) {
                        ttsBinding = null;
                        break;
                    }
                }
            } else {
                ttsBinding = tts;
                break;
            }
            if (ttsBinding != null) {
                Pair<List<String>, Map<String, String>> pairSiliconFlowModelVoices = VendorModelLists.INSTANCE.siliconFlowModelVoices(m.getId(), CollectionsKt.emptyList());
                List<String> listComponent1 = pairSiliconFlowModelVoices.component1();
                VoiceModel voiceModelCopy = m.copy((254 & 1) != 0 ? m.serviceId : null, (254 & 2) != 0 ? m.id : null, (254 & 4) != 0 ? m.displayName : null, (254 & 8) != 0 ? m.stt : null, (254 & 16) != 0 ? m.tts : TtsBinding.copy$default(ttsBinding, null, null, null, (String) CollectionsKt.first((List) listComponent1), listComponent1, pairSiliconFlowModelVoices.component2(), 7, null), (254 & 32) != 0 ? m.realtime : null, (254 & 64) != 0 ? m.origin : null, (254 & 128) != 0 ? m.guessed : false);
                if (voiceModelCopy != null) {
                    return voiceModelCopy;
                }
            }
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List siliconFlow$lambda$21(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List<String> siliconflow_voices = VendorModelLists.INSTANCE.getSILICONFLOW_VOICES();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(siliconflow_voices, 10));
        Iterator<T> it = siliconflow_voices.iterator();
        while (it.hasNext()) {
            arrayList.add("FunAudioLLM/CosyVoice2-0.5B:" + ((String) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        VoiceVendors voiceVendors = INSTANCE;
        return CollectionsKt.listOf((Object[]) new VoiceModel[]{voiceVendors.stt(s, "FunAudioLLM/SenseVoiceSmall", "SenseVoice Small", new SttBinding(SttProtocol.AudioTranscriptions, SILICONFLOW_BASE, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 252, (DefaultConstructorMarker) null)), voiceVendors.tts(s, "FunAudioLLM/CosyVoice2-0.5B", "CosyVoice2", new TtsBinding(TtsProtocol.OpenAiSpeech, SILICONFLOW_BASE, (String) null, (String) arrayList2.get(1), arrayList2, (Map) null, 36, (DefaultConstructorMarker) null))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List zhipu$lambda$22(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"tongtong", "chuichui", "xiaochen", "jam", "kazi", "douji", "luodo"});
        VoiceVendors voiceVendors = INSTANCE;
        return CollectionsKt.listOf((Object[]) new VoiceModel[]{voiceVendors.stt(s, "glm-asr-2512", "GLM-ASR-2512", new SttBinding(SttProtocol.AudioTranscriptions, ZHIPU_BASE, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 252, (DefaultConstructorMarker) null)), voiceVendors.stt(s, "glm-asr", "GLM-ASR", new SttBinding(SttProtocol.AudioTranscriptions, ZHIPU_BASE, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 252, (DefaultConstructorMarker) null)), voiceVendors.tts(s, "glm-tts", "GLM-TTS", new TtsBinding(TtsProtocol.OpenAiSpeech, ZHIPU_BASE, (String) null, (String) CollectionsKt.first(listListOf), listListOf, (Map) null, 36, (DefaultConstructorMarker) null))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List groq$lambda$24(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"autumn", "diana", "hannah", "austin", "daniel", "troy"});
        List<String> listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"whisper-large-v3-turbo", "whisper-large-v3"});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf2, 10));
        for (String str : listListOf2) {
            arrayList.add(INSTANCE.stt(s, str, str, new SttBinding(SttProtocol.AudioTranscriptions, GROQ_BASE, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 252, (DefaultConstructorMarker) null)));
        }
        return CollectionsKt.plus((Collection<? extends VoiceModel>) arrayList, INSTANCE.tts(s, "canopylabs/orpheus-v1-english", "Orpheus English", new TtsBinding(TtsProtocol.OpenAiSpeech, GROQ_BASE, (String) null, (String) CollectionsKt.first(listListOf), listListOf, (Map) null, 36, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List elevenLabs$lambda$26(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"21m00Tcm4TlvDq8ikWAM", "EXAVITQu4vr4xnSDxMaL", "pNInz6obpgDQGcFmaJgB", "ErXwobaYiN019PkySvjV"});
        List listListOf2 = CollectionsKt.listOf(INSTANCE.stt(s, "scribe_v1", "Scribe", new SttBinding(SttProtocol.ElevenLabsUpload, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null)));
        List<Pair> listListOf3 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("eleven_multilingual_v2", "Multilingual v2"), TuplesKt.to("eleven_flash_v2_5", "Flash v2.5")});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf3, 10));
        for (Pair pair : listListOf3) {
            arrayList.add(INSTANCE.tts(s, (String) pair.component1(), (String) pair.component2(), new TtsBinding(TtsProtocol.ElevenLabsSpeech, (String) null, (String) null, (String) CollectionsKt.first(listListOf), listListOf, (Map) null, 38, (DefaultConstructorMarker) null)));
            listListOf = listListOf;
        }
        return CollectionsKt.plus((Collection) listListOf2, (Iterable) arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List deepgram$lambda$27(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"aura-2-thalia-en", "aura-2-andromeda-en", "aura-2-helena-en", "aura-2-apollo-en", "aura-2-arcas-en"});
        VoiceVendors voiceVendors = INSTANCE;
        return CollectionsKt.listOf((Object[]) new VoiceModel[]{voiceVendors.stt(s, "nova-3", "Nova-3", new SttBinding(SttProtocol.DeepgramUpload, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null)), voiceVendors.tts(s, "aura-2", "Aura 2", new TtsBinding(TtsProtocol.DeepgramSpeak, (String) null, (String) null, (String) CollectionsKt.first(listListOf), listListOf, (Map) null, 38, (DefaultConstructorMarker) null))});
    }

    private final List<VoiceModel> azureModels(String service, String region) {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"zh-CN-XiaoxiaoNeural", "zh-CN-YunxiNeural", "zh-CN-XiaoyiNeural", "en-US-JennyNeural", "en-US-GuyNeural"});
        return CollectionsKt.listOf((Object[]) new VoiceModel[]{stt(service, "speech-to-text", "Speech to Text", new SttBinding(SttProtocol.AzureShortAudio, (String) null, region, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 250, (DefaultConstructorMarker) null)), tts(service, "neural-tts", "Neural TTS", new TtsBinding(TtsProtocol.AzureSpeech, (String) null, region, (String) CollectionsKt.first(listListOf), listListOf, (Map) null, 34, (DefaultConstructorMarker) null))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePresetPlan azure$lambda$28(Map v) throws VoiceModelError.IncompleteConfig {
        Intrinsics.checkNotNullParameter(v, "v");
        VoiceVendors voiceVendors = INSTANCE;
        String strNeed = voiceVendors.need(v, F_API_KEY);
        String lowerCase = voiceVendors.need(v, F_REGION).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!new Regex("[a-z0-9]{2,32}").matches(lowerCase)) {
            throw new VoiceModelError.IncompleteConfig("Region is not valid");
        }
        String str = "azure:" + lowerCase;
        return new VoicePresetPlan(voiceVendors.owned(str, "Azure Speech " + lowerCase), new VoiceCredentials(strNeed, null, null, 6, null), voiceVendors.azureModels(str, lowerCase));
    }

    private final List<VoiceModel> tencentModels(String service) {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"101001", "101002", "101004", "101005", "101015"});
        return CollectionsKt.listOf((Object[]) new VoiceModel[]{stt(service, "16k_zh", "Sentence ASR 16k", new SttBinding(SttProtocol.TencentSentence, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null)), stt(service, "8k_zh", "Sentence ASR 8k (phone)", new SttBinding(SttProtocol.TencentSentence, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null)), tts(service, "tts", "Speech Synthesis", new TtsBinding(TtsProtocol.TencentVoice, (String) null, (String) null, (String) CollectionsKt.first(listListOf), listListOf, (Map) null, 38, (DefaultConstructorMarker) null))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePresetPlan tencent$lambda$29(Map v) {
        Intrinsics.checkNotNullParameter(v, "v");
        VoiceVendors voiceVendors = INSTANCE;
        return new VoicePresetPlan(voiceVendors.owned("tencent", "Tencent Cloud"), new VoiceCredentials(voiceVendors.need(v, F_SECRET_KEY), voiceVendors.need(v, F_SECRET_ID), null, 4, null), voiceVendors.tencentModels("tencent"));
    }

    private final List<VoiceModel> xfyunModels(String service) {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"xiaoyan", "aisjiuxu", "aisxping", "aisjinger", "aisbabyxu"});
        return CollectionsKt.listOf((Object[]) new VoiceModel[]{stt(service, "iat", "Dictation", new SttBinding(SttProtocol.XfyunDictation, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null)), tts(service, "tts", "Online Synthesis", new TtsBinding(TtsProtocol.XfyunSynthesis, (String) null, (String) null, (String) CollectionsKt.first(listListOf), listListOf, (Map) null, 38, (DefaultConstructorMarker) null))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePresetPlan xfyun$lambda$30(Map v) {
        Intrinsics.checkNotNullParameter(v, "v");
        VoiceVendors voiceVendors = INSTANCE;
        return new VoicePresetPlan(voiceVendors.owned("xfyun", "iFlytek"), new VoiceCredentials(voiceVendors.need(v, F_API_KEY), voiceVendors.need(v, F_APP_ID), voiceVendors.need(v, F_API_SECRET)), voiceVendors.xfyunModels("xfyun"));
    }

    public final List<VoiceVendor> getAll() {
        return all;
    }

    public final VoiceVendor byId(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((VoiceVendor) next).getId(), id)) {
                return (VoiceVendor) next;
            }
        }
        next = null;
        return (VoiceVendor) next;
    }

    public final VoiceVendor forService(String serviceId) {
        Object next;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((VoiceVendor) next).owns(serviceId)) {
                return (VoiceVendor) next;
            }
        }
        next = null;
        return (VoiceVendor) next;
    }
}
