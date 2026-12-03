package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v58 extends df1 {
    public Object b;
    public Object c;
    public uq5 d;
    public uq5 e;
    public ex7 f;
    public final gs7 g;
    public final dp5 h;

    public v58() {
        super((byte) 2);
        this.g = new gs7((Object) this, (byte) 9);
        gk5 gk5Var = new gk5(this, (byte) 18);
        g98.b(g98.a);
        synchronized (g98.c) {
            g98.h = i81.a1(gk5Var, g98.h);
        }
        this.h = new dp5(gk5Var, (byte) 5);
    }

    @Override // defpackage.df1
    public final void c(ex7 ex7Var) {
        this.c = null;
        this.e = null;
    }

    @Override // defpackage.df1
    public final void d() {
        synchronized (this.a) {
            try {
                this.b = this.c;
                if (this.e == null) {
                    this.d = null;
                } else {
                    uq5 uq5Var = this.d;
                    if (uq5Var == null) {
                        uq5 uq5Var2 = lp7.a;
                        uq5Var = new uq5();
                        this.d = uq5Var;
                    }
                    this.d = this.e;
                    this.e = uq5Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.df1
    public final void e() {
        this.h.b();
        this.c = null;
        this.e = null;
        synchronized (this.a) {
            this.f = null;
            this.b = null;
            this.d = null;
        }
    }

    @Override // defpackage.df1
    public final h13 q(ex7 ex7Var) {
        ex7 ex7Var2 = this.f;
        if (ex7Var2 != null && !ex7Var2.equals(ex7Var)) {
            qt6.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.f = ex7Var;
        return this.g;
    }

    @Override // defpackage.df1
    public final void r(rv0 rv0Var) {
        this.f = null;
        this.c = null;
        this.e = null;
        d();
    }
}
