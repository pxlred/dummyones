package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zo5 {
    public final long a;
    public final xu7 b;
    public final xu7 c;
    public final xu7 d;
    public final bf0 e;
    public c79 g;
    public final zo5 f = this;
    public int h = -1;

    public zo5(long j, xu7 xu7Var, xu7 xu7Var2, xu7 xu7Var3, bf0 bf0Var) {
        this.a = j;
        this.b = xu7Var;
        this.c = xu7Var2;
        this.d = xu7Var3;
        this.e = bf0Var;
    }

    public final long a(nu7 nu7Var, boolean z) {
        c79 c79Var;
        fu7 fu7Var = nu7Var.b;
        fu7 fu7Var2 = nu7Var.a;
        long j = this.a;
        if (z && fu7Var2.c != j) {
            return 9205357640488583168L;
        }
        if ((!z && fu7Var.c != j) || c() == null || (c79Var = (c79) this.c.a()) == null) {
            return 9205357640488583168L;
        }
        return ur8.e(c79Var, v62.B(z ? fu7Var2.b : fu7Var.b, 0, b(c79Var)), z, nu7Var.c);
    }

    public final int b(c79 c79Var) {
        int i;
        int iE;
        synchronized (this.f) {
            try {
                if (this.g != c79Var) {
                    if (c79Var.d()) {
                        oo5 oo5Var = c79Var.b;
                        if (oo5Var.c) {
                            iE = c79Var.b.f - 1;
                            this.h = c79Var.b.c(iE, true);
                            this.g = c79Var;
                        } else {
                            iE = oo5Var.e((int) (c79Var.c & 4294967295L));
                            int i2 = c79Var.b.f - 1;
                            if (iE > i2) {
                                iE = i2;
                            }
                            while (iE >= 0 && c79Var.b.f(iE) >= ((int) (c79Var.c & 4294967295L))) {
                                iE--;
                            }
                            if (iE < 0) {
                                iE = 0;
                            }
                            this.h = c79Var.b.c(iE, true);
                            this.g = c79Var;
                        }
                    } else {
                        iE = c79Var.b.f - 1;
                        this.h = c79Var.b.c(iE, true);
                        this.g = c79Var;
                    }
                }
                i = this.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final x64 c() {
        x64 x64Var = (x64) this.b.a();
        if (x64Var == null || !x64Var.N()) {
            return null;
        }
        return x64Var;
    }

    public final nu7 d() {
        c79 c79Var = (c79) this.c.a();
        if (c79Var == null) {
            return null;
        }
        int length = c79Var.a.a.Y.length();
        bg7 bg7VarA = c79Var.a(0);
        long j = this.a;
        return new nu7(new fu7(bg7VarA, 0, j), new fu7(c79Var.a(Math.max(length - 1, 0)), length, j), false);
    }

    public final cp e() {
        c79 c79Var = (c79) this.c.a();
        return c79Var == null ? new cp("") : c79Var.a.a;
    }
}
