package com.wangzan101.mika.plugin;

import com.wangzan101.mika.BuildConfig;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: PluginManifest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002LMB¹\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\r\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018BÃ\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\r\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\r\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0017\u0010\u001cJ\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010/\u001a\u00020\u0005J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000f0\rHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00110\rHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00130\rHÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00150\rHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J»\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0003HÖ\u0001J\t\u0010C\u001a\u00020\u0005HÖ\u0001J%\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0001¢\u0006\u0002\bKR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010(R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 ¨\u0006N"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginManifest;", "", "schema", "", "id", "", "name", "version", "kind", "minApp", "author", "description", "permissions", "", "tools", "Lcom/wangzan101/mika/plugin/PluginToolDecl;", "skills", "Lcom/wangzan101/mika/plugin/PluginSkillDecl;", "pages", "Lcom/wangzan101/mika/plugin/PluginPageDecl;", "settings", "Lcom/wangzan101/mika/plugin/PluginSettingDecl;", "promptTransform", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSchema", "()I", "getId", "()Ljava/lang/String;", "getName", "getVersion", "getKind", "getMinApp", "getAuthor", "getDescription", "getPermissions", "()Ljava/util/List;", "getTools", "getSkills", "getPages", "getSettings", "getPromptTransform", "validate", "currentAppVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "Companion", "$serializer", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class PluginManifest {
    public static final String ERR_ID = "invalid_id";
    public static final String ERR_INVALID_PERMISSION = "invalid_permission";
    public static final String ERR_INVALID_PROMPT_TRANSFORM = "invalid_prompt_transform";
    public static final String ERR_KIND = "unsupported_kind";
    public static final String ERR_MIN_APP = "invalid_min_app";
    public static final String ERR_MIN_APP_TOO_HIGH = "app_too_old";
    public static final String ERR_NAME = "missing_name";
    public static final String ERR_ONLY_SKILLS = "only_skills_supported";
    public static final String ERR_PERMISSIONS = "permissions_unsupported";
    public static final String ERR_SCHEMA = "schema_unsupported";
    public static final String ERR_SCRIPT_NOT_SH = "script_not_sh";
    public static final String ERR_SKILL = "invalid_skill";
    public static final String ERR_SKILL_PATH = "invalid_skill_path";
    public static final String ERR_TOOL = "invalid_tool";
    public static final String ERR_VERSION = "invalid_version";
    public static final String KIND_CAPABILITY = "capability";
    public static final int SCHEMA = 1;
    private final String author;
    private final String description;
    private final String id;
    private final String kind;
    private final String minApp;
    private final String name;
    private final List<PluginPageDecl> pages;
    private final List<String> permissions;
    private final String promptTransform;
    private final int schema;
    private final List<PluginSettingDecl> settings;
    private final List<PluginSkillDecl> skills;
    private final List<PluginToolDecl> tools;
    private final String version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.plugin.PluginManifest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PluginManifest._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.plugin.PluginManifest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PluginManifest._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.plugin.PluginManifest$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PluginManifest._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.plugin.PluginManifest$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PluginManifest._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.plugin.PluginManifest$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PluginManifest._childSerializers$_anonymous_$5();
        }
    }), null};
    private static final Regex ID = new Regex("^[a-z0-9]+(\\.[a-z0-9_-]+)+$");
    private static final Regex SKILL_NAME = new Regex("^[a-z0-9]+(?:-[a-z0-9]+)*$");
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.plugin.PluginManifest$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PluginManifest.json$lambda$6((JsonBuilder) obj);
        }
    }, 1, null);

    public PluginManifest() {
        this(0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (String) null, 16383, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(PluginToolDecl$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(PluginSkillDecl$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(PluginPageDecl$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new ArrayListSerializer(PluginSettingDecl$$serializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSchema() {
        return this.schema;
    }

    public final List<PluginToolDecl> component10() {
        return this.tools;
    }

    public final List<PluginSkillDecl> component11() {
        return this.skills;
    }

    public final List<PluginPageDecl> component12() {
        return this.pages;
    }

    public final List<PluginSettingDecl> component13() {
        return this.settings;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPromptTransform() {
        return this.promptTransform;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMinApp() {
        return this.minApp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<String> component9() {
        return this.permissions;
    }

    public final PluginManifest copy(int schema, String id, String name, String version, String kind, String minApp, String author, String description, List<String> permissions, List<PluginToolDecl> tools, List<PluginSkillDecl> skills, List<PluginPageDecl> pages, List<PluginSettingDecl> settings, String promptTransform) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(skills, "skills");
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(settings, "settings");
        return new PluginManifest(schema, id, name, version, kind, minApp, author, description, permissions, tools, skills, pages, settings, promptTransform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PluginManifest)) {
            return false;
        }
        PluginManifest pluginManifest = (PluginManifest) other;
        return this.schema == pluginManifest.schema && Intrinsics.areEqual(this.id, pluginManifest.id) && Intrinsics.areEqual(this.name, pluginManifest.name) && Intrinsics.areEqual(this.version, pluginManifest.version) && Intrinsics.areEqual(this.kind, pluginManifest.kind) && Intrinsics.areEqual(this.minApp, pluginManifest.minApp) && Intrinsics.areEqual(this.author, pluginManifest.author) && Intrinsics.areEqual(this.description, pluginManifest.description) && Intrinsics.areEqual(this.permissions, pluginManifest.permissions) && Intrinsics.areEqual(this.tools, pluginManifest.tools) && Intrinsics.areEqual(this.skills, pluginManifest.skills) && Intrinsics.areEqual(this.pages, pluginManifest.pages) && Intrinsics.areEqual(this.settings, pluginManifest.settings) && Intrinsics.areEqual(this.promptTransform, pluginManifest.promptTransform);
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.schema) * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31) + this.version.hashCode()) * 31) + this.kind.hashCode()) * 31;
        String str = this.minApp;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.author;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode4 = (((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.permissions.hashCode()) * 31) + this.tools.hashCode()) * 31) + this.skills.hashCode()) * 31) + this.pages.hashCode()) * 31) + this.settings.hashCode()) * 31;
        String str4 = this.promptTransform;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "PluginManifest(schema=" + this.schema + ", id=" + this.id + ", name=" + this.name + ", version=" + this.version + ", kind=" + this.kind + ", minApp=" + this.minApp + ", author=" + this.author + ", description=" + this.description + ", permissions=" + this.permissions + ", tools=" + this.tools + ", skills=" + this.skills + ", pages=" + this.pages + ", settings=" + this.settings + ", promptTransform=" + this.promptTransform + ")";
    }

    public /* synthetic */ PluginManifest(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, List list3, List list4, List list5, String str8, SerializationConstructorMarker serializationConstructorMarker) {
        this.schema = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.id = "";
        } else {
            this.id = str;
        }
        if ((i & 4) == 0) {
            this.name = "";
        } else {
            this.name = str2;
        }
        if ((i & 8) == 0) {
            this.version = "";
        } else {
            this.version = str3;
        }
        this.kind = (i & 16) == 0 ? KIND_CAPABILITY : str4;
        if ((i & 32) == 0) {
            this.minApp = null;
        } else {
            this.minApp = str5;
        }
        if ((i & 64) == 0) {
            this.author = null;
        } else {
            this.author = str6;
        }
        if ((i & 128) == 0) {
            this.description = null;
        } else {
            this.description = str7;
        }
        this.permissions = (i & 256) == 0 ? CollectionsKt.emptyList() : list;
        this.tools = (i & 512) == 0 ? CollectionsKt.emptyList() : list2;
        this.skills = (i & 1024) == 0 ? CollectionsKt.emptyList() : list3;
        this.pages = (i & 2048) == 0 ? CollectionsKt.emptyList() : list4;
        this.settings = (i & 4096) == 0 ? CollectionsKt.emptyList() : list5;
        if ((i & 8192) == 0) {
            this.promptTransform = null;
        } else {
            this.promptTransform = str8;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(PluginManifest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.schema != 0) {
            output.encodeIntElement(serialDesc, 0, self.schema);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.id, "")) {
            output.encodeStringElement(serialDesc, 1, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.name, "")) {
            output.encodeStringElement(serialDesc, 2, self.name);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.version, "")) {
            output.encodeStringElement(serialDesc, 3, self.version);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.kind, KIND_CAPABILITY)) {
            output.encodeStringElement(serialDesc, 4, self.kind);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.minApp != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.minApp);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.author != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.author);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.description != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.description);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.permissions, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.permissions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.tools, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.tools);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.skills, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.skills);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.pages, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.pages);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.settings, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.settings);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 13) && self.promptTransform == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.promptTransform);
    }

    public PluginManifest(int i, String id, String name, String version, String kind, String str, String str2, String str3, List<String> permissions, List<PluginToolDecl> tools, List<PluginSkillDecl> skills, List<PluginPageDecl> pages, List<PluginSettingDecl> settings, String str4) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(skills, "skills");
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.schema = i;
        this.id = id;
        this.name = name;
        this.version = version;
        this.kind = kind;
        this.minApp = str;
        this.author = str2;
        this.description = str3;
        this.permissions = permissions;
        this.tools = tools;
        this.skills = skills;
        this.pages = pages;
        this.settings = settings;
        this.promptTransform = str4;
    }

    public /* synthetic */ PluginManifest(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, List list3, List list4, List list5, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) == 0 ? str3 : "", (i2 & 16) != 0 ? KIND_CAPABILITY : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? CollectionsKt.emptyList() : list, (i2 & 512) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 1024) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 4096) != 0 ? CollectionsKt.emptyList() : list5, (i2 & 8192) == 0 ? str8 : null);
    }

    public final int getSchema() {
        return this.schema;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getMinApp() {
        return this.minApp;
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<String> getPermissions() {
        return this.permissions;
    }

    public final List<PluginToolDecl> getTools() {
        return this.tools;
    }

    public final List<PluginSkillDecl> getSkills() {
        return this.skills;
    }

    public final List<PluginPageDecl> getPages() {
        return this.pages;
    }

    public final List<PluginSettingDecl> getSettings() {
        return this.settings;
    }

    public final String getPromptTransform() {
        return this.promptTransform;
    }

    public static /* synthetic */ List validate$default(PluginManifest pluginManifest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = BuildConfig.VERSION_NAME;
        }
        return pluginManifest.validate(str);
    }

    public final List<String> validate(String currentAppVersion) {
        Intrinsics.checkNotNullParameter(currentAppVersion, "currentAppVersion");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (this.schema != 1) {
            listCreateListBuilder.add(ERR_SCHEMA);
        }
        if (!ID.matches(this.id)) {
            listCreateListBuilder.add(ERR_ID);
        }
        if (StringsKt.isBlank(this.name)) {
            listCreateListBuilder.add(ERR_NAME);
        }
        if (!SemVer.INSTANCE.isValid(this.version)) {
            listCreateListBuilder.add(ERR_VERSION);
        }
        if (!Intrinsics.areEqual(this.kind, KIND_CAPABILITY)) {
            listCreateListBuilder.add(ERR_KIND);
        }
        String str = this.minApp;
        if (str != null) {
            if (!SemVer.INSTANCE.isValid(str)) {
                listCreateListBuilder.add(ERR_MIN_APP);
            } else if (SemVer.INSTANCE.compare(str, currentAppVersion) > 0) {
                listCreateListBuilder.add(ERR_MIN_APP_TOO_HIGH);
            }
        }
        Iterator<String> it = this.permissions.iterator();
        while (it.hasNext()) {
            if (!PluginManifestKt.ALLOWED_PLUGIN_PERMISSIONS.contains(it.next())) {
                listCreateListBuilder.add(ERR_INVALID_PERMISSION);
            }
        }
        if (!this.pages.isEmpty() || !this.settings.isEmpty()) {
            listCreateListBuilder.add(ERR_ONLY_SKILLS);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (PluginToolDecl pluginToolDecl : this.tools) {
            if (!PluginManifestKt.validScriptPath(pluginToolDecl.getScript())) {
                listCreateListBuilder.add(ERR_SCRIPT_NOT_SH);
            }
            if (!linkedHashSet.add(pluginToolDecl.getName())) {
                listCreateListBuilder.add(ERR_TOOL);
            }
        }
        String str2 = this.promptTransform;
        if (str2 != null && !PluginManifestKt.validScriptPath(str2)) {
            listCreateListBuilder.add(ERR_INVALID_PROMPT_TRANSFORM);
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (PluginSkillDecl pluginSkillDecl : this.skills) {
            if (!SKILL_NAME.matches(pluginSkillDecl.getName()) || !linkedHashSet2.add(pluginSkillDecl.getName())) {
                listCreateListBuilder.add(ERR_SKILL);
            }
            if (!Intrinsics.areEqual(pluginSkillDecl.getPath(), "skills/" + pluginSkillDecl.getName()) || StringsKt.contains$default((CharSequence) pluginSkillDecl.getPath(), (CharSequence) "..", false, 2, (Object) null)) {
                listCreateListBuilder.add(ERR_SKILL_PATH);
            }
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    /* JADX INFO: compiled from: PluginManifest.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0007J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginManifest$Companion;", "", "<init>", "()V", "SCHEMA", "", "KIND_CAPABILITY", "", "ID", "Lkotlin/text/Regex;", "getID", "()Lkotlin/text/Regex;", "SKILL_NAME", "getSKILL_NAME", "ERR_SCHEMA", "ERR_ID", "ERR_NAME", "ERR_VERSION", "ERR_KIND", "ERR_MIN_APP", "ERR_MIN_APP_TOO_HIGH", "ERR_PERMISSIONS", "ERR_ONLY_SKILLS", "ERR_SCRIPT_NOT_SH", "ERR_INVALID_PERMISSION", "ERR_INVALID_PROMPT_TRANSFORM", "ERR_TOOL", "ERR_SKILL", "ERR_SKILL_PATH", "json", "Lkotlinx/serialization/json/Json;", "parse", "Lcom/wangzan101/mika/plugin/PluginManifest;", "text", "serializer", "Lkotlinx/serialization/KSerializer;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PluginManifest> serializer() {
            return PluginManifest$$serializer.INSTANCE;
        }

        public final Regex getID() {
            return PluginManifest.ID;
        }

        public final Regex getSKILL_NAME() {
            return PluginManifest.SKILL_NAME;
        }

        public final PluginManifest parse(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            Json json = PluginManifest.json;
            json.getSerializersModule();
            return (PluginManifest) json.decodeFromString(PluginManifest.INSTANCE.serializer(), text);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$6(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
