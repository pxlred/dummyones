package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hl implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ml Y;
    public final /* synthetic */ w39 Z;

    public /* synthetic */ hl(ml mlVar, w39 w39Var, byte b) {
        this.X = b;
        this.Y = mlVar;
        this.Z = w39Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        byte b2 = 8;
        w39 w39Var = this.Z;
        ml mlVar = this.Y;
        switch (b) {
            case 0:
                gl glVar = mlVar.f;
                x6 x6Var = new x6(w39Var, (byte) 6);
                ad7 ad7Var = new ad7();
                mlVar.e.c("dataBuilder", glVar, new r4(ad7Var, x6Var, b2));
                Object obj = ad7Var.X;
                if (obj != null) {
                    return (v39) obj;
                }
                tt3.N0("result");
                throw null;
            case 1:
                gl glVar2 = mlVar.g;
                hl hlVar = new hl(mlVar, w39Var, (byte) 2);
                ad7 ad7Var2 = new ad7();
                mlVar.e.c("positioner", glVar2, new r4(ad7Var2, hlVar, b2));
                Object obj2 = ad7Var2.X;
                if (obj2 != null) {
                    return (qc7) obj2;
                }
                tt3.N0("result");
                throw null;
            default:
                Object objA = mlVar.c.a();
                x64 x64Var = (x64) (((x64) objA).N() ? objA : null);
                return x64Var == null ? qc7.e : w39Var.C(x64Var).j(x64Var.m0(0L));
        }
    }
}
