package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i58 implements sr9 {
    public final Context a;
    public final cr9 b;
    public final v81 c;
    public final rr9 d;
    public final qi0 e;
    public final Executor f;
    public final boolean g;
    public er9 h;
    public ct8 i;
    public fm3 j;
    public boolean k;
    public volatile boolean l;
    public int m;

    public i58(qi0 qi0Var, v81 v81Var, cr9 cr9Var, rr9 rr9Var, Context context, Executor executor, boolean z) {
        this.a = context;
        this.b = cr9Var;
        this.c = v81Var;
        this.d = rr9Var;
        this.e = qi0Var;
        this.f = executor;
        xt2 xt2Var = fm3.Y;
        this.j = jd7.i0;
        this.g = z;
        this.m = -1;
    }

    @Override // defpackage.sr9
    public final void a() {
        if (this.k) {
            return;
        }
        er9 er9Var = this.h;
        if (er9Var != null) {
            ((iz1) er9Var).i();
        }
        this.k = true;
    }

    @Override // defpackage.sr9
    public final void d() {
        er9 er9Var = this.h;
        er9Var.getClass();
        iz1 iz1Var = (iz1) er9Var;
        ye7 ye7Var = iz1Var.v;
        if (ye7Var == null) {
            w57.p("Replaying when enableReplayableCache is set to false");
        } else {
            if (ye7Var.j == 0) {
                return;
            }
            iz1Var.g.f(new ez1(iz1Var, (byte) 2), true);
        }
    }

    @Override // defpackage.sr9
    public final boolean f(int i) {
        this.h.getClass();
        return ((iz1) this.h).g();
    }

    @Override // defpackage.sr9
    public final void flush() throws ExecutionException, InterruptedException, TimeoutException {
        this.h.getClass();
        ((iz1) this.h).e();
    }

    @Override // defpackage.sr9
    public final int g(int i) {
        this.h.getClass();
        g89 g89Var = (g89) ((iz1) this.h).f.j;
        if (g89Var != null) {
            return g89Var.d();
        }
        return 0;
    }

    @Override // defpackage.sr9
    public final void h(n69 n69Var) {
        w02.z("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", n69Var.equals(n69.n0));
    }

    @Override // defpackage.sr9
    public final void i(List list) {
        this.j = fm3.k(list);
    }

    @Override // defpackage.sr9
    public final void j(int i) throws ExecutionException, TimeoutException {
        w02.L(this.h == null && !this.k);
        w02.K("This VideoGraph supports only one input.", this.m == -1);
        this.m = i;
        uy0 uy0Var = new uy0();
        uy0Var.Y = this;
        er9 er9VarA = this.b.a(this.a, this.e, this.c, this.g, uy0Var);
        this.h = er9VarA;
        ct8 ct8Var = this.i;
        if (ct8Var != null) {
            ((iz1) er9VarA).j(ct8Var);
        }
    }

    @Override // defpackage.sr9
    public final Surface k(int i) {
        this.h.getClass();
        SparseArray sparseArray = (SparseArray) ((iz1) this.h).f.h;
        String str = ao9.a;
        w02.L(sparseArray.indexOfKey(1) >= 0);
        return ((fr3) sparseArray.get(1)).a.c();
    }

    @Override // defpackage.sr9
    public final void l(long j) {
        this.h.getClass();
        iz1 iz1Var = (iz1) this.h;
        w02.K("Calling this method is not allowed when renderFramesAutomatically is enabled", !iz1Var.j);
        iz1Var.g.g(new vy1((byte) 1, j, iz1Var));
    }

    @Override // defpackage.sr9
    public final void m(int i, int i2, jx2 jx2Var, List list, long j) {
        this.h.getClass();
        er9 er9Var = this.h;
        cm3 cm3Var = new cm3(4);
        cm3Var.d(list);
        cm3Var.d(this.j);
        ((iz1) er9Var).h(i2, j, jx2Var, cm3Var.f());
    }

    @Override // defpackage.sr9
    public final boolean n(int i, Bitmap bitmap, mi1 mi1Var) {
        this.h.getClass();
        return ((iz1) this.h).f(bitmap, mi1Var);
    }

    @Override // defpackage.sr9
    public final boolean o() {
        return this.l;
    }

    @Override // defpackage.sr9
    public final void p(ct8 ct8Var) throws ExecutionException, TimeoutException {
        this.i = ct8Var;
        er9 er9Var = this.h;
        if (er9Var != null) {
            ((iz1) er9Var).j(ct8Var);
        }
    }

    @Override // defpackage.sr9
    public final void q(int i) {
        this.h.getClass();
        ((iz1) this.h).k();
    }

    @Override // defpackage.sr9
    public final void e() {
    }
}
