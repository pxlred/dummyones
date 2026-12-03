package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hw8 extends vt8 implements h13 {
    public final /* synthetic */ byte i0 = 0;
    public int j0;
    public Iterator k0;
    public Object l0;
    public byte m0;
    public f6 n0;
    public final /* synthetic */ long o0;
    public Object p0;
    public final /* synthetic */ Object q0;
    public Object r0;
    public final /* synthetic */ Object s0;
    public final /* synthetic */ Object t0;
    public final /* synthetic */ Object u0;
    public final /* synthetic */ Serializable v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw8(List list, Set set, f6 f6Var, long j, List list2, x2a x2aVar, x2a x2aVar2, HashSet hashSet, HashSet hashSet2, ek1 ek1Var) {
        super(1, ek1Var);
        this.p0 = list;
        this.q0 = set;
        this.n0 = f6Var;
        this.o0 = j;
        this.r0 = list2;
        this.s0 = x2aVar;
        this.t0 = x2aVar2;
        this.u0 = hashSet;
        this.v0 = hashSet2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Serializable serializable = this.v0;
        Object obj2 = this.u0;
        Object obj3 = this.t0;
        Object obj4 = this.s0;
        Object obj5 = this.q0;
        switch (b) {
            case 0:
                return new hw8((f6) obj3, (fk6) obj5, (tj6) obj2, (qk6) obj4, (String) serializable, this.o0, (ek1) obj).q(dj9Var);
            default:
                List list = (List) this.p0;
                Set set = (Set) obj5;
                f6 f6Var = this.n0;
                List list2 = (List) this.r0;
                x2a x2aVar = (x2a) obj4;
                x2a x2aVar2 = (x2a) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = (HashSet) serializable;
                return new hw8(list, set, f6Var, this.o0, list2, x2aVar, x2aVar2, hashSet, hashSet2, (ek1) obj).q(dj9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:255:0x030d, code lost:
    
        if (r5 != r11) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x01a1, code lost:
    
        if (r4 != r11) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x04f3, code lost:
    
        r16 = r1;
        r10 = r8;
        r8 = r5;
        r5 = r4;
        r4 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0460 A[LOOP:3: B:145:0x045a->B:147:0x0460, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0481 A[LOOP:4: B:149:0x047b->B:151:0x0481, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:290:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:291:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02b9  */
    /* JADX WARN: Type inference failed for: r4v19, types: [f6, java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:169:0x04ec -> B:170:0x04f2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0188 -> B:42:0x0189). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x024a -> B:45:0x01a1). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objV;
        fk6 fk6Var;
        Object objE;
        dj9 dj9Var;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator it2;
        f6 f6Var;
        fk6 fk6Var2;
        ArrayList arrayList3;
        Iterator it3;
        fk6 fk6Var3;
        f6 f6Var2;
        qk6 qk6Var;
        fk6 fk6Var4;
        int i;
        int i2;
        fk6 fk6Var5;
        fk6 fk6Var6;
        qk6 qk6Var2;
        f6 f6Var3;
        Iterator it4;
        int i3;
        ?? r4;
        Object objA;
        rk6 rk6VarA;
        String str;
        Iterator it5;
        int i4;
        Iterator it6;
        Serializable serializable;
        nj6 nj6Var;
        Object objV2;
        Long l;
        Object obj2;
        Object obj3;
        Long l2;
        Object objV3;
        Serializable serializable2;
        Object obj4;
        Object obj5;
        Iterator it7;
        int i5;
        yt ytVar;
        Iterator it8;
        Object objV4;
        Object objV5;
        du duVar;
        Long l3;
        Object objV6;
        x2a x2aVar;
        Object objV7;
        Iterator it9;
        int i6;
        Object objV8;
        Iterator it10;
        String str2;
        Object objV9;
        bu buVar;
        byte b = this.i0;
        Serializable serializable3 = this.v0;
        Object obj6 = this.u0;
        Object obj7 = this.t0;
        Object obj8 = this.s0;
        Object obj9 = this.q0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var2 = dj9.a;
        long j = this.o0;
        switch (b) {
            case 0:
                tj6 tj6Var = (tj6) obj6;
                f6 f6Var4 = (f6) obj7;
                qk6 qk6Var3 = (qk6) obj8;
                fk6 fk6Var7 = (fk6) obj9;
                switch (this.m0) {
                    case 0:
                        x32.R(obj);
                        String str3 = fk6Var7.a;
                        this.m0 = (byte) 1;
                        objV = sd0.V(this, new w5(str3, (byte) 17), f6Var4.a, true, false);
                        if (objV == jm1Var) {
                            return jm1Var;
                        }
                        fk6Var = (fk6) objV;
                        if (fk6Var != null) {
                            dj9Var = dj9Var2;
                            return dj9Var;
                        }
                        String str4 = fk6Var7.a;
                        this.p0 = fk6Var;
                        this.m0 = (byte) 2;
                        objE = tj6Var.e(str4, this);
                        if (objE == jm1Var) {
                            return jm1Var;
                        }
                        List listK1 = i81.k1((Iterable) objE, new sp7((byte) 11));
                        List list = qk6Var3.b;
                        List list2 = qk6Var3.b;
                        arrayList = new ArrayList(j81.r0(list, 10));
                        it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((oc9) it.next()).a);
                        }
                        arrayList2 = new ArrayList(j81.r0(listK1, 10));
                        it2 = listK1.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((jm6) it2.next()).c);
                        }
                        if (arrayList2.equals(arrayList)) {
                            List<jm6> list3 = listK1;
                            if (qk6Var3.c) {
                                HashMap map = new HashMap();
                                for (jm6 jm6Var : list3) {
                                    map.putIfAbsent(jm6Var.c, new Long(jm6Var.e));
                                    list3 = list3;
                                    dj9Var2 = dj9Var2;
                                    j = j;
                                }
                                List list4 = list3;
                                long j2 = j;
                                dj9Var = dj9Var2;
                                HashSet hashSetQ1 = i81.q1(arrayList);
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj10 : list4) {
                                    jm6 jm6Var2 = (jm6) obj10;
                                    if (jm6Var2.d == null && !hashSetQ1.contains(jm6Var2.c)) {
                                        arrayList4.add(obj10);
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList(arrayList4.size() + list2.size());
                                int i7 = 0;
                                for (Object obj11 : list2) {
                                    int i8 = i7 + 1;
                                    if (i7 < 0) {
                                        r55.l0();
                                        throw null;
                                    }
                                    oc9 oc9Var = (oc9) obj11;
                                    String str5 = fk6Var7.a;
                                    String str6 = oc9Var.a;
                                    String str7 = oc9Var.i;
                                    Long l4 = (Long) map.get(str6);
                                    arrayList5.add(new jm6(i7, l4 != null ? l4.longValue() : j2, str5, str6, str7));
                                    i7 = i8;
                                }
                                int size = arrayList4.size();
                                int i9 = 0;
                                while (i9 < size) {
                                    Object obj12 = arrayList4.get(i9);
                                    i9++;
                                    arrayList5.add(jm6.a((jm6) obj12, arrayList5.size()));
                                }
                                String str8 = fk6Var7.a;
                                this.p0 = fk6Var;
                                f6Var = null;
                                this.r0 = null;
                                this.n0 = null;
                                this.l0 = arrayList5;
                                this.m0 = (byte) 4;
                                if (tj6Var.b(str8, this) == jm1Var) {
                                    return jm1Var;
                                }
                                fk6Var2 = fk6Var;
                                arrayList3 = arrayList5;
                                if (!arrayList3.isEmpty()) {
                                    this.p0 = fk6Var2;
                                    this.r0 = f6Var;
                                    this.n0 = f6Var;
                                    this.l0 = f6Var;
                                    this.m0 = (byte) 5;
                                    if (tj6Var.g(arrayList3, this) == jm1Var) {
                                        return jm1Var;
                                    }
                                }
                                fk6Var = fk6Var2;
                                r4 = f6Var;
                                String str9 = fk6Var7.a;
                                this.p0 = fk6Var;
                                this.r0 = r4;
                                this.n0 = r4;
                                this.l0 = r4;
                                this.k0 = r4;
                                this.m0 = (byte) 6;
                                objA = f6Var4.a(str9, this);
                                if (objA == jm1Var) {
                                }
                                rk6 rk6Var = (rk6) objA;
                                if (rk6Var != null) {
                                }
                                Integer num = qk6Var3.a.g;
                                rk6VarA = rk6.a(rk6Var, new Integer(num == null ? num.intValue() : qk6Var3.b.size()), System.currentTimeMillis(), 0L, 9);
                                this.p0 = fk6Var;
                                this.m0 = (byte) 7;
                                if (f6Var4.e(rk6VarA, this) == jm1Var) {
                                }
                                if (tt3.o0(fk6Var.a, (String) serializable3)) {
                                }
                                return dj9Var;
                            }
                            dj9Var = dj9Var2;
                            r4 = 0;
                            String str92 = fk6Var7.a;
                            this.p0 = fk6Var;
                            this.r0 = r4;
                            this.n0 = r4;
                            this.l0 = r4;
                            this.k0 = r4;
                            this.m0 = (byte) 6;
                            objA = f6Var4.a(str92, this);
                            if (objA == jm1Var) {
                            }
                            rk6 rk6Var2 = (rk6) objA;
                            if (rk6Var2 != null) {
                            }
                            Integer num2 = qk6Var3.a.g;
                            rk6VarA = rk6.a(rk6Var, new Integer(num2 == null ? num2.intValue() : qk6Var3.b.size()), System.currentTimeMillis(), 0L, 9);
                            this.p0 = fk6Var;
                            this.m0 = (byte) 7;
                            if (f6Var4.e(rk6VarA, this) == jm1Var) {
                            }
                            if (tt3.o0(fk6Var.a, (String) serializable3)) {
                            }
                            return dj9Var;
                        }
                        it3 = listK1.iterator();
                        fk6Var3 = fk6Var;
                        f6Var2 = f6Var4;
                        qk6Var = qk6Var3;
                        fk6Var4 = fk6Var7;
                        i = 0;
                        if (!it3.hasNext()) {
                            Object next = it3.next();
                            i2 = i + 1;
                            if (i < 0) {
                                r55.l0();
                                throw null;
                            }
                            jm6 jm6Var3 = (jm6) next;
                            String str10 = ((oc9) qk6Var.b.get(i)).i;
                            if (str10 == null || str10.equals(jm6Var3.d)) {
                                fk6Var5 = fk6Var4;
                                fk6Var6 = fk6Var3;
                                qk6Var2 = qk6Var;
                                f6Var3 = f6Var2;
                                it4 = it3;
                                fk6Var4 = fk6Var5;
                                it3 = it4;
                                f6Var2 = f6Var3;
                                qk6Var = qk6Var2;
                                fk6Var3 = fk6Var6;
                                i = i2;
                                if (!it3.hasNext()) {
                                    fk6Var = fk6Var3;
                                    dj9Var = dj9Var2;
                                    r4 = 0;
                                    String str922 = fk6Var7.a;
                                    this.p0 = fk6Var;
                                    this.r0 = r4;
                                    this.n0 = r4;
                                    this.l0 = r4;
                                    this.k0 = r4;
                                    this.m0 = (byte) 6;
                                    objA = f6Var4.a(str922, this);
                                    if (objA == jm1Var) {
                                        return jm1Var;
                                    }
                                    rk6 rk6Var22 = (rk6) objA;
                                    rk6 rk6Var3 = rk6Var22 != null ? new rk6(fk6Var7.a, (Integer) null, 0L, 14) : rk6Var22;
                                    Integer num22 = qk6Var3.a.g;
                                    rk6VarA = rk6.a(rk6Var3, new Integer(num22 == null ? num22.intValue() : qk6Var3.b.size()), System.currentTimeMillis(), 0L, 9);
                                    this.p0 = fk6Var;
                                    this.m0 = (byte) 7;
                                    if (f6Var4.e(rk6VarA, this) == jm1Var) {
                                        return jm1Var;
                                    }
                                    if (tt3.o0(fk6Var.a, (String) serializable3)) {
                                        pk6 pk6Var = qk6Var3.a;
                                        nj6 nj6Var2 = pk6Var.a;
                                        boolean z = pk6Var.f;
                                        String str11 = nj6Var2.b;
                                        if (str11.length() == 0) {
                                            str11 = fk6Var.b;
                                        }
                                        String str12 = str11;
                                        String strB = xk1.b(nj6Var2.d);
                                        if (strB == null) {
                                            strB = fk6Var.d;
                                        }
                                        String str13 = strB;
                                        fv fvVar = nj6Var2.c;
                                        if (fvVar == null || (str = fvVar.a) == null) {
                                            str = fk6Var.c;
                                        }
                                        fk6 fk6Var8 = fk6Var;
                                        fk6 fk6VarA = fk6.a(fk6Var8, str12, str, str13, null, z, 0L, null, 2001);
                                        if (!fk6VarA.equals(fk6Var8)) {
                                            this.p0 = null;
                                            this.r0 = null;
                                            this.n0 = null;
                                            this.m0 = (byte) 8;
                                            if (f6Var4.d(fk6VarA, this) == jm1Var) {
                                                return jm1Var;
                                            }
                                        }
                                    }
                                    return dj9Var;
                                }
                            } else {
                                String str14 = fk6Var4.a;
                                int i10 = jm6Var3.b;
                                this.p0 = fk6Var3;
                                this.r0 = qk6Var;
                                this.n0 = f6Var2;
                                this.l0 = fk6Var4;
                                this.k0 = it3;
                                this.j0 = i2;
                                this.m0 = (byte) 3;
                                fk6Var5 = fk6Var4;
                                Iterator it11 = it3;
                                Object objV10 = sd0.V(this, new c6((byte) 0, i10, str10, str14), f6Var2.a, false, true);
                                if (objV10 != jm1Var) {
                                    objV10 = dj9Var2;
                                }
                                if (objV10 == jm1Var) {
                                    return jm1Var;
                                }
                                fk6Var6 = fk6Var3;
                                i3 = i2;
                                qk6Var2 = qk6Var;
                                f6Var3 = f6Var2;
                                it4 = it11;
                                i2 = i3;
                                fk6Var4 = fk6Var5;
                                it3 = it4;
                                f6Var2 = f6Var3;
                                qk6Var = qk6Var2;
                                fk6Var3 = fk6Var6;
                                i = i2;
                                if (!it3.hasNext()) {
                                }
                            }
                        }
                        break;
                    case 1:
                        x32.R(obj);
                        objV = obj;
                        fk6Var = (fk6) objV;
                        if (fk6Var != null) {
                        }
                        break;
                    case 2:
                        fk6Var = (fk6) this.p0;
                        x32.R(obj);
                        objE = obj;
                        List listK12 = i81.k1((Iterable) objE, new sp7((byte) 11));
                        List list5 = qk6Var3.b;
                        List list22 = qk6Var3.b;
                        arrayList = new ArrayList(j81.r0(list5, 10));
                        it = list5.iterator();
                        while (it.hasNext()) {
                        }
                        arrayList2 = new ArrayList(j81.r0(listK12, 10));
                        it2 = listK12.iterator();
                        while (it2.hasNext()) {
                        }
                        if (arrayList2.equals(arrayList)) {
                        }
                        break;
                    case 3:
                        i3 = this.j0;
                        Iterator it12 = this.k0;
                        fk6 fk6Var9 = (fk6) this.l0;
                        f6 f6Var5 = this.n0;
                        qk6 qk6Var4 = (qk6) this.r0;
                        fk6 fk6Var10 = (fk6) this.p0;
                        x32.R(obj);
                        fk6Var5 = fk6Var9;
                        fk6Var6 = fk6Var10;
                        qk6Var2 = qk6Var4;
                        f6Var3 = f6Var5;
                        it4 = it12;
                        i2 = i3;
                        fk6Var4 = fk6Var5;
                        it3 = it4;
                        f6Var2 = f6Var3;
                        qk6Var = qk6Var2;
                        fk6Var3 = fk6Var6;
                        i = i2;
                        if (!it3.hasNext()) {
                        }
                        break;
                    case 4:
                        arrayList3 = (ArrayList) this.l0;
                        fk6Var2 = (fk6) this.p0;
                        x32.R(obj);
                        dj9Var = dj9Var2;
                        f6Var = null;
                        if (!arrayList3.isEmpty()) {
                        }
                        fk6Var = fk6Var2;
                        r4 = f6Var;
                        String str9222 = fk6Var7.a;
                        this.p0 = fk6Var;
                        this.r0 = r4;
                        this.n0 = r4;
                        this.l0 = r4;
                        this.k0 = r4;
                        this.m0 = (byte) 6;
                        objA = f6Var4.a(str9222, this);
                        if (objA == jm1Var) {
                        }
                        rk6 rk6Var222 = (rk6) objA;
                        if (rk6Var222 != null) {
                        }
                        Integer num222 = qk6Var3.a.g;
                        rk6VarA = rk6.a(rk6Var3, new Integer(num222 == null ? num222.intValue() : qk6Var3.b.size()), System.currentTimeMillis(), 0L, 9);
                        this.p0 = fk6Var;
                        this.m0 = (byte) 7;
                        if (f6Var4.e(rk6VarA, this) == jm1Var) {
                        }
                        if (tt3.o0(fk6Var.a, (String) serializable3)) {
                        }
                        return dj9Var;
                    case 5:
                        fk6Var = (fk6) this.p0;
                        x32.R(obj);
                        dj9Var = dj9Var2;
                        r4 = 0;
                        String str92222 = fk6Var7.a;
                        this.p0 = fk6Var;
                        this.r0 = r4;
                        this.n0 = r4;
                        this.l0 = r4;
                        this.k0 = r4;
                        this.m0 = (byte) 6;
                        objA = f6Var4.a(str92222, this);
                        if (objA == jm1Var) {
                        }
                        rk6 rk6Var2222 = (rk6) objA;
                        if (rk6Var2222 != null) {
                        }
                        Integer num2222 = qk6Var3.a.g;
                        rk6VarA = rk6.a(rk6Var3, new Integer(num2222 == null ? num2222.intValue() : qk6Var3.b.size()), System.currentTimeMillis(), 0L, 9);
                        this.p0 = fk6Var;
                        this.m0 = (byte) 7;
                        if (f6Var4.e(rk6VarA, this) == jm1Var) {
                        }
                        if (tt3.o0(fk6Var.a, (String) serializable3)) {
                        }
                        return dj9Var;
                    case 6:
                        fk6Var = (fk6) this.p0;
                        x32.R(obj);
                        objA = obj;
                        dj9Var = dj9Var2;
                        rk6 rk6Var22222 = (rk6) objA;
                        if (rk6Var22222 != null) {
                        }
                        Integer num22222 = qk6Var3.a.g;
                        rk6VarA = rk6.a(rk6Var3, new Integer(num22222 == null ? num22222.intValue() : qk6Var3.b.size()), System.currentTimeMillis(), 0L, 9);
                        this.p0 = fk6Var;
                        this.m0 = (byte) 7;
                        if (f6Var4.e(rk6VarA, this) == jm1Var) {
                        }
                        if (tt3.o0(fk6Var.a, (String) serializable3)) {
                        }
                        return dj9Var;
                    case 7:
                        fk6Var = (fk6) this.p0;
                        x32.R(obj);
                        dj9Var = dj9Var2;
                        if (tt3.o0(fk6Var.a, (String) serializable3)) {
                        }
                        return dj9Var;
                    case 8:
                        x32.R(obj);
                        return dj9Var2;
                    default:
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            default:
                f6 f6Var6 = this.n0;
                switch (this.m0) {
                    case 0:
                        x32.R(obj);
                        it5 = ((List) this.p0).iterator();
                        i4 = 0;
                        while (it5.hasNext()) {
                            nj6 nj6Var3 = (nj6) it5.next();
                            if (!((Set) obj9).contains(nj6Var3.a)) {
                                String str15 = nj6Var3.a;
                                this.k0 = it5;
                                this.l0 = nj6Var3;
                                this.j0 = i4;
                                this.m0 = (byte) 1;
                                Iterator it13 = it5;
                                serializable = serializable3;
                                objV2 = sd0.V(this, new w5(str15, (byte) 8), f6Var6.a, true, false);
                                if (objV2 == jm1Var) {
                                    return jm1Var;
                                }
                                nj6Var = nj6Var3;
                                it6 = it13;
                                wm6 wm6Var = (wm6) objV2;
                                l = wm6Var == null ? wm6Var.f : null;
                                obj2 = obj6;
                                if (l != null) {
                                    obj3 = obj7;
                                    Long l5 = new Long(j - (i4 * 1000));
                                    i4++;
                                    l2 = l5;
                                } else {
                                    obj3 = obj7;
                                    l2 = l;
                                }
                                wm6 wm6VarA = wm6.a(xk1.j(nj6Var, wm6Var), null, null, null, null, l2, 0L, null, 223);
                                this.k0 = it6;
                                this.l0 = null;
                                this.j0 = i4;
                                this.m0 = (byte) 2;
                                objV3 = sd0.V(this, new y(f6Var6, wm6VarA, (byte) 5), f6Var6.a, false, true);
                                if (objV3 != jm1Var) {
                                    objV3 = dj9Var2;
                                }
                                if (objV3 != jm1Var) {
                                    return jm1Var;
                                }
                                it5 = it6;
                                obj6 = obj2;
                                serializable3 = serializable;
                                obj7 = obj3;
                                while (it5.hasNext()) {
                                }
                            }
                        }
                        serializable2 = serializable3;
                        obj4 = obj6;
                        obj5 = obj7;
                        it7 = ((List) this.r0).iterator();
                        if (it7.hasNext()) {
                            ytVar = (yt) it7.next();
                            String str16 = ytVar.a;
                            this.k0 = it7;
                            this.l0 = ytVar;
                            this.j0 = i4;
                            this.m0 = (byte) 3;
                            objV4 = sd0.V(this, new w5(str16, (byte) 1), f6Var6.a, true, false);
                            if (objV4 == jm1Var) {
                                return jm1Var;
                            }
                            int i11 = i4;
                            it8 = it7;
                            i5 = i11;
                            bu buVar2 = (bu) objV4;
                            l3 = buVar2 == null ? buVar2.e : null;
                            if (l3 == null) {
                                l3 = new Long(j - (i5 * 1000));
                                i5++;
                            }
                            bu buVarA = bu.a(xk1.h(ytVar, buVar2), null, null, false, l3, this.o0, false, 79);
                            this.k0 = it8;
                            this.l0 = ytVar;
                            this.j0 = i5;
                            this.m0 = (byte) 4;
                            objV6 = sd0.V(this, new y(f6Var6, buVarA, (byte) 4), f6Var6.a, false, true);
                            if (objV6 != jm1Var) {
                                objV6 = dj9Var2;
                            }
                            if (objV6 == jm1Var) {
                                return jm1Var;
                            }
                            String str17 = ytVar.a;
                            this.k0 = it8;
                            this.l0 = ytVar;
                            this.j0 = i5;
                            this.m0 = (byte) 5;
                            objV5 = sd0.V(this, new w5(str17, (byte) 3), f6Var6.a, true, false);
                            if (objV5 == jm1Var) {
                                return jm1Var;
                            }
                            Iterator it14 = it8;
                            i4 = i5;
                            it7 = it14;
                            duVar = (du) objV5;
                            if (duVar == null) {
                                duVar = new du(ytVar.a);
                            }
                            if (!duVar.c) {
                                du duVarA = du.a(duVar, null, null, 0L, 27);
                                this.k0 = it7;
                                this.l0 = null;
                                this.j0 = i4;
                                this.m0 = (byte) 6;
                                Object objV11 = sd0.V(this, new y(f6Var6, duVarA, (byte) 7), f6Var6.a, false, true);
                                if (objV11 == jm1Var) {
                                    if (dj9Var2 == jm1Var) {
                                        return jm1Var;
                                    }
                                } else if (dj9Var2 == jm1Var) {
                                }
                            }
                            if (it7.hasNext()) {
                                x2a x2aVar2 = (x2a) obj8;
                                if (x2aVar2 != null && x2aVar2.b && (x2aVar = (x2a) obj5) != null && x2aVar.b) {
                                    this.k0 = null;
                                    this.l0 = null;
                                    this.j0 = i4;
                                    this.m0 = (byte) 7;
                                    objV7 = sd0.V(this, new i3((byte) 28), f6Var6.a, true, false);
                                    if (objV7 == jm1Var) {
                                        return jm1Var;
                                    }
                                    it9 = ((List) objV7).iterator();
                                    i6 = i4;
                                    while (true) {
                                        byte b2 = 9;
                                        if (it9.hasNext()) {
                                            wm6 wm6Var2 = (wm6) it9.next();
                                            if (!((HashSet) obj4).contains(wm6Var2.a)) {
                                                String str18 = wm6Var2.a;
                                                this.k0 = it9;
                                                this.l0 = null;
                                                this.j0 = i6;
                                                this.m0 = (byte) 8;
                                                Object objV12 = sd0.V(this, new w5(str18, b2), f6Var6.a, false, true);
                                                if (objV12 != jm1Var) {
                                                    objV12 = dj9Var2;
                                                }
                                                if (objV12 == jm1Var) {
                                                    return jm1Var;
                                                }
                                            }
                                        } else {
                                            this.k0 = null;
                                            this.l0 = null;
                                            this.j0 = i6;
                                            this.m0 = (byte) 9;
                                            objV8 = sd0.V(this, new i3((byte) 27), f6Var6.a, true, false);
                                            if (objV8 == jm1Var) {
                                                return jm1Var;
                                            }
                                        }
                                    }
                                    it10 = ((List) objV8).iterator();
                                    while (it10.hasNext()) {
                                        str2 = (String) it10.next();
                                        if (!((HashSet) serializable2).contains(str2)) {
                                            this.k0 = it10;
                                            this.l0 = str2;
                                            this.j0 = i6;
                                            this.m0 = (byte) 10;
                                            objV9 = sd0.V(this, new w5(str2, (byte) 1), f6Var6.a, true, false);
                                            if (objV9 == jm1Var) {
                                                return jm1Var;
                                            }
                                            buVar = (bu) objV9;
                                            if (buVar == null) {
                                                if (0 != 0) {
                                                    this.k0 = it10;
                                                    this.l0 = null;
                                                    this.j0 = i6;
                                                    this.m0 = (byte) 11;
                                                    Object objV13 = sd0.V(this, new w5(str2, (byte) 6), f6Var6.a, false, true);
                                                    if (objV13 == jm1Var) {
                                                        if (dj9Var2 == jm1Var) {
                                                            return jm1Var;
                                                        }
                                                    } else if (dj9Var2 == jm1Var) {
                                                    }
                                                }
                                            } else if (buVar.e != null) {
                                            }
                                            while (it10.hasNext()) {
                                            }
                                        }
                                    }
                                }
                                return dj9Var2;
                            }
                        }
                        break;
                    case 1:
                        int i12 = this.j0;
                        nj6 nj6Var4 = (nj6) this.l0;
                        it6 = this.k0;
                        x32.R(obj);
                        serializable = serializable3;
                        nj6Var = nj6Var4;
                        i4 = i12;
                        objV2 = obj;
                        wm6 wm6Var3 = (wm6) objV2;
                        if (wm6Var3 == null) {
                        }
                        obj2 = obj6;
                        if (l != null) {
                        }
                        wm6 wm6VarA2 = wm6.a(xk1.j(nj6Var, wm6Var3), null, null, null, null, l2, 0L, null, 223);
                        this.k0 = it6;
                        this.l0 = null;
                        this.j0 = i4;
                        this.m0 = (byte) 2;
                        objV3 = sd0.V(this, new y(f6Var6, wm6VarA2, (byte) 5), f6Var6.a, false, true);
                        if (objV3 != jm1Var) {
                        }
                        if (objV3 != jm1Var) {
                        }
                        break;
                    case 2:
                        int i13 = this.j0;
                        Iterator it15 = this.k0;
                        x32.R(obj);
                        i4 = i13;
                        it5 = it15;
                        serializable = serializable3;
                        obj2 = obj6;
                        obj3 = obj7;
                        obj6 = obj2;
                        serializable3 = serializable;
                        obj7 = obj3;
                        while (it5.hasNext()) {
                        }
                        serializable2 = serializable3;
                        obj4 = obj6;
                        obj5 = obj7;
                        it7 = ((List) this.r0).iterator();
                        if (it7.hasNext()) {
                        }
                        break;
                    case 3:
                        i5 = this.j0;
                        ytVar = (yt) this.l0;
                        it8 = this.k0;
                        x32.R(obj);
                        serializable2 = serializable3;
                        obj4 = obj6;
                        obj5 = obj7;
                        objV4 = obj;
                        bu buVar22 = (bu) objV4;
                        if (buVar22 == null) {
                        }
                        if (l3 == null) {
                        }
                        bu buVarA2 = bu.a(xk1.h(ytVar, buVar22), null, null, false, l3, this.o0, false, 79);
                        this.k0 = it8;
                        this.l0 = ytVar;
                        this.j0 = i5;
                        this.m0 = (byte) 4;
                        objV6 = sd0.V(this, new y(f6Var6, buVarA2, (byte) 4), f6Var6.a, false, true);
                        if (objV6 != jm1Var) {
                        }
                        if (objV6 == jm1Var) {
                        }
                        String str172 = ytVar.a;
                        this.k0 = it8;
                        this.l0 = ytVar;
                        this.j0 = i5;
                        this.m0 = (byte) 5;
                        objV5 = sd0.V(this, new w5(str172, (byte) 3), f6Var6.a, true, false);
                        if (objV5 == jm1Var) {
                        }
                        break;
                    case 4:
                        i5 = this.j0;
                        ytVar = (yt) this.l0;
                        it8 = this.k0;
                        x32.R(obj);
                        serializable2 = serializable3;
                        obj4 = obj6;
                        obj5 = obj7;
                        String str1722 = ytVar.a;
                        this.k0 = it8;
                        this.l0 = ytVar;
                        this.j0 = i5;
                        this.m0 = (byte) 5;
                        objV5 = sd0.V(this, new w5(str1722, (byte) 3), f6Var6.a, true, false);
                        if (objV5 == jm1Var) {
                        }
                        break;
                    case 5:
                        int i14 = this.j0;
                        ytVar = (yt) this.l0;
                        Iterator it16 = this.k0;
                        x32.R(obj);
                        i4 = i14;
                        it7 = it16;
                        serializable2 = serializable3;
                        obj4 = obj6;
                        obj5 = obj7;
                        objV5 = obj;
                        duVar = (du) objV5;
                        if (duVar == null) {
                        }
                        if (!duVar.c) {
                        }
                        if (it7.hasNext()) {
                        }
                        break;
                    case 6:
                        int i15 = this.j0;
                        Iterator it17 = this.k0;
                        x32.R(obj);
                        i4 = i15;
                        serializable2 = serializable3;
                        obj4 = obj6;
                        obj5 = obj7;
                        it7 = it17;
                        if (it7.hasNext()) {
                        }
                        break;
                    case 7:
                        int i16 = this.j0;
                        x32.R(obj);
                        i4 = i16;
                        serializable2 = serializable3;
                        obj4 = obj6;
                        objV7 = obj;
                        it9 = ((List) objV7).iterator();
                        i6 = i4;
                        while (true) {
                            byte b22 = 9;
                            if (it9.hasNext()) {
                            }
                        }
                        it10 = ((List) objV8).iterator();
                        while (it10.hasNext()) {
                        }
                        return dj9Var2;
                    case 8:
                        i6 = this.j0;
                        it9 = this.k0;
                        x32.R(obj);
                        serializable2 = serializable3;
                        obj4 = obj6;
                        while (true) {
                            byte b222 = 9;
                            if (it9.hasNext()) {
                            }
                        }
                        it10 = ((List) objV8).iterator();
                        while (it10.hasNext()) {
                        }
                        return dj9Var2;
                    case 9:
                        i6 = this.j0;
                        x32.R(obj);
                        objV8 = obj;
                        serializable2 = serializable3;
                        it10 = ((List) objV8).iterator();
                        while (it10.hasNext()) {
                        }
                        return dj9Var2;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        i6 = this.j0;
                        String str19 = (String) this.l0;
                        Iterator it18 = this.k0;
                        x32.R(obj);
                        serializable2 = serializable3;
                        str2 = str19;
                        it10 = it18;
                        objV9 = obj;
                        buVar = (bu) objV9;
                        if (buVar == null) {
                        }
                        while (it10.hasNext()) {
                        }
                        return dj9Var2;
                    case DictionaryEntry.READING /* 11 */:
                        i6 = this.j0;
                        it10 = this.k0;
                        x32.R(obj);
                        serializable2 = serializable3;
                        while (it10.hasNext()) {
                        }
                        return dj9Var2;
                    default:
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw8(f6 f6Var, fk6 fk6Var, tj6 tj6Var, qk6 qk6Var, String str, long j, ek1 ek1Var) {
        super(1, ek1Var);
        this.t0 = f6Var;
        this.q0 = fk6Var;
        this.u0 = tj6Var;
        this.s0 = qk6Var;
        this.v0 = str;
        this.o0 = j;
    }
}
