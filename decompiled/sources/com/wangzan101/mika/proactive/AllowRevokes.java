package com.wangzan101.mika.proactive;

import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: NoticeAllowStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/proactive/AllowRevokes;", "", "allowRevoked", "", "", "getAllowRevoked", "()Ljava/util/Set;", "setAllowRevoked", "(Ljava/util/Set;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AllowRevokes {
    Set<String> getAllowRevoked();

    void setAllowRevoked(Set<String> set);
}
