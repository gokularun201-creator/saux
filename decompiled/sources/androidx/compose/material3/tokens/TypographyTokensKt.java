package androidx.compose.material3.tokens;

import androidx.compose.material3.internal.DefaultPlatformTextStyle_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.LineHeightStyle;
import kotlin.Metadata;

/* JADX INFO: compiled from: TypographyTokens.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"DefaultLineHeightStyle", "Landroidx/compose/ui/text/style/LineHeightStyle;", "getDefaultLineHeightStyle", "()Landroidx/compose/ui/text/style/LineHeightStyle;", "DefaultTextStyle", "Landroidx/compose/ui/text/TextStyle;", "getDefaultTextStyle", "()Landroidx/compose/ui/text/TextStyle;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TypographyTokensKt {
    private static final LineHeightStyle DefaultLineHeightStyle;
    private static final TextStyle DefaultTextStyle;

    public static final LineHeightStyle getDefaultLineHeightStyle() {
        return DefaultLineHeightStyle;
    }

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.Alignment.INSTANCE.m6168getCenterPIaL0Z0(), LineHeightStyle.Trim.INSTANCE.m6183getNoneEVpEnUU(), null);
        DefaultLineHeightStyle = lineHeightStyle;
        TextStyle textStyle = TextStyle.INSTANCE.getDefault();
        DefaultTextStyle = textStyle.m5813copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : DefaultPlatformTextStyle_androidKt.defaultPlatformTextStyle(), (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : lineHeightStyle, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null);
    }

    public static final TextStyle getDefaultTextStyle() {
        return DefaultTextStyle;
    }
}
