package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.usage.TokenBudgetLimits;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.text.NumberFormat;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: TokenBudgetDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u008d\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"tokenBudgetNumber", "", "value", "", "TokenBudgetDialog", "", TerminalActivity.EXTRA_TITLE, "description", "current", "custom", "onCustom", "Lkotlin/Function1;", "onPick", "onDismiss", "Lkotlin/Function0;", "saveError", "presets", "", "unlimited", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/util/List;ZLandroidx/compose/runtime/Composer;II)V", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TokenBudgetDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TokenBudgetDialog$lambda$0(String str, String str2, Long l, String str3, Function1 function1, Function1 function2, Function0 function0, String str4, List list, boolean z, int i, int i2, Composer composer, int i3) {
        TokenBudgetDialog(str, str2, l, str3, function1, function2, function0, str4, list, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final String tokenBudgetNumber(long j) {
        String str = NumberFormat.getIntegerInstance().format(j);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0127  */
    /* JADX WARN: Code duplicated, block: B:102:0x012d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:111:0x0150  */
    /* JADX WARN: Code duplicated, block: B:113:0x0159  */
    /* JADX WARN: Code duplicated, block: B:120:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0175  */
    /* JADX WARN: Code duplicated, block: B:122:0x0178  */
    /* JADX WARN: Code duplicated, block: B:125:0x017e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0189  */
    /* JADX WARN: Code duplicated, block: B:128:0x018c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0194  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:141:0x0241  */
    /* JADX WARN: Code duplicated, block: B:145:0x0250  */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x010b  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0114  */
    /* JADX WARN: Code duplicated, block: B:97:0x011c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0121  */
    public static final void TokenBudgetDialog(final String title, final String description, final Long l, final String custom, final Function1<? super String, Unit> onCustom, final Function1<? super Long, Unit> onPick, final Function0<Unit> onDismiss, String str, List<Long> list, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        List<Long> list2;
        int i4;
        int i5;
        String str2;
        List<Long> presets;
        boolean z2;
        String str3;
        int i6;
        List<Long> list3;
        Long longOrNull;
        Long l2;
        Composer composer2;
        final String str4;
        final List<Long> list4;
        final boolean z3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(custom, "custom");
        Intrinsics.checkNotNullParameter(onCustom, "onCustom");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(465655078);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(description) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(l) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(custom) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onCustom) ? 16384 : 8192;
        }
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onPick) ? 131072 : 65536;
        }
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 1048576 : 524288;
        }
        int i7 = i2 & 128;
        if (i7 == 0) {
            if ((12582912 & i) == 0) {
                i3 |= composerStartRestartGroup.changed(str) ? 8388608 : 4194304;
            }
            if ((100663296 & i) == 0) {
                if ((i2 & 256) == 0) {
                    list2 = list;
                    int i8 = composerStartRestartGroup.changedInstance(list2) ? 67108864 : 33554432;
                    i3 |= i8;
                } else {
                    list2 = list;
                }
                i3 |= i8;
            } else {
                list2 = list;
            }
            i4 = i2 & 512;
            if (i4 != 0) {
                i3 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i5 = 536870912;
                } else {
                    i5 = 268435456;
                }
                i3 |= i5;
            }
            if ((i3 & 306783379) == 306783378 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i7 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if ((i2 & 256) != 0) {
                        presets = TokenBudgetLimits.INSTANCE.getPRESETS();
                        i3 &= -234881025;
                    } else {
                        presets = list2;
                    }
                    if (i4 != 0) {
                        str3 = str2;
                        i6 = i3;
                        list3 = presets;
                        z2 = true;
                    } else {
                        z2 = z;
                        str3 = str2;
                        i6 = i3;
                        list3 = presets;
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                    }
                    str3 = str;
                    z2 = z;
                    i6 = i3;
                    list3 = list2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(465655078, i6, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog (TokenBudgetDialog.kt:38)");
                }
                longOrNull = StringsKt.toLongOrNull(custom);
                if (longOrNull == null && TokenBudgetLimits.INSTANCE.valid(longOrNull.longValue())) {
                    l2 = longOrNull;
                } else {
                    l2 = null;
                }
                Long l3 = l2;
                composer2 = composerStartRestartGroup;
                DialogKt.MikaDialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(-960064931, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt.TokenBudgetDialog.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i9) {
                        if ((i9 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-960064931, i9, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog.<anonymous> (TokenBudgetDialog.kt:42)");
                        }
                        TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1634131716, true, new AnonymousClass2(description, z2, l, onPick, list3, custom, l3, onCustom, str3), composer2, 54), ComposableLambdaKt.rememberComposableLambda(1986768795, true, new AnonymousClass3(l3, onPick), composer2, 54), ComposableLambdaKt.rememberComposableLambda(1312702010, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt.TokenBudgetDialog.4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i9) {
                        if ((i9 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1312702010, i9, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog.<anonymous> (TokenBudgetDialog.kt:76)");
                        }
                        ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$TokenBudgetDialogKt.INSTANCE.getLambda$508243677$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), null, composer2, ((i6 >> 18) & 14) | 224640, 66);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str4 = str3;
                list4 = list3;
                z3 = z2;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                str4 = str;
                z3 = z;
                composer2 = composerStartRestartGroup;
                list4 = list2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TokenBudgetDialogKt.TokenBudgetDialog$lambda$0(title, description, l, custom, onCustom, onPick, onDismiss, str4, list4, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 12582912;
        if ((100663296 & i) == 0) {
            if ((i2 & 256) == 0) {
                list2 = list;
                if (composerStartRestartGroup.changedInstance(list2)) {
                }
                i3 |= i8;
            } else {
                list2 = list;
            }
            i3 |= i8;
        } else {
            list2 = list;
        }
        i4 = i2 & 512;
        if (i4 != 0) {
            i3 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changed(z)) {
                i5 = 536870912;
            } else {
                i5 = 268435456;
            }
            i3 |= i5;
        }
        if ((i3 & 306783379) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if ((i2 & 256) != 0) {
                    presets = TokenBudgetLimits.INSTANCE.getPRESETS();
                    i3 &= -234881025;
                } else {
                    presets = list2;
                }
                if (i4 != 0) {
                    str3 = str2;
                    i6 = i3;
                    list3 = presets;
                    z2 = true;
                } else {
                    z2 = z;
                    str3 = str2;
                    i6 = i3;
                    list3 = presets;
                }
            } else {
                if (i7 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if ((i2 & 256) != 0) {
                    presets = TokenBudgetLimits.INSTANCE.getPRESETS();
                    i3 &= -234881025;
                } else {
                    presets = list2;
                }
                if (i4 != 0) {
                    str3 = str2;
                    i6 = i3;
                    list3 = presets;
                    z2 = true;
                } else {
                    z2 = z;
                    str3 = str2;
                    i6 = i3;
                    list3 = presets;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(465655078, i6, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog (TokenBudgetDialog.kt:38)");
            }
            longOrNull = StringsKt.toLongOrNull(custom);
            if (longOrNull == null) {
                l2 = null;
            } else {
                l2 = null;
            }
            Long l4 = l2;
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(-960064931, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt.TokenBudgetDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-960064931, i9, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog.<anonymous> (TokenBudgetDialog.kt:42)");
                    }
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1634131716, true, new AnonymousClass2(description, z2, l, onPick, list3, custom, l4, onCustom, str3), composer2, 54), ComposableLambdaKt.rememberComposableLambda(1986768795, true, new AnonymousClass3(l4, onPick), composer2, 54), ComposableLambdaKt.rememberComposableLambda(1312702010, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt.TokenBudgetDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1312702010, i9, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog.<anonymous> (TokenBudgetDialog.kt:76)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$TokenBudgetDialogKt.INSTANCE.getLambda$508243677$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, composer2, ((i6 >> 18) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str4 = str3;
            list4 = list3;
            z3 = z2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if ((i2 & 256) != 0) {
                    presets = TokenBudgetLimits.INSTANCE.getPRESETS();
                    i3 &= -234881025;
                } else {
                    presets = list2;
                }
                if (i4 != 0) {
                    str3 = str2;
                    i6 = i3;
                    list3 = presets;
                    z2 = true;
                } else {
                    z2 = z;
                    str3 = str2;
                    i6 = i3;
                    list3 = presets;
                }
            } else {
                if (i7 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if ((i2 & 256) != 0) {
                    presets = TokenBudgetLimits.INSTANCE.getPRESETS();
                    i3 &= -234881025;
                } else {
                    presets = list2;
                }
                if (i4 != 0) {
                    str3 = str2;
                    i6 = i3;
                    list3 = presets;
                    z2 = true;
                } else {
                    z2 = z;
                    str3 = str2;
                    i6 = i3;
                    list3 = presets;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(465655078, i6, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog (TokenBudgetDialog.kt:38)");
            }
            longOrNull = StringsKt.toLongOrNull(custom);
            if (longOrNull == null) {
                l2 = null;
            } else {
                l2 = null;
            }
            Long l5 = l2;
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(-960064931, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt.TokenBudgetDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-960064931, i9, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog.<anonymous> (TokenBudgetDialog.kt:42)");
                    }
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1634131716, true, new AnonymousClass2(description, z2, l, onPick, list3, custom, l5, onCustom, str3), composer2, 54), ComposableLambdaKt.rememberComposableLambda(1986768795, true, new AnonymousClass3(l5, onPick), composer2, 54), ComposableLambdaKt.rememberComposableLambda(1312702010, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt.TokenBudgetDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1312702010, i9, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog.<anonymous> (TokenBudgetDialog.kt:76)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$TokenBudgetDialogKt.INSTANCE.getLambda$508243677$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, composer2, ((i6 >> 18) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str4 = str3;
            list4 = list3;
            z3 = z2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TokenBudgetDialogKt.TokenBudgetDialog$lambda$0(title, description, l, custom, onCustom, onPick, onDismiss, str4, list4, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt$TokenBudgetDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: TokenBudgetDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Long $current;
        final /* synthetic */ String $custom;
        final /* synthetic */ Long $customValue;
        final /* synthetic */ String $description;
        final /* synthetic */ Function1<String, Unit> $onCustom;
        final /* synthetic */ Function1<Long, Unit> $onPick;
        final /* synthetic */ List<Long> $presets;
        final /* synthetic */ String $saveError;
        final /* synthetic */ boolean $unlimited;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, boolean z, Long l, Function1<? super Long, Unit> function1, List<Long> list, String str2, Long l2, Function1<? super String, Unit> function2, String str3) {
            this.$description = str;
            this.$unlimited = z;
            this.$current = l;
            this.$onPick = function1;
            this.$presets = list;
            this.$custom = str2;
            this.$customValue = l2;
            this.$onCustom = function2;
            this.$saveError = str3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(Function1 function1) {
            function1.invoke(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$4$lambda$3$lambda$2(Function1 function1, long j) {
            function1.invoke(Long.valueOf(j));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Function1<Long, Unit> function1;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1634131716, i, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog.<anonymous> (TokenBudgetDialog.kt:44)");
            }
            String str = this.$description;
            boolean z = this.$unlimited;
            Long l = this.$current;
            final Function1<Long, Unit> function2 = this.$onPick;
            List<Long> list = this.$presets;
            String str2 = this.$custom;
            Long l2 = this.$customValue;
            Function1<String, Unit> function3 = this.$onCustom;
            String str3 = this.$saveError;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f = 8;
            TextKt.m2375Text4IGK_g(str, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f), 7, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            composer.startReplaceGroup(1427164344);
            if (z) {
                String strStringResource = StringResources_androidKt.stringResource(R.string.settings_token_budget_unlimited, composer, 0);
                boolean z2 = l == null;
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(function2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt$TokenBudgetDialog$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TokenBudgetDialogKt.AnonymousClass2.invoke$lambda$6$lambda$1$lambda$0(function2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                function1 = function2;
                RowsKt.RadioRow(strStringResource, z2, (Function0) objRememberedValue, null, true, false, null, null, null, null, null, composer, CpioConstants.C_ISBLK, 0, 2024);
            } else {
                function1 = function2;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(1427171827);
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final long jLongValue = ((Number) obj).longValue();
                String str4 = TokenBudgetDialogKt.tokenBudgetNumber(jLongValue);
                boolean z3 = l != null && l.longValue() == jLongValue;
                composer.startReplaceGroup(-1633490746);
                final Function1<Long, Unit> function4 = function1;
                boolean zChanged2 = composer.changed(function4) | composer.changed(jLongValue);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt$TokenBudgetDialog$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TokenBudgetDialogKt.AnonymousClass2.invoke$lambda$6$lambda$4$lambda$3$lambda$2(function4, jLongValue);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function0 function0 = (Function0) objRememberedValue2;
                composer.endReplaceGroup();
                RowsKt.RadioRow(str4, z3, function0, null, !z && i2 == 0, false, null, null, null, null, null, composer, 0, 0, 2024);
                i2 = i3;
                function1 = function4;
            }
            composer.endReplaceGroup();
            String str5 = str2;
            TextFieldsKt.MikaTextField(str2, (Function1<? super String, Unit>) function3, PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TokenBudgetDialogKt.INSTANCE.getLambda$109444348$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, str5.length() > 0 && l2 == null, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12582912, 909240);
            composer.startReplaceGroup(1427190086);
            if (str5.length() > 0 && l2 == null) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.settings_token_budget_invalid, new Object[]{TokenBudgetDialogKt.tokenBudgetNumber(10000L), TokenBudgetDialogKt.tokenBudgetNumber(TokenBudgetLimits.MAX)}, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(1427203954);
            if (str3 != null) {
                TextKt.m2375Text4IGK_g(str3, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131064);
            }
            composer.endReplaceGroup();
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

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt$TokenBudgetDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: TokenBudgetDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Long $customValue;
        final /* synthetic */ Function1<Long, Unit> $onPick;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Long l, Function1<? super Long, Unit> function1) {
            this.$customValue = l;
            this.$onPick = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Long l, Function1 function1) {
            if (l != null) {
                function1.invoke(l);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1986768795, i, -1, "com.wangzan101.mika.settings.ui.TokenBudgetDialog.<anonymous> (TokenBudgetDialog.kt:72)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$customValue) | composer.changed(this.$onPick);
            final Long l = this.$customValue;
            final Function1<Long, Unit> function1 = this.$onPick;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.TokenBudgetDialogKt$TokenBudgetDialog$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TokenBudgetDialogKt.AnonymousClass3.invoke$lambda$1$lambda$0(l, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            ButtonKt.TextButton(function0, null, this.$customValue != null, null, null, null, null, null, null, ComposableSingletons$TokenBudgetDialogKt.INSTANCE.getLambda$1182310462$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }
}
