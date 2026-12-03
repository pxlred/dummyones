package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tm3 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ zq5 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ im1 h0;
    public final /* synthetic */ zq5 i0;
    public final /* synthetic */ zq5 j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    public /* synthetic */ tm3(im1 im1Var, qn3 qn3Var, rj4 rj4Var, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4, Context context, String str, boolean z) {
        this.Z = z;
        this.k0 = rj4Var;
        this.l0 = qn3Var;
        this.h0 = im1Var;
        this.Y = zq5Var;
        this.i0 = zq5Var2;
        this.j0 = zq5Var3;
        this.n0 = str;
        this.o0 = context;
        this.m0 = zq5Var4;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        Object obj5 = this.l0;
        Object obj6 = this.k0;
        switch (b) {
            case 0:
                zq5 zq5Var = (zq5) obj4;
                ((h54) obj).getClass();
                im1 im1Var = this.h0;
                zq5 zq5Var2 = this.Y;
                zq5 zq5Var3 = this.i0;
                zq5 zq5Var4 = this.j0;
                a52.h(im1Var, (qn3) obj5, (rj4) obj6, zq5Var2, zq5Var3, zq5Var4, zq5Var, (Context) obj2, (String) obj3, this.Z);
                break;
            default:
                t98 t98Var = (t98) obj6;
                Set set = (Set) obj5;
                cp cpVar = (cp) obj4;
                v13 v13Var = (v13) obj3;
                k76 k76Var = (k76) obj2;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                List list = (List) this.Y.getValue();
                if (list == null) {
                    list = ge2.X;
                }
                List list2 = list;
                lb4Var.c0(list2.size(), new yf4(new wr4((byte) 14), list2, (byte) 10), new b9(list2, (byte) 27), new ce1(802480018, true, new jt4(list2, t98Var, set, this.Z, cpVar, this.h0, v13Var, this.i0, k76Var, this.j0)));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ tm3(zq5 zq5Var, t98 t98Var, Set set, boolean z, cp cpVar, im1 im1Var, v13 v13Var, zq5 zq5Var2, k76 k76Var, zq5 zq5Var3) {
        this.Y = zq5Var;
        this.k0 = t98Var;
        this.l0 = set;
        this.Z = z;
        this.m0 = cpVar;
        this.h0 = im1Var;
        this.n0 = v13Var;
        this.i0 = zq5Var2;
        this.o0 = k76Var;
        this.j0 = zq5Var3;
    }
}
