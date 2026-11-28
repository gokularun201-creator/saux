package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: NoticeSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J \u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u0014R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeSource;", "", "zone", "Ljava/time/ZoneId;", "getZone", "()Ljava/time/ZoneId;", MainScreenWatch.KEY_NOW, "", "appLabel", "", "packageName", "read", "Lcom/wangzan101/mika/core/proactive/NoticeView;", "fromMs", "toMs", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "digests", "Lcom/wangzan101/mika/core/proactive/DigestsView;", "level", "Lcom/wangzan101/mika/core/proactive/DigestLevel;", "(Lcom/wangzan101/mika/core/proactive/DigestLevel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NoticeSource {
    String appLabel(String packageName);

    Object digests(DigestLevel digestLevel, Continuation<? super DigestsView> continuation);

    ZoneId getZone();

    long now();

    Object read(long j, long j2, Continuation<? super NoticeView> continuation);

    /* JADX INFO: compiled from: NoticeSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static long now(NoticeSource noticeSource) {
            return System.currentTimeMillis();
        }
    }
}
