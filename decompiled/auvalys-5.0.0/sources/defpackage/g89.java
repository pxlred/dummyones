package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class g89 implements e43 {
    public final ar9 X;
    public final Object Y = new Object();
    public zq9 Z;

    public g89(ar9 ar9Var) {
        this.X = ar9Var;
    }

    public void b() {
        synchronized (this.Y) {
            try {
                zq9 zq9Var = this.Z;
                if (zq9Var != null) {
                    this.X.g(zq9Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Surface c() {
        throw new UnsupportedOperationException();
    }

    public int d() {
        return 0;
    }

    public void e(Bitmap bitmap, my2 my2Var, mi1 mi1Var) {
        throw new UnsupportedOperationException();
    }

    public void f(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void g(my2 my2Var) {
        throw new UnsupportedOperationException();
    }

    public void m(ep5 ep5Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void n(tx1 tx1Var);

    public void o() {
        this.X.f(new cz1(this, (byte) 1), true);
    }

    @Override // defpackage.e43
    public final void y() {
        this.X.f(new cz1(this, (byte) 3), true);
    }

    public void a() {
    }

    public void h() {
    }

    public void i() {
    }

    public void k(my2 my2Var, boolean z) {
    }
}
