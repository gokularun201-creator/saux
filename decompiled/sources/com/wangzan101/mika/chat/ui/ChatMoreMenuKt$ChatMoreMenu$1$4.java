package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMoreMenu.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatMoreMenuKt$ChatMoreMenu$1$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $canSwitch;
    final /* synthetic */ Function0<Unit> $onCallSettings;
    final /* synthetic */ Function0<Unit> $onNew;
    final /* synthetic */ Function0<Unit> $onRecords;
    final /* synthetic */ Function0<Unit> $onTasks;
    final /* synthetic */ MutableState<Boolean> $open$delegate;

    ChatMoreMenuKt$ChatMoreMenu$1$4(boolean z, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, MutableState<Boolean> mutableState) {
        this.$canSwitch = z;
        this.$onNew = function0;
        this.$onRecords = function1;
        this.$onTasks = function2;
        this.$onCallSettings = function3;
        this.$open$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function0 function0, MutableState mutableState) {
        ChatMoreMenuKt.ChatMoreMenu$lambda$2(mutableState, false);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function0 function0, MutableState mutableState) {
        ChatMoreMenuKt.ChatMoreMenu$lambda$2(mutableState, false);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(Function0 function0, MutableState mutableState) {
        ChatMoreMenuKt.ChatMoreMenu$lambda$2(mutableState, false);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(Function0 function0, MutableState mutableState) {
        ChatMoreMenuKt.ChatMoreMenu$lambda$2(mutableState, false);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope DropdownMenu, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(110020748, i, -1, "com.wangzan101.mika.chat.ui.ChatMoreMenu.<anonymous>.<anonymous> (ChatMoreMenu.kt:71)");
        }
        int i2 = R.string.chat_new;
        ImageVector imageVector = MikaIcons.INSTANCE.getNew();
        boolean z = this.$canSwitch;
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$onNew);
        final Function0<Unit> function0 = this.$onNew;
        final MutableState<Boolean> mutableState = this.$open$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatMoreMenuKt$ChatMoreMenu$1$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatMoreMenuKt$ChatMoreMenu$1$4.invoke$lambda$1$lambda$0(function0, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ChatMoreMenuKt.MenuRow(i2, imageVector, "chat-menu-new", z, (Function0) objRememberedValue, composer, 432, 0);
        int i3 = R.string.voicecall_records;
        ImageVector clock = MikaIcons.INSTANCE.getClock();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged2 = composer.changed(this.$onRecords);
        final Function0<Unit> function1 = this.$onRecords;
        final MutableState<Boolean> mutableState2 = this.$open$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatMoreMenuKt$ChatMoreMenu$1$4$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatMoreMenuKt$ChatMoreMenu$1$4.invoke$lambda$3$lambda$2(function1, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ChatMoreMenuKt.MenuRow(i3, clock, "chat-menu-records", false, (Function0) objRememberedValue2, composer, 432, 8);
        int i4 = R.string.chat_menu_tasks;
        ImageVector listChecks = MikaIcons.INSTANCE.getListChecks();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged3 = composer.changed(this.$onTasks);
        final Function0<Unit> function2 = this.$onTasks;
        final MutableState<Boolean> mutableState3 = this.$open$delegate;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatMoreMenuKt$ChatMoreMenu$1$4$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatMoreMenuKt$ChatMoreMenu$1$4.invoke$lambda$5$lambda$4(function2, mutableState3);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        ChatMoreMenuKt.MenuRow(i4, listChecks, "chat-menu-tasks", false, (Function0) objRememberedValue3, composer, 432, 8);
        int i5 = R.string.voicecall_settings;
        ImageVector handset = MikaIcons.INSTANCE.getHandset();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged4 = composer.changed(this.$onCallSettings);
        final Function0<Unit> function3 = this.$onCallSettings;
        final MutableState<Boolean> mutableState4 = this.$open$delegate;
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatMoreMenuKt$ChatMoreMenu$1$4$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatMoreMenuKt$ChatMoreMenu$1$4.invoke$lambda$7$lambda$6(function3, mutableState4);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        ChatMoreMenuKt.MenuRow(i5, handset, "chat-menu-call-settings", false, (Function0) objRememberedValue4, composer, 432, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
