package com.wangzan101.mika.takeover;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;

/* JADX INFO: compiled from: TakeoverActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/takeover/TakeoverActivity;", "Landroid/app/Activity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TakeoverActivity extends Activity {
    public static final int $stable = 8;

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Integer numValueOf;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent != null) {
            numValueOf = Integer.valueOf(intent.getIntExtra(TaskService.EXTRA_WAIT_KEY, -1));
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        Intent intent2 = getIntent();
        String stringExtra = intent2 != null ? intent2.getStringExtra(TaskService.EXTRA_RUN) : null;
        Intent intent3 = getIntent();
        String action = intent3 != null ? intent3.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -1486539433:
                    if (action.equals(TaskService.ACTION_HAND_BACK)) {
                        TaskService.INSTANCE.handBack(this, numValueOf, stringExtra);
                    }
                    break;
                case -702910753:
                    if (action.equals(TaskService.ACTION_SKIP)) {
                        TaskService.INSTANCE.skip(this, numValueOf, stringExtra);
                    }
                    break;
                case -39663572:
                    if (action.equals(TaskService.ACTION_TAKE_OVER)) {
                        TaskService.INSTANCE.takeOver(this, numValueOf, stringExtra);
                    }
                    break;
                case 272184837:
                    if (action.equals(TaskService.ACTION_FINISHED_MYSELF)) {
                        TaskService.INSTANCE.finishedMyself(this, numValueOf, stringExtra);
                    }
                    break;
            }
        }
        finish();
    }
}
