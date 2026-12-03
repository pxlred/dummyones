package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xq4 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ long Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ th6 i0;
    public final /* synthetic */ im1 j0;
    public final /* synthetic */ List k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ zq5 p0;

    public /* synthetic */ xq4(r98 r98Var, m27 m27Var, wb4 wb4Var, long j, boolean z, th6 th6Var, z83 z83Var, im1 im1Var, zq5 zq5Var, k76 k76Var, b86 b86Var) {
        this.k0 = r98Var;
        this.l0 = m27Var;
        this.m0 = wb4Var;
        this.Y = j;
        this.h0 = z;
        this.i0 = th6Var;
        this.n0 = z83Var;
        this.j0 = im1Var;
        this.Z = zq5Var;
        this.o0 = k76Var;
        this.p0 = b86Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.p0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        Object obj5 = this.l0;
        switch (b) {
            case 0:
                r98 r98Var = (r98) this.k0;
                b86 b86Var = (b86) zq5Var;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                o84 o84Var = new o84((byte) 10);
                lb4Var.c0(r98Var.size(), new yf4(o84Var, r98Var, (byte) 8), new b9(r98Var, (byte) 25), new ce1(2039820996, true, new hr4(r98Var, (m27) obj5, (wb4) obj4, this.Y, this.h0, this.i0, r98Var, (z83) obj3, this.j0, this.Z, (k76) obj2, b86Var)));
                break;
            default:
                String str = (String) obj4;
                Context context = (Context) obj3;
                List list = (List) obj2;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                List list2 = this.k0;
                lb4.b0(lb4Var2, "header", new ce1(720520310, true, new le3(list2, (String) obj5, str, this.Y, this.Z)), 2);
                boolean z = this.h0;
                th6 th6Var = this.i0;
                im1 im1Var = this.j0;
                lb4.b0(lb4Var2, "buttons", new ce1(-1282103009, true, new pv4(z, th6Var, list2, context, im1Var, list, str, (byte) 1)), 2);
                if (((List) zq5Var.getValue()) != null && list2.isEmpty()) {
                    lb4.b0(lb4Var2, "empty", y06.b, 2);
                }
                lb4Var2.c0(list2.size(), new yf4(new o84((byte) 12), list2, (byte) 11), new b9(list2, (byte) 28), new ce1(2039820996, true, new uv4(list2, th6Var, context, im1Var, list, str, (byte) 0)));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ xq4(List list, String str, String str2, long j, zq5 zq5Var, boolean z, th6 th6Var, Context context, im1 im1Var, List list2, zq5 zq5Var2) {
        this.k0 = list;
        this.l0 = str;
        this.m0 = str2;
        this.Y = j;
        this.Z = zq5Var;
        this.h0 = z;
        this.i0 = th6Var;
        this.n0 = context;
        this.j0 = im1Var;
        this.o0 = list2;
        this.p0 = zq5Var2;
    }
}
