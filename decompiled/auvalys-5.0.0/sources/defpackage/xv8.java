package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xv8 extends vt8 implements h13 {
    public final /* synthetic */ byte i0 = 0;
    public int j0;
    public Object k0;
    public byte l0;
    public final /* synthetic */ f6 m0;
    public final /* synthetic */ long n0;
    public final /* synthetic */ HashSet o0;
    public Object p0;
    public Object q0;
    public final /* synthetic */ Object r0;
    public final /* synthetic */ Object s0;
    public final /* synthetic */ Object t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv8(bq bqVar, ArrayList arrayList, f6 f6Var, long j, x2a x2aVar, HashSet hashSet, ek1 ek1Var) {
        super(1, ek1Var);
        this.r0 = bqVar;
        this.s0 = arrayList;
        this.m0 = f6Var;
        this.n0 = j;
        this.t0 = x2aVar;
        this.o0 = hashSet;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.t0;
        Object obj3 = this.s0;
        Object obj4 = this.r0;
        switch (b) {
            case 0:
                bq bqVar = (bq) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                x2a x2aVar = (x2a) obj2;
                HashSet hashSet = this.o0;
                return new xv8(bqVar, arrayList, this.m0, this.n0, x2aVar, hashSet, (ek1) obj).q(dj9Var);
            default:
                List list = (List) obj4;
                qk6 qk6Var = (qk6) obj3;
                Set set = (Set) obj2;
                HashSet hashSet2 = this.o0;
                return new xv8(list, this.m0, this.n0, qk6Var, set, hashSet2, (ek1) obj).q(dj9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x00e9, code lost:
    
        r6 = r3;
        r15 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0284  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x02eb -> B:66:0x018f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x02f1 -> B:66:0x018f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00e0 -> B:32:0x00e5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x027d -> B:93:0x027e). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Map mapB;
        Iterator it;
        int i;
        yt ytVar;
        Map map;
        Object objV;
        Long l;
        long j;
        Object obj2;
        Object objV2;
        Object objV3;
        HashSet hashSetQ1;
        Object objV4;
        HashSet hashSet;
        Iterator it2;
        int i2;
        Iterator it3;
        int i3;
        oc9 oc9Var;
        Object objV5;
        xb8 xb8Var;
        Object obj3;
        Object obj4;
        Object objV6;
        Set set;
        Iterator it4;
        int i4;
        byte b = this.i0;
        HashSet hashSet2 = this.o0;
        Object obj5 = this.t0;
        Object obj6 = this.s0;
        long j2 = this.n0;
        Object obj7 = this.r0;
        jm1 jm1Var = jm1.X;
        f6 f6Var = this.m0;
        dj9 dj9Var = dj9.a;
        Object obj8 = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                Object obj9 = obj5;
                ArrayList arrayList = (ArrayList) obj6;
                byte b3 = this.l0;
                if (b3 != 0) {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                if (b3 != 4) {
                                    if (b3 == 5) {
                                        i2 = this.j0;
                                        it2 = (Iterator) this.q0;
                                        hashSet = (HashSet) this.k0;
                                        x32.R(obj);
                                        while (it2.hasNext()) {
                                            String str = ((bu) it2.next()).a;
                                            if (hashSet2.contains(str) || hashSet.contains(str)) {
                                                while (it2.hasNext()) {
                                                }
                                            } else if (zp8.N(str, "UC", false)) {
                                                this.p0 = null;
                                                this.k0 = hashSet;
                                                this.q0 = it2;
                                                this.j0 = i2;
                                                this.l0 = (byte) 5;
                                                Object objV7 = sd0.V(this, new w5(str, (byte) 6), f6Var.a, false, true);
                                                if (objV7 != jm1Var) {
                                                    objV7 = dj9Var;
                                                }
                                                if (objV7 == jm1Var) {
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    } else {
                                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                                        break;
                                    }
                                } else {
                                    int i5 = this.j0;
                                    hashSetQ1 = (HashSet) this.k0;
                                    x32.R(obj);
                                    i = i5;
                                    objV4 = obj;
                                    hashSet = hashSetQ1;
                                    it2 = ((List) objV4).iterator();
                                    i2 = i;
                                    while (it2.hasNext()) {
                                    }
                                }
                            } else {
                                int i6 = this.j0;
                                x32.R(obj);
                                i = i6;
                                objV3 = obj;
                                hashSetQ1 = i81.q1((Iterable) objV3);
                                this.p0 = null;
                                this.k0 = hashSetQ1;
                                this.j0 = i;
                                this.l0 = (byte) 4;
                                objV4 = sd0.V(this, new a6((byte) 2), f6Var.a, true, false);
                                if (objV4 == jm1Var) {
                                }
                                hashSet = hashSetQ1;
                                it2 = ((List) objV4).iterator();
                                i2 = i;
                                while (it2.hasNext()) {
                                }
                            }
                        } else {
                            int i7 = this.j0;
                            it = (Iterator) this.k0;
                            Map map2 = (Map) this.p0;
                            x32.R(obj);
                            i = i7;
                            mapB = map2;
                            j = j2;
                            obj2 = obj9;
                            obj9 = obj2;
                            j2 = j;
                            if (it.hasNext()) {
                                ytVar = (yt) it.next();
                                String str2 = ytVar.a;
                                this.p0 = mapB;
                                this.k0 = it;
                                this.q0 = ytVar;
                                this.j0 = i;
                                this.l0 = (byte) 1;
                                Map map3 = mapB;
                                objV = sd0.V(this, new w5(str2, b2), f6Var.a, true, false);
                                if (objV != jm1Var) {
                                    map = map3;
                                    bu buVar = (bu) objV;
                                    l = buVar == null ? buVar.e : null;
                                    j = j2;
                                    obj2 = obj9;
                                    if (l == null) {
                                        l = new Long(j - (i * 1000));
                                        i++;
                                    }
                                    du6 du6Var = zt.a;
                                    bu buVarA = bu.a(xk1.h(ytVar, buVar), zt.a(map, ytVar.a, ytVar.b), null, false, l, this.n0, false, 77);
                                    this.p0 = map;
                                    this.k0 = it;
                                    this.q0 = null;
                                    this.j0 = i;
                                    this.l0 = (byte) 2;
                                    objV2 = sd0.V(this, new y(f6Var, buVarA, (byte) 4), f6Var.a, false, true);
                                    if (objV2 != jm1Var) {
                                        objV2 = dj9Var;
                                    }
                                    if (objV2 == jm1Var) {
                                        mapB = map;
                                        obj9 = obj2;
                                        j2 = j;
                                        if (it.hasNext()) {
                                            if (((x2a) obj9).b && !arrayList.isEmpty()) {
                                                this.p0 = null;
                                                this.k0 = null;
                                                this.q0 = null;
                                                this.j0 = i;
                                                this.l0 = (byte) 3;
                                                objV3 = sd0.V(this, new i3((byte) 27), f6Var.a, true, false);
                                                if (objV3 == jm1Var) {
                                                }
                                                hashSetQ1 = i81.q1((Iterable) objV3);
                                                this.p0 = null;
                                                this.k0 = hashSetQ1;
                                                this.j0 = i;
                                                this.l0 = (byte) 4;
                                                objV4 = sd0.V(this, new a6((byte) 2), f6Var.a, true, false);
                                                if (objV4 == jm1Var) {
                                                }
                                                hashSet = hashSetQ1;
                                                it2 = ((List) objV4).iterator();
                                                i2 = i;
                                                while (it2.hasNext()) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        int i8 = this.j0;
                        yt ytVar2 = (yt) this.q0;
                        Iterator it5 = (Iterator) this.k0;
                        Map map4 = (Map) this.p0;
                        x32.R(obj);
                        map = map4;
                        ytVar = ytVar2;
                        it = it5;
                        i = i8;
                        objV = obj;
                        bu buVar2 = (bu) objV;
                        if (buVar2 == null) {
                        }
                        j = j2;
                        obj2 = obj9;
                        if (l == null) {
                        }
                        du6 du6Var2 = zt.a;
                        bu buVarA2 = bu.a(xk1.h(ytVar, buVar2), zt.a(map, ytVar.a, ytVar.b), null, false, l, this.n0, false, 77);
                        this.p0 = map;
                        this.k0 = it;
                        this.q0 = null;
                        this.j0 = i;
                        this.l0 = (byte) 2;
                        objV2 = sd0.V(this, new y(f6Var, buVarA2, (byte) 4), f6Var.a, false, true);
                        if (objV2 != jm1Var) {
                        }
                        if (objV2 == jm1Var) {
                        }
                    }
                } else {
                    x32.R(obj);
                    du6 du6Var3 = zt.a;
                    mapB = zt.b(((bq) obj7).e);
                    it = arrayList.iterator();
                    i = 0;
                    if (it.hasNext()) {
                    }
                }
                break;
            default:
                byte b4 = this.l0;
                if (b4 != 0) {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            if (b4 == 3) {
                                i4 = this.j0;
                                it4 = (Iterator) this.q0;
                                f6 f6Var2 = (f6) this.k0;
                                x32.R(obj);
                                f6Var = f6Var2;
                                while (it4.hasNext()) {
                                    List list = (List) it4.next();
                                    this.p0 = null;
                                    this.k0 = f6Var;
                                    this.q0 = it4;
                                    this.j0 = i4;
                                    this.l0 = (byte) 3;
                                    f6Var.getClass();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("UPDATE song SET likedAt = NULL WHERE id IN (");
                                    Object objV8 = sd0.V(this, new z5(fo0.q(list, sb, ")"), list, (byte) 0), f6Var.a, false, true);
                                    if (objV8 != jm1Var) {
                                        objV8 = dj9Var;
                                    }
                                    if (objV8 == jm1Var) {
                                        break;
                                    }
                                }
                                break;
                            } else {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                break;
                            }
                        } else {
                            int i9 = this.j0;
                            Iterator it6 = (Iterator) this.p0;
                            x32.R(obj);
                            obj3 = obj5;
                            obj4 = obj6;
                            Iterator it7 = it6;
                            i3 = i9 + 1;
                            it3 = it7;
                            obj5 = obj3;
                            obj6 = obj4;
                            obj8 = null;
                            if (it3.hasNext()) {
                                oc9Var = (oc9) it3.next();
                                String str3 = oc9Var.a;
                                this.p0 = it3;
                                this.k0 = oc9Var;
                                this.q0 = obj8;
                                this.j0 = i3;
                                this.l0 = (byte) 1;
                                Iterator it8 = it3;
                                objV5 = sd0.V(this, new w5(str3, (byte) 5), f6Var.a, true, false);
                                if (objV5 != jm1Var) {
                                    it3 = it8;
                                    xb8Var = (xb8) objV5;
                                    if (xb8Var != null && xb8Var.k == null) {
                                        String str4 = oc9Var.a;
                                        obj3 = obj5;
                                        obj4 = obj6;
                                        Long l2 = new Long(j2 - (i3 * 1000));
                                        this.p0 = it3;
                                        this.k0 = null;
                                        this.q0 = null;
                                        this.j0 = i3;
                                        this.l0 = (byte) 2;
                                        objV6 = sd0.V(this, new b6(l2, str4, (byte) 1), f6Var.a, false, true);
                                        if (objV6 != jm1Var) {
                                            objV6 = dj9Var;
                                        }
                                        if (objV6 == jm1Var) {
                                            int i10 = i3;
                                            it6 = it3;
                                            i9 = i10;
                                            Iterator it72 = it6;
                                            i3 = i9 + 1;
                                            it3 = it72;
                                            obj5 = obj3;
                                            obj6 = obj4;
                                            obj8 = null;
                                            if (it3.hasNext()) {
                                                Object obj10 = obj5;
                                                if (((qk6) obj6).c && (set = (Set) obj10) != null) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    for (Object obj11 : set) {
                                                        if (!hashSet2.contains((String) obj11)) {
                                                            arrayList2.add(obj11);
                                                        }
                                                    }
                                                    it4 = i81.C0(arrayList2, 500).iterator();
                                                    i4 = i3;
                                                    while (it4.hasNext()) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        obj3 = obj5;
                                        obj4 = obj6;
                                        obj5 = obj3;
                                        obj6 = obj4;
                                        obj8 = null;
                                        if (it3.hasNext()) {
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        int i11 = this.j0;
                        oc9 oc9Var2 = (oc9) this.k0;
                        Iterator it9 = (Iterator) this.p0;
                        x32.R(obj);
                        i3 = i11;
                        it3 = it9;
                        oc9Var = oc9Var2;
                        objV5 = obj;
                        xb8Var = (xb8) objV5;
                        if (xb8Var != null) {
                            String str42 = oc9Var.a;
                            obj3 = obj5;
                            obj4 = obj6;
                            Long l22 = new Long(j2 - (i3 * 1000));
                            this.p0 = it3;
                            this.k0 = null;
                            this.q0 = null;
                            this.j0 = i3;
                            this.l0 = (byte) 2;
                            objV6 = sd0.V(this, new b6(l22, str42, (byte) 1), f6Var.a, false, true);
                            if (objV6 != jm1Var) {
                            }
                            if (objV6 == jm1Var) {
                            }
                        }
                        obj5 = obj3;
                        obj6 = obj4;
                        obj8 = null;
                        if (it3.hasNext()) {
                        }
                    }
                } else {
                    x32.R(obj);
                    it3 = ((List) obj7).iterator();
                    i3 = 0;
                    if (it3.hasNext()) {
                    }
                }
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv8(List list, f6 f6Var, long j, qk6 qk6Var, Set set, HashSet hashSet, ek1 ek1Var) {
        super(1, ek1Var);
        this.r0 = list;
        this.m0 = f6Var;
        this.n0 = j;
        this.s0 = qk6Var;
        this.t0 = set;
        this.o0 = hashSet;
    }
}
