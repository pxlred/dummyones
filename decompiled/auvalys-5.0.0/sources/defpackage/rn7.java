package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rn7 implements qn7 {
    public final h13 X;
    public final tq5 Y;
    public tq5 Z;

    public rn7(Map map, h13 h13Var) {
        tq5 tq5Var;
        this.X = h13Var;
        if (map == null || map.isEmpty()) {
            tq5Var = null;
        } else {
            tq5Var = new tq5(map.size());
            for (Map.Entry entry : map.entrySet()) {
                tq5Var.m(entry.getKey(), entry.getValue());
            }
        }
        this.Y = tq5Var;
    }

    @Override // defpackage.qn7
    public final pn7 a(String str, f13 f13Var) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!y76.L(str.charAt(i))) {
                tq5 tq5Var = this.Z;
                if (tq5Var == null) {
                    long[] jArr = jp7.a;
                    tq5Var = new tq5();
                    this.Z = tq5Var;
                }
                Object objG = tq5Var.g(str);
                if (objG == null) {
                    objG = new ArrayList();
                    tq5Var.m(str, objG);
                }
                ((List) objG).add(f13Var);
                return new z44(tq5Var, str, f13Var, (byte) 13);
            }
        }
        qi0.n("Registered key is empty or blank");
        return null;
    }

    @Override // defpackage.qn7
    public final boolean c(Object obj) {
        return ((Boolean) this.X.b(obj)).booleanValue();
    }

    @Override // defpackage.qn7
    public final Map d() {
        long[] jArr;
        long[] jArr2;
        int i;
        tq5 tq5Var = this.Y;
        if (tq5Var == null && this.Z == null) {
            return he2.X;
        }
        int i2 = 0;
        int i3 = tq5Var != null ? tq5Var.e : 0;
        tq5 tq5Var2 = this.Z;
        tq5 tq5Var3 = new tq5(i3 + (tq5Var2 != null ? tq5Var2.e : 0));
        if (tq5Var != null) {
            tq5Var3.j(tq5Var);
        }
        tq5 tq5Var4 = this.Z;
        if (tq5Var4 != null) {
            Object[] objArr = tq5Var4.b;
            Object[] objArr2 = tq5Var4.c;
            long[] jArr3 = tq5Var4.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j = jArr3[i4];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = i2;
                        while (i7 < i6) {
                            if ((255 & j) < 128) {
                                int i8 = (i4 << 3) + i7;
                                Object obj = objArr[i8];
                                List list = (List) objArr2[i8];
                                String str = (String) obj;
                                i = i5;
                                if (list.size() == 1) {
                                    Object objA = ((f13) list.get(i2)).a();
                                    if (objA != null) {
                                        if (!c(objA)) {
                                            w57.d(f72.C(objA));
                                            return null;
                                        }
                                        tq5Var3.m(str, r55.Y(objA));
                                    }
                                    jArr2 = jArr3;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i2 < size) {
                                        long[] jArr4 = jArr3;
                                        Object objA2 = ((f13) list.get(i2)).a();
                                        if (objA2 != null && !c(objA2)) {
                                            w57.d(f72.C(objA2));
                                            return null;
                                        }
                                        arrayList.add(objA2);
                                        i2++;
                                        jArr3 = jArr4;
                                    }
                                    jArr2 = jArr3;
                                    tq5Var3.m(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr3;
                                i = i5;
                            }
                            j >>= i;
                            i7++;
                            i5 = i;
                            jArr3 = jArr2;
                            i2 = 0;
                        }
                        jArr = jArr3;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr3 = jArr;
                    i2 = 0;
                }
            }
        }
        return new kp7(tq5Var3);
    }

    @Override // defpackage.qn7
    public final Object e(String str) {
        tq5 tq5Var = this.Y;
        List list = tq5Var != null ? (List) tq5Var.k(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && tq5Var != null) {
            List listSubList = list.subList(1, list.size());
            int iF = tq5Var.f(str);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = tq5Var.c;
            Object obj = objArr[iF];
            tq5Var.b[iF] = str;
            objArr[iF] = listSubList;
        }
        return list.get(0);
    }
}
