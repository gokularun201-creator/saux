package com.wangzan101.mika.core.learn.skills;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PersonalSkills.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cJ\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H&J(\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000eH&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0011H&J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H&J\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0007H&J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "", "list", "", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "get", "name", "", "put", "", "s", "remove", "update", "transform", "Lkotlin/Function1;", "pending", "drafts", "", "putPending", "id", "approve", "editedMarkdown", "reject", "revisions", "Lcom/wangzan101/mika/core/learn/skills/SkillRevision;", "restore", "", "revision", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PersonalSkills {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    PersonalSkill approve(String id, String editedMarkdown);

    Map<String, PersonalSkill> drafts();

    PersonalSkill get(String name);

    List<PersonalSkill> list();

    List<PersonalSkill> pending();

    void put(PersonalSkill s);

    void putPending(String id, PersonalSkill s);

    void reject(String id);

    void remove(String name);

    boolean restore(String revision);

    List<SkillRevision> revisions(String name);

    PersonalSkill update(String name, Function1<? super PersonalSkill, PersonalSkill> transform);

    /* JADX INFO: compiled from: PersonalSkills.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean restore(PersonalSkills personalSkills, String revision) {
            Intrinsics.checkNotNullParameter(revision, "revision");
            return false;
        }

        public static /* synthetic */ PersonalSkill approve$default(PersonalSkills personalSkills, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: approve");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            return personalSkills.approve(str, str2);
        }

        public static List<SkillRevision> revisions(PersonalSkills personalSkills, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return CollectionsKt.emptyList();
        }
    }

    /* JADX INFO: compiled from: PersonalSkills.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/PersonalSkills$Companion;", "", "<init>", "()V", "version", "", "markdown", "fingerprint", "NAME", "Lkotlin/text/Regex;", "getNAME", "()Lkotlin/text/Regex;", "withName", "name", "withField", "key", "value", "withoutField", "isField", "", "line", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Regex NAME = new Regex("[a-z0-9]+(?:-[a-z0-9]+)*");

        private Companion() {
        }

        public final String version(String markdown) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            return StringsKt.take(fingerprint(markdown), 12);
        }

        public final String fingerprint(String markdown) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = markdown.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.core.learn.skills.PersonalSkills$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PersonalSkills.Companion.fingerprint$lambda$0(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence fingerprint$lambda$0(byte b) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final Regex getNAME() {
            return NAME;
        }

        public final String withName(String markdown, String name) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(name, "name");
            return withField(markdown, "name", name);
        }

        public final String withField(String markdown, String key, String value) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            List mutableList = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) StringsKt.replace$default(markdown, "\r\n", StringUtils.LF, false, 4, (Object) null), new String[]{StringUtils.LF}, false, 0, 6, (Object) null));
            String str = (String) CollectionsKt.firstOrNull(mutableList);
            Integer num = null;
            if (!Intrinsics.areEqual(str != null ? StringsKt.trimEnd((CharSequence) str).toString() : null, "---")) {
                return markdown;
            }
            for (Integer num2 : RangesKt.until(1, mutableList.size())) {
                if (Intrinsics.areEqual(StringsKt.trimEnd((CharSequence) mutableList.get(num2.intValue())).toString(), "---")) {
                    num = num2;
                    break;
                }
            }
            Integer num3 = num;
            if (num3 == null) {
                return markdown;
            }
            int iIntValue = num3.intValue();
            IntRange intRangeUntil = RangesKt.until(1, iIntValue);
            ArrayList arrayList = new ArrayList();
            for (Integer num4 : intRangeUntil) {
                if ($$INSTANCE.isField((String) mutableList.get(num4.intValue()), key)) {
                    arrayList.add(num4);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                mutableList.add(iIntValue, key + ": " + value);
            } else {
                mutableList.set(((Number) CollectionsKt.first((List) arrayList2)).intValue(), key + ": " + value);
                Iterator it = CollectionsKt.asReversed(CollectionsKt.drop(arrayList2, 1)).iterator();
                while (it.hasNext()) {
                    mutableList.remove(((Number) it.next()).intValue());
                }
            }
            return CollectionsKt.joinToString$default(mutableList, StringUtils.LF, null, null, 0, null, null, 62, null);
        }

        public final String withoutField(String markdown, String key) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Intrinsics.checkNotNullParameter(key, "key");
            List mutableList = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) StringsKt.replace$default(markdown, "\r\n", StringUtils.LF, false, 4, (Object) null), new String[]{StringUtils.LF}, false, 0, 6, (Object) null));
            String str = (String) CollectionsKt.firstOrNull(mutableList);
            Integer num = null;
            if (!Intrinsics.areEqual(str != null ? StringsKt.trimEnd((CharSequence) str).toString() : null, "---")) {
                return markdown;
            }
            for (Integer num2 : RangesKt.until(1, mutableList.size())) {
                if (Intrinsics.areEqual(StringsKt.trimEnd((CharSequence) mutableList.get(num2.intValue())).toString(), "---")) {
                    num = num2;
                    break;
                }
            }
            Integer num3 = num;
            if (num3 == null) {
                return markdown;
            }
            IntRange intRangeUntil = RangesKt.until(1, num3.intValue());
            ArrayList arrayList = new ArrayList();
            for (Integer num4 : intRangeUntil) {
                if ($$INSTANCE.isField((String) mutableList.get(num4.intValue()), key)) {
                    arrayList.add(num4);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                return markdown;
            }
            Iterator it = CollectionsKt.asReversed(arrayList2).iterator();
            while (it.hasNext()) {
                mutableList.remove(((Number) it.next()).intValue());
            }
            return CollectionsKt.joinToString$default(mutableList, StringUtils.LF, null, null, 0, null, null, 62, null);
        }

        private final boolean isField(String line, String key) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
            if (iIndexOf$default <= 0) {
                return false;
            }
            String strSubstring = line.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Intrinsics.areEqual(StringsKt.trim((CharSequence) strSubstring).toString(), key);
        }
    }
}
