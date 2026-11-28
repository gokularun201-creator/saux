package com.wangzan101.mika.cap.web.cdp;

import android.os.ParcelFileDescriptor;
import com.wangzan101.mika.core.cap.web.cdp.CdpStream;
import com.wangzan101.mika.core.cap.web.cdp.CdpTransport;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: DevtoolsTransport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0016R\u001c\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/RelayTransport;", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;", "relay", "Lkotlin/Function1;", "", "Landroid/os/ParcelFileDescriptor;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/wangzan101/mika/core/cap/web/cdp/CdpStream;", "endpoint", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RelayTransport implements CdpTransport {
    public static final int $stable = 0;
    private final Function1<String, ParcelFileDescriptor> relay;

    /* JADX WARN: Multi-variable type inference failed */
    public RelayTransport(Function1<? super String, ? extends ParcelFileDescriptor> relay) {
        Intrinsics.checkNotNullParameter(relay, "relay");
        this.relay = relay;
    }

    @Override // com.wangzan101.mika.core.cap.web.cdp.CdpTransport
    public CdpStream open(String endpoint) throws IOException {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        try {
            ParcelFileDescriptor parcelFileDescriptorInvoke = this.relay.invoke(endpoint);
            if (parcelFileDescriptorInvoke == null) {
                throw new IOException("phone helper refused or could not connect " + endpoint);
            }
            return new FdStream(parcelFileDescriptorInvoke);
        } catch (IOException e) {
            throw e;
        } catch (Exception e2) {
            throw new IOException("phone helper could not relay: " + e2.getMessage(), e2);
        }
    }
}
