package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunAssembly.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/task/RunPrompt;", "", "userScreens", "Lcom/wangzan101/mika/core/screen/user/UserScreenSource;", "basePrompt", "", "personaLabel", "runSpec", "Lcom/wangzan101/mika/core/run/RunSpec;", "<init>", "(Lcom/wangzan101/mika/core/screen/user/UserScreenSource;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/run/RunSpec;)V", "getUserScreens", "()Lcom/wangzan101/mika/core/screen/user/UserScreenSource;", "getBasePrompt", "()Ljava/lang/String;", "getPersonaLabel", "getRunSpec", "()Lcom/wangzan101/mika/core/run/RunSpec;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunPrompt {
    public static final int $stable = 8;
    private final String basePrompt;
    private final String personaLabel;
    private final RunSpec runSpec;
    private final UserScreenSource userScreens;

    public RunPrompt(UserScreenSource userScreens, String basePrompt, String str, RunSpec runSpec) {
        Intrinsics.checkNotNullParameter(userScreens, "userScreens");
        Intrinsics.checkNotNullParameter(basePrompt, "basePrompt");
        Intrinsics.checkNotNullParameter(runSpec, "runSpec");
        this.userScreens = userScreens;
        this.basePrompt = basePrompt;
        this.personaLabel = str;
        this.runSpec = runSpec;
    }

    public final String getBasePrompt() {
        return this.basePrompt;
    }

    public final String getPersonaLabel() {
        return this.personaLabel;
    }

    public final RunSpec getRunSpec() {
        return this.runSpec;
    }

    public final UserScreenSource getUserScreens() {
        return this.userScreens;
    }
}
