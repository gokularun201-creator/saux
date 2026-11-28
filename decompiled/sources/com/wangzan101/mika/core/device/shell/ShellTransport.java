package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShizukuTransport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "", "<init>", "(Ljava/lang/String;I)V", "Auto", "WirelessDebugging", "Shizuku", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ShellTransport {
    Auto,
    WirelessDebugging,
    Shizuku;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ShellTransport> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: ShizukuTransport.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/ShellTransport$Companion;", "", "<init>", "()V", "parse", "Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "raw", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ShellTransport parse(String raw) {
            String string;
            if (raw != null && (string = StringsKt.trim((CharSequence) raw).toString()) != null) {
                ShellTransport shellTransport = null;
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    for (ShellTransport shellTransport2 : ShellTransport.getEntries()) {
                        if (StringsKt.equals(shellTransport2.name(), string, true)) {
                            shellTransport = shellTransport2;
                            break;
                        }
                    }
                    ShellTransport shellTransport3 = shellTransport;
                    return shellTransport3 == null ? ShellTransport.Auto : shellTransport3;
                }
            }
            return ShellTransport.Auto;
        }
    }
}
