package com.wangzan101.mika.browser;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.cap.web.LoginProbe;
import com.wangzan101.mika.cap.web.LoginState;
import com.wangzan101.mika.cap.web.SiteEntry;
import com.wangzan101.mika.cap.web.SiteRegistry;
import com.wangzan101.mika.cap.web.WebSites;
import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.cap.web.PageDialogs;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import org.json.JSONArray;

/* JADX INFO: compiled from: UserBrowser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ä\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\b\b*\u0002Â\u0001\b\u0007\u0018\u0000 È\u00012\u00020\u0001:\u0002È\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020@2\u000e\u0010p\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010LJ\u0016\u0010r\u001a\u00020n2\u0006\u0010o\u001a\u00020@2\u0006\u0010s\u001a\u00020tJ\u0016\u0010u\u001a\u00020n2\u0006\u0010o\u001a\u00020@2\u0006\u0010s\u001a\u00020tJ\b\u0010v\u001a\u00020nH\u0002J\b\u0010w\u001a\u00020nH\u0002J\u0010\u0010x\u001a\u0004\u0018\u00010@2\u0006\u0010y\u001a\u00020@J\u0010\u0010z\u001a\u0004\u0018\u00010@2\u0006\u0010{\u001a\u00020@J\u0018\u0010|\u001a\u0004\u0018\u00010@2\u0006\u0010{\u001a\u00020@2\u0006\u0010}\u001a\u00020tJ\u0011\u0010~\u001a\u0004\u0018\u00010@2\u0007\u0010\u007f\u001a\u00030\u0080\u0001J\u0010\u0010\u0081\u0001\u001a\u00020n2\u0007\u0010\u0082\u0001\u001a\u00020tJ\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010@J\u0007\u0010\u0084\u0001\u001a\u00020nJ\u001e\u0010\u0085\u0001\u001a\u0004\u0018\u00010@2\u0006\u0010{\u001a\u00020@2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010@H\u0002J\u001a\u0010\u0087\u0001\u001a\u00020n2\u0007\u0010\u0088\u0001\u001a\u00020(2\u0006\u0010{\u001a\u00020@H\u0002J\u000b\u0010\u0089\u0001\u001a\u0004\u0018\u00010@H\u0002J\u0007\u0010\u008a\u0001\u001a\u00020nJ\u0007\u0010\u008b\u0001\u001a\u00020nJ\u0007\u0010\u008c\u0001\u001a\u00020nJ\u0007\u0010\u008d\u0001\u001a\u00020nJ\u0007\u0010\u008e\u0001\u001a\u00020tJ\u0007\u0010\u008f\u0001\u001a\u00020tJ\u0007\u0010\u0090\u0001\u001a\u00020nJ\u0007\u0010\u0091\u0001\u001a\u00020nJ\u000f\u0010\u0092\u0001\u001a\u00020n2\u0006\u0010o\u001a\u00020@J\u000f\u0010\u0093\u0001\u001a\u00020n2\u0006\u0010o\u001a\u00020@J\u0007\u0010\u0094\u0001\u001a\u00020nJ\t\u0010\u0095\u0001\u001a\u00020(H\u0002J\t\u0010\u0096\u0001\u001a\u00020nH\u0002J\t\u0010\u0097\u0001\u001a\u00020nH\u0002J\u0007\u0010\u0098\u0001\u001a\u00020nJ\u0010\u0010\u0099\u0001\u001a\u00020n2\u0007\u0010\u009a\u0001\u001a\u00020@J\u0010\u0010\u009b\u0001\u001a\u00020n2\u0007\u0010\u008b\u0001\u001a\u00020tJ\u0007\u0010\u009c\u0001\u001a\u00020nJ\u0007\u0010\u009d\u0001\u001a\u00020nJ\t\u0010\u009e\u0001\u001a\u00020nH\u0002J\"\u0010\u009f\u0001\u001a\u00020n2\u0007\u0010 \u0001\u001a\u00020t2\u0007\u0010¡\u0001\u001a\u00020t2\u0007\u0010¢\u0001\u001a\u00020tJ\u0012\u0010£\u0001\u001a\u00020n2\u0007\u0010\u0088\u0001\u001a\u00020(H\u0002J\n\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u0001J\u001f\u0010¦\u0001\u001a\u00020n2\u0016\u0010§\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010@\u0012\u0004\u0012\u00020n0¨\u0001J\u0010\u0010©\u0001\u001a\u00020n2\u0007\u0010ª\u0001\u001a\u00020@J\"\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u00020(\u0018\u00010¬\u00012\u0007\u0010ª\u0001\u001a\u00020@2\u0007\u0010\u00ad\u0001\u001a\u00020@J\u0007\u0010®\u0001\u001a\u00020nJ\u001b\u0010¯\u0001\u001a\u00020n2\u0007\u0010°\u0001\u001a\u00020t2\t\u0010±\u0001\u001a\u0004\u0018\u00010@J\u0007\u0010²\u0001\u001a\u00020nJ\u001d\u0010³\u0001\u001a\u000f\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00030´\u00012\u0007\u0010µ\u0001\u001a\u00020\u0003J\u001d\u0010¶\u0001\u001a\u00020n2\u0014\u0010·\u0001\u001a\u000f\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00030´\u0001J\u001d\u0010¸\u0001\u001a\u00020n2\u0014\u0010·\u0001\u001a\u000f\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00030´\u0001J(\u0010¹\u0001\u001a\u00020n2\u0014\u0010·\u0001\u001a\u000f\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00030´\u00012\t\u0010º\u0001\u001a\u0004\u0018\u00010=J&\u0010»\u0001\u001a\u00020n2\u0014\u0010·\u0001\u001a\u000f\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00030´\u00012\u0007\u0010¼\u0001\u001a\u00020tJ\t\u0010½\u0001\u001a\u00020nH\u0002J\u0013\u0010¾\u0001\u001a\u0004\u0018\u00010@2\u0006\u0010{\u001a\u00020@H\u0002J\t\u0010¿\u0001\u001a\u00020(H\u0002J\t\u0010À\u0001\u001a\u00020nH\u0002J\t\u0010Ä\u0001\u001a\u00020tH\u0002J\u001b\u0010Å\u0001\u001a\u00020n2\u0007\u0010\u0088\u0001\u001a\u00020(2\u0007\u0010Æ\u0001\u001a\u00020,H\u0002J\u001a\u0010Ç\u0001\u001a\u00020n2\u0007\u0010\u0088\u0001\u001a\u00020(2\u0006\u0010{\u001a\u00020@H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00103\u001a\u0012\u0012\u0004\u0012\u00020(04j\b\u0012\u0004\u0012\u00020(`5X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u00107\u001a\u0004\u0018\u00010(2\b\u00106\u001a\u0004\u0018\u00010(@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b8\u00109R\u0010\u0010:\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010;\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00030<X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010>\u001a\"\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010@0?j\u0010\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010@`AX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010B\u001a\u001e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020C0?j\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020C`AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0H¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u001a\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0H¢\u0006\b\n\u0000\u001a\u0004\bO\u0010JR\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0H¢\u0006\b\n\u0000\u001a\u0004\bS\u0010JR\u0016\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010U0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010U0H¢\u0006\b\n\u0000\u001a\u0004\bW\u0010JR\u0016\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0H¢\u0006\b\n\u0000\u001a\u0004\b[\u0010JR\u0016\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0H¢\u0006\b\n\u0000\u001a\u0004\b^\u0010JR\u0016\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010`0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010`0H¢\u0006\b\n\u0000\u001a\u0004\bb\u0010JR\u0014\u0010c\u001a\b\u0012\u0004\u0012\u00020e0dX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020e\u0018\u00010g0HX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bh\u0010JR\u0014\u0010i\u001a\b\u0012\u0004\u0012\u00020j0dX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010k\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020j\u0018\u00010g0HX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010JR\u0013\u0010Á\u0001\u001a\u00030Â\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010Ã\u0001¨\u0006É\u0001"}, d2 = {"Lcom/wangzan101/mika/browser/UserBrowser;", "", KnowledgeIndex.APP, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sites", "Lcom/wangzan101/mika/cap/web/SiteRegistry;", "getSites", "()Lcom/wangzan101/mika/cap/web/SiteRegistry;", "dir", "Ljava/io/File;", "recent", "Lcom/wangzan101/mika/browser/RecentPages;", "getRecent", "()Lcom/wangzan101/mika/browser/RecentPages;", "favorites", "Lcom/wangzan101/mika/browser/BrowserFavorites;", "getFavorites", "()Lcom/wangzan101/mika/browser/BrowserFavorites;", "bookmarks", "Lcom/wangzan101/mika/browser/PageBookmarks;", "getBookmarks", "()Lcom/wangzan101/mika/browser/PageBookmarks;", "looks", "Lcom/wangzan101/mika/browser/SiteLooks;", "getLooks", "()Lcom/wangzan101/mika/browser/SiteLooks;", "downloads", "Lcom/wangzan101/mika/browser/BrowserDownloads;", "getDownloads", "()Lcom/wangzan101/mika/browser/BrowserDownloads;", "searchEngine", "Lcom/wangzan101/mika/browser/SearchEngineStore;", "getSearchEngine", "()Lcom/wangzan101/mika/browser/SearchEngineStore;", "modes", "Lcom/wangzan101/mika/browser/UserSiteModes;", "loans", "Lcom/wangzan101/mika/browser/PageLoans;", "Lcom/wangzan101/mika/cap/web/WebTab;", "getLoans", "()Lcom/wangzan101/mika/browser/PageLoans;", "tabCount", "", "main", "Landroid/os/Handler;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "wrapper", "Landroid/content/MutableContextWrapper;", "openTabs", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "value", "tab", "setTab", "(Lcom/wangzan101/mika/cap/web/WebTab;)V", "opener", "hosts", "Lcom/wangzan101/mika/browser/PageHosts;", "Landroid/view/ViewGroup;", "loginFor", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "probes", "Ljava/lang/Runnable;", "_page", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/browser/BrowserPage;", "page", "Lkotlinx/coroutines/flow/StateFlow;", "getPage", "()Lkotlinx/coroutines/flow/StateFlow;", "_tabs", "", "Lcom/wangzan101/mika/browser/BrowserTab;", "tabs", "getTabs", "_find", "Lcom/wangzan101/mika/browser/FindState;", "find", "getFind", "_fullscreen", "Lcom/wangzan101/mika/browser/FullscreenVideo;", "fullscreen", "getFullscreen", "_dialog", "Lcom/wangzan101/mika/core/screen/uistate/PageDialog;", "dialog", "getDialog", "_notice", HistoryRead.NOTICE, "getNotice", "_filePick", "Lcom/wangzan101/mika/browser/FilePickRequest;", "filePick", "getFilePick", "mediaPermissions", "Lcom/wangzan101/mika/browser/BrowserPermissionRequests;", "Landroid/webkit/PermissionRequest;", "pagePermission", "Lcom/wangzan101/mika/browser/BrowserPermissionRequests$Pending;", "getPagePermission$app_release", "locationPermissions", "Landroid/webkit/GeolocationPermissions$Callback;", "geoPermission", "getGeoPermission$app_release", "answerFileChooser", "", "id", "uris", "Landroid/net/Uri;", "answerPagePermission", "grant", "", "answerGeolocation", "answerPendingRequests", "denyPendingPermissions", "submit", "input", AbstractCircuitBreaker.PROPERTY_NAME, ImagesContract.URL, "openInNewTab", "select", "openFavorite", KnowledgeIndex.SITE, "Lcom/wangzan101/mika/browser/FavoriteSite;", "setDesktop", "desktop", "loginHost", "confirmLogin", "load", "login", "navigate", "t", "currentUrl", "back", "forward", "reload", "stop", "canGoBackInTab", "systemBack", "closePage", "newTab", "selectTab", "closeTab", "closeActiveTab", "newTopTab", "publishTabs", "showActive", "startFind", "setFindQuery", SearchIntents.EXTRA_QUERY, "findNext", "stopFind", "exitFullscreen", "clearFullscreen", "clearBrowsingData", "history", "siteData", "cache", "handedOff", "pageInfo", "Lcom/wangzan101/mika/core/agent/AttachedPage$Page;", "readSelection", "onText", "Lkotlin/Function1;", "lend", TerminalActivity.EXTRA_CONVERSATION, "claim", "Lcom/wangzan101/mika/browser/PageLoans$Loan;", "runKey", "userTouched", "answerDialog", "accept", "text", "noticeShown", "newHost", "Lcom/wangzan101/mika/browser/PageHosts$Host;", MainScreenWatch.KEY_ACTIVITY, "openHost", "host", "hostStarted", "setContainer", "container", "closeHost", "keepPage", "place", "refusal", "createTab", "refresh", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "com/wangzan101/mika/browser/UserBrowser$listener$1", "Lcom/wangzan101/mika/browser/UserBrowser$listener$1;", "closePopup", "scheduleProbe", "attempt", "readName", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserBrowser {
    private static final long CONFIRM_WAIT_MS = 2500;
    private static final int MAX_ICON_PX = 128;
    private static final int MIN_ICON_PX = 16;
    public static final String OWNER = "user-browser";
    private static final long PROBE_DELAY_MS = 1500;
    private static final int PROBE_RETRIES = 3;
    private static final String SELECTION_SCRIPT = "(function(){var s=window.getSelection();var t=s?String(s):'';var a=document.activeElement;if(!t&&a&&typeof a.selectionStart==='number'&&a.type!=='password')t=String(a.value||'').substring(a.selectionStart,a.selectionEnd);return t;})()";
    private static final String TAG = "MikaUserBrowser";
    private static volatile UserBrowser instance;
    private final MutableStateFlow<PageDialog> _dialog;
    private final MutableStateFlow<FilePickRequest> _filePick;
    private final MutableStateFlow<FindState> _find;
    private final MutableStateFlow<FullscreenVideo> _fullscreen;
    private final MutableStateFlow<String> _notice;
    private final MutableStateFlow<BrowserPage> _page;
    private final MutableStateFlow<List<BrowserTab>> _tabs;
    private final Context app;
    private final PageBookmarks bookmarks;
    private final StateFlow<PageDialog> dialog;
    private final File dir;
    private final BrowserDownloads downloads;
    private final BrowserFavorites favorites;
    private final StateFlow<FilePickRequest> filePick;
    private final StateFlow<FindState> find;
    private final StateFlow<FullscreenVideo> fullscreen;
    private final StateFlow<BrowserPermissionRequests.Pending<GeolocationPermissions.Callback>> geoPermission;
    private final PageHosts<ViewGroup, Context> hosts;
    private final UserBrowser$listener$1 listener;
    private final PageLoans<WebTab> loans;
    private final BrowserPermissionRequests<GeolocationPermissions.Callback> locationPermissions;
    private final HashMap<WebTab, String> loginFor;
    private final SiteLooks looks;
    private final Handler main;
    private final BrowserPermissionRequests<PermissionRequest> mediaPermissions;
    private final UserSiteModes modes;
    private final StateFlow<String> notice;
    private final ArrayList<WebTab> openTabs;
    private WebTab opener;
    private final StateFlow<BrowserPage> page;
    private final StateFlow<BrowserPermissionRequests.Pending<PermissionRequest>> pagePermission;
    private final HashMap<WebTab, Runnable> probes;
    private final RecentPages recent;
    private final CoroutineScope scope;
    private final SearchEngineStore searchEngine;
    private final SiteRegistry sites;
    private WebTab tab;
    private int tabCount;
    private final StateFlow<List<BrowserTab>> tabs;
    private final MutableContextWrapper wrapper;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ UserBrowser(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private UserBrowser(Context context) {
        this.app = context;
        this.sites = WebSites.INSTANCE.registry(context);
        File file = new File(context.getFilesDir(), "web");
        this.dir = file;
        this.recent = new RecentPages(file, 0, null, 6, null);
        this.favorites = new BrowserFavorites(file);
        this.bookmarks = new PageBookmarks(file, 0, null, 6, null);
        this.looks = new SiteLooks(file, null, 2, null);
        this.downloads = new BrowserDownloads(context, file);
        this.searchEngine = new SearchEngineStore(file);
        this.modes = new UserSiteModes(file);
        this.loans = new PageLoans<>();
        this.main = new Handler(Looper.getMainLooper());
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.wrapper = new MutableContextWrapper(context);
        this.openTabs = new ArrayList<>();
        this.hosts = new PageHosts<>();
        this.loginFor = new HashMap<>();
        this.probes = new HashMap<>();
        MutableStateFlow<BrowserPage> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._page = MutableStateFlow;
        this.page = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<List<BrowserTab>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._tabs = MutableStateFlow2;
        this.tabs = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<FindState> MutableStateFlow3 = StateFlowKt.MutableStateFlow(new FindState(false, null, 0, 0, 15, null));
        this._find = MutableStateFlow3;
        this.find = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow<FullscreenVideo> MutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
        this._fullscreen = MutableStateFlow4;
        this.fullscreen = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow<PageDialog> MutableStateFlow5 = StateFlowKt.MutableStateFlow(null);
        this._dialog = MutableStateFlow5;
        this.dialog = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow<String> MutableStateFlow6 = StateFlowKt.MutableStateFlow(null);
        this._notice = MutableStateFlow6;
        this.notice = FlowKt.asStateFlow(MutableStateFlow6);
        MutableStateFlow<FilePickRequest> MutableStateFlow7 = StateFlowKt.MutableStateFlow(null);
        this._filePick = MutableStateFlow7;
        this.filePick = FlowKt.asStateFlow(MutableStateFlow7);
        BrowserPermissionRequests<PermissionRequest> browserPermissionRequests = new BrowserPermissionRequests<>();
        this.mediaPermissions = browserPermissionRequests;
        this.pagePermission = browserPermissionRequests.getPending();
        BrowserPermissionRequests<GeolocationPermissions.Callback> browserPermissionRequests2 = new BrowserPermissionRequests<>();
        this.locationPermissions = browserPermissionRequests2;
        this.geoPermission = browserPermissionRequests2.getPending();
        this.listener = new UserBrowser$listener$1(this);
    }

    public final SiteRegistry getSites() {
        return this.sites;
    }

    public final RecentPages getRecent() {
        return this.recent;
    }

    public final BrowserFavorites getFavorites() {
        return this.favorites;
    }

    public final PageBookmarks getBookmarks() {
        return this.bookmarks;
    }

    public final SiteLooks getLooks() {
        return this.looks;
    }

    public final BrowserDownloads getDownloads() {
        return this.downloads;
    }

    public final SearchEngineStore getSearchEngine() {
        return this.searchEngine;
    }

    public final PageLoans<WebTab> getLoans() {
        return this.loans;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTab(WebTab webTab) {
        if (this.tab != webTab) {
            denyPendingPermissions();
        }
        this.tab = webTab;
    }

    public final StateFlow<BrowserPage> getPage() {
        return this.page;
    }

    public final StateFlow<List<BrowserTab>> getTabs() {
        return this.tabs;
    }

    public final StateFlow<FindState> getFind() {
        return this.find;
    }

    public final StateFlow<FullscreenVideo> getFullscreen() {
        return this.fullscreen;
    }

    public final StateFlow<PageDialog> getDialog() {
        return this.dialog;
    }

    public final StateFlow<String> getNotice() {
        return this.notice;
    }

    public final StateFlow<FilePickRequest> getFilePick() {
        return this.filePick;
    }

    public final StateFlow<BrowserPermissionRequests.Pending<PermissionRequest>> getPagePermission$app_release() {
        return this.pagePermission;
    }

    public final StateFlow<BrowserPermissionRequests.Pending<GeolocationPermissions.Callback>> getGeoPermission$app_release() {
        return this.geoPermission;
    }

    public final void answerFileChooser(String id, List<? extends Uri> uris) {
        Intrinsics.checkNotNullParameter(id, "id");
        FilePickRequest filePickRequest = (FilePickRequest) BrowserFileRequestsKt.takeFileRequest(this._filePick, id, new PropertyReference1Impl() { // from class: com.wangzan101.mika.browser.UserBrowser$answerFileChooser$r$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((FilePickRequest) obj).getId();
            }
        });
        if (filePickRequest == null) {
            return;
        }
        ValueCallback<Uri[]> callback = filePickRequest.getCallback();
        Uri[] uriArr = null;
        if (uris != null) {
            if (this.tab != filePickRequest.getTab() || uris.isEmpty()) {
                uris = null;
            }
            if (uris != null) {
                uriArr = (Uri[]) uris.toArray(new Uri[0]);
            }
        }
        callback.onReceiveValue(uriArr);
    }

    public final void answerPagePermission(String id, boolean grant) {
        PermissionRequest value;
        Intrinsics.checkNotNullParameter(id, "id");
        BrowserPermissionRequests.Pending<PermissionRequest> pendingTake = this.mediaPermissions.take(id);
        if (pendingTake == null || (value = pendingTake.getValue()) == null) {
            return;
        }
        if (grant) {
            String[] resources = value.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            ArrayList arrayList = new ArrayList();
            for (String str : resources) {
                String str2 = str;
                if (Intrinsics.areEqual(str2, "android.webkit.resource.AUDIO_CAPTURE") || Intrinsics.areEqual(str2, "android.webkit.resource.VIDEO_CAPTURE")) {
                    arrayList.add(str);
                }
            }
            value.grant((String[]) arrayList.toArray(new String[0]));
            return;
        }
        value.deny();
    }

    public final void answerGeolocation(String id, boolean grant) {
        Intrinsics.checkNotNullParameter(id, "id");
        BrowserPermissionRequests.Pending<GeolocationPermissions.Callback> pendingTake = this.locationPermissions.take(id);
        if (pendingTake == null) {
            return;
        }
        pendingTake.getValue().invoke(pendingTake.getOrigin(), grant, false);
    }

    private final void answerPendingRequests() {
        ValueCallback<Uri[]> callback;
        FilePickRequest value = this._filePick.getValue();
        if (value != null && (callback = value.getCallback()) != null) {
            callback.onReceiveValue(null);
        }
        this._filePick.setValue(null);
        denyPendingPermissions();
    }

    private final void denyPendingPermissions() {
        BrowserPermissionRequests.Pending<PermissionRequest> value = this.pagePermission.getValue();
        if (value != null) {
            answerPagePermission(value.getId(), false);
        }
        BrowserPermissionRequests.Pending<GeolocationPermissions.Callback> value2 = this.geoPermission.getValue();
        if (value2 != null) {
            answerGeolocation(value2.getId(), false);
        }
    }

    public final String submit(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String strResolve = AddressInput.INSTANCE.resolve(input, this.searchEngine.getChoices().getValue().getSelected());
        if (strResolve == null) {
            return null;
        }
        return open(strResolve);
    }

    public final String open(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return load(url, null);
    }

    public final String openInNewTab(String url, boolean select) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strRefusal = refusal(url);
        if (strRefusal != null) {
            return strRefusal;
        }
        WebTab webTab = this.tab;
        newTab();
        String strOpen = open(url);
        if (strOpen == null) {
            if (select || webTab == null) {
                return null;
            }
            selectTab(webTab.getId());
            return null;
        }
        WebTab webTab2 = this.tab;
        if (webTab2 != null) {
            closeTab(webTab2.getId());
        }
        if (webTab != null) {
            selectTab(webTab.getId());
        }
        return strOpen;
    }

    public final String openFavorite(FavoriteSite site) {
        Intrinsics.checkNotNullParameter(site, "site");
        String str = "https://" + site.getHost() + "/";
        String host = site.getHost();
        if (!BrowserIdentity.INSTANCE.loginFlow(site)) {
            host = null;
        }
        return load(str, host);
    }

    public final void setDesktop(boolean desktop) {
        String strCurrentUrl;
        String strHost;
        WebTab webTab = this.tab;
        if (webTab == null || (strCurrentUrl = currentUrl()) == null || (strHost = WebUrlPolicy.INSTANCE.host(strCurrentUrl)) == null) {
            return;
        }
        this.modes.set(strHost, desktop);
        this.loginFor.put(webTab, null);
        navigate(webTab, strCurrentUrl);
    }

    public final String loginHost() {
        WebTab webTab = this.tab;
        if (webTab != null) {
            return this.loginFor.get(webTab);
        }
        return null;
    }

    public final void confirmLogin() {
        final String str;
        final WebTab webTab = this.tab;
        if (webTab == null || (str = this.loginFor.get(webTab)) == null) {
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Runnable runnable = new Runnable() { // from class: com.wangzan101.mika.browser.UserBrowser$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                UserBrowser.confirmLogin$lambda$11(booleanRef, webTab, this, str);
            }
        };
        this.main.postDelayed(runnable, 2500L);
        LoginProbe.INSTANCE.probe(webTab, new Function2() { // from class: com.wangzan101.mika.browser.UserBrowser$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return UserBrowser.confirmLogin$lambda$13(this.f$0, runnable, booleanRef, webTab, str, (String) obj, (LoginState) obj2);
            }
        });
    }

    private static final void confirmLogin$finish(Ref.BooleanRef booleanRef, WebTab webTab, UserBrowser userBrowser, String str, LoginState loginState) {
        String strHost;
        if (booleanRef.element || webTab != userBrowser.tab || webTab.getDestroyed()) {
            return;
        }
        booleanRef.element = true;
        if (loginState == LoginState.SignedOut) {
            userBrowser._notice.setValue(UiTextKt.tr(R.string.browser_not_logged_in, new Object[0]));
            return;
        }
        userBrowser.sites.markLoggedIn(str);
        String strCurrentUrl = userBrowser.currentUrl();
        if (strCurrentUrl != null && (strHost = WebUrlPolicy.INSTANCE.host(strCurrentUrl)) != null) {
            if (Intrinsics.areEqual(strHost, str) || !Intrinsics.areEqual(BrowserFavorites.INSTANCE.siteKey(strHost), BrowserFavorites.INSTANCE.siteKey(str))) {
                strHost = null;
            }
            if (strHost != null) {
                userBrowser.sites.markLoggedIn(strHost);
            }
        }
        WebTab.INSTANCE.cookieManager().flush();
        Log.i(TAG, "browser login confirmed for " + str + " (" + loginState + ")");
        userBrowser._notice.setValue(INSTANCE.getLOGGED_IN_NOTICE());
        userBrowser.closeActiveTab();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirmLogin$lambda$11(Ref.BooleanRef booleanRef, WebTab webTab, UserBrowser userBrowser, String str) {
        confirmLogin$finish(booleanRef, webTab, userBrowser, str, LoginState.Unknown);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit confirmLogin$lambda$13(final UserBrowser userBrowser, final Runnable runnable, final Ref.BooleanRef booleanRef, final WebTab webTab, final String str, String str2, final LoginState state) {
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        Intrinsics.checkNotNullParameter(state, "state");
        userBrowser.main.post(new Runnable() { // from class: com.wangzan101.mika.browser.UserBrowser$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                UserBrowser.confirmLogin$lambda$13$lambda$12(this.f$0, runnable, state, booleanRef, webTab, str);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirmLogin$lambda$13$lambda$12(UserBrowser userBrowser, Runnable runnable, LoginState loginState, Ref.BooleanRef booleanRef, WebTab webTab, String str) {
        userBrowser.main.removeCallbacks(runnable);
        confirmLogin$finish(booleanRef, webTab, userBrowser, str, loginState);
    }

    private final String load(String url, String login) {
        String strRefusal = refusal(url);
        if (strRefusal != null) {
            return strRefusal;
        }
        stopFind();
        WebTab webTabNewTopTab = this.tab;
        if (webTabNewTopTab == null) {
            webTabNewTopTab = newTopTab();
        }
        this.loginFor.put(webTabNewTopTab, login);
        this._page.setValue(new BrowserPage(url, "", 0, true, false, false, !webTabNewTopTab.getDevtools().isMobile(webTabNewTopTab), login));
        navigate(webTabNewTopTab, url);
        return null;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.UserBrowser$navigate$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserBrowser.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.browser.UserBrowser$navigate$1", f = "UserBrowser.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WebTab $t;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WebTab webTab, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$t = webTab;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$t, this.$url, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$t.getDevtools().beforeLoad(this.$t, this.$url, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!this.$t.getDestroyed()) {
                this.$t.getView().loadUrl(this.$url);
            }
            return Unit.INSTANCE;
        }
    }

    private final void navigate(WebTab t, String url) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(t, url, null), 3, null);
    }

    private final String currentUrl() {
        WebView view;
        String url;
        WebTab webTab = this.tab;
        if (webTab != null && (view = webTab.getView()) != null && (url = view.getUrl()) != null) {
            if (!StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                url = null;
            }
            if (url != null) {
                return url;
            }
        }
        BrowserPage value = this._page.getValue();
        if (value != null) {
            return value.getUrl();
        }
        return null;
    }

    public final void back() {
        WebView view;
        WebTab webTab = this.tab;
        if (webTab == null || (view = webTab.getView()) == null) {
            return;
        }
        if (!view.canGoBack()) {
            view = null;
        }
        if (view != null) {
            view.goBack();
        }
    }

    public final void forward() {
        WebView view;
        WebTab webTab = this.tab;
        if (webTab == null || (view = webTab.getView()) == null) {
            return;
        }
        if (!view.canGoForward()) {
            view = null;
        }
        if (view != null) {
            view.goForward();
        }
    }

    public final void reload() {
        WebView view;
        WebTab webTab = this.tab;
        if (webTab == null || (view = webTab.getView()) == null) {
            return;
        }
        view.reload();
    }

    public final void stop() {
        WebView view;
        WebTab webTab = this.tab;
        if (webTab != null && (view = webTab.getView()) != null) {
            view.stopLoading();
        }
        refresh();
    }

    public final boolean canGoBackInTab() {
        WebView view;
        WebTab webTab = this.tab;
        return (webTab == null || (view = webTab.getView()) == null || !view.canGoBack()) ? false : true;
    }

    public final boolean systemBack() {
        WebView view;
        WebTab webTab = this.tab;
        if (webTab == null || (view = webTab.getView()) == null) {
            return false;
        }
        if (view.canGoBack()) {
            view.goBack();
            return true;
        }
        if (this.opener != null) {
            closePopup();
            return true;
        }
        closeActiveTab();
        return true;
    }

    public final void closePage() {
        answerPendingRequests();
        stopFind();
        clearFullscreen();
        Collection<Runnable> collectionValues = this.probes.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Handler handler = this.main;
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            handler.removeCallbacks((Runnable) it.next());
        }
        this.probes.clear();
        this.loginFor.clear();
        this.opener = null;
        WebTab webTab = this.tab;
        if (webTab != null) {
            if (this.openTabs.contains(webTab)) {
                webTab = null;
            }
            if (webTab != null) {
                if (this.loans.closing(webTab)) {
                    handedOff(webTab);
                } else {
                    webTab.destroy();
                }
            }
        }
        List<WebTab> list = CollectionsKt.toList(this.openTabs);
        this.openTabs.clear();
        for (WebTab webTab2 : list) {
            if (this.loans.closing(webTab2)) {
                handedOff(webTab2);
            } else {
                webTab2.destroy();
            }
        }
        this.loans.withdraw();
        setTab(null);
        this._page.setValue(null);
        this._dialog.setValue(null);
        publishTabs();
    }

    public final void newTab() {
        if (this.opener != null) {
            closePopup();
        }
        stopFind();
        clearFullscreen();
        newTopTab();
        this._page.setValue(null);
        this._dialog.setValue(null);
    }

    public final void selectTab(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this.openTabs.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WebTab) next).getId(), id));
        WebTab webTab = (WebTab) next;
        if (webTab == null) {
            return;
        }
        if (webTab == this.tab && this.opener == null) {
            return;
        }
        if (this.opener != null) {
            closePopup();
        }
        if (webTab == this.tab) {
            return;
        }
        stopFind();
        exitFullscreen();
        WebTab webTab2 = this.tab;
        if (webTab2 != null && this.loans.closing(webTab2)) {
            this.openTabs.remove(webTab2);
            this.loginFor.remove(webTab2);
            Runnable runnableRemove = this.probes.remove(webTab2);
            if (runnableRemove != null) {
                this.main.removeCallbacks(runnableRemove);
            }
            handedOff(webTab2);
        }
        setTab(webTab);
        showActive();
        publishTabs();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    public final void closeTab(String id) {
        Object next;
        boolean zClosing;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this.openTabs.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WebTab) next).getId(), id));
        WebTab webTab = (WebTab) next;
        if (webTab == null) {
            return;
        }
        if (webTab == this.opener) {
            closePopup();
        }
        if (webTab == this.tab) {
            denyPendingPermissions();
        }
        int iIndexOf = this.openTabs.indexOf(webTab);
        this.openTabs.remove(iIndexOf);
        this.loginFor.remove(webTab);
        Runnable runnableRemove = this.probes.remove(webTab);
        if (runnableRemove != null) {
            this.main.removeCallbacks(runnableRemove);
        }
        if (webTab == this.tab) {
            zClosing = this.loans.closing(webTab);
        } else {
            PageLoans.Loan<WebTab> current = this.loans.getCurrent();
            if ((current != null ? current.getTab() : null) == webTab) {
                zClosing = this.loans.closing(webTab);
            } else {
                zClosing = false;
            }
        }
        if (zClosing) {
            handedOff(webTab);
        } else {
            webTab.destroy();
        }
        if (webTab == this.tab) {
            stopFind();
            clearFullscreen();
            WebTab webTab2 = (WebTab) CollectionsKt.getOrNull(this.openTabs, iIndexOf);
            if (webTab2 == null) {
                webTab2 = (WebTab) CollectionsKt.lastOrNull((List) this.openTabs);
            }
            setTab(webTab2);
            if (this.tab == null) {
                this._page.setValue(null);
                this._dialog.setValue(null);
                this.wrapper.setBaseContext(this.app);
            } else {
                showActive();
            }
        }
        publishTabs();
    }

    public final void closeActiveTab() {
        if (this.opener != null) {
            closePopup();
            return;
        }
        WebTab webTab = this.tab;
        if (webTab != null) {
            closeTab(webTab.getId());
        } else {
            this._page.setValue(null);
            publishTabs();
        }
    }

    private final WebTab newTopTab() {
        WebTab webTabCreateTab = createTab();
        this.openTabs.add(webTabCreateTab);
        setTab(webTabCreateTab);
        this.loginFor.put(webTabCreateTab, null);
        place();
        publishTabs();
        return webTabCreateTab;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    public final void publishTabs() {
        String str;
        WebTab webTab = this.tab;
        MutableStateFlow<List<BrowserTab>> mutableStateFlow = this._tabs;
        ArrayList<WebTab> arrayList = this.openTabs;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (WebTab webTab2 : arrayList) {
            String url = webTab2.getView().getUrl();
            boolean z = false;
            String str2 = null;
            if (url == null || !StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                url = null;
            }
            if (url == null) {
                url = "";
            }
            String str3 = url;
            String title = webTab2.getView().getTitle();
            if (title == null) {
                str = str3;
            } else {
                if (!StringsKt.isBlank(title) && !Intrinsics.areEqual(title, str3)) {
                    str2 = title;
                }
                if (str2 == null) {
                    str = str3;
                } else {
                    str = str2;
                }
            }
            String id = webTab2.getId();
            String strHost = WebUrlPolicy.INSTANCE.host(str3);
            if (webTab2 == webTab) {
                z = true;
            }
            arrayList2.add(new BrowserTab(id, str, str3, strHost, z));
        }
        mutableStateFlow.setValue(arrayList2);
    }

    private final void showActive() {
        WebTab webTab = this.tab;
        if (webTab == null) {
            this._page.setValue(null);
            return;
        }
        place();
        String url = webTab.getView().getUrl();
        if (url == null || url.length() == 0 || Intrinsics.areEqual(url, "about:blank")) {
            this._page.setValue(null);
        } else {
            refresh();
        }
        this._dialog.setValue(webTab.getDialogs().getCurrent());
    }

    public final void startFind() {
        if (this.tab == null) {
            return;
        }
        this._find.setValue(new FindState(true, null, 0, 0, 14, null));
    }

    public final void setFindQuery(String query) {
        WebView view;
        Intrinsics.checkNotNullParameter(query, "query");
        WebTab webTab = this.tab;
        if (webTab == null || (view = webTab.getView()) == null) {
            return;
        }
        String string = StringsKt.trim((CharSequence) query).toString();
        if (string.length() == 0) {
            view.clearMatches();
            this._find.setValue(new FindState(true, null, 0, 0, 14, null));
        } else {
            view.findAllAsync(string);
            this._find.setValue(new FindState(true, query, 0, 0));
        }
    }

    public final void findNext(boolean forward) {
        WebView view;
        WebTab webTab = this.tab;
        if (webTab == null || (view = webTab.getView()) == null) {
            return;
        }
        view.findNext(forward);
    }

    public final void stopFind() {
        WebView view;
        WebTab webTab = this.tab;
        if (webTab != null && (view = webTab.getView()) != null) {
            view.clearMatches();
        }
        this._find.setValue(new FindState(false, null, 0, 0, 15, null));
    }

    public final void exitFullscreen() {
        FullscreenVideo value = this._fullscreen.getValue();
        if (value == null) {
            return;
        }
        this._fullscreen.setValue(null);
        value.getCallback().onCustomViewHidden();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearFullscreen() {
        FullscreenVideo value = this._fullscreen.getValue();
        if (value == null) {
            return;
        }
        this._fullscreen.setValue(null);
        ViewParent parent = value.getView().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(value.getView());
        }
    }

    public final void clearBrowsingData(boolean history, boolean siteData, boolean cache) {
        Object objM9749constructorimpl;
        if (history) {
            this.recent.clear();
        }
        if (siteData) {
            try {
                Result.Companion companion = Result.INSTANCE;
                UserBrowser userBrowser = this;
                WebTab.INSTANCE.cookieManager().removeAllCookies(null);
                WebTab.INSTANCE.cookieManager().flush();
                WebTab.INSTANCE.webStorage().deleteAllData();
                WebViewDatabase.getInstance(this.app).clearHttpAuthUsernamePassword();
                this.sites.clear();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Set<WebTab> setKeySet = this.loginFor.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                this.loginFor.put((WebTab) it.next(), null);
            }
            refresh();
        }
        if (cache) {
            for (WebTab webTab : this.openTabs) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    UserBrowser userBrowser2 = this;
                    webTab.getView().clearCache(true);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
            }
            WebTab webTab2 = this.tab;
            if (webTab2 != null) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    UserBrowser userBrowser3 = this;
                    webTab2.getView().clearCache(true);
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
                Result.m9748boximpl(objM9749constructorimpl);
            }
        }
    }

    private final void handedOff(WebTab t) {
        this.wrapper.setBaseContext(this.app);
        Log.i(TAG, "browser page " + t.getId() + " handed to the task that borrowed it");
    }

    public final AttachedPage.Page pageInfo() {
        String title;
        WebView view;
        String strCurrentUrl = currentUrl();
        if (strCurrentUrl != null) {
            String str = StringsKt.startsWith$default(strCurrentUrl, ProxyConfig.MATCH_HTTP, false, 2, (Object) null) ? strCurrentUrl : null;
            if (str != null) {
                WebTab webTab = this.tab;
                if (webTab == null || (view = webTab.getView()) == null || (title = view.getTitle()) == null || Intrinsics.areEqual(title, str)) {
                    title = null;
                }
                if (title == null) {
                    title = "";
                }
                String str2 = title;
                if (str2.length() == 0) {
                    BrowserPage value = this._page.getValue();
                    String title2 = value != null ? value.getTitle() : null;
                    str2 = title2 != null ? title2 : "";
                }
                return new AttachedPage.Page(str, str2, null, 4, null);
            }
        }
        return null;
    }

    public final void readSelection(final Function1<? super String, Unit> onText) {
        Intrinsics.checkNotNullParameter(onText, "onText");
        WebTab webTab = this.tab;
        if (webTab == null) {
            onText.invoke(null);
        } else {
            webTab.getView().evaluateJavascript(SELECTION_SCRIPT, new ValueCallback() { // from class: com.wangzan101.mika.browser.UserBrowser$$ExternalSyntheticLambda6
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    UserBrowser.readSelection$lambda$44(this.f$0, onText, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readSelection$lambda$44(UserBrowser userBrowser, Function1 function1, String str) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(new JSONArray("[" + str + "]").optString(0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        String str2 = null;
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str3 = (String) objM9749constructorimpl;
        if (str3 != null && !Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL) && !StringsKt.isBlank(str3)) {
            str2 = str3;
        }
        function1.invoke(str2);
    }

    public final void lend(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.loans.offer(conversationId);
    }

    public final PageLoans.Loan<WebTab> claim(String conversationId, String runKey) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        PageLoans<WebTab> pageLoans = this.loans;
        WebTab webTab = this.tab;
        if (webTab == null || webTab.getDestroyed() || webTab.getCrashed()) {
            webTab = null;
        }
        return pageLoans.claim(conversationId, runKey, webTab);
    }

    public final void userTouched() {
        WebTab webTab = this.tab;
        if (webTab != null) {
            this.loans.touched(webTab);
        }
    }

    public final void answerDialog(boolean accept, String text) {
        PageDialogs dialogs;
        PageDialogs dialogs2;
        WebTab webTab = this.tab;
        if (webTab != null && (dialogs2 = webTab.getDialogs()) != null) {
            dialogs2.answer(accept, text);
        }
        MutableStateFlow<PageDialog> mutableStateFlow = this._dialog;
        WebTab webTab2 = this.tab;
        mutableStateFlow.setValue((webTab2 == null || (dialogs = webTab2.getDialogs()) == null) ? null : dialogs.getCurrent());
    }

    public final void noticeShown() {
        this._notice.setValue(null);
    }

    public final PageHosts.Host<ViewGroup, Context> newHost(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new PageHosts.Host<>(activity);
    }

    public final void openHost(PageHosts.Host<ViewGroup, Context> host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.hosts.open(host);
        place();
    }

    public final void hostStarted(PageHosts.Host<ViewGroup, Context> host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.hosts.started(host);
        place();
    }

    public final void setContainer(PageHosts.Host<ViewGroup, Context> host, ViewGroup container) {
        Intrinsics.checkNotNullParameter(host, "host");
        ViewGroup container2 = host.getContainer();
        this.hosts.setContainer(host, container);
        if (container2 != container && container2 != null) {
            container2.removeAllViews();
        }
        place();
    }

    public final void closeHost(PageHosts.Host<ViewGroup, Context> host, boolean keepPage) {
        Intrinsics.checkNotNullParameter(host, "host");
        ViewGroup container = host.getContainer();
        if (container != null) {
            container.removeAllViews();
        }
        if (!this.hosts.close(host) || keepPage) {
            place();
        } else {
            closePage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void place() {
        ViewGroup viewGroup;
        WebTab webTab = this.tab;
        WebView view = webTab != null ? webTab.getView() : null;
        PageHosts.Host<ViewGroup, Context> hostTarget = this.hosts.target();
        ViewGroup container = hostTarget != null ? hostTarget.getContainer() : null;
        if (view == null || container == null) {
            if (view != null) {
                ViewParent parent = view.getParent();
                viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            }
            this.wrapper.setBaseContext(this.app);
            return;
        }
        if (view.getParent() == container) {
            return;
        }
        ViewParent parent2 = view.getParent();
        viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        this.wrapper.setBaseContext(hostTarget.getActivity());
        container.addView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    private final String refusal(String url) {
        if (WebUrlPolicy.INSTANCE.checkNavigable(url) == null) {
            return null;
        }
        return WebUrlPolicy.INSTANCE.external(url) != null ? UiTextKt.tr(R.string.browser_external_link, new Object[0]) : UiTextKt.tr(R.string.browser_bad_scheme, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebTab createTab() {
        MutableContextWrapper mutableContextWrapper = this.wrapper;
        int i = this.tabCount + 1;
        this.tabCount = i;
        final WebTab webTab = new WebTab(mutableContextWrapper, LazyWebPort.UNAVAILABLE + i, OWNER, null, null, 24, null);
        WebSettings settings = webTab.getView().getSettings();
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        webTab.getDevtools().setHandOperated(webTab);
        webTab.getDevtools().setModePolicy(webTab, new Function1() { // from class: com.wangzan101.mika.browser.UserBrowser$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UserBrowser.createTab$lambda$51$lambda$49(this.f$0, webTab, (String) obj));
            }
        });
        webTab.getView().setFindListener(new WebView.FindListener() { // from class: com.wangzan101.mika.browser.UserBrowser$$ExternalSyntheticLambda2
            @Override // android.webkit.WebView.FindListener
            public final void onFindResultReceived(int i2, int i3, boolean z) {
                UserBrowser.createTab$lambda$51$lambda$50(webTab, this, i2, i3, z);
            }
        });
        webTab.setListener(this.listener);
        return webTab;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createTab$lambda$51$lambda$49(UserBrowser userBrowser, WebTab webTab, String str) {
        return BrowserIdentity.INSTANCE.mobile(userBrowser.loginFor.get(webTab) != null, webTab.getDevtools().agentWantsMobile(str), userBrowser.modes.isDesktop(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createTab$lambda$51$lambda$50(WebTab webTab, UserBrowser userBrowser, int i, int i2, boolean z) {
        if (webTab == userBrowser.tab) {
            MutableStateFlow<FindState> mutableStateFlow = userBrowser._find;
            mutableStateFlow.setValue(FindState.copy$default(mutableStateFlow.getValue(), false, null, RangesKt.coerceAtLeast(i2, 0), UserBrowserKt.findMatchIndex(i, i2), 3, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public final void refresh() {
        BrowserPage value;
        WebTab webTab = this.tab;
        if (webTab == null) {
            return;
        }
        WebView view = webTab.getView();
        String url = view.getUrl();
        if (url == null) {
            value = this._page.getValue();
            if (value != null) {
                return;
            } else {
                url = value.getUrl();
            }
        } else {
            if (url.length() <= 0 || Intrinsics.areEqual(url, "about:blank")) {
                url = null;
            }
            if (url == null) {
                value = this._page.getValue();
                if (value != null) {
                    return;
                } else {
                    url = value.getUrl();
                }
            }
        }
        String str = url;
        MutableStateFlow<BrowserPage> mutableStateFlow = this._page;
        String title = view.getTitle();
        if (title == null) {
            title = "";
        }
        String str2 = Intrinsics.areEqual(title, str) ? null : title;
        mutableStateFlow.setValue(new BrowserPage(str, str2 != null ? str2 : "", webTab.getProgress(), webTab.getLoading(), view.canGoBack(), view.canGoForward(), !webTab.getDevtools().isMobile(webTab), this.loginFor.get(webTab)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean closePopup() {
        WebTab webTab = this.opener;
        if (webTab == null) {
            return false;
        }
        denyPendingPermissions();
        this.opener = null;
        stopFind();
        clearFullscreen();
        WebTab webTab2 = this.tab;
        if (webTab2 != null) {
            this.loginFor.remove(webTab2);
            Runnable runnableRemove = this.probes.remove(webTab2);
            if (runnableRemove != null) {
                this.main.removeCallbacks(runnableRemove);
            }
            this.loans.swapped(webTab2, webTab);
            webTab2.destroy();
        }
        setTab(webTab);
        showActive();
        publishTabs();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleProbe(final WebTab t, final int attempt) {
        Runnable runnableRemove = this.probes.remove(t);
        if (runnableRemove != null) {
            this.main.removeCallbacks(runnableRemove);
        }
        final String url = t.getView().getUrl();
        Runnable runnable = new Runnable() { // from class: com.wangzan101.mika.browser.UserBrowser$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                UserBrowser.scheduleProbe$lambda$59(this.f$0, t, url, attempt);
            }
        };
        this.probes.put(t, runnable);
        this.main.postDelayed(runnable, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleProbe$lambda$59(final UserBrowser userBrowser, final WebTab webTab, String str, int i) {
        userBrowser.probes.remove(webTab);
        if (webTab.getDestroyed()) {
            return;
        }
        if (userBrowser.openTabs.contains(webTab) || webTab == userBrowser.tab) {
            if (!webTab.getLoading() && Intrinsics.areEqual(webTab.getView().getUrl(), str)) {
                LoginProbe.INSTANCE.probe(webTab, new Function2() { // from class: com.wangzan101.mika.browser.UserBrowser$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return UserBrowser.scheduleProbe$lambda$59$lambda$58(this.f$0, webTab, (String) obj, (LoginState) obj2);
                    }
                });
            } else if (i < 3) {
                userBrowser.scheduleProbe(webTab, i + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scheduleProbe$lambda$59$lambda$58(UserBrowser userBrowser, WebTab webTab, String host, LoginState state) {
        boolean z;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(state, "state");
        List<SiteEntry> list = userBrowser.sites.list();
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (Intrinsics.areEqual(((SiteEntry) it.next()).getHost(), host)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        String str = userBrowser.loginFor.get(webTab);
        boolean z2 = str != null && BrowserFavorites.INSTANCE.loggedIn(userBrowser.sites.list(), str);
        if (z) {
            userBrowser.sites.loginObserved(host, state);
        } else if (state == LoginState.SignedIn) {
            userBrowser.sites.markLoggedIn(host);
        }
        if (str != null && !z2 && state == LoginState.SignedIn && Intrinsics.areEqual(BrowserFavorites.INSTANCE.siteKey(host), BrowserFavorites.INSTANCE.siteKey(str))) {
            userBrowser._notice.setValue(INSTANCE.getLOGGED_IN_NOTICE());
        }
        Log.i(TAG, "browser login probe " + host + ": " + state + " (known=" + z + ")");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readName(final WebTab t, final String url) {
        final String strHost = WebUrlPolicy.INSTANCE.host(url);
        if (strHost != null && AddressInput.INSTANCE.searchQuery(url, this.searchEngine.getChoices().getValue().getAll()) == null) {
            t.getView().evaluateJavascript(SiteNames.INSTANCE.getSCRIPT(), new ValueCallback() { // from class: com.wangzan101.mika.browser.UserBrowser$$ExternalSyntheticLambda5
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    UserBrowser.readName$lambda$60(t, url, this, strHost, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readName$lambda$60(WebTab webTab, String str, UserBrowser userBrowser, String str2, String str3) {
        Pair<String, String> pair;
        if (webTab.getDestroyed() || (pair = SiteNames.INSTANCE.parse(str3)) == null) {
            return;
        }
        Pair<String, Integer> pairPick = SiteNames.INSTANCE.pick(pair.component1(), pair.component2(), SiteNames.INSTANCE.isHomePage(str));
        if (pairPick == null) {
            return;
        }
        userBrowser.looks.named(str2, pairPick.component1(), pairPick.component2().intValue());
    }

    /* JADX INFO: compiled from: UserBrowser.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/browser/UserBrowser$Companion;", "", "<init>", "()V", "TAG", "", "OWNER", "PROBE_DELAY_MS", "", "PROBE_RETRIES", "", "CONFIRM_WAIT_MS", "MIN_ICON_PX", "MAX_ICON_PX", "LOGGED_IN_NOTICE", "getLOGGED_IN_NOTICE", "()Ljava/lang/String;", "SELECTION_SCRIPT", "existing", "Lcom/wangzan101/mika/browser/UserBrowser;", "instance", "of", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getLOGGED_IN_NOTICE() {
            return UiTextKt.tr(R.string.browser_logged_in, new Object[0]);
        }

        public final UserBrowser existing() {
            return UserBrowser.instance;
        }

        public final UserBrowser of(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            UserBrowser userBrowser = UserBrowser.instance;
            if (userBrowser == null) {
                synchronized (this) {
                    userBrowser = UserBrowser.instance;
                    if (userBrowser == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        userBrowser = new UserBrowser(applicationContext, null);
                        Companion companion = UserBrowser.INSTANCE;
                        UserBrowser.instance = userBrowser;
                    }
                }
            }
            return userBrowser;
        }
    }
}
