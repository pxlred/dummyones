package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class dt0 extends s32 implements ct0, km1, jw9 {
    public static final /* synthetic */ long j0;
    public static final /* synthetic */ long k0;
    public static final /* synthetic */ long l0;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final ek1 h0;
    public final zl1 i0;

    static {
        Unsafe unsafe = vt.a;
        j0 = unsafe.objectFieldOffset(dt0.class.getDeclaredField("_decisionAndIndex$volatile"));
        l0 = unsafe.objectFieldOffset(dt0.class.getDeclaredField("_state$volatile"));
        k0 = unsafe.objectFieldOffset(dt0.class.getDeclaredField("_parentHandle$volatile"));
    }

    public dt0(int i, ek1 ek1Var) {
        super(i);
        this.h0 = ek1Var;
        this.i0 = ek1Var.z();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = h9.X;
    }

    public static Object F(mw5 mw5Var, Object obj, int i, x13 x13Var) {
        if (obj instanceof hd1) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (x13Var != null || (mw5Var instanceof zs0)) {
            return new fd1(obj, mw5Var instanceof zs0 ? (zs0) mw5Var : null, x13Var, (Throwable) null, 16);
        }
        return obj;
    }

    public static void w(mw5 mw5Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + mw5Var + ", already has " + obj).toString());
    }

    public final void A() {
        dt0 dt0Var;
        Unsafe unsafe;
        ek1 ek1Var = this.h0;
        Throwable th = null;
        q32 q32Var = ek1Var instanceof q32 ? (q32) ek1Var : null;
        if (q32Var != null) {
            long j = q32.l0;
            loop0: while (true) {
                Object objectVolatile = vt.a.getObjectVolatile(q32Var, j);
                ln0 ln0Var = k75.s;
                if (objectVolatile != ln0Var) {
                    dt0Var = this;
                    if (!(objectVolatile instanceof Throwable)) {
                        ju1.n("Inconsistent state ", objectVolatile);
                        return;
                    }
                    do {
                        unsafe = vt.a;
                        if (unsafe.compareAndSwapObject(q32Var, q32.l0, objectVolatile, (Object) null)) {
                            th = (Throwable) objectVolatile;
                        }
                    } while (unsafe.getObjectVolatile(q32Var, j) == objectVolatile);
                    qi0.n("Failed requirement.");
                    return;
                }
                while (true) {
                    Unsafe unsafe2 = vt.a;
                    dt0 dt0Var2 = this;
                    dt0Var = dt0Var2;
                    if (unsafe2.compareAndSwapObject(q32Var, q32.l0, ln0Var, dt0Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(q32Var, j) != ln0Var) {
                        break;
                    } else {
                        this = dt0Var;
                    }
                }
                this = dt0Var;
            }
            if (th == null) {
                return;
            }
            dt0Var.l();
            dt0Var.D(th);
        }
    }

    public final void B(Object obj, int i, x13 x13Var) throws p32 {
        dt0 dt0Var;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = l0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mw5)) {
                dt0 dt0Var2 = this;
                if (objectVolatile instanceof ft0) {
                    ft0 ft0Var = (ft0) objectVolatile;
                    if (unsafe.compareAndSwapInt(ft0Var, ft0.c, 0, 1)) {
                        if (x13Var != null) {
                            dt0Var2.j(x13Var, ft0Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ju1.n("Already resumed, but proposed with update ", obj);
                return;
            }
            Object objF = F((mw5) objectVolatile, obj, i, x13Var);
            while (true) {
                Unsafe unsafe2 = vt.a;
                dt0Var = this;
                if (unsafe2.compareAndSwapObject(dt0Var, l0, objectVolatile, objF)) {
                    if (!dt0Var.v()) {
                        dt0Var.l();
                    }
                    dt0Var.m(i);
                    return;
                } else if (unsafe2.getObjectVolatile(dt0Var, j) != objectVolatile) {
                    break;
                } else {
                    this = dt0Var;
                }
            }
            this = dt0Var;
        }
    }

    @Override // defpackage.ct0
    public final void C(Object obj, x13 x13Var) throws p32 {
        B(obj, this.Z, x13Var);
    }

    @Override // defpackage.ct0
    public final boolean D(Throwable th) {
        Throwable cancellationException;
        dt0 dt0Var;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = l0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mw5)) {
                return false;
            }
            boolean z = (objectVolatile instanceof zs0) || (objectVolatile instanceof qt7);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            ft0 ft0Var = new ft0(cancellationException, z);
            while (true) {
                Unsafe unsafe2 = vt.a;
                dt0Var = this;
                if (unsafe2.compareAndSwapObject(dt0Var, l0, objectVolatile, ft0Var)) {
                    mw5 mw5Var = (mw5) objectVolatile;
                    if (mw5Var instanceof zs0) {
                        dt0Var.i((zs0) objectVolatile, th);
                    } else if (mw5Var instanceof qt7) {
                        dt0Var.k((qt7) objectVolatile, th);
                    }
                    if (!dt0Var.v()) {
                        dt0Var.l();
                    }
                    dt0Var.m(dt0Var.Z);
                    return true;
                }
                if (unsafe2.getObjectVolatile(dt0Var, j) != objectVolatile) {
                    break;
                }
                this = dt0Var;
            }
            this = dt0Var;
        }
    }

    public final void E(bm1 bm1Var) throws p32 {
        ek1 ek1Var = this.h0;
        q32 q32Var = ek1Var instanceof q32 ? (q32) ek1Var : null;
        B(dj9.a, (q32Var != null ? q32Var.h0 : null) == bm1Var ? 4 : this.Z, null);
    }

    @Override // defpackage.ct0
    public final void G(Object obj) throws p32 {
        m(this.Z);
    }

    public final ln0 H(Object obj, x13 x13Var) {
        dt0 dt0Var;
        ln0 ln0Var = y76.a;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = l0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mw5)) {
                return null;
            }
            Object objF = F((mw5) objectVolatile, obj, this.Z, x13Var);
            while (true) {
                Unsafe unsafe2 = vt.a;
                dt0Var = this;
                if (unsafe2.compareAndSwapObject(dt0Var, l0, objectVolatile, objF)) {
                    if (!dt0Var.v()) {
                        dt0Var.l();
                    }
                    return ln0Var;
                }
                if (unsafe2.getObjectVolatile(dt0Var, j) != objectVolatile) {
                    break;
                }
                this = dt0Var;
            }
            this = dt0Var;
        }
    }

    @Override // defpackage.jw9
    public final void a(qt7 qt7Var, int i) {
        while (true) {
            Unsafe unsafe = vt.a;
            long j = j0;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                qi0.p("invokeOnCancellation should be called at most once");
                return;
            }
            dt0 dt0Var = this;
            if (unsafe.compareAndSwapInt(dt0Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                dt0Var.t(qt7Var);
                return;
            }
            this = dt0Var;
        }
    }

    @Override // defpackage.s32
    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        dt0 dt0Var;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = l0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof mw5) {
                qi0.p("Not completed");
                return;
            }
            if (objectVolatile instanceof hd1) {
                return;
            }
            if (objectVolatile instanceof fd1) {
                fd1 fd1Var = (fd1) objectVolatile;
                if (fd1Var.e != null) {
                    qi0.p("Must be called at most once");
                    return;
                }
                fd1 fd1VarA = fd1.a(fd1Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = vt.a;
                    dt0 dt0Var2 = this;
                    if (unsafe2.compareAndSwapObject(dt0Var2, l0, objectVolatile, fd1VarA)) {
                        zs0 zs0Var = fd1Var.b;
                        if (zs0Var != null) {
                            dt0Var2.i(zs0Var, cancellationException);
                        }
                        x13 x13Var = fd1Var.c;
                        if (x13Var != null) {
                            dt0Var2.j(x13Var, cancellationException, fd1Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(dt0Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        dt0Var = dt0Var2;
                        break;
                    }
                    this = dt0Var2;
                }
            } else {
                dt0 dt0Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                fd1 fd1Var2 = new fd1(objectVolatile, (zs0) null, (x13) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    fd1 fd1Var3 = fd1Var2;
                    Unsafe unsafe3 = vt.a;
                    dt0Var = dt0Var3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(dt0Var, l0, objectVolatile, fd1Var3);
                    fd1Var2 = fd1Var3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(dt0Var, j) != objectVolatile) {
                        break;
                    } else {
                        dt0Var3 = dt0Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = dt0Var;
        }
    }

    @Override // defpackage.s32
    public final ek1 c() {
        return this.h0;
    }

    @Override // defpackage.s32
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // defpackage.km1
    public final km1 e() {
        ek1 ek1Var = this.h0;
        if (ek1Var instanceof km1) {
            return (km1) ek1Var;
        }
        return null;
    }

    @Override // defpackage.s32
    public final Object f(Object obj) {
        return obj instanceof fd1 ? ((fd1) obj).a : obj;
    }

    @Override // defpackage.s32
    public final Object h() {
        return p();
    }

    public final void i(zs0 zs0Var, Throwable th) {
        try {
            zs0Var.b(th);
        } catch (Throwable th2) {
            tt3.C0(this.i0, new id1("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void j(x13 x13Var, Throwable th, Object obj) {
        zl1 zl1Var = this.i0;
        try {
            x13Var.d(th, obj, zl1Var);
        } catch (Throwable th2) {
            tt3.C0(zl1Var, new id1("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void k(qt7 qt7Var, Throwable th) {
        zl1 zl1Var = this.i0;
        int intVolatile = vt.a.getIntVolatile(this, j0) & 536870911;
        if (intVolatile == 536870911) {
            qi0.p("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            qt7Var.h(intVolatile, zl1Var);
        } catch (Throwable th2) {
            tt3.C0(zl1Var, new id1("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l() {
        Unsafe unsafe = vt.a;
        long j = k0;
        m42 m42Var = (m42) unsafe.getObjectVolatile(this, j);
        if (m42Var == null) {
            return;
        }
        m42Var.a();
        unsafe.putObjectVolatile(this, j, gw5.X);
    }

    public final void m(int i) throws p32 {
        while (true) {
            Unsafe unsafe = vt.a;
            long j = j0;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    qi0.p("Already resumed");
                    return;
                }
                boolean z = i == 4;
                ek1 ek1Var = this.h0;
                if (!z && (ek1Var instanceof q32)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.Z;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        q32 q32Var = (q32) ek1Var;
                        bm1 bm1Var = q32Var.h0;
                        zl1 zl1VarZ = q32Var.i0.z();
                        if (k75.p0(bm1Var, zl1VarZ)) {
                            k75.o0(bm1Var, zl1VarZ, this);
                            return;
                        }
                        yi2 yi2VarA = q89.a();
                        if (yi2VarA.Z >= 4294967296L) {
                            yi2VarA.H0(this);
                            return;
                        }
                        yi2VarA.I0(true);
                        try {
                            t32.H(this, ek1Var, true);
                            do {
                            } while (yi2VarA.K0());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                t32.H(this, ek1Var, z);
                return;
            }
            dt0 dt0Var = this;
            if (unsafe.compareAndSwapInt(dt0Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            } else {
                this = dt0Var;
            }
        }
    }

    public Throwable n(g24 g24Var) {
        return g24Var.B();
    }

    public final Object o() {
        t14 t14Var;
        boolean zV = v();
        while (true) {
            Unsafe unsafe = vt.a;
            long j = j0;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    qi0.p("Already suspended");
                    return null;
                }
                if (zV) {
                    this.A();
                }
                Object objP = this.p();
                if (objP instanceof hd1) {
                    throw ((hd1) objP).a;
                }
                int i2 = this.Z;
                if ((i2 != 1 && i2 != 2) || (t14Var = (t14) this.i0.k0(u02.t0)) == null || t14Var.d()) {
                    return this.f(objP);
                }
                CancellationException cancellationExceptionB = t14Var.B();
                this.b(cancellationExceptionB);
                throw cancellationExceptionB;
            }
            dt0 dt0Var = this;
            if (unsafe.compareAndSwapInt(dt0Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((m42) unsafe.getObjectVolatile(dt0Var, k0)) == null) {
                    dt0Var.r();
                }
                if (zV) {
                    dt0Var.A();
                }
                return jm1.X;
            }
            this = dt0Var;
        }
    }

    public final Object p() {
        return vt.a.getObjectVolatile(this, l0);
    }

    public final void q() {
        m42 m42VarR = r();
        if (m42VarR == null || (p() instanceof mw5)) {
            return;
        }
        m42VarR.a();
        vt.a.putObjectVolatile(this, k0, gw5.X);
    }

    public final m42 r() {
        t14 t14Var = (t14) this.i0.k0(u02.t0);
        if (t14Var == null) {
            return null;
        }
        m42 m42VarJ0 = y12.j0(t14Var, true, new ey0(this));
        while (true) {
            Unsafe unsafe = vt.a;
            long j = k0;
            dt0 dt0Var = this;
            if (unsafe.compareAndSwapObject(dt0Var, j, (Object) null, m42VarJ0) || unsafe.getObjectVolatile(dt0Var, j) != null) {
                break;
            }
            this = dt0Var;
        }
        return m42VarJ0;
    }

    public final void s(h13 h13Var) {
        t(new ys0(h13Var, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c6, code lost:
    
        w(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c9, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(mw5 mw5Var) {
        mw5 mw5Var2;
        dt0 dt0Var;
        dt0 dt0Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = vt.a;
            long j = l0;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof h9) {
                while (true) {
                    Unsafe unsafe3 = vt.a;
                    dt0 dt0Var3 = this;
                    mw5 mw5Var3 = mw5Var;
                    dt0Var = dt0Var3;
                    mw5Var2 = mw5Var3;
                    if (unsafe3.compareAndSwapObject(dt0Var3, l0, objectVolatile, mw5Var3)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(dt0Var, j) != objectVolatile) {
                        break;
                    }
                    this = dt0Var;
                    mw5Var = mw5Var2;
                }
            } else {
                mw5Var2 = mw5Var;
                dt0Var = this;
                if ((objectVolatile instanceof zs0) || (objectVolatile instanceof qt7)) {
                    break;
                }
                if (objectVolatile instanceof hd1) {
                    hd1 hd1Var = (hd1) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(hd1Var, hd1.b, 0, 1)) {
                        w(mw5Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof ft0) {
                        Throwable th = hd1Var.a;
                        if (mw5Var2 instanceof zs0) {
                            dt0Var.i((zs0) mw5Var2, th);
                            return;
                        } else {
                            dt0Var.k((qt7) mw5Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof fd1) {
                    fd1 fd1Var = (fd1) objectVolatile;
                    if (fd1Var.b != null) {
                        w(mw5Var2, objectVolatile);
                        throw null;
                    }
                    if (mw5Var2 instanceof qt7) {
                        return;
                    }
                    zs0 zs0Var = (zs0) mw5Var2;
                    Throwable th2 = fd1Var.e;
                    if (th2 != null) {
                        dt0Var.i(zs0Var, th2);
                        return;
                    }
                    fd1 fd1VarA = fd1.a(fd1Var, zs0Var, null, 29);
                    do {
                        unsafe = vt.a;
                        if (unsafe.compareAndSwapObject(dt0Var, l0, objectVolatile, fd1VarA)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(dt0Var, j) == objectVolatile);
                } else {
                    if (mw5Var2 instanceof qt7) {
                        return;
                    }
                    fd1 fd1Var2 = new fd1(objectVolatile, (zs0) mw5Var2, (x13) null, (Throwable) null, 28);
                    while (true) {
                        fd1 fd1Var3 = fd1Var2;
                        Unsafe unsafe4 = vt.a;
                        dt0Var2 = dt0Var;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(dt0Var2, l0, objectVolatile, fd1Var3);
                        fd1Var2 = fd1Var3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(dt0Var2, j) != objectVolatile) {
                            break;
                        } else {
                            dt0Var = dt0Var2;
                        }
                    }
                    this = dt0Var2;
                    mw5Var = mw5Var2;
                }
            }
            dt0Var2 = dt0Var;
            this = dt0Var2;
            mw5Var = mw5Var2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(dt1.o0(this.h0));
        sb.append("){");
        Object objP = p();
        sb.append(objP instanceof mw5 ? "Active" : objP instanceof ft0 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(dt1.a0(this));
        return sb.toString();
    }

    @Override // defpackage.ek1
    public final void u(Object obj) {
        Throwable thA = ug7.a(obj);
        if (thA != null) {
            obj = new hd1(thA, false);
        }
        B(obj, this.Z, null);
    }

    public final boolean v() {
        if (this.Z == 2) {
            return vt.a.getObjectVolatile((q32) this.h0, q32.l0) != null;
        }
        return false;
    }

    @Override // defpackage.ct0
    public final ln0 x(Object obj, x13 x13Var) {
        return H(obj, x13Var);
    }

    public String y() {
        return "CancellableContinuation";
    }

    @Override // defpackage.ek1
    public final zl1 z() {
        return this.i0;
    }
}
