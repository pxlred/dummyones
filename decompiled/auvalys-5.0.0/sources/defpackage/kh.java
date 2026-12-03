package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kh implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ kh(int i, long j, f13 f13Var, f13 f13Var2) {
        this.X = (byte) 4;
        this.Y = j;
        this.Z = f13Var;
        this.h0 = f13Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sd0.h((iy5) obj4, (ll5) obj3, this.Y, (lf1) obj, o42.t0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                sg0.w((d70) obj4, (sp1) obj3, this.Y, (lf1) obj, o42.t0(9));
                break;
            case 2:
                x46 x46Var = (x46) obj4;
                x13 x13Var = (x13) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    v62.p(this.Y, ((h75) b33Var.k(j75.b)).b.m, rw.Y(417635459, new i(x46Var, x13Var, (byte) 16), b33Var), b33Var, 384);
                    break;
                }
            case 3:
                ((Integer) obj2).getClass();
                ((t) obj4).e((v05) obj3, this.Y, (lf1) obj, o42.t0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                rr5.h(this.Y, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(49));
                break;
            case 5:
                String str = (String) obj4;
                String str2 = (String) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    e86 e86Var = di3.a;
                    y32.g(str, str2, wl1.f(null, "flame"), this.Y, b33Var2, 0, 0);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                s22.h((String) obj4, this.Y, (ll5) obj3, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ kh(long j, x46 x46Var, x13 x13Var) {
        this.X = (byte) 2;
        this.Y = j;
        this.Z = x46Var;
        this.h0 = x13Var;
    }

    public /* synthetic */ kh(long j, String str, String str2) {
        this.X = (byte) 5;
        this.Z = str;
        this.h0 = str2;
        this.Y = j;
    }

    public /* synthetic */ kh(Object obj, Object obj2, long j, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = j;
    }

    public /* synthetic */ kh(String str, long j, ll5 ll5Var, int i) {
        this.X = (byte) 6;
        this.Z = str;
        this.Y = j;
        this.h0 = ll5Var;
    }
}
