package com.wangzan101.mika.browser.ui;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewGroup;
import android.webkit.GeolocationPermissions;
import android.webkit.MimeTypeMap;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.R;
import com.wangzan101.mika.browser.BrowserDownloads;
import com.wangzan101.mika.browser.BrowserFavorites;
import com.wangzan101.mika.browser.BrowserPage;
import com.wangzan101.mika.browser.BrowserPermissionRequests;
import com.wangzan101.mika.browser.BrowserTab;
import com.wangzan101.mika.browser.ChooserMimeTypes;
import com.wangzan101.mika.browser.CustomSearchEngine;
import com.wangzan101.mika.browser.FavoriteEdits;
import com.wangzan101.mika.browser.FavoriteSite;
import com.wangzan101.mika.browser.FilePickRequest;
import com.wangzan101.mika.browser.FindState;
import com.wangzan101.mika.browser.FullscreenVideo;
import com.wangzan101.mika.browser.PageAskMode;
import com.wangzan101.mika.browser.PageBookmark;
import com.wangzan101.mika.browser.PageHosts;
import com.wangzan101.mika.browser.RecentItem;
import com.wangzan101.mika.browser.RecentPage;
import com.wangzan101.mika.browser.RecentPages;
import com.wangzan101.mika.browser.SearchEngineChoices;
import com.wangzan101.mika.browser.SearchEngineSpec;
import com.wangzan101.mika.browser.SiteFace;
import com.wangzan101.mika.browser.SiteLook;
import com.wangzan101.mika.browser.SiteLooks;
import com.wangzan101.mika.browser.StartPageModel;
import com.wangzan101.mika.browser.UserBrowser;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.cap.web.SiteEntry;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: BrowserScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0002\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0002\u0010\u0012\u001a\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¢\u0006\u0002\u0010\u0016\u001a9\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001c\u001a\"\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bH\u0002\u001a\u001a\u0010\"\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000bH\u0002\u001a1\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020%2\u001a\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00010'H\u0003¢\u0006\u0002\u0010(\u001a\u000f\u0010)\u001a\u0004\u0018\u00010**\u00020\u001fH\u0080\u0010\"\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006+²\u0006\f\u0010,\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u000100X\u008a\u0084\u0002²\u0006\f\u00101\u001a\u0004\u0018\u00010%X\u008a\u0084\u0002²\u0006\f\u00102\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\f\u00103\u001a\u0004\u0018\u000104X\u008a\u0084\u0002²\u0006\u0012\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106X\u008a\u0084\u0002²\u0006\u0012\u00108\u001a\n\u0012\u0004\u0012\u000209\u0018\u000106X\u008a\u0084\u0002²\u0006\u0010\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u000eX\u008a\u0084\u0002²\u0006\u0010\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u000eX\u008a\u0084\u0002²\u0006\n\u0010>\u001a\u00020?X\u008a\u0084\u0002²\u0006\u0010\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u000eX\u008a\u0084\u0002²\u0006\u0016\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020D0CX\u008a\u0084\u0002²\u0006\u0010\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u000eX\u008a\u0084\u0002²\u0006\n\u0010G\u001a\u00020HX\u008a\u0084\u0002²\u0006\f\u0010I\u001a\u0004\u0018\u00010JX\u008a\u0084\u0002²\u0006\n\u0010K\u001a\u00020LX\u008a\u0084\u0002²\u0006\n\u0010M\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010Q\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"BrowserScreen", "", LazyWebPort.UNAVAILABLE, "Lcom/wangzan101/mika/browser/UserBrowser;", "onBack", "Lkotlin/Function0;", "returnOnClose", "", "(Lcom/wangzan101/mika/browser/UserBrowser;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "LOCATION_PERMISSIONS", "", "", "[Ljava/lang/String;", "mediaAndroidPermissions", "", "resources", "([Ljava/lang/String;)Ljava/util/List;", "mediaPermissionText", "([Ljava/lang/String;)Ljava/lang/String;", "chooserMimeTypes", "params", "Landroid/webkit/WebChromeClient$FileChooserParams;", "(Landroid/webkit/WebChromeClient$FileChooserParams;)[Ljava/lang/String;", "WebPermissionDialog", KnowledgeIndex.SITE, "what", "onAllow", "onDeny", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "share", "context", "Landroid/content/Context;", ImagesContract.URL, TerminalActivity.EXTRA_TITLE, "openOutside", "PageDialogBox", "d", "Lcom/wangzan101/mika/core/screen/uistate/PageDialog;", TaskService.EXTRA_ANSWER, "Lkotlin/Function2;", "(Lcom/wangzan101/mika/core/screen/uistate/PageDialog;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "findActivity", "Landroid/app/Activity;", "app_release", "filePickerId", "mediaPermissionId", "locationPermissionId", "page", "Lcom/wangzan101/mika/browser/BrowserPage;", "dialog", HistoryRead.NOTICE, "filePick", "Lcom/wangzan101/mika/browser/FilePickRequest;", "pagePermission", "Lcom/wangzan101/mika/browser/BrowserPermissionRequests$Pending;", "Landroid/webkit/PermissionRequest;", "geoPermission", "Landroid/webkit/GeolocationPermissions$Callback;", "registry", "Lcom/wangzan101/mika/cap/web/SiteEntry;", "recentPages", "Lcom/wangzan101/mika/browser/RecentPage;", "edits", "Lcom/wangzan101/mika/browser/FavoriteEdits;", "bookmarks", "Lcom/wangzan101/mika/browser/PageBookmark;", "looks", "", "Lcom/wangzan101/mika/browser/SiteLook;", "tabs", "Lcom/wangzan101/mika/browser/BrowserTab;", "find", "Lcom/wangzan101/mika/browser/FindState;", "fullscreen", "Lcom/wangzan101/mika/browser/FullscreenVideo;", "searchEngines", "Lcom/wangzan101/mika/browser/SearchEngineChoices;", "moreOpen", "bookmarksOpen", "downloadsOpen", "menuOpen", "tabsOpen", "historyOpen", "clearOpen", "input"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BrowserScreenKt {
    private static final String[] LOCATION_PERMISSIONS = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$143(UserBrowser userBrowser, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        BrowserScreen(userBrowser, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageDialogBox$lambda$152(PageDialog pageDialog, Function2 function2, int i, Composer composer, int i2) {
        PageDialogBox(pageDialog, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebPermissionDialog$lambda$146(String str, String str2, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        WebPermissionDialog(str, str2, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x043b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0472  */
    /* JADX WARN: Code duplicated, block: B:108:0x047e  */
    /* JADX WARN: Code duplicated, block: B:111:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:113:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:116:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:118:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:121:0x052c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0534  */
    /* JADX WARN: Code duplicated, block: B:126:0x0554  */
    /* JADX WARN: Code duplicated, block: B:128:0x055c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0586  */
    /* JADX WARN: Code duplicated, block: B:134:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:138:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:141:0x05da  */
    /* JADX WARN: Code duplicated, block: B:142:0x05df  */
    /* JADX WARN: Code duplicated, block: B:145:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:149:0x0602  */
    /* JADX WARN: Code duplicated, block: B:152:0x0656  */
    /* JADX WARN: Code duplicated, block: B:155:0x0661  */
    /* JADX WARN: Code duplicated, block: B:156:0x0671  */
    /* JADX WARN: Code duplicated, block: B:160:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:162:0x06c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:164:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:168:0x0719  */
    /* JADX WARN: Code duplicated, block: B:170:0x0721  */
    /* JADX WARN: Code duplicated, block: B:173:0x0741  */
    /* JADX WARN: Code duplicated, block: B:177:0x0750  */
    /* JADX WARN: Code duplicated, block: B:180:0x075d  */
    /* JADX WARN: Code duplicated, block: B:181:0x075f  */
    /* JADX WARN: Code duplicated, block: B:184:0x076b  */
    /* JADX WARN: Code duplicated, block: B:185:0x076d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0775  */
    /* JADX WARN: Code duplicated, block: B:192:0x0781  */
    /* JADX WARN: Code duplicated, block: B:195:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:197:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:200:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:204:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:207:0x0866  */
    /* JADX WARN: Code duplicated, block: B:209:0x087c  */
    /* JADX WARN: Code duplicated, block: B:211:0x0884  */
    /* JADX WARN: Code duplicated, block: B:214:0x08af  */
    /* JADX WARN: Code duplicated, block: B:216:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:219:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:221:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:224:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:226:0x0903  */
    /* JADX WARN: Code duplicated, block: B:228:0x091c  */
    /* JADX WARN: Code duplicated, block: B:231:0x0938  */
    /* JADX WARN: Code duplicated, block: B:233:0x094b  */
    /* JADX WARN: Code duplicated, block: B:235:0x0953  */
    /* JADX WARN: Code duplicated, block: B:237:0x0965  */
    /* JADX WARN: Code duplicated, block: B:240:0x096f  */
    /* JADX WARN: Code duplicated, block: B:244:0x0978  */
    /* JADX WARN: Code duplicated, block: B:247:0x097f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:249:0x0983  */
    /* JADX WARN: Code duplicated, block: B:252:0x098c  */
    /* JADX WARN: Code duplicated, block: B:253:0x0991  */
    /* JADX WARN: Code duplicated, block: B:255:0x09db  */
    /* JADX WARN: Code duplicated, block: B:259:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:262:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:264:0x0a2e  */
    /* JADX WARN: Code duplicated, block: B:268:0x0a52 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:273:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:277:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:279:0x0aa3  */
    /* JADX WARN: Code duplicated, block: B:281:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:284:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:286:0x0ada  */
    /* JADX WARN: Code duplicated, block: B:290:0x0b02  */
    /* JADX WARN: Code duplicated, block: B:292:0x0b1c  */
    /* JADX WARN: Code duplicated, block: B:294:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:297:0x0b46  */
    /* JADX WARN: Code duplicated, block: B:299:0x0b4e  */
    /* JADX WARN: Code duplicated, block: B:302:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:304:0x0b78  */
    /* JADX WARN: Code duplicated, block: B:307:0x0b9a  */
    /* JADX WARN: Code duplicated, block: B:309:0x0ba2  */
    /* JADX WARN: Code duplicated, block: B:311:0x0bb6  */
    /* JADX WARN: Code duplicated, block: B:314:0x0bcb  */
    /* JADX WARN: Code duplicated, block: B:316:0x0bdf  */
    /* JADX WARN: Code duplicated, block: B:318:0x0be7  */
    /* JADX WARN: Code duplicated, block: B:321:0x0c06  */
    /* JADX WARN: Code duplicated, block: B:323:0x0c0e  */
    /* JADX WARN: Code duplicated, block: B:326:0x0c2b  */
    /* JADX WARN: Code duplicated, block: B:328:0x0c33  */
    /* JADX WARN: Code duplicated, block: B:331:0x0c57  */
    /* JADX WARN: Code duplicated, block: B:333:0x0c5f  */
    /* JADX WARN: Code duplicated, block: B:337:0x0c80  */
    /* JADX WARN: Code duplicated, block: B:339:0x0c94  */
    /* JADX WARN: Code duplicated, block: B:341:0x0c9c  */
    /* JADX WARN: Code duplicated, block: B:344:0x0cc4  */
    /* JADX WARN: Code duplicated, block: B:346:0x0ccc  */
    /* JADX WARN: Code duplicated, block: B:349:0x0cea  */
    /* JADX WARN: Code duplicated, block: B:351:0x0cf2  */
    /* JADX WARN: Code duplicated, block: B:354:0x0d14  */
    /* JADX WARN: Code duplicated, block: B:356:0x0d1c  */
    /* JADX WARN: Code duplicated, block: B:358:0x0d37  */
    /* JADX WARN: Code duplicated, block: B:361:0x0d47  */
    /* JADX WARN: Code duplicated, block: B:363:0x0d57  */
    /* JADX WARN: Code duplicated, block: B:365:0x0d5f  */
    /* JADX WARN: Code duplicated, block: B:368:0x0d86  */
    /* JADX WARN: Code duplicated, block: B:370:0x0d8e  */
    /* JADX WARN: Code duplicated, block: B:375:0x0dae  */
    /* JADX WARN: Code duplicated, block: B:377:0x0dc4  */
    /* JADX WARN: Code duplicated, block: B:379:0x0dcc  */
    /* JADX WARN: Code duplicated, block: B:384:0x0e13  */
    /* JADX WARN: Code duplicated, block: B:386:0x0e23  */
    /* JADX WARN: Code duplicated, block: B:388:0x0e2b  */
    /* JADX WARN: Code duplicated, block: B:392:0x0e4a  */
    /* JADX WARN: Code duplicated, block: B:396:0x0e55  */
    /* JADX WARN: Code duplicated, block: B:398:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:59:0x0131  */
    /* JADX WARN: Code duplicated, block: B:62:0x0153  */
    /* JADX WARN: Code duplicated, block: B:65:0x018d  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:75:0x0202  */
    /* JADX WARN: Code duplicated, block: B:78:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:80:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x0328  */
    /* JADX WARN: Code duplicated, block: B:89:0x035b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0393  */
    /* JADX WARN: Code duplicated, block: B:95:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:98:0x0403  */
    public static final void BrowserScreen(final UserBrowser browser, final Function0<Unit> onBack, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z2;
        int i4;
        boolean z3;
        final Context context;
        Object objRememberedValue;
        boolean z4;
        final MutableState mutableState;
        boolean zChanged;
        Object objRememberedValue2;
        boolean zChanged2;
        Object objRememberedValue3;
        Object objRememberedValue4;
        final MutableState mutableState2;
        Object objRememberedValue5;
        final MutableState mutableState3;
        boolean zChanged3;
        Object objRememberedValue6;
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult;
        boolean zChanged4;
        Object objRememberedValue7;
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2;
        State stateCollectAsState;
        State stateCollectAsState2;
        State stateCollectAsState3;
        State stateCollectAsState4;
        State stateCollectAsState5;
        State stateCollectAsState6;
        State stateCollectAsState7;
        State stateCollectAsState8;
        State stateCollectAsState9;
        boolean zChanged5;
        Object objRememberedValue8;
        final Activity activity;
        Object objRememberedValue9;
        final MutableState mutableState4;
        Object objRememberedValue10;
        final MutableState mutableState5;
        Object objRememberedValue11;
        final MutableState mutableState6;
        Object objRememberedValue12;
        final MutableState mutableState7;
        Object objRememberedValue13;
        MutableState mutableState8;
        Object objRememberedValue14;
        MutableState mutableState9;
        Object objRememberedValue15;
        MutableState mutableState10;
        boolean zChanged6;
        Object objRememberedValue16;
        final State state;
        final Function1 function1;
        boolean zChanged7;
        Object objRememberedValue17;
        boolean zChanged8;
        Object objRememberedValue18;
        List list;
        boolean zChanged9;
        Object objRememberedValue19;
        boolean zChangedInstance;
        Object objRememberedValue20;
        final Function1 function2;
        Object objRememberedValue21;
        CoroutineScope coroutineScope;
        boolean zChanged10;
        Object objRememberedValue22;
        PageChat pageChat;
        BrowserPage browserPageBrowserScreen$lambda$23;
        String url;
        boolean zChanged11;
        BrowserScreenKt$BrowserScreen$1$1 browserScreenKt$BrowserScreen$1$1;
        String strBrowserScreen$lambda$2;
        boolean zChanged12;
        BrowserScreenKt$BrowserScreen$2$1 browserScreenKt$BrowserScreen$2$1RememberedValue;
        String str;
        String str2;
        int i5;
        boolean zChanged13;
        Object objRememberedValue23;
        Activity applicationContext;
        final PageHosts.Host host;
        final Lifecycle lifecycle;
        boolean zChangedInstance2;
        Object objRememberedValue24;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objRememberedValue25;
        final boolean z9;
        boolean zChangedInstance3;
        Object objRememberedValue26;
        boolean zChanged14;
        BrowserScreenKt$BrowserScreen$6$1 browserScreenKt$BrowserScreen$6$1;
        Composer composer2;
        int i6;
        int i7;
        final UserBrowser userBrowser;
        final Function1 function3;
        int i8;
        int i9;
        BrowserPermissionRequests.Pending<PermissionRequest> pendingBrowserScreen$lambda$27;
        final BrowserPermissionRequests.Pending<PermissionRequest> pending;
        boolean zChanged15;
        Object objRememberedValue27;
        int i10;
        MutableState mutableState11;
        boolean zChangedInstance4;
        Object objRememberedValue28;
        BrowserPermissionRequests.Pending<GeolocationPermissions.Callback> pendingBrowserScreen$lambda$28;
        final BrowserPermissionRequests.Pending<GeolocationPermissions.Callback> pending2;
        final MutableState mutableState12;
        final MutableState mutableState13;
        final MutableState mutableState14;
        int i11;
        FullscreenVideo fullscreenVideoBrowserScreen$lambda$36;
        PageDialog pageDialogBrowserScreen$lambda$24;
        boolean zChangedInstance5;
        BrowserScreenKt$BrowserScreen$32$1$1 browserScreenKt$BrowserScreen$32$1$1RememberedValue;
        boolean zChangedInstance6;
        Object objRememberedValue29;
        boolean zChanged16;
        Object objRememberedValue30;
        boolean zChangedInstance7;
        Object objRememberedValue31;
        boolean zChanged17;
        Object objRememberedValue32;
        boolean zChanged18;
        Object objRememberedValue33;
        boolean zChangedInstance8;
        Object objRememberedValue34;
        RecentPages recent;
        boolean zChangedInstance9;
        BrowserScreenKt$BrowserScreen$28$1 browserScreenKt$BrowserScreen$28$1RememberedValue;
        boolean zChanged19;
        Object objRememberedValue35;
        boolean zChanged20;
        Object objRememberedValue36;
        boolean zChangedInstance10;
        BrowserScreenKt$BrowserScreen$23$1 browserScreenKt$BrowserScreen$23$1RememberedValue;
        boolean zChanged21;
        Object objRememberedValue37;
        boolean zChanged22;
        Object objRememberedValue38;
        boolean zChanged23;
        Object objRememberedValue39;
        boolean zChanged24;
        Object objRememberedValue40;
        boolean zChanged25;
        Object objRememberedValue41;
        final MutableState mutableState15;
        final Context context2;
        boolean zChanged26;
        Object objRememberedValue42;
        boolean zChangedInstance11;
        Object objRememberedValue43;
        boolean zChanged27;
        Object objRememberedValue44;
        boolean zChanged28;
        Object objRememberedValue45;
        boolean zChanged29;
        Object objRememberedValue46;
        boolean zChangedInstance12;
        Object objRememberedValue47;
        boolean zChangedInstance13;
        Object objRememberedValue48;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(browser, "browser");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1888559698);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(browser) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
            }
            i4 = i3;
            if ((i4 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i12 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1888559698, i4, -1, "com.wangzan101.mika.browser.ui.BrowserScreen (BrowserScreen.kt:88)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume;
                Object[] objArr = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$1$lambda$0();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                z4 = z3;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                ActivityResultContracts.OpenDocument openDocument = new ActivityResultContracts.OpenDocument();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(browser);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$6$lambda$5(browser, mutableState, (Uri) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult3 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
                ActivityResultContracts.OpenMultipleDocuments openMultipleDocuments = new ActivityResultContracts.OpenMultipleDocuments();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(browser);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$8$lambda$7(browser, mutableState, (List) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult4 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openMultipleDocuments, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
                Object[] objArr2 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$10$lambda$9();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
                Object[] objArr3 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$14$lambda$13();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
                ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions = new ActivityResultContracts.RequestMultiplePermissions();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged3 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(browser);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$19$lambda$18(browser, mutableState2, (Map) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions, (Function1) objRememberedValue6, composerStartRestartGroup, 0);
                ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions2 = new ActivityResultContracts.RequestMultiplePermissions();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged4 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(browser);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$22$lambda$21(browser, mutableState3, (Map) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions2, (Function1) objRememberedValue7, composerStartRestartGroup, 0);
                stateCollectAsState = SnapshotStateKt.collectAsState(browser.getPage(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState10 = SnapshotStateKt.collectAsState(browser.getDialog(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(browser.getNotice(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState11 = SnapshotStateKt.collectAsState(browser.getFilePick(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState12 = SnapshotStateKt.collectAsState(browser.getPagePermission$app_release(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState13 = SnapshotStateKt.collectAsState(browser.getGeoPermission$app_release(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(browser.getSites().getEntries(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState4 = SnapshotStateKt.collectAsState(browser.getRecent().getEntries(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState5 = SnapshotStateKt.collectAsState(browser.getFavorites().getEdits(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState6 = SnapshotStateKt.collectAsState(browser.getBookmarks().getEntries(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState7 = SnapshotStateKt.collectAsState(browser.getLooks().getEntries(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState8 = SnapshotStateKt.collectAsState(browser.getTabs(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState14 = SnapshotStateKt.collectAsState(browser.getFind(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState15 = SnapshotStateKt.collectAsState(browser.getFullscreen(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState9 = SnapshotStateKt.collectAsState(browser.getSearchEngine().getChoices(), null, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged5 = composerStartRestartGroup.changed(context);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChanged5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = findActivity(context);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                activity = (Activity) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                Object[] objArr4 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$40$lambda$39();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState4 = mutableState3;
                MutableState mutableState16 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue9, composerStartRestartGroup, 3072, 6);
                Object[] objArr5 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$44$lambda$43();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue10, composerStartRestartGroup, 3072, 6);
                Object[] objArr6 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$48$lambda$47();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState6 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue11, composerStartRestartGroup, 3072, 6);
                Object[] objArr7 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$52$lambda$51();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState7 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr7, (Saver) null, (String) null, (Function0) objRememberedValue12, composerStartRestartGroup, 3072, 6);
                Object[] objArr8 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$56$lambda$55();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState8 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr8, (Saver) null, (String) null, (Function0) objRememberedValue13, composerStartRestartGroup, 3072, 6);
                Object[] objArr9 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$60$lambda$59();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState9 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr9, (Saver) null, (String) null, (Function0) objRememberedValue14, composerStartRestartGroup, 3072, 6);
                Object[] objArr10 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$64$lambda$63();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState10 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr10, (Saver) null, (String) null, (Function0) objRememberedValue15, composerStartRestartGroup, 3072, 6);
                Map<String, SiteLook> mapBrowserScreen$lambda$33 = BrowserScreen$lambda$33(stateCollectAsState7);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged6 = composerStartRestartGroup.changed(mapBrowserScreen$lambda$33);
                objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (!zChanged6 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    state = stateCollectAsState7;
                    objRememberedValue16 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda44
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$68$lambda$67(browser, state, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                } else {
                    state = stateCollectAsState7;
                }
                function1 = (Function1) objRememberedValue16;
                composerStartRestartGroup.endReplaceGroup();
                FavoriteEdits favoriteEditsBrowserScreen$lambda$31 = BrowserScreen$lambda$31(stateCollectAsState5);
                List<SiteEntry> listBrowserScreen$lambda$29 = BrowserScreen$lambda$29(stateCollectAsState3);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged7 = composerStartRestartGroup.changed(favoriteEditsBrowserScreen$lambda$31) | composerStartRestartGroup.changed(listBrowserScreen$lambda$29);
                objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                if (zChanged7 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue17 = BrowserFavorites.Companion.combine$default(BrowserFavorites.INSTANCE, BrowserScreen$lambda$31(stateCollectAsState5), BrowserScreen$lambda$29(stateCollectAsState3), 0, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
                }
                List list2 = (List) objRememberedValue17;
                composerStartRestartGroup.endReplaceGroup();
                List<RecentPage> listBrowserScreen$lambda$30 = BrowserScreen$lambda$30(stateCollectAsState4);
                Map<String, SiteLook> mapBrowserScreen$lambda$34 = BrowserScreen$lambda$33(state);
                SearchEngineChoices searchEngineChoicesBrowserScreen$lambda$37 = BrowserScreen$lambda$37(stateCollectAsState9);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged8 = composerStartRestartGroup.changed(mapBrowserScreen$lambda$34) | composerStartRestartGroup.changed(listBrowserScreen$lambda$30) | composerStartRestartGroup.changed(searchEngineChoicesBrowserScreen$lambda$37);
                objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                if (zChanged8 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue18 = StartPageModel.INSTANCE.recentRows(BrowserScreen$lambda$30(stateCollectAsState4), new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda45
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$71$lambda$70(function1, (String) obj);
                        }
                    }, BrowserScreen$lambda$37(stateCollectAsState9).getAll());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                }
                list = (List) objRememberedValue18;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged9 = composerStartRestartGroup.changed(list);
                objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                if (zChanged9 || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue19 = CollectionsKt.take(list, 10);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
                }
                List list3 = (List) objRememberedValue19;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance = composerStartRestartGroup.changedInstance(context);
                objRememberedValue20 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue20 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda46
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$74$lambda$73(context, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
                }
                function2 = (Function1) objRememberedValue20;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue21 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue21 = compositionScopedCoroutineScopeCanceller;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue21).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged10 = composerStartRestartGroup.changed(browser);
                objRememberedValue22 = composerStartRestartGroup.rememberedValue();
                if (zChanged10 || objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                    Context applicationContext2 = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    objRememberedValue22 = new PageChat(applicationContext2, browser, coroutineScope);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
                }
                pageChat = (PageChat) objRememberedValue22;
                composerStartRestartGroup.endReplaceGroup();
                browserPageBrowserScreen$lambda$23 = BrowserScreen$lambda$23(stateCollectAsState);
                if (browserPageBrowserScreen$lambda$23 != null) {
                    url = browserPageBrowserScreen$lambda$23.getUrl();
                } else {
                    url = null;
                }
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged11 = composerStartRestartGroup.changed(pageChat) | composerStartRestartGroup.changed(url);
                Object objRememberedValue49 = composerStartRestartGroup.rememberedValue();
                if (!zChanged11 || objRememberedValue49 == Composer.INSTANCE.getEmpty()) {
                    browserScreenKt$BrowserScreen$1$1 = new BrowserScreenKt$BrowserScreen$1$1(pageChat, url, null);
                    composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$1$1);
                } else {
                    browserScreenKt$BrowserScreen$1$1 = objRememberedValue49;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(url, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) browserScreenKt$BrowserScreen$1$1, composerStartRestartGroup, 0);
                FilePickRequest filePickRequestBrowserScreen$lambda$26 = BrowserScreen$lambda$26(stateCollectAsState11);
                strBrowserScreen$lambda$2 = BrowserScreen$lambda$2(mutableState);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChanged12 = composerStartRestartGroup.changed(stateCollectAsState11) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(browser) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult4) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult3);
                browserScreenKt$BrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged12) {
                    str = strBrowserScreen$lambda$2;
                } else {
                    str = strBrowserScreen$lambda$2;
                    if (browserScreenKt$BrowserScreen$2$1RememberedValue != Composer.INSTANCE.getEmpty()) {
                        str2 = str;
                        i5 = 5004770;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(filePickRequestBrowserScreen$lambda$26, str2, (Function2) browserScreenKt$BrowserScreen$2$1RememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChanged13 = composerStartRestartGroup.changed(browser) | composerStartRestartGroup.changed(activity);
                    objRememberedValue23 = composerStartRestartGroup.rememberedValue();
                    if (zChanged13 || objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                        if (activity != null) {
                            applicationContext = activity;
                        } else {
                            applicationContext = context.getApplicationContext();
                        }
                        Intrinsics.checkNotNull(applicationContext);
                        objRememberedValue23 = browser.newHost(applicationContext);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
                    }
                    host = (PageHosts.Host) objRememberedValue23;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localLifecycleOwner);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycle = ((LifecycleOwner) objConsume2).getLifecycle();
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(browser) | composerStartRestartGroup.changedInstance(host) | composerStartRestartGroup.changedInstance(lifecycle) | composerStartRestartGroup.changedInstance(activity);
                    objRememberedValue24 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.DisposableEffect(browser, host, lifecycle, (Function1) objRememberedValue24, composerStartRestartGroup, i4 & 14);
                    if (BrowserScreen$lambda$23(stateCollectAsState) == null || !BrowserScreen$lambda$34(stateCollectAsState8).isEmpty()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    if ((i4 & 896) == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zChangedInstance14 = z6 | composerStartRestartGroup.changedInstance(browser);
                    if ((i4 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = zChangedInstance14 | z7;
                    objRememberedValue25 = composerStartRestartGroup.rememberedValue();
                    if (!z8 || objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                        z9 = z4;
                        objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
                    } else {
                        z9 = z4;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue25, composerStartRestartGroup, 0, 0);
                    boolean active = BrowserScreen$lambda$35(stateCollectAsState14).getActive();
                    composerStartRestartGroup.startReplaceGroup(i5);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(browser);
                    objRememberedValue26 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    BackHandlerKt.BackHandler(active, (Function0) objRememberedValue26, composerStartRestartGroup, 0, 0);
                    String strBrowserScreen$lambda$25 = BrowserScreen$lambda$25(stateCollectAsState2);
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    zChanged14 = composerStartRestartGroup.changed(stateCollectAsState2) | composerStartRestartGroup.changed(function2) | composerStartRestartGroup.changedInstance(browser);
                    Object objRememberedValue50 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged14 || objRememberedValue50 == Composer.INSTANCE.getEmpty()) {
                        browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                        composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
                    } else {
                        browserScreenKt$BrowserScreen$6$1 = objRememberedValue50;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.LaunchedEffect(strBrowserScreen$lambda$25, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) browserScreenKt$BrowserScreen$6$1, composerStartRestartGroup, 0);
                    boolean z10 = z9;
                    composer2 = composerStartRestartGroup;
                    SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(977759024, true, new AnonymousClass7(mutableState16, list2, list3, r48, onBack, browser, function2, mutableState5, mutableState6, mutableState7, mutableState9, context, mutableState8, mutableState10, stateCollectAsState, stateCollectAsState6, stateCollectAsState8, stateCollectAsState9, stateCollectAsState3, pageChat, stateCollectAsState14, host), composer2, 54), composer2, 48, 1);
                    composer2.startReplaceGroup(1865662045);
                    if (BrowserScreen$lambda$45(mutableState5)) {
                        List<PageBookmark> listBrowserScreen$lambda$32 = BrowserScreen$lambda$32(stateCollectAsState6);
                        i7 = 5004770;
                        composer2.startReplaceGroup(5004770);
                        zChanged28 = composer2.changed(mutableState5);
                        objRememberedValue45 = composer2.rememberedValue();
                        if (zChanged28 || objRememberedValue45 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue45);
                        }
                        Function0 function0 = (Function0) objRememberedValue45;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-1746271574);
                        userBrowser = browser;
                        zChanged29 = composer2.changed(mutableState5) | composer2.changedInstance(userBrowser) | composer2.changed(function2);
                        objRememberedValue46 = composer2.rememberedValue();
                        if (zChanged29 || objRememberedValue46 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue46);
                        }
                        Function1 function4 = (Function1) objRememberedValue46;
                        composer2.endReplaceGroup();
                        i6 = -1633490746;
                        composer2.startReplaceGroup(-1633490746);
                        zChangedInstance12 = composer2.changedInstance(userBrowser) | composer2.changed(function2);
                        objRememberedValue47 = composer2.rememberedValue();
                        if (zChangedInstance12 || objRememberedValue47 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue47);
                        }
                        Function1 function5 = (Function1) objRememberedValue47;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(5004770);
                        zChangedInstance13 = composer2.changedInstance(userBrowser);
                        objRememberedValue48 = composer2.rememberedValue();
                        if (zChangedInstance13 || objRememberedValue48 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue48);
                        }
                        composer2.endReplaceGroup();
                        function3 = function2;
                        BrowserPagePartsKt.BookmarksSheet(listBrowserScreen$lambda$32, function1, function0, function4, function5, (Function2) objRememberedValue48, composer2, 0);
                    } else {
                        i6 = -1633490746;
                        i7 = 5004770;
                        userBrowser = browser;
                        function3 = function2;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(1865675673);
                    if (BrowserScreen$lambda$49(mutableState6)) {
                        BrowserDownloads downloads = browser.getDownloads();
                        composer2.startReplaceGroup(i7);
                        zChanged27 = composer2.changed(mutableState6);
                        objRememberedValue44 = composer2.rememberedValue();
                        if (zChanged27 || objRememberedValue44 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue44);
                        }
                        composer2.endReplaceGroup();
                        i8 = 0;
                        BrowserDownloadsSheetKt.DownloadsSheet(downloads, (Function0) objRememberedValue44, composer2, 0);
                    } else {
                        i8 = 0;
                    }
                    composer2.endReplaceGroup();
                    if (BrowserScreen$lambda$11(mutableState2) == null || BrowserScreen$lambda$15(mutableState4) != null) {
                        i9 = 1;
                    } else {
                        i9 = i8;
                    }
                    pendingBrowserScreen$lambda$27 = BrowserScreen$lambda$27(stateCollectAsState12);
                    if (pendingBrowserScreen$lambda$27 == null && i9 == 0) {
                        pending = pendingBrowserScreen$lambda$27;
                    } else {
                        pending = null;
                    }
                    composer2.startReplaceGroup(1865684095);
                    if (pending == null) {
                        mutableState11 = mutableState2;
                        i10 = i6;
                    } else {
                        String origin = pending.getOrigin();
                        String[] resources = pending.getValue().getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                        String strMediaPermissionText = mediaPermissionText(resources);
                        composer2.startReplaceGroup(-1224400529);
                        zChanged15 = composer2.changed(mutableState2) | composer2.changed(mutableState4) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending) | composer2.changedInstance(context) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                        objRememberedValue27 = composer2.rememberedValue();
                        if (!zChanged15 || objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                            i10 = -1633490746;
                            context = context;
                            final BrowserPermissionRequests.Pending<PermissionRequest> pending3 = pending;
                            mutableState4 = mutableState4;
                            mutableState11 = mutableState2;
                            Function0 function6 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending3, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                                }
                            };
                            composer2.updateRememberedValue(function6);
                            objRememberedValue27 = function6;
                        } else {
                            context = context;
                            mutableState4 = mutableState4;
                            mutableState11 = mutableState2;
                            i10 = -1633490746;
                        }
                        Function0 function7 = (Function0) objRememberedValue27;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(i10);
                        zChangedInstance4 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending);
                        objRememberedValue28 = composer2.rememberedValue();
                        if (zChangedInstance4 || objRememberedValue28 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue28);
                        }
                        composer2.endReplaceGroup();
                        WebPermissionDialog(origin, strMediaPermissionText, function7, (Function0) objRememberedValue28, composer2, 0);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    pendingBrowserScreen$lambda$28 = BrowserScreen$lambda$28(stateCollectAsState13);
                    if (pendingBrowserScreen$lambda$28 == null && i9 == 0 && BrowserScreen$lambda$27(stateCollectAsState12) == null) {
                        pending2 = pendingBrowserScreen$lambda$28;
                    } else {
                        pending2 = null;
                    }
                    composer2.startReplaceGroup(1865713648);
                    if (pending2 != null) {
                        String origin2 = pending2.getOrigin();
                        String strTr = UiTextKt.tr(R.string.browser_permission_location, new Object[i8]);
                        composer2.startReplaceGroup(-1224400529);
                        mutableState15 = mutableState4;
                        context2 = context;
                        zChanged26 = composer2.changed(mutableState11) | composer2.changed(mutableState15) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2) | composer2.changedInstance(context2) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
                        objRememberedValue42 = composer2.rememberedValue();
                        if (zChanged26 || objRememberedValue42 == Composer.INSTANCE.getEmpty()) {
                            final BrowserPermissionRequests.Pending<GeolocationPermissions.Callback> pending4 = pending2;
                            final MutableState mutableState17 = mutableState11;
                            Function0 function8 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending4, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState17, mutableState15, context2);
                                }
                            };
                            composer2.updateRememberedValue(function8);
                            objRememberedValue42 = function8;
                        }
                        Function0 function9 = (Function0) objRememberedValue42;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(i10);
                        zChangedInstance11 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2);
                        objRememberedValue43 = composer2.rememberedValue();
                        if (zChangedInstance11 || objRememberedValue43 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue43);
                        }
                        composer2.endReplaceGroup();
                        WebPermissionDialog(origin2, strTr, function9, (Function0) objRememberedValue43, composer2, 0);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(1865739000);
                    if (BrowserScreen$lambda$53(mutableState7)) {
                        int size = BrowserScreen$lambda$34(stateCollectAsState8).size();
                        composer2.startReplaceGroup(5004770);
                        zChanged22 = composer2.changed(mutableState7);
                        objRememberedValue38 = composer2.rememberedValue();
                        if (zChanged22 || objRememberedValue38 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue38);
                        }
                        Function0 function10 = (Function0) objRememberedValue38;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(i10);
                        mutableState14 = mutableState8;
                        zChanged23 = composer2.changed(mutableState7) | composer2.changed(mutableState14);
                        objRememberedValue39 = composer2.rememberedValue();
                        if (zChanged23 || objRememberedValue39 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue39);
                        }
                        Function0 function11 = (Function0) objRememberedValue39;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(i10);
                        mutableState13 = mutableState9;
                        zChanged24 = composer2.changed(mutableState7) | composer2.changed(mutableState13);
                        objRememberedValue40 = composer2.rememberedValue();
                        if (zChanged24 || objRememberedValue40 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue40);
                        }
                        Function0 function12 = (Function0) objRememberedValue40;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(i10);
                        mutableState12 = mutableState10;
                        zChanged25 = composer2.changed(mutableState7) | composer2.changed(mutableState12);
                        objRememberedValue41 = composer2.rememberedValue();
                        if (zChanged25 || objRememberedValue41 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue41);
                        }
                        composer2.endReplaceGroup();
                        BrowserPowerSheetsKt.BrowserMenuSheet(size, function10, function11, function12, (Function0) objRememberedValue41, composer2, 0);
                    } else {
                        mutableState12 = mutableState10;
                        mutableState13 = mutableState9;
                        mutableState14 = mutableState8;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(1865749686);
                    if (BrowserScreen$lambda$57(mutableState14)) {
                        List<BrowserTab> listBrowserScreen$lambda$34 = BrowserScreen$lambda$34(stateCollectAsState8);
                        composer2.startReplaceGroup(5004770);
                        zChanged19 = composer2.changed(mutableState14);
                        objRememberedValue35 = composer2.rememberedValue();
                        if (zChanged19 || objRememberedValue35 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue35);
                        }
                        Function0 function13 = (Function0) objRememberedValue35;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(i10);
                        zChanged20 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                        objRememberedValue36 = composer2.rememberedValue();
                        if (zChanged20 || objRememberedValue36 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue36);
                        }
                        Function1 function14 = (Function1) objRememberedValue36;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(5004770);
                        zChangedInstance10 = composer2.changedInstance(userBrowser);
                        browserScreenKt$BrowserScreen$23$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance10 || browserScreenKt$BrowserScreen$23$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                            composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        Function1 function15 = (Function1) ((KFunction) browserScreenKt$BrowserScreen$23$1RememberedValue);
                        composer2.startReplaceGroup(i10);
                        zChanged21 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                        objRememberedValue37 = composer2.rememberedValue();
                        if (zChanged21 || objRememberedValue37 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue37);
                        }
                        composer2.endReplaceGroup();
                        BrowserPowerSheetsKt.TabsSheet(listBrowserScreen$lambda$34, function13, function14, function15, (Function0) objRememberedValue37, composer2, 0);
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(1865759383);
                    if (BrowserScreen$lambda$61(mutableState13)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        composer2.startReplaceGroup(5004770);
                        zChanged17 = composer2.changed(mutableState13);
                        objRememberedValue32 = composer2.rememberedValue();
                        if (zChanged17 || objRememberedValue32 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue32);
                        }
                        Function0 function16 = (Function0) objRememberedValue32;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-1746271574);
                        zChanged18 = composer2.changed(mutableState13) | composer2.changedInstance(userBrowser) | composer2.changed(function3);
                        objRememberedValue33 = composer2.rememberedValue();
                        if (zChanged18 || objRememberedValue33 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue33);
                        }
                        Function1 function17 = (Function1) objRememberedValue33;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(5004770);
                        zChangedInstance8 = composer2.changedInstance(userBrowser);
                        objRememberedValue34 = composer2.rememberedValue();
                        if (zChangedInstance8 || objRememberedValue34 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue34);
                        }
                        Function1 function18 = (Function1) objRememberedValue34;
                        composer2.endReplaceGroup();
                        recent = browser.getRecent();
                        composer2.startReplaceGroup(5004770);
                        zChangedInstance9 = composer2.changedInstance(recent);
                        browserScreenKt$BrowserScreen$28$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance9 || browserScreenKt$BrowserScreen$28$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                            composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        i11 = 0;
                        BrowserPowerSheetsKt.HistorySheet(list, jCurrentTimeMillis, function16, function17, function18, (Function0) ((KFunction) browserScreenKt$BrowserScreen$28$1RememberedValue), composer2, 0);
                    } else {
                        i11 = 0;
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(1865771001);
                    if (BrowserScreen$lambda$65(mutableState12)) {
                        composer2.startReplaceGroup(5004770);
                        zChanged16 = composer2.changed(mutableState12);
                        objRememberedValue30 = composer2.rememberedValue();
                        if (zChanged16 || objRememberedValue30 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue30);
                        }
                        Function0 function19 = (Function0) objRememberedValue30;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(-1746271574);
                        zChangedInstance7 = composer2.changedInstance(userBrowser) | composer2.changed(mutableState12) | composer2.changed(function3);
                        objRememberedValue31 = composer2.rememberedValue();
                        if (zChangedInstance7 || objRememberedValue31 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue31);
                        }
                        composer2.endReplaceGroup();
                        BrowserPowerSheetsKt.ClearDataSheet(function19, (Function3) objRememberedValue31, composer2, i11);
                    }
                    composer2.endReplaceGroup();
                    fullscreenVideoBrowserScreen$lambda$36 = BrowserScreen$lambda$36(stateCollectAsState15);
                    composer2.startReplaceGroup(1865781255);
                    if (fullscreenVideoBrowserScreen$lambda$36 != null) {
                        composer2.startMovableGroup(569032385, fullscreenVideoBrowserScreen$lambda$36);
                        composer2.startReplaceGroup(5004770);
                        zChangedInstance6 = composer2.changedInstance(userBrowser);
                        objRememberedValue29 = composer2.rememberedValue();
                        if (zChangedInstance6 || objRememberedValue29 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue29);
                        }
                        composer2.endReplaceGroup();
                        AndroidDialog_androidKt.Dialog((Function0) objRememberedValue29, new DialogProperties(false, false, null, false, false, 7, null), ComposableLambdaKt.rememberComposableLambda(682331837, true, new BrowserScreenKt$BrowserScreen$31$2(fullscreenVideoBrowserScreen$lambda$36), composer2, 54), composer2, 432, 0);
                        composer2.endMovableGroup();
                        Unit unit5 = Unit.INSTANCE;
                        Unit unit6 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    pageDialogBrowserScreen$lambda$24 = BrowserScreen$lambda$24(stateCollectAsState10);
                    if (pageDialogBrowserScreen$lambda$24 != null) {
                        composer2.startReplaceGroup(5004770);
                        zChangedInstance5 = composer2.changedInstance(userBrowser);
                        browserScreenKt$BrowserScreen$32$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance5 || browserScreenKt$BrowserScreen$32$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                            composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        PageDialogBox(pageDialogBrowserScreen$lambda$24, (Function2) ((KFunction) browserScreenKt$BrowserScreen$32$1$1RememberedValue), composer2, i11);
                        Unit unit7 = Unit.INSTANCE;
                        Unit unit8 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z2 = z10;
                }
                str2 = str;
                i5 = 5004770;
                browserScreenKt$BrowserScreen$2$1RememberedValue = new BrowserScreenKt$BrowserScreen$2$1(browser, managedActivityResultLauncherRememberLauncherForActivityResult4, managedActivityResultLauncherRememberLauncherForActivityResult3, stateCollectAsState11, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$2$1RememberedValue);
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(filePickRequestBrowserScreen$lambda$26, str2, (Function2) browserScreenKt$BrowserScreen$2$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged13 = composerStartRestartGroup.changed(browser) | composerStartRestartGroup.changed(activity);
                objRememberedValue23 = composerStartRestartGroup.rememberedValue();
                if (zChanged13) {
                    if (activity != null) {
                        applicationContext = activity;
                    } else {
                        applicationContext = context.getApplicationContext();
                    }
                    Intrinsics.checkNotNull(applicationContext);
                    objRememberedValue23 = browser.newHost(applicationContext);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
                } else {
                    if (activity != null) {
                        applicationContext = activity;
                    } else {
                        applicationContext = context.getApplicationContext();
                    }
                    Intrinsics.checkNotNull(applicationContext);
                    objRememberedValue23 = browser.newHost(applicationContext);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
                }
                host = (PageHosts.Host) objRememberedValue23;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner2 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localLifecycleOwner2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycle = ((LifecycleOwner) objConsume3).getLifecycle();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(browser) | composerStartRestartGroup.changedInstance(host) | composerStartRestartGroup.changedInstance(lifecycle) | composerStartRestartGroup.changedInstance(activity);
                objRememberedValue24 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
                } else {
                    objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(browser, host, lifecycle, (Function1) objRememberedValue24, composerStartRestartGroup, i4 & 14);
                if (BrowserScreen$lambda$23(stateCollectAsState) == null) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                if ((i4 & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zChangedInstance15 = z6 | composerStartRestartGroup.changedInstance(browser);
                if ((i4 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zChangedInstance15 | z7;
                objRememberedValue25 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    z9 = z4;
                    objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
                } else {
                    z9 = z4;
                    objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue25, composerStartRestartGroup, 0, 0);
                boolean active2 = BrowserScreen$lambda$35(stateCollectAsState14).getActive();
                composerStartRestartGroup.startReplaceGroup(i5);
                zChangedInstance3 = composerStartRestartGroup.changedInstance(browser);
                objRememberedValue26 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
                } else {
                    objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(active2, (Function0) objRememberedValue26, composerStartRestartGroup, 0, 0);
                String strBrowserScreen$lambda$26 = BrowserScreen$lambda$25(stateCollectAsState2);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged14 = composerStartRestartGroup.changed(stateCollectAsState2) | composerStartRestartGroup.changed(function2) | composerStartRestartGroup.changedInstance(browser);
                Object objRememberedValue51 = composerStartRestartGroup.rememberedValue();
                if (zChanged14) {
                    browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                    composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
                } else {
                    browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                    composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(strBrowserScreen$lambda$26, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) browserScreenKt$BrowserScreen$6$1, composerStartRestartGroup, 0);
                boolean z11 = z9;
                composer2 = composerStartRestartGroup;
                SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(977759024, true, new AnonymousClass7(mutableState16, list2, list3, r48, onBack, browser, function2, mutableState5, mutableState6, mutableState7, mutableState9, context, mutableState8, mutableState10, stateCollectAsState, stateCollectAsState6, stateCollectAsState8, stateCollectAsState9, stateCollectAsState3, pageChat, stateCollectAsState14, host), composer2, 54), composer2, 48, 1);
                composer2.startReplaceGroup(1865662045);
                if (BrowserScreen$lambda$45(mutableState5)) {
                    List<PageBookmark> listBrowserScreen$lambda$33 = BrowserScreen$lambda$32(stateCollectAsState6);
                    i7 = 5004770;
                    composer2.startReplaceGroup(5004770);
                    zChanged28 = composer2.changed(mutableState5);
                    objRememberedValue45 = composer2.rememberedValue();
                    if (zChanged28) {
                        objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue45);
                    } else {
                        objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue45);
                    }
                    Function0 function20 = (Function0) objRememberedValue45;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1746271574);
                    userBrowser = browser;
                    zChanged29 = composer2.changed(mutableState5) | composer2.changedInstance(userBrowser) | composer2.changed(function2);
                    objRememberedValue46 = composer2.rememberedValue();
                    if (zChanged29) {
                        objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue46);
                    } else {
                        objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue46);
                    }
                    Function1 function21 = (Function1) objRememberedValue46;
                    composer2.endReplaceGroup();
                    i6 = -1633490746;
                    composer2.startReplaceGroup(-1633490746);
                    zChangedInstance12 = composer2.changedInstance(userBrowser) | composer2.changed(function2);
                    objRememberedValue47 = composer2.rememberedValue();
                    if (zChangedInstance12) {
                        objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue47);
                    } else {
                        objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue47);
                    }
                    Function1 function22 = (Function1) objRememberedValue47;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance13 = composer2.changedInstance(userBrowser);
                    objRememberedValue48 = composer2.rememberedValue();
                    if (zChangedInstance13) {
                        objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue48);
                    } else {
                        objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue48);
                    }
                    composer2.endReplaceGroup();
                    function3 = function2;
                    BrowserPagePartsKt.BookmarksSheet(listBrowserScreen$lambda$33, function1, function20, function21, function22, (Function2) objRememberedValue48, composer2, 0);
                } else {
                    i6 = -1633490746;
                    i7 = 5004770;
                    userBrowser = browser;
                    function3 = function2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865675673);
                if (BrowserScreen$lambda$49(mutableState6)) {
                    BrowserDownloads downloads2 = browser.getDownloads();
                    composer2.startReplaceGroup(i7);
                    zChanged27 = composer2.changed(mutableState6);
                    objRememberedValue44 = composer2.rememberedValue();
                    if (zChanged27) {
                        objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue44);
                    } else {
                        objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue44);
                    }
                    composer2.endReplaceGroup();
                    i8 = 0;
                    BrowserDownloadsSheetKt.DownloadsSheet(downloads2, (Function0) objRememberedValue44, composer2, 0);
                } else {
                    i8 = 0;
                }
                composer2.endReplaceGroup();
                if (BrowserScreen$lambda$11(mutableState2) == null) {
                    i9 = 1;
                } else {
                    i9 = 1;
                }
                pendingBrowserScreen$lambda$27 = BrowserScreen$lambda$27(stateCollectAsState12);
                if (pendingBrowserScreen$lambda$27 == null) {
                    pending = null;
                } else {
                    pending = null;
                }
                composer2.startReplaceGroup(1865684095);
                if (pending == null) {
                    mutableState11 = mutableState2;
                    i10 = i6;
                } else {
                    String origin3 = pending.getOrigin();
                    String[] resources2 = pending.getValue().getResources();
                    Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                    String strMediaPermissionText2 = mediaPermissionText(resources2);
                    composer2.startReplaceGroup(-1224400529);
                    zChanged15 = composer2.changed(mutableState2) | composer2.changed(mutableState4) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending) | composer2.changedInstance(context) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                    objRememberedValue27 = composer2.rememberedValue();
                    if (zChanged15) {
                        i10 = -1633490746;
                        context = context;
                        final BrowserPermissionRequests.Pending pending5 = pending;
                        mutableState4 = mutableState4;
                        mutableState11 = mutableState2;
                        Function0 function23 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending5, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                            }
                        };
                        composer2.updateRememberedValue(function23);
                        objRememberedValue27 = function23;
                    } else {
                        i10 = -1633490746;
                        context = context;
                        final BrowserPermissionRequests.Pending pending6 = pending;
                        mutableState4 = mutableState4;
                        mutableState11 = mutableState2;
                        Function0 function24 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending6, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                            }
                        };
                        composer2.updateRememberedValue(function24);
                        objRememberedValue27 = function24;
                    }
                    Function0 function25 = (Function0) objRememberedValue27;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    zChangedInstance4 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending);
                    objRememberedValue28 = composer2.rememberedValue();
                    if (zChangedInstance4) {
                        objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue28);
                    } else {
                        objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue28);
                    }
                    composer2.endReplaceGroup();
                    WebPermissionDialog(origin3, strMediaPermissionText2, function25, (Function0) objRememberedValue28, composer2, 0);
                    Unit unit9 = Unit.INSTANCE;
                    Unit unit10 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                pendingBrowserScreen$lambda$28 = BrowserScreen$lambda$28(stateCollectAsState13);
                if (pendingBrowserScreen$lambda$28 == null) {
                    pending2 = null;
                } else {
                    pending2 = null;
                }
                composer2.startReplaceGroup(1865713648);
                if (pending2 != null) {
                    String origin4 = pending2.getOrigin();
                    String strTr2 = UiTextKt.tr(R.string.browser_permission_location, new Object[i8]);
                    composer2.startReplaceGroup(-1224400529);
                    mutableState15 = mutableState4;
                    context2 = context;
                    zChanged26 = composer2.changed(mutableState11) | composer2.changed(mutableState15) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2) | composer2.changedInstance(context2) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
                    objRememberedValue42 = composer2.rememberedValue();
                    if (zChanged26) {
                        final BrowserPermissionRequests.Pending pending7 = pending2;
                        final MutableState mutableState18 = mutableState11;
                        Function0 function26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending7, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState18, mutableState15, context2);
                            }
                        };
                        composer2.updateRememberedValue(function26);
                        objRememberedValue42 = function26;
                    } else {
                        final BrowserPermissionRequests.Pending pending8 = pending2;
                        final MutableState mutableState19 = mutableState11;
                        Function0 function27 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending8, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState19, mutableState15, context2);
                            }
                        };
                        composer2.updateRememberedValue(function27);
                        objRememberedValue42 = function27;
                    }
                    Function0 function28 = (Function0) objRememberedValue42;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    zChangedInstance11 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2);
                    objRememberedValue43 = composer2.rememberedValue();
                    if (zChangedInstance11) {
                        objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue43);
                    } else {
                        objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue43);
                    }
                    composer2.endReplaceGroup();
                    WebPermissionDialog(origin4, strTr2, function28, (Function0) objRememberedValue43, composer2, 0);
                    Unit unit11 = Unit.INSTANCE;
                    Unit unit12 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865739000);
                if (BrowserScreen$lambda$53(mutableState7)) {
                    int size2 = BrowserScreen$lambda$34(stateCollectAsState8).size();
                    composer2.startReplaceGroup(5004770);
                    zChanged22 = composer2.changed(mutableState7);
                    objRememberedValue38 = composer2.rememberedValue();
                    if (zChanged22) {
                        objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue38);
                    } else {
                        objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue38);
                    }
                    Function0 function110 = (Function0) objRememberedValue38;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    mutableState14 = mutableState8;
                    zChanged23 = composer2.changed(mutableState7) | composer2.changed(mutableState14);
                    objRememberedValue39 = composer2.rememberedValue();
                    if (zChanged23) {
                        objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue39);
                    } else {
                        objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue39);
                    }
                    Function0 function111 = (Function0) objRememberedValue39;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    mutableState13 = mutableState9;
                    zChanged24 = composer2.changed(mutableState7) | composer2.changed(mutableState13);
                    objRememberedValue40 = composer2.rememberedValue();
                    if (zChanged24) {
                        objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue40);
                    } else {
                        objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue40);
                    }
                    Function0 function112 = (Function0) objRememberedValue40;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    mutableState12 = mutableState10;
                    zChanged25 = composer2.changed(mutableState7) | composer2.changed(mutableState12);
                    objRememberedValue41 = composer2.rememberedValue();
                    if (zChanged25) {
                        objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue41);
                    } else {
                        objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue41);
                    }
                    composer2.endReplaceGroup();
                    BrowserPowerSheetsKt.BrowserMenuSheet(size2, function110, function111, function112, (Function0) objRememberedValue41, composer2, 0);
                } else {
                    mutableState12 = mutableState10;
                    mutableState13 = mutableState9;
                    mutableState14 = mutableState8;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865749686);
                if (BrowserScreen$lambda$57(mutableState14)) {
                    List<BrowserTab> listBrowserScreen$lambda$35 = BrowserScreen$lambda$34(stateCollectAsState8);
                    composer2.startReplaceGroup(5004770);
                    zChanged19 = composer2.changed(mutableState14);
                    objRememberedValue35 = composer2.rememberedValue();
                    if (zChanged19) {
                        objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue35);
                    } else {
                        objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue35);
                    }
                    Function0 function113 = (Function0) objRememberedValue35;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    zChanged20 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                    objRememberedValue36 = composer2.rememberedValue();
                    if (zChanged20) {
                        objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue36);
                    } else {
                        objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue36);
                    }
                    Function1 function114 = (Function1) objRememberedValue36;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance10 = composer2.changedInstance(userBrowser);
                    browserScreenKt$BrowserScreen$23$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance10) {
                        browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                    } else {
                        browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    Function1 function115 = (Function1) ((KFunction) browserScreenKt$BrowserScreen$23$1RememberedValue);
                    composer2.startReplaceGroup(i10);
                    zChanged21 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                    objRememberedValue37 = composer2.rememberedValue();
                    if (zChanged21) {
                        objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue37);
                    } else {
                        objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue37);
                    }
                    composer2.endReplaceGroup();
                    BrowserPowerSheetsKt.TabsSheet(listBrowserScreen$lambda$35, function113, function114, function115, (Function0) objRememberedValue37, composer2, 0);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865759383);
                if (BrowserScreen$lambda$61(mutableState13)) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    composer2.startReplaceGroup(5004770);
                    zChanged17 = composer2.changed(mutableState13);
                    objRememberedValue32 = composer2.rememberedValue();
                    if (zChanged17) {
                        objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue32);
                    } else {
                        objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue32);
                    }
                    Function0 function116 = (Function0) objRememberedValue32;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1746271574);
                    zChanged18 = composer2.changed(mutableState13) | composer2.changedInstance(userBrowser) | composer2.changed(function3);
                    objRememberedValue33 = composer2.rememberedValue();
                    if (zChanged18) {
                        objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue33);
                    } else {
                        objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue33);
                    }
                    Function1 function117 = (Function1) objRememberedValue33;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance8 = composer2.changedInstance(userBrowser);
                    objRememberedValue34 = composer2.rememberedValue();
                    if (zChangedInstance8) {
                        objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue34);
                    } else {
                        objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue34);
                    }
                    Function1 function118 = (Function1) objRememberedValue34;
                    composer2.endReplaceGroup();
                    recent = browser.getRecent();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance9 = composer2.changedInstance(recent);
                    browserScreenKt$BrowserScreen$28$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance9) {
                        browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                    } else {
                        browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    i11 = 0;
                    BrowserPowerSheetsKt.HistorySheet(list, jCurrentTimeMillis2, function116, function117, function118, (Function0) ((KFunction) browserScreenKt$BrowserScreen$28$1RememberedValue), composer2, 0);
                } else {
                    i11 = 0;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865771001);
                if (BrowserScreen$lambda$65(mutableState12)) {
                    composer2.startReplaceGroup(5004770);
                    zChanged16 = composer2.changed(mutableState12);
                    objRememberedValue30 = composer2.rememberedValue();
                    if (zChanged16) {
                        objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue30);
                    } else {
                        objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue30);
                    }
                    Function0 function119 = (Function0) objRememberedValue30;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1746271574);
                    zChangedInstance7 = composer2.changedInstance(userBrowser) | composer2.changed(mutableState12) | composer2.changed(function3);
                    objRememberedValue31 = composer2.rememberedValue();
                    if (zChangedInstance7) {
                        objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue31);
                    } else {
                        objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue31);
                    }
                    composer2.endReplaceGroup();
                    BrowserPowerSheetsKt.ClearDataSheet(function119, (Function3) objRememberedValue31, composer2, i11);
                }
                composer2.endReplaceGroup();
                fullscreenVideoBrowserScreen$lambda$36 = BrowserScreen$lambda$36(stateCollectAsState15);
                composer2.startReplaceGroup(1865781255);
                if (fullscreenVideoBrowserScreen$lambda$36 != null) {
                    composer2.startMovableGroup(569032385, fullscreenVideoBrowserScreen$lambda$36);
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance6 = composer2.changedInstance(userBrowser);
                    objRememberedValue29 = composer2.rememberedValue();
                    if (zChangedInstance6) {
                        objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue29);
                    } else {
                        objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue29);
                    }
                    composer2.endReplaceGroup();
                    AndroidDialog_androidKt.Dialog((Function0) objRememberedValue29, new DialogProperties(false, false, null, false, false, 7, null), ComposableLambdaKt.rememberComposableLambda(682331837, true, new BrowserScreenKt$BrowserScreen$31$2(fullscreenVideoBrowserScreen$lambda$36), composer2, 54), composer2, 432, 0);
                    composer2.endMovableGroup();
                    Unit unit13 = Unit.INSTANCE;
                    Unit unit14 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                pageDialogBrowserScreen$lambda$24 = BrowserScreen$lambda$24(stateCollectAsState10);
                if (pageDialogBrowserScreen$lambda$24 != null) {
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance5 = composer2.changedInstance(userBrowser);
                    browserScreenKt$BrowserScreen$32$1$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance5) {
                        browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                    } else {
                        browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    PageDialogBox(pageDialogBrowserScreen$lambda$24, (Function2) ((KFunction) browserScreenKt$BrowserScreen$32$1$1RememberedValue), composer2, i11);
                    Unit unit15 = Unit.INSTANCE;
                    Unit unit16 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z11;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BrowserScreenKt.BrowserScreen$lambda$143(browser, onBack, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        i4 = i3;
        if ((i4 & 147) == 146) {
            if (i12 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1888559698, i4, -1, "com.wangzan101.mika.browser.ui.BrowserScreen (BrowserScreen.kt:88)");
            }
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume4;
            Object[] objArr11 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$1$lambda$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            z4 = z3;
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            ActivityResultContracts.OpenDocument openDocument2 = new ActivityResultContracts.OpenDocument();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(browser);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$6$lambda$5(browser, mutableState, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$6$lambda$5(browser, mutableState, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult5 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            ActivityResultContracts.OpenMultipleDocuments openMultipleDocuments2 = new ActivityResultContracts.OpenMultipleDocuments();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(browser);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$8$lambda$7(browser, mutableState, (List) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$8$lambda$7(browser, mutableState, (List) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult6 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openMultipleDocuments2, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            Object[] objArr12 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$10$lambda$9();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr12, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
            Object[] objArr13 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$14$lambda$13();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr13, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
            ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions3 = new ActivityResultContracts.RequestMultiplePermissions();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged3 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(browser);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$19$lambda$18(browser, mutableState2, (Map) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$19$lambda$18(browser, mutableState2, (Map) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions3, (Function1) objRememberedValue6, composerStartRestartGroup, 0);
            ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions4 = new ActivityResultContracts.RequestMultiplePermissions();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged4 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(browser);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged4) {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$22$lambda$21(browser, mutableState3, (Map) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$22$lambda$21(browser, mutableState3, (Map) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions4, (Function1) objRememberedValue7, composerStartRestartGroup, 0);
            stateCollectAsState = SnapshotStateKt.collectAsState(browser.getPage(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState16 = SnapshotStateKt.collectAsState(browser.getDialog(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState2 = SnapshotStateKt.collectAsState(browser.getNotice(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState17 = SnapshotStateKt.collectAsState(browser.getFilePick(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState18 = SnapshotStateKt.collectAsState(browser.getPagePermission$app_release(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState19 = SnapshotStateKt.collectAsState(browser.getGeoPermission$app_release(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState3 = SnapshotStateKt.collectAsState(browser.getSites().getEntries(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState4 = SnapshotStateKt.collectAsState(browser.getRecent().getEntries(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState5 = SnapshotStateKt.collectAsState(browser.getFavorites().getEdits(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState6 = SnapshotStateKt.collectAsState(browser.getBookmarks().getEntries(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState7 = SnapshotStateKt.collectAsState(browser.getLooks().getEntries(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState8 = SnapshotStateKt.collectAsState(browser.getTabs(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState110 = SnapshotStateKt.collectAsState(browser.getFind(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState111 = SnapshotStateKt.collectAsState(browser.getFullscreen(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState9 = SnapshotStateKt.collectAsState(browser.getSearchEngine().getChoices(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged5 = composerStartRestartGroup.changed(context);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged5) {
                objRememberedValue8 = findActivity(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                objRememberedValue8 = findActivity(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            activity = (Activity) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr14 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$40$lambda$39();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState4 = mutableState3;
            MutableState mutableState110 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr14, (Saver) null, (String) null, (Function0) objRememberedValue9, composerStartRestartGroup, 3072, 6);
            Object[] objArr15 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$44$lambda$43();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr15, (Saver) null, (String) null, (Function0) objRememberedValue10, composerStartRestartGroup, 3072, 6);
            Object[] objArr16 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$48$lambda$47();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState6 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr16, (Saver) null, (String) null, (Function0) objRememberedValue11, composerStartRestartGroup, 3072, 6);
            Object[] objArr17 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$52$lambda$51();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState7 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr17, (Saver) null, (String) null, (Function0) objRememberedValue12, composerStartRestartGroup, 3072, 6);
            Object[] objArr18 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$56$lambda$55();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState8 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr18, (Saver) null, (String) null, (Function0) objRememberedValue13, composerStartRestartGroup, 3072, 6);
            Object[] objArr19 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$60$lambda$59();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState9 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr19, (Saver) null, (String) null, (Function0) objRememberedValue14, composerStartRestartGroup, 3072, 6);
            Object[] objArr110 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue15 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$64$lambda$63();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState10 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr110, (Saver) null, (String) null, (Function0) objRememberedValue15, composerStartRestartGroup, 3072, 6);
            Map<String, SiteLook> mapBrowserScreen$lambda$35 = BrowserScreen$lambda$33(stateCollectAsState7);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged6 = composerStartRestartGroup.changed(mapBrowserScreen$lambda$35);
            objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (zChanged6) {
                state = stateCollectAsState7;
                objRememberedValue16 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$68$lambda$67(browser, state, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            } else {
                state = stateCollectAsState7;
                objRememberedValue16 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$68$lambda$67(browser, state, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            }
            function1 = (Function1) objRememberedValue16;
            composerStartRestartGroup.endReplaceGroup();
            FavoriteEdits favoriteEditsBrowserScreen$lambda$32 = BrowserScreen$lambda$31(stateCollectAsState5);
            List<SiteEntry> listBrowserScreen$lambda$210 = BrowserScreen$lambda$29(stateCollectAsState3);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged7 = composerStartRestartGroup.changed(favoriteEditsBrowserScreen$lambda$32) | composerStartRestartGroup.changed(listBrowserScreen$lambda$210);
            objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (zChanged7) {
                objRememberedValue17 = BrowserFavorites.Companion.combine$default(BrowserFavorites.INSTANCE, BrowserScreen$lambda$31(stateCollectAsState5), BrowserScreen$lambda$29(stateCollectAsState3), 0, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            } else {
                objRememberedValue17 = BrowserFavorites.Companion.combine$default(BrowserFavorites.INSTANCE, BrowserScreen$lambda$31(stateCollectAsState5), BrowserScreen$lambda$29(stateCollectAsState3), 0, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            List list4 = (List) objRememberedValue17;
            composerStartRestartGroup.endReplaceGroup();
            List<RecentPage> listBrowserScreen$lambda$31 = BrowserScreen$lambda$30(stateCollectAsState4);
            Map<String, SiteLook> mapBrowserScreen$lambda$36 = BrowserScreen$lambda$33(state);
            SearchEngineChoices searchEngineChoicesBrowserScreen$lambda$38 = BrowserScreen$lambda$37(stateCollectAsState9);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged8 = composerStartRestartGroup.changed(mapBrowserScreen$lambda$36) | composerStartRestartGroup.changed(listBrowserScreen$lambda$31) | composerStartRestartGroup.changed(searchEngineChoicesBrowserScreen$lambda$38);
            objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (zChanged8) {
                objRememberedValue18 = StartPageModel.INSTANCE.recentRows(BrowserScreen$lambda$30(stateCollectAsState4), new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$71$lambda$70(function1, (String) obj);
                    }
                }, BrowserScreen$lambda$37(stateCollectAsState9).getAll());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            } else {
                objRememberedValue18 = StartPageModel.INSTANCE.recentRows(BrowserScreen$lambda$30(stateCollectAsState4), new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$71$lambda$70(function1, (String) obj);
                    }
                }, BrowserScreen$lambda$37(stateCollectAsState9).getAll());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            list = (List) objRememberedValue18;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged9 = composerStartRestartGroup.changed(list);
            objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (zChanged9) {
                objRememberedValue19 = CollectionsKt.take(list, 10);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            } else {
                objRememberedValue19 = CollectionsKt.take(list, 10);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            }
            List list5 = (List) objRememberedValue19;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance = composerStartRestartGroup.changedInstance(context);
            objRememberedValue20 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue20 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$74$lambda$73(context, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            } else {
                objRememberedValue20 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$74$lambda$73(context, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            }
            function2 = (Function1) objRememberedValue20;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue21 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                objRememberedValue21 = compositionScopedCoroutineScopeCanceller2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue21).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged10 = composerStartRestartGroup.changed(browser);
            objRememberedValue22 = composerStartRestartGroup.rememberedValue();
            if (zChanged10) {
                Context applicationContext3 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                objRememberedValue22 = new PageChat(applicationContext3, browser, coroutineScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
            } else {
                Context applicationContext4 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                objRememberedValue22 = new PageChat(applicationContext4, browser, coroutineScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
            }
            pageChat = (PageChat) objRememberedValue22;
            composerStartRestartGroup.endReplaceGroup();
            browserPageBrowserScreen$lambda$23 = BrowserScreen$lambda$23(stateCollectAsState);
            if (browserPageBrowserScreen$lambda$23 != null) {
                url = browserPageBrowserScreen$lambda$23.getUrl();
            } else {
                url = null;
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged11 = composerStartRestartGroup.changed(pageChat) | composerStartRestartGroup.changed(url);
            Object objRememberedValue410 = composerStartRestartGroup.rememberedValue();
            if (zChanged11) {
                browserScreenKt$BrowserScreen$1$1 = new BrowserScreenKt$BrowserScreen$1$1(pageChat, url, null);
                composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$1$1);
            } else {
                browserScreenKt$BrowserScreen$1$1 = new BrowserScreenKt$BrowserScreen$1$1(pageChat, url, null);
                composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$1$1);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(url, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) browserScreenKt$BrowserScreen$1$1, composerStartRestartGroup, 0);
            FilePickRequest filePickRequestBrowserScreen$lambda$27 = BrowserScreen$lambda$26(stateCollectAsState17);
            strBrowserScreen$lambda$2 = BrowserScreen$lambda$2(mutableState);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged12 = composerStartRestartGroup.changed(stateCollectAsState17) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(browser) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult6) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult5);
            browserScreenKt$BrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged12) {
                str = strBrowserScreen$lambda$2;
                if (browserScreenKt$BrowserScreen$2$1RememberedValue != Composer.INSTANCE.getEmpty()) {
                    str2 = str;
                    i5 = 5004770;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(filePickRequestBrowserScreen$lambda$27, str2, (Function2) browserScreenKt$BrowserScreen$2$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged13 = composerStartRestartGroup.changed(browser) | composerStartRestartGroup.changed(activity);
                objRememberedValue23 = composerStartRestartGroup.rememberedValue();
                if (zChanged13) {
                    if (activity != null) {
                        applicationContext = activity;
                    } else {
                        applicationContext = context.getApplicationContext();
                    }
                    Intrinsics.checkNotNull(applicationContext);
                    objRememberedValue23 = browser.newHost(applicationContext);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
                } else {
                    if (activity != null) {
                        applicationContext = activity;
                    } else {
                        applicationContext = context.getApplicationContext();
                    }
                    Intrinsics.checkNotNull(applicationContext);
                    objRememberedValue23 = browser.newHost(applicationContext);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
                }
                host = (PageHosts.Host) objRememberedValue23;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner3 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localLifecycleOwner3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycle = ((LifecycleOwner) objConsume5).getLifecycle();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(browser) | composerStartRestartGroup.changedInstance(host) | composerStartRestartGroup.changedInstance(lifecycle) | composerStartRestartGroup.changedInstance(activity);
                objRememberedValue24 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
                } else {
                    objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(browser, host, lifecycle, (Function1) objRememberedValue24, composerStartRestartGroup, i4 & 14);
                if (BrowserScreen$lambda$23(stateCollectAsState) == null) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                if ((i4 & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zChangedInstance16 = z6 | composerStartRestartGroup.changedInstance(browser);
                if ((i4 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zChangedInstance16 | z7;
                objRememberedValue25 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    z9 = z4;
                    objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
                } else {
                    z9 = z4;
                    objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue25, composerStartRestartGroup, 0, 0);
                boolean active3 = BrowserScreen$lambda$35(stateCollectAsState110).getActive();
                composerStartRestartGroup.startReplaceGroup(i5);
                zChangedInstance3 = composerStartRestartGroup.changedInstance(browser);
                objRememberedValue26 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
                } else {
                    objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(active3, (Function0) objRememberedValue26, composerStartRestartGroup, 0, 0);
                String strBrowserScreen$lambda$27 = BrowserScreen$lambda$25(stateCollectAsState2);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged14 = composerStartRestartGroup.changed(stateCollectAsState2) | composerStartRestartGroup.changed(function2) | composerStartRestartGroup.changedInstance(browser);
                Object objRememberedValue52 = composerStartRestartGroup.rememberedValue();
                if (zChanged14) {
                    browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                    composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
                } else {
                    browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                    composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(strBrowserScreen$lambda$27, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) browserScreenKt$BrowserScreen$6$1, composerStartRestartGroup, 0);
                boolean z12 = z9;
                composer2 = composerStartRestartGroup;
                SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(977759024, true, new AnonymousClass7(mutableState110, list4, list5, r48, onBack, browser, function2, mutableState5, mutableState6, mutableState7, mutableState9, context, mutableState8, mutableState10, stateCollectAsState, stateCollectAsState6, stateCollectAsState8, stateCollectAsState9, stateCollectAsState3, pageChat, stateCollectAsState110, host), composer2, 54), composer2, 48, 1);
                composer2.startReplaceGroup(1865662045);
                if (BrowserScreen$lambda$45(mutableState5)) {
                    List<PageBookmark> listBrowserScreen$lambda$36 = BrowserScreen$lambda$32(stateCollectAsState6);
                    i7 = 5004770;
                    composer2.startReplaceGroup(5004770);
                    zChanged28 = composer2.changed(mutableState5);
                    objRememberedValue45 = composer2.rememberedValue();
                    if (zChanged28) {
                        objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue45);
                    } else {
                        objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue45);
                    }
                    Function0 function29 = (Function0) objRememberedValue45;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1746271574);
                    userBrowser = browser;
                    zChanged29 = composer2.changed(mutableState5) | composer2.changedInstance(userBrowser) | composer2.changed(function2);
                    objRememberedValue46 = composer2.rememberedValue();
                    if (zChanged29) {
                        objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue46);
                    } else {
                        objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue46);
                    }
                    Function1 function210 = (Function1) objRememberedValue46;
                    composer2.endReplaceGroup();
                    i6 = -1633490746;
                    composer2.startReplaceGroup(-1633490746);
                    zChangedInstance12 = composer2.changedInstance(userBrowser) | composer2.changed(function2);
                    objRememberedValue47 = composer2.rememberedValue();
                    if (zChangedInstance12) {
                        objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue47);
                    } else {
                        objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue47);
                    }
                    Function1 function211 = (Function1) objRememberedValue47;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance13 = composer2.changedInstance(userBrowser);
                    objRememberedValue48 = composer2.rememberedValue();
                    if (zChangedInstance13) {
                        objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue48);
                    } else {
                        objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue48);
                    }
                    composer2.endReplaceGroup();
                    function3 = function2;
                    BrowserPagePartsKt.BookmarksSheet(listBrowserScreen$lambda$36, function1, function29, function210, function211, (Function2) objRememberedValue48, composer2, 0);
                } else {
                    i6 = -1633490746;
                    i7 = 5004770;
                    userBrowser = browser;
                    function3 = function2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865675673);
                if (BrowserScreen$lambda$49(mutableState6)) {
                    BrowserDownloads downloads3 = browser.getDownloads();
                    composer2.startReplaceGroup(i7);
                    zChanged27 = composer2.changed(mutableState6);
                    objRememberedValue44 = composer2.rememberedValue();
                    if (zChanged27) {
                        objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue44);
                    } else {
                        objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue44);
                    }
                    composer2.endReplaceGroup();
                    i8 = 0;
                    BrowserDownloadsSheetKt.DownloadsSheet(downloads3, (Function0) objRememberedValue44, composer2, 0);
                } else {
                    i8 = 0;
                }
                composer2.endReplaceGroup();
                if (BrowserScreen$lambda$11(mutableState2) == null) {
                    i9 = 1;
                } else {
                    i9 = 1;
                }
                pendingBrowserScreen$lambda$27 = BrowserScreen$lambda$27(stateCollectAsState18);
                if (pendingBrowserScreen$lambda$27 == null) {
                    pending = null;
                } else {
                    pending = null;
                }
                composer2.startReplaceGroup(1865684095);
                if (pending == null) {
                    mutableState11 = mutableState2;
                    i10 = i6;
                } else {
                    String origin5 = pending.getOrigin();
                    String[] resources3 = pending.getValue().getResources();
                    Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
                    String strMediaPermissionText3 = mediaPermissionText(resources3);
                    composer2.startReplaceGroup(-1224400529);
                    zChanged15 = composer2.changed(mutableState2) | composer2.changed(mutableState4) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending) | composer2.changedInstance(context) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                    objRememberedValue27 = composer2.rememberedValue();
                    if (zChanged15) {
                        i10 = -1633490746;
                        context = context;
                        final BrowserPermissionRequests.Pending pending9 = pending;
                        mutableState4 = mutableState4;
                        mutableState11 = mutableState2;
                        Function0 function212 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending9, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                            }
                        };
                        composer2.updateRememberedValue(function212);
                        objRememberedValue27 = function212;
                    } else {
                        i10 = -1633490746;
                        context = context;
                        final BrowserPermissionRequests.Pending pending10 = pending;
                        mutableState4 = mutableState4;
                        mutableState11 = mutableState2;
                        Function0 function213 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending10, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                            }
                        };
                        composer2.updateRememberedValue(function213);
                        objRememberedValue27 = function213;
                    }
                    Function0 function214 = (Function0) objRememberedValue27;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    zChangedInstance4 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending);
                    objRememberedValue28 = composer2.rememberedValue();
                    if (zChangedInstance4) {
                        objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue28);
                    } else {
                        objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue28);
                    }
                    composer2.endReplaceGroup();
                    WebPermissionDialog(origin5, strMediaPermissionText3, function214, (Function0) objRememberedValue28, composer2, 0);
                    Unit unit17 = Unit.INSTANCE;
                    Unit unit18 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                pendingBrowserScreen$lambda$28 = BrowserScreen$lambda$28(stateCollectAsState19);
                if (pendingBrowserScreen$lambda$28 == null) {
                    pending2 = null;
                } else {
                    pending2 = null;
                }
                composer2.startReplaceGroup(1865713648);
                if (pending2 != null) {
                    String origin6 = pending2.getOrigin();
                    String strTr3 = UiTextKt.tr(R.string.browser_permission_location, new Object[i8]);
                    composer2.startReplaceGroup(-1224400529);
                    mutableState15 = mutableState4;
                    context2 = context;
                    zChanged26 = composer2.changed(mutableState11) | composer2.changed(mutableState15) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2) | composer2.changedInstance(context2) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
                    objRememberedValue42 = composer2.rememberedValue();
                    if (zChanged26) {
                        final BrowserPermissionRequests.Pending pending11 = pending2;
                        final MutableState mutableState111 = mutableState11;
                        Function0 function215 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending11, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState111, mutableState15, context2);
                            }
                        };
                        composer2.updateRememberedValue(function215);
                        objRememberedValue42 = function215;
                    } else {
                        final BrowserPermissionRequests.Pending pending12 = pending2;
                        final MutableState mutableState112 = mutableState11;
                        Function0 function216 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending12, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState112, mutableState15, context2);
                            }
                        };
                        composer2.updateRememberedValue(function216);
                        objRememberedValue42 = function216;
                    }
                    Function0 function217 = (Function0) objRememberedValue42;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    zChangedInstance11 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2);
                    objRememberedValue43 = composer2.rememberedValue();
                    if (zChangedInstance11) {
                        objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue43);
                    } else {
                        objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue43);
                    }
                    composer2.endReplaceGroup();
                    WebPermissionDialog(origin6, strTr3, function217, (Function0) objRememberedValue43, composer2, 0);
                    Unit unit19 = Unit.INSTANCE;
                    Unit unit110 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865739000);
                if (BrowserScreen$lambda$53(mutableState7)) {
                    int size3 = BrowserScreen$lambda$34(stateCollectAsState8).size();
                    composer2.startReplaceGroup(5004770);
                    zChanged22 = composer2.changed(mutableState7);
                    objRememberedValue38 = composer2.rememberedValue();
                    if (zChanged22) {
                        objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue38);
                    } else {
                        objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue38);
                    }
                    Function0 function1110 = (Function0) objRememberedValue38;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    mutableState14 = mutableState8;
                    zChanged23 = composer2.changed(mutableState7) | composer2.changed(mutableState14);
                    objRememberedValue39 = composer2.rememberedValue();
                    if (zChanged23) {
                        objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue39);
                    } else {
                        objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue39);
                    }
                    Function0 function1111 = (Function0) objRememberedValue39;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    mutableState13 = mutableState9;
                    zChanged24 = composer2.changed(mutableState7) | composer2.changed(mutableState13);
                    objRememberedValue40 = composer2.rememberedValue();
                    if (zChanged24) {
                        objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue40);
                    } else {
                        objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue40);
                    }
                    Function0 function1112 = (Function0) objRememberedValue40;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    mutableState12 = mutableState10;
                    zChanged25 = composer2.changed(mutableState7) | composer2.changed(mutableState12);
                    objRememberedValue41 = composer2.rememberedValue();
                    if (zChanged25) {
                        objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue41);
                    } else {
                        objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue41);
                    }
                    composer2.endReplaceGroup();
                    BrowserPowerSheetsKt.BrowserMenuSheet(size3, function1110, function1111, function1112, (Function0) objRememberedValue41, composer2, 0);
                } else {
                    mutableState12 = mutableState10;
                    mutableState13 = mutableState9;
                    mutableState14 = mutableState8;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865749686);
                if (BrowserScreen$lambda$57(mutableState14)) {
                    List<BrowserTab> listBrowserScreen$lambda$37 = BrowserScreen$lambda$34(stateCollectAsState8);
                    composer2.startReplaceGroup(5004770);
                    zChanged19 = composer2.changed(mutableState14);
                    objRememberedValue35 = composer2.rememberedValue();
                    if (zChanged19) {
                        objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue35);
                    } else {
                        objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue35);
                    }
                    Function0 function1113 = (Function0) objRememberedValue35;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    zChanged20 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                    objRememberedValue36 = composer2.rememberedValue();
                    if (zChanged20) {
                        objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue36);
                    } else {
                        objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue36);
                    }
                    Function1 function1114 = (Function1) objRememberedValue36;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance10 = composer2.changedInstance(userBrowser);
                    browserScreenKt$BrowserScreen$23$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance10) {
                        browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                    } else {
                        browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    Function1 function1115 = (Function1) ((KFunction) browserScreenKt$BrowserScreen$23$1RememberedValue);
                    composer2.startReplaceGroup(i10);
                    zChanged21 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                    objRememberedValue37 = composer2.rememberedValue();
                    if (zChanged21) {
                        objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue37);
                    } else {
                        objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue37);
                    }
                    composer2.endReplaceGroup();
                    BrowserPowerSheetsKt.TabsSheet(listBrowserScreen$lambda$37, function1113, function1114, function1115, (Function0) objRememberedValue37, composer2, 0);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865759383);
                if (BrowserScreen$lambda$61(mutableState13)) {
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    composer2.startReplaceGroup(5004770);
                    zChanged17 = composer2.changed(mutableState13);
                    objRememberedValue32 = composer2.rememberedValue();
                    if (zChanged17) {
                        objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue32);
                    } else {
                        objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue32);
                    }
                    Function0 function1116 = (Function0) objRememberedValue32;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1746271574);
                    zChanged18 = composer2.changed(mutableState13) | composer2.changedInstance(userBrowser) | composer2.changed(function3);
                    objRememberedValue33 = composer2.rememberedValue();
                    if (zChanged18) {
                        objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue33);
                    } else {
                        objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue33);
                    }
                    Function1 function1117 = (Function1) objRememberedValue33;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance8 = composer2.changedInstance(userBrowser);
                    objRememberedValue34 = composer2.rememberedValue();
                    if (zChangedInstance8) {
                        objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue34);
                    } else {
                        objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue34);
                    }
                    Function1 function1118 = (Function1) objRememberedValue34;
                    composer2.endReplaceGroup();
                    recent = browser.getRecent();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance9 = composer2.changedInstance(recent);
                    browserScreenKt$BrowserScreen$28$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance9) {
                        browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                    } else {
                        browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    i11 = 0;
                    BrowserPowerSheetsKt.HistorySheet(list, jCurrentTimeMillis3, function1116, function1117, function1118, (Function0) ((KFunction) browserScreenKt$BrowserScreen$28$1RememberedValue), composer2, 0);
                } else {
                    i11 = 0;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865771001);
                if (BrowserScreen$lambda$65(mutableState12)) {
                    composer2.startReplaceGroup(5004770);
                    zChanged16 = composer2.changed(mutableState12);
                    objRememberedValue30 = composer2.rememberedValue();
                    if (zChanged16) {
                        objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue30);
                    } else {
                        objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue30);
                    }
                    Function0 function1119 = (Function0) objRememberedValue30;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1746271574);
                    zChangedInstance7 = composer2.changedInstance(userBrowser) | composer2.changed(mutableState12) | composer2.changed(function3);
                    objRememberedValue31 = composer2.rememberedValue();
                    if (zChangedInstance7) {
                        objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue31);
                    } else {
                        objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue31);
                    }
                    composer2.endReplaceGroup();
                    BrowserPowerSheetsKt.ClearDataSheet(function1119, (Function3) objRememberedValue31, composer2, i11);
                }
                composer2.endReplaceGroup();
                fullscreenVideoBrowserScreen$lambda$36 = BrowserScreen$lambda$36(stateCollectAsState111);
                composer2.startReplaceGroup(1865781255);
                if (fullscreenVideoBrowserScreen$lambda$36 != null) {
                    composer2.startMovableGroup(569032385, fullscreenVideoBrowserScreen$lambda$36);
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance6 = composer2.changedInstance(userBrowser);
                    objRememberedValue29 = composer2.rememberedValue();
                    if (zChangedInstance6) {
                        objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue29);
                    } else {
                        objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue29);
                    }
                    composer2.endReplaceGroup();
                    AndroidDialog_androidKt.Dialog((Function0) objRememberedValue29, new DialogProperties(false, false, null, false, false, 7, null), ComposableLambdaKt.rememberComposableLambda(682331837, true, new BrowserScreenKt$BrowserScreen$31$2(fullscreenVideoBrowserScreen$lambda$36), composer2, 54), composer2, 432, 0);
                    composer2.endMovableGroup();
                    Unit unit111 = Unit.INSTANCE;
                    Unit unit112 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                pageDialogBrowserScreen$lambda$24 = BrowserScreen$lambda$24(stateCollectAsState16);
                if (pageDialogBrowserScreen$lambda$24 != null) {
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance5 = composer2.changedInstance(userBrowser);
                    browserScreenKt$BrowserScreen$32$1$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance5) {
                        browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                    } else {
                        browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    PageDialogBox(pageDialogBrowserScreen$lambda$24, (Function2) ((KFunction) browserScreenKt$BrowserScreen$32$1$1RememberedValue), composer2, i11);
                    Unit unit113 = Unit.INSTANCE;
                    Unit unit114 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z12;
            } else {
                str = strBrowserScreen$lambda$2;
            }
            str2 = str;
            i5 = 5004770;
            browserScreenKt$BrowserScreen$2$1RememberedValue = new BrowserScreenKt$BrowserScreen$2$1(browser, managedActivityResultLauncherRememberLauncherForActivityResult6, managedActivityResultLauncherRememberLauncherForActivityResult5, stateCollectAsState17, mutableState, null);
            composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$2$1RememberedValue);
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(filePickRequestBrowserScreen$lambda$27, str2, (Function2) browserScreenKt$BrowserScreen$2$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged13 = composerStartRestartGroup.changed(browser) | composerStartRestartGroup.changed(activity);
            objRememberedValue23 = composerStartRestartGroup.rememberedValue();
            if (zChanged13) {
                if (activity != null) {
                    applicationContext = activity;
                } else {
                    applicationContext = context.getApplicationContext();
                }
                Intrinsics.checkNotNull(applicationContext);
                objRememberedValue23 = browser.newHost(applicationContext);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
            } else {
                if (activity != null) {
                    applicationContext = activity;
                } else {
                    applicationContext = context.getApplicationContext();
                }
                Intrinsics.checkNotNull(applicationContext);
                objRememberedValue23 = browser.newHost(applicationContext);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
            }
            host = (PageHosts.Host) objRememberedValue23;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner4 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume6 = composerStartRestartGroup.consume(localLifecycleOwner4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lifecycle = ((LifecycleOwner) objConsume6).getLifecycle();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChangedInstance2 = composerStartRestartGroup.changedInstance(browser) | composerStartRestartGroup.changedInstance(host) | composerStartRestartGroup.changedInstance(lifecycle) | composerStartRestartGroup.changedInstance(activity);
            objRememberedValue24 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
            } else {
                objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(browser, host, lifecycle, (Function1) objRememberedValue24, composerStartRestartGroup, i4 & 14);
            if (BrowserScreen$lambda$23(stateCollectAsState) == null) {
                z5 = true;
            } else {
                z5 = true;
            }
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            if ((i4 & 896) == 256) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zChangedInstance17 = z6 | composerStartRestartGroup.changedInstance(browser);
            if ((i4 & 112) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = zChangedInstance17 | z7;
            objRememberedValue25 = composerStartRestartGroup.rememberedValue();
            if (z8) {
                z9 = z4;
                objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
            } else {
                z9 = z4;
                objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue25, composerStartRestartGroup, 0, 0);
            boolean active4 = BrowserScreen$lambda$35(stateCollectAsState110).getActive();
            composerStartRestartGroup.startReplaceGroup(i5);
            zChangedInstance3 = composerStartRestartGroup.changedInstance(browser);
            objRememberedValue26 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3) {
                objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
            } else {
                objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(active4, (Function0) objRememberedValue26, composerStartRestartGroup, 0, 0);
            String strBrowserScreen$lambda$28 = BrowserScreen$lambda$25(stateCollectAsState2);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged14 = composerStartRestartGroup.changed(stateCollectAsState2) | composerStartRestartGroup.changed(function2) | composerStartRestartGroup.changedInstance(browser);
            Object objRememberedValue53 = composerStartRestartGroup.rememberedValue();
            if (zChanged14) {
                browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
            } else {
                browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(strBrowserScreen$lambda$28, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) browserScreenKt$BrowserScreen$6$1, composerStartRestartGroup, 0);
            boolean z13 = z9;
            composer2 = composerStartRestartGroup;
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(977759024, true, new AnonymousClass7(mutableState110, list4, list5, r48, onBack, browser, function2, mutableState5, mutableState6, mutableState7, mutableState9, context, mutableState8, mutableState10, stateCollectAsState, stateCollectAsState6, stateCollectAsState8, stateCollectAsState9, stateCollectAsState3, pageChat, stateCollectAsState110, host), composer2, 54), composer2, 48, 1);
            composer2.startReplaceGroup(1865662045);
            if (BrowserScreen$lambda$45(mutableState5)) {
                List<PageBookmark> listBrowserScreen$lambda$38 = BrowserScreen$lambda$32(stateCollectAsState6);
                i7 = 5004770;
                composer2.startReplaceGroup(5004770);
                zChanged28 = composer2.changed(mutableState5);
                objRememberedValue45 = composer2.rememberedValue();
                if (zChanged28) {
                    objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue45);
                } else {
                    objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue45);
                }
                Function0 function218 = (Function0) objRememberedValue45;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1746271574);
                userBrowser = browser;
                zChanged29 = composer2.changed(mutableState5) | composer2.changedInstance(userBrowser) | composer2.changed(function2);
                objRememberedValue46 = composer2.rememberedValue();
                if (zChanged29) {
                    objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue46);
                } else {
                    objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue46);
                }
                Function1 function219 = (Function1) objRememberedValue46;
                composer2.endReplaceGroup();
                i6 = -1633490746;
                composer2.startReplaceGroup(-1633490746);
                zChangedInstance12 = composer2.changedInstance(userBrowser) | composer2.changed(function2);
                objRememberedValue47 = composer2.rememberedValue();
                if (zChangedInstance12) {
                    objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue47);
                } else {
                    objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue47);
                }
                Function1 function2110 = (Function1) objRememberedValue47;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(5004770);
                zChangedInstance13 = composer2.changedInstance(userBrowser);
                objRememberedValue48 = composer2.rememberedValue();
                if (zChangedInstance13) {
                    objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue48);
                } else {
                    objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue48);
                }
                composer2.endReplaceGroup();
                function3 = function2;
                BrowserPagePartsKt.BookmarksSheet(listBrowserScreen$lambda$38, function1, function218, function219, function2110, (Function2) objRememberedValue48, composer2, 0);
            } else {
                i6 = -1633490746;
                i7 = 5004770;
                userBrowser = browser;
                function3 = function2;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1865675673);
            if (BrowserScreen$lambda$49(mutableState6)) {
                BrowserDownloads downloads4 = browser.getDownloads();
                composer2.startReplaceGroup(i7);
                zChanged27 = composer2.changed(mutableState6);
                objRememberedValue44 = composer2.rememberedValue();
                if (zChanged27) {
                    objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue44);
                } else {
                    objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue44);
                }
                composer2.endReplaceGroup();
                i8 = 0;
                BrowserDownloadsSheetKt.DownloadsSheet(downloads4, (Function0) objRememberedValue44, composer2, 0);
            } else {
                i8 = 0;
            }
            composer2.endReplaceGroup();
            if (BrowserScreen$lambda$11(mutableState2) == null) {
                i9 = 1;
            } else {
                i9 = 1;
            }
            pendingBrowserScreen$lambda$27 = BrowserScreen$lambda$27(stateCollectAsState18);
            if (pendingBrowserScreen$lambda$27 == null) {
                pending = null;
            } else {
                pending = null;
            }
            composer2.startReplaceGroup(1865684095);
            if (pending == null) {
                mutableState11 = mutableState2;
                i10 = i6;
            } else {
                String origin7 = pending.getOrigin();
                String[] resources4 = pending.getValue().getResources();
                Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
                String strMediaPermissionText4 = mediaPermissionText(resources4);
                composer2.startReplaceGroup(-1224400529);
                zChanged15 = composer2.changed(mutableState2) | composer2.changed(mutableState4) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending) | composer2.changedInstance(context) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                objRememberedValue27 = composer2.rememberedValue();
                if (zChanged15) {
                    i10 = -1633490746;
                    context = context;
                    final BrowserPermissionRequests.Pending pending13 = pending;
                    mutableState4 = mutableState4;
                    mutableState11 = mutableState2;
                    Function0 function2111 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending13, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                        }
                    };
                    composer2.updateRememberedValue(function2111);
                    objRememberedValue27 = function2111;
                } else {
                    i10 = -1633490746;
                    context = context;
                    final BrowserPermissionRequests.Pending pending14 = pending;
                    mutableState4 = mutableState4;
                    mutableState11 = mutableState2;
                    Function0 function2112 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending14, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                        }
                    };
                    composer2.updateRememberedValue(function2112);
                    objRememberedValue27 = function2112;
                }
                Function0 function2113 = (Function0) objRememberedValue27;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                zChangedInstance4 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending);
                objRememberedValue28 = composer2.rememberedValue();
                if (zChangedInstance4) {
                    objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue28);
                } else {
                    objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue28);
                }
                composer2.endReplaceGroup();
                WebPermissionDialog(origin7, strMediaPermissionText4, function2113, (Function0) objRememberedValue28, composer2, 0);
                Unit unit115 = Unit.INSTANCE;
                Unit unit116 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            pendingBrowserScreen$lambda$28 = BrowserScreen$lambda$28(stateCollectAsState19);
            if (pendingBrowserScreen$lambda$28 == null) {
                pending2 = null;
            } else {
                pending2 = null;
            }
            composer2.startReplaceGroup(1865713648);
            if (pending2 != null) {
                String origin8 = pending2.getOrigin();
                String strTr4 = UiTextKt.tr(R.string.browser_permission_location, new Object[i8]);
                composer2.startReplaceGroup(-1224400529);
                mutableState15 = mutableState4;
                context2 = context;
                zChanged26 = composer2.changed(mutableState11) | composer2.changed(mutableState15) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2) | composer2.changedInstance(context2) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
                objRememberedValue42 = composer2.rememberedValue();
                if (zChanged26) {
                    final BrowserPermissionRequests.Pending pending15 = pending2;
                    final MutableState mutableState113 = mutableState11;
                    Function0 function2114 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending15, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState113, mutableState15, context2);
                        }
                    };
                    composer2.updateRememberedValue(function2114);
                    objRememberedValue42 = function2114;
                } else {
                    final BrowserPermissionRequests.Pending pending16 = pending2;
                    final MutableState mutableState114 = mutableState11;
                    Function0 function2115 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending16, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState114, mutableState15, context2);
                        }
                    };
                    composer2.updateRememberedValue(function2115);
                    objRememberedValue42 = function2115;
                }
                Function0 function2116 = (Function0) objRememberedValue42;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                zChangedInstance11 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2);
                objRememberedValue43 = composer2.rememberedValue();
                if (zChangedInstance11) {
                    objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue43);
                } else {
                    objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue43);
                }
                composer2.endReplaceGroup();
                WebPermissionDialog(origin8, strTr4, function2116, (Function0) objRememberedValue43, composer2, 0);
                Unit unit117 = Unit.INSTANCE;
                Unit unit118 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1865739000);
            if (BrowserScreen$lambda$53(mutableState7)) {
                int size4 = BrowserScreen$lambda$34(stateCollectAsState8).size();
                composer2.startReplaceGroup(5004770);
                zChanged22 = composer2.changed(mutableState7);
                objRememberedValue38 = composer2.rememberedValue();
                if (zChanged22) {
                    objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue38);
                } else {
                    objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue38);
                }
                Function0 function11110 = (Function0) objRememberedValue38;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                mutableState14 = mutableState8;
                zChanged23 = composer2.changed(mutableState7) | composer2.changed(mutableState14);
                objRememberedValue39 = composer2.rememberedValue();
                if (zChanged23) {
                    objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue39);
                } else {
                    objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue39);
                }
                Function0 function11111 = (Function0) objRememberedValue39;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                mutableState13 = mutableState9;
                zChanged24 = composer2.changed(mutableState7) | composer2.changed(mutableState13);
                objRememberedValue40 = composer2.rememberedValue();
                if (zChanged24) {
                    objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue40);
                } else {
                    objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue40);
                }
                Function0 function11112 = (Function0) objRememberedValue40;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                mutableState12 = mutableState10;
                zChanged25 = composer2.changed(mutableState7) | composer2.changed(mutableState12);
                objRememberedValue41 = composer2.rememberedValue();
                if (zChanged25) {
                    objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue41);
                } else {
                    objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue41);
                }
                composer2.endReplaceGroup();
                BrowserPowerSheetsKt.BrowserMenuSheet(size4, function11110, function11111, function11112, (Function0) objRememberedValue41, composer2, 0);
            } else {
                mutableState12 = mutableState10;
                mutableState13 = mutableState9;
                mutableState14 = mutableState8;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1865749686);
            if (BrowserScreen$lambda$57(mutableState14)) {
                List<BrowserTab> listBrowserScreen$lambda$39 = BrowserScreen$lambda$34(stateCollectAsState8);
                composer2.startReplaceGroup(5004770);
                zChanged19 = composer2.changed(mutableState14);
                objRememberedValue35 = composer2.rememberedValue();
                if (zChanged19) {
                    objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue35);
                } else {
                    objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue35);
                }
                Function0 function11113 = (Function0) objRememberedValue35;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                zChanged20 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                objRememberedValue36 = composer2.rememberedValue();
                if (zChanged20) {
                    objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue36);
                } else {
                    objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue36);
                }
                Function1 function11114 = (Function1) objRememberedValue36;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(5004770);
                zChangedInstance10 = composer2.changedInstance(userBrowser);
                browserScreenKt$BrowserScreen$23$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance10) {
                    browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                } else {
                    browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                }
                composer2.endReplaceGroup();
                Function1 function11115 = (Function1) ((KFunction) browserScreenKt$BrowserScreen$23$1RememberedValue);
                composer2.startReplaceGroup(i10);
                zChanged21 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                objRememberedValue37 = composer2.rememberedValue();
                if (zChanged21) {
                    objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue37);
                } else {
                    objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue37);
                }
                composer2.endReplaceGroup();
                BrowserPowerSheetsKt.TabsSheet(listBrowserScreen$lambda$39, function11113, function11114, function11115, (Function0) objRememberedValue37, composer2, 0);
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1865759383);
            if (BrowserScreen$lambda$61(mutableState13)) {
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                composer2.startReplaceGroup(5004770);
                zChanged17 = composer2.changed(mutableState13);
                objRememberedValue32 = composer2.rememberedValue();
                if (zChanged17) {
                    objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue32);
                } else {
                    objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue32);
                }
                Function0 function11116 = (Function0) objRememberedValue32;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1746271574);
                zChanged18 = composer2.changed(mutableState13) | composer2.changedInstance(userBrowser) | composer2.changed(function3);
                objRememberedValue33 = composer2.rememberedValue();
                if (zChanged18) {
                    objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue33);
                } else {
                    objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue33);
                }
                Function1 function11117 = (Function1) objRememberedValue33;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(5004770);
                zChangedInstance8 = composer2.changedInstance(userBrowser);
                objRememberedValue34 = composer2.rememberedValue();
                if (zChangedInstance8) {
                    objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue34);
                } else {
                    objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue34);
                }
                Function1 function11118 = (Function1) objRememberedValue34;
                composer2.endReplaceGroup();
                recent = browser.getRecent();
                composer2.startReplaceGroup(5004770);
                zChangedInstance9 = composer2.changedInstance(recent);
                browserScreenKt$BrowserScreen$28$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance9) {
                    browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                } else {
                    browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                }
                composer2.endReplaceGroup();
                i11 = 0;
                BrowserPowerSheetsKt.HistorySheet(list, jCurrentTimeMillis4, function11116, function11117, function11118, (Function0) ((KFunction) browserScreenKt$BrowserScreen$28$1RememberedValue), composer2, 0);
            } else {
                i11 = 0;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1865771001);
            if (BrowserScreen$lambda$65(mutableState12)) {
                composer2.startReplaceGroup(5004770);
                zChanged16 = composer2.changed(mutableState12);
                objRememberedValue30 = composer2.rememberedValue();
                if (zChanged16) {
                    objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue30);
                } else {
                    objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue30);
                }
                Function0 function11119 = (Function0) objRememberedValue30;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1746271574);
                zChangedInstance7 = composer2.changedInstance(userBrowser) | composer2.changed(mutableState12) | composer2.changed(function3);
                objRememberedValue31 = composer2.rememberedValue();
                if (zChangedInstance7) {
                    objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue31);
                } else {
                    objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue31);
                }
                composer2.endReplaceGroup();
                BrowserPowerSheetsKt.ClearDataSheet(function11119, (Function3) objRememberedValue31, composer2, i11);
            }
            composer2.endReplaceGroup();
            fullscreenVideoBrowserScreen$lambda$36 = BrowserScreen$lambda$36(stateCollectAsState111);
            composer2.startReplaceGroup(1865781255);
            if (fullscreenVideoBrowserScreen$lambda$36 != null) {
                composer2.startMovableGroup(569032385, fullscreenVideoBrowserScreen$lambda$36);
                composer2.startReplaceGroup(5004770);
                zChangedInstance6 = composer2.changedInstance(userBrowser);
                objRememberedValue29 = composer2.rememberedValue();
                if (zChangedInstance6) {
                    objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue29);
                } else {
                    objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue29);
                }
                composer2.endReplaceGroup();
                AndroidDialog_androidKt.Dialog((Function0) objRememberedValue29, new DialogProperties(false, false, null, false, false, 7, null), ComposableLambdaKt.rememberComposableLambda(682331837, true, new BrowserScreenKt$BrowserScreen$31$2(fullscreenVideoBrowserScreen$lambda$36), composer2, 54), composer2, 432, 0);
                composer2.endMovableGroup();
                Unit unit119 = Unit.INSTANCE;
                Unit unit1110 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            pageDialogBrowserScreen$lambda$24 = BrowserScreen$lambda$24(stateCollectAsState16);
            if (pageDialogBrowserScreen$lambda$24 != null) {
                composer2.startReplaceGroup(5004770);
                zChangedInstance5 = composer2.changedInstance(userBrowser);
                browserScreenKt$BrowserScreen$32$1$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance5) {
                    browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                } else {
                    browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                }
                composer2.endReplaceGroup();
                PageDialogBox(pageDialogBrowserScreen$lambda$24, (Function2) ((KFunction) browserScreenKt$BrowserScreen$32$1$1RememberedValue), composer2, i11);
                Unit unit1111 = Unit.INSTANCE;
                Unit unit1112 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z13;
        } else {
            if (i12 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1888559698, i4, -1, "com.wangzan101.mika.browser.ui.BrowserScreen (BrowserScreen.kt:88)");
            }
            ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume7 = composerStartRestartGroup.consume(localContext3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume7;
            Object[] objArr111 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$1$lambda$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            z4 = z3;
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr111, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            ActivityResultContracts.OpenDocument openDocument3 = new ActivityResultContracts.OpenDocument();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(browser);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$6$lambda$5(browser, mutableState, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$6$lambda$5(browser, mutableState, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult7 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument3, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            ActivityResultContracts.OpenMultipleDocuments openMultipleDocuments3 = new ActivityResultContracts.OpenMultipleDocuments();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(browser);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$8$lambda$7(browser, mutableState, (List) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$8$lambda$7(browser, mutableState, (List) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult8 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openMultipleDocuments3, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            Object[] objArr112 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$10$lambda$9();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr112, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
            Object[] objArr113 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$14$lambda$13();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr113, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
            ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions5 = new ActivityResultContracts.RequestMultiplePermissions();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged3 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(browser);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$19$lambda$18(browser, mutableState2, (Map) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$19$lambda$18(browser, mutableState2, (Map) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions5, (Function1) objRememberedValue6, composerStartRestartGroup, 0);
            ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions6 = new ActivityResultContracts.RequestMultiplePermissions();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged4 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(browser);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged4) {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$22$lambda$21(browser, mutableState3, (Map) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$22$lambda$21(browser, mutableState3, (Map) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions6, (Function1) objRememberedValue7, composerStartRestartGroup, 0);
            stateCollectAsState = SnapshotStateKt.collectAsState(browser.getPage(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState112 = SnapshotStateKt.collectAsState(browser.getDialog(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState2 = SnapshotStateKt.collectAsState(browser.getNotice(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState113 = SnapshotStateKt.collectAsState(browser.getFilePick(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState114 = SnapshotStateKt.collectAsState(browser.getPagePermission$app_release(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState115 = SnapshotStateKt.collectAsState(browser.getGeoPermission$app_release(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState3 = SnapshotStateKt.collectAsState(browser.getSites().getEntries(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState4 = SnapshotStateKt.collectAsState(browser.getRecent().getEntries(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState5 = SnapshotStateKt.collectAsState(browser.getFavorites().getEdits(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState6 = SnapshotStateKt.collectAsState(browser.getBookmarks().getEntries(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState7 = SnapshotStateKt.collectAsState(browser.getLooks().getEntries(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState8 = SnapshotStateKt.collectAsState(browser.getTabs(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState116 = SnapshotStateKt.collectAsState(browser.getFind(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState117 = SnapshotStateKt.collectAsState(browser.getFullscreen(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState9 = SnapshotStateKt.collectAsState(browser.getSearchEngine().getChoices(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged5 = composerStartRestartGroup.changed(context);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged5) {
                objRememberedValue8 = findActivity(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                objRememberedValue8 = findActivity(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            activity = (Activity) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr114 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$40$lambda$39();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState4 = mutableState3;
            MutableState mutableState115 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr114, (Saver) null, (String) null, (Function0) objRememberedValue9, composerStartRestartGroup, 3072, 6);
            Object[] objArr115 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$44$lambda$43();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr115, (Saver) null, (String) null, (Function0) objRememberedValue10, composerStartRestartGroup, 3072, 6);
            Object[] objArr116 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$48$lambda$47();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState6 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr116, (Saver) null, (String) null, (Function0) objRememberedValue11, composerStartRestartGroup, 3072, 6);
            Object[] objArr117 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$52$lambda$51();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState7 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr117, (Saver) null, (String) null, (Function0) objRememberedValue12, composerStartRestartGroup, 3072, 6);
            Object[] objArr118 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$56$lambda$55();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState8 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr118, (Saver) null, (String) null, (Function0) objRememberedValue13, composerStartRestartGroup, 3072, 6);
            Object[] objArr119 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$60$lambda$59();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState9 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr119, (Saver) null, (String) null, (Function0) objRememberedValue14, composerStartRestartGroup, 3072, 6);
            Object[] objArr1110 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue15 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$64$lambda$63();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState10 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr1110, (Saver) null, (String) null, (Function0) objRememberedValue15, composerStartRestartGroup, 3072, 6);
            Map<String, SiteLook> mapBrowserScreen$lambda$37 = BrowserScreen$lambda$33(stateCollectAsState7);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged6 = composerStartRestartGroup.changed(mapBrowserScreen$lambda$37);
            objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (zChanged6) {
                state = stateCollectAsState7;
                objRememberedValue16 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$68$lambda$67(browser, state, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            } else {
                state = stateCollectAsState7;
                objRememberedValue16 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$68$lambda$67(browser, state, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            }
            function1 = (Function1) objRememberedValue16;
            composerStartRestartGroup.endReplaceGroup();
            FavoriteEdits favoriteEditsBrowserScreen$lambda$33 = BrowserScreen$lambda$31(stateCollectAsState5);
            List<SiteEntry> listBrowserScreen$lambda$211 = BrowserScreen$lambda$29(stateCollectAsState3);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged7 = composerStartRestartGroup.changed(favoriteEditsBrowserScreen$lambda$33) | composerStartRestartGroup.changed(listBrowserScreen$lambda$211);
            objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (zChanged7) {
                objRememberedValue17 = BrowserFavorites.Companion.combine$default(BrowserFavorites.INSTANCE, BrowserScreen$lambda$31(stateCollectAsState5), BrowserScreen$lambda$29(stateCollectAsState3), 0, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            } else {
                objRememberedValue17 = BrowserFavorites.Companion.combine$default(BrowserFavorites.INSTANCE, BrowserScreen$lambda$31(stateCollectAsState5), BrowserScreen$lambda$29(stateCollectAsState3), 0, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            List list6 = (List) objRememberedValue17;
            composerStartRestartGroup.endReplaceGroup();
            List<RecentPage> listBrowserScreen$lambda$310 = BrowserScreen$lambda$30(stateCollectAsState4);
            Map<String, SiteLook> mapBrowserScreen$lambda$38 = BrowserScreen$lambda$33(state);
            SearchEngineChoices searchEngineChoicesBrowserScreen$lambda$39 = BrowserScreen$lambda$37(stateCollectAsState9);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged8 = composerStartRestartGroup.changed(mapBrowserScreen$lambda$38) | composerStartRestartGroup.changed(listBrowserScreen$lambda$310) | composerStartRestartGroup.changed(searchEngineChoicesBrowserScreen$lambda$39);
            objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (zChanged8) {
                objRememberedValue18 = StartPageModel.INSTANCE.recentRows(BrowserScreen$lambda$30(stateCollectAsState4), new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$71$lambda$70(function1, (String) obj);
                    }
                }, BrowserScreen$lambda$37(stateCollectAsState9).getAll());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            } else {
                objRememberedValue18 = StartPageModel.INSTANCE.recentRows(BrowserScreen$lambda$30(stateCollectAsState4), new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$71$lambda$70(function1, (String) obj);
                    }
                }, BrowserScreen$lambda$37(stateCollectAsState9).getAll());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            list = (List) objRememberedValue18;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged9 = composerStartRestartGroup.changed(list);
            objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (zChanged9) {
                objRememberedValue19 = CollectionsKt.take(list, 10);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            } else {
                objRememberedValue19 = CollectionsKt.take(list, 10);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            }
            List list7 = (List) objRememberedValue19;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance = composerStartRestartGroup.changedInstance(context);
            objRememberedValue20 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue20 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$74$lambda$73(context, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            } else {
                objRememberedValue20 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$74$lambda$73(context, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            }
            function2 = (Function1) objRememberedValue20;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue21 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                objRememberedValue21 = compositionScopedCoroutineScopeCanceller3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue21).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged10 = composerStartRestartGroup.changed(browser);
            objRememberedValue22 = composerStartRestartGroup.rememberedValue();
            if (zChanged10) {
                Context applicationContext5 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
                objRememberedValue22 = new PageChat(applicationContext5, browser, coroutineScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
            } else {
                Context applicationContext6 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext6, "getApplicationContext(...)");
                objRememberedValue22 = new PageChat(applicationContext6, browser, coroutineScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
            }
            pageChat = (PageChat) objRememberedValue22;
            composerStartRestartGroup.endReplaceGroup();
            browserPageBrowserScreen$lambda$23 = BrowserScreen$lambda$23(stateCollectAsState);
            if (browserPageBrowserScreen$lambda$23 != null) {
                url = browserPageBrowserScreen$lambda$23.getUrl();
            } else {
                url = null;
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged11 = composerStartRestartGroup.changed(pageChat) | composerStartRestartGroup.changed(url);
            Object objRememberedValue411 = composerStartRestartGroup.rememberedValue();
            if (zChanged11) {
                browserScreenKt$BrowserScreen$1$1 = new BrowserScreenKt$BrowserScreen$1$1(pageChat, url, null);
                composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$1$1);
            } else {
                browserScreenKt$BrowserScreen$1$1 = new BrowserScreenKt$BrowserScreen$1$1(pageChat, url, null);
                composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$1$1);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(url, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) browserScreenKt$BrowserScreen$1$1, composerStartRestartGroup, 0);
            FilePickRequest filePickRequestBrowserScreen$lambda$28 = BrowserScreen$lambda$26(stateCollectAsState113);
            strBrowserScreen$lambda$2 = BrowserScreen$lambda$2(mutableState);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChanged12 = composerStartRestartGroup.changed(stateCollectAsState113) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(browser) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult8) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult7);
            browserScreenKt$BrowserScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged12) {
                str = strBrowserScreen$lambda$2;
                if (browserScreenKt$BrowserScreen$2$1RememberedValue != Composer.INSTANCE.getEmpty()) {
                    str2 = str;
                    i5 = 5004770;
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(filePickRequestBrowserScreen$lambda$28, str2, (Function2) browserScreenKt$BrowserScreen$2$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged13 = composerStartRestartGroup.changed(browser) | composerStartRestartGroup.changed(activity);
                objRememberedValue23 = composerStartRestartGroup.rememberedValue();
                if (zChanged13) {
                    if (activity != null) {
                        applicationContext = activity;
                    } else {
                        applicationContext = context.getApplicationContext();
                    }
                    Intrinsics.checkNotNull(applicationContext);
                    objRememberedValue23 = browser.newHost(applicationContext);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
                } else {
                    if (activity != null) {
                        applicationContext = activity;
                    } else {
                        applicationContext = context.getApplicationContext();
                    }
                    Intrinsics.checkNotNull(applicationContext);
                    objRememberedValue23 = browser.newHost(applicationContext);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
                }
                host = (PageHosts.Host) objRememberedValue23;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner5 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume8 = composerStartRestartGroup.consume(localLifecycleOwner5);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycle = ((LifecycleOwner) objConsume8).getLifecycle();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(browser) | composerStartRestartGroup.changedInstance(host) | composerStartRestartGroup.changedInstance(lifecycle) | composerStartRestartGroup.changedInstance(activity);
                objRememberedValue24 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
                } else {
                    objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(browser, host, lifecycle, (Function1) objRememberedValue24, composerStartRestartGroup, i4 & 14);
                if (BrowserScreen$lambda$23(stateCollectAsState) == null) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                if ((i4 & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zChangedInstance18 = z6 | composerStartRestartGroup.changedInstance(browser);
                if ((i4 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zChangedInstance18 | z7;
                objRememberedValue25 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    z9 = z4;
                    objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
                } else {
                    z9 = z4;
                    objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue25, composerStartRestartGroup, 0, 0);
                boolean active5 = BrowserScreen$lambda$35(stateCollectAsState116).getActive();
                composerStartRestartGroup.startReplaceGroup(i5);
                zChangedInstance3 = composerStartRestartGroup.changedInstance(browser);
                objRememberedValue26 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
                } else {
                    objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
                }
                composerStartRestartGroup.endReplaceGroup();
                BackHandlerKt.BackHandler(active5, (Function0) objRememberedValue26, composerStartRestartGroup, 0, 0);
                String strBrowserScreen$lambda$29 = BrowserScreen$lambda$25(stateCollectAsState2);
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged14 = composerStartRestartGroup.changed(stateCollectAsState2) | composerStartRestartGroup.changed(function2) | composerStartRestartGroup.changedInstance(browser);
                Object objRememberedValue54 = composerStartRestartGroup.rememberedValue();
                if (zChanged14) {
                    browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                    composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
                } else {
                    browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                    composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(strBrowserScreen$lambda$29, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) browserScreenKt$BrowserScreen$6$1, composerStartRestartGroup, 0);
                boolean z14 = z9;
                composer2 = composerStartRestartGroup;
                SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(977759024, true, new AnonymousClass7(mutableState115, list6, list7, r48, onBack, browser, function2, mutableState5, mutableState6, mutableState7, mutableState9, context, mutableState8, mutableState10, stateCollectAsState, stateCollectAsState6, stateCollectAsState8, stateCollectAsState9, stateCollectAsState3, pageChat, stateCollectAsState116, host), composer2, 54), composer2, 48, 1);
                composer2.startReplaceGroup(1865662045);
                if (BrowserScreen$lambda$45(mutableState5)) {
                    List<PageBookmark> listBrowserScreen$lambda$311 = BrowserScreen$lambda$32(stateCollectAsState6);
                    i7 = 5004770;
                    composer2.startReplaceGroup(5004770);
                    zChanged28 = composer2.changed(mutableState5);
                    objRememberedValue45 = composer2.rememberedValue();
                    if (zChanged28) {
                        objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue45);
                    } else {
                        objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue45);
                    }
                    Function0 function2117 = (Function0) objRememberedValue45;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1746271574);
                    userBrowser = browser;
                    zChanged29 = composer2.changed(mutableState5) | composer2.changedInstance(userBrowser) | composer2.changed(function2);
                    objRememberedValue46 = composer2.rememberedValue();
                    if (zChanged29) {
                        objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue46);
                    } else {
                        objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue46);
                    }
                    Function1 function2118 = (Function1) objRememberedValue46;
                    composer2.endReplaceGroup();
                    i6 = -1633490746;
                    composer2.startReplaceGroup(-1633490746);
                    zChangedInstance12 = composer2.changedInstance(userBrowser) | composer2.changed(function2);
                    objRememberedValue47 = composer2.rememberedValue();
                    if (zChangedInstance12) {
                        objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue47);
                    } else {
                        objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue47);
                    }
                    Function1 function2119 = (Function1) objRememberedValue47;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance13 = composer2.changedInstance(userBrowser);
                    objRememberedValue48 = composer2.rememberedValue();
                    if (zChangedInstance13) {
                        objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue48);
                    } else {
                        objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue48);
                    }
                    composer2.endReplaceGroup();
                    function3 = function2;
                    BrowserPagePartsKt.BookmarksSheet(listBrowserScreen$lambda$311, function1, function2117, function2118, function2119, (Function2) objRememberedValue48, composer2, 0);
                } else {
                    i6 = -1633490746;
                    i7 = 5004770;
                    userBrowser = browser;
                    function3 = function2;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865675673);
                if (BrowserScreen$lambda$49(mutableState6)) {
                    BrowserDownloads downloads5 = browser.getDownloads();
                    composer2.startReplaceGroup(i7);
                    zChanged27 = composer2.changed(mutableState6);
                    objRememberedValue44 = composer2.rememberedValue();
                    if (zChanged27) {
                        objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue44);
                    } else {
                        objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue44);
                    }
                    composer2.endReplaceGroup();
                    i8 = 0;
                    BrowserDownloadsSheetKt.DownloadsSheet(downloads5, (Function0) objRememberedValue44, composer2, 0);
                } else {
                    i8 = 0;
                }
                composer2.endReplaceGroup();
                if (BrowserScreen$lambda$11(mutableState2) == null) {
                    i9 = 1;
                } else {
                    i9 = 1;
                }
                pendingBrowserScreen$lambda$27 = BrowserScreen$lambda$27(stateCollectAsState114);
                if (pendingBrowserScreen$lambda$27 == null) {
                    pending = null;
                } else {
                    pending = null;
                }
                composer2.startReplaceGroup(1865684095);
                if (pending == null) {
                    mutableState11 = mutableState2;
                    i10 = i6;
                } else {
                    String origin9 = pending.getOrigin();
                    String[] resources5 = pending.getValue().getResources();
                    Intrinsics.checkNotNullExpressionValue(resources5, "getResources(...)");
                    String strMediaPermissionText5 = mediaPermissionText(resources5);
                    composer2.startReplaceGroup(-1224400529);
                    zChanged15 = composer2.changed(mutableState2) | composer2.changed(mutableState4) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending) | composer2.changedInstance(context) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                    objRememberedValue27 = composer2.rememberedValue();
                    if (zChanged15) {
                        i10 = -1633490746;
                        context = context;
                        final BrowserPermissionRequests.Pending pending17 = pending;
                        mutableState4 = mutableState4;
                        mutableState11 = mutableState2;
                        Function0 function21110 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending17, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                            }
                        };
                        composer2.updateRememberedValue(function21110);
                        objRememberedValue27 = function21110;
                    } else {
                        i10 = -1633490746;
                        context = context;
                        final BrowserPermissionRequests.Pending pending18 = pending;
                        mutableState4 = mutableState4;
                        mutableState11 = mutableState2;
                        Function0 function21111 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending18, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                            }
                        };
                        composer2.updateRememberedValue(function21111);
                        objRememberedValue27 = function21111;
                    }
                    Function0 function21112 = (Function0) objRememberedValue27;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    zChangedInstance4 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending);
                    objRememberedValue28 = composer2.rememberedValue();
                    if (zChangedInstance4) {
                        objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue28);
                    } else {
                        objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue28);
                    }
                    composer2.endReplaceGroup();
                    WebPermissionDialog(origin9, strMediaPermissionText5, function21112, (Function0) objRememberedValue28, composer2, 0);
                    Unit unit1113 = Unit.INSTANCE;
                    Unit unit1114 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                pendingBrowserScreen$lambda$28 = BrowserScreen$lambda$28(stateCollectAsState115);
                if (pendingBrowserScreen$lambda$28 == null) {
                    pending2 = null;
                } else {
                    pending2 = null;
                }
                composer2.startReplaceGroup(1865713648);
                if (pending2 != null) {
                    String origin10 = pending2.getOrigin();
                    String strTr5 = UiTextKt.tr(R.string.browser_permission_location, new Object[i8]);
                    composer2.startReplaceGroup(-1224400529);
                    mutableState15 = mutableState4;
                    context2 = context;
                    zChanged26 = composer2.changed(mutableState11) | composer2.changed(mutableState15) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2) | composer2.changedInstance(context2) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
                    objRememberedValue42 = composer2.rememberedValue();
                    if (zChanged26) {
                        final BrowserPermissionRequests.Pending pending19 = pending2;
                        final MutableState mutableState116 = mutableState11;
                        Function0 function21113 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending19, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState116, mutableState15, context2);
                            }
                        };
                        composer2.updateRememberedValue(function21113);
                        objRememberedValue42 = function21113;
                    } else {
                        final BrowserPermissionRequests.Pending pending110 = pending2;
                        final MutableState mutableState117 = mutableState11;
                        Function0 function21114 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending110, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState117, mutableState15, context2);
                            }
                        };
                        composer2.updateRememberedValue(function21114);
                        objRememberedValue42 = function21114;
                    }
                    Function0 function21115 = (Function0) objRememberedValue42;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    zChangedInstance11 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2);
                    objRememberedValue43 = composer2.rememberedValue();
                    if (zChangedInstance11) {
                        objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue43);
                    } else {
                        objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue43);
                    }
                    composer2.endReplaceGroup();
                    WebPermissionDialog(origin10, strTr5, function21115, (Function0) objRememberedValue43, composer2, 0);
                    Unit unit1115 = Unit.INSTANCE;
                    Unit unit1116 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865739000);
                if (BrowserScreen$lambda$53(mutableState7)) {
                    int size5 = BrowserScreen$lambda$34(stateCollectAsState8).size();
                    composer2.startReplaceGroup(5004770);
                    zChanged22 = composer2.changed(mutableState7);
                    objRememberedValue38 = composer2.rememberedValue();
                    if (zChanged22) {
                        objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue38);
                    } else {
                        objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue38);
                    }
                    Function0 function111110 = (Function0) objRememberedValue38;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    mutableState14 = mutableState8;
                    zChanged23 = composer2.changed(mutableState7) | composer2.changed(mutableState14);
                    objRememberedValue39 = composer2.rememberedValue();
                    if (zChanged23) {
                        objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue39);
                    } else {
                        objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue39);
                    }
                    Function0 function111111 = (Function0) objRememberedValue39;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    mutableState13 = mutableState9;
                    zChanged24 = composer2.changed(mutableState7) | composer2.changed(mutableState13);
                    objRememberedValue40 = composer2.rememberedValue();
                    if (zChanged24) {
                        objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue40);
                    } else {
                        objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue40);
                    }
                    Function0 function111112 = (Function0) objRememberedValue40;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    mutableState12 = mutableState10;
                    zChanged25 = composer2.changed(mutableState7) | composer2.changed(mutableState12);
                    objRememberedValue41 = composer2.rememberedValue();
                    if (zChanged25) {
                        objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue41);
                    } else {
                        objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue41);
                    }
                    composer2.endReplaceGroup();
                    BrowserPowerSheetsKt.BrowserMenuSheet(size5, function111110, function111111, function111112, (Function0) objRememberedValue41, composer2, 0);
                } else {
                    mutableState12 = mutableState10;
                    mutableState13 = mutableState9;
                    mutableState14 = mutableState8;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865749686);
                if (BrowserScreen$lambda$57(mutableState14)) {
                    List<BrowserTab> listBrowserScreen$lambda$312 = BrowserScreen$lambda$34(stateCollectAsState8);
                    composer2.startReplaceGroup(5004770);
                    zChanged19 = composer2.changed(mutableState14);
                    objRememberedValue35 = composer2.rememberedValue();
                    if (zChanged19) {
                        objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue35);
                    } else {
                        objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue35);
                    }
                    Function0 function111113 = (Function0) objRememberedValue35;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(i10);
                    zChanged20 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                    objRememberedValue36 = composer2.rememberedValue();
                    if (zChanged20) {
                        objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue36);
                    } else {
                        objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue36);
                    }
                    Function1 function111114 = (Function1) objRememberedValue36;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance10 = composer2.changedInstance(userBrowser);
                    browserScreenKt$BrowserScreen$23$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance10) {
                        browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                    } else {
                        browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    Function1 function111115 = (Function1) ((KFunction) browserScreenKt$BrowserScreen$23$1RememberedValue);
                    composer2.startReplaceGroup(i10);
                    zChanged21 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                    objRememberedValue37 = composer2.rememberedValue();
                    if (zChanged21) {
                        objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue37);
                    } else {
                        objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue37);
                    }
                    composer2.endReplaceGroup();
                    BrowserPowerSheetsKt.TabsSheet(listBrowserScreen$lambda$312, function111113, function111114, function111115, (Function0) objRememberedValue37, composer2, 0);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865759383);
                if (BrowserScreen$lambda$61(mutableState13)) {
                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                    composer2.startReplaceGroup(5004770);
                    zChanged17 = composer2.changed(mutableState13);
                    objRememberedValue32 = composer2.rememberedValue();
                    if (zChanged17) {
                        objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue32);
                    } else {
                        objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue32);
                    }
                    Function0 function111116 = (Function0) objRememberedValue32;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1746271574);
                    zChanged18 = composer2.changed(mutableState13) | composer2.changedInstance(userBrowser) | composer2.changed(function3);
                    objRememberedValue33 = composer2.rememberedValue();
                    if (zChanged18) {
                        objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue33);
                    } else {
                        objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue33);
                    }
                    Function1 function111117 = (Function1) objRememberedValue33;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance8 = composer2.changedInstance(userBrowser);
                    objRememberedValue34 = composer2.rememberedValue();
                    if (zChangedInstance8) {
                        objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue34);
                    } else {
                        objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue34);
                    }
                    Function1 function111118 = (Function1) objRememberedValue34;
                    composer2.endReplaceGroup();
                    recent = browser.getRecent();
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance9 = composer2.changedInstance(recent);
                    browserScreenKt$BrowserScreen$28$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance9) {
                        browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                    } else {
                        browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    i11 = 0;
                    BrowserPowerSheetsKt.HistorySheet(list, jCurrentTimeMillis5, function111116, function111117, function111118, (Function0) ((KFunction) browserScreenKt$BrowserScreen$28$1RememberedValue), composer2, 0);
                } else {
                    i11 = 0;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1865771001);
                if (BrowserScreen$lambda$65(mutableState12)) {
                    composer2.startReplaceGroup(5004770);
                    zChanged16 = composer2.changed(mutableState12);
                    objRememberedValue30 = composer2.rememberedValue();
                    if (zChanged16) {
                        objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue30);
                    } else {
                        objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue30);
                    }
                    Function0 function111119 = (Function0) objRememberedValue30;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1746271574);
                    zChangedInstance7 = composer2.changedInstance(userBrowser) | composer2.changed(mutableState12) | composer2.changed(function3);
                    objRememberedValue31 = composer2.rememberedValue();
                    if (zChangedInstance7) {
                        objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue31);
                    } else {
                        objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue31);
                    }
                    composer2.endReplaceGroup();
                    BrowserPowerSheetsKt.ClearDataSheet(function111119, (Function3) objRememberedValue31, composer2, i11);
                }
                composer2.endReplaceGroup();
                fullscreenVideoBrowserScreen$lambda$36 = BrowserScreen$lambda$36(stateCollectAsState117);
                composer2.startReplaceGroup(1865781255);
                if (fullscreenVideoBrowserScreen$lambda$36 != null) {
                    composer2.startMovableGroup(569032385, fullscreenVideoBrowserScreen$lambda$36);
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance6 = composer2.changedInstance(userBrowser);
                    objRememberedValue29 = composer2.rememberedValue();
                    if (zChangedInstance6) {
                        objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue29);
                    } else {
                        objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue29);
                    }
                    composer2.endReplaceGroup();
                    AndroidDialog_androidKt.Dialog((Function0) objRememberedValue29, new DialogProperties(false, false, null, false, false, 7, null), ComposableLambdaKt.rememberComposableLambda(682331837, true, new BrowserScreenKt$BrowserScreen$31$2(fullscreenVideoBrowserScreen$lambda$36), composer2, 54), composer2, 432, 0);
                    composer2.endMovableGroup();
                    Unit unit1117 = Unit.INSTANCE;
                    Unit unit1118 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                pageDialogBrowserScreen$lambda$24 = BrowserScreen$lambda$24(stateCollectAsState112);
                if (pageDialogBrowserScreen$lambda$24 != null) {
                    composer2.startReplaceGroup(5004770);
                    zChangedInstance5 = composer2.changedInstance(userBrowser);
                    browserScreenKt$BrowserScreen$32$1$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance5) {
                        browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                    } else {
                        browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                        composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    PageDialogBox(pageDialogBrowserScreen$lambda$24, (Function2) ((KFunction) browserScreenKt$BrowserScreen$32$1$1RememberedValue), composer2, i11);
                    Unit unit1119 = Unit.INSTANCE;
                    Unit unit11110 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z14;
            } else {
                str = strBrowserScreen$lambda$2;
            }
            str2 = str;
            i5 = 5004770;
            browserScreenKt$BrowserScreen$2$1RememberedValue = new BrowserScreenKt$BrowserScreen$2$1(browser, managedActivityResultLauncherRememberLauncherForActivityResult8, managedActivityResultLauncherRememberLauncherForActivityResult7, stateCollectAsState113, mutableState, null);
            composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$2$1RememberedValue);
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(filePickRequestBrowserScreen$lambda$28, str2, (Function2) browserScreenKt$BrowserScreen$2$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChanged13 = composerStartRestartGroup.changed(browser) | composerStartRestartGroup.changed(activity);
            objRememberedValue23 = composerStartRestartGroup.rememberedValue();
            if (zChanged13) {
                if (activity != null) {
                    applicationContext = activity;
                } else {
                    applicationContext = context.getApplicationContext();
                }
                Intrinsics.checkNotNull(applicationContext);
                objRememberedValue23 = browser.newHost(applicationContext);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
            } else {
                if (activity != null) {
                    applicationContext = activity;
                } else {
                    applicationContext = context.getApplicationContext();
                }
                Intrinsics.checkNotNull(applicationContext);
                objRememberedValue23 = browser.newHost(applicationContext);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
            }
            host = (PageHosts.Host) objRememberedValue23;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner6 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume9 = composerStartRestartGroup.consume(localLifecycleOwner6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lifecycle = ((LifecycleOwner) objConsume9).getLifecycle();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            zChangedInstance2 = composerStartRestartGroup.changedInstance(browser) | composerStartRestartGroup.changedInstance(host) | composerStartRestartGroup.changedInstance(lifecycle) | composerStartRestartGroup.changedInstance(activity);
            objRememberedValue24 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
            } else {
                objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserScreenKt.BrowserScreen$lambda$82$lambda$81(browser, host, lifecycle, activity, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(browser, host, lifecycle, (Function1) objRememberedValue24, composerStartRestartGroup, i4 & 14);
            if (BrowserScreen$lambda$23(stateCollectAsState) == null) {
                z5 = true;
            } else {
                z5 = true;
            }
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            if ((i4 & 896) == 256) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zChangedInstance19 = z6 | composerStartRestartGroup.changedInstance(browser);
            if ((i4 & 112) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = zChangedInstance19 | z7;
            objRememberedValue25 = composerStartRestartGroup.rememberedValue();
            if (z8) {
                z9 = z4;
                objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
            } else {
                z9 = z4;
                objRememberedValue25 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$84$lambda$83(z9, browser, onBack);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue25, composerStartRestartGroup, 0, 0);
            boolean active6 = BrowserScreen$lambda$35(stateCollectAsState116).getActive();
            composerStartRestartGroup.startReplaceGroup(i5);
            zChangedInstance3 = composerStartRestartGroup.changedInstance(browser);
            objRememberedValue26 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3) {
                objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
            } else {
                objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.BrowserScreen$lambda$86$lambda$85(browser);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(active6, (Function0) objRememberedValue26, composerStartRestartGroup, 0, 0);
            String strBrowserScreen$lambda$210 = BrowserScreen$lambda$25(stateCollectAsState2);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged14 = composerStartRestartGroup.changed(stateCollectAsState2) | composerStartRestartGroup.changed(function2) | composerStartRestartGroup.changedInstance(browser);
            Object objRememberedValue55 = composerStartRestartGroup.rememberedValue();
            if (zChanged14) {
                browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
            } else {
                browserScreenKt$BrowserScreen$6$1 = new BrowserScreenKt$BrowserScreen$6$1(stateCollectAsState2, function2, browser, null);
                composerStartRestartGroup.updateRememberedValue(browserScreenKt$BrowserScreen$6$1);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(strBrowserScreen$lambda$210, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) browserScreenKt$BrowserScreen$6$1, composerStartRestartGroup, 0);
            boolean z15 = z9;
            composer2 = composerStartRestartGroup;
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(977759024, true, new AnonymousClass7(mutableState115, list6, list7, r48, onBack, browser, function2, mutableState5, mutableState6, mutableState7, mutableState9, context, mutableState8, mutableState10, stateCollectAsState, stateCollectAsState6, stateCollectAsState8, stateCollectAsState9, stateCollectAsState3, pageChat, stateCollectAsState116, host), composer2, 54), composer2, 48, 1);
            composer2.startReplaceGroup(1865662045);
            if (BrowserScreen$lambda$45(mutableState5)) {
                List<PageBookmark> listBrowserScreen$lambda$313 = BrowserScreen$lambda$32(stateCollectAsState6);
                i7 = 5004770;
                composer2.startReplaceGroup(5004770);
                zChanged28 = composer2.changed(mutableState5);
                objRememberedValue45 = composer2.rememberedValue();
                if (zChanged28) {
                    objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue45);
                } else {
                    objRememberedValue45 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$89$lambda$88(mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue45);
                }
                Function0 function21116 = (Function0) objRememberedValue45;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1746271574);
                userBrowser = browser;
                zChanged29 = composer2.changed(mutableState5) | composer2.changedInstance(userBrowser) | composer2.changed(function2);
                objRememberedValue46 = composer2.rememberedValue();
                if (zChanged29) {
                    objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue46);
                } else {
                    objRememberedValue46 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$91$lambda$90(userBrowser, function2, mutableState5, (PageBookmark) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue46);
                }
                Function1 function21117 = (Function1) objRememberedValue46;
                composer2.endReplaceGroup();
                i6 = -1633490746;
                composer2.startReplaceGroup(-1633490746);
                zChangedInstance12 = composer2.changedInstance(userBrowser) | composer2.changed(function2);
                objRememberedValue47 = composer2.rememberedValue();
                if (zChangedInstance12) {
                    objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue47);
                } else {
                    objRememberedValue47 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$93$lambda$92(userBrowser, function2, (PageBookmark) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue47);
                }
                Function1 function21118 = (Function1) objRememberedValue47;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(5004770);
                zChangedInstance13 = composer2.changedInstance(userBrowser);
                objRememberedValue48 = composer2.rememberedValue();
                if (zChangedInstance13) {
                    objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue48);
                } else {
                    objRememberedValue48 = new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BrowserScreenKt.BrowserScreen$lambda$95$lambda$94(userBrowser, (PageBookmark) obj, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue48);
                }
                composer2.endReplaceGroup();
                function3 = function2;
                BrowserPagePartsKt.BookmarksSheet(listBrowserScreen$lambda$313, function1, function21116, function21117, function21118, (Function2) objRememberedValue48, composer2, 0);
            } else {
                i6 = -1633490746;
                i7 = 5004770;
                userBrowser = browser;
                function3 = function2;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1865675673);
            if (BrowserScreen$lambda$49(mutableState6)) {
                BrowserDownloads downloads6 = browser.getDownloads();
                composer2.startReplaceGroup(i7);
                zChanged27 = composer2.changed(mutableState6);
                objRememberedValue44 = composer2.rememberedValue();
                if (zChanged27) {
                    objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue44);
                } else {
                    objRememberedValue44 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$97$lambda$96(mutableState6);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue44);
                }
                composer2.endReplaceGroup();
                i8 = 0;
                BrowserDownloadsSheetKt.DownloadsSheet(downloads6, (Function0) objRememberedValue44, composer2, 0);
            } else {
                i8 = 0;
            }
            composer2.endReplaceGroup();
            if (BrowserScreen$lambda$11(mutableState2) == null) {
                i9 = 1;
            } else {
                i9 = 1;
            }
            pendingBrowserScreen$lambda$27 = BrowserScreen$lambda$27(stateCollectAsState114);
            if (pendingBrowserScreen$lambda$27 == null) {
                pending = null;
            } else {
                pending = null;
            }
            composer2.startReplaceGroup(1865684095);
            if (pending == null) {
                mutableState11 = mutableState2;
                i10 = i6;
            } else {
                String origin11 = pending.getOrigin();
                String[] resources6 = pending.getValue().getResources();
                Intrinsics.checkNotNullExpressionValue(resources6, "getResources(...)");
                String strMediaPermissionText6 = mediaPermissionText(resources6);
                composer2.startReplaceGroup(-1224400529);
                zChanged15 = composer2.changed(mutableState2) | composer2.changed(mutableState4) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending) | composer2.changedInstance(context) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
                objRememberedValue27 = composer2.rememberedValue();
                if (zChanged15) {
                    i10 = -1633490746;
                    context = context;
                    final BrowserPermissionRequests.Pending pending111 = pending;
                    mutableState4 = mutableState4;
                    mutableState11 = mutableState2;
                    Function0 function21119 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending111, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                        }
                    };
                    composer2.updateRememberedValue(function21119);
                    objRememberedValue27 = function21119;
                } else {
                    i10 = -1633490746;
                    context = context;
                    final BrowserPermissionRequests.Pending pending112 = pending;
                    mutableState4 = mutableState4;
                    mutableState11 = mutableState2;
                    Function0 function211110 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$104$lambda$101$lambda$100(browser, pending112, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState2, mutableState4, context);
                        }
                    };
                    composer2.updateRememberedValue(function211110);
                    objRememberedValue27 = function211110;
                }
                Function0 function211111 = (Function0) objRememberedValue27;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                zChangedInstance4 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending);
                objRememberedValue28 = composer2.rememberedValue();
                if (zChangedInstance4) {
                    objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue28);
                } else {
                    objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$104$lambda$103$lambda$102(userBrowser, pending);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue28);
                }
                composer2.endReplaceGroup();
                WebPermissionDialog(origin11, strMediaPermissionText6, function211111, (Function0) objRememberedValue28, composer2, 0);
                Unit unit11111 = Unit.INSTANCE;
                Unit unit11112 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            pendingBrowserScreen$lambda$28 = BrowserScreen$lambda$28(stateCollectAsState115);
            if (pendingBrowserScreen$lambda$28 == null) {
                pending2 = null;
            } else {
                pending2 = null;
            }
            composer2.startReplaceGroup(1865713648);
            if (pending2 != null) {
                String origin12 = pending2.getOrigin();
                String strTr6 = UiTextKt.tr(R.string.browser_permission_location, new Object[i8]);
                composer2.startReplaceGroup(-1224400529);
                mutableState15 = mutableState4;
                context2 = context;
                zChanged26 = composer2.changed(mutableState11) | composer2.changed(mutableState15) | composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2) | composer2.changedInstance(context2) | composer2.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
                objRememberedValue42 = composer2.rememberedValue();
                if (zChanged26) {
                    final BrowserPermissionRequests.Pending pending113 = pending2;
                    final MutableState mutableState118 = mutableState11;
                    Function0 function211112 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending113, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState118, mutableState15, context2);
                        }
                    };
                    composer2.updateRememberedValue(function211112);
                    objRememberedValue42 = function211112;
                } else {
                    final BrowserPermissionRequests.Pending pending114 = pending2;
                    final MutableState mutableState119 = mutableState11;
                    Function0 function211113 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$111$lambda$108$lambda$107(browser, pending114, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState119, mutableState15, context2);
                        }
                    };
                    composer2.updateRememberedValue(function211113);
                    objRememberedValue42 = function211113;
                }
                Function0 function211114 = (Function0) objRememberedValue42;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                zChangedInstance11 = composer2.changedInstance(userBrowser) | composer2.changedInstance(pending2);
                objRememberedValue43 = composer2.rememberedValue();
                if (zChangedInstance11) {
                    objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue43);
                } else {
                    objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$111$lambda$110$lambda$109(userBrowser, pending2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue43);
                }
                composer2.endReplaceGroup();
                WebPermissionDialog(origin12, strTr6, function211114, (Function0) objRememberedValue43, composer2, 0);
                Unit unit11113 = Unit.INSTANCE;
                Unit unit11114 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1865739000);
            if (BrowserScreen$lambda$53(mutableState7)) {
                int size6 = BrowserScreen$lambda$34(stateCollectAsState8).size();
                composer2.startReplaceGroup(5004770);
                zChanged22 = composer2.changed(mutableState7);
                objRememberedValue38 = composer2.rememberedValue();
                if (zChanged22) {
                    objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue38);
                } else {
                    objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$113$lambda$112(mutableState7);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue38);
                }
                Function0 function1111110 = (Function0) objRememberedValue38;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                mutableState14 = mutableState8;
                zChanged23 = composer2.changed(mutableState7) | composer2.changed(mutableState14);
                objRememberedValue39 = composer2.rememberedValue();
                if (zChanged23) {
                    objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue39);
                } else {
                    objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$115$lambda$114(mutableState7, mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue39);
                }
                Function0 function1111111 = (Function0) objRememberedValue39;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                mutableState13 = mutableState9;
                zChanged24 = composer2.changed(mutableState7) | composer2.changed(mutableState13);
                objRememberedValue40 = composer2.rememberedValue();
                if (zChanged24) {
                    objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue40);
                } else {
                    objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$117$lambda$116(mutableState7, mutableState13);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue40);
                }
                Function0 function1111112 = (Function0) objRememberedValue40;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                mutableState12 = mutableState10;
                zChanged25 = composer2.changed(mutableState7) | composer2.changed(mutableState12);
                objRememberedValue41 = composer2.rememberedValue();
                if (zChanged25) {
                    objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue41);
                } else {
                    objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$119$lambda$118(mutableState7, mutableState12);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue41);
                }
                composer2.endReplaceGroup();
                BrowserPowerSheetsKt.BrowserMenuSheet(size6, function1111110, function1111111, function1111112, (Function0) objRememberedValue41, composer2, 0);
            } else {
                mutableState12 = mutableState10;
                mutableState13 = mutableState9;
                mutableState14 = mutableState8;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1865749686);
            if (BrowserScreen$lambda$57(mutableState14)) {
                List<BrowserTab> listBrowserScreen$lambda$314 = BrowserScreen$lambda$34(stateCollectAsState8);
                composer2.startReplaceGroup(5004770);
                zChanged19 = composer2.changed(mutableState14);
                objRememberedValue35 = composer2.rememberedValue();
                if (zChanged19) {
                    objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue35);
                } else {
                    objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$121$lambda$120(mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue35);
                }
                Function0 function1111113 = (Function0) objRememberedValue35;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(i10);
                zChanged20 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                objRememberedValue36 = composer2.rememberedValue();
                if (zChanged20) {
                    objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue36);
                } else {
                    objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$123$lambda$122(userBrowser, mutableState14, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue36);
                }
                Function1 function1111114 = (Function1) objRememberedValue36;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(5004770);
                zChangedInstance10 = composer2.changedInstance(userBrowser);
                browserScreenKt$BrowserScreen$23$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance10) {
                    browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                } else {
                    browserScreenKt$BrowserScreen$23$1RememberedValue = new BrowserScreenKt$BrowserScreen$23$1(userBrowser);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$23$1RememberedValue);
                }
                composer2.endReplaceGroup();
                Function1 function1111115 = (Function1) ((KFunction) browserScreenKt$BrowserScreen$23$1RememberedValue);
                composer2.startReplaceGroup(i10);
                zChanged21 = composer2.changed(mutableState14) | composer2.changedInstance(userBrowser);
                objRememberedValue37 = composer2.rememberedValue();
                if (zChanged21) {
                    objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue37);
                } else {
                    objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$126$lambda$125(userBrowser, mutableState14);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue37);
                }
                composer2.endReplaceGroup();
                BrowserPowerSheetsKt.TabsSheet(listBrowserScreen$lambda$314, function1111113, function1111114, function1111115, (Function0) objRememberedValue37, composer2, 0);
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1865759383);
            if (BrowserScreen$lambda$61(mutableState13)) {
                long jCurrentTimeMillis6 = System.currentTimeMillis();
                composer2.startReplaceGroup(5004770);
                zChanged17 = composer2.changed(mutableState13);
                objRememberedValue32 = composer2.rememberedValue();
                if (zChanged17) {
                    objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue32);
                } else {
                    objRememberedValue32 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$128$lambda$127(mutableState13);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue32);
                }
                Function0 function1111116 = (Function0) objRememberedValue32;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1746271574);
                zChanged18 = composer2.changed(mutableState13) | composer2.changedInstance(userBrowser) | composer2.changed(function3);
                objRememberedValue33 = composer2.rememberedValue();
                if (zChanged18) {
                    objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue33);
                } else {
                    objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$130$lambda$129(userBrowser, function3, mutableState13, (RecentItem) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue33);
                }
                Function1 function1111117 = (Function1) objRememberedValue33;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(5004770);
                zChangedInstance8 = composer2.changedInstance(userBrowser);
                objRememberedValue34 = composer2.rememberedValue();
                if (zChangedInstance8) {
                    objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue34);
                } else {
                    objRememberedValue34 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.BrowserScreen$lambda$132$lambda$131(userBrowser, (RecentItem) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue34);
                }
                Function1 function1111118 = (Function1) objRememberedValue34;
                composer2.endReplaceGroup();
                recent = browser.getRecent();
                composer2.startReplaceGroup(5004770);
                zChangedInstance9 = composer2.changedInstance(recent);
                browserScreenKt$BrowserScreen$28$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance9) {
                    browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                } else {
                    browserScreenKt$BrowserScreen$28$1RememberedValue = new BrowserScreenKt$BrowserScreen$28$1(recent);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$28$1RememberedValue);
                }
                composer2.endReplaceGroup();
                i11 = 0;
                BrowserPowerSheetsKt.HistorySheet(list, jCurrentTimeMillis6, function1111116, function1111117, function1111118, (Function0) ((KFunction) browserScreenKt$BrowserScreen$28$1RememberedValue), composer2, 0);
            } else {
                i11 = 0;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1865771001);
            if (BrowserScreen$lambda$65(mutableState12)) {
                composer2.startReplaceGroup(5004770);
                zChanged16 = composer2.changed(mutableState12);
                objRememberedValue30 = composer2.rememberedValue();
                if (zChanged16) {
                    objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue30);
                } else {
                    objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$135$lambda$134(mutableState12);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue30);
                }
                Function0 function1111119 = (Function0) objRememberedValue30;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1746271574);
                zChangedInstance7 = composer2.changedInstance(userBrowser) | composer2.changed(mutableState12) | composer2.changed(function3);
                objRememberedValue31 = composer2.rememberedValue();
                if (zChangedInstance7) {
                    objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue31);
                } else {
                    objRememberedValue31 = new Function3() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return BrowserScreenKt.BrowserScreen$lambda$137$lambda$136(userBrowser, function3, mutableState12, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue31);
                }
                composer2.endReplaceGroup();
                BrowserPowerSheetsKt.ClearDataSheet(function1111119, (Function3) objRememberedValue31, composer2, i11);
            }
            composer2.endReplaceGroup();
            fullscreenVideoBrowserScreen$lambda$36 = BrowserScreen$lambda$36(stateCollectAsState117);
            composer2.startReplaceGroup(1865781255);
            if (fullscreenVideoBrowserScreen$lambda$36 != null) {
                composer2.startMovableGroup(569032385, fullscreenVideoBrowserScreen$lambda$36);
                composer2.startReplaceGroup(5004770);
                zChangedInstance6 = composer2.changedInstance(userBrowser);
                objRememberedValue29 = composer2.rememberedValue();
                if (zChangedInstance6) {
                    objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue29);
                } else {
                    objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.BrowserScreen$lambda$140$lambda$139$lambda$138(userBrowser);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue29);
                }
                composer2.endReplaceGroup();
                AndroidDialog_androidKt.Dialog((Function0) objRememberedValue29, new DialogProperties(false, false, null, false, false, 7, null), ComposableLambdaKt.rememberComposableLambda(682331837, true, new BrowserScreenKt$BrowserScreen$31$2(fullscreenVideoBrowserScreen$lambda$36), composer2, 54), composer2, 432, 0);
                composer2.endMovableGroup();
                Unit unit11115 = Unit.INSTANCE;
                Unit unit11116 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            pageDialogBrowserScreen$lambda$24 = BrowserScreen$lambda$24(stateCollectAsState112);
            if (pageDialogBrowserScreen$lambda$24 != null) {
                composer2.startReplaceGroup(5004770);
                zChangedInstance5 = composer2.changedInstance(userBrowser);
                browserScreenKt$BrowserScreen$32$1$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance5) {
                    browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                } else {
                    browserScreenKt$BrowserScreen$32$1$1RememberedValue = new BrowserScreenKt$BrowserScreen$32$1$1(userBrowser);
                    composer2.updateRememberedValue(browserScreenKt$BrowserScreen$32$1$1RememberedValue);
                }
                composer2.endReplaceGroup();
                PageDialogBox(pageDialogBrowserScreen$lambda$24, (Function2) ((KFunction) browserScreenKt$BrowserScreen$32$1$1RememberedValue), composer2, i11);
                Unit unit11117 = Unit.INSTANCE;
                Unit unit11118 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z15;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserScreenKt.BrowserScreen$lambda$143(browser, onBack, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BrowserScreen$lambda$1$lambda$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BrowserScreen$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$6$lambda$5(UserBrowser userBrowser, MutableState mutableState, Uri uri) {
        String strBrowserScreen$lambda$2 = BrowserScreen$lambda$2(mutableState);
        mutableState.setValue(null);
        if (strBrowserScreen$lambda$2 != null) {
            userBrowser.answerFileChooser(strBrowserScreen$lambda$2, uri != null ? CollectionsKt.listOf(uri) : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$8$lambda$7(UserBrowser userBrowser, MutableState mutableState, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        String strBrowserScreen$lambda$2 = BrowserScreen$lambda$2(mutableState);
        mutableState.setValue(null);
        if (strBrowserScreen$lambda$2 != null) {
            userBrowser.answerFileChooser(strBrowserScreen$lambda$2, uris);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BrowserScreen$lambda$10$lambda$9() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String BrowserScreen$lambda$11(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BrowserScreen$lambda$14$lambda$13() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String BrowserScreen$lambda$15(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$19$lambda$18(UserBrowser userBrowser, MutableState mutableState, Map granted) {
        boolean z;
        Intrinsics.checkNotNullParameter(granted, "granted");
        String strBrowserScreen$lambda$11 = BrowserScreen$lambda$11(mutableState);
        mutableState.setValue(null);
        if (strBrowserScreen$lambda$11 != null) {
            if (granted.isEmpty()) {
                z = false;
            } else {
                Collection collectionValues = granted.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((Boolean) it.next()).booleanValue()) {
                                z = false;
                            }
                        }
                    }
                }
                z = true;
            }
            userBrowser.answerPagePermission(strBrowserScreen$lambda$11, z);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$22$lambda$21(UserBrowser userBrowser, MutableState mutableState, Map granted) {
        Intrinsics.checkNotNullParameter(granted, "granted");
        String strBrowserScreen$lambda$15 = BrowserScreen$lambda$15(mutableState);
        mutableState.setValue(null);
        if (strBrowserScreen$lambda$15 != null) {
            Collection collectionValues = granted.values();
            boolean z = false;
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((Boolean) it.next()).booleanValue()) {
                        z = true;
                        break;
                    }
                }
            }
            userBrowser.answerGeolocation(strBrowserScreen$lambda$15, z);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BrowserScreen$lambda$40$lambda$39() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BrowserScreen$lambda$41(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserScreen$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BrowserScreen$lambda$44$lambda$43() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean BrowserScreen$lambda$45(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserScreen$lambda$46(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BrowserScreen$lambda$48$lambda$47() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean BrowserScreen$lambda$49(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserScreen$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BrowserScreen$lambda$52$lambda$51() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean BrowserScreen$lambda$53(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserScreen$lambda$54(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BrowserScreen$lambda$56$lambda$55() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean BrowserScreen$lambda$57(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserScreen$lambda$58(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BrowserScreen$lambda$60$lambda$59() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean BrowserScreen$lambda$61(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserScreen$lambda$62(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState BrowserScreen$lambda$64$lambda$63() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean BrowserScreen$lambda$65(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserScreen$lambda$66(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SiteFace BrowserScreen$lambda$68$lambda$67(UserBrowser userBrowser, State state, String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return SiteLooks.INSTANCE.faceOf(host, BrowserScreen$lambda$33(state), new BrowserScreenKt$BrowserScreen$face$1$1$1(userBrowser.getLooks()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BrowserScreen$lambda$71$lambda$70(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((SiteFace) function1.invoke(it)).getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$74$lambda$73(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Toast.makeText(context, it, 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult BrowserScreen$lambda$82$lambda$81(final UserBrowser userBrowser, final PageHosts.Host host, final Lifecycle lifecycle, final Activity activity, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        userBrowser.openHost(host);
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                BrowserScreenKt.BrowserScreen$lambda$82$lambda$81$lambda$79(userBrowser, host, lifecycleOwner, event);
            }
        };
        lifecycle.addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$lambda$82$lambda$81$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycle.removeObserver(lifecycleEventObserver);
                UserBrowser userBrowser2 = userBrowser;
                PageHosts.Host<ViewGroup, Context> host2 = host;
                Activity activity2 = activity;
                boolean z = false;
                if (activity2 != null && activity2.isChangingConfigurations()) {
                    z = true;
                }
                userBrowser2.closeHost(host2, z);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BrowserScreen$lambda$82$lambda$81$lambda$79(UserBrowser userBrowser, PageHosts.Host host, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_START) {
            userBrowser.hostStarted(host);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$84$lambda$83(boolean z, UserBrowser userBrowser, Function0 function0) {
        boolean z2 = z && !userBrowser.canGoBackInTab();
        userBrowser.systemBack();
        if (z2) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$86$lambda$85(UserBrowser userBrowser) {
        userBrowser.stopFind();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ State<List<PageBookmark>> $bookmarks$delegate;
        final /* synthetic */ MutableState<Boolean> $bookmarksOpen$delegate;
        final /* synthetic */ UserBrowser $browser;
        final /* synthetic */ PageChat $chat;
        final /* synthetic */ MutableState<Boolean> $clearOpen$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $downloadsOpen$delegate;
        final /* synthetic */ Function1<String, SiteFace> $face;
        final /* synthetic */ List<FavoriteSite> $favorites;
        final /* synthetic */ State<FindState> $find$delegate;
        final /* synthetic */ MutableState<Boolean> $historyOpen$delegate;
        final /* synthetic */ MutableState<Boolean> $menuOpen$delegate;
        final /* synthetic */ MutableState<Boolean> $moreOpen$delegate;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ State<BrowserPage> $page$delegate;
        final /* synthetic */ PageHosts.Host<ViewGroup, Context> $place;
        final /* synthetic */ List<RecentItem> $recent;
        final /* synthetic */ State<List<SiteEntry>> $registry$delegate;
        final /* synthetic */ State<SearchEngineChoices> $searchEngines$delegate;
        final /* synthetic */ State<List<BrowserTab>> $tabs$delegate;
        final /* synthetic */ MutableState<Boolean> $tabsOpen$delegate;
        final /* synthetic */ Function1<String, Unit> $toast;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass7(MutableState<Boolean> mutableState, List<FavoriteSite> list, List<RecentItem> list2, Function1<? super String, SiteFace> function1, Function0<Unit> function0, UserBrowser userBrowser, Function1<? super String, Unit> function2, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, Context context, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, State<BrowserPage> state, State<? extends List<PageBookmark>> state2, State<? extends List<BrowserTab>> state3, State<SearchEngineChoices> state4, State<? extends List<SiteEntry>> state5, PageChat pageChat, State<FindState> state6, PageHosts.Host<ViewGroup, Context> host) {
            this.$moreOpen$delegate = mutableState;
            this.$favorites = list;
            this.$recent = list2;
            this.$face = function1;
            this.$onBack = function0;
            this.$browser = userBrowser;
            this.$toast = function2;
            this.$bookmarksOpen$delegate = mutableState2;
            this.$downloadsOpen$delegate = mutableState3;
            this.$menuOpen$delegate = mutableState4;
            this.$historyOpen$delegate = mutableState5;
            this.$context = context;
            this.$tabsOpen$delegate = mutableState6;
            this.$clearOpen$delegate = mutableState7;
            this.$page$delegate = state;
            this.$bookmarks$delegate = state2;
            this.$tabs$delegate = state3;
            this.$searchEngines$delegate = state4;
            this.$registry$delegate = state5;
            this.$chat = pageChat;
            this.$find$delegate = state6;
            this.$place = host;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(UserBrowser userBrowser, Function1 function1, String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            String strSubmit = userBrowser.submit(input);
            if (strSubmit != null) {
                function1.invoke(strSubmit);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(UserBrowser userBrowser, Function1 function1, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            String strOpen = userBrowser.open(url);
            if (strOpen != null) {
                function1.invoke(strOpen);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(UserBrowser userBrowser, Function1 function1, FavoriteSite site) {
            Intrinsics.checkNotNullParameter(site, "site");
            String strOpenFavorite = userBrowser.openFavorite(site);
            if (strOpenFavorite != null) {
                function1.invoke(strOpenFavorite);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(UserBrowser userBrowser, Function1 function1, Function1 function2, FavoriteSite site) {
            Intrinsics.checkNotNullParameter(site, "site");
            userBrowser.getFavorites().remove(site.getHost());
            function1.invoke(UiTextKt.tr(R.string.browser_removed, ((SiteFace) function2.invoke(site.getHost())).getName()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9(Function1 function1) {
            function1.invoke(BrowserStartKt.getBROWSER_ADD_HINT());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12(UserBrowser userBrowser, Function1 function1, PageBookmark b) {
            Intrinsics.checkNotNullParameter(b, "b");
            String strOpen = userBrowser.open(b.getUrl());
            if (strOpen != null) {
                function1.invoke(strOpen);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$14(MutableState mutableState) {
            BrowserScreenKt.BrowserScreen$lambda$46(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$17$lambda$16(MutableState mutableState) {
            BrowserScreenKt.BrowserScreen$lambda$50(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$18(MutableState mutableState) {
            BrowserScreenKt.BrowserScreen$lambda$54(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$21$lambda$20(MutableState mutableState) {
            BrowserScreenKt.BrowserScreen$lambda$62(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$25$lambda$24(UserBrowser userBrowser, CustomSearchEngine it) {
            Intrinsics.checkNotNullParameter(it, "it");
            userBrowser.getSearchEngine().removeCustom(it.getId());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:135:0x0559  */
        /* JADX WARN: Code duplicated, block: B:139:0x0572  */
        /* JADX WARN: Code duplicated, block: B:144:0x059a  */
        /* JADX WARN: Code duplicated, block: B:149:0x05bd  */
        /* JADX WARN: Code duplicated, block: B:154:0x05e0  */
        /* JADX WARN: Code duplicated, block: B:158:0x0604  */
        /* JADX WARN: Code duplicated, block: B:162:0x061d  */
        /* JADX WARN: Code duplicated, block: B:164:0x0634  */
        /* JADX WARN: Code duplicated, block: B:167:0x068f  */
        /* JADX WARN: Code duplicated, block: B:170:0x069b  */
        /* JADX WARN: Code duplicated, block: B:171:0x069f  */
        /* JADX WARN: Code duplicated, block: B:176:0x06d2  */
        /* JADX WARN: Code duplicated, block: B:181:0x071b  */
        /* JADX WARN: Code duplicated, block: B:186:0x0756  */
        /* JADX WARN: Code duplicated, block: B:191:0x0785  */
        /* JADX WARN: Code duplicated, block: B:201:0x07d8  */
        /* JADX WARN: Code duplicated, block: B:206:0x0800  */
        /* JADX WARN: Code duplicated, block: B:211:0x0828  */
        /* JADX WARN: Code duplicated, block: B:216:0x0861  */
        /* JADX WARN: Code duplicated, block: B:221:0x0886  */
        /* JADX WARN: Code duplicated, block: B:224:0x08b5  */
        /* JADX WARN: Code duplicated, block: B:228:0x08c4  */
        /* JADX WARN: Code duplicated, block: B:234:0x08dd  */
        /* JADX WARN: Code duplicated, block: B:237:0x08e7  */
        /* JADX WARN: Code duplicated, block: B:242:0x0922  */
        /* JADX WARN: Code duplicated, block: B:243:0x092b  */
        /* JADX WARN: Code duplicated, block: B:248:0x0947  */
        /* JADX WARN: Code duplicated, block: B:253:0x0978  */
        /* JADX WARN: Code duplicated, block: B:258:0x09a1  */
        /* JADX WARN: Code duplicated, block: B:263:0x09dc  */
        /* JADX WARN: Code duplicated, block: B:268:0x0a16  */
        /* JADX WARN: Code duplicated, block: B:273:0x0a55  */
        /* JADX WARN: Code duplicated, block: B:278:0x0a8e  */
        /* JADX WARN: Code duplicated, block: B:283:0x0acd  */
        /* JADX WARN: Code duplicated, block: B:288:0x0af7  */
        /* JADX WARN: Code duplicated, block: B:293:0x0b20  */
        /* JADX WARN: Code duplicated, block: B:298:0x0b4b  */
        /* JADX WARN: Code duplicated, block: B:303:0x0b7a  */
        /* JADX WARN: Code duplicated, block: B:310:0x091e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:311:0x091b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:312:? A[LOOP:0: B:235:0x08e1->B:312:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v16, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r9v40 */
        public final void invoke(BoxScope PageBackground, Composer composer, int i) {
            int i2;
            SiteFace siteFaceInvoke;
            Context context;
            final Context context2;
            ?? r9;
            PageAskMode mode;
            int currentCompositeKeyHash;
            Function0<ComposeUiNode> constructor;
            Composer composerM3335constructorimpl;
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
            boolean zChanged;
            Object objRememberedValue;
            boolean zChangedInstance;
            Object objRememberedValue2;
            String url;
            boolean zChangedInstance2;
            Object objRememberedValue3;
            boolean zChangedInstance3;
            Object objRememberedValue4;
            boolean zChangedInstance4;
            Object objRememberedValue5;
            boolean zChangedInstance5;
            Object objRememberedValue6;
            boolean zChanged2;
            Object objRememberedValue7;
            final boolean z;
            List listBrowserScreen$lambda$32;
            Iterator it;
            SiteFace siteFace;
            final boolean z2;
            SiteFace siteFaceInvoke2;
            Object obj;
            boolean zChangedInstance6;
            Object objRememberedValue8;
            Object obj2;
            boolean zChangedInstance7;
            Object objRememberedValue9;
            boolean zChanged3;
            final MutableState<Boolean> mutableState;
            Object objRememberedValue10;
            boolean zChangedInstance8;
            final Context context3;
            final Function1<String, Unit> function1;
            Object objRememberedValue11;
            boolean zChangedInstance9;
            final Context context4;
            final Function1<String, Unit> function2;
            Object objRememberedValue12;
            boolean zChanged4;
            final UserBrowser userBrowser;
            final Function1<String, Unit> function3;
            Object objRememberedValue13;
            boolean zChangedInstance10;
            final UserBrowser userBrowser2;
            final Function1<String, Unit> function4;
            Object objRememberedValue14;
            boolean zChanged5;
            final UserBrowser userBrowser3;
            final Function1<String, Unit> function5;
            Object objRememberedValue15;
            boolean zChanged6;
            final MutableState<Boolean> mutableState2;
            Object objRememberedValue16;
            boolean zChanged7;
            final MutableState<Boolean> mutableState3;
            Object objRememberedValue17;
            boolean zChanged8;
            final MutableState<Boolean> mutableState4;
            Object objRememberedValue18;
            boolean zChanged9;
            final MutableState<Boolean> mutableState5;
            Object objRememberedValue19;
            boolean zChangedInstance11;
            Object objRememberedValue20;
            boolean zChangedInstance12;
            Object objRememberedValue21;
            boolean zChangedInstance13;
            Object objRememberedValue22;
            boolean zChangedInstance14;
            Object objRememberedValue23;
            boolean zChangedInstance15;
            Object objRememberedValue24;
            Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(977759024, i, -1, "com.wangzan101.mika.browser.ui.BrowserScreen.<anonymous> (BrowserScreen.kt:185)");
            }
            final BrowserPage browserPageBrowserScreen$lambda$23 = BrowserScreenKt.BrowserScreen$lambda$23(this.$page$delegate);
            if (browserPageBrowserScreen$lambda$23 == null) {
                composer.startReplaceGroup(-49028516);
                Unit unit = Unit.INSTANCE;
                composer.startReplaceGroup(5004770);
                boolean zChanged10 = composer.changed(this.$moreOpen$delegate);
                MutableState<Boolean> mutableState6 = this.$moreOpen$delegate;
                Object objRememberedValue25 = composer.rememberedValue();
                if (zChanged10 || objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue25 = (Function2) new BrowserScreenKt$BrowserScreen$7$1$1(mutableState6, null);
                    composer.updateRememberedValue(objRememberedValue25);
                }
                composer.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue25, composer, 6);
                List<FavoriteSite> list = this.$favorites;
                List<RecentItem> list2 = this.$recent;
                Function1<String, SiteFace> function6 = this.$face;
                Function0<Unit> function0 = this.$onBack;
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance16 = composer.changedInstance(this.$browser) | composer.changed(this.$toast);
                final UserBrowser userBrowser4 = this.$browser;
                final Function1<String, Unit> function7 = this.$toast;
                Object objRememberedValue26 = composer.rememberedValue();
                if (zChangedInstance16 || objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue26 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$2$lambda$1(userBrowser4, function7, (String) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue26);
                }
                Function1 function8 = (Function1) objRememberedValue26;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance17 = composer.changedInstance(this.$browser) | composer.changed(this.$toast);
                final UserBrowser userBrowser5 = this.$browser;
                final Function1<String, Unit> function9 = this.$toast;
                Object objRememberedValue27 = composer.rememberedValue();
                if (zChangedInstance17 || objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue27 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$4$lambda$3(userBrowser5, function9, (String) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue27);
                }
                Function1 function10 = (Function1) objRememberedValue27;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance18 = composer.changedInstance(this.$browser) | composer.changed(this.$toast);
                final UserBrowser userBrowser6 = this.$browser;
                final Function1<String, Unit> function11 = this.$toast;
                Object objRememberedValue28 = composer.rememberedValue();
                if (zChangedInstance18 || objRememberedValue28 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue28 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$6$lambda$5(userBrowser6, function11, (FavoriteSite) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue28);
                }
                Function1 function12 = (Function1) objRememberedValue28;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance19 = composer.changedInstance(this.$browser) | composer.changed(this.$toast) | composer.changed(this.$face);
                final UserBrowser userBrowser7 = this.$browser;
                final Function1<String, Unit> function13 = this.$toast;
                final Function1<String, SiteFace> function14 = this.$face;
                Object objRememberedValue29 = composer.rememberedValue();
                if (zChangedInstance19 || objRememberedValue29 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue29 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$8$lambda$7(userBrowser7, function13, function14, (FavoriteSite) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue29);
                }
                Function1 function15 = (Function1) objRememberedValue29;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged11 = composer.changed(this.$toast);
                final Function1<String, Unit> function16 = this.$toast;
                Object objRememberedValue30 = composer.rememberedValue();
                if (zChanged11 || objRememberedValue30 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$10$lambda$9(function16);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue30);
                }
                Function0 function17 = (Function0) objRememberedValue30;
                composer.endReplaceGroup();
                Object recent = this.$browser.getRecent();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance20 = composer.changedInstance(recent);
                Object objRememberedValue31 = composer.rememberedValue();
                if (zChangedInstance20 || objRememberedValue31 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue31 = (KFunction) new BrowserScreenKt$BrowserScreen$7$7$1(recent);
                    composer.updateRememberedValue(objRememberedValue31);
                }
                composer.endReplaceGroup();
                Function0 function18 = (Function0) ((KFunction) objRememberedValue31);
                List listBrowserScreen$lambda$33 = BrowserScreenKt.BrowserScreen$lambda$32(this.$bookmarks$delegate);
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance21 = composer.changedInstance(this.$browser) | composer.changed(this.$toast);
                final UserBrowser userBrowser8 = this.$browser;
                final Function1<String, Unit> function19 = this.$toast;
                Object objRememberedValue32 = composer.rememberedValue();
                if (zChangedInstance21 || objRememberedValue32 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue32 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$13$lambda$12(userBrowser8, function19, (PageBookmark) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue32);
                }
                Function1 function20 = (Function1) objRememberedValue32;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged12 = composer.changed(this.$bookmarksOpen$delegate);
                final MutableState<Boolean> mutableState7 = this.$bookmarksOpen$delegate;
                Object objRememberedValue33 = composer.rememberedValue();
                if (zChanged12 || objRememberedValue33 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue33 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$15$lambda$14(mutableState7);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue33);
                }
                Function0 function21 = (Function0) objRememberedValue33;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged13 = composer.changed(this.$downloadsOpen$delegate);
                final MutableState<Boolean> mutableState8 = this.$downloadsOpen$delegate;
                Object objRememberedValue34 = composer.rememberedValue();
                if (zChanged13 || objRememberedValue34 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue34 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$17$lambda$16(mutableState8);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue34);
                }
                Function0 function22 = (Function0) objRememberedValue34;
                composer.endReplaceGroup();
                int size = BrowserScreenKt.BrowserScreen$lambda$34(this.$tabs$delegate).size();
                composer.startReplaceGroup(5004770);
                boolean zChanged14 = composer.changed(this.$menuOpen$delegate);
                final MutableState<Boolean> mutableState9 = this.$menuOpen$delegate;
                Object objRememberedValue35 = composer.rememberedValue();
                if (zChanged14 || objRememberedValue35 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$19$lambda$18(mutableState9);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue35);
                }
                Function0 function23 = (Function0) objRememberedValue35;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged15 = composer.changed(this.$historyOpen$delegate);
                final MutableState<Boolean> mutableState10 = this.$historyOpen$delegate;
                Object objRememberedValue36 = composer.rememberedValue();
                if (zChanged15 || objRememberedValue36 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue36 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$21$lambda$20(mutableState10);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue36);
                }
                Function0 function24 = (Function0) objRememberedValue36;
                composer.endReplaceGroup();
                SearchEngineSpec selected = BrowserScreenKt.BrowserScreen$lambda$37(this.$searchEngines$delegate).getSelected();
                List<CustomSearchEngine> custom = BrowserScreenKt.BrowserScreen$lambda$37(this.$searchEngines$delegate).getCustom();
                Object searchEngine = this.$browser.getSearchEngine();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance22 = composer.changedInstance(searchEngine);
                Object objRememberedValue37 = composer.rememberedValue();
                if (zChangedInstance22 || objRememberedValue37 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue37 = (KFunction) new BrowserScreenKt$BrowserScreen$7$13$1(searchEngine);
                    composer.updateRememberedValue(objRememberedValue37);
                }
                composer.endReplaceGroup();
                Function1 function25 = (Function1) ((KFunction) objRememberedValue37);
                Object searchEngine2 = this.$browser.getSearchEngine();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance23 = composer.changedInstance(searchEngine2);
                Object objRememberedValue38 = composer.rememberedValue();
                if (zChangedInstance23 || objRememberedValue38 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue38 = (KFunction) new BrowserScreenKt$BrowserScreen$7$14$1(searchEngine2);
                    composer.updateRememberedValue(objRememberedValue38);
                }
                composer.endReplaceGroup();
                Function1 function26 = (Function1) ((KFunction) objRememberedValue38);
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance24 = composer.changedInstance(this.$browser);
                final UserBrowser userBrowser9 = this.$browser;
                Object objRememberedValue39 = composer.rememberedValue();
                if (zChangedInstance24 || objRememberedValue39 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue39 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$25$lambda$24(userBrowser9, (CustomSearchEngine) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue39);
                }
                composer.endReplaceGroup();
                BrowserStartKt.BrowserStart(list, list2, function6, function0, function8, function10, function12, function15, function17, function18, listBrowserScreen$lambda$33, function20, function21, function22, size, function23, function24, selected, custom, function25, function26, (Function1) objRememberedValue39, 0L, composer, 0, 0, 0, 4194304);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-47534843);
                final String strHost = WebUrlPolicy.INSTANCE.host(browserPageBrowserScreen$lambda$23.getUrl());
                boolean z3 = (browserPageBrowserScreen$lambda$23.getLoginFor() == null || BrowserFavorites.INSTANCE.loggedIn(BrowserScreenKt.BrowserScreen$lambda$29(this.$registry$delegate), browserPageBrowserScreen$lambda$23.getLoginFor())) ? false : true;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Function1<String, SiteFace> function27 = this.$face;
                final UserBrowser userBrowser10 = this.$browser;
                final Function1<String, Unit> function28 = this.$toast;
                final PageChat pageChat = this.$chat;
                Context context5 = this.$context;
                final MutableState<Boolean> mutableState11 = this.$moreOpen$delegate;
                State<SearchEngineChoices> state = this.$searchEngines$delegate;
                State<FindState> state2 = this.$find$delegate;
                final PageHosts.Host<ViewGroup, Context> host = this.$place;
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                if (strHost != null) {
                    siteFaceInvoke = function27.invoke(strHost);
                    i2 = 5004770;
                } else {
                    i2 = 5004770;
                    siteFaceInvoke = null;
                }
                composer.startReplaceGroup(i2);
                boolean zChangedInstance25 = composer.changedInstance(userBrowser10);
                Object objRememberedValue40 = composer.rememberedValue();
                if (zChangedInstance25 || objRememberedValue40 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue40 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$1$1(userBrowser10);
                    composer.updateRememberedValue(objRememberedValue40);
                }
                composer.endReplaceGroup();
                Function0 function29 = (Function0) ((KFunction) objRememberedValue40);
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance26 = composer.changedInstance(userBrowser10) | composer.changed(function28);
                Object objRememberedValue41 = composer.rememberedValue();
                if (zChangedInstance26 || objRememberedValue41 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue41 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$28$lambda$27(userBrowser10, function28, (String) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue41);
                }
                Function1 function30 = (Function1) objRememberedValue41;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance27 = composer.changedInstance(userBrowser10);
                Object objRememberedValue42 = composer.rememberedValue();
                if (zChangedInstance27 || objRememberedValue42 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue42 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$3$1(userBrowser10);
                    composer.updateRememberedValue(objRememberedValue42);
                }
                composer.endReplaceGroup();
                Function0 function31 = (Function0) ((KFunction) objRememberedValue42);
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance28 = composer.changedInstance(userBrowser10);
                Object objRememberedValue43 = composer.rememberedValue();
                if (zChangedInstance28) {
                    context = context5;
                } else {
                    context = context5;
                    if (objRememberedValue43 == Composer.INSTANCE.getEmpty()) {
                    }
                    composer.endReplaceGroup();
                    context2 = context;
                    BrowserPagePartsKt.BrowserPageBar(browserPageBrowserScreen$lambda$23, siteFaceInvoke, function29, function30, function31, (Function0) ((KFunction) objRememberedValue43), BrowserScreenKt.BrowserScreen$lambda$37(state).getAll(), composer, 0, 0);
                    composer.startReplaceGroup(-1972314039);
                    if (BrowserScreenKt.BrowserScreen$lambda$35(state2).getActive()) {
                        FindState findStateBrowserScreen$lambda$35 = BrowserScreenKt.BrowserScreen$lambda$35(state2);
                        composer.startReplaceGroup(5004770);
                        zChangedInstance12 = composer.changedInstance(userBrowser10);
                        objRememberedValue21 = composer.rememberedValue();
                        if (zChangedInstance12 || objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue21 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$5$1(userBrowser10);
                            composer.updateRememberedValue(objRememberedValue21);
                        }
                        composer.endReplaceGroup();
                        Function1 function32 = (Function1) ((KFunction) objRememberedValue21);
                        composer.startReplaceGroup(5004770);
                        zChangedInstance13 = composer.changedInstance(userBrowser10);
                        objRememberedValue22 = composer.rememberedValue();
                        if (zChangedInstance13 || objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue22 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$33$lambda$32(userBrowser10);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue22);
                        }
                        Function0 function33 = (Function0) objRememberedValue22;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(5004770);
                        zChangedInstance14 = composer.changedInstance(userBrowser10);
                        objRememberedValue23 = composer.rememberedValue();
                        if (zChangedInstance14 || objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue23 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$35$lambda$34(userBrowser10);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue23);
                        }
                        Function0 function34 = (Function0) objRememberedValue23;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(5004770);
                        zChangedInstance15 = composer.changedInstance(userBrowser10);
                        objRememberedValue24 = composer.rememberedValue();
                        if (zChangedInstance15 || objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue24 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$8$1(userBrowser10);
                            composer.updateRememberedValue(objRememberedValue24);
                        }
                        composer.endReplaceGroup();
                        BrowserPowerSheetsKt.BrowserFindBar(findStateBrowserScreen$lambda$35, function32, function33, function34, (Function0) ((KFunction) objRememberedValue24), composer, 0);
                    }
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1972304889);
                    if (z3) {
                        boolean desktop = browserPageBrowserScreen$lambda$23.getDesktop();
                        composer.startReplaceGroup(5004770);
                        zChangedInstance11 = composer.changedInstance(userBrowser10);
                        objRememberedValue20 = composer.rememberedValue();
                        if (zChangedInstance11 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue20 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$9$1(userBrowser10);
                            composer.updateRememberedValue(objRememberedValue20);
                        }
                        composer.endReplaceGroup();
                        r9 = 0;
                        BrowserPagePartsKt.LoginBanner(desktop, (Function0) ((KFunction) objRememberedValue20), composer, 0);
                    } else {
                        r9 = 0;
                    }
                    composer.endReplaceGroup();
                    mode = pageChat.getMode();
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r9);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, r9);
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor);
                    } else {
                        composer.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    composer.startReplaceGroup(-1746271574);
                    zChanged = composer.changed(pageChat) | composer.changedInstance(userBrowser10) | composer.changedInstance(host);
                    objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$46$lambda$42$lambda$41(pageChat, userBrowser10, host, (Context) obj3);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    Function1 function35 = (Function1) objRememberedValue;
                    composer.endReplaceGroup();
                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "browser-page");
                    composer.startReplaceGroup(-1633490746);
                    zChangedInstance = composer.changedInstance(userBrowser10) | composer.changedInstance(host);
                    objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$46$lambda$44$lambda$43(userBrowser10, host, (PageFrame) obj3);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    AndroidView_androidKt.AndroidView(function35, modifierTestTag, null, (Function1) objRememberedValue2, null, composer, 48, 20);
                    if (strHost != null || (url = function27.invoke(strHost).getName()) == null) {
                        url = browserPageBrowserScreen$lambda$23.getUrl();
                    }
                    BrowserPageAskKt.PageAskOverlay(boxScopeInstance, pageChat, url, browserPageBrowserScreen$lambda$23.getTitle(), composer, 6);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.startReplaceGroup(-1972271152);
                    if (mode == PageAskMode.Bar && browserPageBrowserScreen$lambda$23.getLoginFor() == null) {
                        BrowserPageAskKt.PageAskBar(pageChat, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), composer, r9, r9);
                    }
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    zChangedInstance2 = composer.changedInstance(userBrowser10);
                    objRememberedValue3 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$11$1(userBrowser10);
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    composer.endReplaceGroup();
                    Function0 function36 = (Function0) ((KFunction) objRememberedValue3);
                    composer.startReplaceGroup(5004770);
                    zChangedInstance3 = composer.changedInstance(userBrowser10);
                    objRememberedValue4 = composer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$12$1(userBrowser10);
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    composer.endReplaceGroup();
                    Function0 function37 = (Function0) ((KFunction) objRememberedValue4);
                    composer.startReplaceGroup(5004770);
                    zChangedInstance4 = composer.changedInstance(userBrowser10);
                    objRememberedValue5 = composer.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$13$1(userBrowser10);
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    composer.endReplaceGroup();
                    Function0 function38 = (Function0) ((KFunction) objRememberedValue5);
                    composer.startReplaceGroup(-1746271574);
                    zChangedInstance5 = composer.changedInstance(context2) | composer.changed(browserPageBrowserScreen$lambda$23) | composer.changed(function28);
                    objRememberedValue6 = composer.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$51$lambda$50(context2, browserPageBrowserScreen$lambda$23, function28);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue6);
                    }
                    Function0 function39 = (Function0) objRememberedValue6;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    zChanged2 = composer.changed(mutableState11);
                    objRememberedValue7 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$53$lambda$52(mutableState11);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue7);
                    }
                    composer.endReplaceGroup();
                    BrowserPagePartsKt.BrowserToolbar(browserPageBrowserScreen$lambda$23, function36, function37, function38, function39, (Function0) objRememberedValue7, composer, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (BrowserScreenKt.BrowserScreen$lambda$41(this.$moreOpen$delegate)) {
                        if (strHost == null && BrowserFavorites.INSTANCE.contains(this.$favorites, strHost)) {
                            z = 1;
                        } else {
                            z = r9;
                        }
                        listBrowserScreen$lambda$32 = BrowserScreenKt.BrowserScreen$lambda$32(this.$bookmarks$delegate);
                        if (!(listBrowserScreen$lambda$32 instanceof Collection) || !listBrowserScreen$lambda$32.isEmpty()) {
                            it = listBrowserScreen$lambda$32.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    siteFace = null;
                                    z2 = r9;
                                    break;
                                } else {
                                    siteFace = null;
                                    if (Intrinsics.areEqual(StringsKt.substringBefore$default(StringsKt.trim((CharSequence) ((PageBookmark) it.next()).getUrl()).toString(), '#', (String) null, 2, (Object) null), StringsKt.substringBefore$default(StringsKt.trim((CharSequence) browserPageBrowserScreen$lambda$23.getUrl()).toString(), '#', (String) null, 2, (Object) null))) {
                                        z2 = 1;
                                        break;
                                    }
                                }
                            }
                        } else {
                            z2 = r9;
                            siteFace = null;
                        }
                        if (strHost != null) {
                            siteFaceInvoke2 = this.$face.invoke(strHost);
                        } else {
                            siteFaceInvoke2 = siteFace;
                        }
                        boolean desktop2 = browserPageBrowserScreen$lambda$23.getDesktop();
                        obj = this.$browser;
                        composer.startReplaceGroup(5004770);
                        zChangedInstance6 = composer.changedInstance(obj);
                        objRememberedValue8 = composer.rememberedValue();
                        if (zChangedInstance6 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = (KFunction) new BrowserScreenKt$BrowserScreen$7$17$1(obj);
                            composer.updateRememberedValue(objRememberedValue8);
                        }
                        KFunction kFunction = (KFunction) objRememberedValue8;
                        composer.endReplaceGroup();
                        int size2 = BrowserScreenKt.BrowserScreen$lambda$34(this.$tabs$delegate).size();
                        obj2 = this.$browser;
                        composer.startReplaceGroup(5004770);
                        zChangedInstance7 = composer.changedInstance(obj2);
                        objRememberedValue9 = composer.rememberedValue();
                        if (zChangedInstance7 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = (KFunction) new BrowserScreenKt$BrowserScreen$7$18$1(obj2);
                            composer.updateRememberedValue(objRememberedValue9);
                        }
                        KFunction kFunction2 = (KFunction) objRememberedValue9;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(5004770);
                        zChanged3 = composer.changed(this.$moreOpen$delegate);
                        mutableState = this.$moreOpen$delegate;
                        objRememberedValue10 = composer.rememberedValue();
                        if (zChanged3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda29
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$59$lambda$58(mutableState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue10);
                        }
                        Function0 function40 = (Function0) objRememberedValue10;
                        composer.endReplaceGroup();
                        Function0 function41 = (Function0) kFunction;
                        composer.startReplaceGroup(-1746271574);
                        zChangedInstance8 = composer.changedInstance(this.$context) | composer.changed(browserPageBrowserScreen$lambda$23) | composer.changed(this.$toast);
                        context3 = this.$context;
                        function1 = this.$toast;
                        objRememberedValue11 = composer.rememberedValue();
                        if (zChangedInstance8 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$62$lambda$61(context3, browserPageBrowserScreen$lambda$23, function1);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue11);
                        }
                        Function0 function42 = (Function0) objRememberedValue11;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1746271574);
                        zChangedInstance9 = composer.changedInstance(this.$context) | composer.changed(browserPageBrowserScreen$lambda$23) | composer.changed(this.$toast);
                        context4 = this.$context;
                        function2 = this.$toast;
                        objRememberedValue12 = composer.rememberedValue();
                        if (zChangedInstance9 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$64$lambda$63(context4, browserPageBrowserScreen$lambda$23, function2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue12);
                        }
                        Function0 function43 = (Function0) objRememberedValue12;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1224400529);
                        zChanged4 = composer.changed(strHost) | composer.changed(z) | composer.changedInstance(this.$browser) | composer.changed(this.$toast);
                        userBrowser = this.$browser;
                        function3 = this.$toast;
                        objRememberedValue13 = composer.rememberedValue();
                        if (zChanged4 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$66$lambda$65(strHost, z, userBrowser, function3);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue13);
                        }
                        Function0 function44 = (Function0) objRememberedValue13;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1746271574);
                        zChangedInstance10 = composer.changedInstance(this.$browser) | composer.changed(browserPageBrowserScreen$lambda$23) | composer.changed(this.$toast);
                        userBrowser2 = this.$browser;
                        function4 = this.$toast;
                        objRememberedValue14 = composer.rememberedValue();
                        if (zChangedInstance10 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$68$lambda$67(userBrowser2, browserPageBrowserScreen$lambda$23, function4);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue14);
                        }
                        Function0 function45 = (Function0) objRememberedValue14;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1224400529);
                        zChanged5 = composer.changed(z2) | composer.changedInstance(this.$browser) | composer.changed(browserPageBrowserScreen$lambda$23) | composer.changed(this.$toast);
                        userBrowser3 = this.$browser;
                        function5 = this.$toast;
                        objRememberedValue15 = composer.rememberedValue();
                        if (zChanged5 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$70$lambda$69(z2, userBrowser3, browserPageBrowserScreen$lambda$23, function5);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue15);
                        }
                        Function0 function46 = (Function0) objRememberedValue15;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(5004770);
                        zChanged6 = composer.changed(this.$downloadsOpen$delegate);
                        mutableState2 = this.$downloadsOpen$delegate;
                        objRememberedValue16 = composer.rememberedValue();
                        if (zChanged6 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$72$lambda$71(mutableState2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue16);
                        }
                        Function0 function47 = (Function0) objRememberedValue16;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(5004770);
                        zChanged7 = composer.changed(this.$tabsOpen$delegate);
                        mutableState3 = this.$tabsOpen$delegate;
                        objRememberedValue17 = composer.rememberedValue();
                        if (zChanged7 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$74$lambda$73(mutableState3);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue17);
                        }
                        Function0 function48 = (Function0) objRememberedValue17;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(5004770);
                        zChanged8 = composer.changed(this.$historyOpen$delegate);
                        mutableState4 = this.$historyOpen$delegate;
                        objRememberedValue18 = composer.rememberedValue();
                        if (zChanged8 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$76$lambda$75(mutableState4);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue18);
                        }
                        Function0 function49 = (Function0) objRememberedValue18;
                        composer.endReplaceGroup();
                        Function0 function50 = (Function0) kFunction2;
                        composer.startReplaceGroup(5004770);
                        zChanged9 = composer.changed(this.$clearOpen$delegate);
                        mutableState5 = this.$clearOpen$delegate;
                        objRememberedValue19 = composer.rememberedValue();
                        if (zChanged9 || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$78$lambda$77(mutableState5);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue19);
                        }
                        composer.endReplaceGroup();
                        BrowserPagePartsKt.BrowserMoreSheet(siteFaceInvoke2, strHost, z, desktop2, function40, function41, function42, function43, function44, function45, z2, function46, function47, function48, size2, function49, function50, (Function0) objRememberedValue19, composer, 0, 0, 0);
                    }
                    composer.endReplaceGroup();
                }
                objRememberedValue43 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$4$1(userBrowser10);
                composer.updateRememberedValue(objRememberedValue43);
                composer.endReplaceGroup();
                context2 = context;
                BrowserPagePartsKt.BrowserPageBar(browserPageBrowserScreen$lambda$23, siteFaceInvoke, function29, function30, function31, (Function0) ((KFunction) objRememberedValue43), BrowserScreenKt.BrowserScreen$lambda$37(state).getAll(), composer, 0, 0);
                composer.startReplaceGroup(-1972314039);
                if (BrowserScreenKt.BrowserScreen$lambda$35(state2).getActive()) {
                    FindState findStateBrowserScreen$lambda$36 = BrowserScreenKt.BrowserScreen$lambda$35(state2);
                    composer.startReplaceGroup(5004770);
                    zChangedInstance12 = composer.changedInstance(userBrowser10);
                    objRememberedValue21 = composer.rememberedValue();
                    if (zChangedInstance12) {
                        objRememberedValue21 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$5$1(userBrowser10);
                        composer.updateRememberedValue(objRememberedValue21);
                    } else {
                        objRememberedValue21 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$5$1(userBrowser10);
                        composer.updateRememberedValue(objRememberedValue21);
                    }
                    composer.endReplaceGroup();
                    Function1 function310 = (Function1) ((KFunction) objRememberedValue21);
                    composer.startReplaceGroup(5004770);
                    zChangedInstance13 = composer.changedInstance(userBrowser10);
                    objRememberedValue22 = composer.rememberedValue();
                    if (zChangedInstance13) {
                        objRememberedValue22 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$33$lambda$32(userBrowser10);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue22);
                    } else {
                        objRememberedValue22 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$33$lambda$32(userBrowser10);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue22);
                    }
                    Function0 function311 = (Function0) objRememberedValue22;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    zChangedInstance14 = composer.changedInstance(userBrowser10);
                    objRememberedValue23 = composer.rememberedValue();
                    if (zChangedInstance14) {
                        objRememberedValue23 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$35$lambda$34(userBrowser10);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue23);
                    } else {
                        objRememberedValue23 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$35$lambda$34(userBrowser10);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue23);
                    }
                    Function0 function312 = (Function0) objRememberedValue23;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    zChangedInstance15 = composer.changedInstance(userBrowser10);
                    objRememberedValue24 = composer.rememberedValue();
                    if (zChangedInstance15) {
                        objRememberedValue24 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$8$1(userBrowser10);
                        composer.updateRememberedValue(objRememberedValue24);
                    } else {
                        objRememberedValue24 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$8$1(userBrowser10);
                        composer.updateRememberedValue(objRememberedValue24);
                    }
                    composer.endReplaceGroup();
                    BrowserPowerSheetsKt.BrowserFindBar(findStateBrowserScreen$lambda$36, function310, function311, function312, (Function0) ((KFunction) objRememberedValue24), composer, 0);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1972304889);
                if (z3) {
                    boolean desktop3 = browserPageBrowserScreen$lambda$23.getDesktop();
                    composer.startReplaceGroup(5004770);
                    zChangedInstance11 = composer.changedInstance(userBrowser10);
                    objRememberedValue20 = composer.rememberedValue();
                    if (zChangedInstance11) {
                        objRememberedValue20 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$9$1(userBrowser10);
                        composer.updateRememberedValue(objRememberedValue20);
                    } else {
                        objRememberedValue20 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$9$1(userBrowser10);
                        composer.updateRememberedValue(objRememberedValue20);
                    }
                    composer.endReplaceGroup();
                    r9 = 0;
                    BrowserPagePartsKt.LoginBanner(desktop3, (Function0) ((KFunction) objRememberedValue20), composer, 0);
                } else {
                    r9 = 0;
                }
                composer.endReplaceGroup();
                mode = pageChat.getMode();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r9);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, r9);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                composer.startReplaceGroup(-1746271574);
                zChanged = composer.changed(pageChat) | composer.changedInstance(userBrowser10) | composer.changedInstance(host);
                objRememberedValue = composer.rememberedValue();
                if (zChanged) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$46$lambda$42$lambda$41(pageChat, userBrowser10, host, (Context) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$46$lambda$42$lambda$41(pageChat, userBrowser10, host, (Context) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function313 = (Function1) objRememberedValue;
                composer.endReplaceGroup();
                Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "browser-page");
                composer.startReplaceGroup(-1633490746);
                zChangedInstance = composer.changedInstance(userBrowser10) | composer.changedInstance(host);
                objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$46$lambda$44$lambda$43(userBrowser10, host, (PageFrame) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$46$lambda$44$lambda$43(userBrowser10, host, (PageFrame) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                AndroidView_androidKt.AndroidView(function313, modifierTestTag2, null, (Function1) objRememberedValue2, null, composer, 48, 20);
                if (strHost != null) {
                    url = browserPageBrowserScreen$lambda$23.getUrl();
                } else {
                    url = browserPageBrowserScreen$lambda$23.getUrl();
                }
                BrowserPageAskKt.PageAskOverlay(boxScopeInstance2, pageChat, url, browserPageBrowserScreen$lambda$23.getTitle(), composer, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.startReplaceGroup(-1972271152);
                if (mode == PageAskMode.Bar) {
                    BrowserPageAskKt.PageAskBar(pageChat, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), composer, r9, r9);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                zChangedInstance2 = composer.changedInstance(userBrowser10);
                objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue3 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$11$1(userBrowser10);
                    composer.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$11$1(userBrowser10);
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                Function0 function314 = (Function0) ((KFunction) objRememberedValue3);
                composer.startReplaceGroup(5004770);
                zChangedInstance3 = composer.changedInstance(userBrowser10);
                objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3) {
                    objRememberedValue4 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$12$1(userBrowser10);
                    composer.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$12$1(userBrowser10);
                    composer.updateRememberedValue(objRememberedValue4);
                }
                composer.endReplaceGroup();
                Function0 function315 = (Function0) ((KFunction) objRememberedValue4);
                composer.startReplaceGroup(5004770);
                zChangedInstance4 = composer.changedInstance(userBrowser10);
                objRememberedValue5 = composer.rememberedValue();
                if (zChangedInstance4) {
                    objRememberedValue5 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$13$1(userBrowser10);
                    composer.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = (KFunction) new BrowserScreenKt$BrowserScreen$7$16$13$1(userBrowser10);
                    composer.updateRememberedValue(objRememberedValue5);
                }
                composer.endReplaceGroup();
                Function0 function316 = (Function0) ((KFunction) objRememberedValue5);
                composer.startReplaceGroup(-1746271574);
                zChangedInstance5 = composer.changedInstance(context2) | composer.changed(browserPageBrowserScreen$lambda$23) | composer.changed(function28);
                objRememberedValue6 = composer.rememberedValue();
                if (zChangedInstance5) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$51$lambda$50(context2, browserPageBrowserScreen$lambda$23, function28);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$51$lambda$50(context2, browserPageBrowserScreen$lambda$23, function28);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                Function0 function317 = (Function0) objRememberedValue6;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                zChanged2 = composer.changed(mutableState11);
                objRememberedValue7 = composer.rememberedValue();
                if (zChanged2) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$53$lambda$52(mutableState11);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                } else {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$53$lambda$52(mutableState11);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                composer.endReplaceGroup();
                BrowserPagePartsKt.BrowserToolbar(browserPageBrowserScreen$lambda$23, function314, function315, function316, function317, (Function0) objRememberedValue7, composer, 0);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (BrowserScreenKt.BrowserScreen$lambda$41(this.$moreOpen$delegate)) {
                    if (strHost == null) {
                        z = r9;
                    } else {
                        z = r9;
                    }
                    listBrowserScreen$lambda$32 = BrowserScreenKt.BrowserScreen$lambda$32(this.$bookmarks$delegate);
                    if (!(listBrowserScreen$lambda$32 instanceof Collection)) {
                        it = listBrowserScreen$lambda$32.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                siteFace = null;
                                z2 = r9;
                                break;
                            } else {
                                siteFace = null;
                                if (Intrinsics.areEqual(StringsKt.substringBefore$default(StringsKt.trim((CharSequence) ((PageBookmark) it.next()).getUrl()).toString(), '#', (String) null, 2, (Object) null), StringsKt.substringBefore$default(StringsKt.trim((CharSequence) browserPageBrowserScreen$lambda$23.getUrl()).toString(), '#', (String) null, 2, (Object) null))) {
                                    z2 = 1;
                                    break;
                                }
                            }
                        }
                    } else {
                        it = listBrowserScreen$lambda$32.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                siteFace = null;
                                z2 = r9;
                                break;
                            } else {
                                siteFace = null;
                                if (Intrinsics.areEqual(StringsKt.substringBefore$default(StringsKt.trim((CharSequence) ((PageBookmark) it.next()).getUrl()).toString(), '#', (String) null, 2, (Object) null), StringsKt.substringBefore$default(StringsKt.trim((CharSequence) browserPageBrowserScreen$lambda$23.getUrl()).toString(), '#', (String) null, 2, (Object) null))) {
                                    z2 = 1;
                                    break;
                                }
                            }
                        }
                    }
                    if (strHost != null) {
                        siteFaceInvoke2 = this.$face.invoke(strHost);
                    } else {
                        siteFaceInvoke2 = siteFace;
                    }
                    boolean desktop4 = browserPageBrowserScreen$lambda$23.getDesktop();
                    obj = this.$browser;
                    composer.startReplaceGroup(5004770);
                    zChangedInstance6 = composer.changedInstance(obj);
                    objRememberedValue8 = composer.rememberedValue();
                    if (zChangedInstance6) {
                        objRememberedValue8 = (KFunction) new BrowserScreenKt$BrowserScreen$7$17$1(obj);
                        composer.updateRememberedValue(objRememberedValue8);
                    } else {
                        objRememberedValue8 = (KFunction) new BrowserScreenKt$BrowserScreen$7$17$1(obj);
                        composer.updateRememberedValue(objRememberedValue8);
                    }
                    KFunction kFunction3 = (KFunction) objRememberedValue8;
                    composer.endReplaceGroup();
                    int size3 = BrowserScreenKt.BrowserScreen$lambda$34(this.$tabs$delegate).size();
                    obj2 = this.$browser;
                    composer.startReplaceGroup(5004770);
                    zChangedInstance7 = composer.changedInstance(obj2);
                    objRememberedValue9 = composer.rememberedValue();
                    if (zChangedInstance7) {
                        objRememberedValue9 = (KFunction) new BrowserScreenKt$BrowserScreen$7$18$1(obj2);
                        composer.updateRememberedValue(objRememberedValue9);
                    } else {
                        objRememberedValue9 = (KFunction) new BrowserScreenKt$BrowserScreen$7$18$1(obj2);
                        composer.updateRememberedValue(objRememberedValue9);
                    }
                    KFunction kFunction4 = (KFunction) objRememberedValue9;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    zChanged3 = composer.changed(this.$moreOpen$delegate);
                    mutableState = this.$moreOpen$delegate;
                    objRememberedValue10 = composer.rememberedValue();
                    if (zChanged3) {
                        objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$59$lambda$58(mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$59$lambda$58(mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue10);
                    }
                    Function0 function410 = (Function0) objRememberedValue10;
                    composer.endReplaceGroup();
                    Function0 function411 = (Function0) kFunction3;
                    composer.startReplaceGroup(-1746271574);
                    zChangedInstance8 = composer.changedInstance(this.$context) | composer.changed(browserPageBrowserScreen$lambda$23) | composer.changed(this.$toast);
                    context3 = this.$context;
                    function1 = this.$toast;
                    objRememberedValue11 = composer.rememberedValue();
                    if (zChangedInstance8) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$62$lambda$61(context3, browserPageBrowserScreen$lambda$23, function1);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue11);
                    } else {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$62$lambda$61(context3, browserPageBrowserScreen$lambda$23, function1);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue11);
                    }
                    Function0 function412 = (Function0) objRememberedValue11;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1746271574);
                    zChangedInstance9 = composer.changedInstance(this.$context) | composer.changed(browserPageBrowserScreen$lambda$23) | composer.changed(this.$toast);
                    context4 = this.$context;
                    function2 = this.$toast;
                    objRememberedValue12 = composer.rememberedValue();
                    if (zChangedInstance9) {
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$64$lambda$63(context4, browserPageBrowserScreen$lambda$23, function2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue12);
                    } else {
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$64$lambda$63(context4, browserPageBrowserScreen$lambda$23, function2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue12);
                    }
                    Function0 function413 = (Function0) objRememberedValue12;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1224400529);
                    zChanged4 = composer.changed(strHost) | composer.changed(z) | composer.changedInstance(this.$browser) | composer.changed(this.$toast);
                    userBrowser = this.$browser;
                    function3 = this.$toast;
                    objRememberedValue13 = composer.rememberedValue();
                    if (zChanged4) {
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$66$lambda$65(strHost, z, userBrowser, function3);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue13);
                    } else {
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$66$lambda$65(strHost, z, userBrowser, function3);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue13);
                    }
                    Function0 function414 = (Function0) objRememberedValue13;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1746271574);
                    zChangedInstance10 = composer.changedInstance(this.$browser) | composer.changed(browserPageBrowserScreen$lambda$23) | composer.changed(this.$toast);
                    userBrowser2 = this.$browser;
                    function4 = this.$toast;
                    objRememberedValue14 = composer.rememberedValue();
                    if (zChangedInstance10) {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$68$lambda$67(userBrowser2, browserPageBrowserScreen$lambda$23, function4);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue14);
                    } else {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$68$lambda$67(userBrowser2, browserPageBrowserScreen$lambda$23, function4);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue14);
                    }
                    Function0 function415 = (Function0) objRememberedValue14;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1224400529);
                    zChanged5 = composer.changed(z2) | composer.changedInstance(this.$browser) | composer.changed(browserPageBrowserScreen$lambda$23) | composer.changed(this.$toast);
                    userBrowser3 = this.$browser;
                    function5 = this.$toast;
                    objRememberedValue15 = composer.rememberedValue();
                    if (zChanged5) {
                        objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$70$lambda$69(z2, userBrowser3, browserPageBrowserScreen$lambda$23, function5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue15);
                    } else {
                        objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$70$lambda$69(z2, userBrowser3, browserPageBrowserScreen$lambda$23, function5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue15);
                    }
                    Function0 function416 = (Function0) objRememberedValue15;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    zChanged6 = composer.changed(this.$downloadsOpen$delegate);
                    mutableState2 = this.$downloadsOpen$delegate;
                    objRememberedValue16 = composer.rememberedValue();
                    if (zChanged6) {
                        objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$72$lambda$71(mutableState2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue16);
                    } else {
                        objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$72$lambda$71(mutableState2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue16);
                    }
                    Function0 function417 = (Function0) objRememberedValue16;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    zChanged7 = composer.changed(this.$tabsOpen$delegate);
                    mutableState3 = this.$tabsOpen$delegate;
                    objRememberedValue17 = composer.rememberedValue();
                    if (zChanged7) {
                        objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$74$lambda$73(mutableState3);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue17);
                    } else {
                        objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$74$lambda$73(mutableState3);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue17);
                    }
                    Function0 function418 = (Function0) objRememberedValue17;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    zChanged8 = composer.changed(this.$historyOpen$delegate);
                    mutableState4 = this.$historyOpen$delegate;
                    objRememberedValue18 = composer.rememberedValue();
                    if (zChanged8) {
                        objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$76$lambda$75(mutableState4);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue18);
                    } else {
                        objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$76$lambda$75(mutableState4);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue18);
                    }
                    Function0 function419 = (Function0) objRememberedValue18;
                    composer.endReplaceGroup();
                    Function0 function51 = (Function0) kFunction4;
                    composer.startReplaceGroup(5004770);
                    zChanged9 = composer.changed(this.$clearOpen$delegate);
                    mutableState5 = this.$clearOpen$delegate;
                    objRememberedValue19 = composer.rememberedValue();
                    if (zChanged9) {
                        objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$78$lambda$77(mutableState5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue19);
                    } else {
                        objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BrowserScreenKt.AnonymousClass7.invoke$lambda$78$lambda$77(mutableState5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue19);
                    }
                    composer.endReplaceGroup();
                    BrowserPagePartsKt.BrowserMoreSheet(siteFaceInvoke2, strHost, z, desktop4, function410, function411, function412, function413, function414, function415, z2, function416, function417, function418, size3, function419, function51, (Function0) objRememberedValue19, composer, 0, 0, 0);
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$54$lambda$28$lambda$27(UserBrowser userBrowser, Function1 function1, String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            String strSubmit = userBrowser.submit(input);
            if (strSubmit != null) {
                function1.invoke(strSubmit);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$54$lambda$33$lambda$32(UserBrowser userBrowser) {
            userBrowser.findNext(false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$54$lambda$35$lambda$34(UserBrowser userBrowser) {
            userBrowser.findNext(true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PageFrame invoke$lambda$54$lambda$46$lambda$42$lambda$41(final PageChat pageChat, final UserBrowser userBrowser, PageHosts.Host host, Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            PageFrame pageFrame = new PageFrame(ctx, new BrowserScreenKt$BrowserScreen$7$16$10$1$1$1(pageChat), new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$46$lambda$42$lambda$41$lambda$39(userBrowser, pageChat, (Function0) obj);
                }
            });
            userBrowser.setContainer(host, pageFrame);
            return pageFrame;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$54$lambda$46$lambda$42$lambda$41$lambda$39(UserBrowser userBrowser, final PageChat pageChat, final Function0 done) {
            Intrinsics.checkNotNullParameter(done, "done");
            userBrowser.readSelection(new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$BrowserScreen$7$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BrowserScreenKt.AnonymousClass7.invoke$lambda$54$lambda$46$lambda$42$lambda$41$lambda$39$lambda$38(done, pageChat, (String) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$54$lambda$46$lambda$42$lambda$41$lambda$39$lambda$38(Function0 function0, PageChat pageChat, String str) {
            function0.invoke();
            if (str != null) {
                pageChat.askAbout(str);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$54$lambda$46$lambda$44$lambda$43(UserBrowser userBrowser, PageHosts.Host host, PageFrame it) {
            Intrinsics.checkNotNullParameter(it, "it");
            userBrowser.setContainer(host, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$54$lambda$51$lambda$50(Context context, BrowserPage browserPage, Function1 function1) {
            String strShare = BrowserScreenKt.share(context, browserPage.getUrl(), browserPage.getTitle());
            if (strShare != null) {
                function1.invoke(strShare);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$54$lambda$53$lambda$52(MutableState mutableState) {
            BrowserScreenKt.BrowserScreen$lambda$42(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$59$lambda$58(MutableState mutableState) {
            BrowserScreenKt.BrowserScreen$lambda$42(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$62$lambda$61(Context context, BrowserPage browserPage, Function1 function1) {
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
            String title = browserPage.getTitle();
            if (StringsKt.isBlank(title)) {
                title = browserPage.getUrl();
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText(title, browserPage.getUrl()));
            function1.invoke(UiTextKt.tr(R.string.browser_link_copied, new Object[0]));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$64$lambda$63(Context context, BrowserPage browserPage, Function1 function1) {
            String strOpenOutside = BrowserScreenKt.openOutside(context, browserPage.getUrl());
            if (strOpenOutside != null) {
                function1.invoke(strOpenOutside);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$70$lambda$69(boolean z, UserBrowser userBrowser, BrowserPage browserPage, Function1 function1) {
            if (z) {
                userBrowser.getBookmarks().remove(browserPage.getUrl());
                function1.invoke(UiTextKt.tr(R.string.browser_unbookmarked, new Object[0]));
            } else if (userBrowser.getBookmarks().add(browserPage.getUrl(), browserPage.getTitle())) {
                function1.invoke(UiTextKt.tr(R.string.browser_bookmarked, new Object[0]));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$72$lambda$71(MutableState mutableState) {
            BrowserScreenKt.BrowserScreen$lambda$50(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$66$lambda$65(String str, boolean z, UserBrowser userBrowser, Function1 function1) {
            if (str == null) {
                return Unit.INSTANCE;
            }
            if (z) {
                userBrowser.getFavorites().remove(str);
                function1.invoke(UiTextKt.tr(R.string.browser_unfavorited, new Object[0]));
            } else {
                userBrowser.getFavorites().add(str);
                function1.invoke(UiTextKt.tr(R.string.browser_favorited, new Object[0]));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$68$lambda$67(UserBrowser userBrowser, BrowserPage browserPage, Function1 function1) {
            userBrowser.setDesktop(!browserPage.getDesktop());
            function1.invoke(browserPage.getDesktop() ? UiTextKt.tr(R.string.browser_switched_mobile, new Object[0]) : UiTextKt.tr(R.string.browser_switched_desktop, new Object[0]));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$74$lambda$73(MutableState mutableState) {
            BrowserScreenKt.BrowserScreen$lambda$58(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$76$lambda$75(MutableState mutableState) {
            BrowserScreenKt.BrowserScreen$lambda$62(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$78$lambda$77(MutableState mutableState) {
            BrowserScreenKt.BrowserScreen$lambda$66(mutableState, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$89$lambda$88(MutableState mutableState) {
        BrowserScreen$lambda$46(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$91$lambda$90(UserBrowser userBrowser, Function1 function1, MutableState mutableState, PageBookmark b) {
        Intrinsics.checkNotNullParameter(b, "b");
        BrowserScreen$lambda$46(mutableState, false);
        String strOpen = userBrowser.open(b.getUrl());
        if (strOpen != null) {
            function1.invoke(strOpen);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$93$lambda$92(UserBrowser userBrowser, Function1 function1, PageBookmark b) {
        Intrinsics.checkNotNullParameter(b, "b");
        userBrowser.getBookmarks().remove(b.getUrl());
        function1.invoke(UiTextKt.tr(R.string.browser_unbookmarked, new Object[0]));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$95$lambda$94(UserBrowser userBrowser, PageBookmark b, String title) {
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(title, "title");
        userBrowser.getBookmarks().rename(b.getUrl(), title);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$97$lambda$96(MutableState mutableState) {
        BrowserScreen$lambda$50(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$104$lambda$101$lambda$100(UserBrowser userBrowser, BrowserPermissionRequests.Pending pending, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2, Context context) {
        if (BrowserScreen$lambda$11(mutableState) != null || BrowserScreen$lambda$15(mutableState2) != null) {
            return Unit.INSTANCE;
        }
        BrowserPermissionRequests.Pending<PermissionRequest> value = userBrowser.getPagePermission$app_release().getValue();
        if (!Intrinsics.areEqual(value != null ? value.getId() : null, pending.getId())) {
            return Unit.INSTANCE;
        }
        String[] resources = ((PermissionRequest) pending.getValue()).getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        List<String> listMediaAndroidPermissions = mediaAndroidPermissions(resources);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMediaAndroidPermissions) {
            if (ContextCompat.checkSelfPermission(context, (String) obj) != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            userBrowser.answerPagePermission(pending.getId(), true);
        } else {
            mutableState.setValue(pending.getId());
            managedActivityResultLauncher.launch(arrayList2.toArray(new String[0]));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$104$lambda$103$lambda$102(UserBrowser userBrowser, BrowserPermissionRequests.Pending pending) {
        userBrowser.answerPagePermission(pending.getId(), false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$111$lambda$108$lambda$107(UserBrowser userBrowser, BrowserPermissionRequests.Pending pending, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2, Context context) {
        if (BrowserScreen$lambda$11(mutableState) != null || BrowserScreen$lambda$15(mutableState2) != null) {
            return Unit.INSTANCE;
        }
        BrowserPermissionRequests.Pending<GeolocationPermissions.Callback> value = userBrowser.getGeoPermission$app_release().getValue();
        if (!Intrinsics.areEqual(value != null ? value.getId() : null, pending.getId())) {
            return Unit.INSTANCE;
        }
        String[] strArr = LOCATION_PERMISSIONS;
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            userBrowser.answerGeolocation(pending.getId(), true);
        } else {
            mutableState2.setValue(pending.getId());
            managedActivityResultLauncher.launch(arrayList2.toArray(new String[0]));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$111$lambda$110$lambda$109(UserBrowser userBrowser, BrowserPermissionRequests.Pending pending) {
        userBrowser.answerGeolocation(pending.getId(), false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$113$lambda$112(MutableState mutableState) {
        BrowserScreen$lambda$54(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$115$lambda$114(MutableState mutableState, MutableState mutableState2) {
        BrowserScreen$lambda$54(mutableState, false);
        BrowserScreen$lambda$58(mutableState2, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$117$lambda$116(MutableState mutableState, MutableState mutableState2) {
        BrowserScreen$lambda$54(mutableState, false);
        BrowserScreen$lambda$62(mutableState2, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$119$lambda$118(MutableState mutableState, MutableState mutableState2) {
        BrowserScreen$lambda$54(mutableState, false);
        BrowserScreen$lambda$66(mutableState2, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$121$lambda$120(MutableState mutableState) {
        BrowserScreen$lambda$58(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$123$lambda$122(UserBrowser userBrowser, MutableState mutableState, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BrowserScreen$lambda$58(mutableState, false);
        userBrowser.selectTab(id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$126$lambda$125(UserBrowser userBrowser, MutableState mutableState) {
        BrowserScreen$lambda$58(mutableState, false);
        userBrowser.newTab();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$128$lambda$127(MutableState mutableState) {
        BrowserScreen$lambda$62(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$130$lambda$129(UserBrowser userBrowser, Function1 function1, MutableState mutableState, RecentItem r) {
        Intrinsics.checkNotNullParameter(r, "r");
        BrowserScreen$lambda$62(mutableState, false);
        String strOpen = userBrowser.open(r.getUrl());
        if (strOpen != null) {
            function1.invoke(strOpen);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$132$lambda$131(UserBrowser userBrowser, RecentItem r) {
        Intrinsics.checkNotNullParameter(r, "r");
        userBrowser.getRecent().remove(r.getUrl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$135$lambda$134(MutableState mutableState) {
        BrowserScreen$lambda$66(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$137$lambda$136(UserBrowser userBrowser, Function1 function1, MutableState mutableState, boolean z, boolean z2, boolean z3) {
        userBrowser.clearBrowsingData(z, z2, z3);
        BrowserScreen$lambda$66(mutableState, false);
        function1.invoke(UiTextKt.tr(R.string.browser_data_cleared, new Object[0]));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserScreen$lambda$140$lambda$139$lambda$138(UserBrowser userBrowser) {
        userBrowser.exitFullscreen();
        return Unit.INSTANCE;
    }

    private static final List<String> mediaAndroidPermissions(String[] strArr) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (ArraysKt.contains(strArr, "android.webkit.resource.AUDIO_CAPTURE")) {
            listCreateListBuilder.add("android.permission.RECORD_AUDIO");
        }
        if (ArraysKt.contains(strArr, "android.webkit.resource.VIDEO_CAPTURE")) {
            listCreateListBuilder.add("android.permission.CAMERA");
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    private static final String mediaPermissionText(String[] strArr) {
        if (ArraysKt.contains(strArr, "android.webkit.resource.AUDIO_CAPTURE") && ArraysKt.contains(strArr, "android.webkit.resource.VIDEO_CAPTURE")) {
            return UiTextKt.tr(R.string.browser_permission_camera_mic, new Object[0]);
        }
        return ArraysKt.contains(strArr, "android.webkit.resource.VIDEO_CAPTURE") ? UiTextKt.tr(R.string.browser_permission_camera, new Object[0]) : UiTextKt.tr(R.string.browser_permission_microphone, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] chooserMimeTypes(WebChromeClient.FileChooserParams fileChooserParams) {
        ChooserMimeTypes chooserMimeTypes = ChooserMimeTypes.INSTANCE;
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        Intrinsics.checkNotNullExpressionValue(acceptTypes, "getAcceptTypes(...)");
        return (String[]) chooserMimeTypes.of(ArraysKt.toList(acceptTypes), new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BrowserScreenKt.chooserMimeTypes$lambda$145((String) obj);
            }
        }).toArray(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String chooserMimeTypes$lambda$145(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(it);
    }

    private static final void WebPermissionDialog(final String str, final String str2, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1784194460);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1784194460, i2, -1, "com.wangzan101.mika.browser.ui.WebPermissionDialog (BrowserScreen.kt:433)");
            }
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(function1, null, ComposableLambdaKt.rememberComposableLambda(-887368755, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt.WebPermissionDialog.1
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
                        ComposerKt.traceEventStart(-887368755, i3, -1, "com.wangzan101.mika.browser.ui.WebPermissionDialog.<anonymous> (BrowserScreen.kt:436)");
                    }
                    TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-852544818, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt.WebPermissionDialog.2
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
                        ComposerKt.traceEventStart(-852544818, i3, -1, "com.wangzan101.mika.browser.ui.WebPermissionDialog.<anonymous> (BrowserScreen.kt:438)");
                    }
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                    String str3 = str2;
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer3, 6);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_permission_ask, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    TextKt.m2375Text4IGK_g(str3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer3, 0, 1572864, 65534);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-817720881, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt.WebPermissionDialog.3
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
                        ComposerKt.traceEventStart(-817720881, i3, -1, "com.wangzan101.mika.browser.ui.WebPermissionDialog.<anonymous> (BrowserScreen.kt:443)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$BrowserScreenKt.INSTANCE.m6801getLambda$1662154676$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-782896944, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt.WebPermissionDialog.4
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
                        ComposerKt.traceEventStart(-782896944, i3, -1, "com.wangzan101.mika.browser.ui.WebPermissionDialog.<anonymous> (BrowserScreen.kt:444)");
                    }
                    ButtonKt.TextButton(function1, null, false, null, null, null, null, null, null, ComposableSingletons$BrowserScreenKt.INSTANCE.m6799getLambda$1627330739$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i2 >> 9) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserScreenKt.WebPermissionDialog$lambda$146(str, str2, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String share(Context context, String str, String str2) {
        Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        if (!StringsKt.isBlank(str2)) {
            intentPutExtra.putExtra("android.intent.extra.SUBJECT", str2).putExtra("android.intent.extra.TITLE", str2);
        }
        try {
            context.startActivity(Intent.createChooser(intentPutExtra, null));
            return null;
        } catch (ActivityNotFoundException unused) {
            return UiTextKt.tr(R.string.browser_no_share_app, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String openOutside(Context context, String str) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)).addCategory("android.intent.category.BROWSABLE"));
            return null;
        } catch (ActivityNotFoundException unused) {
            return UiTextKt.tr(R.string.browser_no_other_browser, new Object[0]);
        }
    }

    private static final void PageDialogBox(final PageDialog pageDialog, final Function2<? super Boolean, ? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1526877422);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(pageDialog) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1526877422, i2, -1, "com.wangzan101.mika.browser.ui.PageDialogBox (BrowserScreen.kt:470)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(pageDialog);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                String defaultText = pageDialog.getDefaultText();
                if (defaultText == null) {
                    defaultText = "";
                }
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(defaultText, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            final boolean zAreEqual = Intrinsics.areEqual(pageDialog.getKind(), PageDialog.BEFORE_UNLOAD);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i2 & 112) == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.PageDialogBox$lambda$151$lambda$150(function2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1778919497, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt.PageDialogBox.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1778919497, i3, -1, "com.wangzan101.mika.browser.ui.PageDialogBox.<anonymous> (BrowserScreen.kt:475)");
                    }
                    TextKt.m2375Text4IGK_g(zAreEqual ? UiTextKt.tr(R.string.browser_leave_q, new Object[0]) : UiTextKt.tr(R.string.browser_page_says, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1289802008, true, new AnonymousClass3(pageDialog, zAreEqual, mutableState), composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-63556217, true, new AnonymousClass4(function2, pageDialog, mutableState, zAreEqual), composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceGroup(1549644067);
            ComposableLambda composableLambdaRememberComposableLambda4 = Intrinsics.areEqual(pageDialog.getKind(), PageDialog.ALERT) ? null : ComposableLambdaKt.rememberComposableLambda(-1097162494, true, new AnonymousClass5(function2), composerStartRestartGroup, 54);
            composerStartRestartGroup.endReplaceGroup();
            DialogKt.MikaDialog(function0, null, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda4, null, composerStartRestartGroup, 28032, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserScreenKt.PageDialogBox$lambda$152(pageDialog, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PageDialogBox$lambda$148(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageDialogBox$lambda$151$lambda$150(Function2 function2) {
        function2.invoke(false, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.BrowserScreenKt$PageDialogBox$3, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ PageDialog $d;
        final /* synthetic */ MutableState<String> $input$delegate;
        final /* synthetic */ boolean $leave;

        AnonymousClass3(PageDialog pageDialog, boolean z, MutableState<String> mutableState) {
            this.$d = pageDialog;
            this.$leave = z;
            this.$input$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BrowserScreenKt.PageDialogBox$lambda$149(mutableState, it);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1289802008, i, -1, "com.wangzan101.mika.browser.ui.PageDialogBox.<anonymous> (BrowserScreen.kt:477)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
            PageDialog pageDialog = this.$d;
            boolean z = this.$leave;
            final MutableState<String> mutableState = this.$input$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composer.startReplaceGroup(543839901);
            if (!StringsKt.isBlank(pageDialog.getMessage())) {
                TextKt.m2375Text4IGK_g(pageDialog.getMessage(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(543841849);
            if (z && StringsKt.isBlank(pageDialog.getMessage())) {
                TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_leave_body, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(543844682);
            if (Intrinsics.areEqual(pageDialog.getKind(), PageDialog.PROMPT)) {
                String strPageDialogBox$lambda$148 = BrowserScreenKt.PageDialogBox$lambda$148(mutableState);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(mutableState);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$PageDialogBox$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BrowserScreenKt.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                TextFieldsKt.MikaTextField(strPageDialogBox$lambda$148, (Function1<? super String, Unit>) objRememberedValue, (Modifier) null, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 0, 12582912, 917500);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.BrowserScreenKt$PageDialogBox$4, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<Boolean, String, Unit> $answer;
        final /* synthetic */ PageDialog $d;
        final /* synthetic */ MutableState<String> $input$delegate;
        final /* synthetic */ boolean $leave;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(Function2<? super Boolean, ? super String, Unit> function2, PageDialog pageDialog, MutableState<String> mutableState, boolean z) {
            this.$answer = function2;
            this.$d = pageDialog;
            this.$input$delegate = mutableState;
            this.$leave = z;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function2 function2, PageDialog pageDialog, MutableState mutableState) {
            function2.invoke(true, Intrinsics.areEqual(pageDialog.getKind(), PageDialog.PROMPT) ? BrowserScreenKt.PageDialogBox$lambda$148(mutableState) : null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-63556217, i, -1, "com.wangzan101.mika.browser.ui.PageDialogBox.<anonymous> (BrowserScreen.kt:484)");
            }
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(this.$answer) | composer.changedInstance(this.$d) | composer.changed(this.$input$delegate);
            final Function2<Boolean, String, Unit> function2 = this.$answer;
            final PageDialog pageDialog = this.$d;
            final MutableState<String> mutableState = this.$input$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$PageDialogBox$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(function2, pageDialog, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            final boolean z = this.$leave;
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(731495978, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt.PageDialogBox.4.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(731495978, i2, -1, "com.wangzan101.mika.browser.ui.PageDialogBox.<anonymous>.<anonymous> (BrowserScreen.kt:484)");
                    }
                    TextKt.m2375Text4IGK_g(z ? UiTextKt.tr(R.string.browser_leave, new Object[0]) : UiTextKt.tr(R.string.ok_yes, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.BrowserScreenKt$PageDialogBox$5, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<Boolean, String, Unit> $answer;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(Function2<? super Boolean, ? super String, Unit> function2) {
            this.$answer = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function2 function2) {
            function2.invoke(false, null);
            return Unit.INSTANCE;
        }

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
                ComposerKt.traceEventStart(-1097162494, i, -1, "com.wangzan101.mika.browser.ui.PageDialogBox.<anonymous> (BrowserScreen.kt:486)");
            }
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$answer);
            final Function2<Boolean, String, Unit> function2 = this.$answer;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserScreenKt$PageDialogBox$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BrowserScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(function2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$BrowserScreenKt.INSTANCE.m6800getLambda$1651976539$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final Activity findActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        }
        return (Activity) context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowserPage BrowserScreen$lambda$23(State<BrowserPage> state) {
        return state.getValue();
    }

    private static final PageDialog BrowserScreen$lambda$24(State<PageDialog> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String BrowserScreen$lambda$25(State<String> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FilePickRequest BrowserScreen$lambda$26(State<FilePickRequest> state) {
        return state.getValue();
    }

    private static final BrowserPermissionRequests.Pending<PermissionRequest> BrowserScreen$lambda$27(State<BrowserPermissionRequests.Pending<PermissionRequest>> state) {
        return state.getValue();
    }

    private static final BrowserPermissionRequests.Pending<GeolocationPermissions.Callback> BrowserScreen$lambda$28(State<BrowserPermissionRequests.Pending<GeolocationPermissions.Callback>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SiteEntry> BrowserScreen$lambda$29(State<? extends List<SiteEntry>> state) {
        return state.getValue();
    }

    private static final List<RecentPage> BrowserScreen$lambda$30(State<? extends List<RecentPage>> state) {
        return state.getValue();
    }

    private static final FavoriteEdits BrowserScreen$lambda$31(State<FavoriteEdits> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<PageBookmark> BrowserScreen$lambda$32(State<? extends List<PageBookmark>> state) {
        return state.getValue();
    }

    private static final Map<String, SiteLook> BrowserScreen$lambda$33(State<? extends Map<String, SiteLook>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<BrowserTab> BrowserScreen$lambda$34(State<? extends List<BrowserTab>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FindState BrowserScreen$lambda$35(State<FindState> state) {
        return state.getValue();
    }

    private static final FullscreenVideo BrowserScreen$lambda$36(State<FullscreenVideo> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchEngineChoices BrowserScreen$lambda$37(State<SearchEngineChoices> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PageDialogBox$lambda$149(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
