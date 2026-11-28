package com.wangzan101.mika.ui;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: QrCodeImage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a'\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"encodeQr", "Lcom/wangzan101/mika/ui/QrMatrix;", "content", "", "QrCodeImage", "", "description", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class QrCodeImageKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QrCodeImage$lambda$7(String str, String str2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        QrCodeImage(str, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final QrMatrix encodeQr(String content) throws WriterException {
        Intrinsics.checkNotNullParameter(content, "content");
        if (StringsKt.isBlank(content)) {
            throw new IllegalArgumentException("QR content is empty".toString());
        }
        BitMatrix bitMatrixEncode = new QRCodeWriter().encode(content, BarcodeFormat.QR_CODE, 1, 1, MapsKt.mapOf(TuplesKt.to(EncodeHintType.CHARACTER_SET, "UTF-8"), TuplesKt.to(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M), TuplesKt.to(EncodeHintType.MARGIN, 4)));
        if (bitMatrixEncode.getWidth() != bitMatrixEncode.getHeight()) {
            throw new IllegalArgumentException("QR matrix is not square".toString());
        }
        int width = bitMatrixEncode.getWidth();
        int width2 = bitMatrixEncode.getWidth() * bitMatrixEncode.getHeight();
        boolean[] zArr = new boolean[width2];
        for (int i = 0; i < width2; i++) {
            zArr[i] = bitMatrixEncode.get(i % bitMatrixEncode.getWidth(), i / bitMatrixEncode.getWidth());
        }
        return new QrMatrix(width, zArr);
    }

    public static final void QrCodeImage(final String content, final String description, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(description, "description");
        Composer composerStartRestartGroup = composer.startRestartGroup(-803616084);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(content) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(description) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-803616084, i3, -1, "com.wangzan101.mika.ui.QrCodeImage (QrCodeImage.kt:39)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = encodeQr(content);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final QrMatrix qrMatrix = (QrMatrix) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z2 = (i3 & 112) == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.QrCodeImageKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QrCodeImageKt.QrCodeImage$lambda$4$lambda$3(description, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier, false, (Function1) objRememberedValue2, 1, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(qrMatrix);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.QrCodeImageKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QrCodeImageKt.QrCodeImage$lambda$6$lambda$5(qrMatrix, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            CanvasKt.Canvas(modifierSemantics$default, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.QrCodeImageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QrCodeImageKt.QrCodeImage$lambda$7(content, description, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QrCodeImage$lambda$4$lambda$3(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QrCodeImage$lambda$6$lambda$5(QrMatrix qrMatrix, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM3669getMinDimensionimpl = Size.m3669getMinDimensionimpl(Canvas.mo4398getSizeNHjbRc()) / qrMatrix.getSize();
        DrawScope.m4392drawRectnJ9OG0$default(Canvas, Color.INSTANCE.m3879getWhite0d7_KjU(), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        int size = qrMatrix.getSize();
        int i = 0;
        while (i < size) {
            int i2 = 0;
            while (i2 < qrMatrix.getSize()) {
                if (qrMatrix.get(i2, i)) {
                    int i3 = i2;
                    while (i3 < qrMatrix.getSize() && qrMatrix.get(i3, i)) {
                        i3++;
                    }
                    float f = (int) (i2 * fM3669getMinDimensionimpl);
                    float f2 = (int) (i * fM3669getMinDimensionimpl);
                    DrawScope.m4392drawRectnJ9OG0$default(Canvas, Color.INSTANCE.m3868getBlack0d7_KjU(), OffsetKt.Offset(f, f2), SizeKt.Size(((int) (i3 * fM3669getMinDimensionimpl)) - f, ((int) ((i + 1) * fM3669getMinDimensionimpl)) - f2), 0.0f, null, null, 0, 120, null);
                    size = size;
                    i2 = i3;
                    i = i;
                } else {
                    i2++;
                }
            }
            i++;
        }
        return Unit.INSTANCE;
    }
}
