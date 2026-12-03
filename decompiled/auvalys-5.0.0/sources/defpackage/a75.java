package defpackage;

import android.util.Pair;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a75 extends t1a {
    public final boolean l;
    public final ka9 m;
    public final ia9 n;
    public y65 o;
    public x65 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public a75(ga0 ga0Var, boolean z) {
        super(ga0Var);
        this.l = z && ga0Var.i();
        this.m = new ka9();
        this.n = new ia9();
        la9 la9VarG = ga0Var.g();
        if (la9VarG == null) {
            this.o = new y65(new z65(ga0Var.h()), ka9.o, y65.i);
        } else {
            this.o = new y65(la9VarG, (Object) null, (Object) null);
            this.s = true;
        }
    }

    @Override // defpackage.t1a
    public final void B() {
        if (this.l) {
            return;
        }
        this.q = true;
        A();
    }

    @Override // defpackage.ga0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final x65 b(tf5 tf5Var, be beVar, long j) {
        x65 x65Var = new x65(tf5Var, beVar, j);
        w02.L(x65Var.h0 == null);
        x65Var.h0 = this.k;
        if (!this.r) {
            this.p = x65Var;
            if (!this.q) {
                this.q = true;
                A();
            }
            return x65Var;
        }
        Object obj = tf5Var.a;
        if (this.o.h != null && obj.equals(y65.i)) {
            obj = this.o.h;
        }
        x65Var.i(tf5Var.a(obj));
        return x65Var;
    }

    public final boolean D(long j) {
        x65 x65Var = this.p;
        int iB = this.o.b(x65Var.X.a);
        if (iB == -1) {
            return false;
        }
        y65 y65Var = this.o;
        ia9 ia9Var = this.n;
        y65Var.f(iB, ia9Var, false);
        long j2 = ia9Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        x65Var.k0 = j;
        return true;
    }

    @Override // defpackage.t1a, defpackage.ga0
    public final boolean a(fc5 fc5Var) {
        return this.k.a(fc5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.ga0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(la9 la9Var) {
        y65 y65Var;
        tf5 tf5VarA;
        y65 y65Var2;
        if (this.r) {
            y65 y65Var3 = this.o;
            this.o = new y65(la9Var, y65Var3.g, y65Var3.h);
            x65 x65Var = this.p;
            if (x65Var != null) {
                D(x65Var.k0);
            }
        } else {
            if (!la9Var.p()) {
                ka9 ka9Var = this.m;
                la9Var.n(0, ka9Var);
                long j = ka9Var.j;
                Object obj = ka9Var.a;
                x65 x65Var2 = this.p;
                ia9 ia9Var = this.n;
                if (x65Var2 != null) {
                    long j2 = x65Var2.Y;
                    this.o.g(x65Var2.X.a, ia9Var);
                    long j3 = ia9Var.e + j2;
                    this.o.m(0, ka9Var, 0L);
                    long j4 = j3 != ka9Var.j ? j3 : j;
                    Pair pairI = la9Var.i(ka9Var, ia9Var, 0, j4);
                    Object obj2 = pairI.first;
                    long jLongValue = ((Long) pairI.second).longValue();
                    if (this.s) {
                        y65 y65Var4 = this.o;
                        y65Var = new y65(la9Var, y65Var4.g, y65Var4.h);
                    } else {
                        y65Var = new y65(la9Var, obj, obj2);
                    }
                    this.o = y65Var;
                    x65 x65Var3 = this.p;
                    if (x65Var3 != null && D(jLongValue)) {
                        tf5 tf5Var = x65Var3.X;
                        Object obj3 = tf5Var.a;
                        if (this.o.h != null && obj3.equals(y65.i)) {
                            obj3 = this.o.h;
                        }
                        tf5VarA = tf5Var.a(obj3);
                    }
                }
                this.s = true;
                this.r = true;
                n(this.o);
                if (tf5VarA == null) {
                    x65 x65Var4 = this.p;
                    x65Var4.getClass();
                    x65Var4.i(tf5VarA);
                    return;
                }
                return;
            }
            if (this.s) {
                y65 y65Var5 = this.o;
                y65Var2 = new y65(la9Var, y65Var5.g, y65Var5.h);
            } else {
                y65Var2 = new y65(la9Var, ka9.o, y65.i);
            }
            this.o = y65Var2;
        }
        tf5VarA = null;
        this.s = true;
        this.r = true;
        n(this.o);
        if (tf5VarA == null) {
        }
    }

    @Override // defpackage.t1a, defpackage.ga0
    public final void o(gd5 gd5Var) {
        x65 x65Var = (x65) gd5Var;
        if (x65Var.i0 != null) {
            ga0 ga0Var = x65Var.h0;
            ga0Var.getClass();
            ga0Var.o(x65Var.i0);
        }
        if (gd5Var == this.p) {
            this.p = null;
        }
    }

    @Override // defpackage.vf1, defpackage.ga0
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override // defpackage.t1a, defpackage.ga0
    public final void t(fc5 fc5Var) {
        if (this.s) {
            y65 y65Var = this.o;
            la9 la9Var = y65Var.e;
            this.o = new y65(la9Var instanceof ma9 ? new ma9(((ma9) la9Var).e, fc5Var) : new ma9(la9Var, fc5Var), y65Var.g, y65Var.h);
        } else {
            this.o = new y65(new z65(fc5Var), ka9.o, y65.i);
        }
        this.k.t(fc5Var);
    }

    @Override // defpackage.t1a
    public final tf5 z(tf5 tf5Var) {
        Object obj = tf5Var.a;
        Object obj2 = this.o.h;
        if (obj2 != null && obj2.equals(obj)) {
            obj = y65.i;
        }
        return tf5Var.a(obj);
    }
}
