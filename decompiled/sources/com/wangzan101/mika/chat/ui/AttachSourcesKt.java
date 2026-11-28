package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.PointerIconCompat;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttachSources.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u001f\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000e\"\u0019\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000f²\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u008a\u0084\u0002"}, d2 = {"LocalAttachImages", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/wangzan101/mika/chat/ui/AttachImages;", "getLocalAttachImages", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "decodeSmall", "Landroidx/compose/ui/graphics/ImageBitmap;", "bytes", "", "px", "", "rememberAttachImage", "image", "Lcom/wangzan101/mika/chat/ui/AttachImage;", "(Lcom/wangzan101/mika/chat/ui/AttachImage;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/ImageBitmap;", "app_release", "bmp"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AttachSourcesKt {
    private static final ProvidableCompositionLocal<AttachImages> LocalAttachImages = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.wangzan101.mika.chat.ui.AttachSourcesKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AttachSourcesKt.LocalAttachImages$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttachImages LocalAttachImages$lambda$0() {
        return null;
    }

    public static final ProvidableCompositionLocal<AttachImages> getLocalAttachImages() {
        return LocalAttachImages;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageBitmap decodeSmall(byte[] bArr, final int i) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(ByteBuffer.wrap(bArr)), new ImageDecoder.OnHeaderDecodedListener() { // from class: com.wangzan101.mika.chat.ui.AttachSourcesKt$$ExternalSyntheticLambda1
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                AttachSourcesKt.decodeSmall$lambda$1(i, imageDecoder, imageInfo, source);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeBitmap, "decodeBitmap(...)");
        return AndroidImageBitmap_androidKt.asImageBitmap(bitmapDecodeBitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void decodeSmall$lambda$1(int i, ImageDecoder d, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(d, "d");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        int i2 = 1;
        while (true) {
            int i3 = i2 * 2;
            if (Math.min(info.getSize().getWidth(), info.getSize().getHeight()) / i3 < i) {
                d.setTargetSampleSize(i2);
                return;
            }
            i2 = i3;
        }
    }

    public static final ImageBitmap rememberAttachImage(AttachImage image, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(image, "image");
        composer.startReplaceGroup(1207579556);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1207579556, i2, -1, "com.wangzan101.mika.chat.ui.rememberAttachImage (AttachSources.kt:266)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) objConsume;
        ProvidableCompositionLocal<AttachImages> providableCompositionLocal = LocalAttachImages;
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume2 = composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Object obj = (AttachImages) objConsume2;
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(obj) | composer.changed(context);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            if (obj == null) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                obj = (AttachImages) new StoredAttachImages(applicationContext);
            }
            composer.updateRememberedValue(obj);
            objRememberedValue = obj;
        }
        AttachImages attachImages = (AttachImages) objRememberedValue;
        composer.endReplaceGroup();
        ImageBitmap imageBitmapCached = attachImages.cached(image, i);
        Integer numValueOf = Integer.valueOf(i);
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(attachImages) | ((((i2 & 14) ^ 6) > 4 && composer.changedInstance(image)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && composer.changed(i)) || (i2 & 48) == 32);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = (Function2) new AttachSourcesKt$rememberAttachImage$bmp$2$1(attachImages, image, i, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ImageBitmap imageBitmapRememberAttachImage$lambda$4 = rememberAttachImage$lambda$4(SnapshotStateKt.produceState(imageBitmapCached, image, numValueOf, (Function2) objRememberedValue2, composer, (i2 << 3) & PointerIconCompat.TYPE_TEXT));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return imageBitmapRememberAttachImage$lambda$4;
    }

    private static final ImageBitmap rememberAttachImage$lambda$4(State<? extends ImageBitmap> state) {
        return state.getValue();
    }
}
