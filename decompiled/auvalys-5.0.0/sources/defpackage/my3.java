package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class my3 extends View {
    public final boolean h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my3(Context context, boolean z) {
        super(context);
        context.getClass();
        this.h0 = z;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        zw3 zw3Var;
        WindowManager.LayoutParams layoutParams;
        canvas.getClass();
        uw3 uw3Var = sw3.h;
        if (uw3Var == null || (zw3Var = sw3.j) == null) {
            return;
        }
        try {
            if (this.h0) {
                if (sw3.n == null) {
                    return;
                }
                zw3Var.a(canvas, uw3Var, sw3.i, r8.x, r8.y, sw3.g.d / 100.0f);
                return;
            }
            if (sw3.o || (layoutParams = sw3.l) == null) {
                return;
            }
            tw3 tw3Var = sw3.i;
            float f = tw3Var.a;
            tw3Var.a = 0.0f;
            zw3Var.a(canvas, uw3Var, tw3Var, layoutParams.x, layoutParams.y, sw3.g.d / 100.0f);
            tw3Var.a = f;
        } catch (RuntimeException e) {
            Log.w("AuvalysIsland", "draw failed", e);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        Context context = sw3.a;
        try {
            return this.h0 ? sw3.d(this, motionEvent) : sw3.o(this, motionEvent);
        } catch (RuntimeException e) {
            Log.w("AuvalysIsland", "touch failed", e);
            return false;
        }
    }
}
