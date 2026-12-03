package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n06 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pk6 Y;
    public final /* synthetic */ r98 Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ wp7 i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ b66 l0;
    public final /* synthetic */ List m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ m06 o0;
    public final /* synthetic */ pj8 p0;

    public /* synthetic */ n06(pk6 pk6Var, r98 r98Var, Context context, wp7 wp7Var, boolean z, boolean z2, b66 b66Var, List list, String str, m06 m06Var, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = pk6Var;
        this.Z = r98Var;
        this.h0 = context;
        this.i0 = wp7Var;
        this.j0 = z;
        this.k0 = z2;
        this.l0 = b66Var;
        this.m0 = list;
        this.n0 = str;
        this.o0 = m06Var;
        this.p0 = pj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    pk6 pk6Var = this.Y;
                    Integer num = pk6Var.g;
                    r98 r98Var = this.Z;
                    int iIntValue2 = num != null ? num.intValue() : r98Var.size();
                    String strH = un9.h(R.plurals.pages_songs, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, b33Var);
                    this.h0.getResources().getClass();
                    a66.k(i81.Q0(rt.J0(new String[]{strH, y76.r(a66.w(r98Var))}), " • ", null, null, null, 62), b33Var, 0);
                    fv fvVar = pk6Var.a.c;
                    if (fvVar == null) {
                        b33Var.b0(-752466421);
                    } else {
                        b33Var.b0(-752466420);
                        List listY = r55.Y(fvVar);
                        wp7 wp7Var = this.i0;
                        boolean zI = b33Var.i(wp7Var);
                        Object objP = b33Var.P();
                        if (zI || objP == kf1.a) {
                            objP = new hw(wp7Var, (byte) 4);
                            b33Var.k0(objP);
                        }
                        st3.b(listY, (h13) objP, b33Var, 0);
                    }
                    b33Var.q(false);
                    String str = pk6Var.b;
                    String str2 = (str == null || rp8.e0(str)) ? null : str;
                    if (str2 == null) {
                        b33Var.b0(-752321155);
                    } else {
                        b33Var.b0(-752321154);
                        a66.c(str2, rr5.j0(il5.b, 0.0f, 8.0f, 0.0f, 0.0f, 13), 0, b33Var, 48, 4);
                    }
                    b33Var.q(false);
                    a66.f(rw.Y(-43495870, new bv(this.j0, this.k0, this.l0, this.m0, pk6Var, this.n0, this.o0, this.p0), b33Var), b33Var, 6);
                    break;
                }
                break;
            default:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    pk6 pk6Var2 = this.Y;
                    nj6 nj6Var = pk6Var2.a;
                    a66.h(nj6Var.d, nj6Var.b, 0, rw.Y(532250226, new n06(pk6Var2, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, (byte) 0), b33Var2), b33Var2, 3072, 4);
                    break;
                }
        }
        return dj9Var;
    }
}
