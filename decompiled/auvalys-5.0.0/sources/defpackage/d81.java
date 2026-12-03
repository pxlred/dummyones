package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d81 extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ List j0;
    public /* synthetic */ List k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d81(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        byte b2 = 3;
        List list = (List) obj;
        List list2 = (List) obj2;
        ek1 ek1Var = (ek1) obj3;
        switch (b) {
            case 0:
                d81 d81Var = new d81(b2, ek1Var, (byte) 0);
                d81Var.j0 = list;
                d81Var.k0 = list2;
                return d81Var.q(dj9Var);
            case 1:
                d81 d81Var2 = new d81(b2, ek1Var, (byte) 1);
                d81Var2.j0 = list;
                d81Var2.k0 = list2;
                return d81Var2.q(dj9Var);
            case 2:
                d81 d81Var3 = new d81(b2, ek1Var, (byte) 2);
                d81Var3.j0 = list;
                d81Var3.k0 = list2;
                return d81Var3.q(dj9Var);
            case 3:
                d81 d81Var4 = new d81(b2, ek1Var, b2);
                d81Var4.j0 = list;
                d81Var4.k0 = list2;
                return d81Var4.q(dj9Var);
            case 4:
                d81 d81Var5 = new d81(b2, ek1Var, (byte) 4);
                d81Var5.j0 = list;
                d81Var5.k0 = list2;
                return d81Var5.q(dj9Var);
            case 5:
                d81 d81Var6 = new d81(b2, ek1Var, (byte) 5);
                d81Var6.j0 = list;
                d81Var6.k0 = list2;
                return d81Var6.q(dj9Var);
            case 6:
                d81 d81Var7 = new d81(b2, ek1Var, (byte) 6);
                d81Var7.j0 = list;
                d81Var7.k0 = list2;
                return d81Var7.q(dj9Var);
            default:
                d81 d81Var8 = new d81(b2, ek1Var, (byte) 7);
                d81Var8.j0 = list;
                d81Var8.k0 = list2;
                return d81Var8.q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        int i = 0;
        switch (this.i0) {
            case 0:
                List list = this.j0;
                List<m62> list2 = this.k0;
                x32.R(obj);
                int iG0 = r65.g0(j81.r0(list2, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0 >= 16 ? iG0 : 16);
                for (m62 m62Var : list2) {
                    String str = m62Var.a;
                    Long l = m62Var.h;
                    linkedHashMap.put(str, new Long(l != null ? l.longValue() : m62Var.f));
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!((xb8) obj2).s) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    xb8 xb8Var = (xb8) obj3;
                    arrayList2.add(new g76(xb8Var, linkedHashMap.get(xb8Var.a)));
                }
                return arrayList2;
            case 1:
                List list3 = this.j0;
                List<ej0> list4 = this.k0;
                x32.R(obj);
                int iG02 = r65.g0(j81.r0(list4, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG02 >= 16 ? iG02 : 16);
                for (ej0 ej0Var : list4) {
                    linkedHashMap2.put(ej0Var.a, new Long(ej0Var.b));
                }
                return new g76(list3, linkedHashMap2);
            case 2:
                List list5 = this.j0;
                List list6 = this.k0;
                x32.R(obj);
                return new g76(list5, list6);
            case 3:
                List list7 = this.j0;
                List list8 = this.k0;
                x32.R(obj);
                return new g76(list7, list8);
            case 4:
                List list9 = this.j0;
                List<xb8> list10 = this.k0;
                x32.R(obj);
                list10.getClass();
                HashMap map = new HashMap();
                for (xb8 xb8Var2 : list10) {
                    ArrayList arrayListI = n72.i(xb8Var2);
                    int size2 = arrayListI.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj4 = arrayListI.get(i2);
                        i2++;
                        fv fvVar = (fv) obj4;
                        String str2 = fvVar.b;
                        if (str2 != null) {
                            Object obj5 = map.get(str2);
                            Object obj6 = obj5;
                            if (obj5 == null) {
                                String str3 = fvVar.a;
                                vv vvVar = new vv();
                                vvVar.a = 0;
                                vvVar.b = 0L;
                                vvVar.c = 0L;
                                vvVar.d = str3;
                                map.put(str2, vvVar);
                                obj6 = vvVar;
                            }
                            vv vvVar2 = (vv) obj6;
                            vvVar2.a++;
                            vvVar2.b += xb8Var2.n;
                            long j = vvVar2.c;
                            Long l2 = xb8Var2.l;
                            vvVar2.c = Math.max(j, l2 != null ? l2.longValue() : 0L);
                        }
                    }
                }
                return new g76(list9, map);
            case 5:
                List list11 = this.j0;
                List<m62> list12 = this.k0;
                x32.R(obj);
                int iG03 = r65.g0(j81.r0(list12, 10));
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iG03 >= 16 ? iG03 : 16);
                for (m62 m62Var2 : list12) {
                    String str4 = m62Var2.a;
                    Long l3 = m62Var2.h;
                    linkedHashMap3.put(str4, new Long(l3 != null ? l3.longValue() : m62Var2.f));
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj7 : list11) {
                    if (!((xb8) obj7).s) {
                        arrayList3.add(obj7);
                    }
                }
                ArrayList arrayList4 = new ArrayList(j81.r0(arrayList3, 10));
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj8 = arrayList3.get(i);
                    i++;
                    xb8 xb8Var3 = (xb8) obj8;
                    arrayList4.add(new g76(xb8Var3, linkedHashMap3.get(xb8Var3.a)));
                }
                return arrayList4;
            case 6:
                List list13 = this.j0;
                List list14 = this.k0;
                x32.R(obj);
                HashSet hashSetQ1 = i81.q1(list14);
                ArrayList arrayList5 = new ArrayList();
                for (Object obj9 : list13) {
                    if (!hashSetQ1.contains(((xb8) obj9).a)) {
                        arrayList5.add(obj9);
                    }
                }
                return i81.k1(arrayList5, st3.m);
            default:
                List list15 = this.j0;
                List list16 = this.k0;
                x32.R(obj);
                HashSet hashSetQ12 = i81.q1(list16);
                ArrayList arrayList6 = new ArrayList();
                for (Object obj10 : list15) {
                    if (!hashSetQ12.contains(((xb8) obj10).a)) {
                        arrayList6.add(obj10);
                    }
                }
                return i81.k1(arrayList6, st3.m);
        }
    }
}
