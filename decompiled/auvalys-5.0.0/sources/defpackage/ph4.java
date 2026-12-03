package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ph4 implements ai4, nm0 {
    public final bi4 Y;
    public final wr0 Z;
    public final Object X = new Object();
    public boolean h0 = false;
    public qc4 i0 = null;

    public ph4(bi4 bi4Var, wr0 wr0Var, ck7 ck7Var) {
        this.Y = bi4Var;
        this.Z = wr0Var;
        if (bi4Var.g().i.compareTo(oh4.h0) >= 0) {
            wr0Var.j();
        } else {
            wr0Var.v();
        }
        bi4Var.g().a(this);
    }

    public static void w(List list, ck7 ck7Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jl9 jl9Var = (jl9) it.next();
            if (jl9Var.m()) {
                synchronized (jl9Var.c) {
                    jl9Var.q = ck7Var;
                }
            }
        }
    }

    @Override // defpackage.nm0
    public final yo0 b() {
        return this.Z.X.Y;
    }

    public final void c(qc4 qc4Var) {
        synchronized (this.X) {
            try {
                qc4 qc4Var2 = this.i0;
                if (qc4Var2 == null) {
                    this.i0 = qc4Var;
                } else {
                    boolean z = qc4Var.e;
                    boolean z2 = qc4Var2.e;
                    if (z) {
                        if (!z2) {
                            throw new IllegalStateException("Cannot bind use cases when a SessionConfig is already bound to this LifecycleOwner. Please unbind first");
                        }
                        ArrayList arrayList = new ArrayList(this.i0.g);
                        arrayList.addAll(qc4Var.g);
                        this.i0 = new qc4(arrayList, qc4Var.a);
                    } else {
                        if (z2) {
                            throw new IllegalStateException("Cannot bind the SessionConfig when use cases are bound to this LifecycleOwner already. Please unbind first");
                        }
                        this.i0 = qc4Var;
                        wr0 wr0Var = this.Z;
                        wr0Var.B((ArrayList) wr0Var.z());
                    }
                }
                synchronized (this.Z.o0) {
                }
                wr0 wr0Var2 = this.Z;
                List list = qc4Var.a;
                synchronized (wr0Var2.o0) {
                    wr0Var2.l0 = list;
                }
                synchronized (this.Z.o0) {
                }
                wr0 wr0Var3 = this.Z;
                Range range = qc4Var.b;
                synchronized (wr0Var3.o0) {
                    wr0Var3.m0 = range;
                }
                wr0 wr0Var4 = this.Z;
                wg1 wg1Var = qc4Var.f;
                synchronized (wr0Var4.o0) {
                    wr0Var4.r0 = wg1Var;
                }
                cp0 cp0Var = (cp0) b();
                cp0Var.getClass();
                ag7 ag7VarU = ww6.u(cp0Var, qc4Var);
                qc4Var.i.execute(new vp2((Object) ag7VarU, (Object) qc4Var, (byte) 8));
                this.Z.c(qc4Var.g, ag7VarU);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final bi4 e() {
        bi4 bi4Var;
        synchronized (this.X) {
            bi4Var = this.Y;
        }
        return bi4Var;
    }

    public final List h() {
        List listUnmodifiableList;
        synchronized (this.X) {
            listUnmodifiableList = Collections.unmodifiableList(this.Z.z());
        }
        return listUnmodifiableList;
    }

    @yz5(nh4.ON_DESTROY)
    public void onDestroy(bi4 bi4Var) {
        synchronized (this.X) {
            wr0 wr0Var = this.Z;
            wr0Var.B((ArrayList) wr0Var.z());
        }
    }

    @yz5(nh4.ON_PAUSE)
    public void onPause(bi4 bi4Var) {
        this.Z.X.k(false);
    }

    @yz5(nh4.ON_RESUME)
    public void onResume(bi4 bi4Var) {
        this.Z.X.k(true);
    }

    @yz5(nh4.ON_START)
    public void onStart(bi4 bi4Var) {
        synchronized (this.X) {
            try {
                if (!this.h0) {
                    this.Z.j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @yz5(nh4.ON_STOP)
    public void onStop(bi4 bi4Var) {
        synchronized (this.X) {
            try {
                if (!this.h0) {
                    this.Z.v();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        synchronized (this.X) {
            try {
                if (this.h0) {
                    return;
                }
                onStop(this.Y);
                this.h0 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(qc4 qc4Var) {
        boolean z;
        boolean z2;
        qc4 qc4Var2;
        synchronized (this.X) {
            try {
                qc4 qc4Var3 = this.i0;
                if (qc4Var3 != null && (z = qc4Var3.e) == (z2 = qc4Var.e)) {
                    if (z || z2) {
                        if (z && z2) {
                            ArrayList arrayList = new ArrayList(this.i0.g);
                            arrayList.removeAll(qc4Var.g);
                            if (arrayList.isEmpty()) {
                                qc4Var2 = null;
                            } else {
                                this.i0.getClass();
                                qc4Var2 = new qc4(arrayList, this.i0.a);
                            }
                            this.i0 = qc4Var2;
                        }
                    } else {
                        if (qc4Var3 != qc4Var) {
                            return;
                        }
                        this.i0 = null;
                        wr0 wr0Var = this.Z;
                        synchronized (wr0Var.o0) {
                            wr0Var.r0 = null;
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(qc4Var.g);
                    arrayList2.retainAll(this.Z.z());
                    this.Z.B(arrayList2);
                    w(arrayList2, null);
                }
            } finally {
            }
        }
    }

    public final void u() {
        synchronized (this.X) {
            List listZ = this.Z.z();
            this.Z.B((ArrayList) listZ);
            w(listZ, null);
            this.i0 = null;
            wr0 wr0Var = this.Z;
            synchronized (wr0Var.o0) {
                wr0Var.r0 = null;
            }
        }
    }

    public final void v() {
        synchronized (this.X) {
            try {
                if (this.h0) {
                    this.h0 = false;
                    if (this.Y.g().i.compareTo(oh4.h0) >= 0) {
                        onStart(this.Y);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
