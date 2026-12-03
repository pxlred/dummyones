package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fm9 {
    public final nl9 a;
    public final zz8 b;
    public final Object c;
    public ed1 d;
    public final my e;
    public final et f;
    public boolean g;
    public final LinkedHashMap h;
    public final LinkedHashMap i;
    public final LinkedHashSet j;
    public final LinkedHashSet k;
    public tf7 l;
    public wa m;
    public xa n;
    public v70 o;
    public final bm9 p;
    public final my q;

    public fm9(nl9 nl9Var, zz8 zz8Var) {
        nl9Var.getClass();
        this.a = nl9Var;
        this.b = zz8Var;
        this.c = new Object();
        this.e = rw.u(0);
        this.f = new et();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
        this.p = new bm9(this);
        this.q = rw.u(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        dm9 dm9Var;
        ad7 ad7Var;
        ed1 ed1Var;
        ef7 ef7Var;
        ef7 ef7Var2;
        ed1 ed1Var2;
        int iIncrementAndGet;
        if (fk1Var instanceof dm9) {
            dm9Var = (dm9) fk1Var;
            int i = dm9Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                dm9Var.k0 = i - Integer.MIN_VALUE;
            } else {
                dm9Var = new dm9(this, fk1Var);
            }
        }
        Object objJ = dm9Var.i0;
        jm1 jm1Var = jm1.X;
        int i2 = dm9Var.k0;
        if (i2 == 0) {
            ad7 ad7VarE = yf9.e(objJ);
            try {
                qo0 qo0VarA = this.a.a();
                dm9Var.h0 = ad7VarE;
                dm9Var.k0 = 1;
                objJ = qo0VarA.j(dm9Var);
                if (objJ == jm1Var) {
                    return jm1Var;
                }
                ad7Var = ad7VarE;
            } catch (CancellationException e) {
                e = e;
                ad7Var = ad7VarE;
                if (o32.P(3, "CXCP")) {
                }
                synchronized (this.c) {
                }
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var = dm9Var.h0;
            try {
                x32.R(objJ);
            } catch (CancellationException e2) {
                e = e2;
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "Cannot acquire session at " + this, e);
                }
                synchronized (this.c) {
                    if (this.g) {
                        this.g = false;
                        ad7Var.X = this.d;
                        this.d = null;
                    }
                }
                ed1Var = (ed1) ad7Var.X;
                if (ed1Var != null) {
                }
                return dj9.a;
            }
        }
        AutoCloseable autoCloseable = (AutoCloseable) objJ;
        try {
            to0 to0Var = (to0) autoCloseable;
            synchronized (this.c) {
                if (this.j.isEmpty()) {
                    ef7Var2 = null;
                    ef7Var = null;
                } else {
                    tf7 tf7Var = this.l;
                    List listS1 = i81.s1(this.j);
                    LinkedHashMap linkedHashMapJ0 = q65.j0(this.b.a(this.l), q65.n0(this.h));
                    LinkedHashMap linkedHashMapO0 = q65.o0(this.i);
                    ki5 ki5Var = vx8.b;
                    my myVar = this.e;
                    myVar.getClass();
                    linkedHashMapO0.put(ki5Var, new Integer(my.b.incrementAndGet(myVar)));
                    ArrayList arrayListU1 = i81.u1(this.k);
                    arrayListU1.add(this.p);
                    ef7Var = new ef7(listS1, linkedHashMapJ0, linkedHashMapO0, arrayListU1, tf7Var, 32);
                    ef7Var2 = ef7Var;
                }
                ed1Var2 = this.d;
                this.g = false;
                this.d = null;
            }
            if (ef7Var == null) {
                if (to0Var.X.a()) {
                    k91.e("Cannot call stopRepeating on ", to0Var, " after close.");
                } else {
                    to0Var.Y.d(null);
                }
                ad7Var.X = ed1Var2;
            } else {
                if (ed1Var2 != null) {
                    synchronized (this.c) {
                        this.f.addLast(new cm9(this.e.a, ed1Var2));
                        my myVar2 = this.q;
                        myVar2.getClass();
                        iIncrementAndGet = my.b.incrementAndGet(myVar2);
                    }
                    tt3.q0(iIncrementAndGet);
                }
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "Update RepeatingRequest: " + ef7Var2);
                }
                to0Var.getClass();
                ef7Var2.getClass();
                if (to0Var.X.a()) {
                    k91.e("Cannot call startRepeating on ", to0Var, " after close.");
                } else {
                    to0Var.Y.d(ef7Var2);
                }
                b(to0Var, ef7Var2.b);
            }
            r55.D(autoCloseable, null);
            ed1Var = (ed1) ad7Var.X;
            if (ed1Var != null) {
                ed1Var.X(dj9.a);
            }
            return dj9.a;
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(to0 to0Var, Map map) {
        wa waVarJ;
        xa xaVar;
        Object next;
        CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
        key.getClass();
        v70 v70Var = null;
        Object obj = map != null ? map.get(key) : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            int iIntValue = num.intValue();
            List list = wa.b;
            waVarJ = rr5.J(iIntValue);
        } else {
            waVarJ = null;
        }
        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AF_MODE;
        key2.getClass();
        Object obj2 = map != null ? map.get(key2) : null;
        Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Iterator it = xa.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((xa) next).a == iIntValue2) {
                        break;
                    }
                }
            }
            xaVar = (xa) next;
        } else {
            xaVar = null;
        }
        CaptureRequest.Key key3 = CaptureRequest.CONTROL_AWB_MODE;
        key3.getClass();
        Object obj3 = map != null ? map.get(key3) : null;
        Integer num3 = obj3 instanceof Integer ? (Integer) obj3 : null;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Iterator it2 = v70.b.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((v70) next2).a == iIntValue3) {
                    v70Var = next2;
                    break;
                }
            }
            v70Var = v70Var;
        }
        v70 v70Var2 = v70Var;
        boolean z = false;
        boolean z2 = (waVarJ == null || waVarJ.equals(this.m)) ? false : true;
        boolean z3 = (xaVar == null || xaVar.equals(this.n)) ? false : true;
        if (v70Var2 != null && !v70Var2.equals(this.o)) {
            z = true;
        }
        if (z2 || z3 || z) {
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", "UseCaseCameraState: Updating 3A modes: AE(" + waVarJ + ", changed=" + z2 + "), AF(" + xaVar + ", changed=" + z3 + "), AWB(" + v70Var2 + ", changed=" + z + ")");
            }
            vn0.d(to0Var, waVarJ, xaVar, v70Var2, null, null, null, 504);
            if (waVarJ != null) {
                this.m = waVarJ;
            }
            if (xaVar != null) {
                this.n = xaVar;
            }
            if (v70Var2 != null) {
                this.o = v70Var2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(LinkedHashMap linkedHashMap, Map map, Set set, tf7 tf7Var, Set set2, fk1 fk1Var) {
        em9 em9Var;
        ad7 ad7Var;
        if (fk1Var instanceof em9) {
            em9Var = (em9) fk1Var;
            int i = em9Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                em9Var.k0 = i - Integer.MIN_VALUE;
            } else {
                em9Var = new em9(this, fk1Var);
            }
        }
        Object obj = em9Var.i0;
        Object obj2 = jm1.X;
        int i2 = em9Var.k0;
        if (i2 == 0) {
            ad7 ad7VarE = yf9.e(obj);
            synchronized (this.c) {
                try {
                    if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", "UseCaseCameraState#updateState: parameters = " + linkedHashMap + ", internalParameters = " + map + ", streams = " + set + ", template = " + tf7Var);
                    }
                    if (linkedHashMap != null) {
                        this.h.clear();
                        this.h.putAll(linkedHashMap);
                    }
                    if (map != null) {
                        this.i.clear();
                        this.i.putAll(map);
                    }
                    if (set != null) {
                        this.j.clear();
                        this.j.addAll(set);
                    }
                    if (tf7Var != null) {
                        this.l = tf7Var;
                    }
                    if (set2 != null) {
                        this.k.clear();
                        this.k.addAll(set2);
                    }
                    ed1 ed1Var = this.d;
                    if (ed1Var == null) {
                        ed1Var = new ed1();
                        this.d = ed1Var;
                    }
                    if (this.g) {
                        return ed1Var;
                    }
                    this.g = true;
                    ad7VarE.X = ed1Var;
                    em9Var.h0 = ad7VarE;
                    em9Var.k0 = 1;
                    if (a(em9Var) == obj2) {
                        return obj2;
                    }
                    ad7Var = ad7VarE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var = em9Var.h0;
            x32.R(obj);
        }
        return ad7Var.X;
    }
}
