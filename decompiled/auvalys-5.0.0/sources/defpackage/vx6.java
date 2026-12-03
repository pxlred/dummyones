package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vx6 extends vt8 implements v13 {
    public f2a i0;
    public in8 j0;
    public j67 k0;
    public List l0;
    public dy6 m0;
    public int n0;
    public int o0;
    public long p0;
    public long q0;
    public long r0;
    public byte s0;
    public final /* synthetic */ bq t0;
    public final /* synthetic */ long u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx6(bq bqVar, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.t0 = bqVar;
        this.u0 = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((vx6) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new vx6(this.t0, this.u0, ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0466 A[LOOP:9: B:116:0x0464->B:117:0x0466, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x025a A[LOOP:0: B:52:0x0254->B:54:0x025a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03c8  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        f2a f2aVarG;
        Object objX;
        long j;
        jm1 jm1Var;
        int i;
        Object objX0;
        f2a f2aVar;
        in8 in8Var;
        Iterator it;
        int i2;
        Object objB;
        dy6 dy6Var;
        int i3;
        j67 j67Var;
        List list;
        int i4;
        long jLongValue;
        Object objB2;
        int i5;
        f2a f2aVar2;
        Object objB3;
        List list2;
        int i6;
        dy6 dy6Var2;
        long j2;
        int i7;
        long j3;
        jm1 jm1Var2;
        Object objU;
        long j4;
        long j5;
        int size;
        int i8;
        Iterator it2;
        int size2;
        int i9;
        int size3;
        int i10;
        String str;
        int iIntValue;
        byte b = this.s0;
        bq bqVar = this.t0;
        int i11 = 2;
        long j6 = this.u0;
        ek1 ek1Var = null;
        jm1 jm1Var3 = jm1.X;
        switch (b) {
            case 0:
                x32.R(obj);
                f2aVarG = bqVar.a().G();
                b7 b7Var = new b7(i11, ek1Var, (byte) 25);
                this.i0 = f2aVarG;
                this.s0 = (byte) 1;
                objX = c0a.x(10000L, b7Var, this);
                if (objX == jm1Var3) {
                    return jm1Var3;
                }
                in8 in8Var2 = (in8) objX;
                this.i0 = f2aVarG;
                this.j0 = in8Var2;
                this.s0 = (byte) 2;
                px1 px1Var = w32.a;
                j = j6;
                jm1Var = jm1Var3;
                i = 10;
                objX0 = rr5.x0(mw1.Z, new i67(bqVar, j6 - 2592000000L, Long.MAX_VALUE, false, false, null), this);
                if (objX0 != jm1Var) {
                    return jm1Var;
                }
                f2aVar = f2aVarG;
                in8Var = in8Var2;
                j67 j67Var2 = (j67) objX0;
                List list3 = j67Var2.a;
                ArrayList arrayList = new ArrayList(j81.r0(list3, i));
                it = list3.iterator();
                while (it.hasNext()) {
                    f67 f67Var = (f67) it.next();
                    xb8 xb8Var = f67Var.a;
                    String str2 = xb8Var.a;
                    String str3 = xb8Var.b;
                    ArrayList arrayListW = f72.w(xb8Var);
                    ArrayList arrayList2 = new ArrayList(j81.r0(arrayListW, i));
                    int size4 = arrayListW.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj2 = arrayListW.get(i12);
                        i12++;
                        hg9 hg9Var = (hg9) obj2;
                        arrayList2.add(new g76(hg9Var.X, hg9Var.Z));
                        it = it;
                    }
                    Iterator it3 = it;
                    xb8 xb8Var2 = f67Var.a;
                    arrayList.add(new cy6(str2, str3, arrayList2, xb8Var2.h, xb8Var2.g, f67Var.c));
                    it = it3;
                    i = 10;
                }
                dy6 dy6Var3 = dy6.a;
                int i13 = in8Var == null ? in8Var.a : 0;
                i2 = in8Var == null ? in8Var.c : 0;
                this.i0 = f2aVar;
                this.j0 = null;
                this.k0 = j67Var2;
                this.l0 = arrayList;
                this.m0 = dy6Var3;
                this.n0 = i13;
                this.o0 = i2;
                this.s0 = (byte) 3;
                objB = f2aVar.b(j - 604800000, this);
                if (objB != jm1Var) {
                    return jm1Var;
                }
                int i14 = i13;
                dy6Var = dy6Var3;
                i3 = i14;
                j67Var = j67Var2;
                list = arrayList;
                i4 = i2;
                jLongValue = ((Number) objB).longValue();
                this.i0 = f2aVar;
                this.j0 = null;
                this.k0 = j67Var;
                this.l0 = list;
                this.m0 = dy6Var;
                this.n0 = i3;
                this.o0 = i4;
                this.p0 = jLongValue;
                this.s0 = (byte) 4;
                objB2 = f2aVar.b(j - 2592000000L, this);
                if (objB2 != jm1Var) {
                    return jm1Var;
                }
                i5 = i3;
                f2aVar2 = f2aVar;
                long jLongValue2 = ((Number) objB2).longValue();
                this.i0 = f2aVar2;
                this.j0 = null;
                this.k0 = j67Var;
                this.l0 = list;
                this.m0 = dy6Var;
                this.n0 = i5;
                this.o0 = i4;
                this.p0 = jLongValue;
                this.q0 = jLongValue2;
                this.s0 = (byte) 5;
                objB3 = f2aVar2.b(0L, this);
                if (objB3 != jm1Var) {
                    return jm1Var;
                }
                list2 = list;
                i6 = i4;
                dy6Var2 = dy6Var;
                j2 = jLongValue;
                i7 = i5;
                j3 = jLongValue2;
                long jLongValue3 = ((Number) objB3).longValue();
                jm1Var2 = jm1Var;
                lt2 lt2VarR = t32.r(f2aVar2.a, new String[]{"play_event"}, new xu9((byte) 16));
                this.i0 = null;
                this.j0 = null;
                this.k0 = j67Var;
                this.l0 = list2;
                this.m0 = dy6Var2;
                this.n0 = i7;
                this.o0 = i6;
                this.p0 = j2;
                this.q0 = j3;
                this.r0 = jLongValue3;
                this.s0 = (byte) 6;
                objU = y12.U(lt2VarR, this);
                if (objU != jm1Var2) {
                    return jm1Var2;
                }
                j4 = j3;
                j5 = jLongValue3;
                long jIntValue = ((Number) objU).intValue();
                List<e67> list4 = j67Var.b;
                ArrayList arrayList3 = new ArrayList(j81.r0(list4, 10));
                for (e67 e67Var : list4) {
                    arrayList3.add(new by6(e67Var.a, e67Var.c, e67Var.d));
                }
                list2.getClass();
                dy6Var2.getClass();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : list2) {
                    cy6 cy6Var = (cy6) obj3;
                    String str4 = cy6Var.a;
                    str4.getClass();
                    if (dy6.b.d(str4) && cy6Var.f > 0) {
                        arrayList4.add(obj3);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                size = arrayList4.size();
                i8 = 0;
                while (i8 < size) {
                    Object obj4 = arrayList4.get(i8);
                    i8++;
                    if (hashSet.add(((cy6) obj4).a)) {
                        arrayList5.add(obj4);
                    }
                }
                List listK1 = i81.k1(arrayList5, new sg5((byte) 13));
                List<cy6> listM1 = i81.m1(listK1, 5);
                ArrayList arrayList6 = new ArrayList(j81.r0(listM1, 10));
                for (cy6 cy6Var2 : listM1) {
                    String str5 = cy6Var2.a;
                    String string = rp8.D0(cy6Var2.b).toString();
                    if (string.length() == 0) {
                        string = cy6Var2.a;
                    }
                    List list5 = listK1;
                    String strA0 = rp8.A0(200, string);
                    ArrayList arrayList7 = cy6Var2.c;
                    long j7 = j5;
                    ArrayList arrayList8 = new ArrayList(j81.r0(arrayList7, 10));
                    int size5 = arrayList7.size();
                    int i15 = 0;
                    while (i15 < size5) {
                        Object obj5 = arrayList7.get(i15);
                        i15++;
                        arrayList8.add(rp8.A0(100, rp8.n0(rp8.D0((String) ((g76) obj5).Y).toString(), " - Topic")));
                        size5 = size5;
                        arrayList7 = arrayList7;
                    }
                    ArrayList arrayList9 = new ArrayList();
                    int size6 = arrayList8.size();
                    int i16 = 0;
                    while (i16 < size6) {
                        Object obj6 = arrayList8.get(i16);
                        i16++;
                        if (((String) obj6).length() > 0) {
                            arrayList9.add(obj6);
                        }
                    }
                    List listM12 = i81.m1(arrayList9, 3);
                    String strA = cx6.a(cy6Var2.d);
                    Integer num = cy6Var2.e;
                    arrayList6.add(new sx6(str5, strA0, listM12, strA, (num == null || 1 > (iIntValue = num.intValue()) || iIntValue >= 86401) ? null : num));
                    listK1 = list5;
                    j5 = j7;
                }
                List list6 = listK1;
                long j8 = j5;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                HashMap map = new HashMap();
                it2 = list6.iterator();
                while (it2.hasNext()) {
                    cy6 cy6Var3 = (cy6) it2.next();
                    ArrayList arrayList10 = cy6Var3.c;
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = arrayList6;
                    int size7 = arrayList10.size();
                    Iterator it4 = it2;
                    int i17 = 0;
                    while (i17 < size7) {
                        int i18 = size7;
                        Object obj7 = arrayList10.get(i17);
                        int i19 = i17 + 1;
                        if (hashSet2.add((String) ((g76) obj7).X)) {
                            arrayList11.add(obj7);
                        }
                        size7 = i18;
                        i17 = i19;
                    }
                    int size8 = arrayList11.size();
                    int i20 = 0;
                    while (i20 < size8) {
                        Object obj8 = arrayList11.get(i20);
                        int i21 = i20 + 1;
                        g76 g76Var = (g76) obj8;
                        String str6 = (String) g76Var.X;
                        String str7 = (String) g76Var.Y;
                        Long l = (Long) linkedHashMap.get(str6);
                        long j9 = j2;
                        linkedHashMap.put(str6, Long.valueOf((l != null ? l.longValue() : 0L) + cy6Var3.f));
                        map.putIfAbsent(str6, str7);
                        i20 = i21;
                        j2 = j9;
                    }
                    it2 = it4;
                    arrayList6 = arrayList12;
                }
                ArrayList arrayList13 = arrayList6;
                long j10 = j2;
                int iG0 = r65.g0(j81.r0(arrayList3, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG0 >= 16 ? iG0 : 16);
                size2 = arrayList3.size();
                i9 = 0;
                while (i9 < size2) {
                    Object obj9 = arrayList3.get(i9);
                    i9++;
                    linkedHashMap2.put(((by6) obj9).a, obj9);
                }
                Set setEntrySet = linkedHashMap.entrySet();
                setEntrySet.getClass();
                List<Map.Entry> listK12 = i81.k1(setEntrySet, new sg5((byte) 14));
                ArrayList arrayList14 = new ArrayList();
                for (Map.Entry entry : listK12) {
                    entry.getClass();
                    Object key = entry.getKey();
                    key.getClass();
                    String str8 = (String) key;
                    by6 by6Var = (by6) linkedHashMap2.get(str8);
                    if (by6Var == null || (str = by6Var.b) == null) {
                        str = (String) map.get(str8);
                    } else {
                        if (rp8.e0(str)) {
                            str = null;
                        }
                        if (str == null) {
                        }
                    }
                    if (str == null) {
                        str = "";
                    }
                    String strA02 = rp8.A0(100, rp8.n0(rp8.D0(str).toString(), " - Topic"));
                    vw6 vw6Var = strA02.length() == 0 ? null : new vw6(strA02, cx6.a(by6Var != null ? by6Var.c : null));
                    if (vw6Var != null) {
                        arrayList14.add(vw6Var);
                    }
                }
                HashSet hashSet3 = new HashSet();
                ArrayList arrayList15 = new ArrayList();
                size3 = arrayList14.size();
                i10 = 0;
                while (i10 < size3) {
                    Object obj10 = arrayList14.get(i10);
                    i10++;
                    String lowerCase = ((vw6) obj10).a.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (hashSet3.add(lowerCase)) {
                        arrayList15.add(obj10);
                    }
                }
                List listM13 = i81.m1(arrayList15, 5);
                int iB = v62.B(i7, 0, 100000);
                return new gy6(iB, Math.max(v62.B(i6, 0, 100000), iB), dy6.b(j10), dy6.b(j4), dy6.b(j8), v62.C(jIntValue, 0L, 100000000L), arrayList13, listM13, 256);
            case 1:
                f2aVarG = this.i0;
                x32.R(obj);
                objX = obj;
                in8 in8Var22 = (in8) objX;
                this.i0 = f2aVarG;
                this.j0 = in8Var22;
                this.s0 = (byte) 2;
                px1 px1Var2 = w32.a;
                j = j6;
                jm1Var = jm1Var3;
                i = 10;
                objX0 = rr5.x0(mw1.Z, new i67(bqVar, j6 - 2592000000L, Long.MAX_VALUE, false, false, null), this);
                if (objX0 != jm1Var) {
                }
                break;
            case 2:
                in8Var = this.j0;
                f2a f2aVar3 = this.i0;
                x32.R(obj);
                objX0 = obj;
                f2aVar = f2aVar3;
                j = j6;
                jm1Var = jm1Var3;
                i = 10;
                j67 j67Var22 = (j67) objX0;
                List list32 = j67Var22.a;
                ArrayList arrayList16 = new ArrayList(j81.r0(list32, i));
                it = list32.iterator();
                while (it.hasNext()) {
                }
                dy6 dy6Var32 = dy6.a;
                if (in8Var == null) {
                }
                if (in8Var == null) {
                }
                this.i0 = f2aVar;
                this.j0 = null;
                this.k0 = j67Var22;
                this.l0 = arrayList16;
                this.m0 = dy6Var32;
                this.n0 = i13;
                this.o0 = i2;
                this.s0 = (byte) 3;
                objB = f2aVar.b(j - 604800000, this);
                if (objB != jm1Var) {
                }
                break;
            case 3:
                i2 = this.o0;
                i3 = this.n0;
                dy6 dy6Var4 = this.m0;
                List list7 = this.l0;
                j67 j67Var3 = this.k0;
                f2aVar = this.i0;
                x32.R(obj);
                j = j6;
                jm1Var = jm1Var3;
                list = list7;
                j67Var = j67Var3;
                objB = obj;
                dy6Var = dy6Var4;
                i4 = i2;
                jLongValue = ((Number) objB).longValue();
                this.i0 = f2aVar;
                this.j0 = null;
                this.k0 = j67Var;
                this.l0 = list;
                this.m0 = dy6Var;
                this.n0 = i3;
                this.o0 = i4;
                this.p0 = jLongValue;
                this.s0 = (byte) 4;
                objB2 = f2aVar.b(j - 2592000000L, this);
                if (objB2 != jm1Var) {
                }
                break;
            case 4:
                long j11 = this.p0;
                i4 = this.o0;
                i5 = this.n0;
                dy6Var = this.m0;
                list = this.l0;
                j67Var = this.k0;
                f2aVar = this.i0;
                x32.R(obj);
                jm1Var = jm1Var3;
                jLongValue = j11;
                objB2 = obj;
                f2aVar2 = f2aVar;
                long jLongValue22 = ((Number) objB2).longValue();
                this.i0 = f2aVar2;
                this.j0 = null;
                this.k0 = j67Var;
                this.l0 = list;
                this.m0 = dy6Var;
                this.n0 = i5;
                this.o0 = i4;
                this.p0 = jLongValue;
                this.q0 = jLongValue22;
                this.s0 = (byte) 5;
                objB3 = f2aVar2.b(0L, this);
                if (objB3 != jm1Var) {
                }
                break;
            case 5:
                j3 = this.q0;
                j2 = this.p0;
                int i22 = this.o0;
                int i23 = this.n0;
                dy6 dy6Var5 = this.m0;
                List list8 = this.l0;
                j67 j67Var4 = this.k0;
                f2aVar2 = this.i0;
                x32.R(obj);
                i6 = i22;
                dy6Var2 = dy6Var5;
                list2 = list8;
                objB3 = obj;
                jm1Var = jm1Var3;
                i7 = i23;
                j67Var = j67Var4;
                long jLongValue32 = ((Number) objB3).longValue();
                jm1Var2 = jm1Var;
                lt2 lt2VarR2 = t32.r(f2aVar2.a, new String[]{"play_event"}, new xu9((byte) 16));
                this.i0 = null;
                this.j0 = null;
                this.k0 = j67Var;
                this.l0 = list2;
                this.m0 = dy6Var2;
                this.n0 = i7;
                this.o0 = i6;
                this.p0 = j2;
                this.q0 = j3;
                this.r0 = jLongValue32;
                this.s0 = (byte) 6;
                objU = y12.U(lt2VarR2, this);
                if (objU != jm1Var2) {
                }
                break;
            case 6:
                j5 = this.r0;
                j4 = this.q0;
                j2 = this.p0;
                int i24 = this.o0;
                i7 = this.n0;
                dy6Var2 = this.m0;
                list2 = this.l0;
                j67 j67Var5 = this.k0;
                x32.R(obj);
                i6 = i24;
                j67Var = j67Var5;
                objU = obj;
                long jIntValue2 = ((Number) objU).intValue();
                List<e67> list42 = j67Var.b;
                ArrayList arrayList32 = new ArrayList(j81.r0(list42, 10));
                while (r0.hasNext()) {
                }
                list2.getClass();
                dy6Var2.getClass();
                ArrayList arrayList42 = new ArrayList();
                while (r1.hasNext()) {
                }
                HashSet hashSet4 = new HashSet();
                ArrayList arrayList52 = new ArrayList();
                size = arrayList42.size();
                i8 = 0;
                while (i8 < size) {
                }
                List listK13 = i81.k1(arrayList52, new sg5((byte) 13));
                List<cy6> listM14 = i81.m1(listK13, 5);
                ArrayList arrayList62 = new ArrayList(j81.r0(listM14, 10));
                while (r8.hasNext()) {
                }
                List list62 = listK13;
                long j82 = j5;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                HashMap map2 = new HashMap();
                it2 = list62.iterator();
                while (it2.hasNext()) {
                }
                ArrayList arrayList132 = arrayList62;
                long j102 = j2;
                int iG02 = r65.g0(j81.r0(arrayList32, 10));
                LinkedHashMap linkedHashMap22 = new LinkedHashMap(iG02 >= 16 ? iG02 : 16);
                size2 = arrayList32.size();
                i9 = 0;
                while (i9 < size2) {
                }
                Set setEntrySet2 = linkedHashMap3.entrySet();
                setEntrySet2.getClass();
                List<Map.Entry> listK122 = i81.k1(setEntrySet2, new sg5((byte) 14));
                ArrayList arrayList142 = new ArrayList();
                while (r0.hasNext()) {
                }
                HashSet hashSet32 = new HashSet();
                ArrayList arrayList152 = new ArrayList();
                size3 = arrayList142.size();
                i10 = 0;
                while (i10 < size3) {
                }
                List listM132 = i81.m1(arrayList152, 5);
                int iB2 = v62.B(i7, 0, 100000);
                return new gy6(iB2, Math.max(v62.B(i6, 0, 100000), iB2), dy6.b(j102), dy6.b(j4), dy6.b(j82), v62.C(jIntValue2, 0L, 100000000L), arrayList132, listM132, 256);
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
