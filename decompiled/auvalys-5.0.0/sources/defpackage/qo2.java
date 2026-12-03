package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qo2 implements el3 {
    public final v86 X;
    public final ap2 Y;
    public final String Z;
    public final AutoCloseable h0;
    public final Object i0 = new Object();
    public boolean j0;
    public a77 k0;

    public qo2(v86 v86Var, ap2 ap2Var, String str, AutoCloseable autoCloseable) {
        this.X = v86Var;
        this.Y = ap2Var;
        this.Z = str;
        this.h0 = autoCloseable;
    }

    @Override // defpackage.el3
    public final y32 A() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0014 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        AutoCloseable autoCloseable;
        synchronized (this.i0) {
            this.j0 = true;
            a77 a77Var = this.k0;
            if (a77Var != null) {
                try {
                    a77Var.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                autoCloseable = this.h0;
                if (autoCloseable != null) {
                    try {
                        yf9.h(autoCloseable);
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                }
            } else {
                autoCloseable = this.h0;
                if (autoCloseable != null) {
                }
            }
        }
    }

    @Override // defpackage.el3
    public final ap2 getFileSystem() {
        return this.Y;
    }

    @Override // defpackage.el3
    public final v86 j0() {
        v86 v86Var;
        synchronized (this.i0) {
            if (this.j0) {
                throw new IllegalStateException("closed");
            }
            v86Var = this.X;
        }
        return v86Var;
    }

    @Override // defpackage.el3
    public final lg0 s0() {
        synchronized (this.i0) {
            if (this.j0) {
                throw new IllegalStateException("closed");
            }
            a77 a77Var = this.k0;
            if (a77Var != null) {
                return a77Var;
            }
            zd8 zd8VarN = this.Y.N(this.X);
            zd8VarN.getClass();
            a77 a77Var2 = new a77(zd8VarN);
            this.k0 = a77Var2;
            return a77Var2;
        }
    }
}
