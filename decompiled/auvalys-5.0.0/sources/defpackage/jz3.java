package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jz3 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ fk6 Z;
    public final /* synthetic */ bq h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ nj6 l0;
    public final /* synthetic */ String m0;
    public final /* synthetic */ Context n0;
    public final /* synthetic */ zq5 o0;

    public /* synthetic */ jz3(String str, nj6 nj6Var, String str2, String str3, boolean z, fk6 fk6Var, bq bqVar, boolean z2, Context context, zq5 zq5Var) {
        this.j0 = str;
        this.l0 = nj6Var;
        this.k0 = str2;
        this.m0 = str3;
        this.Y = z;
        this.Z = fk6Var;
        this.h0 = bqVar;
        this.i0 = z2;
        this.n0 = context;
        this.o0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        String str;
        boolean z;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = 2;
        byte b3 = 1;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String str2 = this.k0;
                    String str3 = this.m0;
                    ce1 ce1VarY = rw.Y(1124784839, new iz3(str2, str3, b2), b33Var);
                    nj6 nj6Var = this.l0;
                    fv fvVar = nj6Var.c;
                    if (fvVar == null || (str = fvVar.a) == null) {
                        str = nj6Var.e;
                    }
                    String str4 = str;
                    boolean z2 = this.Y;
                    fk6 fk6Var = this.Z;
                    bq bqVar = this.h0;
                    boolean z3 = this.i0;
                    String str5 = this.j0;
                    kz7.n(ce1VarY, str5, str4, 0.0f, rw.Y(1058384162, new jz3(z2, fk6Var, bqVar, z3, str3, str5, nj6Var, str2, this.n0, this.o0), b33Var), b33Var, 24582, 8);
                    break;
                }
                break;
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else if (!this.Y) {
                    b33Var2.b0(968854496);
                    b33Var2.q(false);
                    break;
                } else {
                    b33Var2.b0(967715711);
                    final fk6 fk6Var2 = this.Z;
                    boolean z4 = fk6Var2 != null;
                    final bq bqVar2 = this.h0;
                    boolean zI = b33Var2.i(bqVar2) | b33Var2.h(z4) | b33Var2.i(fk6Var2);
                    final boolean z5 = this.i0;
                    boolean zH = zI | b33Var2.h(z5);
                    final String str6 = this.j0;
                    boolean zG = zH | b33Var2.g(str6);
                    final String str7 = this.k0;
                    boolean zG2 = zG | b33Var2.g(str7);
                    final nj6 nj6Var2 = this.l0;
                    boolean zI2 = zG2 | b33Var2.i(nj6Var2);
                    final String str8 = this.m0;
                    boolean zG3 = zI2 | b33Var2.g(str8);
                    final Context context = this.n0;
                    boolean zI3 = zG3 | b33Var2.i(context);
                    Object objP = b33Var2.P();
                    if (zI3 || objP == kf1.a) {
                        final zq5 zq5Var = this.o0;
                        final boolean z6 = z4;
                        objP = new f13() { // from class: xy3
                            @Override // defpackage.f13
                            public final Object a() {
                                bq bqVar3 = bqVar2;
                                rr5.Y(bqVar3.b, null, null, new tv(z6, bqVar3, fk6Var2, z5, str6, str7, nj6Var2, str8, context, zq5Var, null), 3);
                                return dj9.a;
                            }
                        };
                        z = z6;
                        b33Var2.k0(objP);
                    } else {
                        z = z4;
                    }
                    ah.f((f13) objP, null, false, null, null, null, rw.Y(2059130459, new ap1(b3, z), b33Var2), b33Var2, 1572864, 62);
                    b33Var2.q(false);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ jz3(boolean z, fk6 fk6Var, bq bqVar, boolean z2, String str, String str2, nj6 nj6Var, String str3, Context context, zq5 zq5Var) {
        this.Y = z;
        this.Z = fk6Var;
        this.h0 = bqVar;
        this.i0 = z2;
        this.j0 = str;
        this.k0 = str2;
        this.l0 = nj6Var;
        this.m0 = str3;
        this.n0 = context;
        this.o0 = zq5Var;
    }
}
