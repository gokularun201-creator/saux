package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.workspace.DeviceFileImport;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatAttachmentOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatAttachmentOps$importDeviceAttachments$job$1", f = "ChatAttachmentOps.kt", i = {0, 0, 0}, l = {72}, m = "invokeSuspend", n = {"added", "failures", "path"}, s = {"L$0", "L$1", "L$3"})
final class ChatAttachmentOps$importDeviceAttachments$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $conversationId;
    final /* synthetic */ Function3<String, String, Continuation<? super DeviceFileImport>, Object> $copy;
    final /* synthetic */ List<String> $selected;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ ChatAttachmentOps this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatAttachmentOps$importDeviceAttachments$job$1(List<String> list, ChatAttachmentOps chatAttachmentOps, String str, Function3<? super String, ? super String, ? super Continuation<? super DeviceFileImport>, ? extends Object> function3, Continuation<? super ChatAttachmentOps$importDeviceAttachments$job$1> continuation) {
        super(2, continuation);
        this.$selected = list;
        this.this$0 = chatAttachmentOps;
        this.$conversationId = str;
        this.$copy = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatAttachmentOps$importDeviceAttachments$job$1(this.$selected, this.this$0, this.$conversationId, this.$copy, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatAttachmentOps$importDeviceAttachments$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059 A[Catch: all -> 0x015f, TryCatch #2 {all -> 0x015f, blocks: (B:6:0x0025, B:26:0x0099, B:16:0x0053, B:18:0x0059, B:20:0x0074, B:23:0x0084, B:28:0x00eb, B:30:0x00ef, B:33:0x00f5, B:36:0x00fd, B:43:0x0111, B:46:0x011a, B:56:0x0137, B:47:0x011d, B:50:0x0126, B:51:0x0129, B:54:0x0132, B:55:0x0135, B:58:0x014b, B:15:0x004c), top: B:64:0x000d, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0074 A[Catch: all -> 0x015f, TRY_LEAVE, TryCatch #2 {all -> 0x015f, blocks: (B:6:0x0025, B:26:0x0099, B:16:0x0053, B:18:0x0059, B:20:0x0074, B:23:0x0084, B:28:0x00eb, B:30:0x00ef, B:33:0x00f5, B:36:0x00fd, B:43:0x0111, B:46:0x011a, B:56:0x0137, B:47:0x011d, B:50:0x0126, B:51:0x0129, B:54:0x0132, B:55:0x0135, B:58:0x014b, B:15:0x004c), top: B:64:0x000d, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0098 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0096 -> B:26:0x0099). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.ChatAttachmentOps$importDeviceAttachments$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComposerDraft invokeSuspend$lambda$0(List list, List list2, ComposerDraft composerDraft) {
        Pair<List<PendingAttachment>, Integer> pairAdd = AttachTray.INSTANCE.add(composerDraft.getAttachments(), list);
        return composerDraft.copy((247 & 1) != 0 ? composerDraft.input : null, (247 & 2) != 0 ? composerDraft.attachments : pairAdd.component1(), (247 & 4) != 0 ? composerDraft.quote : null, (247 & 8) != 0 ? composerDraft.sharedDraft : null, (247 & 16) != 0 ? composerDraft.importing : false, (247 & 32) != 0 ? composerDraft.rejected : list2, (247 & 64) != 0 ? composerDraft.overLimit : composerDraft.getOverLimit() + pairAdd.component2().intValue(), (247 & 128) != 0 ? composerDraft.projectId : null);
    }
}
