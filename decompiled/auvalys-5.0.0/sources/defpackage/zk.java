package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zk implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ byte h0;
    public final /* synthetic */ Object i0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zk(ll5 ll5Var, f13 f13Var, boolean z, int i) {
        this.i0 = ll5Var;
        this.Z = f13Var;
        this.Y = z;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = this.h0;
        f13 f13Var = this.Z;
        boolean z = this.Y;
        Object obj3 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                rr5.o((ll5) obj3, f13Var, z, (lf1) obj, o42.t0(b2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                t32.e((String) obj3, z, f13Var, (lf1) obj, o42.t0(b2 | 1));
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zk(String str, boolean z, f13 f13Var, int i) {
        this.i0 = str;
        this.Y = z;
        this.Z = f13Var;
        this.h0 = i;
    }
}
