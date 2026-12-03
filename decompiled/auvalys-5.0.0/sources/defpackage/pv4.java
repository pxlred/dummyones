package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pv4 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ th6 Z;
    public final /* synthetic */ List h0;
    public final /* synthetic */ Context i0;
    public final /* synthetic */ im1 j0;
    public final /* synthetic */ List k0;
    public final /* synthetic */ String l0;

    public /* synthetic */ pv4(boolean z, th6 th6Var, List list, Context context, im1 im1Var, List list2, String str, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = th6Var;
        this.h0 = list;
        this.i0 = context;
        this.j0 = im1Var;
        this.k0 = list2;
        this.l0 = str;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = false;
        zh0 zh0Var = kf1.a;
        List list = this.h0;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    boolean z2 = this.Y;
                    th6 th6Var = this.Z;
                    if (z2 && th6Var.e()) {
                        z = true;
                    }
                    boolean z3 = !list.isEmpty();
                    boolean zH = b33Var.h(z2) | b33Var.i(th6Var);
                    Context context = this.i0;
                    boolean zI = zH | b33Var.i(context);
                    im1 im1Var = this.j0;
                    boolean zI2 = zI | b33Var.i(im1Var);
                    List list2 = this.k0;
                    boolean zI3 = zI2 | b33Var.i(list2);
                    String str = this.l0;
                    boolean zG = zI3 | b33Var.g(str);
                    Object objP = b33Var.P();
                    if (zG || objP == zh0Var) {
                        qv4 qv4Var = new qv4(z2, th6Var, context, im1Var, list2, str, (byte) 1);
                        list2 = list2;
                        th6Var = th6Var;
                        b33Var.k0(qv4Var);
                        objP = qv4Var;
                    }
                    f13 f13Var = (f13) objP;
                    boolean zI4 = b33Var.i(context) | b33Var.i(im1Var) | b33Var.i(th6Var) | b33Var.i(list2) | b33Var.g(str);
                    Object objP2 = b33Var.P();
                    if (zI4 || objP2 == zh0Var) {
                        rv4 rv4Var = new rv4(context, im1Var, th6Var, list2, str, (byte) 1);
                        b33Var.k0(rv4Var);
                        objP2 = rv4Var;
                    }
                    o42.p(z, z3, f13Var, (f13) objP2, null, false, null, b33Var, 24576, 96);
                    break;
                }
                break;
            default:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    boolean z4 = this.Y;
                    th6 th6Var2 = this.Z;
                    if (z4 && th6Var2.e()) {
                        z = true;
                    }
                    boolean z5 = !list.isEmpty();
                    boolean zH2 = b33Var2.h(z4) | b33Var2.i(th6Var2);
                    Context context2 = this.i0;
                    boolean zI5 = zH2 | b33Var2.i(context2);
                    im1 im1Var2 = this.j0;
                    boolean zI6 = zI5 | b33Var2.i(im1Var2);
                    List list3 = this.k0;
                    boolean zI7 = zI6 | b33Var2.i(list3);
                    String str2 = this.l0;
                    boolean zG2 = b33Var2.g(str2) | zI7;
                    Object objP3 = b33Var2.P();
                    if (zG2 || objP3 == zh0Var) {
                        qv4 qv4Var2 = new qv4(z4, th6Var2, context2, im1Var2, list3, str2, (byte) 0);
                        b33Var2.k0(qv4Var2);
                        objP3 = qv4Var2;
                    }
                    f13 f13Var2 = (f13) objP3;
                    boolean zI8 = b33Var2.i(context2) | b33Var2.i(im1Var2) | b33Var2.i(th6Var2) | b33Var2.i(list3) | b33Var2.g(str2);
                    Object objP4 = b33Var2.P();
                    if (zI8 || objP4 == zh0Var) {
                        rv4 rv4Var2 = new rv4(context2, im1Var2, th6Var2, list3, str2, (byte) 0);
                        b33Var2.k0(rv4Var2);
                        objP4 = rv4Var2;
                    }
                    o42.p(z, z5, f13Var2, (f13) objP4, null, false, null, b33Var2, 24576, 96);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
