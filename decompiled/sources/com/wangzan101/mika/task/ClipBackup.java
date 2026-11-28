package com.wangzan101.mika.task;

import com.wangzan101.mika.settings.KeyCipher;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: TaskRecovery.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010J\u0006\u0010\u0011\u001a\u00020\u0007R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/task/ClipBackup;", "", "read", "Lkotlin/Function0;", "", "write", "Lkotlin/Function1;", "", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/settings/KeyCipher;)V", "save", "original", "ours", "load", "Lkotlin/Pair;", "clear", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClipBackup {
    public static final int $stable = 8;
    private final KeyCipher cipher;
    private final Function0<String> read;
    private final Function1<String, Unit> write;

    /* JADX WARN: Multi-variable type inference failed */
    public ClipBackup(Function0<String> read, Function1<? super String, Unit> write, KeyCipher cipher) {
        Intrinsics.checkNotNullParameter(read, "read");
        Intrinsics.checkNotNullParameter(write, "write");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.read = read;
        this.write = write;
        this.cipher = cipher;
    }

    public final Pair<String, String> load() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ClipBackup clipBackup = this;
            String strInvoke = this.read.invoke();
            if (strInvoke == null) {
                return null;
            }
            Json.Companion companion2 = Json.INSTANCE;
            KeyCipher keyCipher = this.cipher;
            byte[] bArrDecode = Base64.getDecoder().decode(strInvoke);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            JsonObject jsonObject = JsonElementKt.getJsonObject(companion2.parseToJsonElement(new String(keyCipher.decrypt(bArrDecode), Charsets.UTF_8)));
            objM9749constructorimpl = Result.m9749constructorimpl(TuplesKt.to(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "original")).getContent(), JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "ours")).getContent()));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Pair) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final void clear() {
        this.write.invoke(null);
    }

    public final void save(String original, String ours) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(ours, "ours");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "original", original);
        JsonElementBuildersKt.put(jsonObjectBuilder, "ours", ours);
        byte[] bytes = jsonObjectBuilder.build().toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        this.write.invoke(Base64.getEncoder().encodeToString(this.cipher.encrypt(bytes)));
    }
}
