package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yu7 {
    public final long a;
    public final hw7 b;
    public final long c;
    public eq d = eq.m0;
    public zo5 e;
    public final bf0 f;
    public final ll5 g;

    public yu7(long j, hw7 hw7Var, long j2) {
        this.a = j;
        this.b = hw7Var;
        this.c = j2;
        bf0 bf0Var = new bf0();
        this.f = bf0Var;
        ll5 ll5VarT = s55.t(new cw7(hw7Var, j, new xu7(this, (byte) 3)), bf0Var);
        on6.a.getClass();
        this.g = w22.L(ll5VarT, st3.o);
    }

    public final void a() {
        xu7 xu7Var = new xu7(this, (byte) 0);
        xu7 xu7Var2 = new xu7(this, (byte) 1);
        xu7 xu7Var3 = new xu7(this, (byte) 2);
        bf0 bf0Var = this.f;
        long j = this.a;
        zo5 zo5Var = new zo5(j, xu7Var, xu7Var2, xu7Var3, bf0Var);
        hw7 hw7Var = this.b;
        eq5 eq5Var = hw7Var.c;
        if (j == 0) {
            jq3.a("The selectable contains an invalid id: " + j);
        }
        if (eq5Var.b(j)) {
            jq3.a("Another selectable with the id: " + j + " has already subscribed.");
        }
        eq5Var.i(j, zo5Var);
        hw7Var.b.add(zo5Var);
        hw7Var.a = false;
        this.e = zo5Var;
    }

    public final void b() {
        zo5 zo5Var = this.e;
        if (zo5Var != null) {
            hw7 hw7Var = this.b;
            eq5 eq5Var = hw7Var.c;
            long j = zo5Var.a;
            if (eq5Var.b(j)) {
                hw7Var.b.remove(zo5Var);
                eq5Var.g(j);
                uu7 uu7Var = hw7Var.j;
                if (uu7Var != null) {
                    uu7Var.b(Long.valueOf(j));
                }
            }
            this.e = null;
        }
    }

    public final void c(c79 c79Var) {
        uu7 uu7Var;
        c79 c79Var2 = (c79) this.d.Z;
        if (c79Var2 != null && !tt3.o0(c79Var2.a.a, c79Var.a.a) && (uu7Var = this.b.i) != null) {
            uu7Var.b(Long.valueOf(this.a));
        }
        this.d = eq.q(this.d, null, c79Var, null, 5);
    }
}
