package com.wangzan101.mika.browser;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.core.cap.web.ExternalLink;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: UserBrowser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000k\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016J,\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\"\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\f\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#H\u0016J4\u0010$\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010\u00182\b\u0010(\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010*\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006/"}, d2 = {"com/wangzan101/mika/browser/UserBrowser$listener$1", "Lcom/wangzan101/mika/cap/web/WebTab$Listener;", "onPageChanged", "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "onPageFinished", "onIcon", "icon", "Landroid/graphics/Bitmap;", "onFileChooser", "", "callback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "params", "Landroid/webkit/WebChromeClient$FileChooserParams;", "onPermissionRequest", "request", "Landroid/webkit/PermissionRequest;", "onPermissionRequestCanceled", "onGeolocationRequest", "origin", "", "Landroid/webkit/GeolocationPermissions$Callback;", "onGeolocationPermissionsHidePrompt", "onDialog", "onFullscreen", "view", "Landroid/view/View;", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "onExitFullscreen", "onExternalLink", "link", "Lcom/wangzan101/mika/core/cap/web/ExternalLink;", "onDownload", ImagesContract.URL, "userAgent", "contentDisposition", "mime", "onCrashed", "onCreateWindow", "isUserGesture", "resultMsg", "Landroid/os/Message;", "onCloseWindow", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserBrowser$listener$1 implements WebTab.Listener {
    final /* synthetic */ UserBrowser this$0;

    UserBrowser$listener$1(UserBrowser userBrowser) {
        this.this$0 = userBrowser;
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onPopupRefused(WebTab webTab, String str) {
        WebTab.Listener.DefaultImpls.onPopupRefused(this, webTab, str);
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onPageChanged(WebTab tab) {
        String title;
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.this$0.publishTabs();
        String url = tab.getView().getUrl();
        if (url != null && StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null) && (title = tab.getView().getTitle()) != null) {
            this.this$0.getRecent().retitle(url, title);
        }
        if (tab == this.this$0.tab) {
            this.this$0.refresh();
        }
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onPageFinished(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.this$0.publishTabs();
        String url = tab.getView().getUrl();
        if (url == null) {
            return;
        }
        String str = null;
        if (StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
            RecentPages recent = this.this$0.getRecent();
            String title = tab.getView().getTitle();
            if (title != null && !Intrinsics.areEqual(title, url)) {
                str = title;
            }
            recent.add(url, str);
            PageBookmarks bookmarks = this.this$0.getBookmarks();
            String title2 = tab.getView().getTitle();
            if (title2 == null) {
                title2 = "";
            }
            bookmarks.retitle(url, title2);
            WebTab.INSTANCE.cookieManager().flush();
            this.this$0.readName(tab, url);
            this.this$0.scheduleProbe(tab, 0);
            if (tab == this.this$0.tab) {
                this.this$0.refresh();
            }
        }
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onIcon(WebTab tab, Bitmap icon) {
        String strHost;
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(icon, "icon");
        String url = tab.getView().getUrl();
        if (url != null) {
            if (!StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                url = null;
            }
            if (url == null || (strHost = WebUrlPolicy.INSTANCE.host(url)) == null || icon.getWidth() < 16 || icon.getHeight() < 16) {
                return;
            }
            int iMin = Math.min(Math.max(icon.getWidth(), icon.getHeight()), 128);
            try {
                Result.Companion companion = Result.INSTANCE;
                UserBrowser$listener$1 userBrowser$listener$1 = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Bitmap.createScaledBitmap(icon, iMin, iMin, true));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            Bitmap bitmap = (Bitmap) objM9749constructorimpl;
            if (bitmap == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, null, null, new UserBrowser$listener$1$onIcon$1(this.this$0, strHost, bitmap, null), 3, null);
        }
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public boolean onFileChooser(WebTab tab, ValueCallback<Uri[]> callback, WebChromeClient.FileChooserParams params) {
        ValueCallback<Uri[]> callback2;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(params, "params");
        if (tab != this.this$0.tab) {
            return false;
        }
        FilePickRequest filePickRequest = (FilePickRequest) this.this$0._filePick.getValue();
        this.this$0._filePick.setValue(new FilePickRequest(tab, callback, params));
        if (filePickRequest == null || (callback2 = filePickRequest.getCallback()) == null) {
            return true;
        }
        callback2.onReceiveValue(null);
        return true;
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public boolean onPermissionRequest(WebTab tab, PermissionRequest request) {
        PermissionRequest permissionRequest;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(request, "request");
        if (tab != this.this$0.tab) {
            return false;
        }
        String[] resources = request.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        for (String str : resources) {
            if (Intrinsics.areEqual(str, "android.webkit.resource.AUDIO_CAPTURE") || Intrinsics.areEqual(str, "android.webkit.resource.VIDEO_CAPTURE")) {
                BrowserPermissionRequests browserPermissionRequests = this.this$0.mediaPermissions;
                String string = request.getOrigin().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                BrowserPermissionRequests.Pending pendingReplace = browserPermissionRequests.replace(string, request);
                if (pendingReplace == null || (permissionRequest = (PermissionRequest) pendingReplace.getValue()) == null) {
                    return true;
                }
                permissionRequest.deny();
                return true;
            }
        }
        return false;
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onPermissionRequestCanceled(WebTab tab, PermissionRequest request) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(request, "request");
        BrowserPermissionRequests.Pending<PermissionRequest> value = this.this$0.getPagePermission$app_release().getValue();
        if (value != null) {
            if (value.getValue() != request) {
                value = null;
            }
            if (value != null) {
                this.this$0.mediaPermissions.take(value.getId());
            }
        }
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public boolean onGeolocationRequest(WebTab tab, String origin, GeolocationPermissions.Callback callback) {
        String str;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (tab != this.this$0.tab || (str = origin) == null || StringsKt.isBlank(str)) {
            return false;
        }
        BrowserPermissionRequests.Pending<GeolocationPermissions.Callback> value = this.this$0.getGeoPermission$app_release().getValue();
        if (value != null) {
            this.this$0.answerGeolocation(value.getId(), false);
        }
        this.this$0.locationPermissions.replace(origin, callback);
        return true;
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onGeolocationPermissionsHidePrompt(WebTab tab) {
        BrowserPermissionRequests.Pending<GeolocationPermissions.Callback> value;
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (tab != this.this$0.tab || (value = this.this$0.getGeoPermission$app_release().getValue()) == null) {
            return;
        }
        this.this$0.locationPermissions.take(value.getId());
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onDialog(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (tab == this.this$0.tab) {
            this.this$0._dialog.setValue(tab.getDialogs().getCurrent());
        }
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public boolean onFullscreen(WebTab tab, View view, WebChromeClient.CustomViewCallback callback) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (tab != this.this$0.tab) {
            return false;
        }
        this.this$0.clearFullscreen();
        this.this$0._fullscreen.setValue(new FullscreenVideo(view, callback));
        return true;
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onExitFullscreen(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (tab == this.this$0.tab) {
            this.this$0.clearFullscreen();
        }
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onExternalLink(WebTab tab, ExternalLink link) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(link, "link");
        if (tab == this.this$0.tab) {
            this.this$0._notice.setValue(UiTextKt.tr(R.string.browser_blocked_app_link, new Object[0]));
        }
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onDownload(WebTab tab, String url, String userAgent, String contentDisposition, String mime) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, null, null, new UserBrowser$listener$1$onDownload$1(this.this$0, url, userAgent, contentDisposition, mime, null), 3, null);
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onCrashed(final WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Handler handler = this.this$0.main;
        final UserBrowser userBrowser = this.this$0;
        handler.post(new Runnable() { // from class: com.wangzan101.mika.browser.UserBrowser$listener$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                UserBrowser$listener$1.onCrashed$lambda$9(userBrowser, tab);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCrashed$lambda$9(UserBrowser userBrowser, WebTab webTab) {
        if (userBrowser.opener == null || webTab != userBrowser.tab) {
            userBrowser.closeTab(webTab.getId());
        } else {
            userBrowser.closePopup();
        }
        userBrowser._notice.setValue(UiTextKt.tr(R.string.browser_crashed, new Object[0]));
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public boolean onCreateWindow(WebTab tab, boolean isUserGesture, Message resultMsg) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        if (!isUserGesture || tab != this.this$0.tab || this.this$0.opener != null || !this.this$0.openTabs.contains(tab)) {
            return false;
        }
        Object obj = resultMsg.obj;
        WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
        if (webViewTransport == null) {
            return false;
        }
        this.this$0.stopFind();
        WebTab webTabCreateTab = this.this$0.createTab();
        webViewTransport.setWebView(webTabCreateTab.getView());
        resultMsg.sendToTarget();
        ViewParent parent = tab.getView().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(tab.getView());
        }
        this.this$0.opener = tab;
        this.this$0.loginFor.put(webTabCreateTab, null);
        this.this$0.setTab(webTabCreateTab);
        this.this$0.place();
        this.this$0.getLoans().swapped(tab, webTabCreateTab);
        this.this$0.publishTabs();
        return true;
    }

    @Override // com.wangzan101.mika.cap.web.WebTab.Listener
    public void onCloseWindow(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (tab == this.this$0.tab) {
            this.this$0.closePopup();
        }
    }
}
