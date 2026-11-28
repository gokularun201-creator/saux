package com.wangzan101.mika.core.cap.image;

import com.wangzan101.mika.core.model.ImageAspect;
import com.wangzan101.mika.core.model.ImageError;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ImageTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aJ\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0002\u001a\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"GALLERY_CONFIRM_APP", "", "result", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "port", "Lcom/wangzan101/mika/core/cap/image/ImagePort;", "cap", "Lcom/wangzan101/mika/core/cap/image/ImageCapability;", "stored", "", "Lcom/wangzan101/mika/core/cap/image/StoredImage;", "bytes", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "revised", "failure", "e", "", "aspectOf", "Lcom/wangzan101/mika/core/model/ImageAspect;", "wire", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ImageToolsKt {
    private static final String GALLERY_CONFIRM_APP = "mika:gallery";

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution result(final ImagePort imagePort, final ImageCapability imageCapability, final List<StoredImage> list, List<byte[]> list2, ToolContext toolContext, final List<String> list3) {
        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.image.ImageToolsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageToolsKt.result$lambda$3(imagePort, imageCapability, list3, list, (JsonObjectBuilder) obj);
            }
        }), null, null, null, null, toolContext.getConfig().getVisionEnabled() ? list2 : CollectionsKt.emptyList(), null, null, null, null, null, 0L, null, null, 16350, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit result$lambda$3(ImagePort imagePort, ImageCapability imageCapability, List list, final List list2, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, ProviderStore.USE_MODEL, imagePort.getModelName());
        JsonElementBuildersKt.put(okObj, "taskUsed", Integer.valueOf(imageCapability.used()));
        JsonElementBuildersKt.put(okObj, "taskLimit", Integer.valueOf(imageCapability.getMaxPerTask()));
        if (!list.isEmpty()) {
            String strJoinToString$default = (String) CollectionsKt.singleOrNull(list);
            if (strJoinToString$default == null) {
                strJoinToString$default = CollectionsKt.joinToString$default(list, StringUtils.LF, null, null, 0, null, null, 62, null);
            }
            JsonElementBuildersKt.put(okObj, "revisedPrompt", strJoinToString$default);
        }
        JsonElementBuildersKt.putJsonArray(okObj, "images", new Function1() { // from class: com.wangzan101.mika.core.cap.image.ImageToolsKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageToolsKt.result$lambda$3$lambda$2(list2, (JsonArrayBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit result$lambda$3$lambda$2(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final StoredImage storedImage = (StoredImage) it.next();
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.core.cap.image.ImageToolsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageToolsKt.result$lambda$3$lambda$2$lambda$1$lambda$0(storedImage, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit result$lambda$3$lambda$2$lambda$1$lambda$0(StoredImage storedImage, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "path", storedImage.getPath());
        JsonElementBuildersKt.put(addJsonObject, "bytes", Integer.valueOf(storedImage.getBytes()));
        JsonElementBuildersKt.put(addJsonObject, "width", Integer.valueOf(storedImage.getWidth()));
        JsonElementBuildersKt.put(addJsonObject, "height", Integer.valueOf(storedImage.getHeight()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution failure(Throwable th) {
        String strTake;
        if (th instanceof ImageError.Unsupported) {
            String message = th.getMessage();
            if (message == null) {
                message = "This image model does not support that request.";
            }
            return ToolResultsKt.fail$default("image_unsupported", message, false, 4, null);
        }
        if (th instanceof ImageError.BadImage) {
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = "The image service returned something that is not an image.";
            }
            return ToolResultsKt.fail$default("image_bad_response", message2, false, 4, null);
        }
        if (th instanceof ImageError.TooLarge) {
            return ToolResultsKt.fail$default("image_too_large", "The image is larger than 20 MB; make a smaller one or choose another model.", false, 4, null);
        }
        if (th instanceof ModelError.Auth) {
            return ToolResultsKt.fail("image_auth_failed", "The image service rejected the API key or does not allow this model. Check Settings › Image model.", false);
        }
        if (th instanceof ModelError.QuotaExceeded) {
            return ToolResultsKt.fail("image_quota_exceeded", "The image service's quota is used up. Tell the user; do not retry.", false);
        }
        if (th instanceof ModelError.RateLimited) {
            return ToolResultsKt.fail$default("image_rate_limited", "The image service is rate limiting. Wait a little, then try once more if the task still needs it.", false, 4, null);
        }
        if (th instanceof ModelError.ContentRefused) {
            return ToolResultsKt.fail$default("image_content_filtered", "The image service refused this content. Rephrase the request or ask the user; do not try to bypass the filter.", false, 4, null);
        }
        if (th instanceof ModelError.ModelNotFound) {
            return ToolResultsKt.fail("image_model_missing", "The image service does not have this model. Check the model name in Settings › Image model.", false);
        }
        if (th instanceof ModelError.ModelNotAvailable) {
            return ToolResultsKt.fail("image_model_unavailable", "This account cannot use this image model. Check Settings › Image model or the provider's console.", false);
        }
        if ((th instanceof ModelError.Network) || (th instanceof ModelError.Proxy)) {
            return ToolResultsKt.fail$default("image_network_failed", "Could not reach the image service. Check the network or proxy, then try again.", false, 4, null);
        }
        if (th instanceof ModelError.Server) {
            return ToolResultsKt.fail$default("image_server_error", "The image service had a server error. Try again later.", false, 4, null);
        }
        if (th instanceof ModelError.BadResponse) {
            String message3 = th.getMessage();
            if (message3 == null) {
                message3 = "bad response";
            }
            return ToolResultsKt.fail$default("image_bad_response", "The image service returned something unreadable (" + message3 + ").", false, 4, null);
        }
        String message4 = th.getMessage();
        if (message4 == null || (strTake = StringsKt.take(message4, 300)) == null) {
            strTake = "Image generation failed.";
        }
        return ToolResultsKt.fail$default("image_failed", strTake, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageAspect aspectOf(String str) throws ArgError {
        ImageAspect next;
        if (str == null) {
            return ImageAspect.Square;
        }
        Iterator<ImageAspect> it = ImageAspect.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(next.getWire(), str));
        ImageAspect imageAspect = next;
        if (imageAspect != null) {
            return imageAspect;
        }
        throw new ArgError("aspect", "must be one of " + CollectionsKt.joinToString$default(ImageAspect.getEntries(), " | ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.image.ImageToolsKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageToolsKt.aspectOf$lambda$5((ImageAspect) obj);
            }
        }, 30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence aspectOf$lambda$5(ImageAspect it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWire();
    }
}
