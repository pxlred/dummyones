package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class oo9 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ po9 Y;

    public /* synthetic */ oo9(po9 po9Var, byte b) {
        this.X = b;
        this.Y = po9Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        po9 po9Var = this.Y;
        switch (b) {
            case 0:
                po9Var.d = true;
                po9Var.f.a();
                return dj9Var;
            default:
                n92 n92Var = (n92) obj;
                l73 l73Var = po9Var.b;
                float f = po9Var.k;
                float f2 = po9Var.l;
                eq eqVarH0 = n92Var.H0();
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                try {
                    ((n85) eqVarH0.Y).I(f, f2, 0L);
                    l73Var.a(n92Var);
                    return dj9Var;
                } finally {
                    wl1.t(eqVarH0, jF);
                }
        }
    }
}
