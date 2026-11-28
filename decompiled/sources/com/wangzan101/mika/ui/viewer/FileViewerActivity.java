package com.wangzan101.mika.ui.viewer;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.ui.AdaptiveWindowKt;
import com.wangzan101.mika.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FileViewerActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/ui/viewer/FileViewerActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileViewerActivity extends ComponentActivity {
    public static final String EXTRA_NAME = "name";
    public static final int $stable = 8;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(AppLanguage.INSTANCE.wrap(newBase));
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        FileViewerActivity fileViewerActivity = this;
        EdgeToEdge.enable$default(fileViewerActivity, null, null, 3, null);
        super.onCreate(savedInstanceState);
        final Uri data = getIntent().getData();
        if (data == null) {
            finish();
            return;
        }
        final String stringExtra = getIntent().getStringExtra("name");
        if (stringExtra == null && (stringExtra = data.getLastPathSegment()) == null) {
            stringExtra = "";
        }
        final ViewerKind viewerKindKindOf = FileViewer.INSTANCE.kindOf(this, data, stringExtra);
        ComponentActivityKt.setContent$default(fileViewerActivity, null, ComposableLambdaKt.composableLambdaInstance(758554123, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerActivity.onCreate.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(758554123, i, -1, "com.wangzan101.mika.ui.viewer.FileViewerActivity.onCreate.<anonymous> (FileViewerActivity.kt:37)");
                }
                boolean zAppearanceDark = ThemeKt.appearanceDark(composer, 0);
                Boolean boolValueOf = Boolean.valueOf(zAppearanceDark);
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(FileViewerActivity.this) | composer.changed(zAppearanceDark);
                FileViewerActivity fileViewerActivity2 = FileViewerActivity.this;
                FileViewerActivity$onCreate$1$1$1 fileViewerActivity$onCreate$1$1$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance || fileViewerActivity$onCreate$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    fileViewerActivity$onCreate$1$1$1RememberedValue = new FileViewerActivity$onCreate$1$1$1(fileViewerActivity2, zAppearanceDark, null);
                    composer.updateRememberedValue(fileViewerActivity$onCreate$1$1$1RememberedValue);
                }
                composer.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fileViewerActivity$onCreate$1$1$1RememberedValue, composer, 0);
                boolean zAnimationsOff = ThemeKt.animationsOff(FileViewerActivity.this);
                final Uri uri = data;
                final String str = stringExtra;
                final ViewerKind viewerKind = viewerKindKindOf;
                final FileViewerActivity fileViewerActivity3 = FileViewerActivity.this;
                ThemeKt.MikaTheme(zAppearanceDark, null, zAnimationsOff, ComposableLambdaKt.rememberComposableLambda(-244605438, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerActivity.onCreate.1.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i2) {
                        if ((i2 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-244605438, i2, -1, "com.wangzan101.mika.ui.viewer.FileViewerActivity.onCreate.<anonymous>.<anonymous> (FileViewerActivity.kt:40)");
                        }
                        final Uri uri2 = uri;
                        final String str2 = str;
                        final ViewerKind viewerKind2 = viewerKind;
                        final FileViewerActivity fileViewerActivity4 = fileViewerActivity3;
                        AdaptiveWindowKt.AdaptiveWindow(false, ComposableLambdaKt.rememberComposableLambda(-653158122, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerActivity.onCreate.1.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i3) {
                                if ((i3 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-653158122, i3, -1, "com.wangzan101.mika.ui.viewer.FileViewerActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (FileViewerActivity.kt:41)");
                                }
                                Uri uri3 = uri2;
                                String str3 = str2;
                                ViewerKind viewerKind3 = viewerKind2;
                                FileViewerActivity fileViewerActivity5 = fileViewerActivity4;
                                composer3.startReplaceGroup(5004770);
                                boolean zChangedInstance2 = composer3.changedInstance(fileViewerActivity5);
                                FileViewerActivity$onCreate$1$2$1$1$1 fileViewerActivity$onCreate$1$2$1$1$1RememberedValue = composer3.rememberedValue();
                                if (zChangedInstance2 || fileViewerActivity$onCreate$1$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    fileViewerActivity$onCreate$1$2$1$1$1RememberedValue = new FileViewerActivity$onCreate$1$2$1$1$1(fileViewerActivity5);
                                    composer3.updateRememberedValue(fileViewerActivity$onCreate$1$2$1$1$1RememberedValue);
                                }
                                composer3.endReplaceGroup();
                                FileViewerScreenKt.FileViewerScreen(uri3, str3, viewerKind3, (Function0) ((KFunction) fileViewerActivity$onCreate$1$2$1$1$1RememberedValue), composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3072, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 1, null);
    }
}
