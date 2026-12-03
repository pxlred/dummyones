package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jm7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ long j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jm7(byte b, long j, ek1 ek1Var, Object obj, Object obj2) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.j0 = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws ug8 {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((jm7) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((jm7) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                jm7 jm7Var = new jm7((km7) obj2, this.j0, ek1Var);
                jm7Var.k0 = obj;
                return jm7Var;
            case 1:
                return new jm7((byte) 1, this.j0, ek1Var, (og8) this.k0, (kg7) obj2);
            default:
                return new jm7((byte) 2, this.j0, ek1Var, (List) this.k0, (List) obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0181  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws ug8 {
        String string;
        ku kuVar;
        List list;
        int i;
        Float fValueOf;
        double[] dArr;
        Iterator it;
        Map map;
        d64 d64Var;
        double d;
        d64 d64Var2;
        String str;
        String str2;
        String string2;
        int length;
        int iIntValue;
        Object next;
        he2 he2Var;
        Iterator it2;
        Collection collection;
        double d2;
        double d3;
        String str3;
        ku kuVar2;
        Collection<g76> collectionS1;
        hz8 hz8Var;
        double d4;
        float f;
        Float f2;
        Float f3;
        Double d5;
        ku kuVar3;
        Float fValueOf2;
        switch (this.i0) {
            case 0:
                byte b = 2;
                long j = this.j0;
                im1 im1Var = (im1) this.k0;
                x32.R(obj);
                km7 km7Var = (km7) this.l0;
                a86 a86Var = km7Var.a;
                a86 a86Var2 = km7Var.b;
                if (a86Var2.h() != 0.0f) {
                    rr5.Y(im1Var, null, null, new dm7(km7Var, Math.signum(gp9.c(j)) == Math.signum(a86Var2.h()) ? 0.0f : gp9.c(j), null, b), 3);
                }
                if (a86Var.h() != 0.0f) {
                    rr5.Y(im1Var, null, null, new dm7(km7Var, Math.signum(gp9.b(j)) == Math.signum(a86Var.h()) ? 0.0f : gp9.b(j), null, (byte) 3), 3);
                }
                return dj9.a;
            case 1:
                x32.R(obj);
                kg7 kg7Var = (kg7) this.l0;
                long j2 = this.j0;
                ig5 ig5Var = og8.d;
                t77 t77Var = kg7Var.k0;
                if (t77Var == null) {
                    return "";
                }
                if (t77Var.l() > j2) {
                    throw new ug8("too large", null);
                }
                lg0 lg0VarS0 = t77Var.s0();
                if (lg0VarS0.Z(j2 + 1)) {
                    throw new ug8("too large", null);
                }
                return lg0VarS0.c().N();
            default:
                x32.R(obj);
                List<kd8> list2 = (List) this.k0;
                List<kd8> list3 = (List) this.l0;
                list2.getClass();
                list3.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (kd8 kd8Var : list2) {
                    if (un9.k(kd8Var)) {
                        String str4 = kd8Var.a.a;
                        Object kz8Var = linkedHashMap.get(str4);
                        if (kz8Var == null) {
                            kz8Var = new kz8(kd8Var);
                            linkedHashMap.put(str4, kz8Var);
                        }
                        kz8 kz8Var2 = (kz8) kz8Var;
                        long j3 = kz8Var2.b;
                        long j4 = kd8Var.c;
                        if (j4 < 0) {
                            j4 = 0;
                        }
                        kz8Var2.b = j3 + j4;
                    }
                }
                long j5 = 0;
                for (kd8 kd8Var2 : list3) {
                    if (un9.k(kd8Var2)) {
                        String str5 = kd8Var2.a.a;
                        Object kz8Var3 = linkedHashMap.get(str5);
                        if (kz8Var3 == null) {
                            kz8Var3 = new kz8(kd8Var2);
                            linkedHashMap.put(str5, kz8Var3);
                        }
                        kz8 kz8Var4 = (kz8) kz8Var3;
                        long j6 = kz8Var4.c;
                        long j7 = kd8Var2.c;
                        if (j7 < 0) {
                            j7 = 0;
                        }
                        kz8Var4.c = j6 + j7;
                    }
                }
                Collection collectionValues = linkedHashMap.values();
                collectionValues.getClass();
                Collection<kz8> collection2 = collectionValues;
                ArrayList arrayList = new ArrayList(j81.r0(collection2, 10));
                for (kz8 kz8Var5 : collection2) {
                    xb8 xb8Var = kz8Var5.a.a;
                    String str6 = xb8Var.a;
                    String string3 = rp8.D0(xb8Var.b).toString();
                    String str7 = xb8Var.c;
                    str7.getClass();
                    long j8 = j5;
                    List listS0 = rp8.s0(str7, new String[]{", "}, 6);
                    ArrayList arrayList2 = new ArrayList(j81.r0(listS0, 10));
                    Iterator it3 = listS0.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(rp8.n0(rp8.D0((String) it3.next()).toString(), " - Topic"));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        if (((String) obj2).length() > 0) {
                            arrayList3.add(obj2);
                        }
                    }
                    Integer num = xb8Var.g;
                    Integer num2 = (num == null || num.intValue() <= 0) ? null : num;
                    String str8 = xb8Var.h;
                    String str9 = (str8 == null || !(zp8.N(str8, "https://", false) || zp8.N(str8, "http://", false))) ? null : str8;
                    long j9 = kz8Var5.b;
                    long j10 = kz8Var5.c;
                    boolean z = xb8Var.k != null;
                    Float fB = wl5.b(xb8Var.a);
                    if (fB == null) {
                        fValueOf2 = null;
                    } else {
                        if (Float.isNaN(fB.floatValue())) {
                            fB = null;
                        }
                        if (fB != null) {
                            fValueOf2 = Float.valueOf(v62.A(fB.floatValue(), 0.0f, 1.0f));
                        }
                    }
                    arrayList.add(new iz8(str6, string3, arrayList3, num2, str9, j9, j10, z, fValueOf2));
                    j5 = j8;
                }
                long j11 = j5;
                synchronized (uk5.b) {
                    ku kuVar4 = uk5.c;
                    if (kuVar4.a.size() == 0) {
                        string = null;
                    } else {
                        StringBuilder sb = new StringBuilder(65536);
                        kuVar4.h(sb);
                        string = sb.toString();
                    }
                }
                if (string == null) {
                    kuVar = null;
                } else {
                    kuVar = new ku();
                    kuVar.e(new tt(string, (byte) 5));
                }
                long j12 = this.j0;
                he2 he2Var2 = he2.X;
                Collection collection3 = ge2.X;
                TreeMap treeMap = new TreeMap();
                q65.k0(treeMap, new g76[0]);
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    iz8 iz8Var = (iz8) obj3;
                    String string4 = rp8.D0(iz8Var.a).toString();
                    if (ez8.c(string4)) {
                        iz8 iz8Var2 = (iz8) treeMap.get(string4);
                        if (iz8Var2 == null) {
                            kuVar3 = kuVar;
                        } else {
                            String str10 = iz8Var2.b;
                            if (rp8.e0(str10)) {
                                str10 = iz8Var.b;
                            }
                            String str11 = str10;
                            List list4 = iz8Var2.c;
                            if (list4.isEmpty()) {
                                list4 = iz8Var.c;
                            }
                            List list5 = list4;
                            Integer num3 = iz8Var2.d;
                            if (num3 == null) {
                                num3 = iz8Var.d;
                            }
                            Integer num4 = num3;
                            String str12 = iz8Var2.e;
                            if (str12 == null) {
                                str12 = iz8Var.e;
                            }
                            kuVar3 = kuVar;
                            String str13 = str12;
                            long j13 = iz8Var2.f + iz8Var.f;
                            long j14 = iz8Var2.g + iz8Var.g;
                            boolean z2 = iz8Var2.h || iz8Var.h;
                            Float f4 = iz8Var2.i;
                            if (f4 == null) {
                                f4 = iz8Var.i;
                            }
                            iz8Var = new iz8(string4, str11, list5, num4, str13, j13, j14, z2, f4);
                        }
                        treeMap.put(string4, iz8Var);
                        kuVar = kuVar3;
                    }
                }
                ku kuVar5 = kuVar;
                Set setEntrySet = treeMap.entrySet();
                setEntrySet.getClass();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : setEntrySet) {
                    Map.Entry entry = (Map.Entry) obj4;
                    entry.getClass();
                    iz8 iz8Var3 = (iz8) entry.getValue();
                    long j15 = iz8Var3.f;
                    if (j15 < j11) {
                        j15 = j11;
                    }
                    long j16 = iz8Var3.g;
                    if (j16 < j11) {
                        j16 = j11;
                    }
                    if (j15 + j16 >= 30000) {
                        arrayList4.add(obj4);
                    }
                }
                ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
                int size3 = arrayList4.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj5 = arrayList4.get(i4);
                    i4++;
                    Map.Entry entry2 = (Map.Entry) obj5;
                    entry2.getClass();
                    String str14 = (String) entry2.getKey();
                    iz8 iz8Var4 = (iz8) entry2.getValue();
                    str14.getClass();
                    iz8Var4.getClass();
                    long j17 = iz8Var4.f;
                    if (j17 < j11) {
                        j17 = j11;
                    }
                    double d6 = j17;
                    long j18 = iz8Var4.g;
                    if (j18 < j11) {
                        j18 = j11;
                    }
                    double d7 = (j18 * 0.35d) + d6;
                    if (iz8Var4.h) {
                        d7 = (d7 * 1.25d) + 180000.0d;
                    }
                    arrayList5.add(new dz8(str14, iz8Var4, d7));
                }
                List<dz8> listK1 = i81.k1(arrayList5, new iu(new sp7((byte) 14), (byte) 23));
                dz8 dz8Var = (dz8) i81.L0(listK1);
                if (dz8Var == null) {
                    return new nz8(j12);
                }
                double d8 = dz8Var.c;
                double d9 = 0.0d;
                if (d8 <= 0.0d) {
                    return new nz8(j12);
                }
                List listM1 = i81.m1(listK1, 150);
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                for (dz8 dz8Var2 : listK1) {
                    int i5 = 0;
                    for (String str15 : dz8Var2.d) {
                        int i6 = i5 + 1;
                        double d10 = d9;
                        gd7 gd7Var = ku.d;
                        String strW = y06.W(str15);
                        map3.putIfAbsent(strW, str15);
                        Double d11 = (Double) map2.get(strW);
                        double dDoubleValue = d11 != null ? d11.doubleValue() : d10;
                        List list6 = listM1;
                        double d12 = dz8Var2.c;
                        if (i5 != 0) {
                            d12 *= 0.4d;
                        }
                        map2.put(strW, Double.valueOf(dDoubleValue + d12));
                        i5 = i6;
                        listM1 = list6;
                        d9 = d10;
                    }
                }
                List list7 = listM1;
                double d13 = d9;
                Set setEntrySet2 = map2.entrySet();
                setEntrySet2.getClass();
                List listM12 = i81.m1(i81.k1(setEntrySet2, new iu(new sp7((byte) 15), (byte) 24)), 60);
                Map.Entry entry3 = (Map.Entry) i81.L0(listM12);
                double dDoubleValue2 = (entry3 == null || (d5 = (Double) entry3.getValue()) == null) ? 1.0d : d5.doubleValue();
                ArrayList arrayList6 = new ArrayList(j81.r0(listM12, 10));
                Iterator it4 = listM12.iterator();
                while (it4.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it4.next();
                    entry4.getClass();
                    Object key = entry4.getKey();
                    key.getClass();
                    String str16 = (String) key;
                    Object value = entry4.getValue();
                    value.getClass();
                    Double d14 = (Double) value;
                    String str17 = (String) q65.h0(str16, map3);
                    if (kuVar5 != null) {
                        str17.getClass();
                        gd7 gd7Var2 = ku.d;
                        String strW2 = y06.W(str17);
                        kuVar2 = kuVar5;
                        HashMap map4 = kuVar2.a;
                        HashMap map5 = (HashMap) map4.get(strW2);
                        if (map5 == null) {
                            he2Var = he2Var2;
                            it2 = it4;
                            Collection collection4 = collection3;
                            collection = collection4;
                            d2 = d8;
                            d3 = dDoubleValue2;
                            str3 = str17;
                            collectionS1 = collection4;
                        } else {
                            he2Var = he2Var2;
                            it2 = it4;
                            ArrayList arrayList7 = new ArrayList(map5.size());
                            Iterator it5 = map5.keySet().iterator();
                            while (it5.hasNext()) {
                                Object next2 = it5.next();
                                next2.getClass();
                                Iterator it6 = it5;
                                String str18 = (String) next2;
                                if (str18.equals(strW2) || str18.length() == 0) {
                                    it5 = it6;
                                } else {
                                    Collection collection5 = collection3;
                                    HashMap map6 = (HashMap) map4.get(strW2);
                                    double d15 = d8;
                                    HashMap map7 = (HashMap) map4.get(str18);
                                    float fFloatValue = ((map6 == null || (f3 = (Float) map6.get(str18)) == null) ? 0.0f : f3.floatValue()) + ((map7 == null || (f2 = (Float) map7.get(strW2)) == null) ? 0.0f : f2.floatValue());
                                    float fMax = fFloatValue / (fFloatValue + 1.5f);
                                    if (map6 == null || map6.isEmpty() || map7 == null || map7.isEmpty()) {
                                        d4 = dDoubleValue2;
                                        f = 0.0f;
                                    } else {
                                        d4 = dDoubleValue2;
                                        g76 g76Var = map6.size() <= map7.size() ? new g76(map6, map7) : new g76(map7, map6);
                                        HashMap map8 = (HashMap) g76Var.X;
                                        HashMap map9 = (HashMap) g76Var.Y;
                                        float fFloatValue2 = 0.0f;
                                        for (Map.Entry entry5 : map8.entrySet()) {
                                            HashMap map10 = map6;
                                            String str19 = (String) entry5.getKey();
                                            float fFloatValue3 = ((Number) entry5.getValue()).floatValue();
                                            Float f5 = (Float) map9.get(str19);
                                            if (f5 != null) {
                                                fFloatValue2 = (f5.floatValue() * fFloatValue3) + fFloatValue2;
                                            }
                                            map6 = map10;
                                        }
                                        float fD = ku.d(map7) * ku.d(map6);
                                        if (fD < 1.0E-6f) {
                                            fD = 1.0E-6f;
                                        }
                                        f = 0.0f;
                                        fMax = Math.max(fMax, v62.A(fFloatValue2 / fD, 0.0f, 1.0f) * 0.85f);
                                    }
                                    String str20 = str17;
                                    if (fMax > f) {
                                        arrayList7.add(new g76(str18, Float.valueOf(fMax)));
                                    }
                                    str17 = str20;
                                    it5 = it6;
                                    collection3 = collection5;
                                    d8 = d15;
                                    dDoubleValue2 = d4;
                                }
                            }
                            collection = collection3;
                            d2 = d8;
                            d3 = dDoubleValue2;
                            str3 = str17;
                            m81.u0(arrayList7, new iu(new vv2((byte) 12), (byte) 0));
                            int size4 = arrayList7.size();
                            collectionS1 = arrayList7;
                            if (size4 > 8) {
                                List listSubList = arrayList7.subList(0, 8);
                                listSubList.getClass();
                                collectionS1 = i81.s1(listSubList);
                            }
                        }
                    } else {
                        he2Var = he2Var2;
                        it2 = it4;
                        collection = collection3;
                        d2 = d8;
                        d3 = dDoubleValue2;
                        str3 = str17;
                        kuVar2 = kuVar5;
                        collectionS1 = null;
                    }
                    if (collectionS1 == null) {
                        collectionS1 = collection;
                    }
                    ArrayList arrayList8 = new ArrayList();
                    for (g76 g76Var2 : collectionS1) {
                        String str21 = (String) g76Var2.X;
                        int iM0 = k75.m0(((Number) g76Var2.Y).floatValue() * 100.0f);
                        if (iM0 < 1 || tt3.o0(str21, str16)) {
                            hz8Var = null;
                        } else {
                            String str22 = (String) map3.get(str21);
                            if (str22 != null) {
                                str21 = str22;
                            }
                            if (iM0 > 100) {
                                iM0 = 100;
                            }
                            hz8Var = new hz8(str21, iM0);
                        }
                        if (hz8Var != null) {
                            arrayList8.add(hz8Var);
                        }
                    }
                    arrayList6.add(new cz8(v62.B(k75.l0((d14.doubleValue() * 1000.0d) / d3), 1, 1000), str3, arrayList8));
                    kuVar5 = kuVar2;
                    he2Var2 = he2Var;
                    it4 = it2;
                    collection3 = collection;
                    d8 = d2;
                    dDoubleValue2 = d3;
                }
                he2 he2Var3 = he2Var2;
                double d16 = d8;
                ku kuVar6 = kuVar5;
                double[] dArr2 = new double[d64.r0.a()];
                ArrayList arrayList9 = new ArrayList(j81.r0(list7, 10));
                Iterator it7 = list7.iterator();
                while (it7.hasNext()) {
                    dz8 dz8Var3 = (dz8) it7.next();
                    iz8 iz8Var5 = dz8Var3.b;
                    double d17 = dz8Var3.c;
                    String str23 = (String) i81.L0(dz8Var3.d);
                    Float f6 = iz8Var5.i;
                    String str24 = iz8Var5.b;
                    if (f6 == null) {
                        fValueOf = null;
                    } else {
                        if (Math.abs(f6.floatValue()) > Float.MAX_VALUE) {
                            f6 = null;
                        }
                        if (f6 != null) {
                            fValueOf = Float.valueOf(v62.A(f6.floatValue(), 0.0f, 1.0f));
                        }
                    }
                    String str25 = iz8Var5.b;
                    List list8 = dz8Var3.d;
                    if (str23 == null || kuVar6 == null) {
                        dArr = dArr2;
                        it = it7;
                        map = null;
                    } else {
                        dArr = dArr2;
                        it = it7;
                        map = (Map) kuVar6.b.get(y06.W(str23));
                        if (map == null) {
                            map = he2.X;
                        }
                    }
                    if (map == null) {
                        map = he2Var3;
                    }
                    Map mapG = (str23 == null || kuVar6 == null) ? null : kuVar6.g(str23);
                    if (mapG == null) {
                        mapG = he2Var3;
                    }
                    al5 al5VarS = y32.S(str25, list8, fValueOf, map, mapG);
                    d64 d64Var3 = al5VarS.a;
                    float[] fArr = al5VarS.e;
                    if (d64Var3 == null) {
                        if (fArr != null) {
                            d64Var = d64Var3;
                            d = d17;
                            os3 os3Var = (os3) new ps3(0, fArr.length - 1, 1).iterator();
                            if (os3Var.Z) {
                                next = os3Var.next();
                                if (os3Var.Z) {
                                    float f7 = fArr[((Number) next).intValue()];
                                    do {
                                        Object next3 = os3Var.next();
                                        Object obj6 = next;
                                        float f8 = fArr[((Number) next3).intValue()];
                                        if (Float.compare(f7, f8) < 0) {
                                            f7 = f8;
                                            next = next3;
                                        } else {
                                            next = obj6;
                                        }
                                    } while (os3Var.Z);
                                }
                            } else {
                                next = null;
                            }
                            Integer num5 = (Integer) next;
                            if (num5 != null) {
                                float f9 = fArr[num5.intValue()];
                                if (f9 * f9 < 0.5f) {
                                    num5 = null;
                                }
                                if (num5 != null) {
                                    d64Var3 = (d64) d64.r0.get(num5.intValue());
                                }
                            }
                        } else {
                            d64Var = d64Var3;
                            d = d17;
                        }
                        d64Var3 = null;
                    } else {
                        d64Var = d64Var3;
                        d = d17;
                    }
                    if (d64Var != null) {
                        int iOrdinal = d64Var.ordinal();
                        dArr[iOrdinal] = dArr[iOrdinal] + d;
                    } else {
                        if (fArr != null) {
                            float f10 = 0.0f;
                            for (float f11 : fArr) {
                                f10 += f11;
                            }
                            double d18 = f10;
                            if (d18 > d13) {
                                int length2 = fArr.length;
                                d64Var2 = d64Var3;
                                int i7 = 0;
                                while (i7 < length2) {
                                    int i8 = i7;
                                    double d19 = d18;
                                    dArr[i8] = (((0.5d * d) * fArr[i8]) / d19) + dArr[i7];
                                    i7 = i8 + 1;
                                    d18 = d19;
                                }
                            }
                        }
                        if (fValueOf == null) {
                            bm5 bm5VarB = cm5.b(str24, str23);
                            fValueOf = bm5VarB != null ? Float.valueOf(bm5VarB.X) : null;
                        }
                        String str26 = dz8Var3.a;
                        String strA = ez8.a(200, str24);
                        List list9 = dz8Var3.d;
                        Integer num6 = iz8Var5.d;
                        Integer num7 = (num6 != null || 1 > (iIntValue = num6.intValue()) || iIntValue >= 86401) ? null : num6;
                        str = iz8Var5.e;
                        if (str != null || (string2 = rp8.D0(str).toString()) == null || 9 > (length = string2.length()) || length >= 501 || !zp8.N(string2, "https://", true)) {
                            str2 = null;
                        } else {
                            for (int i9 = 0; i9 < string2.length(); i9++) {
                                if (y76.L(string2.charAt(i9))) {
                                    str2 = null;
                                }
                            }
                            str2 = string2;
                        }
                        int iB = v62.B(k75.l0((d * 1000.0d) / d16), 1, 1000);
                        String strD = d64Var2 == null ? g71.d(d64Var2) : null;
                        bm5 bm5Var = al5VarS.c;
                        arrayList9.add(new qz8(str26, strA, list9, num7, str2, iB, strD, bm5Var == null ? g71.b(bm5Var) : null, fValueOf == null ? Integer.valueOf(v62.B(k75.m0(fValueOf.floatValue() * 100.0f), 0, 100)) : null, al5VarS.d));
                        it7 = it;
                        dArr2 = dArr;
                    }
                    d64Var2 = d64Var3;
                    if (fValueOf == null) {
                    }
                    String str262 = dz8Var3.a;
                    String strA2 = ez8.a(200, str24);
                    List list92 = dz8Var3.d;
                    Integer num62 = iz8Var5.d;
                    if (num62 != null) {
                    }
                    str = iz8Var5.e;
                    if (str != null) {
                        str2 = null;
                    }
                    int iB2 = v62.B(k75.l0((d * 1000.0d) / d16), 1, 1000);
                    if (d64Var2 == null) {
                    }
                    bm5 bm5Var2 = al5VarS.c;
                    arrayList9.add(new qz8(str262, strA2, list92, num7, str2, iB2, strD, bm5Var2 == null ? g71.b(bm5Var2) : null, fValueOf == null ? Integer.valueOf(v62.B(k75.m0(fValueOf.floatValue() * 100.0f), 0, 100)) : null, al5VarS.d));
                    it7 = it;
                    dArr2 = dArr;
                }
                double[] dArr3 = dArr2;
                double dA1 = rt.a1(dArr3);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (dA1 > d13) {
                    dg2 dg2Var = d64.r0;
                    dg2Var.getClass();
                    u1 u1Var = new u1(dg2Var, (byte) 0);
                    while (u1Var.hasNext()) {
                        d64 d64Var4 = (d64) u1Var.next();
                        if (dArr3[d64Var4.ordinal()] / dA1 >= 0.005d) {
                            linkedHashMap2.put(g71.d(d64Var4), Float.valueOf((float) (Math.round(r6 * 1000.0d) / 1000.0d)));
                        }
                    }
                }
                nz8 nz8Var = new nz8(1, j12, arrayList9, arrayList6, linkedHashMap2);
                int iB3 = lp8.b(nz8Var);
                if (iB3 > 64512) {
                    int i10 = 20;
                    if (arrayList9.size() > 20) {
                        int size5 = arrayList9.size() - 1;
                        while (i10 < size5) {
                            int i11 = ((i10 + size5) + 1) / 2;
                            if (lp8.b(nz8.a(nz8Var, i81.m1(arrayList9, i11), null, 27)) <= 64512) {
                                i10 = i11;
                            } else {
                                size5 = i11 - 1;
                            }
                        }
                        nz8 nz8VarA = nz8.a(nz8Var, i81.m1(arrayList9, i10), null, 27);
                        iB3 = lp8.b(nz8VarA);
                        nz8Var = nz8VarA;
                    }
                }
                if (iB3 > 64512) {
                    List<cz8> list10 = nz8Var.d;
                    ArrayList arrayList10 = new ArrayList(j81.r0(list10, 10));
                    for (cz8 cz8Var : list10) {
                        List listM13 = i81.m1(cz8Var.c, 3);
                        String str27 = cz8Var.a;
                        int i12 = cz8Var.b;
                        str27.getClass();
                        arrayList10.add(new cz8(i12, str27, listM13));
                    }
                    list = null;
                    i = 23;
                    nz8Var = nz8.a(nz8Var, null, arrayList10, 23);
                    iB3 = lp8.b(nz8Var);
                } else {
                    list = null;
                    i = 23;
                }
                while (true) {
                    List list11 = nz8Var.d;
                    if (iB3 > 64512 && list11.size() > 10) {
                        nz8Var = nz8.a(nz8Var, list, i81.G0(5, list11), i);
                        iB3 = lp8.b(nz8Var);
                    }
                }
                while (true) {
                    List list12 = nz8Var.c;
                    if (iB3 <= 64512 || list12.isEmpty()) {
                        return nz8Var;
                    }
                    nz8Var = nz8.a(nz8Var, i81.G0(1, list12), list, 27);
                    iB3 = lp8.b(nz8Var);
                    list = null;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm7(km7 km7Var, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.l0 = km7Var;
        this.j0 = j;
    }
}
