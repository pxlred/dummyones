package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b4 extends z3 {
    public static b4 e;
    public static final bg7 f = bg7.Y;
    public static final bg7 g = bg7.X;
    public c79 c;
    public qw7 d;

    @Override // defpackage.z3
    public final int[] b(int i) {
        int iE;
        if (e().length() > 0 && i < e().length()) {
            try {
                qw7 qw7Var = this.d;
                if (qw7Var == null) {
                    tt3.N0("node");
                    throw null;
                }
                qc7 qc7VarG = qw7Var.g();
                int iRound = Math.round(qc7VarG.d - qc7VarG.b);
                if (i <= 0) {
                    i = 0;
                }
                c79 c79Var = this.c;
                if (c79Var == null) {
                    tt3.N0("layoutResult");
                    throw null;
                }
                int iD = c79Var.b.d(i);
                c79 c79Var2 = this.c;
                if (c79Var2 == null) {
                    tt3.N0("layoutResult");
                    throw null;
                }
                float f2 = c79Var2.b.f(iD) + iRound;
                c79 c79Var3 = this.c;
                if (c79Var3 == null) {
                    tt3.N0("layoutResult");
                    throw null;
                }
                float f3 = c79Var3.b.f(r0.f - 1);
                c79 c79Var4 = this.c;
                if (f2 < f3) {
                    if (c79Var4 == null) {
                        tt3.N0("layoutResult");
                        throw null;
                    }
                    iE = c79Var4.b.e(f2);
                } else {
                    if (c79Var4 == null) {
                        tt3.N0("layoutResult");
                        throw null;
                    }
                    iE = c79Var4.b.f;
                }
                return c(i, m(iE - 1, g) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.z3
    public final int[] k(int i) {
        int iE;
        if (e().length() > 0 && i > 0) {
            try {
                qw7 qw7Var = this.d;
                if (qw7Var == null) {
                    tt3.N0("node");
                    throw null;
                }
                qc7 qc7VarG = qw7Var.g();
                int iRound = Math.round(qc7VarG.d - qc7VarG.b);
                int length = e().length();
                if (length <= i) {
                    i = length;
                }
                c79 c79Var = this.c;
                if (c79Var == null) {
                    tt3.N0("layoutResult");
                    throw null;
                }
                int iD = c79Var.b.d(i);
                c79 c79Var2 = this.c;
                if (c79Var2 == null) {
                    tt3.N0("layoutResult");
                    throw null;
                }
                float f2 = c79Var2.b.f(iD) - iRound;
                if (f2 > 0.0f) {
                    c79 c79Var3 = this.c;
                    if (c79Var3 == null) {
                        tt3.N0("layoutResult");
                        throw null;
                    }
                    iE = c79Var3.b.e(f2);
                } else {
                    iE = 0;
                }
                if (i == e().length() && iE < iD) {
                    iE++;
                }
                return c(m(iE, f), i);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    public final int m(int i, bg7 bg7Var) {
        c79 c79Var = this.c;
        if (c79Var == null) {
            tt3.N0("layoutResult");
            throw null;
        }
        int i2 = c79Var.i(i);
        c79 c79Var2 = this.c;
        if (c79Var2 == null) {
            tt3.N0("layoutResult");
            throw null;
        }
        bg7 bg7VarJ = c79Var2.j(i2);
        c79 c79Var3 = this.c;
        if (bg7Var != bg7VarJ) {
            if (c79Var3 != null) {
                return c79Var3.i(i);
            }
            tt3.N0("layoutResult");
            throw null;
        }
        if (c79Var3 != null) {
            return c79Var3.b.c(i, false) - 1;
        }
        tt3.N0("layoutResult");
        throw null;
    }
}
