package defpackage;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class og4 extends vt8 implements z13 {
    public /* synthetic */ g76 i0;
    public /* synthetic */ eu j0;
    public /* synthetic */ g76 k0;
    public /* synthetic */ String l0;

    @Override // defpackage.z13
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        og4 og4Var = new og4(5, (ek1) obj5);
        og4Var.i0 = (g76) obj;
        og4Var.j0 = (eu) obj2;
        og4Var.k0 = (g76) obj3;
        og4Var.l0 = (String) obj4;
        return og4Var.q(dj9.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012d A[PHI: r10
      0x012d: PHI (r10v10 java.lang.String) = (r10v5 java.lang.String), (r10v13 java.lang.String) binds: [B:49:0x0137, B:43:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019e  */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Iterable] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ?? arrayList;
        Comparator d12Var;
        Object cuVar;
        Map map;
        jv jvVar;
        ArrayList arrayList2;
        long jLongValue;
        long j;
        long j2;
        Long l;
        g76 g76Var = this.i0;
        eu euVar = this.j0;
        g76 g76Var2 = this.k0;
        String str = this.l0;
        x32.R(obj);
        List list = (List) g76Var.X;
        Map map2 = (Map) g76Var.Y;
        jv jvVar2 = (jv) g76Var2.X;
        boolean zBooleanValue = ((Boolean) g76Var2.Y).booleanValue();
        int iG0 = r65.g0(j81.r0(list, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        for (Object obj2 : list) {
            linkedHashMap.put(((bu) obj2).a, obj2);
        }
        int iOrdinal = euVar.ordinal();
        String str2 = null;
        if (iOrdinal == 0) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (((bu) obj3).e != null) {
                    arrayList3.add(obj3);
                }
            }
            arrayList = new ArrayList(j81.r0(arrayList3, 10));
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayList3.get(i);
                i++;
                arrayList.add(((bu) obj4).a);
            }
        } else {
            if (iOrdinal != 1) {
                k91.d();
                return null;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : map2.entrySet()) {
                if (((vv) entry.getValue()).a > 0) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            arrayList = i81.s1(linkedHashMap2.keySet());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : arrayList) {
            String str3 = (String) obj5;
            str3.getClass();
            if (zp8.N(str3, "UC", false) || zp8.N(str3, "local:", false)) {
                arrayList4.add(obj5);
            }
        }
        String strA = j39.a(str);
        ArrayList arrayList5 = new ArrayList();
        int size2 = arrayList4.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj6 = arrayList4.get(i2);
            i2++;
            String str4 = (String) obj6;
            bu buVar = (bu) linkedHashMap.get(str4);
            String str5 = str2;
            vv vvVar = (vv) map2.get(str4);
            if (buVar == null || (str = buVar.b) == null) {
                String str6 = vvVar != null ? vvVar.d : str5;
                if (str6 == null) {
                    cuVar = str5;
                    map = map2;
                    jvVar = jvVar2;
                    arrayList2 = arrayList4;
                } else {
                    String str7 = str6;
                    String str8 = buVar != null ? buVar.c : str5;
                    int i3 = vvVar != null ? vvVar.a : 0;
                    jvVar = jvVar2;
                    arrayList2 = arrayList4;
                    long j3 = vvVar != null ? vvVar.b : 0L;
                    map = map2;
                    boolean z = (buVar != null ? buVar.e : str5) != null;
                    if (euVar == eu.X) {
                        if (buVar == null || (l = buVar.e) == null) {
                            jLongValue = 0;
                            j2 = j3;
                            j = 0;
                        } else {
                            jLongValue = l.longValue();
                            j2 = j3;
                            j = 0;
                        }
                        if (buVar != null) {
                            j = buVar.f;
                        }
                        cuVar = new cu(str4, str7, str8, i3, j2, z, jLongValue, j);
                    } else {
                        if (vvVar != null) {
                            long j4 = j3;
                            jLongValue = vvVar.c;
                            j = 0;
                            j2 = j4;
                        }
                        if (buVar != null) {
                        }
                        cuVar = new cu(str4, str7, str8, i3, j2, z, jLongValue, j);
                    }
                }
            }
            if (cuVar != null) {
                arrayList5.add(cuVar);
            }
            str2 = str5;
            jvVar2 = jvVar;
            arrayList4 = arrayList2;
            map2 = map;
        }
        jv jvVar3 = jvVar2;
        String str9 = str2;
        ArrayList arrayList6 = new ArrayList();
        int size3 = arrayList5.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj7 = arrayList5.get(i4);
            i4++;
            cu cuVar2 = (cu) obj7;
            if (str.length() != 0) {
                Collator collator = j39.a;
                if (j39.b(cuVar2.b, strA)) {
                }
            }
            arrayList6.add(obj7);
        }
        int iOrdinal2 = jvVar3.ordinal();
        if (iOrdinal2 == 0) {
            d12Var = new d12((byte) 20);
        } else if (iOrdinal2 == 1) {
            d12Var = new tg((byte) 22);
        } else if (iOrdinal2 == 2) {
            d12Var = new d12((byte) 21);
        } else {
            if (iOrdinal2 != 3) {
                k91.d();
                return str9;
            }
            d12Var = new d12((byte) 22);
        }
        if (zBooleanValue) {
            d12Var = d12Var.reversed();
        }
        d12Var.getClass();
        return new eg4(i81.k1(arrayList6, d12Var), str, euVar);
    }
}
