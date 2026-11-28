package com.wangzan101.mika.chat.ui;

import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.settings.RecommendedTask;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyIdeas.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003JF\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\tHÖ\u0001J\t\u0010$\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/chat/ui/Idea;", "", "task", "Lcom/wangzan101/mika/settings/RecommendedTask;", KnowledgeIndex.APP, "Landroidx/compose/ui/graphics/ImageBitmap;", "fallback", "Landroidx/compose/ui/graphics/vector/ImageVector;", KnowledgeIndex.SITE, "", "blurb", "", "<init>", "(Lcom/wangzan101/mika/settings/RecommendedTask;Landroidx/compose/ui/graphics/ImageBitmap;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/Integer;Ljava/lang/String;)V", "getTask", "()Lcom/wangzan101/mika/settings/RecommendedTask;", "getApp", "()Landroidx/compose/ui/graphics/ImageBitmap;", "getFallback", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getSite", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBlurb", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/wangzan101/mika/settings/RecommendedTask;Landroidx/compose/ui/graphics/ImageBitmap;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/Integer;Ljava/lang/String;)Lcom/wangzan101/mika/chat/ui/Idea;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Idea {
    public static final int $stable = 8;
    private final ImageBitmap app;
    private final String blurb;
    private final ImageVector fallback;
    private final Integer site;
    private final RecommendedTask task;

    public static /* synthetic */ Idea copy$default(Idea idea, RecommendedTask recommendedTask, ImageBitmap imageBitmap, ImageVector imageVector, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            recommendedTask = idea.task;
        }
        if ((i & 2) != 0) {
            imageBitmap = idea.app;
        }
        ImageBitmap imageBitmap2 = imageBitmap;
        if ((i & 4) != 0) {
            imageVector = idea.fallback;
        }
        ImageVector imageVector2 = imageVector;
        if ((i & 8) != 0) {
            num = idea.site;
        }
        Integer num2 = num;
        if ((i & 16) != 0) {
            str = idea.blurb;
        }
        return idea.copy(recommendedTask, imageBitmap2, imageVector2, num2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RecommendedTask getTask() {
        return this.task;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageBitmap getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ImageVector getFallback() {
        return this.fallback;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSite() {
        return this.site;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBlurb() {
        return this.blurb;
    }

    public final Idea copy(RecommendedTask task, ImageBitmap app, ImageVector fallback, Integer site, String blurb) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        return new Idea(task, app, fallback, site, blurb);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Idea)) {
            return false;
        }
        Idea idea = (Idea) other;
        return Intrinsics.areEqual(this.task, idea.task) && Intrinsics.areEqual(this.app, idea.app) && Intrinsics.areEqual(this.fallback, idea.fallback) && Intrinsics.areEqual(this.site, idea.site) && Intrinsics.areEqual(this.blurb, idea.blurb);
    }

    public int hashCode() {
        int iHashCode = this.task.hashCode() * 31;
        ImageBitmap imageBitmap = this.app;
        int iHashCode2 = (((iHashCode + (imageBitmap == null ? 0 : imageBitmap.hashCode())) * 31) + this.fallback.hashCode()) * 31;
        Integer num = this.site;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.blurb;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "Idea(task=" + this.task + ", app=" + this.app + ", fallback=" + this.fallback + ", site=" + this.site + ", blurb=" + this.blurb + ")";
    }

    public Idea(RecommendedTask task, ImageBitmap imageBitmap, ImageVector fallback, Integer num, String str) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        this.task = task;
        this.app = imageBitmap;
        this.fallback = fallback;
        this.site = num;
        this.blurb = str;
    }

    public /* synthetic */ Idea(RecommendedTask recommendedTask, ImageBitmap imageBitmap, ImageVector imageVector, Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(recommendedTask, imageBitmap, imageVector, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : str);
    }

    public final ImageBitmap getApp() {
        return this.app;
    }

    public final String getBlurb() {
        return this.blurb;
    }

    public final ImageVector getFallback() {
        return this.fallback;
    }

    public final Integer getSite() {
        return this.site;
    }

    public final RecommendedTask getTask() {
        return this.task;
    }
}
