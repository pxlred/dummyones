package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ir2 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ ir2(fr2 fr2Var, boolean z, boolean z2, xq2 xq2Var) {
        this.h0 = fr2Var;
        this.Y = z;
        this.Z = z2;
        this.i0 = xq2Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        ns4 ns4Var;
        switch (this.X) {
            case 0:
                fr2 fr2Var = (fr2) this.h0;
                boolean z = this.Y;
                boolean z2 = this.Z;
                xq2 xq2Var = (xq2) this.i0;
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                long jB = ni0Var.X.b();
                float[] fArr = er2.J;
                return ni0Var.d(new jr2(new dr2(fr2Var, z, jB, v62.A(((Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L)) / ni0Var.a()) - 20.0f) / 70.0f, 0.3f, 1.0f), z2), xq2Var, (byte) 0));
            case 1:
                ArrayList arrayList = (ArrayList) this.h0;
                String str = (String) this.i0;
                boolean z3 = this.Y;
                boolean z4 = this.Z;
                el2 el2Var = (el2) obj;
                el2Var.getClass();
                bq bqVar = lq4.a;
                if (z4) {
                    HashSet hashSet = new HashSet();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        hashSet.add(((fc5) obj2).a);
                    }
                    for (int iO0 = el2Var.O0() - 1; -1 < iO0; iO0--) {
                        if (iO0 != el2Var.m0() && hashSet.contains(el2Var.M0(iO0).a)) {
                            el2Var.O(iO0);
                        }
                    }
                }
                List listH = lq4.h(el2Var);
                int iM0 = el2Var.m0();
                if (listH.isEmpty()) {
                    ns4Var = null;
                } else {
                    int iIndexOf = listH.indexOf(Integer.valueOf(iM0));
                    if (iIndexOf < 0) {
                        ns4Var = new ns4(listH.size(), listH.size());
                    } else {
                        int i2 = iIndexOf + 1;
                        if (!z3) {
                            while (i2 < listH.size()) {
                                fc5 fc5VarM0 = el2Var.M0(((Integer) listH.get(i2)).intValue());
                                fc5VarM0.getClass();
                                if (lq4.f(fc5VarM0, str)) {
                                    i2++;
                                }
                            }
                        }
                        ns4Var = new ns4(((Number) listH.get(i2 - 1)).intValue() + 1, i2);
                    }
                }
                if (ns4Var == null) {
                    ns4Var = new ns4(el2Var.O0(), el2Var.O0());
                }
                u02.s0 = new ir3(ns4Var.b);
                try {
                    el2Var.Z(v62.B(ns4Var.a, 0, el2Var.O0()), arrayList);
                    u02.s0 = null;
                    if (el2Var.i() == 1) {
                        el2Var.c();
                    }
                    if (el2Var.i() == 4 && el2Var.f0()) {
                        el2Var.c0();
                        el2Var.V(true);
                    }
                    return dj9.a;
                } catch (Throwable th) {
                    u02.s0 = null;
                    throw th;
                }
            default:
                boolean z5 = this.Y;
                kv2 kv2Var = (kv2) this.h0;
                boolean z6 = this.Z;
                kv2 kv2Var2 = (kv2) this.i0;
                ev2 ev2Var = (ev2) obj;
                if (z5) {
                    ev2Var.a(kv2Var);
                }
                if (z6) {
                    ev2Var.b(kv2Var2);
                }
                return dj9.a;
        }
    }

    public /* synthetic */ ir2(ArrayList arrayList, String str, boolean z, boolean z2) {
        this.h0 = arrayList;
        this.i0 = str;
        this.Y = z;
        this.Z = z2;
    }

    public /* synthetic */ ir2(boolean z, kv2 kv2Var, boolean z2, kv2 kv2Var2) {
        this.Y = z;
        this.h0 = kv2Var;
        this.Z = z2;
        this.i0 = kv2Var2;
    }
}
