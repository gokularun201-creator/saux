package com.wangzan101.mika.capsule;

import android.graphics.Bitmap;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.chat.ui.ScreenCopy;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.LogoKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: CapsuleCardFrames.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\t¢\u0006\u0002\b\nH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0001¢\u0006\u0002\u0010\u0015\u001a%\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0001¢\u0006\u0002\u0010\u0019\u001a+\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001fH\u0003¢\u0006\u0002\u0010 \u001a!\u0010!\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\"\u0010#\u001a\u0085\u0001\u0010$\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0011\u001a\u00020\u00122\u001b\u0010(\u001a\u0017\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0007¢\u0006\u0002\b\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0011\u0010*\u001a\r\u0012\u0004\u0012\u00020\u00010\u001f¢\u0006\u0002\b\t2\b\b\u0002\u0010+\u001a\u00020,2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001fH\u0001¢\u0006\u0004\b.\u0010/\u001a9\u00100\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u0002012\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0001¢\u0006\u0004\b2\u00103\u001a'\u00105\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u0001062\u0006\u00107\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\u00108\"\u000e\u00104\u001a\u00020)X\u0082T¢\u0006\u0002\n\u0000¨\u00069²\u0006\n\u0010:\u001a\u00020)X\u008a\u0084\u0002"}, d2 = {"CardFrame", "", "height", "Landroidx/compose/ui/unit/Dp;", "fixed", "", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "CardFrame-Kz89ssw", "(FZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Header", TerminalActivity.EXTRA_TITLE, "", "sub", "actions", "Lcom/wangzan101/mika/capsule/CardActions;", "handle", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/capsule/CardActions;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "IdleHeader", "card", "Lcom/wangzan101/mika/capsule/CardView$Chat;", "(Lcom/wangzan101/mika/capsule/CardView$Chat;Lcom/wangzan101/mika/capsule/CardActions;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "IconButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "QuitCard", "QuitCard-rAjV9yQ", "(Lcom/wangzan101/mika/capsule/CardActions;FLandroidx/compose/runtime/Composer;II)V", "Detail", "Lcom/wangzan101/mika/capsule/CardView$Detail;", "preview", "Landroid/graphics/Bitmap;", "elapsed", "", "input", "queuedCount", "", "onQueued", "Detail-gNPyAyM", "(Lcom/wangzan101/mika/capsule/CardView$Detail;Landroid/graphics/Bitmap;Lcom/wangzan101/mika/capsule/CardActions;Lkotlin/jvm/functions/Function3;FLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "KeptCard", "Lcom/wangzan101/mika/capsule/CardView$Kept;", "KeptCard--jt2gSs", "(Lcom/wangzan101/mika/capsule/CardView$Kept;Landroid/graphics/Bitmap;Lcom/wangzan101/mika/capsule/CardActions;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "KEPT_TICK_MS", "Pinned", "Lcom/wangzan101/mika/capsule/CardContent;", "key", "(Lcom/wangzan101/mika/capsule/CardContent;Ljava/lang/String;Lcom/wangzan101/mika/capsule/CardActions;Landroidx/compose/runtime/Composer;I)V", "app_release", MainScreenWatch.KEY_NOW}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleCardFramesKt {
    private static final long KEPT_TICK_MS = 30000;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardFrame_Kz89ssw$lambda$0(float f, boolean z, Function3 function3, int i, int i2, Composer composer, int i3) {
        m7129CardFrameKz89ssw(f, z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Detail_gNPyAyM$lambda$21(CardView.Detail detail, Bitmap bitmap, CardActions cardActions, Function3 function3, float f, Modifier modifier, Function2 function2, int i, Function0 function0, int i2, int i3, Composer composer, int i4) {
        m7130DetailgNPyAyM(detail, bitmap, cardActions, function3, f, modifier, function2, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$7(String str, String str2, CardActions cardActions, Modifier modifier, int i, Composer composer, int i2) {
        Header(str, str2, cardActions, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconButton$lambda$19(ImageVector imageVector, String str, Function0 function0, int i, Composer composer, int i2) {
        IconButton(imageVector, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdleHeader$lambda$15(CardView.Chat chat, CardActions cardActions, Modifier modifier, int i, Composer composer, int i2) {
        IdleHeader(chat, cardActions, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit KeptCard__jt2gSs$lambda$24(CardView.Kept kept, Bitmap bitmap, CardActions cardActions, float f, Modifier modifier, int i, Composer composer, int i2) {
        m7131KeptCardjt2gSs(kept, bitmap, cardActions, f, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Pinned$lambda$39(CardContent cardContent, String str, CardActions cardActions, int i, Composer composer, int i2) {
        Pinned(cardContent, str, cardActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuitCard_rAjV9yQ$lambda$20(CardActions cardActions, float f, int i, int i2, Composer composer, int i3) {
        m7132QuitCardrAjV9yQ(cardActions, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CardFrame-Kz89ssw, reason: not valid java name */
    public static final void m7129CardFrameKz89ssw(final float f, boolean z, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1018654026);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                z = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1018654026, i3, -1, "com.wangzan101.mika.capsule.CardFrame (CapsuleCardFrames.kt:63)");
            }
            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(CapsuleContentKt.glass(SizeKt.m733width3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "capsule-card"), CapsuleCardContentKt.cardWidth(composerStartRestartGroup, 0)).then(z ? SizeKt.m714height3ABfNKs(Modifier.INSTANCE, f) : SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, f, 1, null)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), CapsuleCardContentKt.getCardShape(), false), Dp.m6302constructorimpl(12));
            int i5 = (i3 << 3) & 7168;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            content.invoke(ColumnScopeInstance.INSTANCE, composerStartRestartGroup, Integer.valueOf(((i5 >> 6) & 112) | 6));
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
        final boolean z2 = z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardFramesKt.CardFrame_Kz89ssw$lambda$0(f, z2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x036d  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x0300  */
    /* JADX WARN: Code duplicated, block: B:88:0x0327  */
    /* JADX WARN: Code duplicated, block: B:94:0x0334  */
    /* JADX WARN: Code duplicated, block: B:97:0x033c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0344  */
    public static final void Header(final String title, final String sub, final CardActions actions, final Modifier handle, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Object obj;
        boolean z;
        CapsuleCardFramesKt$Header$1$3$1 capsuleCardFramesKt$Header$1$3$1RememberedValue;
        boolean z2;
        CapsuleCardFramesKt$Header$1$4$1 capsuleCardFramesKt$Header$1$4$1RememberedValue;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Composer composerStartRestartGroup = composer.startRestartGroup(359475764);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(sub) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(handle) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(359475764, i3, -1, "com.wangzan101.mika.capsule.Header (CapsuleCardFrames.kt:74)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(handle, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            LogoKt.m9147MikaLogoeFhSheU(Dp.m6302constructorimpl(28), null, Dp.m6302constructorimpl(14), composerStartRestartGroup, 390, 2);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CapsuleCardFramesKt.Header$lambda$6$lambda$2$lambda$1((SemanticsPropertyReceiver) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierWeight$default, true, (Function1) objRememberedValue);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(title, (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getTitle(), composerStartRestartGroup, i3 & 14, 1575984, 55290);
            TextKt.m2375Text4IGK_g(sub, (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getSub(), composerStartRestartGroup, (i3 >> 3) & 14, 1575984, 55290);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ImageVector power = MikaIcons.INSTANCE.getPower();
            String strTr = UiTextKt.tr(R.string.quit_title, new Object[0]);
            composer2 = composerStartRestartGroup;
            composer2.startReplaceGroup(5004770);
            int i4 = i3 & 896;
            if (i4 != 256) {
                if ((i3 & 512) != 0) {
                    obj = actions;
                    if (composer2.changedInstance(obj)) {
                    }
                    capsuleCardFramesKt$Header$1$3$1RememberedValue = composer2.rememberedValue();
                    if (!z || capsuleCardFramesKt$Header$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        capsuleCardFramesKt$Header$1$3$1RememberedValue = new CapsuleCardFramesKt$Header$1$3$1(obj);
                        composer2.updateRememberedValue(capsuleCardFramesKt$Header$1$3$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    IconButton(power, strTr, (Function0) ((KFunction) capsuleCardFramesKt$Header$1$3$1RememberedValue), composer2, 6);
                    ImageVector close = MikaIcons.INSTANCE.getClose();
                    String collapse = CardCopy.INSTANCE.getCOLLAPSE();
                    composer2.startReplaceGroup(5004770);
                    if (i4 != 256 || ((i3 & 512) != 0 && composer2.changedInstance(obj))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    capsuleCardFramesKt$Header$1$4$1RememberedValue = composer2.rememberedValue();
                    if (!z2 || capsuleCardFramesKt$Header$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        capsuleCardFramesKt$Header$1$4$1RememberedValue = new CapsuleCardFramesKt$Header$1$4$1(obj);
                        composer2.updateRememberedValue(capsuleCardFramesKt$Header$1$4$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    IconButton(close, collapse, (Function0) ((KFunction) capsuleCardFramesKt$Header$1$4$1RememberedValue), composer2, 6);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    obj = actions;
                }
                z = false;
                capsuleCardFramesKt$Header$1$3$1RememberedValue = composer2.rememberedValue();
                if (!z) {
                    capsuleCardFramesKt$Header$1$3$1RememberedValue = new CapsuleCardFramesKt$Header$1$3$1(obj);
                    composer2.updateRememberedValue(capsuleCardFramesKt$Header$1$3$1RememberedValue);
                } else {
                    capsuleCardFramesKt$Header$1$3$1RememberedValue = new CapsuleCardFramesKt$Header$1$3$1(obj);
                    composer2.updateRememberedValue(capsuleCardFramesKt$Header$1$3$1RememberedValue);
                }
                composer2.endReplaceGroup();
                IconButton(power, strTr, (Function0) ((KFunction) capsuleCardFramesKt$Header$1$3$1RememberedValue), composer2, 6);
                ImageVector close2 = MikaIcons.INSTANCE.getClose();
                String collapse2 = CardCopy.INSTANCE.getCOLLAPSE();
                composer2.startReplaceGroup(5004770);
                if (i4 != 256) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                capsuleCardFramesKt$Header$1$4$1RememberedValue = composer2.rememberedValue();
                if (!z2) {
                    capsuleCardFramesKt$Header$1$4$1RememberedValue = new CapsuleCardFramesKt$Header$1$4$1(obj);
                    composer2.updateRememberedValue(capsuleCardFramesKt$Header$1$4$1RememberedValue);
                } else {
                    capsuleCardFramesKt$Header$1$4$1RememberedValue = new CapsuleCardFramesKt$Header$1$4$1(obj);
                    composer2.updateRememberedValue(capsuleCardFramesKt$Header$1$4$1RememberedValue);
                }
                composer2.endReplaceGroup();
                IconButton(close2, collapse2, (Function0) ((KFunction) capsuleCardFramesKt$Header$1$4$1RememberedValue), composer2, 6);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                obj = actions;
            }
            z = true;
            capsuleCardFramesKt$Header$1$3$1RememberedValue = composer2.rememberedValue();
            if (!z) {
                capsuleCardFramesKt$Header$1$3$1RememberedValue = new CapsuleCardFramesKt$Header$1$3$1(obj);
                composer2.updateRememberedValue(capsuleCardFramesKt$Header$1$3$1RememberedValue);
            } else {
                capsuleCardFramesKt$Header$1$3$1RememberedValue = new CapsuleCardFramesKt$Header$1$3$1(obj);
                composer2.updateRememberedValue(capsuleCardFramesKt$Header$1$3$1RememberedValue);
            }
            composer2.endReplaceGroup();
            IconButton(power, strTr, (Function0) ((KFunction) capsuleCardFramesKt$Header$1$3$1RememberedValue), composer2, 6);
            ImageVector close3 = MikaIcons.INSTANCE.getClose();
            String collapse3 = CardCopy.INSTANCE.getCOLLAPSE();
            composer2.startReplaceGroup(5004770);
            if (i4 != 256) {
                z2 = true;
            } else {
                z2 = true;
            }
            capsuleCardFramesKt$Header$1$4$1RememberedValue = composer2.rememberedValue();
            if (!z2) {
                capsuleCardFramesKt$Header$1$4$1RememberedValue = new CapsuleCardFramesKt$Header$1$4$1(obj);
                composer2.updateRememberedValue(capsuleCardFramesKt$Header$1$4$1RememberedValue);
            } else {
                capsuleCardFramesKt$Header$1$4$1RememberedValue = new CapsuleCardFramesKt$Header$1$4$1(obj);
                composer2.updateRememberedValue(capsuleCardFramesKt$Header$1$4$1RememberedValue);
            }
            composer2.endReplaceGroup();
            IconButton(close3, collapse3, (Function0) ((KFunction) capsuleCardFramesKt$Header$1$4$1RememberedValue), composer2, 6);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return CapsuleCardFramesKt.Header$lambda$7(title, sub, actions, handle, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$6$lambda$2$lambda$1(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    public static final void IdleHeader(final CardView.Chat card, final CardActions actions, final Modifier handle, Composer composer, final int i) {
        int i2;
        String new_chat;
        Composer composer2;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1200898266);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(card) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(handle) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1200898266, i3, -1, "com.wangzan101.mika.capsule.IdleHeader (CapsuleCardFrames.kt:89)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            boolean z = (card.getFresh() || card.getConversationId() == null) ? false : true;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(handle, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            final boolean z2 = z;
            LogoKt.m9147MikaLogoeFhSheU(Dp.m6302constructorimpl(28), null, Dp.m6302constructorimpl(14), composerStartRestartGroup, 390, 2);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            if (z2) {
                int i4 = R.string.card_continuing;
                String title = card.getTitle();
                if (title == null) {
                    title = "";
                }
                String strPlain = ScreenCopy.INSTANCE.plain(title);
                if (strPlain.length() > 12) {
                    strPlain = StringsKt.take(strPlain, 12) + "…";
                }
                new_chat = UiTextKt.tr(i4, strPlain);
            } else {
                new_chat = CardCopy.INSTANCE.getNEW_CHAT();
            }
            TextKt.m2375Text4IGK_g(new_chat, rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, CapsuleCardContentKt.getTitle(), composerStartRestartGroup, 0, 1575984, 55288);
            composerStartRestartGroup.startReplaceGroup(120139505);
            if (card.getConversationId() != null) {
                TextStyle sub = CapsuleCardContentKt.getSub();
                long ink3 = colors.getInk3();
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(" · ", (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, sub, composer2, 6, 1572864, 65530);
                CardCopy cardCopy = CardCopy.INSTANCE;
                String new_chat2 = z2 ? cardCopy.getNEW_CHAT() : cardCopy.getCONTINUE_LAST();
                composer2.startReplaceGroup(-1633490746);
                boolean zChanged = composer2.changed(z2) | ((i3 & 112) == 32 || ((i3 & 64) != 0 && composer2.changedInstance(actions)));
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CapsuleCardFramesKt.IdleHeader$lambda$14$lambda$11$lambda$10$lambda$9(actions, z2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceGroup();
                CapsuleCardPartsKt.m7137TextLink3IgeMak(new_chat2, 0L, (Function0) objRememberedValue, composer2, 0, 2);
            } else {
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ImageVector power = MikaIcons.INSTANCE.getPower();
            String strTr = UiTextKt.tr(R.string.quit_title, new Object[0]);
            composer2.startReplaceGroup(5004770);
            int i5 = i3 & 112;
            boolean z3 = i5 == 32 || ((i3 & 64) != 0 && composer2.changedInstance(actions));
            CapsuleCardFramesKt$IdleHeader$1$2$1 capsuleCardFramesKt$IdleHeader$1$2$1RememberedValue = composer2.rememberedValue();
            if (z3 || capsuleCardFramesKt$IdleHeader$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                capsuleCardFramesKt$IdleHeader$1$2$1RememberedValue = new CapsuleCardFramesKt$IdleHeader$1$2$1(actions);
                composer2.updateRememberedValue(capsuleCardFramesKt$IdleHeader$1$2$1RememberedValue);
            }
            composer2.endReplaceGroup();
            IconButton(power, strTr, (Function0) ((KFunction) capsuleCardFramesKt$IdleHeader$1$2$1RememberedValue), composer2, 6);
            ImageVector close = MikaIcons.INSTANCE.getClose();
            String collapse = CardCopy.INSTANCE.getCOLLAPSE();
            composer2.startReplaceGroup(5004770);
            boolean z4 = i5 == 32 || ((i3 & 64) != 0 && composer2.changedInstance(actions));
            CapsuleCardFramesKt$IdleHeader$1$3$1 capsuleCardFramesKt$IdleHeader$1$3$1RememberedValue = composer2.rememberedValue();
            if (z4 || capsuleCardFramesKt$IdleHeader$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                capsuleCardFramesKt$IdleHeader$1$3$1RememberedValue = new CapsuleCardFramesKt$IdleHeader$1$3$1(actions);
                composer2.updateRememberedValue(capsuleCardFramesKt$IdleHeader$1$3$1RememberedValue);
            }
            composer2.endReplaceGroup();
            IconButton(close, collapse, (Function0) ((KFunction) capsuleCardFramesKt$IdleHeader$1$3$1RememberedValue), composer2, 6);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardFramesKt.IdleHeader$lambda$15(card, actions, handle, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdleHeader$lambda$14$lambda$11$lambda$10$lambda$9(CardActions cardActions, boolean z) {
        cardActions.freshChat(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IconButton(final ImageVector imageVector, final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1323582211);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1323582211, i2, -1, "com.wangzan101.mika.capsule.IconButton (CapsuleCardFrames.kt:110)");
            }
            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(32)), MikaShapes.INSTANCE.getPill()), false, str, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i2 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CapsuleCardFramesKt.IconButton$lambda$17$lambda$16(str, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default, false, (Function1) objRememberedValue, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default);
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
            IconKt.m1832Iconww6aTOc(imageVector, (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, (i2 & 14) | 432, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardFramesKt.IconButton$lambda$19(imageVector, str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconButton$lambda$17$lambda$16(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: QuitCard-rAjV9yQ, reason: not valid java name */
    public static final void m7132QuitCardrAjV9yQ(final CardActions actions, final float f, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(1025752625);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                f = Dp.INSTANCE.m6322getUnspecifiedD9Ej5fM();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1025752625, i3, -1, "com.wangzan101.mika.capsule.QuitCard (CapsuleCardFrames.kt:126)");
            }
            m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(1058320369, true, new CapsuleCardFramesKt$QuitCard$1(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), actions, UiTextKt.tr(R.string.quit_title, new Object[0])), composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardFramesKt.QuitCard_rAjV9yQ$lambda$20(actions, f, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0138  */
    /* JADX WARN: Code duplicated, block: B:105:0x013b  */
    /* JADX WARN: Code duplicated, block: B:106:0x013e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0142  */
    /* JADX WARN: Code duplicated, block: B:109:0x0146  */
    /* JADX WARN: Code duplicated, block: B:112:0x014e  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:90:0x010b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0111  */
    /* JADX WARN: Code duplicated, block: B:94:0x0117  */
    /* JADX WARN: Code duplicated, block: B:95:0x011a  */
    /* JADX INFO: renamed from: Detail-gNPyAyM, reason: not valid java name */
    public static final void m7130DetailgNPyAyM(final CardView.Detail card, final Bitmap bitmap, final CardActions actions, final Function3<? super Long, ? super Composer, ? super Integer, String> elapsed, final float f, final Modifier handle, final Function2<? super Composer, ? super Integer, Unit> input, int i, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Function0<Unit> function1;
        Composer composer2;
        final int i9;
        final Function0<Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(elapsed, "elapsed");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Intrinsics.checkNotNullParameter(input, "input");
        Composer composerStartRestartGroup = composer.startRestartGroup(974749756);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(card) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(bitmap) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(elapsed) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            i4 |= CpioConstants.C_ISBLK;
        } else if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i4 |= composerStartRestartGroup.changed(f) ? 16384 : 8192;
        }
        if ((i3 & 32) != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changed(handle) ? 131072 : 65536;
        }
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(input) ? 1048576 : 524288;
        }
        int i10 = i3 & 128;
        if (i10 == 0) {
            if ((12582912 & i2) == 0) {
                i5 = i;
                i4 |= composerStartRestartGroup.changed(i5) ? 8388608 : 4194304;
            }
            i6 = i3 & 256;
            if (i6 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i4 |= i7;
            }
            if ((i4 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                if (i10 != 0) {
                    i8 = 0;
                } else {
                    i8 = i5;
                }
                if (i6 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(974749756, i4, -1, "com.wangzan101.mika.capsule.Detail (CapsuleCardFrames.kt:157)");
                }
                MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                CardRun run = card.getRun();
                composer2 = composerStartRestartGroup;
                m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(-2059274628, true, new CapsuleCardFramesKt$Detail$1(run, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{CapsuleCards.INSTANCE.status(run.getKind()), elapsed.invoke(run.getStartedAt(), composerStartRestartGroup, Integer.valueOf((i4 >> 6) & 112))}), " · ", null, null, 0, null, null, 62, null), actions, handle, bitmap, i8, function1, input, card, colors), composer2, 54), composer2, ((i4 >> 12) & 14) | 432, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i9 = i8;
                function2 = function1;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function2 = function0;
                composer2 = composerStartRestartGroup;
                i9 = i5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleCardFramesKt.Detail_gNPyAyM$lambda$21(card, bitmap, actions, elapsed, f, handle, input, i9, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 12582912;
        i5 = i;
        i6 = i3 & 256;
        if (i6 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i7 = 67108864;
            } else {
                i7 = 33554432;
            }
            i4 |= i7;
        }
        if ((i4 & 38347923) == 38347922) {
            if (i10 != 0) {
                i8 = 0;
            } else {
                i8 = i5;
            }
            if (i6 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(974749756, i4, -1, "com.wangzan101.mika.capsule.Detail (CapsuleCardFrames.kt:157)");
            }
            MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            CardRun run2 = card.getRun();
            composer2 = composerStartRestartGroup;
            m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(-2059274628, true, new CapsuleCardFramesKt$Detail$1(run2, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{CapsuleCards.INSTANCE.status(run2.getKind()), elapsed.invoke(run2.getStartedAt(), composerStartRestartGroup, Integer.valueOf((i4 >> 6) & 112))}), " · ", null, null, 0, null, null, 62, null), actions, handle, bitmap, i8, function1, input, card, colors2), composer2, 54), composer2, ((i4 >> 12) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i9 = i8;
            function2 = function1;
        } else {
            if (i10 != 0) {
                i8 = 0;
            } else {
                i8 = i5;
            }
            if (i6 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(974749756, i4, -1, "com.wangzan101.mika.capsule.Detail (CapsuleCardFrames.kt:157)");
            }
            MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            CardRun run3 = card.getRun();
            composer2 = composerStartRestartGroup;
            m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(-2059274628, true, new CapsuleCardFramesKt$Detail$1(run3, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{CapsuleCards.INSTANCE.status(run3.getKind()), elapsed.invoke(run3.getStartedAt(), composerStartRestartGroup, Integer.valueOf((i4 >> 6) & 112))}), " · ", null, null, 0, null, null, 62, null), actions, handle, bitmap, i8, function1, input, card, colors3), composer2, 54), composer2, ((i4 >> 12) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i9 = i8;
            function2 = function1;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardFramesKt.Detail_gNPyAyM$lambda$21(card, bitmap, actions, elapsed, f, handle, input, i9, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: KeptCard--jt2gSs, reason: not valid java name */
    public static final void m7131KeptCardjt2gSs(final CardView.Kept card, final Bitmap bitmap, final CardActions actions, final float f, final Modifier handle, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Composer composerStartRestartGroup = composer.startRestartGroup(6322714);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(card) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bitmap) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(handle) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(6322714, i3, -1, "com.wangzan101.mika.capsule.KeptCard (CapsuleCardFrames.kt:212)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            KeptPage page = card.getPage();
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            Long lValueOf2 = Long.valueOf(page.getId());
            composerStartRestartGroup.startReplaceGroup(1849434622);
            CapsuleCardFramesKt$KeptCard$now$2$1 capsuleCardFramesKt$KeptCard$now$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (capsuleCardFramesKt$KeptCard$now$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                capsuleCardFramesKt$KeptCard$now$2$1RememberedValue = new CapsuleCardFramesKt$KeptCard$now$2$1(null);
                composerStartRestartGroup.updateRememberedValue(capsuleCardFramesKt$KeptCard$now$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            m7129CardFrameKz89ssw(f, false, ComposableLambdaKt.rememberComposableLambda(1567367258, true, new CapsuleCardFramesKt$KeptCard$1(page, actions, handle, SnapshotStateKt.produceState(lValueOf, lValueOf2, (Function2<? super ProduceStateScope<Long>, ? super Continuation<? super Unit>, ? extends Object>) capsuleCardFramesKt$KeptCard$now$2$1RememberedValue, composerStartRestartGroup, 0), bitmap, colors), composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 9) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardFramesKt.KeptCard__jt2gSs$lambda$24(card, bitmap, actions, f, handle, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Pinned(final CardContent cardContent, final String key, final CardActions actions, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1043353728);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? composerStartRestartGroup.changed(cardContent) : composerStartRestartGroup.changedInstance(cardContent) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(key) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(actions) : composerStartRestartGroup.changedInstance(actions) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1043353728, i2, -1, "com.wangzan101.mika.capsule.Pinned (CapsuleCardFrames.kt:258)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (cardContent instanceof CardContent.Takeover) {
                composerStartRestartGroup.startReplaceGroup(1210029787);
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(0)), composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(177582443);
                if (((CardContent.Takeover) cardContent).getCanTakeOver()) {
                    String take_over = CardCopy.INSTANCE.getTAKE_OVER();
                    ButtonKind buttonKind = ButtonKind.Primary;
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    boolean z = ((i2 & 896) == 256 || ((i2 & 512) != 0 && composerStartRestartGroup.changedInstance(actions))) | ((i2 & 112) == 32);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CapsuleCardFramesKt.Pinned$lambda$38$lambda$26$lambda$25(actions, key);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CapsuleCardPartsKt.Action(take_over, buttonKind, (Function0) objRememberedValue, composerStartRestartGroup, 48);
                }
                composerStartRestartGroup.endReplaceGroup();
                String stop = CardCopy.INSTANCE.getSTOP();
                ButtonKind buttonKind2 = ButtonKind.Tonal;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean z2 = ((i2 & 896) == 256 || ((i2 & 512) != 0 && composerStartRestartGroup.changedInstance(actions))) | ((i2 & 112) == 32);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CapsuleCardFramesKt.Pinned$lambda$38$lambda$28$lambda$27(actions, key);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                CapsuleCardPartsKt.Action(stop, buttonKind2, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
                composerStartRestartGroup.endReplaceGroup();
            } else if (cardContent instanceof CardContent.Confirm) {
                composerStartRestartGroup.startReplaceGroup(1210319885);
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(0)), composerStartRestartGroup, 6);
                String approve_once_only = CardCopy.INSTANCE.getAPPROVE_ONCE_ONLY();
                ButtonKind buttonKind3 = ButtonKind.Primary;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                int i3 = i2 & 896;
                int i4 = i2 & 112;
                int i5 = i2 & 14;
                boolean z3 = (i4 == 32) | (i3 == 256 || ((i2 & 512) != 0 && composerStartRestartGroup.changedInstance(actions))) | (i5 == 4 || ((i2 & 8) != 0 && composerStartRestartGroup.changedInstance(cardContent)));
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CapsuleCardFramesKt.Pinned$lambda$38$lambda$30$lambda$29(actions, key, cardContent);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                CapsuleCardPartsKt.Action(approve_once_only, buttonKind3, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
                String decline = CardCopy.INSTANCE.getDECLINE();
                ButtonKind buttonKind4 = ButtonKind.Tonal;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean z4 = (i3 == 256 || ((i2 & 512) != 0 && composerStartRestartGroup.changedInstance(actions))) | (i4 == 32) | (i5 == 4 || ((i2 & 8) != 0 && composerStartRestartGroup.changedInstance(cardContent)));
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CapsuleCardFramesKt.Pinned$lambda$38$lambda$32$lambda$31(actions, key, cardContent);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                CapsuleCardPartsKt.Action(decline, buttonKind4, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                composerStartRestartGroup.endReplaceGroup();
            } else if (cardContent instanceof CardContent.Question) {
                composerStartRestartGroup.startReplaceGroup(1210622321);
                CardContent.Question question = (CardContent.Question) cardContent;
                if (!question.getOptions().isEmpty()) {
                    SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(0)), composerStartRestartGroup, 6);
                    for (final String str : question.getOptions()) {
                        ButtonKind buttonKind5 = ButtonKind.Tonal;
                        composerStartRestartGroup.startReplaceGroup(-1746271574);
                        boolean zChanged = ((i2 & 896) == 256 || ((i2 & 512) != 0 && composerStartRestartGroup.changedInstance(actions))) | ((i2 & 112) == 32) | composerStartRestartGroup.changed(str);
                        Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CapsuleCardFramesKt.Pinned$lambda$38$lambda$35$lambda$34$lambda$33(actions, key, str);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        CapsuleCardPartsKt.Action(str, buttonKind5, (Function0) objRememberedValue5, composerStartRestartGroup, 48);
                    }
                }
                composerStartRestartGroup.endReplaceGroup();
            } else if (cardContent instanceof CardContent.Held) {
                composerStartRestartGroup.startReplaceGroup(1210854480);
                if (((CardContent.Held) cardContent).getResumable()) {
                    SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(0)), composerStartRestartGroup, 6);
                    String resume = CardCopy.INSTANCE.getRESUME();
                    ButtonKind buttonKind6 = ButtonKind.Primary;
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    boolean z5 = ((i2 & 896) == 256 || ((i2 & 512) != 0 && composerStartRestartGroup.changedInstance(actions))) | ((i2 & 112) == 32);
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (z5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CapsuleCardFramesKt.Pinned$lambda$38$lambda$37$lambda$36(actions, key);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    CapsuleCardPartsKt.Action(resume, buttonKind6, (Function0) objRememberedValue6, composerStartRestartGroup, 48);
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(177613038);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleCardFramesKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleCardFramesKt.Pinned$lambda$39(cardContent, key, actions, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Pinned$lambda$38$lambda$26$lambda$25(CardActions cardActions, String str) {
        cardActions.takeOver(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Pinned$lambda$38$lambda$28$lambda$27(CardActions cardActions, String str) {
        cardActions.stop(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Pinned$lambda$38$lambda$30$lambda$29(CardActions cardActions, String str, CardContent cardContent) {
        cardActions.approve(str, ((CardContent.Confirm) cardContent).getKey());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Pinned$lambda$38$lambda$32$lambda$31(CardActions cardActions, String str, CardContent cardContent) {
        cardActions.decline(str, ((CardContent.Confirm) cardContent).getKey());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Pinned$lambda$38$lambda$35$lambda$34$lambda$33(CardActions cardActions, String str, String str2) {
        cardActions.answer(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Pinned$lambda$38$lambda$37$lambda$36(CardActions cardActions, String str) {
        cardActions.resume(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long KeptCard__jt2gSs$lambda$23(State<Long> state) {
        return state.getValue().longValue();
    }
}
