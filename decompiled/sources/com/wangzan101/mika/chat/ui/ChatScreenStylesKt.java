package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.wangzan101.mika.ui.MarkdownLook;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreenStyles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u0016\u0010\u0007\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\b\u0010\u0005\"\u0014\u0010\t\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0014\u0010\u0017\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010\"\u0014\u0010\u0019\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0014\u0010\u001b\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010\"\u0014\u0010\u001d\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0010\"\u0014\u0010\u001f\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0010\"\u0014\u0010!\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\f\"\u0014\u0010#\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0010\"\u0014\u0010%\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0010\"\u0014\u0010'\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0010\"\u0014\u0010)\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0010\"\u000e\u0010+\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010,\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010-\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0010\"\u0014\u0010/\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0010¨\u00065"}, d2 = {"JUMP_HIGHLIGHT_MS", "", "StepRail", "Landroidx/compose/ui/unit/Dp;", "getStepRail", "()F", "F", "ComposerInset", "getComposerInset", "FileTileShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getFileTileShape", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "EmptyLead", "Landroidx/compose/ui/text/TextStyle;", "getEmptyLead", "()Landroidx/compose/ui/text/TextStyle;", "EmptyGreeting", "getEmptyGreeting", "BubbleText", "getBubbleText", "AnswerText", "getAnswerText", "NowText", "getNowText", "ClockText", "getClockText", "StepText", "getStepText", "StepCurrentText", "getStepCurrentText", "SupplementText", "getSupplementText", "SteerPillShape", "getSteerPillShape", "NoteText", "getNoteText", "DoneText", "getDoneText", "NeedTitle", "getNeedTitle", "CardBody", "getCardBody", "PillText", "ChipText", "FileName", "getFileName", "FileMeta", "getFileMeta", "chatMarkdownLook", "Lcom/wangzan101/mika/ui/MarkdownLook;", "c", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatScreenStylesKt {
    private static final TextStyle AnswerText;
    private static final TextStyle BubbleText;
    private static final TextStyle CardBody;
    private static final TextStyle ChipText;
    private static final TextStyle ClockText;
    private static final TextStyle DoneText;
    private static final TextStyle EmptyGreeting;
    private static final TextStyle FileMeta;
    private static final TextStyle FileName;
    public static final long JUMP_HIGHLIGHT_MS = 1800;
    private static final TextStyle NeedTitle;
    private static final TextStyle NoteText;
    private static final TextStyle NowText;
    private static final TextStyle PillText;
    private static final RoundedCornerShape SteerPillShape;
    private static final TextStyle StepCurrentText;
    private static final TextStyle StepText;
    private static final TextStyle SupplementText;
    private static final float StepRail = Dp.m6302constructorimpl(8);
    private static final float ComposerInset = Dp.m6302constructorimpl(12);
    private static final RoundedCornerShape FileTileShape = MikaShapes.INSTANCE.getTile();
    private static final TextStyle EmptyLead = MikaType.INSTANCE.getValue();

    public static final float getStepRail() {
        return StepRail;
    }

    public static final float getComposerInset() {
        return ComposerInset;
    }

    public static final RoundedCornerShape getFileTileShape() {
        return FileTileShape;
    }

    public static final TextStyle getEmptyLead() {
        return EmptyLead;
    }

    public static final TextStyle getEmptyGreeting() {
        return EmptyGreeting;
    }

    public static final TextStyle getBubbleText() {
        return BubbleText;
    }

    public static final TextStyle getAnswerText() {
        return AnswerText;
    }

    public static final TextStyle getNowText() {
        return NowText;
    }

    public static final TextStyle getClockText() {
        return ClockText;
    }

    public static final TextStyle getStepText() {
        return StepText;
    }

    public static final TextStyle getStepCurrentText() {
        return StepCurrentText;
    }

    public static final TextStyle getSupplementText() {
        return SupplementText;
    }

    public static final RoundedCornerShape getSteerPillShape() {
        return SteerPillShape;
    }

    public static final TextStyle getNoteText() {
        return NoteText;
    }

    public static final TextStyle getDoneText() {
        return DoneText;
    }

    public static final TextStyle getNeedTitle() {
        return NeedTitle;
    }

    public static final TextStyle getCardBody() {
        return CardBody;
    }

    public static final TextStyle getFileName() {
        return FileName;
    }

    public static final TextStyle getFileMeta() {
        return FileMeta;
    }

    public static final MarkdownLook chatMarkdownLook(MikaColors c) {
        Intrinsics.checkNotNullParameter(c, "c");
        long jColor = c.getIsDark() ? ColorKt.Color(352321535) : ColorKt.Color(4293520367L);
        return new MarkdownLook(14, true, ColorKt.Color(c.getIsDark() ? 4293059302L : 4281019956L), c.getInk(), c.getInk3(), jColor, jColor, null);
    }

    static {
        TextStyle largeTitle = MikaType.INSTANCE.getLargeTitle();
        EmptyGreeting = largeTitle.m5813copyp1EtxEg((16777183 & 1) != 0 ? largeTitle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? largeTitle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? largeTitle.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? largeTitle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? largeTitle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? largeTitle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? largeTitle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? largeTitle.spanStyle.getLetterSpacing() : TextUnitKt.getSp(-0.3d), (16777183 & 256) != 0 ? largeTitle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? largeTitle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? largeTitle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? largeTitle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? largeTitle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? largeTitle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? largeTitle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? largeTitle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? largeTitle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? largeTitle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? largeTitle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? largeTitle.platformStyle : null, (16777183 & 1048576) != 0 ? largeTitle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? largeTitle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? largeTitle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? largeTitle.paragraphStyle.getTextMotion() : null);
        TextStyle body = MikaType.INSTANCE.getBody();
        BubbleText = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : TextUnitKt.getSp(15), (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
        TextStyle body2 = MikaType.INSTANCE.getBody();
        AnswerText = body2.m5813copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : TextUnitKt.getSp(15), (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : TextUnitKt.getSp(0.2d), (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m6196getStarte0LSkKk(), (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : TextUnitKt.getSp(23.5d), (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null);
        NowText = MikaType.INSTANCE.getValue();
        TextStyle hint = MikaType.INSTANCE.getHint();
        ClockText = hint.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? hint.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint.spanStyle.getFontFeatureSettings() : "tnum", (16777183 & 128) != 0 ? hint.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint.platformStyle : null, (16777183 & 1048576) != 0 ? hint.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint.paragraphStyle.getTextMotion() : null);
        StepText = MikaType.INSTANCE.getCaption();
        TextStyle caption = MikaType.INSTANCE.getCaption();
        StepCurrentText = caption.m5813copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null);
        SupplementText = new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.INSTANCE.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(20), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646137, (DefaultConstructorMarker) null);
        float f = 14;
        SteerPillShape = RoundedCornerShapeKt.m967RoundedCornerShapea9UjIt4(Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(5), Dp.m6302constructorimpl(f));
        NoteText = MikaType.INSTANCE.getHint();
        DoneText = MikaType.INSTANCE.getCaption();
        TextStyle value = MikaType.INSTANCE.getValue();
        NeedTitle = value.m5813copyp1EtxEg((16777183 & 1) != 0 ? value.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? value.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? value.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? value.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? value.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? value.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? value.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? value.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? value.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? value.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? value.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? value.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? value.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? value.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? value.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? value.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? value.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? value.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? value.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? value.platformStyle : null, (16777183 & 1048576) != 0 ? value.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? value.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? value.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? value.paragraphStyle.getTextMotion() : null);
        CardBody = MikaType.INSTANCE.getBody();
        PillText = MikaType.INSTANCE.getCaption();
        TextStyle hint2 = MikaType.INSTANCE.getHint();
        ChipText = hint2.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? hint2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint2.platformStyle : null, (16777183 & 1048576) != 0 ? hint2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint2.paragraphStyle.getTextMotion() : null);
        TextStyle body3 = MikaType.INSTANCE.getBody();
        FileName = body3.m5813copyp1EtxEg((16777183 & 1) != 0 ? body3.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body3.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? body3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body3.platformStyle : null, (16777183 & 1048576) != 0 ? body3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body3.paragraphStyle.getTextMotion() : null);
        FileMeta = MikaType.INSTANCE.getHint();
    }
}
