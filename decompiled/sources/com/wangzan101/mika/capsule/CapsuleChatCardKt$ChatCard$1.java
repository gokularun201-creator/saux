package com.wangzan101.mika.capsule;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.chat.ui.ScreenCopy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CapsuleChatCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CapsuleChatCardKt$ChatCard$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ CardActions $actions;
    final /* synthetic */ CardView.Chat $card;
    final /* synthetic */ Function3<Long, Composer, Integer, String> $elapsed;
    final /* synthetic */ Modifier $handle;
    final /* synthetic */ Function2<Composer, Integer, Unit> $input;
    final /* synthetic */ Function0<Unit> $onQueued;
    final /* synthetic */ int $queuedCount;
    final /* synthetic */ CardRun $r;
    final /* synthetic */ ChatThread $thread;

    /* JADX WARN: Multi-variable type inference failed */
    CapsuleChatCardKt$ChatCard$1(CardRun cardRun, CardView.Chat chat, CardActions cardActions, Modifier modifier, ChatThread chatThread, Function3<? super Long, ? super Composer, ? super Integer, String> function3, int i, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Unit> function2) {
        this.$r = cardRun;
        this.$card = chat;
        this.$actions = cardActions;
        this.$handle = modifier;
        this.$thread = chatThread;
        this.$elapsed = function3;
        this.$queuedCount = i;
        this.$onQueued = function0;
        this.$input = function2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4(CardActions cardActions, String str) {
        cardActions.openMika(str);
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope CardFrame, Composer composer, int i) {
        int i2;
        String goal;
        Intrinsics.checkNotNullParameter(CardFrame, "$this$CardFrame");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(CardFrame) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(955381511, i2, -1, "com.wangzan101.mika.capsule.ChatCard.<anonymous> (CapsuleChatCard.kt:75)");
        }
        if (this.$r == null) {
            composer.startReplaceGroup(-1001368440);
            CapsuleCardFramesKt.IdleHeader(this.$card, this.$actions, this.$handle, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1001366747);
            ScreenCopy screenCopy = ScreenCopy.INSTANCE;
            ChatThread chatThread = this.$thread;
            if (chatThread == null || (goal = chatThread.getTitle()) == null) {
                goal = this.$r.getRun().getGoal();
            }
            String strPlain = screenCopy.plain(goal);
            if (StringsKt.isBlank(strPlain)) {
                strPlain = "Saux";
            }
            CapsuleCardFramesKt.Header(strPlain, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{CapsuleCards.INSTANCE.status(this.$r.getKind()), this.$elapsed.invoke(this.$r.getStartedAt(), composer, 0)}), " · ", null, null, 0, null, null, 62, null), this.$actions, this.$handle, composer, 0);
            composer.endReplaceGroup();
        }
        Pair pair = null;
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(CardFrame, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 1.0f, false, 2, null), 0.0f, 1, null);
        ChatThread chatThread2 = this.$thread;
        CardView.Chat chat = this.$card;
        CardActions cardActions = this.$actions;
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        composer.startReplaceGroup(413444442);
        if (chatThread2 != null) {
            composer.startMovableGroup(413445062, chat.getTarget());
            CapsuleChatCardKt.ThreadList(chatThread2, chat.getConversationId(), cardActions, null, composer, 0, 8);
            composer.endMovableGroup();
        }
        composer.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.startReplaceGroup(-1001352226);
        if (this.$r != null) {
            CapsuleCardFramesKt.Pinned(this.$card.getContent(), this.$r.getRun().getKey(), this.$actions, composer, 0);
        }
        composer.endReplaceGroup();
        CapsuleInputRowKt.QueuedLine(this.$queuedCount, this.$onQueued, composer, 0);
        composer.startReplaceGroup(-1001348828);
        if (this.$r == null) {
            Object obj = this.$actions;
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance = composer.changedInstance(obj);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (KFunction) new CapsuleChatCardKt$ChatCard$1$3$1(obj);
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Function0 function0 = (Function0) ((KFunction) objRememberedValue);
            Object obj2 = this.$actions;
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance2 = composer.changedInstance(obj2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = (KFunction) new CapsuleChatCardKt$ChatCard$1$4$1(obj2);
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            CapsuleChatCardKt.TeachShelf(function0, (Function0) ((KFunction) objRememberedValue2), composer, 0);
        }
        composer.endReplaceGroup();
        this.$input.invoke(composer, 0);
        CardActions cardActions2 = this.$actions;
        final String target = this.$card.getTarget();
        composer.startReplaceGroup(-1001344986);
        if (target != null) {
            final CardActions cardActions3 = this.$actions;
            String back_to_mika = CardCopy.INSTANCE.getBACK_TO_MIKA();
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance3 = composer.changedInstance(cardActions3) | composer.changed(target);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleChatCardKt$ChatCard$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CapsuleChatCardKt$ChatCard$1.invoke$lambda$6$lambda$5$lambda$4(cardActions3, target);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            pair = TuplesKt.to(back_to_mika, (Function0) objRememberedValue3);
        }
        composer.endReplaceGroup();
        CapsuleChatCardKt.FooterLinks(cardActions2, pair, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
