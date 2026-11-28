package com.wangzan101.mika.voice;

import com.wangzan101.mika.voice.model.VoiceVendors;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BailianProtocol.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/voice/BailianRegion;", "", "endpoint", "", "maas", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getEndpoint", "()Ljava/lang/String;", "getMaas", "Beijing", "Singapore", VoiceVendors.F_WORKSPACE, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BailianRegion {
    Beijing("wss://dashscope.aliyuncs.com/api-ws/v1/inference", "cn-beijing"),
    Singapore("wss://dashscope-intl.aliyuncs.com/api-ws/v1/inference", "ap-southeast-1");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String endpoint;
    private final String maas;

    public static EnumEntries<BailianRegion> getEntries() {
        return $ENTRIES;
    }

    BailianRegion(String str, String str2) {
        this.endpoint = str;
        this.maas = str2;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final String getMaas() {
        return this.maas;
    }

    public final String endpoint(String workspace) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        if (workspace.length() == 0) {
            return this.endpoint;
        }
        return "wss://" + workspace + "." + this.maas + ".maas.aliyuncs.com/api-ws/v1/inference";
    }
}
