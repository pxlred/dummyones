package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sj8 extends m3 implements js2, i23, qj8, xq5 {
    public static final /* synthetic */ long j0 = vt.a.objectFieldOffset(sj8.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int i0;

    public sj8(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x006d, code lost:
    
        if (r15 != r2) goto L28;
     */
    /* JADX WARN: Path cross not found for [B:36:0x0085, B:38:0x008b], limit reached: 65 */
    /* JADX WARN: Path cross not found for [B:38:0x008b, B:36:0x0085], limit reached: 65 */
    /* JADX WARN: Path cross not found for [B:38:0x008b, B:46:0x00a6], limit reached: 65 */
    /* JADX WARN: Path cross not found for [B:58:0x00e8, B:59:0x00e9], limit reached: 65 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:28:0x006d, B:30:0x0077, B:33:0x007e, B:34:0x0082, B:36:0x0085, B:46:0x00a6, B:49:0x00b6, B:50:0x00d2, B:56:0x00e2, B:53:0x00d9, B:55:0x00df, B:38:0x008b, B:42:0x0092, B:21:0x0047, B:24:0x004f, B:27:0x005d), top: B:63:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:28:0x006d, B:30:0x0077, B:33:0x007e, B:34:0x0082, B:36:0x0085, B:46:0x00a6, B:49:0x00b6, B:50:0x00d2, B:56:0x00e2, B:53:0x00d9, B:55:0x00df, B:38:0x008b, B:42:0x0092, B:21:0x0047, B:24:0x004f, B:27:0x005d), top: B:63:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b6 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:28:0x006d, B:30:0x0077, B:33:0x007e, B:34:0x0082, B:36:0x0085, B:46:0x00a6, B:49:0x00b6, B:50:0x00d2, B:56:0x00e2, B:53:0x00d9, B:55:0x00df, B:38:0x008b, B:42:0x0092, B:21:0x0047, B:24:0x004f, B:27:0x005d), top: B:63:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00b5 -> B:28:0x006d). Please report as a decompilation issue!!! */
    @Override // defpackage.js2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ks2 ks2Var, ek1 ek1Var) {
        rj8 rj8Var;
        tj8 tj8Var;
        ks2 ks2Var2;
        t14 t14Var;
        Object obj;
        Object andSet;
        Object objectVolatile;
        Object obj2;
        if (ek1Var instanceof rj8) {
            rj8Var = (rj8) ek1Var;
            int i = rj8Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rj8Var.o0 = i - Integer.MIN_VALUE;
            } else {
                rj8Var = new rj8(this, ek1Var);
            }
        }
        Object obj3 = rj8Var.m0;
        int i2 = rj8Var.o0;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(obj3);
                tj8Var = (tj8) d();
            } else if (i2 == 1) {
                tj8Var = rj8Var.i0;
                ks2Var = rj8Var.h0;
                x32.R(obj3);
            } else if (i2 == 2) {
                obj = rj8Var.l0;
                t14Var = rj8Var.j0;
                tj8Var = rj8Var.i0;
                ks2Var2 = rj8Var.h0;
                x32.R(obj3);
                AtomicReference atomicReference = tj8Var.a;
                ln0 ln0Var = k75.F;
                andSet = atomicReference.getAndSet(ln0Var);
                andSet.getClass();
                if (andSet == k75.G) {
                }
                objectVolatile = vt.a.getObjectVolatile(this, j0);
                if (t14Var != null) {
                }
                if (obj != null) {
                }
                if (objectVolatile != sd0.k) {
                }
                rj8Var.h0 = ks2Var2;
                rj8Var.i0 = tj8Var;
                rj8Var.j0 = t14Var;
                rj8Var.k0 = null;
                rj8Var.l0 = objectVolatile;
                rj8Var.o0 = 2;
                if (ks2Var2.h(obj2, rj8Var) != jm1Var) {
                }
            } else {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = rj8Var.k0;
                t14Var = rj8Var.j0;
                tj8Var = rj8Var.i0;
                ks2Var2 = rj8Var.h0;
                x32.R(obj3);
                objectVolatile = vt.a.getObjectVolatile(this, j0);
                if (t14Var != null && !t14Var.d()) {
                    throw t14Var.B();
                }
                if (obj != null || !obj.equals(objectVolatile)) {
                    obj2 = objectVolatile != sd0.k ? null : objectVolatile;
                    rj8Var.h0 = ks2Var2;
                    rj8Var.i0 = tj8Var;
                    rj8Var.j0 = t14Var;
                    rj8Var.k0 = null;
                    rj8Var.l0 = objectVolatile;
                    rj8Var.o0 = 2;
                    if (ks2Var2.h(obj2, rj8Var) != jm1Var) {
                        return jm1Var;
                    }
                    obj = objectVolatile;
                }
                AtomicReference atomicReference2 = tj8Var.a;
                ln0 ln0Var2 = k75.F;
                andSet = atomicReference2.getAndSet(ln0Var2);
                andSet.getClass();
                if (andSet == k75.G) {
                    rj8Var.h0 = ks2Var2;
                    rj8Var.i0 = tj8Var;
                    rj8Var.j0 = t14Var;
                    rj8Var.k0 = obj;
                    rj8Var.l0 = null;
                    rj8Var.o0 = 3;
                    dj9 dj9Var = dj9.a;
                    dt0 dt0Var = new dt0(1, a52.N(rj8Var));
                    dt0Var.q();
                    AtomicReference atomicReference3 = tj8Var.a;
                    while (true) {
                        if (atomicReference3.compareAndSet(ln0Var2, dt0Var)) {
                            break;
                        }
                        if (atomicReference3.get() != ln0Var2) {
                            dt0Var.u(dj9Var);
                            break;
                        }
                    }
                    Object objO = dt0Var.o();
                    if (objO == jm1Var) {
                    }
                    if (objO != jm1Var) {
                    }
                    return jm1Var;
                }
                objectVolatile = vt.a.getObjectVolatile(this, j0);
                if (t14Var != null) {
                    throw t14Var.B();
                }
                if (obj != null) {
                }
                if (objectVolatile != sd0.k) {
                }
                rj8Var.h0 = ks2Var2;
                rj8Var.i0 = tj8Var;
                rj8Var.j0 = t14Var;
                rj8Var.k0 = null;
                rj8Var.l0 = objectVolatile;
                rj8Var.o0 = 2;
                if (ks2Var2.h(obj2, rj8Var) != jm1Var) {
                }
            }
            zl1 zl1Var = rj8Var.Y;
            zl1Var.getClass();
            ks2Var2 = ks2Var;
            t14Var = (t14) zl1Var.k0(u02.t0);
            obj = null;
            objectVolatile = vt.a.getObjectVolatile(this, j0);
            if (t14Var != null) {
            }
            if (obj != null) {
            }
            if (objectVolatile != sd0.k) {
            }
            rj8Var.h0 = ks2Var2;
            rj8Var.i0 = tj8Var;
            rj8Var.j0 = t14Var;
            rj8Var.k0 = null;
            rj8Var.l0 = objectVolatile;
            rj8Var.o0 = 2;
            if (ks2Var2.h(obj2, rj8Var) != jm1Var) {
            }
        } catch (Throwable th) {
            j(tj8Var);
            throw th;
        }
    }

    @Override // defpackage.i23
    public final js2 b(zl1 zl1Var, int i, xf0 xf0Var) {
        return (((i < 0 || i >= 2) && i != -2) || xf0Var != xf0.Y) ? eh9.g0(this, zl1Var, i, xf0Var) : this;
    }

    @Override // defpackage.m3
    public final n3 e() {
        return new tj8();
    }

    @Override // defpackage.m3
    public final n3[] f() {
        return new tj8[2];
    }

    @Override // defpackage.xq5
    public final void g() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.qj8
    public final Object getValue() {
        ln0 ln0Var = sd0.k;
        Object objectVolatile = vt.a.getObjectVolatile(this, j0);
        if (objectVolatile == ln0Var) {
            return null;
        }
        return objectVolatile;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        m(obj);
        return dj9.a;
    }

    @Override // defpackage.xq5
    public final boolean i(Object obj) {
        m(obj);
        return true;
    }

    public final boolean l(Object obj, Object obj2) {
        ln0 ln0Var = sd0.k;
        if (obj == null) {
            obj = ln0Var;
        }
        if (obj2 == null) {
            obj2 = ln0Var;
        }
        return n(obj, obj2);
    }

    public final void m(Object obj) {
        if (obj == null) {
            obj = sd0.k;
        }
        n(null, obj);
    }

    public final boolean n(Object obj, Object obj2) {
        int i;
        n3[] n3VarArr;
        ln0 ln0Var;
        synchronized (this) {
            Unsafe unsafe = vt.a;
            long j = j0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !tt3.o0(objectVolatile, obj)) {
                return false;
            }
            if (tt3.o0(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.i0;
            if ((i2 & 1) != 0) {
                this.i0 = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.i0 = i3;
            n3[] n3VarArr2 = this.X;
            while (true) {
                tj8[] tj8VarArr = (tj8[]) n3VarArr2;
                if (tj8VarArr != null) {
                    for (tj8 tj8Var : tj8VarArr) {
                        if (tj8Var != null) {
                            AtomicReference atomicReference = tj8Var.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (ln0Var = k75.G)) {
                                    ln0 ln0Var2 = k75.F;
                                    if (obj3 != ln0Var2) {
                                        while (!atomicReference.compareAndSet(obj3, ln0Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((dt0) obj3).u(dj9.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, ln0Var)) {
                                        if (atomicReference.get() != obj3) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.i0;
                    if (i == i3) {
                        this.i0 = i3 + 1;
                        return true;
                    }
                    n3VarArr = this.X;
                }
                n3VarArr2 = n3VarArr;
                i3 = i;
            }
        }
    }
}
