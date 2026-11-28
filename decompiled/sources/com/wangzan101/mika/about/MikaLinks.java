package com.wangzan101.mika.about;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MikaLinks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/about/MikaLinks;", "", "<init>", "()V", "REPO", "", "REPO_LABEL", "README", "RELEASES", "NEW_ISSUE", "X", "X_HANDLE", "LATEST_RELEASE_API", "issueBody", "d", "Lcom/wangzan101/mika/about/MikaLinks$Device;", "issueUrl", "encode", "s", "Device", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikaLinks {
    public static final int $stable = 0;
    public static final MikaLinks INSTANCE = new MikaLinks();
    public static final String LATEST_RELEASE_API = "https://api.github.com/repos/Arvindvincentz/mika-phone/releases/latest";
    public static final String NEW_ISSUE = "https://github.com/Arvindvincentz/mika-phone/issues/new";
    public static final String PRIVACY_POLICY = "https://github.com/Arvindvincentz/mika-phone/blob/main/PRIVACY_POLICY.md";
    public static final String README = "https://github.com/Arvindvincentz/mika-phone#readme";
    public static final String RELEASES = "https://github.com/Arvindvincentz/mika-phone/releases";
    public static final String REPO = "https://github.com/Arvindvincentz/mika-phone";
    public static final String REPO_LABEL = "github.com/Arvindvincentz/mika-phone";
    public static final String X = "https://x.com/wangzan101";
    public static final String X_HANDLE = "@wangzan101";

    private MikaLinks() {
    }

    /* JADX INFO: compiled from: MikaLinks.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/about/MikaLinks$Device;", "", "manufacturer", "", ProviderStore.USE_MODEL, "androidRelease", "sdk", "", "versionName", "build", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getManufacturer", "()Ljava/lang/String;", "getModel", "getAndroidRelease", "getSdk", "()I", "getVersionName", "getBuild", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Device {
        public static final int $stable = 0;
        private final String androidRelease;
        private final String build;
        private final String manufacturer;
        private final String model;
        private final int sdk;
        private final String versionName;

        public static /* synthetic */ Device copy$default(Device device, String str, String str2, String str3, int i, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = device.manufacturer;
            }
            if ((i2 & 2) != 0) {
                str2 = device.model;
            }
            String str6 = str2;
            if ((i2 & 4) != 0) {
                str3 = device.androidRelease;
            }
            String str7 = str3;
            if ((i2 & 8) != 0) {
                i = device.sdk;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                str4 = device.versionName;
            }
            String str8 = str4;
            if ((i2 & 32) != 0) {
                str5 = device.build;
            }
            return device.copy(str, str6, str7, i3, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getManufacturer() {
            return this.manufacturer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAndroidRelease() {
            return this.androidRelease;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSdk() {
            return this.sdk;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getVersionName() {
            return this.versionName;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getBuild() {
            return this.build;
        }

        public final Device copy(String manufacturer, String model, String androidRelease, int sdk, String versionName, String build) {
            Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(androidRelease, "androidRelease");
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(build, "build");
            return new Device(manufacturer, model, androidRelease, sdk, versionName, build);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Device)) {
                return false;
            }
            Device device = (Device) other;
            return Intrinsics.areEqual(this.manufacturer, device.manufacturer) && Intrinsics.areEqual(this.model, device.model) && Intrinsics.areEqual(this.androidRelease, device.androidRelease) && this.sdk == device.sdk && Intrinsics.areEqual(this.versionName, device.versionName) && Intrinsics.areEqual(this.build, device.build);
        }

        public int hashCode() {
            return (((((((((this.manufacturer.hashCode() * 31) + this.model.hashCode()) * 31) + this.androidRelease.hashCode()) * 31) + Integer.hashCode(this.sdk)) * 31) + this.versionName.hashCode()) * 31) + this.build.hashCode();
        }

        public String toString() {
            return "Device(manufacturer=" + this.manufacturer + ", model=" + this.model + ", androidRelease=" + this.androidRelease + ", sdk=" + this.sdk + ", versionName=" + this.versionName + ", build=" + this.build + ")";
        }

        public Device(String manufacturer, String model, String androidRelease, int i, String versionName, String build) {
            Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(androidRelease, "androidRelease");
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(build, "build");
            this.manufacturer = manufacturer;
            this.model = model;
            this.androidRelease = androidRelease;
            this.sdk = i;
            this.versionName = versionName;
            this.build = build;
        }

        public final String getManufacturer() {
            return this.manufacturer;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getAndroidRelease() {
            return this.androidRelease;
        }

        public final int getSdk() {
            return this.sdk;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        public final String getBuild() {
            return this.build;
        }
    }

    public final String issueBody(Device d) {
        String model;
        Intrinsics.checkNotNullParameter(d, "d");
        if (StringsKt.startsWith(d.getModel(), d.getManufacturer(), true)) {
            model = d.getModel();
        } else {
            model = d.getManufacturer() + StringUtils.SPACE + d.getModel();
        }
        return UiTextKt.tr(R.string.issue_body, StringsKt.trim((CharSequence) model).toString(), d.getAndroidRelease(), Integer.valueOf(d.getSdk()), d.getVersionName(), d.getBuild());
    }

    public final String issueUrl(Device d) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(d, "d");
        return "https://github.com/Arvindvincentz/mika-phone/issues/new?title=&body=" + encode(issueBody(d));
    }

    private final String encode(String s) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(s, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }
}
