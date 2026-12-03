package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zt3 implements e85, kt3 {
    public final /* synthetic */ kt3 X;
    public final y64 Y;

    public zt3(kt3 kt3Var, y64 y64Var) {
        this.X = kt3Var;
        this.Y = y64Var;
    }

    @Override // defpackage.r02
    public final float D0(float f) {
        return this.X.D0(f);
    }

    @Override // defpackage.r02
    public final long H(float f) {
        return this.X.H(f);
    }

    @Override // defpackage.r02
    public final long I(long j) {
        return this.X.I(j);
    }

    @Override // defpackage.e85
    public final c85 L0(int i, int i2, Map map, h13 h13Var, h13 h13Var2) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            gq3.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new yt3(i, i2, map, h13Var);
    }

    @Override // defpackage.r02
    public final int M0(float f) {
        return this.X.M0(f);
    }

    @Override // defpackage.r02
    public final float Q(long j) {
        return this.X.Q(j);
    }

    @Override // defpackage.r02
    public final long S0(long j) {
        return this.X.S0(j);
    }

    @Override // defpackage.r02
    public final float W0(long j) {
        return this.X.W0(j);
    }

    @Override // defpackage.r02
    public final float a() {
        return this.X.a();
    }

    @Override // defpackage.r02
    public final long d0(float f) {
        return this.X.d0(f);
    }

    @Override // defpackage.kt3
    public final y64 getLayoutDirection() {
        return this.Y;
    }

    @Override // defpackage.r02
    public final float j0(int i) {
        return this.X.j0(i);
    }

    @Override // defpackage.r02
    public final float n0(float f) {
        return this.X.n0(f);
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.X.w0();
    }

    @Override // defpackage.kt3
    public final boolean y0() {
        return this.X.y0();
    }
}
