package com.wangzan101.mika.cap.phone.display;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.hardware.display.DisplayManager;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.task.ui.TaskReportViewModel;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AgentDisplay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ&\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010;J\b\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020=H\u0002J\b\u0010?\u001a\u0004\u0018\u00010@J\r\u0010A\u001a\u0004\u0018\u00010*¢\u0006\u0002\u0010BJ\b\u0010C\u001a\u0004\u0018\u00010\u001fJ\u0006\u0010D\u001a\u00020=J\b\u0010E\u001a\u00020=H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u001b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0014R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0014R\u0014\u00103\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0014R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;", "", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "bufferWidth", "", "bufferHeight", "dpi", "displayManager", "Landroid/hardware/display/DisplayManager;", "<init>", "(Lcom/wangzan101/mika/shell/IMikaShell;IIILandroid/hardware/display/DisplayManager;)V", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", "reader", "Landroid/media/ImageReader;", "displayId", "getDisplayId", "()I", "geometry", "Lcom/wangzan101/mika/cap/phone/display/DisplayFrameGeometry;", "getGeometry", "()Lcom/wangzan101/mika/cap/phone/display/DisplayFrameGeometry;", "width", "getWidth", "height", "getHeight", "_frames", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroid/graphics/Bitmap;", "frames", "Lkotlinx/coroutines/flow/StateFlow;", "getFrames", "()Lkotlinx/coroutines/flow/StateFlow;", "frameLock", "fullFrame", "hasFrame", "", "frameGeometry", "lastProcessedAt", "", "pending", "frameTimestampNanos", "released", "paint", "Landroid/graphics/Paint;", "previewLimit", "previewWidth", "getPreviewWidth$app_release", "previewHeight", "getPreviewHeight$app_release", "process", "Ljava/lang/Runnable;", "resize", "newWidth", "newHeight", "newDpi", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "schedule", "", "processLatest", "latestFramePng", "", "lastFrameAt", "()Ljava/lang/Long;", "latestFrameBitmap", "release", "closeLocal", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgentDisplay {

    @Deprecated
    public static final long FRAME_INTERVAL_MS = 100;

    @Deprecated
    public static final String TAG = "AgentDisplay";
    private final MutableStateFlow<Bitmap> _frames;
    private volatile int bufferHeight;
    private volatile int bufferWidth;
    private final int displayId;
    private final DisplayManager displayManager;
    private int dpi;
    private DisplayFrameGeometry frameGeometry;
    private final Object frameLock;
    private long frameTimestampNanos;
    private final StateFlow<Bitmap> frames;
    private Bitmap fullFrame;
    private final Handler handler;
    private boolean hasFrame;
    private long lastProcessedAt;
    private final Paint paint;
    private boolean pending;
    private int previewLimit;
    private final Runnable process;
    private ImageReader reader;
    private volatile boolean released;
    private final IMikaShell shell;
    private final HandlerThread thread;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public AgentDisplay(IMikaShell shell, int i, int i2, int i3, DisplayManager displayManager) {
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(displayManager, "displayManager");
        this.shell = shell;
        this.bufferWidth = i;
        this.bufferHeight = i2;
        this.dpi = i3;
        this.displayManager = displayManager;
        HandlerThread handlerThread = new HandlerThread("agent-display");
        handlerThread.start();
        this.thread = handlerThread;
        Handler handler = new Handler(handlerThread.getLooper());
        this.handler = handler;
        ImageReader imageReaderNewInstance = ImageReader.newInstance(this.bufferWidth, this.bufferHeight, 1, 2);
        Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
        this.reader = imageReaderNewInstance;
        MutableStateFlow<Bitmap> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._frames = MutableStateFlow;
        this.frames = FlowKt.asStateFlow(MutableStateFlow);
        this.frameLock = new Object();
        this.frameGeometry = new DisplayFrameGeometry(this.bufferWidth, this.bufferHeight, 0);
        this.paint = new Paint(2);
        this.previewLimit = TaskReportViewModel.TRANSITION_MS;
        this.process = new Runnable() { // from class: com.wangzan101.mika.cap.phone.display.AgentDisplay$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AgentDisplay.process$lambda$3(this.f$0);
            }
        };
        try {
            int iCreateDisplay = shell.createDisplay(this.reader.getSurface(), this.bufferWidth, this.bufferHeight, this.dpi);
            if (iCreateDisplay < 0) {
                closeLocal();
                throw new IllegalStateException("createDisplay failed");
            }
            this.displayId = iCreateDisplay;
            this.reader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.wangzan101.mika.cap.phone.display.AgentDisplay$$ExternalSyntheticLambda2
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    this.f$0.schedule();
                }
            }, handler);
            handler.post(new Runnable() { // from class: com.wangzan101.mika.cap.phone.display.AgentDisplay$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.schedule();
                }
            });
        } catch (Throwable th) {
            closeLocal();
            throw th;
        }
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DisplayFrameGeometry getGeometry() {
        int i = this.bufferWidth;
        int i2 = this.bufferHeight;
        Display display = this.displayManager.getDisplay(this.displayId);
        return new DisplayFrameGeometry(i, i2, display != null ? display.getRotation() : 0);
    }

    public final int getWidth() {
        return getGeometry().getWidth();
    }

    public final int getHeight() {
        return getGeometry().getHeight();
    }

    public final StateFlow<Bitmap> getFrames() {
        return this.frames;
    }

    public final int getPreviewWidth$app_release() {
        DisplayFrameGeometry geometry = getGeometry();
        return geometry.previewSize(geometry.previewWidth(this.previewLimit)).getFirst().intValue();
    }

    public final int getPreviewHeight$app_release() {
        DisplayFrameGeometry geometry = getGeometry();
        return geometry.previewSize(geometry.previewWidth(this.previewLimit)).getSecond().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void process$lambda$3(AgentDisplay agentDisplay) {
        agentDisplay.pending = false;
        agentDisplay.lastProcessedAt = SystemClock.uptimeMillis();
        agentDisplay.processLatest();
    }

    public final Object resize(final int i, final int i2, final int i3, Continuation<? super Boolean> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        if (this.released || !this.handler.post(new Runnable() { // from class: com.wangzan101.mika.cap.phone.display.AgentDisplay$resize$2$posted$1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                boolean z = false;
                if (this.this$0.released) {
                    Continuation<Boolean> continuation2 = safeContinuation2;
                    Result.Companion companion = Result.INSTANCE;
                    continuation2.resumeWith(Result.m9749constructorimpl(false));
                    return;
                }
                DisplayFrameGeometry displayFrameGeometryResized = this.this$0.getGeometry().resized(i, i2);
                if (this.this$0.bufferWidth == displayFrameGeometryResized.getBufferWidth() && this.this$0.bufferHeight == displayFrameGeometryResized.getBufferHeight() && this.this$0.dpi == i3) {
                    Continuation<Boolean> continuation3 = safeContinuation2;
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation3.resumeWith(Result.m9749constructorimpl(true));
                    return;
                }
                ImageReader imageReader = null;
                try {
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(displayFrameGeometryResized.getBufferWidth(), displayFrameGeometryResized.getBufferHeight(), 1, 2);
                    try {
                        if (this.this$0.shell.resizeDisplay(this.this$0.getDisplayId(), imageReaderNewInstance.getSurface(), displayFrameGeometryResized.getBufferWidth(), displayFrameGeometryResized.getBufferHeight(), i3)) {
                            this.this$0.reader.setOnImageAvailableListener(null, null);
                            this.this$0.reader.close();
                            Object obj = this.this$0.frameLock;
                            AgentDisplay agentDisplay = this.this$0;
                            int i4 = i3;
                            synchronized (obj) {
                                agentDisplay.previewLimit = VoiceCallTone.FIRST_TONE_HZ;
                                agentDisplay.bufferWidth = displayFrameGeometryResized.getBufferWidth();
                                agentDisplay.bufferHeight = displayFrameGeometryResized.getBufferHeight();
                                agentDisplay.dpi = i4;
                                Bitmap bitmap = agentDisplay.fullFrame;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                                agentDisplay.fullFrame = null;
                                agentDisplay.hasFrame = false;
                                agentDisplay.frameTimestampNanos = 0L;
                                agentDisplay._frames.setValue(null);
                                Unit unit = Unit.INSTANCE;
                            }
                            this.this$0.reader = imageReaderNewInstance;
                            ImageReader imageReader2 = this.this$0.reader;
                            final AgentDisplay agentDisplay2 = this.this$0;
                            imageReader2.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.wangzan101.mika.cap.phone.display.AgentDisplay$resize$2$posted$1$resized$2
                                @Override // android.media.ImageReader.OnImageAvailableListener
                                public final void onImageAvailable(ImageReader imageReader3) {
                                    agentDisplay2.schedule();
                                }
                            }, this.this$0.handler);
                            this.this$0.schedule();
                            z = true;
                        } else {
                            imageReader = imageReaderNewInstance;
                        }
                        if (imageReader != null) {
                            imageReader.close();
                        }
                    } catch (Exception unused) {
                        imageReader = imageReaderNewInstance;
                        if (imageReader != null) {
                        }
                        Continuation<Boolean> continuation4 = safeContinuation2;
                        Result.Companion companion3 = Result.INSTANCE;
                        continuation4.resumeWith(Result.m9749constructorimpl(Boolean.valueOf(z)));
                    } catch (Throwable th) {
                        th = th;
                        imageReader = imageReaderNewInstance;
                        if (imageReader != null) {
                            imageReader.close();
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    th = th2;
                }
                Continuation<Boolean> continuation5 = safeContinuation2;
                Result.Companion companion4 = Result.INSTANCE;
                continuation5.resumeWith(Result.m9749constructorimpl(Boolean.valueOf(z)));
            }
        })) {
            Result.Companion companion = Result.INSTANCE;
            safeContinuation2.resumeWith(Result.m9749constructorimpl(Boxing.boxBoolean(false)));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void schedule() {
        if (this.pending || this.released) {
            return;
        }
        this.pending = true;
        long jUptimeMillis = (this.lastProcessedAt + 100) - SystemClock.uptimeMillis();
        if (jUptimeMillis > 0) {
            this.handler.postDelayed(this.process, jUptimeMillis);
        } else {
            this.handler.post(this.process);
        }
    }

    private final void processLatest() {
        Image imageAcquireLatestImage;
        if (this.released) {
            return;
        }
        try {
            imageAcquireLatestImage = this.reader.acquireLatestImage();
        } catch (Throwable th) {
            Log.w(TAG, "acquireLatestImage failed: " + th.getClass().getSimpleName(), th);
            imageAcquireLatestImage = null;
        }
        if (imageAcquireLatestImage == null) {
            return;
        }
        try {
            Image.Plane plane = imageAcquireLatestImage.getPlanes()[0];
            int rowStride = plane.getRowStride() / plane.getPixelStride();
            DisplayFrameGeometry geometry = getGeometry();
            synchronized (this.frameLock) {
                Bitmap bitmapCreateBitmap = this.fullFrame;
                if (bitmapCreateBitmap == null || bitmapCreateBitmap.getWidth() != rowStride) {
                    if (bitmapCreateBitmap != null) {
                        bitmapCreateBitmap.recycle();
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(rowStride, this.bufferHeight, Bitmap.Config.ARGB_8888);
                    this.fullFrame = bitmapCreateBitmap;
                }
                Intrinsics.checkNotNull(bitmapCreateBitmap);
                bitmapCreateBitmap.copyPixelsFromBuffer(plane.getBuffer().rewind());
                this.hasFrame = true;
                this.frameTimestampNanos = imageAcquireLatestImage.getTimestamp();
                this.frameGeometry = geometry;
                this._frames.setValue(DisplayFrameKt.uprightDisplayFrame(bitmapCreateBitmap, geometry, geometry.previewWidth(this.previewLimit), this.paint));
                Unit unit = Unit.INSTANCE;
            }
            imageAcquireLatestImage.close();
        } catch (Throwable th2) {
            imageAcquireLatestImage.close();
            throw th2;
        }
    }

    public final byte[] latestFramePng() {
        Bitmap bitmapLatestFrameBitmap = latestFrameBitmap();
        if (bitmapLatestFrameBitmap == null) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapLatestFrameBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } finally {
            bitmapLatestFrameBitmap.recycle();
        }
    }

    public final Long lastFrameAt() {
        Long lValueOf;
        synchronized (this.frameLock) {
            lValueOf = Long.valueOf(this.frameTimestampNanos);
            long jLongValue = lValueOf.longValue();
            if (this.released || jLongValue <= 0) {
                lValueOf = null;
            }
        }
        return lValueOf;
    }

    public final Bitmap latestFrameBitmap() {
        Bitmap bitmapUprightDisplayFrame$default;
        synchronized (this.frameLock) {
            Bitmap bitmap = this.fullFrame;
            bitmapUprightDisplayFrame$default = (!this.hasFrame || bitmap == null) ? null : DisplayFrameKt.uprightDisplayFrame$default(bitmap, this.frameGeometry, 0, this.paint, 4, null);
        }
        return bitmapUprightDisplayFrame$default;
    }

    public final void release() {
        if (this.released) {
            return;
        }
        this.released = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            AgentDisplay agentDisplay = this;
            this.shell.releaseDisplay(this.displayId);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        closeLocal();
        this._frames.setValue(null);
    }

    private final void closeLocal() {
        this.released = true;
        this.handler.removeCallbacks(this.process);
        this.handler.post(new Runnable() { // from class: com.wangzan101.mika.cap.phone.display.AgentDisplay$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AgentDisplay.closeLocal$lambda$14(this.f$0);
            }
        });
        this.thread.quitSafely();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void closeLocal$lambda$14(AgentDisplay agentDisplay) {
        agentDisplay.reader.close();
        synchronized (agentDisplay.frameLock) {
            Bitmap bitmap = agentDisplay.fullFrame;
            if (bitmap != null) {
                bitmap.recycle();
            }
            agentDisplay.fullFrame = null;
            agentDisplay.hasFrame = false;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: AgentDisplay.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/display/AgentDisplay$Companion;", "", "<init>", "()V", "TAG", "", "FRAME_INTERVAL_MS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
