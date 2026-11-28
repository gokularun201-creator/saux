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
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: McpCustomServerScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $allowLocal$delegate;
    final /* synthetic */ MutableState<String> $command$delegate;
    final /* synthetic */ MutableState<String> $name$delegate;
    final /* synthetic */ MutableState<Boolean> $oauth$delegate;
    final /* synthetic */ MutableState<String> $token$delegate;
    final /* synthetic */ MutableState<String> $transport$delegate;
    final /* synthetic */ List<String> $transportIds;
    final /* synthetic */ List<String> $transportLabels;
    final /* synthetic */ MutableState<String> $url$delegate;

    McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1(List<String> list, List<String> list2, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7) {
        this.$transportLabels = list;
        this.$transportIds = list2;
        this.$name$delegate = mutableState;
        this.$transport$delegate = mutableState2;
        this.$command$delegate = mutableState3;
        this.$url$delegate = mutableState4;
        this.$oauth$delegate = mutableState5;
        this.$token$delegate = mutableState6;
        this.$allowLocal$delegate = mutableState7;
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
    public static final Unit invoke$lambda$3$lambda$2(List list, MutableState mutableState, int i) {
        mutableState.setValue((String) list.get(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, String it) {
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
            ComposerKt.traceEventStart(500413883, i, -1, "com.wangzan101.mika.mcp.ui.McpCustomServerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (McpCustomServerScreen.kt:138)");
        }
        String strMcpCustomServerScreen$lambda$1 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$1(this.$name$delegate);
        float f = 16;
        Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12));
        composer.startReplaceGroup(5004770);
        final MutableState<String> mutableState = this.$name$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        TextFieldsKt.MikaTextField(strMcpCustomServerScreen$lambda$1, (Function1<? super String, Unit>) objRememberedValue, modifierM684paddingVpY3zN4, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$McpCustomServerScreenKt.INSTANCE.getLambda$1777113713$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 917432);
        List<String> list = this.$transportLabels;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.$transportIds.indexOf(McpCustomServerScreenKt.McpCustomServerScreen$lambda$19(this.$transport$delegate)), 0);
        composer.startReplaceGroup(-1633490746);
        final List<String> list2 = this.$transportIds;
        final MutableState<String> mutableState2 = this.$transport$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1.invoke$lambda$3$lambda$2(list2, mutableState2, ((Integer) obj).intValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ControlsKt.SegmentedControl(list, iCoerceAtLeast, (Function1) objRememberedValue2, PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, 2, null), null, composer, 3456, 16);
        if (Intrinsics.areEqual(McpCustomServerScreenKt.McpCustomServerScreen$lambda$19(this.$transport$delegate), "stdio")) {
            composer.startReplaceGroup(-883866);
            String strMcpCustomServerScreen$lambda$22 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$22(this.$command$delegate);
            Modifier modifierM684paddingVpY3zN5 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(8));
            composer.startReplaceGroup(5004770);
            final MutableState<String> mutableState3 = this.$command$delegate;
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1.invoke$lambda$5$lambda$4(mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strMcpCustomServerScreen$lambda$22, (Function1<? super String, Unit>) objRememberedValue3, modifierM684paddingVpY3zN5, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$McpCustomServerScreenKt.INSTANCE.m8050getLambda$174316554$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 917432);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.mcp_servers_stdio_help, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(0), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-417347);
            String strMcpCustomServerScreen$lambda$4 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$4(this.$url$delegate);
            float f2 = 8;
            Modifier modifierM684paddingVpY3zN6 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2));
            composer.startReplaceGroup(5004770);
            final MutableState<String> mutableState4 = this.$url$delegate;
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1.invoke$lambda$7$lambda$6(mutableState4, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strMcpCustomServerScreen$lambda$4, (Function1<? super String, Unit>) objRememberedValue4, modifierM684paddingVpY3zN6, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$McpCustomServerScreenKt.INSTANCE.m8048getLambda$1049502643$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 917432);
            String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_servers_use_oauth, composer, 0);
            boolean zMcpCustomServerScreen$lambda$16 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$16(this.$oauth$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState5 = this.$oauth$delegate;
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1.invoke$lambda$9$lambda$8(mutableState5, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            composer.endReplaceGroup();
            McpCustomServerScreenKt.ToggleRow(strStringResource, zMcpCustomServerScreen$lambda$16, (Function1) objRememberedValue5, composer, 384);
            composer.startReplaceGroup(-138550181);
            if (!McpCustomServerScreenKt.McpCustomServerScreen$lambda$16(this.$oauth$delegate)) {
                String strMcpCustomServerScreen$lambda$7 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$7(this.$token$delegate);
                PasswordVisualTransformation passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, null);
                Modifier modifierM684paddingVpY3zN7 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2));
                composer.startReplaceGroup(5004770);
                final MutableState<String> mutableState6 = this.$token$delegate;
                Object objRememberedValue6 = composer.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1.invoke$lambda$11$lambda$10(mutableState6, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                composer.endReplaceGroup();
                TextFieldsKt.MikaTextField(strMcpCustomServerScreen$lambda$7, (Function1<? super String, Unit>) objRememberedValue6, modifierM684paddingVpY3zN7, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$McpCustomServerScreenKt.INSTANCE.m8051getLambda$719974190$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) passwordVisualTransformation, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 901048);
            }
            composer.endReplaceGroup();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.mcp_servers_allow_local_http, composer, 0);
            boolean zMcpCustomServerScreen$lambda$10 = McpCustomServerScreenKt.McpCustomServerScreen$lambda$10(this.$allowLocal$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState7 = this.$allowLocal$delegate;
            Object objRememberedValue7 = composer.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpCustomServerScreenKt$McpCustomServerScreen$1$1$2$1.invoke$lambda$13$lambda$12(mutableState7, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            composer.endReplaceGroup();
            McpCustomServerScreenKt.ToggleRow(strStringResource2, zMcpCustomServerScreen$lambda$10, (Function1) objRememberedValue7, composer, 384);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(MutableState mutableState, boolean z) {
        McpCustomServerScreenKt.McpCustomServerScreen$lambda$17(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$13$lambda$12(MutableState mutableState, boolean z) {
        McpCustomServerScreenKt.McpCustomServerScreen$lambda$11(mutableState, z);
        return Unit.INSTANCE;
    }
}
