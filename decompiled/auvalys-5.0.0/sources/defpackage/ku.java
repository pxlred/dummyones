package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ku {
    public static final gd7 d = new gd7("\\s*[(\\[（【][^)\\]）】]*[)\\]）】]");
    public static final gd7 e = new gd7("\\s+(feat\\.?|ft\\.?|featuring)\\s+.*$");
    public static final gd7 f = new gd7("[\\t;=]");
    public static final gd7 g = new gd7("\\s+");
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final LinkedHashSet c = new LinkedHashSet();

    public static float d(HashMap map) {
        Iterator it = map.values().iterator();
        double d2 = 0.0d;
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            d2 += fFloatValue * fFloatValue;
        }
        return (float) Math.sqrt(d2);
    }

    public final void a(String str, String str2, float f2) {
        HashMap map = this.a;
        Object map2 = map.get(str);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(str, map2);
        }
        HashMap map3 = (HashMap) map2;
        Float fValueOf = Float.valueOf(f2);
        gu guVar = gu.l0;
        map3.merge(str2, fValueOf, new fu((byte) 2));
        if (map3.size() > 70) {
            Set setEntrySet = map3.entrySet();
            setEntrySet.getClass();
            List<Map.Entry> listM1 = i81.m1(i81.k1(setEntrySet, new vv2((byte) 11)), 40);
            int iG0 = r65.g0(j81.r0(listM1, 10));
            if (iG0 < 16) {
                iG0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
            for (Map.Entry entry : listM1) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            map3.clear();
            map3.putAll(linkedHashMap);
        }
    }

    public final d64 b(String str) {
        Object next;
        str.getClass();
        HashMap map = (HashMap) this.b.get(y06.W(str));
        if (map != null) {
            Collection collectionValues = map.values();
            collectionValues.getClass();
            float fL1 = i81.l1(collectionValues);
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    float fFloatValue = ((Number) ((Map.Entry) next).getValue()).floatValue();
                    do {
                        Object next2 = it.next();
                        float fFloatValue2 = ((Number) ((Map.Entry) next2).getValue()).floatValue();
                        if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                            next = next2;
                            fFloatValue = fFloatValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null && ((Number) entry.getValue()).floatValue() >= 2.0f && ((Number) entry.getValue()).floatValue() >= fL1 * 0.6f) {
                return (d64) entry.getKey();
            }
        }
        return null;
    }

    public final void c(String str, ArrayList arrayList, List list) {
        Map mapSingletonMap;
        d64 d64VarD;
        str.getClass();
        LinkedHashSet linkedHashSet = this.c;
        if (linkedHashSet.add(str)) {
            while (linkedHashSet.size() > 8000) {
                linkedHashSet.remove(i81.I0(linkedHashSet));
            }
            ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(y06.W((String) it.next()));
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                if (((String) obj).length() > 0) {
                    arrayList3.add(obj);
                }
            }
            List<String> listM1 = i81.m1(arrayList3, 2);
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                g76 g76Var = (g76) obj2;
                String str2 = (String) g76Var.X;
                List list2 = (List) g76Var.Y;
                ArrayList arrayList4 = new ArrayList(j81.r0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(y06.W((String) it2.next()));
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList4.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayList4.get(i4);
                    i4++;
                    if (((String) obj3).length() > 0) {
                        arrayList5.add(obj3);
                    }
                }
                String str3 = (String) i81.L0(arrayList5);
                if (str3 != null) {
                    for (String str4 : listM1) {
                        if (!tt3.o0(str4, str3) && !tt3.o0(str4, str3)) {
                            a(str4, str3, 1.0f);
                            a(str3, str4, 1.0f);
                        }
                    }
                    linkedHashSet2.add(str3);
                    Map mapE = k64.e(str2);
                    String str5 = (String) i81.L0(list2);
                    if (str5 == null || (d64VarD = k64.d(str5)) == null) {
                        mapSingletonMap = null;
                    } else {
                        mapSingletonMap = Collections.singletonMap(d64VarD, Float.valueOf(3.0f));
                        mapSingletonMap.getClass();
                    }
                    if (mapSingletonMap == null) {
                        mapSingletonMap = he2.X;
                    }
                    LinkedHashMap linkedHashMapJ0 = q65.j0(mapE, mapSingletonMap);
                    if (!linkedHashMapJ0.isEmpty()) {
                        HashMap map = this.b;
                        Object map2 = map.get(str3);
                        if (map2 == null) {
                            map2 = new HashMap();
                            map.put(str3, map2);
                        }
                        HashMap map3 = (HashMap) map2;
                        for (Map.Entry entry : linkedHashMapJ0.entrySet()) {
                            d64 d64Var = (d64) entry.getKey();
                            Float fValueOf = Float.valueOf(((Number) entry.getValue()).floatValue());
                            hu huVar = hu.l0;
                            map3.merge(d64Var, fValueOf, new fu((byte) 0));
                        }
                    }
                }
            }
            List listM12 = i81.m1(linkedHashSet2, 12);
            int size4 = listM12.size();
            while (i < size4) {
                int i5 = i + 1;
                int size5 = listM12.size();
                for (int i6 = i5; i6 < size5; i6++) {
                    String str6 = (String) listM12.get(i);
                    String str7 = (String) listM12.get(i6);
                    if (!tt3.o0(str6, str7)) {
                        a(str6, str7, 0.25f);
                        a(str7, str6, 0.25f);
                    }
                }
                i = i5;
            }
        }
    }

    public final void e(gx7 gx7Var) {
        Object tg7Var;
        String str;
        Iterator it = gx7Var.iterator();
        while (it.hasNext()) {
            List listR0 = rp8.r0((String) it.next(), new char[]{'\t'});
            String str2 = (String) i81.M0(0, listR0);
            if (str2 != null) {
                int iHashCode = str2.hashCode();
                if (iHashCode != 76) {
                    if (iHashCode != 83) {
                        if (iHashCode == 86 && str2.equals("V") && listR0.size() >= 3) {
                            Object obj = listR0.get(1);
                            HashMap map = this.b;
                            Object map2 = map.get(obj);
                            if (map2 == null) {
                                map2 = new HashMap();
                                map.put(obj, map2);
                            }
                            HashMap map3 = (HashMap) map2;
                            for (String str3 : rp8.r0((CharSequence) listR0.get(2), new char[]{';'})) {
                                int iG0 = rp8.g0(str3, '=', 0, 6);
                                if (iG0 > 0) {
                                    try {
                                        tg7Var = d64.valueOf(str3.substring(0, iG0));
                                    } catch (Throwable th) {
                                        tg7Var = new tg7(th);
                                    }
                                    if (tg7Var instanceof tg7) {
                                        tg7Var = null;
                                    }
                                    d64 d64Var = (d64) tg7Var;
                                    if (d64Var != null) {
                                        String strSubstring = str3.substring(iG0 + 1);
                                        Float fValueOf = yp8.C(strSubstring) ? Float.valueOf(Float.parseFloat(strSubstring)) : null;
                                        if (fValueOf != null) {
                                            map3.put(d64Var, Float.valueOf(fValueOf.floatValue()));
                                        }
                                    }
                                }
                            }
                        }
                    } else if (str2.equals("S") && (str = (String) i81.M0(1, listR0)) != null && str.length() > 0) {
                        this.c.add(str);
                    }
                } else if (str2.equals("L") && listR0.size() >= 3) {
                    Object obj2 = listR0.get(1);
                    HashMap map4 = this.a;
                    Object map5 = map4.get(obj2);
                    if (map5 == null) {
                        map5 = new HashMap();
                        map4.put(obj2, map5);
                    }
                    HashMap map6 = (HashMap) map5;
                    for (String str4 : rp8.r0((CharSequence) listR0.get(2), new char[]{';'})) {
                        int iG02 = rp8.g0(str4, '=', 0, 6);
                        if (iG02 > 0) {
                            String strSubstring2 = str4.substring(iG02 + 1);
                            Float fValueOf2 = yp8.C(strSubstring2) ? Float.valueOf(Float.parseFloat(strSubstring2)) : null;
                            if (fValueOf2 != null) {
                                map6.put(str4.substring(0, iG02), Float.valueOf(fValueOf2.floatValue()));
                            }
                        }
                    }
                }
            }
        }
    }

    public final Float f(String str, String str2) {
        Float f2;
        Float f3;
        String strW = y06.W(str);
        String strW2 = y06.W(str2);
        if (tt3.o0(strW, strW2)) {
            return Float.valueOf(1.0f);
        }
        HashMap map = this.a;
        HashMap map2 = (HashMap) map.get(strW);
        HashMap map3 = (HashMap) map.get(strW2);
        if ((map2 == null || map2.isEmpty()) && (map3 == null || map3.isEmpty())) {
            return null;
        }
        float fFloatValue = ((map2 == null || (f3 = (Float) map2.get(strW2)) == null) ? 0.0f : f3.floatValue()) + ((map3 == null || (f2 = (Float) map3.get(strW)) == null) ? 0.0f : f2.floatValue());
        float f4 = fFloatValue / (1.5f + fFloatValue);
        if (map2 == null || map2.isEmpty() || map3 == null || map3.isEmpty()) {
            return Float.valueOf(f4);
        }
        g76 g76Var = map2.size() <= map3.size() ? new g76(map2, map3) : new g76(map3, map2);
        HashMap map4 = (HashMap) g76Var.X;
        HashMap map5 = (HashMap) g76Var.Y;
        float fFloatValue2 = 0.0f;
        for (Map.Entry entry : map4.entrySet()) {
            String str3 = (String) entry.getKey();
            float fFloatValue3 = ((Number) entry.getValue()).floatValue();
            Float f5 = (Float) map5.get(str3);
            if (f5 != null) {
                fFloatValue2 += f5.floatValue() * fFloatValue3;
            }
        }
        float fD = d(map3) * d(map2);
        if (fD < 1.0E-6f) {
            fD = 1.0E-6f;
        }
        return Float.valueOf(Math.max(f4, v62.A(fFloatValue2 / fD, 0.0f, 1.0f) * 0.85f));
    }

    public final Map g(String str) {
        HashMap map = (HashMap) this.a.get(y06.W(str));
        if (map == null) {
            return he2.X;
        }
        HashMap map2 = new HashMap();
        Set setEntrySet = map.entrySet();
        setEntrySet.getClass();
        for (Object obj : i81.m1(i81.k1(setEntrySet, new vv2((byte) 13)), 15)) {
            obj.getClass();
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            key.getClass();
            Object value = entry.getValue();
            value.getClass();
            Float f2 = (Float) value;
            HashMap map3 = (HashMap) this.b.get((String) key);
            if (map3 != null) {
                Collection collectionValues = map3.values();
                collectionValues.getClass();
                float fL1 = i81.l1(collectionValues);
                if (fL1 > 0.0f) {
                    for (Map.Entry entry2 : map3.entrySet()) {
                        d64 d64Var = (d64) entry2.getKey();
                        Float fValueOf = Float.valueOf((f2.floatValue() * ((Number) entry2.getValue()).floatValue()) / fL1);
                        ju juVar = ju.l0;
                        map2.merge(d64Var, fValueOf, new fu((byte) 1));
                    }
                }
            }
        }
        return map2;
    }

    public final void h(StringBuilder sb) throws IOException {
        for (Map.Entry entry : this.a.entrySet()) {
            String str = (String) entry.getKey();
            HashMap map = (HashMap) entry.getValue();
            sb.append("L\t").append(str).append('\t');
            Set setEntrySet = map.entrySet();
            setEntrySet.getClass();
            i81.P0(setEntrySet, sb, ";", new gk((byte) 22), 60);
            sb.append('\n');
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            String str2 = (String) entry2.getKey();
            HashMap map2 = (HashMap) entry2.getValue();
            sb.append("V\t").append(str2).append('\t');
            Set setEntrySet2 = map2.entrySet();
            setEntrySet2.getClass();
            i81.P0(setEntrySet2, sb, ";", new gk((byte) 23), 60);
            sb.append('\n');
        }
        Iterator it = this.c.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            sb.append("S\t").append((String) next).append('\n');
        }
    }
}
