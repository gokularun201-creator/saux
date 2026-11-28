package com.wangzan101.mika.cap.phone.shell;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class MainScreenWatch$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ MainScreenWatch f$0;

    public /* synthetic */ MainScreenWatch$$ExternalSyntheticLambda0(MainScreenWatch mainScreenWatch) {
        this.f$0 = mainScreenWatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.poll();
    }
}
