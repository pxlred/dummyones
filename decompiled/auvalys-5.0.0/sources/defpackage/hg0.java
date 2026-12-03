package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class hg0 implements rv0 {
    public static final /* synthetic */ AtomicLongFieldUpdater h0 = AtomicLongFieldUpdater.newUpdater(hg0.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater i0;
    public static final /* synthetic */ AtomicLongFieldUpdater j0;
    public static final /* synthetic */ AtomicLongFieldUpdater k0;
    public static final /* synthetic */ AtomicReferenceFieldUpdater l0;
    public static final /* synthetic */ AtomicReferenceFieldUpdater m0;
    public static final /* synthetic */ long n0;
    public static final /* synthetic */ long o0;
    public static final /* synthetic */ long p0;
    public static final /* synthetic */ long q0;
    public static final /* synthetic */ long r0;
    public static final /* synthetic */ long s0;
    public static final /* synthetic */ long t0;
    public static final /* synthetic */ long u0;
    public static final /* synthetic */ long v0;
    public final int X;
    public final h13 Y;
    public final yf0 Z;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = vt.a;
        v0 = unsafe.objectFieldOffset(hg0.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        i0 = AtomicLongFieldUpdater.newUpdater(hg0.class, "receivers$volatile");
        t0 = unsafe.objectFieldOffset(hg0.class.getDeclaredField("receivers$volatile"));
        j0 = AtomicLongFieldUpdater.newUpdater(hg0.class, "bufferEnd$volatile");
        o0 = unsafe.objectFieldOffset(hg0.class.getDeclaredField("bufferEnd$volatile"));
        k0 = AtomicLongFieldUpdater.newUpdater(hg0.class, "completedExpandBuffersAndPauseFlag$volatile");
        r0 = unsafe.objectFieldOffset(hg0.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        l0 = AtomicReferenceFieldUpdater.newUpdater(hg0.class, Object.class, "sendSegment$volatile");
        u0 = unsafe.objectFieldOffset(hg0.class.getDeclaredField("sendSegment$volatile"));
        m0 = AtomicReferenceFieldUpdater.newUpdater(hg0.class, Object.class, "receiveSegment$volatile");
        s0 = unsafe.objectFieldOffset(hg0.class.getDeclaredField("receiveSegment$volatile"));
        p0 = unsafe.objectFieldOffset(hg0.class.getDeclaredField("bufferEndSegment$volatile"));
        n0 = unsafe.objectFieldOffset(hg0.class.getDeclaredField("_closeCause$volatile"));
        q0 = unsafe.objectFieldOffset(hg0.class.getDeclaredField("closeHandler$volatile"));
    }

    public hg0(int i, h13 h13Var) {
        this.X = i;
        this.Y = h13Var;
        if (i < 0) {
            qi0.m(u06.l("Invalid channel capacity: ", i, ", should be >=0"));
            throw null;
        }
        jw0 jw0Var = jg0.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = p();
        jw0 jw0Var2 = new jw0(0L, null, this, 3);
        this.sendSegment$volatile = jw0Var2;
        this.receiveSegment$volatile = jw0Var2;
        if (C()) {
            jw0Var2 = jg0.a;
            jw0Var2.getClass();
        }
        this.bufferEndSegment$volatile = jw0Var2;
        this.Z = h13Var != null ? new yf0((Object) this, (byte) 0) : null;
        this._closeCause$volatile = jg0.s;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object G(hg0 hg0Var, fk1 fk1Var) {
        fg0 fg0Var;
        jw0 jw0Var;
        if (fk1Var instanceof fg0) {
            fg0Var = (fg0) fk1Var;
            int i = fg0Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fg0Var.j0 = i - Integer.MIN_VALUE;
            } else {
                fg0Var = new fg0(hg0Var, fk1Var);
            }
        }
        fg0 fg0Var2 = fg0Var;
        Object obj = fg0Var2.h0;
        int i2 = fg0Var2.j0;
        if (i2 != 0) {
            if (i2 == 1) {
                x32.R(obj);
                return ((iw0) obj).a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        jw0 jw0Var2 = (jw0) vt.a.getObjectVolatile(hg0Var, s0);
        while (!hg0Var.z()) {
            long andIncrement = i0.getAndIncrement(hg0Var);
            long j = jg0.b;
            long j2 = andIncrement / j;
            int i3 = (int) (andIncrement % j);
            if (jw0Var2.h0 != j2) {
                jw0 jw0VarI = hg0Var.i(j2, jw0Var2);
                if (jw0VarI == null) {
                    continue;
                } else {
                    jw0Var = jw0VarI;
                }
            } else {
                jw0Var = jw0Var2;
            }
            hg0 hg0Var2 = hg0Var;
            Object objM = hg0Var2.M(jw0Var, i3, andIncrement, null);
            if (objM == jg0.m) {
                qi0.p("unexpected");
                return null;
            }
            if (objM != jg0.o) {
                if (objM != jg0.n) {
                    jw0Var.a();
                    return objM;
                }
                fg0Var2.j0 = 1;
                Object objH = hg0Var2.H(jw0Var, i3, andIncrement, fg0Var2);
                jm1 jm1Var = jm1.X;
                return objH == jm1Var ? jm1Var : objH;
            }
            if (andIncrement < hg0Var2.v()) {
                jw0Var.a();
            }
            hg0Var = hg0Var2;
            jw0Var2 = jw0Var;
        }
        return new gw0(hg0Var.q());
    }

    public final boolean A() {
        return y(vt.a.getLongVolatile(this, v0), false);
    }

    public boolean B() {
        return false;
    }

    public final boolean C() {
        long jP = p();
        return jP == 0 || jP == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        if (r5.f() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        r5.e();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(long j, jw0 jw0Var) {
        hg0 hg0Var;
        jw0 jw0Var2;
        jw0 jw0Var3;
        while (jw0Var.h0 < j && (jw0Var3 = (jw0) jw0Var.c()) != null) {
            jw0Var = jw0Var3;
        }
        while (true) {
            jw0 jw0Var4 = jw0Var;
            while (jw0Var4.d() && (jw0Var2 = (jw0) jw0Var4.c()) != null) {
                jw0Var4 = jw0Var2;
            }
            while (true) {
                Unsafe unsafe = vt.a;
                long j2 = p0;
                qt7 qt7Var = (qt7) unsafe.getObjectVolatile(this, j2);
                if (qt7Var.h0 >= jw0Var4.h0) {
                    return;
                }
                if (!jw0Var4.j()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = vt.a;
                    hg0Var = this;
                    if (unsafe2.compareAndSwapObject(hg0Var, p0, qt7Var, jw0Var4)) {
                        if (qt7Var.f()) {
                            qt7Var.e();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(hg0Var, j2) != qt7Var) {
                        break;
                    } else {
                        this = hg0Var;
                    }
                }
                this = hg0Var;
            }
            jw0Var = jw0Var4;
        }
    }

    public final Object E(ek1 ek1Var, Object obj) {
        id1 id1VarO;
        dt0 dt0Var = new dt0(1, a52.N(ek1Var));
        dt0Var.q();
        h13 h13Var = this.Y;
        if (h13Var == null || (id1VarO = s22.o(h13Var, obj, null)) == null) {
            dt0Var.u(new tg7(u()));
        } else {
            x32.e(id1VarO, u());
            dt0Var.u(new tg7(id1VarO));
        }
        Object objO = dt0Var.o();
        return objO == jm1.X ? objO : dj9.a;
    }

    public final void F(Object obj, dt0 dt0Var) {
        h13 h13Var = this.Y;
        if (h13Var != null) {
            s22.n(h13Var, obj, dt0Var.i0);
        }
        dt0Var.u(new tg7(u()));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(jw0 jw0Var, int i, long j, fk1 fk1Var) {
        gg0 gg0Var;
        iw0 iw0Var;
        ag0 ag0Var;
        if (fk1Var instanceof gg0) {
            gg0Var = (gg0) fk1Var;
            int i2 = gg0Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gg0Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                gg0Var = new gg0(this, fk1Var);
            }
        }
        Object objO = gg0Var.h0;
        int i3 = gg0Var.j0;
        ag0 ag0Var2 = null;
        if (i3 == 0) {
            x32.R(objO);
            gg0Var.j0 = 1;
            dt0 dt0VarH = rw.H(a52.N(gg0Var));
            try {
                ua7 ua7Var = new ua7(dt0VarH);
                Object objM = M(jw0Var, i, j, ua7Var);
                if (objM == jg0.m) {
                    ua7Var.a(jw0Var, i);
                } else {
                    Object obj = jg0.o;
                    h13 h13Var = this.Y;
                    if (objM == obj) {
                        if (j < v()) {
                            jw0Var.a();
                        }
                        jw0 jw0Var2 = (jw0) vt.a.getObjectVolatile(this, s0);
                        while (true) {
                            if (z()) {
                                dt0VarH.u(new iw0(new gw0(q())));
                                break;
                            }
                            long andIncrement = i0.getAndIncrement(this);
                            long j2 = jg0.b;
                            long j3 = andIncrement / j2;
                            int i4 = (int) (andIncrement % j2);
                            if (jw0Var2.h0 != j3) {
                                jw0 jw0VarI = i(j3, jw0Var2);
                                if (jw0VarI != null) {
                                    jw0Var2 = jw0VarI;
                                }
                            }
                            Object objM2 = M(jw0Var2, i4, andIncrement, ua7Var);
                            if (objM2 == jg0.m) {
                                ua7Var.a(jw0Var2, i4);
                                break;
                            }
                            if (objM2 == jg0.o) {
                                if (andIncrement < v()) {
                                    jw0Var2.a();
                                }
                            } else {
                                if (objM2 == jg0.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                jw0Var2.a();
                                iw0Var = new iw0(objM2);
                                if (h13Var != null) {
                                    ag0Var = new ag0(3, this, hg0.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, (byte) 1);
                                }
                            }
                        }
                    } else {
                        jw0Var.a();
                        iw0Var = new iw0(objM);
                        if (h13Var != null) {
                            ag0Var = new ag0(3, this, hg0.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, (byte) 1);
                            ag0Var2 = ag0Var;
                        }
                        dt0VarH.C(iw0Var, ag0Var2);
                    }
                }
                objO = dt0VarH.o();
                jm1 jm1Var = jm1.X;
                if (objO == jm1Var) {
                    return jm1Var;
                }
            } catch (Throwable th) {
                dt0VarH.A();
                throw th;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objO);
        }
        return ((iw0) objO).a;
    }

    public final void I(xt7 xt7Var) {
        jw0 jw0Var;
        hg0 hg0Var;
        xt7 xt7Var2;
        int i;
        jw0 jw0Var2 = (jw0) vt.a.getObjectVolatile(this, s0);
        while (!this.z()) {
            long andIncrement = i0.getAndIncrement(this);
            long j = jg0.b;
            long j2 = andIncrement / j;
            int i2 = (int) (andIncrement % j);
            if (jw0Var2.h0 != j2) {
                jw0 jw0VarI = this.i(j2, jw0Var2);
                if (jw0VarI == null) {
                    continue;
                } else {
                    jw0Var = jw0VarI;
                    xt7Var2 = xt7Var;
                    i = i2;
                    hg0Var = this;
                }
            } else {
                jw0Var = jw0Var2;
                hg0Var = this;
                xt7Var2 = xt7Var;
                i = i2;
            }
            Object objM = hg0Var.M(jw0Var, i, andIncrement, xt7Var2);
            jw0Var2 = jw0Var;
            if (objM == jg0.m) {
                xt7 xt7Var3 = xt7Var2 != null ? xt7Var2 : null;
                if (xt7Var3 != null) {
                    xt7Var3.Z = jw0Var2;
                    xt7Var3.h0 = i;
                    return;
                }
                return;
            }
            if (objM != jg0.o) {
                if (objM == jg0.n) {
                    qi0.p("unexpected");
                    return;
                } else {
                    jw0Var2.a();
                    xt7Var2.i0 = objM;
                    return;
                }
            }
            if (andIncrement < hg0Var.v()) {
                jw0Var2.a();
            }
            this = hg0Var;
            xt7Var = xt7Var2;
        }
        xt7Var.i0 = jg0.l;
    }

    public final void J(jw9 jw9Var, boolean z) {
        if (jw9Var instanceof ct0) {
            ((ek1) jw9Var).u(new tg7(z ? s() : u()));
            return;
        }
        if (jw9Var instanceof ua7) {
            ((ua7) jw9Var).X.u(new iw0(new gw0(q())));
            return;
        }
        if (!(jw9Var instanceof zf0)) {
            if (jw9Var instanceof xt7) {
                ((xt7) jw9Var).j(this, jg0.l);
                return;
            } else {
                ju1.n("Unexpected waiter: ", jw9Var);
                return;
            }
        }
        zf0 zf0Var = (zf0) jw9Var;
        dt0 dt0Var = zf0Var.Y;
        dt0Var.getClass();
        zf0Var.Y = null;
        zf0Var.X = jg0.l;
        Throwable thQ = zf0Var.Z.q();
        if (thQ == null) {
            dt0Var.u(Boolean.FALSE);
        } else {
            dt0Var.u(new tg7(thQ));
        }
    }

    public final boolean K(Object obj, Object obj2) throws p32 {
        x13 ag0Var;
        if (obj instanceof xt7) {
            return ((xt7) obj).j(this, obj2);
        }
        boolean z = obj instanceof ua7;
        h13 h13Var = this.Y;
        if (z) {
            dt0 dt0Var = ((ua7) obj).X;
            iw0 iw0Var = new iw0(obj2);
            ag0Var = h13Var != null ? new ag0(3, this, hg0.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, (byte) 1) : null;
            jw0 jw0Var = jg0.a;
            ln0 ln0VarX = dt0Var.x(iw0Var, ag0Var);
            if (ln0VarX == null) {
                return false;
            }
            dt0Var.G(ln0VarX);
            return true;
        }
        if (!(obj instanceof zf0)) {
            if (!(obj instanceof ct0)) {
                ju1.n("Unexpected receiver type: ", obj);
                return false;
            }
            ct0 ct0Var = (ct0) obj;
            ag0Var = h13Var != null ? new ag0(3, this, hg0.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, (byte) 0) : null;
            jw0 jw0Var2 = jg0.a;
            ln0 ln0VarX2 = ct0Var.x(obj2, ag0Var);
            if (ln0VarX2 == null) {
                return false;
            }
            ct0Var.G(ln0VarX2);
            return true;
        }
        zf0 zf0Var = (zf0) obj;
        dt0 dt0Var2 = zf0Var.Y;
        dt0Var2.getClass();
        zf0Var.Y = null;
        zf0Var.X = obj2;
        Boolean bool = Boolean.TRUE;
        h13 h13Var2 = zf0Var.Z.Y;
        ag0Var = h13Var2 != null ? new w(h13Var2, obj2, (byte) 8) : null;
        jw0 jw0Var3 = jg0.a;
        ln0 ln0VarX3 = dt0Var2.x(bool, ag0Var);
        if (ln0VarX3 == null) {
            return false;
        }
        dt0Var2.G(ln0VarX3);
        return true;
    }

    public final boolean L(Object obj, jw0 jw0Var, int i) {
        mg9 mg9Var;
        boolean z = obj instanceof ct0;
        dj9 dj9Var = dj9.a;
        if (z) {
            ct0 ct0Var = (ct0) obj;
            jw0 jw0Var2 = jg0.a;
            ln0 ln0VarX = ct0Var.x(dj9Var, null);
            if (ln0VarX == null) {
                return false;
            }
            ct0Var.G(ln0VarX);
            return true;
        }
        if (!(obj instanceof xt7)) {
            ju1.n("Unexpected waiter: ", obj);
            return false;
        }
        int iK = ((xt7) obj).k(this, dj9Var);
        mg9 mg9Var2 = mg9.X;
        mg9 mg9Var3 = mg9.Y;
        if (iK == 0) {
            mg9Var = mg9Var2;
        } else if (iK == 1) {
            mg9Var = mg9Var3;
        } else if (iK == 2) {
            mg9Var = mg9.Z;
        } else {
            if (iK != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iK).toString());
            }
            mg9Var = mg9.h0;
        }
        if (mg9Var == mg9Var3) {
            jw0Var.n(i, null);
        }
        return mg9Var == mg9Var2;
    }

    public final Object M(jw0 jw0Var, int i, long j, Object obj) {
        Object objL = jw0Var.l(i);
        AtomicReferenceArray atomicReferenceArray = jw0Var.l0;
        long j2 = v0;
        if (objL == null) {
            if (j >= (vt.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return jg0.n;
                }
                if (jw0Var.k(objL, obj, i)) {
                    h();
                    return jg0.m;
                }
            }
        } else if (objL == jg0.d && jw0Var.k(objL, jg0.i, i)) {
            h();
            Object obj2 = atomicReferenceArray.get(i * 2);
            jw0Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object objL2 = jw0Var.l(i);
            if (objL2 == null || objL2 == jg0.e) {
                if (j < (vt.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (jw0Var.k(objL2, jg0.h, i)) {
                        h();
                        return jg0.o;
                    }
                } else {
                    if (obj == null) {
                        return jg0.n;
                    }
                    if (jw0Var.k(objL2, obj, i)) {
                        h();
                        return jg0.m;
                    }
                }
            } else if (objL2 != jg0.d) {
                ln0 ln0Var = jg0.j;
                if (objL2 == ln0Var) {
                    return jg0.o;
                }
                if (objL2 == jg0.h) {
                    return jg0.o;
                }
                if (objL2 == jg0.l) {
                    h();
                    return jg0.o;
                }
                if (objL2 != jg0.g && jw0Var.k(objL2, jg0.f, i)) {
                    boolean z = objL2 instanceof kw9;
                    if (z) {
                        objL2 = ((kw9) objL2).a;
                    }
                    if (L(objL2, jw0Var, i)) {
                        jw0Var.o(i, jg0.i);
                        h();
                        Object obj3 = atomicReferenceArray.get(i * 2);
                        jw0Var.n(i, null);
                        return obj3;
                    }
                    jw0Var.o(i, ln0Var);
                    jw0Var.i();
                    if (z) {
                        h();
                    }
                    return jg0.o;
                }
            } else if (jw0Var.k(objL2, jg0.i, i)) {
                h();
                Object obj4 = atomicReferenceArray.get(i * 2);
                jw0Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int N(jw0 jw0Var, int i, Object obj, long j, Object obj2, boolean z) {
        jw0Var.n(i, obj);
        if (z) {
            return O(jw0Var, i, obj, j, obj2, z);
        }
        Object objL = jw0Var.l(i);
        if (objL == null) {
            if (c(j)) {
                if (jw0Var.k(null, jg0.d, i)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (jw0Var.k(null, obj2, i)) {
                    return 2;
                }
            }
        } else if (objL instanceof jw9) {
            jw0Var.n(i, null);
            if (K(objL, obj)) {
                jw0Var.o(i, jg0.i);
                return 0;
            }
            ln0 ln0Var = jg0.k;
            if (jw0Var.l0.getAndSet((i * 2) + 1, ln0Var) == ln0Var) {
                return 5;
            }
            jw0Var.m(i, true);
            return 5;
        }
        return O(jw0Var, i, obj, j, obj2, z);
    }

    public final int O(jw0 jw0Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object objL = jw0Var.l(i);
            if (objL == null) {
                if (!c(j) || z) {
                    if (z) {
                        if (jw0Var.k(null, jg0.j, i)) {
                            jw0Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (jw0Var.k(null, obj2, i)) {
                            return 2;
                        }
                    }
                } else if (jw0Var.k(null, jg0.d, i)) {
                    break;
                }
            } else {
                if (objL != jg0.e) {
                    ln0 ln0Var = jg0.k;
                    if (objL == ln0Var) {
                        jw0Var.n(i, null);
                        return 5;
                    }
                    if (objL == jg0.h) {
                        jw0Var.n(i, null);
                        return 5;
                    }
                    if (objL == jg0.l) {
                        jw0Var.n(i, null);
                        A();
                        return 4;
                    }
                    jw0Var.n(i, null);
                    if (objL instanceof kw9) {
                        objL = ((kw9) objL).a;
                    }
                    if (K(objL, obj)) {
                        jw0Var.o(i, jg0.i);
                        return 0;
                    }
                    if (jw0Var.l0.getAndSet((i * 2) + 1, ln0Var) != ln0Var) {
                        jw0Var.m(i, true);
                    }
                    return 5;
                }
                if (jw0Var.k(objL, jg0.d, i)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void P(long j) {
        hg0 hg0Var = this;
        if (hg0Var.C()) {
            return;
        }
        while (hg0Var.p() <= j) {
            hg0Var = this;
        }
        int i = jg0.c;
        int i2 = 0;
        while (true) {
            long j2 = r0;
            if (i2 < i) {
                long jP = hg0Var.p();
                if (jP == (vt.a.getLongVolatile(hg0Var, j2) & 4611686018427387903L) && jP == hg0Var.p()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = vt.a;
                    long longVolatile = unsafe.getLongVolatile(hg0Var, j2);
                    if (unsafe.compareAndSwapLong(hg0Var, r0, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        hg0Var = this;
                    }
                }
                while (true) {
                    long jP2 = hg0Var.p();
                    Unsafe unsafe2 = vt.a;
                    long longVolatile2 = unsafe2.getLongVolatile(hg0Var, j2);
                    long j3 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (jP2 == j3 && jP2 == hg0Var.p()) {
                        break;
                    }
                    if (z) {
                        hg0Var = this;
                    } else {
                        hg0Var = this;
                        unsafe2.compareAndSwapLong(hg0Var, r0, longVolatile2, j3 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = vt.a;
                    long longVolatile3 = unsafe3.getLongVolatile(hg0Var, j2);
                    if (unsafe3.compareAndSwapLong(hg0Var, r0, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        hg0Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0165 A[RETURN] */
    @Override // defpackage.ex7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(ek1 ek1Var, Object obj) {
        Object obj2;
        Object obj3;
        Object objO;
        Object obj4;
        String str;
        int i;
        hg0 hg0Var = this;
        Unsafe unsafe = vt.a;
        long j = u0;
        jw0 jw0Var = (jw0) unsafe.getObjectVolatile(hg0Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = h0;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(hg0Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zY = hg0Var.y(andIncrement, false);
            int i2 = jg0.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = jw0Var.h0;
            Object obj5 = jm1.X;
            obj2 = dj9.a;
            if (j5 != j4) {
                jw0 jw0VarL = hg0Var.l(j4, jw0Var);
                if (jw0VarL != null) {
                    jw0Var = jw0VarL;
                } else if (zY) {
                    Object objE = E(ek1Var, obj);
                    if (objE == obj5) {
                        return objE;
                    }
                }
            }
            int iN = hg0Var.N(jw0Var, i3, obj, j2, null, zY);
            if (iN == 0) {
                jw0Var.a();
                return obj2;
            }
            if (iN == 1) {
                break;
            }
            if (iN != 2) {
                if (iN == 3) {
                    dt0 dt0VarH = rw.H(a52.N(ek1Var));
                    try {
                        int iN2 = N(jw0Var, i3, obj, j2, dt0VarH, false);
                        if (iN2 != 0) {
                            if (iN2 == 1) {
                                obj3 = obj5;
                                dt0VarH.u(obj2);
                            } else if (iN2 != 2) {
                                if (iN2 != 4) {
                                    String str2 = "unexpected";
                                    if (iN2 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    jw0Var.a();
                                    jw0 jw0Var2 = (jw0) vt.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean zY2 = y(andIncrement2, false);
                                        int i4 = jg0.b;
                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                        long j7 = i4;
                                        obj3 = obj5;
                                        long j8 = j6 / j7;
                                        int i5 = (int) (j6 % j7);
                                        if (jw0Var2.h0 != j8) {
                                            jw0 jw0VarL2 = l(j8, jw0Var2);
                                            if (jw0VarL2 != null) {
                                                str = str2;
                                                i = i5;
                                                jw0Var2 = jw0VarL2;
                                            } else {
                                                if (zY2) {
                                                    break;
                                                }
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            }
                                        } else {
                                            str = str2;
                                            i = i5;
                                        }
                                        int iN3 = N(jw0Var2, i, obj, j6, dt0VarH, zY2);
                                        if (iN3 == 0) {
                                            jw0Var2.a();
                                            break;
                                        }
                                        if (iN3 == 1) {
                                            break;
                                        }
                                        if (iN3 != 2) {
                                            if (iN3 == 3) {
                                                throw new IllegalStateException(str);
                                            }
                                            if (iN3 != 4) {
                                                if (iN3 == 5) {
                                                    jw0Var2.a();
                                                }
                                                str2 = str;
                                                atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                                obj5 = obj3;
                                            } else if (j6 < t()) {
                                                jw0Var2.a();
                                            }
                                        } else if (zY2) {
                                            jw0Var2.i();
                                        } else {
                                            dt0VarH.a(jw0Var2, i + i4);
                                        }
                                    }
                                } else {
                                    obj3 = obj5;
                                    if (j2 < t()) {
                                        jw0Var.a();
                                    }
                                }
                                F(obj, dt0VarH);
                            } else {
                                obj3 = obj5;
                                dt0VarH.a(jw0Var, i3 + i2);
                            }
                            objO = dt0VarH.o();
                            obj4 = obj3;
                            if (objO != obj4) {
                                objO = obj2;
                            }
                            if (objO != obj4) {
                                return objO;
                            }
                        } else {
                            obj3 = obj5;
                            jw0Var.a();
                        }
                        dt0VarH.u(obj2);
                        objO = dt0VarH.o();
                        obj4 = obj3;
                        if (objO != obj4) {
                        }
                        if (objO != obj4) {
                            break;
                        }
                    } catch (Throwable th) {
                        dt0VarH.A();
                        throw th;
                    }
                } else if (iN != 4) {
                    if (iN == 5) {
                        jw0Var.a();
                    }
                    hg0Var = this;
                } else {
                    if (j2 < t()) {
                        jw0Var.a();
                    }
                    Object objE2 = E(ek1Var, obj);
                    if (objE2 == obj5) {
                        return objE2;
                    }
                }
            } else if (zY) {
                jw0Var.i();
                Object objE3 = E(ek1Var, obj);
                if (objE3 == obj5) {
                    return objE3;
                }
            }
        }
        return obj2;
    }

    @Override // defpackage.ex7
    public Object b(Object obj) {
        hg0 hg0Var = this;
        Unsafe unsafe = vt.a;
        long j = 1152921504606846975L;
        boolean z = hg0Var.y(unsafe.getLongVolatile(hg0Var, v0), false) ? false : !hg0Var.c(r2 & 1152921504606846975L);
        hw0 hw0Var = iw0.b;
        if (z) {
            return hw0Var;
        }
        Object obj2 = jg0.j;
        jw0 jw0Var = (jw0) unsafe.getObjectVolatile(hg0Var, u0);
        while (true) {
            long andIncrement = h0.getAndIncrement(hg0Var);
            long j2 = andIncrement & j;
            boolean zY = hg0Var.y(andIncrement, false);
            int i = jg0.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (jw0Var.h0 != j4) {
                jw0 jw0VarL = hg0Var.l(j4, jw0Var);
                if (jw0VarL != null) {
                    jw0Var = jw0VarL;
                } else {
                    if (zY) {
                        return new gw0(hg0Var.u());
                    }
                    j = 1152921504606846975L;
                }
            }
            int iN = hg0Var.N(jw0Var, i2, obj, j2, obj2, zY);
            dj9 dj9Var = dj9.a;
            if (iN == 0) {
                jw0Var.a();
                return dj9Var;
            }
            if (iN == 1) {
                return dj9Var;
            }
            if (iN == 2) {
                if (zY) {
                    jw0Var.i();
                    return new gw0(u());
                }
                jw9 jw9Var = obj2 instanceof jw9 ? (jw9) obj2 : null;
                if (jw9Var != null) {
                    jw9Var.a(jw0Var, i2 + i);
                }
                jw0Var.i();
                return hw0Var;
            }
            if (iN == 3) {
                qi0.p("unexpected");
                return null;
            }
            if (iN == 4) {
                if (j2 < t()) {
                    jw0Var.a();
                }
                return new gw0(u());
            }
            if (iN == 5) {
                jw0Var.a();
            }
            j = 1152921504606846975L;
            hg0Var = this;
        }
    }

    public final boolean c(long j) {
        return j < p() || j < t() + ((long) this.X);
    }

    public final boolean d(Throwable th) {
        return e(th, false);
    }

    public final boolean e(Throwable th, boolean z) {
        boolean z2;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        hg0 hg0Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = vt.a;
                long j4 = v0;
                long longVolatile3 = unsafe4.getLongVolatile(hg0Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                jw0 jw0Var = jg0.a;
                if (unsafe4.compareAndSwapLong(hg0Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                hg0Var = this;
            }
        }
        ln0 ln0Var = jg0.s;
        while (true) {
            Unsafe unsafe5 = vt.a;
            long j5 = n0;
            if (unsafe5.compareAndSwapObject(this, j5, ln0Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != ln0Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = vt.a;
                j3 = v0;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = vt.a;
                j = v0;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i == 0) {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        A();
        if (z2) {
            loop3: while (true) {
                Unsafe unsafe6 = vt.a;
                long j6 = q0;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                ln0 ln0Var2 = objectVolatile == null ? jg0.q : jg0.r;
                do {
                    unsafe2 = vt.a;
                    if (unsafe2.compareAndSwapObject(this, q0, objectVolatile, ln0Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                eh9.U(1, objectVolatile);
                ((h13) objectVolatile).b(q());
                return z2;
            }
        }
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        r0 = (defpackage.jw0) ((defpackage.sg1) defpackage.vt.a.getObjectVolatile(r0, defpackage.sg1.Y));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jw0 f(long j) {
        sg1 sg1Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = vt.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, p0);
        jw0 jw0Var = (jw0) unsafe2.getObjectVolatile(this, u0);
        if (jw0Var.h0 > ((jw0) objectVolatile).h0) {
            objectVolatile = jw0Var;
        }
        jw0 jw0Var2 = (jw0) unsafe2.getObjectVolatile(this, s0);
        if (jw0Var2.h0 > ((jw0) objectVolatile).h0) {
            objectVolatile = jw0Var2;
        }
        sg1 sg1Var2 = (sg1) objectVolatile;
        loop0: while (true) {
            sg1Var = sg1Var2;
            while (true) {
                int i = sg1.Z;
                sg1Var.getClass();
                Object objectVolatile2 = vt.a.getObjectVolatile(sg1Var, sg1.X);
                ln0 ln0Var = oz.q;
                if (objectVolatile2 == ln0Var) {
                    break loop0;
                }
                sg1Var2 = (sg1) objectVolatile2;
                if (sg1Var2 == null) {
                    do {
                        unsafe = vt.a;
                        j3 = sg1.X;
                        if (unsafe.compareAndSwapObject(sg1Var, j3, (Object) null, ln0Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(sg1Var, j3) == null);
                }
            }
        }
        jw0 jw0Var3 = (jw0) sg1Var;
        if (B()) {
            jw0 jw0Var4 = jw0Var3;
            loop3: do {
                int i2 = jg0.b - 1;
                while (true) {
                    if (-1 >= i2) {
                        break;
                    }
                    j2 = (jw0Var4.h0 * jg0.b) + i2;
                    if (j2 < t()) {
                        break loop3;
                    }
                    while (true) {
                        Object objL = jw0Var4.l(i2);
                        if (objL != null && objL != jg0.e) {
                            if (objL == jg0.d) {
                                break loop3;
                            }
                        } else {
                            if (jw0Var4.k(objL, jg0.l, i2)) {
                                jw0Var4.i();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (jw0Var4 != null);
            j2 = -1;
            if (j2 != -1) {
                g(j2);
            }
        }
        Object objQ0 = null;
        loop6: for (jw0 jw0Var5 = jw0Var3; jw0Var5 != null; jw0Var5 = (jw0) ((sg1) vt.a.getObjectVolatile(jw0Var5, sg1.Y))) {
            for (int i3 = jg0.b - 1; -1 < i3; i3--) {
                if ((jw0Var5.h0 * jg0.b) + i3 < j) {
                    break loop6;
                }
                while (true) {
                    Object objL2 = jw0Var5.l(i3);
                    if (objL2 != null && objL2 != jg0.e) {
                        if (!(objL2 instanceof kw9)) {
                            if (!(objL2 instanceof jw9)) {
                                break;
                            }
                            if (jw0Var5.k(objL2, jg0.l, i3)) {
                                objQ0 = y12.q0(objQ0, objL2);
                                jw0Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (jw0Var5.k(objL2, jg0.l, i3)) {
                                objQ0 = y12.q0(objQ0, ((kw9) objL2).a);
                                jw0Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (jw0Var5.k(objL2, jg0.l, i3)) {
                            jw0Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objQ0 != null) {
            if (!(objQ0 instanceof ArrayList)) {
                J((jw9) objQ0, true);
                return jw0Var3;
            }
            ArrayList arrayList = (ArrayList) objQ0;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                J((jw9) arrayList.get(size), true);
            }
        }
        return jw0Var3;
    }

    public final void g(long j) {
        id1 id1VarO;
        jw0 jw0Var = (jw0) vt.a.getObjectVolatile(this, s0);
        while (true) {
            Unsafe unsafe = vt.a;
            long j2 = t0;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.X + longVolatile, this.p())) {
                return;
            }
            hg0 hg0Var = this;
            if (unsafe.compareAndSwapLong(hg0Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = jg0.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (jw0Var.h0 != j4) {
                    jw0 jw0VarI = hg0Var.i(j4, jw0Var);
                    if (jw0VarI != null) {
                        jw0Var = jw0VarI;
                    }
                }
                jw0 jw0Var2 = jw0Var;
                Object objM = hg0Var.M(jw0Var2, i, longVolatile, null);
                if (objM != jg0.o) {
                    jw0Var2.a();
                    h13 h13Var = hg0Var.Y;
                    if (h13Var != null && (id1VarO = s22.o(h13Var, objM, null)) != null) {
                        throw id1VarO;
                    }
                } else if (longVolatile < hg0Var.v()) {
                    jw0Var2.a();
                }
                this = hg0Var;
                jw0Var = jw0Var2;
            }
            this = hg0Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0176, code lost:
    
        w(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0179, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        Object objJ0;
        Unsafe unsafe;
        if (C()) {
            return;
        }
        Unsafe unsafe2 = vt.a;
        long j = p0;
        jw0 jw0Var = (jw0) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = j0.getAndIncrement(this);
            long j2 = andIncrement / jg0.b;
            if (v() <= andIncrement) {
                if (jw0Var.h0 < j2 && jw0Var.c() != null) {
                    D(j2, jw0Var);
                }
                w(1L);
                return;
            }
            if (jw0Var.h0 != j2) {
                ig0 ig0Var = ig0.l0;
                while (true) {
                    objJ0 = oz.j0(jw0Var, j2, ig0Var);
                    if (!kz7.k0(objJ0)) {
                        qt7 qt7VarF0 = kz7.f0(objJ0);
                        while (true) {
                            qt7 qt7Var = (qt7) vt.a.getObjectVolatile(this, j);
                            if (qt7Var.h0 >= qt7VarF0.h0) {
                                break;
                            }
                            if (!qt7VarF0.j()) {
                                break;
                            }
                            do {
                                unsafe = vt.a;
                                if (unsafe.compareAndSwapObject(this, p0, qt7Var, qt7VarF0)) {
                                    if (qt7Var.f()) {
                                        qt7Var.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == qt7Var);
                            if (qt7VarF0.f()) {
                                qt7VarF0.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                jw0 jw0Var2 = null;
                if (kz7.k0(objJ0)) {
                    A();
                    D(j2, jw0Var);
                    w(1L);
                } else {
                    jw0 jw0Var3 = (jw0) kz7.f0(objJ0);
                    long j3 = jw0Var3.h0;
                    if (j3 > j2) {
                        long j4 = jg0.b * j3;
                        if (vt.a.compareAndSwapLong(this, o0, 1 + andIncrement, j4)) {
                            w(j4 - andIncrement);
                        } else {
                            w(1L);
                        }
                    } else {
                        jw0Var2 = jw0Var3;
                    }
                }
                if (jw0Var2 == null) {
                    continue;
                } else {
                    jw0Var = jw0Var2;
                }
            }
            int i = (int) (andIncrement % jg0.b);
            Object objL = jw0Var.l(i);
            boolean z = objL instanceof jw9;
            long j5 = t0;
            if (!z || andIncrement < vt.a.getLongVolatile(this, j5) || !jw0Var.k(objL, jg0.g, i)) {
                while (true) {
                    Object objL2 = jw0Var.l(i);
                    if (!(objL2 instanceof jw9)) {
                        if (objL2 != jg0.j) {
                            if (objL2 != null) {
                                if (objL2 == jg0.d || objL2 == jg0.h || objL2 == jg0.i || objL2 == jg0.k || objL2 == jg0.l) {
                                    break loop0;
                                } else if (objL2 != jg0.f) {
                                    ju1.n("Unexpected cell state: ", objL2);
                                    return;
                                }
                            } else if (jw0Var.k(objL2, jg0.e, i)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < vt.a.getLongVolatile(this, j5)) {
                        if (jw0Var.k(objL2, new kw9((jw9) objL2), i)) {
                            break loop0;
                        }
                    } else if (jw0Var.k(objL2, jg0.g, i)) {
                        if (L(objL2, jw0Var, i)) {
                            jw0Var.o(i, jg0.d);
                            break;
                        } else {
                            jw0Var.o(i, jg0.j);
                            jw0Var.i();
                        }
                    }
                }
            } else if (L(objL, jw0Var, i)) {
                jw0Var.o(i, jg0.d);
                break;
            } else {
                jw0Var.o(i, jg0.j);
                jw0Var.i();
                w(1L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c4, code lost:
    
        if (r8.f() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        r8.e();
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fb A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jw0 i(long j, jw0 jw0Var) {
        Object objJ0;
        jw0 jw0Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        jw0 jw0Var3 = jg0.a;
        ig0 ig0Var = ig0.l0;
        loop0: while (true) {
            objJ0 = oz.j0(jw0Var, j, ig0Var);
            if (!kz7.k0(objJ0)) {
                qt7 qt7VarF0 = kz7.f0(objJ0);
                while (true) {
                    Unsafe unsafe3 = vt.a;
                    long j3 = s0;
                    qt7 qt7Var = (qt7) unsafe3.getObjectVolatile(this, j3);
                    if (qt7Var.h0 >= qt7VarF0.h0) {
                        break loop0;
                    }
                    if (!qt7VarF0.j()) {
                        break;
                    }
                    do {
                        unsafe2 = vt.a;
                        if (unsafe2.compareAndSwapObject(this, s0, qt7Var, qt7VarF0)) {
                            if (qt7Var.f()) {
                                qt7Var.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == qt7Var);
                    if (qt7VarF0.f()) {
                        qt7VarF0.e();
                    }
                }
            } else {
                break;
            }
        }
        if (kz7.k0(objJ0)) {
            A();
            if (jw0Var.h0 * jg0.b < v()) {
                jw0Var.a();
                return null;
            }
        } else {
            jw0 jw0Var4 = (jw0) kz7.f0(objJ0);
            long j4 = jw0Var4.h0;
            if (C() || j > p() / jg0.b) {
                jw0Var2 = jw0Var4;
                if (j4 > j) {
                    return jw0Var2;
                }
                long j5 = j4 * jg0.b;
                do {
                    unsafe = vt.a;
                    j2 = t0;
                    longVolatile = unsafe.getLongVolatile(this, j2);
                    if (longVolatile >= j5) {
                        break;
                    }
                } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j5));
                if (j4 * jg0.b < v()) {
                    jw0Var2.a();
                }
            } else {
                while (true) {
                    Unsafe unsafe4 = vt.a;
                    long j6 = p0;
                    qt7 qt7Var2 = (qt7) unsafe4.getObjectVolatile(this, j6);
                    if (qt7Var2.h0 >= j4 || !jw0Var4.j()) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe5 = vt.a;
                        jw0Var2 = jw0Var4;
                        if (unsafe5.compareAndSwapObject(this, p0, qt7Var2, jw0Var4)) {
                            if (qt7Var2.f()) {
                                qt7Var2.e();
                            }
                        } else {
                            if (unsafe5.getObjectVolatile(this, j6) != qt7Var2) {
                                break;
                            }
                            jw0Var4 = jw0Var2;
                        }
                    }
                    jw0Var4 = jw0Var2;
                }
                if (j4 > j) {
                }
            }
        }
        return null;
    }

    @Override // defpackage.rv0
    public final zf0 iterator() {
        return new zf0(this);
    }

    @Override // defpackage.rv0
    public final void j(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        e(cancellationException, true);
    }

    @Override // defpackage.rv0
    public final aj0 k() {
        dg0 dg0Var = dg0.l0;
        eh9.U(3, dg0Var);
        eg0 eg0Var = eg0.l0;
        eh9.U(3, eg0Var);
        return new aj0(this, dg0Var, eg0Var, this.Z);
    }

    public final jw0 l(long j, jw0 jw0Var) {
        Object objJ0;
        jw0 jw0Var2;
        long j2;
        Unsafe unsafe;
        hg0 hg0Var = this;
        jw0 jw0Var3 = jg0.a;
        ig0 ig0Var = ig0.l0;
        loop0: while (true) {
            objJ0 = oz.j0(jw0Var, j, ig0Var);
            if (!kz7.k0(objJ0)) {
                qt7 qt7VarF0 = kz7.f0(objJ0);
                while (true) {
                    Unsafe unsafe2 = vt.a;
                    long j3 = u0;
                    qt7 qt7Var = (qt7) unsafe2.getObjectVolatile(hg0Var, j3);
                    if (qt7Var.h0 >= qt7VarF0.h0) {
                        break loop0;
                    }
                    if (!qt7VarF0.j()) {
                        break;
                    }
                    do {
                        unsafe = vt.a;
                        if (unsafe.compareAndSwapObject(hg0Var, u0, qt7Var, qt7VarF0)) {
                            if (qt7Var.f()) {
                                qt7Var.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(hg0Var, j3) == qt7Var);
                    if (qt7VarF0.f()) {
                        qt7VarF0.e();
                    }
                }
            } else {
                break;
            }
        }
        jw0 jw0Var4 = null;
        if (kz7.k0(objJ0)) {
            hg0Var.A();
            if (jw0Var.h0 * jg0.b >= hg0Var.t()) {
                return null;
            }
            jw0Var.a();
            return null;
        }
        jw0 jw0Var5 = (jw0) kz7.f0(objJ0);
        long j4 = jw0Var5.h0;
        if (j4 <= j) {
            return jw0Var5;
        }
        long j5 = j4 * jg0.b;
        while (true) {
            Unsafe unsafe3 = vt.a;
            long j6 = v0;
            long longVolatile = unsafe3.getLongVolatile(hg0Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                jw0Var2 = jw0Var4;
                j2 = j4;
                break;
            }
            jw0Var2 = jw0Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(hg0Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            hg0Var = this;
            jw0Var4 = jw0Var2;
            j4 = j2;
        }
        if (j2 * jg0.b >= t()) {
            return jw0Var2;
        }
        jw0Var5.a();
        return jw0Var2;
    }

    @Override // defpackage.rv0
    public final Object m() {
        jw0 jw0Var;
        Unsafe unsafe = vt.a;
        long longVolatile = unsafe.getLongVolatile(this, t0);
        long longVolatile2 = unsafe.getLongVolatile(this, v0);
        if (y(longVolatile2, true)) {
            return new gw0(q());
        }
        long j = longVolatile2 & 1152921504606846975L;
        hw0 hw0Var = iw0.b;
        if (longVolatile >= j) {
            return hw0Var;
        }
        Object obj = jg0.k;
        jw0 jw0Var2 = (jw0) unsafe.getObjectVolatile(this, s0);
        while (!this.z()) {
            long andIncrement = i0.getAndIncrement(this);
            long j2 = jg0.b;
            long j3 = andIncrement / j2;
            int i = (int) (andIncrement % j2);
            if (jw0Var2.h0 != j3) {
                jw0 jw0VarI = this.i(j3, jw0Var2);
                if (jw0VarI == null) {
                    continue;
                } else {
                    jw0Var = jw0VarI;
                }
            } else {
                jw0Var = jw0Var2;
            }
            hg0 hg0Var = this;
            Object objM = hg0Var.M(jw0Var, i, andIncrement, obj);
            jw0Var2 = jw0Var;
            if (objM == jg0.m) {
                jw9 jw9Var = obj instanceof jw9 ? (jw9) obj : null;
                if (jw9Var != null) {
                    jw9Var.a(jw0Var2, i);
                }
                hg0Var.P(andIncrement);
                jw0Var2.i();
                return hw0Var;
            }
            if (objM != jg0.o) {
                if (objM != jg0.n) {
                    jw0Var2.a();
                    return objM;
                }
                qi0.p("unexpected");
                return null;
            }
            if (andIncrement < hg0Var.v()) {
                jw0Var2.a();
            }
            this = hg0Var;
        }
        return new gw0(this.q());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [long] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // defpackage.rv0
    public final Object n(ek1 ek1Var) {
        jw0 jw0Var;
        Throwable th;
        dt0 dt0Var;
        dt0 dt0Var2;
        ag0 ag0Var;
        jw0 jw0Var2;
        Unsafe unsafe = vt.a;
        ?? r1 = s0;
        jw0 jw0Var3 = (jw0) unsafe.getObjectVolatile(this, (long) r1);
        while (!this.z()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = i0;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = jg0.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (jw0Var3.h0 != j2) {
                jw0 jw0VarI = this.i(j2, jw0Var3);
                if (jw0VarI == null) {
                    continue;
                } else {
                    jw0Var = jw0VarI;
                }
            } else {
                jw0Var = jw0Var3;
            }
            hg0 hg0Var = this;
            Object objM = hg0Var.M(jw0Var, i, andIncrement, null);
            ln0 ln0Var = jg0.m;
            ag0 ag0Var2 = null;
            if (objM == ln0Var) {
                qi0.p("unexpected");
                return null;
            }
            ln0 ln0Var2 = jg0.o;
            if (objM == ln0Var2) {
                if (andIncrement < hg0Var.v()) {
                    jw0Var.a();
                }
                this = hg0Var;
                jw0Var3 = jw0Var;
            } else {
                if (objM != jg0.n) {
                    jw0Var.a();
                    return objM;
                }
                dt0 dt0VarH = rw.H(a52.N(ek1Var));
                try {
                    Object objM2 = hg0Var.M(jw0Var, i, andIncrement, dt0VarH);
                    try {
                        if (objM2 == ln0Var) {
                            dt0VarH.a(jw0Var, i);
                        } else {
                            h13 h13Var = hg0Var.Y;
                            try {
                                if (objM2 == ln0Var2) {
                                    if (andIncrement < hg0Var.v()) {
                                        jw0Var.a();
                                    }
                                    jw0 jw0Var4 = (jw0) vt.a.getObjectVolatile(hg0Var, (long) r1);
                                    while (!hg0Var.z()) {
                                        dt0 dt0Var3 = dt0VarH;
                                        try {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(hg0Var);
                                            long j3 = jg0.b;
                                            long j4 = andIncrement2 / j3;
                                            int i2 = (int) (andIncrement2 % j3);
                                            if (jw0Var4.h0 != j4) {
                                                try {
                                                    jw0 jw0VarI2 = hg0Var.i(j4, jw0Var4);
                                                    if (jw0VarI2 == null) {
                                                        dt0VarH = dt0Var3;
                                                    } else {
                                                        jw0Var2 = jw0VarI2;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    dt0Var = dt0Var3;
                                                    dt0Var.A();
                                                    throw th;
                                                }
                                            } else {
                                                jw0Var2 = jw0Var4;
                                            }
                                            hg0 hg0Var2 = hg0Var;
                                            objM2 = hg0Var2.M(jw0Var2, i2, andIncrement2, dt0Var3);
                                            hg0Var = hg0Var2;
                                            jw0 jw0Var5 = jw0Var2;
                                            dt0Var2 = dt0Var3;
                                            if (objM2 == jg0.m) {
                                                dt0Var2.a(jw0Var5, i2);
                                                break;
                                            }
                                            if (objM2 == jg0.o) {
                                                if (andIncrement2 < hg0Var.v()) {
                                                    jw0Var5.a();
                                                }
                                                jw0Var4 = jw0Var5;
                                                dt0VarH = dt0Var2;
                                            } else {
                                                if (objM2 == jg0.n) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                jw0Var5.a();
                                                if (h13Var != null) {
                                                    ag0Var = new ag0(3, hg0Var, hg0.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, (byte) 0);
                                                    ag0Var2 = ag0Var;
                                                }
                                                dt0Var2.C(objM2, ag0Var2);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r1 = dt0Var3;
                                            th = th;
                                            dt0Var = r1;
                                            dt0Var.A();
                                            throw th;
                                        }
                                    }
                                    dt0VarH.u(new tg7(hg0Var.s()));
                                } else {
                                    dt0Var2 = dt0VarH;
                                    jw0Var.a();
                                    if (h13Var != null) {
                                        ag0Var = new ag0(3, hg0Var, hg0.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, (byte) 0);
                                        ag0Var2 = ag0Var;
                                    }
                                    dt0Var2.C(objM2, ag0Var2);
                                }
                                return dt0Var2.o();
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                        dt0Var2 = dt0VarH;
                        return dt0Var2.o();
                    } catch (Throwable th5) {
                        th = th5;
                        dt0Var = dt0VarH;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    r1 = dt0VarH;
                }
            }
        }
        Throwable thS = this.s();
        int i3 = si8.a;
        throw thS;
    }

    @Override // defpackage.rv0
    public final Object o(qa1 qa1Var) {
        return G(this, qa1Var);
    }

    public final long p() {
        return vt.a.getLongVolatile(this, o0);
    }

    public final Throwable q() {
        return (Throwable) vt.a.getObjectVolatile(this, n0);
    }

    public final aj0 r() {
        bg0 bg0Var = bg0.l0;
        eh9.U(3, bg0Var);
        cg0 cg0Var = cg0.l0;
        eh9.U(3, cg0Var);
        return new aj0(this, bg0Var, cg0Var, this.Z);
    }

    public final Throwable s() {
        Throwable thQ = q();
        return thQ == null ? new z31("Channel was closed") : thQ;
    }

    public final long t() {
        return vt.a.getLongVolatile(this, t0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x01b6, code lost:
    
        r3 = (defpackage.jw0) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01bd, code lost:
    
        if (r3 != null) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = vt.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, v0) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.X + ',');
        sb.append("data=[");
        int i = 0;
        List listZ = r55.Z(unsafe.getObjectVolatile(this, s0), unsafe.getObjectVolatile(this, u0), unsafe.getObjectVolatile(this, p0));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZ) {
            if (((jw0) obj) != jg0.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            ju1.p();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((jw0) next).h0;
            do {
                Object next2 = it.next();
                long j2 = ((jw0) next2).h0;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        jw0 jw0Var = (jw0) next;
        long jT = t();
        long jV = v();
        loop2: while (true) {
            int i2 = jg0.b;
            int i3 = i;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                long j3 = (jw0Var.h0 * jg0.b) + i3;
                if (j3 >= jV && j3 >= jT) {
                    break loop2;
                }
                Object objL = jw0Var.l(i3);
                Object obj2 = jw0Var.l0.get(i3 * 2);
                if (objL instanceof ct0) {
                    string = (jV > j3 || j3 >= jT) ? (jT > j3 || j3 >= jV) ? "cont" : "send" : "receive";
                } else if (objL instanceof xt7) {
                    string = (jV > j3 || j3 >= jT) ? (jT > j3 || j3 >= jV) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof ua7) {
                    string = "receiveCatching";
                } else if (objL instanceof kw9) {
                    string = "EB(" + objL + ')';
                } else if (tt3.o0(objL, jg0.f) || tt3.o0(objL, jg0.g)) {
                    string = "resuming_sender";
                } else if (objL == null || objL.equals(jg0.e) || objL.equals(jg0.i) || objL.equals(jg0.h) || objL.equals(jg0.k) || objL.equals(jg0.j) || objL.equals(jg0.l)) {
                    i3++;
                } else {
                    string = objL.toString();
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
                i3++;
            }
            i = 0;
        }
        if (rp8.f0(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public final Throwable u() {
        Throwable thQ = q();
        return thQ == null ? new a41("Channel was closed") : thQ;
    }

    public final long v() {
        return vt.a.getLongVolatile(this, v0) & 1152921504606846975L;
    }

    public final void w(long j) {
        if ((k0.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((vt.a.getLongVolatile(this, r0) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0185, code lost:
    
        defpackage.vt.a.compareAndSwapLong(r1, defpackage.hg0.t0, r5, 1 + r5);
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c1, code lost:
    
        r0 = (defpackage.jw0) ((defpackage.sg1) defpackage.vt.a.getObjectVolatile(r0, defpackage.sg1.Y));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y(long j, boolean z) {
        hg0 hg0Var = this;
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                hg0Var.f(j & 1152921504606846975L);
                if (z) {
                    while (true) {
                        Unsafe unsafe = vt.a;
                        long j2 = s0;
                        jw0 jw0VarI = (jw0) unsafe.getObjectVolatile(hg0Var, j2);
                        long jT = hg0Var.t();
                        if (hg0Var.v() <= jT) {
                            break;
                        }
                        long j3 = jg0.b;
                        long j4 = jT / j3;
                        if (jw0VarI.h0 != j4 && (jw0VarI = hg0Var.i(j4, jw0VarI)) == null) {
                            if (((jw0) unsafe.getObjectVolatile(hg0Var, j2)).h0 < j4) {
                                break;
                            }
                        } else {
                            jw0VarI.a();
                            int i2 = (int) (jT % j3);
                            while (true) {
                                Object objL = jw0VarI.l(i2);
                                if (objL != null && objL != jg0.e) {
                                    if (objL == jg0.d || (objL != jg0.j && objL != jg0.l && objL != jg0.i && objL != jg0.h && (objL == jg0.g || (objL != jg0.f && jT == hg0Var.t())))) {
                                        break;
                                    }
                                } else {
                                    if (jw0VarI.k(objL, jg0.h, i2)) {
                                        hg0Var.h();
                                        break;
                                    }
                                    hg0Var = this;
                                }
                            }
                        }
                    }
                }
            } else {
                if (i != 3) {
                    w57.d(u06.k(i, "unexpected close status: "));
                    return false;
                }
                jw0 jw0VarF = hg0Var.f(j & 1152921504606846975L);
                id1 id1VarO = null;
                Object objQ0 = null;
                loop0: do {
                    AtomicReferenceArray atomicReferenceArray = jw0VarF.l0;
                    int i3 = jg0.b - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j5 = (jw0VarF.h0 * jg0.b) + i3;
                        while (true) {
                            Object objL2 = jw0VarF.l(i3);
                            if (objL2 == jg0.i) {
                                break loop0;
                            }
                            ln0 ln0Var = jg0.d;
                            h13 h13Var = hg0Var.Y;
                            if (objL2 == ln0Var) {
                                if (j5 < hg0Var.t()) {
                                    break loop0;
                                }
                                if (jw0VarF.k(objL2, jg0.l, i3)) {
                                    if (h13Var != null) {
                                        id1VarO = s22.o(h13Var, atomicReferenceArray.get(i3 * 2), id1VarO);
                                    }
                                    jw0VarF.n(i3, null);
                                    jw0VarF.i();
                                }
                            } else if (objL2 == jg0.e || objL2 == null) {
                                if (jw0VarF.k(objL2, jg0.l, i3)) {
                                    jw0VarF.i();
                                    break;
                                }
                            } else if (!(objL2 instanceof jw9) && !(objL2 instanceof kw9)) {
                                ln0 ln0Var2 = jg0.g;
                                if (objL2 == ln0Var2 || objL2 == jg0.f) {
                                    break loop0;
                                }
                                if (objL2 != ln0Var2) {
                                    break;
                                }
                            } else {
                                if (j5 < hg0Var.t()) {
                                    break loop0;
                                }
                                jw9 jw9Var = objL2 instanceof kw9 ? ((kw9) objL2).a : (jw9) objL2;
                                if (jw0VarF.k(objL2, jg0.l, i3)) {
                                    if (h13Var != null) {
                                        id1VarO = s22.o(h13Var, atomicReferenceArray.get(i3 * 2), id1VarO);
                                    }
                                    objQ0 = y12.q0(objQ0, jw9Var);
                                    jw0VarF.n(i3, null);
                                    jw0VarF.i();
                                }
                            }
                        }
                        i3--;
                    }
                } while (jw0VarF != null);
                if (objQ0 != null) {
                    if (objQ0 instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objQ0;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            hg0Var.J((jw9) arrayList.get(size), false);
                        }
                    } else {
                        hg0Var.J((jw9) objQ0, false);
                    }
                }
                if (id1VarO != null) {
                    throw id1VarO;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean z() {
        return y(vt.a.getLongVolatile(this, v0), true);
    }
}
