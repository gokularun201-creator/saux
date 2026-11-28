package com.wangzan101.mika.self;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.core.self.SelfScreen;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.ui.MainActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfNotificationActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/self/SelfNotificationActivity;", "Landroid/app/Activity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfNotificationActivity extends Activity {
    public static final int $stable = 8;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null && FeatureFlags.INSTANCE.get(this).selfOperate()) {
            String stringExtra = getIntent().getStringExtra(SelfIntents.EXTRA_SCREEN);
            SelfFileRequest selfFileRequest = null;
            SelfScreen selfScreenOf = stringExtra != null ? SelfScreen.INSTANCE.of(stringExtra) : null;
            String stringExtra2 = getIntent().getStringExtra(SelfIntents.EXTRA_FILE);
            if (stringExtra2 != null) {
                String stringExtra3 = getIntent().getStringExtra(SelfIntents.EXTRA_FILE_CONVERSATION);
                if (stringExtra3 == null) {
                    stringExtra3 = "";
                }
                selfFileRequest = new SelfFileRequest(stringExtra3, stringExtra2, getIntent().getStringExtra(SelfIntents.EXTRA_FILE_NAME));
            }
            SelfFileRequest selfFileRequest2 = selfFileRequest;
            String stringExtra4 = getIntent().getStringExtra(SelfIntents.EXTRA_URL);
            String stringExtra5 = getIntent().getStringExtra(SelfIntents.EXTRA_LOGIN_HOST);
            if (selfScreenOf != null || selfFileRequest2 != null || stringExtra4 != null || stringExtra5 != null) {
                Application application = getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                SelfUi.requestOpen$default(((MikaApp) application).getSelfUi(), selfScreenOf, selfFileRequest2, stringExtra4, stringExtra5, getIntent().getBooleanExtra(SelfIntents.EXTRA_NEW_TAB, false), getIntent().getBooleanExtra(SelfIntents.EXTRA_SHOW, true), null, 64, null);
            }
        }
        startActivity(new Intent(this, (Class<?>) MainActivity.class).addFlags(268435456));
        finish();
    }
}
