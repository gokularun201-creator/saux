package com.wangzan101.mika.cap.phone.sms;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$1$1$$ExternalSyntheticBackportWithForwarding0;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginScope;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginWindow;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: compiled from: AndroidSmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/wangzan101/mika/cap/phone/sms/AndroidSmsLogin$receive$2$receiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSmsLogin$receive$2$receiver$1 extends BroadcastReceiver {
    final /* synthetic */ Function0<Boolean> $authorized;
    final /* synthetic */ AtomicReference<char[]> $owned;
    final /* synthetic */ CompletableDeferred<Unit> $pending;
    final /* synthetic */ SmsLoginScope $scope;
    final /* synthetic */ long $started;
    final /* synthetic */ SmsLoginWindow $window;

    AndroidSmsLogin$receive$2$receiver$1(CompletableDeferred<Unit> completableDeferred, Function0<Boolean> function0, SmsLoginWindow smsLoginWindow, AtomicReference<char[]> atomicReference, long j, SmsLoginScope smsLoginScope) {
        this.$pending = completableDeferred;
        this.$authorized = function0;
        this.$window = smsLoginWindow;
        this.$owned = atomicReference;
        this.$started = j;
        this.$scope = smsLoginScope;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.provider.Telephony.SMS_RECEIVED") && this.$pending.isActive() && this.$authorized.invoke().booleanValue()) {
            try {
                SmsMessage[] messagesFromIntent = Telephony.Sms.Intents.getMessagesFromIntent(intent);
                Intrinsics.checkNotNull(messagesFromIntent);
                if (messagesFromIntent.length != 0 && messagesFromIntent.length <= 10) {
                    long j = this.$started;
                    SmsLoginScope smsLoginScope = this.$scope;
                    for (SmsMessage smsMessage : messagesFromIntent) {
                        long j2 = 1000;
                        i = (smsMessage.getTimestampMillis() >= (j / j2) * j2 && Intrinsics.areEqual(smsMessage.getOriginatingAddress(), smsLoginScope.getSender())) ? i + 1 : 0;
                        return;
                    }
                    SmsLoginWindow smsLoginWindow = this.$window;
                    String originatingAddress = ((SmsMessage) ArraysKt.first(messagesFromIntent)).getOriginatingAddress();
                    String str = originatingAddress == null ? "" : originatingAddress;
                    String strJoinToString$default = ArraysKt.joinToString$default(messagesFromIntent, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$receive$2$receiver$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AndroidSmsLogin$receive$2$receiver$1.onReceive$lambda$1((SmsMessage) obj);
                        }
                    }, 30, (Object) null);
                    if (messagesFromIntent.length != 0) {
                        long timestampMillis = messagesFromIntent[0].getTimestampMillis();
                        int lastIndex = ArraysKt.getLastIndex(messagesFromIntent);
                        int i2 = 1;
                        if (1 <= lastIndex) {
                            while (true) {
                                long timestampMillis2 = messagesFromIntent[i2].getTimestampMillis();
                                if (timestampMillis > timestampMillis2) {
                                    timestampMillis = timestampMillis2;
                                }
                                if (i2 == lastIndex) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        char[] cArrAccept = smsLoginWindow.accept(str, strJoinToString$default, timestampMillis, System.currentTimeMillis());
                        if (cArrAccept == null) {
                            return;
                        }
                        if (VoiceBriefingController$start$job$1$1$1$$ExternalSyntheticBackportWithForwarding0.m(this.$owned, null, cArrAccept)) {
                            this.$pending.complete(Unit.INSTANCE);
                            return;
                        } else {
                            ArraysKt.fill$default(cArrAccept, (char) 0, 0, 0, 6, (Object) null);
                            return;
                        }
                    }
                    throw new NoSuchElementException();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onReceive$lambda$1(SmsMessage smsMessage) {
        String messageBody = smsMessage.getMessageBody();
        if (messageBody == null) {
            messageBody = "";
        }
        return messageBody;
    }
}
