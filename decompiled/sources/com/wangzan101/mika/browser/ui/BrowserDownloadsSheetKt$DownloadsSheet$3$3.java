package com.wangzan101.mika.browser.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.browser.BrowserDownload;
import com.wangzan101.mika.browser.BrowserDownloads;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: BrowserDownloadsSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class BrowserDownloadsSheetKt$DownloadsSheet$3$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<BrowserDownload> $deleting$delegate;
    final /* synthetic */ BrowserDownloads $downloads;
    final /* synthetic */ BrowserDownload $item;
    final /* synthetic */ MutableState<List<BrowserDownload>> $items$delegate;

    BrowserDownloadsSheetKt$DownloadsSheet$3$3(BrowserDownloads browserDownloads, BrowserDownload browserDownload, MutableState<List<BrowserDownload>> mutableState, MutableState<BrowserDownload> mutableState2) {
        this.$downloads = browserDownloads;
        this.$item = browserDownload;
        this.$items$delegate = mutableState;
        this.$deleting$delegate = mutableState2;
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
            ComposerKt.traceEventStart(1133187854, i, -1, "com.wangzan101.mika.browser.ui.DownloadsSheet.<anonymous>.<anonymous> (BrowserDownloadsSheet.kt:123)");
        }
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$downloads) | composer.changed(this.$item);
        final BrowserDownloads browserDownloads = this.$downloads;
        final BrowserDownload browserDownload = this.$item;
        final MutableState<List<BrowserDownload>> mutableState = this.$items$delegate;
        final MutableState<BrowserDownload> mutableState2 = this.$deleting$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$DownloadsSheet$3$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BrowserDownloadsSheetKt$DownloadsSheet$3$3.invoke$lambda$2$lambda$1(browserDownloads, browserDownload, mutableState, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$BrowserDownloadsSheetKt.INSTANCE.m6792getLambda$1539603637$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(BrowserDownloads browserDownloads, BrowserDownload browserDownload, MutableState mutableState, MutableState mutableState2) {
        browserDownloads.remove(browserDownload.getId());
        List listDownloadsSheet$lambda$1 = BrowserDownloadsSheetKt.DownloadsSheet$lambda$1(mutableState);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listDownloadsSheet$lambda$1) {
            if (((BrowserDownload) obj).getId() != browserDownload.getId()) {
                arrayList.add(obj);
            }
        }
        BrowserDownloadsSheetKt.DownloadsSheet$lambda$2(mutableState, arrayList);
        BrowserDownloadsSheetKt.DownloadsSheet$lambda$8(mutableState2, null);
        return Unit.INSTANCE;
    }
}
