package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j61 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public Object j0;
    public Iterator k0;
    public int l0;
    public byte m0;
    public Serializable n0;
    public Object o0;
    public Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j61(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.q0 = obj;
        this.r0 = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.r0;
        Object obj3 = this.q0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new j61((ArrayList) obj3, (r61) obj2, ek1Var, (byte) 0).q(dj9Var);
            default:
                return new j61((xs1) obj3, (aj0) obj2, ek1Var, (byte) 1).q(dj9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0298, code lost:
    
        r1.set(r5, r2);
     */
    /* JADX WARN: Path cross not found for [B:100:0x02b6, B:104:0x02be], limit reached: 156 */
    /* JADX WARN: Path cross not found for [B:104:0x02be, B:100:0x02b6], limit reached: 156 */
    /* JADX WARN: Path cross not found for [B:71:0x022c, B:77:0x0245], limit reached: 156 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01dd A[LOOP:1: B:61:0x01d7->B:63:0x01dd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x029e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x037d -> B:95:0x0298). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01cd -> B:60:0x01d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0258 -> B:95:0x0298). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0289 -> B:93:0x028e). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        HashMap map;
        Iterator it;
        LinkedHashMap linkedHashMap;
        Iterator it2;
        HashMap map2;
        int iIntValue;
        String strF;
        xb8 xb8VarA;
        ad7 ad7Var;
        Object objG;
        mr5 mr5Var;
        vc7 vc7Var;
        ad7 ad7Var2;
        ms1 ms1Var;
        Iterator it3;
        ad7 ad7Var3;
        vc7 vc7Var2;
        mr5 mr5Var2;
        Object obj2;
        int iHashCode;
        Object objA;
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        boolean z = true;
        Object obj3 = this.q0;
        Object obj4 = this.r0;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj3;
                r61 r61Var = (r61) obj4;
                ArrayList arrayList2 = r61Var.e;
                aj0 aj0Var = r61Var.a;
                byte b2 = this.m0;
                if (b2 == 0) {
                    x32.R(obj);
                    ArrayList arrayList3 = new ArrayList(j81.r0(arrayList, 10));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        arrayList3.add(((xb8) ((g76) obj5).Y).a);
                    }
                    List listS1 = i81.s1(i81.w1(arrayList3));
                    map = new HashMap();
                    it = i81.C0(listS1, 500).iterator();
                    if (it.hasNext()) {
                    }
                } else if (b2 == 1) {
                    it = (Iterator) this.j0;
                    map = (HashMap) this.n0;
                    x32.R(obj);
                    Object objK = obj;
                    for (Object obj6 : (Iterable) objK) {
                        map.put(((xb8) obj6).a, obj6);
                    }
                    if (it.hasNext()) {
                        List list = (List) it.next();
                        this.n0 = map;
                        this.j0 = it;
                        this.k0 = null;
                        this.m0 = (byte) 1;
                        objK = ((sj5) aj0Var.Y).K(list, this);
                        if (objK == jm1Var) {
                            return jm1Var;
                        }
                        while (r13.hasNext()) {
                        }
                        if (it.hasNext()) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            Iterator it4 = arrayList.iterator();
                            it4.getClass();
                            linkedHashMap = linkedHashMap2;
                            it2 = it4;
                            map2 = map;
                            if (it2.hasNext()) {
                            }
                        }
                    }
                } else {
                    if (b2 != 2) {
                        if (b2 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        return dj9.a;
                    }
                    int i2 = this.l0;
                    String str = (String) this.p0;
                    xb8 xb8Var = (xb8) this.o0;
                    it2 = this.k0;
                    linkedHashMap = (LinkedHashMap) this.j0;
                    map2 = (HashMap) this.n0;
                    x32.R(obj);
                    boolean z2 = true;
                    Object objK2 = obj;
                    xb8 xb8Var2 = (xb8) i81.L0((List) objK2);
                    if (xb8Var2 != null) {
                        String str2 = str;
                        iIntValue = i2;
                        strF = str2;
                        xb8Var.getClass();
                        Set set = qj5.a;
                        xb8VarA = xb8.a(qj5.g(xb8Var2, xb8Var.k, xb8Var.l), null, null, null, null, null, null, null, false, false, null, null, null, (!xb8Var2.q || xb8Var.q) ? z2 : false, false, false, 458751);
                        Set set2 = r61.G;
                        r61Var.d(xb8Var2, xb8VarA);
                        if (xb8VarA.equals(xb8Var2)) {
                            arrayList2.set(iIntValue, strF);
                        } else {
                            linkedHashMap.put(strF, xb8VarA);
                            arrayList2.set(iIntValue, strF);
                        }
                    }
                    z = z2;
                    if (it2.hasNext()) {
                        g76 g76Var = (g76) it2.next();
                        iIntValue = ((Number) g76Var.X).intValue();
                        xb8Var = (xb8) g76Var.Y;
                        String str3 = xb8Var.a;
                        z2 = z;
                        Long l = xb8Var.l;
                        Long l2 = xb8Var.k;
                        String str4 = xb8Var.b;
                        if (zp8.N(str3, "local:", false)) {
                            xb8 xb8Var3 = (xb8) map2.get(str3);
                            if (xb8Var3 != null) {
                                Set set3 = qj5.a;
                                if (!qj5.e(xb8Var3.b).equals(qj5.e(str4))) {
                                    xb8Var3 = null;
                                }
                                strF = xb8Var3 != null ? xb8Var3.a : null;
                                if (strF == null) {
                                    LinkedHashMap linkedHashMap3 = r61Var.E;
                                    if (linkedHashMap3 != null) {
                                        Set set4 = qj5.a;
                                        strF = qj5.f(str4, xb8Var.g, linkedHashMap3);
                                    } else {
                                        strF = null;
                                    }
                                    if (strF == null) {
                                    }
                                }
                                xb8Var2 = (xb8) linkedHashMap.get(strF);
                                if (xb8Var2 == null || (xb8Var2 = (xb8) map2.get(strF)) != null) {
                                    xb8Var.getClass();
                                    Set set5 = qj5.a;
                                    xb8VarA = xb8.a(qj5.g(xb8Var2, xb8Var.k, xb8Var.l), null, null, null, null, null, null, null, false, false, null, null, null, (!xb8Var2.q || xb8Var.q) ? z2 : false, false, false, 458751);
                                    Set set22 = r61.G;
                                    r61Var.d(xb8Var2, xb8VarA);
                                    if (xb8VarA.equals(xb8Var2)) {
                                    }
                                } else {
                                    List listY = r55.Y(strF);
                                    this.n0 = map2;
                                    this.j0 = linkedHashMap;
                                    this.k0 = it2;
                                    this.o0 = xb8Var;
                                    this.p0 = strF;
                                    this.l0 = iIntValue;
                                    this.m0 = (byte) 2;
                                    objK2 = ((sj5) aj0Var.Y).K(listY, this);
                                    if (objK2 == jm1Var) {
                                        return jm1Var;
                                    }
                                    str = strF;
                                    i2 = iIntValue;
                                    xb8 xb8Var22 = (xb8) i81.L0((List) objK2);
                                    if (xb8Var22 != null) {
                                    }
                                }
                            }
                            if (strF == null) {
                            }
                            xb8Var22 = (xb8) linkedHashMap.get(strF);
                            if (xb8Var22 == null) {
                            }
                            xb8Var.getClass();
                            Set set52 = qj5.a;
                            xb8VarA = xb8.a(qj5.g(xb8Var22, xb8Var.k, xb8Var.l), null, null, null, null, null, null, null, false, false, null, null, null, (!xb8Var22.q || xb8Var.q) ? z2 : false, false, false, 458751);
                            Set set222 = r61.G;
                            r61Var.d(xb8Var22, xb8VarA);
                            if (xb8VarA.equals(xb8Var22)) {
                            }
                        } else {
                            xb8 xb8Var4 = (xb8) linkedHashMap.get(str3);
                            if (xb8Var4 == null) {
                                xb8Var4 = (xb8) map2.get(str3);
                            }
                            if (xb8Var4 == null) {
                                linkedHashMap.put(str3, xb8Var);
                                r61Var.t++;
                                if (l2 != null) {
                                    r61Var.l++;
                                } else if (l != null) {
                                    r61Var.m++;
                                }
                            } else {
                                xb8 xb8VarA2 = xb8.a(qj5.h(xb8Var4, xb8Var, l2, l), null, null, null, null, null, null, null, false, false, null, null, null, (xb8Var4.q || xb8Var.q) ? z2 : false, (xb8Var4.r || xb8Var.r) ? z2 : false, (xb8Var4.s || xb8Var.s) ? z2 : false, 65535);
                                Set set6 = r61.G;
                                r61Var.d(xb8Var4, xb8VarA2);
                                if (!xb8VarA2.equals(xb8Var4)) {
                                    linkedHashMap.put(str3, xb8VarA2);
                                }
                            }
                            arrayList2.set(iIntValue, str3);
                        }
                        z = z2;
                        if (it2.hasNext()) {
                            if (!linkedHashMap.isEmpty()) {
                                Collection collectionValues = linkedHashMap.values();
                                collectionValues.getClass();
                                List listS12 = i81.s1(collectionValues);
                                this.n0 = null;
                                this.j0 = null;
                                this.k0 = null;
                                this.o0 = null;
                                this.p0 = null;
                                this.m0 = (byte) 3;
                                if (((sj5) aj0Var.Y).h(listS12, this) == jm1Var) {
                                    return jm1Var;
                                }
                            }
                            return dj9.a;
                        }
                    }
                }
                break;
            default:
                aj0 aj0Var2 = (aj0) obj4;
                xs1 xs1Var = (xs1) obj3;
                byte b3 = this.m0;
                try {
                    if (b3 == 0) {
                        x32.R(obj);
                        or5 or5Var = new or5();
                        vc7 vc7Var3 = new vc7();
                        ad7Var = new ad7();
                        this.j0 = or5Var;
                        this.n0 = vc7Var3;
                        this.o0 = ad7Var;
                        this.p0 = ad7Var;
                        this.m0 = (byte) 1;
                        objG = xs1Var.g(true, this);
                        if (objG == jm1Var) {
                            return jm1Var;
                        }
                        mr5Var = or5Var;
                        vc7Var = vc7Var3;
                        ad7Var2 = ad7Var;
                    } else {
                        if (b3 != 1) {
                            if (b3 != 2) {
                                if (b3 != 3) {
                                    if (b3 != 4) {
                                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    int i3 = this.l0;
                                    Object obj7 = this.j0;
                                    x32.R(obj);
                                    iHashCode = i3;
                                    obj2 = obj7;
                                    objA = obj;
                                    return new sr1(iHashCode, ((Number) objA).intValue(), obj2);
                                }
                                mr5Var2 = (mr5) this.o0;
                                ad7Var3 = (ad7) this.n0;
                                vc7Var2 = (vc7) this.j0;
                                x32.R(obj);
                                vc7Var2.X = true;
                                mr5Var2.j(null);
                                obj2 = ad7Var3.X;
                                iHashCode = obj2 != null ? obj2.hashCode() : 0;
                                n58 n58VarB = xs1Var.b();
                                this.j0 = obj2;
                                this.n0 = null;
                                this.o0 = null;
                                this.l0 = iHashCode;
                                this.m0 = (byte) 4;
                                objA = n58VarB.a();
                                if (objA == jm1Var) {
                                    return jm1Var;
                                }
                                return new sr1(iHashCode, ((Number) objA).intValue(), obj2);
                            }
                            it3 = this.k0;
                            ms1Var = (ms1) this.p0;
                            ad7Var2 = (ad7) this.o0;
                            vc7Var = (vc7) this.n0;
                            mr5Var = (mr5) this.j0;
                            x32.R(obj);
                            while (it3.hasNext()) {
                                v13 v13Var = (v13) it3.next();
                                this.j0 = mr5Var;
                                this.n0 = vc7Var;
                                this.o0 = ad7Var2;
                                this.p0 = ms1Var;
                                this.k0 = it3;
                                this.m0 = (byte) 2;
                                if (v13Var.l(ms1Var, this) == jm1Var) {
                                    return jm1Var;
                                }
                            }
                            ad7Var3 = ad7Var2;
                            vc7Var2 = vc7Var;
                            mr5Var2 = mr5Var;
                            aj0Var2.Z = null;
                            this.j0 = vc7Var2;
                            this.n0 = ad7Var3;
                            this.o0 = mr5Var2;
                            this.p0 = null;
                            this.k0 = null;
                            this.m0 = (byte) 3;
                            if (mr5Var2.d(this) == jm1Var) {
                                return jm1Var;
                            }
                            vc7Var2.X = true;
                            mr5Var2.j(null);
                            obj2 = ad7Var3.X;
                            if (obj2 != null) {
                            }
                            n58 n58VarB2 = xs1Var.b();
                            this.j0 = obj2;
                            this.n0 = null;
                            this.o0 = null;
                            this.l0 = iHashCode;
                            this.m0 = (byte) 4;
                            objA = n58VarB2.a();
                            if (objA == jm1Var) {
                            }
                            return new sr1(iHashCode, ((Number) objA).intValue(), obj2);
                        }
                        ad7Var = (ad7) this.p0;
                        ad7 ad7Var4 = (ad7) this.o0;
                        vc7 vc7Var4 = (vc7) this.n0;
                        mr5 mr5Var3 = (mr5) this.j0;
                        x32.R(obj);
                        mr5Var = mr5Var3;
                        vc7Var = vc7Var4;
                        ad7Var2 = ad7Var4;
                        objG = obj;
                    }
                    vc7Var2.X = true;
                    mr5Var2.j(null);
                    obj2 = ad7Var3.X;
                    if (obj2 != null) {
                    }
                    n58 n58VarB22 = xs1Var.b();
                    this.j0 = obj2;
                    this.n0 = null;
                    this.o0 = null;
                    this.l0 = iHashCode;
                    this.m0 = (byte) 4;
                    objA = n58VarB22.a();
                    if (objA == jm1Var) {
                    }
                    return new sr1(iHashCode, ((Number) objA).intValue(), obj2);
                } catch (Throwable th) {
                    mr5Var2.j(null);
                    throw th;
                }
                ad7Var.X = ((sr1) objG).b;
                ms1 ms1Var2 = new ms1(mr5Var, vc7Var, ad7Var2, xs1Var);
                List list2 = (List) aj0Var2.Z;
                if (list2 != null) {
                    Iterator it5 = list2.iterator();
                    ms1Var = ms1Var2;
                    it3 = it5;
                    while (it3.hasNext()) {
                    }
                }
                ad7Var3 = ad7Var2;
                vc7Var2 = vc7Var;
                mr5Var2 = mr5Var;
                aj0Var2.Z = null;
                this.j0 = vc7Var2;
                this.n0 = ad7Var3;
                this.o0 = mr5Var2;
                this.p0 = null;
                this.k0 = null;
                this.m0 = (byte) 3;
                if (mr5Var2.d(this) == jm1Var) {
                }
        }
    }
}
