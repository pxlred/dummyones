package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sn8 implements AutoCloseable {
    public static final my n0 = rw.u(0);
    public static final my o0 = rw.u(0);
    public static final my p0 = rw.u(0);
    public static final my q0 = rw.u(0);
    public static final my r0 = rw.u(0);
    public static final List s0 = r55.Z(js5.r0, js5.s0);
    public static final sp7 t0 = new sp7((byte) 7);
    public static final List u0 = r55.Z(new nn8(0), new nn8(34));
    public static final sp7 v0 = new sp7((byte) 8);
    public final jo0 X;
    public final ng5 Y;
    public final LinkedHashMap Z;
    public final List h0;
    public final LinkedHashMap i0;
    public final a65 j0;
    public final List k0;
    public final ArrayList l0;
    public final ArrayList m0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017c  */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13, types: [o36] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [js5] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v7, types: [ge2] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sn8(lp0 lp0Var, jo0 jo0Var, pk3 pk3Var, or1 or1Var, ng5 ng5Var) throws Throwable {
        boolean z;
        jo0 jo0Var2;
        ?? arrayList;
        ArrayList arrayListB1;
        int i;
        int i2;
        boolean zA;
        int i3;
        int i4;
        boolean zA2;
        int i5;
        int i6;
        boolean zA3;
        ?? r21;
        Integer num;
        lp0Var.getClass();
        pk3Var.getClass();
        or1Var.getClass();
        ng5Var.getClass();
        this.X = jo0Var;
        this.Y = ng5Var;
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (jo0Var.h == 0) {
            lp0.i.getClass();
            if (!kp0.c(lp0Var)) {
                CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
                key.getClass();
                uk0 uk0Var = (uk0) lp0Var;
                Integer num2 = (Integer) uk0Var.h(key);
                z = (num2 == null || num2.intValue() != 0) && (Build.VERSION.SDK_INT < 28 || (num = (Integer) uk0Var.h(key)) == null || num.intValue() != 4);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it = jo0Var.c.iterator();
        while (true) {
            Throwable th = null;
            if (!it.hasNext()) {
                Iterator it2 = this.X.b.iterator();
                while (it2.hasNext()) {
                    hr0 hr0Var = (hr0) it2.next();
                    for (q36 q36Var : hr0Var.a) {
                        if (!linkedHashMap.containsKey(q36Var)) {
                            my myVar = q0;
                            myVar.getClass();
                            int iIncrementAndGet = my.b.incrementAndGet(myVar);
                            Size size = q36Var.a;
                            int i7 = q36Var.b;
                            String str = q36Var.c;
                            String str2 = str == null ? this.X.a : str;
                            Integer num3 = (Integer) linkedHashMap3.get(hr0Var);
                            if (z) {
                                ?? r15 = q36Var instanceof o36 ? (o36) q36Var : th;
                                if (r15 != 0) {
                                    r21 = r15.j;
                                }
                                qn8 qn8Var = new qn8(iIncrementAndGet, size, i7, str2, num3, r21, q36Var.d, q36Var.e, q36Var.f, q36Var.g, q36Var.h, q36Var.i);
                                linkedHashMap.put(q36Var, qn8Var);
                                arrayList2.add(qn8Var);
                                th = th;
                                it2 = it2;
                            } else {
                                r21 = th;
                                qn8 qn8Var2 = new qn8(iIncrementAndGet, size, i7, str2, num3, r21, q36Var.d, q36Var.e, q36Var.f, q36Var.g, q36Var.h, q36Var.i);
                                linkedHashMap.put(q36Var, qn8Var2);
                                arrayList2.add(qn8Var2);
                                th = th;
                                it2 = it2;
                            }
                        }
                    }
                }
                Throwable th2 = th;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                int size2 = this.X.b.size();
                int i8 = 0;
                while (true) {
                    jo0Var2 = this.X;
                    if (i8 >= size2) {
                        break;
                    }
                    hr0 hr0Var2 = (hr0) jo0Var2.b.get(i8);
                    List list = hr0Var2.a;
                    ArrayList arrayList4 = new ArrayList(j81.r0(list, 10));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        Object obj = linkedHashMap.get((q36) it3.next());
                        obj.getClass();
                        qn8 qn8Var3 = (qn8) obj;
                        my myVar2 = o0;
                        myVar2.getClass();
                        rn8 rn8Var = new rn8(my.b.incrementAndGet(myVar2), qn8Var3.b, qn8Var3.c, qn8Var3.d, qn8Var3.g, qn8Var3.h, qn8Var3.i, qn8Var3.j, qn8Var3.f, qn8Var3.k);
                        linkedHashMap4.put(rn8Var, qn8Var3);
                        arrayList4.add(rn8Var);
                        size2 = size2;
                    }
                    int i9 = size2;
                    my myVar3 = n0;
                    myVar3.getClass();
                    ir0 ir0Var = new ir0(my.b.incrementAndGet(myVar3), arrayList4);
                    linkedHashMap2.put(hr0Var2, ir0Var);
                    arrayList3.add(ir0Var);
                    int size3 = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj2 = arrayList4.get(i10);
                        i10++;
                        rn8 rn8Var2 = (rn8) obj2;
                        rn8Var2.getClass();
                        rn8Var2.k = ir0Var;
                    }
                    Iterator it4 = hr0Var2.a.iterator();
                    while (it4.hasNext()) {
                        Object obj3 = linkedHashMap.get((q36) it4.next());
                        obj3.getClass();
                        ((qn8) obj3).m.add(ir0Var);
                    }
                    i8++;
                    size2 = i9;
                }
                ArrayList arrayList5 = jo0Var2.d;
                if (arrayList5 != null) {
                    arrayList = new ArrayList(j81.r0(arrayList5, 10));
                    int size4 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj4 = arrayList5.get(i11);
                        i11++;
                        er3 er3Var = (er3) obj4;
                        my myVar4 = p0;
                        myVar4.getClass();
                        int iIncrementAndGet2 = my.b.incrementAndGet(myVar4);
                        er3Var.getClass();
                        arrayList.add(new pn8(iIncrementAndGet2, er3Var.b));
                    }
                } else {
                    arrayList = ge2.X;
                }
                this.k0 = arrayList;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                int size5 = arrayList3.size();
                int i12 = 0;
                while (i12 < size5) {
                    Object obj5 = arrayList3.get(i12);
                    int i13 = i12 + 1;
                    ArrayList arrayList8 = ((ir0) obj5).b;
                    if (arrayList8.isEmpty()) {
                        i5 = size5;
                        i6 = i13;
                        arrayList7.add(obj5);
                    } else {
                        int size6 = arrayList8.size();
                        int i14 = 0;
                        while (i14 < size6) {
                            Object obj6 = arrayList8.get(i14);
                            i14++;
                            u36 u36Var = ((rn8) obj6).h;
                            if (u36Var == null) {
                                i5 = size5;
                                i6 = i13;
                                zA3 = false;
                            } else {
                                i5 = size5;
                                i6 = i13;
                                zA3 = u36.a(u36Var.a, 1L);
                            }
                            if (zA3) {
                                arrayList6.add(obj5);
                                break;
                            } else {
                                size5 = i5;
                                i13 = i6;
                            }
                        }
                        i5 = size5;
                        i6 = i13;
                        arrayList7.add(obj5);
                    }
                    size5 = i5;
                    i12 = i6;
                }
                if (arrayList6.isEmpty()) {
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    int size7 = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size7) {
                        Object obj7 = arrayList3.get(i15);
                        i15++;
                        ArrayList arrayList11 = ((ir0) obj7).b;
                        if (arrayList11.isEmpty()) {
                            arrayList10.add(obj7);
                        } else {
                            int size8 = arrayList11.size();
                            int i16 = 0;
                            while (i16 < size8) {
                                Object obj8 = arrayList11.get(i16);
                                i16++;
                                if (i81.D0(s0, ((rn8) obj8).i)) {
                                    arrayList9.add(obj7);
                                    break;
                                }
                            }
                            arrayList10.add(obj7);
                        }
                    }
                    if (arrayList9.isEmpty()) {
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = new ArrayList();
                        int size9 = arrayList3.size();
                        int i17 = 0;
                        while (i17 < size9) {
                            Object obj9 = arrayList3.get(i17);
                            i17++;
                            ArrayList arrayList14 = ((ir0) obj9).b;
                            if (!arrayList14.isEmpty()) {
                                int size10 = arrayList14.size();
                                int i18 = 0;
                                while (i18 < size10) {
                                    Object obj10 = arrayList14.get(i18);
                                    i18++;
                                    if (u0.contains(new nn8(((rn8) obj10).c))) {
                                        arrayList12.add(obj9);
                                        break;
                                    }
                                }
                            }
                            arrayList13.add(obj9);
                        }
                        arrayListB1 = !arrayList12.isEmpty() ? i81.b1(i81.k1(arrayList12, v0), arrayList13) : arrayList3;
                    } else {
                        arrayListB1 = i81.b1(i81.k1(arrayList9, t0), arrayList10);
                    }
                } else {
                    arrayListB1 = i81.b1(arrayList6, arrayList7);
                }
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                int size11 = arrayListB1.size();
                int i19 = 0;
                while (i19 < size11) {
                    Object obj11 = arrayListB1.get(i19);
                    int i20 = i19 + 1;
                    ArrayList arrayList17 = ((ir0) obj11).b;
                    if (arrayList17.isEmpty()) {
                        i3 = size11;
                        i4 = i20;
                        arrayList16.add(obj11);
                    } else {
                        int size12 = arrayList17.size();
                        int i21 = 0;
                        while (i21 < size12) {
                            Object obj12 = arrayList17.get(i21);
                            i21++;
                            u36 u36Var2 = ((rn8) obj12).h;
                            if (u36Var2 == null) {
                                i3 = size11;
                                i4 = i20;
                                zA2 = false;
                            } else {
                                i3 = size11;
                                i4 = i20;
                                zA2 = u36.a(u36Var2.a, 3L);
                            }
                            if (zA2) {
                                arrayList15.add(obj11);
                                break;
                            } else {
                                size11 = i3;
                                i20 = i4;
                            }
                        }
                        i3 = size11;
                        i4 = i20;
                        arrayList16.add(obj11);
                    }
                    size11 = i3;
                    i19 = i4;
                }
                if (arrayList15.isEmpty()) {
                    ArrayList arrayList18 = new ArrayList();
                    ArrayList arrayList19 = new ArrayList();
                    int size13 = arrayListB1.size();
                    int i22 = 0;
                    while (i22 < size13) {
                        Object obj13 = arrayListB1.get(i22);
                        int i23 = i22 + 1;
                        ArrayList arrayList20 = ((ir0) obj13).b;
                        if (arrayList20.isEmpty()) {
                            i = size13;
                            i2 = i23;
                            arrayList19.add(obj13);
                        } else {
                            int size14 = arrayList20.size();
                            int i24 = 0;
                            while (i24 < size14) {
                                Object obj14 = arrayList20.get(i24);
                                i24++;
                                v36 v36Var = ((rn8) obj14).j;
                                if (v36Var == null) {
                                    i = size13;
                                    i2 = i23;
                                    zA = false;
                                } else {
                                    i = size13;
                                    i2 = i23;
                                    zA = v36.a(v36Var.a, 1L);
                                }
                                if (zA) {
                                    arrayList18.add(obj13);
                                    break;
                                } else {
                                    size13 = i;
                                    i23 = i2;
                                }
                            }
                            i = size13;
                            i2 = i23;
                            arrayList19.add(obj13);
                        }
                        size13 = i;
                        i22 = i2;
                    }
                    if (!arrayList18.isEmpty()) {
                        arrayListB1 = i81.b1(arrayList19, arrayList18);
                    }
                } else {
                    arrayListB1 = i81.b1(arrayList16, arrayList15);
                }
                this.l0 = arrayListB1;
                ArrayList arrayList21 = new ArrayList(j81.r0(arrayListB1, 10));
                int size15 = arrayListB1.size();
                int i25 = 0;
                while (i25 < size15) {
                    Object obj15 = arrayListB1.get(i25);
                    i25++;
                    arrayList21.add(new tn8(((ir0) obj15).a));
                }
                i81.x1(arrayList21);
                this.Z = linkedHashMap2;
                this.h0 = i81.k1(arrayList2, new iu(this, (byte) 22));
                this.i0 = linkedHashMap4;
                ArrayList arrayList22 = this.l0;
                ArrayList arrayList23 = new ArrayList();
                int size16 = arrayList22.size();
                int i26 = 0;
                while (i26 < size16) {
                    Object obj16 = arrayList22.get(i26);
                    i26++;
                    n81.v0(arrayList23, ((ir0) obj16).b);
                }
                this.m0 = arrayList23;
                a65 a65Var = new a65();
                Iterator it5 = this.X.b.iterator();
                while (it5.hasNext()) {
                    ((hr0) it5.next()).getClass();
                }
                a65 a65VarB = a65Var.b();
                this.j0 = a65VarB;
                this.Y.getClass();
                a65 a65Var2 = new a65();
                Iterator it6 = ((b65) a65VarB.entrySet()).iterator();
                while (it6.hasNext()) {
                    Map.Entry entry = (Map.Entry) it6.next();
                    tn8 tn8Var = (tn8) entry.getKey();
                    int i27 = tn8Var.a;
                    Object objE = ((ok3) entry.getValue()).e(ok3.class);
                    if (objE == null) {
                        qi0.p("Required value was null.");
                        throw th2;
                    }
                    a65Var2.put(tn8Var, objE);
                }
                a65Var2.b();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                int size17 = arrayList3.size();
                int i28 = 0;
                while (i28 < size17) {
                    Object obj17 = arrayList3.get(i28);
                    i28++;
                    ir0 ir0Var2 = (ir0) obj17;
                    ArrayList arrayList24 = ir0Var2.b;
                    int size18 = arrayList24.size();
                    int i29 = 0;
                    while (i29 < size18) {
                        Object obj18 = arrayList24.get(i29);
                        i29++;
                        rn8 rn8Var3 = (rn8) obj18;
                        int i30 = rn8Var3.c;
                        Size size19 = rn8Var3.b;
                        linkedHashMap5.put(new h36(rn8Var3.a), Long.valueOf(w22.k(i30, size19.getWidth(), size19.getHeight())));
                    }
                    int i31 = ((rn8) i81.J0(ir0Var2.b)).a;
                    tn8 tn8Var2 = new tn8(ir0Var2.a);
                    Object obj19 = linkedHashMap5.get(new h36(i31));
                    if (obj19 == null) {
                        qi0.p("Required value was null.");
                        throw th2;
                    }
                    linkedHashMap6.put(tn8Var2, obj19);
                }
                return;
            }
            List<hr0> list2 = (List) it.next();
            if (list2.isEmpty()) {
                qi0.p("Check failed.");
                throw null;
            }
            List list3 = this.X.b;
            ArrayList arrayList25 = new ArrayList();
            Iterator it7 = list3.iterator();
            while (it7.hasNext()) {
                n81.v0(arrayList25, ((hr0) it7.next()).a);
            }
            ArrayList arrayList26 = new ArrayList();
            int size20 = arrayList25.size();
            for (int i32 = 0; i32 < size20; i32++) {
                arrayList25.get(i32);
            }
            ArrayList arrayList27 = new ArrayList();
            Iterator it8 = arrayList26.iterator();
            if (it8.hasNext()) {
                it8.next().getClass();
                df5.b();
                throw null;
            }
            my myVar5 = r0;
            myVar5.getClass();
            int iIncrementAndGet3 = my.b.incrementAndGet(myVar5);
            while (arrayList27.contains(Integer.valueOf(iIncrementAndGet3))) {
                iIncrementAndGet3 = my.b.incrementAndGet(myVar5);
            }
            for (hr0 hr0Var3 : list2) {
                if (linkedHashMap3.containsKey(hr0Var3)) {
                    qi0.p("Check failed.");
                    throw null;
                }
                linkedHashMap3.put(hr0Var3, Integer.valueOf(iIncrementAndGet3));
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        Iterator it = ((c65) this.j0.values()).iterator();
        while (it.hasNext()) {
            AutoCloseable autoCloseable = (ok3) it.next();
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (!(autoCloseable instanceof ExecutorService)) {
                    w57.a();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    public final ir0 d(int i) {
        Object obj;
        ArrayList arrayList = this.l0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            if (((ir0) obj).a == i) {
                break;
            }
        }
        return (ir0) obj;
    }

    public final String toString() {
        return "StreamGraph(" + this.Z + ")";
    }
}
