package com.wangzan101.mika.settings.ui.models;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.MainActivity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ModelSetupSignIn.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/AndroidSignInBrowser;", "Lcom/wangzan101/mika/settings/ui/models/SignInBrowser;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", AbstractCircuitBreaker.PROPERTY_NAME, "", ImagesContract.URL, "", "returnToApp", "page", "failure", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSignInBrowser implements SignInBrowser {
    public static final int $stable = 8;
    private final Context context;

    public AndroidSignInBrowser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.wangzan101.mika.settings.ui.models.SignInBrowser
    public void open(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addCategory("android.intent.category.BROWSABLE").addFlags(268435456));
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(this.context, UiTextKt.tr(R.string.chatgpt_no_browser, new Object[0]), 0).show();
        }
    }

    @Override // com.wangzan101.mika.settings.ui.models.SignInBrowser
    public void returnToApp() {
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSignInBrowser androidSignInBrowser = this;
            this.context.startActivity(new Intent(this.context, (Class<?>) MainActivity.class).addFlags(268566528));
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.wangzan101.mika.settings.ui.models.SignInBrowser
    public String page(String failure) {
        if (failure == null) {
            failure = UiTextKt.tr(R.string.chatgpt_page_done, new Object[0]);
        }
        return SignInPage.INSTANCE.html(UiTextKt.tr(R.string.chatgpt_page_title, new Object[0]), failure, UiTextKt.tr(R.string.chatgpt_page_back, new Object[0]), "intent:#Intent;action=android.intent.action.MAIN;category=android.intent.category.LAUNCHER;package=" + this.context.getPackageName() + ";end");
    }
}
