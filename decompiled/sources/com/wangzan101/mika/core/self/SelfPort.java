package com.wangzan101.mika.core.self;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0002\u0010\u000fJ*\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u0004J(\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010!J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0096@¢\u0006\u0002\u0010\u0004J\u0016\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0017J\u000e\u0010'\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0004J&\u0010(\u001a\b\u0012\u0004\u0012\u00020)0#2\u0006\u0010*\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010\u000fJ\"\u0010+\u001a\u00020,2\u0006\u0010\u001b\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010-\u001a\u00020\u0015H\u0016J\u0018\u0010.\u001a\u00020,2\u0006\u0010&\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u0015H\u0016¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/core/self/SelfPort;", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/self/SelfStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openScreen", "Lcom/wangzan101/mika/core/self/SelfResult;", "screen", "Lcom/wangzan101/mika/core/self/SelfScreen;", AppsAfterTask.KEY_NOTE, "", "(Lcom/wangzan101/mika/core/self/SelfScreen;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openFile", "path", "name", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notify", TerminalActivity.EXTRA_TITLE, "body", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/self/SelfScreen;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copy", "", "text", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "browserState", "Lcom/wangzan101/mika/core/self/SelfBrowserState;", "openInBrowser", ImagesContract.URL, "show", HelperHandoff.KEY_REASON, "(Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchInBrowser", SearchIntents.EXTRA_QUERY, "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sites", "", "Lcom/wangzan101/mika/core/self/SelfSite;", "loginSite", "host", "confirmLogin", "favorites", "Lcom/wangzan101/mika/core/self/SelfFavorite;", "op", "browserConsent", "Lcom/wangzan101/mika/core/self/SelfConsent;", "replaces", "loginConsent", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SelfPort {
    SelfConsent browserConsent(String url, String query, boolean replaces);

    Object browserState(Continuation<? super SelfBrowserState> continuation);

    Object confirmLogin(Continuation<? super SelfResult> continuation);

    Object copy(String str, Continuation<? super Boolean> continuation);

    Object favorites(String str, String str2, Continuation<? super List<SelfFavorite>> continuation);

    SelfConsent loginConsent(String host, boolean replaces);

    Object loginSite(String str, Continuation<? super SelfResult> continuation);

    Object notify(String str, String str2, SelfScreen selfScreen, Continuation<? super SelfResult> continuation);

    Object openFile(String str, String str2, Continuation<? super SelfResult> continuation);

    Object openInBrowser(String str, boolean z, String str2, Continuation<? super SelfResult> continuation);

    Object openScreen(SelfScreen selfScreen, String str, Continuation<? super SelfResult> continuation);

    Object searchInBrowser(String str, boolean z, Continuation<? super SelfResult> continuation);

    Object sites(Continuation<? super List<SelfSite>> continuation);

    Object status(Continuation<? super SelfStatus> continuation);

    /* JADX INFO: compiled from: SelfPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object openScreen$default(SelfPort selfPort, SelfScreen selfScreen, String str, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openScreen");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            return selfPort.openScreen(selfScreen, str, continuation);
        }

        public static /* synthetic */ Object openFile$default(SelfPort selfPort, String str, String str2, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openFile");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return selfPort.openFile(str, str2, continuation);
        }

        public static /* synthetic */ Object notify$default(SelfPort selfPort, String str, String str2, SelfScreen selfScreen, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notify");
            }
            if ((i & 4) != 0) {
                selfScreen = null;
            }
            return selfPort.notify(str, str2, selfScreen, continuation);
        }

        public static Object browserState(SelfPort selfPort, Continuation<? super SelfBrowserState> continuation) {
            return new SelfBrowserState(false, null, null, null, false, false, 63, null);
        }

        public static Object openInBrowser(SelfPort selfPort, String str, boolean z, String str2, Continuation<? super SelfResult> continuation) {
            return new SelfResult(false, false, false, false, false, SystemActionResult.NOT_SUPPORTED, 30, null);
        }

        public static Object searchInBrowser(SelfPort selfPort, String str, boolean z, Continuation<? super SelfResult> continuation) {
            return new SelfResult(false, false, false, false, false, SystemActionResult.NOT_SUPPORTED, 30, null);
        }

        public static Object sites(SelfPort selfPort, Continuation<? super List<SelfSite>> continuation) {
            return CollectionsKt.emptyList();
        }

        public static Object loginSite(SelfPort selfPort, String str, Continuation<? super SelfResult> continuation) {
            return new SelfResult(false, false, false, false, false, SystemActionResult.NOT_SUPPORTED, 30, null);
        }

        public static Object confirmLogin(SelfPort selfPort, Continuation<? super SelfResult> continuation) {
            return new SelfResult(false, false, false, false, false, SystemActionResult.NOT_SUPPORTED, 30, null);
        }

        public static Object favorites(SelfPort selfPort, String str, String str2, Continuation<? super List<SelfFavorite>> continuation) {
            return CollectionsKt.emptyList();
        }

        public static SelfConsent browserConsent(SelfPort selfPort, String url, String str, boolean z) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new SelfConsent("", "", "");
        }

        public static SelfConsent loginConsent(SelfPort selfPort, String host, boolean z) {
            Intrinsics.checkNotNullParameter(host, "host");
            return new SelfConsent("", "", "");
        }
    }
}
