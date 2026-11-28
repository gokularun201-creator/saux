package com.wangzan101.mika.core.tool;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.capability.CapabilityKey;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.learn.memory.Change;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.visual.Shots;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ(\u0010\u001c\u001a\u0004\u0018\u0001H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001d0\u001aH\u0086\u0002¢\u0006\u0002\u0010\u001fJ.\u0010 \u001a\u00020!\"\b\b\u0000\u0010\u001d*\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001d0\u001a2\u0006\u0010\"\u001a\u0002H\u001dH\u0086\u0002¢\u0006\u0002\u0010#J\u000e\u0010e\u001a\u00020!2\u0006\u0010f\u001a\u00020`J\u0014\u0010h\u001a\u00020!2\f\u0010i\u001a\b\u0012\u0004\u0012\u0002010bJ\u000e\u0010j\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010bJ\u000e\u0010l\u001a\u00020+2\u0006\u0010\u001e\u001a\u000201R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R2\u0010\u0018\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a\u0012\u0004\u0012\u00020\u00010\u0019j\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a\u0012\u0004\u0012\u00020\u0001`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00103\"\u0004\b8\u00105R.\u00109\u001a\u0016\u0012\u0004\u0012\u000201\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0;\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010F\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001a\u0010R\u001a\u00020MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR$\u0010V\u001a\u00020M2\u0006\u0010U\u001a\u00020M8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bW\u0010O\"\u0004\bX\u0010QR%\u0010Y\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u0001010[0Z¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0014\u0010^\u001a\b\u0012\u0004\u0012\u00020`0_X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020`0b8F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0016\u0010g\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010k\u001a\b\u0012\u0004\u0012\u0002010ZX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010m\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010-\"\u0004\bo\u0010/R\u001a\u0010p\u001a\u00020qX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001a\u0010v\u001a\u00020MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010O\"\u0004\bx\u0010Q¨\u0006y"}, d2 = {"Lcom/wangzan101/mika/core/tool/ToolContext;", "", "config", "Lcom/wangzan101/mika/core/tool/ToolConfig;", "evidence", "Lcom/wangzan101/mika/core/tool/EvidenceLog;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "scripts", "Lcom/wangzan101/mika/core/learn/knowledge/BundledScripts;", "shots", "Lcom/wangzan101/mika/core/screen/visual/Shots;", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolConfig;Lcom/wangzan101/mika/core/tool/EvidenceLog;Lcom/wangzan101/mika/core/tool/ToolIndex;Lcom/wangzan101/mika/core/learn/knowledge/BundledScripts;Lcom/wangzan101/mika/core/screen/visual/Shots;)V", "getConfig", "()Lcom/wangzan101/mika/core/tool/ToolConfig;", "getEvidence", "()Lcom/wangzan101/mika/core/tool/EvidenceLog;", "getTools", "()Lcom/wangzan101/mika/core/tool/ToolIndex;", "getScripts", "()Lcom/wangzan101/mika/core/learn/knowledge/BundledScripts;", "getShots", "()Lcom/wangzan101/mika/core/screen/visual/Shots;", "parts", "Ljava/util/HashMap;", "Lcom/wangzan101/mika/core/capability/CapabilityKey;", "Lkotlin/collections/HashMap;", "get", ExifInterface.GPS_DIRECTION_TRUE, "key", "(Lcom/wangzan101/mika/core/capability/CapabilityKey;)Ljava/lang/Object;", "set", "", "value", "(Lcom/wangzan101/mika/core/capability/CapabilityKey;Ljava/lang/Object;)V", "refusedPay", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;", "getRefusedPay", "()Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;", "setRefusedPay", "(Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;)V", "appOpened", "", "getAppOpened", "()Z", "setAppOpened", "(Z)V", "callId", "", "getCallId", "()Ljava/lang/String;", "setCallId", "(Ljava/lang/String;)V", "mcpConnector", "getMcpConnector", "setMcpConnector", "onMcpCallStarted", "Lkotlin/Function1;", "Lkotlin/Function0;", "getOnMcpCallStarted", "()Lkotlin/jvm/functions/Function1;", "setOnMcpCallStarted", "(Lkotlin/jvm/functions/Function1;)V", "sub", "Lcom/wangzan101/mika/core/tool/SubActions;", "getSub", "()Lcom/wangzan101/mika/core/tool/SubActions;", "setSub", "(Lcom/wangzan101/mika/core/tool/SubActions;)V", "ask", "Lcom/wangzan101/mika/core/tool/AskPort;", "getAsk", "()Lcom/wangzan101/mika/core/tool/AskPort;", "setAsk", "(Lcom/wangzan101/mika/core/tool/AskPort;)V", "selfNotifies", "", "getSelfNotifies", "()I", "setSelfNotifies", "(I)V", "selfBrowserOps", "getSelfBrowserOps", "setSelfBrowserOps", "v", "currentStep", "getCurrentStep", "setCurrentStep", "allowedLinks", "", "Lkotlin/Pair;", "getAllowedLinks", "()Ljava/util/Set;", "saved", "", "Lcom/wangzan101/mika/core/learn/memory/Change;", "savedChanges", "", "getSavedChanges", "()Ljava/util/List;", "noteSaved", "c", "memoryCandidates", "noteMemorySearch", "ids", "memorySearchCandidates", "memoryRefusals", "noteMemoryRefusal", "reportsEffect", "getReportsEffect", "setReportsEffect", "pacedWaitMs", "", "getPacedWaitMs", "()J", "setPacedWaitMs", "(J)V", "idleScrolls", "getIdleScrolls", "setIdleScrolls", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolContext {
    private final Set<Pair<String, String>> allowedLinks;
    private boolean appOpened;
    private AskPort ask;
    private String callId;
    private final ToolConfig config;
    private final EvidenceLog evidence;
    private int idleScrolls;
    private String mcpConnector;
    private volatile List<String> memoryCandidates;
    private final Set<String> memoryRefusals;
    private Function1<? super String, ? extends Function0<Unit>> onMcpCallStarted;
    private long pacedWaitMs;
    private final HashMap<CapabilityKey<?>, Object> parts;
    private ConfirmationRequest refusedPay;
    private boolean reportsEffect;
    private final List<Change> saved;
    private final BundledScripts scripts;
    private int selfBrowserOps;
    private int selfNotifies;
    private final Shots shots;
    private SubActions sub;
    private final ToolIndex tools;

    public ToolContext(ToolConfig config, EvidenceLog evidence, ToolIndex tools, BundledScripts bundledScripts, Shots shots) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(shots, "shots");
        this.config = config;
        this.evidence = evidence;
        this.tools = tools;
        this.scripts = bundledScripts;
        this.shots = shots;
        this.parts = new HashMap<>();
        this.callId = "";
        this.allowedLinks = new LinkedHashSet();
        this.saved = new ArrayList();
        this.memoryRefusals = new LinkedHashSet();
    }

    public final ToolConfig getConfig() {
        return this.config;
    }

    public final EvidenceLog getEvidence() {
        return this.evidence;
    }

    public final ToolIndex getTools() {
        return this.tools;
    }

    public final BundledScripts getScripts() {
        return this.scripts;
    }

    public final Shots getShots() {
        return this.shots;
    }

    public final <T> T get(CapabilityKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.parts.get(key);
    }

    public final <T> void set(CapabilityKey<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.parts.put(key, value);
    }

    public final ConfirmationRequest getRefusedPay() {
        return this.refusedPay;
    }

    public final void setRefusedPay(ConfirmationRequest confirmationRequest) {
        this.refusedPay = confirmationRequest;
    }

    public final boolean getAppOpened() {
        return this.appOpened;
    }

    public final void setAppOpened(boolean z) {
        this.appOpened = z;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final void setCallId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.callId = str;
    }

    public final String getMcpConnector() {
        return this.mcpConnector;
    }

    public final void setMcpConnector(String str) {
        this.mcpConnector = str;
    }

    public final Function1<String, Function0<Unit>> getOnMcpCallStarted() {
        return this.onMcpCallStarted;
    }

    public final void setOnMcpCallStarted(Function1<? super String, ? extends Function0<Unit>> function1) {
        this.onMcpCallStarted = function1;
    }

    public final SubActions getSub() {
        return this.sub;
    }

    public final void setSub(SubActions subActions) {
        this.sub = subActions;
    }

    public final AskPort getAsk() {
        return this.ask;
    }

    public final void setAsk(AskPort askPort) {
        this.ask = askPort;
    }

    public final int getSelfNotifies() {
        return this.selfNotifies;
    }

    public final void setSelfNotifies(int i) {
        this.selfNotifies = i;
    }

    public final int getSelfBrowserOps() {
        return this.selfBrowserOps;
    }

    public final void setSelfBrowserOps(int i) {
        this.selfBrowserOps = i;
    }

    public final int getCurrentStep() {
        return this.shots.getStep();
    }

    public final void setCurrentStep(int i) {
        this.shots.setStep(i);
    }

    public final Set<Pair<String, String>> getAllowedLinks() {
        return this.allowedLinks;
    }

    public final List<Change> getSavedChanges() {
        List<Change> list;
        synchronized (this.saved) {
            list = CollectionsKt.toList(this.saved);
        }
        return list;
    }

    public final void noteSaved(Change c) {
        Intrinsics.checkNotNullParameter(c, "c");
        synchronized (this.saved) {
            this.saved.add(c);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void noteMemorySearch(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.memoryCandidates = ids;
    }

    public final List<String> memorySearchCandidates() {
        return this.memoryCandidates;
    }

    public final boolean noteMemoryRefusal(String key) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.memoryRefusals) {
            z = this.memoryRefusals.add(key) && this.memoryRefusals.size() <= 12;
        }
        return z;
    }

    public final boolean getReportsEffect() {
        return this.reportsEffect;
    }

    public final void setReportsEffect(boolean z) {
        this.reportsEffect = z;
    }

    public final long getPacedWaitMs() {
        return this.pacedWaitMs;
    }

    public final void setPacedWaitMs(long j) {
        this.pacedWaitMs = j;
    }

    public final int getIdleScrolls() {
        return this.idleScrolls;
    }

    public final void setIdleScrolls(int i) {
        this.idleScrolls = i;
    }
}
