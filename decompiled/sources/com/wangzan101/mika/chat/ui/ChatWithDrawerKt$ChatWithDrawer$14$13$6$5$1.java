package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatWithDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatWithDrawerKt$ChatWithDrawer$14$13$6$5$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Function3<Function0<Unit>, Composer, Integer, Unit> $content;
    final /* synthetic */ ChatDrawerState $drawer;
    final /* synthetic */ boolean $permanent;
    final /* synthetic */ MutableState<Boolean> $preferConversations$delegate;
    final /* synthetic */ boolean $reduceMotion;
    final /* synthetic */ CoroutineScope $scope;

    /* JADX WARN: Multi-variable type inference failed */
    ChatWithDrawerKt$ChatWithDrawer$14$13$6$5$1(Function3<? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function3, MutableState<Boolean> mutableState, boolean z, CoroutineScope coroutineScope, boolean z2, ChatDrawerState chatDrawerState) {
        this.$content = function3;
        this.$preferConversations$delegate = mutableState;
        this.$permanent = z;
        this.$scope = coroutineScope;
        this.$reduceMotion = z2;
        this.$drawer = chatDrawerState;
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
            ComposerKt.traceEventStart(-1712678842, i, -1, "com.wangzan101.mika.chat.ui.ChatWithDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatWithDrawer.kt:587)");
        }
        Function3<Function0<Unit>, Composer, Integer, Unit> function3 = this.$content;
        composer.startReplaceGroup(-1224400529);
        boolean zChanged = composer.changed(this.$preferConversations$delegate) | composer.changed(this.$permanent) | composer.changedInstance(this.$scope) | composer.changed(this.$reduceMotion) | composer.changed(this.$drawer);
        final boolean z = this.$permanent;
        final CoroutineScope coroutineScope = this.$scope;
        final MutableState<Boolean> mutableState = this.$preferConversations$delegate;
        final boolean z2 = this.$reduceMotion;
        final ChatDrawerState chatDrawerState = this.$drawer;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$13$6$5$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatWithDrawerKt$ChatWithDrawer$14$13$6$5$1.invoke$lambda$1$lambda$0(z, coroutineScope, mutableState, z2, chatDrawerState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        function3.invoke((Function0) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(boolean z, CoroutineScope coroutineScope, MutableState mutableState, boolean z2, ChatDrawerState chatDrawerState) {
        ChatWithDrawerKt.AnonymousClass14.invoke$lambda$4(mutableState, true);
        if (!z) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ChatWithDrawerKt$ChatWithDrawer$14$13$6$5$1$1$1$1(z2, chatDrawerState, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
