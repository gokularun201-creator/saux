package com.wangzan101.mika.chat.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$36$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ String $example;
    final /* synthetic */ MutableState<String> $pendingExample$delegate;
    final /* synthetic */ ChatViewModel $vm;

    ChatScreenKt$ChatScreen$36$2(ChatViewModel chatViewModel, String str, MutableState<String> mutableState) {
        this.$vm = chatViewModel;
        this.$example = str;
        this.$pendingExample$delegate = mutableState;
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
            ComposerKt.traceEventStart(-1181047051, i, -1, "com.wangzan101.mika.chat.ui.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:871)");
        }
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$vm) | composer.changed(this.$example) | composer.changed(this.$pendingExample$delegate);
        final ChatViewModel chatViewModel = this.$vm;
        final String str = this.$example;
        final MutableState<String> mutableState = this.$pendingExample$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$36$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$36$2.invoke$lambda$1$lambda$0(chatViewModel, str, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "confirm-replace-draft"), false, null, null, null, null, null, null, ComposableSingletons$ChatScreenKt.INSTANCE.getLambda$1352981746$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ChatViewModel chatViewModel, String str, MutableState mutableState) {
        chatViewModel.input(str);
        ChatScreenKt.ChatScreen$lambda$75(mutableState, null);
        return Unit.INSTANCE;
    }
}
