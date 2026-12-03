package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hk5 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ im1 Z;
    public final /* synthetic */ zq5 h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ pj8 p0;
    public final /* synthetic */ Object q0;

    public /* synthetic */ hk5(xc7 xc7Var, jp9 jp9Var, zc7 zc7Var, yc7 yc7Var, xc7 xc7Var2, boolean z, im1 im1Var, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4, um umVar) {
        this.i0 = xc7Var;
        this.k0 = jp9Var;
        this.l0 = zc7Var;
        this.m0 = yc7Var;
        this.j0 = xc7Var2;
        this.Y = z;
        this.Z = im1Var;
        this.h0 = zq5Var;
        this.n0 = zq5Var2;
        this.o0 = zq5Var3;
        this.p0 = zq5Var4;
        this.q0 = umVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.h0;
        Object obj2 = this.q0;
        pj8 pj8Var = this.p0;
        Object obj3 = this.o0;
        Object obj4 = this.n0;
        Object obj5 = this.m0;
        Object obj6 = this.l0;
        Object obj7 = this.k0;
        Object obj8 = this.j0;
        Object obj9 = this.i0;
        switch (b) {
            case 0:
                xc7 xc7Var = (xc7) obj9;
                xc7 xc7Var2 = (xc7) obj8;
                zq5 zq5Var2 = (zq5) obj4;
                zq5 zq5Var3 = (zq5) obj3;
                zq5 zq5Var4 = (zq5) pj8Var;
                um umVar = (um) obj2;
                rn6 rn6Var = (rn6) obj;
                long jY = s22.Y(rn6Var, false);
                int i = (int) (jY >> 32);
                int i2 = (int) (jY & 4294967295L);
                xc7Var.X = Math.abs(Float.intBitsToFloat(i2)) + Math.abs(Float.intBitsToFloat(i)) + xc7Var.X;
                long j = rn6Var.b;
                ((jp9) obj7).a(j, rn6Var.c);
                ((zc7) obj6).X = j;
                rn6Var.a();
                if (((yc7) obj5).X != 1) {
                    ((yj5) zq5Var.getValue()).b.b(Float.valueOf(-Float.intBitsToFloat(i2)));
                    break;
                } else {
                    jk5.s(xc7Var2, this.Y, this.Z, zq5Var2, zq5Var3, zq5Var4, umVar, Float.intBitsToFloat(i));
                    break;
                }
            default:
                List list = (List) obj9;
                pj8 pj8Var2 = (pj8) obj8;
                th6 th6Var = (th6) obj7;
                Context context = (Context) obj6;
                List list2 = (List) obj5;
                String str = (String) obj4;
                bq bqVar = (bq) obj3;
                pj8 pj8Var3 = (pj8) obj2;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4.b0(lb4Var, "header", new ce1(-1702388463, true, new w(list, pj8Var2, (byte) 21)), 2);
                boolean z = this.Y;
                im1 im1Var = this.Z;
                lb4.b0(lb4Var, "buttons", new ce1(-1422330630, true, new os4(z, th6Var, list, context, im1Var, list2, str, bqVar, pj8Var2)), 2);
                if (!list.isEmpty()) {
                    lb4.b0(lb4Var, "sort", new ce1(-253813162, true, new z6((Object) bqVar, (Object) pj8Var, (Object) pj8Var3, (byte) 20)), 2);
                }
                if (((List) zq5Var.getValue()) != null && list.isEmpty() && !(((ip7) pj8Var2.getValue()) instanceof hp7)) {
                    lb4.b0(lb4Var, "empty", l80.m, 2);
                }
                lb4Var.c0(list.size(), new yf4(new o84((byte) 18), list, (byte) 18), new vv4(list, (byte) 4), new ce1(2039820996, true, new uv4(list, th6Var, context, im1Var, list2, str, (byte) 1)));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ hk5(List list, zq5 zq5Var, boolean z, th6 th6Var, Context context, im1 im1Var, List list2, String str, bq bqVar, pj8 pj8Var, pj8 pj8Var2, zq5 zq5Var2) {
        this.i0 = list;
        this.j0 = zq5Var;
        this.Y = z;
        this.k0 = th6Var;
        this.l0 = context;
        this.Z = im1Var;
        this.m0 = list2;
        this.n0 = str;
        this.o0 = bqVar;
        this.p0 = pj8Var;
        this.q0 = pj8Var2;
        this.h0 = zq5Var2;
    }
}
