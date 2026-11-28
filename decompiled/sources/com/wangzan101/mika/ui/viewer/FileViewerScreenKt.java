package com.wangzan101.mika.ui.viewer;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.ui.FindHighlight;
import com.wangzan101.mika.ui.MarkdownTextKt;
import com.wangzan101.mika.ui.MdBlock;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u001a5\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0007¢\u0006\u0002\u0010\u0013\u001a \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a(\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002\u001a7\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0003¢\u0006\u0002\u0010$\u001a3\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000e2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0003¢\u0006\u0002\u0010+\u001a\u001c\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0-2\u0006\u0010/\u001a\u000200H\u0002\u001a\u001d\u00101\u001a\u00020\n2\u0006\u00102\u001a\u0002032\u0006\u0010\u001f\u001a\u00020 H\u0003¢\u0006\u0002\u00104\u001a\u001d\u00105\u001a\u00020\n2\u0006\u00102\u001a\u0002032\u0006\u0010\u001f\u001a\u00020 H\u0003¢\u0006\u0002\u00104\u001a;\u00106\u001a\u000207*\u00020\u000e2\f\u00108\u001a\b\u0012\u0004\u0012\u00020:092\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010<\u001a\u00020.2\u0006\u0010=\u001a\u00020.H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0015\u0010@\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010B\u001a\u0015\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020EH\u0003¢\u0006\u0002\u0010F\u001a#\u0010G\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0003¢\u0006\u0002\u0010I\u001a\u0015\u0010J\u001a\u00020\n2\u0006\u0010K\u001a\u00020LH\u0003¢\u0006\u0002\u0010M\u001a\u0010\u0010N\u001a\u00020\u00012\u0006\u0010O\u001a\u00020PH\u0002\u001a'\u0010Q\u001a\u00020\n2\u0006\u0010K\u001a\u00020L2\u0006\u0010R\u001a\u00020\u00012\u0006\u0010S\u001a\u00020TH\u0003¢\u0006\u0004\bU\u0010V\u001a\u001c\u0010W\u001a\u00020X*\u00020X2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u001dH\u0002\u001a\r\u0010\\\u001a\u00020\nH\u0003¢\u0006\u0002\u0010]\u001a-\u0010^\u001a\u00020\n2\u0006\u0010_\u001a\u00020\u000e2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\b\b\u0002\u0010`\u001a\u00020XH\u0003¢\u0006\u0002\u0010a\u001a\u0017\u0010b\u001a\u00020\n2\b\b\u0002\u0010`\u001a\u00020XH\u0003¢\u0006\u0002\u0010c\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006d²\u0006\u0012\u0010e\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010fX\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\u0012\u0010K\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010fX\u008a\u0084\u0002²\u0006\n\u0010g\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\f\u0010D\u001a\u0004\u0018\u00010EX\u008a\u0084\u0002"}, d2 = {"TEXT_CAP", "", "IMAGE_MAX_SIDE", "LINES_PER_CHUNK", "FindTopMargin", "Landroidx/compose/ui/unit/Dp;", "F", "MonoText", "Landroidx/compose/ui/text/TextStyle;", "FileViewerScreen", "", "uri", "Landroid/net/Uri;", "name", "", "kind", "Lcom/wangzan101/mika/ui/viewer/ViewerKind;", "onBack", "Lkotlin/Function0;", "(Landroid/net/Uri;Ljava/lang/String;Lcom/wangzan101/mika/ui/viewer/ViewerKind;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "load", "Lcom/wangzan101/mika/ui/viewer/Loaded;", "context", "Landroid/content/Context;", AbstractCircuitBreaker.PROPERTY_NAME, "Ljava/io/InputStream;", "copyText", "text", "truncated", "", "ViewerFindBar", "find", "Lcom/wangzan101/mika/ui/viewer/FindState;", "onQuery", "Lkotlin/Function1;", "onClose", "(Lcom/wangzan101/mika/ui/viewer/FindState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FindAction", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "tag", "onClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "findColors", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/Color;", "c", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "MarkdownView", "l", "Lcom/wangzan101/mika/ui/viewer/Loaded$Text;", "(Lcom/wangzan101/mika/ui/viewer/Loaded$Text;Lcom/wangzan101/mika/ui/viewer/FindState;Landroidx/compose/runtime/Composer;I)V", "PlainTextView", "withFind", "Landroidx/compose/ui/text/AnnotatedString;", "ranges", "", "Lkotlin/ranges/IntRange;", "focused", "soft", "strong", "withFind-jZ3TX3s", "(Ljava/lang/String;Ljava/util/List;Lkotlin/ranges/IntRange;JJ)Landroidx/compose/ui/text/AnnotatedString;", "HtmlView", "html", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "PictureView", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Landroidx/compose/runtime/Composer;I)V", "PdfView", "openElsewhere", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PdfPages", "doc", "Lcom/wangzan101/mika/ui/viewer/PdfDoc;", "(Lcom/wangzan101/mika/ui/viewer/PdfDoc;Landroidx/compose/runtime/Composer;I)V", "currentPage", "list", "Landroidx/compose/foundation/lazy/LazyListState;", "PdfPage", "index", "size", "Landroidx/compose/ui/unit/IntSize;", "PdfPage-jw68sR4", "(Lcom/wangzan101/mika/ui/viewer/PdfDoc;IJLandroidx/compose/runtime/Composer;I)V", "zoomable", "Landroidx/compose/ui/Modifier;", "zoom", "Lcom/wangzan101/mika/ui/viewer/Zoom;", "panWithOneFinger", "Loading", "(Landroidx/compose/runtime/Composer;I)V", "Failure", "message", "modifier", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "TruncatedNote", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_release", "loaded", "Lkotlin/Result;", "current"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FileViewerScreenKt {
    private static final float FindTopMargin = Dp.m6302constructorimpl(8);
    private static final int IMAGE_MAX_SIDE = 4096;
    private static final int LINES_PER_CHUNK = 200;
    private static final TextStyle MonoText;
    private static final int TEXT_CAP = 1048576;

    /* JADX INFO: compiled from: FileViewerScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewerKind.values().length];
            try {
                iArr[ViewerKind.Html.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewerKind.Image.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Failure$lambda$70(String str, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Failure(str, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileViewerScreen$lambda$8(Uri uri, String str, ViewerKind viewerKind, Function0 function0, int i, Composer composer, int i2) {
        FileViewerScreen(uri, str, viewerKind, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FindAction$lambda$30(ImageVector imageVector, String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        FindAction(imageVector, str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HtmlView$lambda$47(String str, int i, Composer composer, int i2) {
        HtmlView(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Loading$lambda$68(int i, Composer composer, int i2) {
        Loading(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownView$lambda$31(Loaded.Text text, FindState findState, int i, Composer composer, int i2) {
        MarkdownView(text, findState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PdfPage_jw68sR4$lambda$65(PdfDoc pdfDoc, int i, long j, int i2, Composer composer, int i3) {
        m9275PdfPagejw68sR4(pdfDoc, i, j, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PdfPages$lambda$63(PdfDoc pdfDoc, int i, Composer composer, int i2) {
        PdfPages(pdfDoc, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PdfView$lambda$54(Uri uri, Function0 function0, int i, Composer composer, int i2) {
        PdfView(uri, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PictureView$lambda$51(Bitmap bitmap, int i, Composer composer, int i2) {
        PictureView(bitmap, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlainTextView$lambda$39(Loaded.Text text, FindState findState, int i, Composer composer, int i2) {
        PlainTextView(text, findState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TruncatedNote$lambda$71(Modifier modifier, int i, int i2, Composer composer, int i3) {
        TruncatedNote(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewerFindBar$lambda$28(FindState findState, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        ViewerFindBar(findState, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FileViewerScreen(final Uri uri, final String name, final ViewerKind viewerKind, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Loaded loaded;
        Composer composer2;
        String text;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1433557496);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(uri) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(name) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(viewerKind == null ? -1 : viewerKind.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1433557496, i2, -1, "com.wangzan101.mika.ui.viewer.FileViewerScreen (FileViewerScreen.kt:154)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final FocusManager focusManager = (FocusManager) objConsume2;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean z = false;
            boolean zChangedInstance = ((i2 & 112) == 32) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(uri);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileViewerScreenKt.FileViewerScreen$lambda$1$lambda$0(context, uri, name);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final Function0 function0 = (Function0) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new FindState();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final FindState findState = (FindState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(focusManager);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileViewerScreenKt.FileViewerScreen$lambda$4$lambda$3(findState, focusManager);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final Function0 function1 = (Function0) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(findState.getActive(), function1, composerStartRestartGroup, 0, 0);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            int i3 = i2 & 896;
            boolean zChangedInstance3 = (i3 == 256) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(uri);
            FileViewerScreenKt$FileViewerScreen$loaded$2$1 fileViewerScreenKt$FileViewerScreen$loaded$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || fileViewerScreenKt$FileViewerScreen$loaded$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileViewerScreenKt$FileViewerScreen$loaded$2$1RememberedValue = new FileViewerScreenKt$FileViewerScreen$loaded$2$1(viewerKind, context, uri, null);
                composerStartRestartGroup.updateRememberedValue(fileViewerScreenKt$FileViewerScreen$loaded$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final State stateProduceState = SnapshotStateKt.produceState(null, uri, viewerKind, (Function2) fileViewerScreenKt$FileViewerScreen$loaded$2$1RememberedValue, composerStartRestartGroup, ((i2 << 3) & 112) | 6 | i3);
            Result<Loaded> resultFileViewerScreen$lambda$6 = FileViewerScreen$lambda$6(stateProduceState);
            if (resultFileViewerScreen$lambda$6 != null) {
                Object value = resultFileViewerScreen$lambda$6.getValue();
                if (Result.m9755isFailureimpl(value)) {
                    value = null;
                }
                loaded = (Loaded) value;
            } else {
                loaded = null;
            }
            Loaded.Text text2 = loaded instanceof Loaded.Text ? (Loaded.Text) loaded : null;
            String str = (text2 == null || (text = text2.getText()) == null || text.length() <= 0) ? null : text;
            if (text2 != null && text2.getTruncated()) {
                z = true;
            }
            final String str2 = str;
            final boolean z2 = z;
            composer2 = composerStartRestartGroup;
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(1657094726, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt.FileViewerScreen.1

                /* JADX INFO: renamed from: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$FileViewerScreen$1$WhenMappings */
                /* JADX INFO: compiled from: FileViewerScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[ViewerKind.values().length];
                        try {
                            iArr[ViewerKind.Pdf.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer3, Integer num) {
                    invoke(boxScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(BoxScope PageBackground, Composer composer3, int i4) {
                    FindState findState2;
                    int i5;
                    int i6;
                    Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
                    if ((i4 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1657094726, i4, -1, "com.wangzan101.mika.ui.viewer.FileViewerScreen.<anonymous> (FileViewerScreen.kt:176)");
                    }
                    Modifier modifierImePadding = WindowInsetsPadding_androidKt.imePadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null));
                    String str3 = name;
                    Function0<Unit> function2 = onBack;
                    FindState findState3 = findState;
                    String str4 = str2;
                    Function0<Unit> function3 = function1;
                    Context context2 = context;
                    boolean z3 = z2;
                    Uri uri2 = uri;
                    Function0<Unit> function4 = function0;
                    ViewerKind viewerKind2 = viewerKind;
                    State<Result<Loaded>> state = stateProduceState;
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierImePadding);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ControlsKt.m9138TopBar6oU6zVQ(str3, MikaIcons.INSTANCE.getBack(), function2, StringResources_androidKt.stringResource(R.string.back, composer3, 0), false, ComposableLambdaKt.rememberComposableLambda(-274509836, true, new FileViewerScreenKt$FileViewerScreen$1$1$1(str4, function3, context2, str3, z3, uri2, function4, findState3), composer3, 54), null, 0L, 0L, null, composer3, 196656, 976);
                    composer3.startReplaceGroup(-1071062782);
                    if (!findState3.getActive() || str4 == null) {
                        findState2 = findState3;
                    } else {
                        composer3.startReplaceGroup(5004770);
                        FileViewerScreenKt$FileViewerScreen$1$1$2$1 fileViewerScreenKt$FileViewerScreen$1$1$2$1RememberedValue = composer3.rememberedValue();
                        if (fileViewerScreenKt$FileViewerScreen$1$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            findState2 = findState3;
                            fileViewerScreenKt$FileViewerScreen$1$1$2$1RememberedValue = new FileViewerScreenKt$FileViewerScreen$1$1$2$1(findState2);
                            composer3.updateRememberedValue(fileViewerScreenKt$FileViewerScreen$1$1$2$1RememberedValue);
                        } else {
                            findState2 = findState3;
                        }
                        composer3.endReplaceGroup();
                        FileViewerScreenKt.ViewerFindBar(findState2, (Function1) ((KFunction) fileViewerScreenKt$FileViewerScreen$1$1$2$1RememberedValue), function3, composer3, 6);
                    }
                    composer3.endReplaceGroup();
                    Modifier modifierClipToBounds = ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null));
                    ComposerKt.sourceInformationMarkerStart(composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierClipToBounds);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor2);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer3);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    Result resultFileViewerScreen$lambda$7 = FileViewerScreenKt.FileViewerScreen$lambda$6(state);
                    if (viewerKind2 == null) {
                        i6 = -1;
                        i5 = -1;
                    } else {
                        i5 = WhenMappings.$EnumSwitchMapping$0[viewerKind2.ordinal()];
                        i6 = -1;
                    }
                    if (i5 == i6) {
                        composer3.startReplaceGroup(1070374829);
                        FileViewerScreenKt.Failure(StringResources_androidKt.stringResource(R.string.viewer_unsupported, composer3, 0), function4, TestTagKt.testTag(Modifier.INSTANCE, "viewer.unsupported"), composer3, 384, 0);
                        composer3.endReplaceGroup();
                    } else if (i5 != 1) {
                        composer3.startReplaceGroup(1070381735);
                        if (resultFileViewerScreen$lambda$7 == null) {
                            composer3.startReplaceGroup(1070382763);
                            FileViewerScreenKt.Loading(composer3, 0);
                            composer3.endReplaceGroup();
                        } else if (Result.m9755isFailureimpl(resultFileViewerScreen$lambda$7.getValue())) {
                            composer3.startReplaceGroup(1070384548);
                            FileViewerScreenKt.Failure(StringResources_androidKt.stringResource(R.string.viewer_read_error, composer3, 0), function4, null, composer3, 0, 4);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-1177711141);
                            Object value2 = resultFileViewerScreen$lambda$7.getValue();
                            ResultKt.throwOnFailure(value2);
                            Loaded loaded2 = (Loaded) value2;
                            if (loaded2 instanceof Loaded.Html) {
                                composer3.startReplaceGroup(1070390322);
                                FileViewerScreenKt.HtmlView(((Loaded.Html) loaded2).getHtml(), composer3, 0);
                                composer3.endReplaceGroup();
                            } else if (loaded2 instanceof Loaded.Picture) {
                                composer3.startReplaceGroup(1070392439);
                                FileViewerScreenKt.PictureView(((Loaded.Picture) loaded2).getBitmap(), composer3, 0);
                                composer3.endReplaceGroup();
                            } else {
                                if (!(loaded2 instanceof Loaded.Text)) {
                                    composer3.startReplaceGroup(1070387975);
                                    composer3.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                composer3.startReplaceGroup(1070394676);
                                if (viewerKind2 == ViewerKind.Markdown) {
                                    composer3.startReplaceGroup(1070395671);
                                    FileViewerScreenKt.MarkdownView((Loaded.Text) loaded2, findState2, composer3, 48);
                                } else {
                                    composer3.startReplaceGroup(1070396536);
                                    FileViewerScreenKt.PlainTextView((Loaded.Text) loaded2, findState2, composer3, 48);
                                }
                                composer3.endReplaceGroup();
                                composer3.endReplaceGroup();
                            }
                            composer3.endReplaceGroup();
                        }
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(1070379421);
                        FileViewerScreenKt.PdfView(uri2, function4, composer3, 0);
                        composer3.endReplaceGroup();
                    }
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
                }
            }, composer2, 54), composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.FileViewerScreen$lambda$8(uri, name, viewerKind, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileViewerScreen$lambda$1$lambda$0(Context context, Uri uri, String str) {
        FileViewer.INSTANCE.openElsewhere(context, uri, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileViewerScreen$lambda$4$lambda$3(FindState findState, FocusManager focusManager) {
        findState.close();
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Loaded load(Context context, Uri uri, ViewerKind viewerKind) throws IOException {
        int i = WhenMappings.$EnumSwitchMapping$0[viewerKind.ordinal()];
        if (i == 1) {
            InputStream inputStreamOpen = open(context, uri);
            try {
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                CloseableKt.closeFinally(inputStreamOpen, null);
                return new Loaded.Html(new String(bytes, Charsets.UTF_8));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpen, th);
                    throw th2;
                }
            }
        }
        if (i == 2) {
            Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(context.getContentResolver(), uri), new ImageDecoder.OnHeaderDecodedListener() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda4
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    FileViewerScreenKt.load$lambda$10(imageDecoder, imageInfo, source);
                }
            });
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeBitmap, "decodeBitmap(...)");
            return new Loaded.Picture(bitmapDecodeBitmap);
        }
        InputStream inputStreamOpen2 = open(context, uri);
        try {
            InputStream inputStream = inputStreamOpen2;
            byte[] bArr = new byte[1048577];
            int i2 = 0;
            while (i2 < 1048577) {
                int i3 = inputStream.read(bArr, i2, 1048577 - i2);
                if (i3 < 0) {
                    break;
                }
                i2 += i3;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            CloseableKt.closeFinally(inputStreamOpen2, null);
            return new Loaded.Text(StringsKt.removePrefix(new String(bArrCopyOf, 0, Math.min(bArrCopyOf.length, 1048576), Charsets.UTF_8), (CharSequence) "\ufeff"), bArrCopyOf.length > 1048576);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(inputStreamOpen2, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void load$lambda$10(ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        int iMax = Math.max(info.getSize().getWidth(), info.getSize().getHeight());
        if (iMax > 4096) {
            float f = 4096.0f / iMax;
            decoder.setTargetSize(RangesKt.coerceAtLeast(MathKt.roundToInt(info.getSize().getWidth() * f), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(info.getSize().getHeight() * f), 1));
        }
    }

    private static final InputStream open(Context context, Uri uri) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            return inputStreamOpenInputStream;
        }
        throw new IllegalStateException(("打不开 " + uri).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copyText(Context context, String str, String str2, boolean z) {
        Object objM9749constructorimpl;
        int i;
        try {
            Result.Companion companion = Result.INSTANCE;
            ((ClipboardManager) context.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText(str, str2));
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9756isSuccessimpl(objM9749constructorimpl)) {
            i = R.string.viewer_copy_failed;
        } else if (z) {
            i = R.string.viewer_copied_part;
        } else {
            i = R.string.viewer_copied;
        }
        Toast.makeText(context, context.getString(i), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ViewerFindBar(final FindState findState, final Function1<? super String, Unit> function1, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        String strStringResource;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1892083518);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(findState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1892083518, i2, -1, "com.wangzan101.mika.ui.viewer.ViewerFindBar (FileViewerScreen.kt:259)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final FocusManager focusManager = (FocusManager) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(findState.getQuery(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            FocusRequester focusRequester = (FocusRequester) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            FileViewerScreenKt$ViewerFindBar$1$1 fileViewerScreenKt$ViewerFindBar$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (fileViewerScreenKt$ViewerFindBar$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileViewerScreenKt$ViewerFindBar$1$1RememberedValue = new FileViewerScreenKt$ViewerFindBar$1$1(focusRequester, null);
                composerStartRestartGroup.updateRememberedValue(fileViewerScreenKt$ViewerFindBar$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fileViewerScreenKt$ViewerFindBar$1$1RememberedValue, composerStartRestartGroup, 6);
            String strViewerFindBar$lambda$14 = ViewerFindBar$lambda$14(mutableState);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z = (i2 & 112) == 32;
            FileViewerScreenKt$ViewerFindBar$2$1 fileViewerScreenKt$ViewerFindBar$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || fileViewerScreenKt$ViewerFindBar$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileViewerScreenKt$ViewerFindBar$2$1RememberedValue = new FileViewerScreenKt$ViewerFindBar$2$1(function1, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(fileViewerScreenKt$ViewerFindBar$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(strViewerFindBar$lambda$14, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fileViewerScreenKt$ViewerFindBar$2$1RememberedValue, composerStartRestartGroup, 0);
            float f = 8;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), colors.getSurface(), null, 2, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(6)), "viewer-find");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m237backgroundbw27NRU(SizeKt.m714height3ABfNKs(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m6302constructorimpl(40)), colors.getFill(), MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl(12), 0.0f, 2, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getSearch(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), colors.getInk3(), composerStartRestartGroup, 438, 0);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment centerStart = Alignment.INSTANCE.getCenterStart();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(centerStart, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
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
            composerStartRestartGroup.startReplaceGroup(1434923628);
            if (ViewerFindBar$lambda$14(mutableState).length() == 0) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.viewer_find_hint, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1575936, 57338);
            }
            composerStartRestartGroup.endReplaceGroup();
            String strViewerFindBar$lambda$15 = ViewerFindBar$lambda$14(mutableState);
            Modifier modifierTestTag2 = TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), 0.0f, 2, null), focusRequester), "viewer-find-input");
            TextStyle body = MikaType.INSTANCE.getBody();
            TextStyle textStyleM5813copyp1EtxEg = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : colors.getInk(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
            SolidColor solidColor = new SolidColor(colors.getAccent(), null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.INSTANCE.m5971getSearcheUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(focusManager);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FileViewerScreenKt.ViewerFindBar$lambda$27$lambda$24$lambda$23$lambda$20$lambda$19(focusManager, (KeyboardActionScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            KeyboardActions keyboardActions = new KeyboardActions(null, null, null, null, (Function1) objRememberedValue3, null, 47, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FileViewerScreenKt.ViewerFindBar$lambda$27$lambda$24$lambda$23$lambda$22$lambda$21(mutableState, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            BasicTextFieldKt.BasicTextField(strViewerFindBar$lambda$15, (Function1<? super String, Unit>) objRememberedValue4, modifierTestTag2, false, false, textStyleM5813copyp1EtxEg, keyboardOptions, keyboardActions, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composerStartRestartGroup, 102236208, 0, 48664);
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
            composerStartRestartGroup.startReplaceGroup(290110234);
            if (findState.getQuery().length() == 0) {
                strStringResource = "";
            } else if (findState.getCount() == 0) {
                strStringResource = StringResources_androidKt.stringResource(R.string.viewer_find_no_matches, composerStartRestartGroup, 0);
            } else if (findState.getMore()) {
                strStringResource = (findState.getIndex() + 1) + "/" + findState.getCount() + "+";
            } else {
                strStringResource = (findState.getIndex() + 1) + "/" + findState.getCount();
            }
            String str = strStringResource;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(290118446);
            if (str.length() > 0) {
                TextKt.m2375Text4IGK_g(str, TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(2), 0.0f, 2, null), "viewer-find-count"), colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, 48, 1575936, 57336);
            }
            composerStartRestartGroup.endReplaceGroup();
            ImageVector back = MikaIcons.INSTANCE.getBack();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.viewer_find_prev, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(5004770);
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            FileViewerScreenKt$ViewerFindBar$3$2$1 fileViewerScreenKt$ViewerFindBar$3$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || fileViewerScreenKt$ViewerFindBar$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileViewerScreenKt$ViewerFindBar$3$2$1RememberedValue = new FileViewerScreenKt$ViewerFindBar$3$2$1(findState);
                composerStartRestartGroup.updateRememberedValue(fileViewerScreenKt$ViewerFindBar$3$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            FindAction(back, strStringResource2, "viewer-find-prev", (Function0) ((KFunction) fileViewerScreenKt$ViewerFindBar$3$2$1RememberedValue), composerStartRestartGroup, 390);
            ImageVector forward = MikaIcons.INSTANCE.getForward();
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.viewer_find_next, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z3 = i3 == 4;
            FileViewerScreenKt$ViewerFindBar$3$3$1 fileViewerScreenKt$ViewerFindBar$3$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3 || fileViewerScreenKt$ViewerFindBar$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileViewerScreenKt$ViewerFindBar$3$3$1RememberedValue = new FileViewerScreenKt$ViewerFindBar$3$3$1(findState);
                composerStartRestartGroup.updateRememberedValue(fileViewerScreenKt$ViewerFindBar$3$3$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            FindAction(forward, strStringResource3, "viewer-find-next", (Function0) ((KFunction) fileViewerScreenKt$ViewerFindBar$3$3$1RememberedValue), composerStartRestartGroup, 390);
            composer2 = composerStartRestartGroup;
            FindAction(MikaIcons.INSTANCE.getClose(), StringResources_androidKt.stringResource(R.string.viewer_find_close, composerStartRestartGroup, 0), "viewer-find-close", function0, composerStartRestartGroup, ((i2 << 3) & 7168) | 390);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.ViewerFindBar$lambda$28(findState, function1, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ViewerFindBar$lambda$14(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewerFindBar$lambda$27$lambda$24$lambda$23$lambda$22$lambda$21(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewerFindBar$lambda$27$lambda$24$lambda$23$lambda$20$lambda$19(FocusManager focusManager, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }

    private static final void FindAction(final ImageVector imageVector, final String str, final String str2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(447170746);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(447170746, i2, -1, "com.wangzan101.mika.ui.viewer.FindAction (FileViewerScreen.kt:313)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), false, str, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null), str2);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            IconKt.m1832Iconww6aTOc(imageVector, str, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(17)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, (i2 & 14) | 384 | (i2 & 112), 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.FindAction$lambda$30(imageVector, str, str2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Pair<Color, Color> findColors(MikaColors mikaColors) {
        return TuplesKt.to(Color.m3832boximpl(Color.m3841copywmQWz5c$default(mikaColors.getWarnSolid(), mikaColors.getIsDark() ? 0.45f : 0.32f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m3832boximpl(mikaColors.getWarnSolid()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MarkdownView(final Loaded.Text text, final FindState findState, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1933090874);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(findState) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1933090874, i2, -1, "com.wangzan101.mika.ui.viewer.MarkdownView (FileViewerScreen.kt:331)");
            }
            Pair<Color, Color> pairFindColors = findColors(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6));
            final long jM3852unboximpl = pairFindColors.component1().m3852unboximpl();
            final long jM3852unboximpl2 = pairFindColors.component2().m3852unboximpl();
            MarkdownTextKt.MarkdownDocument(text.getText(), false, false, ComposableLambdaKt.rememberComposableLambda(-359592138, true, new Function3<List<? extends MdBlock>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt.MarkdownView.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends MdBlock> list, Composer composer2, Integer num) {
                    invoke(list, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.CharSequence] */
                /* JADX WARN: Type inference failed for: r20v0, types: [androidx.compose.runtime.Composer] */
                public final void invoke(List<? extends MdBlock> blocks, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(blocks, "blocks");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-359592138, i3, -1, "com.wangzan101.mika.ui.viewer.MarkdownView.<anonymous> (FileViewerScreen.kt:335)");
                    }
                    String query = findState.getQuery();
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChanged = composer2.changed(query) | composer2.changed(blocks);
                    FindState findState2 = findState;
                    Object objRememberedValue = composer2.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = ViewerFindKt.findInBlocks(blocks, findState2.getQuery());
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    BlockFinds blockFinds = (BlockFinds) objRememberedValue;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChanged2 = composer2.changed(findState) | composer2.changedInstance(blockFinds);
                    FindState findState3 = findState;
                    FileViewerScreenKt$MarkdownView$1$1$1 fileViewerScreenKt$MarkdownView$1$1$1RememberedValue = composer2.rememberedValue();
                    Object findHighlight = null;
                    if (zChanged2 || fileViewerScreenKt$MarkdownView$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        fileViewerScreenKt$MarkdownView$1$1$1RememberedValue = new FileViewerScreenKt$MarkdownView$1$1$1(findState3, blockFinds, null);
                        composer2.updateRememberedValue(fileViewerScreenKt$MarkdownView$1$1$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    EffectsKt.LaunchedEffect(blockFinds, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fileViewerScreenKt$MarkdownView$1$1$1RememberedValue, (Composer) composer2, 0);
                    BlockHit blockHit = (BlockHit) CollectionsKt.getOrNull(blockFinds.getHits(), findState.getIndex());
                    LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composer2, 0, 3);
                    Boolean boolValueOf = Boolean.valueOf(findState.getActive());
                    composer2.startReplaceGroup(-1746271574);
                    boolean zChangedInstance = composer2.changedInstance(blockHit) | composer2.changed(lazyListStateRememberLazyListState) | composer2.changed(text);
                    Loaded.Text text2 = text;
                    FileViewerScreenKt$MarkdownView$1$2$1 fileViewerScreenKt$MarkdownView$1$2$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance || fileViewerScreenKt$MarkdownView$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        fileViewerScreenKt$MarkdownView$1$2$1RememberedValue = new FileViewerScreenKt$MarkdownView$1$2$1(blockHit, lazyListStateRememberLazyListState, text2, null);
                        composer2.updateRememberedValue(fileViewerScreenKt$MarkdownView$1$2$1RememberedValue);
                    }
                    composer2.endReplaceGroup();
                    EffectsKt.LaunchedEffect(blockHit, boolValueOf, (Function2) fileViewerScreenKt$MarkdownView$1$2$1RememberedValue, composer2, 0);
                    String query2 = findState.getQuery();
                    composer2.startReplaceGroup(-1224400529);
                    boolean zChanged3 = composer2.changed(query2) | composer2.changed(blockHit) | composer2.changed(jM3852unboximpl) | composer2.changed(jM3852unboximpl2);
                    FindState findState4 = findState;
                    long j = jM3852unboximpl;
                    long j2 = jM3852unboximpl2;
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (zChanged3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        if (findState4.getQuery().length() != 0) {
                            findHighlight = new FindHighlight(findState4.getQuery(), j, j2, blockHit != null ? blockHit.getText() : null, blockHit != null ? blockHit.getOccurrence() : 0, null);
                        }
                        composer2.updateRememberedValue(findHighlight);
                        objRememberedValue2 = findHighlight;
                    }
                    composer2.endReplaceGroup();
                    CompositionLocalKt.CompositionLocalProvider(MarkdownTextKt.getLocalFindHighlight().provides((FindHighlight) objRememberedValue2), ComposableLambdaKt.rememberComposableLambda(-2122882058, true, new AnonymousClass3(lazyListStateRememberLazyListState, text, blocks), composer2, 54), (Composer) composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$MarkdownView$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: FileViewerScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ List<MdBlock> $blocks;
                    final /* synthetic */ Loaded.Text $l;
                    final /* synthetic */ LazyListState $list;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass3(LazyListState lazyListState, Loaded.Text text, List<? extends MdBlock> list) {
                        this.$list = lazyListState;
                        this.$l = text;
                        this.$blocks = list;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2122882058, i, -1, "com.wangzan101.mika.ui.viewer.MarkdownView.<anonymous>.<anonymous> (FileViewerScreen.kt:348)");
                        }
                        Modifier modifierTestTag = TestTagKt.testTag(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composer, 6)), "viewer.markdown");
                        LazyListState lazyListState = this.$list;
                        float f = 20;
                        PaddingValues paddingValuesM679PaddingValuesa9UjIt4 = PaddingKt.m679PaddingValuesa9UjIt4(Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(24));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(this.$l) | composer.changedInstance(this.$blocks);
                        final Loaded.Text text = this.$l;
                        final List<MdBlock> list = this.$blocks;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$MarkdownView$1$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return FileViewerScreenKt.C17881.AnonymousClass3.invoke$lambda$2$lambda$1(text, list, (LazyListScope) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        LazyDslKt.LazyColumn(modifierTestTag, lazyListState, paddingValuesM679PaddingValuesa9UjIt4, false, horizontalOrVerticalM563spacedBy0680j_4, null, null, false, (Function1) objRememberedValue, composer, CpioConstants.C_ISBLK, 232);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1(Loaded.Text text, final List list, LazyListScope LazyColumn) {
                        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                        if (text.getTruncated()) {
                            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$FileViewerScreenKt.INSTANCE.m9266getLambda$367573723$app_release(), 3, null);
                        }
                        LazyColumn.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$MarkdownView$1$3$invoke$lambda$2$lambda$1$$inlined$itemsIndexed$default$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int i) {
                                list.get(i);
                                return null;
                            }
                        }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$MarkdownView$1$3$invoke$lambda$2$lambda$1$$inlined$itemsIndexed$default$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                                int i3;
                                ComposerKt.sourceInformation(composer, "C188@8866L26:LazyDsl.kt#428nma");
                                if ((i2 & 6) == 0) {
                                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                                } else {
                                    i3 = i2;
                                }
                                if ((i2 & 48) == 0) {
                                    i3 |= composer.changed(i) ? 32 : 16;
                                }
                                if ((i3 & 147) == 146 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1091073711, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                                }
                                MdBlock mdBlock = (MdBlock) list.get(i);
                                composer.startReplaceGroup(-1877725032);
                                MarkdownTextKt.MarkdownBlock(mdBlock, MikaType.INSTANCE.getBody(), composer, 48);
                                composer.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }));
                        return Unit.INSTANCE;
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.MarkdownView$lambda$31(text, findState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlainTextView(final Loaded.Text text, final FindState findState, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-492136658);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(findState) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-492136658, i2, -1, "com.wangzan101.mika.ui.viewer.PlainTextView (FileViewerScreen.kt:366)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            String text2 = text.getText();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(text2);
            ArrayList arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                List listChunked = CollectionsKt.chunked(StringsKt.lines(text.getText()), 200);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
                Iterator it = listChunked.iterator();
                while (it.hasNext()) {
                    arrayList.add(CollectionsKt.joinToString$default((List) it.next(), StringUtils.LF, null, null, 0, null, null, 62, null));
                }
                arrayListRememberedValue = arrayList;
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            }
            List list = (List) arrayListRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            String query = findState.getQuery();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged2 = composerStartRestartGroup.changed(query) | composerStartRestartGroup.changed(list);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = ViewerFindKt.findInChunks(list, findState.getQuery());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            TextFinds textFinds = (TextFinds) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i3 = i2 & 112;
            boolean zChangedInstance = (i3 == 32) | composerStartRestartGroup.changedInstance(textFinds);
            FileViewerScreenKt$PlainTextView$1$1 fileViewerScreenKt$PlainTextView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || fileViewerScreenKt$PlainTextView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileViewerScreenKt$PlainTextView$1$1RememberedValue = new FileViewerScreenKt$PlainTextView$1$1(findState, textFinds, null);
                composerStartRestartGroup.updateRememberedValue(fileViewerScreenKt$PlainTextView$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(textFinds, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fileViewerScreenKt$PlainTextView$1$1RememberedValue, composerStartRestartGroup, 0);
            TextHit textHit = (TextHit) CollectionsKt.getOrNull(textFinds.getHits(), findState.getIndex());
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.mutableStateMapOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(findState.getActive());
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z = i3 == 32;
            FileViewerScreenKt$PlainTextView$2$1 fileViewerScreenKt$PlainTextView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || fileViewerScreenKt$PlainTextView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileViewerScreenKt$PlainTextView$2$1RememberedValue = new FileViewerScreenKt$PlainTextView$2$1(findState, snapshotStateMap, null);
                composerStartRestartGroup.updateRememberedValue(fileViewerScreenKt$PlainTextView$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fileViewerScreenKt$PlainTextView$2$1RememberedValue, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Density density = (Density) objConsume;
            Pair<Color, Color> pairFindColors = findColors(colors);
            long jM3852unboximpl = pairFindColors.component1().m3852unboximpl();
            long jM3852unboximpl2 = pairFindColors.component2().m3852unboximpl();
            Boolean boolValueOf2 = Boolean.valueOf(findState.getActive());
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(textHit) | ((i2 & 14) == 4) | composerStartRestartGroup.changed(lazyListStateRememberLazyListState) | composerStartRestartGroup.changed(density);
            FileViewerScreenKt$PlainTextView$3$1 fileViewerScreenKt$PlainTextView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || fileViewerScreenKt$PlainTextView$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileViewerScreenKt$PlainTextView$3$1RememberedValue = new FileViewerScreenKt$PlainTextView$3$1(textHit, text, lazyListStateRememberLazyListState, density, snapshotStateMap, null);
                composerStartRestartGroup.updateRememberedValue(fileViewerScreenKt$PlainTextView$3$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(textHit, boolValueOf2, (Function2) fileViewerScreenKt$PlainTextView$3$1RememberedValue, composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(-1424373333, true, new AnonymousClass4(lazyListStateRememberLazyListState, text, list, textHit, textFinds, jM3852unboximpl, jM3852unboximpl2, colors, findState, snapshotStateMap), composer2, 54), composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.PlainTextView$lambda$39(text, findState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PlainTextView$4, reason: invalid class name */
    /* JADX INFO: compiled from: FileViewerScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ List<String> $chunks;
        final /* synthetic */ TextHit $current;
        final /* synthetic */ FindState $find;
        final /* synthetic */ TextFinds $finds;
        final /* synthetic */ Loaded.Text $l;
        final /* synthetic */ SnapshotStateMap<Integer, TextLayoutResult> $layouts;
        final /* synthetic */ LazyListState $list;
        final /* synthetic */ long $soft;
        final /* synthetic */ long $strong;

        AnonymousClass4(LazyListState lazyListState, Loaded.Text text, List<String> list, TextHit textHit, TextFinds textFinds, long j, long j2, MikaColors mikaColors, FindState findState, SnapshotStateMap<Integer, TextLayoutResult> snapshotStateMap) {
            this.$list = lazyListState;
            this.$l = text;
            this.$chunks = list;
            this.$current = textHit;
            this.$finds = textFinds;
            this.$soft = j;
            this.$strong = j2;
            this.$c = mikaColors;
            this.$find = findState;
            this.$layouts = snapshotStateMap;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v12 ??, still in use, count: 1, list:
              (r4v12 ?? I:java.lang.Object) from 0x00c5: INVOKE (r23v0 ?? I:androidx.compose.runtime.Composer), (r4v12 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:630)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
            */
        public final void invoke(
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v12 ??, still in use, count: 1, list:
              (r4v12 ?? I:java.lang.Object) from 0x00c5: INVOKE (r23v0 ?? I:androidx.compose.runtime.Composer), (r4v12 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:630)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(Loaded.Text text, final List list, final TextHit textHit, final TextFinds textFinds, final long j, final long j2, final MikaColors mikaColors, final FindState findState, final SnapshotStateMap snapshotStateMap, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            if (text.getTruncated()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$FileViewerScreenKt.INSTANCE.getLambda$153900508$app_release(), 3, null);
            }
            LazyColumn.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PlainTextView$4$invoke$lambda$5$lambda$4$$inlined$itemsIndexed$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    list.get(i);
                    return null;
                }
            }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PlainTextView$4$invoke$lambda$5$lambda$4$$inlined$itemsIndexed$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:34:0x0075  */
                public final void invoke(LazyItemScope lazyItemScope, final int i, Composer composer, int i2) {
                    int i3;
                    IntRange range;
                    ComposerKt.sourceInformation(composer, "C188@8866L26:LazyDsl.kt#428nma");
                    if ((i2 & 6) == 0) {
                        i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                    } else {
                        i3 = i2;
                    }
                    if ((i2 & 48) == 0) {
                        i3 |= composer.changed(i) ? 32 : 16;
                    }
                    if ((i3 & 147) == 146 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1091073711, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                    }
                    String str = (String) list.get(i);
                    composer.startReplaceGroup(-827603692);
                    TextHit textHit2 = textHit;
                    if (textHit2 == null) {
                        range = null;
                    } else {
                        if (textHit2.getChunk() != i) {
                            textHit2 = null;
                        }
                        if (textHit2 != null) {
                            range = textHit2.getRange();
                        } else {
                            range = null;
                        }
                    }
                    List<IntRange> listEmptyList = textFinds.getByChunk().get(Integer.valueOf(i));
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List<IntRange> list2 = listEmptyList;
                    composer.startReplaceGroup(-1224400529);
                    boolean zChanged = composer.changed(str) | composer.changed(list2) | composer.changed(range) | composer.changed(j) | composer.changed(j2);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = FileViewerScreenKt.m9278withFindjZ3TX3s(str, list2, range, j, j2);
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    AnnotatedString annotatedString = (AnnotatedString) objRememberedValue;
                    composer.endReplaceGroup();
                    TextStyle textStyle = FileViewerScreenKt.MonoText;
                    long ink = mikaColors.getInk();
                    composer.startReplaceGroup(-1746271574);
                    boolean zChanged2 = ((((i3 & 112) ^ 48) > 32 && composer.changed(i)) || (i3 & 48) == 32) | composer.changed(findState);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final FindState findState2 = findState;
                        final SnapshotStateMap snapshotStateMap2 = snapshotStateMap;
                        objRememberedValue2 = (Function1) new Function1<TextLayoutResult, Unit>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PlainTextView$4$1$1$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
                                invoke2(textLayoutResult);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextLayoutResult it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (findState2.getActive()) {
                                    snapshotStateMap2.put(Integer.valueOf(i), it);
                                }
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    TextKt.m2376TextIbK3jfQ(annotatedString, null, ink, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, (Function1) objRememberedValue2, textStyle, composer, 0, 12582912, 65530);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$FileViewerScreenKt.INSTANCE.m9265getLambda$1294674793$app_release(), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: withFind-jZ3TX3s, reason: not valid java name */
    public static final AnnotatedString m9278withFindjZ3TX3s(String str, List<IntRange> list, IntRange intRange, long j, long j2) {
        if (list.isEmpty()) {
            return new AnnotatedString(str, null, null, 6, null);
        }
        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
        builder.append(str);
        for (IntRange intRange2 : list) {
            builder.addStyle(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, Intrinsics.areEqual(intRange2, intRange) ? j2 : j, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 63487, (DefaultConstructorMarker) null), intRange2.getFirst(), intRange2.getLast() + 1);
        }
        return builder.toAnnotatedString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HtmlView(final String str, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(972315286);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(972315286, i2, -1, "com.wangzan101.mika.ui.viewer.HtmlView (FileViewerScreen.kt:416)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FileViewerScreenKt.HtmlView$lambda$44$lambda$43(str, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)), "viewer.html");
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FileViewerScreenKt.HtmlView$lambda$46$lambda$45((WebView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            AndroidView_androidKt.AndroidView(function1, modifierTestTag, null, (Function1) objRememberedValue2, null, composerStartRestartGroup, 3072, 20);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.HtmlView$lambda$47(str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView HtmlView$lambda$44$lambda$43(String str, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WebView webView = new WebView(ctx);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(false);
        webView.setBackgroundColor(-1);
        webView.loadDataWithBaseURL(null, str, "text/html", "utf-8", null);
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HtmlView$lambda$46$lambda$45(WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.destroy();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PictureView(final Bitmap bitmap, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1091007459);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(bitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1091007459, i2, -1, "com.wangzan101.mika.ui.viewer.PictureView (FileViewerScreen.kt:437)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Zoom();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Zoom zoom = (Zoom) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(bitmap);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ImageBitmap imageBitmap = (ImageBitmap) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)), "viewer.image");
            composerStartRestartGroup.startReplaceGroup(5004770);
            FileViewerScreenKt$PictureView$1$1 fileViewerScreenKt$PictureView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (fileViewerScreenKt$PictureView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileViewerScreenKt$PictureView$1$1RememberedValue = new FileViewerScreenKt$PictureView$1$1(zoom, null);
                composerStartRestartGroup.updateRememberedValue(fileViewerScreenKt$PictureView$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            ImageKt.m294Image5hnEew(imageBitmap, null, zoomable(SuspendingPointerInputFilterKt.pointerInput(modifierTestTag, zoom, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) fileViewerScreenKt$PictureView$1$1RememberedValue), zoom, true), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, 24624, 232);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.PictureView$lambda$51(bitmap, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PdfView(final Uri uri, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1155563476);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(uri) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1155563476, i2, -1, "com.wangzan101.mika.ui.viewer.PdfView (FileViewerScreen.kt:482)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(uri);
            FileViewerScreenKt$PdfView$doc$2$1 fileViewerScreenKt$PdfView$doc$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || fileViewerScreenKt$PdfView$doc$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fileViewerScreenKt$PdfView$doc$2$1RememberedValue = new FileViewerScreenKt$PdfView$doc$2$1(context, uri, null);
                composerStartRestartGroup.updateRememberedValue(fileViewerScreenKt$PdfView$doc$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Result<PdfDoc> resultPdfView$lambda$53 = PdfView$lambda$53(SnapshotStateKt.produceState((Object) null, uri, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) fileViewerScreenKt$PdfView$doc$2$1RememberedValue, composerStartRestartGroup, ((i2 << 3) & 112) | 6));
            if (resultPdfView$lambda$53 == null) {
                composerStartRestartGroup.startReplaceGroup(-1900013475);
                Loading(composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (Result.m9755isFailureimpl(resultPdfView$lambda$53.getValue())) {
                composerStartRestartGroup.startReplaceGroup(-1900012362);
                Failure(StringResources_androidKt.stringResource(R.string.viewer_read_error, composerStartRestartGroup, 0), function0, null, composerStartRestartGroup, i2 & 112, 4);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1900009748);
                Object value = resultPdfView$lambda$53.getValue();
                ResultKt.throwOnFailure(value);
                PdfPages((PdfDoc) value, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.PdfView$lambda$54(uri, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void PdfPages(final PdfDoc pdfDoc, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-121647575);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(pdfDoc) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-121647575, i2, -1, "com.wangzan101.mika.ui.viewer.PdfPages (FileViewerScreen.kt:500)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            final LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Zoom();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Zoom zoom = (Zoom) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(FileViewerScreenKt.currentPage(lazyListStateRememberLazyListState));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            State state = (State) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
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
            Modifier modifierZoomable = zoomable(TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "viewer.pdf"), zoom, false);
            float f = 8;
            PaddingValues paddingValuesM679PaddingValuesa9UjIt4 = PaddingKt.m679PaddingValuesa9UjIt4(Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(64));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(pdfDoc);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FileViewerScreenKt.PdfPages$lambda$62$lambda$61$lambda$60(pdfDoc, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierZoomable, lazyListStateRememberLazyListState, paddingValuesM679PaddingValuesa9UjIt4, false, horizontalOrVerticalM563spacedBy0680j_4, null, null, false, (Function1) objRememberedValue3, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
            composerStartRestartGroup.startReplaceGroup(-1937306116);
            if (pdfDoc.getSizes().isEmpty()) {
                composer2 = composerStartRestartGroup;
            } else {
                float f2 = 12;
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g((PdfPages$lambda$58(state) + 1) + LearnBuffer.LINE_BREAK + pdfDoc.getSizes().size(), PaddingKt.m684paddingVpY3zN4(BackgroundKt.m237backgroundbw27NRU(PaddingKt.m687paddingqDBjuR0$default(WindowInsetsPaddingKt.windowInsetsPadding(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f2), 7, null), Color.m3841copywmQWz5c$default(colors.getInk(), 0.72f, 0.0f, 0.0f, 0.0f, 14, null), MikaShapes.INSTANCE.getPill()), Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(4)), colors.getBg(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, 0, 1572864, 65528);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.PdfPages$lambda$63(pdfDoc, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PdfPages$lambda$62$lambda$61$lambda$60(final PdfDoc pdfDoc, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<IntSize> sizes = pdfDoc.getSizes();
        LazyColumn.items(sizes.size(), null, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PdfPages$lambda$62$lambda$61$lambda$60$$inlined$itemsIndexed$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                sizes.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PdfPages$lambda$62$lambda$61$lambda$60$$inlined$itemsIndexed$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "C188@8866L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1091073711, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                long packedValue = ((IntSize) sizes.get(i)).getPackedValue();
                composer.startReplaceGroup(-440961661);
                FileViewerScreenKt.m9275PdfPagejw68sR4(pdfDoc, i, packedValue, composer, i3 & 112);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int currentPage(LazyListState lazyListState) {
        LazyListItemInfo lazyListItemInfoPrevious;
        LazyListLayoutInfo layoutInfo = lazyListState.getLayoutInfo();
        int viewportStartOffset = (layoutInfo.getViewportStartOffset() + layoutInfo.getViewportEndOffset()) / 2;
        List<LazyListItemInfo> visibleItemsInfo = layoutInfo.getVisibleItemsInfo();
        ListIterator<LazyListItemInfo> listIterator = visibleItemsInfo.listIterator(visibleItemsInfo.size());
        do {
            if (!listIterator.hasPrevious()) {
                lazyListItemInfoPrevious = null;
                break;
            }
            lazyListItemInfoPrevious = listIterator.previous();
        } while (lazyListItemInfoPrevious.getOffset() > viewportStartOffset);
        LazyListItemInfo lazyListItemInfo = lazyListItemInfoPrevious;
        return lazyListItemInfo != null ? lazyListItemInfo.getIndex() : lazyListState.getFirstVisibleItemIndex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: PdfPage-jw68sR4, reason: not valid java name */
    public static final void m9275PdfPagejw68sR4(final PdfDoc pdfDoc, final int i, final long j, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1109684067);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(pdfDoc) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1109684067, i3, -1, "com.wangzan101.mika.ui.viewer.PdfPage (FileViewerScreen.kt:533)");
            }
            BoxWithConstraintsKt.BoxWithConstraints(BorderKt.m250borderxT4_qwU$default(BackgroundKt.m238backgroundbw27NRU$default(AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), IntSize.m6472getWidthimpl(j) / RangesKt.coerceAtLeast(IntSize.m6471getHeightimpl(j), 1), false, 2, null), Color.INSTANCE.m3879getWhite0d7_KjU(), null, 2, null), Dp.m6302constructorimpl((float) 0.5d), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getEdge(), null, 4, null), null, false, ComposableLambdaKt.rememberComposableLambda(-94673145, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PdfPage$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, Integer num) {
                    invoke(boxWithConstraintsScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer composer2, int i4) {
                    int i5;
                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i4 & 6) == 0) {
                        i5 = (composer2.changed(BoxWithConstraints) ? 4 : 2) | i4;
                    } else {
                        i5 = i4;
                    }
                    if ((i5 & 19) == 18 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-94673145, i5, -1, "com.wangzan101.mika.ui.viewer.PdfPage.<anonymous> (FileViewerScreen.kt:539)");
                    }
                    int iM6255getMaxWidthimpl = Constraints.m6255getMaxWidthimpl(BoxWithConstraints.mo590getConstraintsmsEJaDk());
                    PdfDoc pdfDoc2 = pdfDoc;
                    Integer numValueOf = Integer.valueOf(i);
                    Integer numValueOf2 = Integer.valueOf(iM6255getMaxWidthimpl);
                    composer2.startReplaceGroup(-1746271574);
                    boolean zChanged = composer2.changed(iM6255getMaxWidthimpl) | composer2.changedInstance(pdfDoc) | composer2.changed(i);
                    PdfDoc pdfDoc3 = pdfDoc;
                    int i6 = i;
                    Object objRememberedValue = composer2.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = (Function2) new FileViewerScreenKt$PdfPage$1$bitmap$2$1(iM6255getMaxWidthimpl, pdfDoc3, i6, null);
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer2.endReplaceGroup();
                    Bitmap bitmapInvoke$lambda$1 = invoke$lambda$1(SnapshotStateKt.produceState(null, pdfDoc2, numValueOf, numValueOf2, (Function2) objRememberedValue, composer2, 6));
                    if (bitmapInvoke$lambda$1 != null) {
                        int i7 = i;
                        composer2.startReplaceGroup(5004770);
                        boolean zChanged2 = composer2.changed(bitmapInvoke$lambda$1);
                        Object objRememberedValue2 = composer2.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmapInvoke$lambda$1);
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        composer2.endReplaceGroup();
                        ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue2, StringResources_androidKt.stringResource(R.string.viewer_page, new Object[]{Integer.valueOf(i7 + 1)}, composer2, 0), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, 0.0f, null, 0, composer2, 384, 248);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                private static final Bitmap invoke$lambda$1(State<Bitmap> state) {
                    return state.getValue();
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.PdfPage_jw68sR4$lambda$65(pdfDoc, i, j, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$zoomable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileViewerScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.viewer.FileViewerScreenKt$zoomable$1", f = "FileViewerScreen.kt", i = {}, l = {581}, m = "invokeSuspend", n = {}, s = {})
    static final class C17891 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $panWithOneFinger;
        final /* synthetic */ Zoom $zoom;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17891(boolean z, Zoom zoom, Continuation<? super C17891> continuation) {
            super(2, continuation);
            this.$panWithOneFinger = z;
            this.$zoom = zoom;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17891 c17891 = new C17891(this.$panWithOneFinger, this.$zoom, continuation);
            c17891.L$0 = obj;
            return c17891;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
            return ((C17891) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$zoomable$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: FileViewerScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.ui.viewer.FileViewerScreenKt$zoomable$1$1", f = "FileViewerScreen.kt", i = {0, 1}, l = {582, 584}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0"})
        static final class C02871 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $panWithOneFinger;
            final /* synthetic */ Zoom $zoom;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02871(boolean z, Zoom zoom, Continuation<? super C02871> continuation) {
                super(2, continuation);
                this.$panWithOneFinger = z;
                this.$zoom = zoom;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02871 c02871 = new C02871(this.$panWithOneFinger, this.$zoom, continuation);
                c02871.L$0 = obj;
                return c02871;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                return ((C02871) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
            /* JADX WARN: Code duplicated, block: B:54:0x00f3 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:55:0x00db A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:56:? A[LOOP:0: B:46:0x00e1->B:56:?, LOOP_END, SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004c -> B:16:0x004f). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    Method dump skipped, instruction units count: 249
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.ui.viewer.FileViewerScreenKt.C17891.C02871.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (ForEachGestureKt.awaitEachGesture((PointerInputScope) this.L$0, new C02871(this.$panWithOneFinger, this.$zoom, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private static final Modifier zoomable(Modifier modifier, final Zoom zoom, boolean z) {
        return GraphicsLayerModifierKt.graphicsLayer(SuspendingPointerInputFilterKt.pointerInput(modifier, zoom, new C17891(z, zoom, null)), new Function1() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileViewerScreenKt.zoomable$lambda$66(zoom, (GraphicsLayerScope) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zoomable$lambda$66(Zoom zoom, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(zoom.getScale());
        graphicsLayer.setScaleY(zoom.getScale());
        graphicsLayer.setTranslationX(Offset.m3601getXimpl(zoom.m9280getOffsetF1C5BW0()));
        graphicsLayer.setTranslationY(Offset.m3602getYimpl(zoom.m9280getOffsetF1C5BW0()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Loading(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1778834763);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1778834763, i, -1, "com.wangzan101.mika.ui.viewer.Loading (FileViewerScreen.kt:602)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "viewer.loading");
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            ProgressIndicatorKt.m2049CircularProgressIndicatorLxG7B9w(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(28)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), Dp.m6302constructorimpl((float) 2.5d), 0L, 0, composerStartRestartGroup, 390, 24);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.Loading$lambda$68(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:57:0x012e  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void Failure(final String str, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1688280277);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1688280277, i3, -1, "com.wangzan101.mika.ui.viewer.Failure (FileViewerScreen.kt:609)");
                }
                Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(32), 0.0f, 2, null);
                Arrangement.Vertical verticalM565spacedByD5KLDUw = Arrangement.INSTANCE.m565spacedByD5KLDUw(Dp.m6302constructorimpl(16), Alignment.INSTANCE.getCenterVertically());
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM565spacedByD5KLDUw, centerHorizontally, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                Modifier modifier5 = modifier3;
                TextKt.m2375Text4IGK_g(str, (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, i3 & 14, 1572864, 65018);
                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.viewer_open_elsewhere, composerStartRestartGroup, 0), function0, null, ButtonKind.Secondary, ButtonSize.Medium, false, composerStartRestartGroup, (i3 & 112) | 27648, 36);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FileViewerScreenKt.Failure$lambda$70(str, function0, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) == 146) {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1688280277, i3, -1, "com.wangzan101.mika.ui.viewer.Failure (FileViewerScreen.kt:609)");
            }
            Modifier modifierM685paddingVpY3zN4$default2 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(32), 0.0f, 2, null);
            Arrangement.Vertical verticalM565spacedByD5KLDUw2 = Arrangement.INSTANCE.m565spacedByD5KLDUw(Dp.m6302constructorimpl(16), Alignment.INSTANCE.getCenterVertically());
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(verticalM565spacedByD5KLDUw2, centerHorizontally2, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            Modifier modifier6 = modifier3;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, i3 & 14, 1572864, 65018);
            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.viewer_open_elsewhere, composerStartRestartGroup, 0), function0, null, ButtonKind.Secondary, ButtonSize.Medium, false, composerStartRestartGroup, (i3 & 112) | 27648, 36);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier6;
        } else {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1688280277, i3, -1, "com.wangzan101.mika.ui.viewer.Failure (FileViewerScreen.kt:609)");
            }
            Modifier modifierM685paddingVpY3zN4$default3 = PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), Dp.m6302constructorimpl(32), 0.0f, 2, null);
            Arrangement.Vertical verticalM565spacedByD5KLDUw3 = Arrangement.INSTANCE.m565spacedByD5KLDUw(Dp.m6302constructorimpl(16), Alignment.INSTANCE.getCenterVertically());
            Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(verticalM565spacedByD5KLDUw3, centerHorizontally3, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM685paddingVpY3zN4$default3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            Modifier modifier7 = modifier3;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, i3 & 14, 1572864, 65018);
            ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.viewer_open_elsewhere, composerStartRestartGroup, 0), function0, null, ButtonKind.Secondary, ButtonSize.Medium, false, composerStartRestartGroup, (i3 & 112) | 27648, 36);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.Failure$lambda$70(str, function0, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TruncatedNote(Modifier modifier, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-330747880);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i3 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-330747880, i3, -1, "com.wangzan101.mika.ui.viewer.TruncatedNote (FileViewerScreen.kt:621)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.viewer_truncated, composerStartRestartGroup, 0), modifier3, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, (i3 << 3) & 112, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileViewerScreenKt.TruncatedNote$lambda$71(modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result<Loaded> FileViewerScreen$lambda$6(State<? extends Result<? extends Loaded>> state) {
        return (Result) state.getValue();
    }

    private static final Result<PdfDoc> PdfView$lambda$53(State<Result<PdfDoc>> state) {
        return state.getValue();
    }

    private static final int PdfPages$lambda$58(State<Integer> state) {
        return state.getValue().intValue();
    }

    static {
        TextStyle hint = MikaType.INSTANCE.getHint();
        MonoText = hint.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? hint.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? hint.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint.platformStyle : null, (16777183 & 1048576) != 0 ? hint.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint.paragraphStyle.getTextMotion() : null);
    }
}
