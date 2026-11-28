package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.cap.phone.OperatingPace;
import com.wangzan101.mika.settings.FeatureFlags;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AppPaceScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class AppPaceScreenKt$AppPaceScreen$5$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ OperatingPace $current;
    final /* synthetic */ MutableState<String> $editing$delegate;
    final /* synthetic */ FeatureFlags $flags;
    final /* synthetic */ MutableState<Map<String, OperatingPace>> $overrides$delegate;
    final /* synthetic */ String $pkg;

    AppPaceScreenKt$AppPaceScreen$5$3(FeatureFlags featureFlags, String str, OperatingPace operatingPace, MutableState<Map<String, OperatingPace>> mutableState, MutableState<String> mutableState2) {
        this.$flags = featureFlags;
        this.$pkg = str;
        this.$current = operatingPace;
        this.$overrides$delegate = mutableState;
        this.$editing$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$2$lambda$1$lambda$0(String str, OperatingPace operatingPace, MutableState mutableState, FeatureFlags featureFlags, MutableState mutableState2) {
        Map mapAppPaceScreen$lambda$1 = AppPaceScreenKt.AppPaceScreen$lambda$1(mutableState);
        if (mapAppPaceScreen$lambda$1 == null) {
            mapAppPaceScreen$lambda$1 = MapsKt.emptyMap();
        }
        AppPaceScreenKt.AppPaceScreen$apply(featureFlags, mutableState, MapsKt.plus(mapAppPaceScreen$lambda$1, TuplesKt.to(str, operatingPace)));
        AppPaceScreenKt.AppPaceScreen$lambda$11(mutableState2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3(String str, MutableState mutableState, FeatureFlags featureFlags, MutableState mutableState2) {
        Map mapAppPaceScreen$lambda$1 = AppPaceScreenKt.AppPaceScreen$lambda$1(mutableState);
        if (mapAppPaceScreen$lambda$1 == null) {
            mapAppPaceScreen$lambda$1 = MapsKt.emptyMap();
        }
        AppPaceScreenKt.AppPaceScreen$apply(featureFlags, mutableState, MapsKt.minus((Map<? extends String, ? extends V>) mapAppPaceScreen$lambda$1, str));
        AppPaceScreenKt.AppPaceScreen$lambda$11(mutableState2, null);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v18 ??, still in use, count: 1, list:
          (r1v18 ?? I:java.lang.Object) from 0x0136: INVOKE (r28v0 ?? I:androidx.compose.runtime.Composer), (r1v18 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:200)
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
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v18 ??, still in use, count: 1, list:
          (r1v18 ?? I:java.lang.Object) from 0x0136: INVOKE (r28v0 ?? I:androidx.compose.runtime.Composer), (r1v18 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:200)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r28v0 ??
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
