package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p05 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ v05 Y;
    public final /* synthetic */ u45 Z;

    public /* synthetic */ p05(byte b, v05 v05Var, u45 u45Var) {
        this.X = b;
        this.Y = v05Var;
        this.Z = u45Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        u45 u45Var = this.Z;
        v05 v05Var = this.Y;
        switch (b) {
            case 0:
                long jH = u45Var.a.h();
                long j = u45Var.d;
                v05Var.k(false);
                v05Var.a(jH, true);
                v05Var.Y = System.nanoTime() + 400000000;
                if (v05Var.Q > 0) {
                    v05Var.o.d(j, v05Var.l());
                }
                v05Var.c.a(j);
                return dj9Var;
            case 1:
                return new hg9(Integer.valueOf(v05Var.T.h()), Integer.valueOf(v05Var.R.h()), Long.valueOf(u45Var.c.h()));
            default:
                v05Var.k(false);
                v05Var.a(u45Var.a.h(), true);
                v05Var.o.a(u45Var.d, v05Var.l());
                u45Var.a(u45Var.d);
                return dj9Var;
        }
    }
}
