package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i67 extends vt8 implements v13 {
    public f2a i0;
    public List j0;
    public HashSet k0;
    public ArrayList l0;
    public LinkedHashMap m0;
    public HashMap n0;
    public List o0;
    public Object p0;
    public HashMap q0;
    public Iterator r0;
    public byte s0;
    public final /* synthetic */ bq t0;
    public final /* synthetic */ long u0;
    public final /* synthetic */ long v0;
    public final /* synthetic */ boolean w0;
    public final /* synthetic */ boolean x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i67(bq bqVar, long j, long j2, boolean z, boolean z2, ek1 ek1Var) {
        super(2, ek1Var);
        this.t0 = bqVar;
        this.u0 = j;
        this.v0 = j2;
        this.w0 = z;
        this.x0 = z2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((i67) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new i67(this.t0, this.u0, this.v0, this.w0, this.x0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0391, code lost:
    
        if (r12 == r13) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0393, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006f, code lost:
    
        if (r1 == r13) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0231, code lost:
    
        if (r6 == r13) goto L121;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03ec A[PHI: r9
      0x03ec: PHI (r9v25 java.lang.String) = (r9v22 java.lang.String), (r9v35 java.lang.String) binds: [B:147:0x03fe, B:138:0x03e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x024d  */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x0391 -> B:122:0x0394). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0231 -> B:79:0x0235). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        f2a f2aVarG;
        Object objC;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        List list;
        HashMap map;
        Iterator it;
        f2a f2aVar;
        LinkedHashMap linkedHashMap;
        HashSet hashSet;
        f2a f2aVar2;
        List list2;
        Iterator it2;
        HashSet hashSet2;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap2;
        HashMap map2;
        List list3;
        f2a f2aVar3;
        String str;
        String str2;
        d67 d67Var;
        String str3;
        byte b = this.s0;
        boolean z3 = false;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            f2aVarG = this.t0.a().G();
            this.i0 = f2aVarG;
            this.s0 = (byte) 1;
            objC = f2aVarG.c(this.u0, this.v0, this);
        } else if (b == 1) {
            f2aVarG = this.i0;
            x32.R(obj);
            objC = obj;
        } else if (b == 2) {
            it = (Iterator) this.p0;
            map = this.n0;
            linkedHashMap = this.m0;
            arrayList = this.l0;
            hashSet = this.k0;
            list = this.j0;
            f2aVar = this.i0;
            x32.R(obj);
            Object objA = obj;
            z2 = false;
            for (bu buVar : (Iterable) objA) {
                map.put(buVar.a, buVar);
            }
            if (it.hasNext()) {
                Set setEntrySet = linkedHashMap.entrySet();
                setEntrySet.getClass();
                Set<Map.Entry> set = setEntrySet;
                ArrayList arrayList3 = new ArrayList(j81.r0(set, 10));
                for (Map.Entry entry : set) {
                    entry.getClass();
                    Object key = entry.getKey();
                    key.getClass();
                    String str4 = (String) key;
                    Object value = entry.getValue();
                    value.getClass();
                    h67 h67Var = (h67) value;
                    String str5 = h67Var.a;
                    bu buVar2 = str5 != null ? (bu) map.get(str5) : null;
                    String str6 = h67Var.a;
                    if (buVar2 == null || (str = buVar2.b) == null) {
                        str = h67Var.b;
                    } else {
                        if (rp8.e0(str)) {
                            str = null;
                        }
                        if (str == null) {
                        }
                    }
                    arrayList3.add(new e67(h67Var.c, h67Var.d, str4, str6, str, buVar2 != null ? buVar2.c : null));
                }
                List listK1 = i81.k1(arrayList3, new sg5((byte) 16));
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                Iterator it3 = arrayList.iterator();
                it3.getClass();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    next.getClass();
                    f67 f67Var = (f67) next;
                    String str7 = f67Var.e;
                    if (str7 != null) {
                        Object obj2 = linkedHashMap3.get(str7);
                        Object obj3 = obj2;
                        if (obj2 == null) {
                            hg9 hg9Var = new hg9(f67Var.a, new int[1], new long[1]);
                            linkedHashMap3.put(str7, hg9Var);
                            obj3 = hg9Var;
                        }
                        hg9 hg9Var2 = (hg9) obj3;
                        int[] iArr = (int[]) hg9Var2.Y;
                        iArr[z2 ? 1 : 0] = iArr[z2 ? 1 : 0] + f67Var.b;
                        long[] jArr = (long[]) hg9Var2.Z;
                        jArr[z2 ? 1 : 0] = jArr[z2 ? 1 : 0] + f67Var.c;
                    }
                }
                HashMap map3 = new HashMap();
                Set setKeySet = linkedHashMap3.keySet();
                setKeySet.getClass();
                ArrayList arrayList4 = arrayList;
                list2 = listK1;
                it2 = i81.C0(i81.s1(setKeySet), 400).iterator();
                hashSet2 = hashSet;
                arrayList2 = arrayList4;
                linkedHashMap2 = linkedHashMap3;
                map2 = map3;
                list3 = list;
                f2aVar3 = f2aVar;
                if (it2.hasNext()) {
                }
            } else {
                List list4 = (List) it.next();
                this.i0 = f2aVar;
                this.j0 = list;
                this.k0 = hashSet;
                this.l0 = arrayList;
                this.m0 = linkedHashMap;
                this.n0 = map;
                this.o0 = null;
                this.p0 = it;
                this.q0 = null;
                this.s0 = (byte) 2;
                objA = f2aVar.a(list4, this);
            }
        } else {
            if (b != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it2 = this.r0;
            map2 = this.q0;
            linkedHashMap2 = (LinkedHashMap) this.p0;
            list2 = this.o0;
            arrayList2 = this.l0;
            hashSet2 = this.k0;
            list3 = this.j0;
            f2aVar3 = this.i0;
            x32.R(obj);
            Object objV = obj;
            for (dc dcVar : (Iterable) objV) {
                map2.put(dcVar.a, dcVar);
            }
            z2 = false;
            if (it2.hasNext()) {
                ArrayList arrayList5 = new ArrayList();
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    String str8 = (String) entry2.getKey();
                    hg9 hg9Var3 = (hg9) entry2.getValue();
                    dc dcVar2 = (dc) map2.get(str8);
                    if (dcVar2 == null || (str2 = dcVar2.b) == null) {
                        str2 = ((xb8) hg9Var3.X).f;
                        if (str2 == null || rp8.e0(str2)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            d67Var = null;
                        } else {
                            String str9 = str2;
                            if (dcVar2 == null || (str3 = dcVar2.c) == null) {
                                str3 = ((xb8) hg9Var3.X).c;
                                String str10 = str3;
                                if (dcVar2 != null || (str = dcVar2.f) == null) {
                                    String str11 = ((xb8) hg9Var3.X).h;
                                }
                                d67Var = new d67(((int[]) hg9Var3.Y)[0], ((long[]) hg9Var3.Z)[0], str8, str9, str10, str11);
                            } else {
                                if (rp8.e0(str3)) {
                                    str3 = null;
                                }
                                if (str3 == null) {
                                }
                                String str102 = str3;
                                if (dcVar2 != null) {
                                    String str112 = ((xb8) hg9Var3.X).h;
                                    d67Var = new d67(((int[]) hg9Var3.Y)[0], ((long[]) hg9Var3.Z)[0], str8, str9, str102, str112);
                                }
                            }
                        }
                    } else {
                        if (rp8.e0(str2)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                        }
                    }
                    if (d67Var != null) {
                        arrayList5.add(d67Var);
                    }
                }
                List listK12 = i81.k1(arrayList5, new sg5((byte) 17));
                Iterator it4 = list3.iterator();
                long j = 0;
                while (it4.hasNext()) {
                    j += ((kd8) it4.next()).c;
                }
                return new j67(arrayList2, list2, listK12, j, list3.size(), hashSet2.size());
            }
            List list5 = (List) it2.next();
            this.i0 = f2aVar3;
            this.j0 = list3;
            this.k0 = hashSet2;
            this.l0 = arrayList2;
            this.m0 = null;
            this.n0 = null;
            this.o0 = list2;
            this.p0 = linkedHashMap2;
            this.q0 = map2;
            this.r0 = it2;
            this.s0 = (byte) 3;
            f2aVar3.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM album WHERE id IN (");
            objV = sd0.V(this, new z5(fo0.q(list5, sb, ")"), list5, (byte) 20), f2aVar3.a, true, z2);
        }
        List list6 = (List) objC;
        if (list6.isEmpty()) {
            return j67.g;
        }
        HashSet hashSet3 = new HashSet();
        arrayList = new ArrayList(list6.size());
        Iterator it5 = list6.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            z = this.x0;
            if (!zHasNext) {
                break;
            }
            kd8 kd8Var = (kd8) it5.next();
            xb8 xb8Var = kd8Var.a;
            String str12 = xb8Var.e;
            ?? W = f72.w(xb8Var);
            int size = W.size();
            for (?? r7 = z3; r7 < size; r7++) {
                hashSet3.add(((hg9) W.get(r7)).X);
            }
            if (!this.w0 || !xb8Var.j || (str12 != null && zp8.N(str12, "MPSP", z3))) {
                String str13 = (str12 == null || str12.length() <= 0 || zp8.N(str12, "local", z3) || zp8.N(str12, "MPSP", z3)) ? null : str12;
                if (z) {
                    ArrayList arrayList6 = new ArrayList();
                    int size2 = W.size();
                    ?? r8 = z3;
                    while (r8 < size2) {
                        Object obj4 = W.get(r8);
                        r8++;
                        if (((hg9) obj4).Y != null) {
                            arrayList6.add(obj4);
                        }
                    }
                    W = arrayList6;
                }
                xb8 xb8Var2 = kd8Var.a;
                int i = kd8Var.b;
                long j2 = kd8Var.c;
                ArrayList arrayList7 = new ArrayList(j81.r0(W, 10));
                int size3 = W.size();
                for (?? r15 = z3; r15 < size3; r15++) {
                    arrayList7.add((String) ((hg9) W.get(r15)).X);
                    z3 = z3;
                }
                arrayList.add(new f67(xb8Var2, i, j2, arrayList7, str13));
            }
        }
        z2 = z3;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        Iterator it6 = arrayList.iterator();
        it6.getClass();
        while (it6.hasNext()) {
            Object next2 = it6.next();
            next2.getClass();
            f67 f67Var2 = (f67) next2;
            ArrayList arrayListW = f72.w(f67Var2.a);
            int size4 = arrayListW.size();
            int i2 = z2 ? 1 : 0;
            while (i2 < size4) {
                Object obj5 = arrayListW.get(i2);
                i2++;
                hg9 hg9Var4 = (hg9) obj5;
                String str14 = (String) hg9Var4.X;
                String str15 = (String) hg9Var4.Y;
                String str16 = (String) hg9Var4.Z;
                if (!z || str15 != null) {
                    Object obj6 = linkedHashMap4.get(str14);
                    if (obj6 == null) {
                        f2aVar2 = f2aVarG;
                        h67 h67Var2 = new h67(str15, str16);
                        linkedHashMap4.put(str14, h67Var2);
                        obj6 = h67Var2;
                    } else {
                        f2aVar2 = f2aVarG;
                    }
                    h67 h67Var3 = (h67) obj6;
                    h67Var3.c += f67Var2.b;
                    h67Var3.d += f67Var2.c;
                    f2aVarG = f2aVar2;
                    list6 = list6;
                    hashSet3 = hashSet3;
                }
            }
        }
        f2a f2aVar4 = f2aVarG;
        list = list6;
        HashSet hashSet4 = hashSet3;
        HashMap map4 = new HashMap();
        Collection collectionValues = linkedHashMap4.values();
        collectionValues.getClass();
        ArrayList arrayList8 = new ArrayList();
        Iterator it7 = collectionValues.iterator();
        while (it7.hasNext()) {
            String str17 = ((h67) it7.next()).a;
            if (str17 != null) {
                arrayList8.add(str17);
            }
        }
        map = map4;
        it = i81.C0(arrayList8, 400).iterator();
        f2aVar = f2aVar4;
        linkedHashMap = linkedHashMap4;
        hashSet = hashSet4;
        if (it.hasNext()) {
        }
    }
}
