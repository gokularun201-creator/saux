package com.wangzan101.mika.core.self;

import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\bF\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0006HÆ\u0003J\t\u0010G\u001a\u00020\bHÆ\u0003J\t\u0010H\u001a\u00020\u0006HÆ\u0003J\t\u0010I\u001a\u00020\u0006HÆ\u0003J\t\u0010J\u001a\u00020\u0006HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0006HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00101J\t\u0010P\u001a\u00020\u0006HÆ\u0003J\t\u0010Q\u001a\u00020\u0006HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010T\u001a\u00020\bHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010V\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010:J\t\u0010W\u001a\u00020\bHÆ\u0003J\t\u0010X\u001a\u00020\bHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eHÆ\u0003J\t\u0010]\u001a\u00020\u0006HÆ\u0003J¦\u0002\u0010^\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00062\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010_J\u0013\u0010`\u001a\u00020\u00062\b\u0010a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010b\u001a\u00020\bHÖ\u0001J\t\u0010c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u0010&R\u0011\u0010\u0012\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#R\u0011\u0010\u0015\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010(R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010#R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010;\u001a\u0004\b9\u0010:R\u0011\u0010\u0018\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010(R\u0011\u0010\u0019\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b=\u0010(R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010#R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010#R\u0011\u0010\u001c\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b@\u0010&R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0011\u0010\u001f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bC\u0010&¨\u0006d"}, d2 = {"Lcom/wangzan101/mika/core/self/SelfStatus;", "", "appVersion", "", "appBuild", "beta", "", "sdk", "", "selfOperate", "selfConfigure", "foreground", "mainModel", "accessibility", "builtinShell", "notificationsAllowed", "batteryUnrestricted", "browserAvailable", "webSearchConfigured", "userPageHost", "userPageTitle", "keptPages", "taskState", "taskStep", "otherRuns", "plans", "updateVersion", SandboxGroupKt.SANDBOX, "mcpInbound", "mcpServers", "", "relayEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZIZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;ZZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;IILjava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)V", "getAppVersion", "()Ljava/lang/String;", "getAppBuild", "getBeta", "()Z", "getSdk", "()I", "getSelfOperate", "getSelfConfigure", "getForeground", "getMainModel", "getAccessibility", "getBuiltinShell", "getNotificationsAllowed", "getBatteryUnrestricted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBrowserAvailable", "getWebSearchConfigured", "getUserPageHost", "getUserPageTitle", "getKeptPages", "getTaskState", "getTaskStep", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOtherRuns", "getPlans", "getUpdateVersion", "getSandbox", "getMcpInbound", "getMcpServers", "()Ljava/util/List;", "getRelayEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "(Ljava/lang/String;Ljava/lang/String;ZIZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;ZZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;IILjava/lang/String;Ljava/lang/String;ZLjava/util/List;Z)Lcom/wangzan101/mika/core/self/SelfStatus;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelfStatus {
    private final String accessibility;
    private final String appBuild;
    private final String appVersion;
    private final Boolean batteryUnrestricted;
    private final boolean beta;
    private final boolean browserAvailable;
    private final String builtinShell;
    private final boolean foreground;
    private final int keptPages;
    private final String mainModel;
    private final boolean mcpInbound;
    private final List<String> mcpServers;
    private final boolean notificationsAllowed;
    private final int otherRuns;
    private final int plans;
    private final boolean relayEnabled;
    private final String sandbox;
    private final int sdk;
    private final boolean selfConfigure;
    private final boolean selfOperate;
    private final String taskState;
    private final Integer taskStep;
    private final String updateVersion;
    private final String userPageHost;
    private final String userPageTitle;
    private final boolean webSearchConfigured;

    public SelfStatus() {
        this(null, null, false, 0, false, false, false, null, null, null, false, null, false, false, null, null, 0, null, null, 0, 0, null, null, false, null, false, 67108863, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBuiltinShell() {
        return this.builtinShell;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getNotificationsAllowed() {
        return this.notificationsAllowed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getBatteryUnrestricted() {
        return this.batteryUnrestricted;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getBrowserAvailable() {
        return this.browserAvailable;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getWebSearchConfigured() {
        return this.webSearchConfigured;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUserPageHost() {
        return this.userPageHost;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getUserPageTitle() {
        return this.userPageTitle;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getKeptPages() {
        return this.keptPages;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getTaskState() {
        return this.taskState;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getTaskStep() {
        return this.taskStep;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppBuild() {
        return this.appBuild;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getOtherRuns() {
        return this.otherRuns;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getPlans() {
        return this.plans;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getUpdateVersion() {
        return this.updateVersion;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getSandbox() {
        return this.sandbox;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getMcpInbound() {
        return this.mcpInbound;
    }

    public final List<String> component25() {
        return this.mcpServers;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getRelayEnabled() {
        return this.relayEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getBeta() {
        return this.beta;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSdk() {
        return this.sdk;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSelfOperate() {
        return this.selfOperate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSelfConfigure() {
        return this.selfConfigure;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getForeground() {
        return this.foreground;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMainModel() {
        return this.mainModel;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    public final SelfStatus copy(String appVersion, String appBuild, boolean beta, int sdk, boolean selfOperate, boolean selfConfigure, boolean foreground, String mainModel, String accessibility, String builtinShell, boolean notificationsAllowed, Boolean batteryUnrestricted, boolean browserAvailable, boolean webSearchConfigured, String userPageHost, String userPageTitle, int keptPages, String taskState, Integer taskStep, int otherRuns, int plans, String updateVersion, String sandbox, boolean mcpInbound, List<String> mcpServers, boolean relayEnabled) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appBuild, "appBuild");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(builtinShell, "builtinShell");
        Intrinsics.checkNotNullParameter(sandbox, "sandbox");
        Intrinsics.checkNotNullParameter(mcpServers, "mcpServers");
        return new SelfStatus(appVersion, appBuild, beta, sdk, selfOperate, selfConfigure, foreground, mainModel, accessibility, builtinShell, notificationsAllowed, batteryUnrestricted, browserAvailable, webSearchConfigured, userPageHost, userPageTitle, keptPages, taskState, taskStep, otherRuns, plans, updateVersion, sandbox, mcpInbound, mcpServers, relayEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfStatus)) {
            return false;
        }
        SelfStatus selfStatus = (SelfStatus) other;
        return Intrinsics.areEqual(this.appVersion, selfStatus.appVersion) && Intrinsics.areEqual(this.appBuild, selfStatus.appBuild) && this.beta == selfStatus.beta && this.sdk == selfStatus.sdk && this.selfOperate == selfStatus.selfOperate && this.selfConfigure == selfStatus.selfConfigure && this.foreground == selfStatus.foreground && Intrinsics.areEqual(this.mainModel, selfStatus.mainModel) && Intrinsics.areEqual(this.accessibility, selfStatus.accessibility) && Intrinsics.areEqual(this.builtinShell, selfStatus.builtinShell) && this.notificationsAllowed == selfStatus.notificationsAllowed && Intrinsics.areEqual(this.batteryUnrestricted, selfStatus.batteryUnrestricted) && this.browserAvailable == selfStatus.browserAvailable && this.webSearchConfigured == selfStatus.webSearchConfigured && Intrinsics.areEqual(this.userPageHost, selfStatus.userPageHost) && Intrinsics.areEqual(this.userPageTitle, selfStatus.userPageTitle) && this.keptPages == selfStatus.keptPages && Intrinsics.areEqual(this.taskState, selfStatus.taskState) && Intrinsics.areEqual(this.taskStep, selfStatus.taskStep) && this.otherRuns == selfStatus.otherRuns && this.plans == selfStatus.plans && Intrinsics.areEqual(this.updateVersion, selfStatus.updateVersion) && Intrinsics.areEqual(this.sandbox, selfStatus.sandbox) && this.mcpInbound == selfStatus.mcpInbound && Intrinsics.areEqual(this.mcpServers, selfStatus.mcpServers) && this.relayEnabled == selfStatus.relayEnabled;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.appVersion.hashCode() * 31) + this.appBuild.hashCode()) * 31) + Boolean.hashCode(this.beta)) * 31) + Integer.hashCode(this.sdk)) * 31) + Boolean.hashCode(this.selfOperate)) * 31) + Boolean.hashCode(this.selfConfigure)) * 31) + Boolean.hashCode(this.foreground)) * 31;
        String str = this.mainModel;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.accessibility.hashCode()) * 31) + this.builtinShell.hashCode()) * 31) + Boolean.hashCode(this.notificationsAllowed)) * 31;
        Boolean bool = this.batteryUnrestricted;
        int iHashCode3 = (((((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.browserAvailable)) * 31) + Boolean.hashCode(this.webSearchConfigured)) * 31;
        String str2 = this.userPageHost;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userPageTitle;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.keptPages)) * 31;
        String str4 = this.taskState;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.taskStep;
        int iHashCode7 = (((((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.otherRuns)) * 31) + Integer.hashCode(this.plans)) * 31;
        String str5 = this.updateVersion;
        return ((((((((iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.sandbox.hashCode()) * 31) + Boolean.hashCode(this.mcpInbound)) * 31) + this.mcpServers.hashCode()) * 31) + Boolean.hashCode(this.relayEnabled);
    }

    public String toString() {
        return "SelfStatus(appVersion=" + this.appVersion + ", appBuild=" + this.appBuild + ", beta=" + this.beta + ", sdk=" + this.sdk + ", selfOperate=" + this.selfOperate + ", selfConfigure=" + this.selfConfigure + ", foreground=" + this.foreground + ", mainModel=" + this.mainModel + ", accessibility=" + this.accessibility + ", builtinShell=" + this.builtinShell + ", notificationsAllowed=" + this.notificationsAllowed + ", batteryUnrestricted=" + this.batteryUnrestricted + ", browserAvailable=" + this.browserAvailable + ", webSearchConfigured=" + this.webSearchConfigured + ", userPageHost=" + this.userPageHost + ", userPageTitle=" + this.userPageTitle + ", keptPages=" + this.keptPages + ", taskState=" + this.taskState + ", taskStep=" + this.taskStep + ", otherRuns=" + this.otherRuns + ", plans=" + this.plans + ", updateVersion=" + this.updateVersion + ", sandbox=" + this.sandbox + ", mcpInbound=" + this.mcpInbound + ", mcpServers=" + this.mcpServers + ", relayEnabled=" + this.relayEnabled + ")";
    }

    public SelfStatus(String appVersion, String appBuild, boolean z, int i, boolean z2, boolean z3, boolean z4, String str, String accessibility, String builtinShell, boolean z5, Boolean bool, boolean z6, boolean z7, String str2, String str3, int i2, String str4, Integer num, int i3, int i4, String str5, String sandbox, boolean z8, List<String> mcpServers, boolean z9) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appBuild, "appBuild");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(builtinShell, "builtinShell");
        Intrinsics.checkNotNullParameter(sandbox, "sandbox");
        Intrinsics.checkNotNullParameter(mcpServers, "mcpServers");
        this.appVersion = appVersion;
        this.appBuild = appBuild;
        this.beta = z;
        this.sdk = i;
        this.selfOperate = z2;
        this.selfConfigure = z3;
        this.foreground = z4;
        this.mainModel = str;
        this.accessibility = accessibility;
        this.builtinShell = builtinShell;
        this.notificationsAllowed = z5;
        this.batteryUnrestricted = bool;
        this.browserAvailable = z6;
        this.webSearchConfigured = z7;
        this.userPageHost = str2;
        this.userPageTitle = str3;
        this.keptPages = i2;
        this.taskState = str4;
        this.taskStep = num;
        this.otherRuns = i3;
        this.plans = i4;
        this.updateVersion = str5;
        this.sandbox = sandbox;
        this.mcpInbound = z8;
        this.mcpServers = mcpServers;
        this.relayEnabled = z9;
    }

    public /* synthetic */ SelfStatus(String str, String str2, boolean z, int i, boolean z2, boolean z3, boolean z4, String str3, String str4, String str5, boolean z5, Boolean bool, boolean z6, boolean z7, String str6, String str7, int i2, String str8, Integer num, int i3, int i4, String str9, String str10, boolean z8, List list, boolean z9, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? false : z, (i5 & 8) != 0 ? 0 : i, (i5 & 16) != 0 ? false : z2, (i5 & 32) != 0 ? false : z3, (i5 & 64) != 0 ? false : z4, (i5 & 128) != 0 ? null : str3, (i5 & 256) != 0 ? "" : str4, (i5 & 512) != 0 ? "" : str5, (i5 & 1024) != 0 ? false : z5, (i5 & 2048) != 0 ? null : bool, (i5 & 4096) != 0 ? false : z6, (i5 & 8192) != 0 ? false : z7, (i5 & 16384) != 0 ? null : str6, (i5 & 32768) != 0 ? null : str7, (i5 & 65536) != 0 ? 0 : i2, (i5 & 131072) != 0 ? null : str8, (i5 & 262144) != 0 ? null : num, (i5 & 524288) != 0 ? 0 : i3, (i5 & 1048576) != 0 ? 0 : i4, (i5 & 2097152) != 0 ? null : str9, (i5 & 4194304) != 0 ? "" : str10, (i5 & 8388608) != 0 ? false : z8, (i5 & 16777216) != 0 ? CollectionsKt.emptyList() : list, (i5 & 33554432) != 0 ? false : z9);
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getAppBuild() {
        return this.appBuild;
    }

    public final boolean getBeta() {
        return this.beta;
    }

    public final int getSdk() {
        return this.sdk;
    }

    public final boolean getSelfOperate() {
        return this.selfOperate;
    }

    public final boolean getSelfConfigure() {
        return this.selfConfigure;
    }

    public final boolean getForeground() {
        return this.foreground;
    }

    public final String getMainModel() {
        return this.mainModel;
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final String getBuiltinShell() {
        return this.builtinShell;
    }

    public final boolean getNotificationsAllowed() {
        return this.notificationsAllowed;
    }

    public final Boolean getBatteryUnrestricted() {
        return this.batteryUnrestricted;
    }

    public final boolean getBrowserAvailable() {
        return this.browserAvailable;
    }

    public final boolean getWebSearchConfigured() {
        return this.webSearchConfigured;
    }

    public final String getUserPageHost() {
        return this.userPageHost;
    }

    public final String getUserPageTitle() {
        return this.userPageTitle;
    }

    public final int getKeptPages() {
        return this.keptPages;
    }

    public final String getTaskState() {
        return this.taskState;
    }

    public final Integer getTaskStep() {
        return this.taskStep;
    }

    public final int getOtherRuns() {
        return this.otherRuns;
    }

    public final int getPlans() {
        return this.plans;
    }

    public final String getUpdateVersion() {
        return this.updateVersion;
    }

    public final String getSandbox() {
        return this.sandbox;
    }

    public final boolean getMcpInbound() {
        return this.mcpInbound;
    }

    public final List<String> getMcpServers() {
        return this.mcpServers;
    }

    public final boolean getRelayEnabled() {
        return this.relayEnabled;
    }
}
