package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hx7 implements ax {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final jx2 d;
    public final jx2 e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ jx7 h;

    public hx7(jx7 jx7Var, long j) {
        this.h = jx7Var;
        this.a = j;
        boolean z = jx7Var.y || jx7Var.b.contains(1);
        this.b = z;
        boolean z2 = jx7Var.z || jx7Var.b.contains(2);
        this.c = z2;
        w02.L(z || z2);
        ix2 ix2Var = new ix2();
        ix2Var.n = tj5.k("audio/raw");
        this.d = new jx2(ix2Var);
        ix2 ix2Var2 = new ix2();
        ix2Var2.n = tj5.k("audio/raw");
        ix2Var2.G = 44100;
        ix2Var2.F = 2;
        ix2Var2.H = 2;
        this.e = new jx2(ix2Var2);
    }

    public final void b() {
        boolean z = false;
        boolean z2 = true;
        boolean z3 = this.b && !this.f;
        boolean z4 = this.c && !this.g;
        w02.L(z3 || z4);
        jx7 jx7Var = this.h;
        if (z3) {
            try {
                ix7 ix7VarM = jx7Var.d(this.e);
                if (ix7VarM == null) {
                    z = true;
                } else {
                    jx7 jx7Var2 = ix7VarM.d;
                    if (jx7Var2.k.decrementAndGet() == 0 && !jx7Var2.k()) {
                        jx7Var2.f.f(new zm2(ix7VarM, (byte) 24));
                    }
                    this.f = true;
                }
            } catch (gm2 e) {
                jx7Var.b(e);
                return;
            } catch (RuntimeException e2) {
                jx7Var.b(gm2.a(e2, 1000));
                return;
            }
        }
        if (!z4) {
            z2 = z;
        } else if (jx7Var.d(jx7.B) != null) {
            jx7Var.j(Bitmap.createBitmap(new int[]{-16777216}, 1, 1, Bitmap.Config.ARGB_8888));
            this.g = true;
            z2 = z;
        }
        if (z2) {
            jx7Var.f.a.postDelayed(new zm2(this, (byte) 23), 10L);
        }
    }

    @Override // defpackage.ax
    public final im3 e() {
        return od7.k0;
    }

    @Override // defpackage.ax
    public final int f(bz bzVar) {
        boolean z = this.b && !this.f;
        boolean z2 = this.c && !this.g;
        if (z && z2) {
            bzVar.a = 0;
            return 2;
        }
        if (z || z2) {
            bzVar.a = 50;
            return 2;
        }
        bzVar.a = 99;
        return 2;
    }

    @Override // defpackage.ax
    public final void start() {
        long j = this.a;
        jx7 jx7Var = this.h;
        jx7Var.g(j);
        boolean z = this.c;
        boolean z2 = this.b;
        jx7Var.c((z2 && z) ? 2 : 1);
        if (z2) {
            jx7Var.h(2, this.d);
        }
        if (z) {
            jx7Var.h(2, jx7.B);
        }
        b();
    }

    @Override // defpackage.ax
    public final void a() {
    }
}
