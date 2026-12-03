package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bd3 {
    public static final bd3 a = new bd3();
    public static final Set b = rt.i1(new String[]{"youtube music", "youtube", "playlist"});

    public static ArrayList b(List list) {
        HashMap map = new HashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g76 g76Var = (g76) it.next();
            xb8 xb8Var = (xb8) g76Var.X;
            long jLongValue = ((Number) g76Var.Y).longValue();
            if (!xk1.c(xb8Var.a)) {
                ArrayList arrayListA = xk1.a(xb8Var);
                int size = arrayListA.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListA.get(i);
                    i++;
                    fv fvVar = (fv) obj;
                    String str = fvVar.b;
                    if (str != null && zp8.N(str, "UC", false)) {
                        map.putIfAbsent(str, fvVar.a);
                        Long l = (Long) linkedHashMap.get(str);
                        linkedHashMap.put(str, Long.valueOf((l != null ? l.longValue() : 0L) + jLongValue));
                    }
                }
            }
        }
        Set setEntrySet = linkedHashMap.entrySet();
        setEntrySet.getClass();
        List<Map.Entry> listK1 = i81.k1(setEntrySet, new d12((byte) 3));
        ArrayList arrayList = new ArrayList(j81.r0(listK1, 10));
        for (Map.Entry entry : listK1) {
            String str2 = (String) map.get(entry.getKey());
            if (str2 == null) {
                str2 = "";
            }
            fv fvVar2 = new fv(str2, (String) entry.getKey());
            Object value = entry.getValue();
            value.getClass();
            ((Number) value).longValue();
            arrayList.add(new ic3(fvVar2));
        }
        return arrayList;
    }

    public static boolean c(nj6 nj6Var, List list) {
        String str;
        String string;
        boolean z = nj6Var.f;
        String str2 = nj6Var.a;
        if (!z && str2.length() != 0) {
            String strM0 = rp8.m0(str2, "VL");
            if (!zp8.N(strM0, "RD", false) && !zp8.N(strM0, "OLAK", false)) {
                fv fvVar = nj6Var.c;
                if (fvVar == null || (str = fvVar.a) == null || (string = rp8.D0(str).toString()) == null) {
                    return true;
                }
                String lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (!b.contains(lowerCase)) {
                    if (list.isEmpty()) {
                        return true;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String lowerCase2 = rp8.D0((String) it.next()).toString().toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (lowerCase2.equals(lowerCase)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static ArrayList k(bq bqVar, ArrayList arrayList) {
        String lowerCase;
        String str;
        String string;
        bqVar.getClass();
        Context context = bqVar.a;
        List listZ = r55.Z(Integer.valueOf(R.string.home_your_shows), Integer.valueOf(R.string.home_episodes_later), Integer.valueOf(R.string.home_podcast_channels));
        ArrayList arrayList2 = new ArrayList(j81.r0(listZ, 10));
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            String string2 = context.getString(((Number) it.next()).intValue());
            string2.getClass();
            String lowerCase2 = rp8.D0(string2).toString().toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            arrayList2.add(lowerCase2);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m38 m38Var = (m38) obj;
            kj4 kj4Var = m38Var.c;
            String str2 = m38Var.a;
            if (str2 == null || (string = rp8.D0(str2).toString()) == null) {
                lowerCase = "";
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            if (!arrayList2.contains(lowerCase) && (kj4Var == null || (str = kj4Var.a) == null || !zp8.N(str, "FEmusic_library_non_music_audio", false))) {
                if (!tt3.o0(kj4Var != null ? kj4Var.a : null, "VLSE")) {
                    if (!tt3.o0(kj4Var != null ? kj4Var.c : null, "SE")) {
                        arrayList3.add(obj);
                    }
                }
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable a(aj0 aj0Var, fk1 fk1Var) throws v4a {
        mc3 mc3Var;
        if (fk1Var instanceof mc3) {
            mc3Var = (mc3) fk1Var;
            int i = mc3Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                mc3Var.j0 = i - Integer.MIN_VALUE;
            } else {
                mc3Var = new mc3(this, fk1Var);
            }
        }
        Object objO0 = mc3Var.h0;
        int i2 = mc3Var.j0;
        if (i2 == 0) {
            x32.R(objO0);
            mc3Var.j0 = 1;
            objO0 = aj0Var.O0(be4.PLAYLISTS, mc3Var);
            jm1 jm1Var = jm1.X;
            if (objO0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objO0);
        }
        ArrayList arrayList = ((d14) objO0).b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (obj instanceof nj6) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            nj6 nj6Var = (nj6) obj2;
            boolean z = nj6Var.f;
            String str = nj6Var.a;
            if (!z && str.length() > 0 && !rp8.m0(str, "VL").equals("SE")) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            if (hashSet.add(((nj6) obj3).a)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bq bqVar, long j, fk1 fk1Var) {
        nc3 nc3Var;
        if (fk1Var instanceof nc3) {
            nc3Var = (nc3) fk1Var;
            int i = nc3Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                nc3Var.m0 = i - Integer.MIN_VALUE;
            } else {
                nc3Var = new nc3(this, fk1Var);
            }
        }
        Object objV = nc3Var.k0;
        int i2 = nc3Var.m0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objV);
            id3 id3VarD = bqVar.a().D();
            nc3Var.h0 = this;
            nc3Var.i0 = bqVar;
            nc3Var.j0 = j;
            nc3Var.m0 = 1;
            objV = sd0.V(nc3Var, new y5(j - 2592000000L, (byte) 9), id3VarD.a, true, false);
            if (objV != jm1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objV);
                return objV;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = nc3Var.j0;
        bqVar = nc3Var.i0;
        this = nc3Var.h0;
        x32.R(objV);
        Iterable iterable = (Iterable) objV;
        ArrayList arrayList = new ArrayList(j81.r0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((id8) it.next()).a);
        }
        nc3Var.h0 = null;
        nc3Var.i0 = null;
        nc3Var.j0 = j;
        nc3Var.m0 = 2;
        Serializable serializableH = this.h(bqVar, arrayList, nc3Var);
        return serializableH == jm1Var ? jm1Var : serializableH;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|(2:4|(1:6)(1:8))(0)|7|9|88|(1:(1:(1:(12:14|59|(1:61)|62|(2:65|63)|97|66|67|(4:69|(1:81)(3:71|(1:75)|(3:77|(1:79)|80)(0))|(3:99|83|102)(1:101)|100)|98|84|85)(2:15|16))(9:17|90|18|19|94|37|(1:47)|48|(6:50|67|(0)|98|84|85)(5:51|(2:54|52)|103|55|(1:104)(12:58|59|(0)|62|(1:63)|97|66|67|(0)|98|84|85))))(1:22))(2:23|(2:25|57)(1:26))|27|(2:30|28)|95|31|32|92|33|(1:105)(6:36|94|37|(0)|48|(0)(0))|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fa, code lost:
    
        r8 = r5;
        r20 = r1;
        r1 = r3;
        r3 = r6;
        r7 = r9;
        r5 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0103, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0104, code lost:
    
        r11 = r10;
        r10 = r9;
        r9 = r3;
        r3 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01bb A[LOOP:0: B:63:0x01b5->B:65:0x01bb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable e(bq bqVar, long j, fk1 fk1Var) {
        pc3 pc3Var;
        bd3 bd3Var;
        long j2;
        Object obj;
        long j3;
        bq bqVar2;
        jm1 jm1Var;
        pc3 pc3Var2;
        bq bqVar3;
        List list;
        long j4;
        List list2;
        long j5;
        Object obj2;
        List list3;
        List listM1;
        ArrayList arrayListB;
        bu buVar;
        List list4;
        ArrayList arrayList;
        Object obj3;
        List list5;
        Map map;
        int size;
        int i;
        Object ytVar;
        int iG0;
        if (fk1Var instanceof pc3) {
            pc3Var = (pc3) fk1Var;
            int i2 = pc3Var.q0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pc3Var.q0 = i2 - Integer.MIN_VALUE;
                bd3Var = this;
            } else {
                bd3Var = this;
                pc3Var = new pc3(bd3Var, fk1Var);
            }
        }
        pc3 pc3Var3 = pc3Var;
        Object obj4 = pc3Var3.o0;
        int i3 = pc3Var3.q0;
        jm1 jm1Var2 = jm1.X;
        try {
            if (i3 == 0) {
                x32.R(obj4);
                j2 = j - 1209600000;
                pc3Var3.h0 = bqVar;
                pc3Var3.m0 = j;
                pc3Var3.n0 = j2;
                pc3Var3.q0 = 1;
                Object objJ = bd3Var.j(bqVar, j2, 300, pc3Var3);
                if (objJ == jm1Var2) {
                    return jm1Var2;
                }
                obj = objJ;
                j3 = j;
                bqVar2 = bqVar;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        arrayList = pc3Var3.l0;
                        list4 = pc3Var3.k0;
                        list5 = pc3Var3.j0;
                        x32.R(obj4);
                        buVar = null;
                        obj3 = obj4;
                        Iterable iterable = (Iterable) obj3;
                        iG0 = r65.g0(j81.r0(iterable, 10));
                        if (iG0 < 16) {
                            iG0 = 16;
                        }
                        Map linkedHashMap = new LinkedHashMap(iG0);
                        for (Object obj5 : iterable) {
                            linkedHashMap.put(((bu) obj5).a, obj5);
                        }
                        arrayListB = arrayList;
                        listM1 = list4;
                        list = list5;
                        map = linkedHashMap;
                        ArrayList arrayList2 = new ArrayList();
                        size = arrayListB.size();
                        i = 0;
                        while (i < size) {
                            Object obj6 = arrayListB.get(i);
                            i++;
                            ic3 ic3Var = (ic3) obj6;
                            bu buVar2 = (bu) map.get(ic3Var.a.b);
                            if (buVar2 == null) {
                                ytVar = buVar;
                            } else {
                                String str = buVar2.c;
                                if (str == null || rp8.e0(str)) {
                                    buVar2 = buVar;
                                }
                                if (buVar2 != null) {
                                    yt ytVarG = xk1.g(buVar2);
                                    String str2 = buVar2.b;
                                    if (rp8.e0(str2)) {
                                        str2 = ic3Var.a.a;
                                    }
                                    String str3 = str2;
                                    String str4 = ytVarG.a;
                                    List list6 = ytVarG.c;
                                    String str5 = ytVarG.d;
                                    boolean z = ytVarG.e;
                                    str4.getClass();
                                    str3.getClass();
                                    list6.getClass();
                                    ytVar = new yt(str4, str3, list6, str5, z);
                                }
                            }
                            if (ytVar != null) {
                                arrayList2.add(ytVar);
                            }
                        }
                        List listV1 = i81.v1(i81.m1(arrayList2, 6));
                        Collections.shuffle(listV1);
                        List listM12 = i81.m1(listV1, 5);
                        ArrayList arrayList3 = new ArrayList(listM12.size() + listM1.size() + list.size());
                        arrayList3.addAll(list);
                        arrayList3.addAll(listM1);
                        arrayList3.addAll(listM12);
                        Collections.shuffle(arrayList3);
                        return arrayList3;
                    }
                    j4 = pc3Var3.n0;
                    j5 = pc3Var3.m0;
                    list = pc3Var3.j0;
                    list2 = pc3Var3.i0;
                    bqVar3 = pc3Var3.h0;
                    try {
                        x32.R(obj4);
                        jm1Var = jm1Var2;
                        pc3Var2 = pc3Var3;
                        obj2 = obj4;
                    } catch (Exception e) {
                        e = e;
                        jm1Var = jm1Var2;
                        pc3Var2 = pc3Var3;
                        fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                        list3 = null;
                        if (list3 == null) {
                        }
                        List listV12 = i81.v1(i81.m1(i81.F0(list3, 2), 8));
                        Collections.shuffle(listV12);
                        listM1 = i81.m1(listV12, 5);
                        arrayListB = b(list2);
                        if (arrayListB.isEmpty()) {
                        }
                    }
                    try {
                        list3 = (List) obj2;
                    } catch (Exception e2) {
                        e = e2;
                        fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                        list3 = null;
                        if (list3 == null) {
                        }
                        List listV122 = i81.v1(i81.m1(i81.F0(list3, 2), 8));
                        Collections.shuffle(listV122);
                        listM1 = i81.m1(listV122, 5);
                        arrayListB = b(list2);
                        if (arrayListB.isEmpty()) {
                        }
                    }
                    if (list3 == null) {
                        list3 = ge2.X;
                    }
                    List listV1222 = i81.v1(i81.m1(i81.F0(list3, 2), 8));
                    Collections.shuffle(listV1222);
                    listM1 = i81.m1(listV1222, 5);
                    arrayListB = b(list2);
                    if (arrayListB.isEmpty()) {
                        map = he2.X;
                        buVar = null;
                        ArrayList arrayList22 = new ArrayList();
                        size = arrayListB.size();
                        i = 0;
                        while (i < size) {
                        }
                        List listV13 = i81.v1(i81.m1(arrayList22, 6));
                        Collections.shuffle(listV13);
                        List listM122 = i81.m1(listV13, 5);
                        ArrayList arrayList32 = new ArrayList(listM122.size() + listM1.size() + list.size());
                        arrayList32.addAll(list);
                        arrayList32.addAll(listM1);
                        arrayList32.addAll(listM122);
                        Collections.shuffle(arrayList32);
                        return arrayList32;
                    }
                    id3 id3VarD = bqVar3.a().D();
                    List listM13 = i81.m1(arrayListB, 60);
                    ArrayList arrayList4 = new ArrayList(j81.r0(listM13, 10));
                    Iterator it = listM13.iterator();
                    while (it.hasNext()) {
                        String str6 = ((ic3) it.next()).a.b;
                        str6.getClass();
                        arrayList4.add(str6);
                    }
                    buVar = null;
                    pc3Var2.h0 = null;
                    pc3Var2.i0 = null;
                    pc3Var2.j0 = list;
                    pc3Var2.k0 = listM1;
                    pc3Var2.l0 = arrayListB;
                    pc3Var2.m0 = j5;
                    pc3Var2.n0 = j4;
                    pc3Var2.q0 = 3;
                    Object objA = id3VarD.a(arrayList4, pc3Var2);
                    if (objA == jm1Var) {
                        return jm1Var;
                    }
                    List list7 = list;
                    list4 = listM1;
                    arrayList = arrayListB;
                    obj3 = objA;
                    list5 = list7;
                    Iterable iterable2 = (Iterable) obj3;
                    iG0 = r65.g0(j81.r0(iterable2, 10));
                    if (iG0 < 16) {
                    }
                    Map linkedHashMap2 = new LinkedHashMap(iG0);
                    while (r2.hasNext()) {
                    }
                    arrayListB = arrayList;
                    listM1 = list4;
                    list = list5;
                    map = linkedHashMap2;
                    ArrayList arrayList222 = new ArrayList();
                    size = arrayListB.size();
                    i = 0;
                    while (i < size) {
                    }
                    List listV132 = i81.v1(i81.m1(arrayList222, 6));
                    Collections.shuffle(listV132);
                    List listM1222 = i81.m1(listV132, 5);
                    ArrayList arrayList322 = new ArrayList(listM1222.size() + listM1.size() + list.size());
                    arrayList322.addAll(list);
                    arrayList322.addAll(listM1);
                    arrayList322.addAll(listM1222);
                    Collections.shuffle(arrayList322);
                    return arrayList322;
                }
                long j6 = pc3Var3.n0;
                long j7 = pc3Var3.m0;
                bqVar2 = pc3Var3.h0;
                x32.R(obj4);
                j2 = j6;
                obj = obj4;
                j3 = j7;
            }
            List list8 = (List) obj;
            List listV14 = i81.v1(i81.m1(i81.F0(list8, 5), 15));
            Collections.shuffle(listV14);
            List listM14 = i81.m1(listV14, 10);
            ArrayList arrayList5 = new ArrayList(j81.r0(listM14, 10));
            Iterator it2 = listM14.iterator();
            while (it2.hasNext()) {
                arrayList5.add(xk1.k((xb8) ((g76) it2.next()).X));
            }
            bd3 bd3Var2 = a;
            pc3Var3.h0 = bqVar2;
            pc3Var3.i0 = list8;
            pc3Var3.j0 = arrayList5;
            pc3Var3.m0 = j3;
            pc3Var3.n0 = j2;
            pc3Var3.q0 = 2;
            jm1Var = jm1Var2;
            pc3Var2 = pc3Var3;
            List list9 = list8;
            ArrayList arrayList6 = arrayList5;
            Object objG = bd3Var2.g(bqVar2, j2, 10, list9, pc3Var2);
            if (objG == jm1Var) {
                return jm1Var;
            }
            bqVar3 = bqVar2;
            long j8 = j3;
            obj2 = objG;
            list = arrayList6;
            j4 = j2;
            list2 = list9;
            j5 = j8;
            list3 = (List) obj2;
            if (list3 == null) {
            }
            List listV12222 = i81.v1(i81.m1(i81.F0(list3, 2), 8));
            Collections.shuffle(listV12222);
            listM1 = i81.m1(listV12222, 5);
            arrayListB = b(list2);
            if (arrayListB.isEmpty()) {
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x03d2, code lost:
    
        if (r0 == r12) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a1, code lost:
    
        if (r0 != r12) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0376 A[LOOP:2: B:98:0x0370->B:100:0x0376, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03b7 A[PHI: r2 r4 r7
      0x03b7: PHI (r2v28 java.util.LinkedHashSet) = (r2v24 java.util.LinkedHashSet), (r2v30 java.util.LinkedHashSet) binds: [B:101:0x0382, B:106:0x03ab] A[DONT_GENERATE, DONT_INLINE]
      0x03b7: PHI (r4v36 long) = (r4v33 long), (r4v37 long) binds: [B:101:0x0382, B:106:0x03ab] A[DONT_GENERATE, DONT_INLINE]
      0x03b7: PHI (r7v12 bq) = (r7v10 bq), (r7v13 bq) binds: [B:101:0x0382, B:106:0x03ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0267 A[LOOP:3: B:71:0x0261->B:73:0x0267, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0344 A[LOOP:1: B:91:0x033e->B:93:0x0344, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0356  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable f(bq bqVar, long j, List list, fk1 fk1Var) {
        wc3 wc3Var;
        id3 id3VarD;
        a57 a57Var;
        List list2;
        a57 a57Var2;
        long j2;
        bq bqVar2;
        Iterator it;
        Object next;
        Collection linkedHashSet;
        List list3;
        String str;
        bq bqVar3;
        id3 id3Var;
        long j3;
        Collection collection;
        Collection collection2;
        Iterator it2;
        int size;
        int i;
        Collection collection3;
        String str2;
        List list4;
        bq bqVar4;
        id3 id3Var2;
        long j4;
        LinkedHashSet linkedHashSet2;
        String str3;
        long j5;
        LinkedHashSet linkedHashSet3;
        bq bqVar5;
        Iterator it3;
        LinkedHashSet linkedHashSet4;
        Iterator it4;
        bd3 bd3Var = this;
        if (fk1Var instanceof wc3) {
            wc3Var = (wc3) fk1Var;
            int i2 = wc3Var.s0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wc3Var.s0 = i2 - Integer.MIN_VALUE;
            } else {
                wc3Var = new wc3(bd3Var, fk1Var);
            }
        }
        Object objB = wc3Var.q0;
        int i3 = wc3Var.s0;
        byte b2 = 5;
        jm1 jm1Var = jm1.X;
        switch (i3) {
            case 0:
                x32.R(objB);
                id3VarD = bqVar.a().D();
                try {
                    a57Var = (a57) bqVar.e.T0(ij1.j);
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    fo0.B("home: ", e2.getClass().getSimpleName(), ": ", e2.getMessage(), "Auvalys");
                    a57Var = null;
                }
                if (a57Var == null) {
                    a57Var = a57.X;
                }
                wc3Var.h0 = bqVar;
                wc3Var.i0 = list;
                wc3Var.j0 = id3VarD;
                wc3Var.k0 = a57Var;
                wc3Var.p0 = j;
                wc3Var.s0 = 1;
                Object objB2 = id3VarD.b(10, wc3Var);
                if (objB2 != jm1Var) {
                    list2 = list;
                    a57Var2 = a57Var;
                    objB = objB2;
                    j2 = j;
                    bqVar2 = bqVar;
                    it = ((Iterable) objB).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = null;
                        } else {
                            next = it.next();
                            if (!xk1.c((String) next)) {
                            }
                        }
                    }
                    String str4 = (String) next;
                    if (a57Var2 == a57.Y) {
                        linkedHashSet = new LinkedHashSet();
                        wc3Var.h0 = bqVar2;
                        wc3Var.i0 = list2;
                        wc3Var.j0 = id3VarD;
                        wc3Var.k0 = null;
                        wc3Var.l0 = str4;
                        wc3Var.m0 = linkedHashSet;
                        wc3Var.n0 = linkedHashSet;
                        wc3Var.p0 = j2;
                        wc3Var.s0 = 4;
                        objB = id3VarD.b(15, wc3Var);
                        if (objB != jm1Var) {
                            list3 = list2;
                            str = str4;
                            bqVar3 = bqVar2;
                            id3Var = id3VarD;
                            j3 = j2;
                            collection = linkedHashSet;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : (Iterable) objB) {
                                if (!xk1.c((String) obj)) {
                                    arrayList.add(obj);
                                }
                            }
                            n81.v0(collection, i81.m1(arrayList, 5));
                            wc3Var.h0 = bqVar3;
                            wc3Var.i0 = list3;
                            wc3Var.j0 = id3Var;
                            wc3Var.k0 = null;
                            wc3Var.l0 = str;
                            wc3Var.m0 = linkedHashSet;
                            wc3Var.n0 = linkedHashSet;
                            wc3Var.p0 = j3;
                            wc3Var.s0 = 5;
                            objB = id3Var.c(j3 - 604800000, 20, wc3Var);
                            if (objB != jm1Var) {
                                collection2 = linkedHashSet;
                                Iterable iterable = (Iterable) objB;
                                ArrayList arrayList2 = new ArrayList(j81.r0(iterable, 10));
                                it2 = iterable.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(((ld8) it2.next()).a);
                                }
                                ArrayList arrayList3 = new ArrayList();
                                size = arrayList2.size();
                                i = 0;
                                while (i < size) {
                                    Object obj2 = arrayList2.get(i);
                                    i++;
                                    if (!xk1.c((String) obj2)) {
                                        arrayList3.add(obj2);
                                    }
                                    b2 = 5;
                                }
                                n81.v0(collection2, i81.m1(arrayList3, b2));
                                wc3Var.h0 = bqVar3;
                                wc3Var.i0 = list3;
                                wc3Var.j0 = id3Var;
                                wc3Var.k0 = null;
                                wc3Var.l0 = str;
                                wc3Var.m0 = linkedHashSet;
                                wc3Var.n0 = linkedHashSet;
                                wc3Var.p0 = j3;
                                wc3Var.s0 = 6;
                                objB = sd0.V(wc3Var, new sc3((byte) 7), id3Var.a, true, false);
                                if (objB != jm1Var) {
                                    collection3 = linkedHashSet;
                                    long j6 = j3;
                                    str2 = str;
                                    list4 = list3;
                                    bqVar4 = bqVar3;
                                    id3Var2 = id3Var;
                                    j4 = j6;
                                    n81.v0(linkedHashSet, (Iterable) objB);
                                    linkedHashSet2 = new LinkedHashSet();
                                    if (collection3.isEmpty()) {
                                        List listS1 = i81.s1(collection3);
                                        wc3Var.h0 = bqVar4;
                                        wc3Var.i0 = list4;
                                        wc3Var.j0 = id3Var2;
                                        wc3Var.k0 = null;
                                        wc3Var.l0 = str2;
                                        wc3Var.m0 = null;
                                        wc3Var.n0 = linkedHashSet2;
                                        wc3Var.o0 = linkedHashSet2;
                                        wc3Var.p0 = j4;
                                        wc3Var.s0 = 7;
                                        id3Var2.getClass();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("SELECT relatedId, COUNT(*) AS n FROM related_song WHERE songId IN (");
                                        int size2 = listS1.size();
                                        op8.c(size2, sb);
                                        sb.append(") GROUP BY relatedId ORDER BY n DESC LIMIT ");
                                        sb.append("?");
                                        objB = sd0.V(wc3Var, new yl2(size2, sb.toString(), listS1), id3Var2.a, true, false);
                                        if (objB != jm1Var) {
                                            str3 = str2;
                                            j5 = j4;
                                            linkedHashSet3 = linkedHashSet2;
                                            Iterable iterable2 = (Iterable) objB;
                                            ArrayList arrayList4 = new ArrayList(j81.r0(iterable2, 10));
                                            it4 = iterable2.iterator();
                                            while (it4.hasNext()) {
                                                arrayList4.add(((td7) it4.next()).a);
                                            }
                                            n81.v0(linkedHashSet2, arrayList4);
                                            linkedHashSet2 = linkedHashSet3;
                                            bqVar5 = bqVar4;
                                            list4.getClass();
                                            List listV1 = i81.v1(list4);
                                            Collections.shuffle(listV1);
                                            it3 = i81.m1(listV1, 8).iterator();
                                            while (it3.hasNext()) {
                                                linkedHashSet2.add(((xb8) it3.next()).a);
                                            }
                                            if (str3 != null) {
                                                wc3Var.h0 = bqVar5;
                                                wc3Var.i0 = null;
                                                wc3Var.j0 = null;
                                                wc3Var.k0 = null;
                                                wc3Var.l0 = null;
                                                wc3Var.m0 = null;
                                                wc3Var.n0 = linkedHashSet2;
                                                wc3Var.o0 = linkedHashSet2;
                                                wc3Var.p0 = j5;
                                                wc3Var.s0 = 8;
                                                objB = sd0.V(wc3Var, new k52(str3, (byte) 5), id3Var2.a, true, false);
                                                if (objB != jm1Var) {
                                                    linkedHashSet4 = linkedHashSet2;
                                                    n81.v0(linkedHashSet2, i81.m1((Iterable) objB, 10));
                                                    linkedHashSet2 = linkedHashSet4;
                                                    wc3Var.h0 = null;
                                                    wc3Var.i0 = null;
                                                    wc3Var.j0 = null;
                                                    wc3Var.k0 = null;
                                                    wc3Var.l0 = null;
                                                    wc3Var.m0 = null;
                                                    wc3Var.n0 = null;
                                                    wc3Var.o0 = null;
                                                    wc3Var.p0 = j5;
                                                    wc3Var.s0 = 9;
                                                    objB = bd3Var.h(bqVar5, linkedHashSet2, wc3Var);
                                                    break;
                                                }
                                            } else {
                                                wc3Var.h0 = null;
                                                wc3Var.i0 = null;
                                                wc3Var.j0 = null;
                                                wc3Var.k0 = null;
                                                wc3Var.l0 = null;
                                                wc3Var.m0 = null;
                                                wc3Var.n0 = null;
                                                wc3Var.o0 = null;
                                                wc3Var.p0 = j5;
                                                wc3Var.s0 = 9;
                                                objB = bd3Var.h(bqVar5, linkedHashSet2, wc3Var);
                                            }
                                        }
                                    } else {
                                        str3 = str2;
                                        j5 = j4;
                                        bqVar5 = bqVar4;
                                        list4.getClass();
                                        List listV12 = i81.v1(list4);
                                        Collections.shuffle(listV12);
                                        it3 = i81.m1(listV12, 8).iterator();
                                        while (it3.hasNext()) {
                                        }
                                        if (str3 != null) {
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (str4 == null) {
                            return ge2.X;
                        }
                        wc3Var.h0 = null;
                        wc3Var.i0 = null;
                        wc3Var.j0 = null;
                        wc3Var.k0 = null;
                        wc3Var.l0 = null;
                        wc3Var.m0 = bd3Var;
                        wc3Var.n0 = bqVar2;
                        wc3Var.p0 = j2;
                        wc3Var.s0 = 2;
                        objB = sd0.V(wc3Var, new k52(str4, b2), id3VarD.a, true, false);
                        if (objB != jm1Var) {
                            wc3Var.h0 = null;
                            wc3Var.i0 = null;
                            wc3Var.j0 = null;
                            wc3Var.k0 = null;
                            wc3Var.l0 = null;
                            wc3Var.m0 = null;
                            wc3Var.n0 = null;
                            wc3Var.p0 = j2;
                            wc3Var.s0 = 3;
                            objB = bd3Var.h(bqVar2, (Collection) objB, wc3Var);
                            break;
                        }
                    }
                }
                return jm1Var;
            case 1:
                j2 = wc3Var.p0;
                a57Var2 = wc3Var.k0;
                id3VarD = wc3Var.j0;
                list2 = wc3Var.i0;
                bqVar2 = wc3Var.h0;
                x32.R(objB);
                it = ((Iterable) objB).iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                String str42 = (String) next;
                if (a57Var2 == a57.Y) {
                }
                return jm1Var;
            case 2:
                long j7 = wc3Var.p0;
                bq bqVar6 = (bq) wc3Var.n0;
                bd3 bd3Var2 = (bd3) wc3Var.m0;
                x32.R(objB);
                bqVar2 = bqVar6;
                bd3Var = bd3Var2;
                j2 = j7;
                wc3Var.h0 = null;
                wc3Var.i0 = null;
                wc3Var.j0 = null;
                wc3Var.k0 = null;
                wc3Var.l0 = null;
                wc3Var.m0 = null;
                wc3Var.n0 = null;
                wc3Var.p0 = j2;
                wc3Var.s0 = 3;
                objB = bd3Var.h(bqVar2, (Collection) objB, wc3Var);
                break;
            case 3:
                x32.R(objB);
                Iterable iterable3 = (Iterable) objB;
                iterable3.getClass();
                List listV13 = i81.v1(iterable3);
                Collections.shuffle(listV13);
                List listM1 = i81.m1(listV13, 20);
                ArrayList arrayList5 = new ArrayList(j81.r0(listM1, 10));
                Iterator it5 = listM1.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(xk1.k((xb8) it5.next()));
                }
                return arrayList5;
            case 4:
                long j8 = wc3Var.p0;
                Collection collection4 = (Collection) wc3Var.n0;
                LinkedHashSet linkedHashSet5 = (LinkedHashSet) wc3Var.m0;
                str = wc3Var.l0;
                id3Var = wc3Var.j0;
                list3 = wc3Var.i0;
                bqVar3 = wc3Var.h0;
                x32.R(objB);
                collection = collection4;
                linkedHashSet = linkedHashSet5;
                j3 = j8;
                ArrayList arrayList6 = new ArrayList();
                while (r0.hasNext()) {
                }
                n81.v0(collection, i81.m1(arrayList6, 5));
                wc3Var.h0 = bqVar3;
                wc3Var.i0 = list3;
                wc3Var.j0 = id3Var;
                wc3Var.k0 = null;
                wc3Var.l0 = str;
                wc3Var.m0 = linkedHashSet;
                wc3Var.n0 = linkedHashSet;
                wc3Var.p0 = j3;
                wc3Var.s0 = 5;
                objB = id3Var.c(j3 - 604800000, 20, wc3Var);
                if (objB != jm1Var) {
                }
                return jm1Var;
            case 5:
                long j9 = wc3Var.p0;
                Collection collection5 = (Collection) wc3Var.n0;
                LinkedHashSet linkedHashSet6 = (LinkedHashSet) wc3Var.m0;
                str = wc3Var.l0;
                id3Var = wc3Var.j0;
                list3 = wc3Var.i0;
                bqVar3 = wc3Var.h0;
                x32.R(objB);
                collection2 = collection5;
                linkedHashSet = linkedHashSet6;
                j3 = j9;
                Iterable iterable4 = (Iterable) objB;
                ArrayList arrayList22 = new ArrayList(j81.r0(iterable4, 10));
                it2 = iterable4.iterator();
                while (it2.hasNext()) {
                }
                ArrayList arrayList32 = new ArrayList();
                size = arrayList22.size();
                i = 0;
                while (i < size) {
                }
                n81.v0(collection2, i81.m1(arrayList32, b2));
                wc3Var.h0 = bqVar3;
                wc3Var.i0 = list3;
                wc3Var.j0 = id3Var;
                wc3Var.k0 = null;
                wc3Var.l0 = str;
                wc3Var.m0 = linkedHashSet;
                wc3Var.n0 = linkedHashSet;
                wc3Var.p0 = j3;
                wc3Var.s0 = 6;
                objB = sd0.V(wc3Var, new sc3((byte) 7), id3Var.a, true, false);
                if (objB != jm1Var) {
                }
                return jm1Var;
            case 6:
                j4 = wc3Var.p0;
                linkedHashSet = (Collection) wc3Var.n0;
                collection3 = (LinkedHashSet) wc3Var.m0;
                String str5 = wc3Var.l0;
                id3 id3Var3 = wc3Var.j0;
                List list5 = wc3Var.i0;
                bq bqVar7 = wc3Var.h0;
                x32.R(objB);
                bqVar4 = bqVar7;
                str2 = str5;
                id3Var2 = id3Var3;
                list4 = list5;
                n81.v0(linkedHashSet, (Iterable) objB);
                linkedHashSet2 = new LinkedHashSet();
                if (collection3.isEmpty()) {
                }
                break;
            case 7:
                j5 = wc3Var.p0;
                linkedHashSet2 = wc3Var.o0;
                linkedHashSet3 = (LinkedHashSet) wc3Var.n0;
                str3 = wc3Var.l0;
                id3Var2 = wc3Var.j0;
                list4 = wc3Var.i0;
                bqVar4 = wc3Var.h0;
                x32.R(objB);
                Iterable iterable22 = (Iterable) objB;
                ArrayList arrayList42 = new ArrayList(j81.r0(iterable22, 10));
                it4 = iterable22.iterator();
                while (it4.hasNext()) {
                }
                n81.v0(linkedHashSet2, arrayList42);
                linkedHashSet2 = linkedHashSet3;
                bqVar5 = bqVar4;
                list4.getClass();
                List listV122 = i81.v1(list4);
                Collections.shuffle(listV122);
                it3 = i81.m1(listV122, 8).iterator();
                while (it3.hasNext()) {
                }
                if (str3 != null) {
                }
                return jm1Var;
            case 8:
                j5 = wc3Var.p0;
                linkedHashSet2 = wc3Var.o0;
                linkedHashSet4 = (LinkedHashSet) wc3Var.n0;
                bqVar5 = wc3Var.h0;
                x32.R(objB);
                n81.v0(linkedHashSet2, i81.m1((Iterable) objB, 10));
                linkedHashSet2 = linkedHashSet4;
                wc3Var.h0 = null;
                wc3Var.i0 = null;
                wc3Var.j0 = null;
                wc3Var.k0 = null;
                wc3Var.l0 = null;
                wc3Var.m0 = null;
                wc3Var.n0 = null;
                wc3Var.o0 = null;
                wc3Var.p0 = j5;
                wc3Var.s0 = 9;
                objB = bd3Var.h(bqVar5, linkedHashSet2, wc3Var);
                break;
            case 9:
                x32.R(objB);
                Iterable iterable5 = (Iterable) objB;
                iterable5.getClass();
                List listV14 = i81.v1(iterable5);
                Collections.shuffle(listV14);
                List listM12 = i81.m1(listV14, 20);
                ArrayList arrayList7 = new ArrayList(j81.r0(listM12, 10));
                Iterator it6 = listM12.iterator();
                while (it6.hasNext()) {
                    arrayList7.add(xk1.k((xb8) it6.next()));
                }
                return arrayList7;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0222, code lost:
    
        r6 = r6.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0224, code lost:
    
        if (r5 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0226, code lost:
    
        r0 = r5.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0228, code lost:
    
        if (r0 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x022a, code lost:
    
        r18 = r0.isEmpty();
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x022e, code lost:
    
        if (r18 != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0231, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0232, code lost:
    
        if (r0 != null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0235, code lost:
    
        r21 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0238, code lost:
    
        if (r10 == null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x023a, code lost:
    
        r0 = defpackage.xk1.a(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x023f, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0240, code lost:
    
        if (r0 != null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0242, code lost:
    
        r21 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0244, code lost:
    
        if (r5 == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0246, code lost:
    
        r22 = r5.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x024b, code lost:
    
        r22 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x024d, code lost:
    
        r23 = defpackage.xk1.d(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0251, code lost:
    
        if (r5 == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0253, code lost:
    
        r24 = r5.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0258, code lost:
    
        r24 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x025a, code lost:
    
        r0 = new defpackage.bc(r6, r20, r21, r22, r23, r24, 96);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0265, code lost:
    
        if (r0 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0267, code lost:
    
        r14.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x026a, code lost:
    
        r11 = r3;
        r0 = r17;
        r34 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01cd, code lost:
    
        if (r10 == r13) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01e0, code lost:
    
        if (r11 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01e3, code lost:
    
        r20 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01f4, code lost:
    
        if (r11 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01f6, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01f9, code lost:
    
        if (r5 == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01fb, code lost:
    
        r11 = r5.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01fd, code lost:
    
        if (r11 == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0203, code lost:
    
        if (defpackage.rp8.e0(r11) != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0206, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0207, code lost:
    
        if (r11 != null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0209, code lost:
    
        if (r10 == null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x020b, code lost:
    
        r11 = r10.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x020d, code lost:
    
        if (r11 == null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0213, code lost:
    
        if (defpackage.rp8.e0(r11) != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0216, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0217, code lost:
    
        if (r11 != null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x021a, code lost:
    
        if (r5 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x021c, code lost:
    
        r5 = defpackage.xk1.e(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0221, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:70:0x01e3, B:71:0x01e6], limit reached: 121 */
    /* JADX WARN: Path cross not found for [B:70:0x01e3, B:79:0x01f6], limit reached: 121 */
    /* JADX WARN: Path cross not found for [B:71:0x01e6, B:62:0x01d4], limit reached: 121 */
    /* JADX WARN: Path cross not found for [B:71:0x01e6, B:64:0x01d8], limit reached: 121 */
    /* JADX WARN: Path cross not found for [B:71:0x01e6, B:70:0x01e3], limit reached: 121 */
    /* JADX WARN: Path cross not found for [B:72:0x01e8, B:77:0x01f3], limit reached: 121 */
    /* JADX WARN: Path cross not found for [B:79:0x01f6, B:70:0x01e3], limit reached: 121 */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013d A[LOOP:1: B:37:0x0137->B:39:0x013d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r2v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x019c -> B:61:0x01d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01cd -> B:60:0x01d0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(bq bqVar, long j, int i, List list, fk1 fk1Var) {
        xc3 xc3Var;
        List list2;
        List list3;
        id3 id3Var;
        ?? r2;
        byte b2;
        long j2;
        List list4;
        List list5;
        int iG0;
        Collection arrayList;
        Map map;
        List list6;
        Iterator it;
        pd pdVar;
        dc dcVar;
        Object next;
        byte b3;
        byte b4;
        Object objV;
        xb8 xb8Var;
        String str;
        final long j3 = j;
        int i2 = i;
        if (fk1Var instanceof xc3) {
            xc3Var = (xc3) fk1Var;
            int i3 = xc3Var.t0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                xc3Var.t0 = i3 - Integer.MIN_VALUE;
            } else {
                xc3Var = new xc3(this, fk1Var);
            }
        }
        Object obj = xc3Var.r0;
        int i4 = xc3Var.t0;
        ge2 ge2Var = ge2.X;
        byte b5 = 1;
        jm1 jm1Var = jm1.X;
        if (i4 == 0) {
            list2 = null;
            x32.R(obj);
            id3 id3VarD = bqVar.a().D();
            list3 = list;
            xc3Var.h0 = list3;
            xc3Var.i0 = id3VarD;
            xc3Var.p0 = j3;
            xc3Var.q0 = i2 == true ? (byte) 1 : (byte) 0;
            xc3Var.t0 = 1;
            lj7 lj7Var = id3VarD.a;
            final int i5 = i2 == true ? 1 : 0;
            Object objV2 = sd0.V(xc3Var, new h13() { // from class: fd3
                @Override // defpackage.h13
                public final Object b(Object obj2) throws Exception {
                    long j4 = j3;
                    byte b6 = i5;
                    pm7 pm7Var = (pm7) obj2;
                    pm7Var.getClass();
                    rm7 rm7VarZ0 = pm7Var.z0("SELECT song.albumId AS albumId, SUM(play_event.playedMs) AS ms FROM play_event JOIN song ON song.id = play_event.songId WHERE play_event.startedAt >= ? AND song.albumId IS NOT NULL AND song.albumId NOT LIKE 'MPSP%' GROUP BY song.albumId ORDER BY ms DESC LIMIT ?");
                    try {
                        rm7VarZ0.g(1, j4);
                        rm7VarZ0.g(2, b6);
                        ArrayList arrayList2 = new ArrayList();
                        while (rm7VarZ0.u0()) {
                            arrayList2.add(new pd(rm7VarZ0.X(0), rm7VarZ0.getLong(1)));
                        }
                        return arrayList2;
                    } finally {
                        rm7VarZ0.close();
                    }
                }
            }, lj7Var, true, false);
            if (objV2 != jm1Var) {
                id3Var = id3VarD;
                obj = objV2;
                r2 = i2;
            }
            return jm1Var;
        }
        if (i4 == 1) {
            list2 = null;
            byte b6 = xc3Var.q0;
            long j4 = xc3Var.p0;
            id3 id3Var2 = xc3Var.i0;
            List list7 = xc3Var.h0;
            x32.R(obj);
            r2 = b6;
            j3 = j4;
            id3Var = id3Var2;
            list3 = list7;
        } else if (i4 == 2) {
            list2 = null;
            b2 = xc3Var.q0;
            j2 = xc3Var.p0;
            list4 = xc3Var.j0;
            id3Var = xc3Var.i0;
            list5 = xc3Var.h0;
            x32.R(obj);
            Iterable iterable = (Iterable) obj;
            iG0 = r65.g0(j81.r0(iterable, 10));
            if (iG0 < 16) {
                iG0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
            for (Object obj2 : iterable) {
                linkedHashMap.put(((dc) obj2).a, obj2);
            }
            arrayList = new ArrayList();
            map = linkedHashMap;
            list6 = list5;
            it = list4.iterator();
            if (it.hasNext()) {
                return (List) arrayList;
            }
            pdVar = (pd) it.next();
            String str2 = pdVar.a;
            dcVar = (dc) map.get(str2);
            Iterator it2 = list6.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = list2;
                    break;
                }
                next = it2.next();
                if (tt3.o0(((xb8) ((g76) next).X).e, str2)) {
                    break;
                }
            }
            g76 g76Var = (g76) next;
            if (g76Var == null || (xb8Var = (xb8) g76Var.X) == null) {
                xc3Var.h0 = list6;
                xc3Var.i0 = id3Var;
                xc3Var.j0 = list2;
                xc3Var.k0 = map;
                xc3Var.l0 = arrayList;
                xc3Var.m0 = it;
                xc3Var.n0 = pdVar;
                xc3Var.o0 = dcVar;
                xc3Var.p0 = j2;
                xc3Var.q0 = b2;
                xc3Var.t0 = 3;
                lj7 lj7Var2 = id3Var.a;
                b3 = b2;
                k52 k52Var = new k52(str2, (byte) 4);
                b4 = 1;
                objV = sd0.V(xc3Var, k52Var, lj7Var2, true, false);
            } else {
                b3 = b2;
                b4 = b5;
                if (dcVar != null) {
                    if (rp8.e0(str)) {
                    }
                }
                if (xb8Var != null) {
                }
                str = null;
            }
        } else {
            if (i4 != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byte b7 = xc3Var.q0;
            j2 = xc3Var.p0;
            dcVar = xc3Var.o0;
            pdVar = xc3Var.n0;
            it = xc3Var.m0;
            arrayList = xc3Var.l0;
            map = xc3Var.k0;
            id3Var = xc3Var.i0;
            list6 = xc3Var.h0;
            x32.R(obj);
            b3 = b7;
            objV = obj;
            b4 = 1;
            xb8Var = (xb8) objV;
            if (dcVar != null && (str = dcVar.b) != null) {
                if (rp8.e0(str)) {
                    str = null;
                }
            }
            if (xb8Var != null || (str = xb8Var.f) == null || rp8.e0(str)) {
                str = null;
            }
        }
        List list8 = (List) obj;
        if (list8.isEmpty()) {
            return ge2Var;
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(list8, 10));
        Iterator it3 = list8.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((pd) it3.next()).a);
        }
        xc3Var.h0 = list3;
        xc3Var.i0 = id3Var;
        xc3Var.j0 = list8;
        xc3Var.p0 = j3;
        xc3Var.q0 = r2;
        xc3Var.t0 = 2;
        id3Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM album WHERE id IN (");
        op8.c(arrayList2.size(), sb);
        sb.append(")");
        Object objV3 = sd0.V(xc3Var, new ed3(sb.toString(), arrayList2, b5), id3Var.a, true, false);
        if (objV3 != jm1Var) {
            long j5 = j3;
            b2 = r2;
            j2 = j5;
            List list9 = list3;
            list4 = list8;
            obj = objV3;
            list5 = list9;
            Iterable iterable2 = (Iterable) obj;
            iG0 = r65.g0(j81.r0(iterable2, 10));
            if (iG0 < 16) {
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG0);
            while (r3.hasNext()) {
            }
            arrayList = new ArrayList();
            map = linkedHashMap2;
            list6 = list5;
            it = list4.iterator();
            if (it.hasNext()) {
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0089 -> B:25:0x008c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable h(bq bqVar, Collection collection, fk1 fk1Var) {
        yc3 yc3Var;
        Iterator it;
        bq bqVar2;
        Collection collection2;
        Collection collection3;
        if (fk1Var instanceof yc3) {
            yc3Var = (yc3) fk1Var;
            int i = yc3Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yc3Var.n0 = i - Integer.MIN_VALUE;
            } else {
                yc3Var = new yc3(this, fk1Var);
            }
        }
        Object obj = yc3Var.l0;
        int i2 = yc3Var.n0;
        if (i2 == 0) {
            x32.R(obj);
            if (collection.isEmpty()) {
                return ge2.X;
            }
            ArrayList arrayListC0 = i81.C0(collection, 500);
            ArrayList arrayList = new ArrayList();
            it = arrayListC0.iterator();
            bqVar2 = bqVar;
            collection2 = collection;
            collection3 = arrayList;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = yc3Var.k0;
            collection3 = yc3Var.j0;
            collection2 = yc3Var.i0;
            bq bqVar3 = yc3Var.h0;
            x32.R(obj);
            n81.v0(collection3, (Iterable) obj);
            bqVar2 = bqVar3;
            if (it.hasNext()) {
                List list = (List) it.next();
                id3 id3VarD = bqVar2.a().D();
                yc3Var.h0 = bqVar2;
                yc3Var.i0 = collection2;
                yc3Var.j0 = collection3;
                yc3Var.k0 = it;
                yc3Var.n0 = 1;
                Object objD = id3VarD.d(list, yc3Var);
                jm1 jm1Var = jm1.X;
                if (objD == jm1Var) {
                    return jm1Var;
                }
                bqVar3 = bqVar2;
                obj = objD;
                n81.v0(collection3, (Iterable) obj);
                bqVar2 = bqVar3;
                if (it.hasNext()) {
                    List list2 = (List) collection3;
                    int iG0 = r65.g0(j81.r0(list2, 10));
                    if (iG0 < 16) {
                        iG0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                    for (Object obj2 : list2) {
                        linkedHashMap.put(((xb8) obj2).a, obj2);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = collection2.iterator();
                    while (it2.hasNext()) {
                        xb8 xb8Var = (xb8) linkedHashMap.get((String) it2.next());
                        if (xb8Var == null || xb8Var.q) {
                            xb8Var = null;
                        }
                        if (xb8Var != null) {
                            arrayList2.add(xb8Var);
                        }
                    }
                    return arrayList2;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(bq bqVar, String str, lu luVar, fk1 fk1Var) {
        zc3 zc3Var;
        String str2;
        id3 id3Var;
        String str3;
        if (fk1Var instanceof zc3) {
            zc3Var = (zc3) fk1Var;
            int i = zc3Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zc3Var.m0 = i - Integer.MIN_VALUE;
            } else {
                zc3Var = new zc3(this, fk1Var);
            }
        }
        Object obj = zc3Var.k0;
        int i2 = zc3Var.m0;
        byte b2 = 0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(obj);
                String strB = xk1.b(luVar.a.c);
                if (strB != null) {
                    id3 id3VarD = bqVar.a().D();
                    str2 = str;
                    bu buVar = new bu(str2, luVar.a.b, strB, false, null, 0L, false, 120);
                    zc3Var.h0 = str2;
                    zc3Var.i0 = strB;
                    zc3Var.j0 = id3VarD;
                    zc3Var.m0 = 1;
                    Object objV = sd0.V(zc3Var, new jr2(id3VarD, buVar, (byte) 15), id3VarD.a, false, true);
                    if (objV != jm1Var) {
                        objV = dj9Var;
                    }
                    if (objV != jm1Var) {
                        id3Var = id3VarD;
                        str3 = strB;
                    }
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            id3Var = zc3Var.j0;
            str3 = zc3Var.i0;
            String str4 = zc3Var.h0;
            x32.R(obj);
            str2 = str4;
            zc3Var.h0 = null;
            zc3Var.i0 = null;
            zc3Var.j0 = null;
            zc3Var.m0 = 2;
            Object objV2 = sd0.V(zc3Var, new gd3(str3, str2, b2), id3Var.a, false, true);
            if (objV2 != jm1Var) {
                objV2 = dj9Var;
            }
            return objV2 == jm1Var ? jm1Var : dj9Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            fo0.B("home: ", e2.getClass().getSimpleName(), ": ", e2.getMessage(), "Auvalys");
            return dj9Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac A[LOOP:0: B:31:0x00a6->B:33:0x00ac, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable j(bq bqVar, long j, int i, fk1 fk1Var) {
        ad3 ad3Var;
        short s;
        List<ld8> list;
        int iG0;
        if (fk1Var instanceof ad3) {
            ad3Var = (ad3) fk1Var;
            int i2 = ad3Var.n0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ad3Var.n0 = i2 - Integer.MIN_VALUE;
            } else {
                ad3Var = new ad3(this, fk1Var);
            }
        }
        Object objC = ad3Var.l0;
        int i3 = ad3Var.n0;
        Serializable serializable = jm1.X;
        if (i3 == 0) {
            x32.R(objC);
            id3 id3VarD = bqVar.a().D();
            ad3Var.h0 = bqVar;
            ad3Var.j0 = j;
            ad3Var.k0 = i;
            ad3Var.n0 = 1;
            objC = id3VarD.c(j, i, ad3Var);
            s = i;
            if (objC != serializable) {
            }
            return serializable;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = ad3Var.i0;
            x32.R(objC);
            Iterable iterable = (Iterable) objC;
            iG0 = r65.g0(j81.r0(iterable, 10));
            if (iG0 < 16) {
                iG0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
            for (Object obj : iterable) {
                linkedHashMap.put(((xb8) obj).a, obj);
            }
            ArrayList arrayList = new ArrayList();
            for (ld8 ld8Var : list) {
                xb8 xb8Var = (xb8) linkedHashMap.get(ld8Var.a);
                g76 g76Var = xb8Var != null ? new g76(xb8Var, new Long(ld8Var.b)) : null;
                if (g76Var != null) {
                    arrayList.add(g76Var);
                }
            }
            return arrayList;
        }
        short s2 = ad3Var.k0;
        j = ad3Var.j0;
        bqVar = ad3Var.h0;
        x32.R(objC);
        s = s2;
        List list2 = (List) objC;
        ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ld8) it.next()).a);
        }
        ad3Var.h0 = null;
        ad3Var.i0 = list2;
        ad3Var.j0 = j;
        ad3Var.k0 = s;
        ad3Var.n0 = 2;
        Serializable serializableH = h(bqVar, arrayList2, ad3Var);
        if (serializableH != serializable) {
            objC = serializableH;
            list = list2;
            Iterable iterable2 = (Iterable) objC;
            iG0 = r65.g0(j81.r0(iterable2, 10));
            if (iG0 < 16) {
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG0);
            while (r10.hasNext()) {
            }
            ArrayList arrayList3 = new ArrayList();
            while (r9.hasNext()) {
            }
            return arrayList3;
        }
        return serializable;
    }
}
