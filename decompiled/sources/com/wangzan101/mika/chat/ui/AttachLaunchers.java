package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.chat.AttachFilesProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatAttachments.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B{\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/chat/ui/AttachLaunchers;", "", AttachFilesProvider.CAMERA, "Lkotlin/Function0;", "", "album", "files", "deviceFiles", "access", "Lcom/wangzan101/mika/chat/ui/PhotoAccess;", "recent", "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "grant", "toggle", "Lkotlin/Function1;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/chat/ui/PhotoAccess;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getCamera", "()Lkotlin/jvm/functions/Function0;", "getAlbum", "getFiles", "getDeviceFiles", "getAccess", "()Lcom/wangzan101/mika/chat/ui/PhotoAccess;", "getRecent", "()Ljava/util/List;", "getGrant", "getToggle", "()Lkotlin/jvm/functions/Function1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttachLaunchers {
    public static final int $stable = 8;
    private final PhotoAccess access;
    private final Function0<Unit> album;
    private final Function0<Unit> camera;
    private final Function0<Unit> deviceFiles;
    private final Function0<Unit> files;
    private final Function0<Unit> grant;
    private final List<PendingAttachment> recent;
    private final Function1<PendingAttachment, Unit> toggle;

    /* JADX WARN: Multi-variable type inference failed */
    public AttachLaunchers(Function0<Unit> camera, Function0<Unit> album, Function0<Unit> files, Function0<Unit> function0, PhotoAccess access, List<PendingAttachment> list, Function0<Unit> grant, Function1<? super PendingAttachment, Unit> toggle) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(album, "album");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(access, "access");
        Intrinsics.checkNotNullParameter(grant, "grant");
        Intrinsics.checkNotNullParameter(toggle, "toggle");
        this.camera = camera;
        this.album = album;
        this.files = files;
        this.deviceFiles = function0;
        this.access = access;
        this.recent = list;
        this.grant = grant;
        this.toggle = toggle;
    }

    public final Function0<Unit> getCamera() {
        return this.camera;
    }

    public final Function0<Unit> getAlbum() {
        return this.album;
    }

    public final Function0<Unit> getFiles() {
        return this.files;
    }

    public final Function0<Unit> getDeviceFiles() {
        return this.deviceFiles;
    }

    public final PhotoAccess getAccess() {
        return this.access;
    }

    public final List<PendingAttachment> getRecent() {
        return this.recent;
    }

    public final Function0<Unit> getGrant() {
        return this.grant;
    }

    public final Function1<PendingAttachment, Unit> getToggle() {
        return this.toggle;
    }
}
