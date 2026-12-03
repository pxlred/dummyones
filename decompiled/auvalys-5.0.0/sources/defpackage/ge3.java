package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge3 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ pj8 Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;

    public /* synthetic */ ge3(ny0 ny0Var, List list, List list2, oy0 oy0Var, f13 f13Var, wp7 wp7Var, pj8 pj8Var, bq bqVar, ce3 ce3Var, ny3 ny3Var, h13 h13Var, v13 v13Var) {
        this.h0 = ny0Var;
        this.i0 = list;
        this.j0 = list2;
        this.k0 = oy0Var;
        this.Y = f13Var;
        this.l0 = wp7Var;
        this.Z = pj8Var;
        this.m0 = bqVar;
        this.n0 = ce3Var;
        this.o0 = ny3Var;
        this.p0 = h13Var;
        this.q0 = v13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.q0;
        Object obj3 = this.p0;
        Object obj4 = this.o0;
        Object obj5 = this.n0;
        Object obj6 = this.m0;
        Object obj7 = this.l0;
        Object obj8 = this.k0;
        Object obj9 = this.j0;
        Object obj10 = this.i0;
        Object obj11 = this.h0;
        switch (b) {
            case 0:
                ny0 ny0Var = (ny0) obj11;
                List list = (List) obj10;
                List list2 = (List) obj9;
                oy0 oy0Var = (oy0) obj8;
                wp7 wp7Var = (wp7) obj7;
                bq bqVar = (bq) obj6;
                ce3 ce3Var = (ce3) obj5;
                ny3 ny3Var = (ny3) obj4;
                h13 h13Var = (h13) obj3;
                v13 v13Var = (v13) obj2;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                if (ny0Var == null) {
                    lb4.b0(lb4Var, "greeting", new ce1(814955668, true, new z6(this.Y, (Object) wp7Var, (Object) this.Z, (byte) 11)), 2);
                    lb4.b0(lb4Var, "streak", new ce1(-1488494325, true, new k8(wp7Var, (byte) 1)), 2);
                }
                if (!((List) be3.e.getValue()).isEmpty()) {
                    lb4.b0(lb4Var, "chips", new ce1(-1957507317, true, new w(ny0Var, bqVar, (byte) 12)), 2);
                } else if (!be3.e()) {
                    lb4.b0(lb4Var, "chips-loading", st3.c, 2);
                }
                if (ny0Var == null) {
                    lb4Var.c0(list.size(), new sc3((byte) 13), new sc3((byte) 14), new ce1(-1737836075, true, new qj(wp7Var, list)));
                }
                lb4Var.c0(list2.size(), new z8(new sc3((byte) 15), list2, (byte) 24), new z8(new sc3((byte) 16), list2, (byte) 25), new ce1(802480018, true, new se3(list2, ce3Var, wp7Var, ny3Var, h13Var, v13Var, (byte) 0)));
                if (!be3.e()) {
                    if (!list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            ss7 ss7Var = ((rs7) it.next()).b;
                            if (ss7Var == ss7.n0 || ss7Var == ss7.m0) {
                                if (ny0Var != null) {
                                }
                            }
                        }
                    }
                    lb4.b0(lb4Var, "shimmer", new ce1(1642081037, true, new yf0(ce3Var, (byte) 8)), 2);
                } else if (ny0Var != null && oy0Var != null && oy0Var.b && list2.isEmpty()) {
                    lb4.b0(lb4Var, "shimmer", new ce1(1642081037, true, new yf0(ce3Var, (byte) 8)), 2);
                    break;
                }
                break;
            default:
                fq2 fq2Var = (fq2) obj11;
                rc8 rc8Var = (rc8) obj10;
                im1 im1Var = (im1) obj9;
                k35 k35Var = (k35) obj8;
                fc5 fc5Var = (fc5) obj7;
                Context context = (Context) obj6;
                t98 t98Var = (t98) obj3;
                zq5 zq5Var = (zq5) obj2;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                f13 f13Var = this.Y;
                pj8 pj8Var = this.Z;
                lb4.b0(lb4Var2, null, new ce1(152668401, true, new l37(rc8Var, im1Var, k35Var, fc5Var, f13Var, context, pj8Var, (zq5) obj5)), 3);
                q25 q25Var = (q25) ((pj8) obj4).getValue();
                if (q25Var != null) {
                    lb4.b0(lb4Var2, null, new ce1(-204786418, true, new sz7(q25Var, im1Var, k35Var, fc5Var, f13Var, pj8Var, (byte) 5)), 3);
                }
                List list3 = fq2Var.a;
                lb4Var2.c0(list3.size(), new yf4(new n15((byte) 17), list3, (byte) 17), new vv4(list3, (byte) 3), new ce1(802480018, true, new n45(list3, t98Var, rc8Var, im1Var, k35Var, fc5Var, f13Var, context, zq5Var, pj8Var, (byte) 0)));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ge3(fq2 fq2Var, rc8 rc8Var, im1 im1Var, k35 k35Var, fc5 fc5Var, f13 f13Var, Context context, pj8 pj8Var, zq5 zq5Var, pj8 pj8Var2, t98 t98Var, zq5 zq5Var2) {
        this.h0 = fq2Var;
        this.i0 = rc8Var;
        this.j0 = im1Var;
        this.k0 = k35Var;
        this.l0 = fc5Var;
        this.Y = f13Var;
        this.m0 = context;
        this.Z = pj8Var;
        this.n0 = zq5Var;
        this.o0 = pj8Var2;
        this.p0 = t98Var;
        this.q0 = zq5Var2;
    }
}
