package defpackage;

import java.util.ArrayDeque;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class e58 implements qt1 {
    public final d58 a;
    public final ut1[] e;
    public final vt1[] f;
    public int g;
    public int h;
    public ut1 i;
    public st1 j;
    public boolean k;
    public boolean l;
    public final Object b = new Object();
    public long m = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public e58(ut1[] ut1VarArr, vt1[] vt1VarArr) {
        this.e = ut1VarArr;
        this.g = ut1VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = g();
        }
        this.f = vt1VarArr;
        this.h = vt1VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = h();
        }
        d58 d58Var = new d58(this);
        this.a = d58Var;
        d58Var.start();
    }

    @Override // defpackage.qt1
    public final void a() throws InterruptedException {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // defpackage.qt1
    public final void b(long j) {
        synchronized (this.b) {
            try {
                w02.L(this.g == this.e.length || this.k);
                this.m = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.qt1
    public final Object e() {
        ut1 ut1Var;
        synchronized (this.b) {
            try {
                st1 st1Var = this.j;
                if (st1Var != null) {
                    throw st1Var;
                }
                w02.L(this.i == null);
                int i = this.g;
                if (i == 0) {
                    ut1Var = null;
                } else {
                    ut1[] ut1VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    ut1Var = ut1VarArr[i2];
                }
                this.i = ut1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ut1Var;
    }

    @Override // defpackage.qt1
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                ut1 ut1Var = this.i;
                if (ut1Var != null) {
                    ut1Var.d();
                    ut1[] ut1VarArr = this.e;
                    int i = this.g;
                    this.g = i + 1;
                    ut1VarArr[i] = ut1Var;
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    ut1 ut1Var2 = (ut1) this.c.removeFirst();
                    ut1Var2.d();
                    ut1[] ut1VarArr2 = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    ut1VarArr2[i2] = ut1Var2;
                }
                while (!this.d.isEmpty()) {
                    ((vt1) this.d.removeFirst()).e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ut1 g() {
        return new ut1(1);
    }

    public abstract vt1 h();

    public st1 i(Throwable th) {
        return new wj3("Unexpected decode error", th);
    }

    public abstract st1 j(ut1 ut1Var, vt1 vt1Var, boolean z);

    public final boolean k() {
        boolean z;
        st1 st1VarI;
        synchronized (this.b) {
            while (!this.l) {
                try {
                    if (!this.c.isEmpty() && this.h > 0) {
                        break;
                    }
                    this.b.wait();
                } finally {
                }
            }
            if (this.l) {
                return false;
            }
            ut1 ut1Var = (ut1) this.c.removeFirst();
            vt1[] vt1VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            vt1 vt1Var = vt1VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (ut1Var.c(4)) {
                vt1Var.a(4);
            } else {
                vt1Var.Z = ut1Var.k0;
                if (ut1Var.c(134217728)) {
                    vt1Var.a(134217728);
                }
                long j = ut1Var.k0;
                synchronized (this.b) {
                    long j2 = this.m;
                    z = j2 == -9223372036854775807L || j >= j2;
                }
                if (!z) {
                    vt1Var.h0 = true;
                }
                try {
                    st1VarI = j(ut1Var, vt1Var, z2);
                } catch (OutOfMemoryError e) {
                    st1VarI = i(e);
                } catch (RuntimeException e2) {
                    st1VarI = i(e2);
                }
                if (st1VarI != null) {
                    synchronized (this.b) {
                        this.j = st1VarI;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k || vt1Var.h0) {
                        vt1Var.e();
                    } else {
                        this.d.addLast(vt1Var);
                    }
                    ut1Var.d();
                    ut1[] ut1VarArr = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    ut1VarArr[i2] = ut1Var;
                } finally {
                }
            }
            return true;
        }
    }

    @Override // defpackage.qt1
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final vt1 d() {
        synchronized (this.b) {
            try {
                st1 st1Var = this.j;
                if (st1Var != null) {
                    throw st1Var;
                }
                if (this.d.isEmpty()) {
                    return null;
                }
                return (vt1) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.qt1
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void f(ut1 ut1Var) {
        synchronized (this.b) {
            try {
                st1 st1Var = this.j;
                if (st1Var != null) {
                    throw st1Var;
                }
                w02.A(ut1Var == this.i);
                this.c.addLast(ut1Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(vt1 vt1Var) {
        synchronized (this.b) {
            vt1Var.d();
            vt1[] vt1VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            vt1VarArr[i] = vt1Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }
}
