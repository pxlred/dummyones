package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oz6 extends ga0 {
    public final yr1 h;
    public final dp5 i;
    public final ia2 j;
    public final ww1 k;
    public final jx2 l;
    public boolean m = true;
    public long n = -9223372036854775807L;
    public boolean o;
    public boolean p;
    public boolean q;
    public wu1 r;
    public fc5 s;

    public oz6(fc5 fc5Var, yr1 yr1Var, dp5 dp5Var, ia2 ia2Var, ww1 ww1Var, jx2 jx2Var) {
        this.s = fc5Var;
        this.h = yr1Var;
        this.i = dp5Var;
        this.j = ia2Var;
        this.k = ww1Var;
        this.l = jx2Var;
    }

    @Override // defpackage.ga0
    public final boolean a(fc5 fc5Var) {
        bc5 bc5Var = h().b;
        bc5Var.getClass();
        bc5 bc5Var2 = fc5Var.b;
        return bc5Var2 != null && bc5Var2.a.equals(bc5Var.a) && bc5Var2.h == bc5Var.h && Objects.equals(bc5Var2.f, bc5Var.f);
    }

    @Override // defpackage.ga0
    public final gd5 b(tf5 tf5Var, be beVar, long j) {
        as1 as1VarA = this.h.a();
        wu1 wu1Var = this.r;
        if (wu1Var != null) {
            as1VarA.y(wu1Var);
        }
        bc5 bc5Var = h().b;
        bc5Var.getClass();
        Uri uri = bc5Var.a;
        this.g.getClass();
        return new lz6(uri, as1VarA, new eq((gn2) this.i.Y, (byte) 7), this.j, new ea2(this.d.c, 0, tf5Var), this.k, new yy2((CopyOnWriteArrayList) this.c.h0, 0, tf5Var), this, beVar, bc5Var.f, this.l, ao9.L(bc5Var.h), null);
    }

    @Override // defpackage.ga0
    public final synchronized fc5 h() {
        return this.s;
    }

    @Override // defpackage.ga0
    public final void m(wu1 wu1Var) {
        this.r = wu1Var;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        wh6 wh6Var = this.g;
        wh6Var.getClass();
        ia2 ia2Var = this.j;
        ia2Var.f(looperMyLooper, wh6Var);
        ia2Var.c();
        u();
    }

    @Override // defpackage.ga0
    public final void q() {
        this.j.a();
    }

    @Override // defpackage.ga0
    public final synchronized void t(fc5 fc5Var) {
        this.s = fc5Var;
    }

    public final void u() {
        la9 k58Var = new k58(this.n, this.o, this.p, h());
        if (this.m) {
            k58Var = new mz6(k58Var);
        }
        n(k58Var);
    }

    public final void v(long j, ht7 ht7Var, boolean z) {
        if (this.q && ht7Var.d()) {
            return;
        }
        this.q = !ht7Var.d();
        if (j == -9223372036854775807L) {
            j = this.n;
        }
        boolean zB = ht7Var.b();
        if (!this.m && this.n == j && this.o == zB && this.p == z) {
            return;
        }
        this.n = j;
        this.o = zB;
        this.p = z;
        this.m = false;
        u();
    }
}
