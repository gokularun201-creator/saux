package com.wangzan101.mika.pocket;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PocketGuardManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH\u0002J(\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0015H\u0014J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!H\u0014J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/pocket/GuardView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "dismiss", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "paint", "Landroid/graphics/Paint;", "startX", "", "currentX", "dragging", "", "onInitializeAccessibilityNodeInfo", "info", "Landroid/view/accessibility/AccessibilityNodeInfo;", "performAccessibilityAction", "action", "", "arguments", "Landroid/os/Bundle;", "dp", "n", "onSizeChanged", "w", "h", "oldw", "oldh", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class GuardView extends View {
    private float currentX;
    private final Function0<Unit> dismiss;
    private boolean dragging;
    private final Paint paint;
    private float startX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuardView(Context context, Function0<Unit> dismiss) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        this.dismiss = dismiss;
        this.paint = new Paint(1);
        setContentDescription(UiTextKt.tr(R.string.pocket_guard_exit, new Object[0]));
        setFocusable(true);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        info.setClickable(true);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int action, Bundle arguments) {
        if (action == 16) {
            this.dismiss.invoke();
            return true;
        }
        return super.performAccessibilityAction(action, arguments);
    }

    private final float dp(float n) {
        return n * getResources().getDisplayMetrics().density;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        setSystemGestureExclusionRects(CollectionsKt.listOf(new Rect(0, 0, w, h)));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float fDp = dp(24.0f);
        float width = getWidth() - dp(24.0f);
        float height = getHeight() - dp(32.0f);
        float fDp2 = height - dp(66.0f);
        this.paint.setColor(-585621461);
        canvas.drawRoundRect(fDp, fDp2, width, height, dp(33.0f), dp(33.0f), this.paint);
        this.paint.setColor(-1);
        this.paint.setTextSize(TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics()));
        this.paint.setTextAlign(Paint.Align.CENTER);
        String strTr = UiTextKt.tr(R.string.pocket_guard_exit, new Object[0]);
        float f = width - fDp;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f - dp(140.0f), 0.0f);
        if (this.paint.measureText(strTr) > fCoerceAtLeast && fCoerceAtLeast > 0.0f) {
            Paint paint = this.paint;
            paint.setTextSize(paint.getTextSize() * (fCoerceAtLeast / this.paint.measureText(strTr)));
        }
        float f2 = fDp2 + height;
        float f3 = 2;
        canvas.drawText(strTr, (getWidth() / 2.0f) + dp(15.0f), ((f2 - this.paint.getFontMetrics().ascent) - this.paint.getFontMetrics().descent) / f3, this.paint);
        this.paint.setColor(-8922703);
        float fDp3 = fDp + dp(31.0f) + (this.dragging ? RangesKt.coerceIn(this.currentX - this.startX, 0.0f, f - dp(62.0f)) : 0.0f);
        float f4 = f2 / f3;
        canvas.drawCircle(fDp3, f4, dp(25.0f), this.paint);
        this.paint.setColor(-15585241);
        this.paint.setTextSize(dp(24.0f));
        canvas.drawText("›", fDp3, f4 + dp(8.0f), this.paint);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        float fDp = dp(24.0f);
        float height = getHeight() - dp(32.0f);
        float fDp2 = height - dp(66.0f);
        int actionMasked = event.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            float fDp3 = dp(72.0f) + fDp;
            float x = event.getX();
            if (fDp <= x && x <= fDp3) {
                float y = event.getY();
                if (fDp2 <= y && y <= height) {
                    z = true;
                }
            }
            this.dragging = z;
            this.startX = event.getX();
            this.currentX = event.getX();
            invalidate();
        } else if (actionMasked == 1) {
            if (this.dragging && event.getX() - this.startX > getWidth() * 0.6f) {
                this.dismiss.invoke();
            }
            this.dragging = false;
            invalidate();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                this.dragging = false;
                invalidate();
            }
        } else if (this.dragging) {
            this.currentX = event.getX();
            invalidate();
        }
        return true;
    }
}
