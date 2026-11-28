package com.wangzan101.mika.settings.ui;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.model.decision.DecisionChoice;
import com.wangzan101.mika.core.model.decision.DecisionConfig;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.core.model.decision.DecisionProtocol;
import com.wangzan101.mika.settings.DecisionSettings;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: JevSettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0080@¢\u0006\u0002\u0010\u0004\u001a#\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0007¢\u0006\u0002\u0010\u000b\u001a»\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u00012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0007¢\u0006\u0002\u0010\u001f¨\u0006 ²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2 = {"testDecisionConnection", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "(Lcom/wangzan101/mika/core/model/decision/DecisionModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "JevSettingsScreen", "", "settings", "Lcom/wangzan101/mika/settings/DecisionSettings;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/DecisionSettings;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "JevSettingsContent", "config", "Lcom/wangzan101/mika/core/model/decision/DecisionConfig;", VoiceVendors.F_API_KEY, "", "preset", "Lcom/wangzan101/mika/settings/ui/JevPreset;", "busy", HistoryRead.NOTICE, "", "canSave", "canTest", "aiPlatformUnsupported", "onConfig", "Lkotlin/Function1;", "onKey", "onPreset", "onSave", "onTest", "(Lcom/wangzan101/mika/core/model/decision/DecisionConfig;Ljava/lang/String;Lcom/wangzan101/mika/settings/ui/JevPreset;ZLjava/lang/Integer;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "app_release", "key", "showKey"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class JevSettingsScreenKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$testDecisionConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: JevSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.JevSettingsScreenKt", f = "JevSettingsScreen.kt", i = {}, l = {64}, m = "testDecisionConnection", n = {}, s = {})
    static final class C16451 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C16451(Continuation<? super C16451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JevSettingsScreenKt.testDecisionConnection(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JevSettingsContent$lambda$29(DecisionConfig decisionConfig, String str, JevPreset jevPreset, boolean z, Integer num, boolean z2, boolean z3, boolean z4, Function1 function1, Function1 function2, Function1 function3, Function0 function0, Function0 function4, Function0 function5, int i, int i2, int i3, Composer composer, int i4) {
        JevSettingsContent(decisionConfig, str, jevPreset, z, num, z2, z3, z4, function1, function2, function3, function0, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JevSettingsScreen$lambda$25(DecisionSettings decisionSettings, Function0 function0, int i, Composer composer, int i2) {
        JevSettingsScreen(decisionSettings, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object testDecisionConnection(DecisionModel decisionModel, Continuation<? super Boolean> continuation) {
        C16451 c16451;
        if (continuation instanceof C16451) {
            c16451 = (C16451) continuation;
            if ((c16451.label & Integer.MIN_VALUE) != 0) {
                c16451.label -= Integer.MIN_VALUE;
            } else {
                c16451 = new C16451(continuation);
            }
        } else {
            c16451 = new C16451(continuation);
        }
        C16451 c16452 = c16451;
        Object objChoose = c16452.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16452.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objChoose);
            JsonElement jsonElementJsonPrimitive = JsonElementKt.JsonPrimitive("Hello!");
            Map<String, String> mapLinkedMapOf = MapsKt.linkedMapOf(TuplesKt.to("greeting", "A greeting"), TuplesKt.to("other", "Anything else"));
            c16452.label = 1;
            objChoose = decisionModel.choose(jsonElementJsonPrimitive, "Classify this synthetic test message.", mapLinkedMapOf, null, c16452);
            if (objChoose == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objChoose);
        }
        return Boxing.boxBoolean(Intrinsics.areEqual(((DecisionChoice) objChoose).getChoice(), "greeting"));
    }

    /* JADX WARN: Failed to calculate best type for var: r0v44 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v44 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v44 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v44 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v44 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v44 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v44 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v44 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v62 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v62 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v62 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v62 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v62 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v62 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v62 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v62 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v64 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v64 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v64 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v64 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v64 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v64 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v64 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v64 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v65 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v65 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v65 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v65 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v66 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v66 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v66 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v66 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v0 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v0 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v0 androidx.compose.runtime.Composer, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    public static final void JevSettingsScreen(final DecisionSettings settings, Function0<Unit> onBack, Composer composer, int i) {
        int i2;
        final MutableState mutableState;
        final int i3;
        final Function0<Unit> function0;
        Composer composer2;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(578699499);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(settings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(578699499, i4, -1, "com.wangzan101.mika.settings.ui.JevSettingsScreen (JevSettingsScreen.kt:69)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(settings);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(settings.getState().getValue(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(settings);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                String strApiKey = settings.apiKey();
                if (StringsKt.isBlank(strApiKey)) {
                    strApiKey = JevPreset.INSTANCE.of(settings.getState().getValue()) == JevPreset.Google ? settings.storedGeminiApiKey() : "";
                }
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(strApiKey, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(settings);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(JevPreset.INSTANCE.of(JevSettingsScreen$lambda$1(mutableState2)), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i4 & 112, 1);
            boolean zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(JevSettingsScreen$lambda$1(mutableState2).getEndpoint());
            boolean z = settings.canSave(JevSettingsScreen$lambda$1(mutableState2), JevSettingsScreen$lambda$5(mutableState3)) && !zIsAiPlatformEndpoint;
            boolean z2 = settings.canTest(JevSettingsScreen$lambda$1(mutableState2), JevSettingsScreen$lambda$5(mutableState3)) && !zIsAiPlatformEndpoint;
            DecisionConfig decisionConfigJevSettingsScreen$lambda$1 = JevSettingsScreen$lambda$1(mutableState2);
            String strJevSettingsScreen$lambda$5 = JevSettingsScreen$lambda$5(mutableState3);
            JevPreset jevPresetJevSettingsScreen$lambda$8 = JevSettingsScreen$lambda$8(mutableState4);
            boolean zJevSettingsScreen$lambda$11 = JevSettingsScreen$lambda$11(mutableState5);
            Integer numJevSettingsScreen$lambda$14 = JevSettingsScreen$lambda$14(mutableState6);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged4 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState4);
            JevSettingsScreenKt$JevSettingsScreen$1$1 jevSettingsScreenKt$JevSettingsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || jevSettingsScreenKt$JevSettingsScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                jevSettingsScreenKt$JevSettingsScreen$1$1RememberedValue = new JevSettingsScreenKt$JevSettingsScreen$1$1(mutableState5, mutableState2, mutableState3, mutableState4, mutableState6);
                composerStartRestartGroup.updateRememberedValue(jevSettingsScreenKt$JevSettingsScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Function1 function1 = (Function1) ((KFunction) jevSettingsScreenKt$JevSettingsScreen$1$1RememberedValue);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged5 = composerStartRestartGroup.changed(mutableState3);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JevSettingsScreenKt.JevSettingsScreen$lambda$18$lambda$17(mutableState5, mutableState3, mutableState6, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            Function1 function2 = (Function1) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged6 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(settings) | composerStartRestartGroup.changed(mutableState4);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState6;
                Function1 function3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JevSettingsScreenKt.JevSettingsScreen$lambda$20$lambda$19(settings, mutableState5, mutableState2, mutableState3, mutableState4, mutableState, (JevPreset) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function3);
                objRememberedValue8 = function3;
            } else {
                mutableState = mutableState6;
            }
            Function1 function4 = (Function1) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(r6);
            boolean zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(settings);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                final MutableState mutableState7 = mutableState;
                Function0 function5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JevSettingsScreenKt.JevSettingsScreen$lambda$22$lambda$21(coroutineScope, mutableState5, mutableState7, mutableState2, mutableState3, settings);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function5);
                objRememberedValue9 = function5;
            }
            Function0 function6 = (Function0) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged8 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(settings);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChanged8 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                final MutableState mutableState8 = mutableState;
                Function0 function7 = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JevSettingsScreenKt.JevSettingsScreen$lambda$24$lambda$23(coroutineScope, mutableState5, mutableState8, mutableState2, mutableState3, settings);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function7);
                objRememberedValue10 = function7;
            }
            composerStartRestartGroup.endReplaceGroup();
            Composer composer3 = composerStartRestartGroup;
            i3 = i;
            function0 = onBack;
            JevSettingsContent(decisionConfigJevSettingsScreen$lambda$1, strJevSettingsScreen$lambda$5, jevPresetJevSettingsScreen$lambda$8, zJevSettingsScreen$lambda$11, numJevSettingsScreen$lambda$14, z, z2, zIsAiPlatformEndpoint, function1, function2, function4, function6, (Function0) objRememberedValue10, onBack, composer3, 0, (i4 << 6) & 7168, 0);
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            i3 = i;
            function0 = onBack;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JevSettingsScreenKt.JevSettingsScreen$lambda$25(settings, function0, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final DecisionConfig JevSettingsScreen$lambda$1(MutableState<DecisionConfig> mutableState) {
        return mutableState.getValue();
    }

    private static final String JevSettingsScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final JevPreset JevSettingsScreen$lambda$8(MutableState<JevPreset> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean JevSettingsScreen$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void JevSettingsScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Integer JevSettingsScreen$lambda$14(MutableState<Integer> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void JevSettingsScreen$edit(MutableState<Boolean> mutableState, MutableState<DecisionConfig> mutableState2, MutableState<String> mutableState3, MutableState<JevPreset> mutableState4, MutableState<Integer> mutableState5, DecisionConfig decisionConfig) {
        if (JevSettingsScreen$lambda$11(mutableState)) {
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(decisionConfig.getEndpoint(), JevSettingsScreen$lambda$1(mutableState2).getEndpoint());
        boolean zAreEqual2 = Intrinsics.areEqual(decisionConfig.getModel(), JevSettingsScreen$lambda$1(mutableState2).getModel());
        if (!zAreEqual) {
            mutableState3.setValue("");
        }
        if (!zAreEqual || !zAreEqual2) {
            mutableState4.setValue(JevPreset.INSTANCE.of(decisionConfig));
        }
        if (!zAreEqual || !zAreEqual2) {
            decisionConfig = DecisionConfig.copy$default(decisionConfig, false, null, null, DecisionConfig.INSTANCE.inferredProtocol(decisionConfig.getEndpoint(), decisionConfig.getModel()), 7, null);
        }
        mutableState2.setValue(decisionConfig);
        mutableState5.setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JevSettingsScreen$lambda$18$lambda$17(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!JevSettingsScreen$lambda$11(mutableState)) {
            mutableState2.setValue(it);
            mutableState3.setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JevSettingsScreen$lambda$20$lambda$19(DecisionSettings decisionSettings, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, JevPreset p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (!JevSettingsScreen$lambda$11(mutableState)) {
            if (p == JevPreset.Google) {
                if (!Intrinsics.areEqual(p.getEndpoint(), JevSettingsScreen$lambda$1(mutableState2).getEndpoint()) || StringsKt.isBlank(JevSettingsScreen$lambda$5(mutableState3))) {
                    mutableState3.setValue(decisionSettings.storedGeminiApiKey());
                }
            } else if (p.getEndpoint() != null && !Intrinsics.areEqual(p.getEndpoint(), JevSettingsScreen$lambda$1(mutableState2).getEndpoint())) {
                mutableState3.setValue("");
            }
            mutableState4.setValue(p);
            String endpoint = p.getEndpoint();
            if (endpoint == null) {
                endpoint = JevSettingsScreen$lambda$1(mutableState2).getEndpoint();
            }
            String str = endpoint;
            String model = p.getModel();
            if (model == null) {
                model = JevSettingsScreen$lambda$1(mutableState2).getModel();
            }
            String str2 = model;
            DecisionConfig decisionConfigJevSettingsScreen$lambda$1 = JevSettingsScreen$lambda$1(mutableState2);
            DecisionProtocol protocol = p.getProtocol();
            if (protocol == null) {
                protocol = DecisionConfig.INSTANCE.inferredProtocol(str, str2);
            }
            mutableState2.setValue(DecisionConfig.copy$default(decisionConfigJevSettingsScreen$lambda$1, false, str, str2, protocol, 1, null));
            mutableState5.setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JevSettingsScreen$lambda$22$lambda$21(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, DecisionSettings decisionSettings) {
        if (!JevSettingsScreen$lambda$11(mutableState)) {
            JevSettingsScreen$lambda$12(mutableState, true);
            mutableState2.setValue(null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new JevSettingsScreenKt$JevSettingsScreen$4$1$1(decisionSettings, JevSettingsScreen$lambda$5(mutableState4), JevSettingsScreen$lambda$1(mutableState3), mutableState3, mutableState4, mutableState2, mutableState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JevSettingsScreen$lambda$24$lambda$23(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, DecisionSettings decisionSettings) {
        if (!JevSettingsScreen$lambda$11(mutableState)) {
            JevSettingsScreen$lambda$12(mutableState, true);
            mutableState2.setValue(null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new JevSettingsScreenKt$JevSettingsScreen$5$1$1(decisionSettings, JevSettingsScreen$lambda$1(mutableState3), JevSettingsScreen$lambda$5(mutableState4), mutableState2, mutableState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0163  */
    /* JADX WARN: Code duplicated, block: B:104:0x0166  */
    /* JADX WARN: Code duplicated, block: B:108:0x016d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0170  */
    /* JADX WARN: Code duplicated, block: B:111:0x0174  */
    /* JADX WARN: Code duplicated, block: B:113:0x017a  */
    /* JADX WARN: Code duplicated, block: B:114:0x017c  */
    /* JADX WARN: Code duplicated, block: B:116:0x017f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0184  */
    /* JADX WARN: Code duplicated, block: B:120:0x0187  */
    /* JADX WARN: Code duplicated, block: B:122:0x018b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0191  */
    /* JADX WARN: Code duplicated, block: B:128:0x0199  */
    /* JADX WARN: Code duplicated, block: B:129:0x019c  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01af  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:156:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:169:0x021d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0221  */
    /* JADX WARN: Code duplicated, block: B:173:0x0229  */
    /* JADX WARN: Code duplicated, block: B:176:0x0237  */
    /* JADX WARN: Code duplicated, block: B:178:0x023e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0246  */
    /* JADX WARN: Code duplicated, block: B:183:0x026f  */
    /* JADX WARN: Code duplicated, block: B:186:0x027d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0285  */
    /* JADX WARN: Code duplicated, block: B:191:0x0296  */
    /* JADX WARN: Code duplicated, block: B:192:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:195:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:196:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:199:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:202:0x0350  */
    /* JADX WARN: Code duplicated, block: B:206:0x035f  */
    /* JADX WARN: Code duplicated, block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    /* JADX WARN: Code duplicated, block: B:69:0x0109  */
    /* JADX WARN: Code duplicated, block: B:72:0x0112  */
    /* JADX WARN: Code duplicated, block: B:74:0x0117  */
    /* JADX WARN: Code duplicated, block: B:77:0x011f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0123  */
    /* JADX WARN: Code duplicated, block: B:82:0x012e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0135  */
    /* JADX WARN: Code duplicated, block: B:88:0x013d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0140  */
    /* JADX WARN: Code duplicated, block: B:91:0x0144  */
    /* JADX WARN: Code duplicated, block: B:93:0x014a  */
    /* JADX WARN: Code duplicated, block: B:94:0x014d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0156  */
    /* JADX WARN: Code duplicated, block: B:99:0x0159  */
    public static final void JevSettingsContent(final DecisionConfig config, final String apiKey, final JevPreset preset, final boolean z, final Integer num, boolean z2, boolean z3, boolean z4, final Function1<? super DecisionConfig, Unit> onConfig, final Function1<? super String, Unit> onKey, final Function1<? super JevPreset, Unit> onPreset, final Function0<Unit> onSave, final Function0<Unit> onTest, final Function0<Unit> onBack, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z5;
        int i11;
        boolean z6;
        boolean z7;
        boolean z8;
        int i12;
        boolean zIsAiPlatformEndpoint;
        boolean z9;
        boolean z10;
        int i13;
        Composer composer2;
        Object objRememberedValue;
        Composer composer3;
        final boolean z11;
        final boolean z12;
        final boolean z13;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i14;
        int i15;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(preset, "preset");
        Intrinsics.checkNotNullParameter(onConfig, "onConfig");
        Intrinsics.checkNotNullParameter(onKey, "onKey");
        Intrinsics.checkNotNullParameter(onPreset, "onPreset");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Intrinsics.checkNotNullParameter(onTest, "onTest");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1523596458);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(config) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(apiKey) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(preset.ordinal()) ? 256 : 128;
        }
        if ((i3 & 8) == 0) {
            if ((i & 3072) == 0) {
                i4 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
            }
            if ((i3 & 16) != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (composerStartRestartGroup.changed(num)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i4 |= i5;
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32) == 0 || !composerStartRestartGroup.changed(z2)) {
                        i15 = 65536;
                    } else {
                        i15 = 131072;
                    }
                    i4 |= i15;
                }
                if ((i & 1572864) != 0) {
                    if ((i3 & 64) == 0 || !composerStartRestartGroup.changed(z3)) {
                        i14 = 524288;
                    } else {
                        i14 = 1048576;
                    }
                    i4 |= i14;
                }
                if ((i & 12582912) != 0) {
                    i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(z4)) ? 4194304 : 8388608;
                }
                if ((i3 & 256) != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onConfig)) {
                        i6 = 67108864;
                    } else {
                        i6 = 33554432;
                    }
                    i4 |= i6;
                }
                if ((i3 & 512) != 0) {
                    i4 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(onKey)) {
                        i7 = 536870912;
                    } else {
                        i7 = 268435456;
                    }
                    i4 |= i7;
                }
                if ((i3 & 1024) != 0) {
                    i8 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(onPreset)) {
                        i9 = 4;
                    } else {
                        i9 = 2;
                    }
                    i8 = i9 | i2;
                } else {
                    i8 = i2;
                }
                if ((i3 & 2048) != 0) {
                    i8 |= 48;
                } else if ((i2 & 48) == 0) {
                    i8 |= composerStartRestartGroup.changedInstance(onSave) ? 32 : 16;
                }
                if ((i3 & 4096) != 0) {
                    i8 |= 384;
                } else if ((i2 & 384) == 0) {
                    i8 |= composerStartRestartGroup.changedInstance(onTest) ? 256 : 128;
                }
                if ((i3 & 8192) != 0) {
                    i8 |= 3072;
                } else if ((i2 & 3072) == 0) {
                    i8 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
                }
                i10 = i8;
                if ((306783379 & i4) == 306783378 || (i10 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if ((i3 & 32) != 0) {
                            if (DecisionSettings.INSTANCE.valid(config, apiKey) || DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint())) {
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                            i11 = i4 & (-458753);
                            z5 = z10;
                        } else {
                            z5 = z2;
                            i11 = i4;
                        }
                        if ((i3 & 64) != 0) {
                            z6 = false;
                            z7 = true;
                            if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey) || DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint())) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            i12 = i11 & (-3670017);
                        } else {
                            z6 = false;
                            z7 = true;
                            z8 = z3;
                            i12 = i11;
                        }
                        if ((i3 & 128) != 0) {
                            z9 = z8;
                            i4 = i12 & (-29360129);
                            zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                        } else {
                            zIsAiPlatformEndpoint = z4;
                            z9 = z8;
                            i4 = i12;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            i4 &= -29360129;
                        }
                        z5 = z2;
                        z9 = z3;
                        zIsAiPlatformEndpoint = z4;
                        composerStartRestartGroup = composerStartRestartGroup;
                        i10 = i10;
                        z6 = false;
                        z7 = true;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        i13 = i10;
                        ComposerKt.traceEventStart(-1523596458, i4, i13, "com.wangzan101.mika.settings.ui.JevSettingsContent (JevSettingsScreen.kt:177)");
                    } else {
                        i13 = i10;
                    }
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(1849434622);
                    objRememberedValue = composer2.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z6), null, 2, null);
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    final MutableState mutableState = (MutableState) objRememberedValue;
                    composer2.endReplaceGroup();
                    final boolean z14 = z5;
                    final boolean z15 = zIsAiPlatformEndpoint;
                    final boolean z16 = z9;
                    composer3 = composer2;
                    PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.jev_title, composer2, z6 ? 1 : 0), onBack, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), null, null, ComposableLambdaKt.rememberComposableLambda(1321392669, z7, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num2) {
                            invoke(columnScope, composer4, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: JevSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
                            final /* synthetic */ boolean $busy;
                            final /* synthetic */ Function1<JevPreset, Unit> $onPreset;
                            final /* synthetic */ JevPreset $preset;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass2(JevPreset jevPreset, boolean z, Function1<? super JevPreset, Unit> function1) {
                                this.$preset = jevPreset;
                                this.$busy = z;
                                this.$onPreset = function1;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
                                invoke(flowRowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, Function1 function1, JevPreset jevPreset) {
                                if (!z) {
                                    function1.invoke(jevPreset);
                                }
                                return Unit.INSTANCE;
                            }

                            public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
                                String strStringResource;
                                Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-747129918, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:189)");
                                }
                                EnumEntries<JevPreset> entries = JevPreset.getEntries();
                                JevPreset jevPreset = this.$preset;
                                final boolean z = this.$busy;
                                final Function1<JevPreset, Unit> function1 = this.$onPreset;
                                Iterator<JevPreset> it = entries.iterator();
                                while (it.hasNext()) {
                                    final JevPreset next = it.next();
                                    composer.startReplaceGroup(-732310100);
                                    if (next == JevPreset.Google) {
                                        strStringResource = "Google";
                                    } else if (next == JevPreset.TypeSafe) {
                                        strStringResource = "TypeSafe";
                                    } else if (next == JevPreset.OpenRouter) {
                                        strStringResource = ProviderStore.OPENROUTER_NAME;
                                    } else {
                                        if (next != JevPreset.Custom) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        strStringResource = StringResources_androidKt.stringResource(R.string.preset_custom, composer, 0);
                                    }
                                    composer.endReplaceGroup();
                                    boolean z2 = jevPreset == next;
                                    composer.startReplaceGroup(-1746271574);
                                    boolean zChanged = composer.changed(z) | composer.changed(function1) | composer.changed(next.ordinal());
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return JevSettingsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(z, function1, next);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    composer.endReplaceGroup();
                                    ControlsKt.SelectChip(strStringResource, z2, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-preset-" + next.name()), false, false, composer, 0, 48);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3, reason: invalid class name */
                        /* JADX INFO: compiled from: JevSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ String $apiKey;
                            final /* synthetic */ boolean $busy;
                            final /* synthetic */ DecisionConfig $config;
                            final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;
                            final /* synthetic */ Function1<String, Unit> $onKey;
                            final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass3(DecisionConfig decisionConfig, boolean z, Function1<? super DecisionConfig, Unit> function1, String str, Function1<? super String, Unit> function2, MutableState<Boolean> mutableState) {
                                this.$config = decisionConfig;
                                this.$busy = z;
                                this.$onConfig = function1;
                                this.$apiKey = str;
                                this.$onKey = function2;
                                this.$showKey$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (!z) {
                                    function1.invoke(DecisionConfig.copy$default(decisionConfig, false, it, null, null, 13, null));
                                }
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (!z) {
                                    function1.invoke(DecisionConfig.copy$default(decisionConfig, false, null, it, null, 11, null));
                                }
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4, reason: invalid class name */
                            /* JADX INFO: compiled from: JevSettingsScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
                                final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                                AnonymousClass4(MutableState<Boolean> mutableState) {
                                    this.$showKey$delegate = mutableState;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                                    JevSettingsScreenKt.JevSettingsContent$lambda$28(mutableState, !JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState));
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer, int i) {
                                    if ((i & 3) == 2 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1475262745, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                    }
                                    composer.startReplaceGroup(5004770);
                                    final MutableState<Boolean> mutableState = this.$showKey$delegate;
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    composer.endReplaceGroup();
                                    final MutableState<Boolean> mutableState2 = this.$showKey$delegate;
                                    ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1081592790, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.3.4.2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1081592790, i2, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                            }
                                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState2) ? R.string.hide : R.string.show, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 805306374, 510);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$5$lambda$4(boolean z, Function1 function1, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (!z) {
                                    function1.invoke(it);
                                }
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(283203111, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:200)");
                                }
                                String strStringResource = StringResources_androidKt.stringResource(R.string.jev_endpoint, composer, 0);
                                String endpoint = this.$config.getEndpoint();
                                composer.startReplaceGroup(-1746271574);
                                boolean zChanged = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                                final boolean z = this.$busy;
                                final Function1<DecisionConfig, Unit> function1 = this.$onConfig;
                                final DecisionConfig decisionConfig = this.$config;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(z, function1, decisionConfig, (String) obj);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9160InputRowzpcZPOU(strStringResource, endpoint, (Function1) objRememberedValue, DecisionConfig.GOOGLE_ENDPOINT, true, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-endpoint"), null, null, null, null, composer, 100887552, 0, 7872);
                                String strStringResource2 = StringResources_androidKt.stringResource(R.string.jev_model, composer, 0);
                                String model = this.$config.getModel();
                                composer.startReplaceGroup(-1746271574);
                                boolean zChanged2 = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                                final boolean z2 = this.$busy;
                                final Function1<DecisionConfig, Unit> function2 = this.$onConfig;
                                final DecisionConfig decisionConfig2 = this.$config;
                                Object objRememberedValue2 = composer.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2(z2, function2, decisionConfig2, (String) obj);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue2);
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9160InputRowzpcZPOU(strStringResource2, model, (Function1) objRememberedValue2, DecisionConfig.GOOGLE_MODEL, false, 0, false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-model"), null, null, null, null, composer, 100666368, 0, 7920);
                                String str = this.$apiKey;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged3 = composer.changed(this.$busy) | composer.changed(this.$onKey);
                                final boolean z3 = this.$busy;
                                final Function1<String, Unit> function3 = this.$onKey;
                                Object objRememberedValue3 = composer.rememberedValue();
                                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$5$lambda$4(z3, function3, (String) obj);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue3);
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9160InputRowzpcZPOU("API Key", str, (Function1) objRememberedValue3, StringResources_androidKt.stringResource(R.string.model_key_hint, composer, 0), false, KeyboardType.INSTANCE.m6024getPasswordPjHm6EE(), !JevSettingsScreenKt.JevSettingsContent$lambda$27(this.$showKey$delegate), 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-key"), null, null, null, ComposableLambdaKt.rememberComposableLambda(1475262745, true, new AnonymousClass4(this.$showKey$delegate), composer, 54), composer, 100859910, 384, 3728);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        public final void invoke(ColumnScope PageScaffold, Composer composer4, int i16) {
                            long warn;
                            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                            if ((i16 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1321392669, i16, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous> (JevSettingsScreen.kt:180)");
                            }
                            final DecisionConfig decisionConfig = config;
                            final Function1<DecisionConfig, Unit> function1 = onConfig;
                            final boolean z17 = z;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1424998160, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.1

                                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1, reason: invalid class name and collision with other inner class name */
                                /* JADX INFO: compiled from: JevSettingsScreen.kt */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                static final class C02351 implements Function3<RowScope, Composer, Integer, Unit> {
                                    final /* synthetic */ boolean $busy;
                                    final /* synthetic */ DecisionConfig $config;
                                    final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    C02351(DecisionConfig decisionConfig, Function1<? super DecisionConfig, Unit> function1, boolean z) {
                                        this.$config = decisionConfig;
                                        this.$onConfig = function1;
                                        this.$busy = z;
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                        invoke(rowScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, DecisionConfig decisionConfig, boolean z) {
                                        function1.invoke(DecisionConfig.copy$default(decisionConfig, z, null, null, null, 14, null));
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer, int i) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i & 17) == 16 && composer.getSkipping()) {
                                            composer.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-164519215, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:182)");
                                        }
                                        boolean enabled = this.$config.getEnabled();
                                        composer.startReplaceGroup(-1633490746);
                                        boolean zChanged = composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                                        final Function1<DecisionConfig, Unit> function1 = this.$onConfig;
                                        final DecisionConfig decisionConfig = this.$config;
                                        Object objRememberedValue = composer.rememberedValue();
                                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return JevSettingsScreenKt.AnonymousClass1.C02341.C02351.invoke$lambda$1$lambda$0(function1, decisionConfig, ((Boolean) obj).booleanValue());
                                                }
                                            };
                                            composer.updateRememberedValue(objRememberedValue);
                                        }
                                        composer.endReplaceGroup();
                                        ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-enabled"), !this.$busy, composer, 384, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num2) {
                                    invoke(columnScope, composer5, num2.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer5, int i17) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i17 & 17) == 16 && composer5.getSkipping()) {
                                        composer5.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1424998160, i17, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:181)");
                                    }
                                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.jev_enabled, composer5, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-164519215, true, new C02351(decisionConfig, function1, z17), composer5, 54), composer5, 3078, 3072, 8180);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer4, 54), composer4, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_privacy, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-privacy"), 0L, composer4, 48, 4);
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.jev_provider, composer4, 0), null, composer4, 0, 2);
                            float f = 8;
                            FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-747129918, true, new AnonymousClass2(preset, z, onPreset), composer4, 54), composer4, 1573302, 56);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(283203111, true, new AnonymousClass3(config, z, onConfig, apiKey, onKey, mutableState), composer4, 54), composer4, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(config.getProtocol() == DecisionProtocol.Google ? R.string.jev_google_endpoint_note : R.string.jev_endpoint_note, composer4, 0), null, 0L, composer4, 0, 6);
                            composer4.startReplaceGroup(-1451896010);
                            if (!z14) {
                                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(z15 ? R.string.jev_aiplatform_unsupported : R.string.jev_invalid, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-invalid"), MikaTheme.INSTANCE.getColors(composer4, 6).getWarn(), composer4, 48, 0);
                            }
                            composer4.endReplaceGroup();
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_apply_note, composer4, 0), null, 0L, composer4, 0, 6);
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.save, composer4, 0), onSave, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-save"), null, null, z14 && !z, composer4, 384, 24);
                            float f2 = 10;
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.jev_test, composer4, 0), onTest, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-test"), ButtonKind.Secondary, null, z16 && !z, composer4, 3456, 16);
                            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_test_note, composer4, 0), null, 0L, composer4, 0, 6);
                            Integer num2 = num;
                            if (num2 != null) {
                                int iIntValue = num2.intValue();
                                String strStringResource = StringResources_androidKt.stringResource(iIntValue, composer4, 0);
                                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "jev-result");
                                if (iIntValue == R.string.jev_test_failed || iIntValue == R.string.jev_save_failed) {
                                    composer4.startReplaceGroup(-1440607957);
                                    warn = MikaTheme.INSTANCE.getColors(composer4, 6).getWarn();
                                } else {
                                    composer4.startReplaceGroup(-1440607095);
                                    warn = MikaTheme.INSTANCE.getColors(composer4, 6).getOk();
                                }
                                composer4.endReplaceGroup();
                                RowsKt.m9157FooterNoteFNF3uiM(strStringResource, modifierTestTag, warn, composer4, 48, 0);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, ((i13 >> 6) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z11 = z9;
                    z12 = zIsAiPlatformEndpoint;
                    z13 = z5;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z13 = z2;
                    z11 = z3;
                    z12 = z4;
                    composer3 = composerStartRestartGroup;
                }
                scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JevSettingsScreenKt.JevSettingsContent$lambda$29(config, apiKey, preset, z, num, z13, z11, z12, onConfig, onKey, onPreset, onSave, onTest, onBack, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32) == 0) {
                    i15 = 65536;
                } else {
                    i15 = 65536;
                }
                i4 |= i15;
            }
            if ((i & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i14 = 524288;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            if ((i & 12582912) != 0) {
                i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(z4)) ? 4194304 : 8388608;
            }
            if ((i3 & 256) != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(onConfig)) {
                    i6 = 67108864;
                } else {
                    i6 = 33554432;
                }
                i4 |= i6;
            }
            if ((i3 & 512) != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(onKey)) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                i4 |= i7;
            }
            if ((i3 & 1024) != 0) {
                i8 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(onPreset)) {
                    i9 = 4;
                } else {
                    i9 = 2;
                }
                i8 = i9 | i2;
            } else {
                i8 = i2;
            }
            if ((i3 & 2048) != 0) {
                i8 |= 48;
            } else if ((i2 & 48) == 0) {
                i8 |= composerStartRestartGroup.changedInstance(onSave) ? 32 : 16;
            }
            if ((i3 & 4096) != 0) {
                i8 |= 384;
            } else if ((i2 & 384) == 0) {
                i8 |= composerStartRestartGroup.changedInstance(onTest) ? 256 : 128;
            }
            if ((i3 & 8192) != 0) {
                i8 |= 3072;
            } else if ((i2 & 3072) == 0) {
                i8 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
            }
            i10 = i8;
            if ((306783379 & i4) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if ((i3 & 32) != 0) {
                        if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        i11 = i4 & (-458753);
                        z5 = z10;
                    } else {
                        z5 = z2;
                        i11 = i4;
                    }
                    if ((i3 & 64) != 0) {
                        z6 = false;
                        z7 = true;
                        if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        i12 = i11 & (-3670017);
                    } else {
                        z6 = false;
                        z7 = true;
                        z8 = z3;
                        i12 = i11;
                    }
                    if ((i3 & 128) != 0) {
                        z9 = z8;
                        i4 = i12 & (-29360129);
                        zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                    } else {
                        zIsAiPlatformEndpoint = z4;
                        z9 = z8;
                        i4 = i12;
                    }
                } else {
                    if ((i3 & 32) != 0) {
                        if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        i11 = i4 & (-458753);
                        z5 = z10;
                    } else {
                        z5 = z2;
                        i11 = i4;
                    }
                    if ((i3 & 64) != 0) {
                        z6 = false;
                        z7 = true;
                        if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        i12 = i11 & (-3670017);
                    } else {
                        z6 = false;
                        z7 = true;
                        z8 = z3;
                        i12 = i11;
                    }
                    if ((i3 & 128) != 0) {
                        z9 = z8;
                        i4 = i12 & (-29360129);
                        zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                    } else {
                        zIsAiPlatformEndpoint = z4;
                        z9 = z8;
                        i4 = i12;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    i13 = i10;
                    ComposerKt.traceEventStart(-1523596458, i4, i13, "com.wangzan101.mika.settings.ui.JevSettingsContent (JevSettingsScreen.kt:177)");
                } else {
                    i13 = i10;
                }
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(1849434622);
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z6), null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue);
                }
                final MutableState<Boolean> mutableState2 = (MutableState) objRememberedValue;
                composer2.endReplaceGroup();
                final boolean z17 = z5;
                final boolean z18 = zIsAiPlatformEndpoint;
                final boolean z19 = z9;
                composer3 = composer2;
                PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.jev_title, composer2, z6 ? 1 : 0), onBack, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), null, null, ComposableLambdaKt.rememberComposableLambda(1321392669, z7, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num2) {
                        invoke(columnScope, composer4, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: JevSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
                        final /* synthetic */ boolean $busy;
                        final /* synthetic */ Function1<JevPreset, Unit> $onPreset;
                        final /* synthetic */ JevPreset $preset;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(JevPreset jevPreset, boolean z, Function1<? super JevPreset, Unit> function1) {
                            this.$preset = jevPreset;
                            this.$busy = z;
                            this.$onPreset = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
                            invoke(flowRowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, Function1 function1, JevPreset jevPreset) {
                            if (!z) {
                                function1.invoke(jevPreset);
                            }
                            return Unit.INSTANCE;
                        }

                        public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
                            String strStringResource;
                            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-747129918, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:189)");
                            }
                            EnumEntries<JevPreset> entries = JevPreset.getEntries();
                            JevPreset jevPreset = this.$preset;
                            final boolean z = this.$busy;
                            final Function1 function1 = this.$onPreset;
                            Iterator<JevPreset> it = entries.iterator();
                            while (it.hasNext()) {
                                final JevPreset next = it.next();
                                composer.startReplaceGroup(-732310100);
                                if (next == JevPreset.Google) {
                                    strStringResource = "Google";
                                } else if (next == JevPreset.TypeSafe) {
                                    strStringResource = "TypeSafe";
                                } else if (next == JevPreset.OpenRouter) {
                                    strStringResource = ProviderStore.OPENROUTER_NAME;
                                } else {
                                    if (next != JevPreset.Custom) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    strStringResource = StringResources_androidKt.stringResource(R.string.preset_custom, composer, 0);
                                }
                                composer.endReplaceGroup();
                                boolean z2 = jevPreset == next;
                                composer.startReplaceGroup(-1746271574);
                                boolean zChanged = composer.changed(z) | composer.changed(function1) | composer.changed(next.ordinal());
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(z, function1, next);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.SelectChip(strStringResource, z2, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-preset-" + next.name()), false, false, composer, 0, 48);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3, reason: invalid class name */
                    /* JADX INFO: compiled from: JevSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ String $apiKey;
                        final /* synthetic */ boolean $busy;
                        final /* synthetic */ DecisionConfig $config;
                        final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;
                        final /* synthetic */ Function1<String, Unit> $onKey;
                        final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass3(DecisionConfig decisionConfig, boolean z, Function1<? super DecisionConfig, Unit> function1, String str, Function1<? super String, Unit> function2, MutableState<Boolean> mutableState) {
                            this.$config = decisionConfig;
                            this.$busy = z;
                            this.$onConfig = function1;
                            this.$apiKey = str;
                            this.$onKey = function2;
                            this.$showKey$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(DecisionConfig.copy$default(decisionConfig, false, it, null, null, 13, null));
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(DecisionConfig.copy$default(decisionConfig, false, null, it, null, 11, null));
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4, reason: invalid class name */
                        /* JADX INFO: compiled from: JevSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                            AnonymousClass4(MutableState<Boolean> mutableState) {
                                this.$showKey$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                                JevSettingsScreenKt.JevSettingsContent$lambda$28(mutableState, !JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1475262745, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                }
                                composer.startReplaceGroup(5004770);
                                final MutableState mutableState = this.$showKey$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final MutableState<Boolean> mutableState2 = this.$showKey$delegate;
                                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1081592790, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.3.4.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1081592790, i2, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                        }
                                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState2) ? R.string.hide : R.string.show, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 805306374, 510);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(boolean z, Function1 function1, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(it);
                            }
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(283203111, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:200)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.jev_endpoint, composer, 0);
                            String endpoint = this.$config.getEndpoint();
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                            final boolean z = this.$busy;
                            final Function1 function1 = this.$onConfig;
                            final DecisionConfig decisionConfig = this.$config;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(z, function1, decisionConfig, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU(strStringResource, endpoint, (Function1) objRememberedValue, DecisionConfig.GOOGLE_ENDPOINT, true, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-endpoint"), null, null, null, null, composer, 100887552, 0, 7872);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.jev_model, composer, 0);
                            String model = this.$config.getModel();
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged2 = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                            final boolean z2 = this.$busy;
                            final Function1 function2 = this.$onConfig;
                            final DecisionConfig decisionConfig2 = this.$config;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2(z2, function2, decisionConfig2, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU(strStringResource2, model, (Function1) objRememberedValue2, DecisionConfig.GOOGLE_MODEL, false, 0, false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-model"), null, null, null, null, composer, 100666368, 0, 7920);
                            String str = this.$apiKey;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged3 = composer.changed(this.$busy) | composer.changed(this.$onKey);
                            final boolean z3 = this.$busy;
                            final Function1 function3 = this.$onKey;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$5$lambda$4(z3, function3, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU("API Key", str, (Function1) objRememberedValue3, StringResources_androidKt.stringResource(R.string.model_key_hint, composer, 0), false, KeyboardType.INSTANCE.m6024getPasswordPjHm6EE(), !JevSettingsScreenKt.JevSettingsContent$lambda$27(this.$showKey$delegate), 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-key"), null, null, null, ComposableLambdaKt.rememberComposableLambda(1475262745, true, new AnonymousClass4(this.$showKey$delegate), composer, 54), composer, 100859910, 384, 3728);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer4, int i16) {
                        long warn;
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i16 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1321392669, i16, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous> (JevSettingsScreen.kt:180)");
                        }
                        final DecisionConfig decisionConfig = config;
                        final Function1<? super DecisionConfig, Unit> function1 = onConfig;
                        final boolean z110 = z;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1424998160, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.1

                            /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: JevSettingsScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class C02351 implements Function3<RowScope, Composer, Integer, Unit> {
                                final /* synthetic */ boolean $busy;
                                final /* synthetic */ DecisionConfig $config;
                                final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;

                                /* JADX WARN: Multi-variable type inference failed */
                                C02351(DecisionConfig decisionConfig, Function1<? super DecisionConfig, Unit> function1, boolean z) {
                                    this.$config = decisionConfig;
                                    this.$onConfig = function1;
                                    this.$busy = z;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, DecisionConfig decisionConfig, boolean z) {
                                    function1.invoke(DecisionConfig.copy$default(decisionConfig, z, null, null, null, 14, null));
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer, int i) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-164519215, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:182)");
                                    }
                                    boolean enabled = this.$config.getEnabled();
                                    composer.startReplaceGroup(-1633490746);
                                    boolean zChanged = composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                                    final Function1 function1 = this.$onConfig;
                                    final DecisionConfig decisionConfig = this.$config;
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return JevSettingsScreenKt.AnonymousClass1.C02341.C02351.invoke$lambda$1$lambda$0(function1, decisionConfig, ((Boolean) obj).booleanValue());
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    composer.endReplaceGroup();
                                    ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-enabled"), !this.$busy, composer, 384, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num2) {
                                invoke(columnScope, composer5, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer5, int i17) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i17 & 17) == 16 && composer5.getSkipping()) {
                                    composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1424998160, i17, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:181)");
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.jev_enabled, composer5, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-164519215, true, new C02351(decisionConfig, function1, z110), composer5, 54), composer5, 3078, 3072, 8180);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer4, 54), composer4, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_privacy, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-privacy"), 0L, composer4, 48, 4);
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.jev_provider, composer4, 0), null, composer4, 0, 2);
                        float f = 8;
                        FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-747129918, true, new AnonymousClass2(preset, z, onPreset), composer4, 54), composer4, 1573302, 56);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(283203111, true, new AnonymousClass3(config, z, onConfig, apiKey, onKey, mutableState2), composer4, 54), composer4, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(config.getProtocol() == DecisionProtocol.Google ? R.string.jev_google_endpoint_note : R.string.jev_endpoint_note, composer4, 0), null, 0L, composer4, 0, 6);
                        composer4.startReplaceGroup(-1451896010);
                        if (!z17) {
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(z18 ? R.string.jev_aiplatform_unsupported : R.string.jev_invalid, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-invalid"), MikaTheme.INSTANCE.getColors(composer4, 6).getWarn(), composer4, 48, 0);
                        }
                        composer4.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_apply_note, composer4, 0), null, 0L, composer4, 0, 6);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.save, composer4, 0), onSave, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-save"), null, null, z17 && !z, composer4, 384, 24);
                        float f2 = 10;
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.jev_test, composer4, 0), onTest, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-test"), ButtonKind.Secondary, null, z19 && !z, composer4, 3456, 16);
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_test_note, composer4, 0), null, 0L, composer4, 0, 6);
                        Integer num2 = num;
                        if (num2 != null) {
                            int iIntValue = num2.intValue();
                            String strStringResource = StringResources_androidKt.stringResource(iIntValue, composer4, 0);
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "jev-result");
                            if (iIntValue == R.string.jev_test_failed || iIntValue == R.string.jev_save_failed) {
                                composer4.startReplaceGroup(-1440607957);
                                warn = MikaTheme.INSTANCE.getColors(composer4, 6).getWarn();
                            } else {
                                composer4.startReplaceGroup(-1440607095);
                                warn = MikaTheme.INSTANCE.getColors(composer4, 6).getOk();
                            }
                            composer4.endReplaceGroup();
                            RowsKt.m9157FooterNoteFNF3uiM(strStringResource, modifierTestTag, warn, composer4, 48, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), composer3, ((i13 >> 6) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z11 = z9;
                z12 = zIsAiPlatformEndpoint;
                z13 = z5;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if ((i3 & 32) != 0) {
                        if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        i11 = i4 & (-458753);
                        z5 = z10;
                    } else {
                        z5 = z2;
                        i11 = i4;
                    }
                    if ((i3 & 64) != 0) {
                        z6 = false;
                        z7 = true;
                        if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        i12 = i11 & (-3670017);
                    } else {
                        z6 = false;
                        z7 = true;
                        z8 = z3;
                        i12 = i11;
                    }
                    if ((i3 & 128) != 0) {
                        z9 = z8;
                        i4 = i12 & (-29360129);
                        zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                    } else {
                        zIsAiPlatformEndpoint = z4;
                        z9 = z8;
                        i4 = i12;
                    }
                } else {
                    if ((i3 & 32) != 0) {
                        if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        i11 = i4 & (-458753);
                        z5 = z10;
                    } else {
                        z5 = z2;
                        i11 = i4;
                    }
                    if ((i3 & 64) != 0) {
                        z6 = false;
                        z7 = true;
                        if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        i12 = i11 & (-3670017);
                    } else {
                        z6 = false;
                        z7 = true;
                        z8 = z3;
                        i12 = i11;
                    }
                    if ((i3 & 128) != 0) {
                        z9 = z8;
                        i4 = i12 & (-29360129);
                        zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                    } else {
                        zIsAiPlatformEndpoint = z4;
                        z9 = z8;
                        i4 = i12;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    i13 = i10;
                    ComposerKt.traceEventStart(-1523596458, i4, i13, "com.wangzan101.mika.settings.ui.JevSettingsContent (JevSettingsScreen.kt:177)");
                } else {
                    i13 = i10;
                }
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(1849434622);
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z6), null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue);
                }
                final MutableState<Boolean> mutableState3 = (MutableState) objRememberedValue;
                composer2.endReplaceGroup();
                final boolean z110 = z5;
                final boolean z111 = zIsAiPlatformEndpoint;
                final boolean z112 = z9;
                composer3 = composer2;
                PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.jev_title, composer2, z6 ? 1 : 0), onBack, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), null, null, ComposableLambdaKt.rememberComposableLambda(1321392669, z7, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num2) {
                        invoke(columnScope, composer4, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: JevSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
                        final /* synthetic */ boolean $busy;
                        final /* synthetic */ Function1<JevPreset, Unit> $onPreset;
                        final /* synthetic */ JevPreset $preset;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(JevPreset jevPreset, boolean z, Function1<? super JevPreset, Unit> function1) {
                            this.$preset = jevPreset;
                            this.$busy = z;
                            this.$onPreset = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
                            invoke(flowRowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, Function1 function1, JevPreset jevPreset) {
                            if (!z) {
                                function1.invoke(jevPreset);
                            }
                            return Unit.INSTANCE;
                        }

                        public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
                            String strStringResource;
                            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-747129918, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:189)");
                            }
                            EnumEntries<JevPreset> entries = JevPreset.getEntries();
                            JevPreset jevPreset = this.$preset;
                            final boolean z = this.$busy;
                            final Function1 function1 = this.$onPreset;
                            Iterator<JevPreset> it = entries.iterator();
                            while (it.hasNext()) {
                                final JevPreset next = it.next();
                                composer.startReplaceGroup(-732310100);
                                if (next == JevPreset.Google) {
                                    strStringResource = "Google";
                                } else if (next == JevPreset.TypeSafe) {
                                    strStringResource = "TypeSafe";
                                } else if (next == JevPreset.OpenRouter) {
                                    strStringResource = ProviderStore.OPENROUTER_NAME;
                                } else {
                                    if (next != JevPreset.Custom) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    strStringResource = StringResources_androidKt.stringResource(R.string.preset_custom, composer, 0);
                                }
                                composer.endReplaceGroup();
                                boolean z2 = jevPreset == next;
                                composer.startReplaceGroup(-1746271574);
                                boolean zChanged = composer.changed(z) | composer.changed(function1) | composer.changed(next.ordinal());
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(z, function1, next);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.SelectChip(strStringResource, z2, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-preset-" + next.name()), false, false, composer, 0, 48);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3, reason: invalid class name */
                    /* JADX INFO: compiled from: JevSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ String $apiKey;
                        final /* synthetic */ boolean $busy;
                        final /* synthetic */ DecisionConfig $config;
                        final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;
                        final /* synthetic */ Function1<String, Unit> $onKey;
                        final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass3(DecisionConfig decisionConfig, boolean z, Function1<? super DecisionConfig, Unit> function1, String str, Function1<? super String, Unit> function2, MutableState<Boolean> mutableState) {
                            this.$config = decisionConfig;
                            this.$busy = z;
                            this.$onConfig = function1;
                            this.$apiKey = str;
                            this.$onKey = function2;
                            this.$showKey$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(DecisionConfig.copy$default(decisionConfig, false, it, null, null, 13, null));
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(DecisionConfig.copy$default(decisionConfig, false, null, it, null, 11, null));
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4, reason: invalid class name */
                        /* JADX INFO: compiled from: JevSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                            AnonymousClass4(MutableState<Boolean> mutableState) {
                                this.$showKey$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                                JevSettingsScreenKt.JevSettingsContent$lambda$28(mutableState, !JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1475262745, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                }
                                composer.startReplaceGroup(5004770);
                                final MutableState mutableState = this.$showKey$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final MutableState<Boolean> mutableState2 = this.$showKey$delegate;
                                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1081592790, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.3.4.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1081592790, i2, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                        }
                                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState2) ? R.string.hide : R.string.show, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 805306374, 510);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(boolean z, Function1 function1, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(it);
                            }
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(283203111, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:200)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.jev_endpoint, composer, 0);
                            String endpoint = this.$config.getEndpoint();
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                            final boolean z = this.$busy;
                            final Function1 function1 = this.$onConfig;
                            final DecisionConfig decisionConfig = this.$config;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(z, function1, decisionConfig, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU(strStringResource, endpoint, (Function1) objRememberedValue, DecisionConfig.GOOGLE_ENDPOINT, true, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-endpoint"), null, null, null, null, composer, 100887552, 0, 7872);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.jev_model, composer, 0);
                            String model = this.$config.getModel();
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged2 = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                            final boolean z2 = this.$busy;
                            final Function1 function2 = this.$onConfig;
                            final DecisionConfig decisionConfig2 = this.$config;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2(z2, function2, decisionConfig2, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU(strStringResource2, model, (Function1) objRememberedValue2, DecisionConfig.GOOGLE_MODEL, false, 0, false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-model"), null, null, null, null, composer, 100666368, 0, 7920);
                            String str = this.$apiKey;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged3 = composer.changed(this.$busy) | composer.changed(this.$onKey);
                            final boolean z3 = this.$busy;
                            final Function1 function3 = this.$onKey;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$5$lambda$4(z3, function3, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU("API Key", str, (Function1) objRememberedValue3, StringResources_androidKt.stringResource(R.string.model_key_hint, composer, 0), false, KeyboardType.INSTANCE.m6024getPasswordPjHm6EE(), !JevSettingsScreenKt.JevSettingsContent$lambda$27(this.$showKey$delegate), 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-key"), null, null, null, ComposableLambdaKt.rememberComposableLambda(1475262745, true, new AnonymousClass4(this.$showKey$delegate), composer, 54), composer, 100859910, 384, 3728);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer4, int i16) {
                        long warn;
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i16 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1321392669, i16, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous> (JevSettingsScreen.kt:180)");
                        }
                        final DecisionConfig decisionConfig = config;
                        final Function1<? super DecisionConfig, Unit> function1 = onConfig;
                        final boolean z113 = z;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1424998160, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.1

                            /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: JevSettingsScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class C02351 implements Function3<RowScope, Composer, Integer, Unit> {
                                final /* synthetic */ boolean $busy;
                                final /* synthetic */ DecisionConfig $config;
                                final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;

                                /* JADX WARN: Multi-variable type inference failed */
                                C02351(DecisionConfig decisionConfig, Function1<? super DecisionConfig, Unit> function1, boolean z) {
                                    this.$config = decisionConfig;
                                    this.$onConfig = function1;
                                    this.$busy = z;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, DecisionConfig decisionConfig, boolean z) {
                                    function1.invoke(DecisionConfig.copy$default(decisionConfig, z, null, null, null, 14, null));
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer, int i) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-164519215, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:182)");
                                    }
                                    boolean enabled = this.$config.getEnabled();
                                    composer.startReplaceGroup(-1633490746);
                                    boolean zChanged = composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                                    final Function1 function1 = this.$onConfig;
                                    final DecisionConfig decisionConfig = this.$config;
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return JevSettingsScreenKt.AnonymousClass1.C02341.C02351.invoke$lambda$1$lambda$0(function1, decisionConfig, ((Boolean) obj).booleanValue());
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    composer.endReplaceGroup();
                                    ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-enabled"), !this.$busy, composer, 384, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num2) {
                                invoke(columnScope, composer5, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer5, int i17) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i17 & 17) == 16 && composer5.getSkipping()) {
                                    composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1424998160, i17, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:181)");
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.jev_enabled, composer5, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-164519215, true, new C02351(decisionConfig, function1, z113), composer5, 54), composer5, 3078, 3072, 8180);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer4, 54), composer4, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_privacy, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-privacy"), 0L, composer4, 48, 4);
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.jev_provider, composer4, 0), null, composer4, 0, 2);
                        float f = 8;
                        FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-747129918, true, new AnonymousClass2(preset, z, onPreset), composer4, 54), composer4, 1573302, 56);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(283203111, true, new AnonymousClass3(config, z, onConfig, apiKey, onKey, mutableState3), composer4, 54), composer4, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(config.getProtocol() == DecisionProtocol.Google ? R.string.jev_google_endpoint_note : R.string.jev_endpoint_note, composer4, 0), null, 0L, composer4, 0, 6);
                        composer4.startReplaceGroup(-1451896010);
                        if (!z110) {
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(z111 ? R.string.jev_aiplatform_unsupported : R.string.jev_invalid, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-invalid"), MikaTheme.INSTANCE.getColors(composer4, 6).getWarn(), composer4, 48, 0);
                        }
                        composer4.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_apply_note, composer4, 0), null, 0L, composer4, 0, 6);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.save, composer4, 0), onSave, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-save"), null, null, z110 && !z, composer4, 384, 24);
                        float f2 = 10;
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.jev_test, composer4, 0), onTest, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-test"), ButtonKind.Secondary, null, z112 && !z, composer4, 3456, 16);
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_test_note, composer4, 0), null, 0L, composer4, 0, 6);
                        Integer num2 = num;
                        if (num2 != null) {
                            int iIntValue = num2.intValue();
                            String strStringResource = StringResources_androidKt.stringResource(iIntValue, composer4, 0);
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "jev-result");
                            if (iIntValue == R.string.jev_test_failed || iIntValue == R.string.jev_save_failed) {
                                composer4.startReplaceGroup(-1440607957);
                                warn = MikaTheme.INSTANCE.getColors(composer4, 6).getWarn();
                            } else {
                                composer4.startReplaceGroup(-1440607095);
                                warn = MikaTheme.INSTANCE.getColors(composer4, 6).getOk();
                            }
                            composer4.endReplaceGroup();
                            RowsKt.m9157FooterNoteFNF3uiM(strStringResource, modifierTestTag, warn, composer4, 48, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), composer3, ((i13 >> 6) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z11 = z9;
                z12 = zIsAiPlatformEndpoint;
                z13 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JevSettingsScreenKt.JevSettingsContent$lambda$29(config, apiKey, preset, z, num, z13, z11, z12, onConfig, onKey, onPreset, onSave, onTest, onBack, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        if ((i3 & 16) != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changed(num)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i4 |= i5;
            }
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32) == 0) {
                    i15 = 65536;
                } else {
                    i15 = 65536;
                }
                i4 |= i15;
            }
            if ((i & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i14 = 524288;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            if ((i & 12582912) != 0) {
                i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(z4)) ? 4194304 : 8388608;
            }
            if ((i3 & 256) != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(onConfig)) {
                    i6 = 67108864;
                } else {
                    i6 = 33554432;
                }
                i4 |= i6;
            }
            if ((i3 & 512) != 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(onKey)) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                i4 |= i7;
            }
            if ((i3 & 1024) != 0) {
                i8 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(onPreset)) {
                    i9 = 4;
                } else {
                    i9 = 2;
                }
                i8 = i9 | i2;
            } else {
                i8 = i2;
            }
            if ((i3 & 2048) != 0) {
                i8 |= 48;
            } else if ((i2 & 48) == 0) {
                i8 |= composerStartRestartGroup.changedInstance(onSave) ? 32 : 16;
            }
            if ((i3 & 4096) != 0) {
                i8 |= 384;
            } else if ((i2 & 384) == 0) {
                i8 |= composerStartRestartGroup.changedInstance(onTest) ? 256 : 128;
            }
            if ((i3 & 8192) != 0) {
                i8 |= 3072;
            } else if ((i2 & 3072) == 0) {
                i8 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
            }
            i10 = i8;
            if ((306783379 & i4) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if ((i3 & 32) != 0) {
                        if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        i11 = i4 & (-458753);
                        z5 = z10;
                    } else {
                        z5 = z2;
                        i11 = i4;
                    }
                    if ((i3 & 64) != 0) {
                        z6 = false;
                        z7 = true;
                        if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        i12 = i11 & (-3670017);
                    } else {
                        z6 = false;
                        z7 = true;
                        z8 = z3;
                        i12 = i11;
                    }
                    if ((i3 & 128) != 0) {
                        z9 = z8;
                        i4 = i12 & (-29360129);
                        zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                    } else {
                        zIsAiPlatformEndpoint = z4;
                        z9 = z8;
                        i4 = i12;
                    }
                } else {
                    if ((i3 & 32) != 0) {
                        if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        i11 = i4 & (-458753);
                        z5 = z10;
                    } else {
                        z5 = z2;
                        i11 = i4;
                    }
                    if ((i3 & 64) != 0) {
                        z6 = false;
                        z7 = true;
                        if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        i12 = i11 & (-3670017);
                    } else {
                        z6 = false;
                        z7 = true;
                        z8 = z3;
                        i12 = i11;
                    }
                    if ((i3 & 128) != 0) {
                        z9 = z8;
                        i4 = i12 & (-29360129);
                        zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                    } else {
                        zIsAiPlatformEndpoint = z4;
                        z9 = z8;
                        i4 = i12;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    i13 = i10;
                    ComposerKt.traceEventStart(-1523596458, i4, i13, "com.wangzan101.mika.settings.ui.JevSettingsContent (JevSettingsScreen.kt:177)");
                } else {
                    i13 = i10;
                }
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(1849434622);
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z6), null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue);
                }
                final MutableState<Boolean> mutableState4 = (MutableState) objRememberedValue;
                composer2.endReplaceGroup();
                final boolean z113 = z5;
                final boolean z114 = zIsAiPlatformEndpoint;
                final boolean z115 = z9;
                composer3 = composer2;
                PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.jev_title, composer2, z6 ? 1 : 0), onBack, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), null, null, ComposableLambdaKt.rememberComposableLambda(1321392669, z7, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num2) {
                        invoke(columnScope, composer4, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: JevSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
                        final /* synthetic */ boolean $busy;
                        final /* synthetic */ Function1<JevPreset, Unit> $onPreset;
                        final /* synthetic */ JevPreset $preset;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(JevPreset jevPreset, boolean z, Function1<? super JevPreset, Unit> function1) {
                            this.$preset = jevPreset;
                            this.$busy = z;
                            this.$onPreset = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
                            invoke(flowRowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, Function1 function1, JevPreset jevPreset) {
                            if (!z) {
                                function1.invoke(jevPreset);
                            }
                            return Unit.INSTANCE;
                        }

                        public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
                            String strStringResource;
                            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-747129918, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:189)");
                            }
                            EnumEntries<JevPreset> entries = JevPreset.getEntries();
                            JevPreset jevPreset = this.$preset;
                            final boolean z = this.$busy;
                            final Function1 function1 = this.$onPreset;
                            Iterator<JevPreset> it = entries.iterator();
                            while (it.hasNext()) {
                                final JevPreset next = it.next();
                                composer.startReplaceGroup(-732310100);
                                if (next == JevPreset.Google) {
                                    strStringResource = "Google";
                                } else if (next == JevPreset.TypeSafe) {
                                    strStringResource = "TypeSafe";
                                } else if (next == JevPreset.OpenRouter) {
                                    strStringResource = ProviderStore.OPENROUTER_NAME;
                                } else {
                                    if (next != JevPreset.Custom) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    strStringResource = StringResources_androidKt.stringResource(R.string.preset_custom, composer, 0);
                                }
                                composer.endReplaceGroup();
                                boolean z2 = jevPreset == next;
                                composer.startReplaceGroup(-1746271574);
                                boolean zChanged = composer.changed(z) | composer.changed(function1) | composer.changed(next.ordinal());
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(z, function1, next);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.SelectChip(strStringResource, z2, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-preset-" + next.name()), false, false, composer, 0, 48);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3, reason: invalid class name */
                    /* JADX INFO: compiled from: JevSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ String $apiKey;
                        final /* synthetic */ boolean $busy;
                        final /* synthetic */ DecisionConfig $config;
                        final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;
                        final /* synthetic */ Function1<String, Unit> $onKey;
                        final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass3(DecisionConfig decisionConfig, boolean z, Function1<? super DecisionConfig, Unit> function1, String str, Function1<? super String, Unit> function2, MutableState<Boolean> mutableState) {
                            this.$config = decisionConfig;
                            this.$busy = z;
                            this.$onConfig = function1;
                            this.$apiKey = str;
                            this.$onKey = function2;
                            this.$showKey$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(DecisionConfig.copy$default(decisionConfig, false, it, null, null, 13, null));
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(DecisionConfig.copy$default(decisionConfig, false, null, it, null, 11, null));
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4, reason: invalid class name */
                        /* JADX INFO: compiled from: JevSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                            AnonymousClass4(MutableState<Boolean> mutableState) {
                                this.$showKey$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                                JevSettingsScreenKt.JevSettingsContent$lambda$28(mutableState, !JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1475262745, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                }
                                composer.startReplaceGroup(5004770);
                                final MutableState mutableState = this.$showKey$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final MutableState<Boolean> mutableState2 = this.$showKey$delegate;
                                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1081592790, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.3.4.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1081592790, i2, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                        }
                                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState2) ? R.string.hide : R.string.show, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 805306374, 510);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(boolean z, Function1 function1, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(it);
                            }
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(283203111, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:200)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.jev_endpoint, composer, 0);
                            String endpoint = this.$config.getEndpoint();
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                            final boolean z = this.$busy;
                            final Function1 function1 = this.$onConfig;
                            final DecisionConfig decisionConfig = this.$config;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(z, function1, decisionConfig, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU(strStringResource, endpoint, (Function1) objRememberedValue, DecisionConfig.GOOGLE_ENDPOINT, true, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-endpoint"), null, null, null, null, composer, 100887552, 0, 7872);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.jev_model, composer, 0);
                            String model = this.$config.getModel();
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged2 = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                            final boolean z2 = this.$busy;
                            final Function1 function2 = this.$onConfig;
                            final DecisionConfig decisionConfig2 = this.$config;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2(z2, function2, decisionConfig2, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU(strStringResource2, model, (Function1) objRememberedValue2, DecisionConfig.GOOGLE_MODEL, false, 0, false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-model"), null, null, null, null, composer, 100666368, 0, 7920);
                            String str = this.$apiKey;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged3 = composer.changed(this.$busy) | composer.changed(this.$onKey);
                            final boolean z3 = this.$busy;
                            final Function1 function3 = this.$onKey;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$5$lambda$4(z3, function3, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU("API Key", str, (Function1) objRememberedValue3, StringResources_androidKt.stringResource(R.string.model_key_hint, composer, 0), false, KeyboardType.INSTANCE.m6024getPasswordPjHm6EE(), !JevSettingsScreenKt.JevSettingsContent$lambda$27(this.$showKey$delegate), 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-key"), null, null, null, ComposableLambdaKt.rememberComposableLambda(1475262745, true, new AnonymousClass4(this.$showKey$delegate), composer, 54), composer, 100859910, 384, 3728);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer4, int i16) {
                        long warn;
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i16 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1321392669, i16, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous> (JevSettingsScreen.kt:180)");
                        }
                        final DecisionConfig decisionConfig = config;
                        final Function1<? super DecisionConfig, Unit> function1 = onConfig;
                        final boolean z116 = z;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1424998160, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.1

                            /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: JevSettingsScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class C02351 implements Function3<RowScope, Composer, Integer, Unit> {
                                final /* synthetic */ boolean $busy;
                                final /* synthetic */ DecisionConfig $config;
                                final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;

                                /* JADX WARN: Multi-variable type inference failed */
                                C02351(DecisionConfig decisionConfig, Function1<? super DecisionConfig, Unit> function1, boolean z) {
                                    this.$config = decisionConfig;
                                    this.$onConfig = function1;
                                    this.$busy = z;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, DecisionConfig decisionConfig, boolean z) {
                                    function1.invoke(DecisionConfig.copy$default(decisionConfig, z, null, null, null, 14, null));
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer, int i) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-164519215, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:182)");
                                    }
                                    boolean enabled = this.$config.getEnabled();
                                    composer.startReplaceGroup(-1633490746);
                                    boolean zChanged = composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                                    final Function1 function1 = this.$onConfig;
                                    final DecisionConfig decisionConfig = this.$config;
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return JevSettingsScreenKt.AnonymousClass1.C02341.C02351.invoke$lambda$1$lambda$0(function1, decisionConfig, ((Boolean) obj).booleanValue());
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    composer.endReplaceGroup();
                                    ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-enabled"), !this.$busy, composer, 384, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num2) {
                                invoke(columnScope, composer5, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer5, int i17) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i17 & 17) == 16 && composer5.getSkipping()) {
                                    composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1424998160, i17, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:181)");
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.jev_enabled, composer5, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-164519215, true, new C02351(decisionConfig, function1, z116), composer5, 54), composer5, 3078, 3072, 8180);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer4, 54), composer4, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_privacy, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-privacy"), 0L, composer4, 48, 4);
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.jev_provider, composer4, 0), null, composer4, 0, 2);
                        float f = 8;
                        FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-747129918, true, new AnonymousClass2(preset, z, onPreset), composer4, 54), composer4, 1573302, 56);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(283203111, true, new AnonymousClass3(config, z, onConfig, apiKey, onKey, mutableState4), composer4, 54), composer4, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(config.getProtocol() == DecisionProtocol.Google ? R.string.jev_google_endpoint_note : R.string.jev_endpoint_note, composer4, 0), null, 0L, composer4, 0, 6);
                        composer4.startReplaceGroup(-1451896010);
                        if (!z113) {
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(z114 ? R.string.jev_aiplatform_unsupported : R.string.jev_invalid, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-invalid"), MikaTheme.INSTANCE.getColors(composer4, 6).getWarn(), composer4, 48, 0);
                        }
                        composer4.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_apply_note, composer4, 0), null, 0L, composer4, 0, 6);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.save, composer4, 0), onSave, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-save"), null, null, z113 && !z, composer4, 384, 24);
                        float f2 = 10;
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.jev_test, composer4, 0), onTest, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-test"), ButtonKind.Secondary, null, z115 && !z, composer4, 3456, 16);
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_test_note, composer4, 0), null, 0L, composer4, 0, 6);
                        Integer num2 = num;
                        if (num2 != null) {
                            int iIntValue = num2.intValue();
                            String strStringResource = StringResources_androidKt.stringResource(iIntValue, composer4, 0);
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "jev-result");
                            if (iIntValue == R.string.jev_test_failed || iIntValue == R.string.jev_save_failed) {
                                composer4.startReplaceGroup(-1440607957);
                                warn = MikaTheme.INSTANCE.getColors(composer4, 6).getWarn();
                            } else {
                                composer4.startReplaceGroup(-1440607095);
                                warn = MikaTheme.INSTANCE.getColors(composer4, 6).getOk();
                            }
                            composer4.endReplaceGroup();
                            RowsKt.m9157FooterNoteFNF3uiM(strStringResource, modifierTestTag, warn, composer4, 48, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), composer3, ((i13 >> 6) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z11 = z9;
                z12 = zIsAiPlatformEndpoint;
                z13 = z5;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if ((i3 & 32) != 0) {
                        if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        i11 = i4 & (-458753);
                        z5 = z10;
                    } else {
                        z5 = z2;
                        i11 = i4;
                    }
                    if ((i3 & 64) != 0) {
                        z6 = false;
                        z7 = true;
                        if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        i12 = i11 & (-3670017);
                    } else {
                        z6 = false;
                        z7 = true;
                        z8 = z3;
                        i12 = i11;
                    }
                    if ((i3 & 128) != 0) {
                        z9 = z8;
                        i4 = i12 & (-29360129);
                        zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                    } else {
                        zIsAiPlatformEndpoint = z4;
                        z9 = z8;
                        i4 = i12;
                    }
                } else {
                    if ((i3 & 32) != 0) {
                        if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        i11 = i4 & (-458753);
                        z5 = z10;
                    } else {
                        z5 = z2;
                        i11 = i4;
                    }
                    if ((i3 & 64) != 0) {
                        z6 = false;
                        z7 = true;
                        if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        i12 = i11 & (-3670017);
                    } else {
                        z6 = false;
                        z7 = true;
                        z8 = z3;
                        i12 = i11;
                    }
                    if ((i3 & 128) != 0) {
                        z9 = z8;
                        i4 = i12 & (-29360129);
                        zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                    } else {
                        zIsAiPlatformEndpoint = z4;
                        z9 = z8;
                        i4 = i12;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    i13 = i10;
                    ComposerKt.traceEventStart(-1523596458, i4, i13, "com.wangzan101.mika.settings.ui.JevSettingsContent (JevSettingsScreen.kt:177)");
                } else {
                    i13 = i10;
                }
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(1849434622);
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z6), null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue);
                }
                final MutableState<Boolean> mutableState5 = (MutableState) objRememberedValue;
                composer2.endReplaceGroup();
                final boolean z116 = z5;
                final boolean z117 = zIsAiPlatformEndpoint;
                final boolean z118 = z9;
                composer3 = composer2;
                PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.jev_title, composer2, z6 ? 1 : 0), onBack, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), null, null, ComposableLambdaKt.rememberComposableLambda(1321392669, z7, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num2) {
                        invoke(columnScope, composer4, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: JevSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
                        final /* synthetic */ boolean $busy;
                        final /* synthetic */ Function1<JevPreset, Unit> $onPreset;
                        final /* synthetic */ JevPreset $preset;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(JevPreset jevPreset, boolean z, Function1<? super JevPreset, Unit> function1) {
                            this.$preset = jevPreset;
                            this.$busy = z;
                            this.$onPreset = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
                            invoke(flowRowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, Function1 function1, JevPreset jevPreset) {
                            if (!z) {
                                function1.invoke(jevPreset);
                            }
                            return Unit.INSTANCE;
                        }

                        public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
                            String strStringResource;
                            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-747129918, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:189)");
                            }
                            EnumEntries<JevPreset> entries = JevPreset.getEntries();
                            JevPreset jevPreset = this.$preset;
                            final boolean z = this.$busy;
                            final Function1 function1 = this.$onPreset;
                            Iterator<JevPreset> it = entries.iterator();
                            while (it.hasNext()) {
                                final JevPreset next = it.next();
                                composer.startReplaceGroup(-732310100);
                                if (next == JevPreset.Google) {
                                    strStringResource = "Google";
                                } else if (next == JevPreset.TypeSafe) {
                                    strStringResource = "TypeSafe";
                                } else if (next == JevPreset.OpenRouter) {
                                    strStringResource = ProviderStore.OPENROUTER_NAME;
                                } else {
                                    if (next != JevPreset.Custom) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    strStringResource = StringResources_androidKt.stringResource(R.string.preset_custom, composer, 0);
                                }
                                composer.endReplaceGroup();
                                boolean z2 = jevPreset == next;
                                composer.startReplaceGroup(-1746271574);
                                boolean zChanged = composer.changed(z) | composer.changed(function1) | composer.changed(next.ordinal());
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(z, function1, next);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.SelectChip(strStringResource, z2, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-preset-" + next.name()), false, false, composer, 0, 48);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3, reason: invalid class name */
                    /* JADX INFO: compiled from: JevSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ String $apiKey;
                        final /* synthetic */ boolean $busy;
                        final /* synthetic */ DecisionConfig $config;
                        final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;
                        final /* synthetic */ Function1<String, Unit> $onKey;
                        final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass3(DecisionConfig decisionConfig, boolean z, Function1<? super DecisionConfig, Unit> function1, String str, Function1<? super String, Unit> function2, MutableState<Boolean> mutableState) {
                            this.$config = decisionConfig;
                            this.$busy = z;
                            this.$onConfig = function1;
                            this.$apiKey = str;
                            this.$onKey = function2;
                            this.$showKey$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(DecisionConfig.copy$default(decisionConfig, false, it, null, null, 13, null));
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(DecisionConfig.copy$default(decisionConfig, false, null, it, null, 11, null));
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4, reason: invalid class name */
                        /* JADX INFO: compiled from: JevSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                            AnonymousClass4(MutableState<Boolean> mutableState) {
                                this.$showKey$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                                JevSettingsScreenKt.JevSettingsContent$lambda$28(mutableState, !JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1475262745, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                }
                                composer.startReplaceGroup(5004770);
                                final MutableState mutableState = this.$showKey$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final MutableState<Boolean> mutableState2 = this.$showKey$delegate;
                                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1081592790, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.3.4.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1081592790, i2, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                        }
                                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState2) ? R.string.hide : R.string.show, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 805306374, 510);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(boolean z, Function1 function1, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (!z) {
                                function1.invoke(it);
                            }
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(283203111, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:200)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.jev_endpoint, composer, 0);
                            String endpoint = this.$config.getEndpoint();
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                            final boolean z = this.$busy;
                            final Function1 function1 = this.$onConfig;
                            final DecisionConfig decisionConfig = this.$config;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(z, function1, decisionConfig, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU(strStringResource, endpoint, (Function1) objRememberedValue, DecisionConfig.GOOGLE_ENDPOINT, true, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-endpoint"), null, null, null, null, composer, 100887552, 0, 7872);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.jev_model, composer, 0);
                            String model = this.$config.getModel();
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged2 = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                            final boolean z2 = this.$busy;
                            final Function1 function2 = this.$onConfig;
                            final DecisionConfig decisionConfig2 = this.$config;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2(z2, function2, decisionConfig2, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU(strStringResource2, model, (Function1) objRememberedValue2, DecisionConfig.GOOGLE_MODEL, false, 0, false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-model"), null, null, null, null, composer, 100666368, 0, 7920);
                            String str = this.$apiKey;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged3 = composer.changed(this.$busy) | composer.changed(this.$onKey);
                            final boolean z3 = this.$busy;
                            final Function1 function3 = this.$onKey;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$5$lambda$4(z3, function3, (String) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9160InputRowzpcZPOU("API Key", str, (Function1) objRememberedValue3, StringResources_androidKt.stringResource(R.string.model_key_hint, composer, 0), false, KeyboardType.INSTANCE.m6024getPasswordPjHm6EE(), !JevSettingsScreenKt.JevSettingsContent$lambda$27(this.$showKey$delegate), 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-key"), null, null, null, ComposableLambdaKt.rememberComposableLambda(1475262745, true, new AnonymousClass4(this.$showKey$delegate), composer, 54), composer, 100859910, 384, 3728);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer4, int i16) {
                        long warn;
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i16 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1321392669, i16, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous> (JevSettingsScreen.kt:180)");
                        }
                        final DecisionConfig decisionConfig = config;
                        final Function1<? super DecisionConfig, Unit> function1 = onConfig;
                        final boolean z119 = z;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1424998160, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.1

                            /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: JevSettingsScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class C02351 implements Function3<RowScope, Composer, Integer, Unit> {
                                final /* synthetic */ boolean $busy;
                                final /* synthetic */ DecisionConfig $config;
                                final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;

                                /* JADX WARN: Multi-variable type inference failed */
                                C02351(DecisionConfig decisionConfig, Function1<? super DecisionConfig, Unit> function1, boolean z) {
                                    this.$config = decisionConfig;
                                    this.$onConfig = function1;
                                    this.$busy = z;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, DecisionConfig decisionConfig, boolean z) {
                                    function1.invoke(DecisionConfig.copy$default(decisionConfig, z, null, null, null, 14, null));
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer, int i) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-164519215, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:182)");
                                    }
                                    boolean enabled = this.$config.getEnabled();
                                    composer.startReplaceGroup(-1633490746);
                                    boolean zChanged = composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                                    final Function1 function1 = this.$onConfig;
                                    final DecisionConfig decisionConfig = this.$config;
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return JevSettingsScreenKt.AnonymousClass1.C02341.C02351.invoke$lambda$1$lambda$0(function1, decisionConfig, ((Boolean) obj).booleanValue());
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    composer.endReplaceGroup();
                                    ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-enabled"), !this.$busy, composer, 384, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num2) {
                                invoke(columnScope, composer5, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer5, int i17) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i17 & 17) == 16 && composer5.getSkipping()) {
                                    composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1424998160, i17, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:181)");
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.jev_enabled, composer5, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-164519215, true, new C02351(decisionConfig, function1, z119), composer5, 54), composer5, 3078, 3072, 8180);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer4, 54), composer4, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_privacy, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-privacy"), 0L, composer4, 48, 4);
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.jev_provider, composer4, 0), null, composer4, 0, 2);
                        float f = 8;
                        FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-747129918, true, new AnonymousClass2(preset, z, onPreset), composer4, 54), composer4, 1573302, 56);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(283203111, true, new AnonymousClass3(config, z, onConfig, apiKey, onKey, mutableState5), composer4, 54), composer4, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(config.getProtocol() == DecisionProtocol.Google ? R.string.jev_google_endpoint_note : R.string.jev_endpoint_note, composer4, 0), null, 0L, composer4, 0, 6);
                        composer4.startReplaceGroup(-1451896010);
                        if (!z116) {
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(z117 ? R.string.jev_aiplatform_unsupported : R.string.jev_invalid, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-invalid"), MikaTheme.INSTANCE.getColors(composer4, 6).getWarn(), composer4, 48, 0);
                        }
                        composer4.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_apply_note, composer4, 0), null, 0L, composer4, 0, 6);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.save, composer4, 0), onSave, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-save"), null, null, z116 && !z, composer4, 384, 24);
                        float f2 = 10;
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.jev_test, composer4, 0), onTest, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-test"), ButtonKind.Secondary, null, z118 && !z, composer4, 3456, 16);
                        SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_test_note, composer4, 0), null, 0L, composer4, 0, 6);
                        Integer num2 = num;
                        if (num2 != null) {
                            int iIntValue = num2.intValue();
                            String strStringResource = StringResources_androidKt.stringResource(iIntValue, composer4, 0);
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "jev-result");
                            if (iIntValue == R.string.jev_test_failed || iIntValue == R.string.jev_save_failed) {
                                composer4.startReplaceGroup(-1440607957);
                                warn = MikaTheme.INSTANCE.getColors(composer4, 6).getWarn();
                            } else {
                                composer4.startReplaceGroup(-1440607095);
                                warn = MikaTheme.INSTANCE.getColors(composer4, 6).getOk();
                            }
                            composer4.endReplaceGroup();
                            RowsKt.m9157FooterNoteFNF3uiM(strStringResource, modifierTestTag, warn, composer4, 48, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), composer3, ((i13 >> 6) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z11 = z9;
                z12 = zIsAiPlatformEndpoint;
                z13 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JevSettingsScreenKt.JevSettingsContent$lambda$29(config, apiKey, preset, z, num, z13, z11, z12, onConfig, onKey, onPreset, onSave, onTest, onBack, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
            if ((i3 & 32) == 0) {
                i15 = 65536;
            } else {
                i15 = 65536;
            }
            i4 |= i15;
        }
        if ((i & 1572864) != 0) {
            if ((i3 & 64) == 0) {
                i14 = 524288;
            } else {
                i14 = 524288;
            }
            i4 |= i14;
        }
        if ((i & 12582912) != 0) {
            i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(z4)) ? 4194304 : 8388608;
        }
        if ((i3 & 256) != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(onConfig)) {
                i6 = 67108864;
            } else {
                i6 = 33554432;
            }
            i4 |= i6;
        }
        if ((i3 & 512) != 0) {
            i4 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changedInstance(onKey)) {
                i7 = 536870912;
            } else {
                i7 = 268435456;
            }
            i4 |= i7;
        }
        if ((i3 & 1024) != 0) {
            i8 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(onPreset)) {
                i9 = 4;
            } else {
                i9 = 2;
            }
            i8 = i9 | i2;
        } else {
            i8 = i2;
        }
        if ((i3 & 2048) != 0) {
            i8 |= 48;
        } else if ((i2 & 48) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(onSave) ? 32 : 16;
        }
        if ((i3 & 4096) != 0) {
            i8 |= 384;
        } else if ((i2 & 384) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(onTest) ? 256 : 128;
        }
        if ((i3 & 8192) != 0) {
            i8 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i8 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        i10 = i8;
        if ((306783379 & i4) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if ((i3 & 32) != 0) {
                    if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    i11 = i4 & (-458753);
                    z5 = z10;
                } else {
                    z5 = z2;
                    i11 = i4;
                }
                if ((i3 & 64) != 0) {
                    z6 = false;
                    z7 = true;
                    if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    i12 = i11 & (-3670017);
                } else {
                    z6 = false;
                    z7 = true;
                    z8 = z3;
                    i12 = i11;
                }
                if ((i3 & 128) != 0) {
                    z9 = z8;
                    i4 = i12 & (-29360129);
                    zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                } else {
                    zIsAiPlatformEndpoint = z4;
                    z9 = z8;
                    i4 = i12;
                }
            } else {
                if ((i3 & 32) != 0) {
                    if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    i11 = i4 & (-458753);
                    z5 = z10;
                } else {
                    z5 = z2;
                    i11 = i4;
                }
                if ((i3 & 64) != 0) {
                    z6 = false;
                    z7 = true;
                    if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    i12 = i11 & (-3670017);
                } else {
                    z6 = false;
                    z7 = true;
                    z8 = z3;
                    i12 = i11;
                }
                if ((i3 & 128) != 0) {
                    z9 = z8;
                    i4 = i12 & (-29360129);
                    zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                } else {
                    zIsAiPlatformEndpoint = z4;
                    z9 = z8;
                    i4 = i12;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                i13 = i10;
                ComposerKt.traceEventStart(-1523596458, i4, i13, "com.wangzan101.mika.settings.ui.JevSettingsContent (JevSettingsScreen.kt:177)");
            } else {
                i13 = i10;
            }
            composer2 = composerStartRestartGroup;
            composer2.startReplaceGroup(1849434622);
            objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z6), null, 2, null);
                composer2.updateRememberedValue(objRememberedValue);
            }
            final MutableState<Boolean> mutableState6 = (MutableState) objRememberedValue;
            composer2.endReplaceGroup();
            final boolean z119 = z5;
            final boolean z1110 = zIsAiPlatformEndpoint;
            final boolean z1111 = z9;
            composer3 = composer2;
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.jev_title, composer2, z6 ? 1 : 0), onBack, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), null, null, ComposableLambdaKt.rememberComposableLambda(1321392669, z7, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num2) {
                    invoke(columnScope, composer4, num2.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: JevSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
                    final /* synthetic */ boolean $busy;
                    final /* synthetic */ Function1<JevPreset, Unit> $onPreset;
                    final /* synthetic */ JevPreset $preset;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(JevPreset jevPreset, boolean z, Function1<? super JevPreset, Unit> function1) {
                        this.$preset = jevPreset;
                        this.$busy = z;
                        this.$onPreset = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
                        invoke(flowRowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, Function1 function1, JevPreset jevPreset) {
                        if (!z) {
                            function1.invoke(jevPreset);
                        }
                        return Unit.INSTANCE;
                    }

                    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
                        String strStringResource;
                        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-747129918, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:189)");
                        }
                        EnumEntries<JevPreset> entries = JevPreset.getEntries();
                        JevPreset jevPreset = this.$preset;
                        final boolean z = this.$busy;
                        final Function1 function1 = this.$onPreset;
                        Iterator<JevPreset> it = entries.iterator();
                        while (it.hasNext()) {
                            final JevPreset next = it.next();
                            composer.startReplaceGroup(-732310100);
                            if (next == JevPreset.Google) {
                                strStringResource = "Google";
                            } else if (next == JevPreset.TypeSafe) {
                                strStringResource = "TypeSafe";
                            } else if (next == JevPreset.OpenRouter) {
                                strStringResource = ProviderStore.OPENROUTER_NAME;
                            } else {
                                if (next != JevPreset.Custom) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                strStringResource = StringResources_androidKt.stringResource(R.string.preset_custom, composer, 0);
                            }
                            composer.endReplaceGroup();
                            boolean z2 = jevPreset == next;
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged = composer.changed(z) | composer.changed(function1) | composer.changed(next.ordinal());
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(z, function1, next);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            ControlsKt.SelectChip(strStringResource, z2, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-preset-" + next.name()), false, false, composer, 0, 48);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: JevSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ String $apiKey;
                    final /* synthetic */ boolean $busy;
                    final /* synthetic */ DecisionConfig $config;
                    final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;
                    final /* synthetic */ Function1<String, Unit> $onKey;
                    final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass3(DecisionConfig decisionConfig, boolean z, Function1<? super DecisionConfig, Unit> function1, String str, Function1<? super String, Unit> function2, MutableState<Boolean> mutableState) {
                        this.$config = decisionConfig;
                        this.$busy = z;
                        this.$onConfig = function1;
                        this.$apiKey = str;
                        this.$onKey = function2;
                        this.$showKey$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (!z) {
                            function1.invoke(DecisionConfig.copy$default(decisionConfig, false, it, null, null, 13, null));
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (!z) {
                            function1.invoke(DecisionConfig.copy$default(decisionConfig, false, null, it, null, 11, null));
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4, reason: invalid class name */
                    /* JADX INFO: compiled from: JevSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                        AnonymousClass4(MutableState<Boolean> mutableState) {
                            this.$showKey$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                            JevSettingsScreenKt.JevSettingsContent$lambda$28(mutableState, !JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1475262745, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                            }
                            composer.startReplaceGroup(5004770);
                            final MutableState mutableState = this.$showKey$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final MutableState<Boolean> mutableState2 = this.$showKey$delegate;
                            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1081592790, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.3.4.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1081592790, i2, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                    }
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState2) ? R.string.hide : R.string.show, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 805306374, 510);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(boolean z, Function1 function1, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (!z) {
                            function1.invoke(it);
                        }
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(283203111, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:200)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.jev_endpoint, composer, 0);
                        String endpoint = this.$config.getEndpoint();
                        composer.startReplaceGroup(-1746271574);
                        boolean zChanged = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                        final boolean z = this.$busy;
                        final Function1 function1 = this.$onConfig;
                        final DecisionConfig decisionConfig = this.$config;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(z, function1, decisionConfig, (String) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9160InputRowzpcZPOU(strStringResource, endpoint, (Function1) objRememberedValue, DecisionConfig.GOOGLE_ENDPOINT, true, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-endpoint"), null, null, null, null, composer, 100887552, 0, 7872);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.jev_model, composer, 0);
                        String model = this.$config.getModel();
                        composer.startReplaceGroup(-1746271574);
                        boolean zChanged2 = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                        final boolean z2 = this.$busy;
                        final Function1 function2 = this.$onConfig;
                        final DecisionConfig decisionConfig2 = this.$config;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2(z2, function2, decisionConfig2, (String) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9160InputRowzpcZPOU(strStringResource2, model, (Function1) objRememberedValue2, DecisionConfig.GOOGLE_MODEL, false, 0, false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-model"), null, null, null, null, composer, 100666368, 0, 7920);
                        String str = this.$apiKey;
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged3 = composer.changed(this.$busy) | composer.changed(this.$onKey);
                        final boolean z3 = this.$busy;
                        final Function1 function3 = this.$onKey;
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$5$lambda$4(z3, function3, (String) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9160InputRowzpcZPOU("API Key", str, (Function1) objRememberedValue3, StringResources_androidKt.stringResource(R.string.model_key_hint, composer, 0), false, KeyboardType.INSTANCE.m6024getPasswordPjHm6EE(), !JevSettingsScreenKt.JevSettingsContent$lambda$27(this.$showKey$delegate), 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-key"), null, null, null, ComposableLambdaKt.rememberComposableLambda(1475262745, true, new AnonymousClass4(this.$showKey$delegate), composer, 54), composer, 100859910, 384, 3728);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer4, int i16) {
                    long warn;
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i16 & 17) == 16 && composer4.getSkipping()) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1321392669, i16, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous> (JevSettingsScreen.kt:180)");
                    }
                    final DecisionConfig decisionConfig = config;
                    final Function1<? super DecisionConfig, Unit> function1 = onConfig;
                    final boolean z1112 = z;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1424998160, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.1

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: JevSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class C02351 implements Function3<RowScope, Composer, Integer, Unit> {
                            final /* synthetic */ boolean $busy;
                            final /* synthetic */ DecisionConfig $config;
                            final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;

                            /* JADX WARN: Multi-variable type inference failed */
                            C02351(DecisionConfig decisionConfig, Function1<? super DecisionConfig, Unit> function1, boolean z) {
                                this.$config = decisionConfig;
                                this.$onConfig = function1;
                                this.$busy = z;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, DecisionConfig decisionConfig, boolean z) {
                                function1.invoke(DecisionConfig.copy$default(decisionConfig, z, null, null, null, 14, null));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-164519215, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:182)");
                                }
                                boolean enabled = this.$config.getEnabled();
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                                final Function1 function1 = this.$onConfig;
                                final DecisionConfig decisionConfig = this.$config;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return JevSettingsScreenKt.AnonymousClass1.C02341.C02351.invoke$lambda$1$lambda$0(function1, decisionConfig, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-enabled"), !this.$busy, composer, 384, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num2) {
                            invoke(columnScope, composer5, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer5, int i17) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i17 & 17) == 16 && composer5.getSkipping()) {
                                composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1424998160, i17, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:181)");
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.jev_enabled, composer5, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-164519215, true, new C02351(decisionConfig, function1, z1112), composer5, 54), composer5, 3078, 3072, 8180);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer4, 54), composer4, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_privacy, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-privacy"), 0L, composer4, 48, 4);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.jev_provider, composer4, 0), null, composer4, 0, 2);
                    float f = 8;
                    FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-747129918, true, new AnonymousClass2(preset, z, onPreset), composer4, 54), composer4, 1573302, 56);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(283203111, true, new AnonymousClass3(config, z, onConfig, apiKey, onKey, mutableState6), composer4, 54), composer4, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(config.getProtocol() == DecisionProtocol.Google ? R.string.jev_google_endpoint_note : R.string.jev_endpoint_note, composer4, 0), null, 0L, composer4, 0, 6);
                    composer4.startReplaceGroup(-1451896010);
                    if (!z119) {
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(z1110 ? R.string.jev_aiplatform_unsupported : R.string.jev_invalid, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-invalid"), MikaTheme.INSTANCE.getColors(composer4, 6).getWarn(), composer4, 48, 0);
                    }
                    composer4.endReplaceGroup();
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_apply_note, composer4, 0), null, 0L, composer4, 0, 6);
                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.save, composer4, 0), onSave, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-save"), null, null, z119 && !z, composer4, 384, 24);
                    float f2 = 10;
                    SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.jev_test, composer4, 0), onTest, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-test"), ButtonKind.Secondary, null, z1111 && !z, composer4, 3456, 16);
                    SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_test_note, composer4, 0), null, 0L, composer4, 0, 6);
                    Integer num2 = num;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        String strStringResource = StringResources_androidKt.stringResource(iIntValue, composer4, 0);
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "jev-result");
                        if (iIntValue == R.string.jev_test_failed || iIntValue == R.string.jev_save_failed) {
                            composer4.startReplaceGroup(-1440607957);
                            warn = MikaTheme.INSTANCE.getColors(composer4, 6).getWarn();
                        } else {
                            composer4.startReplaceGroup(-1440607095);
                            warn = MikaTheme.INSTANCE.getColors(composer4, 6).getOk();
                        }
                        composer4.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(strStringResource, modifierTestTag, warn, composer4, 48, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer3, 54), composer3, ((i13 >> 6) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z11 = z9;
            z12 = zIsAiPlatformEndpoint;
            z13 = z5;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if ((i3 & 32) != 0) {
                    if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    i11 = i4 & (-458753);
                    z5 = z10;
                } else {
                    z5 = z2;
                    i11 = i4;
                }
                if ((i3 & 64) != 0) {
                    z6 = false;
                    z7 = true;
                    if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    i12 = i11 & (-3670017);
                } else {
                    z6 = false;
                    z7 = true;
                    z8 = z3;
                    i12 = i11;
                }
                if ((i3 & 128) != 0) {
                    z9 = z8;
                    i4 = i12 & (-29360129);
                    zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                } else {
                    zIsAiPlatformEndpoint = z4;
                    z9 = z8;
                    i4 = i12;
                }
            } else {
                if ((i3 & 32) != 0) {
                    if (DecisionSettings.INSTANCE.valid(config, apiKey)) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    i11 = i4 & (-458753);
                    z5 = z10;
                } else {
                    z5 = z2;
                    i11 = i4;
                }
                if ((i3 & 64) != 0) {
                    z6 = false;
                    z7 = true;
                    if (DecisionSettings.INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), apiKey)) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    i12 = i11 & (-3670017);
                } else {
                    z6 = false;
                    z7 = true;
                    z8 = z3;
                    i12 = i11;
                }
                if ((i3 & 128) != 0) {
                    z9 = z8;
                    i4 = i12 & (-29360129);
                    zIsAiPlatformEndpoint = DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint());
                } else {
                    zIsAiPlatformEndpoint = z4;
                    z9 = z8;
                    i4 = i12;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                i13 = i10;
                ComposerKt.traceEventStart(-1523596458, i4, i13, "com.wangzan101.mika.settings.ui.JevSettingsContent (JevSettingsScreen.kt:177)");
            } else {
                i13 = i10;
            }
            composer2 = composerStartRestartGroup;
            composer2.startReplaceGroup(1849434622);
            objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z6), null, 2, null);
                composer2.updateRememberedValue(objRememberedValue);
            }
            final MutableState<Boolean> mutableState7 = (MutableState) objRememberedValue;
            composer2.endReplaceGroup();
            final boolean z1112 = z5;
            final boolean z1113 = zIsAiPlatformEndpoint;
            final boolean z1114 = z9;
            composer3 = composer2;
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.jev_title, composer2, z6 ? 1 : 0), onBack, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), null, null, ComposableLambdaKt.rememberComposableLambda(1321392669, z7, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num2) {
                    invoke(columnScope, composer4, num2.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: JevSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<FlowRowScope, Composer, Integer, Unit> {
                    final /* synthetic */ boolean $busy;
                    final /* synthetic */ Function1<JevPreset, Unit> $onPreset;
                    final /* synthetic */ JevPreset $preset;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(JevPreset jevPreset, boolean z, Function1<? super JevPreset, Unit> function1) {
                        this.$preset = jevPreset;
                        this.$busy = z;
                        this.$onPreset = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
                        invoke(flowRowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, Function1 function1, JevPreset jevPreset) {
                        if (!z) {
                            function1.invoke(jevPreset);
                        }
                        return Unit.INSTANCE;
                    }

                    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
                        String strStringResource;
                        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-747129918, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:189)");
                        }
                        EnumEntries<JevPreset> entries = JevPreset.getEntries();
                        JevPreset jevPreset = this.$preset;
                        final boolean z = this.$busy;
                        final Function1 function1 = this.$onPreset;
                        Iterator<JevPreset> it = entries.iterator();
                        while (it.hasNext()) {
                            final JevPreset next = it.next();
                            composer.startReplaceGroup(-732310100);
                            if (next == JevPreset.Google) {
                                strStringResource = "Google";
                            } else if (next == JevPreset.TypeSafe) {
                                strStringResource = "TypeSafe";
                            } else if (next == JevPreset.OpenRouter) {
                                strStringResource = ProviderStore.OPENROUTER_NAME;
                            } else {
                                if (next != JevPreset.Custom) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                strStringResource = StringResources_androidKt.stringResource(R.string.preset_custom, composer, 0);
                            }
                            composer.endReplaceGroup();
                            boolean z2 = jevPreset == next;
                            composer.startReplaceGroup(-1746271574);
                            boolean zChanged = composer.changed(z) | composer.changed(function1) | composer.changed(next.ordinal());
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(z, function1, next);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            ControlsKt.SelectChip(strStringResource, z2, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-preset-" + next.name()), false, false, composer, 0, 48);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: JevSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ String $apiKey;
                    final /* synthetic */ boolean $busy;
                    final /* synthetic */ DecisionConfig $config;
                    final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;
                    final /* synthetic */ Function1<String, Unit> $onKey;
                    final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass3(DecisionConfig decisionConfig, boolean z, Function1<? super DecisionConfig, Unit> function1, String str, Function1<? super String, Unit> function2, MutableState<Boolean> mutableState) {
                        this.$config = decisionConfig;
                        this.$busy = z;
                        this.$onConfig = function1;
                        this.$apiKey = str;
                        this.$onKey = function2;
                        this.$showKey$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (!z) {
                            function1.invoke(DecisionConfig.copy$default(decisionConfig, false, it, null, null, 13, null));
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(boolean z, Function1 function1, DecisionConfig decisionConfig, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (!z) {
                            function1.invoke(DecisionConfig.copy$default(decisionConfig, false, null, it, null, 11, null));
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4, reason: invalid class name */
                    /* JADX INFO: compiled from: JevSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<Boolean> $showKey$delegate;

                        AnonymousClass4(MutableState<Boolean> mutableState) {
                            this.$showKey$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                            JevSettingsScreenKt.JevSettingsContent$lambda$28(mutableState, !JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1475262745, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                            }
                            composer.startReplaceGroup(5004770);
                            final MutableState mutableState = this.$showKey$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final MutableState<Boolean> mutableState2 = this.$showKey$delegate;
                            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1081592790, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.3.4.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1081592790, i2, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:206)");
                                    }
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(JevSettingsScreenKt.JevSettingsContent$lambda$27(mutableState2) ? R.string.hide : R.string.show, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 805306374, 510);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(boolean z, Function1 function1, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (!z) {
                            function1.invoke(it);
                        }
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(283203111, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:200)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.jev_endpoint, composer, 0);
                        String endpoint = this.$config.getEndpoint();
                        composer.startReplaceGroup(-1746271574);
                        boolean zChanged = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                        final boolean z = this.$busy;
                        final Function1 function1 = this.$onConfig;
                        final DecisionConfig decisionConfig = this.$config;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(z, function1, decisionConfig, (String) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9160InputRowzpcZPOU(strStringResource, endpoint, (Function1) objRememberedValue, DecisionConfig.GOOGLE_ENDPOINT, true, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-endpoint"), null, null, null, null, composer, 100887552, 0, 7872);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.jev_model, composer, 0);
                        String model = this.$config.getModel();
                        composer.startReplaceGroup(-1746271574);
                        boolean zChanged2 = composer.changed(this.$busy) | composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                        final boolean z2 = this.$busy;
                        final Function1 function2 = this.$onConfig;
                        final DecisionConfig decisionConfig2 = this.$config;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2(z2, function2, decisionConfig2, (String) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9160InputRowzpcZPOU(strStringResource2, model, (Function1) objRememberedValue2, DecisionConfig.GOOGLE_MODEL, false, 0, false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-model"), null, null, null, null, composer, 100666368, 0, 7920);
                        String str = this.$apiKey;
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged3 = composer.changed(this.$busy) | composer.changed(this.$onKey);
                        final boolean z3 = this.$busy;
                        final Function1 function3 = this.$onKey;
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$3$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return JevSettingsScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$5$lambda$4(z3, function3, (String) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9160InputRowzpcZPOU("API Key", str, (Function1) objRememberedValue3, StringResources_androidKt.stringResource(R.string.model_key_hint, composer, 0), false, KeyboardType.INSTANCE.m6024getPasswordPjHm6EE(), !JevSettingsScreenKt.JevSettingsContent$lambda$27(this.$showKey$delegate), 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "jev-key"), null, null, null, ComposableLambdaKt.rememberComposableLambda(1475262745, true, new AnonymousClass4(this.$showKey$delegate), composer, 54), composer, 100859910, 384, 3728);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer4, int i16) {
                    long warn;
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i16 & 17) == 16 && composer4.getSkipping()) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1321392669, i16, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous> (JevSettingsScreen.kt:180)");
                    }
                    final DecisionConfig decisionConfig = config;
                    final Function1<? super DecisionConfig, Unit> function1 = onConfig;
                    final boolean z1115 = z;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1424998160, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt.JevSettingsContent.1.1

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: JevSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class C02351 implements Function3<RowScope, Composer, Integer, Unit> {
                            final /* synthetic */ boolean $busy;
                            final /* synthetic */ DecisionConfig $config;
                            final /* synthetic */ Function1<DecisionConfig, Unit> $onConfig;

                            /* JADX WARN: Multi-variable type inference failed */
                            C02351(DecisionConfig decisionConfig, Function1<? super DecisionConfig, Unit> function1, boolean z) {
                                this.$config = decisionConfig;
                                this.$onConfig = function1;
                                this.$busy = z;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, DecisionConfig decisionConfig, boolean z) {
                                function1.invoke(DecisionConfig.copy$default(decisionConfig, z, null, null, null, 14, null));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-164519215, i, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous>.<anonymous> (JevSettingsScreen.kt:182)");
                                }
                                boolean enabled = this.$config.getEnabled();
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onConfig) | composer.changedInstance(this.$config);
                                final Function1 function1 = this.$onConfig;
                                final DecisionConfig decisionConfig = this.$config;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsContent$1$1$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return JevSettingsScreenKt.AnonymousClass1.C02341.C02351.invoke$lambda$1$lambda$0(function1, decisionConfig, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.MikaSwitch(enabled, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "jev-enabled"), !this.$busy, composer, 384, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer5, Integer num2) {
                            invoke(columnScope, composer5, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer5, int i17) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i17 & 17) == 16 && composer5.getSkipping()) {
                                composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1424998160, i17, -1, "com.wangzan101.mika.settings.ui.JevSettingsContent.<anonymous>.<anonymous> (JevSettingsScreen.kt:181)");
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.jev_enabled, composer5, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-164519215, true, new C02351(decisionConfig, function1, z1115), composer5, 54), composer5, 3078, 3072, 8180);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer4, 54), composer4, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_privacy, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-privacy"), 0L, composer4, 48, 4);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.jev_provider, composer4, 0), null, composer4, 0, 2);
                    float f = 8;
                    FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-747129918, true, new AnonymousClass2(preset, z, onPreset), composer4, 54), composer4, 1573302, 56);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(283203111, true, new AnonymousClass3(config, z, onConfig, apiKey, onKey, mutableState7), composer4, 54), composer4, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(config.getProtocol() == DecisionProtocol.Google ? R.string.jev_google_endpoint_note : R.string.jev_endpoint_note, composer4, 0), null, 0L, composer4, 0, 6);
                    composer4.startReplaceGroup(-1451896010);
                    if (!z1112) {
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(z1113 ? R.string.jev_aiplatform_unsupported : R.string.jev_invalid, composer4, 0), TestTagKt.testTag(Modifier.INSTANCE, "jev-invalid"), MikaTheme.INSTANCE.getColors(composer4, 6).getWarn(), composer4, 48, 0);
                    }
                    composer4.endReplaceGroup();
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_apply_note, composer4, 0), null, 0L, composer4, 0, 6);
                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.save, composer4, 0), onSave, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-save"), null, null, z1112 && !z, composer4, 384, 24);
                    float f2 = 10;
                    SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.jev_test, composer4, 0), onTest, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "jev-test"), ButtonKind.Secondary, null, z1114 && !z, composer4, 3456, 16);
                    SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer4, 6);
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.jev_test_note, composer4, 0), null, 0L, composer4, 0, 6);
                    Integer num2 = num;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        String strStringResource = StringResources_androidKt.stringResource(iIntValue, composer4, 0);
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "jev-result");
                        if (iIntValue == R.string.jev_test_failed || iIntValue == R.string.jev_save_failed) {
                            composer4.startReplaceGroup(-1440607957);
                            warn = MikaTheme.INSTANCE.getColors(composer4, 6).getWarn();
                        } else {
                            composer4.startReplaceGroup(-1440607095);
                            warn = MikaTheme.INSTANCE.getColors(composer4, 6).getOk();
                        }
                        composer4.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(strStringResource, modifierTestTag, warn, composer4, 48, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer3, 54), composer3, ((i13 >> 6) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z11 = z9;
            z12 = zIsAiPlatformEndpoint;
            z13 = z5;
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.JevSettingsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JevSettingsScreenKt.JevSettingsContent$lambda$29(config, apiKey, preset, z, num, z13, z11, z12, onConfig, onKey, onPreset, onSave, onTest, onBack, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean JevSettingsContent$lambda$27(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void JevSettingsContent$lambda$28(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }
}
