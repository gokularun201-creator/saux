package com.wangzan101.mika.capsule;

import com.wangzan101.mika.cap.phone.a11y.MainScreenCapture;
import com.wangzan101.mika.cap.phone.a11y.OverlayWindow;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.a11y.ScreenRead;
import com.wangzan101.mika.settings.AppAccessStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleInputOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenRead;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleInputOpsKt$captureScreen$capture$1", f = "CapsuleInputOps.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleInputOpsKt$captureScreen$capture$1 extends SuspendLambda implements Function1<Continuation<? super Pair<? extends ScreenAccessibility.MainShot, ? extends ScreenRead>>, Object> {
    final /* synthetic */ OverlayWindow $c;
    final /* synthetic */ ScreenAccessibility $service;
    final /* synthetic */ Set<String> $sources;
    final /* synthetic */ AppAccessStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleInputOpsKt$captureScreen$capture$1(OverlayWindow overlayWindow, ScreenAccessibility screenAccessibility, Set<String> set, AppAccessStore appAccessStore, Continuation<? super CapsuleInputOpsKt$captureScreen$capture$1> continuation) {
        super(1, continuation);
        this.$c = overlayWindow;
        this.$service = screenAccessibility;
        this.$sources = set;
        this.$store = appAccessStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CapsuleInputOpsKt$captureScreen$capture$1(this.$c, this.$service, this.$sources, this.$store, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Pair<? extends ScreenAccessibility.MainShot, ? extends ScreenRead>> continuation) {
        return invoke2((Continuation<? super Pair<? extends ScreenAccessibility.MainShot, ScreenRead>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super Pair<? extends ScreenAccessibility.MainShot, ScreenRead>> continuation) {
        return ((CapsuleInputOpsKt$captureScreen$capture$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleInputOpsKt$captureScreen$capture$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleInputOps.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenRead;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleInputOpsKt$captureScreen$capture$1$1", f = "CapsuleInputOps.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Pair<? extends ScreenAccessibility.MainShot, ? extends ScreenRead>>, Object> {
        final /* synthetic */ ScreenAccessibility $service;
        final /* synthetic */ Set<String> $sources;
        final /* synthetic */ AppAccessStore $store;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ScreenAccessibility screenAccessibility, Set<String> set, AppAccessStore appAccessStore, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$service = screenAccessibility;
            this.$sources = set;
            this.$store = appAccessStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$service, this.$sources, this.$store, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Pair<? extends ScreenAccessibility.MainShot, ? extends ScreenRead>> continuation) {
            return invoke2((Continuation<? super Pair<? extends ScreenAccessibility.MainShot, ScreenRead>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super Pair<? extends ScreenAccessibility.MainShot, ScreenRead>> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(MainScreenCapture.INSTANCE.sourcePackages(this.$service), this.$sources)) {
                    Set<String> set = this.$sources;
                    AppAccessStore appAccessStore = this.$store;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator<T> it = set.iterator();
                        while (it.hasNext()) {
                            if (!appAccessStore.current().canShare((String) it.next())) {
                            }
                        }
                    }
                    this.label = 1;
                    obj = MainScreenCapture.INSTANCE.shoot(this.$service, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (Pair) obj;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = CapsuleInputOpsKt.captureScreen$hidden(this.$c, new AnonymousClass1(this.$service, this.$sources, this.$store, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
