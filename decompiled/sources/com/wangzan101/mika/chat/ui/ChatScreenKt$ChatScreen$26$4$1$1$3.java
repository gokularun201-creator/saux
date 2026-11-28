package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.GlassBackdrop;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$26$4$1$1$3 implements Function3<BoxScope, Composer, Integer, Unit> {
    final /* synthetic */ GlassBackdrop $backdrop;
    final /* synthetic */ Function0<Unit> $onVoiceCall;
    final /* synthetic */ Function0<Unit> $openCallSettings;
    final /* synthetic */ MutableState<Boolean> $showRecords$delegate;
    final /* synthetic */ MutableState<Boolean> $showTasks$delegate;
    final /* synthetic */ ChatViewModel $vm;

    ChatScreenKt$ChatScreen$26$4$1$1$3(Function0<Unit> function0, GlassBackdrop glassBackdrop, ChatViewModel chatViewModel, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Function0<Unit> function1) {
        this.$onVoiceCall = function0;
        this.$backdrop = glassBackdrop;
        this.$vm = chatViewModel;
        this.$showRecords$delegate = mutableState;
        this.$showTasks$delegate = mutableState2;
        this.$openCallSettings = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
        invoke(boxScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$1$lambda$0(ChatViewModel chatViewModel) {
        ChatViewModel.newConversation$default(chatViewModel, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState mutableState) {
        ChatScreenKt.ChatScreen$lambda$83(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState mutableState) {
        ChatScreenKt.ChatScreen$lambda$87(mutableState, true);
        return Unit.INSTANCE;
    }

    public final void invoke(BoxScope GlassSurface, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GlassSurface, "$this$GlassSurface");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(506445079, i, -1, "com.wangzan101.mika.chat.ui.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:501)");
        }
        Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(2), 0.0f, 2, null);
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        Function0<Unit> function0 = this.$onVoiceCall;
        GlassBackdrop glassBackdrop = this.$backdrop;
        final ChatViewModel chatViewModel = this.$vm;
        final MutableState<Boolean> mutableState = this.$showRecords$delegate;
        final MutableState<Boolean> mutableState2 = this.$showTasks$delegate;
        Function0<Unit> function1 = this.$openCallSettings;
        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM685paddingVpY3zN4$default);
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
        composer.startReplaceGroup(-1261487594);
        if (function0 != null) {
            ChatMoreMenuKt.TopBarIcon(MikaIcons.INSTANCE.getHandset(), StringResources_androidKt.stringResource(R.string.voicecall_menu, composer, 0), "chat-call", false, false, function0, composer, 390, 24);
        }
        composer.endReplaceGroup();
        boolean zCanSwitch = chatViewModel.canSwitch();
        composer.startReplaceGroup(5004770);
        boolean zChangedInstance = composer.changedInstance(chatViewModel);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$4$1$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$26$4$1$1$3.invoke$lambda$6$lambda$1$lambda$0(chatViewModel);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function2 = (Function0) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(mutableState);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$4$1$1$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$26$4$1$1$3.invoke$lambda$6$lambda$3$lambda$2(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function0 function3 = (Function0) objRememberedValue2;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChanged2 = composer.changed(mutableState2);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$4$1$1$3$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$26$4$1$1$3.invoke$lambda$6$lambda$5$lambda$4(mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        ChatMoreMenuKt.ChatMoreMenu(glassBackdrop, zCanSwitch, function2, function3, (Function0) objRememberedValue3, function1, true, composer, 1572864, 0);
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
