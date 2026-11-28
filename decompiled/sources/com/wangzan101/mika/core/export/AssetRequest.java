package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/export/AssetRequest;", "", "Workspace", "UserScreen", "ContentUri", "Lcom/wangzan101/mika/core/export/AssetRequest$ContentUri;", "Lcom/wangzan101/mika/core/export/AssetRequest$UserScreen;", "Lcom/wangzan101/mika/core/export/AssetRequest$Workspace;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AssetRequest {

    /* JADX INFO: compiled from: ExportContracts.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/export/AssetRequest$Workspace;", "Lcom/wangzan101/mika/core/export/AssetRequest;", "path", "", "<init>", "(Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Workspace implements AssetRequest {
        private final String path;

        public static /* synthetic */ Workspace copy$default(Workspace workspace, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = workspace.path;
            }
            return workspace.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final Workspace copy(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new Workspace(path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Workspace) && Intrinsics.areEqual(this.path, ((Workspace) other).path);
        }

        public int hashCode() {
            return this.path.hashCode();
        }

        public String toString() {
            return "Workspace(path=" + this.path + ")";
        }

        public Workspace(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
        }

        public final String getPath() {
            return this.path;
        }
    }

    /* JADX INFO: compiled from: ExportContracts.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/export/AssetRequest$UserScreen;", "Lcom/wangzan101/mika/core/export/AssetRequest;", "screenId", "", "<init>", "(Ljava/lang/String;)V", "getScreenId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UserScreen implements AssetRequest {
        private final String screenId;

        public static /* synthetic */ UserScreen copy$default(UserScreen userScreen, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = userScreen.screenId;
            }
            return userScreen.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenId() {
            return this.screenId;
        }

        public final UserScreen copy(String screenId) {
            Intrinsics.checkNotNullParameter(screenId, "screenId");
            return new UserScreen(screenId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UserScreen) && Intrinsics.areEqual(this.screenId, ((UserScreen) other).screenId);
        }

        public int hashCode() {
            return this.screenId.hashCode();
        }

        public String toString() {
            return "UserScreen(screenId=" + this.screenId + ")";
        }

        public UserScreen(String screenId) {
            Intrinsics.checkNotNullParameter(screenId, "screenId");
            this.screenId = screenId;
        }

        public final String getScreenId() {
            return this.screenId;
        }
    }

    /* JADX INFO: compiled from: ExportContracts.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/export/AssetRequest$ContentUri;", "Lcom/wangzan101/mika/core/export/AssetRequest;", "uri", "", "<init>", "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ContentUri implements AssetRequest {
        private final String uri;

        public static /* synthetic */ ContentUri copy$default(ContentUri contentUri, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = contentUri.uri;
            }
            return contentUri.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        public final ContentUri copy(String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new ContentUri(uri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentUri) && Intrinsics.areEqual(this.uri, ((ContentUri) other).uri);
        }

        public int hashCode() {
            return this.uri.hashCode();
        }

        public String toString() {
            return "ContentUri(uri=" + this.uri + ")";
        }

        public ContentUri(String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
        }

        public final String getUri() {
            return this.uri;
        }
    }
}
