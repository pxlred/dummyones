package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xb3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ xb3(ad7 ad7Var, float f, lo loVar, ro roVar, h13 h13Var) {
        this.X = (byte) 4;
        this.Z = ad7Var;
        this.Y = f;
        this.h0 = loVar;
        this.i0 = roVar;
        this.j0 = h13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Throwable {
        long j;
        byte b = this.X;
        byte b2 = 1;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.j0;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                List list = (List) obj5;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4Var.c0(list.size(), new ah2((byte) 27), new ah2((byte) 28), new ce1(-1638333749, true, new bc3((ce3) obj4, this.Y, list, (p08) obj3, (h13) obj2)));
                return dj9Var;
            case 1:
                xo6 xo6Var = (xo6) obj4;
                sj sjVar = (sj) obj3;
                float[] fArr = (float[]) obj2;
                float f = this.Y;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fA = v62.A(((Number) ((um) obj5).e()).floatValue() / 0.6f, 0.0f, 1.0f);
                lj3 lj3Var = xo6Var != null ? (lj3) xo6Var.a.getValue() : null;
                eq eqVarH0 = n92Var.H0();
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                try {
                    ((n85) eqVarH0.Y).w(sjVar);
                    if (lj3Var == null || xo6Var == null) {
                        j = jF;
                    } else {
                        long width = (((ti) lj3Var).a.getWidth() << 32) | (((ti) lj3Var).a.getHeight() & 4294967295L);
                        int iM0 = k75.m0(xo6Var.b - fArr[0]);
                        int iM02 = k75.m0(xo6Var.c - fArr[1]);
                        j = jF;
                        try {
                            n92.v0(n92Var, lj3Var, 0L, width, (iM02 & 4294967295L) | (iM0 << 32), (xo6Var.d << 32) | (xo6Var.e & 4294967295L), fA, null, 1, 448);
                        } catch (Throwable th) {
                            th = th;
                            wl1.t(eqVarH0, j);
                            throw th;
                        }
                    }
                    n92.I0(n92Var, p81.c(-72057594037927936L, f * fA), 0L, 0L, 0.0f, null, 0, 126);
                    wl1.t(eqVarH0, j);
                    return dj9Var;
                } catch (Throwable th2) {
                    th = th2;
                    j = jF;
                }
            case 2:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                sj sjVarA = vj.a();
                sj.b(sjVarA, n62.k(0L, ni0Var.X.b()));
                sj.b(sjVarA, (qc7) obj5);
                sjVarA.l(1);
                return ni0Var.d(new xb3(obj4, obj3, (Object) sjVarA, (float[]) obj2, this.Y, (byte) 1));
            case 3:
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                List listM1 = i81.m1(((j67) obj5).a, 100);
                lb4Var2.c0(listM1.size(), new ls7(new mh8(b2), listM1, (byte) 21), new vv4(listM1, (byte) 26), new ce1(2039820996, true, new fl8(listM1, (Context) obj4, this.Y, (String) obj3, (wp7) obj2)));
                return dj9Var;
            case 4:
                long jLongValue = ((Long) obj).longValue();
                Object obj6 = ((ad7) obj5).X;
                obj6.getClass();
                ut8.j((po) obj6, jLongValue, this.Y, (lo) obj4, (ro) obj3, (h13) obj2);
                return dj9Var;
            default:
                rr5.Y((im1) obj5, null, null, new rm5((xe) obj4, this.Y, ((Boolean) obj).booleanValue(), (zq5) obj3, (zq5) obj2, (ek1) null), 3);
                return dj9Var;
        }
    }

    public /* synthetic */ xb3(Object obj, Object obj2, float f, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = f;
        this.i0 = obj3;
        this.j0 = obj4;
    }

    public /* synthetic */ xb3(Object obj, Object obj2, Object obj3, float[] fArr, float f, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = fArr;
        this.Y = f;
    }
}
