package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.browser.ui.PageAskCopy;
import com.wangzan101.mika.chat.DeleteImpact;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.KeyboardDismissKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaRadius;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: DrawerRows.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a\u0091\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u0014\u001a9\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u0016\u001a7\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u000b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u001bH\u0001¢\u0006\u0002\u0010\u001c\u001a9\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u001bH\u0001¢\u0006\u0002\u0010!\u001aA\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u001bH\u0001¢\u0006\u0002\u0010'¨\u0006(²\u0006\n\u0010)\u001a\u00020*X\u008a\u008e\u0002"}, d2 = {"ConversationEntry", "", "item", "Lcom/wangzan101/mika/chat/ui/DrawerConversation;", "onOpen", "Lkotlin/Function1;", "onActions", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Rect;", "terms", "", "", "selecting", "", UiStates.SELECTED, "onToggleSelect", "showArchivedMark", "showProjectMark", "(Lcom/wangzan101/mika/chat/ui/DrawerConversation;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/util/List;ZZLkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/Composer;II)V", "SelectMark", "(ZLandroidx/compose/runtime/Composer;I)V", "ConversationRowContent", "(Lcom/wangzan101/mika/chat/ui/DrawerConversation;Ljava/util/List;ZZLandroidx/compose/runtime/Composer;II)V", "RenameConversationDialog", TerminalActivity.EXTRA_TITLE, "onSave", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DeleteConversationDialog", "impact", "Lcom/wangzan101/mika/chat/DeleteImpact;", "onConfirm", "(Ljava/lang/String;Lcom/wangzan101/mika/chat/DeleteImpact;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DeleteManyConversationsDialog", "count", "", "runningTasks", "schedules", "(IIILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "value", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DrawerRowsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationEntry$lambda$3(DrawerConversation drawerConversation, Function1 function1, Function2 function2, List list, boolean z, boolean z2, Function1 function3, boolean z3, boolean z4, int i, int i2, Composer composer, int i3) {
        ConversationEntry(drawerConversation, function1, function2, list, z, z2, function3, z3, z4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationRowContent$lambda$12(DrawerConversation drawerConversation, List list, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        ConversationRowContent(drawerConversation, list, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteConversationDialog$lambda$19(String str, DeleteImpact deleteImpact, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        DeleteConversationDialog(str, deleteImpact, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteManyConversationsDialog$lambda$20(int i, int i2, int i3, Function0 function0, Function0 function1, int i4, Composer composer, int i5) {
        DeleteManyConversationsDialog(i, i2, i3, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenameConversationDialog$lambda$18(String str, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        RenameConversationDialog(str, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectMark$lambda$5(boolean z, int i, Composer composer, int i2) {
        SelectMark(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationEntry$lambda$1$lambda$0(DrawerConversation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0128  */
    /* JADX WARN: Code duplicated, block: B:105:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0142  */
    /* JADX WARN: Code duplicated, block: B:107:0x0149  */
    /* JADX WARN: Code duplicated, block: B:110:0x014e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0151  */
    /* JADX WARN: Code duplicated, block: B:113:0x0155  */
    /* JADX WARN: Code duplicated, block: B:114:0x0158  */
    /* JADX WARN: Code duplicated, block: B:117:0x015f  */
    /* JADX WARN: Code duplicated, block: B:119:0x016e  */
    /* JADX WARN: Code duplicated, block: B:121:0x017e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0183  */
    /* JADX WARN: Code duplicated, block: B:125:0x0186  */
    /* JADX WARN: Code duplicated, block: B:127:0x018a  */
    /* JADX WARN: Code duplicated, block: B:128:0x018d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0195  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x01db  */
    /* JADX WARN: Code duplicated, block: B:144:0x022d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0242  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00de  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:91:0x0106  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0111  */
    /* JADX WARN: Code duplicated, block: B:96:0x0117  */
    /* JADX WARN: Code duplicated, block: B:97:0x011a  */
    public static final void ConversationEntry(final DrawerConversation item, final Function1<? super DrawerConversation, Unit> onOpen, final Function2<? super DrawerConversation, ? super Rect, Unit> onActions, List<String> list, boolean z, boolean z2, Function1<? super DrawerConversation, Unit> function1, boolean z3, boolean z4, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z5;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        List<String> listEmptyList;
        boolean z6;
        boolean z7;
        boolean z8;
        Function1<? super DrawerConversation, Unit> function2;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objRememberedValue;
        Composer composer2;
        final List<String> list2;
        final boolean z12;
        final boolean z13;
        final Function1<? super DrawerConversation, Unit> function3;
        final boolean z14;
        final boolean z15;
        Object objRememberedValue2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Intrinsics.checkNotNullParameter(onActions, "onActions");
        Composer composerStartRestartGroup = composer.startRestartGroup(550902718);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(item) : composerStartRestartGroup.changedInstance(item) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onOpen) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onActions) ? 256 : 128;
        }
        int i14 = i2 & 8;
        if (i14 == 0) {
            if ((i & 3072) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(list) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        z5 = z2;
                        if (composerStartRestartGroup.changed(z5)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 128;
                    if (i10 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(z3)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(z4)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                        if (i14 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list;
                        }
                        z6 = false;
                        if (i4 != 0) {
                            z7 = false;
                        } else {
                            z7 = z;
                        }
                        if (i6 != 0) {
                            z8 = false;
                        } else {
                            z8 = z5;
                        }
                        if (i8 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function2 = (Function1) objRememberedValue2;
                        } else {
                            function2 = function1;
                        }
                        if (i10 != 0) {
                            z9 = true;
                        } else {
                            z9 = z3;
                        }
                        if (i12 != 0) {
                            z10 = false;
                        } else {
                            z10 = z4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                        }
                        MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        if (item.getId() != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z7 && z11) {
                            z6 = true;
                        }
                        ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localHapticFeedback);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        HapticFeedback hapticFeedback = (HapticFeedback) objConsume;
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composer2 = composerStartRestartGroup;
                        ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors, item, z6, z8, function2, z7, z11, hapticFeedback, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        list2 = listEmptyList;
                        z12 = z7;
                        z13 = z8;
                        function3 = function2;
                        z14 = z9;
                        z15 = z10;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        list2 = list;
                        z12 = z;
                        function3 = function1;
                        z15 = z4;
                        z13 = z5;
                        composer2 = composerStartRestartGroup;
                        z14 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return DrawerRowsKt.ConversationEntry$lambda$3(item, onOpen, onActions, list2, z12, z13, function3, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z5 = z2;
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 256;
                if (i12 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i3 |= i13;
                }
                if ((i3 & 38347923) == 38347922) {
                    if (i14 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    z6 = false;
                    if (i4 != 0) {
                        z7 = false;
                    } else {
                        z7 = z;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    } else {
                        z8 = z5;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function1) objRememberedValue2;
                    } else {
                        function2 = function1;
                    }
                    if (i10 != 0) {
                        z9 = true;
                    } else {
                        z9 = z3;
                    }
                    if (i12 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                    }
                    MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (item.getId() != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z7) {
                        z6 = true;
                    }
                    ProvidableCompositionLocal<HapticFeedback> localHapticFeedback2 = CompositionLocalsKt.getLocalHapticFeedback();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localHapticFeedback2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    HapticFeedback hapticFeedback2 = (HapticFeedback) objConsume2;
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors2, item, z6, z8, function2, z7, z11, hapticFeedback2, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = listEmptyList;
                    z12 = z7;
                    z13 = z8;
                    function3 = function2;
                    z14 = z9;
                    z15 = z10;
                } else {
                    if (i14 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    z6 = false;
                    if (i4 != 0) {
                        z7 = false;
                    } else {
                        z7 = z;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    } else {
                        z8 = z5;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function1) objRememberedValue2;
                    } else {
                        function2 = function1;
                    }
                    if (i10 != 0) {
                        z9 = true;
                    } else {
                        z9 = z3;
                    }
                    if (i12 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                    }
                    MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (item.getId() != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z7) {
                        z6 = true;
                    }
                    ProvidableCompositionLocal<HapticFeedback> localHapticFeedback3 = CompositionLocalsKt.getLocalHapticFeedback();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localHapticFeedback3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    HapticFeedback hapticFeedback3 = (HapticFeedback) objConsume3;
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors3, item, z6, z8, function2, z7, z11, hapticFeedback3, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = listEmptyList;
                    z12 = z7;
                    z13 = z8;
                    function3 = function2;
                    z14 = z9;
                    z15 = z10;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DrawerRowsKt.ConversationEntry$lambda$3(item, onOpen, onActions, list2, z12, z13, function3, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 256;
                if (i12 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i3 |= i13;
                }
                if ((i3 & 38347923) == 38347922) {
                    if (i14 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    z6 = false;
                    if (i4 != 0) {
                        z7 = false;
                    } else {
                        z7 = z;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    } else {
                        z8 = z5;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function1) objRememberedValue2;
                    } else {
                        function2 = function1;
                    }
                    if (i10 != 0) {
                        z9 = true;
                    } else {
                        z9 = z3;
                    }
                    if (i12 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                    }
                    MikaColors colors4 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (item.getId() != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z7) {
                        z6 = true;
                    }
                    ProvidableCompositionLocal<HapticFeedback> localHapticFeedback4 = CompositionLocalsKt.getLocalHapticFeedback();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(localHapticFeedback4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    HapticFeedback hapticFeedback4 = (HapticFeedback) objConsume4;
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors4, item, z6, z8, function2, z7, z11, hapticFeedback4, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = listEmptyList;
                    z12 = z7;
                    z13 = z8;
                    function3 = function2;
                    z14 = z9;
                    z15 = z10;
                } else {
                    if (i14 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    z6 = false;
                    if (i4 != 0) {
                        z7 = false;
                    } else {
                        z7 = z;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    } else {
                        z8 = z5;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function1) objRememberedValue2;
                    } else {
                        function2 = function1;
                    }
                    if (i10 != 0) {
                        z9 = true;
                    } else {
                        z9 = z3;
                    }
                    if (i12 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                    }
                    MikaColors colors5 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (item.getId() != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z7) {
                        z6 = true;
                    }
                    ProvidableCompositionLocal<HapticFeedback> localHapticFeedback5 = CompositionLocalsKt.getLocalHapticFeedback();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(localHapticFeedback5);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    HapticFeedback hapticFeedback5 = (HapticFeedback) objConsume5;
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors5, item, z6, z8, function2, z7, z11, hapticFeedback5, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = listEmptyList;
                    z12 = z7;
                    z13 = z8;
                    function3 = function2;
                    z14 = z9;
                    z15 = z10;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DrawerRowsKt.ConversationEntry$lambda$3(item, onOpen, onActions, list2, z12, z13, function3, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z5 = z2;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            i12 = i2 & 256;
            if (i12 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i3 |= i13;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i14 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                z6 = false;
                if (i4 != 0) {
                    z7 = false;
                } else {
                    z7 = z;
                }
                if (i6 != 0) {
                    z8 = false;
                } else {
                    z8 = z5;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function1) objRememberedValue2;
                } else {
                    function2 = function1;
                }
                if (i10 != 0) {
                    z9 = true;
                } else {
                    z9 = z3;
                }
                if (i12 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                }
                MikaColors colors6 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (item.getId() != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z7) {
                    z6 = true;
                }
                ProvidableCompositionLocal<HapticFeedback> localHapticFeedback6 = CompositionLocalsKt.getLocalHapticFeedback();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localHapticFeedback6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                HapticFeedback hapticFeedback6 = (HapticFeedback) objConsume6;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors6, item, z6, z8, function2, z7, z11, hapticFeedback6, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = listEmptyList;
                z12 = z7;
                z13 = z8;
                function3 = function2;
                z14 = z9;
                z15 = z10;
            } else {
                if (i14 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                z6 = false;
                if (i4 != 0) {
                    z7 = false;
                } else {
                    z7 = z;
                }
                if (i6 != 0) {
                    z8 = false;
                } else {
                    z8 = z5;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function1) objRememberedValue2;
                } else {
                    function2 = function1;
                }
                if (i10 != 0) {
                    z9 = true;
                } else {
                    z9 = z3;
                }
                if (i12 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                }
                MikaColors colors7 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (item.getId() != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z7) {
                    z6 = true;
                }
                ProvidableCompositionLocal<HapticFeedback> localHapticFeedback7 = CompositionLocalsKt.getLocalHapticFeedback();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(localHapticFeedback7);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                HapticFeedback hapticFeedback7 = (HapticFeedback) objConsume7;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors7, item, z6, z8, function2, z7, z11, hapticFeedback7, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = listEmptyList;
                z12 = z7;
                z13 = z8;
                function3 = function2;
                z14 = z9;
                z15 = z10;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DrawerRowsKt.ConversationEntry$lambda$3(item, onOpen, onActions, list2, z12, z13, function3, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 256;
                if (i12 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i3 |= i13;
                }
                if ((i3 & 38347923) == 38347922) {
                    if (i14 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    z6 = false;
                    if (i4 != 0) {
                        z7 = false;
                    } else {
                        z7 = z;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    } else {
                        z8 = z5;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function1) objRememberedValue2;
                    } else {
                        function2 = function1;
                    }
                    if (i10 != 0) {
                        z9 = true;
                    } else {
                        z9 = z3;
                    }
                    if (i12 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                    }
                    MikaColors colors8 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (item.getId() != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z7) {
                        z6 = true;
                    }
                    ProvidableCompositionLocal<HapticFeedback> localHapticFeedback8 = CompositionLocalsKt.getLocalHapticFeedback();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume8 = composerStartRestartGroup.consume(localHapticFeedback8);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    HapticFeedback hapticFeedback8 = (HapticFeedback) objConsume8;
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors8, item, z6, z8, function2, z7, z11, hapticFeedback8, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = listEmptyList;
                    z12 = z7;
                    z13 = z8;
                    function3 = function2;
                    z14 = z9;
                    z15 = z10;
                } else {
                    if (i14 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    z6 = false;
                    if (i4 != 0) {
                        z7 = false;
                    } else {
                        z7 = z;
                    }
                    if (i6 != 0) {
                        z8 = false;
                    } else {
                        z8 = z5;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function1) objRememberedValue2;
                    } else {
                        function2 = function1;
                    }
                    if (i10 != 0) {
                        z9 = true;
                    } else {
                        z9 = z3;
                    }
                    if (i12 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                    }
                    MikaColors colors9 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    if (item.getId() != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z7) {
                        z6 = true;
                    }
                    ProvidableCompositionLocal<HapticFeedback> localHapticFeedback9 = CompositionLocalsKt.getLocalHapticFeedback();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume9 = composerStartRestartGroup.consume(localHapticFeedback9);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    HapticFeedback hapticFeedback9 = (HapticFeedback) objConsume9;
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors9, item, z6, z8, function2, z7, z11, hapticFeedback9, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = listEmptyList;
                    z12 = z7;
                    z13 = z8;
                    function3 = function2;
                    z14 = z9;
                    z15 = z10;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DrawerRowsKt.ConversationEntry$lambda$3(item, onOpen, onActions, list2, z12, z13, function3, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z5 = z2;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            i12 = i2 & 256;
            if (i12 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i3 |= i13;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i14 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                z6 = false;
                if (i4 != 0) {
                    z7 = false;
                } else {
                    z7 = z;
                }
                if (i6 != 0) {
                    z8 = false;
                } else {
                    z8 = z5;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function1) objRememberedValue2;
                } else {
                    function2 = function1;
                }
                if (i10 != 0) {
                    z9 = true;
                } else {
                    z9 = z3;
                }
                if (i12 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                }
                MikaColors colors10 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (item.getId() != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z7) {
                    z6 = true;
                }
                ProvidableCompositionLocal<HapticFeedback> localHapticFeedback10 = CompositionLocalsKt.getLocalHapticFeedback();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume10 = composerStartRestartGroup.consume(localHapticFeedback10);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                HapticFeedback hapticFeedback10 = (HapticFeedback) objConsume10;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors10, item, z6, z8, function2, z7, z11, hapticFeedback10, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = listEmptyList;
                z12 = z7;
                z13 = z8;
                function3 = function2;
                z14 = z9;
                z15 = z10;
            } else {
                if (i14 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                z6 = false;
                if (i4 != 0) {
                    z7 = false;
                } else {
                    z7 = z;
                }
                if (i6 != 0) {
                    z8 = false;
                } else {
                    z8 = z5;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function1) objRememberedValue2;
                } else {
                    function2 = function1;
                }
                if (i10 != 0) {
                    z9 = true;
                } else {
                    z9 = z3;
                }
                if (i12 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                }
                MikaColors colors11 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (item.getId() != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z7) {
                    z6 = true;
                }
                ProvidableCompositionLocal<HapticFeedback> localHapticFeedback11 = CompositionLocalsKt.getLocalHapticFeedback();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume11 = composerStartRestartGroup.consume(localHapticFeedback11);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                HapticFeedback hapticFeedback11 = (HapticFeedback) objConsume11;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors11, item, z6, z8, function2, z7, z11, hapticFeedback11, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = listEmptyList;
                z12 = z7;
                z13 = z8;
                function3 = function2;
                z14 = z9;
                z15 = z10;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DrawerRowsKt.ConversationEntry$lambda$3(item, onOpen, onActions, list2, z12, z13, function3, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                z5 = z2;
                if (composerStartRestartGroup.changed(z5)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            i12 = i2 & 256;
            if (i12 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i3 |= i13;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i14 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                z6 = false;
                if (i4 != 0) {
                    z7 = false;
                } else {
                    z7 = z;
                }
                if (i6 != 0) {
                    z8 = false;
                } else {
                    z8 = z5;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function1) objRememberedValue2;
                } else {
                    function2 = function1;
                }
                if (i10 != 0) {
                    z9 = true;
                } else {
                    z9 = z3;
                }
                if (i12 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                }
                MikaColors colors12 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (item.getId() != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z7) {
                    z6 = true;
                }
                ProvidableCompositionLocal<HapticFeedback> localHapticFeedback12 = CompositionLocalsKt.getLocalHapticFeedback();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume12 = composerStartRestartGroup.consume(localHapticFeedback12);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                HapticFeedback hapticFeedback12 = (HapticFeedback) objConsume12;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors12, item, z6, z8, function2, z7, z11, hapticFeedback12, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = listEmptyList;
                z12 = z7;
                z13 = z8;
                function3 = function2;
                z14 = z9;
                z15 = z10;
            } else {
                if (i14 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                z6 = false;
                if (i4 != 0) {
                    z7 = false;
                } else {
                    z7 = z;
                }
                if (i6 != 0) {
                    z8 = false;
                } else {
                    z8 = z5;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function1) objRememberedValue2;
                } else {
                    function2 = function1;
                }
                if (i10 != 0) {
                    z9 = true;
                } else {
                    z9 = z3;
                }
                if (i12 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
                }
                MikaColors colors13 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (item.getId() != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z7) {
                    z6 = true;
                }
                ProvidableCompositionLocal<HapticFeedback> localHapticFeedback13 = CompositionLocalsKt.getLocalHapticFeedback();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume13 = composerStartRestartGroup.consume(localHapticFeedback13);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                HapticFeedback hapticFeedback13 = (HapticFeedback) objConsume13;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors13, item, z6, z8, function2, z7, z11, hapticFeedback13, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = listEmptyList;
                z12 = z7;
                z13 = z8;
                function3 = function2;
                z14 = z9;
                z15 = z10;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DrawerRowsKt.ConversationEntry$lambda$3(item, onOpen, onActions, list2, z12, z13, function3, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        z5 = z2;
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i3 |= i9;
        }
        i10 = i2 & 128;
        if (i10 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changed(z3)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i3 |= i11;
        }
        i12 = i2 & 256;
        if (i12 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(z4)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i3 |= i13;
        }
        if ((i3 & 38347923) == 38347922) {
            if (i14 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
            z6 = false;
            if (i4 != 0) {
                z7 = false;
            } else {
                z7 = z;
            }
            if (i6 != 0) {
                z8 = false;
            } else {
                z8 = z5;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                function2 = (Function1) objRememberedValue2;
            } else {
                function2 = function1;
            }
            if (i10 != 0) {
                z9 = true;
            } else {
                z9 = z3;
            }
            if (i12 != 0) {
                z10 = false;
            } else {
                z10 = z4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
            }
            MikaColors colors14 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (item.getId() != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z7) {
                z6 = true;
            }
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback14 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume14 = composerStartRestartGroup.consume(localHapticFeedback14);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            HapticFeedback hapticFeedback14 = (HapticFeedback) objConsume14;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors14, item, z6, z8, function2, z7, z11, hapticFeedback14, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list2 = listEmptyList;
            z12 = z7;
            z13 = z8;
            function3 = function2;
            z14 = z9;
            z15 = z10;
        } else {
            if (i14 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
            z6 = false;
            if (i4 != 0) {
                z7 = false;
            } else {
                z7 = z;
            }
            if (i6 != 0) {
                z8 = false;
            } else {
                z8 = z5;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DrawerRowsKt.ConversationEntry$lambda$1$lambda$0((DrawerConversation) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                function2 = (Function1) objRememberedValue2;
            } else {
                function2 = function1;
            }
            if (i10 != 0) {
                z9 = true;
            } else {
                z9 = z3;
            }
            if (i12 != 0) {
                z10 = false;
            } else {
                z10 = z4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(550902718, i3, -1, "com.wangzan101.mika.chat.ui.ConversationEntry (DrawerRows.kt:84)");
            }
            MikaColors colors15 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            if (item.getId() != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z7) {
                z6 = true;
            }
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback15 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume15 = composerStartRestartGroup.consume(localHapticFeedback15);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            HapticFeedback hapticFeedback15 = (HapticFeedback) objConsume15;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            ComposableLambdaKt.rememberComposableLambda(470893152, true, new DrawerRowsKt$ConversationEntry$row$1(colors15, item, z6, z8, function2, z7, z11, hapticFeedback15, onActions, onOpen, (MutableState) objRememberedValue, listEmptyList, z9, z10), composer2, 54).invoke(composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list2 = listEmptyList;
            z12 = z7;
            z13 = z8;
            function3 = function2;
            z14 = z9;
            z15 = z10;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRowsKt.ConversationEntry$lambda$3(item, onOpen, onActions, list2, z12, z13, function3, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelectMark(final boolean z, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1795685276);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1795685276, i2, -1, "com.wangzan101.mika.chat.ui.SelectMark (DrawerRows.kt:130)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierClip = ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(20)), RoundedCornerShapeKt.getCircleShape());
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierTestTag = TestTagKt.testTag(BorderKt.m249borderxT4_qwU(modifierClip.then(z ? BackgroundKt.m238backgroundbw27NRU$default(companion, colors.getAccent(), null, 2, null) : companion), Dp.m6302constructorimpl((float) 1.5d), z ? colors.getAccent() : colors.getEdge(), RoundedCornerShapeKt.getCircleShape()), "conversation-check");
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1113989424);
            if (z) {
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getCheck(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(13)), colors.getOnAccent(), composerStartRestartGroup, 438, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRowsKt.SelectMark$lambda$5(z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0215  */
    /* JADX WARN: Code duplicated, block: B:103:0x0221  */
    /* JADX WARN: Code duplicated, block: B:104:0x0225  */
    /* JADX WARN: Code duplicated, block: B:107:0x024a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0258  */
    /* JADX WARN: Code duplicated, block: B:112:0x0288  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:119:0x0304  */
    /* JADX WARN: Code duplicated, block: B:125:0x034a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0388 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:133:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:136:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:137:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:140:0x0428  */
    /* JADX WARN: Code duplicated, block: B:141:0x049e  */
    /* JADX WARN: Code duplicated, block: B:144:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:145:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:147:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:150:0x0524  */
    /* JADX WARN: Code duplicated, block: B:151:0x0527  */
    /* JADX WARN: Code duplicated, block: B:153:0x052a  */
    /* JADX WARN: Code duplicated, block: B:158:0x053d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0546  */
    /* JADX WARN: Code duplicated, block: B:161:0x0549  */
    /* JADX WARN: Code duplicated, block: B:164:0x054d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0551  */
    /* JADX WARN: Code duplicated, block: B:167:0x05af  */
    /* JADX WARN: Code duplicated, block: B:170:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:171:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:174:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:176:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:179:0x061d  */
    /* JADX WARN: Code duplicated, block: B:181:0x069b  */
    /* JADX WARN: Code duplicated, block: B:182:0x069e  */
    /* JADX WARN: Code duplicated, block: B:184:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:185:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:188:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:189:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:191:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:193:0x0709  */
    /* JADX WARN: Code duplicated, block: B:195:0x0711  */
    /* JADX WARN: Code duplicated, block: B:197:0x0763  */
    /* JADX WARN: Code duplicated, block: B:201:0x078f  */
    /* JADX WARN: Code duplicated, block: B:205:0x079d  */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x0109  */
    /* JADX WARN: Code duplicated, block: B:78:0x0111  */
    /* JADX WARN: Code duplicated, block: B:82:0x011a  */
    /* JADX WARN: Code duplicated, block: B:84:0x011e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x0169  */
    /* JADX WARN: Code duplicated, block: B:91:0x0175  */
    /* JADX WARN: Code duplicated, block: B:92:0x0179  */
    /* JADX WARN: Code duplicated, block: B:95:0x019e  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ac  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void ConversationRowContent(final DrawerConversation item, List<String> list, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        List<String> list2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean z4;
        int i7;
        List<String> listEmptyList;
        boolean z5;
        boolean z6;
        MikaColors colors;
        boolean zChanged;
        Object objRememberedValue;
        boolean z7;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        float f;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        RowScopeInstance rowScopeInstance;
        int i8;
        boolean z8;
        TextStyle conversationTitle;
        List<String> list3;
        boolean z9;
        boolean z10;
        String subtitle;
        boolean z11;
        String str;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Composer composerM3335constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        RowScopeInstance rowScopeInstance2;
        String str2;
        boolean z12;
        List<String> list4;
        boolean zChanged2;
        Object objRememberedValue2;
        boolean z13;
        final boolean z14;
        final boolean z15;
        boolean z16;
        String projectName;
        boolean z17;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(item, "item");
        Composer composerStartRestartGroup = composer.startRestartGroup(621623683);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(item) : composerStartRestartGroup.changedInstance(item) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                list2 = list;
                i3 |= composerStartRestartGroup.changedInstance(list2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z3 = z;
                    if (composerStartRestartGroup.changed(z3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        z4 = z2;
                        if (composerStartRestartGroup.changed(z4)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                        if (i9 != 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = list2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i6 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        String title = item.getTitle();
                        long accent = colors.getAccent();
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged = composerStartRestartGroup.changed(title) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        AnnotatedString annotatedString = (AnnotatedString) objRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        if (z6) {
                            projectName = item.getProjectName();
                            if (projectName != null || StringsKt.isBlank(projectName)) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (z17) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                        } else {
                            z7 = false;
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        f = 7;
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-1701273419);
                        if (item.getRunning()) {
                            BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1701270501);
                        if (item.getPinned()) {
                            i8 = 0;
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                        } else {
                            i8 = 0;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1701265355);
                        if (z6 && item.getProjectId() != null && !z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1701258464);
                        if (item.getBranch()) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1701253193);
                        if (item.getArchived() && z5) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        if (item.getSite() == null) {
                            z8 = 1;
                        } else {
                            z8 = i8;
                        }
                        Modifier modifierWeight = rowScopeInstance.weight(companion3, 1.0f, z8);
                        if (item.getCurrent()) {
                            conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                        } else {
                            conversationTitle = DrawerStylesKt.getConversationTitle();
                        }
                        list3 = listEmptyList;
                        TextKt.m2376TextIbK3jfQ(annotatedString, modifierWeight, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                        composerStartRestartGroup.startReplaceGroup(-1701240329);
                        if (item.getSite() != null) {
                            TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                            z9 = false;
                            BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                        } else {
                            z9 = false;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1701228357);
                        if (item.getTime().length() > 0) {
                            z10 = true;
                        } else {
                            z10 = z9;
                        }
                        if (z10) {
                            TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        subtitle = item.getSubtitle();
                        if (subtitle.length() == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11 && (subtitle = item.getSite()) == null) {
                            subtitle = "";
                        }
                        str = subtitle;
                        composerStartRestartGroup.startReplaceGroup(-1427660727);
                        if (!z7) {
                            if (str.length() > 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (z16) {
                                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically2, composerStartRestartGroup, 54);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(constructor3);
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!composerM3335constructorimpl3.getInserting()) {
                                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                } else {
                                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                composerStartRestartGroup.startReplaceGroup(-241165605);
                                if (z7) {
                                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                                    String projectName2 = item.getProjectName();
                                    Intrinsics.checkNotNull(projectName2);
                                    str2 = str;
                                    TextKt.m2375Text4IGK_g(projectName2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                                    if (str2.length() > 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                                    }
                                } else {
                                    str2 = str;
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                composerStartRestartGroup.startReplaceGroup(-241147482);
                                if (str2.length() > 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z12) {
                                    long accent2 = colors.getAccent();
                                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                                    zChanged2 = composerStartRestartGroup.changed(accent2) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged2) {
                                        objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    } else {
                                        objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    list4 = list3;
                                    TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                                } else {
                                    list4 = list3;
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            } else {
                                list4 = list3;
                            }
                        } else {
                            Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, centerVertically3, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default2);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-241165605);
                            if (z7) {
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                                String projectName3 = item.getProjectName();
                                Intrinsics.checkNotNull(projectName3);
                                str2 = str;
                                TextKt.m2375Text4IGK_g(projectName3, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                                if (str2.length() > 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                                }
                            } else {
                                str2 = str;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.startReplaceGroup(-241147482);
                            if (str2.length() > 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                long accent3 = colors.getAccent();
                                composerStartRestartGroup.startReplaceGroup(-1746271574);
                                zChanged2 = composerStartRestartGroup.changed(accent3) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                list4 = list3;
                                TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                            } else {
                                list4 = list3;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        list2 = list4;
                        z14 = z5;
                        z15 = z6;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        z14 = z3;
                        z15 = z4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final List<String> list5 = list2;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return DrawerRowsKt.ConversationRowContent$lambda$12(item, list5, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                z4 = z2;
                if ((i3 & 1171) == 1170) {
                    if (i9 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String title2 = item.getTitle();
                    long accent4 = colors.getAccent();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(title2) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent4);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    AnnotatedString annotatedString2 = (AnnotatedString) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z6) {
                        z7 = false;
                    } else {
                        projectName = item.getProjectName();
                        if (projectName != null) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        if (z17) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                    f = 7;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, centerVertically4, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion5);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1701273419);
                    if (item.getRunning()) {
                        BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701270501);
                    if (item.getPinned()) {
                        i8 = 0;
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    } else {
                        i8 = 0;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701265355);
                    if (z6) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701258464);
                    if (item.getBranch()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701253193);
                    if (item.getArchived()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    if (item.getSite() == null) {
                        z8 = 1;
                    } else {
                        z8 = i8;
                    }
                    Modifier modifierWeight2 = rowScopeInstance.weight(companion6, 1.0f, z8);
                    if (item.getCurrent()) {
                        conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                    } else {
                        conversationTitle = DrawerStylesKt.getConversationTitle();
                    }
                    list3 = listEmptyList;
                    TextKt.m2376TextIbK3jfQ(annotatedString2, modifierWeight2, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                    composerStartRestartGroup.startReplaceGroup(-1701240329);
                    if (item.getSite() != null) {
                        TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                        z9 = false;
                        BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    } else {
                        z9 = false;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701228357);
                    if (item.getTime().length() > 0) {
                        z10 = true;
                    } else {
                        z10 = z9;
                    }
                    if (z10) {
                        TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    subtitle = item.getSubtitle();
                    if (subtitle.length() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        subtitle = "";
                    }
                    str = subtitle;
                    composerStartRestartGroup.startReplaceGroup(-1427660727);
                    if (!z7) {
                        if (str.length() > 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                            Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_8 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_8, centerVertically5, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default3);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl3.getInserting()) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            } else {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-241165605);
                            if (z7) {
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                                String projectName4 = item.getProjectName();
                                Intrinsics.checkNotNull(projectName4);
                                str2 = str;
                                TextKt.m2375Text4IGK_g(projectName4, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                                if (str2.length() > 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                                }
                            } else {
                                str2 = str;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.startReplaceGroup(-241147482);
                            if (str2.length() > 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                long accent5 = colors.getAccent();
                                composerStartRestartGroup.startReplaceGroup(-1746271574);
                                zChanged2 = composerStartRestartGroup.changed(accent5) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                list4 = list3;
                                TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                            } else {
                                list4 = list3;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            list4 = list3;
                        }
                    } else {
                        Modifier modifierM687paddingqDBjuR0$default4 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_9 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_9, centerVertically6, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName5 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName5);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName5, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent6 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent6) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = list4;
                    z14 = z5;
                    z15 = z6;
                } else {
                    if (i9 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String title3 = item.getTitle();
                    long accent7 = colors.getAccent();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(title3) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent7);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    AnnotatedString annotatedString3 = (AnnotatedString) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z6) {
                        z7 = false;
                    } else {
                        projectName = item.getProjectName();
                        if (projectName != null) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        if (z17) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion7);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                    f = 7;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_10 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_10, centerVertically7, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion8);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1701273419);
                    if (item.getRunning()) {
                        BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701270501);
                    if (item.getPinned()) {
                        i8 = 0;
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    } else {
                        i8 = 0;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701265355);
                    if (z6) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701258464);
                    if (item.getBranch()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701253193);
                    if (item.getArchived()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion9 = Modifier.INSTANCE;
                    if (item.getSite() == null) {
                        z8 = 1;
                    } else {
                        z8 = i8;
                    }
                    Modifier modifierWeight3 = rowScopeInstance.weight(companion9, 1.0f, z8);
                    if (item.getCurrent()) {
                        conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                    } else {
                        conversationTitle = DrawerStylesKt.getConversationTitle();
                    }
                    list3 = listEmptyList;
                    TextKt.m2376TextIbK3jfQ(annotatedString3, modifierWeight3, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                    composerStartRestartGroup.startReplaceGroup(-1701240329);
                    if (item.getSite() != null) {
                        TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                        z9 = false;
                        BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    } else {
                        z9 = false;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701228357);
                    if (item.getTime().length() > 0) {
                        z10 = true;
                    } else {
                        z10 = z9;
                    }
                    if (z10) {
                        TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    subtitle = item.getSubtitle();
                    if (subtitle.length() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        subtitle = "";
                    }
                    str = subtitle;
                    composerStartRestartGroup.startReplaceGroup(-1427660727);
                    if (!z7) {
                        if (str.length() > 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            Modifier modifierM687paddingqDBjuR0$default5 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                            Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11, centerVertically8, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default5);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl3.getInserting()) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            } else {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-241165605);
                            if (z7) {
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                                String projectName6 = item.getProjectName();
                                Intrinsics.checkNotNull(projectName6);
                                str2 = str;
                                TextKt.m2375Text4IGK_g(projectName6, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                                if (str2.length() > 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                                }
                            } else {
                                str2 = str;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.startReplaceGroup(-241147482);
                            if (str2.length() > 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                long accent8 = colors.getAccent();
                                composerStartRestartGroup.startReplaceGroup(-1746271574);
                                zChanged2 = composerStartRestartGroup.changed(accent8) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                list4 = list3;
                                TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                            } else {
                                list4 = list3;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            list4 = list3;
                        }
                    } else {
                        Modifier modifierM687paddingqDBjuR0$default6 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_12 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_12, centerVertically9, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default6);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName7 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName7);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName7, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent9 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent9) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = list4;
                    z14 = z5;
                    z15 = z6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final List list6 = list2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DrawerRowsKt.ConversationRowContent$lambda$12(item, list6, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            z3 = z;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) == 1170) {
                    if (i9 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String title4 = item.getTitle();
                    long accent10 = colors.getAccent();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(title4) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent10);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    AnnotatedString annotatedString4 = (AnnotatedString) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z6) {
                        z7 = false;
                    } else {
                        projectName = item.getProjectName();
                        if (projectName != null) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        if (z17) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion10);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                    f = 7;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_13 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion11 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_13, centerVertically10, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1701273419);
                    if (item.getRunning()) {
                        BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701270501);
                    if (item.getPinned()) {
                        i8 = 0;
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    } else {
                        i8 = 0;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701265355);
                    if (z6) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701258464);
                    if (item.getBranch()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701253193);
                    if (item.getArchived()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion12 = Modifier.INSTANCE;
                    if (item.getSite() == null) {
                        z8 = 1;
                    } else {
                        z8 = i8;
                    }
                    Modifier modifierWeight4 = rowScopeInstance.weight(companion12, 1.0f, z8);
                    if (item.getCurrent()) {
                        conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                    } else {
                        conversationTitle = DrawerStylesKt.getConversationTitle();
                    }
                    list3 = listEmptyList;
                    TextKt.m2376TextIbK3jfQ(annotatedString4, modifierWeight4, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                    composerStartRestartGroup.startReplaceGroup(-1701240329);
                    if (item.getSite() != null) {
                        TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                        z9 = false;
                        BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    } else {
                        z9 = false;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701228357);
                    if (item.getTime().length() > 0) {
                        z10 = true;
                    } else {
                        z10 = z9;
                    }
                    if (z10) {
                        TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    subtitle = item.getSubtitle();
                    if (subtitle.length() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        subtitle = "";
                    }
                    str = subtitle;
                    composerStartRestartGroup.startReplaceGroup(-1427660727);
                    if (!z7) {
                        if (str.length() > 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            Modifier modifierM687paddingqDBjuR0$default7 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                            Alignment.Vertical centerVertically11 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_14 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_14, centerVertically11, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default7);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl3.getInserting()) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            } else {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-241165605);
                            if (z7) {
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                                String projectName8 = item.getProjectName();
                                Intrinsics.checkNotNull(projectName8);
                                str2 = str;
                                TextKt.m2375Text4IGK_g(projectName8, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                                if (str2.length() > 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                                }
                            } else {
                                str2 = str;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.startReplaceGroup(-241147482);
                            if (str2.length() > 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                long accent11 = colors.getAccent();
                                composerStartRestartGroup.startReplaceGroup(-1746271574);
                                zChanged2 = composerStartRestartGroup.changed(accent11) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                list4 = list3;
                                TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                            } else {
                                list4 = list3;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            list4 = list3;
                        }
                    } else {
                        Modifier modifierM687paddingqDBjuR0$default8 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically12 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_15 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_15, centerVertically12, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default8);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName9 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName9);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName9, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent12 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent12) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = list4;
                    z14 = z5;
                    z15 = z6;
                } else {
                    if (i9 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String title5 = item.getTitle();
                    long accent13 = colors.getAccent();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(title5) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent13);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    AnnotatedString annotatedString5 = (AnnotatedString) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z6) {
                        z7 = false;
                    } else {
                        projectName = item.getProjectName();
                        if (projectName != null) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        if (z17) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion13 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion13);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically13 = Alignment.INSTANCE.getCenterVertically();
                    f = 7;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_16 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion14 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_16, centerVertically13, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion14);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1701273419);
                    if (item.getRunning()) {
                        BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701270501);
                    if (item.getPinned()) {
                        i8 = 0;
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    } else {
                        i8 = 0;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701265355);
                    if (z6) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701258464);
                    if (item.getBranch()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701253193);
                    if (item.getArchived()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion15 = Modifier.INSTANCE;
                    if (item.getSite() == null) {
                        z8 = 1;
                    } else {
                        z8 = i8;
                    }
                    Modifier modifierWeight5 = rowScopeInstance.weight(companion15, 1.0f, z8);
                    if (item.getCurrent()) {
                        conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                    } else {
                        conversationTitle = DrawerStylesKt.getConversationTitle();
                    }
                    list3 = listEmptyList;
                    TextKt.m2376TextIbK3jfQ(annotatedString5, modifierWeight5, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                    composerStartRestartGroup.startReplaceGroup(-1701240329);
                    if (item.getSite() != null) {
                        TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                        z9 = false;
                        BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    } else {
                        z9 = false;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701228357);
                    if (item.getTime().length() > 0) {
                        z10 = true;
                    } else {
                        z10 = z9;
                    }
                    if (z10) {
                        TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    subtitle = item.getSubtitle();
                    if (subtitle.length() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        subtitle = "";
                    }
                    str = subtitle;
                    composerStartRestartGroup.startReplaceGroup(-1427660727);
                    if (!z7) {
                        if (str.length() > 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            Modifier modifierM687paddingqDBjuR0$default9 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                            Alignment.Vertical centerVertically14 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_17 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_17, centerVertically14, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default9);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl3.getInserting()) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            } else {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-241165605);
                            if (z7) {
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                                String projectName10 = item.getProjectName();
                                Intrinsics.checkNotNull(projectName10);
                                str2 = str;
                                TextKt.m2375Text4IGK_g(projectName10, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                                if (str2.length() > 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                                }
                            } else {
                                str2 = str;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.startReplaceGroup(-241147482);
                            if (str2.length() > 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                long accent14 = colors.getAccent();
                                composerStartRestartGroup.startReplaceGroup(-1746271574);
                                zChanged2 = composerStartRestartGroup.changed(accent14) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                list4 = list3;
                                TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                            } else {
                                list4 = list3;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            list4 = list3;
                        }
                    } else {
                        Modifier modifierM687paddingqDBjuR0$default10 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically15 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_18 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy15 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_18, centerVertically15, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default10);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName11 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName11);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName11, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent15 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent15) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = list4;
                    z14 = z5;
                    z15 = z6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final List list7 = list2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DrawerRowsKt.ConversationRowContent$lambda$12(item, list7, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i3 & 1171) == 1170) {
                if (i9 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String title6 = item.getTitle();
                long accent16 = colors.getAccent();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(title6) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent16);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                AnnotatedString annotatedString6 = (AnnotatedString) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                if (z6) {
                    z7 = false;
                } else {
                    projectName = item.getProjectName();
                    if (projectName != null) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    if (z17) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion16 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion16);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical centerVertically16 = Alignment.INSTANCE.getCenterVertically();
                f = 7;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_19 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion17 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy16 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_19, centerVertically16, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion17);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1701273419);
                if (item.getRunning()) {
                    BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701270501);
                if (item.getPinned()) {
                    i8 = 0;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                } else {
                    i8 = 0;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701265355);
                if (z6) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701258464);
                if (item.getBranch()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701253193);
                if (item.getArchived()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion18 = Modifier.INSTANCE;
                if (item.getSite() == null) {
                    z8 = 1;
                } else {
                    z8 = i8;
                }
                Modifier modifierWeight6 = rowScopeInstance.weight(companion18, 1.0f, z8);
                if (item.getCurrent()) {
                    conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                } else {
                    conversationTitle = DrawerStylesKt.getConversationTitle();
                }
                list3 = listEmptyList;
                TextKt.m2376TextIbK3jfQ(annotatedString6, modifierWeight6, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                composerStartRestartGroup.startReplaceGroup(-1701240329);
                if (item.getSite() != null) {
                    TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                    z9 = false;
                    BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                } else {
                    z9 = false;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701228357);
                if (item.getTime().length() > 0) {
                    z10 = true;
                } else {
                    z10 = z9;
                }
                if (z10) {
                    TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                subtitle = item.getSubtitle();
                if (subtitle.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    subtitle = "";
                }
                str = subtitle;
                composerStartRestartGroup.startReplaceGroup(-1427660727);
                if (!z7) {
                    if (str.length() > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        Modifier modifierM687paddingqDBjuR0$default11 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically17 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_110 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy17 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_110, centerVertically17, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default11);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName12 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName12);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName12, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent17 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent17) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        list4 = list3;
                    }
                } else {
                    Modifier modifierM687paddingqDBjuR0$default12 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical centerVertically18 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_111 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy18 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_111, centerVertically18, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default12);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-241165605);
                    if (z7) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                        String projectName13 = item.getProjectName();
                        Intrinsics.checkNotNull(projectName13);
                        str2 = str;
                        TextKt.m2375Text4IGK_g(projectName13, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                        if (str2.length() > 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                        }
                    } else {
                        str2 = str;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-241147482);
                    if (str2.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        long accent18 = colors.getAccent();
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged2 = composerStartRestartGroup.changed(accent18) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        list4 = list3;
                        TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                    } else {
                        list4 = list3;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = list4;
                z14 = z5;
                z15 = z6;
            } else {
                if (i9 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String title7 = item.getTitle();
                long accent19 = colors.getAccent();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(title7) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent19);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                AnnotatedString annotatedString7 = (AnnotatedString) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                if (z6) {
                    z7 = false;
                } else {
                    projectName = item.getProjectName();
                    if (projectName != null) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    if (z17) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion19 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion19);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical centerVertically19 = Alignment.INSTANCE.getCenterVertically();
                f = 7;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_112 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion110 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy19 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_112, centerVertically19, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion110);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1701273419);
                if (item.getRunning()) {
                    BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701270501);
                if (item.getPinned()) {
                    i8 = 0;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                } else {
                    i8 = 0;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701265355);
                if (z6) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701258464);
                if (item.getBranch()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701253193);
                if (item.getArchived()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion111 = Modifier.INSTANCE;
                if (item.getSite() == null) {
                    z8 = 1;
                } else {
                    z8 = i8;
                }
                Modifier modifierWeight7 = rowScopeInstance.weight(companion111, 1.0f, z8);
                if (item.getCurrent()) {
                    conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                } else {
                    conversationTitle = DrawerStylesKt.getConversationTitle();
                }
                list3 = listEmptyList;
                TextKt.m2376TextIbK3jfQ(annotatedString7, modifierWeight7, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                composerStartRestartGroup.startReplaceGroup(-1701240329);
                if (item.getSite() != null) {
                    TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                    z9 = false;
                    BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                } else {
                    z9 = false;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701228357);
                if (item.getTime().length() > 0) {
                    z10 = true;
                } else {
                    z10 = z9;
                }
                if (z10) {
                    TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                subtitle = item.getSubtitle();
                if (subtitle.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    subtitle = "";
                }
                str = subtitle;
                composerStartRestartGroup.startReplaceGroup(-1427660727);
                if (!z7) {
                    if (str.length() > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        Modifier modifierM687paddingqDBjuR0$default13 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically110 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_113 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy110 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_113, centerVertically110, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default13);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName14 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName14);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName14, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent110 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent110) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        list4 = list3;
                    }
                } else {
                    Modifier modifierM687paddingqDBjuR0$default14 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical centerVertically111 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_114 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy111 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_114, centerVertically111, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default14);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-241165605);
                    if (z7) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                        String projectName15 = item.getProjectName();
                        Intrinsics.checkNotNull(projectName15);
                        str2 = str;
                        TextKt.m2375Text4IGK_g(projectName15, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                        if (str2.length() > 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                        }
                    } else {
                        str2 = str;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-241147482);
                    if (str2.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        long accent111 = colors.getAccent();
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged2 = composerStartRestartGroup.changed(accent111) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        list4 = list3;
                        TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                    } else {
                        list4 = list3;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = list4;
                z14 = z5;
                z15 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final List list8 = list2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DrawerRowsKt.ConversationRowContent$lambda$12(item, list8, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        list2 = list;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z3 = z;
                if (composerStartRestartGroup.changed(z3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) == 1170) {
                    if (i9 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String title8 = item.getTitle();
                    long accent112 = colors.getAccent();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(title8) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent112);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    AnnotatedString annotatedString8 = (AnnotatedString) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z6) {
                        z7 = false;
                    } else {
                        projectName = item.getProjectName();
                        if (projectName != null) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        if (z17) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion112 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion112);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically112 = Alignment.INSTANCE.getCenterVertically();
                    f = 7;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_115 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion113 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy112 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_115, centerVertically112, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion113);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1701273419);
                    if (item.getRunning()) {
                        BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701270501);
                    if (item.getPinned()) {
                        i8 = 0;
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    } else {
                        i8 = 0;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701265355);
                    if (z6) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701258464);
                    if (item.getBranch()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701253193);
                    if (item.getArchived()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion114 = Modifier.INSTANCE;
                    if (item.getSite() == null) {
                        z8 = 1;
                    } else {
                        z8 = i8;
                    }
                    Modifier modifierWeight8 = rowScopeInstance.weight(companion114, 1.0f, z8);
                    if (item.getCurrent()) {
                        conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                    } else {
                        conversationTitle = DrawerStylesKt.getConversationTitle();
                    }
                    list3 = listEmptyList;
                    TextKt.m2376TextIbK3jfQ(annotatedString8, modifierWeight8, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                    composerStartRestartGroup.startReplaceGroup(-1701240329);
                    if (item.getSite() != null) {
                        TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                        z9 = false;
                        BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    } else {
                        z9 = false;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701228357);
                    if (item.getTime().length() > 0) {
                        z10 = true;
                    } else {
                        z10 = z9;
                    }
                    if (z10) {
                        TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    subtitle = item.getSubtitle();
                    if (subtitle.length() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        subtitle = "";
                    }
                    str = subtitle;
                    composerStartRestartGroup.startReplaceGroup(-1427660727);
                    if (!z7) {
                        if (str.length() > 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            Modifier modifierM687paddingqDBjuR0$default15 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                            Alignment.Vertical centerVertically113 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_116 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy113 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_116, centerVertically113, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default15);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl3.getInserting()) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            } else {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-241165605);
                            if (z7) {
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                                String projectName16 = item.getProjectName();
                                Intrinsics.checkNotNull(projectName16);
                                str2 = str;
                                TextKt.m2375Text4IGK_g(projectName16, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                                if (str2.length() > 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                                }
                            } else {
                                str2 = str;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.startReplaceGroup(-241147482);
                            if (str2.length() > 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                long accent113 = colors.getAccent();
                                composerStartRestartGroup.startReplaceGroup(-1746271574);
                                zChanged2 = composerStartRestartGroup.changed(accent113) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                list4 = list3;
                                TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                            } else {
                                list4 = list3;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            list4 = list3;
                        }
                    } else {
                        Modifier modifierM687paddingqDBjuR0$default16 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically114 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_117 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy114 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_117, centerVertically114, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default16);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName17 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName17);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName17, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent114 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent114) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = list4;
                    z14 = z5;
                    z15 = z6;
                } else {
                    if (i9 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    String title9 = item.getTitle();
                    long accent115 = colors.getAccent();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged = composerStartRestartGroup.changed(title9) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent115);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    AnnotatedString annotatedString9 = (AnnotatedString) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    if (z6) {
                        z7 = false;
                    } else {
                        projectName = item.getProjectName();
                        if (projectName != null) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        if (z17) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion115 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion115);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                    Alignment.Vertical centerVertically115 = Alignment.INSTANCE.getCenterVertically();
                    f = 7;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_118 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion116 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy115 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_118, centerVertically115, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion116);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1701273419);
                    if (item.getRunning()) {
                        BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701270501);
                    if (item.getPinned()) {
                        i8 = 0;
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    } else {
                        i8 = 0;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701265355);
                    if (z6) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701258464);
                    if (item.getBranch()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701253193);
                    if (item.getArchived()) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier.Companion companion117 = Modifier.INSTANCE;
                    if (item.getSite() == null) {
                        z8 = 1;
                    } else {
                        z8 = i8;
                    }
                    Modifier modifierWeight9 = rowScopeInstance.weight(companion117, 1.0f, z8);
                    if (item.getCurrent()) {
                        conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                    } else {
                        conversationTitle = DrawerStylesKt.getConversationTitle();
                    }
                    list3 = listEmptyList;
                    TextKt.m2376TextIbK3jfQ(annotatedString9, modifierWeight9, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                    composerStartRestartGroup.startReplaceGroup(-1701240329);
                    if (item.getSite() != null) {
                        TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                        z9 = false;
                        BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    } else {
                        z9 = false;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1701228357);
                    if (item.getTime().length() > 0) {
                        z10 = true;
                    } else {
                        z10 = z9;
                    }
                    if (z10) {
                        TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    subtitle = item.getSubtitle();
                    if (subtitle.length() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        subtitle = "";
                    }
                    str = subtitle;
                    composerStartRestartGroup.startReplaceGroup(-1427660727);
                    if (!z7) {
                        if (str.length() > 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            Modifier modifierM687paddingqDBjuR0$default17 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                            Alignment.Vertical centerVertically116 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_119 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy116 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_119, centerVertically116, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap1115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default17);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl3.getInserting()) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            } else {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(-241165605);
                            if (z7) {
                                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                                String projectName18 = item.getProjectName();
                                Intrinsics.checkNotNull(projectName18);
                                str2 = str;
                                TextKt.m2375Text4IGK_g(projectName18, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                                if (str2.length() > 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                                }
                            } else {
                                str2 = str;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.startReplaceGroup(-241147482);
                            if (str2.length() > 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                long accent116 = colors.getAccent();
                                composerStartRestartGroup.startReplaceGroup(-1746271574);
                                zChanged2 = composerStartRestartGroup.changed(accent116) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                composerStartRestartGroup.endReplaceGroup();
                                list4 = list3;
                                TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                            } else {
                                list4 = list3;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            list4 = list3;
                        }
                    } else {
                        Modifier modifierM687paddingqDBjuR0$default18 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically117 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1110 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy117 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1110, centerVertically117, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default18);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1116, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName19 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName19);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName19, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent117 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent117) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    list2 = list4;
                    z14 = z5;
                    z15 = z6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final List list9 = list2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DrawerRowsKt.ConversationRowContent$lambda$12(item, list9, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i3 & 1171) == 1170) {
                if (i9 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String title10 = item.getTitle();
                long accent118 = colors.getAccent();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(title10) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent118);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                AnnotatedString annotatedString10 = (AnnotatedString) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                if (z6) {
                    z7 = false;
                } else {
                    projectName = item.getProjectName();
                    if (projectName != null) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    if (z17) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion118 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion118);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1117, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical centerVertically118 = Alignment.INSTANCE.getCenterVertically();
                f = 7;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1111 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion119 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy118 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1111, centerVertically118, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion119);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1118, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1701273419);
                if (item.getRunning()) {
                    BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701270501);
                if (item.getPinned()) {
                    i8 = 0;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                } else {
                    i8 = 0;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701265355);
                if (z6) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701258464);
                if (item.getBranch()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701253193);
                if (item.getArchived()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion1110 = Modifier.INSTANCE;
                if (item.getSite() == null) {
                    z8 = 1;
                } else {
                    z8 = i8;
                }
                Modifier modifierWeight10 = rowScopeInstance.weight(companion1110, 1.0f, z8);
                if (item.getCurrent()) {
                    conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                } else {
                    conversationTitle = DrawerStylesKt.getConversationTitle();
                }
                list3 = listEmptyList;
                TextKt.m2376TextIbK3jfQ(annotatedString10, modifierWeight10, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                composerStartRestartGroup.startReplaceGroup(-1701240329);
                if (item.getSite() != null) {
                    TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                    z9 = false;
                    BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                } else {
                    z9 = false;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701228357);
                if (item.getTime().length() > 0) {
                    z10 = true;
                } else {
                    z10 = z9;
                }
                if (z10) {
                    TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                subtitle = item.getSubtitle();
                if (subtitle.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    subtitle = "";
                }
                str = subtitle;
                composerStartRestartGroup.startReplaceGroup(-1427660727);
                if (!z7) {
                    if (str.length() > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        Modifier modifierM687paddingqDBjuR0$default19 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically119 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1112 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy119 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1112, centerVertically119, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap1119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default19);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1119, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName110 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName110);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName110, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent119 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent119) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        list4 = list3;
                    }
                } else {
                    Modifier modifierM687paddingqDBjuR0$default110 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical centerVertically1110 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1113 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy1110 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1113, centerVertically1110, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default110);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier11110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-241165605);
                    if (z7) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                        String projectName111 = item.getProjectName();
                        Intrinsics.checkNotNull(projectName111);
                        str2 = str;
                        TextKt.m2375Text4IGK_g(projectName111, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                        if (str2.length() > 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                        }
                    } else {
                        str2 = str;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-241147482);
                    if (str2.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        long accent1110 = colors.getAccent();
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged2 = composerStartRestartGroup.changed(accent1110) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        list4 = list3;
                        TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                    } else {
                        list4 = list3;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = list4;
                z14 = z5;
                z15 = z6;
            } else {
                if (i9 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String title11 = item.getTitle();
                long accent1111 = colors.getAccent();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(title11) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent1111);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                AnnotatedString annotatedString11 = (AnnotatedString) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                if (z6) {
                    z7 = false;
                } else {
                    projectName = item.getProjectName();
                    if (projectName != null) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    if (z17) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion1111 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy11 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1111);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11111, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical centerVertically1111 = Alignment.INSTANCE.getCenterVertically();
                f = 7;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1114 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion1112 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy1111 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1114, centerVertically1111, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1112);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier11112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1701273419);
                if (item.getRunning()) {
                    BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701270501);
                if (item.getPinned()) {
                    i8 = 0;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                } else {
                    i8 = 0;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701265355);
                if (z6) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701258464);
                if (item.getBranch()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701253193);
                if (item.getArchived()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion1113 = Modifier.INSTANCE;
                if (item.getSite() == null) {
                    z8 = 1;
                } else {
                    z8 = i8;
                }
                Modifier modifierWeight11 = rowScopeInstance.weight(companion1113, 1.0f, z8);
                if (item.getCurrent()) {
                    conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                } else {
                    conversationTitle = DrawerStylesKt.getConversationTitle();
                }
                list3 = listEmptyList;
                TextKt.m2376TextIbK3jfQ(annotatedString11, modifierWeight11, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                composerStartRestartGroup.startReplaceGroup(-1701240329);
                if (item.getSite() != null) {
                    TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                    z9 = false;
                    BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                } else {
                    z9 = false;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701228357);
                if (item.getTime().length() > 0) {
                    z10 = true;
                } else {
                    z10 = z9;
                }
                if (z10) {
                    TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                subtitle = item.getSubtitle();
                if (subtitle.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    subtitle = "";
                }
                str = subtitle;
                composerStartRestartGroup.startReplaceGroup(-1427660727);
                if (!z7) {
                    if (str.length() > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        Modifier modifierM687paddingqDBjuR0$default111 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically1112 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1115 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy1112 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1115, centerVertically1112, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap11113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default111);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier11113, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName112 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName112);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName112, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent1112 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent1112) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        list4 = list3;
                    }
                } else {
                    Modifier modifierM687paddingqDBjuR0$default112 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical centerVertically1113 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1116 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy1113 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1116, centerVertically1113, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default112);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy1113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier11114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-241165605);
                    if (z7) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                        String projectName113 = item.getProjectName();
                        Intrinsics.checkNotNull(projectName113);
                        str2 = str;
                        TextKt.m2375Text4IGK_g(projectName113, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                        if (str2.length() > 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                        }
                    } else {
                        str2 = str;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-241147482);
                    if (str2.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        long accent1113 = colors.getAccent();
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged2 = composerStartRestartGroup.changed(accent1113) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        list4 = list3;
                        TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                    } else {
                        list4 = list3;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = list4;
                z14 = z5;
                z15 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final List list10 = list2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DrawerRowsKt.ConversationRowContent$lambda$12(item, list10, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z3 = z;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) == 1170) {
                if (i9 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String title12 = item.getTitle();
                long accent1114 = colors.getAccent();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(title12) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent1114);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                AnnotatedString annotatedString12 = (AnnotatedString) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                if (z6) {
                    z7 = false;
                } else {
                    projectName = item.getProjectName();
                    if (projectName != null) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    if (z17) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion1114 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy12 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1114);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical centerVertically1114 = Alignment.INSTANCE.getCenterVertically();
                f = 7;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1117 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion1115 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy1114 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1117, centerVertically1114, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1115);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy1114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap11116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier11116, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1701273419);
                if (item.getRunning()) {
                    BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701270501);
                if (item.getPinned()) {
                    i8 = 0;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                } else {
                    i8 = 0;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701265355);
                if (z6) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701258464);
                if (item.getBranch()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701253193);
                if (item.getArchived()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion1116 = Modifier.INSTANCE;
                if (item.getSite() == null) {
                    z8 = 1;
                } else {
                    z8 = i8;
                }
                Modifier modifierWeight12 = rowScopeInstance.weight(companion1116, 1.0f, z8);
                if (item.getCurrent()) {
                    conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                } else {
                    conversationTitle = DrawerStylesKt.getConversationTitle();
                }
                list3 = listEmptyList;
                TextKt.m2376TextIbK3jfQ(annotatedString12, modifierWeight12, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                composerStartRestartGroup.startReplaceGroup(-1701240329);
                if (item.getSite() != null) {
                    TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                    z9 = false;
                    BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                } else {
                    z9 = false;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701228357);
                if (item.getTime().length() > 0) {
                    z10 = true;
                } else {
                    z10 = z9;
                }
                if (z10) {
                    TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                subtitle = item.getSubtitle();
                if (subtitle.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    subtitle = "";
                }
                str = subtitle;
                composerStartRestartGroup.startReplaceGroup(-1427660727);
                if (!z7) {
                    if (str.length() > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        Modifier modifierM687paddingqDBjuR0$default113 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically1115 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1118 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy1115 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1118, centerVertically1115, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap11117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default113);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy1115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap11117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier11117, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName114 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName114);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName114, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent1115 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent1115) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        list4 = list3;
                    }
                } else {
                    Modifier modifierM687paddingqDBjuR0$default114 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical centerVertically1116 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_1119 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy1116 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_1119, centerVertically1116, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default114);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy1116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap11118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier11118, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-241165605);
                    if (z7) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                        String projectName115 = item.getProjectName();
                        Intrinsics.checkNotNull(projectName115);
                        str2 = str;
                        TextKt.m2375Text4IGK_g(projectName115, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                        if (str2.length() > 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                        }
                    } else {
                        str2 = str;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-241147482);
                    if (str2.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        long accent1116 = colors.getAccent();
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged2 = composerStartRestartGroup.changed(accent1116) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        list4 = list3;
                        TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                    } else {
                        list4 = list3;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = list4;
                z14 = z5;
                z15 = z6;
            } else {
                if (i9 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                String title13 = item.getTitle();
                long accent1117 = colors.getAccent();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = composerStartRestartGroup.changed(title13) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent1117);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                AnnotatedString annotatedString13 = (AnnotatedString) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                if (z6) {
                    z7 = false;
                } else {
                    projectName = item.getProjectName();
                    if (projectName != null) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    if (z17) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion1117 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy13 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1117);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11119, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical centerVertically1117 = Alignment.INSTANCE.getCenterVertically();
                f = 7;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11110 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion1118 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy1117 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11110, centerVertically1117, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion1118);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy1117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier111110, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1701273419);
                if (item.getRunning()) {
                    BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701270501);
                if (item.getPinned()) {
                    i8 = 0;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                } else {
                    i8 = 0;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701265355);
                if (z6) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701258464);
                if (item.getBranch()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701253193);
                if (item.getArchived()) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier.Companion companion1119 = Modifier.INSTANCE;
                if (item.getSite() == null) {
                    z8 = 1;
                } else {
                    z8 = i8;
                }
                Modifier modifierWeight13 = rowScopeInstance.weight(companion1119, 1.0f, z8);
                if (item.getCurrent()) {
                    conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
                } else {
                    conversationTitle = DrawerStylesKt.getConversationTitle();
                }
                list3 = listEmptyList;
                TextKt.m2376TextIbK3jfQ(annotatedString13, modifierWeight13, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
                composerStartRestartGroup.startReplaceGroup(-1701240329);
                if (item.getSite() != null) {
                    TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                    z9 = false;
                    BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                } else {
                    z9 = false;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1701228357);
                if (item.getTime().length() > 0) {
                    z10 = true;
                } else {
                    z10 = z9;
                }
                if (z10) {
                    TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                subtitle = item.getSubtitle();
                if (subtitle.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    subtitle = "";
                }
                str = subtitle;
                composerStartRestartGroup.startReplaceGroup(-1427660727);
                if (!z7) {
                    if (str.length() > 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        Modifier modifierM687paddingqDBjuR0$default115 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                        Alignment.Vertical centerVertically1118 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11111 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy1118 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11111, centerVertically1118, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap111111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default115);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy1118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier111111, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(-241165605);
                        if (z7) {
                            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                            String projectName116 = item.getProjectName();
                            Intrinsics.checkNotNull(projectName116);
                            str2 = str;
                            TextKt.m2375Text4IGK_g(projectName116, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                            if (str2.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                            }
                        } else {
                            str2 = str;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-241147482);
                        if (str2.length() > 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            long accent1118 = colors.getAccent();
                            composerStartRestartGroup.startReplaceGroup(-1746271574);
                            zChanged2 = composerStartRestartGroup.changed(accent1118) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            list4 = list3;
                            TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                        } else {
                            list4 = list3;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        list4 = list3;
                    }
                } else {
                    Modifier modifierM687paddingqDBjuR0$default116 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical centerVertically1119 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11112 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy1119 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11112, centerVertically1119, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default116);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy1119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier111112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-241165605);
                    if (z7) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                        String projectName117 = item.getProjectName();
                        Intrinsics.checkNotNull(projectName117);
                        str2 = str;
                        TextKt.m2375Text4IGK_g(projectName117, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                        if (str2.length() > 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                        }
                    } else {
                        str2 = str;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-241147482);
                    if (str2.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        long accent1119 = colors.getAccent();
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged2 = composerStartRestartGroup.changed(accent1119) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        list4 = list3;
                        TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                    } else {
                        list4 = list3;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                list2 = list4;
                z14 = z5;
                z15 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final List list11 = list2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DrawerRowsKt.ConversationRowContent$lambda$12(item, list11, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
        if ((i3 & 1171) == 1170) {
            if (i9 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z3;
            }
            if (i6 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            String title14 = item.getTitle();
            long accent11110 = colors.getAccent();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged = composerStartRestartGroup.changed(title14) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent11110);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            AnnotatedString annotatedString14 = (AnnotatedString) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            if (z6) {
                z7 = false;
            } else {
                projectName = item.getProjectName();
                if (projectName != null) {
                    z17 = true;
                } else {
                    z17 = true;
                }
                if (z17) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion11110 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy14 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap111113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier111113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11110);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier111113, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical centerVertically11110 = Alignment.INSTANCE.getCenterVertically();
            f = 7;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11113 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion11111 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy11110 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11113, centerVertically11110, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap111114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier111114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11111);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy11110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier111114, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            rowScopeInstance = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1701273419);
            if (item.getRunning()) {
                BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1701270501);
            if (item.getPinned()) {
                i8 = 0;
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
            } else {
                i8 = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1701265355);
            if (z6) {
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1701258464);
            if (item.getBranch()) {
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1701253193);
            if (item.getArchived()) {
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier.Companion companion11112 = Modifier.INSTANCE;
            if (item.getSite() == null) {
                z8 = 1;
            } else {
                z8 = i8;
            }
            Modifier modifierWeight14 = rowScopeInstance.weight(companion11112, 1.0f, z8);
            if (item.getCurrent()) {
                conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
            } else {
                conversationTitle = DrawerStylesKt.getConversationTitle();
            }
            list3 = listEmptyList;
            TextKt.m2376TextIbK3jfQ(annotatedString14, modifierWeight14, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
            composerStartRestartGroup.startReplaceGroup(-1701240329);
            if (item.getSite() != null) {
                TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                z9 = false;
                BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            } else {
                z9 = false;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1701228357);
            if (item.getTime().length() > 0) {
                z10 = true;
            } else {
                z10 = z9;
            }
            if (z10) {
                TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            subtitle = item.getSubtitle();
            if (subtitle.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                subtitle = "";
            }
            str = subtitle;
            composerStartRestartGroup.startReplaceGroup(-1427660727);
            if (!z7) {
                if (str.length() > 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    Modifier modifierM687paddingqDBjuR0$default117 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical centerVertically11111 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11114 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11111 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11114, centerVertically11111, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap111115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default117);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy11111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier111115, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-241165605);
                    if (z7) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                        String projectName118 = item.getProjectName();
                        Intrinsics.checkNotNull(projectName118);
                        str2 = str;
                        TextKt.m2375Text4IGK_g(projectName118, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                        if (str2.length() > 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                        }
                    } else {
                        str2 = str;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-241147482);
                    if (str2.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        long accent11111 = colors.getAccent();
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged2 = composerStartRestartGroup.changed(accent11111) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        list4 = list3;
                        TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                    } else {
                        list4 = list3;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    list4 = list3;
                }
            } else {
                Modifier modifierM687paddingqDBjuR0$default118 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                Alignment.Vertical centerVertically11112 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11115 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy11112 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11115, centerVertically11112, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap111116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default118);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy11112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl3.getInserting()) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                } else {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier111116, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                rowScopeInstance2 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-241165605);
                if (z7) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                    String projectName119 = item.getProjectName();
                    Intrinsics.checkNotNull(projectName119);
                    str2 = str;
                    TextKt.m2375Text4IGK_g(projectName119, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                    if (str2.length() > 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                    }
                } else {
                    str2 = str;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-241147482);
                if (str2.length() > 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    long accent11112 = colors.getAccent();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged2 = composerStartRestartGroup.changed(accent11112) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    list4 = list3;
                    TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                } else {
                    list4 = list3;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list2 = list4;
            z14 = z5;
            z15 = z6;
        } else {
            if (i9 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z3;
            }
            if (i6 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(621623683, i3, -1, "com.wangzan101.mika.chat.ui.ConversationRowContent (DrawerRows.kt:150)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            String title15 = item.getTitle();
            long accent11113 = colors.getAccent();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged = composerStartRestartGroup.changed(title15) | composerStartRestartGroup.changed(listEmptyList) | composerStartRestartGroup.changed(accent11113);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = ChatSearchKt.m7335highlightedmxwnekA(item.getTitle(), listEmptyList, colors.getAccent());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            AnnotatedString annotatedString15 = (AnnotatedString) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            if (z6) {
                z7 = false;
            } else {
                projectName = item.getProjectName();
                if (projectName != null) {
                    z17 = true;
                } else {
                    z17 = true;
                }
                if (z17) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion11113 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy15 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap111117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier111117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11113);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier111117, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical centerVertically11113 = Alignment.INSTANCE.getCenterVertically();
            f = 7;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11116 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion11114 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy11113 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11116, centerVertically11113, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap111118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier111118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11114);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy11113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier111118, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            rowScopeInstance = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1701273419);
            if (item.getRunning()) {
                BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), colors.getAccent(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1701270501);
            if (item.getPinned()) {
                i8 = 0;
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getPin(), StringResources_androidKt.stringResource(R.string.drawer_pinned_mark, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-pin"), colors.getInk3(), composerStartRestartGroup, 390, 0);
            } else {
                i8 = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1701265355);
            if (z6) {
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-project"), colors.getInk3(), composerStartRestartGroup, 390, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1701258464);
            if (item.getBranch()) {
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getRoute(), StringResources_androidKt.stringResource(R.string.chat_branch_origin, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-branch"), colors.getInk3(), composerStartRestartGroup, 390, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1701253193);
            if (item.getArchived()) {
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getArchive(), StringResources_androidKt.stringResource(R.string.drawer_archived, composerStartRestartGroup, i8), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(14)), "conversation-archived"), colors.getInk3(), composerStartRestartGroup, 390, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier.Companion companion11115 = Modifier.INSTANCE;
            if (item.getSite() == null) {
                z8 = 1;
            } else {
                z8 = i8;
            }
            Modifier modifierWeight15 = rowScopeInstance.weight(companion11115, 1.0f, z8);
            if (item.getCurrent()) {
                conversationTitle = DrawerStylesKt.getConversationTitleCurrent();
            } else {
                conversationTitle = DrawerStylesKt.getConversationTitle();
            }
            list3 = listEmptyList;
            TextKt.m2376TextIbK3jfQ(annotatedString15, modifierWeight15, colors.getInk(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, conversationTitle, composerStartRestartGroup, 0, 3120, 120824);
            composerStartRestartGroup.startReplaceGroup(-1701240329);
            if (item.getSite() != null) {
                TextKt.m2375Text4IGK_g(PageAskCopy.INSTANCE.getWEB(), TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, colors.getAccentSoft(), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM())), Dp.m6302constructorimpl(6), 0.0f, 2, null), "conversation-web"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTag(), composerStartRestartGroup, 0, 1575936, 57336);
                z9 = false;
                BoxKt.Box(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            } else {
                z9 = false;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1701228357);
            if (item.getTime().length() > 0) {
                z10 = true;
            } else {
                z10 = z9;
            }
            if (z10) {
                TextKt.m2375Text4IGK_g(item.getTime(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null), "conversation-time"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 48, 1576320, 53240);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            subtitle = item.getSubtitle();
            if (subtitle.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                subtitle = "";
            }
            str = subtitle;
            composerStartRestartGroup.startReplaceGroup(-1427660727);
            if (!z7) {
                if (str.length() > 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    Modifier modifierM687paddingqDBjuR0$default119 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                    Alignment.Vertical centerVertically11114 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11117 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11114 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11117, centerVertically11114, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap111119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default119);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy11114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier111119, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-241165605);
                    if (z7) {
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                        String projectName1110 = item.getProjectName();
                        Intrinsics.checkNotNull(projectName1110);
                        str2 = str;
                        TextKt.m2375Text4IGK_g(projectName1110, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                        if (str2.length() > 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                        }
                    } else {
                        str2 = str;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-241147482);
                    if (str2.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        long accent11114 = colors.getAccent();
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        zChanged2 = composerStartRestartGroup.changed(accent11114) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        list4 = list3;
                        TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                    } else {
                        list4 = list3;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    list4 = list3;
                }
            } else {
                Modifier modifierM687paddingqDBjuR0$default1110 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null);
                Alignment.Vertical centerVertically11115 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11118 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy11115 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11118, centerVertically11115, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default1110);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy11115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl3.getInserting()) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                } else {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1111110, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                rowScopeInstance2 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-241165605);
                if (z7) {
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getFolder(), StringResources_androidKt.stringResource(R.string.chat_project_shared, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), "conversation-project"), colors.getInk2(), composerStartRestartGroup, 390, 0);
                    String projectName1111 = item.getProjectName();
                    Intrinsics.checkNotNull(projectName1111);
                    str2 = str;
                    TextKt.m2375Text4IGK_g(projectName1111, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 1575984, 55288);
                    if (str2.length() > 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        TextKt.m2375Text4IGK_g("·", (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 6, 1572864, 65530);
                    }
                } else {
                    str2 = str;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-241147482);
                if (str2.length() > 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    long accent11115 = colors.getAccent();
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged2 = composerStartRestartGroup.changed(accent11115) | composerStartRestartGroup.changed(str2) | composerStartRestartGroup.changed(list3);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = ChatSearchKt.m7335highlightedmxwnekA(str2, list3, colors.getAccent());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    list4 = list3;
                    TextKt.m2376TextIbK3jfQ((AnnotatedString) objRememberedValue2, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, !z7), colors.getInk3(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, null, null, DrawerStylesKt.getConversationTime(), composerStartRestartGroup, 0, 12586032, 120824);
                } else {
                    list4 = list3;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            list2 = list4;
            z14 = z5;
            z15 = z6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final List list12 = list2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRowsKt.ConversationRowContent$lambda$12(item, list12, z14, z15, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void RenameConversationDialog(final String title, final Function1<? super String, Unit> onSave, final Function0<Unit> onDismiss, Composer composer, int i) {
        int i2;
        Continuation continuation;
        Composer composer2;
        final int i3;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1417904248);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSave) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1417904248, i4, -1, "com.wangzan101.mika.chat.ui.RenameConversationDialog (DrawerRows.kt:200)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i4 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                continuation = null;
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(title, TextRangeKt.TextRange(0, title.length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                continuation = null;
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            DrawerRowsKt$RenameConversationDialog$1$1 drawerRowsKt$RenameConversationDialog$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (drawerRowsKt$RenameConversationDialog$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                drawerRowsKt$RenameConversationDialog$1$1RememberedValue = new DrawerRowsKt$RenameConversationDialog$1$1(focusRequester, continuation);
                composerStartRestartGroup.updateRememberedValue(drawerRowsKt$RenameConversationDialog$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) drawerRowsKt$RenameConversationDialog$1$1RememberedValue, composerStartRestartGroup, 6);
            final boolean z2 = !StringsKt.isBlank(RenameConversationDialog$lambda$14(mutableState).getText());
            composer2 = composerStartRestartGroup;
            i3 = i;
            function0 = onDismiss;
            DialogKt.MikaDialog(onDismiss, null, ComposableSingletons$DrawerRowsKt.INSTANCE.getLambda$334590449$app_release(), ComposableLambdaKt.rememberComposableLambda(-139435534, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt.RenameConversationDialog.2

                /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DrawerRowsKt$RenameConversationDialog$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: DrawerRows.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ FocusRequester $focus;
                    final /* synthetic */ boolean $ok;
                    final /* synthetic */ Function1<String, Unit> $onSave;
                    final /* synthetic */ MutableState<TextFieldValue> $value$delegate;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(FocusRequester focusRequester, boolean z, Function1<? super String, Unit> function1, MutableState<TextFieldValue> mutableState) {
                        this.$focus = focusRequester;
                        this.$ok = z;
                        this.$onSave = function1;
                        this.$value$delegate = mutableState;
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
                            ComposerKt.traceEventStart(1208958390, i, -1, "com.wangzan101.mika.chat.ui.RenameConversationDialog.<anonymous>.<anonymous> (DrawerRows.kt:210)");
                        }
                        TextFieldValue textFieldValueRenameConversationDialog$lambda$14 = DrawerRowsKt.RenameConversationDialog$lambda$14(this.$value$delegate);
                        Modifier modifierTestTag = TestTagKt.testTag(KeyboardDismissKt.keepsKeyboard(FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), this.$focus), composer, 0), "rename-conversation-field");
                        KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.INSTANCE.m5966getDoneeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
                        composer.startReplaceGroup(-1746271574);
                        boolean zChanged = composer.changed(this.$ok) | composer.changed(this.$onSave) | composer.changed(this.$value$delegate);
                        final boolean z = this.$ok;
                        final Function1<String, Unit> function1 = this.$onSave;
                        final MutableState<TextFieldValue> mutableState = this.$value$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$RenameConversationDialog$2$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DrawerRowsKt.C12252.AnonymousClass1.invoke$lambda$1$lambda$0(z, function1, mutableState, (KeyboardActionScope) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        KeyboardActions keyboardActions = new KeyboardActions((Function1) objRememberedValue, null, null, null, null, null, 62, null);
                        composer.startReplaceGroup(5004770);
                        boolean zChanged2 = composer.changed(this.$value$delegate);
                        final MutableState<TextFieldValue> mutableState2 = this.$value$delegate;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$RenameConversationDialog$2$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DrawerRowsKt.C12252.AnonymousClass1.invoke$lambda$3$lambda$2(mutableState2, (TextFieldValue) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        TextFieldsKt.MikaTextField(textFieldValueRenameConversationDialog$lambda$14, (Function1<? super TextFieldValue, Unit>) objRememberedValue2, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, keyboardActions, true, 0, 0, composer, 0, 12779520, 819192);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, TextFieldValue it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        DrawerRowsKt.RenameConversationDialog$lambda$15(mutableState, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(boolean z, Function1 function1, MutableState mutableState, KeyboardActionScope KeyboardActions) {
                        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
                        if (z) {
                            function1.invoke(StringsKt.trim((CharSequence) DrawerRowsKt.RenameConversationDialog$lambda$14(mutableState).getText()).toString());
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i5) {
                    if ((i5 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-139435534, i5, -1, "com.wangzan101.mika.chat.ui.RenameConversationDialog.<anonymous> (DrawerRows.kt:209)");
                    }
                    KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(1208958390, true, new AnonymousClass1(focusRequester, z2, onSave, mutableState), composer3, 54), composer3, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-613461517, true, new C12263(onSave, mutableState, z2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1087487500, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt.RenameConversationDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i5) {
                    if ((i5 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1087487500, i5, -1, "com.wangzan101.mika.chat.ui.RenameConversationDialog.<anonymous> (DrawerRows.kt:223)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$DrawerRowsKt.INSTANCE.getLambda$1776420209$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composer2, ((i4 >> 6) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            i3 = i;
            function0 = onDismiss;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRowsKt.RenameConversationDialog$lambda$18(title, onSave, function0, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue RenameConversationDialog$lambda$14(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DrawerRowsKt$RenameConversationDialog$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DrawerRows.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C12263 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ boolean $ok;
        final /* synthetic */ Function1<String, Unit> $onSave;
        final /* synthetic */ MutableState<TextFieldValue> $value$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C12263(Function1<? super String, Unit> function1, MutableState<TextFieldValue> mutableState, boolean z) {
            this.$onSave = function1;
            this.$value$delegate = mutableState;
            this.$ok = z;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, MutableState mutableState) {
            function1.invoke(StringsKt.trim((CharSequence) DrawerRowsKt.RenameConversationDialog$lambda$14(mutableState).getText()).toString());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-613461517, i, -1, "com.wangzan101.mika.chat.ui.RenameConversationDialog.<anonymous> (DrawerRows.kt:219)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onSave) | composer.changed(this.$value$delegate);
            final Function1<String, Unit> function1 = this.$onSave;
            final MutableState<TextFieldValue> mutableState = this.$value$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$RenameConversationDialog$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrawerRowsKt.C12263.invoke$lambda$1$lambda$0(function1, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "confirm-rename-conversation"), this.$ok, null, null, null, null, null, null, ComposableSingletons$DrawerRowsKt.INSTANCE.m7412getLambda$2044521104$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void DeleteConversationDialog(final String title, final DeleteImpact impact, final Function0<Unit> onConfirm, final Function0<Unit> onDismiss, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(impact, "impact");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(204047181);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(impact) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onConfirm) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(204047181, i2, -1, "com.wangzan101.mika.chat.ui.DeleteConversationDialog (DrawerRows.kt:232)");
            }
            String[] strArr = new String[3];
            strArr[0] = StringResources_androidKt.stringResource(R.string.drawer_delete_body, new Object[]{title}, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1479147139);
            String strStringResource = impact.getRunningTask() ? StringResources_androidKt.stringResource(R.string.drawer_delete_running, composerStartRestartGroup, 0) : null;
            composerStartRestartGroup.endReplaceGroup();
            strArr[1] = strStringResource;
            strArr[2] = impact.getSchedules() > 0 ? UiTextKt.trPlural(R.plurals.drawer_delete_schedules, impact.getSchedules(), new Object[0]) : null;
            final String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null);
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(onDismiss, null, ComposableSingletons$DrawerRowsKt.INSTANCE.getLambda$1288012676$app_release(), ComposableLambdaKt.rememberComposableLambda(-1129685725, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt.DeleteConversationDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1129685725, i3, -1, "com.wangzan101.mika.chat.ui.DeleteConversationDialog.<anonymous> (DrawerRows.kt:241)");
                    }
                    TextKt.m2375Text4IGK_g(strJoinToString$default, TestTagKt.testTag(Modifier.INSTANCE, "delete-conversation-body"), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131068);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(747583170, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt.DeleteConversationDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(747583170, i3, -1, "com.wangzan101.mika.chat.ui.DeleteConversationDialog.<anonymous> (DrawerRows.kt:243)");
                    }
                    ButtonKt.TextButton(onConfirm, TestTagKt.testTag(Modifier.INSTANCE, "confirm-delete-conversation"), false, null, null, null, null, null, null, ComposableSingletons$DrawerRowsKt.INSTANCE.m7411getLambda$157563291$app_release(), composer3, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1670115231, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt.DeleteConversationDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1670115231, i3, -1, "com.wangzan101.mika.chat.ui.DeleteConversationDialog.<anonymous> (DrawerRows.kt:247)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$DrawerRowsKt.INSTANCE.getLambda$1719705604$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i2 >> 9) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRowsKt.DeleteConversationDialog$lambda$19(title, impact, onConfirm, onDismiss, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void DeleteManyConversationsDialog(final int i, final int i2, final int i3, final Function0<Unit> onConfirm, final Function0<Unit> onDismiss, Composer composer, final int i4) {
        int i5;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(720635442);
        if ((i4 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onConfirm) ? 2048 : 1024;
        }
        if ((i4 & CpioConstants.C_ISBLK) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onDismiss) ? 16384 : 8192;
        }
        if ((i5 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(720635442, i5, -1, "com.wangzan101.mika.chat.ui.DeleteManyConversationsDialog (DrawerRows.kt:259)");
            }
            String[] strArr = new String[3];
            strArr[0] = UiTextKt.trPlural(R.plurals.drawer_delete_many_body, i, Integer.valueOf(i));
            strArr[1] = i2 > 0 ? UiTextKt.trPlural(R.plurals.drawer_delete_many_running, i2, Integer.valueOf(i2)) : null;
            strArr[2] = i3 > 0 ? UiTextKt.trPlural(R.plurals.drawer_delete_many_schedules, i3, Integer.valueOf(i3)) : null;
            final String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null);
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(onDismiss, null, ComposableSingletons$DrawerRowsKt.INSTANCE.m7413getLambda$718288549$app_release(), ComposableLambdaKt.rememberComposableLambda(-1612223460, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt.DeleteManyConversationsDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i6) {
                    if ((i6 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1612223460, i6, -1, "com.wangzan101.mika.chat.ui.DeleteManyConversationsDialog.<anonymous> (DrawerRows.kt:268)");
                    }
                    TextKt.m2375Text4IGK_g(strJoinToString$default, TestTagKt.testTag(Modifier.INSTANCE, "delete-many-conversation-body"), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 131068);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1788808925, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt.DeleteManyConversationsDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i6) {
                    if ((i6 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1788808925, i6, -1, "com.wangzan101.mika.chat.ui.DeleteManyConversationsDialog.<anonymous> (DrawerRows.kt:270)");
                    }
                    ButtonKt.TextButton(onConfirm, TestTagKt.testTag(Modifier.INSTANCE, "confirm-delete-many-conversation"), false, null, null, null, null, null, null, ComposableSingletons$DrawerRowsKt.INSTANCE.getLambda$2036750874$app_release(), composer3, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(894874014, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt.DeleteManyConversationsDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i6) {
                    if ((i6 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(894874014, i6, -1, "com.wangzan101.mika.chat.ui.DeleteManyConversationsDialog.<anonymous> (DrawerRows.kt:275)");
                    }
                    ButtonKt.TextButton(onDismiss, TestTagKt.testTag(Modifier.INSTANCE, "dismiss-delete-many-conversation"), false, null, null, null, null, null, null, ComposableSingletons$DrawerRowsKt.INSTANCE.getLambda$1142815963$app_release(), composer3, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i5 >> 12) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrawerRowsKt.DeleteManyConversationsDialog$lambda$20(i, i2, i3, onConfirm, onDismiss, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RenameConversationDialog$lambda$15(MutableState<TextFieldValue> mutableState, TextFieldValue textFieldValue) {
        mutableState.setValue(textFieldValue);
    }
}
