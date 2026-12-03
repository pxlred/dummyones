package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qq implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ qq(boolean z, bg7 bg7Var, b69 b69Var, int i) {
        this.X = (byte) 4;
        this.Y = z;
        this.h0 = bg7Var;
        this.i0 = b69Var;
        this.Z = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        Object obj3 = this.i0;
        boolean z = this.Y;
        Object obj4 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                eh9.G((th6) obj4, (pj8) obj3, z, (lf1) obj, o42.t0(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                tt3.l0((oe0) obj4, (wp7) obj3, z, (lf1) obj, o42.t0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                rw.a((f13) obj4, z, (ce1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                yd5.h((u15) obj4, (ej6) obj3, z, (lf1) obj, o42.t0(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                lo8.a(z, (bg7) obj4, (b69) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                qp8.c((ll5) obj4, z, (h13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ qq(Object obj, boolean z, w13 w13Var, int i, byte b) {
        this.X = b;
        this.h0 = obj;
        this.Y = z;
        this.i0 = w13Var;
        this.Z = i;
    }

    public /* synthetic */ qq(Object obj, Object obj2, boolean z, int i, byte b) {
        this.X = b;
        this.h0 = obj;
        this.i0 = obj2;
        this.Y = z;
        this.Z = i;
    }
}
