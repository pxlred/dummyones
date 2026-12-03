package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mm implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ byte h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ w13 j0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mm(h13 h13Var, ll5 ll5Var, h13 h13Var2, int i, int i2) {
        this.X = (byte) 0;
        this.i0 = h13Var;
        this.Y = ll5Var;
        this.j0 = h13Var2;
        this.Z = i;
        this.h0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        Object obj3 = this.Y;
        w13 w13Var = this.j0;
        Object obj4 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                yd5.a((h13) obj4, (ll5) obj3, (h13) w13Var, (lf1) obj, o42.t0(i | 1), this.h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                st3.c((ll5) obj3, (qd) obj4, (ce1) w13Var, (lf1) obj, o42.t0(i | 1), this.h0);
                break;
            case 2:
                ((Integer) obj2).getClass();
                rw.d((f13) obj4, (f13) w13Var, (ll5) obj3, (lf1) obj, o42.t0(i | 1), this.h0);
                break;
            default:
                ((Integer) obj2).getClass();
                kz7.q((f13) obj4, (v13) w13Var, (ce1) obj3, (lf1) obj, o42.t0(i | 1), this.h0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mm(f13 f13Var, w13 w13Var, Object obj, int i, int i2, byte b) {
        this.X = b;
        this.i0 = f13Var;
        this.j0 = w13Var;
        this.Y = obj;
        this.Z = i;
        this.h0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mm(ll5 ll5Var, qd qdVar, ce1 ce1Var, int i, int i2) {
        this.X = (byte) 1;
        this.Y = ll5Var;
        this.i0 = qdVar;
        this.j0 = ce1Var;
        this.Z = i;
        this.h0 = i2;
    }
}
