package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.settings.Problem;
import com.wangzan101.mika.settings.ui.StatusCopy;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$26$1$3$1$6$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ Function0<Unit> $openSettings;
    final /* synthetic */ List<Problem> $problems;
    final /* synthetic */ ChatViewModel $vm;

    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$26$1$3$1$6$1(List<? extends Problem> list, ChatViewModel chatViewModel, Function0<Unit> function0) {
        this.$problems = list;
        this.$vm = chatViewModel;
        this.$openSettings = function0;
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
            ComposerKt.traceEventStart(-1981391898, i, -1, "com.wangzan101.mika.chat.ui.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:462)");
        }
        String strStringResource = StringResources_androidKt.stringResource(R.string.chat_cannot_start, composer, 0);
        int i2 = R.string.chat_missing;
        List<Problem> list = this.$problems;
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.list_sep, composer, 0);
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$1$3$1$6$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatScreenKt$ChatScreen$26$1$3$1$6$1.invoke$lambda$1$lambda$0((Problem) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ChatCardsKt.NeedCard(strStringResource, StringResources_androidKt.stringResource(i2, new Object[]{CollectionsKt.joinToString$default(list, strStringResource2, null, null, 0, null, (Function1) objRememberedValue, 30, null)}, composer, 0), null, null, ComposableLambdaKt.rememberComposableLambda(370124743, true, new AnonymousClass2(this.$vm, this.$openSettings), composer, 54), composer, CpioConstants.C_ISBLK, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$1$3$1$6$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $openSettings;
        final /* synthetic */ ChatViewModel $vm;

        AnonymousClass2(ChatViewModel chatViewModel, Function0<Unit> function0) {
            this.$vm = chatViewModel;
            this.$openSettings = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(ChatViewModel chatViewModel, Function0 function0) {
            chatViewModel.dismissBlocked();
            function0.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope NeedCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(NeedCard, "$this$NeedCard");
            if ((i & 6) == 0) {
                i |= composer.changed(NeedCard) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(370124743, i, -1, "com.wangzan101.mika.chat.ui.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:466)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.ok_got_it, composer, 0);
            ChatViewModel chatViewModel = this.$vm;
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance = composer.changedInstance(chatViewModel);
            ChatScreenKt$ChatScreen$26$1$3$1$6$1$2$1$1 chatScreenKt$ChatScreen$26$1$3$1$6$1$2$1$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance || chatScreenKt$ChatScreen$26$1$3$1$6$1$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                chatScreenKt$ChatScreen$26$1$3$1$6$1$2$1$1RememberedValue = new ChatScreenKt$ChatScreen$26$1$3$1$6$1$2$1$1(chatViewModel);
                composer.updateRememberedValue(chatScreenKt$ChatScreen$26$1$3$1$6$1$2$1$1RememberedValue);
            }
            composer.endReplaceGroup();
            int i2 = i & 14;
            ChatCardsKt.CardButton(NeedCard, strStringResource, false, (Function0) ((KFunction) chatScreenKt$ChatScreen$26$1$3$1$6$1$2$1$1RememberedValue), composer, i2, 2);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.chat_go_settings, composer, 0);
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composer.changedInstance(this.$vm) | composer.changed(this.$openSettings);
            final ChatViewModel chatViewModel2 = this.$vm;
            final Function0<Unit> function0 = this.$openSettings;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$1$3$1$6$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$26$1$3$1$6$1.AnonymousClass2.invoke$lambda$2$lambda$1(chatViewModel2, function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ChatCardsKt.CardButton(NeedCard, strStringResource2, true, (Function0) objRememberedValue, composer, i2 | 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invoke$lambda$1$lambda$0(Problem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StatusCopy.INSTANCE.banner(it).getTitle();
    }
}
