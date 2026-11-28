package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: VoiceHold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceHoldKt$holdToTalk$2$1", f = "VoiceHold.kt", i = {}, l = {456}, m = "invokeSuspend", n = {}, s = {})
final class VoiceHoldKt$holdToTalk$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $cancelLift;
    final /* synthetic */ Function0<Unit> $onTap;
    final /* synthetic */ Offset[] $origin;
    final /* synthetic */ float $sendLift;
    final /* synthetic */ VoiceHold $vh;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceHoldKt$holdToTalk$2$1(Function0<Unit> function0, VoiceHold voiceHold, Offset[] offsetArr, float f, float f2, Continuation<? super VoiceHoldKt$holdToTalk$2$1> continuation) {
        super(2, continuation);
        this.$onTap = function0;
        this.$vh = voiceHold;
        this.$origin = offsetArr;
        this.$cancelLift = f;
        this.$sendLift = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoiceHoldKt$holdToTalk$2$1 voiceHoldKt$holdToTalk$2$1 = new VoiceHoldKt$holdToTalk$2$1(this.$onTap, this.$vh, this.$origin, this.$cancelLift, this.$sendLift, continuation);
        voiceHoldKt$holdToTalk$2$1.L$0 = obj;
        return voiceHoldKt$holdToTalk$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((VoiceHoldKt$holdToTalk$2$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceHoldKt$holdToTalk$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceHold.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceHoldKt$holdToTalk$2$1$1", f = "VoiceHold.kt", i = {0, 1, 1, 2, 2, 3, 3, 3}, l = {457, 460, 483, 495}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "$this$awaitEachGesture", "down", "$this$awaitEachGesture", "down", "ended"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $cancelLift;
        final /* synthetic */ Function0<Unit> $onTap;
        final /* synthetic */ Offset[] $origin;
        final /* synthetic */ float $sendLift;
        final /* synthetic */ VoiceHold $vh;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function0<Unit> function0, VoiceHold voiceHold, Offset[] offsetArr, float f, float f2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onTap = function0;
            this.$vh = voiceHold;
            this.$origin = offsetArr;
            this.$cancelLift = f;
            this.$sendLift = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onTap, this.$vh, this.$origin, this.$cancelLift, this.$sendLift, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:62:0x0149 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x015c A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:9:0x0024, B:63:0x014a, B:64:0x0156, B:66:0x015c, B:71:0x0176, B:73:0x017a, B:76:0x0181, B:60:0x0138, B:78:0x01ba), top: B:95:0x0024 }] */
        /* JADX WARN: Code duplicated, block: B:73:0x017a A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:9:0x0024, B:63:0x014a, B:64:0x0156, B:66:0x015c, B:71:0x0176, B:73:0x017a, B:76:0x0181, B:60:0x0138, B:78:0x01ba), top: B:95:0x0024 }] */
        /* JADX WARN: Code duplicated, block: B:97:0x0175 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00db -> B:40:0x00de). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0147 -> B:63:0x014a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 489
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.ui.VoiceHoldKt$holdToTalk$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (ForEachGestureKt.awaitEachGesture((PointerInputScope) this.L$0, new AnonymousClass1(this.$onTap, this.$vh, this.$origin, this.$cancelLift, this.$sendLift, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
