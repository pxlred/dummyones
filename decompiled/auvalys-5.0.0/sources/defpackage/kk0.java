package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kk0 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ nk0 Y;

    public /* synthetic */ kk0(nk0 nk0Var, byte b) {
        this.X = b;
        this.Y = nk0Var;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        nk0 nk0Var = this.Y;
        switch (b) {
            case 0:
                gr0 gr0Var = (gr0) obj;
                jo0 jo0Var = nk0Var.b;
                if (gr0Var instanceof cr0) {
                    if (((cr0) gr0Var).a.equals(jo0Var.a)) {
                        nk0Var.d(gr0Var);
                        break;
                    } else {
                        qi0.p("Check failed.");
                    }
                } else if (gr0Var instanceof er0) {
                    if (tt3.o0(((er0) gr0Var).a, jo0Var.a)) {
                        nk0Var.d(gr0Var);
                        break;
                    } else {
                        qi0.p("Check failed.");
                    }
                }
                break;
            default:
                int i = nk0.H;
                nk0Var.d(dr0.a);
                break;
        }
        return dj9Var;
    }
}
