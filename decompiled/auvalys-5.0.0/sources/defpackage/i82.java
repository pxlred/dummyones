package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class i82 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ v13 Y;

    public /* synthetic */ i82(v13 v13Var, byte b) {
        this.X = b;
        this.Y = v13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        v13 v13Var = this.Y;
        switch (b) {
            case 0:
                rn6 rn6Var = (rn6) obj;
                v13Var.l(rn6Var, Float.valueOf(Float.intBitsToFloat((int) (s22.Y(rn6Var, false) >> 32))));
                rn6Var.a();
                break;
            case 1:
                rn6 rn6Var2 = (rn6) obj;
                v13Var.l(rn6Var2, Float.valueOf(Float.intBitsToFloat((int) (s22.Y(rn6Var2, false) & 4294967295L))));
                rn6Var2.a();
                break;
            default:
                po poVar = (po) obj;
                v13Var.l(poVar.e.getValue(), mj7.n.b.b(poVar.f));
                break;
        }
        return dj9Var;
    }
}
