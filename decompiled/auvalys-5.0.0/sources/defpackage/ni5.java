package defpackage;

import android.media.ImageReader;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ni5 implements rk3, px2 {
    public final Object X;
    public final zm0 Y;
    public int Z;
    public final vl1 h0;
    public boolean i0;
    public final xi j0;
    public qk3 k0;
    public Executor l0;
    public final LongSparseArray m0;
    public final LongSparseArray n0;
    public int o0;
    public final ArrayList p0;
    public final ArrayList q0;

    public ni5(int i, int i2, int i3, int i4) {
        xi xiVar = new xi(ImageReader.newInstance(i, i2, i3, i4));
        this.X = new Object();
        this.Y = new zm0(this, (byte) 1);
        this.Z = 0;
        this.h0 = new vl1((Object) this, (byte) 29);
        this.i0 = false;
        this.m0 = new LongSparseArray();
        this.n0 = new LongSparseArray();
        this.q0 = new ArrayList();
        this.j0 = xiVar;
        this.o0 = 0;
        this.p0 = new ArrayList(q());
    }

    @Override // defpackage.rk3
    public final int a() {
        int iA;
        synchronized (this.X) {
            iA = this.j0.a();
        }
        return iA;
    }

    @Override // defpackage.rk3
    public final int b() {
        int iB;
        synchronized (this.X) {
            iB = this.j0.b();
        }
        return iB;
    }

    @Override // defpackage.rk3
    public final nk3 c() {
        synchronized (this.X) {
            try {
                if (this.p0.isEmpty()) {
                    return null;
                }
                if (this.o0 >= this.p0.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (int i2 = 0; i2 < this.p0.size() - 1; i2++) {
                    if (!this.q0.contains(this.p0.get(i2))) {
                        arrayList.add((nk3) this.p0.get(i2));
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((nk3) obj).close();
                }
                int size2 = this.p0.size();
                ArrayList arrayList2 = this.p0;
                this.o0 = size2;
                nk3 nk3Var = (nk3) arrayList2.get(size2 - 1);
                this.q0.add(nk3Var);
                return nk3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rk3
    public final void close() {
        synchronized (this.X) {
            try {
                if (this.i0) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.p0);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((nk3) obj).close();
                }
                this.p0.clear();
                this.j0.close();
                this.i0 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.px2
    public final void d(qx2 qx2Var) {
        synchronized (this.X) {
            e(qx2Var);
        }
    }

    public final void e(qx2 qx2Var) {
        synchronized (this.X) {
            try {
                int iIndexOf = this.p0.indexOf(qx2Var);
                if (iIndexOf >= 0) {
                    this.p0.remove(iIndexOf);
                    int i = this.o0;
                    if (iIndexOf <= i) {
                        this.o0 = i - 1;
                    }
                }
                this.q0.remove(qx2Var);
                if (this.Z > 0) {
                    i(this.j0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rk3
    public final int f() {
        int iF;
        synchronized (this.X) {
            iF = this.j0.f();
        }
        return iF;
    }

    @Override // defpackage.rk3
    public final void g() {
        synchronized (this.X) {
            this.j0.g();
            this.k0 = null;
            this.l0 = null;
            this.Z = 0;
        }
    }

    @Override // defpackage.rk3
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.X) {
            surface = this.j0.getSurface();
        }
        return surface;
    }

    public final void h(lk3 lk3Var) {
        qk3 qk3Var;
        Executor executor;
        synchronized (this.X) {
            try {
                if (this.p0.size() < q()) {
                    lk3Var.d(this);
                    this.p0.add(lk3Var);
                    qk3Var = this.k0;
                    executor = this.l0;
                } else {
                    o32.z("TAG", "Maximum image number reached.");
                    lk3Var.close();
                    qk3Var = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (qk3Var != null) {
            if (executor != null) {
                executor.execute(new vp2((Object) this, (Object) qk3Var, (byte) 28));
            } else {
                qk3Var.g(this);
            }
        }
    }

    public final void i(rk3 rk3Var) {
        nk3 nk3VarR;
        synchronized (this.X) {
            try {
                if (this.i0) {
                    return;
                }
                int size = this.n0.size() + this.p0.size();
                if (size >= rk3Var.q()) {
                    o32.z("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        nk3VarR = rk3Var.r();
                        if (nk3VarR != null) {
                            this.Z--;
                            size++;
                            this.n0.put(nk3VarR.Y().g(), nk3VarR);
                            j();
                        }
                    } catch (IllegalStateException e) {
                        if (o32.P(3, "MetadataImageReader")) {
                            Log.d("MetadataImageReader", "Failed to acquire next image.", e);
                        }
                        nk3VarR = null;
                    }
                    if (nk3VarR == null || this.Z <= 0) {
                        break;
                    }
                } while (size < rk3Var.q());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        synchronized (this.X) {
            try {
                for (int size = this.m0.size() - 1; size >= 0; size--) {
                    ak3 ak3Var = (ak3) this.m0.valueAt(size);
                    long jG = ak3Var.g();
                    nk3 nk3Var = (nk3) this.n0.get(jG);
                    if (nk3Var != null) {
                        this.n0.remove(jG);
                        this.m0.removeAt(size);
                        h(new lk3(nk3Var, null, ak3Var));
                    }
                }
                k();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        synchronized (this.X) {
            try {
                if (this.n0.size() != 0 && this.m0.size() != 0) {
                    long jKeyAt = this.n0.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.m0.keyAt(0);
                    d6.r(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.n0.size() - 1; size >= 0; size--) {
                            if (this.n0.keyAt(size) < jKeyAt2) {
                                ((nk3) this.n0.valueAt(size)).close();
                                this.n0.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.m0.size() - 1; size2 >= 0; size2--) {
                            if (this.m0.keyAt(size2) < jKeyAt) {
                                this.m0.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // defpackage.rk3
    public final void p(qk3 qk3Var, Executor executor) {
        synchronized (this.X) {
            qk3Var.getClass();
            this.k0 = qk3Var;
            executor.getClass();
            this.l0 = executor;
            this.j0.p(this.h0, executor);
        }
    }

    @Override // defpackage.rk3
    public final int q() {
        int iQ;
        synchronized (this.X) {
            iQ = this.j0.q();
        }
        return iQ;
    }

    @Override // defpackage.rk3
    public final nk3 r() {
        synchronized (this.X) {
            try {
                if (this.p0.isEmpty()) {
                    return null;
                }
                if (this.o0 >= this.p0.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = this.p0;
                int i = this.o0;
                this.o0 = i + 1;
                nk3 nk3Var = (nk3) arrayList.get(i);
                this.q0.add(nk3Var);
                return nk3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
