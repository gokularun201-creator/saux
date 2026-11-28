package com.wangzan101.mika.core.cap.web;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenCheck;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.core.screen.uistate.ScreenFacts;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PageDigest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006GHIJKLB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001aJ\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020)J\u0010\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020,H\u0002J=\u0010-\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0006\u0012\u0004\u0018\u00010\u00180.2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00106J\u0018\u00107\u001a\u0004\u0018\u00010\u00182\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aH\u0002J\u000e\u00109\u001a\u00020\b2\u0006\u00101\u001a\u000202J'\u0010:\u001a\u00020;2\u0006\u0010'\u001a\u00020\u001f2\b\u00105\u001a\u0004\u0018\u00010\u00052\b\u0010<\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010=J\u000e\u0010>\u001a\u00020\b2\u0006\u00101\u001a\u000202J\u001e\u0010?\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00180.2\u0006\u00101\u001a\u000202J/\u0010C\u001a\u00020D2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010E\u001a\u00020&2\b\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010FR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDigest;", "", "<init>", "()V", "THIN_CHARS", "", "CANDIDATE_MIN_LINKS", "CANDIDATE_LINK_SHARE", "", "LINK_LIST_SHARE", "REPEATED_LINK_SHARE", "MIN_REPEAT", "LANDMARK_LINK_SHARE", "DOMINANT_SHARE", "MIN_LEFT_SHARE", "PICTURE_SHARE", "PICTURE_MAX_CHARS", "MIN_PICTURE_PX", "SIGN_IN_BOX_SHARE", "COVER_GRID", "PREVIEW_ITEMS", "PREVIEW_CHARS", "LANDMARKS", "", "", "SIGN_IN_WORDS", "", "scriptOptions", "getScriptOptions", "()Ljava/lang/String;", "parse", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Digest;", "o", "Lkotlinx/serialization/json/JsonObject;", "foldSet", "parts", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Part;", "render", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Rendered;", "d", "unfold", "", "collapsed", "g", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Part$Group;", "verdict", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/cap/web/ReadVerdict;", "chars", "s", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Signals;", "check", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "httpStatus", "(ILcom/wangzan101/mika/core/cap/web/PageDigest$Signals;Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;Ljava/lang/Integer;)Lkotlin/Pair;", "signInCue", "texts", "pictureShare", "barrierFacts", "Lcom/wangzan101/mika/core/cap/web/WebFacts;", "host", "(Lcom/wangzan101/mika/core/cap/web/PageDigest$Digest;Ljava/lang/Integer;Ljava/lang/String;)Lcom/wangzan101/mika/core/cap/web/WebFacts;", "density", "dates", "PUBLISHED_HINTS", "UPDATED_HINTS", "PLAIN_DATE_KEYS", "quality", "Lcom/wangzan101/mika/core/cap/web/ReadQuality;", "r", "(Lcom/wangzan101/mika/core/cap/web/PageDigest$Digest;Lcom/wangzan101/mika/core/cap/web/PageDigest$Rendered;Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;Ljava/lang/Integer;)Lcom/wangzan101/mika/core/cap/web/ReadQuality;", "Link", "Part", "Box", "Signals", "Digest", "Rendered", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageDigest {
    public static final double CANDIDATE_LINK_SHARE = 0.5d;
    public static final int CANDIDATE_MIN_LINKS = 5;
    private static final int COVER_GRID = 64;
    public static final double DOMINANT_SHARE = 0.4d;
    public static final double LANDMARK_LINK_SHARE = 0.3d;
    public static final double LINK_LIST_SHARE = 0.7d;
    public static final double MIN_LEFT_SHARE = 0.1d;
    public static final int MIN_PICTURE_PX = 48;
    public static final int MIN_REPEAT = 5;
    public static final int PICTURE_MAX_CHARS = 800;
    public static final double PICTURE_SHARE = 0.5d;
    private static final int PREVIEW_CHARS = 120;
    private static final int PREVIEW_ITEMS = 6;
    public static final double REPEATED_LINK_SHARE = 0.5d;
    public static final double SIGN_IN_BOX_SHARE = 0.5d;
    public static final int THIN_CHARS = 200;
    public static final PageDigest INSTANCE = new PageDigest();
    private static final Set<String> LANDMARKS = SetsKt.setOf((Object[]) new String[]{NotificationCompat.CATEGORY_NAVIGATION, "footer", "complementary"});
    private static final List<String> SIGN_IN_WORDS = CollectionsKt.listOf((Object[]) new String[]{"登录", "登入", "登陆", "signin", "login", "logon", "账号", "帐号", "密码", HintConstants.AUTOFILL_HINT_PASSWORD});
    private static final List<String> PUBLISHED_HINTS = CollectionsKt.listOf((Object[]) new String[]{"published", "datecreated", "issued", "created", "pubdate", "publishdate", "publish_date"});
    private static final List<String> UPDATED_HINTS = CollectionsKt.listOf((Object[]) new String[]{"modified", "updated", "lastmod", "revised"});
    private static final Set<String> PLAIN_DATE_KEYS = SetsKt.setOf((Object[]) new String[]{"meta:date", "meta:dc.date"});

    private PageDigest() {
    }

    public final String getScriptOptions() {
        return "{\"minLinks\":5,\"linkShare\":0.5}";
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDigest$Link;", "", "text", "", ImagesContract.URL, ProviderStore.USE_GROUP, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getUrl", "getGroup", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Link {
        private final int group;
        private final String text;
        private final String url;

        public static /* synthetic */ Link copy$default(Link link, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = link.text;
            }
            if ((i2 & 2) != 0) {
                str2 = link.url;
            }
            if ((i2 & 4) != 0) {
                i = link.group;
            }
            return link.copy(str, str2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getGroup() {
            return this.group;
        }

        public final Link copy(String text, String url, int group) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(url, "url");
            return new Link(text, url, group);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.areEqual(this.text, link.text) && Intrinsics.areEqual(this.url, link.url) && this.group == link.group;
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + this.url.hashCode()) * 31) + Integer.hashCode(this.group);
        }

        public String toString() {
            return "Link(text=" + this.text + ", url=" + this.url + ", group=" + this.group + ")";
        }

        public Link(String text, String url, int i) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(url, "url");
            this.text = text;
            this.url = url;
            this.group = i;
        }

        public final int getGroup() {
            return this.group;
        }

        public final String getText() {
            return this.text;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDigest$Part;", "", "Line", "Group", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Part$Group;", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Part$Line;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Part {

        /* JADX INFO: compiled from: PageDigest.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDigest$Part$Line;", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Part;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Line implements Part {
            private final String text;

            public static /* synthetic */ Line copy$default(Line line, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = line.text;
                }
                return line.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            public final Line copy(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                return new Line(text);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Line) && Intrinsics.areEqual(this.text, ((Line) other).text);
            }

            public int hashCode() {
                return this.text.hashCode();
            }

            public String toString() {
                return "Line(text=" + this.text + ")";
            }

            public Line(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                this.text = text;
            }

            public final String getText() {
                return this.text;
            }
        }

        /* JADX INFO: compiled from: PageDigest.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003JU\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0013\u0010(\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\bHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDigest$Part$Group;", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Part;", "kind", "", "label", "lines", "", "chars", "", "linkChars", "repeat", "links", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIII)V", "getKind", "()Ljava/lang/String;", "getLabel", "getLines", "()Ljava/util/List;", "getChars", "()I", "getLinkChars", "getRepeat", "getLinks", "landmark", "", "getLandmark", "()Z", "linkShare", "", "getLinkShare", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Group implements Part {
            private final int chars;
            private final String kind;
            private final String label;
            private final List<String> lines;
            private final int linkChars;
            private final int links;
            private final int repeat;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Group copy$default(Group group, String str, String str2, List list, int i, int i2, int i3, int i4, int i5, Object obj) {
                if ((i5 & 1) != 0) {
                    str = group.kind;
                }
                if ((i5 & 2) != 0) {
                    str2 = group.label;
                }
                String str3 = str2;
                if ((i5 & 4) != 0) {
                    list = group.lines;
                }
                List list2 = list;
                if ((i5 & 8) != 0) {
                    i = group.chars;
                }
                int i6 = i;
                if ((i5 & 16) != 0) {
                    i2 = group.linkChars;
                }
                int i7 = i2;
                if ((i5 & 32) != 0) {
                    i3 = group.repeat;
                }
                int i8 = i3;
                if ((i5 & 64) != 0) {
                    i4 = group.links;
                }
                return group.copy(str, str3, list2, i6, i7, i8, i4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getKind() {
                return this.kind;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public final List<String> component3() {
                return this.lines;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getChars() {
                return this.chars;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final int getLinkChars() {
                return this.linkChars;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final int getRepeat() {
                return this.repeat;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final int getLinks() {
                return this.links;
            }

            public final Group copy(String kind, String label, List<String> lines, int chars, int linkChars, int repeat, int links) {
                Intrinsics.checkNotNullParameter(kind, "kind");
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(lines, "lines");
                return new Group(kind, label, lines, chars, linkChars, repeat, links);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Group)) {
                    return false;
                }
                Group group = (Group) other;
                return Intrinsics.areEqual(this.kind, group.kind) && Intrinsics.areEqual(this.label, group.label) && Intrinsics.areEqual(this.lines, group.lines) && this.chars == group.chars && this.linkChars == group.linkChars && this.repeat == group.repeat && this.links == group.links;
            }

            public int hashCode() {
                return (((((((((((this.kind.hashCode() * 31) + this.label.hashCode()) * 31) + this.lines.hashCode()) * 31) + Integer.hashCode(this.chars)) * 31) + Integer.hashCode(this.linkChars)) * 31) + Integer.hashCode(this.repeat)) * 31) + Integer.hashCode(this.links);
            }

            public String toString() {
                return "Group(kind=" + this.kind + ", label=" + this.label + ", lines=" + this.lines + ", chars=" + this.chars + ", linkChars=" + this.linkChars + ", repeat=" + this.repeat + ", links=" + this.links + ")";
            }

            public Group(String kind, String label, List<String> lines, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(kind, "kind");
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(lines, "lines");
                this.kind = kind;
                this.label = label;
                this.lines = lines;
                this.chars = i;
                this.linkChars = i2;
                this.repeat = i3;
                this.links = i4;
            }

            public final String getKind() {
                return this.kind;
            }

            public final String getLabel() {
                return this.label;
            }

            public final List<String> getLines() {
                return this.lines;
            }

            public final int getChars() {
                return this.chars;
            }

            public final int getLinkChars() {
                return this.linkChars;
            }

            public final int getLinks() {
                return this.links;
            }

            public final int getRepeat() {
                return this.repeat;
            }

            public final boolean getLandmark() {
                return PageDigest.LANDMARKS.contains(this.kind);
            }

            public final double getLinkShare() {
                int i = this.chars;
                if (i > 0) {
                    return ((double) this.linkChars) / ((double) i);
                }
                return 0.0d;
            }
        }
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDigest$Box;", "", "x", "", "y", "w", "h", "<init>", "(IIII)V", "getX", "()I", "getY", "getW", "getH", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Box {
        private final int h;
        private final int w;
        private final int x;
        private final int y;

        public static /* synthetic */ Box copy$default(Box box, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = box.x;
            }
            if ((i5 & 2) != 0) {
                i2 = box.y;
            }
            if ((i5 & 4) != 0) {
                i3 = box.w;
            }
            if ((i5 & 8) != 0) {
                i4 = box.h;
            }
            return box.copy(i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getW() {
            return this.w;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getH() {
            return this.h;
        }

        public final Box copy(int x, int y, int w, int h) {
            return new Box(x, y, w, h);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Box)) {
                return false;
            }
            Box box = (Box) other;
            return this.x == box.x && this.y == box.y && this.w == box.w && this.h == box.h;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.x) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h);
        }

        public String toString() {
            return "Box(x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ")";
        }

        public Box(int i, int i2, int i3, int i4) {
            this.x = i;
            this.y = i2;
            this.w = i3;
            this.h = i4;
        }

        public final int getH() {
            return this.h;
        }

        public final int getW() {
            return this.w;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00120\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\u0007HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u001b\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00120\u0007HÆ\u0003J¡\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00120\u0007HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00120\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001a¨\u00064"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDigest$Signals;", "", "passwordFields", "", "signInBoxShare", "", "signInText", "", "", "prominent", "regionW", "regionH", "pictures", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Box;", "frames", "textChars", "linkChars", "dates", "Lkotlin/Pair;", "<init>", "(IDLjava/util/List;Ljava/util/List;IILjava/util/List;Ljava/util/List;IILjava/util/List;)V", "getPasswordFields", "()I", "getSignInBoxShare", "()D", "getSignInText", "()Ljava/util/List;", "getProminent", "getRegionW", "getRegionH", "getPictures", "getFrames", "getTextChars", "getLinkChars", "getDates", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Signals {
        private final List<Pair<String, String>> dates;
        private final List<String> frames;
        private final int linkChars;
        private final int passwordFields;
        private final List<Box> pictures;
        private final List<String> prominent;
        private final int regionH;
        private final int regionW;
        private final double signInBoxShare;
        private final List<String> signInText;
        private final int textChars;

        public Signals() {
            this(0, 0.0d, null, null, 0, 0, null, null, 0, 0, null, 2047, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPasswordFields() {
            return this.passwordFields;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final int getLinkChars() {
            return this.linkChars;
        }

        public final List<Pair<String, String>> component11() {
            return this.dates;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getSignInBoxShare() {
            return this.signInBoxShare;
        }

        public final List<String> component3() {
            return this.signInText;
        }

        public final List<String> component4() {
            return this.prominent;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getRegionW() {
            return this.regionW;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getRegionH() {
            return this.regionH;
        }

        public final List<Box> component7() {
            return this.pictures;
        }

        public final List<String> component8() {
            return this.frames;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getTextChars() {
            return this.textChars;
        }

        public final Signals copy(int passwordFields, double signInBoxShare, List<String> signInText, List<String> prominent, int regionW, int regionH, List<Box> pictures, List<String> frames, int textChars, int linkChars, List<Pair<String, String>> dates) {
            Intrinsics.checkNotNullParameter(signInText, "signInText");
            Intrinsics.checkNotNullParameter(prominent, "prominent");
            Intrinsics.checkNotNullParameter(pictures, "pictures");
            Intrinsics.checkNotNullParameter(frames, "frames");
            Intrinsics.checkNotNullParameter(dates, "dates");
            return new Signals(passwordFields, signInBoxShare, signInText, prominent, regionW, regionH, pictures, frames, textChars, linkChars, dates);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Signals)) {
                return false;
            }
            Signals signals = (Signals) other;
            return this.passwordFields == signals.passwordFields && Double.compare(this.signInBoxShare, signals.signInBoxShare) == 0 && Intrinsics.areEqual(this.signInText, signals.signInText) && Intrinsics.areEqual(this.prominent, signals.prominent) && this.regionW == signals.regionW && this.regionH == signals.regionH && Intrinsics.areEqual(this.pictures, signals.pictures) && Intrinsics.areEqual(this.frames, signals.frames) && this.textChars == signals.textChars && this.linkChars == signals.linkChars && Intrinsics.areEqual(this.dates, signals.dates);
        }

        public int hashCode() {
            return (((((((((((((((((((Integer.hashCode(this.passwordFields) * 31) + Double.hashCode(this.signInBoxShare)) * 31) + this.signInText.hashCode()) * 31) + this.prominent.hashCode()) * 31) + Integer.hashCode(this.regionW)) * 31) + Integer.hashCode(this.regionH)) * 31) + this.pictures.hashCode()) * 31) + this.frames.hashCode()) * 31) + Integer.hashCode(this.textChars)) * 31) + Integer.hashCode(this.linkChars)) * 31) + this.dates.hashCode();
        }

        public String toString() {
            return "Signals(passwordFields=" + this.passwordFields + ", signInBoxShare=" + this.signInBoxShare + ", signInText=" + this.signInText + ", prominent=" + this.prominent + ", regionW=" + this.regionW + ", regionH=" + this.regionH + ", pictures=" + this.pictures + ", frames=" + this.frames + ", textChars=" + this.textChars + ", linkChars=" + this.linkChars + ", dates=" + this.dates + ")";
        }

        public Signals(int i, double d, List<String> signInText, List<String> prominent, int i2, int i3, List<Box> pictures, List<String> frames, int i4, int i5, List<Pair<String, String>> dates) {
            Intrinsics.checkNotNullParameter(signInText, "signInText");
            Intrinsics.checkNotNullParameter(prominent, "prominent");
            Intrinsics.checkNotNullParameter(pictures, "pictures");
            Intrinsics.checkNotNullParameter(frames, "frames");
            Intrinsics.checkNotNullParameter(dates, "dates");
            this.passwordFields = i;
            this.signInBoxShare = d;
            this.signInText = signInText;
            this.prominent = prominent;
            this.regionW = i2;
            this.regionH = i3;
            this.pictures = pictures;
            this.frames = frames;
            this.textChars = i4;
            this.linkChars = i5;
            this.dates = dates;
        }

        public final int getPasswordFields() {
            return this.passwordFields;
        }

        public final double getSignInBoxShare() {
            return this.signInBoxShare;
        }

        public /* synthetic */ Signals(int i, double d, List list, List list2, int i2, int i3, List list3, List list4, int i4, int i5, List list5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0.0d : d, (i6 & 4) != 0 ? CollectionsKt.emptyList() : list, (i6 & 8) != 0 ? CollectionsKt.emptyList() : list2, (i6 & 16) != 0 ? 0 : i2, (i6 & 32) != 0 ? 0 : i3, (i6 & 64) != 0 ? CollectionsKt.emptyList() : list3, (i6 & 128) != 0 ? CollectionsKt.emptyList() : list4, (i6 & 256) != 0 ? 0 : i4, (i6 & 512) != 0 ? 0 : i5, (i6 & 1024) != 0 ? CollectionsKt.emptyList() : list5);
        }

        public final List<String> getSignInText() {
            return this.signInText;
        }

        public final List<String> getProminent() {
            return this.prominent;
        }

        public final int getRegionW() {
            return this.regionW;
        }

        public final int getRegionH() {
            return this.regionH;
        }

        public final List<Box> getPictures() {
            return this.pictures;
        }

        public final List<String> getFrames() {
            return this.frames;
        }

        public final int getTextChars() {
            return this.textChars;
        }

        public final int getLinkChars() {
            return this.linkChars;
        }

        public final List<Pair<String, String>> getDates() {
            return this.dates;
        }
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f0\u0006\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0006HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u0006HÆ\u0003J\u001b\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f0\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u000eHÆ\u0003Jy\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f0\u00062\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDigest$Digest;", "", ImagesContract.URL, "", TerminalActivity.EXTRA_TITLE, "dialogs", "", "parts", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Part;", "links", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Link;", "images", "Lkotlin/Pair;", "signals", "Lcom/wangzan101/mika/core/cap/web/PageDigest$Signals;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/cap/web/PageDigest$Signals;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getDialogs", "()Ljava/util/List;", "getParts", "getLinks", "getImages", "getSignals", "()Lcom/wangzan101/mika/core/cap/web/PageDigest$Signals;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Digest {
        private final List<List<String>> dialogs;
        private final List<Pair<String, String>> images;
        private final List<Link> links;
        private final List<Part> parts;
        private final Signals signals;
        private final String title;
        private final String url;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Digest copy$default(Digest digest, String str, String str2, List list, List list2, List list3, List list4, Signals signals, int i, Object obj) {
            if ((i & 1) != 0) {
                str = digest.url;
            }
            if ((i & 2) != 0) {
                str2 = digest.title;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                list = digest.dialogs;
            }
            List list5 = list;
            if ((i & 8) != 0) {
                list2 = digest.parts;
            }
            List list6 = list2;
            if ((i & 16) != 0) {
                list3 = digest.links;
            }
            List list7 = list3;
            if ((i & 32) != 0) {
                list4 = digest.images;
            }
            List list8 = list4;
            if ((i & 64) != 0) {
                signals = digest.signals;
            }
            return digest.copy(str, str3, list5, list6, list7, list8, signals);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final List<List<String>> component3() {
            return this.dialogs;
        }

        public final List<Part> component4() {
            return this.parts;
        }

        public final List<Link> component5() {
            return this.links;
        }

        public final List<Pair<String, String>> component6() {
            return this.images;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Signals getSignals() {
            return this.signals;
        }

        public final Digest copy(String url, String title, List<? extends List<String>> dialogs, List<? extends Part> parts, List<Link> links, List<Pair<String, String>> images, Signals signals) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(dialogs, "dialogs");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(signals, "signals");
            return new Digest(url, title, dialogs, parts, links, images, signals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Digest)) {
                return false;
            }
            Digest digest = (Digest) other;
            return Intrinsics.areEqual(this.url, digest.url) && Intrinsics.areEqual(this.title, digest.title) && Intrinsics.areEqual(this.dialogs, digest.dialogs) && Intrinsics.areEqual(this.parts, digest.parts) && Intrinsics.areEqual(this.links, digest.links) && Intrinsics.areEqual(this.images, digest.images) && Intrinsics.areEqual(this.signals, digest.signals);
        }

        public int hashCode() {
            return (((((((((((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + this.dialogs.hashCode()) * 31) + this.parts.hashCode()) * 31) + this.links.hashCode()) * 31) + this.images.hashCode()) * 31) + this.signals.hashCode();
        }

        public String toString() {
            return "Digest(url=" + this.url + ", title=" + this.title + ", dialogs=" + this.dialogs + ", parts=" + this.parts + ", links=" + this.links + ", images=" + this.images + ", signals=" + this.signals + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Digest(String url, String title, List<? extends List<String>> dialogs, List<? extends Part> parts, List<Link> links, List<Pair<String, String>> images, Signals signals) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(dialogs, "dialogs");
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(links, "links");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(signals, "signals");
            this.url = url;
            this.title = title;
            this.dialogs = dialogs;
            this.parts = parts;
            this.links = links;
            this.images = images;
            this.signals = signals;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getTitle() {
            return this.title;
        }

        public final List<List<String>> getDialogs() {
            return this.dialogs;
        }

        public final List<Part> getParts() {
            return this.parts;
        }

        public final List<Link> getLinks() {
            return this.links;
        }

        public final List<Pair<String, String>> getImages() {
            return this.images;
        }

        public final Signals getSignals() {
            return this.signals;
        }
    }

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDigest$Rendered;", "", "text", "", "links", "", "Lkotlin/Pair;", "folded", "", "<init>", "(Ljava/lang/String;Ljava/util/List;I)V", "getText", "()Ljava/lang/String;", "getLinks", "()Ljava/util/List;", "getFolded", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rendered {
        private final int folded;
        private final List<Pair<String, String>> links;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Rendered copy$default(Rendered rendered, String str, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = rendered.text;
            }
            if ((i2 & 2) != 0) {
                list = rendered.links;
            }
            if ((i2 & 4) != 0) {
                i = rendered.folded;
            }
            return rendered.copy(str, list, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final List<Pair<String, String>> component2() {
            return this.links;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFolded() {
            return this.folded;
        }

        public final Rendered copy(String text, List<Pair<String, String>> links, int folded) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(links, "links");
            return new Rendered(text, links, folded);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rendered)) {
                return false;
            }
            Rendered rendered = (Rendered) other;
            return Intrinsics.areEqual(this.text, rendered.text) && Intrinsics.areEqual(this.links, rendered.links) && this.folded == rendered.folded;
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + this.links.hashCode()) * 31) + Integer.hashCode(this.folded);
        }

        public String toString() {
            return "Rendered(text=" + this.text + ", links=" + this.links + ", folded=" + this.folded + ")";
        }

        public Rendered(String text, List<Pair<String, String>> links, int i) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(links, "links");
            this.text = text;
            this.links = links;
            this.folded = i;
        }

        public final int getFolded() {
            return this.folded;
        }

        public final List<Pair<String, String>> getLinks() {
            return this.links;
        }

        public final String getText() {
            return this.text;
        }
    }

    private static final String parse$str(JsonElement jsonElement) {
        String content = null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                content = jsonPrimitive.getContent();
            }
        }
        return content == null ? "" : content;
    }

    private static final double parse$num(JsonElement jsonElement) {
        Double doubleOrNull;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) == null) {
            return 0.0d;
        }
        return doubleOrNull.doubleValue();
    }

    private static final int parse$int(JsonElement jsonElement) {
        Double doubleOrNull;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive)) == null) {
            return 0;
        }
        return (int) doubleOrNull.doubleValue();
    }

    private static final List<String> parse$strings(JsonElement jsonElement) {
        JsonArray jsonArrayEmptyList = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (jsonArrayEmptyList == null) {
            jsonArrayEmptyList = CollectionsKt.emptyList();
        }
        Iterable iterable = jsonArrayEmptyList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(parse$str((JsonElement) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0206  */
    /* JADX WARN: Code duplicated, block: B:164:0x0337  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:77:0x0186  */
    public final Digest parse(JsonObject o) {
        Box box;
        Pair pair;
        Pair pair2;
        Link link;
        Integer intOrNull;
        Part.Group group;
        Intrinsics.checkNotNullParameter(o, "o");
        Object obj = o.get("parts");
        Iterable<JsonElement> iterableEmptyList = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : iterableEmptyList) {
            if (jsonElement instanceof JsonPrimitive) {
                String str = parse$str(jsonElement);
                if (str.length() <= 0) {
                    str = null;
                }
                group = str != null ? new Part.Line(str) : null;
            } else if (jsonElement instanceof JsonObject) {
                JsonObject jsonObject = (JsonObject) jsonElement;
                group = new Part.Group(parse$str((JsonElement) jsonObject.get((Object) "g")), parse$str((JsonElement) jsonObject.get((Object) "label")), parse$strings((JsonElement) jsonObject.get((Object) "lines")), parse$int((JsonElement) jsonObject.get((Object) "chars")), parse$int((JsonElement) jsonObject.get((Object) "linkChars")), parse$int((JsonElement) jsonObject.get((Object) "repeat")), parse$int((JsonElement) jsonObject.get((Object) "links")));
            } else {
                group = null;
            }
            if (group != null) {
                arrayList.add(group);
            }
        }
        ArrayList arrayList2 = arrayList;
        Object obj2 = o.get("links");
        Iterable<JsonElement> iterableEmptyList2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (iterableEmptyList2 == null) {
            iterableEmptyList2 = CollectionsKt.emptyList();
        }
        ArrayList arrayList3 = new ArrayList();
        for (JsonElement jsonElement2 : iterableEmptyList2) {
            JsonObject jsonObject2 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            if (jsonObject2 == null) {
                link = null;
            } else {
                String str2 = parse$str((JsonElement) jsonObject2.get((Object) ImagesContract.URL));
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 == null) {
                    link = null;
                } else {
                    String str3 = parse$str((JsonElement) jsonObject2.get((Object) "text"));
                    Object obj3 = jsonObject2.get((Object) PhoneGroupKt.PHONE_SNAPSHOT_PREFIX);
                    JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    link = new Link(str3, str2, (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) ? -1 : intOrNull.intValue());
                }
            }
            if (link != null) {
                arrayList3.add(link);
            }
        }
        ArrayList arrayList4 = arrayList3;
        Object obj4 = o.get("images");
        Iterable<JsonElement> iterableEmptyList3 = obj4 instanceof JsonArray ? (JsonArray) obj4 : null;
        if (iterableEmptyList3 == null) {
            iterableEmptyList3 = CollectionsKt.emptyList();
        }
        ArrayList arrayList5 = new ArrayList();
        for (JsonElement jsonElement3 : iterableEmptyList3) {
            JsonObject jsonObject3 = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
            if (jsonObject3 == null) {
                pair2 = null;
            } else {
                String str4 = parse$str((JsonElement) jsonObject3.get((Object) ImagesContract.URL));
                if (str4.length() <= 0) {
                    str4 = null;
                }
                if (str4 == null) {
                    pair2 = null;
                } else {
                    pair2 = TuplesKt.to(parse$str((JsonElement) jsonObject3.get((Object) "alt")), str4);
                }
            }
            if (pair2 != null) {
                arrayList5.add(pair2);
            }
        }
        ArrayList arrayList6 = arrayList5;
        Object obj5 = o.get("signals");
        JsonObject jsonObject4 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
        JsonElement jsonElement4 = jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "dates") : null;
        Iterable<JsonElement> iterableEmptyList4 = jsonElement4 instanceof JsonArray ? (JsonArray) jsonElement4 : null;
        if (iterableEmptyList4 == null) {
            iterableEmptyList4 = CollectionsKt.emptyList();
        }
        ArrayList arrayList7 = new ArrayList();
        for (JsonElement jsonElement5 : iterableEmptyList4) {
            JsonObject jsonObject5 = jsonElement5 instanceof JsonObject ? (JsonObject) jsonElement5 : null;
            if (jsonObject5 == null) {
                pair = null;
            } else {
                String string = StringsKt.trim((CharSequence) parse$str((JsonElement) jsonObject5.get((Object) "v"))).toString();
                if (string.length() <= 0) {
                    string = null;
                }
                if (string == null) {
                    pair = null;
                } else {
                    pair = TuplesKt.to(parse$str((JsonElement) jsonObject5.get((Object) "k")), string);
                }
            }
            if (pair != null) {
                arrayList7.add(pair);
            }
        }
        ArrayList arrayList8 = arrayList7;
        JsonElement jsonElement6 = jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) VoiceVendors.F_REGION) : null;
        JsonArray jsonArrayEmptyList = jsonElement6 instanceof JsonArray ? (JsonArray) jsonElement6 : null;
        if (jsonArrayEmptyList == null) {
            jsonArrayEmptyList = CollectionsKt.emptyList();
        }
        Iterable iterable = jsonArrayEmptyList;
        int i = 10;
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList9.add(Integer.valueOf(parse$int((JsonElement) it.next())));
        }
        ArrayList arrayList10 = arrayList9;
        JsonElement jsonElement7 = jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "pictures") : null;
        Iterable<JsonElement> iterableEmptyList5 = jsonElement7 instanceof JsonArray ? (JsonArray) jsonElement7 : null;
        if (iterableEmptyList5 == null) {
            iterableEmptyList5 = CollectionsKt.emptyList();
        }
        ArrayList arrayList11 = new ArrayList();
        for (JsonElement jsonElement8 : iterableEmptyList5) {
            JsonArray jsonArray = jsonElement8 instanceof JsonArray ? (JsonArray) jsonElement8 : null;
            if (jsonArray != null) {
                JsonArray jsonArray2 = jsonArray;
                ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, i));
                Iterator<JsonElement> it2 = jsonArray2.iterator();
                while (it2.hasNext()) {
                    arrayList12.add(Integer.valueOf(parse$int(it2.next())));
                }
                ArrayList arrayList13 = arrayList12;
                if (arrayList13.size() != 4) {
                    arrayList13 = null;
                }
                if (arrayList13 == null) {
                    box = null;
                } else {
                    box = new Box(((Number) arrayList13.get(0)).intValue(), ((Number) arrayList13.get(1)).intValue(), ((Number) arrayList13.get(2)).intValue(), ((Number) arrayList13.get(3)).intValue());
                }
            } else {
                box = null;
            }
            if (box != null) {
                arrayList11.add(box);
            }
            i = 10;
        }
        ArrayList arrayList14 = arrayList11;
        String str5 = parse$str((JsonElement) o.get(ImagesContract.URL));
        String str6 = parse$str((JsonElement) o.get(TerminalActivity.EXTRA_TITLE));
        Object obj6 = o.get("dialogs");
        JsonArray jsonArrayEmptyList2 = obj6 instanceof JsonArray ? (JsonArray) obj6 : null;
        if (jsonArrayEmptyList2 == null) {
            jsonArrayEmptyList2 = CollectionsKt.emptyList();
        }
        Iterable iterable2 = jsonArrayEmptyList2;
        ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
        Iterator it3 = iterable2.iterator();
        while (it3.hasNext()) {
            arrayList15.add(parse$strings((JsonElement) it3.next()));
        }
        ArrayList arrayList16 = new ArrayList();
        for (Object obj7 : arrayList15) {
            if (!((List) obj7).isEmpty()) {
                arrayList16.add(obj7);
            }
        }
        return new Digest(str5, str6, arrayList16, arrayList2, arrayList4, arrayList6, new Signals(parse$int(jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) HintConstants.AUTOFILL_HINT_PASSWORD) : null), parse$num(jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "signInShare") : null), parse$strings(jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "signInText") : null), parse$strings(jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "prominent") : null), ((Number) (arrayList10.size() > 0 ? arrayList10.get(0) : 0)).intValue(), ((Number) (1 < arrayList10.size() ? arrayList10.get(1) : 0)).intValue(), arrayList14, parse$strings(jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "frames") : null), parse$int(jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "textChars") : null), parse$int(jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "linkChars") : null), arrayList8));
    }

    public final Set<Integer> foldSet(List<? extends Part> parts) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        List<? extends Part> list = parts;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof Part.Group) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return SetsKt.emptySet();
        }
        Iterator<T> it = list.iterator();
        int iFoldSet$size = 0;
        while (it.hasNext()) {
            iFoldSet$size += foldSet$size((Part) it.next());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof Part.Line) {
                arrayList3.add(obj2);
            }
        }
        Iterator it2 = arrayList3.iterator();
        int iFoldSet$size2 = 0;
        while (it2.hasNext()) {
            iFoldSet$size2 += foldSet$size((Part.Line) it2.next());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (!((Part.Group) obj3).getLandmark()) {
                arrayList4.add(obj3);
            }
        }
        Iterator it3 = arrayList4.iterator();
        int iFoldSet$size3 = 0;
        while (it3.hasNext()) {
            iFoldSet$size3 += foldSet$size((Part.Group) it3.next());
        }
        int i = iFoldSet$size3 + iFoldSet$size2;
        ArrayList arrayList5 = arrayList2;
        Iterator<Integer> it4 = CollectionsKt.getIndices(arrayList5).iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        IntIterator intIterator = (IntIterator) it4;
        int iNextInt = intIterator.nextInt();
        if (it4.hasNext()) {
            int iFoldSet$size4 = foldSet$size((Part) arrayList2.get(iNextInt));
            do {
                int iNextInt2 = intIterator.nextInt();
                int iFoldSet$size5 = foldSet$size((Part) arrayList2.get(iNextInt2));
                if (iFoldSet$size4 < iFoldSet$size5) {
                    iNextInt = iNextInt2;
                    iFoldSet$size4 = iFoldSet$size5;
                }
            } while (it4.hasNext());
        }
        IntRange indices = CollectionsKt.getIndices(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        for (Integer num : indices) {
            int iIntValue = num.intValue();
            Part.Group group = (Part.Group) arrayList2.get(iIntValue);
            if (group.getLandmark()) {
                if (group.getLinkShare() >= 0.3d) {
                    if (iIntValue == iNextInt || group.getLandmark() || foldSet$size(group) <= iFoldSet$size2) {
                        arrayList6.add(num);
                    }
                }
            } else if (group.getLinkShare() >= 0.7d || (group.getRepeat() >= 5 && group.getLinkShare() >= 0.5d)) {
                if (foldSet$size(group) < ((double) i) * 0.4d) {
                    if (iIntValue == iNextInt) {
                    }
                    arrayList6.add(num);
                }
            }
        }
        Set<Integer> mutableSet = CollectionsKt.toMutableSet(arrayList6);
        while (!mutableSet.isEmpty()) {
            Set<Integer> set = mutableSet;
            Iterator<T> it5 = set.iterator();
            int iFoldSet$size6 = 0;
            while (it5.hasNext()) {
                iFoldSet$size6 += foldSet$size((Part) arrayList2.get(((Number) it5.next()).intValue()));
            }
            if (iFoldSet$size - iFoldSet$size6 >= ((double) iFoldSet$size) * 0.1d) {
                break;
            }
            Iterator<T> it6 = set.iterator();
            if (!it6.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it6.next();
            if (it6.hasNext()) {
                Integer numValueOf = Integer.valueOf(foldSet$size((Part) arrayList2.get(((Number) next).intValue())));
                do {
                    Object next2 = it6.next();
                    Integer numValueOf2 = Integer.valueOf(foldSet$size((Part) arrayList2.get(((Number) next2).intValue())));
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        next = next2;
                        numValueOf = numValueOf2;
                    }
                } while (it6.hasNext());
            }
            mutableSet.remove(next);
        }
        return mutableSet;
    }

    private static final int foldSet$size(Part part) {
        if (part instanceof Part.Line) {
            return ((Part.Line) part).getText().length() + 1;
        }
        if (!(part instanceof Part.Group)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterator<T> it = ((Part.Group) part).getLines().iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((String) it.next()).length() + 1;
        }
        return length;
    }

    public final Rendered render(Digest d, boolean unfold) {
        Intrinsics.checkNotNullParameter(d, "d");
        Set<Integer> setEmptySet = unfold ? SetsKt.emptySet() : foldSet(d.getParts());
        ArrayList arrayList = new ArrayList();
        for (List<String> list : d.getDialogs()) {
            ArrayList arrayList2 = arrayList;
            arrayList2.add("<<dialog>>");
            CollectionsKt.addAll(arrayList2, list);
            arrayList2.add("<<end of dialog>>");
        }
        int i = -1;
        for (Part part : d.getParts()) {
            if (part instanceof Part.Line) {
                arrayList.add(((Part.Line) part).getText());
            } else {
                if (!(part instanceof Part.Group)) {
                    throw new NoWhenBranchMatchedException();
                }
                i++;
                if (setEmptySet.contains(Integer.valueOf(i))) {
                    arrayList.add(collapsed((Part.Group) part));
                } else {
                    CollectionsKt.addAll(arrayList, ((Part.Group) part).getLines());
                }
            }
        }
        List<Link> links = d.getLinks();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : links) {
            Link link = (Link) obj;
            if (link.getGroup() < 0 || !setEmptySet.contains(Integer.valueOf(link.getGroup()))) {
                arrayList3.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (hashSet.add(((Link) obj2).getUrl())) {
                arrayList4.add(obj2);
            }
        }
        ArrayList<Link> arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        for (Link link2 : arrayList5) {
            arrayList6.add(TuplesKt.to(link2.getText(), link2.getUrl()));
        }
        return new Rendered(CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null), arrayList6, setEmptySet.size());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    private final String collapsed(Part.Group g) {
        String str;
        StringBuilder sbAppend;
        String str2;
        String kind = g.getKind();
        String label = g.getLabel();
        if (StringsKt.isBlank(label)) {
            label = null;
        }
        if (label != null) {
            str = " \"" + StringsKt.take(label, 60) + "\"";
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String str3 = kind + str;
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(g.getLines(), 6), " | ", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() > 120) {
            strJoinToString$default = StringsKt.take(strJoinToString$default, 120) + "…";
        }
        if (g.getLinks() > 0) {
            sbAppend = new StringBuilder().append(g.getLinks());
            str2 = " links";
        } else {
            sbAppend = new StringBuilder().append(g.getLines().size());
            str2 = " lines";
        }
        return "<<collapsed " + str3 + " · " + sbAppend.append(str2).toString() + " · " + strJoinToString$default + ">>";
    }

    public final Pair<ReadVerdict, String> verdict(int chars, Signals s, ScreenCheck check, Integer httpStatus) throws IOException {
        Intrinsics.checkNotNullParameter(s, "s");
        String takeoverReason = check != null ? check.getTakeoverReason() : null;
        if (Intrinsics.areEqual(takeoverReason, "captcha") || Intrinsics.areEqual(takeoverReason, "access_blocked")) {
            ReadVerdict readVerdict = ReadVerdict.REFUSED;
            String cause = check.getCause();
            if (cause != null) {
                takeoverReason = cause;
            }
            return TuplesKt.to(readVerdict, takeoverReason);
        }
        if (Intrinsics.areEqual(takeoverReason, ScreenDiagnosis.UNSUPPORTED_BROWSER)) {
            return TuplesKt.to(ReadVerdict.REFUSED, "the site refuses this browser");
        }
        if (httpStatus != null && httpStatus.intValue() >= 400 && chars < 800) {
            return TuplesKt.to(ReadVerdict.REFUSED, "HTTP " + httpStatus);
        }
        if (s.getPasswordFields() > 0) {
            String strSignInCue = signInCue(s.getSignInText());
            if (strSignInCue != null && (s.getSignInBoxShare() >= 0.5d || chars < 800)) {
                return TuplesKt.to(ReadVerdict.NEEDS_SIGN_IN, "password field and \"" + strSignInCue + "\"");
            }
        } else {
            if (Intrinsics.areEqual(takeoverReason, "login") && chars < 800) {
                ReadVerdict readVerdict2 = ReadVerdict.NEEDS_SIGN_IN;
                String cause2 = check.getCause();
                return TuplesKt.to(readVerdict2, cause2 != null ? cause2 : "login");
            }
        }
        double dPictureShare = pictureShare(s);
        if (dPictureShare >= 0.5d && chars < 800) {
            return TuplesKt.to(ReadVerdict.IMAGE_TEXT, "pictures cover " + ((int) (dPictureShare * ((double) 100))) + "% of the page top");
        }
        if (chars < 200) {
            return TuplesKt.to(ReadVerdict.THIN, chars + " characters of text");
        }
        return TuplesKt.to(ReadVerdict.OK, null);
    }

    private final String signInCue(List<String> texts) throws IOException {
        Object obj;
        Object next;
        String lowerCase = CollectionsKt.joinToString$default(texts, StringUtils.LF, null, null, 0, null, null, 62, null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Iterator<T> it = SIGN_IN_WORDS.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
            }
            return (String) obj;
        } while (!StringsKt.contains$default((CharSequence) string, (CharSequence) next, false, 2, (Object) null));
        obj = next;
        return (String) obj;
    }

    public final double pictureShare(Signals s) {
        int i;
        Intrinsics.checkNotNullParameter(s, "s");
        int regionW = s.getRegionW();
        int regionH = s.getRegionH();
        if (regionW <= 0 || regionH <= 0) {
            return 0.0d;
        }
        List<Box> pictures = s.getPictures();
        ArrayList arrayList = new ArrayList();
        for (Object obj : pictures) {
            Box box = (Box) obj;
            if (box.getW() >= 48 && box.getH() >= 48) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return 0.0d;
        }
        int iMax = Math.max(1, (int) ((((long) regionH) * 64) / ((long) regionW)));
        int i2 = 0;
        int i3 = 0;
        while (i2 < iMax) {
            int i4 = 0;
            while (i4 < 64) {
                double d = ((((double) i4) + 0.5d) * ((double) regionW)) / ((double) 64);
                double d2 = ((((double) i2) + 0.5d) * ((double) regionH)) / ((double) iMax);
                ArrayList arrayList3 = arrayList2;
                if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
                    i = i2;
                    break;
                    break;
                }
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = i2;
                        break;
                    }
                    Box box2 = (Box) it.next();
                    i = i2;
                    if (d >= box2.getX() && d < box2.getX() + box2.getW() && d2 >= box2.getY() && d2 < box2.getY() + box2.getH()) {
                        i3++;
                        break;
                    }
                    i2 = i;
                }
                i4++;
                i2 = i;
            }
            i2++;
        }
        return ((double) i3) / ((double) (iMax * 64));
    }

    public final WebFacts barrierFacts(Digest d, Integer httpStatus, String host) {
        Intrinsics.checkNotNullParameter(d, "d");
        return new WebFacts(new ScreenFacts(host, true, 1, false, CollectionsKt.emptyList(), CollectionsKt.plus((Collection) d.getSignals().getProminent(), (Iterable) CollectionsKt.flatten(d.getDialogs())), false, false, null, 384, null), httpStatus, d.getSignals().getFrames(), host);
    }

    public final double density(Signals s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getTextChars() <= 0) {
            return 0.0d;
        }
        return Math.round((1.0d - (((double) RangesKt.coerceAtMost(s.getLinkChars(), s.getTextChars())) / ((double) s.getTextChars()))) * ((double) 100)) / 100.0d;
    }

    private static final int dates$rank(String str) {
        if (StringsKt.startsWith$default(str, "ld:", false, 2, (Object) null)) {
            return 0;
        }
        if (StringsKt.startsWith$default(str, "meta:", false, 2, (Object) null)) {
            return 1;
        }
        return StringsKt.startsWith$default(str, "itemprop:", false, 2, (Object) null) ? 2 : 3;
    }

    private static final String dates$pick(Signals signals, Function1<? super String, Boolean> function1) {
        Iterable iterableWithIndex = CollectionsKt.withIndex(signals.getDates());
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableWithIndex) {
            String lowerCase = ((String) ((Pair) ((IndexedValue) obj).getValue()).getFirst()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (function1.invoke(lowerCase).booleanValue()) {
                arrayList.add(obj);
            }
        }
        Iterator it = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.cap.web.PageDigest$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PageDigest.dates$pick$lambda$39((IndexedValue) obj2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.cap.web.PageDigest$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PageDigest.dates$pick$lambda$40((IndexedValue) obj2);
            }
        })).iterator();
        while (it.hasNext()) {
            String str = DeclaredTime.INSTANCE.read((String) ((Pair) ((IndexedValue) it.next()).getValue()).getSecond());
            if (str != null) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable dates$pick$lambda$39(IndexedValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(dates$rank((String) ((Pair) it.getValue()).getFirst()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable dates$pick$lambda$40(IndexedValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dates$lambda$43(String k) {
        Intrinsics.checkNotNullParameter(k, "k");
        List<String> list = PUBLISHED_HINTS;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains$default((CharSequence) k, (CharSequence) it.next(), false, 2, (Object) null)) {
                }
            }
            if (Intrinsics.areEqual(k, "time") && !Intrinsics.areEqual(k, "time:pubdate") && !PLAIN_DATE_KEYS.contains(k)) {
                return false;
            }
        } else if (Intrinsics.areEqual(k, "time")) {
        }
        return true;
    }

    public final Pair<String, String> dates(Signals s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return TuplesKt.to(dates$pick(s, new Function1() { // from class: com.wangzan101.mika.core.cap.web.PageDigest$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PageDigest.dates$lambda$43((String) obj));
            }
        }), dates$pick(s, new Function1() { // from class: com.wangzan101.mika.core.cap.web.PageDigest$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PageDigest.dates$lambda$45((String) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dates$lambda$45(String k) {
        Intrinsics.checkNotNullParameter(k, "k");
        List<String> list = UPDATED_HINTS;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) k, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final ReadQuality quality(Digest d, Rendered r, ScreenCheck check, Integer httpStatus) throws IOException {
        Intrinsics.checkNotNullParameter(d, "d");
        Intrinsics.checkNotNullParameter(r, "r");
        Pair<ReadVerdict, String> pairVerdict = verdict(r.getText().length(), d.getSignals(), check, httpStatus);
        ReadVerdict readVerdictComponent1 = pairVerdict.component1();
        String strComponent2 = pairVerdict.component2();
        Pair<String, String> pairDates = dates(d.getSignals());
        return new ReadQuality(r.getText().length(), density(d.getSignals()), readVerdictComponent1, strComponent2, pairDates.component1(), pairDates.component2(), d.getDialogs().size(), r.getFolded());
    }
}
