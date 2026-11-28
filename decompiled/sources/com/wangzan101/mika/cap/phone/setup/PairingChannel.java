package com.wangzan101.mika.cap.phone.setup;

import com.wangzan101.mika.core.device.shell.PairingChannelHealth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingNotifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/PairingChannel;", "", "<init>", "()V", "IDS", "", "", "getIDS", "()Ljava/util/List;", "LEGACY", "plan", "Lcom/wangzan101/mika/cap/phone/setup/ChannelPlan;", "existing", "Lcom/wangzan101/mika/cap/phone/setup/ChannelSnapshot;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingChannel {
    public static final String LEGACY = "pairing";
    public static final PairingChannel INSTANCE = new PairingChannel();
    private static final List<String> IDS = CollectionsKt.listOf((Object[]) new String[]{PairingNotifier.KEY_CODE, "pairing_alert"});
    public static final int $stable = 8;

    private PairingChannel() {
    }

    public final List<String> getIDS() {
        return IDS;
    }

    public final ChannelPlan plan(List<ChannelSnapshot> existing) {
        Object obj;
        Intrinsics.checkNotNullParameter(existing, "existing");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : existing) {
            if (IDS.contains(((ChannelSnapshot) obj2).getId())) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iIndexOf = IDS.indexOf(((ChannelSnapshot) next).getId());
                do {
                    Object next2 = it.next();
                    int iIndexOf2 = IDS.indexOf(((ChannelSnapshot) next2).getId());
                    if (iIndexOf < iIndexOf2) {
                        next = next2;
                        iIndexOf = iIndexOf2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        ChannelSnapshot channelSnapshot = (ChannelSnapshot) obj;
        if (channelSnapshot == null) {
            return new ChannelPlan.Create((String) CollectionsKt.last((List) IDS));
        }
        List<String> list = IDS;
        String str = (String) CollectionsKt.getOrNull(list, list.indexOf(channelSnapshot.getId()) + 1);
        if (channelSnapshot.getImportance() == 0) {
            return new ChannelPlan.Use(channelSnapshot.getId(), PairingChannelHealth.Off);
        }
        if (channelSnapshot.getImportance() >= 4) {
            return new ChannelPlan.Use(channelSnapshot.getId(), PairingChannelHealth.Ready);
        }
        if (channelSnapshot.getUserSet()) {
            return new ChannelPlan.Use(channelSnapshot.getId(), PairingChannelHealth.Lowered);
        }
        return str != null ? new ChannelPlan.Create(str) : new ChannelPlan.Use(channelSnapshot.getId(), PairingChannelHealth.Lowered);
    }
}
