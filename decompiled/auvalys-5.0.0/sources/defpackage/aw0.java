package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aw0 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public aw0(ks2 ks2Var, bq bqVar, rc8 rc8Var, kf9 kf9Var) {
        this.X = (byte) 5;
        this.i0 = ks2Var;
        this.Y = bqVar;
        this.Z = rc8Var;
        this.h0 = kf9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(we9 we9Var, ek1 ek1Var) {
        w45 w45Var;
        af9 af9Var;
        ks2 ks2Var = (ks2) this.i0;
        if (ek1Var instanceof w45) {
            w45Var = (w45) ek1Var;
            int i = w45Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                w45Var.k0 = i - Integer.MIN_VALUE;
            } else {
                w45Var = new w45(this, ek1Var);
            }
        }
        w45 w45Var2 = w45Var;
        Object obj = w45Var2.i0;
        int i2 = w45Var2.k0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            if (we9Var instanceof ve9) {
                df9 df9Var = new df9(((ve9) we9Var).a);
                w45Var2.h0 = null;
                w45Var2.k0 = 1;
                return ks2Var.h(df9Var, w45Var2) == jm1Var ? jm1Var : dj9Var;
            }
            if (we9Var instanceof te9) {
                k35 k35VarW = k35.i.w((bq) this.Y);
                String str = ((rc8) this.Z).a;
                te9 te9Var = (te9) we9Var;
                List<String> list = te9Var.a;
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                for (String str2 : list) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    arrayList.add(str2);
                }
                kf9 kf9Var = (kf9) this.h0;
                String str3 = kf9Var.a;
                String str4 = kf9Var.b;
                w45Var2.h0 = te9Var;
                w45Var2.k0 = 2;
                if (k35VarW.m(str, arrayList, str3, str4, w45Var2) != jm1Var) {
                }
            } else {
                if (!(we9Var instanceof ue9)) {
                    k91.d();
                    return null;
                }
                switch (((ue9) we9Var).a.ordinal()) {
                    case 0:
                        af9Var = af9.X;
                        break;
                    case 1:
                        af9Var = af9.Y;
                        break;
                    case 2:
                        af9Var = af9.Z;
                        break;
                    case 3:
                        af9Var = af9.h0;
                        break;
                    case 4:
                        af9Var = af9.i0;
                        break;
                    case 5:
                        af9Var = af9.j0;
                        break;
                    case 6:
                        af9Var = af9.k0;
                        break;
                    default:
                        k91.d();
                        return null;
                }
                cf9 cf9Var = new cf9(af9Var);
                w45Var2.h0 = null;
                w45Var2.k0 = 4;
                if (ks2Var.h(cf9Var, w45Var2) == jm1Var) {
                }
            }
        }
        if (i2 == 1) {
            x32.R(obj);
            return dj9Var;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                x32.R(obj);
                return dj9Var;
            }
            if (i2 == 4) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        we9Var = w45Var2.h0;
        x32.R(obj);
        bf9 bf9Var = new bf9(((te9) we9Var).a);
        w45Var2.h0 = null;
        w45Var2.k0 = 3;
        if (ks2Var.h(bf9Var, w45Var2) == jm1Var) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r1.h(r13, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r1.h(r13, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0097, code lost:
    
        return r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(int[] iArr, ek1 ek1Var) {
        ag9 ag9Var;
        String[] strArr = (String[]) this.Z;
        ks2 ks2Var = (ks2) this.i0;
        ad7 ad7Var = (ad7) this.Y;
        if (ek1Var instanceof ag9) {
            ag9Var = (ag9) ek1Var;
            int i = ag9Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ag9Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ag9Var = new ag9(this, ek1Var);
            }
        }
        Object obj = ag9Var.i0;
        int i2 = ag9Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            Object obj2 = ad7Var.X;
            jm1 jm1Var = jm1.X;
            if (obj2 == null) {
                Set setI1 = rt.i1(strArr);
                ag9Var.h0 = iArr;
                ag9Var.k0 = 1;
            } else {
                int[] iArr2 = (int[]) this.h0;
                ArrayList arrayList = new ArrayList();
                int length = strArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    String str = strArr[i3];
                    int i5 = i4 + 1;
                    Object obj3 = ad7Var.X;
                    if (obj3 == null) {
                        qi0.p("Required value was null.");
                        return null;
                    }
                    int i6 = iArr2[i4];
                    if (((int[]) obj3)[i6] != iArr[i6]) {
                        arrayList.add(str);
                    }
                    i3++;
                    i4 = i5;
                }
                if (!arrayList.isEmpty()) {
                    Set setX1 = i81.x1(arrayList);
                    ag9Var.h0 = iArr;
                    ag9Var.k0 = 2;
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iArr = ag9Var.h0;
            x32.R(obj);
        }
        ad7Var.X = iArr;
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0269  */
    @Override // defpackage.ks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, ek1 ek1Var) {
        zv0 zv0Var;
        Object value;
        List list;
        int i = 1;
        int i2 = 0;
        switch (this.X) {
            case 0:
                ad7 ad7Var = (ad7) this.Y;
                if (ek1Var instanceof zv0) {
                    zv0Var = (zv0) ek1Var;
                    int i3 = zv0Var.k0;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        zv0Var.k0 = i3 - Integer.MIN_VALUE;
                    } else {
                        zv0Var = new zv0(this, ek1Var);
                    }
                }
                Object obj2 = zv0Var.i0;
                jm1 jm1Var = jm1.X;
                int i4 = zv0Var.k0;
                if (i4 == 0) {
                    x32.R(obj2);
                    t14 t14Var = (t14) ad7Var.X;
                    if (t14Var != null) {
                        t14Var.j(new dy0("Child of the scoped flow was cancelled"));
                        zv0Var.h0 = obj;
                        zv0Var.k0 = 1;
                        if (t14Var.x0(zv0Var) == jm1Var) {
                            return jm1Var;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = zv0Var.h0;
                    x32.R(obj2);
                }
                ad7Var.X = rr5.Y((im1) this.Z, null, lm1.h0, new yv0((bw0) this.h0, (ks2) this.i0, obj, null), 1);
                return dj9.a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                b69 b69Var = (b69) this.h0;
                rc4 rc4Var = (rc4) this.Y;
                if (zBooleanValue && rc4Var.b()) {
                    l80.m0((q69) this.Z, rc4Var, b69Var.l(), (ol3) this.i0, b69Var.b);
                } else {
                    l80.I(rc4Var);
                }
                return dj9.a;
            case 2:
                ws3 ws3Var = (ws3) obj;
                yc7 yc7Var = (yc7) this.h0;
                yc7 yc7Var2 = (yc7) this.Z;
                yc7 yc7Var3 = (yc7) this.Y;
                if (ws3Var instanceof gv6) {
                    yc7Var3.X++;
                } else if ((ws3Var instanceof hv6) || (ws3Var instanceof fv6)) {
                    yc7Var3.X--;
                } else if (ws3Var instanceof ff3) {
                    yc7Var2.X++;
                } else if (ws3Var instanceof gf3) {
                    yc7Var2.X--;
                } else if (ws3Var instanceof nu2) {
                    yc7Var.X++;
                } else if (ws3Var instanceof ou2) {
                    yc7Var.X--;
                }
                boolean z = yc7Var3.X > 0;
                boolean z2 = yc7Var2.X > 0;
                boolean z3 = yc7Var.X > 0;
                dv1 dv1Var = (dv1) this.i0;
                if (dv1Var.t0 != z) {
                    dv1Var.t0 = z;
                    i2 = 1;
                }
                if (dv1Var.u0 != z2) {
                    dv1Var.u0 = z2;
                    i2 = 1;
                }
                if (dv1Var.v0 != z3) {
                    dv1Var.v0 = z3;
                } else {
                    i = i2;
                }
                if (i != 0) {
                    y12.i0(dv1Var);
                }
                return dj9.a;
            case 3:
                Collection collection = ge2.X;
                dj9 dj9Var = dj9.a;
                if (!((List) obj).isEmpty()) {
                    sj8 sj8Var = zp4.a;
                    do {
                        value = sj8Var.getValue();
                        list = (List) value;
                    } while (!sj8Var.l(value, collection));
                    gs4 gs4Var = gs4.a;
                    js4 js4Var = (js4) gs4.c.getValue();
                    if (js4Var != null && gs4.b(js4Var)) {
                        Iterable iterable = (Iterable) gs4.n.getValue();
                        HashSet hashSet = new HashSet();
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            hashSet.add(((au4) it.next()).a);
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : list) {
                            if (hashSet.contains(((au4) obj3).a)) {
                                arrayList.add(obj3);
                            }
                        }
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj4 = arrayList.get(i5);
                            i5++;
                            if (hashSet2.add(((au4) obj4).a)) {
                                arrayList2.add(obj4);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            sj8 sj8Var2 = zp4.a;
                            if (!zp4.c || ((Boolean) ((f13) ((zq5) this.Y).getValue()).a()).booleanValue()) {
                                zq5 zq5Var = (zq5) this.Z;
                                Collection collection2 = (List) zq5Var.getValue();
                                if (collection2 != null) {
                                    collection = collection2;
                                }
                                ArrayList arrayListB1 = i81.b1(collection, arrayList2);
                                HashSet hashSet3 = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int size2 = arrayListB1.size();
                                while (i2 < size2) {
                                    Object obj5 = arrayListB1.get(i2);
                                    i2++;
                                    if (hashSet3.add(((au4) obj5).a)) {
                                        arrayList3.add(obj5);
                                    }
                                }
                                zq5Var.setValue(arrayList3);
                                ((zq5) this.h0).setValue(Boolean.FALSE);
                                ((b86) this.i0).i(((b86) this.i0).h() + 1);
                            } else {
                                zp4.d.i(dj9Var);
                            }
                        }
                    }
                }
                return dj9Var;
            case 4:
                zc7 zc7Var = (zc7) this.i0;
                vc7 vc7Var = (vc7) this.h0;
                u45 u45Var = (u45) this.Z;
                dj9 dj9Var2 = dj9.a;
                long jLongValue = ((Number) ((hg9) obj).Z).longValue();
                v05 v05Var = (v05) this.Y;
                int i6 = v05Var.Q;
                q15 q15Var = v05Var.b;
                gq7 gq7Var = v05Var.o;
                if (i6 != 0) {
                    long j = u45Var.d;
                    float fL = v05Var.l();
                    if (vc7Var.X) {
                        gq7Var.d(j, fL);
                        vc7Var.X = false;
                    } else if (jLongValue != zc7Var.X) {
                        v05Var.k(false);
                        if (q15Var.j) {
                            gq7Var.a(j, fL);
                        } else {
                            gq7Var.d(j, fL);
                        }
                    } else if (!v05Var.f() && v05Var.h) {
                        if (q15Var.j) {
                            gq7Var.a(j, fL);
                        } else {
                            gq7Var.d(j, fL);
                        }
                    }
                    zc7Var.X = jLongValue;
                    u45Var.a(j);
                }
                return dj9Var2;
            case 5:
                return a((we9) obj, ek1Var);
            default:
                return b((int[]) obj, ek1Var);
        }
    }

    public aw0(ad7 ad7Var, ks2 ks2Var, String[] strArr, int[] iArr) {
        this.X = (byte) 6;
        this.Y = ad7Var;
        this.i0 = ks2Var;
        this.Z = strArr;
        this.h0 = iArr;
    }

    public /* synthetic */ aw0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
    }
}
