package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hv3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ v13 Y;

    public /* synthetic */ hv3(v13 v13Var, byte b) {
        this.X = b;
        this.Y = v13Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ff  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        qn7 qn7Var;
        float fFloatValue;
        float fA;
        d64 d64Var;
        byte b = this.X;
        Float f = null;
        dj9 dj9Var = dj9.a;
        v13 v13Var = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    if (v13Var == null) {
                        b33Var.b0(-1571085925);
                    } else {
                        b33Var.b0(1196245798);
                        v13Var.l(b33Var, 0);
                    }
                    b33Var.q(false);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                mn7 mn7Var = (mn7) obj;
                List list = (List) v13Var.l(mn7Var, obj2);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Object obj3 = list.get(i);
                    if (obj3 != null && (qn7Var = mn7Var.Y) != null && !qn7Var.c(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i + " can't be saved: " + obj3).toString());
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            case 2:
                al5 al5Var = (al5) obj;
                al5 al5Var2 = (al5) obj2;
                al5Var.getClass();
                al5Var2.getClass();
                List list2 = al5Var.f;
                float f2 = 1.0f;
                if (!list2.isEmpty()) {
                    List list3 = al5Var2.f;
                    if (list3.isEmpty()) {
                        fFloatValue = 0.35f;
                    } else {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                for (String str : i81.m1(list2, 2)) {
                                    Iterator it2 = i81.m1(list3, 2).iterator();
                                    while (it2.hasNext()) {
                                        Float f3 = (Float) v13Var.l(str, (String) it2.next());
                                        if (f3 != null) {
                                            float fFloatValue2 = f3.floatValue();
                                            if (f == null || fFloatValue2 > f.floatValue()) {
                                                f = f3;
                                            }
                                        }
                                    }
                                }
                                if (f != null) {
                                    fFloatValue = f.floatValue();
                                }
                            } else if (list3.contains((String) it.next())) {
                                fFloatValue = 1.0f;
                            }
                        }
                    }
                }
                float[] fArr = al5Var.e;
                float[] fArr2 = al5Var2.e;
                if (fArr == null || fArr2 == null) {
                    fA = 0.5f;
                } else {
                    int length = fArr.length;
                    float f4 = 0.0f;
                    for (int i2 = 0; i2 < length; i2++) {
                        f4 += fArr[i2] * fArr2[i2];
                    }
                    d64 d64Var2 = al5Var.a;
                    fA = (d64Var2 == null || (d64Var = al5Var2.a) == null || !d64Var2.X || !d64Var.X) ? v62.A(f4, 0.0f, 1.0f) : Math.max(f4, 0.45f);
                }
                float fA2 = v62.A(1.0f - (Math.abs(al5Var.b - al5Var2.b) / 0.45f), 0.0f, 1.0f);
                bm5 bm5Var = al5Var.c;
                bm5 bm5Var2 = bm5.Z;
                boolean z = bm5Var == bm5Var2;
                bm5 bm5Var3 = al5Var2.c;
                if (z != (bm5Var3 == bm5Var2)) {
                    f2 = 0.0f;
                } else if (!z) {
                    boolean z2 = al5Var.d;
                    if (z2 != al5Var2.d) {
                        f2 = 0.1f;
                    } else {
                        bm5 bm5Var4 = bm5.Y;
                        if ((bm5Var != bm5Var4 || bm5Var3 != bm5Var4) && !z2) {
                            f2 = 0.6f;
                        }
                    }
                }
                return Float.valueOf((f2 * 0.15f) + (fA2 * 0.25f) + (fA * 0.25f) + (fFloatValue * 0.35f));
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ll5 ll5VarZ = rr5.Z(il5.b, "Container");
                    b85 b85VarC = de0.c(t.j0, true);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarZ);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(p74.W0);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85VarC);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB);
                    v13Var.l(b33Var2, 0);
                    b33Var2.q(true);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
        }
    }
}
