package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class at9 implements rr9 {
    public final sr9 a;
    public final Object b = new Object();
    public final dp5 c;
    public final boolean d;
    public final long e;
    public final int f;
    public int g;
    public int h;
    public final /* synthetic */ bt9 i;

    public at9(bt9 bt9Var, Context context, qr9 qr9Var, v81 v81Var, qi0 qi0Var, n69 n69Var, List list, dp5 dp5Var, long j, int i, boolean z) {
        this.i = bt9Var;
        this.c = dp5Var;
        this.d = z;
        this.e = j;
        this.f = i;
        sr9 sr9VarA = qr9Var.a(context, v81Var, qi0Var, this, z22.X, j, z);
        this.a = sr9VarA;
        sr9VarA.i(list);
        sr9VarA.h(n69Var);
    }

    @Override // defpackage.rr9
    public final void a(vq9 vq9Var) {
        this.c.accept(gm2.e(vq9Var));
    }

    @Override // defpackage.rr9
    public final void b(long j) {
        this.i.h = j;
        try {
            lq9 lq9Var = this.i.f;
            if (lq9Var.k != null) {
                lq9Var.k.i();
            }
        } catch (gm2 e) {
            this.c.accept(e);
        }
    }

    @Override // defpackage.rr9
    public final void c(int i, int i2) {
        ct8 ct8VarA;
        try {
            ct8VarA = this.i.f.a(i, i2);
        } catch (gm2 e) {
            this.c.accept(e);
            ct8VarA = null;
        }
        this.a.p(ct8VarA);
    }

    public final void d() {
        boolean z;
        int i;
        synchronized (this.b) {
            try {
                int i2 = this.h;
                if (i2 <= 0 || (i = this.g) >= this.f) {
                    z = false;
                } else {
                    z = true;
                    this.g = i + 1;
                    this.h = i2 - 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.a.l(-3L);
        }
    }

    @Override // defpackage.rr9
    public final void e(long j, boolean z) {
        if (this.d) {
            return;
        }
        synchronized (this.b) {
            this.h++;
        }
        d();
    }
}
