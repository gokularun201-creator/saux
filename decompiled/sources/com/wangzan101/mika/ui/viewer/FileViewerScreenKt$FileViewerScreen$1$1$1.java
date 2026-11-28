package com.wangzan101.mika.ui.viewer;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FileViewerScreenKt$FileViewerScreen$1$1$1 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ Function0<Unit> $closeFind;
    final /* synthetic */ Context $context;
    final /* synthetic */ FindState $find;
    final /* synthetic */ String $name;
    final /* synthetic */ Function0<Unit> $openElsewhere;
    final /* synthetic */ String $text;
    final /* synthetic */ boolean $truncated;
    final /* synthetic */ Uri $uri;

    FileViewerScreenKt$FileViewerScreen$1$1$1(String str, Function0<Unit> function0, Context context, String str2, boolean z, Uri uri, Function0<Unit> function1, FindState findState) {
        this.$text = str;
        this.$closeFind = function0;
        this.$context = context;
        this.$name = str2;
        this.$truncated = z;
        this.$uri = uri;
        this.$openElsewhere = function1;
        this.$find = findState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(FindState findState, Function0 function0) {
        if (findState.getActive()) {
            function0.invoke();
        } else {
            findState.open();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Context context, String str, String str2, boolean z) {
        FileViewerScreenKt.copyText(context, str, str2, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(Context context, Uri uri, String str) {
        FileViewer.INSTANCE.share(context, uri, str);
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope TopBar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-274509836, i, -1, "com.wangzan101.mika.ui.viewer.FileViewerScreen.<anonymous>.<anonymous>.<anonymous> (FileViewerScreen.kt:178)");
        }
        composer.startReplaceGroup(-1810946408);
        if (this.$text != null) {
            ImageVector search = MikaIcons.INSTANCE.getSearch();
            String strStringResource = StringResources_androidKt.stringResource(R.string.viewer_find, composer, 0);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$closeFind);
            final FindState findState = this.$find;
            final Function0<Unit> function0 = this.$closeFind;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$FileViewerScreen$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileViewerScreenKt$FileViewerScreen$1$1$1.invoke$lambda$1$lambda$0(findState, function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.BarIconButton(search, strStringResource, (Function0) objRememberedValue, false, false, false, composer, 6, 56);
            ImageVector copy = MikaIcons.INSTANCE.getCopy();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.viewer_copy, composer, 0);
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$context) | composer.changed(this.$name) | composer.changed(this.$text) | composer.changed(this.$truncated);
            final Context context = this.$context;
            final String str = this.$name;
            final String str2 = this.$text;
            final boolean z = this.$truncated;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$FileViewerScreen$1$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileViewerScreenKt$FileViewerScreen$1$1$1.invoke$lambda$3$lambda$2(context, str, str2, z);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            ControlsKt.BarIconButton(copy, strStringResource2, (Function0) objRememberedValue2, false, false, false, composer, 6, 56);
        }
        composer.endReplaceGroup();
        ImageVector share = MikaIcons.INSTANCE.getShare();
        String strStringResource3 = StringResources_androidKt.stringResource(R.string.share, composer, 0);
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance2 = composer.changedInstance(this.$context) | composer.changedInstance(this.$uri) | composer.changed(this.$name);
        final Context context2 = this.$context;
        final Uri uri = this.$uri;
        final String str3 = this.$name;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$FileViewerScreen$1$1$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileViewerScreenKt$FileViewerScreen$1$1$1.invoke$lambda$5$lambda$4(context2, uri, str3);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        ControlsKt.BarIconButton(share, strStringResource3, (Function0) objRememberedValue3, false, false, false, composer, 6, 56);
        ControlsKt.BarIconButton(MikaIcons.INSTANCE.getExternal(), StringResources_androidKt.stringResource(R.string.viewer_open_elsewhere, composer, 0), this.$openElsewhere, false, false, false, composer, 6, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
