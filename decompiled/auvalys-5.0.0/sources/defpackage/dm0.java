package defpackage;

import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dm0 {
    public final rh7 a;
    public final ml0 b;
    public final fm0 c;
    public final mm0 d;
    public final im1 e;
    public final w30 f;
    public final LinkedHashSet g;
    public final ArrayList h;

    public dm0(qb6 qb6Var, rh7 rh7Var, ml0 ml0Var, fm0 fm0Var, mm0 mm0Var, qp0 qp0Var, x89 x89Var) {
        qb6Var.getClass();
        rh7Var.getClass();
        ml0Var.getClass();
        fm0Var.getClass();
        mm0Var.getClass();
        x89Var.getClass();
        this.a = rh7Var;
        this.b = ml0Var;
        this.c = fm0Var;
        this.d = mm0Var;
        im1 im1Var = x89Var.a;
        this.e = im1Var;
        int i = 0;
        Class<dm0> cls = dm0.class;
        bm0 bm0Var = new bm0(2, this, cls, "prune", "prune$camera_camera2_pipe(Ljava/util/List;Landroidx/camera/camera2/pipe/compat/CameraRequest;)Z", i, (byte) 0);
        ag0 ag0Var = new ag0(3, this, cls, "process", "process(Landroidx/camera/camera2/pipe/compat/CameraRequest;Lkotlinx/coroutines/Deferred;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 2);
        vq6 vq6Var = new vq6((byte) 24);
        w30 w30Var = new w30();
        w30Var.a = bm0Var;
        w30Var.b = vq6Var;
        w30Var.c = ag0Var;
        byte b = 0;
        w30Var.d = rw.t(false);
        ek1 ek1Var = null;
        w30Var.e = rr5.c(Integer.MAX_VALUE, null, new xn6(w30Var, (byte) 11), 2);
        w30Var.f = new et();
        im1Var.getClass();
        if (!((ky) w30Var.d).a()) {
            qi0.p("PruningProcessingQueue cannot be re-started!");
            throw null;
        }
        if (rr5.Y(im1Var, null, null, new c07(w30Var, ek1Var, b), 3).isCancelled()) {
            w30Var.c(null);
        }
        this.f = w30Var;
        this.g = new LinkedHashSet();
        this.h = new ArrayList();
    }

    public final void a(String str) {
        str.getClass();
        kf7 kf7Var = new kf7(str);
        if (((hg0) this.f.e).b(kf7Var) instanceof hw0) {
            Log.e("CXCP", "Camera close by ID request failed for " + vo0.b(str) + "!");
            kf7Var.b.X(dj9.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
    
        defpackage.qi0.p("Check failed.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cb, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00db -> B:42:0x00de). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Set set, fk1 fk1Var) {
        vl0 vl0Var;
        Iterator it;
        boolean zHasNext;
        if (fk1Var instanceof vl0) {
            vl0Var = (vl0) fk1Var;
            int i = vl0Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                vl0Var.l0 = i - Integer.MIN_VALUE;
            } else {
                vl0Var = new vl0(this, fk1Var);
            }
        }
        Object obj = vl0Var.j0;
        int i2 = vl0Var.l0;
        ArrayList arrayList = this.h;
        if (i2 == 0) {
            x32.R(obj);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                if (set.contains(new vo0(((rl0) obj2).a.a.a))) {
                    arrayList2.add(obj2);
                }
            }
            it = arrayList2.iterator();
            zHasNext = it.hasNext();
            dj9 dj9Var = dj9.a;
            if (zHasNext) {
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rl0 rl0Var = vl0Var.i0;
            it = vl0Var.h0;
            x32.R(obj);
            arrayList.remove(rl0Var);
            zHasNext = it.hasNext();
            dj9 dj9Var2 = dj9.a;
            if (zHasNext) {
                rl0Var = (rl0) it.next();
                sf7 sf7Var = rl0Var.a;
                uv9 uv9Var = sf7Var.a;
                ArrayList arrayListB1 = i81.b1(r55.Y(new vo0(uv9Var.a)), sf7Var.b);
                if (!arrayListB1.isEmpty()) {
                    int size2 = arrayListB1.size();
                    int i4 = 0;
                    loop0: while (i4 < size2) {
                        Object obj3 = arrayListB1.get(i4);
                        i4++;
                        String str = ((vo0) obj3).a;
                        LinkedHashSet linkedHashSet = this.g;
                        if (linkedHashSet != null && linkedHashSet.isEmpty()) {
                            break;
                        }
                        Iterator it2 = linkedHashSet.iterator();
                        while (it2.hasNext()) {
                            if (tt3.o0(((k9) it2.next()).a.a, str)) {
                                break;
                            }
                        }
                        break loop0;
                    }
                }
                k9 k9Var = rl0Var.b;
                pr5 pr5Var = rl0Var.c;
                vl0Var.h0 = it;
                vl0Var.i0 = rl0Var;
                vl0Var.l0 = 1;
                k9Var.d(uv9Var, pr5Var);
                jm1 jm1Var = jm1.X;
                if (dj9Var2 == jm1Var) {
                    return jm1Var;
                }
                arrayList.remove(rl0Var);
                zHasNext = it.hasNext();
                dj9 dj9Var22 = dj9.a;
                if (zHasNext) {
                    return dj9Var22;
                }
            }
        }
    }

    public final void c(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rl0 rl0Var = (rl0) obj;
            rl0Var.c.b();
            this.h.remove(rl0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, List list, jk0 jk0Var, pz1 pz1Var, im1 im1Var, fk1 fk1Var) {
        wl0 wl0Var;
        String str2;
        if (fk1Var instanceof wl0) {
            wl0Var = (wl0) fk1Var;
            int i = wl0Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wl0Var.m0 = i - Integer.MIN_VALUE;
            } else {
                wl0Var = new wl0(this, fk1Var);
            }
        }
        wl0 wl0Var2 = wl0Var;
        Object objB = wl0Var2.k0;
        jm1 jm1Var = jm1.X;
        int i2 = wl0Var2.m0;
        if (i2 == 0) {
            x32.R(objB);
            fo0.A("Opening ", vo0.b(str), " with retries...", "CXCP");
            mm0 mm0Var = this.d;
            mm0Var.getClass();
            str.getClass();
            synchronized (mm0Var.b) {
                mm0Var.d.add(new vo0(str));
                if (mm0Var.c == lm0.X) {
                    mm0Var.c = lm0.Y;
                    try {
                        Trace.beginSection("onCameraSystemStarting");
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            rh7 rh7Var = this.a;
            ml0 ml0Var = this.b;
            wl0Var2.h0 = str;
            wl0Var2.i0 = list;
            wl0Var2.j0 = im1Var;
            wl0Var2.m0 = 1;
            objB = rh7Var.b(str, ml0Var, jk0Var, pz1Var, wl0Var2);
            if (objB == jm1Var) {
                return jm1Var;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            im1Var = wl0Var2.j0;
            list = wl0Var2.i0;
            str2 = wl0Var2.h0;
            x32.R(objB);
        }
        w06 w06Var = (w06) objB;
        vf vfVar = w06Var.a;
        if (vfVar != null) {
            return new pl0(new k9(vfVar, i81.x1(i81.a1(new vo0(str2), list)), im1Var, new t0(this, (byte) 16)));
        }
        this.d.a(str2);
        return new ol0(w06Var.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(if7 if7Var, ek1 ek1Var) {
        xl0 xl0Var;
        if (ek1Var instanceof xl0) {
            xl0Var = (xl0) ek1Var;
            int i = xl0Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xl0Var.k0 = i - Integer.MIN_VALUE;
            } else {
                xl0Var = new xl0(this, ek1Var);
            }
        }
        Object obj = xl0Var.i0;
        int i2 = xl0Var.k0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            k9 k9Var = if7Var.a;
            fo0.A("Camera2DeviceManagerImpl#processRequestClose(", vo0.b(k9Var.a.a), ")", "CXCP");
            LinkedHashSet linkedHashSet = this.g;
            if (linkedHashSet.contains(k9Var)) {
                linkedHashSet.remove(k9Var);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                if (((rl0) obj2).b == k9Var) {
                    arrayList.add(obj2);
                }
            }
            xl0Var.h0 = if7Var;
            xl0Var.k0 = 1;
            c(arrayList);
            if (dj9Var != jm1Var) {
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
        if7Var = xl0Var.h0;
        x32.R(obj);
        if7Var.a.c();
        k9 k9Var2 = if7Var.a;
        xl0Var.h0 = null;
        xl0Var.k0 = 2;
        return k9Var2.b(xl0Var) == jm1Var ? jm1Var : dj9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        if (r2 == r6) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(jf7 jf7Var, ek1 ek1Var) {
        yl0 yl0Var;
        Iterator it;
        if (ek1Var instanceof yl0) {
            yl0Var = (yl0) ek1Var;
            int i = yl0Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yl0Var.l0 = i - Integer.MIN_VALUE;
            } else {
                yl0Var = new yl0(this, ek1Var);
            }
        }
        Object obj = yl0Var.j0;
        int i2 = yl0Var.l0;
        dj9 dj9Var = dj9.a;
        LinkedHashSet linkedHashSet = this.g;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            Log.d("CXCP", "Camera2DeviceManagerImpl#processRequestCloseAll()");
            yl0Var.h0 = jf7Var;
            yl0Var.l0 = 1;
            c(this.h);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = yl0Var.i0;
                jf7Var = yl0Var.h0;
                x32.R(obj);
                while (it.hasNext()) {
                    k9 k9Var = (k9) it.next();
                    yl0Var.h0 = jf7Var;
                    yl0Var.i0 = it;
                    yl0Var.l0 = 2;
                    if (k9Var.b(yl0Var) == jm1Var) {
                        return jm1Var;
                    }
                }
                linkedHashSet.clear();
                jf7Var.a.X(dj9Var);
                return dj9Var;
            }
            jf7Var = yl0Var.h0;
            x32.R(obj);
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            ((k9) it2.next()).c();
        }
        it = linkedHashSet.iterator();
        while (it.hasNext()) {
        }
        linkedHashSet.clear();
        jf7Var.a.X(dj9Var);
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(kf7 kf7Var, ek1 ek1Var) {
        zl0 zl0Var;
        kf7 kf7Var2;
        String str;
        Object next;
        kf7 kf7Var3;
        if (ek1Var instanceof zl0) {
            zl0Var = (zl0) ek1Var;
            int i = zl0Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zl0Var.l0 = i - Integer.MIN_VALUE;
            } else {
                zl0Var = new zl0(this, ek1Var);
            }
        }
        Object obj = zl0Var.j0;
        int i2 = zl0Var.l0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            String str2 = kf7Var.a;
            Log.i("CXCP", "Camera2DeviceManagerImpl#processRequestCloseById(" + vo0.b(str2) + ")");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                if (tt3.o0(((rl0) obj2).a.a.a, str2)) {
                    arrayList.add(obj2);
                }
            }
            zl0Var.h0 = kf7Var;
            zl0Var.i0 = str2;
            zl0Var.l0 = 1;
            c(arrayList);
            if (dj9Var != jm1Var) {
                kf7Var2 = kf7Var;
                str = str2;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kf7Var3 = zl0Var.h0;
            x32.R(obj);
            kf7Var2 = kf7Var3;
            kf7Var2.b.X(dj9Var);
            return dj9Var;
        }
        str = zl0Var.i0;
        kf7Var2 = zl0Var.h0;
        x32.R(obj);
        LinkedHashSet linkedHashSet = this.g;
        Iterator it = linkedHashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (tt3.o0(((k9) next).a.a, str)) {
                break;
            }
        }
        k9 k9Var = (k9) next;
        if (k9Var != null) {
            linkedHashSet.remove(k9Var);
            k9Var.c();
            zl0Var.h0 = kf7Var2;
            zl0Var.i0 = null;
            zl0Var.l0 = 2;
            if (k9Var.b(zl0Var) != jm1Var) {
                kf7Var3 = kf7Var2;
                kf7Var2 = kf7Var3;
            }
            return jm1Var;
        }
        kf7Var2.b.X(dj9Var);
        return dj9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0283, code lost:
    
        if (b(r13, r0) != r1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x029d, code lost:
    
        if (defpackage.dj9.a == r1) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0136 A[LOOP:3: B:45:0x0134->B:46:0x0136, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(sf7 sf7Var, pz1 pz1Var, ek1 ek1Var) {
        am0 am0Var;
        String str;
        ArrayList arrayList;
        sf7 sf7Var2;
        ArrayList arrayList2;
        int size;
        int i;
        Iterator it;
        fm0 fm0Var;
        String str2;
        sf7 sf7Var3;
        ul0 ul0Var;
        if (ek1Var instanceof am0) {
            am0Var = (am0) ek1Var;
            int i2 = am0Var.o0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                am0Var.o0 = i2 - Integer.MIN_VALUE;
            } else {
                am0Var = new am0(this, ek1Var);
            }
        }
        Object objI = am0Var.m0;
        Object obj = jm1.X;
        switch (am0Var.o0) {
            case 0:
                x32.R(objI);
                str = sf7Var.a.a;
                fo0.A("Camera2DeviceManagerImpl#processRequestOpen(", vo0.b(str), ")", "CXCP");
                if (sf7Var.b.isEmpty()) {
                    LinkedHashSet linkedHashSet = this.g;
                    arrayList = new ArrayList();
                    for (Object obj2 : linkedHashSet) {
                        if (!tt3.o0(((k9) obj2).a.a, str)) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    Set setX1 = i81.x1(i81.a1(new vo0(sf7Var.a.a), sf7Var.b));
                    LinkedHashSet linkedHashSet2 = this.g;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : linkedHashSet2) {
                        if (!((k9) obj3).b.equals(setX1)) {
                            arrayList3.add(obj3);
                        }
                    }
                    arrayList = arrayList3;
                }
                if (!arrayList.isEmpty()) {
                    this.g.removeAll(arrayList);
                    ArrayList arrayList4 = this.h;
                    ArrayList arrayList5 = new ArrayList();
                    int size2 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj4 = arrayList4.get(i3);
                        i3++;
                        if (arrayList.contains(((rl0) obj4).b)) {
                            arrayList5.add(obj4);
                        }
                    }
                    am0Var.h0 = sf7Var;
                    am0Var.i0 = pz1Var;
                    am0Var.j0 = str;
                    am0Var.k0 = arrayList;
                    am0Var.o0 = 1;
                    c(arrayList5);
                    if (dj9.a != obj) {
                        ArrayList arrayList6 = arrayList;
                        sf7Var2 = sf7Var;
                        arrayList2 = arrayList6;
                        size = arrayList2.size();
                        i = 0;
                        while (i < size) {
                            Object obj5 = arrayList2.get(i);
                            i++;
                            ((k9) obj5).c();
                        }
                        it = arrayList2.iterator();
                        while (it.hasNext()) {
                            k9 k9Var = (k9) it.next();
                            am0Var.h0 = sf7Var2;
                            am0Var.i0 = pz1Var;
                            am0Var.j0 = str;
                            am0Var.k0 = null;
                            am0Var.l0 = it;
                            am0Var.o0 = 2;
                            if (k9Var.b(am0Var) == obj) {
                            }
                        }
                        String str3 = str;
                        fm0Var = this.c;
                        uv9 uv9Var = sf7Var2.a;
                        fm0Var.getClass();
                        str3.getClass();
                        synchronized (fm0Var.b) {
                            fm0Var.c.put(new vo0(str3), uv9Var);
                        }
                        am0Var.h0 = sf7Var2;
                        am0Var.i0 = null;
                        am0Var.j0 = str3;
                        am0Var.k0 = null;
                        am0Var.l0 = null;
                        am0Var.o0 = 3;
                        objI = i(str3, sf7Var2, pz1Var, am0Var);
                        if (objI != obj) {
                            str2 = str3;
                            sf7Var3 = sf7Var2;
                            ul0Var = (ul0) objI;
                            if (!(ul0Var instanceof sl0)) {
                                sl0 sl0Var = (sl0) ul0Var;
                                ao0 ao0Var = sl0Var.a;
                                if (ao0Var == null || ao0Var.a == 13) {
                                    Log.w("CXCP", "Failed to retrieve active camera for " + vo0.b(str2) + ". Camera might have been aborted or closed during opening.");
                                } else {
                                    Log.e("CXCP", "Failed to retrieve active camera for " + vo0.b(str2) + ". Last camera error was " + ao0.a(sl0Var.a.a));
                                }
                                return dj9.a;
                            }
                            if (!(ul0Var instanceof tl0)) {
                                qi0.p("Check failed.");
                                return null;
                            }
                            tl0 tl0Var = (tl0) ul0Var;
                            k9 k9Var2 = tl0Var.a;
                            pr5 pr5Var = tl0Var.b;
                            if (sf7Var3.b.isEmpty()) {
                                uv9 uv9Var2 = sf7Var3.a;
                                am0Var.h0 = null;
                                am0Var.i0 = null;
                                am0Var.j0 = null;
                                am0Var.k0 = null;
                                am0Var.l0 = null;
                                am0Var.o0 = 6;
                                k9Var2.d(uv9Var2, pr5Var);
                                break;
                            } else {
                                List list = sf7Var3.b;
                                if (!list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        String str4 = ((vo0) it2.next()).a;
                                        ArrayList arrayList7 = this.h;
                                        if (arrayList7 == null || !arrayList7.isEmpty()) {
                                            int size3 = arrayList7.size();
                                            int i4 = 0;
                                            while (i4 < size3) {
                                                Object obj6 = arrayList7.get(i4);
                                                i4++;
                                                if (tt3.o0(((rl0) obj6).b.a.a, str4)) {
                                                    break;
                                                }
                                            }
                                        }
                                        this.h.add(new rl0(sf7Var3, k9Var2, pr5Var));
                                        return dj9.a;
                                        break;
                                    }
                                }
                                uv9 uv9Var3 = sf7Var3.a;
                                am0Var.h0 = sf7Var3;
                                am0Var.i0 = null;
                                am0Var.j0 = null;
                                am0Var.k0 = null;
                                am0Var.l0 = null;
                                am0Var.o0 = 4;
                                k9Var2.d(uv9Var3, pr5Var);
                                if (dj9.a != obj) {
                                    Set setX12 = i81.x1(sf7Var3.b);
                                    am0Var.h0 = null;
                                    am0Var.i0 = null;
                                    am0Var.j0 = null;
                                    am0Var.k0 = null;
                                    am0Var.l0 = null;
                                    am0Var.o0 = 5;
                                    break;
                                }
                            }
                        }
                    }
                    return obj;
                }
                sf7Var2 = sf7Var;
                String str32 = str;
                fm0Var = this.c;
                uv9 uv9Var4 = sf7Var2.a;
                fm0Var.getClass();
                str32.getClass();
                synchronized (fm0Var.b) {
                }
                break;
            case 1:
                arrayList2 = am0Var.k0;
                String str5 = am0Var.j0;
                pz1 pz1Var2 = am0Var.i0;
                sf7Var2 = am0Var.h0;
                x32.R(objI);
                str = str5;
                pz1Var = pz1Var2;
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                }
                it = arrayList2.iterator();
                while (it.hasNext()) {
                }
                String str322 = str;
                fm0Var = this.c;
                uv9 uv9Var42 = sf7Var2.a;
                fm0Var.getClass();
                str322.getClass();
                synchronized (fm0Var.b) {
                }
                break;
            case 2:
                it = am0Var.l0;
                String str6 = am0Var.j0;
                pz1 pz1Var3 = am0Var.i0;
                sf7Var2 = am0Var.h0;
                x32.R(objI);
                str = str6;
                pz1Var = pz1Var3;
                while (it.hasNext()) {
                }
                String str3222 = str;
                fm0Var = this.c;
                uv9 uv9Var422 = sf7Var2.a;
                fm0Var.getClass();
                str3222.getClass();
                synchronized (fm0Var.b) {
                }
                break;
            case 3:
                String str7 = am0Var.j0;
                sf7 sf7Var4 = am0Var.h0;
                x32.R(objI);
                str2 = str7;
                sf7Var3 = sf7Var4;
                ul0Var = (ul0) objI;
                if (!(ul0Var instanceof sl0)) {
                }
                break;
            case 4:
                sf7Var3 = am0Var.h0;
                x32.R(objI);
                Set setX122 = i81.x1(sf7Var3.b);
                am0Var.h0 = null;
                am0Var.i0 = null;
                am0Var.j0 = null;
                am0Var.k0 = null;
                am0Var.l0 = null;
                am0Var.o0 = 5;
                break;
            case 5:
                x32.R(objI);
                return dj9.a;
            case 6:
                x32.R(objI);
                return dj9.a;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        r7 = r0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        if (r7 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
    
        r0.c();
        r13.h0 = r8;
        r13.i0 = r15;
        r13.j0 = r11;
        r13.k0 = r2;
        r13.l0 = r0;
        r13.o0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        if (r0.b(r13) != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0093, code lost:
    
        r9 = r8;
        r8 = r15;
        r15 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0093 -> B:28:0x0096). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, sf7 sf7Var, pz1 pz1Var, fk1 fk1Var) {
        cm0 cm0Var;
        String str2;
        sf7 sf7Var2;
        pz1 pz1Var2;
        Iterator it;
        cm0 cm0Var2;
        boolean zHasNext;
        Object obj;
        k9 k9Var;
        pr5 pr5VarA;
        sf7 sf7Var3;
        String str3;
        ql0 ql0Var;
        if (fk1Var instanceof cm0) {
            cm0Var = (cm0) fk1Var;
            int i = cm0Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                cm0Var.o0 = i - Integer.MIN_VALUE;
            } else {
                cm0Var = new cm0(this, fk1Var);
            }
        }
        Object objD = cm0Var.m0;
        int i2 = cm0Var.o0;
        LinkedHashSet linkedHashSet = this.g;
        if (i2 == 0) {
            x32.R(objD);
            str2 = str;
            sf7Var2 = sf7Var;
            pz1Var2 = pz1Var;
            it = linkedHashSet.iterator();
            cm0Var2 = cm0Var;
            while (true) {
                zHasNext = it.hasNext();
                obj = jm1.X;
                if (!zHasNext) {
                }
            }
            if (k9Var == null) {
            }
            if (pr5VarA != null) {
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sf7Var3 = cm0Var.i0;
                str3 = cm0Var.h0;
                x32.R(objD);
                ql0Var = (ql0) objD;
                if (ql0Var instanceof pl0) {
                    if (!(ql0Var instanceof ol0)) {
                        k91.d();
                        return null;
                    }
                    Log.i("CXCP", "PruningCameraDeviceManager: Failed to open ".concat(vo0.b(str3)));
                    uv9 uv9Var = sf7Var3.a;
                    ao0 ao0Var = ((ol0) ql0Var).a;
                    uv9Var.a(ao0Var);
                    return new sl0(ao0Var);
                }
                k9Var = ((pl0) ql0Var).a;
                pr5VarA = k9Var.a();
                if (pr5VarA == null) {
                    Log.i("CXCP", "PruningCameraDeviceManager: Failed to open " + vo0.b(str3) + ": Camera may have been closed (possibly due to an error) immediately after opening");
                    sf7Var3.a.a(null);
                    return new sl0(null);
                }
                Log.i("CXCP", "PruningCameraDeviceManager: " + vo0.b(str3) + " opened successfully");
                linkedHashSet.add(k9Var);
                if (pr5VarA != null) {
                    return new tl0(k9Var, pr5VarA);
                }
                qi0.p("Required value was null.");
                return null;
            }
            k9 k9Var2 = cm0Var.l0;
            it = cm0Var.k0;
            pz1 pz1Var3 = cm0Var.j0;
            sf7 sf7Var4 = cm0Var.i0;
            String str4 = cm0Var.h0;
            x32.R(objD);
            cm0Var2 = cm0Var;
            pz1Var2 = pz1Var3;
            linkedHashSet.remove(k9Var2);
            sf7Var2 = sf7Var4;
            str2 = str4;
            while (true) {
                zHasNext = it.hasNext();
                obj = jm1.X;
                if (!zHasNext) {
                    k9Var = (k9) it.next();
                    if (tt3.o0(k9Var.a.a, str2)) {
                        break;
                    }
                } else {
                    k9Var = null;
                    pr5VarA = null;
                    break;
                }
            }
            if (k9Var == null) {
                List list = sf7Var2.b;
                jk0 jk0Var = sf7Var2.d;
                cm0Var2.h0 = str2;
                cm0Var2.i0 = sf7Var2;
                cm0Var2.j0 = null;
                cm0Var2.k0 = null;
                cm0Var2.l0 = null;
                cm0Var2.o0 = 2;
                objD = d(str2, list, jk0Var, pz1Var2, this.e, cm0Var2);
                if (objD != obj) {
                    sf7Var3 = sf7Var2;
                    str3 = str2;
                    ql0Var = (ql0) objD;
                    if (ql0Var instanceof pl0) {
                    }
                }
                return obj;
            }
            if (pr5VarA != null) {
            }
        }
    }
}
