package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f10 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ Object k0;
    public Object l0;
    public Object m0;
    public Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f10(byte b, ek1 ek1Var, Object obj, Object obj2, Object obj3, String str) {
        super(1, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = str;
        this.n0 = obj2;
        this.k0 = obj3;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                return new f10((m10) obj2, (List) this.m0, (ek1) obj).q(dj9Var);
            case 1:
                return new f10((m10) obj2, (List) this.l0, (Map) this.m0, (Map) this.n0, (ek1) obj).q(dj9Var);
            case 2:
                return new f10(this.m0, this.n0, obj2, (ek1) obj, (byte) 2).q(dj9Var);
            case 3:
                return new f10(this.m0, this.n0, obj2, (ek1) obj, (byte) 3).q(dj9Var);
            case 4:
                return new f10((bq) obj2, (ek1) obj, (List) this.l0).q(dj9Var);
            case 5:
                return new f10((bq) obj2, (ek1) obj).q(dj9Var);
            case 6:
                return new f10((byte) 6, (ek1) obj, (tj6) this.l0, (bq) this.n0, (fk6) obj2, (String) this.m0).q(dj9Var);
            default:
                return new f10((byte) 7, (ek1) obj, (v2a) this.l0, (String) this.n0, (String) obj2, (String) this.m0).q(dj9Var);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:45|(1:338)|(1:(1:(1:(1:(14:51|344|52|53|101|(2:104|102)|347|105|(3:107|(3:349|109|352)(1:351)|350)|348|110|115|(1:118)|119)(1:56))(10:57|342|58|59|340|90|(2:93|91)|353|97|(0)(11:100|101|(1:102)|347|105|(0)|348|110|115|(0)|119)))(13:62|63|64|75|(2:78|76)|354|79|82|(1:84)|85|336|86|(0)(7:89|340|90|(1:91)|353|97|(0))))(1:67))(2:68|(0))|71|72|(1:74)|75|(1:76)|354|79|82|(0)|85|336|86|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0241, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0242, code lost:
    
        r1 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02db, code lost:
    
        if (r3.i(r0, null, r31) != r9) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x03dc, code lost:
    
        if (r0 != r9) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x05c9, code lost:
    
        if (r3.I(r2, r31) == r9) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0606, code lost:
    
        if (r2 == r9) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0291, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:137:0x02bd, B:140:0x02c7], limit reached: 380 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0204 A[Catch: all -> 0x00fb, LOOP:0: B:102:0x01fe->B:104:0x0204, LOOP_END, TryCatch #5 {all -> 0x00fb, blocks: (B:52:0x00f4, B:101:0x01f3, B:102:0x01fe, B:104:0x0204, B:105:0x021b, B:107:0x0227, B:109:0x0238, B:110:0x023c), top: B:344:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0227 A[Catch: all -> 0x00fb, TryCatch #5 {all -> 0x00fb, blocks: (B:52:0x00f4, B:101:0x01f3, B:102:0x01fe, B:104:0x0204, B:105:0x021b, B:107:0x0227, B:109:0x0238, B:110:0x023c), top: B:344:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0171 A[Catch: all -> 0x012a, LOOP:3: B:76:0x016b->B:78:0x0171, LOOP_END, TryCatch #2 {all -> 0x012a, blocks: (B:63:0x0124, B:75:0x015c, B:76:0x016b, B:78:0x0171, B:79:0x017d, B:72:0x0144), top: B:338:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ce A[Catch: all -> 0x01da, LOOP:2: B:91:0x01c8->B:93:0x01ce, LOOP_END, TryCatch #3 {all -> 0x01da, blocks: (B:90:0x01b9, B:91:0x01c8, B:93:0x01ce, B:97:0x01de), top: B:340:0x01b9 }] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Iterable] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object objE0;
        List list;
        Iterator it;
        Iterator it2;
        za7 za7Var;
        Object objY;
        dj9 dj9Var;
        dc dcVarA;
        g76 g76Var;
        Object objH;
        Object objA;
        ad7 ad7Var;
        Object objA2;
        yc7 yc7Var;
        Object objG;
        sr1 sr1Var;
        Object objX0;
        Object obj2;
        Iterator it3;
        Iterator it4;
        m62 m62Var;
        String str;
        Object tg7Var;
        Set set;
        Object obj3;
        id3 id3VarD;
        Object objC;
        Object obj4;
        Set set2;
        Iterator it5;
        Object objD;
        Object tg7Var2;
        ?? r1;
        Iterator it6;
        int size;
        int i;
        Object objS0;
        Object objU;
        Iterator it7;
        md6 md6VarV;
        String strM;
        String str2;
        byte b = this.i0;
        dj9 dj9Var2 = dj9.a;
        Object obj5 = this.k0;
        Object obj6 = "call to 'resume' before 'invoke' with coroutine";
        jm1 jm1Var = jm1.X;
        byte b2 = 2;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                m10 m10Var = (m10) obj5;
                ka4 ka4Var = m10Var.b;
                byte b3 = this.j0;
                if (b3 != 0) {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            it = (Iterator) this.n0;
                            list = (List) this.l0;
                            x32.R(obj);
                            while (it.hasNext()) {
                                List list2 = (List) it.next();
                                this.l0 = list;
                                this.n0 = it;
                                this.j0 = (byte) 2;
                                ej5 ej5Var = (ej5) ka4Var.Z;
                                Object objV = sd0.V(this, new bj5(ej5Var, list2, (byte) 2), ej5Var.a, false, true);
                                if (objV != jm1Var) {
                                    objV = dj9Var2;
                                }
                                if (objV != jm1Var) {
                                    objV = dj9Var2;
                                }
                                if (objV == jm1Var) {
                                    break;
                                }
                            }
                            m10Var.z = list.size() + m10Var.z;
                            break;
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        x32.R(obj);
                        objE0 = obj;
                    }
                } else {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    objE0 = ka4Var.e0(this);
                    break;
                }
                HashSet hashSet = new HashSet((Collection) objE0);
                List list3 = (List) this.m0;
                Set set3 = qj5.a;
                ArrayList arrayList = new ArrayList();
                Iterator it8 = list3.iterator();
                while (it8.hasNext()) {
                    gz5 gz5Var = (gz5) it8.next();
                    gz5Var.getClass();
                    Long l = gz5Var.a;
                    if (l != null) {
                        it2 = it8;
                        za7Var = new za7(0L, l.longValue(), gz5Var.b, gz5Var.c, gz5Var.d, gz5Var.n, qj5.l(gz5Var.e), qj5.l(gz5Var.f), gz5Var.i, gz5Var.h, gz5Var.g, gz5Var.m, qj5.l(gz5Var.k), qj5.l(gz5Var.l), qj5.l(gz5Var.j));
                    } else {
                        it2 = it8;
                        za7Var = null;
                    }
                    if (za7Var != null) {
                        arrayList.add(za7Var);
                    }
                    it8 = it2;
                }
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj7 = arrayList.get(i2);
                    i2++;
                    za7 za7Var2 = (za7) obj7;
                    Set set4 = qj5.a;
                    long j = za7Var2.b;
                    String str3 = za7Var2.c;
                    str3.getClass();
                    if (hashSet.add(j + "|" + qj5.e(str3))) {
                        arrayList2.add(obj7);
                    }
                }
                list = arrayList2;
                it = i81.C0(arrayList2, 500).iterator();
                while (it.hasNext()) {
                }
                m10Var.z = list.size() + m10Var.z;
            case 1:
                List list4 = (List) this.l0;
                m10 m10Var2 = (m10) obj5;
                ka4 ka4Var2 = m10Var2.b;
                byte b4 = this.j0;
                if (b4 != 0) {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            x32.R(obj);
                            dj9Var = dj9Var2;
                            break;
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        x32.R(obj);
                        objY = obj;
                    }
                } else {
                    x32.R(obj);
                    ArrayList arrayList3 = new ArrayList(j81.r0(list4, 10));
                    Iterator it9 = list4.iterator();
                    while (it9.hasNext()) {
                        arrayList3.add(((yy5) it9.next()).a);
                    }
                    this.j0 = (byte) 1;
                    objY = ka4Var2.y(arrayList3, this);
                    if (objY != jm1Var) {
                    }
                    break;
                }
                Iterable iterable = (Iterable) objY;
                int iG0 = r65.g0(j81.r0(iterable, 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                for (Object obj8 : iterable) {
                    linkedHashMap.put(((dc) obj8).a, obj8);
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it10 = list4.iterator();
                while (it10.hasNext()) {
                    yy5 yy5Var = (yy5) it10.next();
                    String str4 = yy5Var.a;
                    String str5 = yy5Var.a;
                    dc dcVar = (dc) linkedHashMap.get(str4);
                    Set set5 = qj5.a;
                    Iterable<String> iterable2 = (List) ((Map) this.m0).get(str5);
                    if (iterable2 == null) {
                        iterable2 = ge2.X;
                    }
                    Map map = (Map) this.n0;
                    String str6 = yy5Var.e;
                    map.getClass();
                    ArrayList arrayList5 = new ArrayList();
                    for (String str7 : iterable2) {
                        Iterator it11 = it10;
                        zy5 zy5Var = (zy5) map.get(str7);
                        dj9 dj9Var3 = dj9Var2;
                        if (zy5Var == null) {
                            g76Var = null;
                        } else {
                            if (rp8.e0(zy5Var.b)) {
                                zy5Var = null;
                            }
                            if (zy5Var != null) {
                                g76Var = new g76(str7, zy5Var.b);
                            }
                        }
                        if (g76Var != null) {
                            arrayList5.add(g76Var);
                        }
                        it10 = it11;
                        dj9Var2 = dj9Var3;
                    }
                    Iterator it12 = it10;
                    dj9 dj9Var4 = dj9Var2;
                    String strQ0 = i81.Q0(arrayList5, ", ", null, null, new lj5((byte) 0), 30);
                    String strQ02 = i81.Q0(arrayList5, ",", null, null, new lj5((byte) 1), 30);
                    if (dcVar == null) {
                        dcVarA = new dc(str5, yy5Var.b, strQ0, strQ02, yy5Var.d, qj5.l(str6), yy5Var.c, yy5Var.f, yy5Var.g, 0L, yy5Var.h, 512);
                    } else {
                        String str8 = dcVar.d;
                        String str9 = dcVar.c;
                        boolean zE0 = rp8.e0(str9);
                        String str10 = dcVar.b;
                        if (rp8.e0(str10)) {
                            str10 = yy5Var.b;
                        }
                        String str11 = str10;
                        String str12 = zE0 ? strQ0 : str9;
                        String str13 = (str8.length() == 0 && (zE0 || str9.equals(strQ0))) ? strQ02 : str8;
                        Integer num = dcVar.e;
                        if (num == null) {
                            num = yy5Var.d;
                        }
                        Integer num2 = num;
                        String strL = dcVar.f;
                        if (strL == null) {
                            strL = qj5.l(str6);
                        }
                        String str14 = strL;
                        String str15 = dcVar.g;
                        if (str15 == null) {
                            str15 = yy5Var.c;
                        }
                        String str16 = str15;
                        Integer num3 = dcVar.h;
                        if (num3 == null) {
                            num3 = yy5Var.f;
                        }
                        Integer num4 = num3;
                        Long l2 = dcVar.i;
                        if (l2 == null) {
                            l2 = yy5Var.g;
                        }
                        dcVarA = dc.a(dcVar, str11, str12, str13, num2, str14, str16, num4, l2, 0L, 1537);
                    }
                    if ((dcVar != null ? dcVar.i : null) == null) {
                        m10Var2.u++;
                    }
                    if (!dcVarA.equals(dcVar)) {
                        arrayList4.add(dcVarA);
                    }
                    it10 = it12;
                    dj9Var2 = dj9Var4;
                }
                dj9Var = dj9Var2;
                if (!arrayList4.isEmpty()) {
                    this.j0 = (byte) 2;
                    break;
                }
            case 2:
                yc7 yc7Var2 = (yc7) obj5;
                ad7 ad7Var2 = (ad7) this.m0;
                xs1 xs1Var = (xs1) this.n0;
                byte b5 = this.j0;
                try {
                } catch (nm1 unused) {
                    Object obj9 = ad7Var2.X;
                    this.l0 = yc7Var2;
                    this.j0 = (byte) 3;
                    objH = xs1Var.h(obj9, true, this);
                    break;
                }
                if (b5 != 0) {
                    if (b5 != 1) {
                        if (b5 != 2) {
                            if (b5 == 3) {
                                yc7Var2 = (yc7) ((Serializable) this.l0);
                                x32.R(obj);
                                objH = obj;
                                yc7Var2.X = ((Number) objH).intValue();
                                break;
                            } else {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                break;
                            }
                        } else {
                            yc7 yc7Var3 = (yc7) ((Serializable) this.l0);
                            x32.R(obj);
                            yc7Var = yc7Var3;
                            objA2 = obj;
                            yc7Var.X = ((Number) objA2).intValue();
                            break;
                        }
                    } else {
                        ad7 ad7Var3 = (ad7) ((Serializable) this.l0);
                        x32.R(obj);
                        ad7Var = ad7Var3;
                        objA = obj;
                    }
                } else {
                    x32.R(obj);
                    this.l0 = ad7Var2;
                    this.j0 = (byte) 1;
                    objA = ((yo2) xs1Var.m0.getValue()).a(new pr(3, null, (byte) 9), this);
                    if (objA == jm1Var) {
                        break;
                    } else {
                        ad7Var = ad7Var2;
                    }
                }
                ad7Var.X = objA;
                n58 n58VarB = xs1Var.b();
                this.l0 = yc7Var2;
                this.j0 = (byte) 2;
                objA2 = n58VarB.a();
                if (objA2 != jm1Var) {
                    yc7Var = yc7Var2;
                    yc7Var.X = ((Number) objA2).intValue();
                }
            case 3:
                xs1 xs1Var2 = (xs1) this.m0;
                byte b6 = this.j0;
                if (b6 != 0) {
                    if (b6 != 1) {
                        if (b6 != 2) {
                            if (b6 == 3) {
                                Object obj10 = this.l0;
                                x32.R(obj);
                                break;
                            } else {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                break;
                            }
                        } else {
                            sr1Var = (sr1) this.l0;
                            x32.R(obj);
                            objX0 = obj;
                            obj2 = sr1Var.b;
                            if ((obj2 != null ? obj2.hashCode() : 0) != sr1Var.c) {
                                if (!tt3.o0(sr1Var.b, objX0)) {
                                    this.l0 = objX0;
                                    this.j0 = (byte) 3;
                                    if (xs1Var2.h(objX0, true, this) == jm1Var) {
                                    }
                                }
                                break;
                            } else {
                                qi0.p("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            }
                        }
                    } else {
                        x32.R(obj);
                        objG = obj;
                    }
                } else {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    objG = xs1Var2.g(true, this);
                    if (objG == jm1Var) {
                    }
                }
                sr1Var = (sr1) objG;
                zl1 zl1Var = (zl1) this.n0;
                kh1 kh1Var = new kh1((v13) obj5, sr1Var, ek1Var, (byte) 8);
                this.l0 = sr1Var;
                this.j0 = (byte) 2;
                objX0 = rr5.x0(zl1Var, kh1Var, this);
                if (objX0 == jm1Var) {
                }
                obj2 = sr1Var.b;
                if ((obj2 != null ? obj2.hashCode() : 0) != sr1Var.c) {
                }
                break;
            case 4:
                bq bqVar = (bq) obj5;
                byte b7 = this.j0;
                if (b7 == 0) {
                    x32.R(obj);
                    it3 = ((List) this.l0).iterator();
                } else if (b7 == 1) {
                    m62Var = (m62) this.m0;
                    it4 = (Iterator) this.n0;
                    x32.R(obj);
                    str = m62Var.a;
                    if (str != null || !zp8.N(str, "local:", false)) {
                        vb8 vb8VarA = bqVar.a().A();
                        String str17 = m62Var.a;
                        this.n0 = it4;
                        this.m0 = null;
                        this.j0 = (byte) 2;
                        break;
                    } else {
                        it3 = it4;
                    }
                } else if (b7 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    it3 = (Iterator) this.n0;
                    x32.R(obj);
                }
                if (it3.hasNext()) {
                    m62 m62Var2 = (m62) it3.next();
                    l52 l52VarP = bqVar.a().p();
                    String str18 = m62Var2.a;
                    this.n0 = it3;
                    this.m0 = m62Var2;
                    this.j0 = (byte) 1;
                    if (l52VarP.b(str18, this) != jm1Var) {
                        it4 = it3;
                        m62Var = m62Var2;
                        str = m62Var.a;
                        if (str != null) {
                        }
                        vb8 vb8VarA2 = bqVar.a().A();
                        String str172 = m62Var.a;
                        this.n0 = it4;
                        this.m0 = null;
                        this.j0 = (byte) 2;
                    }
                    break;
                }
                break;
            case 5:
                bq bqVar2 = (bq) obj5;
                byte b8 = this.j0;
                Object obj11 = le2.X;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (b8 == 0) {
                    x32.R(obj);
                    aj0 aj0Var = bqVar2.f;
                    this.j0 = (byte) 1;
                    objS0 = aj0Var.S0(this);
                    if (objS0 == jm1Var) {
                    }
                } else if (b8 == 1) {
                    x32.R(obj);
                    objS0 = obj;
                } else if (b8 == 2) {
                    obj6 = (List) this.l0;
                    x32.R(obj);
                    objU = obj;
                    Iterable iterable3 = (Iterable) objU;
                    ArrayList arrayList6 = new ArrayList(j81.r0(iterable3, 10));
                    it7 = iterable3.iterator();
                    while (it7.hasNext()) {
                        arrayList6.add(((bu) it7.next()).a);
                    }
                    tg7Var = i81.x1(arrayList6);
                    if (tg7Var instanceof tg7) {
                        tg7Var = obj11;
                    }
                    set = (Set) tg7Var;
                    id3VarD = bqVar2.a().D();
                    long jCurrentTimeMillis = System.currentTimeMillis() - 7776000000L;
                    this.l0 = obj6;
                    this.m0 = set;
                    this.n0 = id3VarD;
                    this.j0 = (byte) 3;
                    objC = id3VarD.c(jCurrentTimeMillis, 200, this);
                    if (objC == jm1Var) {
                        obj4 = obj6;
                        List list5 = (List) objC;
                        ArrayList arrayList7 = new ArrayList(j81.r0(list5, 10));
                        it5 = list5.iterator();
                        while (it5.hasNext()) {
                        }
                        this.l0 = obj4;
                        this.m0 = set;
                        this.n0 = null;
                        this.j0 = (byte) 4;
                        objD = id3VarD.d(arrayList7, this);
                        if (objD == jm1Var) {
                        }
                    }
                } else if (b8 == 3) {
                    id3VarD = (id3) this.n0;
                    Set set6 = (Set) this.m0;
                    obj4 = (List) this.l0;
                    try {
                        x32.R(obj);
                        set = set6;
                        objC = obj;
                        try {
                            List list52 = (List) objC;
                            ArrayList arrayList72 = new ArrayList(j81.r0(list52, 10));
                            it5 = list52.iterator();
                            while (it5.hasNext()) {
                                arrayList72.add(((ld8) it5.next()).a);
                            }
                            this.l0 = obj4;
                            this.m0 = set;
                            this.n0 = null;
                            this.j0 = (byte) 4;
                            objD = id3VarD.d(arrayList72, this);
                        } catch (Throwable th2) {
                            th = th2;
                            obj3 = obj4;
                            set2 = set;
                            tg7Var2 = new tg7(th);
                            r1 = obj3;
                            if (!(tg7Var2 instanceof tg7)) {
                            }
                            return i81.k1(r1, new iu(kz7.s0(set2, (Set) obj11), b2));
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        set2 = set6;
                        obj3 = obj4;
                        tg7Var2 = new tg7(th);
                        r1 = obj3;
                        if (!(tg7Var2 instanceof tg7)) {
                        }
                        return i81.k1(r1, new iu(kz7.s0(set2, (Set) obj11), b2));
                    }
                    if (objD == jm1Var) {
                        obj3 = obj4;
                        set2 = set;
                        ArrayList arrayList8 = new ArrayList();
                        it6 = ((Iterable) objD).iterator();
                        while (it6.hasNext()) {
                        }
                        ArrayList arrayList9 = new ArrayList();
                        size = arrayList8.size();
                        i = 0;
                        while (i < size) {
                        }
                        tg7Var2 = i81.x1(arrayList9);
                        r1 = obj3;
                        if (!(tg7Var2 instanceof tg7)) {
                        }
                    }
                } else if (b8 != 4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    set2 = (Set) this.m0;
                    obj3 = (List) this.l0;
                    try {
                        x32.R(obj);
                        objD = obj;
                        obj3 = obj3;
                        ArrayList arrayList82 = new ArrayList();
                        it6 = ((Iterable) objD).iterator();
                        while (it6.hasNext()) {
                            n81.v0(arrayList82, rp8.s0(((xb8) it6.next()).d, new String[]{","}, 6));
                        }
                        ArrayList arrayList92 = new ArrayList();
                        size = arrayList82.size();
                        i = 0;
                        while (i < size) {
                            Object obj12 = arrayList82.get(i);
                            i++;
                            if (zp8.N((String) obj12, "UC", false)) {
                                arrayList92.add(obj12);
                            }
                        }
                        tg7Var2 = i81.x1(arrayList92);
                        r1 = obj3;
                    } catch (Throwable th4) {
                        th = th4;
                        tg7Var2 = new tg7(th);
                        r1 = obj3;
                        if (!(tg7Var2 instanceof tg7)) {
                        }
                        return i81.k1(r1, new iu(kz7.s0(set2, (Set) obj11), b2));
                    }
                    if (!(tg7Var2 instanceof tg7)) {
                        obj11 = tg7Var2;
                    }
                }
                obj6 = (List) objS0;
                lt2 lt2VarA = bqVar2.a().n().a();
                this.l0 = obj6;
                this.j0 = (byte) 2;
                objU = y12.U(lt2VarA, this);
                if (objU == jm1Var) {
                    break;
                }
                Iterable iterable32 = (Iterable) objU;
                ArrayList arrayList62 = new ArrayList(j81.r0(iterable32, 10));
                it7 = iterable32.iterator();
                while (it7.hasNext()) {
                }
                tg7Var = i81.x1(arrayList62);
                if (tg7Var instanceof tg7) {
                }
                set = (Set) tg7Var;
                id3VarD = bqVar2.a().D();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - 7776000000L;
                this.l0 = obj6;
                this.m0 = set;
                this.n0 = id3VarD;
                this.j0 = (byte) 3;
                objC = id3VarD.c(jCurrentTimeMillis2, 200, this);
                if (objC == jm1Var) {
                }
                break;
            case 6:
                bq bqVar3 = (bq) this.n0;
                tj6 tj6Var = (tj6) this.l0;
                String str19 = (String) this.m0;
                byte b9 = this.j0;
                if (b9 != 0) {
                    if (b9 != 1) {
                        if (b9 != 2) {
                            if (b9 != 3) {
                                if (b9 == 4) {
                                    x32.R(obj);
                                    break;
                                } else {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    break;
                                }
                            } else {
                                x32.R(obj);
                                str2 = ((fk6) obj5).e;
                                if (str2 != null) {
                                    md6 md6VarV2 = bqVar3.a().v();
                                    String strConcat = "playlist:".concat(str2);
                                    this.j0 = (byte) 4;
                                    if (md6VarV2.a(strConcat, this) != jm1Var) {
                                    }
                                    break;
                                }
                            }
                        } else {
                            x32.R(obj);
                            md6VarV = bqVar3.a().v();
                            strM = u06.m("local_playlist:", str19);
                            this.j0 = (byte) 3;
                            if (md6VarV.a(strM, this) != jm1Var) {
                                str2 = ((fk6) obj5).e;
                                if (str2 != null) {
                                }
                            }
                        }
                    } else {
                        x32.R(obj);
                    }
                } else {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (tj6Var.b(str19, this) != jm1Var) {
                    }
                }
                this.j0 = (byte) 2;
                if (tj6Var.d(str19, this) != jm1Var) {
                    md6VarV = bqVar3.a().v();
                    strM = u06.m("local_playlist:", str19);
                    this.j0 = (byte) 3;
                    if (md6VarV.a(strM, this) != jm1Var) {
                    }
                }
                break;
            default:
                String str20 = (String) this.m0;
                v2a v2aVar = (v2a) this.l0;
                byte b10 = this.j0;
                if (b10 != 0) {
                    if (b10 != 1) {
                        if (b10 == 2) {
                            x32.R(obj);
                            break;
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        x32.R(obj);
                    }
                } else {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    Map map2 = v2a.c;
                    if (v2aVar.b(str20, this) != jm1Var) {
                    }
                    break;
                }
                Map map3 = v2a.c;
                aj0 aj0Var2 = v2aVar.a.f;
                List listY = r55.Y(new bk6((String) this.n0, (String) obj5));
                this.j0 = (byte) 2;
                if (aj0Var2.l0(str20, listY, this) != jm1Var) {
                }
                break;
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f10(bq bqVar, ek1 ek1Var) {
        super(1, ek1Var);
        this.i0 = (byte) 5;
        this.k0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f10(bq bqVar, ek1 ek1Var, List list) {
        super(1, ek1Var);
        this.i0 = (byte) 4;
        this.l0 = list;
        this.k0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f10(m10 m10Var, List list, ek1 ek1Var) {
        super(1, ek1Var);
        this.i0 = (byte) 0;
        this.k0 = m10Var;
        this.m0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f10(m10 m10Var, List list, Map map, Map map2, ek1 ek1Var) {
        super(1, ek1Var);
        this.i0 = (byte) 1;
        this.k0 = m10Var;
        this.l0 = list;
        this.m0 = map;
        this.n0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f10(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.n0 = obj2;
        this.k0 = obj3;
    }
}
