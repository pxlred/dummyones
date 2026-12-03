package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class g24 implements t14 {
    public static final /* synthetic */ long X;
    public static final /* synthetic */ long Y;
    public static final /* synthetic */ int Z = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = vt.a;
        Y = unsafe.objectFieldOffset(g24.class.getDeclaredField("_state$volatile"));
        X = unsafe.objectFieldOffset(g24.class.getDeclaredField("_parentHandle$volatile"));
    }

    public g24(boolean z) {
        this._state$volatile = z ? dt1.p : dt1.o;
    }

    public static gy0 a0(zw4 zw4Var) {
        while (zw4Var.k()) {
            zw4Var = zw4Var.j();
        }
        while (true) {
            zw4Var = zw4Var.i();
            if (!zw4Var.k()) {
                if (zw4Var instanceof gy0) {
                    return (gy0) zw4Var;
                }
                if (zw4Var instanceof aw5) {
                    return null;
                }
            }
        }
    }

    public static String l0(Object obj) {
        if (!(obj instanceof a24)) {
            return obj instanceof lo3 ? ((lo3) obj).d() ? "Active" : "New" : obj instanceof hd1 ? "Cancelled" : "Completed";
        }
        a24 a24Var = (a24) obj;
        return a24Var.e() ? "Cancelling" : a24Var.f() ? "Completing" : "Active";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable] */
    public final Throwable A(Object obj) {
        CancellationException cancellationExceptionB;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new u14(r(), null, this) : th;
        }
        obj.getClass();
        g24 g24Var = (g24) obj;
        Object objQ = g24Var.Q();
        if (objQ instanceof a24) {
            cancellationExceptionB = ((a24) objQ).b();
        } else if (objQ instanceof hd1) {
            cancellationExceptionB = ((hd1) objQ).a;
        } else {
            if (objQ instanceof lo3) {
                ju1.n("Cannot be cancelling child in this state: ", objQ);
                return null;
            }
            cancellationExceptionB = null;
        }
        CancellationException cancellationException = cancellationExceptionB instanceof CancellationException ? cancellationExceptionB : null;
        return cancellationException == null ? new u14("Parent job is ".concat(l0(objQ)), cancellationExceptionB, g24Var) : cancellationException;
    }

    @Override // defpackage.t14
    public final CancellationException B() {
        CancellationException cancellationException;
        Object objQ = Q();
        if (objQ instanceof a24) {
            Throwable thB = ((a24) objQ).b();
            if (thB == null) {
                ju1.n("Job is still new or active: ", this);
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
            return cancellationException == null ? new u14(strConcat, thB, this) : cancellationException;
        }
        if (objQ instanceof lo3) {
            ju1.n("Job is still new or active: ", this);
            return null;
        }
        if (!(objQ instanceof hd1)) {
            return new u14(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((hd1) objQ).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new u14(r(), th, this) : cancellationException;
    }

    @Override // defpackage.zl1
    public final Object E(v13 v13Var, Object obj) {
        return v13Var.l(obj, this);
    }

    public final Object F(a24 a24Var, Object obj) throws Throwable {
        a24 a24Var2;
        Throwable th;
        Throwable thJ;
        g24 g24Var;
        a24 a24Var3;
        hd1 hd1Var = obj instanceof hd1 ? (hd1) obj : null;
        Throwable th2 = hd1Var != null ? hd1Var.a : null;
        synchronized (a24Var) {
            try {
                a24Var.e();
                ArrayList arrayListG = a24Var.g(th2);
                thJ = J(a24Var, arrayListG);
                if (thJ != null) {
                    try {
                        if (arrayListG.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                            int size = arrayListG.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayListG.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != thJ && th3 != thJ && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    x32.e(thJ, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        a24Var2 = a24Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                a24Var2 = a24Var;
                th = th5;
            }
        }
        if (thJ != null && thJ != th2) {
            obj = new hd1(thJ, false);
        }
        if (thJ != null && (q(thJ) || R(thJ))) {
            obj.getClass();
            vt.a.compareAndSwapInt((hd1) obj, hd1.b, 0, 1);
        }
        c0(obj);
        Object mo3Var = obj instanceof lo3 ? new mo3((lo3) obj) : obj;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = Y;
            g24Var = this;
            a24Var3 = a24Var;
            if (unsafe.compareAndSwapObject(g24Var, j, a24Var3, mo3Var) || unsafe.getObjectVolatile(g24Var, j) != a24Var3) {
                break;
            }
            this = g24Var;
            a24Var = a24Var3;
        }
        g24Var.v(a24Var3, obj);
        return obj;
    }

    public final Object I() throws Throwable {
        Object objQ = Q();
        if (objQ instanceof lo3) {
            qi0.p("This job has not completed yet");
            return null;
        }
        if (objQ instanceof hd1) {
            throw ((hd1) objQ).a;
        }
        return dt1.q0(objQ);
    }

    public final Throwable J(a24 a24Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (a24Var.e()) {
                return new u14(r(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof pa9) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof pa9)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // defpackage.zl1
    public final zl1 K(yl1 yl1Var) {
        return bi1.C(this, yl1Var);
    }

    public boolean L() {
        return true;
    }

    public final aj0 M() {
        d24 d24Var = d24.l0;
        eh9.U(3, d24Var);
        e24 e24Var = e24.l0;
        eh9.U(3, e24Var);
        return new aj0(this, d24Var, e24Var, (yf0) null);
    }

    public boolean O() {
        return this instanceof ed1;
    }

    public final aw5 P(lo3 lo3Var) {
        aw5 aw5VarC = lo3Var.c();
        if (aw5VarC != null) {
            return aw5VarC;
        }
        if (lo3Var instanceof ae2) {
            return new aw5();
        }
        if (lo3Var instanceof x14) {
            i0((x14) lo3Var);
            return null;
        }
        ju1.n("State should have list: ", lo3Var);
        return null;
    }

    public final Object Q() {
        return vt.a.getObjectVolatile(this, Y);
    }

    public boolean R(Throwable th) {
        return false;
    }

    public final void T(t14 t14Var) {
        long j = X;
        gw5 gw5Var = gw5.X;
        if (t14Var == null) {
            vt.a.putObjectVolatile(this, j, gw5Var);
            return;
        }
        t14Var.start();
        fy0 fy0VarS = t14Var.s(this);
        Unsafe unsafe = vt.a;
        unsafe.putObjectVolatile(this, j, fy0VarS);
        if (V()) {
            fy0VarS.a();
            unsafe.putObjectVolatile(this, j, gw5Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0088, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m42 U(boolean z, x14 x14Var) {
        g24 g24Var;
        x14 x14Var2;
        boolean zE;
        x14Var.h0 = this;
        loop0: while (true) {
            Object objQ = this.Q();
            if (objQ instanceof ae2) {
                ae2 ae2Var = (ae2) objQ;
                if (ae2Var.X) {
                    while (true) {
                        Unsafe unsafe = vt.a;
                        long j = Y;
                        g24Var = this;
                        x14Var2 = x14Var;
                        if (unsafe.compareAndSwapObject(g24Var, j, objQ, x14Var2)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(g24Var, j) != objQ) {
                            break;
                        }
                        this = g24Var;
                        x14Var = x14Var2;
                    }
                } else {
                    g24Var = this;
                    x14Var2 = x14Var;
                    g24Var.e0(ae2Var);
                }
                this = g24Var;
                x14Var = x14Var2;
            } else {
                g24Var = this;
                x14Var2 = x14Var;
                boolean z2 = objQ instanceof lo3;
                gw5 gw5Var = gw5.X;
                if (z2) {
                    lo3 lo3Var = (lo3) objQ;
                    aw5 aw5VarC = lo3Var.c();
                    if (aw5VarC == null) {
                        g24Var.i0((x14) objQ);
                    } else {
                        if (x14Var2.m()) {
                            a24 a24Var = lo3Var instanceof a24 ? (a24) lo3Var : null;
                            Throwable thB = a24Var != null ? a24Var.b() : null;
                            if (thB == null) {
                                zE = aw5VarC.e(x14Var2, 5);
                            } else if (z) {
                                x14Var2.n(thB);
                                return gw5Var;
                            }
                        } else {
                            zE = aw5VarC.e(x14Var2, 1);
                        }
                        if (zE) {
                            break;
                        }
                    }
                    this = g24Var;
                    x14Var = x14Var2;
                } else if (z) {
                    Object objQ2 = g24Var.Q();
                    hd1 hd1Var = objQ2 instanceof hd1 ? (hd1) objQ2 : null;
                    x14Var2.n(hd1Var != null ? hd1Var.a : null);
                }
            }
        }
        return x14Var2;
    }

    public final boolean V() {
        return !(Q() instanceof lo3);
    }

    public boolean W() {
        return this instanceof ed0;
    }

    public final boolean X(Object obj) {
        Object objM0;
        do {
            objM0 = m0(Q(), obj);
            if (objM0 == dt1.j) {
                return false;
            }
            if (objM0 == dt1.k) {
                return true;
            }
        } while (objM0 == dt1.l);
        c(objM0);
        return true;
    }

    public final Object Y(Object obj) {
        Object objM0;
        do {
            objM0 = m0(Q(), obj);
            if (objM0 == dt1.j) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                hd1 hd1Var = obj instanceof hd1 ? (hd1) obj : null;
                throw new IllegalStateException(str, hd1Var != null ? hd1Var.a : null);
            }
        } while (objM0 == dt1.l);
        return objM0;
    }

    public String Z() {
        return getClass().getSimpleName();
    }

    public final void b0(aw5 aw5Var, Throwable th) {
        aw5Var.e(new lk4(4), 4);
        Object objH = aw5Var.h();
        objH.getClass();
        id1 id1Var = null;
        for (zw4 zw4VarI = (zw4) objH; !zw4VarI.equals(aw5Var); zw4VarI = zw4VarI.i()) {
            if ((zw4VarI instanceof x14) && ((x14) zw4VarI).m()) {
                try {
                    ((x14) zw4VarI).n(th);
                } catch (Throwable th2) {
                    if (id1Var != null) {
                        x32.e(id1Var, th2);
                    } else {
                        id1Var = new id1("Exception in completion handler " + zw4VarI + " for " + this, th2);
                    }
                }
            }
        }
        if (id1Var != null) {
            S(id1Var);
        }
        q(th);
    }

    @Override // defpackage.t14
    public boolean d() {
        Object objQ = Q();
        return (objQ instanceof lo3) && ((lo3) objQ).d();
    }

    public final void e0(ae2 ae2Var) {
        aw5 aw5Var = new aw5();
        lo3 ho3Var = ae2Var.X ? aw5Var : new ho3(aw5Var);
        while (true) {
            Unsafe unsafe = vt.a;
            long j = Y;
            g24 g24Var = this;
            ae2 ae2Var2 = ae2Var;
            if (unsafe.compareAndSwapObject(g24Var, j, ae2Var2, ho3Var) || unsafe.getObjectVolatile(g24Var, j) != ae2Var2) {
                return;
            }
            this = g24Var;
            ae2Var = ae2Var2;
        }
    }

    public void f(Object obj) {
        c(obj);
    }

    @Override // defpackage.zl1
    public final zl1 f0(zl1 zl1Var) {
        return bi1.I(this, zl1Var);
    }

    public final Object g(ek1 ek1Var) {
        Object objQ;
        do {
            objQ = Q();
            if (!(objQ instanceof lo3)) {
                if (objQ instanceof hd1) {
                    throw ((hd1) objQ).a;
                }
                return dt1.q0(objQ);
            }
        } while (j0(objQ) < 0);
        y14 y14Var = new y14(a52.N(ek1Var), this);
        y14Var.q();
        y14Var.t(new ys0(y12.j0(this, true, new ih7(y14Var)), (byte) 2));
        return y14Var.o();
    }

    @Override // defpackage.t14
    public final ka4 g0() {
        f24 f24Var = f24.l0;
        eh9.U(3, f24Var);
        return new ka4(this, f24Var, (byte) 16);
    }

    @Override // defpackage.xl1
    public final yl1 getKey() {
        return u02.t0;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[PHI: r0
      0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(Object obj) {
        g24 g24Var;
        ln0 ln0Var;
        Object objM0;
        Object objM02 = dt1.j;
        if (O()) {
            do {
                Object objQ = Q();
                if (!(objQ instanceof lo3) || ((objQ instanceof a24) && ((a24) objQ).f())) {
                    objM02 = dt1.j;
                    break;
                }
                objM02 = m0(objQ, new hd1(A(obj), false));
            } while (objM02 == dt1.l);
            if (objM02 != dt1.k) {
                if (objM02 == dt1.j) {
                    Throwable thA = null;
                    loop1: while (true) {
                        Object objQ2 = this.Q();
                        if (!(objQ2 instanceof a24)) {
                            if (!(objQ2 instanceof lo3)) {
                                g24Var = this;
                                objM0 = dt1.m;
                                break;
                            }
                            if (thA == null) {
                                thA = this.A(obj);
                            }
                            lo3 lo3Var = (lo3) objQ2;
                            if (lo3Var.d()) {
                                aw5 aw5VarP = this.P(lo3Var);
                                if (aw5VarP == null) {
                                    g24Var = this;
                                } else {
                                    a24 a24Var = new a24(aw5VarP, thA);
                                    while (true) {
                                        Unsafe unsafe = vt.a;
                                        long j = Y;
                                        g24Var = this;
                                        if (unsafe.compareAndSwapObject(g24Var, j, lo3Var, a24Var)) {
                                            g24Var.b0(aw5VarP, thA);
                                            objM0 = dt1.j;
                                            break loop1;
                                        }
                                        if (unsafe.getObjectVolatile(g24Var, j) != lo3Var) {
                                            break;
                                        }
                                        this = g24Var;
                                    }
                                }
                                this = g24Var;
                            } else {
                                g24Var = this;
                                objM0 = g24Var.m0(objQ2, new hd1(thA, false));
                                if (objM0 == dt1.j) {
                                    ju1.n("Cannot happen in ", objQ2);
                                    return false;
                                }
                                if (objM0 != dt1.l) {
                                    break;
                                }
                                this = g24Var;
                            }
                        } else {
                            synchronized (objQ2) {
                                if (vt.a.getObjectVolatile((a24) objQ2, a24.Y) == dt1.n) {
                                    ln0Var = dt1.m;
                                } else {
                                    boolean zE = ((a24) objQ2).e();
                                    if (obj != null || !zE) {
                                        if (thA == null) {
                                            thA = this.A(obj);
                                        }
                                        ((a24) objQ2).a(thA);
                                    }
                                    Throwable thB = zE ? null : ((a24) objQ2).b();
                                    if (thB != null) {
                                        this.b0(((a24) objQ2).X, thB);
                                    }
                                    ln0Var = dt1.j;
                                }
                            }
                            g24Var = this;
                            objM02 = ln0Var;
                        }
                    }
                    objM02 = objM0;
                } else {
                    g24Var = this;
                }
                if (objM02 != dt1.j && objM02 != dt1.k) {
                    if (objM02 == dt1.m) {
                        return false;
                    }
                    g24Var.c(objM02);
                    return true;
                }
            }
        }
        return true;
    }

    public void i(Throwable th) {
        h(th);
    }

    public final void i0(x14 x14Var) {
        x14 x14Var2;
        g24 g24Var;
        aw5 aw5Var = new aw5();
        Unsafe unsafe = vt.a;
        unsafe.putObjectVolatile(aw5Var, zw4.Y, x14Var);
        long j = zw4.X;
        unsafe.putObjectVolatile(aw5Var, j, x14Var);
        loop0: while (true) {
            if (x14Var.h() != x14Var) {
                x14Var2 = x14Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = vt.a;
                x14Var2 = x14Var;
                if (unsafe2.compareAndSwapObject(x14Var2, zw4.X, x14Var, aw5Var)) {
                    aw5Var.g(x14Var2);
                    break loop0;
                }
                g24Var = this;
                x14Var = x14Var2;
                if (unsafe2.getObjectVolatile(x14Var2, j) != x14Var2) {
                    break;
                } else {
                    this = g24Var;
                }
            }
            this = g24Var;
        }
        zw4 zw4VarI = x14Var2.i();
        while (true) {
            Unsafe unsafe3 = vt.a;
            long j2 = Y;
            g24 g24Var2 = this;
            if (unsafe3.compareAndSwapObject(g24Var2, j2, x14Var2, zw4VarI) || unsafe3.getObjectVolatile(g24Var2, j2) != x14Var2) {
                return;
            } else {
                this = g24Var2;
            }
        }
    }

    @Override // defpackage.t14
    public final boolean isCancelled() {
        Object objQ = Q();
        if (objQ instanceof hd1) {
            return true;
        }
        return (objQ instanceof a24) && ((a24) objQ).e();
    }

    @Override // defpackage.t14
    public void j(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new u14(r(), null, this);
        }
        i(cancellationException);
    }

    public final int j0(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z = obj instanceof ae2;
        long j = Y;
        if (z) {
            if (((ae2) obj).X) {
                return 0;
            }
            ae2 ae2Var = dt1.p;
            do {
                unsafe2 = vt.a;
                if (unsafe2.compareAndSwapObject(this, Y, obj, ae2Var)) {
                    d0();
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j) == obj);
            return -1;
        }
        if (!(obj instanceof ho3)) {
            return 0;
        }
        aw5 aw5Var = ((ho3) obj).X;
        do {
            unsafe = vt.a;
            if (unsafe.compareAndSwapObject(this, Y, obj, aw5Var)) {
                d0();
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j) == obj);
        return -1;
    }

    @Override // defpackage.zl1
    public final xl1 k0(yl1 yl1Var) {
        return bi1.r(this, yl1Var);
    }

    public Object l() {
        return I();
    }

    public final Object m0(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof lo3)) {
            return dt1.j;
        }
        if ((!(obj instanceof ae2) && !(obj instanceof x14)) || (obj instanceof gy0) || (obj2 instanceof hd1)) {
            g24 g24Var = this;
            lo3 lo3Var = (lo3) obj;
            aw5 aw5VarP = g24Var.P(lo3Var);
            if (aw5VarP == null) {
                return dt1.l;
            }
            a24 a24Var = lo3Var instanceof a24 ? (a24) lo3Var : null;
            if (a24Var == null) {
                a24Var = new a24(aw5VarP, null);
            }
            a24 a24Var2 = a24Var;
            synchronized (a24Var2) {
                if (a24Var2.f()) {
                    return dt1.j;
                }
                vt.a.putIntVolatile(a24Var2, a24.Z, 1);
                if (a24Var2 != lo3Var) {
                    do {
                        unsafe = vt.a;
                        j = Y;
                        g24 g24Var2 = g24Var;
                        g24Var = g24Var2;
                        if (unsafe.compareAndSwapObject(g24Var2, j, lo3Var, a24Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(g24Var, j) == lo3Var);
                    return dt1.l;
                }
                boolean zE = a24Var2.e();
                hd1 hd1Var = obj2 instanceof hd1 ? (hd1) obj2 : null;
                if (hd1Var != null) {
                    a24Var2.a(hd1Var.a);
                }
                Throwable thB = zE ? null : a24Var2.b();
                if (thB != null) {
                    g24Var.b0(aw5VarP, thB);
                }
                gy0 gy0VarA0 = a0(aw5VarP);
                if (gy0VarA0 != null && g24Var.p0(a24Var2, gy0VarA0, obj2)) {
                    return dt1.k;
                }
                aw5VarP.e(new lk4(2), 2);
                gy0 gy0VarA02 = a0(aw5VarP);
                return (gy0VarA02 == null || !g24Var.p0(a24Var2, gy0VarA02, obj2)) ? g24Var.F(a24Var2, obj2) : dt1.k;
            }
        }
        lo3 lo3Var2 = (lo3) obj;
        Object mo3Var = obj2 instanceof lo3 ? new mo3((lo3) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = vt.a;
            long j2 = Y;
            g24 g24Var3 = this;
            if (unsafe2.compareAndSwapObject(g24Var3, j2, lo3Var2, mo3Var)) {
                g24Var3.c0(obj2);
                g24Var3.v(lo3Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(g24Var3, j2) != lo3Var2) {
                return dt1.l;
            }
            this = g24Var3;
        }
    }

    @Override // defpackage.t14
    public final m42 n0(h13 h13Var) {
        return U(true, new lu3(h13Var));
    }

    public final boolean p0(a24 a24Var, gy0 gy0Var, Object obj) {
        while (y12.j0(gy0Var.i0, false, new z14(this, a24Var, gy0Var, obj)) == gw5.X) {
            gy0Var = a0(gy0Var);
            if (gy0Var == null) {
                return false;
            }
        }
        return true;
    }

    public final boolean q(Throwable th) {
        if (W()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        fy0 fy0Var = (fy0) vt.a.getObjectVolatile(this, X);
        return (fy0Var == null || fy0Var == gw5.X) ? z : fy0Var.b(th) || z;
    }

    public String r() {
        return "Job was cancelled";
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0075, code lost:
    
        return r5;
     */
    @Override // defpackage.t14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fy0 s(g24 g24Var) {
        g24 g24Var2;
        gy0 gy0Var = new gy0(g24Var);
        gy0Var.h0 = this;
        loop0: while (true) {
            Object objQ = this.Q();
            if (objQ instanceof ae2) {
                ae2 ae2Var = (ae2) objQ;
                if (ae2Var.X) {
                    while (true) {
                        Unsafe unsafe = vt.a;
                        long j = Y;
                        g24Var2 = this;
                        if (unsafe.compareAndSwapObject(g24Var2, j, objQ, gy0Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(g24Var2, j) != objQ) {
                            break;
                        }
                        this = g24Var2;
                    }
                } else {
                    g24Var2 = this;
                    g24Var2.e0(ae2Var);
                }
                this = g24Var2;
            } else {
                g24Var2 = this;
                boolean z = objQ instanceof lo3;
                gw5 gw5Var = gw5.X;
                if (!z) {
                    Object objQ2 = g24Var2.Q();
                    hd1 hd1Var = objQ2 instanceof hd1 ? (hd1) objQ2 : null;
                    gy0Var.n(hd1Var != null ? hd1Var.a : null);
                    return gw5Var;
                }
                aw5 aw5VarC = ((lo3) objQ).c();
                if (aw5VarC == null) {
                    g24Var2.i0((x14) objQ);
                    this = g24Var2;
                } else if (!aw5VarC.e(gy0Var, 7)) {
                    boolean zE = aw5VarC.e(gy0Var, 3);
                    Object objQ3 = g24Var2.Q();
                    if (objQ3 instanceof a24) {
                        thB = ((a24) objQ3).b();
                    } else {
                        hd1 hd1Var2 = objQ3 instanceof hd1 ? (hd1) objQ3 : null;
                        if (hd1Var2 != null) {
                            thB = hd1Var2.a;
                        }
                    }
                    gy0Var.n(thB);
                    if (zE) {
                        break loop0;
                    }
                    return gw5Var;
                }
            }
        }
    }

    @Override // defpackage.t14
    public final boolean start() {
        int iJ0;
        do {
            iJ0 = j0(Q());
            if (iJ0 == 0) {
                return false;
            }
        } while (iJ0 != 1);
        return true;
    }

    public boolean t(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return h(th) && L();
    }

    public final String toString() {
        return (Z() + '{' + l0(Q()) + '}') + '@' + dt1.a0(this);
    }

    public final void v(lo3 lo3Var, Object obj) {
        Unsafe unsafe = vt.a;
        long j = X;
        fy0 fy0Var = (fy0) unsafe.getObjectVolatile(this, j);
        if (fy0Var != null) {
            fy0Var.a();
            unsafe.putObjectVolatile(this, j, gw5.X);
        }
        id1 id1Var = null;
        hd1 hd1Var = obj instanceof hd1 ? (hd1) obj : null;
        Throwable th = hd1Var != null ? hd1Var.a : null;
        if (lo3Var instanceof x14) {
            try {
                ((x14) lo3Var).n(th);
                return;
            } catch (Throwable th2) {
                S(new id1("Exception in completion handler " + lo3Var + " for " + this, th2));
                return;
            }
        }
        aw5 aw5VarC = lo3Var.c();
        if (aw5VarC != null) {
            aw5VarC.e(new lk4(1), 1);
            Object objH = aw5VarC.h();
            objH.getClass();
            for (zw4 zw4VarI = (zw4) objH; !zw4VarI.equals(aw5VarC); zw4VarI = zw4VarI.i()) {
                if (zw4VarI instanceof x14) {
                    try {
                        ((x14) zw4VarI).n(th);
                    } catch (Throwable th3) {
                        if (id1Var != null) {
                            x32.e(id1Var, th3);
                        } else {
                            id1Var = new id1("Exception in completion handler " + zw4VarI + " for " + this, th3);
                        }
                    }
                }
            }
            if (id1Var != null) {
                S(id1Var);
            }
        }
    }

    @Override // defpackage.t14
    public final Object x0(fk1 fk1Var) {
        Object objQ;
        dj9 dj9Var;
        do {
            objQ = Q();
            boolean z = objQ instanceof lo3;
            dj9Var = dj9.a;
            if (!z) {
                y12.T(fk1Var.z());
                return dj9Var;
            }
        } while (j0(objQ) < 0);
        dt0 dt0Var = new dt0(1, a52.N(fk1Var));
        dt0Var.q();
        dt0Var.t(new ys0(y12.j0(this, true, new jh7(dt0Var)), (byte) 2));
        Object objO = dt0Var.o();
        jm1 jm1Var = jm1.X;
        if (objO != jm1Var) {
            objO = dj9Var;
        }
        return objO == jm1Var ? objO : dj9Var;
    }

    @Override // defpackage.t14
    public final m42 y(boolean z, boolean z2, w14 w14Var) {
        return U(z2, z ? new ku3(w14Var) : new lu3(w14Var));
    }

    public void d0() {
    }

    public void S(id1 id1Var) {
        throw id1Var;
    }

    public void c(Object obj) {
    }

    public void c0(Object obj) {
    }
}
