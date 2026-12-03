package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d9 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public Object k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d9(Object obj, Object obj2, Serializable serializable, AbstractCollection abstractCollection, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.m0 = obj2;
        this.n0 = serializable;
        this.o0 = abstractCollection;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.o0;
        switch (b) {
            case 0:
                return new d9((bq) this.m0, (zq5) this.n0, (zq5) obj2, (ek1) obj).q(dj9Var);
            case 1:
                return new d9(obj2, (ArrayList) this.k0, (ek1) obj, (byte) 1).q(dj9Var);
            case 2:
                return new d9(obj2, (ArrayList) this.k0, (ek1) obj, (byte) 2).q(dj9Var);
            case 3:
                return new d9((ArrayList) this.k0, (AuvalysDatabase) this.m0, (ArrayList) this.n0, (ArrayList) obj2, (ek1) obj, (byte) 3).q(dj9Var);
            default:
                return new d9((tj6) this.k0, (String) this.m0, (ad7) this.n0, (HashSet) obj2, (ek1) obj, (byte) 4).q(dj9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x05f3, code lost:
    
        if (r0.w(r1, r2, r3, r13, r18) == r12) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0157, code lost:
    
        if (r2 == r12) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:360:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:375:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01af  */
    /* JADX WARN: Type inference failed for: r0v100, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v54, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x05f3 -> B:220:0x05f7). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Exception {
        aj0 aj0Var;
        nj6 nj6Var;
        Object objO0;
        Object objO02;
        Object objO03;
        Object objO04;
        int size;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object objO05;
        Object tg7Var;
        Object objO;
        Set set;
        Object objL;
        ArrayList arrayList3;
        int size2;
        int i2;
        dj9 dj9Var;
        List list;
        List list2;
        Iterator it;
        Object objO2;
        Set set2;
        Object objL2;
        ArrayList arrayList4;
        int size3;
        int i3;
        ArrayList arrayList5;
        ArrayList arrayList6;
        Iterator it2;
        Iterator it3;
        Iterator it4;
        Object objE;
        List list3;
        ArrayList arrayList7;
        int size4;
        int i4;
        long jCurrentTimeMillis;
        byte b = this.i0;
        dj9 dj9Var2 = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj2 = this.o0;
        byte b2 = 2;
        switch (b) {
            case 0:
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    aj0Var = ((bq) this.m0).f;
                    int iOrdinal = ((u5) ((zq5) this.n0).getValue()).ordinal();
                    if (iOrdinal == 0) {
                        nj6Var = null;
                        this.l0 = null;
                        this.j0 = (byte) 1;
                        objO0 = aj0Var.O0(be4.PLAYLISTS, this);
                        if (objO0 == jm1Var) {
                            return jm1Var;
                        }
                        ArrayList arrayList8 = ((d14) objO0).b;
                        ArrayList arrayList9 = new ArrayList();
                        size = arrayList8.size();
                        i = 0;
                        while (i < size) {
                        }
                        return arrayList9;
                    }
                    if (iOrdinal == 1) {
                        this.l0 = null;
                        this.j0 = (byte) 2;
                        objO02 = aj0Var.O0(be4.ALBUMS, this);
                        if (objO02 == jm1Var) {
                            return jm1Var;
                        }
                        return ((d14) objO02).b;
                    }
                    if (iOrdinal == 2) {
                        this.l0 = null;
                        this.j0 = (byte) 3;
                        objO03 = aj0Var.O0(be4.SUBSCRIPTIONS, this);
                        if (objO03 == jm1Var) {
                            return jm1Var;
                        }
                        return ((d14) objO03).b;
                    }
                    if (iOrdinal != 3) {
                        k91.d();
                        return null;
                    }
                    this.l0 = aj0Var;
                    this.j0 = (byte) 4;
                    objO04 = aj0Var.O0(be4.PODCASTS, this);
                    if (objO04 == jm1Var) {
                        return jm1Var;
                    }
                    arrayList = ((d14) objO04).b;
                    ((zq5) obj2).setValue(Integer.valueOf(arrayList.size()));
                    be4 be4Var = be4.PODCAST_CHANNELS;
                    this.l0 = null;
                    this.k0 = arrayList;
                    this.j0 = (byte) 5;
                    objO05 = aj0Var.O0(be4Var, this);
                    if (objO05 != jm1Var) {
                    }
                } else {
                    if (b3 == 1) {
                        x32.R(obj);
                        objO0 = obj;
                        nj6Var = null;
                        ArrayList arrayList82 = ((d14) objO0).b;
                        ArrayList arrayList92 = new ArrayList();
                        size = arrayList82.size();
                        i = 0;
                        while (i < size) {
                            Object obj3 = arrayList82.get(i);
                            i++;
                            sp5 sp5Var = (sp5) obj3;
                            nj6 nj6Var2 = sp5Var instanceof nj6 ? (nj6) sp5Var : nj6Var;
                            if (!tt3.o0(nj6Var2 != null ? nj6Var2.a : nj6Var, "SE")) {
                                arrayList92.add(obj3);
                            }
                        }
                        return arrayList92;
                    }
                    if (b3 == 2) {
                        x32.R(obj);
                        objO02 = obj;
                        return ((d14) objO02).b;
                    }
                    if (b3 == 3) {
                        x32.R(obj);
                        objO03 = obj;
                        return ((d14) objO03).b;
                    }
                    if (b3 == 4) {
                        aj0Var = (aj0) this.l0;
                        x32.R(obj);
                        objO04 = obj;
                        arrayList = ((d14) objO04).b;
                        ((zq5) obj2).setValue(Integer.valueOf(arrayList.size()));
                        try {
                            be4 be4Var2 = be4.PODCAST_CHANNELS;
                            this.l0 = null;
                            this.k0 = arrayList;
                            this.j0 = (byte) 5;
                            objO05 = aj0Var.O0(be4Var2, this);
                            if (objO05 != jm1Var) {
                                return jm1Var;
                            }
                            arrayList2 = arrayList;
                            tg7Var = ((d14) objO05).b;
                        } catch (Throwable th) {
                            th = th;
                            arrayList2 = arrayList;
                            tg7Var = new tg7(th);
                            if (tg7Var instanceof tg7) {
                            }
                            return i81.b1(arrayList2, (Iterable) tg7Var);
                        }
                    } else {
                        if (b3 != 5) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        arrayList2 = (ArrayList) this.k0;
                        try {
                            x32.R(obj);
                            objO05 = obj;
                            tg7Var = ((d14) objO05).b;
                        } catch (Throwable th2) {
                            th = th2;
                            tg7Var = new tg7(th);
                            if (tg7Var instanceof tg7) {
                            }
                            return i81.b1(arrayList2, (Iterable) tg7Var);
                        }
                    }
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = ge2.X;
                }
                return i81.b1(arrayList2, (Iterable) tg7Var);
            case 1:
                ArrayList arrayList10 = (ArrayList) this.k0;
                m10 m10Var = (m10) obj2;
                ka4 ka4Var = m10Var.b;
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    ArrayList arrayList11 = new ArrayList(j81.r0(arrayList10, 10));
                    int size5 = arrayList10.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj4 = arrayList10.get(i5);
                        i5++;
                        arrayList11.add(new Long(((ef6) obj4).c));
                    }
                    List listS1 = i81.s1(i81.w1(arrayList11));
                    this.j0 = (byte) 1;
                    objO = ka4Var.o(listS1, this);
                    if (objO != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        Set set3 = (Set) this.l0;
                        x32.R(obj);
                        set = set3;
                        objL = obj;
                        Set set4 = (Set) objL;
                        arrayList3 = new ArrayList();
                        size2 = arrayList10.size();
                        i2 = 0;
                        while (i2 < size2) {
                            Object obj5 = arrayList10.get(i2);
                            int i6 = i2 + 1;
                            ef6 ef6Var = (ef6) obj5;
                            String str = ef6Var.b;
                            dj9 dj9Var3 = dj9Var2;
                            long j = ef6Var.c;
                            ArrayList arrayList12 = arrayList10;
                            if (!set.contains(str + "@" + j)) {
                                if (!set4.contains(ef6Var.b + "@" + ((gk) m10Var.e.b).b(new Long(j)))) {
                                    arrayList3.add(obj5);
                                }
                            }
                            i2 = i6;
                            dj9Var2 = dj9Var3;
                            arrayList10 = arrayList12;
                        }
                        dj9Var = dj9Var2;
                        if (!arrayList3.isEmpty()) {
                            this.l0 = null;
                            this.m0 = arrayList3;
                            this.j0 = (byte) 3;
                            if (ka4Var.g(arrayList3, this) != jm1Var) {
                                list = arrayList3;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                while (r2.hasNext()) {
                                }
                                list2 = list;
                                it = linkedHashMap.entrySet().iterator();
                                if (!it.hasNext()) {
                                }
                            }
                            return jm1Var;
                        }
                        return dj9Var;
                    }
                    if (b4 != 3) {
                        if (b4 != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Iterator it5 = (Iterator) this.n0;
                        List list4 = (List) this.m0;
                        x32.R(obj);
                        it = it5;
                        ka4 ka4Var2 = ka4Var;
                        dj9Var = dj9Var2;
                        list2 = list4;
                        ka4Var = ka4Var2;
                        if (!it.hasNext()) {
                            m10Var.t = list2.size() + m10Var.t;
                            return dj9Var;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        String str2 = (String) entry.getKey();
                        List list5 = (List) entry.getValue();
                        int size6 = list5.size();
                        Iterator it6 = list5.iterator();
                        long j2 = 0;
                        while (it6.hasNext()) {
                            j2 += ((ef6) it6.next()).d;
                        }
                        Iterator it7 = list5.iterator();
                        if (!it7.hasNext()) {
                            ju1.p();
                            return null;
                        }
                        long j3 = ((ef6) it7.next()).c;
                        while (it7.hasNext()) {
                            Iterator it8 = it7;
                            String str3 = str2;
                            long j4 = ((ef6) it7.next()).c;
                            if (j3 < j4) {
                                j3 = j4;
                                it7 = it8;
                                str2 = str3;
                            } else {
                                str2 = str3;
                                it7 = it8;
                            }
                        }
                        this.l0 = null;
                        this.m0 = list2;
                        this.n0 = it;
                        this.j0 = (byte) 4;
                        ka4Var2 = ka4Var;
                        break;
                    } else {
                        list = (List) this.m0;
                        x32.R(obj);
                        dj9Var = dj9Var2;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Object obj6 : list) {
                            String str4 = ((ef6) obj6).b;
                            Object arrayList13 = linkedHashMap2.get(str4);
                            if (arrayList13 == null) {
                                arrayList13 = new ArrayList();
                                linkedHashMap2.put(str4, arrayList13);
                            }
                            ((List) arrayList13).add(obj6);
                        }
                        list2 = list;
                        it = linkedHashMap2.entrySet().iterator();
                        if (!it.hasNext()) {
                        }
                    }
                } else {
                    x32.R(obj);
                    objO = obj;
                }
                set = (Set) objO;
                ArrayList arrayList14 = new ArrayList(j81.r0(arrayList10, 10));
                int size7 = arrayList10.size();
                int i7 = 0;
                while (i7 < size7) {
                    Object obj7 = arrayList10.get(i7);
                    i7++;
                    arrayList14.add(((ef6) obj7).b);
                }
                List listS12 = i81.s1(i81.w1(arrayList14));
                this.l0 = set;
                this.j0 = (byte) 2;
                objL = ka4Var.l(listS12, this);
                if (objL != jm1Var) {
                    Set set42 = (Set) objL;
                    arrayList3 = new ArrayList();
                    size2 = arrayList10.size();
                    i2 = 0;
                    while (i2 < size2) {
                    }
                    dj9Var = dj9Var2;
                    if (!arrayList3.isEmpty()) {
                    }
                    return dj9Var;
                }
                return jm1Var;
            case 2:
                ArrayList arrayList15 = (ArrayList) this.k0;
                r61 r61Var = (r61) obj2;
                aj0 aj0Var2 = r61Var.a;
                byte b5 = this.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    ArrayList arrayList16 = new ArrayList(j81.r0(arrayList15, 10));
                    int size8 = arrayList15.size();
                    int i8 = 0;
                    while (i8 < size8) {
                        Object obj8 = arrayList15.get(i8);
                        i8++;
                        arrayList16.add(new Long(((ef6) obj8).c));
                    }
                    List listS13 = i81.s1(i81.w1(arrayList16));
                    this.j0 = (byte) 1;
                    objO2 = ((sj5) aj0Var2.Y).o(listS13, this);
                    if (objO2 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b5 != 1) {
                        if (b5 == 2) {
                            Set set5 = (Set) this.l0;
                            x32.R(obj);
                            set2 = set5;
                            objL2 = obj;
                            Set set6 = (Set) objL2;
                            arrayList4 = new ArrayList();
                            size3 = arrayList15.size();
                            i3 = 0;
                            while (i3 < size3) {
                                Object obj9 = arrayList15.get(i3);
                                int i9 = i3 + 1;
                                ef6 ef6Var2 = (ef6) obj9;
                                String str5 = ef6Var2.b;
                                int i10 = size3;
                                long j5 = ef6Var2.c;
                                if (!set2.contains(str5 + "@" + j5)) {
                                    if (!set6.contains(ef6Var2.b + "@" + ((h11) r61Var.b.b).b(new Long(j5)))) {
                                        arrayList4.add(obj9);
                                    }
                                }
                                size3 = i10;
                                i3 = i9;
                            }
                            if (!arrayList4.isEmpty()) {
                                this.l0 = null;
                                this.m0 = arrayList4;
                                this.j0 = (byte) 3;
                                if (((sj5) aj0Var2.Y).g(arrayList4, this) == jm1Var) {
                                    return jm1Var;
                                }
                                arrayList5 = arrayList4;
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                while (r2.hasNext()) {
                                }
                                arrayList6 = arrayList5;
                                it2 = linkedHashMap3.entrySet().iterator();
                                while (it2.hasNext()) {
                                }
                                r61Var.n = arrayList6.size() + r61Var.n;
                                arrayList4 = arrayList6;
                            }
                            return new Integer(arrayList4.size());
                        }
                        if (b5 == 3) {
                            ?? r0 = (List) this.m0;
                            x32.R(obj);
                            arrayList5 = r0;
                            LinkedHashMap linkedHashMap32 = new LinkedHashMap();
                            for (Object obj10 : arrayList5) {
                                String str6 = ((ef6) obj10).b;
                                Object arrayList17 = linkedHashMap32.get(str6);
                                if (arrayList17 == null) {
                                    arrayList17 = new ArrayList();
                                    linkedHashMap32.put(str6, arrayList17);
                                }
                                ((List) arrayList17).add(obj10);
                            }
                            arrayList6 = arrayList5;
                            it2 = linkedHashMap32.entrySet().iterator();
                            while (it2.hasNext()) {
                            }
                            r61Var.n = arrayList6.size() + r61Var.n;
                            arrayList4 = arrayList6;
                            return new Integer(arrayList4.size());
                        }
                        if (b5 != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Iterator it9 = (Iterator) this.n0;
                        ?? r1 = (List) this.m0;
                        x32.R(obj);
                        it2 = it9;
                        arrayList6 = r1;
                        while (it2.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it2.next();
                            String str7 = (String) entry2.getKey();
                            List list6 = (List) entry2.getValue();
                            int size9 = list6.size();
                            Iterator it10 = list6.iterator();
                            long j6 = 0;
                            while (it10.hasNext()) {
                                j6 += ((ef6) it10.next()).d;
                                str7 = str7;
                                list6 = list6;
                            }
                            String str8 = str7;
                            Iterator it11 = list6.iterator();
                            if (!it11.hasNext()) {
                                ju1.p();
                                return null;
                            }
                            long j7 = ((ef6) it11.next()).c;
                            while (it11.hasNext()) {
                                Iterator it12 = it11;
                                long j8 = ((ef6) it11.next()).c;
                                if (j7 < j8) {
                                    j7 = j8;
                                }
                                it11 = it12;
                            }
                            this.l0 = null;
                            this.m0 = arrayList6;
                            this.n0 = it2;
                            this.j0 = (byte) 4;
                            if (((sj5) aj0Var2.Y).w(str8, size9, j6, j7, this) == jm1Var) {
                                return jm1Var;
                            }
                        }
                        r61Var.n = arrayList6.size() + r61Var.n;
                        arrayList4 = arrayList6;
                        return new Integer(arrayList4.size());
                    }
                    x32.R(obj);
                    objO2 = obj;
                }
                set2 = (Set) objO2;
                ArrayList arrayList18 = new ArrayList(j81.r0(arrayList15, 10));
                int size10 = arrayList15.size();
                int i11 = 0;
                while (i11 < size10) {
                    Object obj11 = arrayList15.get(i11);
                    i11++;
                    arrayList18.add(((ef6) obj11).b);
                }
                List listS14 = i81.s1(i81.w1(arrayList18));
                this.l0 = set2;
                this.j0 = (byte) 2;
                objL2 = ((sj5) aj0Var2.Y).l(listS14, this);
                if (objL2 == jm1Var) {
                    return jm1Var;
                }
                Set set62 = (Set) objL2;
                arrayList4 = new ArrayList();
                size3 = arrayList15.size();
                i3 = 0;
                while (i3 < size3) {
                }
                if (!arrayList4.isEmpty()) {
                }
                return new Integer(arrayList4.size());
            case 3:
                ArrayList arrayList19 = (ArrayList) this.k0;
                AuvalysDatabase auvalysDatabase = (AuvalysDatabase) this.m0;
                byte b6 = this.j0;
                if (b6 == 0) {
                    x32.R(obj);
                    if (!arrayList19.isEmpty()) {
                        cc ccVarM = auvalysDatabase.m();
                        this.j0 = (byte) 1;
                        Object objV = sd0.V(this, new y(ccVarM, arrayList19, (byte) 13), ccVarM.a, false, true);
                        if (objV != jm1Var) {
                            objV = dj9Var2;
                            break;
                        }
                    }
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            it3 = (Iterator) this.l0;
                            x32.R(obj);
                            while (it3.hasNext()) {
                                List list7 = (List) it3.next();
                                cc ccVarM2 = auvalysDatabase.m();
                                this.l0 = it3;
                                this.j0 = (byte) 2;
                                ccVarM2.getClass();
                                StringBuilder sb = new StringBuilder();
                                sb.append("DELETE FROM album WHERE id IN (");
                                Object objV2 = sd0.V(this, new z5(fo0.q(list7, sb, ")"), list7, b2), ccVarM2.a, false, true);
                                if (objV2 != jm1Var) {
                                    objV2 = dj9Var2;
                                }
                                if (objV2 == jm1Var) {
                                    return jm1Var;
                                }
                            }
                            it4 = i81.C0((ArrayList) obj2, 500).iterator();
                            while (it4.hasNext()) {
                            }
                            return dj9Var2;
                        }
                        if (b6 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it4 = (Iterator) this.l0;
                        x32.R(obj);
                        while (it4.hasNext()) {
                            List list8 = (List) it4.next();
                            au auVarN = auvalysDatabase.n();
                            this.l0 = it4;
                            this.j0 = (byte) 3;
                            auVarN.getClass();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("DELETE FROM artist WHERE id IN (");
                            Object objV3 = sd0.V(this, new z5(fo0.q(list8, sb2, ")"), list8, (byte) 3), auVarN.a, false, true);
                            if (objV3 != jm1Var) {
                                objV3 = dj9Var2;
                            }
                            if (objV3 == jm1Var) {
                                return jm1Var;
                            }
                        }
                        return dj9Var2;
                    }
                    x32.R(obj);
                }
                it3 = i81.C0((ArrayList) this.n0, 500).iterator();
                while (it3.hasNext()) {
                }
                it4 = i81.C0((ArrayList) obj2, 500).iterator();
                while (it4.hasNext()) {
                }
                return dj9Var2;
            default:
                HashSet hashSet = (HashSet) obj2;
                String str9 = (String) this.m0;
                tj6 tj6Var = (tj6) this.k0;
                byte b7 = this.j0;
                if (b7 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    objE = tj6Var.e(str9, this);
                    if (objE != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b7 != 1) {
                    if (b7 != 2) {
                        if (b7 != 3) {
                            if (b7 == 4) {
                                x32.R(obj);
                                return dj9Var2;
                            }
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        jCurrentTimeMillis = System.currentTimeMillis();
                        this.l0 = null;
                        this.j0 = (byte) 4;
                        if (tj6Var.k(str9, jCurrentTimeMillis, this) != jm1Var) {
                            return dj9Var2;
                        }
                        return jm1Var;
                    }
                    list3 = (List) this.l0;
                    x32.R(obj);
                    ArrayList arrayList20 = new ArrayList();
                    for (Object obj12 : list3) {
                        if (!hashSet.contains(new Integer(((jm6) obj12).b))) {
                            arrayList20.add(obj12);
                        }
                    }
                    arrayList7 = new ArrayList(j81.r0(arrayList20, 10));
                    size4 = arrayList20.size();
                    i4 = 0;
                    int i12 = 0;
                    while (i4 < size4) {
                        Object obj13 = arrayList20.get(i4);
                        i4++;
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            r55.l0();
                            throw null;
                        }
                        arrayList7.add(jm6.a((jm6) obj13, i12));
                        i12 = i13;
                    }
                    this.l0 = null;
                    this.j0 = (byte) 3;
                    if (tj6Var.g(arrayList7, this) != jm1Var) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        this.l0 = null;
                        this.j0 = (byte) 4;
                        if (tj6Var.k(str9, jCurrentTimeMillis, this) != jm1Var) {
                        }
                    }
                    return jm1Var;
                }
                x32.R(obj);
                objE = obj;
                list3 = (List) objE;
                ad7 ad7Var = (ad7) this.n0;
                ArrayList arrayList21 = new ArrayList();
                for (Object obj14 : list3) {
                    if (hashSet.contains(new Integer(((jm6) obj14).b))) {
                        arrayList21.add(obj14);
                    }
                }
                ad7Var.X = arrayList21;
                this.l0 = list3;
                this.j0 = (byte) 2;
                if (tj6Var.b(str9, this) != jm1Var) {
                    ArrayList arrayList202 = new ArrayList();
                    while (r3.hasNext()) {
                    }
                    arrayList7 = new ArrayList(j81.r0(arrayList202, 10));
                    size4 = arrayList202.size();
                    i4 = 0;
                    int i122 = 0;
                    while (i4 < size4) {
                    }
                    this.l0 = null;
                    this.j0 = (byte) 3;
                    if (tj6Var.g(arrayList7, this) != jm1Var) {
                    }
                }
                return jm1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(bq bqVar, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(1, ek1Var);
        this.i0 = (byte) 0;
        this.m0 = bqVar;
        this.n0 = zq5Var;
        this.o0 = zq5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d9(Object obj, ArrayList arrayList, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.o0 = obj;
        this.k0 = arrayList;
    }
}
