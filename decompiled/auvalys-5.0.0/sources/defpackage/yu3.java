package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yu3 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ ll5 Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ short k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ w13 p0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yu3(String str, h13 h13Var, ll5 ll5Var, String str2, String str3, boolean z, boolean z2, k54 k54Var, f13 f13Var, int i, int i2) {
        this.l0 = str;
        this.Y = h13Var;
        this.Z = ll5Var;
        this.m0 = str2;
        this.n0 = str3;
        this.h0 = z;
        this.i0 = z2;
        this.o0 = k54Var;
        this.p0 = f13Var;
        this.j0 = i;
        this.k0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.j0;
        w13 w13Var = this.p0;
        Object obj3 = this.o0;
        Object obj4 = this.n0;
        Object obj5 = this.l0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                cv3.a((List) obj5, this.m0, this.Y, (x13) obj3, this.Z, (h13) obj4, this.h0, this.i0, (x13) w13Var, (lf1) obj, iT0, this.k0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                c0a.a((String) obj5, this.Y, this.Z, (String) this.m0, (String) obj4, this.h0, this.i0, (k54) obj3, (f13) w13Var, (lf1) obj, iT02, this.k0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yu3(List list, Object obj, h13 h13Var, x13 x13Var, ll5 ll5Var, h13 h13Var2, boolean z, boolean z2, x13 x13Var2, int i, int i2) {
        this.l0 = list;
        this.m0 = obj;
        this.Y = h13Var;
        this.o0 = x13Var;
        this.Z = ll5Var;
        this.n0 = h13Var2;
        this.h0 = z;
        this.i0 = z2;
        this.p0 = x13Var2;
        this.j0 = i;
        this.k0 = i2;
    }
}
