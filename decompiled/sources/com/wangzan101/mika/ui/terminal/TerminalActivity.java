package com.wangzan101.mika.ui.terminal;

import android.content.Context;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TerminalActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/ui/terminal/TerminalActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalActivity extends ComponentActivity {
    public static final String EXTRA_CONVERSATION = "conversationId";
    public static final String EXTRA_TITLE = "title";
    public static final String EXTRA_WORKSPACE = "workspaceKey";
    public static final int $stable = 8;

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(AppLanguage.INSTANCE.wrap(newBase));
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        TerminalActivity terminalActivity = this;
        EdgeToEdge.enable$default(terminalActivity, null, null, 3, null);
        super.onCreate(savedInstanceState);
        final String stringExtra = getIntent().getStringExtra(EXTRA_CONVERSATION);
        String stringExtra2 = getIntent().getStringExtra(EXTRA_WORKSPACE);
        final WorkspaceKey workspaceKey = stringExtra2 != null ? WorkspaceKey.INSTANCE.parse(stringExtra2) : null;
        if (stringExtra == null && workspaceKey == null) {
            finish();
            return;
        }
        final String stringExtra3 = getIntent().getStringExtra(EXTRA_TITLE);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        final MikaApp mikaApp = (MikaApp) applicationContext;
        ComponentActivityKt.setContent$default(terminalActivity, null, ComposableLambdaKt.composableLambdaInstance(1457771781, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.TerminalActivity.onCreate.1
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
                    ComposerKt.traceEventStart(1457771781, i, -1, "com.wangzan101.mika.ui.terminal.TerminalActivity.onCreate.<anonymous> (TerminalActivity.kt:36)");
                }
                boolean zAppearanceDark = ThemeKt.appearanceDark(composer, 0);
                Boolean boolValueOf = Boolean.valueOf(zAppearanceDark);
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(TerminalActivity.this) | composer.changed(zAppearanceDark);
                TerminalActivity terminalActivity2 = TerminalActivity.this;
                TerminalActivity$onCreate$1$1$1 terminalActivity$onCreate$1$1$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance || terminalActivity$onCreate$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    terminalActivity$onCreate$1$1$1RememberedValue = new TerminalActivity$onCreate$1$1$1(terminalActivity2, zAppearanceDark, null);
                    composer.updateRememberedValue(terminalActivity$onCreate$1$1$1RememberedValue);
                }
                composer.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) terminalActivity$onCreate$1$1$1RememberedValue, composer, 0);
                boolean zAnimationsOff = ThemeKt.animationsOff(TerminalActivity.this);
                final MikaApp mikaApp2 = mikaApp;
                final String str = stringExtra;
                final WorkspaceKey workspaceKey2 = workspaceKey;
                final String str2 = stringExtra3;
                final TerminalActivity terminalActivity3 = TerminalActivity.this;
                ThemeKt.MikaTheme(zAppearanceDark, null, zAnimationsOff, ComposableLambdaKt.rememberComposableLambda(1970693820, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.terminal.TerminalActivity.onCreate.1.2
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
                            ComposerKt.traceEventStart(1970693820, i2, -1, "com.wangzan101.mika.ui.terminal.TerminalActivity.onCreate.<anonymous>.<anonymous> (TerminalActivity.kt:39)");
                        }
                        MikaApp mikaApp3 = mikaApp2;
                        String str3 = str;
                        WorkspaceKey workspaceKey3 = workspaceKey2;
                        String str4 = str2;
                        TerminalActivity terminalActivity4 = terminalActivity3;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance2 = composer2.changedInstance(terminalActivity4);
                        TerminalActivity$onCreate$1$2$1$1 terminalActivity$onCreate$1$2$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance2 || terminalActivity$onCreate$1$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            terminalActivity$onCreate$1$2$1$1RememberedValue = new TerminalActivity$onCreate$1$2$1$1(terminalActivity4);
                            composer2.updateRememberedValue(terminalActivity$onCreate$1$2$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        TerminalScreenKt.TerminalRoute(mikaApp3, str3, workspaceKey3, str4, (Function0) ((KFunction) terminalActivity$onCreate$1$2$1$1RememberedValue), composer2, 0);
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
