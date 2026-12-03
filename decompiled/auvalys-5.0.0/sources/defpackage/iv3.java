package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class iv3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ll5 Y;
    public final /* synthetic */ ce1 Z;
    public final /* synthetic */ byte h0;
    public final /* synthetic */ boolean i0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iv3(ll5 ll5Var, ce1 ce1Var, int i, int i2, byte b) {
        this.X = b;
        this.Y = ll5Var;
        this.Z = ce1Var;
        this.h0 = i;
        this.i0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.i0;
        byte b2 = this.h0;
        ce1 ce1Var = this.Z;
        ll5 ll5Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                qv3.h(ll5Var, ce1Var, lf1Var, o42.t0(b2 | 1), z ? 1 : 0);
                break;
            default:
                gf8.C(ll5Var, ce1Var, lf1Var, o42.t0(b2 | 1), z ? 1 : 0);
                break;
        }
        return dj9Var;
    }
}
