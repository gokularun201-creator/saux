package com.wangzan101.mika.task.ui;

import android.content.Context;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ChecklistChanges;
import com.wangzan101.mika.chat.ChecklistError;
import com.wangzan101.mika.chat.ChecklistRevision;
import com.wangzan101.mika.chat.ChecklistSource;
import com.wangzan101.mika.chat.SavedChecklist;
import com.wangzan101.mika.chat.SavedChecklistStore;
import com.wangzan101.mika.chat.SavedChecklistsKt;
import com.wangzan101.mika.chat.ui.MessageMenuKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SavedChecklistsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0002\u0010\u000b\u001a9\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0011\u001aA\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0018\u001a-\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001b\u001a\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\u001a\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!H\u0003¢\u0006\u0002\u0010\"¨\u0006#²\u0006\u0010\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010&X\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010!X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u001a\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010/X\u008a\u008e\u0002²\u0006\u0018\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0018\u00010/X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010!X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u0016X\u008a\u008e\u0002"}, d2 = {"SavedChecklistsScreen", "", "store", "Lcom/wangzan101/mika/chat/SavedChecklistStore;", "onBack", "Lkotlin/Function0;", "onUseDraft", "Lkotlin/Function1;", "", "incoming", "Lcom/wangzan101/mika/chat/ChecklistSource;", "(Lcom/wangzan101/mika/chat/SavedChecklistStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/chat/ChecklistSource;Landroidx/compose/runtime/Composer;II)V", "ChecklistEditor", "initial", "Lcom/wangzan101/mika/task/ui/ChecklistEdit;", "onDismiss", "onSaved", "(Lcom/wangzan101/mika/chat/SavedChecklistStore;Lcom/wangzan101/mika/task/ui/ChecklistEdit;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ChecklistActionDialog", "current", "Lcom/wangzan101/mika/chat/ChecklistRevision;", "update", "", "onUse", "(Lcom/wangzan101/mika/chat/ChecklistRevision;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ChecklistRevisionDialog", "before", "(Lcom/wangzan101/mika/chat/ChecklistRevision;Lcom/wangzan101/mika/chat/ChecklistRevision;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "savedTime", MainScreenWatch.KEY_AT, "", "checklistError", "error", "Lcom/wangzan101/mika/chat/ChecklistError;", "(Lcom/wangzan101/mika/chat/ChecklistError;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_release", "items", "", "Lcom/wangzan101/mika/chat/SavedChecklist;", "loaded", "readError", "selectedId", "incomingUsed", "editing", "deleting", "history", "revision", "Lkotlin/Pair;", "action", "busy", TerminalActivity.EXTRA_TITLE, "body", "text", "showSource"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SavedChecklistsScreenKt {

    /* JADX INFO: compiled from: SavedChecklistsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChecklistError.values().length];
            try {
                iArr[ChecklistError.Blank.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChecklistError.TooLong.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChecklistError.Full.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChecklistError.ReadFailed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChecklistError.SaveFailed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ChecklistError.Changed.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ChecklistError.Missing.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChecklistActionDialog$lambda$77(ChecklistRevision checklistRevision, boolean z, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        ChecklistActionDialog(checklistRevision, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChecklistEditor$lambda$72(SavedChecklistStore savedChecklistStore, ChecklistEdit checklistEdit, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        ChecklistEditor(savedChecklistStore, checklistEdit, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChecklistRevisionDialog$lambda$83(ChecklistRevision checklistRevision, ChecklistRevision checklistRevision2, Function0 function0, int i, Composer composer, int i2) {
        ChecklistRevisionDialog(checklistRevision, checklistRevision2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SavedChecklistsScreen$lambda$55(SavedChecklistStore savedChecklistStore, Function0 function0, Function1 function1, ChecklistSource checklistSource, int i, int i2, Composer composer, int i3) {
        SavedChecklistsScreen(savedChecklistStore, function0, function1, checklistSource, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v37 ??, still in use, count: 1, list:
          (r0v37 ?? I:java.lang.Object) from 0x03e8: INVOKE (r11v2 ?? I:androidx.compose.runtime.Composer), (r0v37 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:309)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void SavedChecklistsScreen(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v37 ??, still in use, count: 1, list:
          (r0v37 ?? I:java.lang.Object) from 0x03e8: INVOKE (r11v2 ?? I:androidx.compose.runtime.Composer), (r0v37 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:309)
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState SavedChecklistsScreen$lambda$4$lambda$3() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String SavedChecklistsScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void SavedChecklistsScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState SavedChecklistsScreen$lambda$8$lambda$7() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean SavedChecklistsScreen$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final ChecklistEdit SavedChecklistsScreen$lambda$12(MutableState<ChecklistEdit> mutableState) {
        return mutableState.getValue();
    }

    private static final SavedChecklist SavedChecklistsScreen$lambda$15(MutableState<SavedChecklist> mutableState) {
        return mutableState.getValue();
    }

    private static final ChecklistError SavedChecklistsScreen$lambda$18(MutableState<ChecklistError> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState SavedChecklistsScreen$lambda$21$lambda$20() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SavedChecklistsScreen$lambda$22(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SavedChecklistsScreen$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Pair<ChecklistRevision, ChecklistRevision> SavedChecklistsScreen$lambda$25(MutableState<Pair<ChecklistRevision, ChecklistRevision>> mutableState) {
        return mutableState.getValue();
    }

    private static final Pair<ChecklistRevision, Boolean> SavedChecklistsScreen$lambda$28(MutableState<Pair<ChecklistRevision, Boolean>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SavedChecklistsScreen$lambda$33$lambda$32(Function0 function0, MutableState mutableState, MutableState mutableState2) {
        if (SavedChecklistsScreen$lambda$22(mutableState)) {
            SavedChecklistsScreen$lambda$23(mutableState, false);
        } else if (SavedChecklistsScreen$lambda$5(mutableState2) != null) {
            mutableState2.setValue(null);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SavedChecklistsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C17782 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Pair<ChecklistRevision, Boolean>> $action$delegate;
        final /* synthetic */ boolean $choosingUpdate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<SavedChecklist> $deleting$delegate;
        final /* synthetic */ MutableState<ChecklistEdit> $editing$delegate;
        final /* synthetic */ MutableState<ChecklistError> $error$delegate;
        final /* synthetic */ MutableState<Boolean> $history$delegate;
        final /* synthetic */ ChecklistSource $incoming;
        final /* synthetic */ State<List<SavedChecklist>> $items$delegate;
        final /* synthetic */ State<Boolean> $loaded$delegate;
        final /* synthetic */ State<Boolean> $readError$delegate;
        final /* synthetic */ MutableState<Pair<ChecklistRevision, ChecklistRevision>> $revision$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ SavedChecklist $selected;
        final /* synthetic */ MutableState<String> $selectedId$delegate;
        final /* synthetic */ SavedChecklistStore $store;

        /* JADX WARN: Multi-variable type inference failed */
        C17782(CoroutineScope coroutineScope, SavedChecklistStore savedChecklistStore, SavedChecklist savedChecklist, State<Boolean> state, State<Boolean> state2, ChecklistSource checklistSource, boolean z, MutableState<ChecklistEdit> mutableState, State<? extends List<SavedChecklist>> state3, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Pair<ChecklistRevision, ChecklistRevision>> mutableState4, MutableState<Pair<ChecklistRevision, Boolean>> mutableState5, Context context, MutableState<SavedChecklist> mutableState6, MutableState<ChecklistError> mutableState7) {
            this.$scope = coroutineScope;
            this.$store = savedChecklistStore;
            this.$selected = savedChecklist;
            this.$readError$delegate = state;
            this.$loaded$delegate = state2;
            this.$incoming = checklistSource;
            this.$choosingUpdate = z;
            this.$editing$delegate = mutableState;
            this.$items$delegate = state3;
            this.$selectedId$delegate = mutableState2;
            this.$history$delegate = mutableState3;
            this.$revision$delegate = mutableState4;
            this.$action$delegate = mutableState5;
            this.$context = context;
            this.$deleting$delegate = mutableState6;
            this.$error$delegate = mutableState7;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, SavedChecklistStore savedChecklistStore) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SavedChecklistsScreenKt$SavedChecklistsScreen$2$1$1$1(savedChecklistStore, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SavedChecklistsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02812 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ boolean $choosingUpdate;
            final /* synthetic */ MutableState<ChecklistEdit> $editing$delegate;
            final /* synthetic */ ChecklistSource $incoming;
            final /* synthetic */ State<List<SavedChecklist>> $items$delegate;
            final /* synthetic */ MutableState<String> $selectedId$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            C02812(ChecklistSource checklistSource, boolean z, MutableState<ChecklistEdit> mutableState, State<? extends List<SavedChecklist>> state, MutableState<String> mutableState2) {
                this.$incoming = checklistSource;
                this.$choosingUpdate = z;
                this.$editing$delegate = mutableState;
                this.$items$delegate = state;
                this.$selectedId$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(ChecklistSource checklistSource, boolean z, MutableState mutableState) {
                String text;
                Sequence<String> sequenceLineSequence;
                ChecklistSource checklistSource2 = z ? checklistSource : null;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String str = (checklistSource2 == null || (text = checklistSource2.getText()) == null || (sequenceLineSequence = StringsKt.lineSequence(text)) == null) ? null : (String) SequencesKt.firstOrNull(sequenceLineSequence);
                if (str == null) {
                    str = "";
                }
                String strTake = StringsKt.take(str, 60);
                String text2 = checklistSource2 != null ? checklistSource2.getText() : null;
                SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$13(mutableState, new ChecklistEdit(string, 0, strTake, text2 == null ? "" : text2, checklistSource2));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4$lambda$3(boolean z, SavedChecklist savedChecklist, ChecklistSource checklistSource, MutableState mutableState, MutableState mutableState2) {
                if (z) {
                    String id = savedChecklist.getId();
                    int version = savedChecklist.getCurrent().getVersion();
                    String title = savedChecklist.getCurrent().getTitle();
                    Intrinsics.checkNotNull(checklistSource);
                    SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$13(mutableState, new ChecklistEdit(id, version, title, checklistSource.getText(), checklistSource));
                } else {
                    SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$6(mutableState2, savedChecklist.getId());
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
                    ComposerKt.traceEventStart(-389982477, i, -1, "com.wangzan101.mika.task.ui.SavedChecklistsScreen.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:69)");
                }
                ImageVector plus = MikaIcons.INSTANCE.getPlus();
                String strStringResource = StringResources_androidKt.stringResource(R.string.checklist_new, composer, 0);
                composer.startReplaceGroup(-1746271574);
                boolean zChanged = composer.changed(this.$incoming) | composer.changed(this.$choosingUpdate);
                final ChecklistSource checklistSource = this.$incoming;
                final boolean z = this.$choosingUpdate;
                final MutableState<ChecklistEdit> mutableState = this.$editing$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SavedChecklistsScreenKt.C17782.C02812.invoke$lambda$2$lambda$1(checklistSource, z, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(plus, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 3078, 0, 15860);
                List<SavedChecklist> listSavedChecklistsScreen$lambda$0 = SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$0(this.$items$delegate);
                boolean z2 = this.$choosingUpdate;
                ChecklistSource checklistSource2 = this.$incoming;
                MutableState<String> mutableState2 = this.$selectedId$delegate;
                MutableState<ChecklistEdit> mutableState3 = this.$editing$delegate;
                for (final SavedChecklist savedChecklist : listSavedChecklistsScreen$lambda$0) {
                    ImageVector listChecks = MikaIcons.INSTANCE.getListChecks();
                    String title = savedChecklist.getCurrent().getTitle();
                    String str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(savedChecklist.getCurrent().getBody()));
                    String strTake = str != null ? StringsKt.take(str, 60) : null;
                    composer.startReplaceGroup(-1224400529);
                    boolean zChanged2 = composer.changed(z2) | composer.changedInstance(savedChecklist) | composer.changed(checklistSource2) | composer.changed(mutableState2);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final boolean z3 = z2;
                        final ChecklistSource checklistSource3 = checklistSource2;
                        final MutableState<ChecklistEdit> mutableState4 = mutableState3;
                        final MutableState<String> mutableState5 = mutableState2;
                        Object obj = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SavedChecklistsScreenKt.C17782.C02812.invoke$lambda$5$lambda$4$lambda$3(z3, savedChecklist, checklistSource3, mutableState4, mutableState5);
                            }
                        };
                        composer.updateRememberedValue(obj);
                        objRememberedValue2 = obj;
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(listChecks, title, strTake, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, null, composer, 6, 0, 15864);
                    mutableState2 = mutableState2;
                    checklistSource2 = checklistSource2;
                    z2 = z2;
                    mutableState3 = mutableState3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: SavedChecklistsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Pair<ChecklistRevision, ChecklistRevision>> $revision$delegate;
            final /* synthetic */ SavedChecklist $selected;

            AnonymousClass3(SavedChecklist savedChecklist, MutableState<Pair<ChecklistRevision, ChecklistRevision>> mutableState) {
                this.$selected = savedChecklist;
                this.$revision$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(ChecklistRevision checklistRevision, SavedChecklist savedChecklist, int i, MutableState mutableState) {
                SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$26(mutableState, TuplesKt.to(checklistRevision, CollectionsKt.getOrNull(savedChecklist.getRevisions(), i + 1)));
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1822433460, i, -1, "com.wangzan101.mika.task.ui.SavedChecklistsScreen.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:84)");
                }
                List<ChecklistRevision> revisions = this.$selected.getRevisions();
                final SavedChecklist savedChecklist = this.$selected;
                final MutableState<Pair<ChecklistRevision, ChecklistRevision>> mutableState = this.$revision$delegate;
                int i2 = 0;
                final int i3 = 0;
                for (Object obj : revisions) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final ChecklistRevision checklistRevision = (ChecklistRevision) obj;
                    String strStringResource = StringResources_androidKt.stringResource(R.string.checklist_version, new Object[]{Integer.valueOf(checklistRevision.getVersion())}, composer, i2);
                    String strSavedTime = SavedChecklistsScreenKt.savedTime(checklistRevision.getSavedAt());
                    int i5 = i3 == 0 ? 1 : i2;
                    composer.startReplaceGroup(-1224400529);
                    boolean zChanged = composer.changed(checklistRevision) | composer.changedInstance(savedChecklist) | composer.changed(i3);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SavedChecklistsScreenKt.C17782.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(checklistRevision, savedChecklist, i3, mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(null, strStringResource, strSavedTime, i5, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 6, 0, 15856);
                    i3 = i4;
                    mutableState = mutableState;
                    i2 = i2;
                    savedChecklist = savedChecklist;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(258649193, i, -1, "com.wangzan101.mika.task.ui.SavedChecklistsScreen.<anonymous> (SavedChecklistsScreen.kt:62)");
            }
            if (SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$2(this.$readError$delegate)) {
                composer.startReplaceGroup(246811695);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.checklist_read_failed, composer, 0), null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), composer, 0, 2);
                String strStringResource = StringResources_androidKt.stringResource(R.string.retry, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$store);
                final CoroutineScope coroutineScope = this.$scope;
                final SavedChecklistStore savedChecklistStore = this.$store;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SavedChecklistsScreenKt.C17782.invoke$lambda$1$lambda$0(coroutineScope, savedChecklistStore);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, null, null, null, false, composer, 0, 60);
                composer.endReplaceGroup();
            } else if (!SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$1(this.$loaded$delegate)) {
                composer.startReplaceGroup(247057711);
                ProgressIndicatorKt.m2049CircularProgressIndicatorLxG7B9w(PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), 0L, 0.0f, 0L, 0, composer, 6, 30);
                composer.endReplaceGroup();
            } else if (this.$selected == null) {
                composer.startReplaceGroup(247185803);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-389982477, true, new C02812(this.$incoming, this.$choosingUpdate, this.$editing$delegate, this.$items$delegate, this.$selectedId$delegate), composer, 54), composer, 48, 1);
                if (SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$0(this.$items$delegate).isEmpty()) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.checklist_empty, composer, 0), null, 0L, composer, 0, 6);
                }
                composer.endReplaceGroup();
            } else if (SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$22(this.$history$delegate)) {
                composer.startReplaceGroup(248124700);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1822433460, true, new AnonymousClass3(this.$selected, this.$revision$delegate), composer, 54), composer, 48, 1);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.checklist_history_limit, new Object[]{10}, composer, 0), null, 0L, composer, 0, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(248631147);
                final ChecklistRevision current = this.$selected.getCurrent();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                final MutableState<Pair<ChecklistRevision, Boolean>> mutableState = this.$action$delegate;
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.checklist_reuse, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(current);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SavedChecklistsScreenKt.C17782.invoke$lambda$6$lambda$3$lambda$2(current, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue2, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "checklist-reuse"), null, null, false, composer, 0, 56);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.checklist_update, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer.changed(current);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SavedChecklistsScreenKt.C17782.invoke$lambda$6$lambda$5$lambda$4(current, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource3, (Function0) objRememberedValue3, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "checklist-update"), ButtonKind.Secondary, null, false, composer, 3072, 48);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(2053407490, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt.SavedChecklistsScreen.2.5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i2) {
                        if ((i2 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2053407490, i2, -1, "com.wangzan101.mika.task.ui.SavedChecklistsScreen.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:97)");
                        }
                        TextKt.m2375Text4IGK_g(current.getBody(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(16), 1, null), "checklist-body"), MikaTheme.INSTANCE.getColors(composer2, 6).getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 48, 0, 131064);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 48, 1);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2052111214, true, new AnonymousClass6(this.$selected, current, this.$context, this.$history$delegate, this.$editing$delegate, this.$deleting$delegate, this.$error$delegate), composer, 54), composer, 48, 1);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$3$lambda$2(ChecklistRevision checklistRevision, MutableState mutableState) {
            SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$29(mutableState, TuplesKt.to(checklistRevision, false));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(ChecklistRevision checklistRevision, MutableState mutableState) {
            SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$29(mutableState, TuplesKt.to(checklistRevision, true));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$6, reason: invalid class name */
        /* JADX INFO: compiled from: SavedChecklistsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ ChecklistRevision $current;
            final /* synthetic */ MutableState<SavedChecklist> $deleting$delegate;
            final /* synthetic */ MutableState<ChecklistEdit> $editing$delegate;
            final /* synthetic */ MutableState<ChecklistError> $error$delegate;
            final /* synthetic */ MutableState<Boolean> $history$delegate;
            final /* synthetic */ SavedChecklist $selected;

            AnonymousClass6(SavedChecklist savedChecklist, ChecklistRevision checklistRevision, Context context, MutableState<Boolean> mutableState, MutableState<ChecklistEdit> mutableState2, MutableState<SavedChecklist> mutableState3, MutableState<ChecklistError> mutableState4) {
                this.$selected = savedChecklist;
                this.$current = checklistRevision;
                this.$context = context;
                this.$history$delegate = mutableState;
                this.$editing$delegate = mutableState2;
                this.$deleting$delegate = mutableState3;
                this.$error$delegate = mutableState4;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(SavedChecklist savedChecklist, ChecklistRevision checklistRevision, MutableState mutableState) {
                SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$13(mutableState, new ChecklistEdit(savedChecklist.getId(), checklistRevision.getVersion(), checklistRevision.getTitle(), checklistRevision.getBody(), null));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(Context context, ChecklistRevision checklistRevision) {
                MessageMenuKt.copyMessage(context, checklistRevision.getBody());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState) {
                SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$23(mutableState, true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6(SavedChecklist savedChecklist, MutableState mutableState, MutableState mutableState2) {
                SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$16(mutableState, savedChecklist);
                SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$19(mutableState2, null);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2052111214, i, -1, "com.wangzan101.mika.task.ui.SavedChecklistsScreen.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:100)");
                }
                ImageVector edit = MikaIcons.INSTANCE.getEdit();
                String strStringResource = StringResources_androidKt.stringResource(R.string.checklist_edit, composer, 0);
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance = composer.changedInstance(this.$selected) | composer.changed(this.$current);
                final SavedChecklist savedChecklist = this.$selected;
                final ChecklistRevision checklistRevision = this.$current;
                final MutableState<ChecklistEdit> mutableState = this.$editing$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$6$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SavedChecklistsScreenKt.C17782.AnonymousClass6.invoke$lambda$1$lambda$0(savedChecklist, checklistRevision, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(edit, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 3078, 0, 15860);
                ImageVector copy = MikaIcons.INSTANCE.getCopy();
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.chat_copy, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance2 = composer.changedInstance(this.$context) | composer.changed(this.$current);
                final Context context = this.$context;
                final ChecklistRevision checklistRevision2 = this.$current;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$6$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SavedChecklistsScreenKt.C17782.AnonymousClass6.invoke$lambda$3$lambda$2(context, checklistRevision2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(copy, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, null, composer, 6, 0, 15868);
                ImageVector listChecks = MikaIcons.INSTANCE.getListChecks();
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.checklist_history, composer, 0);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$history$delegate);
                final MutableState<Boolean> mutableState2 = this.$history$delegate;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$6$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SavedChecklistsScreenKt.C17782.AnonymousClass6.invoke$lambda$5$lambda$4(mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(listChecks, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, null, composer, 6, 0, 15868);
                ImageVector trash = MikaIcons.INSTANCE.getTrash();
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.recommendations_delete, composer, 0);
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance3 = composer.changedInstance(this.$selected);
                final SavedChecklist savedChecklist2 = this.$selected;
                final MutableState<SavedChecklist> mutableState3 = this.$deleting$delegate;
                final MutableState<ChecklistError> mutableState4 = this.$error$delegate;
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$2$6$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SavedChecklistsScreenKt.C17782.AnonymousClass6.invoke$lambda$7$lambda$6(savedChecklist2, mutableState3, mutableState4);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(trash, strStringResource4, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, null, null, composer, 6, 0, 15868);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SavedChecklistsScreen$lambda$38$lambda$35$lambda$34(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SavedChecklistsScreen$lambda$38$lambda$37$lambda$36(ChecklistEdit checklistEdit, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        mutableState.setValue(null);
        mutableState2.setValue(checklistEdit.getId());
        SavedChecklistsScreen$lambda$10(mutableState3, true);
        mutableState4.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SavedChecklistsScreen$lambda$44$lambda$40$lambda$39(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SavedChecklistsScreen$lambda$44$lambda$43$lambda$42$lambda$41(Function1 function1, MutableState mutableState, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        mutableState.setValue(null);
        function1.invoke(text);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SavedChecklistsScreen$lambda$47$lambda$46$lambda$45(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SavedChecklistsScreen$lambda$54$lambda$49(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SavedChecklistsScreen$lambda$54$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SavedChecklistsScreen$lambda$54$lambda$52$lambda$51(MutableState mutableState, MutableState mutableState2) {
        if (!SavedChecklistsScreen$lambda$54$lambda$49(mutableState)) {
            mutableState2.setValue(null);
        }
        return Unit.INSTANCE;
    }

    private static final void ChecklistEditor(final SavedChecklistStore savedChecklistStore, final ChecklistEdit checklistEdit, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1832001423);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(savedChecklistStore) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(checklistEdit) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1832001423, i3, -1, "com.wangzan101.mika.task.ui.ChecklistEditor (SavedChecklistsScreen.kt:138)");
            }
            Object[] objArr = {checklistEdit.getId(), Integer.valueOf(checklistEdit.getVersion())};
            composerStartRestartGroup.startReplaceGroup(5004770);
            int i4 = i3 & 112;
            boolean z = i4 == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SavedChecklistsScreenKt.ChecklistEditor$lambda$57$lambda$56(checklistEdit);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            Object[] objArr2 = {checklistEdit.getId(), Integer.valueOf(checklistEdit.getVersion())};
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z2 = i4 == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SavedChecklistsScreenKt.ChecklistEditor$lambda$61$lambda$60(checklistEdit);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue5 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue5).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z3 = (i3 & 896) == 256;
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SavedChecklistsScreenKt.ChecklistEditor$lambda$71$lambda$70(function0, mutableState4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableLambdaKt.rememberComposableLambda(1246548422, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt.ChecklistEditor.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i5) {
                    if ((i5 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1246548422, i5, -1, "com.wangzan101.mika.task.ui.ChecklistEditor.<anonymous> (SavedChecklistsScreen.kt:146)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(checklistEdit.getVersion() == 0 ? R.string.checklist_new : R.string.checklist_edit, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1998549659, true, new C17733(mutableState, mutableState2, mutableState4, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-948680444, true, new C17744(coroutineScope, savedChecklistStore, checklistEdit, mutableState, mutableState2, function1, mutableState4, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(101188771, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt.ChecklistEditor.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i5) {
                    if ((i5 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(101188771, i5, -1, "com.wangzan101.mika.task.ui.ChecklistEditor.<anonymous> (SavedChecklistsScreen.kt:164)");
                    }
                    ButtonKt.TextButton(function0, null, !SavedChecklistsScreenKt.ChecklistEditor$lambda$68(mutableState4), null, null, null, null, null, null, ComposableSingletons$SavedChecklistsScreenKt.INSTANCE.getLambda$2000612934$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 506);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composer2, 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SavedChecklistsScreenKt.ChecklistEditor$lambda$72(savedChecklistStore, checklistEdit, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChecklistEditor$lambda$57$lambda$56(ChecklistEdit checklistEdit) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(checklistEdit.getTitle(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChecklistEditor$lambda$58(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChecklistEditor$lambda$61$lambda$60(ChecklistEdit checklistEdit) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(checklistEdit.getBody(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChecklistEditor$lambda$62(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChecklistError ChecklistEditor$lambda$65(MutableState<ChecklistError> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChecklistEditor$lambda$68(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChecklistEditor$lambda$69(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChecklistEditor$lambda$71$lambda$70(Function0 function0, MutableState mutableState) {
        if (!ChecklistEditor$lambda$68(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistEditor$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SavedChecklistsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C17733 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $body$delegate;
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<ChecklistError> $error$delegate;
        final /* synthetic */ MutableState<String> $title$delegate;

        C17733(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<ChecklistError> mutableState4) {
            this.$title$delegate = mutableState;
            this.$body$delegate = mutableState2;
            this.$busy$delegate = mutableState3;
            this.$error$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SavedChecklistsScreenKt.ChecklistEditor$lambda$59(mutableState, it);
            SavedChecklistsScreenKt.ChecklistEditor$lambda$66(mutableState2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$3$lambda$2(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SavedChecklistsScreenKt.ChecklistEditor$lambda$63(mutableState, it);
            SavedChecklistsScreenKt.ChecklistEditor$lambda$66(mutableState2, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            final MutableState<ChecklistError> mutableState;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1998549659, i, -1, "com.wangzan101.mika.task.ui.ChecklistEditor.<anonymous> (SavedChecklistsScreen.kt:148)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            final MutableState<String> mutableState2 = this.$title$delegate;
            final MutableState<String> mutableState3 = this.$body$delegate;
            MutableState<Boolean> mutableState4 = this.$busy$delegate;
            final MutableState<ChecklistError> mutableState5 = this.$error$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String strChecklistEditor$lambda$58 = SavedChecklistsScreenKt.ChecklistEditor$lambda$58(mutableState2);
            boolean z = !SavedChecklistsScreenKt.ChecklistEditor$lambda$68(mutableState4);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "checklist-title");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(mutableState2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistEditor$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SavedChecklistsScreenKt.C17733.invoke$lambda$5$lambda$1$lambda$0(mutableState2, mutableState5, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strChecklistEditor$lambda$58, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SavedChecklistsScreenKt.INSTANCE.m8941getLambda$1365153435$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12582912, 917424);
            String strChecklistEditor$lambda$62 = SavedChecklistsScreenKt.ChecklistEditor$lambda$62(mutableState3);
            boolean z2 = !SavedChecklistsScreenKt.ChecklistEditor$lambda$68(mutableState4);
            float f = 8;
            Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), "checklist-input");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(mutableState3);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState5;
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistEditor$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SavedChecklistsScreenKt.C17733.invoke$lambda$5$lambda$3$lambda$2(mutableState3, mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            } else {
                mutableState = mutableState5;
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strChecklistEditor$lambda$62, (Function1<? super String, Unit>) objRememberedValue2, modifierTestTag2, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SavedChecklistsScreenKt.INSTANCE.m8944getLambda$258780722$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 10, 5, composer, 1573248, 905969664, 262064);
            ChecklistError checklistErrorChecklistEditor$lambda$65 = SavedChecklistsScreenKt.ChecklistEditor$lambda$65(mutableState);
            composer.startReplaceGroup(-449856586);
            if (checklistErrorChecklistEditor$lambda$65 != null) {
                TextKt.m2375Text4IGK_g(SavedChecklistsScreenKt.checklistError(checklistErrorChecklistEditor$lambda$65, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131064);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistEditor$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SavedChecklistsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C17744 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $body$delegate;
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<ChecklistError> $error$delegate;
        final /* synthetic */ ChecklistEdit $initial;
        final /* synthetic */ Function0<Unit> $onSaved;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ SavedChecklistStore $store;
        final /* synthetic */ MutableState<String> $title$delegate;

        C17744(CoroutineScope coroutineScope, SavedChecklistStore savedChecklistStore, ChecklistEdit checklistEdit, MutableState<String> mutableState, MutableState<String> mutableState2, Function0<Unit> function0, MutableState<Boolean> mutableState3, MutableState<ChecklistError> mutableState4) {
            this.$scope = coroutineScope;
            this.$store = savedChecklistStore;
            this.$initial = checklistEdit;
            this.$title$delegate = mutableState;
            this.$body$delegate = mutableState2;
            this.$onSaved = function0;
            this.$busy$delegate = mutableState3;
            this.$error$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-948680444, i, -1, "com.wangzan101.mika.task.ui.ChecklistEditor.<anonymous> (SavedChecklistsScreen.kt:156)");
            }
            boolean z = !SavedChecklistsScreenKt.ChecklistEditor$lambda$68(this.$busy$delegate);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "checklist-save");
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$store) | composer.changed(this.$initial) | composer.changed(this.$title$delegate) | composer.changed(this.$body$delegate) | composer.changed(this.$onSaved);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$busy$delegate;
            final Function0<Unit> function0 = this.$onSaved;
            final SavedChecklistStore savedChecklistStore = this.$store;
            final ChecklistEdit checklistEdit = this.$initial;
            final MutableState<String> mutableState2 = this.$title$delegate;
            final MutableState<String> mutableState3 = this.$body$delegate;
            final MutableState<ChecklistError> mutableState4 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistEditor$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SavedChecklistsScreenKt.C17744.invoke$lambda$1$lambda$0(coroutineScope, mutableState, function0, savedChecklistStore, checklistEdit, mutableState2, mutableState3, mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$SavedChecklistsScreenKt.INSTANCE.getLambda$950743719$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, Function0 function0, SavedChecklistStore savedChecklistStore, ChecklistEdit checklistEdit, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
            SavedChecklistsScreenKt.ChecklistEditor$lambda$69(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1(function0, savedChecklistStore, checklistEdit, mutableState2, mutableState3, mutableState, mutableState4, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    private static final void ChecklistActionDialog(final ChecklistRevision checklistRevision, final boolean z, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(484935238);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(checklistRevision) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(484935238, i3, -1, "com.wangzan101.mika.task.ui.ChecklistActionDialog (SavedChecklistsScreen.kt:169)");
            }
            Object[] objArr = {Integer.valueOf(checklistRevision.getVersion()), Boolean.valueOf(z)};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SavedChecklistsScreenKt.ChecklistActionDialog$lambda$74$lambda$73();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(function0, null, ComposableLambdaKt.rememberComposableLambda(1789352509, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt.ChecklistActionDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1789352509, i4, -1, "com.wangzan101.mika.task.ui.ChecklistActionDialog.<anonymous> (SavedChecklistsScreen.kt:174)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(z ? R.string.checklist_update : R.string.checklist_reuse, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(132346268, true, new AnonymousClass2(mutableState, z), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1524659973, true, new AnonymousClass3(function1, z, (Context) objConsume, checklistRevision, mutableState), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1113301082, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt.ChecklistActionDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1113301082, i4, -1, "com.wangzan101.mika.task.ui.ChecklistActionDialog.<anonymous> (SavedChecklistsScreen.kt:185)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$SavedChecklistsScreenKt.INSTANCE.getLambda$1316394685$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composer2, ((i3 >> 6) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SavedChecklistsScreenKt.ChecklistActionDialog$lambda$77(checklistRevision, z, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ChecklistActionDialog$lambda$74$lambda$73() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChecklistActionDialog$lambda$75(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistActionDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: SavedChecklistsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $text$delegate;
        final /* synthetic */ boolean $update;

        AnonymousClass2(MutableState<String> mutableState, boolean z) {
            this.$text$delegate = mutableState;
            this.$update = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SavedChecklistsScreenKt.ChecklistActionDialog$lambda$76(mutableState, it);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(132346268, i, -1, "com.wangzan101.mika.task.ui.ChecklistActionDialog.<anonymous> (SavedChecklistsScreen.kt:175)");
            }
            String strChecklistActionDialog$lambda$75 = SavedChecklistsScreenKt.ChecklistActionDialog$lambda$75(this.$text$delegate);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "checklist-action-input");
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$text$delegate);
            final MutableState<String> mutableState = this.$text$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistActionDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SavedChecklistsScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            final boolean z = this.$update;
            TextFieldsKt.MikaTextField(strChecklistActionDialog$lambda$75, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(710556242, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt.ChecklistActionDialog.2.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    if ((i2 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(710556242, i2, -1, "com.wangzan101.mika.task.ui.ChecklistActionDialog.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:175)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(z ? R.string.checklist_supplement : R.string.checklist_next, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 6, 3, composer, 1573248, 905969664, 262072);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistActionDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: SavedChecklistsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ChecklistRevision $current;
        final /* synthetic */ Function1<String, Unit> $onUse;
        final /* synthetic */ MutableState<String> $text$delegate;
        final /* synthetic */ boolean $update;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super String, Unit> function1, boolean z, Context context, ChecklistRevision checklistRevision, MutableState<String> mutableState) {
            this.$onUse = function1;
            this.$update = z;
            this.$context = context;
            this.$current = checklistRevision;
            this.$text$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1524659973, i, -1, "com.wangzan101.mika.task.ui.ChecklistActionDialog.<anonymous> (SavedChecklistsScreen.kt:178)");
            }
            if (this.$onUse != null) {
                boolean z = !StringsKt.isBlank(SavedChecklistsScreenKt.ChecklistActionDialog$lambda$75(this.$text$delegate));
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "checklist-action-apply");
                composer.startReplaceGroup(-1224400529);
                boolean zChanged = composer.changed(this.$onUse) | composer.changed(this.$update) | composer.changedInstance(this.$context) | composer.changed(this.$current) | composer.changed(this.$text$delegate);
                final Function1<String, Unit> function1 = this.$onUse;
                final boolean z2 = this.$update;
                final Context context = this.$context;
                final ChecklistRevision checklistRevision = this.$current;
                final MutableState<String> mutableState = this.$text$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistActionDialog$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SavedChecklistsScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(function1, z2, context, checklistRevision, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$SavedChecklistsScreenKt.INSTANCE.getLambda$1231872675$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z, Context context, ChecklistRevision checklistRevision, MutableState mutableState) {
            String string = z ? context.getString(R.string.checklist_update_prompt, checklistRevision.getBody(), StringsKt.trim((CharSequence) SavedChecklistsScreenKt.ChecklistActionDialog$lambda$75(mutableState)).toString()) : context.getString(R.string.checklist_reuse_prompt, StringsKt.trim((CharSequence) SavedChecklistsScreenKt.ChecklistActionDialog$lambda$75(mutableState)).toString(), checklistRevision.getTitle(), checklistRevision.getBody());
            Intrinsics.checkNotNull(string);
            function1.invoke(string);
            return Unit.INSTANCE;
        }
    }

    private static final void ChecklistRevisionDialog(final ChecklistRevision checklistRevision, final ChecklistRevision checklistRevision2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2120021205);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(checklistRevision) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(checklistRevision2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2120021205, i2, -1, "com.wangzan101.mika.task.ui.ChecklistRevisionDialog (SavedChecklistsScreen.kt:190)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                ChecklistChanges checklistChanges = checklistRevision2 != null ? SavedChecklistsKt.checklistChanges(checklistRevision2.getBody(), checklistRevision.getBody()) : null;
                composerStartRestartGroup.updateRememberedValue(checklistChanges);
                objRememberedValue2 = checklistChanges;
            }
            composerStartRestartGroup.endReplaceGroup();
            DialogKt.MikaDialog(function0, null, ComposableLambdaKt.rememberComposableLambda(1534568204, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt.ChecklistRevisionDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1534568204, i3, -1, "com.wangzan101.mika.task.ui.ChecklistRevisionDialog.<anonymous> (SavedChecklistsScreen.kt:195)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.checklist_version, new Object[]{Integer.valueOf(checklistRevision.getVersion())}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1710529877, true, new C17762(checklistRevision, (ChecklistChanges) objRememberedValue2, checklistRevision2, mutableState), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-660660662, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt.ChecklistRevisionDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-660660662, i3, -1, "com.wangzan101.mika.task.ui.ChecklistRevisionDialog.<anonymous> (SavedChecklistsScreen.kt:214)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$SavedChecklistsScreenKt.INSTANCE.getLambda$1238763501$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, null, composerStartRestartGroup, ((i2 >> 6) & 14) | 28032, 98);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SavedChecklistsScreenKt.ChecklistRevisionDialog$lambda$83(checklistRevision, checklistRevision2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChecklistRevisionDialog$lambda$79(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChecklistRevisionDialog$lambda$80(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistRevisionDialog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SavedChecklistsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C17762 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ChecklistRevision $before;
        final /* synthetic */ ChecklistChanges $changes;
        final /* synthetic */ ChecklistRevision $current;
        final /* synthetic */ MutableState<Boolean> $showSource$delegate;

        C17762(ChecklistRevision checklistRevision, ChecklistChanges checklistChanges, ChecklistRevision checklistRevision2, MutableState<Boolean> mutableState) {
            this.$current = checklistRevision;
            this.$changes = checklistChanges;
            this.$before = checklistRevision2;
            this.$showSource$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2$lambda$1(MutableState mutableState) {
            SavedChecklistsScreenKt.ChecklistRevisionDialog$lambda$80(mutableState, !SavedChecklistsScreenKt.ChecklistRevisionDialog$lambda$79(mutableState));
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX WARN: Type inference failed for: r9v8, types: [boolean, int] */
        public final void invoke(Composer composer, int i) {
            final MutableState<Boolean> mutableState;
            final ChecklistChanges checklistChanges;
            ?? r9;
            int i2;
            int i3;
            int i4;
            int i5;
            Modifier modifier;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1710529877, i, -1, "com.wangzan101.mika.task.ui.ChecklistRevisionDialog.<anonymous> (SavedChecklistsScreen.kt:197)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            final ChecklistRevision checklistRevision = this.$current;
            ChecklistChanges checklistChanges2 = this.$changes;
            ChecklistRevision checklistRevision2 = this.$before;
            MutableState<Boolean> mutableState2 = this.$showSource$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(checklistRevision.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            TextKt.m2375Text4IGK_g(SavedChecklistsScreenKt.savedTime(checklistRevision.getSavedAt()), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            composer.startReplaceGroup(1459233144);
            if (checklistChanges2 != null) {
                composer.startReplaceGroup(1459233513);
                if (!Intrinsics.areEqual(checklistRevision2 != null ? checklistRevision2.getTitle() : null, checklistRevision.getTitle())) {
                    int i6 = R.string.checklist_previous_title;
                    String title = checklistRevision2 != null ? checklistRevision2.getTitle() : null;
                    if (title == null) {
                        title = "";
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i6, new Object[]{title}, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(1459237922);
                if (r11.getAdded().isEmpty()) {
                    checklistChanges = r11;
                    r9 = 1;
                    i2 = 48;
                    i3 = 54;
                    i4 = 2;
                    i5 = 0;
                    modifier = null;
                } else {
                    i5 = 0;
                    i4 = 2;
                    modifier = null;
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.checklist_added, composer, 0), null, composer, 0, 2);
                    checklistChanges = checklistChanges2;
                    r9 = 1;
                    i3 = 54;
                    i2 = 48;
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(-571720324, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistRevisionDialog$2$1$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i7) {
                            if ((i7 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-571720324, i7, -1, "com.wangzan101.mika.task.ui.ChecklistRevisionDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:202)");
                            }
                            TextKt.m2375Text4IGK_g(CollectionsKt.joinToString$default(checklistChanges.getAdded(), StringUtils.LF, null, null, 0, null, null, 62, null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 48, 1);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(1459243112);
                if (!checklistChanges.getRemoved().isEmpty()) {
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.checklist_removed, composer, i5), modifier, composer, i5, i4);
                    SelectionContainerKt.SelectionContainer(modifier, ComposableLambdaKt.rememberComposableLambda(62578685, r9, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistRevisionDialog$2$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i7) {
                            if ((i7 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(62578685, i7, -1, "com.wangzan101.mika.task.ui.ChecklistRevisionDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:203)");
                            }
                            TextKt.m2375Text4IGK_g(CollectionsKt.joinToString$default(checklistChanges.getRemoved(), StringUtils.LF, null, null, 0, null, null, 62, null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, i3), composer, i2, r9);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(1459248409);
                if (checklistChanges.getReordered()) {
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.checklist_reordered, composer, i5), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                }
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.checklist_content, composer, 0), null, composer, 0, 2);
            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(-2075629198, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistRevisionDialog$2$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i7) {
                    if ((i7 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2075629198, i7, -1, "com.wangzan101.mika.task.ui.ChecklistRevisionDialog.<anonymous>.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:207)");
                    }
                    TextKt.m2375Text4IGK_g(checklistRevision.getBody(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 48, 1);
            final ChecklistSource source = checklistRevision.getSource();
            composer.startReplaceGroup(1459256500);
            if (source != null) {
                composer.startReplaceGroup(5004770);
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState2;
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistRevisionDialog$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SavedChecklistsScreenKt.C17762.invoke$lambda$4$lambda$3$lambda$2$lambda$1(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                } else {
                    mutableState = mutableState2;
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$SavedChecklistsScreenKt.INSTANCE.getLambda$1594003525$app_release(), composer, 805306374, 510);
                composer.startReplaceGroup(1459261101);
                if (SavedChecklistsScreenKt.ChecklistRevisionDialog$lambda$79(mutableState)) {
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(-494957020, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistRevisionDialog$2$1$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i7) {
                            if ((i7 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-494957020, i7, -1, "com.wangzan101.mika.task.ui.ChecklistRevisionDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:210)");
                            }
                            TextKt.m2375Text4IGK_g(source.getText(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 48, 1);
                }
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String savedTime(long j) {
        String str = DateFormat.getDateTimeInstance(3, 3).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String checklistError(ChecklistError checklistError, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(-609760995);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-609760995, i, -1, "com.wangzan101.mika.task.ui.checklistError (SavedChecklistsScreen.kt:219)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[checklistError.ordinal()]) {
            case 1:
                i2 = R.string.checklist_blank;
                break;
            case 2:
                i2 = R.string.checklist_too_long;
                break;
            case 3:
                i2 = R.string.checklist_full;
                break;
            case 4:
                i2 = R.string.checklist_read_failed;
                break;
            case 5:
                i2 = R.string.recommendations_save_failed;
                break;
            case 6:
            case 7:
                i2 = R.string.checklist_changed;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SavedChecklist> SavedChecklistsScreen$lambda$0(State<? extends List<SavedChecklist>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SavedChecklistsScreen$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SavedChecklistsScreen$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SavedChecklistsScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SavedChecklistsScreen$lambda$13(MutableState<ChecklistEdit> mutableState, ChecklistEdit checklistEdit) {
        mutableState.setValue(checklistEdit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SavedChecklistsScreen$lambda$16(MutableState<SavedChecklist> mutableState, SavedChecklist savedChecklist) {
        mutableState.setValue(savedChecklist);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SavedChecklistsScreen$lambda$19(MutableState<ChecklistError> mutableState, ChecklistError checklistError) {
        mutableState.setValue(checklistError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SavedChecklistsScreen$lambda$26(MutableState<Pair<ChecklistRevision, ChecklistRevision>> mutableState, Pair<ChecklistRevision, ChecklistRevision> pair) {
        mutableState.setValue(pair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SavedChecklistsScreen$lambda$29(MutableState<Pair<ChecklistRevision, Boolean>> mutableState, Pair<ChecklistRevision, Boolean> pair) {
        mutableState.setValue(pair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChecklistEditor$lambda$59(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChecklistEditor$lambda$63(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChecklistEditor$lambda$66(MutableState<ChecklistError> mutableState, ChecklistError checklistError) {
        mutableState.setValue(checklistError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChecklistActionDialog$lambda$76(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
