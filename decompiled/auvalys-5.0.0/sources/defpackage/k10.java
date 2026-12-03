package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k10 extends vt8 implements h13 {
    public HashMap i0;
    public Iterator j0;
    public LinkedHashMap k0;
    public byte l0;
    public final /* synthetic */ ArrayList m0;
    public final /* synthetic */ m10 n0;
    public final /* synthetic */ Map o0;
    public final /* synthetic */ Map p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k10(ArrayList arrayList, m10 m10Var, Map map, Map map2, ek1 ek1Var) {
        super(1, ek1Var);
        this.m0 = arrayList;
        this.n0 = m10Var;
        this.o0 = map;
        this.p0 = map2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Map map = this.o0;
        Map map2 = this.p0;
        return new k10(this.m0, this.n0, map, map2, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0 A[LOOP:0: B:26:0x00aa->B:28:0x00b0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0206  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009f -> B:25:0x00a4). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        HashMap map;
        Iterator it;
        LinkedHashMap linkedHashMap;
        jm1 jm1Var;
        LinkedHashMap linkedHashMap2;
        xb8 xb8Var;
        m10 m10Var = this.n0;
        HashMap map2 = m10Var.i;
        ka4 ka4Var = m10Var.b;
        byte b = this.l0;
        ArrayList arrayList = this.m0;
        boolean z = true;
        jm1 jm1Var2 = jm1.X;
        if (b == 0) {
            x32.R(obj);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                hz5 hz5Var = (hz5) ((g76) obj2).X;
                boolean z2 = hz5Var.l;
                String str = hz5Var.a;
                if (z2) {
                    str = (String) map2.get(str);
                }
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            List listS1 = i81.s1(i81.w1(arrayList2));
            map = new HashMap();
            it = i81.C0(listS1, 500).iterator();
            if (it.hasNext()) {
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    return dj9.a;
                }
                linkedHashMap2 = this.k0;
                x32.R(obj);
                jm1Var = jm1Var2;
                linkedHashMap = linkedHashMap2;
                if (!linkedHashMap.isEmpty()) {
                    Collection collectionValues = linkedHashMap.values();
                    collectionValues.getClass();
                    List listS12 = i81.s1(collectionValues);
                    this.i0 = null;
                    this.j0 = null;
                    this.k0 = null;
                    this.l0 = (byte) 3;
                    if (ka4Var.W(listS12, this) == jm1Var) {
                        return jm1Var;
                    }
                }
                return dj9.a;
            }
            it = this.j0;
            map = this.i0;
            x32.R(obj);
            Object objK = obj;
            for (Object obj3 : (Iterable) objK) {
                map.put(((xb8) obj3).a, obj3);
            }
            if (it.hasNext()) {
                List list = (List) it.next();
                this.i0 = map;
                this.j0 = it;
                this.k0 = null;
                this.l0 = (byte) 1;
                objK = ka4Var.K(list, this);
                if (objK == jm1Var2) {
                    return jm1Var2;
                }
                while (r13.hasNext()) {
                }
                if (it.hasNext()) {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap = new LinkedHashMap();
                    Iterator it2 = arrayList.iterator();
                    it2.getClass();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        next.getClass();
                        g76 g76Var = (g76) next;
                        hz5 hz5Var2 = (hz5) g76Var.X;
                        pj5 pj5Var = (pj5) g76Var.Y;
                        Long l = pj5Var.a;
                        boolean z3 = z;
                        Long l2 = pj5Var.b;
                        boolean z4 = (l == null && m10Var.c.contains(gj5.Z) && hz5Var2.j != null) ? z3 : false;
                        boolean z5 = hz5Var2.l;
                        String str2 = hz5Var2.a;
                        if (z5) {
                            String str3 = (String) map2.get(str2);
                            if (str3 != null && ((xb8Var = (xb8) linkedHashMap3.get(str3)) != null || (xb8Var = (xb8) map.get(str3)) != null)) {
                                xb8 xb8VarG = qj5.g(xb8Var, l, l2);
                                m10Var.b(xb8Var, xb8VarG, pj5Var, z4);
                                if (!xb8VarG.equals(xb8Var)) {
                                    linkedHashMap3.put(str3, xb8VarG);
                                }
                            }
                            z = z3;
                        } else {
                            Set set = qj5.a;
                            Map map3 = this.o0;
                            List list2 = (List) map3.get(str2);
                            List<String> list3 = ge2.X;
                            HashMap map4 = map2;
                            List list4 = list2 == null ? list3 : list2;
                            Iterator it3 = it2;
                            Long l3 = pj5Var.a;
                            jm1 jm1Var3 = jm1Var2;
                            Map map5 = this.p0;
                            xb8 xb8VarJ = qj5.j(hz5Var2, list4, map5, l3, l2);
                            xb8 xb8Var2 = (xb8) map.get(str2);
                            if (xb8Var2 == null) {
                                linkedHashMap3.put(str2, xb8VarJ);
                                m10Var.A++;
                                if (l != null) {
                                    m10Var.r++;
                                } else if (z4) {
                                    m10Var.s++;
                                }
                                List list5 = (List) map3.get(str2);
                                if (list5 != null) {
                                    list3 = list5;
                                }
                                for (String str4 : list3) {
                                    zy5 zy5Var = (zy5) map5.get(str4);
                                    if (zy5Var != null) {
                                        if (zy5Var.e || rp8.e0(zy5Var.b)) {
                                            zy5Var = null;
                                        }
                                        if (zy5Var != null) {
                                            linkedHashMap.put(str4, qj5.a(zy5Var));
                                        }
                                    }
                                }
                            } else {
                                xb8 xb8VarH = qj5.h(xb8Var2, xb8VarJ, l, l2);
                                m10Var.b(xb8Var2, xb8VarH, pj5Var, z4);
                                if (!xb8VarH.equals(xb8Var2)) {
                                    linkedHashMap3.put(str2, xb8VarH);
                                }
                            }
                            m10Var.k.add(str2);
                            it2 = it3;
                            z = z3;
                            jm1Var2 = jm1Var3;
                            map2 = map4;
                        }
                    }
                    jm1 jm1Var4 = jm1Var2;
                    if (linkedHashMap3.isEmpty()) {
                        jm1Var = jm1Var4;
                        if (!linkedHashMap.isEmpty()) {
                        }
                        return dj9.a;
                    }
                    Collection collectionValues2 = linkedHashMap3.values();
                    collectionValues2.getClass();
                    List listS13 = i81.s1(collectionValues2);
                    this.i0 = null;
                    this.j0 = null;
                    this.k0 = linkedHashMap;
                    this.l0 = (byte) 2;
                    jm1Var = jm1Var4;
                    if (ka4Var.h(listS13, this) == jm1Var) {
                        return jm1Var;
                    }
                    linkedHashMap2 = linkedHashMap;
                    linkedHashMap = linkedHashMap2;
                    if (!linkedHashMap.isEmpty()) {
                    }
                    return dj9.a;
                }
            }
        }
    }
}
