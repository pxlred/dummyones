package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v94 extends kl5 implements h74 {
    public static final t94 w0 = new t94();
    public w94 s0;
    public ye0 t0;
    public boolean u0;
    public q26 v0;

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        ud6 ud6VarS = x75Var.S(j);
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 12));
    }

    public final boolean r1(r94 r94Var, int i) {
        if (i != 5 && i != 6) {
            if (i == 3 || i == 4) {
                if (this.v0 != q26.X) {
                }
            } else if (i != 1 && i != 2) {
                qi0.p("Lazy list does not support beyond bounds layout for the specified direction");
                return false;
            }
            if (s1(i) ? r94Var.a > 0 : r94Var.b < this.s0.a() - 1) {
                return true;
            }
        } else if (this.v0 != q26.Y) {
            if (s1(i)) {
            }
        }
        return false;
    }

    public final boolean s1(int i) {
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            if (i == 5) {
                return this.u0;
            }
            if (i == 6) {
                if (this.u0) {
                    return false;
                }
            } else if (i == 3) {
                int iOrdinal = eh9.A0(this).D0.ordinal();
                if (iOrdinal == 0) {
                    return this.u0;
                }
                if (iOrdinal != 1) {
                    k91.d();
                    return false;
                }
                if (this.u0) {
                    return false;
                }
            } else {
                if (i != 4) {
                    qi0.p("Lazy list does not support beyond bounds layout for the specified direction");
                    return false;
                }
                int iOrdinal2 = eh9.A0(this).D0.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        return this.u0;
                    }
                    k91.d();
                    return false;
                }
                if (this.u0) {
                    return false;
                }
            }
        }
        return true;
    }
}
