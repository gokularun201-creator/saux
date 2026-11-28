package com.wangzan101.mika.mcp.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpCustomServerScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $advanced$delegate;
    final /* synthetic */ MutableState<String> $budget$delegate;
    final /* synthetic */ MutableState<String> $preview$delegate;
    final /* synthetic */ MutableState<String> $timeout$delegate;

    McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$4(MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4) {
        this.$advanced$delegate = mutableState;
        this.$timeout$delegate = mutableState2;
        this.$preview$delegate = mutableState3;
        this.$budget$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        McpCustomServerScreenKt.McpCustomServerScreen$lambda$33(mutableState, !McpCustomServerScreenKt.McpCustomServerScreen$lambda$32(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-6531468, i, -1, "com.wangzan101.mika.mcp.ui.McpCustomServerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpCustomServerScreen.kt:200)");
        }
        ImageVector gear = MikaIcons.INSTANCE.getGear();
        String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_custom_advanced, composer, 0);
        composer.startReplaceGroup(5004770);
        final MutableState<Boolean> mutableState = this.$advanced$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$4.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(gear, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$McpCustomServerScreenKt.INSTANCE.getLambda$1870002325$app_release(), composer, 805309446, 3072, 7668);
        if (McpCustomServerScreenKt.McpCustomServerScreen$lambda$32(this.$advanced$delegate)) {
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_custom_timeout, composer, 0);
            String strMcpCustomServerScreen$lambda$35 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$35(this.$timeout$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<String> mutableState2 = this.$timeout$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$4.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            McpCustomServerScreenKt.NumberField(strStringResource2, strMcpCustomServerScreen$lambda$35, (Function1) objRememberedValue2, composer, 384);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.mcp_custom_preview, composer, 0);
            String strMcpCustomServerScreen$lambda$38 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$38(this.$preview$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<String> mutableState3 = this.$preview$delegate;
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$4$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$4.invoke$lambda$5$lambda$4(mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            McpCustomServerScreenKt.NumberField(strStringResource3, strMcpCustomServerScreen$lambda$38, (Function1) objRememberedValue3, composer, 384);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.mcp_custom_budget, composer, 0);
            String strMcpCustomServerScreen$lambda$41 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$41(this.$budget$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<String> mutableState4 = this.$budget$delegate;
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$4$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$4.invoke$lambda$7$lambda$6(mutableState4, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            McpCustomServerScreenKt.NumberField(strStringResource4, strMcpCustomServerScreen$lambda$41, (Function1) objRememberedValue4, composer, 384);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
