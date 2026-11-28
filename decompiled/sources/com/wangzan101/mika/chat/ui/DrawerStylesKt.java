package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.wangzan101.mika.task.ui.TaskReportViewModel;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;

/* JADX INFO: compiled from: DrawerStyles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\"\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0010\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0014\u0010\u0014\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0014\u0010\u0016\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"MENU_IN_MS", "", "MENU_OUT_MS", "DrawerWidth", "Landroidx/compose/ui/unit/Dp;", "getDrawerWidth", "()F", "F", "NavShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getNavShape", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "SectionText", "Landroidx/compose/ui/text/TextStyle;", "getSectionText", "()Landroidx/compose/ui/text/TextStyle;", "ConversationTitle", "getConversationTitle", "ConversationTitleCurrent", "getConversationTitleCurrent", "ConversationTime", "getConversationTime", "ConversationTag", "getConversationTag", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DrawerStylesKt {
    private static final TextStyle ConversationTag;
    private static final TextStyle ConversationTime;
    private static final TextStyle ConversationTitle;
    private static final TextStyle ConversationTitleCurrent;
    public static final int MENU_IN_MS = 200;
    public static final int MENU_OUT_MS = 140;
    private static final TextStyle SectionText;
    private static final float DrawerWidth = Dp.m6302constructorimpl(TaskReportViewModel.TRANSITION_MS);
    private static final RoundedCornerShape NavShape = MikaShapes.INSTANCE.getChip();

    public static final float getDrawerWidth() {
        return DrawerWidth;
    }

    public static final RoundedCornerShape getNavShape() {
        return NavShape;
    }

    public static final TextStyle getSectionText() {
        return SectionText;
    }

    public static final TextStyle getConversationTitle() {
        return ConversationTitle;
    }

    public static final TextStyle getConversationTitleCurrent() {
        return ConversationTitleCurrent;
    }

    public static final TextStyle getConversationTime() {
        return ConversationTime;
    }

    public static final TextStyle getConversationTag() {
        return ConversationTag;
    }

    static {
        TextStyle hint = MikaType.INSTANCE.getHint();
        SectionText = hint.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? hint.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint.platformStyle : null, (16777183 & 1048576) != 0 ? hint.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint.paragraphStyle.getTextMotion() : null);
        TextStyle body = MikaType.INSTANCE.getBody();
        TextStyle textStyleM5813copyp1EtxEg = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : TextUnitKt.getSp(15), (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : TextUnitKt.getSp(0.1d), (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
        ConversationTitle = textStyleM5813copyp1EtxEg;
        ConversationTitleCurrent = textStyleM5813copyp1EtxEg.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyleM5813copyp1EtxEg.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyleM5813copyp1EtxEg.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyleM5813copyp1EtxEg.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyleM5813copyp1EtxEg.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyleM5813copyp1EtxEg.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyleM5813copyp1EtxEg.platformStyle : null, (16777183 & 1048576) != 0 ? textStyleM5813copyp1EtxEg.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyleM5813copyp1EtxEg.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyleM5813copyp1EtxEg.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyleM5813copyp1EtxEg.paragraphStyle.getTextMotion() : null);
        TextStyle hint2 = MikaType.INSTANCE.getHint();
        ConversationTime = hint2.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint2.spanStyle.getFontSize() : TextUnitKt.getSp(11.5d), (16777183 & 4) != 0 ? hint2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? hint2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint2.platformStyle : null, (16777183 & 1048576) != 0 ? hint2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint2.paragraphStyle.getTextMotion() : null);
        TextStyle micro = MikaType.INSTANCE.getMicro();
        ConversationTag = micro.m5813copyp1EtxEg((16777183 & 1) != 0 ? micro.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? micro.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? micro.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? micro.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? micro.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? micro.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? micro.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? micro.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? micro.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? micro.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? micro.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? micro.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? micro.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? micro.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? micro.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? micro.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? micro.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? micro.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? micro.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? micro.platformStyle : null, (16777183 & 1048576) != 0 ? micro.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? micro.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? micro.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? micro.paragraphStyle.getTextMotion() : null);
    }
}
