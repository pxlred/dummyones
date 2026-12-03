package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ta4 {
    public final Object a;
    public final ua4 b;
    public int d;
    public ta4 e;
    public boolean f;
    public int c = -1;
    public final e86 g = n62.N(null);

    public ta4(Object obj, ua4 ua4Var) {
        this.a = obj;
        this.b = ua4Var;
    }

    public final ta4 a() {
        if (this.f) {
            jq3.c("Pin should not be called on an already disposed item ");
        }
        if (this.d == 0) {
            this.b.X.add(this);
            ta4 ta4Var = (ta4) this.g.getValue();
            if (ta4Var != null) {
                ta4Var.a();
            } else {
                ta4Var = null;
            }
            this.e = ta4Var;
        }
        this.d++;
        return this;
    }

    public final void b() {
        if (this.f) {
            return;
        }
        if (this.d <= 0) {
            jq3.c("Release should only be called once");
        }
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            this.b.X.remove(this);
            ta4 ta4Var = this.e;
            if (ta4Var != null) {
                ta4Var.b();
            }
            this.e = null;
        }
    }
}
