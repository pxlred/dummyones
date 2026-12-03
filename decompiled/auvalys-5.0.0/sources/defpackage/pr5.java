package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pr5 {
    public final /* synthetic */ byte a;
    public final ky b;
    public final Object c;

    public pr5(mr5 mr5Var) {
        this.a = (byte) 0;
        mr5Var.getClass();
        this.c = mr5Var;
        this.b = rw.t(false);
    }

    public final boolean a() {
        byte b = this.a;
        ky kyVar = this.b;
        switch (b) {
        }
        return kyVar.b();
    }

    public final boolean b() {
        ek1 ek1Var = null;
        switch (this.a) {
            case 0:
                if (!this.b.a()) {
                    return false;
                }
                ((mr5) this.c).j(null);
                return true;
            default:
                if (!this.b.a()) {
                    return false;
                }
                lw9 lw9Var = (lw9) this.c;
                synchronized (lw9Var.d) {
                    int i = lw9Var.e - 1;
                    lw9Var.e = i;
                    if (i == 0 && !lw9Var.g) {
                        lw9Var.f = rr5.Y(lw9Var.a, null, null, new c07((Object) lw9Var, ek1Var, (byte) 16), 3);
                    }
                }
                return true;
        }
    }

    public pr5(lw9 lw9Var) {
        this.a = (byte) 1;
        this.c = lw9Var;
        this.b = rw.t(false);
    }
}
