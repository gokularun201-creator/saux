package com.wangzan101.mika.chat.ui;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.core.content.ContextCompat;
import com.google.android.gms.actions.SearchIntents;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AttachSources.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rJ&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/RecentPhotos;", "", "<init>", "()V", "PREFS", "", "ASKED", "permissions", "", "()[Ljava/lang/String;", "access", "Lcom/wangzan101/mika/chat/ui/PhotoAccess;", "context", "Landroid/content/Context;", "asked", "", "markAsked", "", SearchIntents.EXTRA_QUERY, "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "limit", "", "(Landroid/content/Context;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentPhotos {
    public static final int $stable = 0;
    private static final String ASKED = "photos_asked";
    public static final RecentPhotos INSTANCE = new RecentPhotos();
    private static final String PREFS = "attach";

    private RecentPhotos() {
    }

    public final String[] permissions() {
        if (Build.VERSION.SDK_INT >= 34) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
        }
        return Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
    }

    private static final boolean access$granted(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }

    public final PhotoAccess access(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 33 && access$granted(context, "android.permission.READ_MEDIA_IMAGES")) {
            return PhotoAccess.Full;
        }
        if (Build.VERSION.SDK_INT < 34 || !access$granted(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            return (Build.VERSION.SDK_INT >= 33 || !access$granted(context, "android.permission.READ_EXTERNAL_STORAGE")) ? PhotoAccess.None : PhotoAccess.Full;
        }
        return PhotoAccess.Partial;
    }

    public final boolean asked(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences("attach", 0).getBoolean(ASKED, false);
    }

    public final void markAsked(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences("attach", 0).edit().putBoolean(ASKED, true).apply();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.RecentPhotos$query$2, reason: invalid class name */
    /* JADX INFO: compiled from: AttachSources.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.RecentPhotos$query$2", f = "AttachSources.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PendingAttachment>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $limit;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$limit = i;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$limit, this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PendingAttachment>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<PendingAttachment>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PendingAttachment>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            List listBuild;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Uri contentUri = MediaStore.Images.Media.getContentUri("external");
            Bundle bundle = new Bundle();
            int i = this.$limit;
            bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date_added"});
            bundle.putInt("android:query-arg-sort-direction", 1);
            bundle.putInt("android:query-arg-limit", i);
            String[] strArr = {"_id", "_display_name", "_size"};
            Context context = this.$context;
            try {
                Result.Companion companion = Result.INSTANCE;
                Cursor cursorQuery = context.getContentResolver().query(contentUri, strArr, bundle, null);
                if (cursorQuery != null) {
                    Cursor cursor = cursorQuery;
                    try {
                        Cursor cursor2 = cursor;
                        List listCreateListBuilder = CollectionsKt.createListBuilder();
                        while (cursor2.moveToNext()) {
                            String string = ContentUris.withAppendedId(contentUri, cursor2.getLong(0)).toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            String string2 = cursor2.getString(1);
                            if (string2 == null) {
                                string2 = "photo.jpg";
                            }
                            listCreateListBuilder.add(new PendingAttachment(string, string2, cursor2.isNull(2) ? 0L : cursor2.getLong(2), true, null, null, 48, null));
                        }
                        listBuild = CollectionsKt.build(listCreateListBuilder);
                        CloseableKt.closeFinally(cursor, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(cursor, th);
                            throw th2;
                        }
                    }
                } else {
                    listBuild = null;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(listBuild);
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            List list = (List) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            return list == null ? CollectionsKt.emptyList() : list;
        }
    }

    public static /* synthetic */ Object query$default(RecentPhotos recentPhotos, Context context, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 120;
        }
        return recentPhotos.query(context, i, continuation);
    }

    public final Object query(Context context, int i, Continuation<? super List<PendingAttachment>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, context, null), continuation);
    }
}
