package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallVoiceProfile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallVoiceProfilesScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$1$2$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $audioVerified;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<CallVoiceProfile> $deleting$delegate;
    final /* synthetic */ MutableState<CallVoiceProfile> $editing$delegate;
    final /* synthetic */ String $failureText;
    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
    final /* synthetic */ CallVoiceProfile $profile;
    final /* synthetic */ CallRuntime $runtime;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ boolean $selected;

    CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$1$2$1(CallVoiceProfile callVoiceProfile, boolean z, MutableState<CallVoiceProfile> mutableState, boolean z2, CoroutineScope coroutineScope, String str, CallRuntime callRuntime, MutableState<Boolean> mutableState2, MutableState<CallActionResult> mutableState3, MutableState<CallVoiceProfile> mutableState4) {
        this.$profile = callVoiceProfile;
        this.$audioVerified = z;
        this.$editing$delegate = mutableState;
        this.$selected = z2;
        this.$scope = coroutineScope;
        this.$failureText = str;
        this.$runtime = callRuntime;
        this.$busy$delegate = mutableState2;
        this.$feedback$delegate = mutableState3;
        this.$deleting$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CallVoiceProfile callVoiceProfile, MutableState mutableState) {
        mutableState.setValue(callVoiceProfile);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$3$lambda$2(CallRuntime callRuntime, CallVoiceProfile callVoiceProfile, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str) {
        CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$perform(coroutineScope, mutableState, mutableState2, str, new CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$1$2$1$3$1$1$1(callRuntime, callVoiceProfile, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$5$lambda$4(CallRuntime callRuntime, CallVoiceProfile callVoiceProfile, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str) {
        CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$perform(coroutineScope, mutableState, mutableState2, str, new CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$1$2$1$3$2$1$1(callRuntime, callVoiceProfile, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7$lambda$6(CallVoiceProfile callVoiceProfile, MutableState mutableState) {
        mutableState.setValue(callVoiceProfile);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v10 ??, still in use, count: 1, list:
          (r0v10 ?? I:java.lang.Object) from 0x0358: INVOKE (r13v8 ?? I:androidx.compose.runtime.Composer), (r0v10 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:283)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final void invoke(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v10 ??, still in use, count: 1, list:
          (r0v10 ?? I:java.lang.Object) from 0x0358: INVOKE (r13v8 ?? I:androidx.compose.runtime.Composer), (r0v10 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:283)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r32v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
}
