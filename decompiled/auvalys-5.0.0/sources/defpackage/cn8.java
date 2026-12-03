package defpackage;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cn8 {
    public static final cn8 a = new cn8();
    public static final sj8 b;
    public static final sj8 c;
    public static final or5 d;
    public static volatile boolean e;
    public static Set f;
    public static int g;
    public static long h;

    static {
        sj8 sj8VarK = k75.k(null);
        b = sj8VarK;
        c = sj8VarK;
        d = new or5();
        f = le2.X;
        g = -1;
        h = Long.MIN_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static in8 a(Set set, List list, long j, long j2) {
        int i;
        g76 g76Var;
        boolean z;
        Iterator it;
        boolean z2;
        set.getClass();
        list.getClass();
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            hashSet.add(Long.valueOf(((lc7) it2.next()).b));
        }
        Set setS0 = hashSet.isEmpty() ? set : kz7.s0(set, hashSet);
        LocalDate localDateOfEpochDay = LocalDate.ofEpochDay(j);
        int monthValue = localDateOfEpochDay.getMonthValue() + (localDateOfEpochDay.getYear() * 12);
        if (list.isEmpty()) {
            i = 0;
        } else {
            Iterator it3 = list.iterator();
            i = 0;
            while (it3.hasNext()) {
                LocalDate localDateOfEpochDay2 = LocalDate.ofEpochDay(((lc7) it3.next()).a);
                if (localDateOfEpochDay2.getMonthValue() + (localDateOfEpochDay2.getYear() * 12) == monthValue && (i = i + 1) < 0) {
                    r55.k0();
                    throw null;
                }
            }
        }
        int i2 = 5 - i;
        int i3 = i2 < 0 ? 0 : i2;
        long j3 = j - 1;
        boolean z3 = !setS0.contains(Long.valueOf(j3)) && setS0.contains(Long.valueOf(j - 2));
        if (z3 && i3 > 0) {
            g76Var = new g76(en8.Z, Integer.valueOf(b(setS0, j - 2)));
        } else if (setS0.contains(Long.valueOf(j))) {
            g76Var = new g76(en8.X, Integer.valueOf(b(setS0, j)));
        } else {
            if (!setS0.contains(Long.valueOf(j3))) {
                g76Var = new g76(en8.h0, 0);
                z = z3;
                en8 en8Var = (en8) g76Var.X;
                int iIntValue = ((Number) g76Var.Y).intValue();
                it = i81.j1(setS0).iterator();
                long j4 = Long.MIN_VALUE;
                int i4 = 0;
                int i5 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    i5 = jLongValue == j4 + 1 ? i5 + 1 : 1;
                    if (i5 > i4) {
                        i4 = i5;
                    }
                    j4 = jLongValue;
                }
                int size = setS0.size();
                boolean z4 = !setS0.isEmpty();
                if (list.isEmpty()) {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        if (((lc7) it4.next()).a == j) {
                            z2 = true;
                            break;
                        }
                    }
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new in8(iIntValue, en8Var, i4, size, z4, i3, j2, z2, z);
            }
            g76Var = new g76(en8.Y, Integer.valueOf(b(setS0, j3)));
        }
        z = false;
        en8 en8Var2 = (en8) g76Var.X;
        int iIntValue2 = ((Number) g76Var.Y).intValue();
        it = i81.j1(setS0).iterator();
        long j42 = Long.MIN_VALUE;
        int i42 = 0;
        int i52 = 0;
        while (it.hasNext()) {
        }
        int size2 = setS0.size();
        boolean z42 = !setS0.isEmpty();
        if (list.isEmpty()) {
        }
        return new in8(iIntValue2, en8Var2, i42, size2, z42, i3, j2, z2, z);
    }

    public static final int b(Set set, long j) {
        int i = 0;
        while (set.contains(Long.valueOf(j))) {
            i++;
            j--;
        }
        return i;
    }

    public static void d(bq bqVar) {
        bqVar.getClass();
        if (e) {
            return;
        }
        e = true;
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, mw1.Z, null, new w50(bqVar, null, (byte) 8), 2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(4:(1:(1:(6:14|106|15|98|99|100)(2:19|20))(14:21|104|22|23|84|(1:86)(2:87|88)|90|(1:92)|110|93|(1:95)|98|99|100))(16:27|103|28|29|49|50|(6:53|(2:55|(3:57|(2:62|112)(1:113)|63)(1:58))(1:60)|59|(0)(0)|63|51)|111|64|(3:66|(1:117)(2:70|115)|71)|114|72|(3:74|(2:76|119)(1:120)|77)|118|78|(2:80|(2:82|97)(11:83|84|(0)(0)|90|(0)|110|93|(0)|98|99|100))(9:89|90|(0)|110|93|(0)|98|99|100))|26|101|102)(1:32))(3:33|(1:36)|97)|108|37|(12:42|50|(1:51)|111|64|(0)|114|72|(0)|118|78|(0)(0))|45|(13:48|49|50|(1:51)|111|64|(0)|114|72|(0)|118|78|(0)(0))|97) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ff, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0396, code lost:
    
        if (r6.q1(r7, r0, r1) == r9) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0168 A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:84:0x029e, B:86:0x02ab, B:87:0x02d3, B:28:0x008c, B:49:0x013a, B:50:0x0151, B:51:0x0162, B:53:0x0168, B:55:0x017a, B:57:0x0192, B:62:0x01ad, B:64:0x01ba, B:66:0x01cc, B:68:0x01e3, B:70:0x01f0, B:72:0x01f8, B:74:0x0209, B:76:0x0221, B:78:0x0227, B:80:0x0240), top: B:103:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ad A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:84:0x029e, B:86:0x02ab, B:87:0x02d3, B:28:0x008c, B:49:0x013a, B:50:0x0151, B:51:0x0162, B:53:0x0168, B:55:0x017a, B:57:0x0192, B:62:0x01ad, B:64:0x01ba, B:66:0x01cc, B:68:0x01e3, B:70:0x01f0, B:72:0x01f8, B:74:0x0209, B:76:0x0221, B:78:0x0227, B:80:0x0240), top: B:103:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cc A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:84:0x029e, B:86:0x02ab, B:87:0x02d3, B:28:0x008c, B:49:0x013a, B:50:0x0151, B:51:0x0162, B:53:0x0168, B:55:0x017a, B:57:0x0192, B:62:0x01ad, B:64:0x01ba, B:66:0x01cc, B:68:0x01e3, B:70:0x01f0, B:72:0x01f8, B:74:0x0209, B:76:0x0221, B:78:0x0227, B:80:0x0240), top: B:103:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0209 A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:84:0x029e, B:86:0x02ab, B:87:0x02d3, B:28:0x008c, B:49:0x013a, B:50:0x0151, B:51:0x0162, B:53:0x0168, B:55:0x017a, B:57:0x0192, B:62:0x01ad, B:64:0x01ba, B:66:0x01cc, B:68:0x01e3, B:70:0x01f0, B:72:0x01f8, B:74:0x0209, B:76:0x0221, B:78:0x0227, B:80:0x0240), top: B:103:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0240 A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:84:0x029e, B:86:0x02ab, B:87:0x02d3, B:28:0x008c, B:49:0x013a, B:50:0x0151, B:51:0x0162, B:53:0x0168, B:55:0x017a, B:57:0x0192, B:62:0x01ad, B:64:0x01ba, B:66:0x01cc, B:68:0x01e3, B:70:0x01f0, B:72:0x01f8, B:74:0x0209, B:76:0x0221, B:78:0x0227, B:80:0x0240), top: B:103:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02ab A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:84:0x029e, B:86:0x02ab, B:87:0x02d3, B:28:0x008c, B:49:0x013a, B:50:0x0151, B:51:0x0162, B:53:0x0168, B:55:0x017a, B:57:0x0192, B:62:0x01ad, B:64:0x01ba, B:66:0x01cc, B:68:0x01e3, B:70:0x01f0, B:72:0x01f8, B:74:0x0209, B:76:0x0221, B:78:0x0227, B:80:0x0240), top: B:103:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02d3 A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #0 {all -> 0x0093, blocks: (B:84:0x029e, B:86:0x02ab, B:87:0x02d3, B:28:0x008c, B:49:0x013a, B:50:0x0151, B:51:0x0162, B:53:0x0168, B:55:0x017a, B:57:0x0192, B:62:0x01ad, B:64:0x01ba, B:66:0x01cc, B:68:0x01e3, B:70:0x01f0, B:72:0x01f8, B:74:0x0209, B:76:0x0221, B:78:0x0227, B:80:0x0240), top: B:103:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x032e A[Catch: all -> 0x00ff, LOOP:0: B:91:0x032c->B:92:0x032e, LOOP_END, TryCatch #3 {all -> 0x00ff, blocks: (B:98:0x0399, B:90:0x031c, B:92:0x032e, B:93:0x0364, B:95:0x0370, B:37:0x00c9, B:39:0x00eb, B:45:0x0102), top: B:108:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0370 A[Catch: all -> 0x00ff, TryCatch #3 {all -> 0x00ff, blocks: (B:98:0x0399, B:90:0x031c, B:92:0x032e, B:93:0x0364, B:95:0x0370, B:37:0x00c9, B:39:0x00eb, B:45:0x0102), top: B:108:0x00c9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, int i, Set set, fk1 fk1Var) throws Throwable {
        zm8 zm8Var;
        bq bqVar2;
        mr5 mr5Var;
        int i2;
        Set set2;
        f2a f2aVarG;
        long jCurrentTimeMillis;
        bq bqVar3;
        int i3;
        mr5 mr5Var2;
        Set set3;
        long j;
        long j2;
        long j3;
        bq bqVar4;
        f2a f2aVar;
        Set set4;
        long j4;
        long j5;
        Iterator it;
        jm1 jm1Var;
        int size;
        int i4;
        int size2;
        int i5;
        in8 in8VarA;
        int i6;
        bq bqVar5;
        in8 in8Var;
        long j6;
        long j7;
        ArrayList arrayList;
        Set set5;
        int i7;
        long j8;
        bq bqVar6;
        Set set6;
        ArrayList arrayList2;
        in8 in8Var2;
        long j9;
        long j10;
        Set set7;
        jm1 jm1Var2;
        long j11;
        Iterator it2;
        lc7 lc7Var;
        int size3;
        int i8;
        Set setX1;
        long jLongValue;
        Object obj;
        Throwable th;
        if (fk1Var instanceof zm8) {
            zm8Var = (zm8) fk1Var;
            int i9 = zm8Var.u0;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zm8Var.u0 = i9 - Integer.MIN_VALUE;
            } else {
                zm8Var = new zm8(this, fk1Var);
            }
        }
        Object objV = zm8Var.s0;
        int i10 = zm8Var.u0;
        jm1 jm1Var3 = jm1.X;
        if (i10 == 0) {
            x32.R(objV);
            bqVar2 = bqVar;
            zm8Var.h0 = bqVar2;
            zm8Var.i0 = set;
            or5 or5Var = d;
            zm8Var.j0 = or5Var;
            zm8Var.o0 = i;
            zm8Var.u0 = 1;
            if (or5Var.d(zm8Var) != jm1Var3) {
                mr5Var = or5Var;
                i2 = i;
                set2 = set;
            }
            return jm1Var3;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                j = zm8Var.r0;
                long j12 = zm8Var.q0;
                jCurrentTimeMillis = zm8Var.p0;
                i3 = zm8Var.o0;
                f2aVarG = zm8Var.k0;
                mr5Var2 = zm8Var.j0;
                set3 = zm8Var.i0;
                bqVar3 = zm8Var.h0;
                try {
                    x32.R(objV);
                    j2 = j12;
                    f = i81.q1((Iterable) objV);
                    g = i3;
                    h = j2;
                    j3 = j;
                    i2 = i3;
                    f2aVar = f2aVarG;
                    set4 = set3;
                    bqVar4 = bqVar3;
                    long j13 = jCurrentTimeMillis;
                    j5 = j2;
                    j4 = j13;
                    Set set8 = f;
                    set4.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    it = set4.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        Long lQ = zp8.Q(rp8.w0(str, ':'));
                        if (lQ != null) {
                            set7 = set4;
                            long jLongValue2 = lQ.longValue();
                            it2 = it;
                            jm1Var2 = jm1Var3;
                            Long lQ2 = zp8.Q(rp8.t0(':', str, ""));
                            if (lQ2 != null) {
                                j11 = j5;
                                lc7Var = new lc7(jLongValue2, lQ2.longValue());
                                if (lc7Var == null) {
                                    arrayList3.add(lc7Var);
                                }
                                set4 = set7;
                                it = it2;
                                jm1Var3 = jm1Var2;
                                j5 = j11;
                            } else {
                                j11 = j5;
                            }
                        } else {
                            set7 = set4;
                            jm1Var2 = jm1Var3;
                            j11 = j5;
                            it2 = it;
                        }
                        lc7Var = null;
                        if (lc7Var == null) {
                        }
                        set4 = set7;
                        it = it2;
                        jm1Var3 = jm1Var2;
                        j5 = j11;
                    }
                    Set set9 = set4;
                    jm1Var = jm1Var3;
                    long j14 = j5;
                    ArrayList arrayList4 = new ArrayList();
                    size = arrayList3.size();
                    i4 = 0;
                    while (i4 < size) {
                        Object obj2 = arrayList3.get(i4);
                        int i11 = i4 + 1;
                        lc7 lc7Var2 = (lc7) obj2;
                        int i12 = size;
                        if (lc7Var2.a >= j3 - 400 && !set8.contains(new Long(lc7Var2.b))) {
                            arrayList4.add(obj2);
                        }
                        size = i12;
                        i4 = i11;
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList5 = new ArrayList();
                    size2 = arrayList4.size();
                    i5 = 0;
                    while (i5 < size2) {
                        Object obj3 = arrayList4.get(i5);
                        i5++;
                        Set set10 = set8;
                        if (hashSet.add(new Long(((lc7) obj3).b))) {
                            arrayList5.add(obj3);
                        }
                        set8 = set10;
                    }
                    Set set11 = set8;
                    ArrayList arrayList6 = new ArrayList(arrayList5);
                    in8VarA = a(set11, arrayList6, j3, 0L);
                    long j15 = j3;
                    if (in8VarA.b != en8.Z) {
                        i6 = i2;
                        bqVar5 = bqVar4;
                        in8Var = in8VarA;
                        j6 = j14;
                        j7 = j15;
                        arrayList = arrayList6;
                        mr5Var = mr5Var2;
                        set5 = set9;
                        ArrayList arrayList7 = new ArrayList(j81.r0(arrayList, 10));
                        size3 = arrayList.size();
                        i8 = 0;
                        while (i8 < size3) {
                        }
                        long j16 = j7;
                        setX1 = i81.x1(arrayList7);
                        if (!setX1.equals(set5)) {
                        }
                        b.m(in8Var);
                        dj9 dj9Var = dj9.a;
                        mr5Var.j(null);
                        return dj9Var;
                    }
                    LocalDate localDateOfEpochDay = LocalDate.ofEpochDay(j15);
                    ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                    zoneIdSystemDefault.getClass();
                    long epochMilli = localDateOfEpochDay.atStartOfDay(zoneIdSystemDefault).toInstant().toEpochMilli();
                    zm8Var.h0 = bqVar4;
                    zm8Var.i0 = set9;
                    zm8Var.j0 = mr5Var2;
                    zm8Var.k0 = null;
                    zm8Var.l0 = set11;
                    zm8Var.m0 = in8VarA;
                    zm8Var.n0 = arrayList6;
                    zm8Var.o0 = i2;
                    zm8Var.p0 = j4;
                    int i13 = i2;
                    bq bqVar7 = bqVar4;
                    zm8Var.q0 = j14;
                    zm8Var.r0 = j15;
                    zm8Var.u0 = 3;
                    objV = f2aVar.b(epochMilli, zm8Var);
                    jm1Var3 = jm1Var;
                    if (objV == jm1Var3) {
                        return jm1Var3;
                    }
                    i7 = i13;
                    j8 = j14;
                    bqVar6 = bqVar7;
                    set6 = set11;
                    set5 = set9;
                    arrayList2 = arrayList6;
                    long j17 = j4;
                    in8Var2 = in8VarA;
                    j9 = j17;
                    j10 = j15;
                    jLongValue = ((Number) objV).longValue();
                    if (jLongValue < 600000) {
                    }
                    ArrayList arrayList72 = new ArrayList(j81.r0(arrayList, 10));
                    size3 = arrayList.size();
                    i8 = 0;
                    while (i8 < size3) {
                    }
                    long j162 = j7;
                    setX1 = i81.x1(arrayList72);
                    if (!setX1.equals(set5)) {
                    }
                    b.m(in8Var);
                    dj9 dj9Var2 = dj9.a;
                    mr5Var.j(null);
                    return dj9Var2;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var = mr5Var2;
                }
            } else if (i10 == 3) {
                j10 = zm8Var.r0;
                j8 = zm8Var.q0;
                long j18 = zm8Var.p0;
                i7 = zm8Var.o0;
                arrayList2 = zm8Var.n0;
                in8 in8Var3 = zm8Var.m0;
                Set set12 = zm8Var.l0;
                mr5 mr5Var3 = zm8Var.j0;
                set5 = zm8Var.i0;
                bqVar6 = zm8Var.h0;
                try {
                    x32.R(objV);
                    mr5Var2 = mr5Var3;
                    in8Var2 = in8Var3;
                    j9 = j18;
                    set6 = set12;
                    jLongValue = ((Number) objV).longValue();
                    if (jLongValue < 600000) {
                        arrayList2.add(new lc7(j10, j10 - 1));
                        long j19 = j10;
                        ArrayList arrayList8 = arrayList2;
                        in8 in8VarA2 = a(set6, arrayList8, j19, jLongValue);
                        arrayList = arrayList8;
                        jm1Var = jm1Var3;
                        j4 = j9;
                        bqVar5 = bqVar6;
                        j6 = j8;
                        i6 = i7;
                        j7 = j19;
                        mr5Var = mr5Var2;
                        in8Var = in8VarA2;
                    } else {
                        int i14 = i7;
                        bq bqVar8 = bqVar6;
                        long j20 = j10;
                        arrayList = arrayList2;
                        int i15 = in8Var2.a;
                        en8 en8Var = in8Var2.b;
                        int i16 = in8Var2.c;
                        int i17 = in8Var2.d;
                        boolean z = in8Var2.e;
                        int i18 = in8Var2.f;
                        boolean z2 = in8Var2.h;
                        boolean z3 = in8Var2.i;
                        en8Var.getClass();
                        in8 in8Var4 = new in8(i15, en8Var, i16, i17, z, i18, jLongValue, z2, z3);
                        jm1Var = jm1Var3;
                        j4 = j9;
                        bqVar5 = bqVar8;
                        j6 = j8;
                        i6 = i14;
                        j7 = j20;
                        mr5Var = mr5Var2;
                        in8Var = in8Var4;
                    }
                    ArrayList arrayList722 = new ArrayList(j81.r0(arrayList, 10));
                    size3 = arrayList.size();
                    i8 = 0;
                    while (i8 < size3) {
                        Object obj4 = arrayList.get(i8);
                        ArrayList arrayList9 = arrayList;
                        lc7 lc7Var3 = (lc7) obj4;
                        long j21 = j7;
                        arrayList722.add(lc7Var3.a + ":" + lc7Var3.b);
                        size3 = size3;
                        i8++;
                        arrayList = arrayList9;
                        j7 = j21;
                    }
                    long j1622 = j7;
                    setX1 = i81.x1(arrayList722);
                    if (!setX1.equals(set5)) {
                        aj0 aj0Var = bqVar5.e;
                        du6 du6Var = i2a.e;
                        zm8Var.h0 = null;
                        zm8Var.i0 = null;
                        zm8Var.j0 = mr5Var;
                        zm8Var.k0 = null;
                        zm8Var.l0 = null;
                        zm8Var.m0 = in8Var;
                        zm8Var.n0 = null;
                        zm8Var.o0 = i6;
                        zm8Var.p0 = j4;
                        zm8Var.q0 = j6;
                        zm8Var.r0 = j1622;
                        zm8Var.u0 = 4;
                        jm1Var3 = jm1Var;
                    }
                    b.m(in8Var);
                    dj9 dj9Var22 = dj9.a;
                    mr5Var.j(null);
                    return dj9Var22;
                } catch (Throwable th3) {
                    th = th3;
                    mr5Var = mr5Var3;
                }
            } else {
                if (i10 != 4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                in8Var = zm8Var.m0;
                Set set13 = zm8Var.l0;
                mr5Var = zm8Var.j0;
                Set set14 = zm8Var.i0;
                try {
                    x32.R(objV);
                    b.m(in8Var);
                    dj9 dj9Var222 = dj9.a;
                    mr5Var.j(null);
                    return dj9Var222;
                } catch (Throwable th4) {
                    th = th4;
                    obj = null;
                }
            }
            obj = null;
            mr5Var.j(obj);
            throw th;
        }
        i2 = zm8Var.o0;
        mr5Var = zm8Var.j0;
        set2 = zm8Var.i0;
        bq bqVar9 = zm8Var.h0;
        x32.R(objV);
        bqVar2 = bqVar9;
        f2aVarG = bqVar2.a().G();
        jCurrentTimeMillis = System.currentTimeMillis();
        long offset = TimeZone.getDefault().getOffset(jCurrentTimeMillis);
        long jFloorDiv = Math.floorDiv(jCurrentTimeMillis + offset, 86400000L);
        if (i2 == g && offset == h) {
            j3 = jFloorDiv;
            mr5 mr5Var4 = mr5Var;
            bqVar4 = bqVar2;
            f2aVar = f2aVarG;
            set4 = set2;
            j4 = jCurrentTimeMillis;
            j5 = offset;
            mr5Var2 = mr5Var4;
            Set set82 = f;
            set4.getClass();
            ArrayList arrayList32 = new ArrayList();
            it = set4.iterator();
            while (it.hasNext()) {
            }
            Set set92 = set4;
            jm1Var = jm1Var3;
            long j142 = j5;
            ArrayList arrayList42 = new ArrayList();
            size = arrayList32.size();
            i4 = 0;
            while (i4 < size) {
            }
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList52 = new ArrayList();
            size2 = arrayList42.size();
            i5 = 0;
            while (i5 < size2) {
            }
            Set set112 = set82;
            ArrayList arrayList62 = new ArrayList(arrayList52);
            in8VarA = a(set112, arrayList62, j3, 0L);
            long j152 = j3;
            if (in8VarA.b != en8.Z) {
            }
        }
        zm8Var.h0 = bqVar2;
        zm8Var.i0 = set2;
        zm8Var.j0 = mr5Var;
        zm8Var.k0 = f2aVarG;
        zm8Var.o0 = i2;
        zm8Var.p0 = jCurrentTimeMillis;
        zm8Var.q0 = offset;
        zm8Var.r0 = jFloorDiv;
        zm8Var.u0 = 2;
        bq bqVar10 = bqVar2;
        objV = sd0.V(zm8Var, new y5(offset, (byte) 26), f2aVarG.a, true, false);
        if (objV != jm1Var3) {
            bqVar3 = bqVar10;
            Set set15 = set2;
            i3 = i2;
            mr5Var2 = mr5Var;
            set3 = set15;
            j = jFloorDiv;
            j2 = offset;
            f = i81.q1((Iterable) objV);
            g = i3;
            h = j2;
            j3 = j;
            i2 = i3;
            f2aVar = f2aVarG;
            set4 = set3;
            bqVar4 = bqVar3;
            long j132 = jCurrentTimeMillis;
            j5 = j2;
            j4 = j132;
            Set set822 = f;
            set4.getClass();
            ArrayList arrayList322 = new ArrayList();
            it = set4.iterator();
            while (it.hasNext()) {
            }
            Set set922 = set4;
            jm1Var = jm1Var3;
            long j1422 = j5;
            ArrayList arrayList422 = new ArrayList();
            size = arrayList322.size();
            i4 = 0;
            while (i4 < size) {
            }
            HashSet hashSet22 = new HashSet();
            ArrayList arrayList522 = new ArrayList();
            size2 = arrayList422.size();
            i5 = 0;
            while (i5 < size2) {
            }
            Set set1122 = set822;
            ArrayList arrayList622 = new ArrayList(arrayList522);
            in8VarA = a(set1122, arrayList622, j3, 0L);
            long j1522 = j3;
            if (in8VarA.b != en8.Z) {
            }
        }
        return jm1Var3;
    }
}
