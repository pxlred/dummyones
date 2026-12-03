package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e34 extends mj7 {
    public final s1 x;
    public final ww6 y;

    public e34(s1 s1Var, u24 u24Var) {
        this.x = s1Var;
        this.y = u24Var.b;
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final short B() {
        ii9 ii9Var;
        s1 s1Var = this.x;
        String strM = s1Var.m();
        try {
            strM.getClass();
            yh9 yh9VarM = or8.m(strM);
            if (yh9VarM != null) {
                int i = yh9VarM.X;
                ii9Var = Integer.compareUnsigned(i, 65535) > 0 ? null : new ii9((short) i);
            }
            if (ii9Var != null) {
                return ii9Var.X;
            }
            zp8.H(strM);
            throw null;
        } catch (IllegalArgumentException unused) {
            s1.r(s1Var, yf9.f('\'', "Failed to parse type 'UShort' for input '", strM), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.rf1
    public final int f(tx7 tx7Var) {
        tx7Var.getClass();
        throw new IllegalStateException("unsupported");
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final int k() {
        s1 s1Var = this.x;
        String strM = s1Var.m();
        try {
            strM.getClass();
            yh9 yh9VarM = or8.m(strM);
            if (yh9VarM != null) {
                return yh9VarM.X;
            }
            zp8.H(strM);
            throw null;
        } catch (IllegalArgumentException unused) {
            s1.r(s1Var, yf9.f('\'', "Failed to parse type 'UInt' for input '", strM), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.rf1
    public final ww6 n() {
        return this.y;
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final long u() {
        s1 s1Var = this.x;
        String strM = s1Var.m();
        try {
            strM.getClass();
            di9 di9VarN = or8.n(strM);
            if (di9VarN != null) {
                return di9VarN.X;
            }
            zp8.H(strM);
            throw null;
        } catch (IllegalArgumentException unused) {
            s1.r(s1Var, yf9.f('\'', "Failed to parse type 'ULong' for input '", strM), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.mj7, defpackage.pt1
    public final byte z() {
        th9 th9Var;
        s1 s1Var = this.x;
        String strM = s1Var.m();
        try {
            strM.getClass();
            yh9 yh9VarM = or8.m(strM);
            if (yh9VarM != null) {
                int i = yh9VarM.X;
                th9Var = Integer.compareUnsigned(i, 255) > 0 ? null : new th9((byte) i);
            }
            if (th9Var != null) {
                return th9Var.X;
            }
            zp8.H(strM);
            throw null;
        } catch (IllegalArgumentException unused) {
            s1.r(s1Var, yf9.f('\'', "Failed to parse type 'UByte' for input '", strM), 0, null, 6);
            throw null;
        }
    }
}
