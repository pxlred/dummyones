package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v92 extends d76 implements ge7 {
    public final Drawable j0;
    public final e86 k0 = n62.N(0);
    public final e86 l0;
    public final sw8 m0;

    public v92(Drawable drawable) {
        this.j0 = drawable;
        g84 g84Var = w92.a;
        this.l0 = n62.N(new f68((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : w02.q(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())));
        this.m0 = new sw8(new il1(this, (byte) 4));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // defpackage.d76
    public final boolean a(float f) {
        this.j0.setAlpha(v62.B(k75.m0(f * 255.0f), 0, 255));
        return true;
    }

    @Override // defpackage.ge7
    public final void b() {
        f();
    }

    @Override // defpackage.d76
    public final boolean c(s81 s81Var) {
        this.j0.setColorFilter(s81Var != null ? s81Var.a : null);
        return true;
    }

    @Override // defpackage.d76
    public final void d(y64 y64Var) {
        int i;
        y64Var.getClass();
        int iOrdinal = y64Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                k91.d();
                return;
            }
        } else {
            i = 0;
        }
        this.j0.setLayoutDirection(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ge7
    public final void f() {
        Drawable drawable = this.j0;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    @Override // defpackage.d76
    public final long g() {
        return ((f68) this.l0.getValue()).a;
    }

    @Override // defpackage.d76
    public final void h(n92 n92Var) {
        it0 it0VarZ = n92Var.H0().z();
        ((Number) this.k0.getValue()).intValue();
        try {
            it0VarZ.i();
            int i = Build.VERSION.SDK_INT;
            Drawable drawable = this.j0;
            if (i < 28 || i >= 31 || !v60.w(drawable)) {
                drawable.setBounds(0, 0, k75.m0(Float.intBitsToFloat((int) (n92Var.b() >> 32))), k75.m0(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L))));
            } else {
                it0VarZ.c(Float.intBitsToFloat((int) (n92Var.b() >> 32)) / Float.intBitsToFloat((int) (g() >> 32)), Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / Float.intBitsToFloat((int) (g() & 4294967295L)));
            }
            Canvas canvas = xf.a;
            drawable.draw(((wf) it0VarZ).a);
            it0VarZ.q();
        } catch (Throwable th) {
            it0VarZ.q();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ge7
    public final void i() {
        Drawable.Callback callback = (Drawable.Callback) this.m0.getValue();
        Drawable drawable = this.j0;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }
}
