package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class eh0 implements v13 {
    public final /* synthetic */ byte X = 3;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ short i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eh0(int i, boolean z, f13 f13Var, h13 h13Var, b66 b66Var, f13 f13Var2, f13 f13Var3, f13 f13Var4, int i2, int i3) {
        this.h0 = i;
        this.Z = z;
        this.Y = f13Var;
        this.j0 = h13Var;
        this.k0 = b66Var;
        this.l0 = f13Var2;
        this.m0 = f13Var3;
        this.n0 = f13Var4;
        this.i0 = i3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        int i = this.h0;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        Object obj5 = this.l0;
        Object obj6 = this.k0;
        Object obj7 = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                eh9.K(this.Y, (ll5) obj7, this.Z, (p08) obj6, (yg0) obj5, (x46) obj4, (x13) obj3, (lf1) obj, iT0, this.i0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                s22.d((String) obj7, (String) obj6, this.Y, (f13) obj5, (String) obj4, (String) obj3, this.Z, (lf1) obj, iT02, this.i0);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                w02.c((String) obj7, (String) obj6, (List) obj5, this.Y, (hl3) obj4, this.Z, (x13) obj3, (lf1) obj, iT03, this.i0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT04 = o42.t0(32769);
                a66.n(this.h0, this.Z, this.Y, (h13) obj7, (b66) obj6, (f13) obj5, (f13) obj4, (f13) obj3, (lf1) obj, iT04, this.i0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eh0(f13 f13Var, ll5 ll5Var, boolean z, p08 p08Var, yg0 yg0Var, x46 x46Var, x13 x13Var, int i, int i2) {
        this.Y = f13Var;
        this.j0 = ll5Var;
        this.Z = z;
        this.k0 = p08Var;
        this.l0 = yg0Var;
        this.m0 = x46Var;
        this.n0 = x13Var;
        this.h0 = i;
        this.i0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eh0(String str, String str2, f13 f13Var, f13 f13Var2, String str3, String str4, boolean z, int i, int i2) {
        this.j0 = str;
        this.k0 = str2;
        this.Y = f13Var;
        this.l0 = f13Var2;
        this.m0 = str3;
        this.n0 = str4;
        this.Z = z;
        this.h0 = i;
        this.i0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eh0(String str, String str2, List list, f13 f13Var, hl3 hl3Var, boolean z, x13 x13Var, int i, int i2) {
        this.j0 = str;
        this.k0 = str2;
        this.l0 = list;
        this.Y = f13Var;
        this.m0 = hl3Var;
        this.Z = z;
        this.n0 = x13Var;
        this.h0 = i;
        this.i0 = i2;
    }
}
