package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class m37 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ int Y;
    public final /* synthetic */ hl3 Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ short k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ w13 p0;
    public final /* synthetic */ w13 q0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m37(int i, hl3 hl3Var, hl3 hl3Var2, String str, ai6 ai6Var, boolean z, String str2, boolean z2, f13 f13Var, f13 f13Var2, int i2, int i3) {
        this.Y = i;
        this.Z = hl3Var;
        this.l0 = hl3Var2;
        this.m0 = str;
        this.o0 = ai6Var;
        this.h0 = z;
        this.n0 = str2;
        this.i0 = z2;
        this.p0 = f13Var;
        this.q0 = f13Var2;
        this.j0 = i2;
        this.k0 = i3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.j0;
        w13 w13Var = this.q0;
        w13 w13Var2 = this.p0;
        Object obj3 = this.o0;
        Object obj4 = this.n0;
        Object obj5 = this.m0;
        Object obj6 = this.l0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                o47.a(this.Y, this.Z, (hl3) obj6, (String) obj5, (ai6) obj3, this.h0, (String) obj4, this.i0, (f13) w13Var2, (f13) w13Var, (lf1) obj, iT0, this.k0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                am7.c((aj0) obj6, (du6) obj5, this.Y, (List) obj4, (x13) obj3, this.Z, this.h0, this.i0, (x13) w13Var2, (h13) w13Var, (lf1) obj, iT02, this.k0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m37(aj0 aj0Var, du6 du6Var, int i, List list, x13 x13Var, hl3 hl3Var, boolean z, boolean z2, x13 x13Var2, h13 h13Var, int i2, int i3) {
        this.l0 = aj0Var;
        this.m0 = du6Var;
        this.Y = i;
        this.n0 = list;
        this.o0 = x13Var;
        this.Z = hl3Var;
        this.h0 = z;
        this.i0 = z2;
        this.p0 = x13Var2;
        this.q0 = h13Var;
        this.j0 = i2;
        this.k0 = i3;
    }
}
