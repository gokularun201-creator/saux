package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.util.LruCache;
import androidx.compose.ui.graphics.ImageBitmap;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.chat.UserScreenFiles;
import com.wangzan101.mika.core.screen.user.UserScreen;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ScreenMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/chat/ui/StoredScreenShots;", "Lcom/wangzan101/mika/chat/ui/ScreenShots;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "load", "Lcom/wangzan101/mika/chat/ui/ShownScreen;", TerminalActivity.EXTRA_CONVERSATION, "", "id", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class StoredScreenShots implements ScreenShots {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final LruCache<String, ShownScreen> cache = new LruCache<>(24);
    private final Context context;

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.StoredScreenShots$load$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenMessage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/chat/ui/ShownScreen;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.StoredScreenShots$load$2", f = "ScreenMessage.kt", i = {0, 0, 1, 1}, l = {102, 103}, m = "invokeSuspend", n = {"key", "files", "key", "screen"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ShownScreen>, Object> {
        final /* synthetic */ String $conversationId;
        final /* synthetic */ String $id;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ StoredScreenShots this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, StoredScreenShots storedScreenShots, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$conversationId = str;
            this.$id = str2;
            this.this$0 = storedScreenShots;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$conversationId, this.$id, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ShownScreen> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            UserScreenFiles userScreens;
            Object objScreen;
            UserScreen userScreen;
            UserScreen userScreen2;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ImageBitmap imageBitmapScreenThumbnail = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                str = this.$conversationId + "/" + this.$id;
                ShownScreen shownScreen = StoredScreenShots.INSTANCE.getCache().get(str);
                if (shownScreen != null) {
                    return shownScreen;
                }
                Context applicationContext = this.this$0.context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                userScreens = ((MikaApp) applicationContext).getUserScreens();
                this.L$0 = str;
                this.L$1 = userScreens;
                this.label = 1;
                objScreen = userScreens.screen(this.$conversationId, this.$id, this);
                if (objScreen == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    userScreens = (UserScreenFiles) this.L$1;
                    String str3 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objScreen = obj;
                    str = str3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    userScreen2 = (UserScreen) this.L$1;
                    str2 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                byte[] bArr = (byte[]) obj;
                imageBitmapScreenThumbnail = bArr != null ? ScreenMessageKt.screenThumbnail(bArr) : null;
                str = str2;
                userScreen = userScreen2;
                ShownScreen shownScreen2 = new ShownScreen(userScreen, imageBitmapScreenThumbnail);
                StoredScreenShots.INSTANCE.getCache().put(str, shownScreen2);
                return shownScreen2;
            }
            userScreen = (UserScreen) objScreen;
            if (userScreen == null) {
                return null;
            }
            if (!userScreen.getBlocked()) {
                this.L$0 = str;
                this.L$1 = userScreen;
                this.label = 2;
                Object objImage = userScreens.image(this.$conversationId, this.$id, this);
                if (objImage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                userScreen2 = userScreen;
                String str4 = str;
                obj = objImage;
                str2 = str4;
                byte[] bArr2 = (byte[]) obj;
                if (bArr2 != null) {
                }
                str = str2;
                userScreen = userScreen2;
            }
            ShownScreen shownScreen3 = new ShownScreen(userScreen, imageBitmapScreenThumbnail);
            StoredScreenShots.INSTANCE.getCache().put(str, shownScreen3);
            return shownScreen3;
        }
    }

    public StoredScreenShots(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.wangzan101.mika.chat.ui.ScreenShots
    public Object load(String str, String str2, Continuation<? super ShownScreen> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, this, null), continuation);
    }

    /* JADX INFO: compiled from: ScreenMessage.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/chat/ui/StoredScreenShots$Companion;", "", "<init>", "()V", "cache", "Landroid/util/LruCache;", "", "Lcom/wangzan101/mika/chat/ui/ShownScreen;", "getCache", "()Landroid/util/LruCache;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LruCache<String, ShownScreen> getCache() {
            return StoredScreenShots.cache;
        }
    }
}
