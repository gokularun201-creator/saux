package com.wangzan101.mika.cap.phone.a11y;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenShareConsent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ScreenShareConsentKt {
    public static final ComposableSingletons$ScreenShareConsentKt INSTANCE = new ComposableSingletons$ScreenShareConsentKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$294370774 = ComposableLambdaKt.composableLambdaInstance(294370774, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt$lambda$294370774$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(294370774, i, -1, "com.wangzan101.mika.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt.lambda$294370774.<anonymous> (ScreenShareConsent.kt:35)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_allow, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$185127615 = ComposableLambdaKt.composableLambdaInstance(185127615, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt$lambda$185127615$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(185127615, i, -1, "com.wangzan101.mika.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt.lambda$185127615.<anonymous> (ScreenShareConsent.kt:36)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_unblock, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-245218658, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f143lambda$245218658 = ComposableLambdaKt.composableLambdaInstance(-245218658, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt$lambda$-245218658$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-245218658, i, -1, "com.wangzan101.mika.cap.phone.a11y.ComposableSingletons$ScreenShareConsentKt.lambda$-245218658.<anonymous> (ScreenShareConsent.kt:37)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-245218658$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7012getLambda$245218658$app_release() {
        return f143lambda$245218658;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$185127615$app_release() {
        return lambda$185127615;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$294370774$app_release() {
        return lambda$294370774;
    }
}
