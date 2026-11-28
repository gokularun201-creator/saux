package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatPlusSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatPlusSheetKt$ChatPlusSheet$1$1$1$1$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ AttachLaunchers $attach;
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ Function0<Unit> $onTeach;
    final /* synthetic */ MutableState<PlusView> $view$delegate;

    ChatPlusSheetKt$ChatPlusSheet$1$1$1$1$1$2(Function0<Unit> function0, AttachLaunchers attachLaunchers, MutableState<PlusView> mutableState, MikaColors mikaColors) {
        this.$onTeach = function0;
        this.$attach = attachLaunchers;
        this.$view$delegate = mutableState;
        this.$c = mikaColors;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(MutableState mutableState) {
        ChatPlusSheetKt.ChatPlusSheet$lambda$2(mutableState, PlusView.Skills);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(MutableState mutableState) {
        ChatPlusSheetKt.ChatPlusSheet$lambda$2(mutableState, PlusView.Tasks);
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope MikaCard, Composer composer, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(MikaCard, "$this$MikaCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1273716670, i, -1, "com.wangzan101.mika.chat.ui.ChatPlusSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatPlusSheet.kt:168)");
        }
        Function0<Unit> function0 = this.$onTeach;
        composer.startReplaceGroup(23962453);
        if (function0 == null) {
            z = true;
        } else {
            ChatPlusSheetKt.PlusRow(MikaIcons.INSTANCE.getHand(), StringResources_androidKt.stringResource(R.string.teach_menu, composer, 0), StringResources_androidKt.stringResource(R.string.plus_sub_teach, composer, 0), true, function0, "plus-teach", null, composer, 199686, 64);
            Unit unit = Unit.INSTANCE;
            z = false;
        }
        composer.endReplaceGroup();
        ImageVector book = MikaIcons.INSTANCE.getBook();
        String strStringResource = StringResources_androidKt.stringResource(R.string.memory_skills, composer, 0);
        composer.startReplaceGroup(5004770);
        final MutableState<PlusView> mutableState = this.$view$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatPlusSheetKt$ChatPlusSheet$1$1$1$1$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatPlusSheetKt$ChatPlusSheet$1$1$1$1$1$2.invoke$lambda$2$lambda$1(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ChatPlusSheetKt.PlusRow(book, strStringResource, null, z, (Function0) objRememberedValue, "plus-skills", ComposableSingletons$ChatPlusSheetKt.INSTANCE.getLambda$345256841$app_release(), composer, 1794438, 0);
        ImageVector star = MikaIcons.INSTANCE.getStar();
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.plus_reuse, composer, 0);
        composer.startReplaceGroup(5004770);
        final MutableState<PlusView> mutableState2 = this.$view$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatPlusSheetKt$ChatPlusSheet$1$1$1$1$1$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatPlusSheetKt$ChatPlusSheet$1$1$1$1$1$2.invoke$lambda$4$lambda$3(mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function0 function1 = (Function0) objRememberedValue2;
        composer.endReplaceGroup();
        final MikaColors mikaColors = this.$c;
        ChatPlusSheetKt.PlusRow(star, strStringResource2, null, false, function1, "plus-reuse", ComposableLambdaKt.rememberComposableLambda(-1036884288, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ChatPlusSheetKt$ChatPlusSheet$1$1$1$1$1$2.4
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                invoke(rowScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope PlusRow, Composer composer2, int i2) {
                Intrinsics.checkNotNullParameter(PlusRow, "$this$PlusRow");
                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1036884288, i2, -1, "com.wangzan101.mika.chat.ui.ChatPlusSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatPlusSheet.kt:178)");
                }
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.plus_reuse_hint, composer2, 0), (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 0, 1572864, 65530);
                RowsKt.RowChevron(composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, composer, 54), composer, 1794438, 8);
        Function0<Unit> deviceFiles = this.$attach.getDeviceFiles();
        if (deviceFiles != null) {
            ChatPlusSheetKt.PlusRow(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.device_browser_title, composer, 0), null, false, deviceFiles, null, ComposableSingletons$ChatPlusSheetKt.INSTANCE.m7400getLambda$1235046733$app_release(), composer, 1573254, 40);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
