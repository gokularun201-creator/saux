package com.wangzan101.mika.core.assembly;

import com.wangzan101.mika.core.cap.mcp.McpCapability;
import com.wangzan101.mika.core.cap.mcp.McpClientKt;
import com.wangzan101.mika.core.cap.mcp.McpConnection;
import com.wangzan101.mika.core.capability.Capability;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: McpClientProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/assembly/McpClientProvider;", "Lcom/wangzan101/mika/core/assembly/CapabilityProvider;", "connection", "Lcom/wangzan101/mika/core/cap/mcp/McpConnection;", "<init>", "(Lcom/wangzan101/mika/core/cap/mcp/McpConnection;)V", "id", "", "getId", "()Ljava/lang/String;", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/wangzan101/mika/core/capability/Capability;", "spec", "Lcom/wangzan101/mika/core/run/RunSpec;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpClientProvider implements CapabilityProvider {
    private final McpConnection connection;
    private final String id;

    public McpClientProvider(McpConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.connection = connection;
        this.id = "mcp:" + connection.getEndpoint().getServerId();
    }

    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
    public String getId() {
        return this.id;
    }

    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
    public Capability open(RunSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        try {
            return new McpCapability(this.connection, getId());
        } catch (Exception e) {
            return new McpFailedCapability(getId(), this.connection.getEndpoint().getServerId(), McpClientKt.mcpAssemblyReason(e));
        }
    }
}
