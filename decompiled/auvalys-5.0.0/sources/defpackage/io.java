package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class io implements ks2 {
    public final /* synthetic */ byte X;
    public final Object Y;
    public final Object Z;
    public final Object h0;

    public io(ks2 ks2Var, zl1 zl1Var) {
        this.X = (byte) 6;
        this.Y = zl1Var;
        this.Z = r55.j0(zl1Var);
        this.h0 = new ub7(ks2Var, null, (byte) 28);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(1:(12:13|93|14|15|95|78|85|(1:87)|105|(3:70|(6:104|72|97|73|74|75)(1:106)|68)|103|88)(2:18|19))(13:20|101|21|37|43|(1:45)|46|(1:48)(3:49|(4:52|(2:54|108)(1:109)|55|50)|107)|(1:59)(1:60)|61|62|(4:67|105|(1:68)|103)|88))(1:25))(3:26|(3:29|(1:32)|77)|88)|99|33|(11:36|37|43|(0)|46|(0)(0)|(0)(0)|61|62|(5:64|67|105|(1:68)|103)|88)|77|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:104|72|97|73|74|75) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        r7 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x016e, code lost:
    
        if (r0 == r6) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0179, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dc A[Catch: all -> 0x0105, TryCatch #0 {all -> 0x0105, blocks: (B:43:0x00c3, B:46:0x00ca, B:59:0x010a, B:61:0x0110, B:49:0x00dc, B:50:0x00e9, B:52:0x00ef, B:42:0x00bd), top: B:91:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010a A[Catch: all -> 0x0105, TryCatch #0 {all -> 0x0105, blocks: (B:43:0x00c3, B:46:0x00ca, B:59:0x010a, B:61:0x0110, B:49:0x00dc, B:50:0x00e9, B:52:0x00ef, B:42:0x00bd), top: B:91:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0187  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x016e -> B:95:0x0171). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x017b -> B:85:0x0181). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(long j, ek1 ek1Var) {
        jf6 jf6Var;
        f6 f6Var;
        mr5 mr5Var;
        mr5 mr5Var2;
        Object tg7Var;
        List list;
        Iterator it;
        Long l;
        Iterator it2;
        Throwable th;
        Object tg7Var2;
        Throwable thA;
        long j2 = j;
        dj9 dj9Var = dj9.a;
        if (ek1Var instanceof jf6) {
            jf6Var = (jf6) ek1Var;
            int i = jf6Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jf6Var.n0 = i - Integer.MIN_VALUE;
            } else {
                jf6Var = new jf6(this, ek1Var);
            }
        }
        Object objV = jf6Var.l0;
        jm1 jm1Var = jm1.X;
        int i2 = jf6Var.n0;
        if (i2 == 0) {
            x32.R(objV);
            gf6 gf6Var = gf6.a;
            if (j2 > gf6.c) {
                or5 or5Var = gf6.b;
                im1 im1Var = (im1) this.Z;
                f6 f6Var2 = (f6) this.h0;
                jf6Var.i0 = or5Var;
                jf6Var.j0 = im1Var;
                jf6Var.k0 = f6Var2;
                jf6Var.h0 = j2;
                jf6Var.n0 = 1;
                if (or5Var.d(jf6Var) != jm1Var) {
                    f6Var = f6Var2;
                    mr5Var = or5Var;
                }
                return jm1Var;
            }
            return dj9Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = jf6Var.h0;
                it2 = (Iterator) jf6Var.j0;
                try {
                    x32.R(objV);
                } catch (Throwable th2) {
                    th = th2;
                    tg7Var2 = new tg7(th);
                    thA = ug7.a(tg7Var2);
                    if (thA != null) {
                    }
                    while (it2.hasNext()) {
                    }
                    return dj9Var;
                }
                try {
                } catch (Throwable th3) {
                    th = th3;
                    tg7Var2 = new tg7(th);
                    thA = ug7.a(tg7Var2);
                    if (thA != null) {
                    }
                    while (it2.hasNext()) {
                    }
                    return dj9Var;
                }
                tg7Var2 = (Boolean) objV;
                tg7Var2.getClass();
                thA = ug7.a(tg7Var2);
                if (thA != null) {
                    Log.w("Auvalys", "play report failed", thA);
                }
                while (it2.hasNext()) {
                    ef6 ef6Var = (ef6) it2.next();
                    if (!xk1.c(ef6Var.b)) {
                        aj0 aj0Var = ((bq) this.Y).f;
                        String str = ef6Var.b;
                        jf6Var.i0 = null;
                        jf6Var.j0 = it2;
                        jf6Var.k0 = null;
                        jf6Var.h0 = j2;
                        jf6Var.n0 = 3;
                        objV = aj0Var.l1(str, jf6Var);
                    }
                }
                return dj9Var;
            }
            j2 = jf6Var.h0;
            mr5Var2 = jf6Var.i0;
            try {
                x32.R(objV);
                tg7Var = (List) objV;
            } catch (Throwable th4) {
                th = th4;
                try {
                    tg7Var = new tg7(th);
                    Object obj = ge2.X;
                    if (tg7Var instanceof tg7) {
                    }
                    list = (List) tg7Var;
                    gf6 gf6Var2 = gf6.a;
                    long j3 = gf6.c;
                    it = list.iterator();
                    if (it.hasNext()) {
                    }
                    gf6.c = Math.max(j3, l == null ? l.longValue() : j2);
                    mr5Var2.j(null);
                    if (((wq3) ((bq) this.Y).f.X).c()) {
                    }
                    return dj9Var;
                } catch (Throwable th5) {
                    mr5Var2.j(null);
                    throw th5;
                }
            }
            Object obj2 = ge2.X;
            if (tg7Var instanceof tg7) {
                tg7Var = obj2;
            }
            list = (List) tg7Var;
            gf6 gf6Var22 = gf6.a;
            long j32 = gf6.c;
            it = list.iterator();
            if (it.hasNext()) {
                l = null;
            } else {
                l = new Long(((ef6) it.next()).a);
                while (it.hasNext()) {
                    Long l2 = new Long(((ef6) it.next()).a);
                    if (l.compareTo(l2) < 0) {
                        l = l2;
                    }
                }
            }
            gf6.c = Math.max(j32, l == null ? l.longValue() : j2);
            mr5Var2.j(null);
            if (((wq3) ((bq) this.Y).f.X).c() && !((Boolean) ((bq) this.Y).e.T0(i2a.a)).booleanValue()) {
                it2 = list.iterator();
                while (it2.hasNext()) {
                }
            }
            return dj9Var;
        }
        j2 = jf6Var.h0;
        f6Var = jf6Var.k0;
        mr5Var = jf6Var.i0;
        x32.R(objV);
        gf6 gf6Var3 = gf6.a;
        long j4 = gf6.c;
        jf6Var.i0 = mr5Var;
        jf6Var.j0 = null;
        jf6Var.k0 = null;
        jf6Var.h0 = j2;
        jf6Var.n0 = 2;
        objV = sd0.V(jf6Var, new y5(j4, (byte) 0), f6Var.a, true, false);
        if (objV != jm1Var) {
            mr5Var2 = mr5Var;
            tg7Var = (List) objV;
            Object obj22 = ge2.X;
            if (tg7Var instanceof tg7) {
            }
            list = (List) tg7Var;
            gf6 gf6Var222 = gf6.a;
            long j322 = gf6.c;
            it = list.iterator();
            if (it.hasNext()) {
            }
            gf6.c = Math.max(j322, l == null ? l.longValue() : j2);
            mr5Var2.j(null);
            if (((wq3) ((bq) this.Y).f.X).c()) {
                it2 = list.iterator();
                while (it2.hasNext()) {
                }
            }
            return dj9Var;
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(boolean z, ek1 ek1Var) {
        z03 z03Var;
        if (ek1Var instanceof z03) {
            z03Var = (z03) ek1Var;
            int i = z03Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                z03Var.k0 = i - Integer.MIN_VALUE;
            } else {
                z03Var = new z03(this, ek1Var);
            }
        }
        Object obj = z03Var.i0;
        int i2 = z03Var.k0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            if (z) {
                u15 u15Var = (u15) this.Y;
                z03Var.h0 = z;
                z03Var.k0 = 1;
                if (u15Var.b(z03Var) != jm1Var) {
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
        z = z03Var.h0;
        x32.R(obj);
        ((zq5) this.h0).setValue(Boolean.FALSE);
        um umVar = ((s47) this.Z).a;
        Float f = new Float(0.0f);
        z03Var.h0 = z;
        z03Var.k0 = 2;
        return umVar.g(z03Var, f) == jm1Var ? jm1Var : dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f5  */
    @Override // defpackage.ks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, ek1 ek1Var) throws Throwable {
        String str;
        zs2 zs2Var;
        vt2 vt2Var;
        ks2 ks2Var;
        Object obj2 = obj;
        byte b = this.X;
        int i = 0;
        Object obj3 = jm1.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        switch (b) {
            case 0:
                oe9 oe9Var = (oe9) obj5;
                ((fw6) obj6).setValue(Boolean.valueOf(((Boolean) obj2).booleanValue() ? ((Boolean) ((v13) ((zq5) obj4).getValue()).l(oe9Var.c(), oe9Var.d.getValue())).booleanValue() : false));
                return dj9Var;
            case 1:
                List list = (List) obj2;
                bq bqVar = (bq) obj5;
                long jCurrentTimeMillis = System.currentTimeMillis();
                HashSet hashSet = new HashSet(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    hashSet.add(((qi4) it.next()).a);
                }
                ad7 ad7Var = (ad7) obj6;
                Set set = (Set) ad7Var.X;
                ad7Var.X = hashSet;
                if (set != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj7 : list) {
                        qi4 qi4Var = (qi4) obj7;
                        if (!set.contains(qi4Var.a) && ((str = qi4Var.a) == null || !zp8.N(str, "local:", false))) {
                            if (jCurrentTimeMillis - qi4Var.b <= 60000) {
                                arrayList.add(obj7);
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj8 = arrayList.get(i);
                        i++;
                        arrayList2.add(((qi4) obj8).a);
                    }
                    if (!arrayList2.isEmpty() && arrayList2.size() <= 5 && ((Boolean) bqVar.e.T0(r62.a)).booleanValue()) {
                        l62 l62Var = l62.a;
                        l62.g((Context) obj4, bqVar, arrayList2);
                    }
                }
                return dj9Var;
            case 2:
                ks2 ks2Var2 = (ks2) obj5;
                vc7 vc7Var = (vc7) obj6;
                if (ek1Var instanceof zs2) {
                    zs2Var = (zs2) ek1Var;
                    int i2 = zs2Var.k0;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        zs2Var.k0 = i2 - Integer.MIN_VALUE;
                    } else {
                        zs2Var = new zs2(this, ek1Var);
                    }
                }
                Object objL = zs2Var.i0;
                int i3 = zs2Var.k0;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            obj2 = zs2Var.h0;
                            x32.R(objL);
                            if (!((Boolean) objL).booleanValue()) {
                                vc7Var.X = true;
                                zs2Var.h0 = null;
                                zs2Var.k0 = 3;
                                if (ks2Var2.h(obj2, zs2Var) == obj3) {
                                    return obj3;
                                }
                            }
                        } else if (i3 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    x32.R(objL);
                } else {
                    x32.R(objL);
                    if (vc7Var.X) {
                        zs2Var.h0 = null;
                        zs2Var.k0 = 1;
                        if (ks2Var2.h(obj2, zs2Var) == obj3) {
                            return obj3;
                        }
                    } else {
                        zs2Var.h0 = obj2;
                        zs2Var.k0 = 2;
                        objL = ((v13) obj4).l(obj2, zs2Var);
                        if (objL == obj3) {
                            return obj3;
                        }
                        if (!((Boolean) objL).booleanValue()) {
                        }
                    }
                }
                return dj9Var;
            case 3:
                if (ek1Var instanceof vt2) {
                    vt2Var = (vt2) ek1Var;
                    int i4 = vt2Var.i0;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        vt2Var.i0 = i4 - Integer.MIN_VALUE;
                    } else {
                        vt2Var = new vt2(this, ek1Var);
                    }
                }
                Object obj9 = vt2Var.h0;
                int i5 = vt2Var.i0;
                if (i5 == 0) {
                    x32.R(obj9);
                    ks2 ks2Var3 = (ks2) obj6;
                    vt2Var.j0 = ks2Var3;
                    vt2Var.i0 = 1;
                    Object objV = sd0.V(vt2Var, (h13) obj4, (lj7) obj5, true, false);
                    if (objV == obj3) {
                        return obj3;
                    }
                    ks2Var = ks2Var3;
                    obj9 = objV;
                } else {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            x32.R(obj9);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ks2Var = vt2Var.j0;
                    x32.R(obj9);
                }
                vt2Var.j0 = null;
                vt2Var.i0 = 2;
                if (ks2Var.h(obj9, vt2Var) == obj3) {
                    return obj3;
                }
                return dj9Var;
            case 4:
                return b(((Boolean) obj2).booleanValue(), ek1Var);
            case 5:
                return a(((Number) obj2).longValue(), ek1Var);
            default:
                Object objS = yd5.S((zl1) obj6, obj2, obj5, (ub7) obj4, ek1Var);
                return objS == obj3 ? objS : dj9Var;
        }
    }

    public /* synthetic */ io(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
