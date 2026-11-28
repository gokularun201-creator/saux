package com.wangzan101.mika.cap.web;

import android.webkit.ValueCallback;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.web.PageDigest;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.task.TaskService;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: PageScript.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 S2\u00020\u0001:\u0002RSB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001c\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u001fJ\u0017\u0010 \u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b!J\u000e\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010\u001aJ.\u0010&\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0018\u00010'2\u0006\u0010)\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010*J \u0010+\u001a\u00020,2\u0006\u0010)\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010*J\u001e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020%H\u0086@¢\u0006\u0002\u00101J\u0018\u00102\u001a\u0004\u0018\u00010\t2\u0006\u0010/\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u001fJ\u0010\u00103\u001a\u0004\u0018\u00010(H\u0086@¢\u0006\u0002\u0010\u001aJ \u00104\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010*J\"\u00105\u001a\u0002062\b\u0010)\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010*J(\u00107\u001a\u00020\t2\u0006\u00108\u001a\u00020(2\u0006\u00109\u001a\u00020(2\b\b\u0002\u0010:\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010;J\u0010\u0010<\u001a\u0004\u0018\u00010=H\u0086@¢\u0006\u0002\u0010\u001aJ\u001c\u0010>\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0086@¢\u0006\u0002\u0010\u001aJ\u0010\u0010?\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u001aJ\u0016\u0010@\u001a\u00020\u00192\u0006\u0010A\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u001fJ0\u0010B\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010*J \u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010A\u001a\u00020\t2\u0006\u0010E\u001a\u00020%H\u0082@¢\u0006\u0002\u00101J\u0018\u0010F\u001a\u0004\u0018\u00010D2\u0006\u0010G\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010\u001fJ\"\u0010H\u001a\u0004\u0018\u00010\t2\u0006\u0010I\u001a\u00020\t2\b\b\u0002\u0010E\u001a\u00020%H\u0082@¢\u0006\u0002\u00101J \u0010J\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0018\u00010'2\b\u0010K\u001a\u0004\u0018\u00010DH\u0002J\b\u0010L\u001a\u00020\tH\u0002J\u0018\u0010M\u001a\u00020\t2\u0006\u0010N\u001a\u00020\t2\u0006\u0010O\u001a\u00020\tH\u0002J\u0010\u0010P\u001a\u00020\t2\u0006\u0010Q\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0012\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006T"}, d2 = {"Lcom/wangzan101/mika/cap/web/PageScript;", "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "useDocumentStart", "", "<init>", "(Lcom/wangzan101/mika/cap/web/WebTab;Z)V", "value", "", "bridgeName", "getBridgeName$app_release", "()Ljava/lang/String;", "secret", TaskService.EXTRA_SOURCE, "getSource", "source$delegate", "Lkotlin/Lazy;", "bootstrap", "getBootstrap", "documentStartRegistered", "documentStart", "getDocumentStart", "()Z", "install", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "present", "inject", "tree", "key", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refNodesExpression", "refNodesExpression$app_release", "facts", "Lcom/wangzan101/mika/cap/web/PageFacts;", "mutationCount", "", "centerOf", "Lkotlin/Pair;", "", "ref", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hitTest", "Lcom/wangzan101/mika/cap/web/HitResult;", "readBlob", "Lcom/wangzan101/mika/cap/web/PageScript$Blob;", ImagesContract.URL, "maxBytes", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadName", "navStatus", "isActive", "fieldValue", "Lcom/wangzan101/mika/cap/web/FieldValue;", "readPage", "maxChars", "offset", "scroll", "(IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "digest", "Lkotlinx/serialization/json/JsonObject;", "contentSample", "startLazy", "endLazy", HelperHandoff.KEY_TOKEN, "scrollState", "poll", "Lkotlinx/serialization/json/JsonElement;", "timeoutMs", NotificationCompat.CATEGORY_CALL, "expr", "raw", "js", "pair", "e", "nextToken", "error", "code", "message", "quote", "s", "Blob", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageScript {
    private static final String ASSET = "web/page.js";
    private static final long BLOB_TIMEOUT_MS = 30000;
    private static final long CALL_TIMEOUT_MS = 5000;
    public static final String DEFAULT_KEY = "default";
    private static final String EMPTY_TREE = "{\"els\":[],\"vw\":0,\"vh\":0,\"dpr\":1,\"trunc\":false,\"mut\":0}";
    private static final long LAZY_TIMEOUT_MS = 5000;
    private static final int MAX_NAMED_URL_CHARS = 100000;
    private static final int MAX_READ_CHARS = 30000;
    private static final long POLL_MS = 100;
    private static final long READ_TIMEOUT_MS = 15000;
    private volatile String bridgeName;
    private boolean documentStart;
    private boolean documentStartRegistered;
    private volatile String secret;

    /* JADX INFO: renamed from: source$delegate, reason: from kotlin metadata */
    private final Lazy source;
    private final WebTab tab;
    private final boolean useDocumentStart;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {0, 0, 1}, l = {251, 255}, m = NotificationCompat.CATEGORY_CALL, n = {"expr", "attempt", "expr"}, s = {"L$0", "I$2", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.call(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$centerOf$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {118}, m = "centerOf", n = {}, s = {})
    static final class C10521 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10521(Continuation<? super C10521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.centerOf(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$contentSample$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {215}, m = "contentSample", n = {}, s = {})
    static final class C10531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10531(Continuation<? super C10531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.contentSample(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$digest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {0, 1, 2}, l = {208, 209, 210}, m = "digest", n = {HelperHandoff.KEY_TOKEN, HelperHandoff.KEY_TOKEN, "r"}, s = {"L$0", "L$0", "L$0"})
    static final class C10541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10541(Continuation<? super C10541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.digest(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$downloadName$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {170}, m = "downloadName", n = {}, s = {})
    static final class C10551 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10551(Continuation<? super C10551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.downloadName(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$facts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {110}, m = "facts", n = {}, s = {})
    static final class C10561 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10561(Continuation<? super C10561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.facts(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$fieldValue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {181}, m = "fieldValue", n = {}, s = {})
    static final class C10571 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10571(Continuation<? super C10571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.fieldValue(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$hitTest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {121}, m = "hitTest", n = {}, s = {})
    static final class C10581 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10581(Continuation<? super C10581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.hitTest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$install$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {70, 79, 79}, m = "install", n = {}, s = {})
    static final class C10591 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10591(Continuation<? super C10591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.install(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$isActive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {178}, m = "isActive", n = {}, s = {})
    static final class C10601 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10601(Continuation<? super C10601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.isActive(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$mutationCount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {115}, m = "mutationCount", n = {}, s = {})
    static final class C10611 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10611(Continuation<? super C10611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.mutationCount(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$navStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {174}, m = "navStatus", n = {}, s = {})
    static final class C10621 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10621(Continuation<? super C10621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.navStatus(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$poll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {0, 0, 1, 1}, l = {238, 241}, m = "poll", n = {HelperHandoff.KEY_TOKEN, "end", HelperHandoff.KEY_TOKEN, "end"}, s = {"L$0", "J$0", "L$0", "J$0"})
    static final class C10631 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10631(Continuation<? super C10631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.poll(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$present$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {83}, m = "present", n = {}, s = {})
    static final class C10641 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10641(Continuation<? super C10641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.present(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$readBlob$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {0, 0, 2, 2, 7, 7, 7}, l = {144, 160, 145, 160, 160, 160, 160, 151, 160, 160, 160, 160}, m = "readBlob", n = {HelperHandoff.KEY_TOKEN, "maxBytes", HelperHandoff.KEY_TOKEN, "maxBytes", HelperHandoff.KEY_TOKEN, "meta", "chunks"}, s = {"L$0", "J$0", "L$0", "J$0", "L$0", "L$1", "L$2"})
    static final class C10661 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C10661(Continuation<? super C10661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.readBlob(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$readPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {0, 1}, l = {196, 197, 199}, m = "readPage", n = {HelperHandoff.KEY_TOKEN, HelperHandoff.KEY_TOKEN}, s = {"L$0", "L$0"})
    static final class C10671 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10671(Continuation<? super C10671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.readPage(0, 0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$scrollState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {233}, m = "scrollState", n = {}, s = {})
    static final class C10681 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10681(Continuation<? super C10681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.scrollState(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$startLazy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {0, 1}, l = {222, 223}, m = "startLazy", n = {HelperHandoff.KEY_TOKEN, HelperHandoff.KEY_TOKEN}, s = {"L$0", "L$0"})
    static final class C10691 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10691(Continuation<? super C10691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.startLazy(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$tree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {TaskService.REQUEST_CLOSE_KEPT}, m = "tree", n = {}, s = {})
    static final class C10701 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10701(Continuation<? super C10701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.tree(null, this);
        }
    }

    public PageScript(WebTab tab, boolean z) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.tab = tab;
        this.useDocumentStart = z;
        this.bridgeName = INSTANCE.newBridgeName();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.secret = string;
        this.source = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.web.PageScript$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PageScript.source_delegate$lambda$1(this.f$0);
            }
        });
    }

    public /* synthetic */ PageScript(WebTab webTab, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webTab, (i & 2) != 0 ? true : z);
    }

    /* JADX INFO: renamed from: getBridgeName$app_release, reason: from getter */
    public final String getBridgeName() {
        return this.bridgeName;
    }

    private final String getSource() {
        return (String) this.source.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String source_delegate$lambda$1(PageScript pageScript) throws IOException {
        InputStream inputStreamOpen = pageScript.tab.getView().getContext().getAssets().open(ASSET);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            return text;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBootstrap() {
        return "(\n" + getSource() + "\n)(" + quote(this.bridgeName) + "," + quote(this.secret) + ")";
    }

    public final boolean getDocumentStart() {
        return this.documentStart;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$install$2, reason: invalid class name */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript$install$2", f = "PageScript.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PageScript.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!PageScript.this.documentStartRegistered) {
                    PageScript.this.documentStartRegistered = true;
                    if (PageScript.this.useDocumentStart && WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT)) {
                        WebViewCompat.addDocumentStartJavaScript(PageScript.this.tab.getView(), PageScript.this.getBootstrap(), SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES));
                        PageScript.this.documentStart = true;
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object install(Continuation<? super Unit> continuation) {
        C10591 c10591;
        if (continuation instanceof C10591) {
            c10591 = (C10591) continuation;
            if ((c10591.label & Integer.MIN_VALUE) != 0) {
                c10591.label -= Integer.MIN_VALUE;
            } else {
                c10591 = new C10591(continuation);
            }
        } else {
            c10591 = new C10591(continuation);
        }
        Object objPresent = c10591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10591.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPresent);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            c10591.label = 1;
            if (BuildersKt.withContext(main, anonymousClass2, c10591) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(objPresent);
            } else if (i == 2) {
                ResultKt.throwOnFailure(objPresent);
                if (!((Boolean) objPresent).booleanValue()) {
                    return Unit.INSTANCE;
                }
                c10591.label = 3;
                if (inject(c10591) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objPresent);
            }
            return Unit.INSTANCE;
        }
        c10591.label = 2;
        objPresent = present(c10591);
        if (objPresent == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (!((Boolean) objPresent).booleanValue()) {
            return Unit.INSTANCE;
        }
        c10591.label = 3;
        if (inject(c10591) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object present(Continuation<? super Boolean> continuation) {
        C10641 c10641;
        if (continuation instanceof C10641) {
            c10641 = (C10641) continuation;
            if ((c10641.label & Integer.MIN_VALUE) != 0) {
                c10641.label -= Integer.MIN_VALUE;
            } else {
                c10641 = new C10641(continuation);
            }
        } else {
            c10641 = new C10641(continuation);
        }
        C10641 c10642 = c10641;
        Object objRaw$default = c10642.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10642.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRaw$default);
            String str = "(function(){var g=window[" + quote(this.bridgeName) + "];return typeof g==='function'&&!!g(" + quote(this.secret) + ");})()";
            c10642.label = 1;
            objRaw$default = raw$default(this, str, 0L, c10642, 2, null);
            if (objRaw$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRaw$default);
        }
        return Boxing.boxBoolean(Intrinsics.areEqual(objRaw$default, "true"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object inject(Continuation<? super Unit> continuation) {
        if (!this.documentStart) {
            this.bridgeName = INSTANCE.newBridgeName();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.secret = string;
        }
        Object objRaw$default = raw$default(this, getBootstrap(), 0L, continuation, 2, null);
        return objRaw$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRaw$default : Unit.INSTANCE;
    }

    public static /* synthetic */ Object tree$default(PageScript pageScript, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "default";
        }
        return pageScript.tree(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object tree(String str, Continuation<? super String> continuation) {
        C10701 c10701;
        String strQuote;
        String string;
        if (continuation instanceof C10701) {
            c10701 = (C10701) continuation;
            if ((c10701.label & Integer.MIN_VALUE) != 0) {
                c10701.label -= Integer.MIN_VALUE;
            } else {
                c10701 = new C10701(continuation);
            }
        } else {
            c10701 = new C10701(continuation);
        }
        Object objCall = c10701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10701.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCall);
            if (str == null || (strQuote = quote(str)) == null) {
                strQuote = AbstractJsonLexerKt.NULL;
            }
            c10701.label = 1;
            objCall = call("tree(" + strQuote + ")", c10701);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCall);
        }
        JsonElement jsonElement = (JsonElement) objCall;
        if (jsonElement != null) {
            if (!(jsonElement instanceof JsonObject)) {
                jsonElement = null;
            }
            if (jsonElement != null && (string = jsonElement.toString()) != null) {
                return string;
            }
        }
        return EMPTY_TREE;
    }

    public final String refNodesExpression$app_release(String key) {
        String strQuote;
        String strQuote2 = quote(this.bridgeName);
        String strQuote3 = quote(this.secret);
        if (key == null || (strQuote = quote(key)) == null) {
            strQuote = AbstractJsonLexerKt.NULL;
        }
        return "(function(){var g=window[" + strQuote2 + "];var m=typeof g==='function'&&g(" + strQuote3 + ");return m?m.refNodes(" + strQuote + "):null;})()";
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object facts(Continuation<? super PageFacts> continuation) {
        C10561 c10561;
        JsonPrimitive jsonPrimitive;
        String content;
        if (continuation instanceof C10561) {
            c10561 = (C10561) continuation;
            if ((c10561.label & Integer.MIN_VALUE) != 0) {
                c10561.label -= Integer.MIN_VALUE;
            } else {
                c10561 = new C10561(continuation);
            }
        } else {
            c10561 = new C10561(continuation);
        }
        Object objCall = c10561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10561.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCall);
            c10561.label = 1;
            objCall = call("facts()", c10561);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCall);
        }
        JsonObject jsonObject = objCall instanceof JsonObject ? (JsonObject) objCall : null;
        boolean zAreEqual = false;
        if (jsonObject == null) {
            return new PageFacts(false, CollectionsKt.emptyList());
        }
        Object obj = jsonObject.get((Object) "frames");
        Iterable<JsonElement> iterableEmptyList = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : iterableEmptyList) {
            JsonPrimitive jsonPrimitive2 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive2 == null) {
                content = null;
            } else {
                if (!jsonPrimitive2.getIsString()) {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    content = jsonPrimitive2.getContent();
                } else {
                    content = null;
                }
            }
            if (content != null) {
                arrayList.add(content);
            }
        }
        ArrayList arrayList2 = arrayList;
        JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) HintConstants.AUTOFILL_HINT_PASSWORD);
        if (jsonElement2 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) != null) {
            zAreEqual = Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(true));
        }
        return new PageFacts(zAreEqual, arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object mutationCount(Continuation<? super Long> continuation) {
        C10611 c10611;
        if (continuation instanceof C10611) {
            c10611 = (C10611) continuation;
            if ((c10611.label & Integer.MIN_VALUE) != 0) {
                c10611.label -= Integer.MIN_VALUE;
            } else {
                c10611 = new C10611(continuation);
            }
        } else {
            c10611 = new C10611(continuation);
        }
        Object objCall = c10611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10611.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCall);
            c10611.label = 1;
            objCall = call("mutationCount()", c10611);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCall);
        }
        JsonPrimitive jsonPrimitive = objCall instanceof JsonPrimitive ? (JsonPrimitive) objCall : null;
        return Boxing.boxLong(jsonPrimitive != null ? JsonElementKt.getLong(jsonPrimitive) : 0L);
    }

    public static /* synthetic */ Object centerOf$default(PageScript pageScript, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "default";
        }
        return pageScript.centerOf(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object centerOf(String str, String str2, Continuation<? super Pair<Integer, Integer>> continuation) {
        C10521 c10521;
        if (continuation instanceof C10521) {
            c10521 = (C10521) continuation;
            if ((c10521.label & Integer.MIN_VALUE) != 0) {
                c10521.label -= Integer.MIN_VALUE;
            } else {
                c10521 = new C10521(continuation);
            }
        } else {
            c10521 = new C10521(continuation);
        }
        Object objCall = c10521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10521.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCall);
            String str3 = "centerOf(" + quote(str) + "," + quote(str2) + ")";
            c10521.L$0 = this;
            c10521.label = 1;
            objCall = call(str3, c10521);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (PageScript) c10521.L$0;
            ResultKt.throwOnFailure(objCall);
        }
        return this.pair((JsonElement) objCall);
    }

    public static /* synthetic */ Object hitTest$default(PageScript pageScript, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "default";
        }
        return pageScript.hitTest(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object hitTest(String str, String str2, Continuation<? super HitResult> continuation) {
        C10581 c10581;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        if (continuation instanceof C10581) {
            c10581 = (C10581) continuation;
            if ((c10581.label & Integer.MIN_VALUE) != 0) {
                c10581.label -= Integer.MIN_VALUE;
            } else {
                c10581 = new C10581(continuation);
            }
        } else {
            c10581 = new C10581(continuation);
        }
        Object objCall = c10581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10581.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCall);
            String str3 = "hitTest(" + quote(str) + "," + quote(str2) + ")";
            c10581.label = 1;
            objCall = call(str3, c10581);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCall);
        }
        String content = null;
        JsonObject jsonObject = objCall instanceof JsonObject ? (JsonObject) objCall : null;
        if (jsonObject == null) {
            return HitResult.Gone.INSTANCE;
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "k");
        String content2 = (jsonElement == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : jsonPrimitive2.getContent();
        if (content2 != null) {
            int iHashCode = content2.hashCode();
            if (iHashCode != -1962582373) {
                if (iHashCode != 103315) {
                    if (iHashCode == 346845663 && content2.equals(WebScreen.OBSCURED)) {
                        JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "by");
                        if (jsonElement2 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) != null) {
                            content = jsonPrimitive.getContent();
                        }
                        if (content == null) {
                            content = "";
                        }
                        return new HitResult.Obscured(content);
                    }
                } else if (content2.equals("hit")) {
                    Object obj = jsonObject.get((Object) "x");
                    Intrinsics.checkNotNull(obj);
                    int i2 = JsonElementKt.getInt(JsonElementKt.getJsonPrimitive((JsonElement) obj));
                    Object obj2 = jsonObject.get((Object) "y");
                    Intrinsics.checkNotNull(obj2);
                    return new HitResult.Hit(i2, JsonElementKt.getInt(JsonElementKt.getJsonPrimitive((JsonElement) obj2)));
                }
            } else if (content2.equals(WebScreen.OFFSCREEN)) {
                return HitResult.Offscreen.INSTANCE;
            }
        }
        return HitResult.Gone.INSTANCE;
    }

    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/web/PageScript$Blob;", "", "Ok", "Failed", "Lcom/wangzan101/mika/cap/web/PageScript$Blob$Failed;", "Lcom/wangzan101/mika/cap/web/PageScript$Blob$Ok;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Blob {

        /* JADX INFO: compiled from: PageScript.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/web/PageScript$Blob$Ok;", "Lcom/wangzan101/mika/cap/web/PageScript$Blob;", "mime", "", "bytes", "", "<init>", "(Ljava/lang/String;[B)V", "getMime", "()Ljava/lang/String;", "getBytes", "()[B", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements Blob {
            public static final int $stable = 8;
            private final byte[] bytes;
            private final String mime;

            public Ok(String str, byte[] bytes) {
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                this.mime = str;
                this.bytes = bytes;
            }

            public final byte[] getBytes() {
                return this.bytes;
            }

            public final String getMime() {
                return this.mime;
            }
        }

        /* JADX INFO: compiled from: PageScript.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/web/PageScript$Blob$Failed;", "Lcom/wangzan101/mika/cap/web/PageScript$Blob;", "error", "", "<init>", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Failed implements Blob {
            public static final int $stable = 0;
            private final String error;

            public Failed(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final String getError() {
                return this.error;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0256 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x025b A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:17:0x006e, B:102:0x0257, B:104:0x025b, B:107:0x0261, B:110:0x0268, B:127:0x02d2, B:129:0x02da, B:131:0x02e4, B:134:0x02ea, B:136:0x02f0, B:139:0x02f9, B:141:0x02fd, B:142:0x030c, B:144:0x0310, B:150:0x0345, B:151:0x034a, B:113:0x0272, B:97:0x0219, B:99:0x021f, B:115:0x0278, B:121:0x02a5, B:24:0x009d, B:47:0x0132, B:49:0x0136, B:52:0x013c, B:58:0x0164, B:60:0x016e, B:63:0x0174, B:66:0x0184, B:68:0x0190, B:71:0x0196, B:75:0x019e, B:81:0x01c4, B:83:0x01ce, B:86:0x01d4, B:88:0x01da, B:90:0x01f0, B:152:0x034b, B:28:0x00b3, B:38:0x00fa, B:44:0x0122), top: B:167:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x025e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0261 A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:17:0x006e, B:102:0x0257, B:104:0x025b, B:107:0x0261, B:110:0x0268, B:127:0x02d2, B:129:0x02da, B:131:0x02e4, B:134:0x02ea, B:136:0x02f0, B:139:0x02f9, B:141:0x02fd, B:142:0x030c, B:144:0x0310, B:150:0x0345, B:151:0x034a, B:113:0x0272, B:97:0x0219, B:99:0x021f, B:115:0x0278, B:121:0x02a5, B:24:0x009d, B:47:0x0132, B:49:0x0136, B:52:0x013c, B:58:0x0164, B:60:0x016e, B:63:0x0174, B:66:0x0184, B:68:0x0190, B:71:0x0196, B:75:0x019e, B:81:0x01c4, B:83:0x01ce, B:86:0x01d4, B:88:0x01da, B:90:0x01f0, B:152:0x034b, B:28:0x00b3, B:38:0x00fa, B:44:0x0122), top: B:167:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0272 A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:17:0x006e, B:102:0x0257, B:104:0x025b, B:107:0x0261, B:110:0x0268, B:127:0x02d2, B:129:0x02da, B:131:0x02e4, B:134:0x02ea, B:136:0x02f0, B:139:0x02f9, B:141:0x02fd, B:142:0x030c, B:144:0x0310, B:150:0x0345, B:151:0x034a, B:113:0x0272, B:97:0x0219, B:99:0x021f, B:115:0x0278, B:121:0x02a5, B:24:0x009d, B:47:0x0132, B:49:0x0136, B:52:0x013c, B:58:0x0164, B:60:0x016e, B:63:0x0174, B:66:0x0184, B:68:0x0190, B:71:0x0196, B:75:0x019e, B:81:0x01c4, B:83:0x01ce, B:86:0x01d4, B:88:0x01da, B:90:0x01f0, B:152:0x034b, B:28:0x00b3, B:38:0x00fa, B:44:0x0122), top: B:167:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0278 A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #1 {all -> 0x00b7, blocks: (B:17:0x006e, B:102:0x0257, B:104:0x025b, B:107:0x0261, B:110:0x0268, B:127:0x02d2, B:129:0x02da, B:131:0x02e4, B:134:0x02ea, B:136:0x02f0, B:139:0x02f9, B:141:0x02fd, B:142:0x030c, B:144:0x0310, B:150:0x0345, B:151:0x034a, B:113:0x0272, B:97:0x0219, B:99:0x021f, B:115:0x0278, B:121:0x02a5, B:24:0x009d, B:47:0x0132, B:49:0x0136, B:52:0x013c, B:58:0x0164, B:60:0x016e, B:63:0x0174, B:66:0x0184, B:68:0x0190, B:71:0x0196, B:75:0x019e, B:81:0x01c4, B:83:0x01ce, B:86:0x01d4, B:88:0x01da, B:90:0x01f0, B:152:0x034b, B:28:0x00b3, B:38:0x00fa, B:44:0x0122), top: B:167:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x02a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:99:0x021f A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:17:0x006e, B:102:0x0257, B:104:0x025b, B:107:0x0261, B:110:0x0268, B:127:0x02d2, B:129:0x02da, B:131:0x02e4, B:134:0x02ea, B:136:0x02f0, B:139:0x02f9, B:141:0x02fd, B:142:0x030c, B:144:0x0310, B:150:0x0345, B:151:0x034a, B:113:0x0272, B:97:0x0219, B:99:0x021f, B:115:0x0278, B:121:0x02a5, B:24:0x009d, B:47:0x0132, B:49:0x0136, B:52:0x013c, B:58:0x0164, B:60:0x016e, B:63:0x0174, B:66:0x0184, B:68:0x0190, B:71:0x0196, B:75:0x019e, B:81:0x01c4, B:83:0x01ce, B:86:0x01d4, B:88:0x01da, B:90:0x01f0, B:152:0x034b, B:28:0x00b3, B:38:0x00fa, B:44:0x0122), top: B:167:0x0033 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x0254 -> B:102:0x0257). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object readBlob(java.lang.String r22, long r23, kotlin.coroutines.Continuation<? super com.wangzan101.mika.cap.web.PageScript.Blob> r25) {
        /*
            Method dump skipped, instruction units count: 956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.PageScript.readBlob(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object downloadName(String str, Continuation<? super String> continuation) {
        C10551 c10551;
        if (continuation instanceof C10551) {
            c10551 = (C10551) continuation;
            if ((c10551.label & Integer.MIN_VALUE) != 0) {
                c10551.label -= Integer.MIN_VALUE;
            } else {
                c10551 = new C10551(continuation);
            }
        } else {
            c10551 = new C10551(continuation);
        }
        Object objCall = c10551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10551.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCall);
            if (str.length() > 100000) {
                return null;
            }
            String str2 = "downloadName(" + quote(str) + ")";
            c10551.label = 1;
            objCall = call(str2, c10551);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCall);
        }
        JsonPrimitive jsonPrimitive = objCall instanceof JsonPrimitive ? (JsonPrimitive) objCall : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object navStatus(Continuation<? super Integer> continuation) {
        C10621 c10621;
        if (continuation instanceof C10621) {
            c10621 = (C10621) continuation;
            if ((c10621.label & Integer.MIN_VALUE) != 0) {
                c10621.label -= Integer.MIN_VALUE;
            } else {
                c10621 = new C10621(continuation);
            }
        } else {
            c10621 = new C10621(continuation);
        }
        Object objCall = c10621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10621.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCall);
            c10621.label = 1;
            objCall = call("navStatus()", c10621);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCall);
        }
        JsonPrimitive jsonPrimitive = objCall instanceof JsonPrimitive ? (JsonPrimitive) objCall : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    public static /* synthetic */ Object isActive$default(PageScript pageScript, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "default";
        }
        return pageScript.isActive(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object isActive(String str, String str2, Continuation<? super Boolean> continuation) {
        C10601 c10601;
        if (continuation instanceof C10601) {
            c10601 = (C10601) continuation;
            if ((c10601.label & Integer.MIN_VALUE) != 0) {
                c10601.label -= Integer.MIN_VALUE;
            } else {
                c10601 = new C10601(continuation);
            }
        } else {
            c10601 = new C10601(continuation);
        }
        Object objCall = c10601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10601.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCall);
            String str3 = "isActive(" + quote(str) + "," + quote(str2) + ")";
            c10601.label = 1;
            objCall = call(str3, c10601);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCall);
        }
        JsonPrimitive jsonPrimitive = objCall instanceof JsonPrimitive ? (JsonPrimitive) objCall : null;
        return Boxing.boxBoolean(jsonPrimitive != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(true)) : false);
    }

    public static /* synthetic */ Object fieldValue$default(PageScript pageScript, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "default";
        }
        return pageScript.fieldValue(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fieldValue(String str, String str2, Continuation<? super FieldValue> continuation) {
        C10571 c10571;
        String strQuote;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        if (continuation instanceof C10571) {
            c10571 = (C10571) continuation;
            if ((c10571.label & Integer.MIN_VALUE) != 0) {
                c10571.label -= Integer.MIN_VALUE;
            } else {
                c10571 = new C10571(continuation);
            }
        } else {
            c10571 = new C10571(continuation);
        }
        Object objCall = c10571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10571.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCall);
            if (str == null || (strQuote = quote(str)) == null) {
                strQuote = AbstractJsonLexerKt.NULL;
            }
            String str3 = "fieldValue(" + strQuote + "," + quote(str2) + ")";
            c10571.label = 1;
            objCall = call(str3, c10571);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCall);
        }
        String content = null;
        JsonObject jsonObject = objCall instanceof JsonObject ? (JsonObject) objCall : null;
        if (jsonObject == null) {
            return FieldValue.NotAField.INSTANCE;
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "k");
        String content2 = (jsonElement == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : jsonPrimitive2.getContent();
        if (Intrinsics.areEqual(content2, HintConstants.AUTOFILL_HINT_PASSWORD)) {
            Object obj = jsonObject.get((Object) "len");
            Intrinsics.checkNotNull(obj);
            return new FieldValue.Password(JsonElementKt.getInt(JsonElementKt.getJsonPrimitive((JsonElement) obj)));
        }
        if (!Intrinsics.areEqual(content2, "text")) {
            return FieldValue.NotAField.INSTANCE;
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "v");
        if (jsonElement2 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) != null) {
            content = jsonPrimitive.getContent();
        }
        if (content == null) {
            content = "";
        }
        return new FieldValue.Text(content);
    }

    public static /* synthetic */ Object readPage$default(PageScript pageScript, int i, int i2, boolean z, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        return pageScript.readPage(i, i2, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readPage(int i, int i2, boolean z, Continuation<? super String> continuation) {
        C10671 c10671;
        String str;
        JsonElement jsonElement;
        String str2;
        if (continuation instanceof C10671) {
            c10671 = (C10671) continuation;
            if ((c10671.label & Integer.MIN_VALUE) != 0) {
                c10671.label -= Integer.MIN_VALUE;
            } else {
                c10671 = new C10671(continuation);
            }
        } else {
            c10671 = new C10671(continuation);
        }
        Object objPoll = c10671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c10671.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objPoll);
            String strNextToken = nextToken();
            int iCoerceIn = RangesKt.coerceIn(i, 1, 30000);
            String str3 = "startRead(" + quote(strNextToken) + "," + iCoerceIn + "," + RangesKt.coerceAtLeast(i2, 0) + "," + z + ")";
            c10671.L$0 = strNextToken;
            c10671.label = 1;
            Object objCall = call(str3, c10671);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
            objPoll = objCall;
            str = strNextToken;
        } else {
            if (i3 == 1) {
                str = (String) c10671.L$0;
                ResultKt.throwOnFailure(objPoll);
            } else if (i3 == 2) {
                str = (String) c10671.L$0;
                ResultKt.throwOnFailure(objPoll);
                jsonElement = (JsonElement) objPoll;
                if (jsonElement == null) {
                    str2 = "discard(" + quote(str) + ")";
                    c10671.L$0 = null;
                    c10671.label = 3;
                    if (call(str2, c10671) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return jsonElement.toString();
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objPoll);
            }
            return error("read_failed", "page did not finish reading");
        }
        if (objPoll == null) {
            return error("read_failed", "page script unavailable");
        }
        c10671.L$0 = str;
        c10671.label = 2;
        objPoll = poll(str, 15000L, c10671);
        if (objPoll == coroutine_suspended) {
            return coroutine_suspended;
        }
        jsonElement = (JsonElement) objPoll;
        if (jsonElement == null) {
            str2 = "discard(" + quote(str) + ")";
            c10671.L$0 = null;
            c10671.label = 3;
            if (call(str2, c10671) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return error("read_failed", "page did not finish reading");
        }
        return jsonElement.toString();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object digest(Continuation<? super JsonObject> continuation) {
        C10541 c10541;
        String str;
        JsonElement jsonElement;
        String str2;
        JsonElement jsonElement2;
        JsonObject jsonObject;
        if (continuation instanceof C10541) {
            c10541 = (C10541) continuation;
            if ((c10541.label & Integer.MIN_VALUE) != 0) {
                c10541.label -= Integer.MIN_VALUE;
            } else {
                c10541 = new C10541(continuation);
            }
        } else {
            c10541 = new C10541(continuation);
        }
        Object objPoll = c10541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10541.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPoll);
            String strNextToken = nextToken();
            String str3 = "startDigest(" + quote(strNextToken) + "," + PageDigest.INSTANCE.getScriptOptions() + ")";
            c10541.L$0 = strNextToken;
            c10541.label = 1;
            Object objCall = call(str3, c10541);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strNextToken;
            objPoll = objCall;
        } else {
            if (i == 1) {
                str = (String) c10541.L$0;
                ResultKt.throwOnFailure(objPoll);
            } else {
                if (i == 2) {
                    str = (String) c10541.L$0;
                    ResultKt.throwOnFailure(objPoll);
                    jsonElement = (JsonElement) objPoll;
                    if (jsonElement == null) {
                        str2 = "discard(" + quote(str) + ")";
                        c10541.L$0 = jsonElement;
                        c10541.label = 3;
                        if (call(str2, c10541) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        jsonElement2 = jsonElement;
                    }
                    if (jsonElement instanceof JsonObject) {
                        jsonObject = (JsonObject) jsonElement;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject == null && jsonObject.get((Object) "error") == null) {
                        return jsonObject;
                    }
                    return null;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jsonElement2 = (JsonElement) c10541.L$0;
                ResultKt.throwOnFailure(objPoll);
            }
            jsonElement = jsonElement2;
            if (jsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) jsonElement;
            } else {
                jsonObject = null;
            }
            if (jsonObject == null) {
                return null;
            }
            return null;
        }
        if (objPoll == null) {
            return null;
        }
        c10541.L$0 = str;
        c10541.label = 2;
        objPoll = poll(str, 15000L, c10541);
        if (objPoll == coroutine_suspended) {
            return coroutine_suspended;
        }
        jsonElement = (JsonElement) objPoll;
        if (jsonElement == null) {
            str2 = "discard(" + quote(str) + ")";
            c10541.L$0 = jsonElement;
            c10541.label = 3;
            if (call(str2, c10541) == coroutine_suspended) {
                return coroutine_suspended;
            }
            jsonElement2 = jsonElement;
            jsonElement = jsonElement2;
        }
        if (jsonElement instanceof JsonObject) {
            jsonObject = (JsonObject) jsonElement;
        } else {
            jsonObject = null;
        }
        if (jsonObject == null) {
            return null;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object contentSample(Continuation<? super Pair<Integer, Integer>> continuation) {
        C10531 c10531;
        Object objM9749constructorimpl;
        if (continuation instanceof C10531) {
            c10531 = (C10531) continuation;
            if ((c10531.label & Integer.MIN_VALUE) != 0) {
                c10531.label -= Integer.MIN_VALUE;
            } else {
                c10531 = new C10531(continuation);
            }
        } else {
            c10531 = new C10531(continuation);
        }
        Object objCall = c10531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10531.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objCall);
                Result.Companion companion = Result.INSTANCE;
                PageScript pageScript = this;
                c10531.L$0 = this;
                c10531.label = 1;
                objCall = call("contentSample()", c10531);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (PageScript) c10531.L$0;
                ResultKt.throwOnFailure(objCall);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(this.pair((JsonElement) objCall));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object startLazy(Continuation<? super String> continuation) {
        C10691 c10691;
        String strNextToken;
        Object objCall;
        if (continuation instanceof C10691) {
            c10691 = (C10691) continuation;
            if ((c10691.label & Integer.MIN_VALUE) != 0) {
                c10691.label -= Integer.MIN_VALUE;
            } else {
                c10691 = new C10691(continuation);
            }
        } else {
            c10691 = new C10691(continuation);
        }
        Object obj = c10691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10691.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            strNextToken = nextToken();
            String str = "startLazy(" + quote(strNextToken) + ")";
            c10691.L$0 = strNextToken;
            c10691.label = 1;
            objCall = call(str, c10691);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) c10691.L$0;
                ResultKt.throwOnFailure(obj);
                return str2;
            }
            String str3 = (String) c10691.L$0;
            ResultKt.throwOnFailure(obj);
            objCall = obj;
            strNextToken = str3;
        }
        if (objCall == null) {
            return null;
        }
        c10691.L$0 = strNextToken;
        c10691.label = 2;
        return poll(strNextToken, 5000L, c10691) == coroutine_suspended ? coroutine_suspended : strNextToken;
    }

    public final Object endLazy(String str, Continuation<? super Unit> continuation) {
        Object objCall = call("endLazy(" + quote(str) + ")", continuation);
        return objCall == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCall : Unit.INSTANCE;
    }

    public static /* synthetic */ Object scrollState$default(PageScript pageScript, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "default";
        }
        return pageScript.scrollState(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object scrollState(String str, String str2, Continuation<? super Pair<Integer, Integer>> continuation) {
        C10681 c10681;
        String strQuote;
        if (continuation instanceof C10681) {
            c10681 = (C10681) continuation;
            if ((c10681.label & Integer.MIN_VALUE) != 0) {
                c10681.label -= Integer.MIN_VALUE;
            } else {
                c10681 = new C10681(continuation);
            }
        } else {
            c10681 = new C10681(continuation);
        }
        Object objCall = c10681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10681.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCall);
            if (str == null || (strQuote = quote(str)) == null) {
                strQuote = AbstractJsonLexerKt.NULL;
            }
            String str3 = "scrollState(" + strQuote + "," + quote(str2) + ")";
            c10681.L$0 = this;
            c10681.label = 1;
            objCall = call(str3, c10681);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (PageScript) c10681.L$0;
            ResultKt.throwOnFailure(objCall);
        }
        return this.pair((JsonElement) objCall);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x009e -> B:13:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object poll(java.lang.String r9, long r10, kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonElement> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.wangzan101.mika.cap.web.PageScript.C10631
            if (r0 == 0) goto L14
            r0 = r12
            com.wangzan101.mika.cap.web.PageScript$poll$1 r0 = (com.wangzan101.mika.cap.web.PageScript.C10631) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            com.wangzan101.mika.cap.web.PageScript$poll$1 r0 = new com.wangzan101.mika.cap.web.PageScript$poll$1
            r0.<init>(r12)
        L19:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L36
            long r9 = r0.J$0
            java.lang.Object r11 = r0.L$0
            java.lang.String r11 = (java.lang.String) r11
            kotlin.ResultKt.throwOnFailure(r12)
        L33:
            r6 = r9
            r9 = r11
            goto L50
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            long r9 = r0.J$0
            java.lang.Object r11 = r0.L$0
            java.lang.String r11 = (java.lang.String) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L80
        L48:
            kotlin.ResultKt.throwOnFailure(r12)
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 + r10
        L50:
            long r10 = java.lang.System.currentTimeMillis()
            int r10 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r10 >= 0) goto La1
            java.lang.String r10 = r8.quote(r9)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "take("
            r11.<init>(r12)
            java.lang.StringBuilder r10 = r11.append(r10)
            java.lang.String r11 = ")"
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r10 = r10.toString()
            r0.L$0 = r9
            r0.J$0 = r6
            r0.label = r5
            java.lang.Object r12 = r8.call(r10, r0)
            if (r12 != r1) goto L7e
            return r1
        L7e:
            r11 = r9
            r9 = r6
        L80:
            kotlinx.serialization.json.JsonElement r12 = (kotlinx.serialization.json.JsonElement) r12
            if (r12 == 0) goto L89
            boolean r2 = r12 instanceof kotlinx.serialization.json.JsonNull
            if (r2 != 0) goto L89
            return r12
        L89:
            com.wangzan101.mika.cap.web.WebTab r12 = r8.tab
            boolean r12 = r12.getCrashed()
            if (r12 == 0) goto L92
            return r3
        L92:
            r0.L$0 = r11
            r0.J$0 = r9
            r0.label = r4
            r6 = 100
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r6, r0)
            if (r12 != r1) goto L33
            return r1
        La1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.PageScript.poll(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX WARN: Code duplicated, block: B:50:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
    /* JADX WARN: Code duplicated, block: B:54:0x011a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0114 -> B:52:0x0115). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x011a -> B:53:0x0117). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object call(java.lang.String r17, kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonElement> r18) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.PageScript.call(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object raw$default(PageScript pageScript, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 5000;
        }
        return pageScript.raw(str, j, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$raw$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript$raw$2", f = "PageScript.kt", i = {}, l = {264}, m = "invokeSuspend", n = {}, s = {})
    static final class C10652 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $js;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10652(String str, Continuation<? super C10652> continuation) {
            super(2, continuation);
            this.$js = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PageScript.this.new C10652(this.$js, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C10652) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageScript$raw$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PageScript.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageScript$raw$2$1", f = "PageScript.kt", i = {}, l = {303}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            final /* synthetic */ String $js;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ PageScript this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PageScript pageScript, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = pageScript;
                this.$js = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$js, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PageScript pageScript = this.this$0;
                    String str = this.$js;
                    this.L$0 = pageScript;
                    this.L$1 = str;
                    this.label = 1;
                    AnonymousClass1 anonymousClass1 = this;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass1), 1);
                    cancellableContinuationImpl.initCancellability();
                    final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                    pageScript.tab.getView().evaluateJavascript(str, new ValueCallback() { // from class: com.wangzan101.mika.cap.web.PageScript$raw$2$1$1$1
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(String str2) {
                            CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl2;
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m9749constructorimpl(str2));
                        }
                    });
                    obj = cancellableContinuationImpl.getResult();
                    if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                    }
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(PageScript.this, this.$js, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object raw(String str, long j, Continuation<? super String> continuation) {
        if (this.tab.getCrashed()) {
            return null;
        }
        return TimeoutKt.withTimeoutOrNull(j, new C10652(str, null), continuation);
    }

    private final Pair<Integer, Integer> pair(JsonElement e) {
        JsonArray jsonArray = e instanceof JsonArray ? (JsonArray) e : null;
        if (jsonArray != null && jsonArray.size() == 2) {
            return TuplesKt.to(Integer.valueOf(JsonElementKt.getInt(JsonElementKt.getJsonPrimitive(jsonArray.get(0)))), Integer.valueOf(JsonElementKt.getInt(JsonElementKt.getJsonPrimitive(jsonArray.get(1)))));
        }
        return null;
    }

    private final String nextToken() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String quote(String s) {
        return JsonElementKt.JsonPrimitive(s).toString();
    }

    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/cap/web/PageScript$Companion;", "", "<init>", "()V", "newBridgeName", "", "ASSET", "MAX_NAMED_URL_CHARS", "", "DEFAULT_KEY", "MAX_READ_CHARS", "READ_TIMEOUT_MS", "", "LAZY_TIMEOUT_MS", "BLOB_TIMEOUT_MS", "CALL_TIMEOUT_MS", "POLL_MS", "EMPTY_TREE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String newBridgeName() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return "_" + StringsKt.take(StringsKt.replace$default(string, "-", "", false, 4, (Object) null), 16);
        }
    }

    private final String error(String code, String message) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", code);
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", message);
        return jsonObjectBuilder.build().toString();
    }
}
