package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xp1 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ short Z;
    public final /* synthetic */ byte h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xp1(Object obj, ll5 ll5Var, hq2 hq2Var, String str, ce1 ce1Var, int i, int i2) {
        this.X = (byte) 0;
        this.i0 = obj;
        this.j0 = ll5Var;
        this.k0 = hq2Var;
        this.Y = str;
        this.l0 = ce1Var;
        this.Z = i;
        this.h0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        Object obj3 = this.i0;
        dj9 dj9Var = dj9.a;
        short s = this.Z;
        Object obj4 = this.l0;
        Object obj5 = this.k0;
        Object obj6 = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(s | 1);
                l6a.e(this.i0, (ll5) obj6, (hq2) obj5, this.Y, (ce1) obj4, (lf1) obj, iT0, this.h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(s | 1);
                s38.f(this.Y, (String) obj3, (v13) obj6, (f13) obj5, (f13) obj4, (lf1) obj, iT02, this.h0);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(s | 1);
                v62.o(this.Y, (String) obj3, (Float) obj6, (f13) obj5, (List) obj4, (lf1) obj, iT03, this.h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT04 = o42.t0(s | 1);
                mj7.b0(this.Y, (yq) obj3, (f13) obj6, (f13) obj5, (ce1) obj4, (lf1) obj, iT04, this.h0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xp1(String str, Object obj, Object obj2, f13 f13Var, Object obj3, int i, int i2, byte b) {
        this.X = b;
        this.Y = str;
        this.i0 = obj;
        this.j0 = obj2;
        this.k0 = f13Var;
        this.l0 = obj3;
        this.Z = i;
        this.h0 = i2;
    }
}
