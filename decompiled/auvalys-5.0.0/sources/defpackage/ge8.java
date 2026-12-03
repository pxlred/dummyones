package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ge8 implements el3 {
    public final ap2 X;
    public final y32 Y;
    public final Object Z = new Object();
    public boolean h0;
    public final lg0 i0;

    public ge8(lg0 lg0Var, ap2 ap2Var, y32 y32Var) {
        this.X = ap2Var;
        this.Y = y32Var;
        this.i0 = lg0Var;
    }

    @Override // defpackage.el3
    public final y32 A() {
        return this.Y;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.Z) {
            this.h0 = true;
            lg0 lg0Var = this.i0;
            if (lg0Var != null) {
                try {
                    lg0Var.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // defpackage.el3
    public final ap2 getFileSystem() {
        return this.X;
    }

    @Override // defpackage.el3
    public final v86 j0() {
        synchronized (this.Z) {
            if (this.h0) {
                throw new IllegalStateException("closed");
            }
        }
        return null;
    }

    @Override // defpackage.el3
    public final lg0 s0() {
        lg0 lg0Var;
        synchronized (this.Z) {
            try {
                if (this.h0) {
                    throw new IllegalStateException("closed");
                }
                lg0Var = this.i0;
                if (lg0Var == null) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lg0Var;
    }
}
