package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lx1 {
    public final String a;
    public int b;
    public long c;
    public final tf5 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ mx1 g;

    public lx1(mx1 mx1Var, String str, int i, tf5 tf5Var) {
        this.g = mx1Var;
        this.a = str;
        this.b = i;
        this.c = tf5Var == null ? -1L : tf5Var.d;
        if (tf5Var == null || !tf5Var.b()) {
            return;
        }
        this.d = tf5Var;
    }

    public final boolean a(ye yeVar) {
        tf5 tf5Var = yeVar.d;
        la9 la9Var = yeVar.b;
        if (tf5Var == null) {
            return this.b != yeVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (tf5Var.d > j) {
            return true;
        }
        tf5 tf5Var2 = this.d;
        if (tf5Var2 == null) {
            return false;
        }
        int i = tf5Var2.b;
        int iB = la9Var.b(tf5Var.a);
        int iB2 = la9Var.b(tf5Var2.a);
        if (tf5Var.d < tf5Var2.d || iB < iB2) {
            return false;
        }
        if (iB > iB2) {
            return true;
        }
        if (!tf5Var.b()) {
            int i2 = tf5Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = tf5Var.b;
        int i4 = tf5Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > tf5Var2.c;
        }
        return true;
    }

    public final boolean b(la9 la9Var, la9 la9Var2) {
        tf5 tf5Var;
        int i = this.b;
        if (i < la9Var.o()) {
            mx1 mx1Var = this.g;
            ka9 ka9Var = mx1Var.a;
            la9Var.n(i, ka9Var);
            for (int i2 = ka9Var.l; i2 <= ka9Var.m; i2++) {
                int iB = la9Var2.b(la9Var.l(i2));
                if (iB != -1) {
                    i = la9Var2.f(iB, mx1Var.b, false).c;
                    break;
                }
            }
            i = -1;
        } else if (i >= la9Var2.o()) {
            i = -1;
        }
        this.b = i;
        return i != -1 && ((tf5Var = this.d) == null || la9Var2.b(tf5Var.a) != -1);
    }
}
