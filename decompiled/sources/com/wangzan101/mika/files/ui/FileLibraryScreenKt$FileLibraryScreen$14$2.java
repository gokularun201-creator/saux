package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FileLibraryScreenKt$FileLibraryScreen$14$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<LibraryBatchResult> $batchResult$delegate;
    final /* synthetic */ Function1<String, Boolean> $onAdded;
    final /* synthetic */ LibraryBatchOutcome $outcome;
    final /* synthetic */ LibraryBatchResult $result;
    final /* synthetic */ MutableState<Boolean> $savedElsewhere$delegate;
    final /* synthetic */ MutableState<List<String>> $selectedList$delegate;
    final /* synthetic */ MutableState<Boolean> $selecting$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    FileLibraryScreenKt$FileLibraryScreen$14$2(MutableState<Boolean> mutableState, MutableState<List<String>> mutableState2, LibraryBatchOutcome libraryBatchOutcome, Function1<? super String, Boolean> function1, LibraryBatchResult libraryBatchResult, MutableState<LibraryBatchResult> mutableState3, MutableState<Boolean> mutableState4) {
        this.$selecting$delegate = mutableState;
        this.$selectedList$delegate = mutableState2;
        this.$outcome = libraryBatchOutcome;
        this.$onAdded = function1;
        this.$result = libraryBatchResult;
        this.$batchResult$delegate = mutableState3;
        this.$savedElsewhere$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v8 ??, still in use, count: 1, list:
          (r1v8 ?? I:java.lang.Object) from 0x006e: INVOKE (r15v0 ?? I:androidx.compose.runtime.Composer), (r1v8 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:659)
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
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v8 ??, still in use, count: 1, list:
          (r1v8 ?? I:java.lang.Object) from 0x006e: INVOKE (r15v0 ?? I:androidx.compose.runtime.Composer), (r1v8 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:659)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(LibraryBatchOutcome libraryBatchOutcome, Function1 function1, LibraryBatchResult libraryBatchResult, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        mutableState.setValue(null);
        FileLibraryScreenKt.FileLibraryScreen$exitSelection(mutableState2, mutableState3);
        if (libraryBatchOutcome.getAccepted() > 0 && !((Boolean) function1.invoke(libraryBatchResult.getTargetId())).booleanValue()) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$77(mutableState4, true);
        }
        return Unit.INSTANCE;
    }
}
