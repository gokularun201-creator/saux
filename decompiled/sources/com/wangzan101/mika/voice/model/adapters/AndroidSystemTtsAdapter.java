package com.wangzan101.mika.voice.model.adapters;

import android.content.Context;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.AndroidSystemTtsEngine;
import com.wangzan101.mika.voice.SystemTtsEngine;
import com.wangzan101.mika.voice.SystemTtsModel;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSystemTtsAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/AndroidSystemTtsAdapter;", "Lcom/wangzan101/mika/voice/model/adapters/TtsAdapter;", "engineFactory", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcom/wangzan101/mika/voice/SystemTtsEngine;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "protocol", "Lcom/wangzan101/mika/voice/model/TtsProtocol;", "getProtocol", "()Lcom/wangzan101/mika/voice/model/TtsProtocol;", "create", "Lcom/wangzan101/mika/core/model/TtsModel;", "context", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSystemTtsAdapter implements TtsAdapter {
    public static final int $stable = 0;
    private final Function1<Context, SystemTtsEngine> engineFactory;
    private final TtsProtocol protocol;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidSystemTtsAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidSystemTtsAdapter(Function1<? super Context, ? extends SystemTtsEngine> engineFactory) {
        Intrinsics.checkNotNullParameter(engineFactory, "engineFactory");
        this.engineFactory = engineFactory;
        this.protocol = TtsProtocol.AndroidSystem;
    }

    public /* synthetic */ AndroidSystemTtsAdapter(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.wangzan101.mika.voice.model.adapters.AndroidSystemTtsAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidSystemTtsAdapter._init_$lambda$0((Context) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidSystemTtsEngine _init_$lambda$0(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new AndroidSystemTtsEngine(it);
    }

    @Override // com.wangzan101.mika.voice.model.adapters.TtsAdapter
    public TtsProtocol getProtocol() {
        return this.protocol;
    }

    @Override // com.wangzan101.mika.voice.model.adapters.TtsAdapter
    public TtsModel create(Context context, ResolvedVoiceModel model, TtsCapabilities capabilities) throws VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        TtsBinding tts = model.getModel().getTts();
        if (tts == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.TTS, null, 2, null);
        }
        if (tts.getProtocol() != getProtocol()) {
            throw new VoiceModelError.Unsupported(VoiceCapability.TTS, tts.getProtocol().name());
        }
        final Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return new SystemTtsModel(applicationContext, this.engineFactory, new Function0() { // from class: com.wangzan101.mika.voice.model.adapters.AndroidSystemTtsAdapter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSystemTtsAdapter.create$lambda$1(applicationContext);
            }
        }, new Function0() { // from class: com.wangzan101.mika.voice.model.adapters.AndroidSystemTtsAdapter$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSystemTtsAdapter.create$lambda$2(applicationContext);
            }
        }, capabilities.getMaxChars());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppLanguage create$lambda$1(Context context) {
        AppLanguage.Companion companion = AppLanguage.INSTANCE;
        Intrinsics.checkNotNull(context);
        return companion.resolved(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File create$lambda$2(Context context) {
        return new File(context.getCacheDir(), "voice");
    }
}
