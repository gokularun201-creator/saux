package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskWords.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskWords;", "", "said", "", "fragment", "saidNow", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeskWords {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String said(String fragment);

    String saidNow(String fragment);

    /* JADX INFO: compiled from: DeskWords.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskWords$Companion;", "", "<init>", "()V", "None", "Lcom/wangzan101/mika/core/frontdesk/DeskWords;", "getNone", "()Lcom/wangzan101/mika/core/frontdesk/DeskWords;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final DeskWords None = new DeskWords() { // from class: com.wangzan101.mika.core.frontdesk.DeskWords$Companion$None$1
            @Override // com.wangzan101.mika.core.frontdesk.DeskWords
            public String said(String fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return null;
            }

            @Override // com.wangzan101.mika.core.frontdesk.DeskWords
            public String saidNow(String fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return null;
            }
        };

        private Companion() {
        }

        public final DeskWords getNone() {
            return None;
        }
    }
}
