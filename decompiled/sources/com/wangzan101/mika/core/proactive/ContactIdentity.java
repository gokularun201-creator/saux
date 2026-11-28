package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ContactIdentity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\b\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0002\b\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0010J*\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u0016J)\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ContactIdentity;", "", "<init>", "()V", "UNREAD_COUNT", "Lkotlin/text/Regex;", "LEGACY_UNREAD_COUNT", "withoutUnreadCount", "", "cleanTitle", "withoutUnreadCount$core", "conversationName", TerminalActivity.EXTRA_TITLE, "conversationName$core", "TRAILING_COUNT", "identityName", "identityName$core", "of", "Lcom/wangzan101/mika/core/proactive/ContactIdentity$Identity;", "packageName", "key", "strategy", "Lcom/wangzan101/mika/core/proactive/ContactIdStrategy;", "ofStored", "name", "ofStored$core", "displayName", "Identity", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactIdentity {
    public static final ContactIdentity INSTANCE = new ContactIdentity();
    private static final Regex UNREAD_COUNT = new Regex("\\s*[(（]\\s*[0-9]+\\+?\\s*条(?:以上)?新消息\\s*[)）]$");
    private static final Regex LEGACY_UNREAD_COUNT = new Regex("\\s*[(（]\\s*[0-9]+\\s*条(?:以上)?新消息\\s*[)）]$");
    private static final Regex TRAILING_COUNT = new Regex("\\s*[(（]\\s*[0-9][0-9,，.]*\\+?\\s*[)）]$");

    /* JADX INFO: compiled from: ContactIdentity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContactIdStrategy.values().length];
            try {
                iArr[ContactIdStrategy.Key.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContactIdStrategy.Title.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ContactIdStrategy.KeyAndTitle.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ContactIdentity() {
    }

    /* JADX INFO: compiled from: ContactIdentity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ContactIdentity$Identity;", "", "id", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Identity {
        private final String id;
        private final String name;

        public static /* synthetic */ Identity copy$default(Identity identity, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = identity.id;
            }
            if ((i & 2) != 0) {
                str2 = identity.name;
            }
            return identity.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final Identity copy(String id, String name) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Identity(id, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Identity)) {
                return false;
            }
            Identity identity = (Identity) other;
            return Intrinsics.areEqual(this.id, identity.id) && Intrinsics.areEqual(this.name, identity.name);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.name;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Identity(id=" + this.id + ", name=" + this.name + ")";
        }

        public Identity(String id, String str) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.name = str;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }
    }

    public final String withoutUnreadCount$core(String cleanTitle) {
        Intrinsics.checkNotNullParameter(cleanTitle, "cleanTitle");
        return UNREAD_COUNT.replace(cleanTitle, "");
    }

    public final String conversationName$core(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return StringsKt.trim((CharSequence) NoticeFilter.INSTANCE.cap$core(withoutUnreadCount$core(NoticeFilter.INSTANCE.clean$core(title, 1000)), 40)).toString();
    }

    public final String identityName$core(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return TopicPool.INSTANCE.normalize(StringsKt.trim((CharSequence) NoticeFilter.INSTANCE.cap$core(TRAILING_COUNT.replace(withoutUnreadCount$core(NoticeFilter.INSTANCE.clean$core(title, 1000)), ""), 40)).toString());
    }

    public static /* synthetic */ Identity of$default(ContactIdentity contactIdentity, String str, String str2, String str3, ContactIdStrategy contactIdStrategy, int i, Object obj) {
        if ((i & 8) != 0) {
            contactIdStrategy = LearnTuning.INSTANCE.getCONTACT_ID();
        }
        return contactIdentity.of(str, str2, str3, contactIdStrategy);
    }

    public final Identity of(String packageName, String key, String title, ContactIdStrategy strategy) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        String strDisplayName = displayName(title);
        int i = WhenMappings.$EnumSwitchMapping$0[strategy.ordinal()];
        if (i != 1) {
            if (i == 2) {
                String strIdentityName$core = identityName$core(title);
                if (strIdentityName$core.length() == 0) {
                    return null;
                }
                key = strIdentityName$core;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                String strNormalize = TopicPool.INSTANCE.normalize(LEGACY_UNREAD_COUNT.replace(NoticeFilter.INSTANCE.clean$core(title, 120), ""));
                if (strNormalize.length() == 0) {
                    return null;
                }
                key = key + StringUtils.LF + ((Object) strNormalize);
            }
        }
        return new Identity(strategy.getPrefix() + NoticeDedup.INSTANCE.idOf("contact\u0000" + packageName + "\u0000" + key), strDisplayName);
    }

    public static /* synthetic */ String ofStored$core$default(ContactIdentity contactIdentity, String str, String str2, ContactIdStrategy contactIdStrategy, int i, Object obj) {
        if ((i & 4) != 0) {
            contactIdStrategy = LearnTuning.INSTANCE.getCONTACT_ID();
        }
        return contactIdentity.ofStored$core(str, str2, contactIdStrategy);
    }

    public final String ofStored$core(String packageName, String name, ContactIdStrategy strategy) {
        Identity identityOf;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (strategy != ContactIdStrategy.Title || (identityOf = of(packageName, "", name, strategy)) == null) {
            return null;
        }
        return identityOf.getId();
    }

    public final String displayName(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        String strWithoutUnreadCount$core = withoutUnreadCount$core(NoticeFilter.INSTANCE.clean$core(title, 1000));
        if (strWithoutUnreadCount$core.length() == 0) {
            return null;
        }
        String strNfkc = LearnText.INSTANCE.nfkc(strWithoutUnreadCount$core);
        if (LearnText.INSTANCE.urlLike(strNfkc) || LearnText.INSTANCE.longDigits(strNfkc) || LearnText.INSTANCE.sensitive(strWithoutUnreadCount$core)) {
            return null;
        }
        String strConversationName$core = conversationName$core(title);
        return strConversationName$core.length() != 0 ? strConversationName$core : null;
    }
}
