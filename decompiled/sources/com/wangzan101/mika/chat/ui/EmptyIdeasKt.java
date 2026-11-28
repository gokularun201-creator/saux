package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.core.graphics.drawable.DrawableKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.a11y.SystemPickers;
import com.wangzan101.mika.chat.AttachFilesProvider;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.RecommendedTask;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: compiled from: EmptyIdeas.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"seeds", "", "Lcom/wangzan101/mika/chat/ui/Seed;", "MIN_LIBRARY", "", "loadEmptyIdeas", "Lcom/wangzan101/mika/chat/ui/EmptyIdeas;", "context", "Landroid/content/Context;", "random", "Lkotlin/random/Random;", "icons", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Landroidx/compose/ui/graphics/ImageBitmap;", "fallbackFor", "Landroidx/compose/ui/graphics/vector/ImageVector;", "kind", "Lcom/wangzan101/mika/chat/ui/ChatCopy$ExampleKind;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EmptyIdeasKt {
    private static final int MIN_LIBRARY = 8;
    private static final List<Seed> seeds = CollectionsKt.listOf((Object[]) new Seed[]{new Seed(McpCategory.MAPS, R.string.chat_idea_maps, new Function0() { // from class: com.wangzan101.mika.chat.ui.EmptyIdeasKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmptyIdeasKt.seeds$lambda$0();
        }
    }, MikaIcons.INSTANCE.getGlobe()), new Seed(AttachFilesProvider.CAMERA, R.string.chat_idea_camera, new Function0() { // from class: com.wangzan101.mika.chat.ui.EmptyIdeasKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmptyIdeasKt.seeds$lambda$1();
        }
    }, MikaIcons.INSTANCE.getCamera()), new Seed("sms", R.string.chat_idea_sms, new Function0() { // from class: com.wangzan101.mika.chat.ui.EmptyIdeasKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmptyIdeasKt.seeds$lambda$2();
        }
    }, MikaIcons.INSTANCE.getMessage()), new Seed("news", R.string.chat_idea_news, new Function0() { // from class: com.wangzan101.mika.chat.ui.EmptyIdeasKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmptyIdeasKt.seeds$lambda$3();
        }
    }, MikaIcons.INSTANCE.getSearch()), new Seed("dark", R.string.chat_idea_dark, new Function0() { // from class: com.wangzan101.mika.chat.ui.EmptyIdeasKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmptyIdeasKt.seeds$lambda$4();
        }
    }, MikaIcons.INSTANCE.getMoon()), new Seed("music", R.string.chat_idea_music, new Function0() { // from class: com.wangzan101.mika.chat.ui.EmptyIdeasKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmptyIdeasKt.seeds$lambda$5();
        }
    }, MikaIcons.INSTANCE.getSpark()), new Seed("email", R.string.chat_idea_email, new Function0() { // from class: com.wangzan101.mika.chat.ui.EmptyIdeasKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmptyIdeasKt.seeds$lambda$6();
        }
    }, MikaIcons.INSTANCE.getMessage()), new Seed("screenshot", R.string.chat_idea_screenshot, new Function0() { // from class: com.wangzan101.mika.chat.ui.EmptyIdeasKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmptyIdeasKt.seeds$lambda$7();
        }
    }, MikaIcons.INSTANCE.getPhoto()), new Seed("meeting", R.string.chat_idea_meeting, new Function0() { // from class: com.wangzan101.mika.chat.ui.EmptyIdeasKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmptyIdeasKt.seeds$lambda$8();
        }
    }, MikaIcons.INSTANCE.getCalendar())});
    private static final ConcurrentHashMap<String, ImageBitmap> icons = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: EmptyIdeas.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatCopy.ExampleKind.values().length];
            try {
                iArr[ChatCopy.ExampleKind.Web.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatCopy.ExampleKind.Follow.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatCopy.ExampleKind.GroupChat.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatCopy.ExampleKind.Share.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChatCopy.ExampleKind.Alarm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ChatCopy.ExampleKind.Schedule.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent seeds$lambda$0() {
        return new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=coffee"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent seeds$lambda$1() {
        return new Intent("android.media.action.IMAGE_CAPTURE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent seeds$lambda$2() {
        return new Intent("android.intent.action.SENDTO", Uri.parse("smsto:"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent seeds$lambda$3() {
        return new Intent("android.intent.action.VIEW", Uri.parse("https://example.com"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent seeds$lambda$4() {
        return new Intent("android.settings.SETTINGS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent seeds$lambda$5() {
        Intent intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_MUSIC");
        Intrinsics.checkNotNullExpressionValue(intentMakeMainSelectorActivity, "makeMainSelectorActivity(...)");
        return intentMakeMainSelectorActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent seeds$lambda$6() {
        Intent intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_EMAIL");
        Intrinsics.checkNotNullExpressionValue(intentMakeMainSelectorActivity, "makeMainSelectorActivity(...)");
        return intentMakeMainSelectorActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent seeds$lambda$7() {
        Intent intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_GALLERY");
        Intrinsics.checkNotNullExpressionValue(intentMakeMainSelectorActivity, "makeMainSelectorActivity(...)");
        return intentMakeMainSelectorActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent seeds$lambda$8() {
        Intent intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_CALENDAR");
        Intrinsics.checkNotNullExpressionValue(intentMakeMainSelectorActivity, "makeMainSelectorActivity(...)");
        return intentMakeMainSelectorActivity;
    }

    public static final EmptyIdeas loadEmptyIdeas(Context context, Random random) {
        ImageBitmap imageBitmapLoadEmptyIdeas$iconOf;
        ArrayList arrayListEmptyList;
        Pair pair;
        ImageBitmap imageBitmap;
        Pair pair2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(random, "random");
        PackageManager packageManager = context.getPackageManager();
        List<ChatCopy.Example> promos = ChatCopy.INSTANCE.getPromos();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(promos, 10));
        Iterator<T> it = promos.iterator();
        int i = 0;
        while (true) {
            imageBitmapLoadEmptyIdeas$iconOf = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ChatCopy.Example example = (ChatCopy.Example) next;
            int i3 = WhenMappings.$EnumSwitchMapping$0[example.getKind().ordinal()];
            if (i3 == 1) {
                pair2 = TuplesKt.to(null, Integer.valueOf(R.drawable.ic_site_github));
            } else if (i3 == 2) {
                pair2 = Intrinsics.areEqual(UiTextKt.uiLocale().getLanguage(), "zh") ? TuplesKt.to("com.xingin.xhs", null) : TuplesKt.to("com.twitter.android", Integer.valueOf(R.drawable.ic_site_x));
            } else if (i3 == 3) {
                pair2 = TuplesKt.to("com.tencent.mm", null);
            } else if (i3 == 4) {
                pair2 = TuplesKt.to(context.getPackageName(), null);
            } else {
                pair2 = TuplesKt.to(null, null);
            }
            String str = (String) pair2.component1();
            Integer num = (Integer) pair2.component2();
            RecommendedTask recommendedTask = new RecommendedTask("promo-" + i, example.getTitle(), example.getPrompt(), false, 8, null);
            if (str != null) {
                imageBitmapLoadEmptyIdeas$iconOf = loadEmptyIdeas$iconOf(packageManager, str);
            }
            arrayList.add(new Idea(recommendedTask, imageBitmapLoadEmptyIdeas$iconOf, fallbackFor(example.getKind()), num, example.getBlurb()));
            i = i2;
        }
        ArrayList arrayList2 = arrayList;
        List<IdeaLibrary.Entry> listLoad = IdeaLibrary.INSTANCE.load(context, UiTextKt.uiLocale());
        ArrayList arrayList3 = new ArrayList();
        int i4 = 0;
        for (Object obj : listLoad) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IdeaLibrary.Entry entry = (IdeaLibrary.Entry) obj;
            Iterator<T> it2 = entry.getPackages().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    imageBitmap = imageBitmapLoadEmptyIdeas$iconOf;
                    break;
                }
                ImageBitmap imageBitmapLoadEmptyIdeas$iconOf2 = loadEmptyIdeas$iconOf(packageManager, (String) it2.next());
                if (imageBitmapLoadEmptyIdeas$iconOf2 != null) {
                    imageBitmap = imageBitmapLoadEmptyIdeas$iconOf2;
                    break;
                }
            }
            Object obj2 = imageBitmap == null ? imageBitmapLoadEmptyIdeas$iconOf : TuplesKt.to(entry.getScene(), new Idea(new RecommendedTask("idea-lib-" + i4, entry.getText(), entry.getText(), false, 8, null), imageBitmap, MikaIcons.INSTANCE.getSpark(), null, null, 24, null));
            if (obj2 != null) {
                arrayList3.add(obj2);
            }
            i4 = i5;
            imageBitmapLoadEmptyIdeas$iconOf = null;
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.size() >= 8) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<Seed> list = seeds;
            ArrayList arrayList5 = new ArrayList();
            for (Seed seed : list) {
                String strLoadEmptyIdeas$handler = loadEmptyIdeas$handler(packageManager, context, seed.getIntent().invoke());
                if (strLoadEmptyIdeas$handler == null) {
                    pair = null;
                } else {
                    String strTr = UiTextKt.tr(seed.getText(), new Object[0]);
                    pair = TuplesKt.to("system-" + seed.getId(), new Idea(new RecommendedTask("idea-" + seed.getId(), strTr, strTr, false, 8, null), loadEmptyIdeas$iconOf(packageManager, strLoadEmptyIdeas$handler), seed.getFallback(), null, null, 24, null));
                }
                if (pair != null) {
                    arrayList5.add(pair);
                }
            }
            arrayListEmptyList = arrayList5;
        }
        List<List> listArrange$app_release = IdeaLibrary.INSTANCE.arrange$app_release(CollectionsKt.plus((Collection) arrayList4, arrayListEmptyList), new Function1() { // from class: com.wangzan101.mika.chat.ui.EmptyIdeasKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return EmptyIdeasKt.loadEmptyIdeas$lambda$18((Pair) obj3);
            }
        }, random);
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listArrange$app_release, 10));
        for (List list2 : listArrange$app_release) {
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList7.add((Idea) ((Pair) it3.next()).getSecond());
            }
            arrayList6.add(arrayList7);
        }
        return new EmptyIdeas(arrayList2, arrayList6);
    }

    private static final ImageBitmap loadEmptyIdeas$iconOf(PackageManager packageManager, String str) {
        Object objM9749constructorimpl;
        ConcurrentHashMap<String, ImageBitmap> concurrentHashMap = icons;
        ImageBitmap imageBitmap = concurrentHashMap.get(str);
        if (imageBitmap == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Drawable applicationIcon = packageManager.getApplicationIcon(str);
                Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                objM9749constructorimpl = Result.m9749constructorimpl(AndroidImageBitmap_androidKt.asImageBitmap(DrawableKt.toBitmap$default(applicationIcon, 96, 96, null, 4, null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            ImageBitmap imageBitmap2 = (ImageBitmap) objM9749constructorimpl;
            if (imageBitmap2 == null) {
                return null;
            }
            ImageBitmap imageBitmapPutIfAbsent = concurrentHashMap.putIfAbsent(str, imageBitmap2);
            imageBitmap = imageBitmapPutIfAbsent == null ? imageBitmap2 : imageBitmapPutIfAbsent;
        }
        return imageBitmap;
    }

    private static final String loadEmptyIdeas$handler(PackageManager packageManager, Context context, Intent intent) {
        Object objM9749constructorimpl;
        Object next;
        try {
            Result.Companion companion = Result.INSTANCE;
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            List<ResolveInfo> list = listQueryIntentActivities;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String str = (String) next;
                if (!Intrinsics.areEqual(str, SystemPickers.SYSTEM_PACKAGE) && !Intrinsics.areEqual(str, context.getPackageName())) {
                    break;
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl((String) next);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String loadEmptyIdeas$lambda$18(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) it.getFirst();
    }

    private static final ImageVector fallbackFor(ChatCopy.ExampleKind exampleKind) {
        switch (WhenMappings.$EnumSwitchMapping$0[exampleKind.ordinal()]) {
            case 1:
                return MikaIcons.INSTANCE.getGlobe();
            case 2:
                return MikaIcons.INSTANCE.getPerson();
            case 3:
                return MikaIcons.INSTANCE.getMessage();
            case 4:
                return MikaIcons.INSTANCE.getShare();
            case 5:
                return MikaIcons.INSTANCE.getAlarm();
            case 6:
                return MikaIcons.INSTANCE.getCalendar();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
