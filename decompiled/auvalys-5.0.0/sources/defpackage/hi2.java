package defpackage;

import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hi2 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public hi2(im1 im1Var, k35 k35Var, fc5 fc5Var, k67 k67Var, f13 f13Var) {
        this.X = (byte) 1;
        this.Y = im1Var;
        this.Z = k35Var;
        this.h0 = fc5Var;
        this.i0 = k67Var;
        this.j0 = f13Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        v13 v13Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj = this.Y;
        Object obj2 = this.j0;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                u20 u20Var = (u20) obj5;
                if (!u20Var.b.isEmpty()) {
                    a30 a30Var = (a30) obj4;
                    a30Var.j.clear();
                    a30Var.i.setValue(u20Var);
                    break;
                } else {
                    rr5.Y((im1) obj, null, null, new m0(obj3, obj2, (Object) u20Var, (ek1) null, (byte) 27), 3);
                    break;
                }
            case 1:
                rr5.Y((im1) obj, null, null, new j45((k35) obj5, (fc5) obj4, (k67) obj3, (f13) obj2, null, (byte) 0), 3);
                break;
            default:
                zq5 zq5Var = (zq5) obj4;
                ListIterator listIterator = ((r98) obj5).listIterator();
                int i = 0;
                while (true) {
                    uj8 uj8Var = (uj8) listIterator;
                    if (!uj8Var.hasNext()) {
                        i = -1;
                    } else if (!tt3.o0(((rk4) uj8Var.next()).a, (String) zq5Var.getValue())) {
                        i++;
                    }
                }
                int iIntValue = ((Number) ((zq5) obj3).getValue()).intValue();
                zq5Var.setValue(null);
                ((a86) obj2).i(0.0f);
                if (iIntValue >= 0 && i >= 0 && iIntValue != i && (v13Var = (v13) obj) != null) {
                    v13Var.l(Integer.valueOf(iIntValue), Integer.valueOf(i));
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ hi2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
    }
}
