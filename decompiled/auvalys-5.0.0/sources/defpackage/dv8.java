package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dv8 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ dv8(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.h0 = obj;
        this.Y = obj2;
        this.Z = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Object value;
        Object objA;
        Integer numValueOf;
        int i;
        byte b = this.X;
        el5 el5Var = el5.a;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        Object obj = this.Z;
        Object obj2 = this.Y;
        Object obj3 = this.h0;
        switch (b) {
            case 0:
                iv8 iv8Var = (iv8) obj3;
                ((zq5) obj).setValue(el5Var);
                fu8 fu8Var = ((dl5) obj2).a;
                yi8 yi8Var = iv8Var.f;
                if (yi8Var == null || !yi8Var.d()) {
                    iv8Var.c.n(null, new pv8(rv8.X, fu8Var.d));
                    iv8Var.f = rr5.Y(iv8Var.b, null, null, new ub7((Object) iv8Var, (Object) fu8Var, ek1Var, (byte) 23), 3);
                }
                return dj9Var;
            case 1:
                f13 f13Var = (f13) obj3;
                dl5 dl5Var = (dl5) obj2;
                zq5 zq5Var = (zq5) obj;
                if (f13Var == null || !dl5Var.b) {
                    zq5Var.setValue(el5Var);
                } else {
                    f13Var.a();
                }
                return dj9Var;
            case 2:
                r02 r02Var = (r02) obj2;
                long jR = aa9.r((xe) obj3);
                float fD0 = r02Var.D0(g72.a(jR));
                float fD02 = r02Var.D0(g72.b(jR));
                return Boolean.valueOf(((qc7) ((zq5) obj).getValue()).a((Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD02) & 4294967295L)));
            case 3:
                sk9 sk9Var = (sk9) obj3;
                Context context = (Context) obj2;
                if (((Boolean) ((zq5) obj).getValue()).booleanValue() || sk9Var.b) {
                    ek9 ek9Var = ek9.a;
                    ek9.c(context);
                } else {
                    sj8 sj8Var = ek9.b;
                    do {
                        value = sj8Var.getValue();
                        objA = (zk9) value;
                        if (objA instanceof sk9) {
                            sk9 sk9Var2 = (sk9) objA;
                            if (!sk9Var2.b) {
                                objA = sk9.a(sk9Var2, 0L, 0L, true, 15);
                            }
                        }
                    } while (!sj8Var.l(value, objA));
                }
                return dj9Var;
            case 4:
                ny7 ny7Var = (ny7) obj3;
                no0 no0Var = (no0) obj2;
                q63 q63Var = (q63) obj;
                ly7 ly7VarA = ((ky7) ny7Var.d.getValue()).c() ? ny7Var.a() : null;
                if (ly7VarA != null) {
                    numValueOf = (Integer) ly7VarA.g.b.a(hm0.z0, Integer.valueOf(ly7VarA.h));
                    if (numValueOf == null) {
                        numValueOf = ly7VarA != null ? Integer.valueOf(ly7VarA.h) : null;
                    }
                }
                if (ly7VarA != null) {
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        i = 1;
                    } else if (numValueOf != null && numValueOf.intValue() == 0) {
                        i = 0;
                    } else {
                        numValueOf.getClass();
                        int iIntValue = numValueOf.intValue();
                        if (iIntValue == 0 || iIntValue == 1) {
                            Log.e("CXCP", "Custom operating mode " + iIntValue + " conflicts with standard modes");
                            qi0.n("kotlin.Unit");
                            return null;
                        }
                        i = iIntValue;
                    }
                }
                return no0Var.a(i, ly7VarA, false, q63Var, (Map) ny7Var.c.getValue());
            default:
                y0 y0Var = (y0) obj3;
                y0Var.removeOnAttachStateChangeListener((ni) obj2);
                x32.u(y0Var).a.remove((w57) obj);
                return dj9Var;
        }
    }
}
