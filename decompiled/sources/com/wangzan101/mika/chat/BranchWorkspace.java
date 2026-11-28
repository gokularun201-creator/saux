package com.wangzan101.mika.chat;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ConversationBrancher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ<\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000eJ*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0096@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/chat/BranchWorkspace;", "", "copyInbox", "Lcom/wangzan101/mika/chat/BranchCopyResult;", "sourceId", "", "targetId", "maxBytes", "", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyInboxForRetry", "", "Lcom/wangzan101/mika/chat/RetryAttachmentResult;", "paths", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkInboxAttachments", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BranchWorkspace {
    Object checkInboxAttachments(String str, List<String> list, Continuation<? super List<RetryAttachmentResult>> continuation);

    Object copyInbox(String str, String str2, long j, Continuation<? super BranchCopyResult> continuation);

    Object copyInboxForRetry(String str, String str2, List<String> list, long j, Continuation<? super List<RetryAttachmentResult>> continuation);

    /* JADX INFO: compiled from: ConversationBrancher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object copyInbox$default(BranchWorkspace branchWorkspace, String str, String str2, long j, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInbox");
            }
            if ((i & 4) != 0) {
                j = 209715200;
            }
            return branchWorkspace.copyInbox(str, str2, j, continuation);
        }

        public static /* synthetic */ Object copyInboxForRetry$default(BranchWorkspace branchWorkspace, String str, String str2, List list, long j, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInboxForRetry");
            }
            if ((i & 8) != 0) {
                j = 209715200;
            }
            return branchWorkspace.copyInboxForRetry(str, str2, list, j, continuation);
        }

        public static Object copyInboxForRetry(BranchWorkspace branchWorkspace, String str, String str2, List<String> list, long j, Continuation<? super List<RetryAttachmentResult>> continuation) {
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new RetryAttachmentResult((String) it.next(), RetryAttachmentStatus.FAILED, null, 4, null));
            }
            return arrayList;
        }

        public static Object checkInboxAttachments(BranchWorkspace branchWorkspace, String str, List<String> list, Continuation<? super List<RetryAttachmentResult>> continuation) {
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new RetryAttachmentResult((String) it.next(), RetryAttachmentStatus.FAILED, null, 4, null));
            }
            return arrayList;
        }
    }
}
