package com.wangzan101.mika.cap.phone.shell;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AudioMuteLedger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bJ\u0013\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\bH\u0086\u0002J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\bJ>\u0010\u0014\u001a\u00020\u000b26\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000b0\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/AudioMuteLedger;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "modes", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "contains", "", "packageName", "get", "packages", "", "put", "", "mode", "remove", "restoreAll", "write", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "save", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioMuteLedger {
    private final File file;
    private final LinkedHashMap<String, String> modes = new LinkedHashMap<>();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex LINE = new Regex("([A-Za-z0-9_.]+(?:@[0-9]+)?) ([a-z_]+)");

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    public AudioMuteLedger(File file) {
        Object objM9749constructorimpl;
        String text$default;
        this.file = file;
        try {
            Result.Companion companion = Result.INSTANCE;
            AudioMuteLedger audioMuteLedger = this;
            File file2 = this.file;
            if (file2 == null) {
                text$default = null;
            } else {
                if (!file2.isFile()) {
                    file2 = null;
                }
                if (file2 != null) {
                    text$default = FilesKt.readText$default(file2, null, 1, null);
                } else {
                    text$default = null;
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(text$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        this.modes.putAll(INSTANCE.parse$app_release(str == null ? "" : str));
    }

    public final boolean contains(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.modes.containsKey(packageName);
    }

    public final String get(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.modes.get(packageName);
    }

    public final List<String> packages() {
        Set<String> setKeySet = this.modes.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return CollectionsKt.toList(setKeySet);
    }

    public final void put(String packageName, String mode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.modes.put(packageName, mode);
        save();
    }

    public final void remove(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (this.modes.remove(packageName) != null) {
            save();
        }
    }

    public final boolean restoreAll(Function2<? super String, ? super String, Boolean> write) {
        Intrinsics.checkNotNullParameter(write, "write");
        for (String str : packages()) {
            if (write.invoke(str, INSTANCE.restoreMode((String) MapsKt.getValue(this.modes, str))).booleanValue()) {
                remove(str);
            }
        }
        return this.modes.isEmpty();
    }

    private final void save() {
        Object objValueOf;
        File file = this.file;
        if (file == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AudioMuteLedger audioMuteLedger = this;
            if (this.modes.isEmpty()) {
                objValueOf = Boolean.valueOf(file.delete());
            } else {
                File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
                FilesKt.writeText$default(file2, INSTANCE.format$app_release(this.modes), null, 2, null);
                if (!file2.renameTo(file)) {
                    throw new IllegalStateException("rename failed".toString());
                }
                objValueOf = Unit.INSTANCE;
            }
            Result.m9749constructorimpl(objValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: AudioMuteLedger.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\fJ!\u0010\r\u001a\u00020\u00072\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000fH\u0000¢\u0006\u0002\b\u0010J!\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000f2\u0006\u0010\u0012\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/AudioMuteLedger$Companion;", "", "<init>", "()V", "LINE", "Lkotlin/text/Regex;", "restoreMode", "", "prior", "parseSetMode", "output", "readMode", "readMode$app_release", "format", "modes", "", "format$app_release", "parse", "text", "parse$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String restoreMode(String prior) {
            String str = prior;
            return (str == null || str.length() == 0 || Intrinsics.areEqual(prior, "default")) ? "allow" : prior;
        }

        public final String parseSetMode(String output) {
            List<String> groupValues;
            Intrinsics.checkNotNullParameter(output, "output");
            MatchResult matchResultFind$default = Regex.find$default(new Regex("PLAY_AUDIO:\\s*([a-z_]+)"), output, 0, 2, null);
            if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) {
                return null;
            }
            return groupValues.get(1);
        }

        public final String readMode$app_release(String output) {
            List<String> groupValues;
            Intrinsics.checkNotNullParameter(output, "output");
            String setMode = parseSetMode(output);
            if (setMode != null) {
                return setMode;
            }
            String str = output;
            MatchResult matchResultFind$default = Regex.find$default(new Regex("(?m)^Default mode: ([a-z_]+)$"), str, 0, 2, null);
            String str2 = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : groupValues.get(1);
            if (str2 != null) {
                return str2;
            }
            if (Intrinsics.areEqual(StringsKt.trim((CharSequence) str).toString(), "No operations.")) {
                return "allow";
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence format$lambda$1(Map.Entry it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getKey() + StringUtils.SPACE + it.getValue() + StringUtils.LF;
        }

        public final String format$app_release(Map<String, String> modes) {
            Intrinsics.checkNotNullParameter(modes, "modes");
            return CollectionsKt.joinToString$default(modes.entrySet(), "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.AudioMuteLedger$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AudioMuteLedger.Companion.format$lambda$1((Map.Entry) obj);
                }
            }, 30, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MatchResult.Destructured parse$lambda$2(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MatchResult matchResultMatchEntire = AudioMuteLedger.LINE.matchEntire(StringsKt.trim((CharSequence) it).toString());
            if (matchResultMatchEntire != null) {
                return matchResultMatchEntire.getDestructured();
            }
            return null;
        }

        public final Map<String, String> parse$app_release(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            Sequence<MatchResult.Destructured> sequenceMapNotNull = SequencesKt.mapNotNull(StringsKt.lineSequence(text), new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.AudioMuteLedger$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AudioMuteLedger.Companion.parse$lambda$2((String) obj);
                }
            });
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (MatchResult.Destructured destructured : sequenceMapNotNull) {
                Pair pair = TuplesKt.to(destructured.getMatch().getGroupValues().get(1), destructured.getMatch().getGroupValues().get(2));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
    }
}
