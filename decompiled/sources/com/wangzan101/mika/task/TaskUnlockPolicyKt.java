package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.wechat.WechatChannel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskUnlockPolicy.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aH\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00020\tH\u0000¨\u0006\n"}, d2 = {"taskUnlockAuthorization", "Lkotlin/Function0;", "", "origin", "Lcom/wangzan101/mika/core/run/RunOrigin;", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "localUnlockEnabled", "canUnlockWechat", "Lkotlin/Function1;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskUnlockPolicyKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean taskUnlockAuthorization$lambda$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean taskUnlockAuthorization$lambda$1() {
        return true;
    }

    public static /* synthetic */ Function0 taskUnlockAuthorization$default(RunOrigin runOrigin, ChannelPeer channelPeer, Function0 function0, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.task.TaskUnlockPolicyKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TaskUnlockPolicyKt.taskUnlockAuthorization$lambda$0());
                }
            };
        }
        return taskUnlockAuthorization(runOrigin, channelPeer, function0, function1);
    }

    public static final Function0<Boolean> taskUnlockAuthorization(RunOrigin origin, final ChannelPeer channelPeer, final Function0<Boolean> localUnlockEnabled, final Function1<? super ChannelPeer, Boolean> canUnlockWechat) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(localUnlockEnabled, "localUnlockEnabled");
        Intrinsics.checkNotNullParameter(canUnlockWechat, "canUnlockWechat");
        if (origin == RunOrigin.Trigger) {
            return new Function0() { // from class: com.wangzan101.mika.task.TaskUnlockPolicyKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TaskUnlockPolicyKt.taskUnlockAuthorization$lambda$1());
                }
            };
        }
        if (origin == RunOrigin.Channel) {
            if (Intrinsics.areEqual(channelPeer != null ? channelPeer.getChannelId() : null, WechatChannel.ID) && canUnlockWechat.invoke(channelPeer).booleanValue()) {
                return new Function0() { // from class: com.wangzan101.mika.task.TaskUnlockPolicyKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(TaskUnlockPolicyKt.taskUnlockAuthorization$lambda$2(canUnlockWechat, channelPeer));
                    }
                };
            }
        }
        if (origin == RunOrigin.Ui && localUnlockEnabled.invoke().booleanValue()) {
            return new Function0() { // from class: com.wangzan101.mika.task.TaskUnlockPolicyKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TaskUnlockPolicyKt.taskUnlockAuthorization$lambda$3(localUnlockEnabled));
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean taskUnlockAuthorization$lambda$2(Function1 function1, ChannelPeer channelPeer) {
        return ((Boolean) function1.invoke(channelPeer)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean taskUnlockAuthorization$lambda$3(Function0 function0) {
        return ((Boolean) function0.invoke()).booleanValue();
    }
}
