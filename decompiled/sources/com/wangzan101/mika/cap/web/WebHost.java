package com.wangzan101.mika.cap.web;

import android.app.Presentation;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.proactive.LearnRunner;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: WebHost.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 :2\u00020\u0001:\u00029:B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010\u0013\u001a\u00020\u0015J\u000e\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\b\u0018\u00010\u0012R\u00020\u0000H\u0002J\u000e\u0010/\u001a\b\u0018\u00010\u0012R\u00020\u0000H\u0002J\b\u00100\u001a\u0004\u0018\u000101J\b\u00102\u001a\u0004\u0018\u000103J\b\u00104\u001a\u00020(H\u0016J\u001c\u00105\u001a\u00020(2\n\u00106\u001a\u00060\u0012R\u00020\u00002\u0006\u0010,\u001a\u000207H\u0002J\b\u00108\u001a\u00020(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0018\u00010\u0012R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0018\u00010\u0012R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00060\u0012R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u001f\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001e\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006;"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebHost;", "Ljava/io/Closeable;", "context", "Landroid/content/Context;", "widthPx", "", "heightPx", "densityDpi", "<init>", "(Landroid/content/Context;III)V", "phoneWidth", "phoneHeight", "phoneDpi", "frameThread", "Landroid/os/HandlerThread;", "frameHandler", "Landroid/os/Handler;", "phone", "Lcom/wangzan101/mika/cap/web/WebHost$Layer;", "desktop", "phoneFailed", "", "desktopFailed", "active", "width", "getWidth", "()I", "height", "getHeight", "displayId", "getDisplayId", "mode", "Lcom/wangzan101/mika/cap/web/HostMode;", "getMode", "()Lcom/wangzan101/mika/cap/web/HostMode;", "value", AppsAfterTask.KEY_CLOSED, "getClosed", "()Z", HelperHandoff.METHOD_ATTACH, "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "detach", "view", "Landroid/webkit/WebView;", "phoneLayer", "desktopLayer", "latestFrame", "Landroid/graphics/Bitmap;", "latestFramePng", "", AppAfterTask.CLOSE, "layoutDetached", "l", "Landroid/view/View;", "checkMain", "Layer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebHost implements Closeable {
    private static final long FRAME_INTERVAL_MS = 100;
    private static final String PHONE_NAME = "mika-web";
    private static final String TAG = "MikaWebHost";
    private volatile Layer active;
    private volatile boolean closed;
    private final Context context;
    private Layer desktop;
    private boolean desktopFailed;
    private final Handler frameHandler;
    private final HandlerThread frameThread;
    private Layer phone;
    private final int phoneDpi;
    private boolean phoneFailed;
    private final int phoneHeight;
    private final int phoneWidth;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public WebHost(Context context, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.phoneWidth = i;
        this.phoneHeight = i2;
        this.phoneDpi = i3;
        checkMain();
        HandlerThread handlerThread = new HandlerThread("mika-web-frames");
        handlerThread.start();
        this.frameThread = handlerThread;
        this.frameHandler = new Handler(handlerThread.getLooper());
        try {
            Layer layerDesktopLayer = desktopLayer();
            if (layerDesktopLayer == null) {
                layerDesktopLayer = new Layer(this, i, i2, i3, PHONE_NAME);
                this.phone = layerDesktopLayer;
            }
            this.active = layerDesktopLayer;
        } catch (Throwable th) {
            this.frameThread.quitSafely();
            this.frameThread.join();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebHost.kt */
    @Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010L\u001a\u0004\u0018\u00010\u00162\u0006\u0010M\u001a\u00020NH\u0002J\u0012\u0010O\u001a\u0004\u0018\u00010\u00162\u0006\u0010M\u001a\u00020NH\u0002J\b\u0010P\u001a\u0004\u0018\u00010-J\u0006\u0010Q\u001a\u00020RJ\u0010\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020\u000eH\u0002J\b\u0010U\u001a\u00020RH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u000209X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010D\u001a\u0004\u0018\u00010EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0011\u0010J\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bK\u0010\u000b¨\u0006V"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebHost$Layer;", "", "width", "", "height", "dpi", "name", "", "<init>", "(Lcom/wangzan101/mika/cap/web/WebHost;IIILjava/lang/String;)V", "getWidth", "()I", "getHeight", "reader", "Landroid/media/ImageReader;", "getReader", "()Landroid/media/ImageReader;", "virtualDisplay", "Landroid/hardware/display/VirtualDisplay;", "getVirtualDisplay", "()Landroid/hardware/display/VirtualDisplay;", "container", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "mode", "Lcom/wangzan101/mika/cap/web/HostMode;", "getMode", "()Lcom/wangzan101/mika/cap/web/HostMode;", "presentation", "Landroid/app/Presentation;", "getPresentation", "()Landroid/app/Presentation;", "setPresentation", "(Landroid/app/Presentation;)V", "windowManager", "Landroid/view/WindowManager;", "getWindowManager", "()Landroid/view/WindowManager;", "setWindowManager", "(Landroid/view/WindowManager;)V", "frameLock", "getFrameLock", "()Ljava/lang/Object;", "frame", "Landroid/graphics/Bitmap;", "getFrame", "()Landroid/graphics/Bitmap;", "setFrame", "(Landroid/graphics/Bitmap;)V", "pendingImage", "Landroid/media/Image;", "getPendingImage", "()Landroid/media/Image;", "setPendingImage", "(Landroid/media/Image;)V", "copyScheduled", "", "getCopyScheduled", "()Z", "setCopyScheduled", "(Z)V", "lastCopyAt", "", "getLastCopyAt", "()J", "setLastCopyAt", "(J)V", "scratch", "Ljava/nio/ByteBuffer;", "getScratch", "()Ljava/nio/ByteBuffer;", "setScratch", "(Ljava/nio/ByteBuffer;)V", "displayId", "getDisplayId", "showPresentation", "display", "Landroid/view/Display;", "addWindow", "copy", "release", "", "onFrame", "r", "copyPending", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    final class Layer {
        private final FrameLayout container;
        private boolean copyScheduled;
        private Bitmap frame;
        private final Object frameLock;
        private final int height;
        private long lastCopyAt;
        private final HostMode mode;
        private Image pendingImage;
        private Presentation presentation;
        private final ImageReader reader;
        private ByteBuffer scratch;
        final /* synthetic */ WebHost this$0;
        private final VirtualDisplay virtualDisplay;
        private final int width;
        private WindowManager windowManager;

        public Layer(WebHost webHost, int i, int i2, int i3, String name) throws Throwable {
            VirtualDisplay virtualDisplayCreateVirtualDisplay;
            FrameLayout frameLayoutAddWindow;
            Object objM9749constructorimpl;
            Object objM9749constructorimpl2;
            Intrinsics.checkNotNullParameter(name, "name");
            this.this$0 = webHost;
            this.width = i;
            this.height = i2;
            ImageReader imageReaderNewInstance = ImageReader.newInstance(i, i2, 1, 3);
            Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
            this.reader = imageReaderNewInstance;
            this.frameLock = new Object();
            Unit unit = null;
            try {
                imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.wangzan101.mika.cap.web.WebHost$Layer$$ExternalSyntheticLambda0
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) {
                        WebHost.Layer._init_$lambda$0(this.f$0, imageReader);
                    }
                }, webHost.frameHandler);
                virtualDisplayCreateVirtualDisplay = ((DisplayManager) webHost.context.getSystemService(DisplayManager.class)).createVirtualDisplay(name, i, i2, i3, imageReaderNewInstance.getSurface(), 0);
                if (virtualDisplayCreateVirtualDisplay == null) {
                    throw new IllegalStateException("createVirtualDisplay returned null".toString());
                }
                try {
                    Display display = virtualDisplayCreateVirtualDisplay.getDisplay();
                    HostMode hostMode = HostMode.Detached;
                    Intrinsics.checkNotNull(display);
                    FrameLayout frameLayoutShowPresentation = showPresentation(display);
                    if (frameLayoutShowPresentation != null) {
                        hostMode = HostMode.Presentation;
                    } else {
                        frameLayoutShowPresentation = null;
                    }
                    if (frameLayoutShowPresentation == null) {
                        frameLayoutAddWindow = addWindow(display);
                        if (frameLayoutAddWindow != null) {
                            hostMode = HostMode.WindowManager;
                        } else {
                            frameLayoutAddWindow = null;
                        }
                        frameLayoutShowPresentation = frameLayoutAddWindow;
                    } else {
                        frameLayoutAddWindow = null;
                    }
                    if (frameLayoutShowPresentation == null) {
                        try {
                            Log.w(WebHost.TAG, "web tabs run detached: pages may not fully render");
                            frameLayoutShowPresentation = new FrameLayout(webHost.context);
                            frameLayoutShowPresentation.setLayoutParams(new ViewGroup.LayoutParams(frameLayoutShowPresentation.getWidth(), frameLayoutShowPresentation.getHeight()));
                        } catch (Throwable th) {
                            th = th;
                        }
                    }
                    this.virtualDisplay = virtualDisplayCreateVirtualDisplay;
                    this.container = frameLayoutShowPresentation;
                    this.mode = hostMode;
                    frameLayoutShowPresentation.setTag(webHost);
                    Log.i(WebHost.TAG, "web host " + name + " on display " + virtualDisplayCreateVirtualDisplay.getDisplay().getDisplayId() + " mode=" + hostMode + StringUtils.SPACE + i + "x" + i2 + LearnRunner.KEY_SINCE + i3);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    frameLayoutAddWindow = null;
                }
            } catch (Throwable th3) {
                th = th3;
                virtualDisplayCreateVirtualDisplay = null;
                frameLayoutAddWindow = null;
            }
            this.reader.setOnImageAvailableListener(null, null);
            Presentation presentation = this.presentation;
            if (presentation != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    presentation.dismiss();
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th4));
                }
                Result.m9748boximpl(objM9749constructorimpl);
            }
            FrameLayout frameLayout = frameLayoutAddWindow;
            if (frameLayout != null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    WindowManager windowManager = this.windowManager;
                    if (windowManager != null) {
                        windowManager.removeViewImmediate(frameLayout);
                        unit = Unit.INSTANCE;
                    }
                    objM9749constructorimpl2 = Result.m9749constructorimpl(unit);
                } catch (Throwable th5) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th5));
                }
                Result.m9748boximpl(objM9749constructorimpl2);
            }
            if (virtualDisplayCreateVirtualDisplay != null) {
                virtualDisplayCreateVirtualDisplay.release();
            }
            this.reader.close();
            throw th;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public final ImageReader getReader() {
            return this.reader;
        }

        public final VirtualDisplay getVirtualDisplay() {
            return this.virtualDisplay;
        }

        public final FrameLayout getContainer() {
            return this.container;
        }

        public final HostMode getMode() {
            return this.mode;
        }

        public final Presentation getPresentation() {
            return this.presentation;
        }

        public final void setPresentation(Presentation presentation) {
            this.presentation = presentation;
        }

        public final WindowManager getWindowManager() {
            return this.windowManager;
        }

        public final void setWindowManager(WindowManager windowManager) {
            this.windowManager = windowManager;
        }

        public final Object getFrameLock() {
            return this.frameLock;
        }

        public final Bitmap getFrame() {
            return this.frame;
        }

        public final void setFrame(Bitmap bitmap) {
            this.frame = bitmap;
        }

        public final Image getPendingImage() {
            return this.pendingImage;
        }

        public final void setPendingImage(Image image) {
            this.pendingImage = image;
        }

        public final boolean getCopyScheduled() {
            return this.copyScheduled;
        }

        public final void setCopyScheduled(boolean z) {
            this.copyScheduled = z;
        }

        public final long getLastCopyAt() {
            return this.lastCopyAt;
        }

        public final void setLastCopyAt(long j) {
            this.lastCopyAt = j;
        }

        public final ByteBuffer getScratch() {
            return this.scratch;
        }

        public final void setScratch(ByteBuffer byteBuffer) {
            this.scratch = byteBuffer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(Layer layer, ImageReader imageReader) {
            Intrinsics.checkNotNull(imageReader);
            layer.onFrame(imageReader);
        }

        public final int getDisplayId() {
            return this.virtualDisplay.getDisplay().getDisplayId();
        }

        private final FrameLayout showPresentation(Display display) {
            Presentation presentation;
            Unit unit;
            try {
                presentation = new Presentation(this.this$0.context, display);
                try {
                    FrameLayout frameLayout = new FrameLayout(presentation.getContext());
                    presentation.setContentView(frameLayout);
                    presentation.show();
                    this.presentation = presentation;
                    return frameLayout;
                } catch (Exception e) {
                    e = e;
                    Log.w(WebHost.TAG, "Presentation on private display failed, trying WindowManager", e);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        if (presentation != null) {
                            presentation.dismiss();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m9749constructorimpl(unit);
                        return null;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                        return null;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                presentation = null;
            }
        }

        private final FrameLayout addWindow(Display display) {
            if (Build.VERSION.SDK_INT < 30) {
                return null;
            }
            try {
                Context contextCreateWindowContext = this.this$0.context.createDisplayContext(display).createWindowContext(2030, null);
                Intrinsics.checkNotNullExpressionValue(contextCreateWindowContext, "createWindowContext(...)");
                WindowManager windowManager = (WindowManager) contextCreateWindowContext.getSystemService(WindowManager.class);
                FrameLayout frameLayout = new FrameLayout(contextCreateWindowContext);
                windowManager.addView(frameLayout, new WindowManager.LayoutParams(-1, -1, 2030, 0, -1));
                this.windowManager = windowManager;
                return frameLayout;
            } catch (Exception e) {
                Log.w(WebHost.TAG, "WindowManager on private display failed, falling back to detached WebView", e);
                return null;
            }
        }

        public final Bitmap copy() {
            Bitmap bitmapCreateBitmap;
            synchronized (this.frameLock) {
                Bitmap bitmap = this.frame;
                bitmapCreateBitmap = bitmap != null ? Bitmap.createBitmap(bitmap, 0, 0, this.width, this.height) : null;
            }
            return bitmapCreateBitmap;
        }

        public final void release() {
            Object objM9749constructorimpl;
            Object objM9749constructorimpl2;
            this.reader.setOnImageAvailableListener(null, null);
            Image image = this.pendingImage;
            if (image != null) {
                image.close();
            }
            this.pendingImage = null;
            Presentation presentation = this.presentation;
            if (presentation != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Layer layer = this;
                    presentation.dismiss();
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Result.m9748boximpl(objM9749constructorimpl);
            }
            this.container.removeAllViews();
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Layer layer2 = this;
                    windowManager.removeViewImmediate(this.container);
                    objM9749constructorimpl2 = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m9748boximpl(objM9749constructorimpl2);
            }
            this.virtualDisplay.release();
            this.reader.close();
            synchronized (this.frameLock) {
                Bitmap bitmap = this.frame;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.frame = null;
                Unit unit = Unit.INSTANCE;
            }
        }

        private final void onFrame(ImageReader r) {
            try {
                Image imageAcquireLatestImage = r.acquireLatestImage();
                if (imageAcquireLatestImage == null) {
                    return;
                }
                Image image = this.pendingImage;
                if (image != null) {
                    image.close();
                }
                this.pendingImage = imageAcquireLatestImage;
                if (this.copyScheduled) {
                    return;
                }
                this.copyScheduled = true;
                this.this$0.frameHandler.postDelayed(new Runnable() { // from class: com.wangzan101.mika.cap.web.WebHost$Layer$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.copyPending();
                    }
                }, RangesKt.coerceAtLeast(100 - (SystemClock.uptimeMillis() - this.lastCopyAt), 0L));
            } catch (Throwable th) {
                Log.w(WebHost.TAG, "frame acquire failed", th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:28:0x006b A[Catch: all -> 0x008b, TryCatch #1 {, blocks: (B:8:0x001d, B:10:0x0021, B:12:0x0027, B:19:0x0047, B:21:0x0058, B:30:0x007f, B:22:0x005e, B:24:0x0062, B:29:0x0071, B:28:0x006b, B:15:0x0032, B:17:0x003e, B:18:0x0041), top: B:45:0x001d, outer: #2 }] */
        public final void copyPending() {
            ByteBuffer byteBufferAllocateDirect;
            this.copyScheduled = false;
            Image image = this.pendingImage;
            if (image == null) {
                return;
            }
            this.pendingImage = null;
            try {
                Image.Plane plane = image.getPlanes()[0];
                int rowStride = plane.getRowStride() / plane.getPixelStride();
                synchronized (this.frameLock) {
                    Bitmap bitmap = this.frame;
                    if (bitmap == null || bitmap.getWidth() != rowStride || bitmap.getHeight() != image.getHeight()) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rowStride, image.getHeight(), Bitmap.Config.ARGB_8888);
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "also(...)");
                        bitmap = bitmapCreateBitmap;
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    int byteCount = bitmap.getByteCount();
                    if (buffer.remaining() >= byteCount) {
                        bitmap.copyPixelsFromBuffer(buffer);
                    } else {
                        ByteBuffer byteBuffer = this.scratch;
                        if (byteBuffer == null) {
                            byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteCount);
                            this.scratch = byteBufferAllocateDirect;
                        } else {
                            byteBufferAllocateDirect = byteBuffer.capacity() == byteCount ? byteBuffer : null;
                            if (byteBufferAllocateDirect == null) {
                                byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteCount);
                                this.scratch = byteBufferAllocateDirect;
                            }
                        }
                        byteBufferAllocateDirect.clear();
                        byteBufferAllocateDirect.put(buffer);
                        byteBufferAllocateDirect.rewind();
                        bitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                    }
                    this.frame = bitmap;
                    Unit unit = Unit.INSTANCE;
                }
                this.lastCopyAt = SystemClock.uptimeMillis();
            } catch (Throwable th) {
                try {
                    Log.w(WebHost.TAG, "frame copy failed", th);
                } finally {
                    image.close();
                }
            }
        }
    }

    public final int getWidth() {
        return this.active.getWidth();
    }

    public final int getHeight() {
        return this.active.getHeight();
    }

    public final int getDisplayId() {
        return this.active.getDisplayId();
    }

    public final HostMode getMode() {
        return this.active.getMode();
    }

    public final boolean getClosed() {
        return this.closed;
    }

    public static /* synthetic */ void attach$default(WebHost webHost, WebTab webTab, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = webTab.getDevtools().wantsDesktopHost(webTab.getView());
        }
        webHost.attach(webTab, z);
    }

    public final void attach(WebTab tab, boolean desktop) {
        Layer layerPhoneLayer;
        Intrinsics.checkNotNullParameter(tab, "tab");
        WebView view = tab.getView();
        checkMain();
        if (this.closed) {
            return;
        }
        if (desktop) {
            layerPhoneLayer = desktopLayer();
            if (layerPhoneLayer == null) {
                layerPhoneLayer = phoneLayer();
            }
        } else {
            layerPhoneLayer = phoneLayer();
            if (layerPhoneLayer == null) {
                layerPhoneLayer = desktopLayer();
            }
        }
        if (layerPhoneLayer == null) {
            layerPhoneLayer = this.active;
        }
        if (view.getParent() == layerPhoneLayer.getContainer()) {
            this.active = layerPhoneLayer;
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        for (Layer layer : CollectionsKt.listOfNotNull((Object[]) new Layer[]{this.phone, this.desktop})) {
            if (layer != layerPhoneLayer) {
                layer.getContainer().removeAllViews();
            }
        }
        layerPhoneLayer.getContainer().removeAllViews();
        WebView webView = view;
        layerPhoneLayer.getContainer().addView(webView, new FrameLayout.LayoutParams(-1, -1));
        this.active = layerPhoneLayer;
        if (layerPhoneLayer.getMode() == HostMode.Detached) {
            layoutDetached(layerPhoneLayer, webView);
        }
    }

    public final void detach(WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        checkMain();
        for (Layer layer : CollectionsKt.listOfNotNull((Object[]) new Layer[]{this.phone, this.desktop})) {
            if (view.getParent() == layer.getContainer()) {
                layer.getContainer().removeView(view);
            }
        }
    }

    private final Layer phoneLayer() {
        Layer layer = this.phone;
        if (layer != null) {
            return layer;
        }
        if (this.phoneFailed) {
            return null;
        }
        try {
            Layer layer2 = new Layer(this, this.phoneWidth, this.phoneHeight, this.phoneDpi, PHONE_NAME);
            this.phone = layer2;
            return layer2;
        } catch (Throwable th) {
            Log.w(TAG, "phone-size web display failed; mobile pages use the desktop-size display", th);
            this.phoneFailed = true;
            return null;
        }
    }

    private final Layer desktopLayer() {
        Layer layer = this.desktop;
        if (layer != null) {
            return layer;
        }
        if (this.desktopFailed) {
            return null;
        }
        try {
            Layer layer2 = new Layer(this, 1280, 800, 160, "mika-web-desktop");
            this.desktop = layer2;
            return layer2;
        } catch (Throwable th) {
            Log.w(TAG, "desktop-size web display failed; desktop pages use the phone-size display", th);
            this.desktopFailed = true;
            return null;
        }
    }

    public final Bitmap latestFrame() {
        return this.active.copy();
    }

    public final byte[] latestFramePng() throws IOException {
        Bitmap bitmapCopy = this.active.copy();
        if (bitmapCopy == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
            bitmapCopy.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
            bitmapCopy.recycle();
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            return byteArray;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ImageReader reader;
        ImageReader reader2;
        checkMain();
        if (this.closed) {
            return;
        }
        this.closed = true;
        Layer layer = this.phone;
        if (layer != null && (reader2 = layer.getReader()) != null) {
            reader2.setOnImageAvailableListener(null, null);
        }
        Layer layer2 = this.desktop;
        if (layer2 != null && (reader = layer2.getReader()) != null) {
            reader.setOnImageAvailableListener(null, null);
        }
        this.frameThread.quitSafely();
        this.frameThread.join();
        Layer layer3 = this.phone;
        if (layer3 != null) {
            layer3.release();
        }
        Layer layer4 = this.desktop;
        if (layer4 != null) {
            layer4.release();
        }
    }

    private final void layoutDetached(Layer l, View view) {
        l.getContainer().measure(View.MeasureSpec.makeMeasureSpec(l.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(l.getHeight(), 1073741824));
        l.getContainer().layout(0, 0, l.getWidth(), l.getHeight());
        view.requestLayout();
    }

    private final void checkMain() {
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("WebHost must be used on the main thread".toString());
        }
    }

    /* JADX INFO: compiled from: WebHost.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebHost$Companion;", "", "<init>", "()V", "TAG", "", "FRAME_INTERVAL_MS", "", "PHONE_NAME", "followMode", "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void followMode(WebTab tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            Object parent = tab.getView().getParent();
            View view = parent instanceof View ? (View) parent : null;
            Object tag = view != null ? view.getTag() : null;
            WebHost webHost = tag instanceof WebHost ? (WebHost) tag : null;
            if (webHost == null) {
                return;
            }
            WebHost.attach$default(webHost, tab, false, 2, null);
        }
    }
}
