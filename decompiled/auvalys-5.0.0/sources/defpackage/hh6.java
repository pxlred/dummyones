package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hh6 implements rr9 {
    public static final ss B = new ss((byte) 5);
    public int A;
    public final Context a;
    public final kp5 b;
    public final SparseArray c;
    public final boolean d;
    public final lz1 e;
    public final ah6 f;
    public final zw8 g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final gr9 j;
    public n86 k = new n86();
    public jx2 l;
    public final n69 m;
    public final jd7 n;
    public dx8 o;
    public sr9 p;
    public uq9 q;
    public long r;
    public int s;
    public Pair t;
    public int u;
    public byte v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public hh6(bh6 bh6Var) {
        this.a = bh6Var.a;
        kp5 kp5Var = bh6Var.c;
        kp5Var.getClass();
        this.b = kp5Var;
        this.c = new SparseArray();
        xt2 xt2Var = fm3.Y;
        this.n = jd7.i0;
        this.m = n69.n0;
        this.d = bh6Var.d;
        zw8 zw8Var = bh6Var.e;
        this.g = zw8Var;
        long j = bh6Var.g;
        this.i = j != -9223372036854775807L ? -j : -9223372036854775807L;
        gr9 gr9Var = bh6Var.h;
        this.j = gr9Var;
        this.e = new lz1(bh6Var.b, gr9Var, zw8Var);
        this.f = new ah6(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new jx2(new ix2());
        this.r = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.z = -1;
        this.v = (byte) 0;
    }

    @Override // defpackage.rr9
    public final void a(vq9 vq9Var) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            eh6 eh6Var = (eh6) it.next();
            eh6Var.i.execute(new g0((Object) eh6Var, (Object) eh6Var.h, (Object) vq9Var, (byte) 26));
        }
    }

    @Override // defpackage.rr9
    public final void b(long j) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((eh6) it.next()).getClass();
        }
    }

    @Override // defpackage.rr9
    public final void c(int i, int i2) {
        ix2 ix2VarA = this.l.a();
        ix2VarA.u = i;
        ix2VarA.v = i2;
        this.l = new jx2(ix2VarA);
        g();
    }

    public final void d(boolean z) {
        n86 n86Var;
        if (this.v == 1) {
            this.u++;
            this.e.n(z);
            while (true) {
                int iT = this.k.t();
                n86Var = this.k;
                if (iT <= 1) {
                    break;
                } else {
                    n86Var.m();
                }
            }
            if (n86Var.t() == 1) {
                gh6 gh6Var = (gh6) this.k.m();
                gh6Var.getClass();
                this.r = gh6Var.a;
                this.s = gh6Var.b;
                g();
            }
            this.w = -9223372036854775807L;
            if (z) {
                this.x = -9223372036854775807L;
                this.y = false;
            }
            dx8 dx8Var = this.o;
            dx8Var.getClass();
            dx8Var.f(new zm2((Object) this, (byte) 12));
        }
    }

    @Override // defpackage.rr9
    public final void e(long j, boolean z) {
        if (this.u > 0) {
            return;
        }
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            eh6 eh6Var = (eh6) it.next();
            eh6Var.i.execute(new dh6(eh6Var.h, (byte) 0));
        }
        if (z) {
            uq9 uq9Var = this.q;
            if (uq9Var != null) {
                uq9Var.b(j, -9223372036854775807L, this.l, null);
                return;
            }
            return;
        }
        this.w = j;
        gh6 gh6Var = (gh6) this.k.n(j);
        if (gh6Var != null) {
            this.r = gh6Var.a;
            this.s = gh6Var.b;
            g();
        }
        ah6 ah6Var = this.f;
        lz1 lz1Var = this.e;
        lz1Var.e(j, ah6Var);
        long j2 = this.x;
        if (j2 == -9223372036854775807L || j < j2) {
            return;
        }
        lz1Var.b();
        this.y = true;
    }

    public final void f(Surface surface, int i, int i2) {
        sr9 sr9Var = this.p;
        if (sr9Var == null) {
            return;
        }
        lz1 lz1Var = this.e;
        if (surface != null) {
            sr9Var.p(new ct8(surface, i, i2, 0, false));
            lz1Var.t(surface, new d68(i, i2));
        } else {
            sr9Var.p(null);
            lz1Var.k();
        }
    }

    public final void g() {
        jx2 jx2Var = this.l;
        long j = this.r;
        int i = this.s;
        xt2 xt2Var = fm3.Y;
        this.e.v(i, j, jx2Var, jd7.i0);
    }

    @Override // defpackage.rr9
    public final void h(float f) {
        ix2 ix2VarA = this.l.a();
        ix2VarA.y = f;
        this.l = new jx2(ix2VarA);
        g();
    }
}
