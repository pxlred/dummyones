package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sp4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public /* synthetic */ sp4(js4 js4Var, k76 k76Var, f13 f13Var, f13 f13Var2, f13 f13Var3, zq5 zq5Var, zq5 zq5Var2, h13 h13Var) {
        this.X = (byte) 1;
        this.Z = js4Var;
        this.h0 = k76Var;
        this.i0 = f13Var;
        this.j0 = f13Var2;
        this.k0 = f13Var3;
        this.l0 = zq5Var;
        this.m0 = zq5Var2;
        this.Y = h13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        Object obj3 = this.Y;
        Object obj4 = this.l0;
        Object obj5 = this.k0;
        Object obj6 = this.j0;
        Object obj7 = this.i0;
        Object obj8 = this.h0;
        Object obj9 = this.Z;
        switch (b) {
            case 0:
                List list = (List) obj9;
                h13 h13Var = (h13) obj2;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                ff4 ff4Var = new ff4((byte) 21);
                ff4 ff4Var2 = new ff4((byte) 22);
                lb4Var.c0(list.size(), new yf4(ff4Var, list, (byte) 4), new yf4(ff4Var2, list, (byte) 5), new ce1(802480018, true, new zf4(list, (String) obj8, (String) obj7, (String) obj6, (String) obj5, (String) obj4, (h13) obj3, h13Var)));
                return dj9Var;
            case 1:
                js4 js4Var = (js4) obj9;
                k76 k76Var = (k76) obj8;
                f13 f13Var = (f13) obj7;
                f13 f13Var2 = (f13) obj6;
                f13 f13Var3 = (f13) obj5;
                zq5 zq5Var = (zq5) obj4;
                zq5 zq5Var2 = (zq5) obj2;
                h13 h13Var2 = (h13) obj3;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                if (js4Var != null) {
                    lb4.b0(lb4Var2, "mine", new ce1(-682518378, true, new z6((Object) k76Var, (Object) f13Var, (Object) js4Var, (byte) 16)), 2);
                }
                lb4.b0(lb4Var2, "buttons", new ce1(1200089339, true, new zs4(f13Var2, f13Var3, (byte) 0)), 2);
                lb4.b0(lb4Var2, "label", rr5.o, 2);
                List list2 = (List) zq5Var.getValue();
                if (list2 == null && !((Boolean) zq5Var2.getValue()).booleanValue()) {
                    lb4.b0(lb4Var2, "loading", rr5.p, 2);
                } else if (list2 == null) {
                    lb4.b0(lb4Var2, "failed", rr5.q, 2);
                } else if (list2.isEmpty()) {
                    lb4.b0(lb4Var2, "empty", rr5.r, 2);
                } else {
                    lb4Var2.c0(list2.size(), new yf4(new wr4((byte) 12), list2, (byte) 9), new b9(list2, (byte) 26), new ce1(802480018, true, new bz4(list2, (Object) js4Var, (Object) f13Var, (Object) h13Var2, (byte) 1)));
                }
                return dj9Var;
            default:
                el2 el2Var = (el2) obj9;
                ((k42) obj).getClass();
                qs9 qs9Var = new qs9((im1) obj8, (um) obj7, (zq5) obj6, (fc5) obj5, (b86) obj4, (zq5) obj3, (Context) obj2);
                el2Var.m.a(qs9Var);
                return new e0(el2Var, qs9Var, (byte) 24);
        }
    }

    public /* synthetic */ sp4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.k0 = obj5;
        this.l0 = obj6;
        this.Y = obj7;
        this.m0 = obj8;
    }
}
