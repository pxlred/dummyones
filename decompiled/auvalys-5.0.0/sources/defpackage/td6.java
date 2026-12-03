package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class td6 implements r02 {
    public boolean X;

    public static void C(td6 td6Var, ud6 ud6Var, int i, int i2) {
        long j = (i << 32) | (i2 & 4294967295L);
        if (td6Var.j() == y64.X || td6Var.l() == 0) {
            td6Var.u(ud6Var);
            ud6Var.G0(ms3.d(j, ud6Var.i0), 0.0f, null);
        } else {
            int iL = (td6Var.l() - ud6Var.X) - ((int) (j >> 32));
            td6Var.u(ud6Var);
            ud6Var.G0(ms3.d((iL << 32) | (((int) (j & 4294967295L)) & 4294967295L), ud6Var.i0), 0.0f, null);
        }
    }

    public static void D(td6 td6Var, ud6 ud6Var, int i, int i2, h13 h13Var, int i3) {
        if ((i3 & 8) != 0) {
            h13Var = s38.u;
        }
        long j = (i << 32) | (i2 & 4294967295L);
        if (td6Var.j() == y64.X || td6Var.l() == 0) {
            td6Var.u(ud6Var);
            ud6Var.G0(ms3.d(j, ud6Var.i0), 0.0f, h13Var);
        } else {
            td6Var.u(ud6Var);
            ud6Var.G0(ms3.d((((td6Var.l() - ud6Var.X) - ((int) (j >> 32))) << 32) | (((int) (j & 4294967295L)) & 4294967295L), ud6Var.i0), 0.0f, h13Var);
        }
    }

    public static void E(td6 td6Var, ud6 ud6Var, long j) {
        r46 r46Var = s38.u;
        if (td6Var.j() == y64.X || td6Var.l() == 0) {
            td6Var.u(ud6Var);
            ud6Var.G0(ms3.d(j, ud6Var.i0), 0.0f, r46Var);
        } else {
            int iL = (td6Var.l() - ud6Var.X) - ((int) (j >> 32));
            td6Var.u(ud6Var);
            ud6Var.G0(ms3.d((((int) (j & 4294967295L)) & 4294967295L) | (iL << 32), ud6Var.i0), 0.0f, r46Var);
        }
    }

    public static void G(td6 td6Var, ud6 ud6Var, int i, int i2, h13 h13Var, int i3) {
        if ((i3 & 8) != 0) {
            h13Var = s38.u;
        }
        td6Var.u(ud6Var);
        ud6Var.G0(ms3.d((i2 & 4294967295L) | (i << 32), ud6Var.i0), 0.0f, h13Var);
    }

    public static void K(td6 td6Var, ud6 ud6Var, long j, e92 e92Var, int i) {
        h13 h13Var = e92Var;
        if ((i & 4) != 0) {
            h13Var = s38.u;
        }
        td6Var.u(ud6Var);
        ud6Var.G0(ms3.d(j, ud6Var.i0), 0.0f, h13Var);
    }

    public static void z(td6 td6Var, ud6 ud6Var, long j) {
        td6Var.u(ud6Var);
        ud6Var.G0(ms3.d(j, ud6Var.i0), 0.0f, null);
    }

    public float d(ze3 ze3Var) {
        return Float.NaN;
    }

    public abstract y64 j();

    public abstract int l();

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(ud6 ud6Var) {
        if (ud6Var instanceof bn5) {
            ((bn5) ud6Var).e0(this.X);
        }
    }

    public final void x(ud6 ud6Var, int i, int i2, float f) {
        u(ud6Var);
        ud6Var.G0(ms3.d((i2 & 4294967295L) | (i << 32), ud6Var.i0), f, null);
    }
}
