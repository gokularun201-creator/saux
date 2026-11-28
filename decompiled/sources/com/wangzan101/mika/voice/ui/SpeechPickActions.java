package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BÍ\u0001\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012&\b\u0002\u0010\r\u001a \u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u000e\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R#\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR/\u0010\r\u001a \u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001b¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/voice/ui/SpeechPickActions;", "", "pick", "Lkotlin/Function1;", "Lcom/wangzan101/mika/voice/SpeechChoice;", "", "pickRef", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "pickModel", "Lkotlin/Function2;", "", "openDoubao", "Lkotlin/Function0;", "saveDoubao", "Lkotlin/Function4;", "useDoubao", "clearDoubao", "openFunAsr", "useFunAsr", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getPick", "()Lkotlin/jvm/functions/Function1;", "getPickRef", "getPickModel", "()Lkotlin/jvm/functions/Function2;", "getOpenDoubao", "()Lkotlin/jvm/functions/Function0;", "getSaveDoubao", "()Lkotlin/jvm/functions/Function4;", "getUseDoubao", "getClearDoubao", "getOpenFunAsr", "getUseFunAsr", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechPickActions {
    public static final int $stable = 0;
    private final Function0<Unit> clearDoubao;
    private final Function0<Unit> openDoubao;
    private final Function0<Unit> openFunAsr;
    private final Function1<SpeechChoice, Unit> pick;
    private final Function2<String, String, Unit> pickModel;
    private final Function1<VoiceModelRef, Unit> pickRef;
    private final Function4<String, String, String, String, Unit> saveDoubao;
    private final Function1<String, Unit> useDoubao;
    private final Function0<Unit> useFunAsr;

    public SpeechPickActions() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SpeechPickActions(Function1<? super SpeechChoice, Unit> pick, Function1<? super VoiceModelRef, Unit> pickRef, Function2<? super String, ? super String, Unit> pickModel, Function0<Unit> openDoubao, Function4<? super String, ? super String, ? super String, ? super String, Unit> saveDoubao, Function1<? super String, Unit> useDoubao, Function0<Unit> clearDoubao, Function0<Unit> openFunAsr, Function0<Unit> useFunAsr) {
        Intrinsics.checkNotNullParameter(pick, "pick");
        Intrinsics.checkNotNullParameter(pickRef, "pickRef");
        Intrinsics.checkNotNullParameter(pickModel, "pickModel");
        Intrinsics.checkNotNullParameter(openDoubao, "openDoubao");
        Intrinsics.checkNotNullParameter(saveDoubao, "saveDoubao");
        Intrinsics.checkNotNullParameter(useDoubao, "useDoubao");
        Intrinsics.checkNotNullParameter(clearDoubao, "clearDoubao");
        Intrinsics.checkNotNullParameter(openFunAsr, "openFunAsr");
        Intrinsics.checkNotNullParameter(useFunAsr, "useFunAsr");
        this.pick = pick;
        this.pickRef = pickRef;
        this.pickModel = pickModel;
        this.openDoubao = openDoubao;
        this.saveDoubao = saveDoubao;
        this.useDoubao = useDoubao;
        this.clearDoubao = clearDoubao;
        this.openFunAsr = openFunAsr;
        this.useFunAsr = useFunAsr;
    }

    public /* synthetic */ SpeechPickActions(Function1 function1, Function1 function2, Function2 function3, Function0 function0, Function4 function4, Function1 function5, Function0 function6, Function0 function7, Function0 function8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.wangzan101.mika.voice.ui.SpeechPickActions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeechPickActions._init_$lambda$0((SpeechChoice) obj);
            }
        } : function1, (i & 2) != 0 ? new Function1() { // from class: com.wangzan101.mika.voice.ui.SpeechPickActions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeechPickActions._init_$lambda$1((VoiceModelRef) obj);
            }
        } : function2, (i & 4) != 0 ? new Function2() { // from class: com.wangzan101.mika.voice.ui.SpeechPickActions$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SpeechPickActions._init_$lambda$2((String) obj, (String) obj2);
            }
        } : function3, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechPickActions$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 16) != 0 ? new Function4() { // from class: com.wangzan101.mika.voice.ui.SpeechPickActions$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return SpeechPickActions._init_$lambda$4((String) obj, (String) obj2, (String) obj3, (String) obj4);
            }
        } : function4, (i & 32) != 0 ? new Function1() { // from class: com.wangzan101.mika.voice.ui.SpeechPickActions$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeechPickActions._init_$lambda$5((String) obj);
            }
        } : function5, (i & 64) != 0 ? new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechPickActions$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function6, (i & 128) != 0 ? new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechPickActions$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function7, (i & 256) != 0 ? new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechPickActions$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(SpeechChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<SpeechChoice, Unit> getPick() {
        return this.pick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(VoiceModelRef it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<VoiceModelRef, Unit> getPickRef() {
        return this.pickRef;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<String, String, Unit> getPickModel() {
        return this.pickModel;
    }

    public final Function0<Unit> getOpenDoubao() {
        return this.openDoubao;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        Intrinsics.checkNotNullParameter(str3, "<unused var>");
        Intrinsics.checkNotNullParameter(str4, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function4<String, String, String, String, Unit> getSaveDoubao() {
        return this.saveDoubao;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getUseDoubao() {
        return this.useDoubao;
    }

    public final Function0<Unit> getClearDoubao() {
        return this.clearDoubao;
    }

    public final Function0<Unit> getOpenFunAsr() {
        return this.openFunAsr;
    }

    public final Function0<Unit> getUseFunAsr() {
        return this.useFunAsr;
    }
}
