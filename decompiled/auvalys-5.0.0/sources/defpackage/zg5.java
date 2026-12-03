package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zg5 {
    public static final zg5 a = new zg5();

    public static String f(String str, List list) {
        str.getClass();
        StringBuilder sb = new StringBuilder(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xb8 xb8Var = (xb8) it.next();
            sb.append('\n');
            String str2 = xb8Var.c;
            String strJ = xb8Var.b;
            if (!rp8.e0(str2)) {
                strJ = um2.j(xb8Var.c, " - ", strJ);
            }
            sb.append(strJ);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a5, code lost:
    
        if (r11 == r7) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008a A[PHI: r9 r10
      0x008a: PHI (r9v2 bq) = (r9v4 bq), (r9v4 bq), (r9v0 bq) binds: [B:38:0x0072, B:40:0x007a, B:26:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x008a: PHI (r10v2 java.lang.String) = (r10v3 java.lang.String), (r10v3 java.lang.String), (r10v0 java.lang.String) binds: [B:38:0x0072, B:40:0x007a, B:26:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, String str, fk1 fk1Var) {
        tg5 tg5Var;
        Object tg7Var;
        if (fk1Var instanceof tg5) {
            tg5Var = (tg5) fk1Var;
            int i = tg5Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tg5Var.l0 = i - Integer.MIN_VALUE;
            } else {
                tg5Var = new tg5(this, fk1Var);
            }
        }
        Object objV = tg5Var.j0;
        int i2 = tg5Var.l0;
        Object obj = jm1.X;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (i2 == 0) {
            x32.R(objV);
            if (str == null || !zp8.N(str, "local:", false)) {
                aj0 aj0Var = bqVar.f;
                tg5Var.h0 = bqVar;
                tg5Var.i0 = str;
                tg5Var.l0 = 1;
                objV = aj0Var.U(str, tg5Var);
                if (objV == obj) {
                }
            } else {
                vb8 vb8VarA = bqVar.a().A();
                tg5Var.h0 = null;
                tg5Var.i0 = null;
                tg5Var.l0 = 3;
                objV = sd0.V(tg5Var, new sj6(str, (byte) 27), vb8VarA.a, true, false);
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objV);
                return objV;
            }
            if (i2 == 3) {
                x32.R(objV);
                return i81.k1((Iterable) objV, new sg5((byte) 0));
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = tg5Var.i0;
        bqVar = tg5Var.h0;
        x32.R(objV);
        tg7Var = (gc) objV;
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        gc gcVar = (gc) tg7Var;
        if (gcVar != null && !gcVar.c.isEmpty()) {
            tg5Var.h0 = null;
            tg5Var.i0 = null;
            tg5Var.l0 = 2;
            Object objE = e(bqVar, str, gcVar, tg5Var);
            if (objE != obj) {
                return objE;
            }
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r9 == r3) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009a, code lost:
    
        if (r9 != r3) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x009a -> B:34:0x009d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, String str, fk1 fk1Var) {
        ug5 ug5Var;
        LinkedHashMap linkedHashMap;
        ad7 ad7Var;
        bq bqVar2;
        int i;
        Object tg7Var;
        Object obj;
        if (fk1Var instanceof ug5) {
            ug5Var = (ug5) fk1Var;
            int i2 = ug5Var.n0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ug5Var.n0 = i2 - Integer.MIN_VALUE;
            } else {
                ug5Var = new ug5(this, fk1Var);
            }
        }
        Object objW0 = ug5Var.l0;
        int i3 = ug5Var.n0;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objW0);
            aj0 aj0Var = bqVar.f;
            ug5Var.h0 = bqVar;
            ug5Var.n0 = 1;
            objW0 = aj0Var.W0(str, ug5Var);
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = ug5Var.k0;
                ad7Var = ug5Var.j0;
                linkedHashMap = ug5Var.i0;
                bqVar2 = ug5Var.h0;
                try {
                    x32.R(objW0);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                tg7Var = (g76) objW0;
                if (ug7.a(tg7Var) == null) {
                    g76 g76Var = (g76) tg7Var;
                    List<oc9> list = (List) g76Var.X;
                    String str2 = (String) g76Var.Y;
                    for (oc9 oc9Var : list) {
                        linkedHashMap.putIfAbsent(oc9Var.a, oc9Var);
                    }
                    ad7Var.X = str2;
                    i++;
                    obj = ad7Var.X;
                    if (obj != null && i < 60) {
                        ug5Var.h0 = bqVar2;
                        ug5Var.i0 = linkedHashMap;
                        ug5Var.j0 = ad7Var;
                        ug5Var.k0 = i;
                        ug5Var.n0 = 2;
                        objW0 = bqVar2.f.Y0((String) obj, ug5Var);
                    }
                }
                Collection collectionValues = linkedHashMap.values();
                collectionValues.getClass();
                return i81.s1(collectionValues);
            }
            bqVar = ug5Var.h0;
            x32.R(objW0);
        }
        pk6 pk6Var = (pk6) objW0;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = pk6Var.d;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            oc9 oc9Var2 = (oc9) obj2;
            linkedHashMap2.putIfAbsent(oc9Var2.a, oc9Var2);
        }
        ad7 ad7Var2 = new ad7();
        ad7Var2.X = pk6Var.e;
        linkedHashMap = linkedHashMap2;
        ad7Var = ad7Var2;
        bqVar2 = bqVar;
        i = 0;
        obj = ad7Var.X;
        if (obj != null) {
            ug5Var.h0 = bqVar2;
            ug5Var.i0 = linkedHashMap;
            ug5Var.j0 = ad7Var;
            ug5Var.k0 = i;
            ug5Var.n0 = 2;
            objW0 = bqVar2.f.Y0((String) obj, ug5Var);
        }
        Collection collectionValues2 = linkedHashMap.values();
        collectionValues2.getClass();
        return i81.s1(collectionValues2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(1:(1:(1:(3:15|93|94)(2:16|17))(7:18|81|82|(1:88)(1:87)|89|(3:92|93|94)|91))(4:19|76|(1:78)(5:82|(1:84)|88|89|(0))|91))(4:20|72|(3:75|76|(0)(0))|91))(4:21|97|22|23))(2:27|(13:105|29|30|103|31|32|101|33|34|99|35|(1:38)|91)(5:57|58|(1:60)(4:61|(4:64|(2:66|108)(1:109)|67|62)|107|68)|(3:71|72|(0))|91))|95|39|52|(1:55)|56|58|(0)(0)|(0)|91|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01bf, code lost:
    
        if (r3 == r13) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c4 A[PHI: r0 r2 r3 r5 r6 r8 r10 r11 r14 r15
      0x01c4: PHI (r0v23 long) = (r0v22 long), (r0v28 long) binds: [B:77:0x0199, B:81:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r2v13 tj6) = (r2v12 tj6), (r2v16 tj6) binds: [B:77:0x0199, B:81:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r3v21 fk6) = (r3v17 fk6), (r3v23 fk6) binds: [B:77:0x0199, B:81:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r5v18 java.util.List) = (r5v17 java.util.List), (r5v20 java.util.List) binds: [B:77:0x0199, B:81:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r6v8 java.util.List) = (r6v7 java.util.List), (r6v10 java.util.List) binds: [B:77:0x0199, B:81:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r8v17 java.lang.String) = (r8v16 java.lang.String), (r8v18 java.lang.String) binds: [B:77:0x0199, B:81:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r10v4 java.lang.String) = (r10v3 java.lang.String), (r10v5 java.lang.String) binds: [B:77:0x0199, B:81:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r11v11 java.lang.String) = (r11v10 java.lang.String), (r11v12 java.lang.String) binds: [B:77:0x0199, B:81:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r14v5 java.lang.String) = (r14v4 java.lang.String), (r14v7 java.lang.String) binds: [B:77:0x0199, B:81:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r15v4 bq) = (r15v3 bq), (r15v5 bq) binds: [B:77:0x0199, B:81:0x01c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0211  */
    /* JADX WARN: Type inference failed for: r6v11, types: [ek1, lm1, zl1] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, String str, String str2, String str3, String str4, List list, fk1 fk1Var) {
        vg5 vg5Var;
        String str5;
        String str6;
        String str7;
        Object objB;
        bq bqVar2;
        String str8;
        String str9;
        String str10;
        List list2;
        Object tg7Var;
        Object objT0;
        String str11;
        String str12;
        bq bqVar3;
        Object objF;
        bq bqVar4;
        String str13;
        List list3;
        long j;
        String str14;
        tj6 tj6Var;
        String str15;
        List list4;
        String str16;
        fk6 fk6Var;
        bq bqVar5;
        AuvalysDatabase auvalysDatabaseA;
        wg5 wg5Var;
        ?? r6;
        String str17;
        String str18;
        bq bqVar6 = bqVar;
        String str19 = str;
        if (fk1Var instanceof vg5) {
            vg5Var = (vg5) fk1Var;
            int i = vg5Var.s0;
            if ((i & Integer.MIN_VALUE) != 0) {
                vg5Var.s0 = i - Integer.MIN_VALUE;
            } else {
                vg5Var = new vg5(this, fk1Var);
            }
        }
        Object objV = vg5Var.q0;
        int i2 = vg5Var.s0;
        Object obj = ge2.X;
        byte b = 5;
        ek1 ek1Var = null;
        Object obj2 = jm1.X;
        if (i2 == 0) {
            x32.R(objV);
            if (list != null) {
                str5 = str2;
                list2 = list;
                bqVar2 = bqVar6;
                str8 = str4;
                str9 = str19;
                str10 = str3;
                vg5Var.h0 = bqVar2;
                vg5Var.i0 = str9;
                vg5Var.j0 = str5;
                vg5Var.k0 = str10;
                vg5Var.l0 = str8;
                vg5Var.m0 = list2;
                vg5Var.s0 = 2;
                if (list2.isEmpty()) {
                    objT0 = obj;
                } else {
                    vb8 vb8VarA = bqVar2.a().A();
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list2) {
                        if (hashSet.add(((oc9) obj3).a)) {
                            arrayList.add(obj3);
                        }
                    }
                    objT0 = mj7.T0(bqVar2.a(), new sv(arrayList, vb8VarA, ek1Var, b), vg5Var);
                }
                if (objT0 != obj2) {
                    Object obj4 = objT0;
                    str11 = str5;
                    objV = obj4;
                    str12 = str9;
                    bqVar3 = bqVar2;
                    List list5 = (List) objV;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    tj6 tj6VarW = bqVar3.a().w();
                    vg5Var.h0 = bqVar3;
                    vg5Var.i0 = str12;
                    vg5Var.j0 = str11;
                    vg5Var.k0 = str10;
                    vg5Var.l0 = str8;
                    vg5Var.m0 = list2;
                    vg5Var.n0 = list5;
                    vg5Var.o0 = tj6VarW;
                    vg5Var.p0 = jCurrentTimeMillis;
                    vg5Var.s0 = 3;
                    objF = tj6VarW.f(str12, vg5Var);
                    if (objF != obj2) {
                    }
                }
                return obj2;
            }
            try {
                vg5Var.h0 = bqVar6;
                vg5Var.i0 = str19;
                str5 = str2;
                try {
                    vg5Var.j0 = str5;
                    str6 = str3;
                    try {
                        vg5Var.k0 = str6;
                        str7 = str4;
                        try {
                            vg5Var.l0 = str7;
                            vg5Var.m0 = null;
                            vg5Var.s0 = 1;
                            objB = b(bqVar6, str19, vg5Var);
                            if (objB != obj2) {
                                bqVar2 = bqVar6;
                                str8 = str7;
                                str9 = str19;
                                str10 = str6;
                            }
                        } catch (Throwable th) {
                            th = th;
                            tg7Var = new tg7(th);
                            bqVar2 = bqVar6;
                            str8 = str7;
                            str9 = str19;
                            str10 = str6;
                            if (ug7.a(tg7Var) != null) {
                            }
                            list2 = (List) tg7Var;
                            vg5Var.h0 = bqVar2;
                            vg5Var.i0 = str9;
                            vg5Var.j0 = str5;
                            vg5Var.k0 = str10;
                            vg5Var.l0 = str8;
                            vg5Var.m0 = list2;
                            vg5Var.s0 = 2;
                            if (list2.isEmpty()) {
                            }
                            if (objT0 != obj2) {
                            }
                            return obj2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str7 = str4;
                        tg7Var = new tg7(th);
                        bqVar2 = bqVar6;
                        str8 = str7;
                        str9 = str19;
                        str10 = str6;
                        if (ug7.a(tg7Var) != null) {
                        }
                        list2 = (List) tg7Var;
                        vg5Var.h0 = bqVar2;
                        vg5Var.i0 = str9;
                        vg5Var.j0 = str5;
                        vg5Var.k0 = str10;
                        vg5Var.l0 = str8;
                        vg5Var.m0 = list2;
                        vg5Var.s0 = 2;
                        if (list2.isEmpty()) {
                        }
                        if (objT0 != obj2) {
                        }
                        return obj2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str6 = str3;
                    str7 = str4;
                    tg7Var = new tg7(th);
                    bqVar2 = bqVar6;
                    str8 = str7;
                    str9 = str19;
                    str10 = str6;
                    if (ug7.a(tg7Var) != null) {
                    }
                    list2 = (List) tg7Var;
                    vg5Var.h0 = bqVar2;
                    vg5Var.i0 = str9;
                    vg5Var.j0 = str5;
                    vg5Var.k0 = str10;
                    vg5Var.l0 = str8;
                    vg5Var.m0 = list2;
                    vg5Var.s0 = 2;
                    if (list2.isEmpty()) {
                    }
                    if (objT0 != obj2) {
                    }
                    return obj2;
                }
            } catch (Throwable th4) {
                th = th4;
                str5 = str2;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                list2 = vg5Var.m0;
                str8 = vg5Var.l0;
                str10 = vg5Var.k0;
                str11 = vg5Var.j0;
                str12 = vg5Var.i0;
                bqVar3 = vg5Var.h0;
                x32.R(objV);
                List list52 = (List) objV;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                tj6 tj6VarW2 = bqVar3.a().w();
                vg5Var.h0 = bqVar3;
                vg5Var.i0 = str12;
                vg5Var.j0 = str11;
                vg5Var.k0 = str10;
                vg5Var.l0 = str8;
                vg5Var.m0 = list2;
                vg5Var.n0 = list52;
                vg5Var.o0 = tj6VarW2;
                vg5Var.p0 = jCurrentTimeMillis2;
                vg5Var.s0 = 3;
                objF = tj6VarW2.f(str12, vg5Var);
                if (objF != obj2) {
                    bqVar4 = bqVar3;
                    str13 = str8;
                    String str20 = str12;
                    list3 = list2;
                    j = jCurrentTimeMillis2;
                    str14 = str10;
                    tj6Var = tj6VarW2;
                    str15 = str11;
                    list4 = list52;
                    objV = objF;
                    str16 = str20;
                    fk6Var = (fk6) objV;
                    if (fk6Var != null) {
                    }
                }
                return obj2;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str17 = vg5Var.i0;
                    bqVar5 = vg5Var.h0;
                    x32.R(objV);
                    r6 = 0;
                    rr5.Y(bqVar5.b, r6, r6, new xn(str17, r6, (byte) 3), 3);
                    return dj9.a;
                }
                j = vg5Var.p0;
                tj6Var = vg5Var.o0;
                list4 = vg5Var.n0;
                list3 = vg5Var.m0;
                str13 = vg5Var.l0;
                str14 = vg5Var.k0;
                str15 = vg5Var.j0;
                str16 = vg5Var.i0;
                bqVar4 = vg5Var.h0;
                x32.R(objV);
                fk6Var = (fk6) objV;
                long j2 = j;
                tj6 tj6Var2 = tj6Var;
                List list6 = list4;
                List list7 = list3;
                String str21 = str13;
                String str22 = str14;
                String str23 = str15;
                String str24 = str16;
                bqVar5 = bqVar4;
                String str25 = (fk6Var != null || (str18 = fk6Var.a) == null) ? str24 : str18;
                auvalysDatabaseA = bqVar5.a();
                wg5Var = new wg5(tj6Var2, fk6Var, str25, str23, j2, str22, str21, str24, list7, list6, null);
                vg5Var.h0 = bqVar5;
                vg5Var.i0 = str24;
                r6 = 0;
                vg5Var.j0 = null;
                vg5Var.k0 = null;
                vg5Var.l0 = null;
                vg5Var.m0 = null;
                vg5Var.n0 = null;
                vg5Var.o0 = null;
                vg5Var.p0 = j2;
                vg5Var.s0 = 5;
                if (mj7.T0(auvalysDatabaseA, wg5Var, vg5Var) != obj2) {
                    str17 = str24;
                    rr5.Y(bqVar5.b, r6, r6, new xn(str17, r6, (byte) 3), 3);
                    return dj9.a;
                }
                return obj2;
            }
            j = vg5Var.p0;
            tj6Var = vg5Var.o0;
            list4 = vg5Var.n0;
            list3 = vg5Var.m0;
            String str26 = vg5Var.l0;
            String str27 = vg5Var.k0;
            String str28 = vg5Var.j0;
            String str29 = vg5Var.i0;
            bq bqVar7 = vg5Var.h0;
            x32.R(objV);
            str16 = str29;
            str13 = str26;
            str14 = str27;
            str15 = str28;
            bqVar4 = bqVar7;
            fk6Var = (fk6) objV;
            if (fk6Var != null) {
                vg5Var.h0 = bqVar4;
                vg5Var.i0 = str16;
                vg5Var.j0 = str15;
                vg5Var.k0 = str14;
                vg5Var.l0 = str13;
                vg5Var.m0 = list3;
                vg5Var.n0 = list4;
                vg5Var.o0 = tj6Var;
                vg5Var.p0 = j;
                vg5Var.s0 = 4;
                objV = sd0.V(vg5Var, new y05(str16, (byte) 29), tj6Var.a, true, false);
            } else {
                long j22 = j;
                tj6 tj6Var22 = tj6Var;
                List list62 = list4;
                List list72 = list3;
                String str212 = str13;
                String str222 = str14;
                String str232 = str15;
                String str242 = str16;
                bqVar5 = bqVar4;
                if (fk6Var != null) {
                }
                auvalysDatabaseA = bqVar5.a();
                wg5Var = new wg5(tj6Var22, fk6Var, str25, str232, j22, str222, str212, str242, list72, list62, null);
                vg5Var.h0 = bqVar5;
                vg5Var.i0 = str242;
                r6 = 0;
                vg5Var.j0 = null;
                vg5Var.k0 = null;
                vg5Var.l0 = null;
                vg5Var.m0 = null;
                vg5Var.n0 = null;
                vg5Var.o0 = null;
                vg5Var.p0 = j22;
                vg5Var.s0 = 5;
                if (mj7.T0(auvalysDatabaseA, wg5Var, vg5Var) != obj2) {
                }
            }
            return obj2;
        }
        str8 = vg5Var.l0;
        str10 = vg5Var.k0;
        String str30 = vg5Var.j0;
        str9 = vg5Var.i0;
        bqVar2 = vg5Var.h0;
        try {
            x32.R(objV);
            objB = objV;
            str5 = str30;
        } catch (Throwable th5) {
            th = th5;
            str5 = str30;
            str6 = str10;
            str19 = str9;
            str7 = str8;
            bqVar6 = bqVar2;
            tg7Var = new tg7(th);
            bqVar2 = bqVar6;
            str8 = str7;
            str9 = str19;
            str10 = str6;
            if (ug7.a(tg7Var) != null) {
            }
            list2 = (List) tg7Var;
            vg5Var.h0 = bqVar2;
            vg5Var.i0 = str9;
            vg5Var.j0 = str5;
            vg5Var.k0 = str10;
            vg5Var.l0 = str8;
            vg5Var.m0 = list2;
            vg5Var.s0 = 2;
            if (list2.isEmpty()) {
            }
            if (objT0 != obj2) {
            }
            return obj2;
        }
        tg7Var = (List) objB;
        if (ug7.a(tg7Var) != null) {
            tg7Var = obj;
        }
        list2 = (List) tg7Var;
        vg5Var.h0 = bqVar2;
        vg5Var.i0 = str9;
        vg5Var.j0 = str5;
        vg5Var.k0 = str10;
        vg5Var.l0 = str8;
        vg5Var.m0 = list2;
        vg5Var.s0 = 2;
        if (list2.isEmpty()) {
        }
        if (objT0 != obj2) {
        }
        return obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00db, code lost:
    
        if (r7.c(r16, r2) == r10) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bq bqVar, String str, String str2, String str3, boolean z, boolean z2, fk1 fk1Var) {
        xg5 xg5Var;
        String str4;
        boolean z3;
        String str5;
        au auVar;
        bq bqVar2;
        String str6;
        boolean z4;
        String str7;
        boolean z5;
        boolean z6;
        bq bqVar3;
        String str8;
        Object objV;
        bq bqVar4;
        if (fk1Var instanceof xg5) {
            xg5Var = (xg5) fk1Var;
            int i = xg5Var.q0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xg5Var.q0 = i - Integer.MIN_VALUE;
            } else {
                xg5Var = new xg5(this, fk1Var);
            }
        }
        Object obj = xg5Var.o0;
        int i2 = xg5Var.q0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            au auVarN = bqVar.a().n();
            xg5Var.h0 = bqVar;
            xg5Var.i0 = str;
            xg5Var.j0 = str2;
            str4 = str3;
            xg5Var.k0 = str4;
            xg5Var.l0 = auVarN;
            xg5Var.m0 = z;
            z3 = z2;
            xg5Var.n0 = z3;
            xg5Var.q0 = 1;
            Object objV2 = sd0.V(xg5Var, new w5(str, (byte) 24), auVarN.a, true, false);
            if (objV2 != jm1Var) {
                str5 = str;
                auVar = auVarN;
                bqVar2 = bqVar;
                obj = objV2;
                str6 = str2;
                z4 = z;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z6 = xg5Var.n0;
                str8 = xg5Var.i0;
                bqVar4 = xg5Var.h0;
                x32.R(obj);
                if (str8 == null && zp8.N(str8, "local:", false)) {
                    return dj9Var;
                }
                rr5.Y(bqVar4.b, null, null, new s6((Object) str8, z6, ek1Var, (byte) 10), 3);
                return dj9Var;
            }
            z6 = xg5Var.n0;
            z5 = xg5Var.m0;
            auVar = xg5Var.l0;
            str7 = xg5Var.i0;
            bqVar3 = xg5Var.h0;
            x32.R(obj);
            boolean z7 = z5;
            str8 = str7;
            Long l = !z6 ? new Long(System.currentTimeMillis()) : null;
            xg5Var.h0 = bqVar3;
            xg5Var.i0 = str8;
            xg5Var.j0 = null;
            xg5Var.k0 = null;
            xg5Var.l0 = null;
            xg5Var.m0 = z7;
            xg5Var.n0 = z6;
            xg5Var.q0 = 3;
            objV = sd0.V(xg5Var, new b6(l, str8, (byte) 3), auVar.a, false, true);
            if (objV != jm1Var) {
                objV = dj9Var;
            }
            if (objV != jm1Var) {
                bqVar4 = bqVar3;
                if (str8 == null) {
                }
                rr5.Y(bqVar4.b, null, null, new s6((Object) str8, z6, ek1Var, (byte) 10), 3);
                return dj9Var;
            }
            return jm1Var;
        }
        boolean z8 = xg5Var.n0;
        boolean z9 = xg5Var.m0;
        au auVar2 = xg5Var.l0;
        str4 = xg5Var.k0;
        String str9 = xg5Var.j0;
        String str10 = xg5Var.i0;
        bqVar2 = xg5Var.h0;
        x32.R(obj);
        z4 = z9;
        auVar = auVar2;
        str6 = str9;
        str5 = str10;
        z3 = z8;
        String str11 = str4;
        if (obj == null) {
            bu buVar = new bu(str5, str6, str11, z4, null, System.currentTimeMillis(), false, 80);
            str7 = str5;
            z5 = z4;
            xg5Var.h0 = bqVar2;
            xg5Var.i0 = str7;
            xg5Var.j0 = null;
            xg5Var.k0 = null;
            xg5Var.l0 = auVar;
            xg5Var.m0 = z5;
            xg5Var.n0 = z3;
            xg5Var.q0 = 2;
        } else {
            str7 = str5;
            z5 = z4;
        }
        z6 = z3;
        bqVar3 = bqVar2;
        boolean z72 = z5;
        str8 = str7;
        if (!z6) {
        }
        xg5Var.h0 = bqVar3;
        xg5Var.i0 = str8;
        xg5Var.j0 = null;
        xg5Var.k0 = null;
        xg5Var.l0 = null;
        xg5Var.m0 = z72;
        xg5Var.n0 = z6;
        xg5Var.q0 = 3;
        objV = sd0.V(xg5Var, new b6(l, str8, (byte) 3), auVar.a, false, true);
        if (objV != jm1Var) {
        }
        if (objV != jm1Var) {
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ee A[PHI: r4
      0x00ee: PHI (r4v9 java.lang.String) = (r4v8 java.lang.String), (r4v14 java.lang.String) binds: [B:39:0x00e8, B:41:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c A[PHI: r5
      0x010c: PHI (r5v6 java.lang.Integer) = (r5v5 java.lang.Integer), (r5v7 java.lang.Integer) binds: [B:48:0x0106, B:50:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01de A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bq bqVar, String str, gc gcVar, fk1 fk1Var) {
        yg5 yg5Var;
        String str2;
        cc ccVar;
        bq bqVar2;
        gc gcVar2;
        int i;
        Integer num;
        e99 e99VarJ0;
        String str3;
        String str4;
        String str5;
        Integer num2;
        Integer num3;
        dc dcVar;
        bc bcVar;
        bq bqVar3;
        String str6;
        ArrayList arrayList;
        int size;
        int i2;
        Object objT0;
        if (fk1Var instanceof yg5) {
            yg5Var = (yg5) fk1Var;
            int i3 = yg5Var.o0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                yg5Var.o0 = i3 - Integer.MIN_VALUE;
            } else {
                yg5Var = new yg5(this, fk1Var);
            }
        }
        Object obj = yg5Var.m0;
        int i4 = yg5Var.o0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i4 == 0) {
            x32.R(obj);
            cc ccVarM = bqVar.a().m();
            yg5Var.h0 = bqVar;
            yg5Var.i0 = str;
            yg5Var.j0 = gcVar;
            yg5Var.k0 = ccVarM;
            yg5Var.o0 = 1;
            Object objA = ccVarM.a(str, yg5Var);
            if (objA != jm1Var) {
                str2 = str;
                ccVar = ccVarM;
                obj = objA;
                bqVar2 = bqVar;
                gcVar2 = gcVar;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 3) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bcVar = yg5Var.l0;
            gcVar2 = yg5Var.j0;
            str6 = yg5Var.i0;
            bqVar3 = yg5Var.h0;
            x32.R(obj);
            i = 0;
            ArrayList arrayList2 = gcVar2.c;
            arrayList = new ArrayList(j81.r0(arrayList2, 10));
            size = arrayList2.size();
            i2 = i;
            while (i2 < size) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                oc9 oc9VarB = (oc9) obj2;
                ad adVar = oc9VarB.d;
                if ((adVar != null ? adVar.b : null) == null) {
                    oc9VarB = oc9.b(oc9VarB, null, new ad(bcVar.b, str6), null, null, null, null, null, null, 131063);
                }
                arrayList.add(oc9VarB);
            }
            yg5Var.h0 = null;
            yg5Var.i0 = null;
            yg5Var.j0 = null;
            yg5Var.k0 = null;
            yg5Var.l0 = null;
            yg5Var.o0 = 3;
            if (arrayList.isEmpty()) {
                vb8 vb8VarA = bqVar3.a().A();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList.size();
                int i5 = i;
                while (i5 < size2) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    if (hashSet.add(((oc9) obj3).a)) {
                        arrayList3.add(obj3);
                    }
                }
                objT0 = mj7.T0(bqVar3.a(), new sv(arrayList3, vb8VarA, ek1Var, (byte) 5), yg5Var);
            } else {
                objT0 = ge2.X;
            }
            return objT0 != jm1Var ? jm1Var : objT0;
        }
        ccVar = yg5Var.k0;
        gcVar2 = yg5Var.j0;
        String str7 = yg5Var.i0;
        bqVar2 = yg5Var.h0;
        x32.R(obj);
        str2 = str7;
        dc dcVar2 = (dc) obj;
        bc bcVar2 = gcVar2.a;
        String str8 = bcVar2.b;
        i = 0;
        String strQ0 = i81.Q0(bcVar2.c, ", ", null, null, new n15((byte) 22), 30);
        String strG0 = rp8.G0(i81.Q0(bcVar2.c, ",", null, null, new n15((byte) 23), 30), ',');
        Integer num4 = bcVar2.d;
        if (num4 != null) {
            num = num4;
            e99VarJ0 = o42.j0(300, bcVar2.e);
            if (e99VarJ0 != null && (strQ0 = o42.q0(e99VarJ0, 544)) != null) {
                str3 = strQ0;
                str4 = gcVar2.b;
                if (str4 != null) {
                }
            } else if (dcVar2 == null) {
                String strQ02 = dcVar2.f;
                str3 = strQ02;
                str4 = gcVar2.b;
                if (str4 != null) {
                    str5 = str4;
                    num2 = new Integer(gcVar2.c.size());
                    if (num2.intValue() <= 0) {
                        num2 = null;
                    }
                    if (num2 != null) {
                        num3 = num2;
                        dcVar = new dc(str2, str8, strQ0, strG0, num, str3, str5, num3, dcVar2 != null ? dcVar2.i : null, System.currentTimeMillis(), dcVar2 != null ? dcVar2.k : false);
                        yg5Var.h0 = bqVar2;
                        yg5Var.i0 = str2;
                        yg5Var.j0 = gcVar2;
                        yg5Var.k0 = null;
                        yg5Var.l0 = bcVar2;
                        yg5Var.o0 = 2;
                        if (ccVar.c(dcVar, yg5Var) != jm1Var) {
                            bcVar = bcVar2;
                            bqVar3 = bqVar2;
                            str6 = str2;
                            ArrayList arrayList22 = gcVar2.c;
                            arrayList = new ArrayList(j81.r0(arrayList22, 10));
                            size = arrayList22.size();
                            i2 = i;
                            while (i2 < size) {
                            }
                            yg5Var.h0 = null;
                            yg5Var.i0 = null;
                            yg5Var.j0 = null;
                            yg5Var.k0 = null;
                            yg5Var.l0 = null;
                            yg5Var.o0 = 3;
                            if (arrayList.isEmpty()) {
                            }
                            if (objT0 != jm1Var) {
                            }
                        }
                    } else if (dcVar2 != null) {
                        num2 = dcVar2.h;
                        num3 = num2;
                        dcVar = new dc(str2, str8, strQ0, strG0, num, str3, str5, num3, dcVar2 != null ? dcVar2.i : null, System.currentTimeMillis(), dcVar2 != null ? dcVar2.k : false);
                        yg5Var.h0 = bqVar2;
                        yg5Var.i0 = str2;
                        yg5Var.j0 = gcVar2;
                        yg5Var.k0 = null;
                        yg5Var.l0 = bcVar2;
                        yg5Var.o0 = 2;
                        if (ccVar.c(dcVar, yg5Var) != jm1Var) {
                        }
                    } else {
                        num3 = null;
                        dcVar = new dc(str2, str8, strQ0, strG0, num, str3, str5, num3, dcVar2 != null ? dcVar2.i : null, System.currentTimeMillis(), dcVar2 != null ? dcVar2.k : false);
                        yg5Var.h0 = bqVar2;
                        yg5Var.i0 = str2;
                        yg5Var.j0 = gcVar2;
                        yg5Var.k0 = null;
                        yg5Var.l0 = bcVar2;
                        yg5Var.o0 = 2;
                        if (ccVar.c(dcVar, yg5Var) != jm1Var) {
                        }
                    }
                } else if (dcVar2 != null) {
                    str4 = dcVar2.g;
                    str5 = str4;
                    num2 = new Integer(gcVar2.c.size());
                    if (num2.intValue() <= 0) {
                    }
                    if (num2 != null) {
                    }
                } else {
                    str5 = null;
                    num2 = new Integer(gcVar2.c.size());
                    if (num2.intValue() <= 0) {
                    }
                    if (num2 != null) {
                    }
                }
            } else {
                str3 = null;
                str4 = gcVar2.b;
                if (str4 != null) {
                }
            }
        } else if (dcVar2 != null) {
            num4 = dcVar2.e;
            num = num4;
            e99VarJ0 = o42.j0(300, bcVar2.e);
            if (e99VarJ0 != null) {
                if (dcVar2 == null) {
                }
            }
        } else {
            num = null;
            e99VarJ0 = o42.j0(300, bcVar2.e);
            if (e99VarJ0 != null) {
            }
        }
    }
}
