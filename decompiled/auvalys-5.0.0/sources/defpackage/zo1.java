package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zo1 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ zo1(boolean z, f13 f13Var, ll5 ll5Var, ce1 ce1Var, int i) {
        this.X = (byte) 9;
        this.Y = z;
        this.h0 = f13Var;
        this.Z = ll5Var;
        this.i0 = ce1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sg0.i((String) obj5, this.Y, (f13) obj4, (lo1) obj3, (lf1) obj, o42.t0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                s38.g((oc9) obj5, (ny3) obj4, (List) obj3, this.Y, (lf1) obj, o42.t0(1));
                break;
            case 2:
                im1 im1Var = (im1) obj5;
                fw0 fw0Var = (fw0) obj4;
                Context context = (Context) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    boolean zI = b33Var.i(im1Var) | b33Var.i(fw0Var) | b33Var.i(context);
                    Object objP = b33Var.P();
                    if (zI || objP == kf1.a) {
                        objP = new wz3(im1Var, fw0Var, context, (byte) 9);
                        b33Var.k0(objP);
                    }
                    ym4.i(0, b33Var, (f13) objP, this.Y);
                    break;
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                ws4.d((iq4) obj5, (du4) obj3, this.Y, (f13) obj4, (lf1) obj, o42.t0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                k02.c((String) obj5, this.Y, (y13) obj3, (f13) obj4, (lf1) obj, o42.t0(3073));
                break;
            case 5:
                ((Integer) obj2).getClass();
                y12.i((hl3) obj4, (String) obj5, this.Y, (h13) obj3, (lf1) obj, o42.t0(385));
                break;
            case 6:
                aq5 aq5Var = (aq5) obj5;
                r49 r49Var = (r49) obj4;
                p08 p08Var = (p08) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    js5.p0.g(this.Y, aq5Var, null, r49Var, p08Var, 0.0f, 0.0f, b33Var2, 100663296, 200);
                    break;
                }
            case 7:
                ((Integer) obj2).getClass();
                y06.r((zt5) obj5, this.Y, (f13) obj4, (ce1) obj3, (lf1) obj, o42.t0(3457));
                break;
            case 8:
                ((Integer) obj2).getClass();
                ps7.s((String) obj5, this.Y, (ll5) obj3, (f13) obj4, (lf1) obj, o42.t0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                gf8.E(this.Y, (f13) obj4, (ll5) obj5, (ce1) obj3, (lf1) obj, o42.t0(3121));
                break;
            default:
                ((Integer) obj2).getClass();
                l80.c((v09) obj5, this.Y, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ zo1(hl3 hl3Var, String str, boolean z, h13 h13Var, int i) {
        this.X = (byte) 5;
        this.h0 = hl3Var;
        this.Z = str;
        this.Y = z;
        this.i0 = h13Var;
    }

    public /* synthetic */ zo1(iq4 iq4Var, du4 du4Var, boolean z, f13 f13Var, int i) {
        this.X = (byte) 3;
        this.Z = iq4Var;
        this.i0 = du4Var;
        this.Y = z;
        this.h0 = f13Var;
    }

    public /* synthetic */ zo1(oc9 oc9Var, ny3 ny3Var, List list, boolean z, int i) {
        this.X = (byte) 1;
        this.Z = oc9Var;
        this.h0 = ny3Var;
        this.i0 = list;
        this.Y = z;
    }

    public /* synthetic */ zo1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
    }

    public /* synthetic */ zo1(String str, boolean z, Object obj, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Z = str;
        this.Y = z;
        this.i0 = obj;
        this.h0 = f13Var;
    }

    public /* synthetic */ zo1(byte b, int i, f13 f13Var, Object obj, Object obj2, boolean z) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
        this.h0 = f13Var;
        this.i0 = obj2;
    }
}
