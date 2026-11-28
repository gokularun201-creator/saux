package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.content.FileProvider;
import com.wangzan101.mika.R;
import com.wangzan101.mika.about.MikaLinks;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.task.ui.TaskReportViewModel;
import com.wangzan101.mika.ui.MarkdownTextKt;
import com.wangzan101.mika.ui.theme.ColorsKt;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaType;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ShareCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a%\u0010\n\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¨\u0006\u0016"}, d2 = {"ShareCardContent", "", TaskService.EXTRA_GOAL, "", TaskService.EXTRA_ANSWER, "logo", "Landroidx/compose/ui/graphics/ImageBitmap;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/ImageBitmap;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ShareCardHost", "request", "Lcom/wangzan101/mika/chat/ui/ShareRequest;", "onDone", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/chat/ui/ShareRequest;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "saveShareCard", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "bitmap", "Landroid/graphics/Bitmap;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShareCardKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareCardContent$lambda$3(String str, String str2, ImageBitmap imageBitmap, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ShareCardContent(str, str2, imageBitmap, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareCardHost$lambda$11(ShareRequest shareRequest, Function0 function0, int i, Composer composer, int i2) {
        ShareCardHost(shareRequest, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:65:0x015a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0168  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:79:0x020c  */
    /* JADX WARN: Code duplicated, block: B:82:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0520  */
    /* JADX WARN: Code duplicated, block: B:91:0x052e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0609  */
    /* JADX WARN: Code duplicated, block: B:98:0x0614  */
    public static final void ShareCardContent(final String goal, final String answer, final ImageBitmap logo, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Composer composerM3335constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        Composer composer2;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Composer composerStartRestartGroup = composer.startRestartGroup(558393535);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(goal) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(answer) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(logo) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(558393535, i4, -1, "com.wangzan101.mika.chat.ui.ShareCardContent (ShareCard.kt:64)");
                }
                long ink = ColorsKt.getLightColors().getInk();
                long ink2 = ColorsKt.getLightColors().getInk2();
                long ink3 = ColorsKt.getLightColors().getInk3();
                Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(BackgroundKt.m238backgroundbw27NRU$default(modifier3, ColorsKt.getLightColors().getSurface(), null, 2, null), Dp.m6302constructorimpl(24));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ImageKt.m294Image5hnEew(logo, null, ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(40)), MikaShapes.INSTANCE.getChip()), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, ((i4 >> 6) & 14) | 25008, 232);
                SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(10)), composerStartRestartGroup, 6);
                TextStyle title = MikaType.INSTANCE.getTitle();
                TextKt.m2375Text4IGK_g("Mika", (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, title.m5813copyp1EtxEg((16777183 & 1) != 0 ? title.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? title.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? title.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? title.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? title.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? title.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? title.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? title.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? title.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? title.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? title.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? title.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? title.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? title.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? title.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? title.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? title.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? title.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? title.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? title.platformStyle : null, (16777183 & 1048576) != 0 ? title.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? title.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? title.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? title.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 390, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                float f = 20;
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composerStartRestartGroup, 6);
                String strStringResource = StringResources_androidKt.stringResource(R.string.share_card_question, composerStartRestartGroup, 0);
                TextStyle hint = MikaType.INSTANCE.getHint();
                TextKt.m2375Text4IGK_g(strStringResource, (Modifier) null, ColorsKt.getLightColors().getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint.platformStyle : null, (16777183 & 1048576) != 0 ? hint.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 384, 0, 65530);
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(3)), composerStartRestartGroup, 6);
                TextKt.m2375Text4IGK_g(goal, (Modifier) null, ink, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composerStartRestartGroup, (i4 & 14) | 384, 1572864, 65530);
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), composerStartRestartGroup, 6);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.share_card_answer, composerStartRestartGroup, 0);
                TextStyle hint2 = MikaType.INSTANCE.getHint();
                TextKt.m2375Text4IGK_g(strStringResource2, (Modifier) null, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint2.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint2.platformStyle : null, (16777183 & 1048576) != 0 ? hint2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint2.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 384, 0, 65530);
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), composerStartRestartGroup, 6);
                TextStyle body = MikaType.INSTANCE.getBody();
                MarkdownTextKt.MarkdownText(answer, body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : ink2, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null), null, false, false, composerStartRestartGroup, (i4 >> 3) & 14, 28);
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composerStartRestartGroup, 6);
                BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(1)), ColorsKt.getLightColors().getHair(), null, 2, null), composerStartRestartGroup, 6);
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), composerStartRestartGroup, 6);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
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
                if (!composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.share_card_made_by, composerStartRestartGroup, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 384, 1572864, 65528);
                TextStyle hint3 = MikaType.INSTANCE.getHint();
                TextKt.m2375Text4IGK_g(MikaLinks.REPO_LABEL, (Modifier) null, ink2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint3.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint3.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint3.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint3.platformStyle : null, (16777183 & 1048576) != 0 ? hint3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint3.paragraphStyle.getTextMotion() : null), composer2, 390, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ShareCardKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShareCardKt.ShareCardContent$lambda$3(goal, answer, logo, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 1171) == 1170) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(558393535, i4, -1, "com.wangzan101.mika.chat.ui.ShareCardContent (ShareCard.kt:64)");
            }
            long ink4 = ColorsKt.getLightColors().getInk();
            long ink5 = ColorsKt.getLightColors().getInk2();
            long ink6 = ColorsKt.getLightColors().getInk3();
            Modifier modifierM683padding3ABfNKs2 = PaddingKt.m683padding3ABfNKs(BackgroundKt.m238backgroundbw27NRU$default(modifier3, ColorsKt.getLightColors().getSurface(), null, 2, null), Dp.m6302constructorimpl(24));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs2);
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
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ImageKt.m294Image5hnEew(logo, null, ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(40)), MikaShapes.INSTANCE.getChip()), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, ((i4 >> 6) & 14) | 25008, 232);
            SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(10)), composerStartRestartGroup, 6);
            TextStyle title2 = MikaType.INSTANCE.getTitle();
            TextKt.m2375Text4IGK_g("Mika", (Modifier) null, ink4, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, title2.m5813copyp1EtxEg((16777183 & 1) != 0 ? title2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? title2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? title2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? title2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? title2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? title2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? title2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? title2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? title2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? title2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? title2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? title2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? title2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? title2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? title2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? title2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? title2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? title2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? title2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? title2.platformStyle : null, (16777183 & 1048576) != 0 ? title2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? title2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? title2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? title2.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 390, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float f2 = 20;
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composerStartRestartGroup, 6);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.share_card_question, composerStartRestartGroup, 0);
            TextStyle hint4 = MikaType.INSTANCE.getHint();
            TextKt.m2375Text4IGK_g(strStringResource3, (Modifier) null, ColorsKt.getLightColors().getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint4.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint4.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint4.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint4.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint4.platformStyle : null, (16777183 & 1048576) != 0 ? hint4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint4.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 384, 0, 65530);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(3)), composerStartRestartGroup, 6);
            TextKt.m2375Text4IGK_g(goal, (Modifier) null, ink4, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composerStartRestartGroup, (i4 & 14) | 384, 1572864, 65530);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), composerStartRestartGroup, 6);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.share_card_answer, composerStartRestartGroup, 0);
            TextStyle hint5 = MikaType.INSTANCE.getHint();
            TextKt.m2375Text4IGK_g(strStringResource4, (Modifier) null, ink6, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint5.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint5.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint5.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint5.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint5.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint5.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint5.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint5.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint5.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint5.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint5.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint5.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint5.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint5.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint5.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint5.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint5.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint5.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint5.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint5.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint5.platformStyle : null, (16777183 & 1048576) != 0 ? hint5.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint5.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint5.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint5.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 384, 0, 65530);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), composerStartRestartGroup, 6);
            TextStyle body2 = MikaType.INSTANCE.getBody();
            MarkdownTextKt.MarkdownText(answer, body2.m5813copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m5737getColor0d7_KjU() : ink5, (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null), null, false, false, composerStartRestartGroup, (i4 >> 3) & 14, 28);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composerStartRestartGroup, 6);
            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(1)), ColorsKt.getLightColors().getHair(), null, 2, null), composerStartRestartGroup, 6);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), composerStartRestartGroup, 6);
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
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
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl3.getInserting()) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            } else {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.share_card_made_by, composerStartRestartGroup, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), ink6, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 384, 1572864, 65528);
            TextStyle hint6 = MikaType.INSTANCE.getHint();
            TextKt.m2375Text4IGK_g(MikaLinks.REPO_LABEL, (Modifier) null, ink5, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint6.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint6.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint6.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint6.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint6.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint6.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint6.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint6.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint6.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint6.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint6.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint6.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint6.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint6.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint6.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint6.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint6.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint6.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint6.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint6.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint6.platformStyle : null, (16777183 & 1048576) != 0 ? hint6.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint6.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint6.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint6.paragraphStyle.getTextMotion() : null), composer2, 390, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        } else {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(558393535, i4, -1, "com.wangzan101.mika.chat.ui.ShareCardContent (ShareCard.kt:64)");
            }
            long ink7 = ColorsKt.getLightColors().getInk();
            long ink8 = ColorsKt.getLightColors().getInk2();
            long ink9 = ColorsKt.getLightColors().getInk3();
            Modifier modifierM683padding3ABfNKs3 = PaddingKt.m683padding3ABfNKs(BackgroundKt.m238backgroundbw27NRU$default(modifier3, ColorsKt.getLightColors().getSurface(), null, 2, null), Dp.m6302constructorimpl(24));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM683padding3ABfNKs3);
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
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion5 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically5, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion5);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ImageKt.m294Image5hnEew(logo, null, ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(40)), MikaShapes.INSTANCE.getChip()), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, ((i4 >> 6) & 14) | 25008, 232);
            SpacerKt.Spacer(SizeKt.m733width3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(10)), composerStartRestartGroup, 6);
            TextStyle title3 = MikaType.INSTANCE.getTitle();
            TextKt.m2375Text4IGK_g("Mika", (Modifier) null, ink7, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, title3.m5813copyp1EtxEg((16777183 & 1) != 0 ? title3.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? title3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? title3.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? title3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? title3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? title3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? title3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? title3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? title3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? title3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? title3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? title3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? title3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? title3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? title3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? title3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? title3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? title3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? title3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? title3.platformStyle : null, (16777183 & 1048576) != 0 ? title3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? title3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? title3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? title3.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 390, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float f3 = 20;
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f3)), composerStartRestartGroup, 6);
            String strStringResource5 = StringResources_androidKt.stringResource(R.string.share_card_question, composerStartRestartGroup, 0);
            TextStyle hint7 = MikaType.INSTANCE.getHint();
            TextKt.m2375Text4IGK_g(strStringResource5, (Modifier) null, ColorsKt.getLightColors().getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint7.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint7.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint7.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint7.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint7.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint7.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint7.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint7.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint7.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint7.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint7.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint7.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint7.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint7.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint7.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint7.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint7.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint7.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint7.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint7.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint7.platformStyle : null, (16777183 & 1048576) != 0 ? hint7.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint7.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint7.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint7.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 384, 0, 65530);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(3)), composerStartRestartGroup, 6);
            TextKt.m2375Text4IGK_g(goal, (Modifier) null, ink7, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composerStartRestartGroup, (i4 & 14) | 384, 1572864, 65530);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), composerStartRestartGroup, 6);
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.share_card_answer, composerStartRestartGroup, 0);
            TextStyle hint8 = MikaType.INSTANCE.getHint();
            TextKt.m2375Text4IGK_g(strStringResource6, (Modifier) null, ink9, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint8.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint8.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint8.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint8.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint8.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint8.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint8.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint8.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint8.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint8.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint8.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint8.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint8.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint8.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint8.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint8.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint8.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint8.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint8.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint8.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint8.platformStyle : null, (16777183 & 1048576) != 0 ? hint8.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint8.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint8.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint8.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 384, 0, 65530);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(6)), composerStartRestartGroup, 6);
            TextStyle body3 = MikaType.INSTANCE.getBody();
            MarkdownTextKt.MarkdownText(answer, body3.m5813copyp1EtxEg((16777183 & 1) != 0 ? body3.spanStyle.m5737getColor0d7_KjU() : ink8, (16777183 & 2) != 0 ? body3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body3.platformStyle : null, (16777183 & 1048576) != 0 ? body3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body3.paragraphStyle.getTextMotion() : null), null, false, false, composerStartRestartGroup, (i4 >> 3) & 14, 28);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f3)), composerStartRestartGroup, 6);
            BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m714height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(1)), ColorsKt.getLightColors().getHair(), null, 2, null), composerStartRestartGroup, 6);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), composerStartRestartGroup, 6);
            Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion6 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically6, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion6);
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
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl3.getInserting()) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            } else {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.share_card_made_by, composerStartRestartGroup, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), ink9, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 384, 1572864, 65528);
            TextStyle hint9 = MikaType.INSTANCE.getHint();
            TextKt.m2375Text4IGK_g(MikaLinks.REPO_LABEL, (Modifier) null, ink8, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint9.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint9.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint9.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint9.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint9.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint9.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint9.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint9.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint9.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint9.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint9.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint9.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint9.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint9.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint9.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint9.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint9.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint9.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint9.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint9.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint9.platformStyle : null, (16777183 & 1048576) != 0 ? hint9.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint9.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint9.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint9.paragraphStyle.getTextMotion() : null), composer2, 390, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ShareCardKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareCardKt.ShareCardContent$lambda$3(goal, answer, logo, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ShareCardHost(final ShareRequest shareRequest, final Function0<Unit> onDone, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2020572595);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(shareRequest) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDone) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2020572595, i2, -1, "com.wangzan101.mika.chat.ui.ShareCardHost (ShareCard.kt:97)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            final GraphicsLayer graphicsLayerRememberGraphicsLayer = GraphicsLayerScopeKt.rememberGraphicsLayer(composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = 4;
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.mika_launcher_art, options);
                Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                objRememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(bitmapDecodeResource);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final ImageBitmap imageBitmap = (ImageBitmap) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            if (shareRequest != null) {
                Modifier modifierM733width3ABfNKs = SizeKt.m733width3ABfNKs(OffsetKt.m644offsetVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(-20000), 1, null), Dp.m6302constructorimpl(TaskReportViewModel.TRANSITION_MS));
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(graphicsLayerRememberGraphicsLayer);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ShareCardKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ShareCardKt.ShareCardHost$lambda$8$lambda$7(graphicsLayerRememberGraphicsLayer, (ContentDrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierDrawWithContent = DrawModifierKt.drawWithContent(modifierM733width3ABfNKs, (Function1) objRememberedValue2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierDrawWithContent);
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
                CompositionLocalKt.CompositionLocalProvider(ColorsKt.getLocalMikaColors().provides(ColorsKt.getLightColors()), ComposableLambdaKt.rememberComposableLambda(-1876054354, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ShareCardKt$ShareCardHost$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i3) {
                        if ((i3 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1876054354, i3, -1, "com.wangzan101.mika.chat.ui.ShareCardHost.<anonymous>.<anonymous> (ShareCard.kt:115)");
                        }
                        ShareCardKt.ShareCardContent(shareRequest.getGoal(), shareRequest.getAnswer(), imageBitmap, null, composer2, 0, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(graphicsLayerRememberGraphicsLayer) | composerStartRestartGroup.changedInstance(context) | ((i2 & 112) == 32);
                ShareCardKt$ShareCardHost$3$1 shareCardKt$ShareCardHost$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || shareCardKt$ShareCardHost$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    shareCardKt$ShareCardHost$3$1RememberedValue = new ShareCardKt$ShareCardHost$3$1(graphicsLayerRememberGraphicsLayer, context, onDone, null);
                    composerStartRestartGroup.updateRememberedValue(shareCardKt$ShareCardHost$3$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(shareRequest, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) shareCardKt$ShareCardHost$3$1RememberedValue, composerStartRestartGroup, i2 & 14);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ShareCardKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareCardKt.ShareCardHost$lambda$11(shareRequest, onDone, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareCardHost$lambda$8$lambda$7(GraphicsLayer graphicsLayer, final ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        ContentDrawScope contentDrawScope = drawWithContent;
        DrawScope.m4396recordJVtK1S4$default(contentDrawScope, graphicsLayer, 0L, new Function1() { // from class: com.wangzan101.mika.chat.ui.ShareCardKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShareCardKt.ShareCardHost$lambda$8$lambda$7$lambda$6(drawWithContent, (DrawScope) obj);
            }
        }, 1, null);
        GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareCardHost$lambda$8$lambda$7$lambda$6(ContentDrawScope contentDrawScope, DrawScope record) {
        Intrinsics.checkNotNullParameter(record, "$this$record");
        contentDrawScope.drawContent();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri saveShareCard(Context context, Bitmap bitmap) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            File file = new File(context.getCacheDir(), "report-share");
            file.mkdirs();
            File file2 = new File(file, "mika-share-" + System.currentTimeMillis() + ".png");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                objM9749constructorimpl = Result.m9749constructorimpl(FileProvider.getUriForFile(context, context.getPackageName() + ".reportfiles", file2));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        return (Uri) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }
}
