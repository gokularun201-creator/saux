package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppCopies.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003)*+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u001c\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018J\u001c\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018J\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020\rJN\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00182\u0018\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0&0\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020'0\u00182\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/AppCopies;", "", "<init>", "()V", "FLAG_GUEST", "", "FLAG_DISABLED", "FLAG_QUIET_MODE", "FLAG_EPHEMERAL", "FLAG_DEMO", "EXCLUDED_FLAGS", "EXCLUDED_NAMES", "", "", "NO_PROFILE_GROUP", "TYPE_MANAGED", "verdict", "Lcom/wangzan101/mika/core/screen/uistate/AppCopies$Verdict;", "u", "Lcom/wangzan101/mika/core/screen/uistate/AppCopies$User;", "current", ProviderStore.USE_GROUP, "groupOf", ShellService.KEY_COPY_USERS, "", "usable", ShellService.KEY_COPY_SUMMARY, "DUMP_USER", "Lkotlin/text/Regex;", "DUMP_PARENT", "DUMP_FLAGS", "parseDumpsys", "", "Lcom/wangzan101/mika/core/screen/uistate/AppCopies$Dumped;", "output", "copies", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "apps", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/screen/uistate/UserProfile;", "packages", "User", "Verdict", "Dumped", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppCopies {
    private static final int EXCLUDED_FLAGS = 836;
    public static final int FLAG_DEMO = 512;
    public static final int FLAG_DISABLED = 64;
    public static final int FLAG_EPHEMERAL = 256;
    public static final int FLAG_GUEST = 4;
    public static final int FLAG_QUIET_MODE = 128;
    public static final int NO_PROFILE_GROUP = -10000;
    public static final String TYPE_MANAGED = "android.os.usertype.profile.MANAGED";
    public static final AppCopies INSTANCE = new AppCopies();
    private static final Set<String> EXCLUDED_NAMES = SetsKt.setOf((Object[]) new String[]{"GUEST", "DEMO", "EPHEMERAL", "DISABLED"});
    private static final Regex DUMP_USER = new Regex("UserInfo\\{(\\d+):");
    private static final Regex DUMP_PARENT = new Regex("parentId=(-?\\d+)");
    private static final Regex DUMP_FLAGS = new Regex("^\\s*Flags:\\s*-?\\d+\\s*\\(([^)]*)\\)");

    /* JADX INFO: compiled from: AppCopies.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/AppCopies$Verdict;", "", "<init>", "(Ljava/lang/String;I)V", "Copy", "Self", "Private", "Flags", "Stopped", "Locked", "Quiet", "NotLinked", "NotCopy", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Verdict {
        Copy,
        Self,
        Private,
        Flags,
        Stopped,
        Locked,
        Quiet,
        NotLinked,
        NotCopy;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Verdict> getEntries() {
            return $ENTRIES;
        }
    }

    private AppCopies() {
    }

    /* JADX INFO: compiled from: AppCopies.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000fHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u008c\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\t\u00106\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$¨\u00067"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/AppCopies$User;", "", "id", "", "flags", "type", "", "profileGroupId", "running", "", "unlocked", "quiet", "mediaShared", "hidden", "flagNames", "", "parentId", "<init>", "(IILjava/lang/String;IZZZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)V", "getId", "()I", "getFlags", "getType", "()Ljava/lang/String;", "getProfileGroupId", "getRunning", "()Z", "getUnlocked", "getQuiet", "getMediaShared", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHidden", "getFlagNames", "()Ljava/util/List;", "getParentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(IILjava/lang/String;IZZZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)Lcom/wangzan101/mika/core/screen/uistate/AppCopies$User;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class User {
        private final List<String> flagNames;
        private final int flags;
        private final Boolean hidden;
        private final int id;
        private final Boolean mediaShared;
        private final Integer parentId;
        private final int profileGroupId;
        private final boolean quiet;
        private final boolean running;
        private final String type;
        private final boolean unlocked;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        public final List<String> component10() {
            return this.flagNames;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getParentId() {
            return this.parentId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getFlags() {
            return this.flags;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getProfileGroupId() {
            return this.profileGroupId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getRunning() {
            return this.running;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getUnlocked() {
            return this.unlocked;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getQuiet() {
            return this.quiet;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Boolean getMediaShared() {
            return this.mediaShared;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Boolean getHidden() {
            return this.hidden;
        }

        public final User copy(int id, int flags, String type, int profileGroupId, boolean running, boolean unlocked, boolean quiet, Boolean mediaShared, Boolean hidden, List<String> flagNames, Integer parentId) {
            return new User(id, flags, type, profileGroupId, running, unlocked, quiet, mediaShared, hidden, flagNames, parentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof User)) {
                return false;
            }
            User user = (User) other;
            return this.id == user.id && this.flags == user.flags && Intrinsics.areEqual(this.type, user.type) && this.profileGroupId == user.profileGroupId && this.running == user.running && this.unlocked == user.unlocked && this.quiet == user.quiet && Intrinsics.areEqual(this.mediaShared, user.mediaShared) && Intrinsics.areEqual(this.hidden, user.hidden) && Intrinsics.areEqual(this.flagNames, user.flagNames) && Intrinsics.areEqual(this.parentId, user.parentId);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.flags)) * 31;
            String str = this.type;
            int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.profileGroupId)) * 31) + Boolean.hashCode(this.running)) * 31) + Boolean.hashCode(this.unlocked)) * 31) + Boolean.hashCode(this.quiet)) * 31;
            Boolean bool = this.mediaShared;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.hidden;
            int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            List<String> list = this.flagNames;
            int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
            Integer num = this.parentId;
            return iHashCode5 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "User(id=" + this.id + ", flags=" + this.flags + ", type=" + this.type + ", profileGroupId=" + this.profileGroupId + ", running=" + this.running + ", unlocked=" + this.unlocked + ", quiet=" + this.quiet + ", mediaShared=" + this.mediaShared + ", hidden=" + this.hidden + ", flagNames=" + this.flagNames + ", parentId=" + this.parentId + ")";
        }

        public User(int i, int i2, String str, int i3, boolean z, boolean z2, boolean z3, Boolean bool, Boolean bool2, List<String> list, Integer num) {
            this.id = i;
            this.flags = i2;
            this.type = str;
            this.profileGroupId = i3;
            this.running = z;
            this.unlocked = z2;
            this.quiet = z3;
            this.mediaShared = bool;
            this.hidden = bool2;
            this.flagNames = list;
            this.parentId = num;
        }

        public /* synthetic */ User(int i, int i2, String str, int i3, boolean z, boolean z2, boolean z3, Boolean bool, Boolean bool2, List list, Integer num, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, str, i3, z, (i4 & 32) != 0 ? z : z2, (i4 & 64) != 0 ? false : z3, (i4 & 128) != 0 ? null : bool, (i4 & 256) != 0 ? null : bool2, (i4 & 512) != 0 ? null : list, (i4 & 1024) != 0 ? null : num);
        }

        public final int getId() {
            return this.id;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getType() {
            return this.type;
        }

        public final int getProfileGroupId() {
            return this.profileGroupId;
        }

        public final boolean getRunning() {
            return this.running;
        }

        public final boolean getUnlocked() {
            return this.unlocked;
        }

        public final boolean getQuiet() {
            return this.quiet;
        }

        public final Boolean getMediaShared() {
            return this.mediaShared;
        }

        public final Boolean getHidden() {
            return this.hidden;
        }

        public final List<String> getFlagNames() {
            return this.flagNames;
        }

        public final Integer getParentId() {
            return this.parentId;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00da, code lost:
    
        if ((r12.getFlags() & com.wangzan101.mika.core.screen.uistate.AppCopies.EXCLUDED_FLAGS) != 0) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.wangzan101.mika.core.screen.uistate.AppCopies.Verdict verdict(com.wangzan101.mika.core.screen.uistate.AppCopies.User r12, int r13, int r14) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.screen.uistate.AppCopies.verdict(com.wangzan101.mika.core.screen.uistate.AppCopies$User, int, int):com.wangzan101.mika.core.screen.uistate.AppCopies$Verdict");
    }

    public final int groupOf(int current, List<User> users) {
        Object next;
        Intrinsics.checkNotNullParameter(users, "users");
        Iterator<T> it = users.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((User) next).getId() != current);
        User user = (User) next;
        if (user == null) {
            return current;
        }
        Integer numValueOf = Integer.valueOf(user.getProfileGroupId());
        Integer num = numValueOf.intValue() != -10000 ? numValueOf : null;
        return num != null ? num.intValue() : current;
    }

    public final List<Integer> usable(int current, List<User> users) {
        Intrinsics.checkNotNullParameter(users, "users");
        int iGroupOf = groupOf(current, users);
        ArrayList arrayList = new ArrayList();
        for (Object obj : users) {
            if (INSTANCE.verdict((User) obj, current, iGroupOf) == Verdict.Copy) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((User) it.next()).getId()));
        }
        return arrayList3;
    }

    public final String summary(final int current, List<User> users) {
        Intrinsics.checkNotNullParameter(users, "users");
        final int iGroupOf = groupOf(current, users);
        ArrayList arrayList = new ArrayList();
        for (Object obj : users) {
            if (((User) obj).getId() != current) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        int i = 0;
        if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                if (INSTANCE.verdict((User) it.next(), current, iGroupOf) == Verdict.Copy && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i2 = i;
        if (arrayList2.isEmpty()) {
            return "no other users";
        }
        return arrayList2.size() + " other, " + i2 + " usable: " + CollectionsKt.joinToString$default(arrayList3, "; ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.AppCopies$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return AppCopies.summary$lambda$12(current, iGroupOf, (AppCopies.User) obj2);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x0044  */
    public static final CharSequence summary$lambda$12(int i, int i2, User u) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(u, "u");
        int id = u.getId();
        String hexString = Integer.toHexString(u.getFlags());
        List<String> flagNames = u.getFlagNames();
        String str3 = "";
        if (flagNames != null) {
            str = " (" + CollectionsKt.joinToString$default(flagNames, "|", null, null, 0, null, null, 62, null) + ")";
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String type = u.getType();
        if (type == null) {
            type = "?";
        }
        int profileGroupId = u.getProfileGroupId();
        Integer parentId = u.getParentId();
        if (parentId != null) {
            String str4 = " parent=" + parentId.intValue();
            if (str4 != null) {
                str3 = str4;
            }
        }
        if (u.getRunning()) {
            str2 = u.getUnlocked() ? " unlocked" : " locked";
        } else {
            str2 = " stopped";
        }
        String lowerCase = INSTANCE.verdict(u, i, i2).name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return id + " flags=0x" + hexString + str + " type=" + type + " group=" + profileGroupId + str3 + str2 + " -> " + lowerCase;
    }

    /* JADX INFO: compiled from: AppCopies.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ,\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/AppCopies$Dumped;", "", "flagNames", "", "", "parentId", "", "<init>", "(Ljava/util/List;Ljava/lang/Integer;)V", "getFlagNames", "()Ljava/util/List;", "getParentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Integer;)Lcom/wangzan101/mika/core/screen/uistate/AppCopies$Dumped;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Dumped {
        private final List<String> flagNames;
        private final Integer parentId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Dumped copy$default(Dumped dumped, List list, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                list = dumped.flagNames;
            }
            if ((i & 2) != 0) {
                num = dumped.parentId;
            }
            return dumped.copy(list, num);
        }

        public final List<String> component1() {
            return this.flagNames;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getParentId() {
            return this.parentId;
        }

        public final Dumped copy(List<String> flagNames, Integer parentId) {
            return new Dumped(flagNames, parentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dumped)) {
                return false;
            }
            Dumped dumped = (Dumped) other;
            return Intrinsics.areEqual(this.flagNames, dumped.flagNames) && Intrinsics.areEqual(this.parentId, dumped.parentId);
        }

        public int hashCode() {
            List<String> list = this.flagNames;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            Integer num = this.parentId;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Dumped(flagNames=" + this.flagNames + ", parentId=" + this.parentId + ")";
        }

        public Dumped(List<String> list, Integer num) {
            this.flagNames = list;
            this.parentId = num;
        }

        public final List<String> getFlagNames() {
            return this.flagNames;
        }

        public final Integer getParentId() {
            return this.parentId;
        }
    }

    public final Map<Integer, Dumped> parseDumpsys(String output) {
        List<String> groupValues;
        String str;
        Intrinsics.checkNotNullParameter(output, "output");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer num = null;
        for (String str2 : StringsKt.lineSequence(output)) {
            MatchResult matchResultFind$default = Regex.find$default(DUMP_USER, str2, 0, 2, null);
            if (matchResultFind$default != null) {
                int i = Integer.parseInt(matchResultFind$default.getGroupValues().get(1));
                Integer numValueOf = Integer.valueOf(i);
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                Integer numValueOf2 = Integer.valueOf(i);
                MatchResult matchResultFind$default2 = Regex.find$default(DUMP_PARENT, str2, 0, 2, null);
                linkedHashMap2.put(numValueOf2, new Dumped(null, (matchResultFind$default2 == null || (groupValues = matchResultFind$default2.getGroupValues()) == null || (str = groupValues.get(1)) == null) ? null : Integer.valueOf(Integer.parseInt(str))));
                num = numValueOf;
            } else if (num != null) {
                int iIntValue = num.intValue();
                MatchResult matchResultFind$default3 = Regex.find$default(DUMP_FLAGS, str2, 0, 2, null);
                if (matchResultFind$default3 != null) {
                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                    Integer numValueOf3 = Integer.valueOf(iIntValue);
                    Dumped dumped = (Dumped) MapsKt.getValue(linkedHashMap3, Integer.valueOf(iIntValue));
                    List listSplit$default = StringsKt.split$default((CharSequence) matchResultFind$default3.getGroupValues().get(1), new char[]{'|'}, false, 0, 6, (Object) null);
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    linkedHashMap3.put(numValueOf3, Dumped.copy$default(dumped, arrayList2, null, 2, null));
                }
            }
        }
        return linkedHashMap;
    }

    public final List<AppCopy> copies(List<Pair<String, String>> apps, List<UserProfile> users, Map<Integer, ? extends Set<String>> packages) {
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(packages, "packages");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = apps.iterator();
        while (it.hasNext()) {
            String str = (String) ((Pair) it.next()).component1();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : users) {
                Set<String> setEmptySet = packages.get(Integer.valueOf(((UserProfile) obj).getId()));
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                if (setEmptySet.contains(str)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList<UserProfile> arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (UserProfile userProfile : arrayList3) {
                arrayList4.add(new AppCopy(str, userProfile.getId(), userProfile.getName()));
            }
            CollectionsKt.addAll(arrayList, arrayList4);
        }
        return arrayList;
    }
}
