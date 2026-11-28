package com.wangzan101.mika.mcp;

import com.wangzan101.mika.core.cap.mcp.McpPackageSpec;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: McpPackageConsent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\bJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/mcp/McpPackageConsent;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", HelperHandoff.KEY_ACCEPTED, "", "Lcom/wangzan101/mika/core/cap/mcp/McpPackageSpec;", "json", "Lkotlinx/serialization/json/Json;", "", "spec", "accept", "", "clear", "load", "f", "save", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpPackageConsent {
    public static final int $stable = 8;
    private final Set<McpPackageSpec> accepted;
    private final File file;
    private final Json json;

    /* JADX WARN: Multi-variable type inference failed */
    public McpPackageConsent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public McpPackageConsent(File file) {
        this.file = file;
        this.accepted = new LinkedHashSet();
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.mcp.McpPackageConsent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpPackageConsent.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        if (file != null) {
            load(file);
        }
    }

    public /* synthetic */ McpPackageConsent(File file, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final boolean accepted(McpPackageSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return this.accepted.contains(spec);
    }

    public final void accept(McpPackageSpec spec) throws IOException {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.accepted.add(spec);
        File file = this.file;
        if (file != null) {
            save(file);
        }
    }

    public final void clear() throws IOException {
        this.accepted.clear();
        File file = this.file;
        if (file != null) {
            save(file);
        }
    }

    private final void load(File f) {
        Object objM9749constructorimpl;
        if (f.isFile()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                McpPackageConsent mcpPackageConsent = this;
                Json json = this.json;
                String text$default = FilesKt.readText$default(f, null, 1, null);
                json.getSerializersModule();
                objM9749constructorimpl = Result.m9749constructorimpl((List) json.decodeFromString(new ArrayListSerializer(McpPackageSpec.INSTANCE.serializer()), text$default));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            List list = (List) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            if (list != null) {
                CollectionsKt.addAll(this.accepted, list);
            }
        }
    }

    private final void save(File f) throws IOException {
        File parentFile = f.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(f.getPath() + ".tmp");
        Json json = this.json;
        List list = CollectionsKt.toList(this.accepted);
        json.getSerializersModule();
        FilesKt.writeText$default(file, json.encodeToString(new ArrayListSerializer(McpPackageSpec.INSTANCE.serializer()), list), null, 2, null);
        Files.move(file.toPath(), f.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }
}
