package com.wangzan101.mika.mcp.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpCustomServerScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $allowlist$delegate;
    final /* synthetic */ MutableState<Boolean> $trustAnnotations$delegate;

    McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$3(MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
        this.$allowlist$delegate = mutableState;
        this.$trustAnnotations$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, boolean z) {
        McpCustomServerScreenKt.McpCustomServerScreen$lambda$14(mutableState, z);
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2127879283, i, -1, "com.wangzan101.mika.mcp.ui.McpCustomServerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpCustomServerScreen.kt:191)");
        }
        String strMcpCustomServerScreen$lambda$25 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$25(this.$allowlist$delegate);
        Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
        composer.startReplaceGroup(5004770);
        final MutableState<String> mutableState = this.$allowlist$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$3.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        TextFieldsKt.MikaTextField(strMcpCustomServerScreen$lambda$25, (Function1<? super String, Unit>) objRememberedValue, modifierM684paddingVpY3zN4, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$McpCustomServerScreenKt.INSTANCE.getLambda$675769257$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 917432);
        String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_servers_trust_annotations, composer, 0);
        boolean zMcpCustomServerScreen$lambda$13 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$13(this.$trustAnnotations$delegate);
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState2 = this.$trustAnnotations$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$3.invoke$lambda$3$lambda$2(mutableState2, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        McpCustomServerScreenKt.ToggleRow(strStringResource, zMcpCustomServerScreen$lambda$13, (Function1) objRememberedValue2, composer, 384);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
