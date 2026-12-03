package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u92 implements Drawable.Callback {
    public final /* synthetic */ v92 X;

    public u92(v92 v92Var) {
        this.X = v92Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        drawable.getClass();
        v92 v92Var = this.X;
        e86 e86Var = v92Var.k0;
        e86Var.setValue(Integer.valueOf(((Number) e86Var.getValue()).intValue() + 1));
        Drawable drawable2 = v92Var.j0;
        g84 g84Var = w92.a;
        v92Var.l0.setValue(new f68((drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? 9205357640488583168L : w02.q(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight())));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) w92.a.getValue()).postAtTime(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) w92.a.getValue()).removeCallbacks(runnable);
    }
}
