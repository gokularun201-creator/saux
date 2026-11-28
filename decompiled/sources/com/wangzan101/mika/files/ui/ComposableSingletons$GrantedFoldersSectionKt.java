package com.wangzan101.mika.files.ui;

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
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GrantedFoldersSection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$GrantedFoldersSectionKt {
    public static final ComposableSingletons$GrantedFoldersSectionKt INSTANCE = new ComposableSingletons$GrantedFoldersSectionKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1427316518 = ComposableLambdaKt.composableLambdaInstance(1427316518, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.ComposableSingletons$GrantedFoldersSectionKt$lambda$1427316518$1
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
                ComposerKt.traceEventStart(1427316518, i, -1, "com.wangzan101.mika.files.ui.ComposableSingletons$GrantedFoldersSectionKt.lambda$1427316518.<anonymous> (GrantedFoldersSection.kt:74)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.folder_grant_revoke, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$8084316 = ComposableLambdaKt.composableLambdaInstance(8084316, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.ComposableSingletons$GrantedFoldersSectionKt$lambda$8084316$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(8084316, i, -1, "com.wangzan101.mika.files.ui.ComposableSingletons$GrantedFoldersSectionKt.lambda$8084316.<anonymous> (GrantedFoldersSection.kt:81)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$78365651 = ComposableLambdaKt.composableLambdaInstance(78365651, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.files.ui.ComposableSingletons$GrantedFoldersSectionKt$lambda$78365651$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(78365651, i, -1, "com.wangzan101.mika.files.ui.ComposableSingletons$GrantedFoldersSectionKt.lambda$78365651.<anonymous> (GrantedFoldersSection.kt:84)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1427316518$app_release() {
        return lambda$1427316518;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$78365651$app_release() {
        return lambda$78365651;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$8084316$app_release() {
        return lambda$8084316;
    }
}
