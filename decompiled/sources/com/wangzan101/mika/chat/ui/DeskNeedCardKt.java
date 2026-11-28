package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.frontdesk.ActionKind;
import com.wangzan101.mika.core.frontdesk.DeskNeed;
import com.wangzan101.mika.core.frontdesk.DeskTaskView;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: DeskNeedCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u008f\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t26\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u000b2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001aG\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002"}, d2 = {"deskNeedRows", "", "Landroidx/compose/foundation/lazy/LazyListScope;", "tasks", "", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "highlightKey", "", "reduceMotion", "", TaskService.EXTRA_ANSWER, "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "taskId", "words", "cancel", "Lkotlin/Function1;", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "DeskNeedCard", "view", "key", "onAnswer", "onCancel", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/chat/ui/ChatViewModel;Landroidx/compose/runtime/Composer;I)V", "app_release", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "stage", "Lcom/wangzan101/mika/takeover/Takeover$Stage;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeskNeedCardKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeskNeedCard$lambda$10(DeskTaskView deskTaskView, String str, Function1 function1, Function0 function0, ChatViewModel chatViewModel, int i, Composer composer, int i2) {
        DeskNeedCard(deskTaskView, str, function1, function0, chatViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeskNeedCard$lambda$13(DeskTaskView deskTaskView, String str, Function1 function1, Function0 function0, ChatViewModel chatViewModel, int i, Composer composer, int i2) {
        DeskNeedCard(deskTaskView, str, function1, function0, chatViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeskNeedCard$lambda$2(DeskTaskView deskTaskView, String str, Function1 function1, Function0 function0, ChatViewModel chatViewModel, int i, Composer composer, int i2) {
        DeskNeedCard(deskTaskView, str, function1, function0, chatViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void deskNeedRows(LazyListScope lazyListScope, List<DeskTaskView> tasks, final String str, final boolean z, final Function2<? super String, ? super String, Unit> answer, final Function1<? super String, Unit> cancel, final ChatViewModel vm) {
        Intrinsics.checkNotNullParameter(lazyListScope, "<this>");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(vm, "vm");
        ArrayList<DeskTaskView> arrayList = new ArrayList();
        for (Object obj : tasks) {
            if (((DeskTaskView) obj).getNeed() != null) {
                arrayList.add(obj);
            }
        }
        for (final DeskTaskView deskTaskView : arrayList) {
            final String strNeedCardKey = ChatRowsKt.needCardKey(deskTaskView.getTaskId());
            LazyListScope.item$default(lazyListScope, strNeedCardKey, null, ComposableLambdaKt.composableLambdaInstance(37831591, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DeskNeedCardKt$deskNeedRows$2$1

                /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskNeedCardKt$deskNeedRows$2$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: DeskNeedCard.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ Function2<String, String, Unit> $answer;
                    final /* synthetic */ Function1<String, Unit> $cancel;
                    final /* synthetic */ String $key;
                    final /* synthetic */ DeskTaskView $view;
                    final /* synthetic */ ChatViewModel $vm;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(DeskTaskView deskTaskView, String str, Function2<? super String, ? super String, Unit> function2, Function1<? super String, Unit> function1, ChatViewModel chatViewModel) {
                        this.$view = deskTaskView;
                        this.$key = str;
                        this.$answer = function2;
                        this.$cancel = function1;
                        this.$vm = chatViewModel;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Function2 function2, DeskTaskView deskTaskView, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        function2.invoke(deskTaskView.getTaskId(), it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(Function1 function1, DeskTaskView deskTaskView) {
                        function1.invoke(deskTaskView.getTaskId());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(142919520, i, -1, "com.wangzan101.mika.chat.ui.deskNeedRows.<anonymous>.<anonymous>.<anonymous> (DeskNeedCard.kt:35)");
                        }
                        DeskTaskView deskTaskView = this.$view;
                        String str = this.$key;
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(this.$answer) | composer.changedInstance(this.$view);
                        final Function2<String, String, Unit> function2 = this.$answer;
                        final DeskTaskView deskTaskView2 = this.$view;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x004b: CONSTRUCTOR (r5v1 'objRememberedValue' java.lang.Object) = 
                                  (r1v3 'function2' kotlin.jvm.functions.Function2<java.lang.String, java.lang.String, kotlin.Unit> A[DONT_INLINE])
                                  (r2v0 'deskTaskView2' com.wangzan101.mika.core.frontdesk.DeskTaskView A[DONT_INLINE])
                                 A[MD:(kotlin.jvm.functions.Function2, com.wangzan101.mika.core.frontdesk.DeskTaskView):void (m)] (LINE:36) call: com.wangzan101.mika.chat.ui.DeskNeedCardKt$deskNeedRows$2$1$1$$ExternalSyntheticLambda0.<init>(kotlin.jvm.functions.Function2, com.wangzan101.mika.core.frontdesk.DeskTaskView):void type: CONSTRUCTOR in method: com.wangzan101.mika.chat.ui.DeskNeedCardKt$deskNeedRows$2$1.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes3.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.wangzan101.mika.chat.ui.DeskNeedCardKt$deskNeedRows$2$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 25 more
                                */
                            /*
                                this = this;
                                r0 = r12 & 3
                                r1 = 2
                                if (r0 != r1) goto L11
                                boolean r0 = r11.getSkipping()
                                if (r0 != 0) goto Lc
                                goto L11
                            Lc:
                                r11.skipToGroupEnd()
                                goto L96
                            L11:
                                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                if (r0 == 0) goto L20
                                r0 = -1
                                java.lang.String r1 = "com.wangzan101.mika.chat.ui.deskNeedRows.<anonymous>.<anonymous>.<anonymous> (DeskNeedCard.kt:35)"
                                r2 = 142919520(0x884c760, float:7.991334E-34)
                                androidx.compose.runtime.ComposerKt.traceEventStart(r2, r12, r0, r1)
                            L20:
                                com.wangzan101.mika.core.frontdesk.DeskTaskView r3 = r10.$view
                                java.lang.String r4 = r10.$key
                                r12 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
                                r11.startReplaceGroup(r12)
                                kotlin.jvm.functions.Function2<java.lang.String, java.lang.String, kotlin.Unit> r0 = r10.$answer
                                boolean r0 = r11.changed(r0)
                                com.wangzan101.mika.core.frontdesk.DeskTaskView r1 = r10.$view
                                boolean r1 = r11.changedInstance(r1)
                                r0 = r0 | r1
                                kotlin.jvm.functions.Function2<java.lang.String, java.lang.String, kotlin.Unit> r1 = r10.$answer
                                com.wangzan101.mika.core.frontdesk.DeskTaskView r2 = r10.$view
                                java.lang.Object r5 = r11.rememberedValue()
                                if (r0 != 0) goto L49
                                androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.INSTANCE
                                java.lang.Object r0 = r0.getEmpty()
                                if (r5 != r0) goto L51
                            L49:
                                com.wangzan101.mika.chat.ui.DeskNeedCardKt$deskNeedRows$2$1$1$$ExternalSyntheticLambda0 r5 = new com.wangzan101.mika.chat.ui.DeskNeedCardKt$deskNeedRows$2$1$1$$ExternalSyntheticLambda0
                                r5.<init>(r1, r2)
                                r11.updateRememberedValue(r5)
                            L51:
                                kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                                r11.endReplaceGroup()
                                r11.startReplaceGroup(r12)
                                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r12 = r10.$cancel
                                boolean r12 = r11.changed(r12)
                                com.wangzan101.mika.core.frontdesk.DeskTaskView r0 = r10.$view
                                boolean r0 = r11.changedInstance(r0)
                                r12 = r12 | r0
                                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r10.$cancel
                                com.wangzan101.mika.core.frontdesk.DeskTaskView r1 = r10.$view
                                java.lang.Object r2 = r11.rememberedValue()
                                if (r12 != 0) goto L78
                                androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.INSTANCE
                                java.lang.Object r12 = r12.getEmpty()
                                if (r2 != r12) goto L80
                            L78:
                                com.wangzan101.mika.chat.ui.DeskNeedCardKt$deskNeedRows$2$1$1$$ExternalSyntheticLambda1 r2 = new com.wangzan101.mika.chat.ui.DeskNeedCardKt$deskNeedRows$2$1$1$$ExternalSyntheticLambda1
                                r2.<init>(r0, r1)
                                r11.updateRememberedValue(r2)
                            L80:
                                r6 = r2
                                kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
                                r11.endReplaceGroup()
                                com.wangzan101.mika.chat.ui.ChatViewModel r7 = r10.$vm
                                r9 = 0
                                r8 = r11
                                com.wangzan101.mika.chat.ui.DeskNeedCardKt.access$DeskNeedCard(r3, r4, r5, r6, r7, r8, r9)
                                boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                if (r10 == 0) goto L96
                                androidx.compose.runtime.ComposerKt.traceEventEnd()
                            L96:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.DeskNeedCardKt$deskNeedRows$2$1.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                        invoke(lazyItemScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope item, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(item, "$this$item");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(37831591, i, -1, "com.wangzan101.mika.chat.ui.deskNeedRows.<anonymous>.<anonymous> (DeskNeedCard.kt:34)");
                        }
                        ChatTurnKt.JumpHighlight(Intrinsics.areEqual(str, strNeedCardKey), z, ComposableLambdaKt.rememberComposableLambda(142919520, true, new AnonymousClass1(deskTaskView, strNeedCardKey, answer, cancel, vm), composer, 54), composer, 384);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r11v23 */
        /* JADX WARN: Type inference failed for: r11v24 */
        /* JADX WARN: Type inference failed for: r11v25, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r11v31 */
        public static final void DeskNeedCard(final DeskTaskView deskTaskView, final String str, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final ChatViewModel chatViewModel, Composer composer, final int i) {
            int i2;
            Integer num;
            int i3;
            Integer numValueOf;
            ComposableLambda composableLambdaRememberComposableLambda;
            ?? r11;
            String strStringResource;
            Composer composerStartRestartGroup = composer.startRestartGroup(-334756688);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changedInstance(deskTaskView) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
            }
            if ((i & CpioConstants.C_ISBLK) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(chatViewModel) ? 16384 : 8192;
            }
            if ((i2 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-334756688, i2, -1, "com.wangzan101.mika.chat.ui.DeskNeedCard (DeskNeedCard.kt:47)");
                }
                DeskNeed need = deskTaskView.getNeed();
                if (need == null) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DeskNeedCardKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return DeskNeedCardKt.DeskNeedCard$lambda$2(deskTaskView, str, function1, function0, chatViewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.startReplaceGroup(421376698);
                if (need.getAction() != null) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = StateFlowKt.MutableStateFlow(TaskState.Idle.INSTANCE);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    MutableStateFlow mutableStateFlow = (MutableStateFlow) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = StateFlowKt.MutableStateFlow(Takeover.Stage.None);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    MutableStateFlow mutableStateFlow2 = (MutableStateFlow) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    String taskId = deskTaskView.getTaskId();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    boolean zChanged = composerStartRestartGroup.changed(taskId);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        StateFlow<TaskState> stateFlowInvoke = chatViewModel.getRunState$app_release().invoke(deskTaskView.getTaskId());
                        objRememberedValue3 = stateFlowInvoke == null ? mutableStateFlow : stateFlowInvoke;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    State stateCollectAsState = SnapshotStateKt.collectAsState((StateFlow) objRememberedValue3, null, composerStartRestartGroup, 0, 1);
                    String taskId2 = deskTaskView.getTaskId();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    boolean zChanged2 = composerStartRestartGroup.changed(taskId2);
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        StateFlow<Takeover.Stage> stateFlowInvoke2 = chatViewModel.getRunStage$app_release().invoke(deskTaskView.getTaskId());
                        objRememberedValue4 = stateFlowInvoke2 == null ? mutableStateFlow2 : stateFlowInvoke2;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    num = null;
                    State stateCollectAsState2 = SnapshotStateKt.collectAsState((StateFlow) objRememberedValue4, null, composerStartRestartGroup, 0, 1);
                    ExchangeStatus exchangeStatusNeedStatus$app_release = ChatReduce.INSTANCE.needStatus$app_release(DeskNeedCard$lambda$6(stateCollectAsState), chatViewModel.getAppLabel$app_release());
                    if (exchangeStatusNeedStatus$app_release != null) {
                        if (exchangeStatusNeedStatus$app_release instanceof ExchangeStatus.NeedsConfirmation) {
                            composerStartRestartGroup.startReplaceGroup(178300333);
                            composerStartRestartGroup.endReplaceGroup();
                            strStringResource = null;
                            r11 = 0;
                        } else if (exchangeStatusNeedStatus$app_release instanceof ExchangeStatus.NeedsTakeover) {
                            composerStartRestartGroup.startReplaceGroup(421395463);
                            r11 = 0;
                            strStringResource = StringResources_androidKt.stringResource(R.string.desk_need_takeover, new Object[]{deskTaskView.getTitle()}, composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            r11 = 0;
                            composerStartRestartGroup.startReplaceGroup(421398021);
                            strStringResource = StringResources_androidKt.stringResource(R.string.desk_need_handle, new Object[]{deskTaskView.getTitle()}, composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, str);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r11);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r11);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ChatCardsKt.NeedStatusCard(exchangeStatusNeedStatus$app_release, DeskNeedCard$lambda$8(stateCollectAsState2), chatViewModel.deskNeedOps$app_release(deskTaskView.getTaskId()), strStringResource, composerStartRestartGroup, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DeskNeedCardKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return DeskNeedCardKt.DeskNeedCard$lambda$10(deskTaskView, str, function1, function0, chatViewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                } else {
                    num = null;
                }
                composerStartRestartGroup.endReplaceGroup();
                List<String> options = need.getOptions();
                if (options == null) {
                    options = CollectionsKt.emptyList();
                }
                boolean z = need.getAction() == null;
                if (z && !options.isEmpty()) {
                    i3 = R.string.desk_need_choose;
                } else if (z) {
                    i3 = R.string.desk_need_answer;
                } else {
                    i3 = need.getAction() == ActionKind.Takeover ? R.string.desk_need_takeover : R.string.desk_need_handle;
                }
                if (z && !options.isEmpty()) {
                    numValueOf = Integer.valueOf(R.string.desk_need_choose_foot);
                } else if (z) {
                    numValueOf = Integer.valueOf(R.string.desk_need_answer_foot);
                } else {
                    numValueOf = need.getAction() == ActionKind.Takeover ? Integer.valueOf(R.string.desk_need_takeover_foot) : num;
                }
                String prompt = need.getPrompt();
                if (prompt == null && (prompt = deskTaskView.getLine()) == null) {
                    prompt = "";
                }
                Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, str);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                String strStringResource2 = StringResources_androidKt.stringResource(i3, new Object[]{deskTaskView.getTitle()}, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1613821942);
                if (numValueOf == null) {
                    composableLambdaRememberComposableLambda = null;
                } else {
                    final int iIntValue = numValueOf.intValue();
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1799232882, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DeskNeedCardKt$DeskNeedCard$3$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num2) {
                            invoke(composer2, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i4) {
                            if ((i4 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1799232882, i4, -1, "com.wangzan101.mika.chat.ui.DeskNeedCard.<anonymous>.<anonymous>.<anonymous> (DeskNeedCard.kt:85)");
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(iIntValue, composer2, 0), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 48, 1572864, 65016);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1613812035);
                ComposableLambda composableLambdaRememberComposableLambda2 = (!z || options.isEmpty()) ? null : ComposableLambdaKt.rememberComposableLambda(-2006302119, true, new DeskNeedCardKt$DeskNeedCard$3$2(options, function1), composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1613804599);
                ComposableLambda composableLambdaRememberComposableLambda3 = z ? null : ComposableLambdaKt.rememberComposableLambda(1979020519, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DeskNeedCardKt$DeskNeedCard$3$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num2) {
                        invoke(rowScope, composer2, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope NeedCard, Composer composer2, int i4) {
                        Intrinsics.checkNotNullParameter(NeedCard, "$this$NeedCard");
                        if ((i4 & 6) == 0) {
                            i4 |= composer2.changed(NeedCard) ? 4 : 2;
                        }
                        if ((i4 & 19) == 18 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1979020519, i4, -1, "com.wangzan101.mika.chat.ui.DeskNeedCard.<anonymous>.<anonymous> (DeskNeedCard.kt:95)");
                        }
                        ChatCardsKt.CardButton(NeedCard, StringResources_androidKt.stringResource(R.string.desk_need_stop, composer2, 0), false, function0, composer2, i4 & 14, 2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
                ChatCardsKt.NeedCard(strStringResource2, prompt, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda3, composerStartRestartGroup, 0, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup3 != null) {
                scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DeskNeedCardKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeskNeedCardKt.DeskNeedCard$lambda$13(deskTaskView, str, function1, function0, chatViewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        private static final TaskState DeskNeedCard$lambda$6(State<? extends TaskState> state) {
            return state.getValue();
        }

        private static final Takeover.Stage DeskNeedCard$lambda$8(State<? extends Takeover.Stage> state) {
            return state.getValue();
        }
    }
