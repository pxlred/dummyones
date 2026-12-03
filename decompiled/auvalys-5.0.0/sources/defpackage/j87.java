package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j87 {
    public static final HashMap a = new HashMap();
    public static final sw8 b = new sw8(new e87((byte) 1));

    public static void a(n92 n92Var, c87 c87Var, ld2 ld2Var, long j, float f, float f2, float f3, int i) {
        long j2;
        long j3;
        float f4 = (i & 16) != 0 ? 1.0f : f2;
        float f5 = (i & 64) != 0 ? 1.0f : f3;
        c87Var.getClass();
        ld2Var.getClass();
        float f6 = (f / 120.0f) * f4;
        if (f6 <= 0.0f) {
            return;
        }
        float f7 = f / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) + f7;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) + f7;
        eq eqVarH0 = n92Var.H0();
        long jF = eqVarH0.F();
        eqVarH0.z().i();
        try {
            n85 n85Var = (n85) eqVarH0.Y;
            n85Var.J(fIntBitsToFloat, fIntBitsToFloat2);
            n85Var.I(f6, f6, 0L);
            n85Var.J(-60.0f, -60.0f);
            long jFloatToRawIntBits = (Float.floatToRawIntBits(60.0f) << 32) | (Float.floatToRawIntBits(60.0f) & 4294967295L);
            if (p81.d(ld2Var.a) > 0.0f) {
                float f8 = f5;
                j2 = jF;
                try {
                    n92.X0(n92Var, ld2Var.a, 56.0f, jFloatToRawIntBits, f8, null, 0, 112);
                    f5 = f8;
                } catch (Throwable th) {
                    th = th;
                    wl1.t(eqVarH0, j2);
                    throw th;
                }
            } else {
                j2 = jF;
            }
            for (h87 h87Var : b(c87Var)) {
                int iOrdinal = h87Var.a.ordinal();
                if (iOrdinal == 0) {
                    j3 = ld2Var.b;
                } else if (iOrdinal == 1) {
                    j3 = ld2Var.c;
                } else {
                    if (iOrdinal != 2) {
                        throw new id1();
                    }
                    j3 = ld2Var.d;
                }
                long j4 = j3;
                bq8 bq8Var = h87Var.b;
                sj sjVar = h87Var.c;
                if (bq8Var != null) {
                    n92.d1(n92Var, sjVar, j4, f5, bq8Var, 48);
                } else {
                    n92.d1(n92Var, sjVar, j4, f5, null, 56);
                }
            }
            wl1.t(eqVarH0, j2);
        } catch (Throwable th2) {
            th = th2;
            j2 = jF;
        }
    }

    public static List b(c87 c87Var) {
        List list;
        HashMap map = a;
        synchronized (map) {
            try {
                Object obj = map.get(c87Var);
                if (obj == null) {
                    Object[] objArr = (Object[]) q65.h0(c87Var, (Map) b.getValue());
                    ArrayList arrayList = new ArrayList(objArr.length);
                    for (Object obj2 : objArr) {
                        g87 g87Var = (g87) obj2;
                        i87 i87Var = g87Var.a;
                        float f = g87Var.b;
                        bq8 bq8Var = f > 0.0f ? new bq8(f, 0.0f, 1, 1, null, 18) : null;
                        ka4 ka4Var = new ka4((byte) 10);
                        String str = g87Var.c;
                        ArrayList arrayList2 = (ArrayList) ka4Var.Y;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            ka4Var.Y = arrayList2;
                        } else {
                            arrayList2.clear();
                        }
                        ka4Var.a0(str, arrayList2);
                        sj sjVarA = vj.a();
                        ArrayList arrayList3 = (ArrayList) ka4Var.Y;
                        arrayList.add(new h87(i87Var, bq8Var, arrayList3 != null ? m52.S(arrayList3, sjVarA) : vj.a()));
                    }
                    map.put(c87Var, arrayList);
                    obj = arrayList;
                }
                list = (List) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return list;
    }
}
