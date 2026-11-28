package com.wangzan101.mika.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.Trust;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageReads.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0000¨\u0006\u0006"}, d2 = {"webRead", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "text", "", ImagesContract.URL, TerminalActivity.EXTRA_TITLE, ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PageReadsKt {
    public static /* synthetic */ Observation webRead$default(String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return webRead(str, str2, str3);
    }

    public static final Observation webRead(String text, String str, String str2) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Observation(ObsKind.Read, text, "web", str != null ? Place.INSTANCE.page(str) : null, str2, null, Trust.Untrusted, null, null, 0, 0L, 0, 4000, null);
    }
}
