package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class d76 {
    public cd9 X;
    public boolean Y;
    public s81 Z;
    public float h0 = 1.0f;
    public y64 i0 = y64.X;

    public boolean a(float f) {
        return false;
    }

    public boolean c(s81 s81Var) {
        return false;
    }

    public final void e(n92 n92Var, long j, float f, s81 s81Var) {
        if (this.h0 != f) {
            if (!a(f)) {
                cd9 cd9VarJ = this.X;
                if (f == 1.0f) {
                    if (cd9VarJ != null) {
                        cd9VarJ.r(f);
                    }
                    this.Y = false;
                } else {
                    if (cd9VarJ == null) {
                        cd9VarJ = yd5.j();
                        this.X = cd9VarJ;
                    }
                    cd9VarJ.r(f);
                    this.Y = true;
                }
            }
            this.h0 = f;
        }
        if (!tt3.o0(this.Z, s81Var)) {
            if (!c(s81Var)) {
                cd9 cd9VarJ2 = this.X;
                if (s81Var == null) {
                    if (cd9VarJ2 != null) {
                        cd9VarJ2.u(null);
                    }
                    this.Y = false;
                } else {
                    if (cd9VarJ2 == null) {
                        cd9VarJ2 = yd5.j();
                        this.X = cd9VarJ2;
                    }
                    cd9VarJ2.u(s81Var);
                    this.Y = true;
                }
            }
            this.Z = s81Var;
        }
        y64 layoutDirection = n92Var.getLayoutDirection();
        if (this.i0 != layoutDirection) {
            d(layoutDirection);
            this.i0 = layoutDirection;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((n85) n92Var.H0().Y).E(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f > 0.0f) {
            try {
                if (Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f) {
                    if (this.Y) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
                        qc7 qc7VarK = n62.k(0L, (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32));
                        it0 it0VarZ = n92Var.H0().z();
                        cd9 cd9VarJ3 = this.X;
                        if (cd9VarJ3 == null) {
                            cd9VarJ3 = yd5.j();
                            this.X = cd9VarJ3;
                        }
                        try {
                            it0VarZ.h(qc7VarK, cd9VarJ3);
                            h(n92Var);
                            it0VarZ.q();
                        } catch (Throwable th) {
                            it0VarZ.q();
                            throw th;
                        }
                    } else {
                        h(n92Var);
                    }
                }
            } catch (Throwable th2) {
                ((n85) n92Var.H0().Y).E(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th2;
            }
        }
        ((n85) n92Var.H0().Y).E(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public abstract long g();

    public abstract void h(n92 n92Var);

    public void d(y64 y64Var) {
    }
}
