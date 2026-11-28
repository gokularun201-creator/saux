package com.wangzan101.mika.core.cap.image;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.capability.Capability;
import com.wangzan101.mika.core.capability.CapabilityKey;
import com.wangzan101.mika.core.capability.CapabilityStatus;
import com.wangzan101.mika.core.capability.Paced;
import com.wangzan101.mika.core.capability.PromptEnv;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.screen.observation.Look;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.Surface;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.Verb;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ImageCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\bJ\u000e\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020\bJ\u0006\u0010\u0017\u001a\u00020\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/cap/image/ImageCapability;", "Lcom/wangzan101/mika/core/capability/Capability;", "port", "Lcom/wangzan101/mika/core/cap/image/ImagePort;", "saveEnabled", "", "askBeforeSave", "maxPerTask", "", "<init>", "(Lcom/wangzan101/mika/core/cap/image/ImagePort;ZZI)V", "getPort", "()Lcom/wangzan101/mika/core/cap/image/ImagePort;", "getSaveEnabled", "()Z", "getMaxPerTask", "()I", "id", "", "getId", "()Ljava/lang/String;", "folds", "getFolds", "used", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/capability/CapabilityStatus;", "tools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "sections", "env", "Lcom/wangzan101/mika/core/capability/PromptEnv;", "onTaskStart", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "reserve", "count", "refund", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageCapability implements Capability {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapabilityKey<ImageCapability> KEY = new CapabilityKey<>("image");
    private final boolean askBeforeSave;
    private final int maxPerTask;
    private final ImagePort port;
    private final boolean saveEnabled;
    private int used;
    private final String id = "image";
    private final boolean folds = true;

    public ImageCapability(ImagePort imagePort, boolean z, boolean z2, int i) {
        this.port = imagePort;
        this.saveEnabled = z;
        this.askBeforeSave = z2;
        this.maxPerTask = i;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void afterWrite(ToolContext toolContext, Verb verb, JsonObject jsonObject) {
        Capability.DefaultImpls.afterWrite(this, toolContext, verb, jsonObject);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Object beforeWrite(ToolContext toolContext, Verb verb, boolean z, Continuation<? super Paced> continuation) {
        return Capability.DefaultImpls.beforeWrite(this, toolContext, verb, z, continuation);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Object freshLook(ToolContext toolContext, boolean z, Continuation<? super Look> continuation) {
        return Capability.DefaultImpls.freshLook(this, toolContext, z, continuation);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean getDynamicAvailability() {
        return Capability.DefaultImpls.getDynamicAvailability(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public ScreenFamily getFamily() {
        return Capability.DefaultImpls.getFamily(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public BundledScripts getScripts() {
        return Capability.DefaultImpls.getScripts(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Surface getSurface() {
        return Capability.DefaultImpls.getSurface(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public OffScreenGuard guard() {
        return Capability.DefaultImpls.guard(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onOutwardEnd(ToolContext toolContext, String str, boolean z) {
        Capability.DefaultImpls.onOutwardEnd(this, toolContext, str, z);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onOutwardStart(ToolContext toolContext, String str) {
        Capability.DefaultImpls.onOutwardStart(this, toolContext, str);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onUserAnswered(ToolContext toolContext) {
        Capability.DefaultImpls.onUserAnswered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean preload(String str) {
        return Capability.DefaultImpls.preload(this, str);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String userWords(String str) {
        return Capability.DefaultImpls.userWords(this, str);
    }

    public final ImagePort getPort() {
        return this.port;
    }

    public final boolean getSaveEnabled() {
        return this.saveEnabled;
    }

    public final int getMaxPerTask() {
        return this.maxPerTask;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String getId() {
        return this.id;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean getFolds() {
        return this.folds;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public CapabilityStatus status() {
        return this.port != null ? CapabilityStatus.Available.INSTANCE : new CapabilityStatus.Unavailable("no image model");
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public List<AgentTool> tools() {
        return ImageGroup.INSTANCE.forTask(this.saveEnabled, this.askBeforeSave);
    }

    @Override // com.wangzan101.mika.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        if (env.isOpen(getId())) {
            List<AgentTool> list = tools();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (env.getOffered().contains(((AgentTool) it.next()).getName())) {
                        return CollectionsKt.listOf(env.gate(Prompts.INSTANCE.capability("image")));
                    }
                }
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onTaskStart(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.set(KEY, this);
    }

    public final synchronized boolean reserve(int count) {
        if (count >= 1) {
            int i = this.used;
            if (i + count <= this.maxPerTask) {
                this.used = i + count;
                return true;
            }
        }
        return false;
    }

    public final synchronized void refund(int count) {
        this.used = RangesKt.coerceAtLeast(this.used - count, 0);
    }

    public final synchronized int used() {
        return this.used;
    }

    /* JADX INFO: compiled from: ImageCapability.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/cap/image/ImageCapability$Companion;", "", "<init>", "()V", "KEY", "Lcom/wangzan101/mika/core/capability/CapabilityKey;", "Lcom/wangzan101/mika/core/cap/image/ImageCapability;", "getKEY", "()Lcom/wangzan101/mika/core/capability/CapabilityKey;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapabilityKey<ImageCapability> getKEY() {
            return ImageCapability.KEY;
        }
    }
}
