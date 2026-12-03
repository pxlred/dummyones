package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class bj2 implements Runnable, Comparable, m42 {
    public long X;
    public int Y = -1;
    private volatile Object _heap;

    public bj2(long j) {
        this.X = j;
    }

    @Override // defpackage.m42
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                ln0 ln0Var = l6a.p;
                if (obj == ln0Var) {
                    return;
                }
                cj2 cj2Var = obj instanceof cj2 ? (cj2) obj : null;
                if (cj2Var != null) {
                    synchronized (cj2Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof t89 ? (t89) obj2 : null) != null) {
                            cj2Var.c(this.Y);
                        }
                    }
                }
                this._heap = ln0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int c(long j, cj2 cj2Var, dj2 dj2Var) {
        synchronized (this) {
            if (this._heap == l6a.p) {
                return 2;
            }
            synchronized (cj2Var) {
                try {
                    bj2[] bj2VarArr = cj2Var.a;
                    bj2 bj2Var = bj2VarArr != null ? bj2VarArr[0] : null;
                    int i = dj2.n0;
                    if (vt.a.getIntVolatile(dj2Var, dj2.l0) == 1) {
                        return 1;
                    }
                    if (bj2Var == null) {
                        cj2Var.c = j;
                    } else {
                        long j2 = bj2Var.X;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        long j3 = cj2Var.c;
                        if (j - j3 > 0) {
                            cj2Var.c = j;
                        } else {
                            j = j3;
                        }
                    }
                    if (this.X - j < 0) {
                        this.X = j;
                    }
                    cj2Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.X - ((bj2) obj).X;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(cj2 cj2Var) {
        if (this._heap != l6a.p) {
            this._heap = cj2Var;
        } else {
            qi0.n("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.X + ']';
    }
}
