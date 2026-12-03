package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jw8 extends vt8 implements h13 {
    public Iterator i0;
    public Object j0;
    public fk6 k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public Comparable o0;
    public Object p0;
    public int q0;
    public int r0;
    public int s0;
    public byte t0;
    public final /* synthetic */ f6 u0;
    public final /* synthetic */ x2a v0;
    public final /* synthetic */ Set w0;
    public final /* synthetic */ HashSet x0;
    public final /* synthetic */ ArrayList y0;
    public final /* synthetic */ long z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw8(f6 f6Var, x2a x2aVar, Set set, HashSet hashSet, ArrayList arrayList, long j, ek1 ek1Var) {
        super(1, ek1Var);
        this.u0 = f6Var;
        this.v0 = x2aVar;
        this.w0 = set;
        this.x0 = hashSet;
        this.y0 = arrayList;
        this.z0 = j;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        ArrayList arrayList = this.y0;
        long j = this.z0;
        return new jw8(this.u0, this.v0, this.w0, this.x0, arrayList, j, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x02bd, code lost:
    
        r1 = r11.iterator();
        r2 = r13;
        r13 = (defpackage.fk6) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x01bb, code lost:
    
        if (r1 == r12) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0329, code lost:
    
        if (r1 == r12) goto L194;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0339  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x03bc -> B:78:0x0333). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x0511 -> B:151:0x051b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:195:0x0617 -> B:196:0x061a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:197:0x061e -> B:151:0x051b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:198:0x0625 -> B:151:0x051b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x02f6 -> B:49:0x0264). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objV;
        Iterator it;
        Object obj2;
        List list;
        f6 f6Var;
        Iterator it2;
        Object objV2;
        Comparable comparable;
        Object obj3;
        Iterator it3;
        List list2;
        Iterator it4;
        f6 f6Var2;
        Object obj4;
        Object objV3;
        Integer num;
        Iterator it5;
        Iterator it6;
        fk6 fk6Var;
        Object objV4;
        Iterator it7;
        fk6 fk6Var2;
        Iterator it8;
        Iterator it9;
        int i;
        Object objV5;
        int i2;
        int i3;
        nj6 nj6Var;
        Object objB;
        Object objV6;
        Iterator it10;
        fk6 fk6Var3;
        f6 f6Var3;
        nj6 nj6Var2;
        Object objA;
        int i4;
        int i5;
        Iterator it11;
        int i6;
        fk6 fk6Var4;
        Iterator it12;
        nj6 nj6Var3;
        Iterator it13;
        int i7;
        int i8;
        fk6 fk6Var5;
        Iterator it14;
        Object objA2;
        nj6 nj6Var4;
        rk6 rk6VarA;
        fk6 fk6Var6;
        fk6 fk6Var7;
        List list3;
        rk6 rk6Var;
        Integer num2;
        rk6 rk6VarA2;
        Integer num3;
        String str;
        byte b = this.t0;
        dj9 dj9Var = dj9.a;
        Set set = this.w0;
        rw8 rw8Var = rw8.a;
        boolean z = false;
        f6 f6Var4 = this.u0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                x32.R(obj);
                this.t0 = (byte) 1;
                objV = sd0.V(this, new a6((byte) 6), f6Var4.a, true, false);
                break;
            case 1:
                x32.R(obj);
                objV = obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj5 : (Iterable) objV) {
                    String str2 = ((fk6) obj5).e;
                    Object arrayList = linkedHashMap.get(str2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(str2, arrayList);
                    }
                    ((List) arrayList).add(obj5);
                }
                it = linkedHashMap.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        list = (List) ((Map.Entry) it.next()).getValue();
                        if (list.size() >= 2) {
                            Iterator it15 = list.iterator();
                            if (!it15.hasNext()) {
                                ju1.p();
                                break;
                            } else {
                                Object next = it15.next();
                                if (it15.hasNext()) {
                                    String str3 = ((fk6) next).a;
                                    this.i0 = it;
                                    this.j0 = list;
                                    this.k0 = null;
                                    this.l0 = f6Var4;
                                    this.m0 = it15;
                                    this.n0 = next;
                                    this.o0 = null;
                                    this.p0 = null;
                                    this.t0 = (byte) 2;
                                    objV2 = sd0.V(this, new w5(str3, (byte) 12), f6Var4.a, true, z);
                                    if (objV2 != jm1Var) {
                                        it2 = it15;
                                        obj2 = next;
                                        f6Var = f6Var4;
                                    }
                                }
                                it5 = list2.iterator();
                                it6 = it;
                                fk6Var = (fk6) obj3;
                            }
                        }
                    } else if (this.v0.b && set != null) {
                        this.i0 = null;
                        this.j0 = null;
                        this.k0 = null;
                        this.l0 = null;
                        this.m0 = null;
                        this.n0 = null;
                        this.o0 = null;
                        this.p0 = null;
                        this.t0 = (byte) 5;
                        objV4 = sd0.V(this, new a6((byte) 6), f6Var4.a, true, false);
                        break;
                    }
                }
                Integer num4 = new Integer(((Number) objV2).intValue());
                it3 = it2;
                f6 f6Var5 = f6Var;
                list2 = list;
                it4 = it;
                comparable = num4;
                obj3 = obj2;
                Object next2 = it3.next();
                String str4 = ((fk6) next2).a;
                this.i0 = it4;
                this.j0 = list2;
                this.k0 = null;
                this.l0 = f6Var5;
                this.m0 = it3;
                this.n0 = obj3;
                this.o0 = comparable;
                this.p0 = next2;
                this.t0 = (byte) 3;
                f6Var2 = f6Var5;
                objV3 = sd0.V(this, new w5(str4, (byte) 12), f6Var5.a, true, false);
                if (objV3 != jm1Var) {
                    obj4 = next2;
                    num = new Integer(((Number) objV3).intValue());
                    if (comparable.compareTo(num) < 0) {
                        obj3 = obj4;
                        comparable = num;
                    }
                    if (it3.hasNext()) {
                        Iterator it16 = it4;
                        it5 = list2.iterator();
                        it6 = it16;
                        fk6Var = (fk6) obj3;
                        while (it5.hasNext()) {
                            fk6 fk6Var8 = (fk6) it5.next();
                            if (!tt3.o0(fk6Var8.a, fk6Var.a)) {
                                String str5 = fk6Var8.a;
                                this.i0 = it6;
                                this.j0 = null;
                                this.k0 = fk6Var;
                                this.l0 = it5;
                                this.m0 = null;
                                this.n0 = null;
                                this.o0 = null;
                                this.p0 = null;
                                this.t0 = (byte) 4;
                                if (rw8Var.b(f6Var4, str5, this) == jm1Var) {
                                    break;
                                }
                            }
                        }
                        it = it6;
                        z = false;
                        while (true) {
                            if (it.hasNext()) {
                            }
                        }
                        Integer num42 = new Integer(((Number) objV2).intValue());
                        it3 = it2;
                        f6 f6Var52 = f6Var;
                        list2 = list;
                        it4 = it;
                        comparable = num42;
                        obj3 = obj2;
                        Object next22 = it3.next();
                        String str42 = ((fk6) next22).a;
                        this.i0 = it4;
                        this.j0 = list2;
                        this.k0 = null;
                        this.l0 = f6Var52;
                        this.m0 = it3;
                        this.n0 = obj3;
                        this.o0 = comparable;
                        this.p0 = next22;
                        this.t0 = (byte) 3;
                        f6Var2 = f6Var52;
                        objV3 = sd0.V(this, new w5(str42, (byte) 12), f6Var52.a, true, false);
                        if (objV3 != jm1Var) {
                        }
                    } else {
                        f6Var52 = f6Var2;
                        Object next222 = it3.next();
                        String str422 = ((fk6) next222).a;
                        this.i0 = it4;
                        this.j0 = list2;
                        this.k0 = null;
                        this.l0 = f6Var52;
                        this.m0 = it3;
                        this.n0 = obj3;
                        this.o0 = comparable;
                        this.p0 = next222;
                        this.t0 = (byte) 3;
                        f6Var2 = f6Var52;
                        objV3 = sd0.V(this, new w5(str422, (byte) 12), f6Var52.a, true, false);
                        if (objV3 != jm1Var) {
                        }
                    }
                }
                break;
            case 2:
                obj2 = this.n0;
                Iterator it17 = (Iterator) this.m0;
                f6 f6Var6 = (f6) this.l0;
                list = (List) this.j0;
                it = this.i0;
                x32.R(obj);
                f6Var = f6Var6;
                it2 = it17;
                objV2 = obj;
                Integer num422 = new Integer(((Number) objV2).intValue());
                it3 = it2;
                f6 f6Var522 = f6Var;
                list2 = list;
                it4 = it;
                comparable = num422;
                obj3 = obj2;
                Object next2222 = it3.next();
                String str4222 = ((fk6) next2222).a;
                this.i0 = it4;
                this.j0 = list2;
                this.k0 = null;
                this.l0 = f6Var522;
                this.m0 = it3;
                this.n0 = obj3;
                this.o0 = comparable;
                this.p0 = next2222;
                this.t0 = (byte) 3;
                f6Var2 = f6Var522;
                objV3 = sd0.V(this, new w5(str4222, (byte) 12), f6Var522.a, true, false);
                if (objV3 != jm1Var) {
                }
                break;
            case 3:
                Object obj6 = this.p0;
                comparable = this.o0;
                obj3 = this.n0;
                it3 = (Iterator) this.m0;
                f6 f6Var7 = (f6) this.l0;
                list2 = (List) this.j0;
                it4 = this.i0;
                x32.R(obj);
                f6Var2 = f6Var7;
                obj4 = obj6;
                objV3 = obj;
                num = new Integer(((Number) objV3).intValue());
                if (comparable.compareTo(num) < 0) {
                }
                if (it3.hasNext()) {
                }
                break;
            case 4:
                it5 = (Iterator) this.l0;
                fk6Var = this.k0;
                Iterator it18 = this.i0;
                x32.R(obj);
                it6 = it18;
                while (it5.hasNext()) {
                }
                it = it6;
                z = false;
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                Integer num4222 = new Integer(((Number) objV2).intValue());
                it3 = it2;
                f6 f6Var5222 = f6Var;
                list2 = list;
                it4 = it;
                comparable = num4222;
                obj3 = obj2;
                Object next22222 = it3.next();
                String str42222 = ((fk6) next22222).a;
                this.i0 = it4;
                this.j0 = list2;
                this.k0 = null;
                this.l0 = f6Var5222;
                this.m0 = it3;
                this.n0 = obj3;
                this.o0 = comparable;
                this.p0 = next22222;
                this.t0 = (byte) 3;
                f6Var2 = f6Var5222;
                objV3 = sd0.V(this, new w5(str42222, (byte) 12), f6Var5222.a, true, false);
                if (objV3 != jm1Var) {
                }
                break;
            case 5:
                x32.R(obj);
                objV4 = obj;
                it7 = ((List) objV4).iterator();
                while (it7.hasNext()) {
                    fk6 fk6Var9 = (fk6) it7.next();
                    String str6 = fk6Var9.e;
                    String str7 = fk6Var9.a;
                    if (str6 != null && !this.x0.contains(str6) && set.contains(str6) && !uv8.a.contains(str6)) {
                        if (tt3.o0(str7, str6)) {
                            this.i0 = it7;
                            this.j0 = null;
                            this.k0 = null;
                            this.t0 = (byte) 6;
                            if (rw8Var.b(f6Var4, str7, this) == jm1Var) {
                                break;
                            }
                        } else {
                            this.i0 = it7;
                            this.j0 = fk6Var9;
                            this.k0 = null;
                            this.t0 = (byte) 7;
                            Object objV7 = sd0.V(this, new w5(str7, (byte) 14), f6Var4.a, false, true);
                            if (objV7 != jm1Var) {
                                objV7 = dj9Var;
                            }
                            if (objV7 != jm1Var) {
                                it8 = it7;
                                fk6Var2 = fk6Var9;
                                String str8 = fk6Var2.a;
                                this.i0 = it8;
                                this.j0 = null;
                                this.k0 = null;
                                this.t0 = (byte) 8;
                                objV5 = sd0.V(this, new w5(str8, (byte) 18), f6Var4.a, false, true);
                                if (objV5 != jm1Var) {
                                    objV5 = dj9Var;
                                }
                                if (objV5 != jm1Var) {
                                    it7 = it8;
                                    while (it7.hasNext()) {
                                    }
                                }
                            }
                        }
                    }
                }
                it9 = this.y0.iterator();
                i = 0;
                if (!it9.hasNext()) {
                    i3 = i + 1;
                    nj6 nj6Var5 = (nj6) it9.next();
                    String str9 = nj6Var5.a;
                    this.i0 = it9;
                    this.j0 = nj6Var5;
                    this.k0 = null;
                    this.l0 = null;
                    this.m0 = null;
                    this.n0 = null;
                    this.o0 = null;
                    this.p0 = null;
                    this.q0 = i3;
                    this.r0 = i;
                    this.t0 = (byte) 9;
                    objB = f6Var4.b(str9, this);
                    if (objB != jm1Var) {
                        nj6Var = nj6Var5;
                        i2 = i;
                        list3 = (List) objB;
                        if (list3.isEmpty()) {
                            Iterator it19 = list3.iterator();
                            nj6Var3 = nj6Var;
                            it13 = it9;
                            it12 = it19;
                            i = i3;
                            if (!it12.hasNext()) {
                                fk6 fk6Var10 = (fk6) it12.next();
                                if (tt3.o0(fk6Var10.a, nj6Var3.a)) {
                                    String str10 = nj6Var3.b;
                                    if (str10.length() == 0) {
                                        str10 = fk6Var10.b;
                                    }
                                    String str11 = str10;
                                    String strB = xk1.b(nj6Var3.d);
                                    if (strB == null) {
                                        strB = fk6Var10.d;
                                    }
                                    String str12 = strB;
                                    fv fvVar = nj6Var3.c;
                                    if (fvVar == null || (str = fvVar.a) == null) {
                                        str = fk6Var10.c;
                                    }
                                    fk6 fk6VarA = fk6.a(fk6Var10, str11, str, str12, null, false, 0L, null, 2033);
                                    fk6Var4 = fk6Var10;
                                    if (!fk6VarA.equals(fk6Var4)) {
                                        this.i0 = it13;
                                        this.j0 = nj6Var3;
                                        this.k0 = null;
                                        this.l0 = it12;
                                        this.m0 = fk6Var4;
                                        this.n0 = null;
                                        this.q0 = i;
                                        this.r0 = i2;
                                        this.t0 = (byte) 14;
                                        if (f6Var4.d(fk6VarA, this) != jm1Var) {
                                            i6 = i;
                                            i = i6;
                                            Iterator it20 = it12;
                                            fk6Var5 = fk6Var4;
                                            num3 = nj6Var3.g;
                                            if (num3 != null) {
                                                int iIntValue = num3.intValue();
                                                String str13 = fk6Var5.a;
                                                this.i0 = it13;
                                                this.j0 = nj6Var3;
                                                this.k0 = null;
                                                this.l0 = it20;
                                                this.m0 = fk6Var5;
                                                this.n0 = null;
                                                this.q0 = i;
                                                this.r0 = i2;
                                                this.s0 = iIntValue;
                                                this.t0 = (byte) 15;
                                                objA2 = f6Var4.a(str13, this);
                                                if (objA2 != jm1Var) {
                                                    i8 = i2;
                                                    i7 = iIntValue;
                                                    nj6Var4 = nj6Var3;
                                                    it14 = it20;
                                                    rk6Var = (rk6) objA2;
                                                    if (rk6Var == null) {
                                                        rk6Var = new rk6(fk6Var5.a, (Integer) null, 0L, 14);
                                                    }
                                                    num2 = rk6Var.b;
                                                    if (num2 != null && num2.intValue() == i7) {
                                                        i2 = i8;
                                                        it12 = it14;
                                                        nj6Var3 = nj6Var4;
                                                        if (!it12.hasNext()) {
                                                            it9 = it13;
                                                            if (!it9.hasNext()) {
                                                            }
                                                        }
                                                    } else {
                                                        rk6VarA2 = rk6.a(rk6Var, new Integer(i7), 0L, 0L, 13);
                                                        this.i0 = it13;
                                                        this.j0 = nj6Var4;
                                                        this.k0 = null;
                                                        this.l0 = it14;
                                                        this.m0 = null;
                                                        this.n0 = null;
                                                        this.q0 = i;
                                                        this.r0 = i8;
                                                        this.s0 = i7;
                                                        this.t0 = (byte) 16;
                                                        if (f6Var4.e(rk6VarA2, this) != jm1Var) {
                                                            i2 = i8;
                                                            it12 = it14;
                                                            nj6Var3 = nj6Var4;
                                                            if (!it12.hasNext()) {
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                it12 = it20;
                                                if (!it12.hasNext()) {
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    fk6Var4 = fk6Var10;
                                }
                                Iterator it202 = it12;
                                fk6Var5 = fk6Var4;
                                num3 = nj6Var3.g;
                                if (num3 != null) {
                                }
                            }
                        } else {
                            String str14 = nj6Var.a;
                            this.i0 = it9;
                            this.j0 = nj6Var;
                            this.k0 = null;
                            this.q0 = i3;
                            this.r0 = i2;
                            this.t0 = (byte) 10;
                            objV6 = sd0.V(this, new w5(str14, (byte) 17), f6Var4.a, true, false);
                            if (objV6 != jm1Var) {
                                it10 = it9;
                                fk6Var6 = (fk6) objV6;
                                if (fk6Var6 == null) {
                                    String str15 = nj6Var.a;
                                    String str16 = nj6Var.b;
                                    if (str16.length() == 0) {
                                        str16 = fk6Var6.b;
                                    }
                                    String str17 = str16;
                                    String strB2 = xk1.b(nj6Var.d);
                                    if (strB2 == null) {
                                        strB2 = fk6Var6.d;
                                    }
                                    fk6Var7 = fk6.a(fk6Var6, str17, null, strB2, str15, false, 0L, null, 2021);
                                } else {
                                    String str18 = nj6Var.a;
                                    String str19 = nj6Var.b;
                                    fv fvVar2 = nj6Var.c;
                                    String str20 = fvVar2 != null ? fvVar2.a : null;
                                    String strB3 = xk1.b(nj6Var.d);
                                    String str21 = nj6Var.a;
                                    long j = this.z0 - (i2 * 1000);
                                    fk6Var7 = new fk6(str18, str19, str20, strB3, str21, false, false, j, j, null, null, 1600);
                                }
                                this.i0 = it10;
                                this.j0 = nj6Var;
                                this.k0 = null;
                                this.l0 = null;
                                this.m0 = fk6Var7;
                                this.q0 = i3;
                                this.r0 = i2;
                                this.t0 = (byte) 11;
                                if (f6Var4.d(fk6Var7, this) != jm1Var) {
                                    fk6Var3 = fk6Var7;
                                    String str22 = fk6Var3.a;
                                    this.i0 = it10;
                                    this.j0 = nj6Var;
                                    this.k0 = null;
                                    this.l0 = null;
                                    this.m0 = fk6Var3;
                                    this.n0 = f6Var4;
                                    this.q0 = i3;
                                    this.r0 = i2;
                                    this.t0 = (byte) 12;
                                    objA = f6Var4.a(str22, this);
                                    if (objA != jm1Var) {
                                        i4 = i2;
                                        i5 = i3;
                                        it11 = it10;
                                        nj6Var2 = nj6Var;
                                        f6Var3 = f6Var4;
                                        rk6 rk6Var2 = (rk6) objA;
                                        rk6VarA = rk6.a(rk6Var2 != null ? new rk6(fk6Var3.a, (Integer) null, 0L, 14) : rk6Var2, nj6Var2.g, 0L, 0L, 13);
                                        this.i0 = it11;
                                        this.j0 = null;
                                        this.k0 = null;
                                        this.l0 = null;
                                        this.m0 = null;
                                        this.n0 = null;
                                        this.q0 = i5;
                                        this.r0 = i4;
                                        this.t0 = (byte) 13;
                                        if (f6Var3.e(rk6VarA, this) != jm1Var) {
                                            i = i5;
                                            it9 = it11;
                                            if (!it9.hasNext()) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 6:
                it7 = this.i0;
                x32.R(obj);
                while (it7.hasNext()) {
                }
                it9 = this.y0.iterator();
                i = 0;
                if (!it9.hasNext()) {
                }
                break;
            case 7:
                fk6Var2 = (fk6) this.j0;
                it8 = this.i0;
                x32.R(obj);
                String str82 = fk6Var2.a;
                this.i0 = it8;
                this.j0 = null;
                this.k0 = null;
                this.t0 = (byte) 8;
                objV5 = sd0.V(this, new w5(str82, (byte) 18), f6Var4.a, false, true);
                if (objV5 != jm1Var) {
                }
                if (objV5 != jm1Var) {
                }
                break;
            case 8:
                it7 = this.i0;
                x32.R(obj);
                while (it7.hasNext()) {
                }
                it9 = this.y0.iterator();
                i = 0;
                if (!it9.hasNext()) {
                }
                break;
            case 9:
                i2 = this.r0;
                i3 = this.q0;
                nj6Var = (nj6) this.j0;
                it9 = this.i0;
                x32.R(obj);
                objB = obj;
                list3 = (List) objB;
                if (list3.isEmpty()) {
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                i2 = this.r0;
                i3 = this.q0;
                nj6Var = (nj6) this.j0;
                it9 = this.i0;
                x32.R(obj);
                objV6 = obj;
                it10 = it9;
                fk6Var6 = (fk6) objV6;
                if (fk6Var6 == null) {
                }
                this.i0 = it10;
                this.j0 = nj6Var;
                this.k0 = null;
                this.l0 = null;
                this.m0 = fk6Var7;
                this.q0 = i3;
                this.r0 = i2;
                this.t0 = (byte) 11;
                if (f6Var4.d(fk6Var7, this) != jm1Var) {
                }
                break;
            case DictionaryEntry.READING /* 11 */:
                i2 = this.r0;
                i3 = this.q0;
                fk6 fk6Var11 = (fk6) this.m0;
                nj6 nj6Var6 = (nj6) this.j0;
                it10 = this.i0;
                x32.R(obj);
                fk6Var3 = fk6Var11;
                nj6Var = nj6Var6;
                String str222 = fk6Var3.a;
                this.i0 = it10;
                this.j0 = nj6Var;
                this.k0 = null;
                this.l0 = null;
                this.m0 = fk6Var3;
                this.n0 = f6Var4;
                this.q0 = i3;
                this.r0 = i2;
                this.t0 = (byte) 12;
                objA = f6Var4.a(str222, this);
                if (objA != jm1Var) {
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                int i9 = this.r0;
                int i10 = this.q0;
                f6Var3 = (f6) this.n0;
                fk6Var3 = (fk6) this.m0;
                nj6Var2 = (nj6) this.j0;
                Iterator it21 = this.i0;
                x32.R(obj);
                objA = obj;
                i4 = i9;
                i5 = i10;
                it11 = it21;
                rk6 rk6Var22 = (rk6) objA;
                rk6VarA = rk6.a(rk6Var22 != null ? new rk6(fk6Var3.a, (Integer) null, 0L, 14) : rk6Var22, nj6Var2.g, 0L, 0L, 13);
                this.i0 = it11;
                this.j0 = null;
                this.k0 = null;
                this.l0 = null;
                this.m0 = null;
                this.n0 = null;
                this.q0 = i5;
                this.r0 = i4;
                this.t0 = (byte) 13;
                if (f6Var3.e(rk6VarA, this) != jm1Var) {
                }
                break;
            case 13:
                int i11 = this.q0;
                Iterator it22 = this.i0;
                x32.R(obj);
                i = i11;
                it9 = it22;
                if (!it9.hasNext()) {
                }
                break;
            case 14:
                i2 = this.r0;
                i6 = this.q0;
                fk6Var4 = (fk6) this.m0;
                it12 = (Iterator) this.l0;
                nj6Var3 = (nj6) this.j0;
                Iterator it23 = this.i0;
                x32.R(obj);
                it13 = it23;
                i = i6;
                Iterator it2022 = it12;
                fk6Var5 = fk6Var4;
                num3 = nj6Var3.g;
                if (num3 != null) {
                }
                break;
            case 15:
                i7 = this.s0;
                i8 = this.r0;
                int i12 = this.q0;
                fk6Var5 = (fk6) this.m0;
                it14 = (Iterator) this.l0;
                nj6 nj6Var7 = (nj6) this.j0;
                Iterator it24 = this.i0;
                x32.R(obj);
                objA2 = obj;
                i = i12;
                nj6Var4 = nj6Var7;
                it13 = it24;
                rk6Var = (rk6) objA2;
                if (rk6Var == null) {
                }
                num2 = rk6Var.b;
                if (num2 != null) {
                    i2 = i8;
                    it12 = it14;
                    nj6Var3 = nj6Var4;
                    if (!it12.hasNext()) {
                    }
                    break;
                }
                rk6VarA2 = rk6.a(rk6Var, new Integer(i7), 0L, 0L, 13);
                this.i0 = it13;
                this.j0 = nj6Var4;
                this.k0 = null;
                this.l0 = it14;
                this.m0 = null;
                this.n0 = null;
                this.q0 = i;
                this.r0 = i8;
                this.s0 = i7;
                this.t0 = (byte) 16;
                if (f6Var4.e(rk6VarA2, this) != jm1Var) {
                }
                break;
            case 16:
                i2 = this.r0;
                int i13 = this.q0;
                Iterator it25 = (Iterator) this.l0;
                nj6 nj6Var8 = (nj6) this.j0;
                Iterator it26 = this.i0;
                x32.R(obj);
                i = i13;
                it13 = it26;
                nj6Var3 = nj6Var8;
                it12 = it25;
                if (!it12.hasNext()) {
                }
                break;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                break;
        }
        return null;
    }
}
