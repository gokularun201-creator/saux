package com.wangzan101.mika.chat.ui;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import com.wangzan101.mika.R;
import com.wangzan101.mika.browser.ui.BrowserScreenKt;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.tool.LinkPolicy;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaMotion;
import com.wangzan101.mika.ui.theme.MikaRadius;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ChatAttachments.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0001¢\u0006\u0002\u0010\r\u001a-\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0001¢\u0006\u0002\u0010\u0013\u001aQ\u0010\u0014\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0001¢\u0006\u0002\u0010\u001a\u001a=\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020 2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00060\u0003H\u0001¢\u0006\u0004\b\"\u0010#\u001a3\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00060\u0003H\u0001¢\u0006\u0002\u0010&\u001aC\u0010)\u001a\u00020\u00062\f\u0010*\u001a\b\u0012\u0004\u0012\u00020!0\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020 2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00060\u0003H\u0003¢\u0006\u0004\b+\u0010,\u001a/\u0010-\u001a\u00020\u00062\f\u0010*\u001a\b\u0012\u0004\u0012\u00020.0\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0004\b/\u00100\u001a-\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0003¢\u0006\u0004\b3\u00104\u001a%\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00107\u001a\u00020\tH\u0003¢\u0006\u0002\u00108\u001a\u001d\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0002¢\u0006\u0002\u0010?\"\u0010\u0010'\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(\"\u000e\u0010@\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010A\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010B\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010C\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(\"\u0010\u0010D\u001a\u00020:X\u0082\u0004¢\u0006\u0004\n\u0002\u0010E\"\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010H\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010I\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010J\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010K\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010M\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010N\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010O\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010P\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010Q\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R²\u0006\n\u0010S\u001a\u00020TX\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\u0012\u0010V\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004X\u008a\u0084\u0002²\u0006\n\u0010W\u001a\u00020\tX\u008a\u008e\u0002²\u0006\f\u0010X\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002"}, d2 = {"rememberAttachLaunchers", "Lcom/wangzan101/mika/chat/ui/AttachLaunchers;", "onPicked", "Lkotlin/Function1;", "", "", "", "onToggle", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "", "onFull", "Lkotlin/Function0;", "onDeviceFiles", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lcom/wangzan101/mika/chat/ui/AttachLaunchers;", "RecentCell", "photo", "order", "", "onClick", "(Lcom/wangzan101/mika/chat/ui/PendingAttachment;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PendingTray", "items", "onRemove", "modifier", "Landroidx/compose/ui/Modifier;", "onOpen", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "SentAttachments", "parsed", "Lcom/wangzan101/mika/chat/ui/AttachmentMessage$Parsed;", TerminalActivity.EXTRA_CONVERSATION, "maxWidth", "Landroidx/compose/ui/unit/Dp;", "Lcom/wangzan101/mika/chat/ui/AttachmentMessage$Item;", "SentAttachments-6a0pyJM", "(Lcom/wangzan101/mika/chat/ui/AttachmentMessage$Parsed;Ljava/lang/String;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "OutputRefs", TaskService.EXTRA_ANSWER, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "OutputRefMaxWidth", "F", "SentPhotos", "photos", "SentPhotos-6a0pyJM", "(Ljava/util/List;Ljava/lang/String;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "GeneratedPhotos", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "GeneratedPhotos-TDGSqEk", "(Ljava/util/List;Ljava/lang/String;FLandroidx/compose/runtime/Composer;I)V", "SentFileCard", "f", "SentFileCard-rAjV9yQ", "(Lcom/wangzan101/mika/chat/ui/AttachmentMessage$Item;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TypeBadge", "name", "small", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;I)V", "badgeColor", "Landroidx/compose/ui/graphics/Color;", "kind", "Lcom/wangzan101/mika/chat/ui/FileBadge$Kind;", "c", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "(Lcom/wangzan101/mika/chat/ui/FileBadge$Kind;Lcom/wangzan101/mika/ui/theme/MikaColors;)J", "RECENT_PX", "TRAY_PX", "SINGLE_PX", "SingleWidth", "NeutralBadge", "J", "CellShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ChipShape", "GridPhotoShape", "FileCardShape", "BadgeText", "Landroidx/compose/ui/text/TextStyle;", "BadgeSmall", "BadgeLarge", "ChipName", "ChipMeta", "FileCardName", "app_release", "access", "Lcom/wangzan101/mika/chat/ui/PhotoAccess;", "refresh", "recent", "resumedOnce", "cameraUri"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatAttachmentsKt {
    private static final TextStyle BadgeLarge;
    private static final TextStyle BadgeSmall;
    private static final TextStyle BadgeText;
    private static final TextStyle ChipMeta;
    private static final TextStyle ChipName;
    private static final TextStyle FileCardName;
    private static final int RECENT_PX = 256;
    private static final int SINGLE_PX = 640;
    private static final int TRAY_PX = 180;
    private static final float OutputRefMaxWidth = Dp.m6302constructorimpl(320);
    private static final float SingleWidth = Dp.m6302constructorimpl(200);
    private static final long NeutralBadge = ColorKt.Color(4287532691L);
    private static final RoundedCornerShape CellShape = RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(MikaRadius.INSTANCE.m9229getBubbleTailD9Ej5fM());
    private static final RoundedCornerShape ChipShape = MikaShapes.INSTANCE.getChip();
    private static final RoundedCornerShape GridPhotoShape = MikaShapes.INSTANCE.getButton();
    private static final RoundedCornerShape FileCardShape = MikaShapes.INSTANCE.getButton();

    /* JADX INFO: compiled from: ChatAttachments.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FileBadge.Kind.values().length];
            try {
                iArr[FileBadge.Kind.Pdf.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FileBadge.Kind.Sheet.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FileBadge.Kind.Doc.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FileBadge.Kind.Slides.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FileBadge.Kind.Archive.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FileBadge.Kind.Other.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GeneratedPhotos_TDGSqEk$lambda$100(List list, String str, float f, int i, Composer composer, int i2) {
        m7237GeneratedPhotosTDGSqEk(list, str, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GeneratedPhotos_TDGSqEk$lambda$90(List list, String str, float f, int i, Composer composer, int i2) {
        m7237GeneratedPhotosTDGSqEk(list, str, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OutputRefs$lambda$67(String str, String str2, Function1 function1, int i, Composer composer, int i2) {
        OutputRefs(str, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OutputRefs$lambda$71(String str, String str2, Function1 function1, int i, Composer composer, int i2) {
        OutputRefs(str, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PendingTray$lambda$61(List list, Function1 function1, Modifier modifier, Function1 function2, int i, int i2, Composer composer, int i3) {
        PendingTray(list, function1, modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecentCell$lambda$47(PendingAttachment pendingAttachment, Integer num, Function0 function0, int i, Composer composer, int i2) {
        RecentCell(pendingAttachment, num, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SentAttachments_6a0pyJM$lambda$65(AttachmentMessage.Parsed parsed, String str, float f, Function1 function1, int i, Composer composer, int i2) {
        m7238SentAttachments6a0pyJM(parsed, str, f, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SentFileCard_rAjV9yQ$lambda$103(AttachmentMessage.Item item, float f, Function0 function0, int i, Composer composer, int i2) {
        m7239SentFileCardrAjV9yQ(item, f, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SentPhotos_6a0pyJM$lambda$78(List list, String str, float f, Function1 function1, int i, Composer composer, int i2) {
        m7240SentPhotos6a0pyJM(list, str, f, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SentPhotos_6a0pyJM$lambda$89(List list, String str, float f, Function1 function1, int i, Composer composer, int i2) {
        m7240SentPhotos6a0pyJM(list, str, f, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TypeBadge$lambda$105(String str, Modifier modifier, boolean z, int i, Composer composer, int i2) {
        TypeBadge(str, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final AttachLaunchers rememberAttachLaunchers(final Function1<? super List<String>, Unit> onPicked, final Function1<? super PendingAttachment, Boolean> onToggle, final Function0<Unit> onFull, Function0<Unit> function0, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        Intrinsics.checkNotNullParameter(onToggle, "onToggle");
        Intrinsics.checkNotNullParameter(onFull, "onFull");
        composer.startReplaceGroup(1590384672);
        Function0<Unit> function1 = (i2 & 8) != 0 ? null : function0;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1590384672, i, -1, "com.wangzan101.mika.chat.ui.rememberAttachLaunchers (ChatAttachments.kt:127)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) objConsume;
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(RecentPhotos.INSTANCE.access(context), null, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        final MutableState mutableState = (MutableState) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(0);
            composer.updateRememberedValue(objRememberedValue2);
        }
        final MutableIntState mutableIntState = (MutableIntState) objRememberedValue2;
        composer.endReplaceGroup();
        PhotoAccess photoAccessRememberAttachLaunchers$lambda$1 = rememberAttachLaunchers$lambda$1(mutableState);
        Integer numValueOf = Integer.valueOf(rememberAttachLaunchers$lambda$4(mutableIntState));
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(context);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = (Function2) new ChatAttachmentsKt$rememberAttachLaunchers$recent$2$1(context, mutableState, null);
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        State stateProduceState = SnapshotStateKt.produceState(null, photoAccessRememberAttachLaunchers$lambda$1, numValueOf, (Function2) objRememberedValue3, composer, 6);
        ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions = new ActivityResultContracts.RequestMultiplePermissions();
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance2 = composer.changedInstance(context);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$9$lambda$8(context, mutableState, mutableIntState, (Map) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions, (Function1) objRememberedValue4, composer, 0);
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue5 = composer.rememberedValue();
        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            composer.updateRememberedValue(objRememberedValue5);
        }
        final MutableState mutableState2 = (MutableState) objRememberedValue5;
        composer.endReplaceGroup();
        Unit unit = Unit.INSTANCE;
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance3 = composer.changedInstance(context);
        Object objRememberedValue6 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$15$lambda$14(context, mutableState, mutableState2, mutableIntState, (LifecycleResumePauseEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue6);
        }
        composer.endReplaceGroup();
        LifecycleEffectKt.LifecycleResumeEffect(unit, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue6, composer, 6, 2);
        Unit unit2 = Unit.INSTANCE;
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance4 = composer.changedInstance(context) | composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
        Object objRememberedValue7 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue7 = (Function2) new ChatAttachmentsKt$rememberAttachLaunchers$2$1(context, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState, null);
            composer.updateRememberedValue(objRememberedValue7);
        }
        composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue7, composer, 6);
        Object[] objArr = new Object[0];
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue8 = composer.rememberedValue();
        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$18$lambda$17();
                }
            };
            composer.updateRememberedValue(objRememberedValue8);
        }
        composer.endReplaceGroup();
        Function0<Unit> function2 = function1;
        final MutableState mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue8, composer, 3072, 6);
        ActivityResultContracts.TakePicture takePicture = new ActivityResultContracts.TakePicture();
        composer.startReplaceGroup(-1746271574);
        int i3 = (i & 14) ^ 6;
        boolean zChanged = composer.changed(mutableState3) | ((i3 > 4 && composer.changed(onPicked)) || (i & 6) == 4) | composer.changedInstance(context);
        Object objRememberedValue9 = composer.rememberedValue();
        if (zChanged || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$22$lambda$21(onPicked, context, mutableState3, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue9);
        }
        composer.endReplaceGroup();
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(takePicture, (Function1) objRememberedValue9, composer, 0);
        ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance5 = composer.changedInstance(context) | composer.changed(mutableState3) | composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2);
        Object objRememberedValue10 = composer.rememberedValue();
        if (zChangedInstance5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$24$lambda$23(context, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState3, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue10);
        }
        composer.endReplaceGroup();
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult3 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) objRememberedValue10, composer, 0);
        ActivityResultContracts.PickMultipleVisualMedia pickMultipleVisualMedia = new ActivityResultContracts.PickMultipleVisualMedia(9);
        composer.startReplaceGroup(5004770);
        boolean z = (i3 > 4 && composer.changed(onPicked)) || (i & 6) == 4;
        Object objRememberedValue11 = composer.rememberedValue();
        if (z || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$27$lambda$26(onPicked, (List) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue11);
        }
        composer.endReplaceGroup();
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult4 = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickMultipleVisualMedia, (Function1) objRememberedValue11, composer, 0);
        ActivityResultContracts.OpenMultipleDocuments openMultipleDocuments = new ActivityResultContracts.OpenMultipleDocuments();
        composer.startReplaceGroup(5004770);
        boolean z2 = (i3 > 4 && composer.changed(onPicked)) || (i & 6) == 4;
        Object objRememberedValue12 = composer.rememberedValue();
        if (z2 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$30$lambda$29(onPicked, (List) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue12);
        }
        composer.endReplaceGroup();
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult5 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openMultipleDocuments, (Function1) objRememberedValue12, composer, 0);
        composer.startReplaceGroup(5004770);
        boolean zChangedInstance6 = composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult4);
        Object objRememberedValue13 = composer.rememberedValue();
        if (zChangedInstance6 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$32$lambda$31(managedActivityResultLauncherRememberLauncherForActivityResult4);
                }
            };
            composer.updateRememberedValue(objRememberedValue13);
        }
        Function0 function3 = (Function0) objRememberedValue13;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance7 = composer.changedInstance(context) | composer.changed(mutableState3) | composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2) | composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult3);
        Object objRememberedValue14 = composer.rememberedValue();
        if (zChangedInstance7 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$34$lambda$33(context, managedActivityResultLauncherRememberLauncherForActivityResult3, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState3);
                }
            };
            composer.updateRememberedValue(objRememberedValue14);
        }
        Function0 function4 = (Function0) objRememberedValue14;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChangedInstance8 = composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult5);
        Object objRememberedValue15 = composer.rememberedValue();
        if (zChangedInstance8 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$36$lambda$35(managedActivityResultLauncherRememberLauncherForActivityResult5);
                }
            };
            composer.updateRememberedValue(objRememberedValue15);
        }
        Function0 function5 = (Function0) objRememberedValue15;
        composer.endReplaceGroup();
        PhotoAccess photoAccessRememberAttachLaunchers$lambda$2 = rememberAttachLaunchers$lambda$1(mutableState);
        List<PendingAttachment> listRememberAttachLaunchers$lambda$7 = rememberAttachLaunchers$lambda$7(stateProduceState);
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance9 = composer.changedInstance(context) | composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
        Object objRememberedValue16 = composer.rememberedValue();
        if (zChangedInstance9 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$39$lambda$38(context, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue16);
        }
        Function0 function6 = (Function0) objRememberedValue16;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1633490746);
        boolean z3 = ((((i & 896) ^ 384) > 256 && composer.changed(onFull)) || (i & 384) == 256) | ((((i & 112) ^ 48) > 32 && composer.changed(onToggle)) || (i & 48) == 32);
        Object objRememberedValue17 = composer.rememberedValue();
        if (z3 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue17 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatAttachmentsKt.rememberAttachLaunchers$lambda$41$lambda$40(onToggle, onFull, (PendingAttachment) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue17);
        }
        composer.endReplaceGroup();
        AttachLaunchers attachLaunchers = new AttachLaunchers(function4, function3, function5, function2, photoAccessRememberAttachLaunchers$lambda$2, listRememberAttachLaunchers$lambda$7, function6, (Function1) objRememberedValue17);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return attachLaunchers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoAccess rememberAttachLaunchers$lambda$1(MutableState<PhotoAccess> mutableState) {
        return mutableState.getValue();
    }

    private static final int rememberAttachLaunchers$lambda$4(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAttachLaunchers$lambda$9$lambda$8(Context context, MutableState mutableState, MutableIntState mutableIntState, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(RecentPhotos.INSTANCE.access(context));
        mutableIntState.setIntValue(rememberAttachLaunchers$lambda$4(mutableIntState) + 1);
        return Unit.INSTANCE;
    }

    private static final boolean rememberAttachLaunchers$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void rememberAttachLaunchers$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult rememberAttachLaunchers$lambda$15$lambda$14(Context context, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        PhotoAccess photoAccessAccess = RecentPhotos.INSTANCE.access(context);
        if (photoAccessAccess != rememberAttachLaunchers$lambda$1(mutableState)) {
            mutableState.setValue(photoAccessAccess);
        } else if (rememberAttachLaunchers$lambda$11(mutableState2)) {
            mutableIntState.setIntValue(rememberAttachLaunchers$lambda$4(mutableIntState) + 1);
        }
        rememberAttachLaunchers$lambda$12(mutableState2, true);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$rememberAttachLaunchers$lambda$15$lambda$14$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState rememberAttachLaunchers$lambda$18$lambda$17() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String rememberAttachLaunchers$lambda$19(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAttachLaunchers$lambda$22$lambda$21(Function1 function1, Context context, MutableState mutableState, boolean z) {
        String strRememberAttachLaunchers$lambda$19 = rememberAttachLaunchers$lambda$19(mutableState);
        if (strRememberAttachLaunchers$lambda$19 == null) {
            return Unit.INSTANCE;
        }
        mutableState.setValue(null);
        if (z) {
            function1.invoke(CollectionsKt.listOf(strRememberAttachLaunchers$lambda$19));
        } else {
            AttachFiles attachFiles = AttachFiles.INSTANCE;
            Uri uri = Uri.parse(strRememberAttachLaunchers$lambda$19);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            attachFiles.discardCamera(context, uri);
        }
        return Unit.INSTANCE;
    }

    private static final void rememberAttachLaunchers$startCamera(Context context, ManagedActivityResultLauncher<Uri, Boolean> managedActivityResultLauncher, MutableState<String> mutableState) {
        Uri uriNewCameraUri = AttachFiles.INSTANCE.newCameraUri(context);
        mutableState.setValue(uriNewCameraUri.toString());
        try {
            managedActivityResultLauncher.launch(uriNewCameraUri);
        } catch (ActivityNotFoundException unused) {
            mutableState.setValue(null);
            AttachFiles.INSTANCE.discardCamera(context, uriNewCameraUri);
            Toast.makeText(context, AttachCopy.INSTANCE.getNO_CAMERA(), 0).show();
        } catch (SecurityException unused2) {
            mutableState.setValue(null);
            AttachFiles.INSTANCE.discardCamera(context, uriNewCameraUri);
            Toast.makeText(context, AttachCopy.INSTANCE.getNO_CAMERA(), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAttachLaunchers$lambda$24$lambda$23(Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, boolean z) {
        if (z) {
            rememberAttachLaunchers$startCamera(context, managedActivityResultLauncher, mutableState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAttachLaunchers$lambda$27$lambda$26(Function1 function1, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        List list = uris;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = ((Uri) it.next()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
        }
        function1.invoke(arrayList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAttachLaunchers$lambda$30$lambda$29(Function1 function1, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        List list = uris;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = ((Uri) it.next()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
        }
        function1.invoke(arrayList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAttachLaunchers$lambda$32$lambda$31(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAttachLaunchers$lambda$34$lambda$33(Context context, ManagedActivityResultLauncher managedActivityResultLauncher, ManagedActivityResultLauncher managedActivityResultLauncher2, MutableState mutableState) {
        if (ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") == 0) {
            rememberAttachLaunchers$startCamera(context, managedActivityResultLauncher2, mutableState);
        } else {
            managedActivityResultLauncher.launch("android.permission.CAMERA");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAttachLaunchers$lambda$36$lambda$35(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(new String[]{"*/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAttachLaunchers$lambda$39$lambda$38(Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
        Activity activityFindActivity = BrowserScreenKt.findActivity(context);
        boolean z = false;
        if (rememberAttachLaunchers$lambda$1(mutableState) == PhotoAccess.None && RecentPhotos.INSTANCE.asked(context) && activityFindActivity != null) {
            String[] strArrPermissions = RecentPhotos.INSTANCE.permissions();
            int length = strArrPermissions.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                }
                if (ActivityCompat.shouldShowRequestPermissionRationale(activityFindActivity, strArrPermissions[i])) {
                    break;
                }
                i++;
            }
        }
        RecentPhotos.INSTANCE.markAsked(context);
        if (z) {
            context.startActivity(new Intent(LinkPolicy.APP_DETAILS, Uri.fromParts(MainScreenWatch.KEY_PACKAGE, context.getPackageName(), null)));
        } else {
            managedActivityResultLauncher.launch(RecentPhotos.INSTANCE.permissions());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberAttachLaunchers$lambda$41$lambda$40(Function1 function1, Function0 function0, PendingAttachment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Boolean) function1.invoke(it)).booleanValue()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v27 */
    public static final void RecentCell(final PendingAttachment photo, final Integer num, final Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        int i3;
        ?? r2;
        Composer composer2;
        Composer composer3;
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(1673001619);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(photo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(num) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1673001619, i2, -1, "com.wangzan101.mika.chat.ui.RecentCell (ChatAttachments.kt:209)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ImageBitmap imageBitmapRememberAttachImage = AttachSourcesKt.rememberAttachImage(new AttachImage.Picked(photo.getUri()), 256, composerStartRestartGroup, 48);
            Modifier modifierAspectRatio$default = AspectRatioKt.aspectRatio$default(TestTagKt.testTag(Modifier.INSTANCE, "recent-photo"), 1.0f, false, 2, null);
            RoundedCornerShape roundedCornerShape = CellShape;
            Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(modifierAspectRatio$default, roundedCornerShape), colors.getFill(), null, 2, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i2 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatAttachmentsKt.RecentCell$lambda$43$lambda$42(num, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM238backgroundbw27NRU$default, false, (Function1) objRememberedValue, 1, null);
            if (num != null) {
                composerStartRestartGroup.startReplaceGroup(1436800475);
                i3 = R.string.attach_deselect;
            } else {
                composerStartRestartGroup.startReplaceGroup(1436801945);
                i3 = R.string.attach_select;
            }
            String strStringResource = StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0);
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierSemantics$default, false, strStringResource, null, onClick, 5, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM271clickableXHw0xAI$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1215783508);
            if (imageBitmapRememberAttachImage == null) {
                composer2 = composerStartRestartGroup;
                r2 = 0;
            } else {
                r2 = 0;
                composer2 = composerStartRestartGroup;
                ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage, photo.getName(), boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composer2, CpioConstants.C_ISBLK, 232);
            }
            composer2.endReplaceGroup();
            Composer composer4 = composer2;
            composer4.startReplaceGroup(1215786744);
            if (num != null) {
                BoxKt.Box(BorderKt.m249borderxT4_qwU(BackgroundKt.m238backgroundbw27NRU$default(boxScopeInstance.matchParentSize(Modifier.INSTANCE), Color.m3841copywmQWz5c$default(colors.getAccent(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m6302constructorimpl((float) 2.5d), colors.getAccent(), roundedCornerShape), composer4, r2);
            }
            composer4.endReplaceGroup();
            Modifier modifierM249borderxT4_qwU = BorderKt.m249borderxT4_qwU(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(PaddingKt.m683padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6302constructorimpl(5)), Dp.m6302constructorimpl(22)), num != null ? colors.getAccent() : Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), Dp.m6302constructorimpl((float) 1.5d), num != null ? colors.getAccent() : Color.INSTANCE.m3879getWhite0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, r2);
            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer4, r2);
            CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer4, modifierM249borderxT4_qwU);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor2);
            } else {
                composer4.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer4);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            composer4.startReplaceGroup(-1421114009);
            if (num != null) {
                composer3 = composer4;
                TextKt.m2375Text4IGK_g(String.valueOf(num), (Modifier) null, colors.getOnAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, BadgeText, composer3, 0, 1572864, 65530);
            } else {
                composer3 = composer4;
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAttachmentsKt.RecentCell$lambda$47(photo, num, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecentCell$lambda$43$lambda$42(Integer num, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setSelected(semantics, num != null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0280  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:110:0x031f  */
    /* JADX WARN: Code duplicated, block: B:112:0x032d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0357  */
    /* JADX WARN: Code duplicated, block: B:117:0x035f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0362  */
    /* JADX WARN: Code duplicated, block: B:121:0x03de  */
    /* JADX WARN: Code duplicated, block: B:124:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:128:0x0413  */
    /* JADX WARN: Code duplicated, block: B:130:0x0421  */
    /* JADX WARN: Code duplicated, block: B:133:0x0447  */
    /* JADX WARN: Code duplicated, block: B:134:0x0460  */
    /* JADX WARN: Code duplicated, block: B:136:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:138:0x0576  */
    /* JADX WARN: Code duplicated, block: B:141:0x0582  */
    /* JADX WARN: Code duplicated, block: B:142:0x0586  */
    /* JADX WARN: Code duplicated, block: B:145:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:147:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:150:0x0649  */
    /* JADX WARN: Code duplicated, block: B:153:0x0655  */
    /* JADX WARN: Code duplicated, block: B:154:0x0659  */
    /* JADX WARN: Code duplicated, block: B:157:0x067e  */
    /* JADX WARN: Code duplicated, block: B:159:0x068c  */
    /* JADX WARN: Code duplicated, block: B:163:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:164:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:167:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:169:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:172:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:174:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:177:0x0848  */
    /* JADX WARN: Code duplicated, block: B:180:0x0854  */
    /* JADX WARN: Code duplicated, block: B:181:0x0858  */
    /* JADX WARN: Code duplicated, block: B:184:0x087d  */
    /* JADX WARN: Code duplicated, block: B:186:0x088b  */
    /* JADX WARN: Code duplicated, block: B:190:0x0928  */
    /* JADX WARN: Code duplicated, block: B:194:0x0933  */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:66:0x0192  */
    /* JADX WARN: Code duplicated, block: B:69:0x019e  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x0208  */
    /* JADX WARN: Code duplicated, block: B:81:0x0219 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x0221  */
    /* JADX WARN: Code duplicated, block: B:86:0x022a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0231  */
    /* JADX WARN: Code duplicated, block: B:90:0x023d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0240  */
    /* JADX WARN: Code duplicated, block: B:94:0x025b  */
    /* JADX WARN: Code duplicated, block: B:95:0x025d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0278  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void PendingTray(final List<PendingAttachment> items, final Function1<? super String, Unit> onRemove, Modifier modifier, Function1<? super PendingAttachment, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function1<? super PendingAttachment, Unit> function2;
        int i5;
        Modifier modifier3;
        Function1<? super PendingAttachment, Unit> function3;
        MikaColors colors;
        Context context;
        Object objRememberedValue;
        CoroutineScope coroutineScope;
        float f;
        String str;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        float f2;
        Modifier modifier4;
        String str2;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Modifier modifier5;
        final Function1<? super PendingAttachment, Unit> function4;
        String workspaceConversationId;
        AttachImage.Sent sent;
        int iM5597getButtono7Vup1c;
        int i6;
        boolean z;
        boolean zChanged;
        Object objRememberedValue2;
        Modifier modifierM271clickableXHw0xAI$default;
        String str3;
        CoroutineScope coroutineScope2;
        int currentCompositeKeyHash2;
        Context context2;
        Function0<ComposeUiNode> constructor2;
        float f3;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        String str4;
        int currentCompositeKeyHash3;
        Function0<ComposeUiNode> constructor3;
        Composer composerM3335constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        int currentCompositeKeyHash4;
        Function0<ComposeUiNode> constructor4;
        Composer composerM3335constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        String str5;
        String str6;
        int i7;
        boolean z2;
        boolean zChanged2;
        Object objRememberedValue3;
        boolean zChanged3;
        Object objRememberedValue4;
        int currentCompositeKeyHash5;
        Function0<ComposeUiNode> constructor5;
        Composer composerM3335constructorimpl5;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5;
        AttachImage.Picked picked;
        ImageBitmap imageBitmapRememberAttachImage;
        int currentCompositeKeyHash6;
        Function0<ComposeUiNode> constructor6;
        Composer composerM3335constructorimpl6;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6;
        BoxScopeInstance boxScopeInstance;
        String str7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onRemove, "onRemove");
        Composer composerStartRestartGroup = composer.startRestartGroup(228778755);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(items) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onRemove) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function2 = function1;
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i4 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(228778755, i3, -1, "com.wangzan101.mika.chat.ui.PendingTray (ChatAttachments.kt:239)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    f = 10;
                    float f4 = 8;
                    Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(ScrollKt.horizontalScroll$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), "attach-tray"), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f4), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f4));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                    str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR0);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    f2 = f4;
                    modifier4 = modifier3;
                    str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1997602221);
                    for (final PendingAttachment pendingAttachment : items) {
                        workspaceConversationId = pendingAttachment.getWorkspaceConversationId();
                        String workspacePath = pendingAttachment.getWorkspacePath();
                        if (workspaceConversationId != null || workspacePath == null) {
                            sent = null;
                        } else {
                            sent = new AttachImage.Sent(workspaceConversationId, workspacePath);
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        if (pendingAttachment.getPhoto()) {
                            iM5597getButtono7Vup1c = Role.INSTANCE.m5600getImageo7Vup1c();
                        } else {
                            iM5597getButtono7Vup1c = Role.INSTANCE.m5597getButtono7Vup1c();
                        }
                        if (pendingAttachment.getPhoto()) {
                            i6 = R.string.attach_view_large;
                        } else {
                            i6 = R.string.chat_open;
                        }
                        String strStringResource = StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0);
                        Modifier.Companion companion2 = companion;
                        Role roleM5590boximpl = Role.m5590boximpl(iM5597getButtono7Vup1c);
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        if ((i3 & 7168) == 2048) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zChanged = z | composerStartRestartGroup.changed(pendingAttachment) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(sent) | composerStartRestartGroup.changedInstance(context);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            final Function1<? super PendingAttachment, Unit> function5 = function3;
                            final CoroutineScope coroutineScope3 = coroutineScope;
                            final AttachImage.Sent sent2 = sent;
                            final Context context3 = context;
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function5, pendingAttachment, coroutineScope3, sent2, context3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion2, false, strStringResource, roleM5590boximpl, (Function0) objRememberedValue2, 1, null);
                        str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        coroutineScope2 = coroutineScope;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
                        context2 = context;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        f3 = f;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        str4 = "C73@3429L9:Box.kt#2w3rfo";
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        if (pendingAttachment.getPhoto()) {
                            composerStartRestartGroup.startReplaceGroup(-43513915);
                            if (sent != null) {
                                picked = sent;
                            } else {
                                picked = new AttachImage.Picked(pendingAttachment.getUri());
                            }
                            imageBitmapRememberAttachImage = AttachSourcesKt.rememberAttachImage(picked, 180, composerStartRestartGroup, 48);
                            Modifier modifierThen = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-photo"), Dp.m6302constructorimpl(58)), ChipShape), colors.getFill(), null, 2, null).then(modifierM271clickableXHw0xAI$default);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                            currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
                            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor6);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM3335constructorimpl6 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            boxScopeInstance = BoxScopeInstance.INSTANCE;
                            composerStartRestartGroup.startReplaceGroup(899822125);
                            if (imageBitmapRememberAttachImage == null) {
                                str7 = str2;
                                i7 = 6;
                            } else {
                                i7 = 6;
                                str7 = str2;
                                ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage, pendingAttachment.getName(), boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                                Unit unit = Unit.INSTANCE;
                                Unit unit2 = Unit.INSTANCE;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                            str6 = str;
                            str5 = str7;
                        } else {
                            str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                            String str8 = str;
                            String str9 = str2;
                            str4 = "C73@3429L9:Box.kt#2w3rfo";
                            pendingAttachment = pendingAttachment;
                            coroutineScope2 = coroutineScope2;
                            f3 = f3;
                            context2 = context2;
                            f2 = f2;
                            modifier4 = modifier4;
                            composerStartRestartGroup.startReplaceGroup(-43106544);
                            Modifier modifierM735widthInVpY3zN4$default = SizeKt.m735widthInVpY3zN4$default(SizeKt.m714height3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-file"), Dp.m6302constructorimpl(58)), 0.0f, Dp.m6302constructorimpl(200), 1, null);
                            RoundedCornerShape roundedCornerShape = ChipShape;
                            Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(ClipKt.clip(SurfacesKt.cardSurface(modifierM735widthInVpY3zN4$default, colors, roundedCornerShape), roundedCornerShape).then(modifierM271clickableXHw0xAI$default), Dp.m6302constructorimpl(f3), 0.0f, 2, null);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str8);
                            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str9);
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            TypeBadge(pendingAttachment.getName(), SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(28), Dp.m6302constructorimpl(34)), true, composerStartRestartGroup, 432);
                            Modifier modifierM735widthInVpY3zN4$default2 = SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(130), 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str8);
                            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM735widthInVpY3zN4$default2);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str9);
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor4);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            composerM3335constructorimpl4 = Updater.m3335constructorimpl(composerStartRestartGroup);
                            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            str5 = str9;
                            str6 = str8;
                            i7 = 6;
                            TextKt.m2375Text4IGK_g(pendingAttachment.getName(), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipName, composerStartRestartGroup, 0, 1575984, 55290);
                            TextKt.m2375Text4IGK_g(ChatViewModel.INSTANCE.sizeLabel(pendingAttachment.getSize()), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipMeta, composerStartRestartGroup, 0, 1575936, 57338);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(OffsetKt.m643offsetVpY3zN4(boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6302constructorimpl(i7), Dp.m6302constructorimpl(-6)), Dp.m6302constructorimpl(20)), RoundedCornerShapeKt.getCircleShape()), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                        int iM5597getButtono7Vup1c2 = Role.INSTANCE.m5597getButtono7Vup1c();
                        String strRemove = AttachCopy.INSTANCE.remove(pendingAttachment.getName());
                        Role roleM5590boximpl2 = Role.m5590boximpl(iM5597getButtono7Vup1c2);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        if ((i3 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zChanged2 = composerStartRestartGroup.changed(pendingAttachment) | z2;
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierM271clickableXHw0xAI$default2 = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default, false, strRemove, roleM5590boximpl2, (Function0) objRememberedValue3, 1, null);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged3 = composerStartRestartGroup.changed(pendingAttachment);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default2, false, (Function1) objRememberedValue4, 1, null);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, str3);
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        String str10 = str6;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str10);
                        currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default);
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        String str11 = str5;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str11);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor5);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl5 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                            composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                            composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, str4);
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), Color.INSTANCE.m3879getWhite0d7_KjU(), composerStartRestartGroup, 3510, 0);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        str2 = str11;
                        str = str10;
                        f2 = f2;
                        coroutineScope = coroutineScope2;
                        context = context2;
                        f = f3;
                        modifier4 = modifier4;
                    }
                    modifier5 = modifier4;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function4 = function3;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier5 = modifier2;
                    function4 = function2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier6 = modifier5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatAttachmentsKt.PendingTray$lambda$61(items, onRemove, modifier6, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function2 = function1;
            if ((i3 & 1171) == 1170) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(228778755, i3, -1, "com.wangzan101.mika.chat.ui.PendingTray (ChatAttachments.kt:239)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller2;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                f = 10;
                float f5 = 8;
                Modifier modifierM686paddingqDBjuR1 = PaddingKt.m686paddingqDBjuR0(ScrollKt.horizontalScroll$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), "attach-tray"), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f5), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f5));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR1);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                f2 = f5;
                modifier4 = modifier3;
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1997602221);
                while (r32.hasNext()) {
                    workspaceConversationId = pendingAttachment.getWorkspaceConversationId();
                    String workspacePath2 = pendingAttachment.getWorkspacePath();
                    if (workspaceConversationId != null) {
                        sent = null;
                    } else {
                        sent = null;
                    }
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    if (pendingAttachment.getPhoto()) {
                        iM5597getButtono7Vup1c = Role.INSTANCE.m5600getImageo7Vup1c();
                    } else {
                        iM5597getButtono7Vup1c = Role.INSTANCE.m5597getButtono7Vup1c();
                    }
                    if (pendingAttachment.getPhoto()) {
                        i6 = R.string.attach_view_large;
                    } else {
                        i6 = R.string.chat_open;
                    }
                    String strStringResource2 = StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0);
                    Modifier.Companion companion5 = companion4;
                    Role roleM5590boximpl3 = Role.m5590boximpl(iM5597getButtono7Vup1c);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((i3 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zChanged = z | composerStartRestartGroup.changed(pendingAttachment) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(sent) | composerStartRestartGroup.changedInstance(context);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final Function1 function6 = function3;
                        final CoroutineScope coroutineScope4 = coroutineScope;
                        final AttachImage.Sent sent3 = sent;
                        final Context context4 = context;
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function6, pendingAttachment, coroutineScope4, sent3, context4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        final Function1 function7 = function3;
                        final CoroutineScope coroutineScope5 = coroutineScope;
                        final AttachImage.Sent sent4 = sent;
                        final Context context5 = context;
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function7, pendingAttachment, coroutineScope5, sent4, context5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion5, false, strStringResource2, roleM5590boximpl3, (Function0) objRememberedValue2, 1, null);
                    str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    coroutineScope2 = coroutineScope;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion6);
                    context2 = context;
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    f3 = f;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    str4 = "C73@3429L9:Box.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    if (pendingAttachment.getPhoto()) {
                        composerStartRestartGroup.startReplaceGroup(-43513915);
                        if (sent != null) {
                            picked = sent;
                        } else {
                            picked = new AttachImage.Picked(pendingAttachment.getUri());
                        }
                        imageBitmapRememberAttachImage = AttachSourcesKt.rememberAttachImage(picked, 180, composerStartRestartGroup, 48);
                        Modifier modifierThen2 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-photo"), Dp.m6302constructorimpl(58)), ChipShape), colors.getFill(), null, 2, null).then(modifierM271clickableXHw0xAI$default);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                        currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen2);
                        constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor6);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl6 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl6.getInserting()) {
                            composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                        } else {
                            composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(899822125);
                        if (imageBitmapRememberAttachImage == null) {
                            str7 = str2;
                            i7 = 6;
                        } else {
                            i7 = 6;
                            str7 = str2;
                            ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage, pendingAttachment.getName(), boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                            Unit unit3 = Unit.INSTANCE;
                            Unit unit4 = Unit.INSTANCE;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        str6 = str;
                        str5 = str7;
                    } else {
                        str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                        String str12 = str;
                        String str13 = str2;
                        str4 = "C73@3429L9:Box.kt#2w3rfo";
                        pendingAttachment = pendingAttachment;
                        coroutineScope2 = coroutineScope2;
                        f3 = f3;
                        context2 = context2;
                        f2 = f2;
                        modifier4 = modifier4;
                        composerStartRestartGroup.startReplaceGroup(-43106544);
                        Modifier modifierM735widthInVpY3zN4$default3 = SizeKt.m735widthInVpY3zN4$default(SizeKt.m714height3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-file"), Dp.m6302constructorimpl(58)), 0.0f, Dp.m6302constructorimpl(200), 1, null);
                        RoundedCornerShape roundedCornerShape2 = ChipShape;
                        Modifier modifierM685paddingVpY3zN4$default2 = PaddingKt.m685paddingVpY3zN4$default(ClipKt.clip(SurfacesKt.cardSurface(modifierM735widthInVpY3zN4$default3, colors, roundedCornerShape2), roundedCornerShape2).then(modifierM271clickableXHw0xAI$default), Dp.m6302constructorimpl(f3), 0.0f, 2, null);
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_7 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_7, centerVertically2, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str12);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default2);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str13);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                        TypeBadge(pendingAttachment.getName(), SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(28), Dp.m6302constructorimpl(34)), true, composerStartRestartGroup, 432);
                        Modifier modifierM735widthInVpY3zN4$default4 = SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(130), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str12);
                        currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM735widthInVpY3zN4$default4);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str13);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor4);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl4 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl4.getInserting()) {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        } else {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        str5 = str13;
                        str6 = str12;
                        i7 = 6;
                        TextKt.m2375Text4IGK_g(pendingAttachment.getName(), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipName, composerStartRestartGroup, 0, 1575984, 55290);
                        TextKt.m2375Text4IGK_g(ChatViewModel.INSTANCE.sizeLabel(pendingAttachment.getSize()), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipMeta, composerStartRestartGroup, 0, 1575936, 57338);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    Modifier modifierM238backgroundbw27NRU$default2 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(OffsetKt.m643offsetVpY3zN4(boxScopeInstance4.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6302constructorimpl(i7), Dp.m6302constructorimpl(-6)), Dp.m6302constructorimpl(20)), RoundedCornerShapeKt.getCircleShape()), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                    int iM5597getButtono7Vup1c3 = Role.INSTANCE.m5597getButtono7Vup1c();
                    String strRemove2 = AttachCopy.INSTANCE.remove(pendingAttachment.getName());
                    Role roleM5590boximpl4 = Role.m5590boximpl(iM5597getButtono7Vup1c3);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged2 = composerStartRestartGroup.changed(pendingAttachment) | z2;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM271clickableXHw0xAI$default3 = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default2, false, strRemove2, roleM5590boximpl4, (Function0) objRememberedValue3, 1, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged3 = composerStartRestartGroup.changed(pendingAttachment);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default3, false, (Function1) objRememberedValue4, 1, null);
                    Alignment center2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, str3);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                    String str14 = str6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str14);
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default2);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    String str15 = str5;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str15);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor5);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl5 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl5.getInserting()) {
                        composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    } else {
                        composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, str4);
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), Color.INSTANCE.m3879getWhite0d7_KjU(), composerStartRestartGroup, 3510, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    str2 = str15;
                    str = str14;
                    f2 = f2;
                    coroutineScope = coroutineScope2;
                    context = context2;
                    f = f3;
                    modifier4 = modifier4;
                }
                modifier5 = modifier4;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function3;
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(228778755, i3, -1, "com.wangzan101.mika.chat.ui.PendingTray (ChatAttachments.kt:239)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller3;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                f = 10;
                float f6 = 8;
                Modifier modifierM686paddingqDBjuR2 = PaddingKt.m686paddingqDBjuR0(ScrollKt.horizontalScroll$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), "attach-tray"), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f6), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f6));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_8 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_8, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                f2 = f6;
                modifier4 = modifier3;
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1997602221);
                while (r32.hasNext()) {
                    workspaceConversationId = pendingAttachment.getWorkspaceConversationId();
                    String workspacePath3 = pendingAttachment.getWorkspacePath();
                    if (workspaceConversationId != null) {
                        sent = null;
                    } else {
                        sent = null;
                    }
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    if (pendingAttachment.getPhoto()) {
                        iM5597getButtono7Vup1c = Role.INSTANCE.m5600getImageo7Vup1c();
                    } else {
                        iM5597getButtono7Vup1c = Role.INSTANCE.m5597getButtono7Vup1c();
                    }
                    if (pendingAttachment.getPhoto()) {
                        i6 = R.string.attach_view_large;
                    } else {
                        i6 = R.string.chat_open;
                    }
                    String strStringResource3 = StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0);
                    Modifier.Companion companion8 = companion7;
                    Role roleM5590boximpl5 = Role.m5590boximpl(iM5597getButtono7Vup1c);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((i3 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zChanged = z | composerStartRestartGroup.changed(pendingAttachment) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(sent) | composerStartRestartGroup.changedInstance(context);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final Function1 function8 = function3;
                        final CoroutineScope coroutineScope6 = coroutineScope;
                        final AttachImage.Sent sent5 = sent;
                        final Context context6 = context;
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function8, pendingAttachment, coroutineScope6, sent5, context6);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        final Function1 function9 = function3;
                        final CoroutineScope coroutineScope7 = coroutineScope;
                        final AttachImage.Sent sent6 = sent;
                        final Context context7 = context;
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function9, pendingAttachment, coroutineScope7, sent6, context7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion8, false, strStringResource3, roleM5590boximpl5, (Function0) objRememberedValue2, 1, null);
                    str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    Modifier.Companion companion9 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    coroutineScope2 = coroutineScope;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion9);
                    context2 = context;
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    f3 = f;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                    str4 = "C73@3429L9:Box.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    if (pendingAttachment.getPhoto()) {
                        composerStartRestartGroup.startReplaceGroup(-43513915);
                        if (sent != null) {
                            picked = sent;
                        } else {
                            picked = new AttachImage.Picked(pendingAttachment.getUri());
                        }
                        imageBitmapRememberAttachImage = AttachSourcesKt.rememberAttachImage(picked, 180, composerStartRestartGroup, 48);
                        Modifier modifierThen3 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-photo"), Dp.m6302constructorimpl(58)), ChipShape), colors.getFill(), null, 2, null).then(modifierM271clickableXHw0xAI$default);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                        currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen3);
                        constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor6);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl6 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl6.getInserting()) {
                            composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                        } else {
                            composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(899822125);
                        if (imageBitmapRememberAttachImage == null) {
                            str7 = str2;
                            i7 = 6;
                        } else {
                            i7 = 6;
                            str7 = str2;
                            ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage, pendingAttachment.getName(), boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                            Unit unit5 = Unit.INSTANCE;
                            Unit unit6 = Unit.INSTANCE;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        str6 = str;
                        str5 = str7;
                    } else {
                        str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                        String str16 = str;
                        String str17 = str2;
                        str4 = "C73@3429L9:Box.kt#2w3rfo";
                        pendingAttachment = pendingAttachment;
                        coroutineScope2 = coroutineScope2;
                        f3 = f3;
                        context2 = context2;
                        f2 = f2;
                        modifier4 = modifier4;
                        composerStartRestartGroup.startReplaceGroup(-43106544);
                        Modifier modifierM735widthInVpY3zN4$default5 = SizeKt.m735widthInVpY3zN4$default(SizeKt.m714height3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-file"), Dp.m6302constructorimpl(58)), 0.0f, Dp.m6302constructorimpl(200), 1, null);
                        RoundedCornerShape roundedCornerShape3 = ChipShape;
                        Modifier modifierM685paddingVpY3zN4$default3 = PaddingKt.m685paddingVpY3zN4$default(ClipKt.clip(SurfacesKt.cardSurface(modifierM735widthInVpY3zN4$default5, colors, roundedCornerShape3), roundedCornerShape3).then(modifierM271clickableXHw0xAI$default), Dp.m6302constructorimpl(f3), 0.0f, 2, null);
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_9 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_9, centerVertically3, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str16);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default3);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str17);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                        TypeBadge(pendingAttachment.getName(), SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(28), Dp.m6302constructorimpl(34)), true, composerStartRestartGroup, 432);
                        Modifier modifierM735widthInVpY3zN4$default6 = SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(130), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str16);
                        currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM735widthInVpY3zN4$default6);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str17);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor4);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl4 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl4.getInserting()) {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        } else {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        str5 = str17;
                        str6 = str16;
                        i7 = 6;
                        TextKt.m2375Text4IGK_g(pendingAttachment.getName(), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipName, composerStartRestartGroup, 0, 1575984, 55290);
                        TextKt.m2375Text4IGK_g(ChatViewModel.INSTANCE.sizeLabel(pendingAttachment.getSize()), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipMeta, composerStartRestartGroup, 0, 1575936, 57338);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    Modifier modifierM238backgroundbw27NRU$default3 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(OffsetKt.m643offsetVpY3zN4(boxScopeInstance6.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6302constructorimpl(i7), Dp.m6302constructorimpl(-6)), Dp.m6302constructorimpl(20)), RoundedCornerShapeKt.getCircleShape()), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                    int iM5597getButtono7Vup1c4 = Role.INSTANCE.m5597getButtono7Vup1c();
                    String strRemove3 = AttachCopy.INSTANCE.remove(pendingAttachment.getName());
                    Role roleM5590boximpl6 = Role.m5590boximpl(iM5597getButtono7Vup1c4);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged2 = composerStartRestartGroup.changed(pendingAttachment) | z2;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM271clickableXHw0xAI$default4 = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default3, false, strRemove3, roleM5590boximpl6, (Function0) objRememberedValue3, 1, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged3 = composerStartRestartGroup.changed(pendingAttachment);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierSemantics$default3 = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default4, false, (Function1) objRememberedValue4, 1, null);
                    Alignment center3 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, str3);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                    String str18 = str6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str18);
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default3);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    String str19 = str5;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str19);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor5);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl5 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl5.getInserting()) {
                        composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    } else {
                        composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, str4);
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), Color.INSTANCE.m3879getWhite0d7_KjU(), composerStartRestartGroup, 3510, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    str2 = str19;
                    str = str18;
                    f2 = f2;
                    coroutineScope = coroutineScope2;
                    context = context2;
                    f = f3;
                    modifier4 = modifier4;
                }
                modifier5 = modifier4;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier7 = modifier5;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatAttachmentsKt.PendingTray$lambda$61(items, onRemove, modifier7, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function2 = function1;
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) == 1170) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(228778755, i3, -1, "com.wangzan101.mika.chat.ui.PendingTray (ChatAttachments.kt:239)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localContext4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller4);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller4;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                f = 10;
                float f7 = 8;
                Modifier modifierM686paddingqDBjuR3 = PaddingKt.m686paddingqDBjuR0(ScrollKt.horizontalScroll$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), "attach-tray"), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f7), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f7));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_10 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_10, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                f2 = f7;
                modifier4 = modifier3;
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1997602221);
                while (r32.hasNext()) {
                    workspaceConversationId = pendingAttachment.getWorkspaceConversationId();
                    String workspacePath4 = pendingAttachment.getWorkspacePath();
                    if (workspaceConversationId != null) {
                        sent = null;
                    } else {
                        sent = null;
                    }
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    if (pendingAttachment.getPhoto()) {
                        iM5597getButtono7Vup1c = Role.INSTANCE.m5600getImageo7Vup1c();
                    } else {
                        iM5597getButtono7Vup1c = Role.INSTANCE.m5597getButtono7Vup1c();
                    }
                    if (pendingAttachment.getPhoto()) {
                        i6 = R.string.attach_view_large;
                    } else {
                        i6 = R.string.chat_open;
                    }
                    String strStringResource4 = StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0);
                    Modifier.Companion companion11 = companion10;
                    Role roleM5590boximpl7 = Role.m5590boximpl(iM5597getButtono7Vup1c);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((i3 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zChanged = z | composerStartRestartGroup.changed(pendingAttachment) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(sent) | composerStartRestartGroup.changedInstance(context);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final Function1 function10 = function3;
                        final CoroutineScope coroutineScope8 = coroutineScope;
                        final AttachImage.Sent sent7 = sent;
                        final Context context8 = context;
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function10, pendingAttachment, coroutineScope8, sent7, context8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        final Function1 function11 = function3;
                        final CoroutineScope coroutineScope9 = coroutineScope;
                        final AttachImage.Sent sent8 = sent;
                        final Context context9 = context;
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function11, pendingAttachment, coroutineScope9, sent8, context9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion11, false, strStringResource4, roleM5590boximpl7, (Function0) objRememberedValue2, 1, null);
                    str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    Modifier.Companion companion12 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    coroutineScope2 = coroutineScope;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion12);
                    context2 = context;
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    f3 = f;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                    str4 = "C73@3429L9:Box.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    if (pendingAttachment.getPhoto()) {
                        composerStartRestartGroup.startReplaceGroup(-43513915);
                        if (sent != null) {
                            picked = sent;
                        } else {
                            picked = new AttachImage.Picked(pendingAttachment.getUri());
                        }
                        imageBitmapRememberAttachImage = AttachSourcesKt.rememberAttachImage(picked, 180, composerStartRestartGroup, 48);
                        Modifier modifierThen4 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-photo"), Dp.m6302constructorimpl(58)), ChipShape), colors.getFill(), null, 2, null).then(modifierM271clickableXHw0xAI$default);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                        currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen4);
                        constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor6);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl6 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl6.getInserting()) {
                            composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                        } else {
                            composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(899822125);
                        if (imageBitmapRememberAttachImage == null) {
                            str7 = str2;
                            i7 = 6;
                        } else {
                            i7 = 6;
                            str7 = str2;
                            ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage, pendingAttachment.getName(), boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                            Unit unit7 = Unit.INSTANCE;
                            Unit unit8 = Unit.INSTANCE;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        str6 = str;
                        str5 = str7;
                    } else {
                        str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                        String str110 = str;
                        String str111 = str2;
                        str4 = "C73@3429L9:Box.kt#2w3rfo";
                        pendingAttachment = pendingAttachment;
                        coroutineScope2 = coroutineScope2;
                        f3 = f3;
                        context2 = context2;
                        f2 = f2;
                        modifier4 = modifier4;
                        composerStartRestartGroup.startReplaceGroup(-43106544);
                        Modifier modifierM735widthInVpY3zN4$default7 = SizeKt.m735widthInVpY3zN4$default(SizeKt.m714height3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-file"), Dp.m6302constructorimpl(58)), 0.0f, Dp.m6302constructorimpl(200), 1, null);
                        RoundedCornerShape roundedCornerShape4 = ChipShape;
                        Modifier modifierM685paddingVpY3zN4$default4 = PaddingKt.m685paddingVpY3zN4$default(ClipKt.clip(SurfacesKt.cardSurface(modifierM735widthInVpY3zN4$default7, colors, roundedCornerShape4), roundedCornerShape4).then(modifierM271clickableXHw0xAI$default), Dp.m6302constructorimpl(f3), 0.0f, 2, null);
                        Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_11 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_11, centerVertically4, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str110);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str111);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                        TypeBadge(pendingAttachment.getName(), SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(28), Dp.m6302constructorimpl(34)), true, composerStartRestartGroup, 432);
                        Modifier modifierM735widthInVpY3zN4$default8 = SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(130), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str110);
                        currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM735widthInVpY3zN4$default8);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str111);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor4);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl4 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl4.getInserting()) {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        } else {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                        str5 = str111;
                        str6 = str110;
                        i7 = 6;
                        TextKt.m2375Text4IGK_g(pendingAttachment.getName(), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipName, composerStartRestartGroup, 0, 1575984, 55290);
                        TextKt.m2375Text4IGK_g(ChatViewModel.INSTANCE.sizeLabel(pendingAttachment.getSize()), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipMeta, composerStartRestartGroup, 0, 1575936, 57338);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    Modifier modifierM238backgroundbw27NRU$default4 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(OffsetKt.m643offsetVpY3zN4(boxScopeInstance8.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6302constructorimpl(i7), Dp.m6302constructorimpl(-6)), Dp.m6302constructorimpl(20)), RoundedCornerShapeKt.getCircleShape()), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                    int iM5597getButtono7Vup1c5 = Role.INSTANCE.m5597getButtono7Vup1c();
                    String strRemove4 = AttachCopy.INSTANCE.remove(pendingAttachment.getName());
                    Role roleM5590boximpl8 = Role.m5590boximpl(iM5597getButtono7Vup1c5);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged2 = composerStartRestartGroup.changed(pendingAttachment) | z2;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM271clickableXHw0xAI$default5 = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default4, false, strRemove4, roleM5590boximpl8, (Function0) objRememberedValue3, 1, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged3 = composerStartRestartGroup.changed(pendingAttachment);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierSemantics$default4 = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default5, false, (Function1) objRememberedValue4, 1, null);
                    Alignment center4 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, str3);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
                    String str112 = str6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str112);
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default4);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    String str113 = str5;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str113);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor5);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl5 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl5.getInserting()) {
                        composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    } else {
                        composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, str4);
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), Color.INSTANCE.m3879getWhite0d7_KjU(), composerStartRestartGroup, 3510, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    str2 = str113;
                    str = str112;
                    f2 = f2;
                    coroutineScope = coroutineScope2;
                    context = context2;
                    f = f3;
                    modifier4 = modifier4;
                }
                modifier5 = modifier4;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function3;
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(228778755, i3, -1, "com.wangzan101.mika.chat.ui.PendingTray (ChatAttachments.kt:239)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ProvidableCompositionLocal<Context> localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localContext5);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume5;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller5);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller5;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                f = 10;
                float f8 = 8;
                Modifier modifierM686paddingqDBjuR4 = PaddingKt.m686paddingqDBjuR0(ScrollKt.horizontalScroll$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), "attach-tray"), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f8), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f8));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_12 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_12, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                f2 = f8;
                modifier4 = modifier3;
                str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1997602221);
                while (r32.hasNext()) {
                    workspaceConversationId = pendingAttachment.getWorkspaceConversationId();
                    String workspacePath5 = pendingAttachment.getWorkspacePath();
                    if (workspaceConversationId != null) {
                        sent = null;
                    } else {
                        sent = null;
                    }
                    Modifier.Companion companion13 = Modifier.INSTANCE;
                    if (pendingAttachment.getPhoto()) {
                        iM5597getButtono7Vup1c = Role.INSTANCE.m5600getImageo7Vup1c();
                    } else {
                        iM5597getButtono7Vup1c = Role.INSTANCE.m5597getButtono7Vup1c();
                    }
                    if (pendingAttachment.getPhoto()) {
                        i6 = R.string.attach_view_large;
                    } else {
                        i6 = R.string.chat_open;
                    }
                    String strStringResource5 = StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0);
                    Modifier.Companion companion14 = companion13;
                    Role roleM5590boximpl9 = Role.m5590boximpl(iM5597getButtono7Vup1c);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    if ((i3 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zChanged = z | composerStartRestartGroup.changed(pendingAttachment) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(sent) | composerStartRestartGroup.changedInstance(context);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final Function1 function12 = function3;
                        final CoroutineScope coroutineScope10 = coroutineScope;
                        final AttachImage.Sent sent9 = sent;
                        final Context context10 = context;
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function12, pendingAttachment, coroutineScope10, sent9, context10);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        final Function1 function13 = function3;
                        final CoroutineScope coroutineScope11 = coroutineScope;
                        final AttachImage.Sent sent10 = sent;
                        final Context context11 = context;
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function13, pendingAttachment, coroutineScope11, sent10, context11);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion14, false, strStringResource5, roleM5590boximpl9, (Function0) objRememberedValue2, 1, null);
                    str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    Modifier.Companion companion15 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    coroutineScope2 = coroutineScope;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion15);
                    context2 = context;
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    f3 = f;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl2.getInserting()) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                    str4 = "C73@3429L9:Box.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                    if (pendingAttachment.getPhoto()) {
                        composerStartRestartGroup.startReplaceGroup(-43513915);
                        if (sent != null) {
                            picked = sent;
                        } else {
                            picked = new AttachImage.Picked(pendingAttachment.getUri());
                        }
                        imageBitmapRememberAttachImage = AttachSourcesKt.rememberAttachImage(picked, 180, composerStartRestartGroup, 48);
                        Modifier modifierThen5 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-photo"), Dp.m6302constructorimpl(58)), ChipShape), colors.getFill(), null, 2, null).then(modifierM271clickableXHw0xAI$default);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                        currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen5);
                        constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor6);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl6 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl6.getInserting()) {
                            composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                        } else {
                            composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                            composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceGroup(899822125);
                        if (imageBitmapRememberAttachImage == null) {
                            str7 = str2;
                            i7 = 6;
                        } else {
                            i7 = 6;
                            str7 = str2;
                            ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage, pendingAttachment.getName(), boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                            Unit unit9 = Unit.INSTANCE;
                            Unit unit10 = Unit.INSTANCE;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                        str6 = str;
                        str5 = str7;
                    } else {
                        str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                        String str114 = str;
                        String str115 = str2;
                        str4 = "C73@3429L9:Box.kt#2w3rfo";
                        pendingAttachment = pendingAttachment;
                        coroutineScope2 = coroutineScope2;
                        f3 = f3;
                        context2 = context2;
                        f2 = f2;
                        modifier4 = modifier4;
                        composerStartRestartGroup.startReplaceGroup(-43106544);
                        Modifier modifierM735widthInVpY3zN4$default9 = SizeKt.m735widthInVpY3zN4$default(SizeKt.m714height3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-file"), Dp.m6302constructorimpl(58)), 0.0f, Dp.m6302constructorimpl(200), 1, null);
                        RoundedCornerShape roundedCornerShape5 = ChipShape;
                        Modifier modifierM685paddingVpY3zN4$default5 = PaddingKt.m685paddingVpY3zN4$default(ClipKt.clip(SurfacesKt.cardSurface(modifierM735widthInVpY3zN4$default9, colors, roundedCornerShape5), roundedCornerShape5).then(modifierM271clickableXHw0xAI$default), Dp.m6302constructorimpl(f3), 0.0f, 2, null);
                        Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_13 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_13, centerVertically5, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str114);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default5);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str115);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl3.getInserting()) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        } else {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                        TypeBadge(pendingAttachment.getName(), SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(28), Dp.m6302constructorimpl(34)), true, composerStartRestartGroup, 432);
                        Modifier modifierM735widthInVpY3zN4$default10 = SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(130), 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str114);
                        currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM735widthInVpY3zN4$default10);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str115);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor4);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM3335constructorimpl4 = Updater.m3335constructorimpl(composerStartRestartGroup);
                        Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl4.getInserting()) {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        } else {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                        str5 = str115;
                        str6 = str114;
                        i7 = 6;
                        TextKt.m2375Text4IGK_g(pendingAttachment.getName(), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipName, composerStartRestartGroup, 0, 1575984, 55290);
                        TextKt.m2375Text4IGK_g(ChatViewModel.INSTANCE.sizeLabel(pendingAttachment.getSize()), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipMeta, composerStartRestartGroup, 0, 1575936, 57338);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    Modifier modifierM238backgroundbw27NRU$default5 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(OffsetKt.m643offsetVpY3zN4(boxScopeInstance10.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6302constructorimpl(i7), Dp.m6302constructorimpl(-6)), Dp.m6302constructorimpl(20)), RoundedCornerShapeKt.getCircleShape()), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                    int iM5597getButtono7Vup1c6 = Role.INSTANCE.m5597getButtono7Vup1c();
                    String strRemove5 = AttachCopy.INSTANCE.remove(pendingAttachment.getName());
                    Role roleM5590boximpl10 = Role.m5590boximpl(iM5597getButtono7Vup1c6);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged2 = composerStartRestartGroup.changed(pendingAttachment) | z2;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM271clickableXHw0xAI$default6 = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default5, false, strRemove5, roleM5590boximpl10, (Function0) objRememberedValue3, 1, null);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged3 = composerStartRestartGroup.changed(pendingAttachment);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierSemantics$default5 = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default6, false, (Function1) objRememberedValue4, 1, null);
                    Alignment center5 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, str3);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
                    String str116 = str6;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str116);
                    currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default5);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    String str117 = str5;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str117);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor5);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl5 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl5.getInserting()) {
                        composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    } else {
                        composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                        composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, str4);
                    BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                    IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), Color.INSTANCE.m3879getWhite0d7_KjU(), composerStartRestartGroup, 3510, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    str2 = str117;
                    str = str116;
                    f2 = f2;
                    coroutineScope = coroutineScope2;
                    context = context2;
                    f = f3;
                    modifier4 = modifier4;
                }
                modifier5 = modifier4;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier8 = modifier5;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatAttachmentsKt.PendingTray$lambda$61(items, onRemove, modifier8, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function2 = function1;
        if ((i3 & 1171) == 1170) {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i4 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(228778755, i3, -1, "com.wangzan101.mika.chat.ui.PendingTray (ChatAttachments.kt:239)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Context> localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume6 = composerStartRestartGroup.consume(localContext6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller6);
                objRememberedValue = compositionScopedCoroutineScopeCanceller6;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            f = 10;
            float f9 = 8;
            Modifier modifierM686paddingqDBjuR5 = PaddingKt.m686paddingqDBjuR0(ScrollKt.horizontalScroll$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), "attach-tray"), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f9), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f9));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_14 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_14, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR5);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            f2 = f9;
            modifier4 = modifier3;
            str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1997602221);
            while (r32.hasNext()) {
                workspaceConversationId = pendingAttachment.getWorkspaceConversationId();
                String workspacePath6 = pendingAttachment.getWorkspacePath();
                if (workspaceConversationId != null) {
                    sent = null;
                } else {
                    sent = null;
                }
                Modifier.Companion companion16 = Modifier.INSTANCE;
                if (pendingAttachment.getPhoto()) {
                    iM5597getButtono7Vup1c = Role.INSTANCE.m5600getImageo7Vup1c();
                } else {
                    iM5597getButtono7Vup1c = Role.INSTANCE.m5597getButtono7Vup1c();
                }
                if (pendingAttachment.getPhoto()) {
                    i6 = R.string.attach_view_large;
                } else {
                    i6 = R.string.chat_open;
                }
                String strStringResource6 = StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0);
                Modifier.Companion companion17 = companion16;
                Role roleM5590boximpl11 = Role.m5590boximpl(iM5597getButtono7Vup1c);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((i3 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                zChanged = z | composerStartRestartGroup.changed(pendingAttachment) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(sent) | composerStartRestartGroup.changedInstance(context);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final Function1 function14 = function3;
                    final CoroutineScope coroutineScope12 = coroutineScope;
                    final AttachImage.Sent sent11 = sent;
                    final Context context12 = context;
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function14, pendingAttachment, coroutineScope12, sent11, context12);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    final Function1 function15 = function3;
                    final CoroutineScope coroutineScope13 = coroutineScope;
                    final AttachImage.Sent sent12 = sent;
                    final Context context13 = context;
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function15, pendingAttachment, coroutineScope13, sent12, context13);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion17, false, strStringResource6, roleM5590boximpl11, (Function0) objRememberedValue2, 1, null);
                str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                Modifier.Companion companion18 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                coroutineScope2 = coroutineScope;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion18);
                context2 = context;
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                f3 = f;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                str4 = "C73@3429L9:Box.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                if (pendingAttachment.getPhoto()) {
                    composerStartRestartGroup.startReplaceGroup(-43513915);
                    if (sent != null) {
                        picked = sent;
                    } else {
                        picked = new AttachImage.Picked(pendingAttachment.getUri());
                    }
                    imageBitmapRememberAttachImage = AttachSourcesKt.rememberAttachImage(picked, 180, composerStartRestartGroup, 48);
                    Modifier modifierThen6 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-photo"), Dp.m6302constructorimpl(58)), ChipShape), colors.getFill(), null, 2, null).then(modifierM271clickableXHw0xAI$default);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy17 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen6);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor6);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl6 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl6.getInserting()) {
                        composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                        composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                    } else {
                        composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                        composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(899822125);
                    if (imageBitmapRememberAttachImage == null) {
                        str7 = str2;
                        i7 = 6;
                    } else {
                        i7 = 6;
                        str7 = str2;
                        ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage, pendingAttachment.getName(), boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                        Unit unit11 = Unit.INSTANCE;
                        Unit unit12 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    str6 = str;
                    str5 = str7;
                } else {
                    str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                    String str118 = str;
                    String str119 = str2;
                    str4 = "C73@3429L9:Box.kt#2w3rfo";
                    pendingAttachment = pendingAttachment;
                    coroutineScope2 = coroutineScope2;
                    f3 = f3;
                    context2 = context2;
                    f2 = f2;
                    modifier4 = modifier4;
                    composerStartRestartGroup.startReplaceGroup(-43106544);
                    Modifier modifierM735widthInVpY3zN4$default11 = SizeKt.m735widthInVpY3zN4$default(SizeKt.m714height3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-file"), Dp.m6302constructorimpl(58)), 0.0f, Dp.m6302constructorimpl(200), 1, null);
                    RoundedCornerShape roundedCornerShape6 = ChipShape;
                    Modifier modifierM685paddingVpY3zN4$default6 = PaddingKt.m685paddingVpY3zN4$default(ClipKt.clip(SurfacesKt.cardSurface(modifierM735widthInVpY3zN4$default11, colors, roundedCornerShape6), roundedCornerShape6).then(modifierM271clickableXHw0xAI$default), Dp.m6302constructorimpl(f3), 0.0f, 2, null);
                    Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_15 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_15, centerVertically6, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str118);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default6);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str119);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                    TypeBadge(pendingAttachment.getName(), SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(28), Dp.m6302constructorimpl(34)), true, composerStartRestartGroup, 432);
                    Modifier modifierM735widthInVpY3zN4$default12 = SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(130), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str118);
                    currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM735widthInVpY3zN4$default12);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str119);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor4);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl4 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl4.getInserting()) {
                        composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    } else {
                        composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                    str5 = str119;
                    str6 = str118;
                    i7 = 6;
                    TextKt.m2375Text4IGK_g(pendingAttachment.getName(), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipName, composerStartRestartGroup, 0, 1575984, 55290);
                    TextKt.m2375Text4IGK_g(ChatViewModel.INSTANCE.sizeLabel(pendingAttachment.getSize()), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipMeta, composerStartRestartGroup, 0, 1575936, 57338);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                }
                Modifier modifierM238backgroundbw27NRU$default6 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(OffsetKt.m643offsetVpY3zN4(boxScopeInstance12.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6302constructorimpl(i7), Dp.m6302constructorimpl(-6)), Dp.m6302constructorimpl(20)), RoundedCornerShapeKt.getCircleShape()), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                int iM5597getButtono7Vup1c7 = Role.INSTANCE.m5597getButtono7Vup1c();
                String strRemove6 = AttachCopy.INSTANCE.remove(pendingAttachment.getName());
                Role roleM5590boximpl12 = Role.m5590boximpl(iM5597getButtono7Vup1c7);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged2 = composerStartRestartGroup.changed(pendingAttachment) | z2;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM271clickableXHw0xAI$default7 = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default6, false, strRemove6, roleM5590boximpl12, (Function0) objRememberedValue3, 1, null);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged3 = composerStartRestartGroup.changed(pendingAttachment);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierSemantics$default6 = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default7, false, (Function1) objRememberedValue4, 1, null);
                Alignment center6 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, str3);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy18 = BoxKt.maybeCachedBoxMeasurePolicy(center6, false);
                String str1110 = str6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str1110);
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default6);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                String str1111 = str5;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str1111);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor5);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl5 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl5.getInserting()) {
                    composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                } else {
                    composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier1116, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, str4);
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), Color.INSTANCE.m3879getWhite0d7_KjU(), composerStartRestartGroup, 3510, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                str2 = str1111;
                str = str1110;
                f2 = f2;
                coroutineScope = coroutineScope2;
                context = context2;
                f = f3;
                modifier4 = modifier4;
            }
            modifier5 = modifier4;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function4 = function3;
        } else {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i4 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(228778755, i3, -1, "com.wangzan101.mika.chat.ui.PendingTray (ChatAttachments.kt:239)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Context> localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume7 = composerStartRestartGroup.consume(localContext7);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume7;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller7);
                objRememberedValue = compositionScopedCoroutineScopeCanceller7;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            f = 10;
            float f10 = 8;
            Modifier modifierM686paddingqDBjuR6 = PaddingKt.m686paddingqDBjuR0(ScrollKt.horizontalScroll$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), "attach-tray"), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f10), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f10));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_16 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_16, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap1117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR6);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            f2 = f10;
            modifier4 = modifier3;
            str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier1117, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1997602221);
            while (r32.hasNext()) {
                workspaceConversationId = pendingAttachment.getWorkspaceConversationId();
                String workspacePath7 = pendingAttachment.getWorkspacePath();
                if (workspaceConversationId != null) {
                    sent = null;
                } else {
                    sent = null;
                }
                Modifier.Companion companion19 = Modifier.INSTANCE;
                if (pendingAttachment.getPhoto()) {
                    iM5597getButtono7Vup1c = Role.INSTANCE.m5600getImageo7Vup1c();
                } else {
                    iM5597getButtono7Vup1c = Role.INSTANCE.m5597getButtono7Vup1c();
                }
                if (pendingAttachment.getPhoto()) {
                    i6 = R.string.attach_view_large;
                } else {
                    i6 = R.string.chat_open;
                }
                String strStringResource7 = StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0);
                Modifier.Companion companion110 = companion19;
                Role roleM5590boximpl13 = Role.m5590boximpl(iM5597getButtono7Vup1c);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((i3 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                zChanged = z | composerStartRestartGroup.changed(pendingAttachment) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(sent) | composerStartRestartGroup.changedInstance(context);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final Function1 function16 = function3;
                    final CoroutineScope coroutineScope14 = coroutineScope;
                    final AttachImage.Sent sent13 = sent;
                    final Context context14 = context;
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function16, pendingAttachment, coroutineScope14, sent13, context14);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    final Function1 function17 = function3;
                    final CoroutineScope coroutineScope15 = coroutineScope;
                    final AttachImage.Sent sent14 = sent;
                    final Context context15 = context;
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$49$lambda$48(function17, pendingAttachment, coroutineScope15, sent14, context15);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion110, false, strStringResource7, roleM5590boximpl13, (Function0) objRememberedValue2, 1, null);
                str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                Modifier.Companion companion111 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy19 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                coroutineScope2 = coroutineScope;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap1118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion111);
                context2 = context;
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                f3 = f;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier1118, ComposeUiNode.INSTANCE.getSetModifier());
                str4 = "C73@3429L9:Box.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                if (pendingAttachment.getPhoto()) {
                    composerStartRestartGroup.startReplaceGroup(-43513915);
                    if (sent != null) {
                        picked = sent;
                    } else {
                        picked = new AttachImage.Picked(pendingAttachment.getUri());
                    }
                    imageBitmapRememberAttachImage = AttachSourcesKt.rememberAttachImage(picked, 180, composerStartRestartGroup, 48);
                    Modifier modifierThen7 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-photo"), Dp.m6302constructorimpl(58)), ChipShape), colors.getFill(), null, 2, null).then(modifierM271clickableXHw0xAI$default);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str);
                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap1119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen7);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str2);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor6);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl6 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl6, currentCompositionLocalMap1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl6.getInserting()) {
                        composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                        composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                    } else {
                        composerM3335constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                        composerM3335constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl6, modifierMaterializeModifier1119, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(899822125);
                    if (imageBitmapRememberAttachImage == null) {
                        str7 = str2;
                        i7 = 6;
                    } else {
                        i7 = 6;
                        str7 = str2;
                        ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage, pendingAttachment.getName(), boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                        Unit unit13 = Unit.INSTANCE;
                        Unit unit14 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    str6 = str;
                    str5 = str7;
                } else {
                    str3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                    String str1112 = str;
                    String str1113 = str2;
                    str4 = "C73@3429L9:Box.kt#2w3rfo";
                    pendingAttachment = pendingAttachment;
                    coroutineScope2 = coroutineScope2;
                    f3 = f3;
                    context2 = context2;
                    f2 = f2;
                    modifier4 = modifier4;
                    composerStartRestartGroup.startReplaceGroup(-43106544);
                    Modifier modifierM735widthInVpY3zN4$default13 = SizeKt.m735widthInVpY3zN4$default(SizeKt.m714height3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "tray-file"), Dp.m6302constructorimpl(58)), 0.0f, Dp.m6302constructorimpl(200), 1, null);
                    RoundedCornerShape roundedCornerShape7 = ChipShape;
                    Modifier modifierM685paddingVpY3zN4$default7 = PaddingKt.m685paddingVpY3zN4$default(ClipKt.clip(SurfacesKt.cardSurface(modifierM735widthInVpY3zN4$default13, colors, roundedCornerShape7), roundedCornerShape7).then(modifierM271clickableXHw0xAI$default), Dp.m6302constructorimpl(f3), 0.0f, 2, null);
                    Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_17 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_17, centerVertically7, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str1112);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default7);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str1113);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl3.getInserting()) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    } else {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier11110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                    TypeBadge(pendingAttachment.getName(), SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(28), Dp.m6302constructorimpl(34)), true, composerStartRestartGroup, 432);
                    Modifier modifierM735widthInVpY3zN4$default14 = SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(130), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str1112);
                    currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM735widthInVpY3zN4$default14);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str1113);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor4);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl4 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl4.getInserting()) {
                        composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    } else {
                        composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier11111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                    str5 = str1113;
                    str6 = str1112;
                    i7 = 6;
                    TextKt.m2375Text4IGK_g(pendingAttachment.getName(), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipName, composerStartRestartGroup, 0, 1575984, 55290);
                    TextKt.m2375Text4IGK_g(ChatViewModel.INSTANCE.sizeLabel(pendingAttachment.getSize()), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipMeta, composerStartRestartGroup, 0, 1575936, 57338);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                }
                Modifier modifierM238backgroundbw27NRU$default7 = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(OffsetKt.m643offsetVpY3zN4(boxScopeInstance14.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m6302constructorimpl(i7), Dp.m6302constructorimpl(-6)), Dp.m6302constructorimpl(20)), RoundedCornerShapeKt.getCircleShape()), Color.m3841copywmQWz5c$default(Color.INSTANCE.m3868getBlack0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                int iM5597getButtono7Vup1c8 = Role.INSTANCE.m5597getButtono7Vup1c();
                String strRemove7 = AttachCopy.INSTANCE.remove(pendingAttachment.getName());
                Role roleM5590boximpl14 = Role.m5590boximpl(iM5597getButtono7Vup1c8);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged2 = composerStartRestartGroup.changed(pendingAttachment) | z2;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(onRemove, pendingAttachment);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM271clickableXHw0xAI$default8 = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default7, false, strRemove7, roleM5590boximpl14, (Function0) objRememberedValue3, 1, null);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged3 = composerStartRestartGroup.changed(pendingAttachment);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatAttachmentsKt.PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(pendingAttachment, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierSemantics$default7 = SemanticsModifierKt.semantics$default(modifierM271clickableXHw0xAI$default8, false, (Function1) objRememberedValue4, 1, null);
                Alignment center7 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, str3);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111 = BoxKt.maybeCachedBoxMeasurePolicy(center7, false);
                String str1114 = str6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str1114);
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap11112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default7);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                String str1115 = str5;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str1115);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor5);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl5 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl5.getInserting()) {
                    composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                } else {
                    composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier11112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, str4);
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), Color.INSTANCE.m3879getWhite0d7_KjU(), composerStartRestartGroup, 3510, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                str2 = str1115;
                str = str1114;
                f2 = f2;
                coroutineScope = coroutineScope2;
                context = context2;
                f = f3;
                modifier4 = modifier4;
            }
            modifier5 = modifier4;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function4 = function3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier9 = modifier5;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAttachmentsKt.PendingTray$lambda$61(items, onRemove, modifier9, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PendingTray$lambda$60$lambda$49$lambda$48(Function1 function1, PendingAttachment pendingAttachment, CoroutineScope coroutineScope, AttachImage.Sent sent, Context context) {
        if (function1 == null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ChatAttachmentsKt$PendingTray$1$openModifier$1$1$1(sent, context, pendingAttachment, null), 3, null);
        } else {
            function1.invoke(pendingAttachment);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PendingTray$lambda$60$lambda$59$lambda$55$lambda$54(Function1 function1, PendingAttachment pendingAttachment) {
        function1.invoke(pendingAttachment.getUri());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PendingTray$lambda$60$lambda$59$lambda$57$lambda$56(PendingAttachment pendingAttachment, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, AttachCopy.INSTANCE.remove(pendingAttachment.getName()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SentAttachments-6a0pyJM, reason: not valid java name */
    public static final void m7238SentAttachments6a0pyJM(final AttachmentMessage.Parsed parsed, final String str, final float f, final Function1<? super AttachmentMessage.Item, Unit> onOpen, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(parsed, "parsed");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Composer composerStartRestartGroup = composer.startRestartGroup(-50130680);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(parsed) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpen) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-50130680, i3, -1, "com.wangzan101.mika.chat.ui.SentAttachments (ChatAttachments.kt:309)");
            }
            Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, end, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(13837081);
            if (!parsed.getPhotos().isEmpty()) {
                m7240SentPhotos6a0pyJM(parsed.getPhotos(), str, f, onOpen, composerStartRestartGroup, i3 & 8176);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(13840253);
            for (final AttachmentMessage.Item item : parsed.getFiles()) {
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChanged = ((i3 & 7168) == 2048) | composerStartRestartGroup.changed(item);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.SentAttachments_6a0pyJM$lambda$64$lambda$63$lambda$62(onOpen, item);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                m7239SentFileCardrAjV9yQ(item, f, (Function0) objRememberedValue, composerStartRestartGroup, (i3 >> 3) & 112);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAttachmentsKt.SentAttachments_6a0pyJM$lambda$65(parsed, str, f, onOpen, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SentAttachments_6a0pyJM$lambda$64$lambda$63$lambda$62(Function1 function1, AttachmentMessage.Item item) {
        function1.invoke(item);
        return Unit.INSTANCE;
    }

    public static final void OutputRefs(final String answer, final String str, final Function1<? super AttachmentMessage.Item, Unit> onOpen, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Composer composerStartRestartGroup = composer.startRestartGroup(671189343);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(answer) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpen) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(671189343, i3, -1, "com.wangzan101.mika.chat.ui.OutputRefs (ChatAttachments.kt:318)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = WorkspaceRefKt.outputRefsParsed(answer);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            AttachmentMessage.Parsed parsed = (AttachmentMessage.Parsed) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            if (!parsed.getHasAttachments()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatAttachmentsKt.OutputRefs$lambda$67(answer, str, onOpen, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-2012104775);
            if (!parsed.getPhotos().isEmpty()) {
                m7240SentPhotos6a0pyJM(parsed.getPhotos(), str, OutputRefMaxWidth, onOpen, composerStartRestartGroup, (i3 & 112) | 384 | ((i3 << 3) & 7168));
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-2012101315);
            for (final AttachmentMessage.Item item : parsed.getFiles()) {
                float f = OutputRefMaxWidth;
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChanged = ((i3 & 896) == 256) | composerStartRestartGroup.changed(item);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.OutputRefs$lambda$70$lambda$69$lambda$68(onOpen, item);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                m7239SentFileCardrAjV9yQ(item, f, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAttachmentsKt.OutputRefs$lambda$71(answer, str, onOpen, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OutputRefs$lambda$70$lambda$69$lambda$68(Function1 function1, AttachmentMessage.Item item) {
        function1.invoke(item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SentPhotos-6a0pyJM, reason: not valid java name */
    private static final void m7240SentPhotos6a0pyJM(final List<AttachmentMessage.Item> list, final String str, final float f, final Function1<? super AttachmentMessage.Item, Unit> function1, Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-97691720);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-97691720, i3, -1, "com.wangzan101.mika.chat.ui.SentPhotos (ChatAttachments.kt:330)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            int iColumns = PhotoGrid.INSTANCE.columns(list.size());
            composerStartRestartGroup.startReplaceGroup(607545802);
            String str2 = "sent-photo";
            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            String str4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            if (iColumns == 1) {
                final AttachmentMessage.Item item = (AttachmentMessage.Item) CollectionsKt.single((List) list);
                composerStartRestartGroup.startReplaceGroup(607547900);
                ImageBitmap imageBitmapRememberAttachImage = str == null ? null : AttachSourcesKt.rememberAttachImage(new AttachImage.Sent(str, item.getPath()), 640, composerStartRestartGroup, 48);
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(AspectRatioKt.aspectRatio$default(SizeKt.m733width3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "sent-photo"), ((Dp) ComparisonsKt.minOf(Dp.m6300boximpl(SingleWidth), Dp.m6300boximpl(f))).m6316unboximpl()), imageBitmapRememberAttachImage != null ? RangesKt.coerceIn(imageBitmapRememberAttachImage.getWidth() / RangesKt.coerceAtLeast(imageBitmapRememberAttachImage.getHeight(), 1), 0.56f, 1.8f) : 0.75f, false, 2, null), GridPhotoShape), colors.getFill(), null, 2, null);
                int iM5600getImageo7Vup1c = Role.INSTANCE.m5600getImageo7Vup1c();
                String strStringResource = StringResources_androidKt.stringResource(R.string.attach_view_large, composerStartRestartGroup, 0);
                Role roleM5590boximpl = Role.m5590boximpl(iM5600getImageo7Vup1c);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChanged = composerStartRestartGroup.changed(item) | ((i3 & 7168) == 2048);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAttachmentsKt.SentPhotos_6a0pyJM$lambda$75$lambda$74(function1, item);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default, false, strStringResource, roleM5590boximpl, (Function0) objRememberedValue, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM271clickableXHw0xAI$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1795908114);
                if (imageBitmapRememberAttachImage != null) {
                    ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage, item.getName(), boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatAttachmentsKt.SentPhotos_6a0pyJM$lambda$78(list, str, f, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composer2 = composerStartRestartGroup;
            composer2.endReplaceGroup();
            float fM6302constructorimpl = Dp.m6302constructorimpl(4);
            float fM6316unboximpl = ((Dp) ComparisonsKt.minOf(Dp.m6300boximpl(Dp.m6302constructorimpl(iColumns == 2 ? 118 : 96)), Dp.m6300boximpl(Dp.m6302constructorimpl(Dp.m6302constructorimpl(f - Dp.m6302constructorimpl((iColumns - 1) * fM6302constructorimpl)) / iColumns)))).m6316unboximpl();
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(((Density) objConsume).mo369roundToPx0680j_4(fM6316unboximpl), 64);
            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, GridPhotoShape);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(fM6302constructorimpl);
            String str5 = "C73@3429L9:Box.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierClip);
            String str6 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer2);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composer2.startReplaceGroup(327833225);
            for (List list2 : CollectionsKt.chunked(list, iColumns)) {
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(fM6302constructorimpl);
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str4);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                float f2 = fM6302constructorimpl;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str3);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer2);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                composer2.startReplaceGroup(-305732722);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    final AttachmentMessage.Item item2 = (AttachmentMessage.Item) it.next();
                    composer2.startReplaceGroup(-305731194);
                    ImageBitmap imageBitmapRememberAttachImage2 = str == null ? null : AttachSourcesKt.rememberAttachImage(new AttachImage.Sent(str, item2.getPath()), iCoerceAtLeast, composer2, 0);
                    composer2.endReplaceGroup();
                    Modifier modifierM238backgroundbw27NRU$default2 = BackgroundKt.m238backgroundbw27NRU$default(SizeKt.m728size3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, str2), fM6316unboximpl), colors.getFill(), null, 2, null);
                    int iM5600getImageo7Vup1c2 = Role.INSTANCE.m5600getImageo7Vup1c();
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.attach_view_large, composer2, 0);
                    Role roleM5590boximpl2 = Role.m5590boximpl(iM5600getImageo7Vup1c2);
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChanged2 = ((i3 & 7168) == 2048) | composer2.changed(item2);
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.SentPhotos_6a0pyJM$lambda$88$lambda$87$lambda$86$lambda$85$lambda$82$lambda$81(function1, item2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    composer2.endReplaceGroup();
                    Modifier modifierM271clickableXHw0xAI$default2 = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default2, false, strStringResource2, roleM5590boximpl2, (Function0) objRememberedValue2, 1, null);
                    String str7 = str6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, str7);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    MikaColors mikaColors = colors;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str4);
                    int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM271clickableXHw0xAI$default2);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    Iterator it2 = it;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str3);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor4);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    String str8 = str5;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, str8);
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    composer2.startReplaceGroup(-136763540);
                    if (imageBitmapRememberAttachImage2 != null) {
                        ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage2, item2.getName(), boxScopeInstance2.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composer2, CpioConstants.C_ISBLK, 232);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    str5 = str8;
                    str6 = str7;
                    colors = mikaColors;
                    str2 = str2;
                    it = it2;
                    i3 = i3;
                    str3 = str3;
                    str4 = str4;
                    iCoerceAtLeast = iCoerceAtLeast;
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str6 = str6;
                fM6302constructorimpl = f2;
                colors = colors;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAttachmentsKt.SentPhotos_6a0pyJM$lambda$89(list, str, f, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SentPhotos_6a0pyJM$lambda$75$lambda$74(Function1 function1, AttachmentMessage.Item item) {
        function1.invoke(item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SentPhotos_6a0pyJM$lambda$88$lambda$87$lambda$86$lambda$85$lambda$82$lambda$81(Function1 function1, AttachmentMessage.Item item) {
        function1.invoke(item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GeneratedPhotos-TDGSqEk, reason: not valid java name */
    public static final void m7237GeneratedPhotosTDGSqEk(final List<GeneratedPhoto> photos, final String str, final float f, Composer composer, final int i) {
        int i2;
        float fM6302constructorimpl;
        Composer composer2;
        Intrinsics.checkNotNullParameter(photos, "photos");
        Composer composerStartRestartGroup = composer.startRestartGroup(1525760832);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(photos) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1525760832, i3, -1, "com.wangzan101.mika.chat.ui.GeneratedPhotos (ChatAttachments.kt:370)");
            }
            if (str == null || photos.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatAttachmentsKt.GeneratedPhotos_TDGSqEk$lambda$90(photos, str, f, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            int iColumns = PhotoGrid.INSTANCE.columns(photos.size());
            float fM6302constructorimpl2 = Dp.m6302constructorimpl(4);
            if (iColumns == 1) {
                fM6302constructorimpl = SingleWidth;
            } else {
                fM6302constructorimpl = Dp.m6302constructorimpl(iColumns != 2 ? 96 : 118);
            }
            float fM6316unboximpl = ((Dp) ComparisonsKt.minOf(Dp.m6300boximpl(fM6302constructorimpl), Dp.m6300boximpl(f))).m6316unboximpl();
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(((Density) objConsume2).mo369roundToPx0680j_4(fM6316unboximpl), 64);
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(10), 7, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(fM6302constructorimpl2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            String str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1686974138);
            Iterator it = CollectionsKt.chunked(photos, iColumns).iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(fM6302constructorimpl2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str2);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                Iterator it2 = it;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str3);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(872272401);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    final GeneratedPhoto generatedPhoto = (GeneratedPhoto) it3.next();
                    ImageBitmap imageBitmapRememberAttachImage = AttachSourcesKt.rememberAttachImage(new AttachImage.Sent(str, generatedPhoto.getPath()), iCoerceAtLeast, composerStartRestartGroup, 0);
                    Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m728size3ABfNKs(TestTagKt.testTag(Modifier.INSTANCE, "generated-photo"), fM6316unboximpl), GridPhotoShape), colors.getFill(), null, 2, null);
                    int iM5600getImageo7Vup1c = Role.INSTANCE.m5600getImageo7Vup1c();
                    String strStringResource = StringResources_androidKt.stringResource(R.string.attach_view_large, composerStartRestartGroup, 0);
                    Role roleM5590boximpl = Role.m5590boximpl(iM5600getImageo7Vup1c);
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | ((i3 & 112) == 32) | composerStartRestartGroup.changedInstance(generatedPhoto);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAttachmentsKt.GeneratedPhotos_TDGSqEk$lambda$99$lambda$98$lambda$97$lambda$96$lambda$93$lambda$92(coroutineScope, context, str, generatedPhoto);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierM238backgroundbw27NRU$default, false, strStringResource, roleM5590boximpl, (Function0) objRememberedValue2, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    Iterator it4 = it3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, str2);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM271clickableXHw0xAI$default);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    float f2 = fM6316unboximpl;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, str3);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1264770590);
                    if (imageBitmapRememberAttachImage != null) {
                        ImageKt.m294Image5hnEew(imageBitmapRememberAttachImage, StringsKt.substringAfterLast$default(generatedPhoto.getPath(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), boxScopeInstance.matchParentSize(Modifier.INSTANCE), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    fM6302constructorimpl2 = fM6302constructorimpl2;
                    iCoerceAtLeast = iCoerceAtLeast;
                    it3 = it4;
                    composerStartRestartGroup = composerStartRestartGroup;
                    fM6316unboximpl = f2;
                    coroutineScope = coroutineScope;
                    str3 = str3;
                    str2 = str2;
                }
                Composer composer3 = composerStartRestartGroup;
                composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                it = it2;
            }
            composer2 = composerStartRestartGroup;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAttachmentsKt.GeneratedPhotos_TDGSqEk$lambda$100(photos, str, f, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GeneratedPhotos_TDGSqEk$lambda$99$lambda$98$lambda$97$lambda$96$lambda$93$lambda$92(CoroutineScope coroutineScope, Context context, String str, GeneratedPhoto generatedPhoto) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ChatAttachmentsKt$GeneratedPhotos$2$1$1$1$1$1$1(context, str, generatedPhoto, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SentFileCard-rAjV9yQ, reason: not valid java name */
    private static final void m7239SentFileCardrAjV9yQ(final AttachmentMessage.Item item, final float f, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-828942268);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(item) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-828942268, i2, -1, "com.wangzan101.mika.chat.ui.SentFileCard (ChatAttachments.kt:403)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM734widthInVpY3zN4 = SizeKt.m734widthInVpY3zN4(TestTagKt.testTag(Modifier.INSTANCE, "sent-file"), ((Dp) ComparisonsKt.minOf(Dp.m6300boximpl(Dp.m6302constructorimpl(MikaMotion.PAGE_MS)), Dp.m6300boximpl(f))).m6316unboximpl(), f);
            RoundedCornerShape roundedCornerShape = FileCardShape;
            float f2 = 10;
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SurfacesKt.cardSurface(modifierM734widthInVpY3zN4, colors, roundedCornerShape), roundedCornerShape), false, StringResources_androidKt.stringResource(R.string.chat_open, composerStartRestartGroup, 0), Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null), Dp.m6302constructorimpl(12), Dp.m6302constructorimpl(f2));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM684paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TypeBadge(item.getName(), SizeKt.m730sizeVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(38), Dp.m6302constructorimpl(44)), false, composerStartRestartGroup, 432);
            Modifier modifierWeight = rowScopeInstance.weight(Modifier.INSTANCE, 1.0f, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(item.getName(), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, FileCardName, composer2, 0, 1575984, 55290);
            TextKt.m2375Text4IGK_g(item.getSize(), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, ChipMeta, composer2, 0, 1575936, 57338);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAttachmentsKt.SentFileCard_rAjV9yQ$lambda$103(item, f, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TypeBadge(final String str, final Modifier modifier, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-149966690);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-149966690, i2, -1, "com.wangzan101.mika.chat.ui.TypeBadge (ChatAttachments.kt:421)");
            }
            MikaRadius mikaRadius = MikaRadius.INSTANCE;
            Modifier modifierM237backgroundbw27NRU = BackgroundKt.m237backgroundbw27NRU(modifier, badgeColor(FileBadge.INSTANCE.kind(str), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6)), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(z ? mikaRadius.m9234getMicroD9Ej5fM() : mikaRadius.m9236getTileD9Ej5fM()));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM237backgroundbw27NRU);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(FileBadge.INSTANCE.text(str), (Modifier) null, Color.INSTANCE.m3879getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, z ? BadgeSmall : BadgeLarge, composer2, 384, 3072, 57338);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatAttachmentsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAttachmentsKt.TypeBadge$lambda$105(str, modifier, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long badgeColor(FileBadge.Kind kind, MikaColors mikaColors) {
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return mikaColors.getBad();
            case 2:
                return mikaColors.getOk();
            case 3:
                return mikaColors.getAccent();
            case 4:
                return mikaColors.getWarnSolid();
            case 5:
            case 6:
                return NeutralBadge;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final List<PendingAttachment> rememberAttachLaunchers$lambda$7(State<? extends List<PendingAttachment>> state) {
        return state.getValue();
    }

    static {
        TextStyle hint = MikaType.INSTANCE.getHint();
        BadgeText = hint.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint.platformStyle : null, (16777183 & 1048576) != 0 ? hint.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint.paragraphStyle.getTextMotion() : null);
        TextStyle micro = MikaType.INSTANCE.getMicro();
        BadgeSmall = micro.m5813copyp1EtxEg((16777183 & 1) != 0 ? micro.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? micro.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? micro.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? micro.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? micro.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? micro.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? micro.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? micro.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? micro.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? micro.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? micro.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? micro.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? micro.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? micro.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? micro.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? micro.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? micro.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? micro.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? micro.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? micro.platformStyle : null, (16777183 & 1048576) != 0 ? micro.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? micro.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? micro.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? micro.paragraphStyle.getTextMotion() : null);
        TextStyle micro2 = MikaType.INSTANCE.getMicro();
        BadgeLarge = micro2.m5813copyp1EtxEg((16777183 & 1) != 0 ? micro2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? micro2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? micro2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? micro2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? micro2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? micro2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? micro2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? micro2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? micro2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? micro2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? micro2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? micro2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? micro2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? micro2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? micro2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? micro2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? micro2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? micro2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? micro2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? micro2.platformStyle : null, (16777183 & 1048576) != 0 ? micro2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? micro2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? micro2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? micro2.paragraphStyle.getTextMotion() : null);
        TextStyle hint2 = MikaType.INSTANCE.getHint();
        ChipName = hint2.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint2.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint2.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? hint2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint2.platformStyle : null, (16777183 & 1048576) != 0 ? hint2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint2.paragraphStyle.getTextMotion() : null);
        ChipMeta = MikaType.INSTANCE.getMicro();
        TextStyle body = MikaType.INSTANCE.getBody();
        FileCardName = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : FontWeight.INSTANCE.getMedium(), (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
    }
}
