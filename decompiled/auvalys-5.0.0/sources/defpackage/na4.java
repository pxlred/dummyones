package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class na4 implements e85 {
    public final ia4 X;
    public final vq8 Y;
    public final ja4 Z;
    public final yp5 h0;

    public na4(ia4 ia4Var, vq8 vq8Var) {
        this.X = ia4Var;
        this.Y = vq8Var;
        this.Z = (ja4) ia4Var.b.a();
        ls3.a();
        this.h0 = new yp5();
    }

    @Override // defpackage.r02
    public final float D0(float f) {
        return this.Y.D0(f);
    }

    @Override // defpackage.r02
    public final long H(float f) {
        return this.Y.H(f);
    }

    @Override // defpackage.r02
    public final long I(long j) {
        return this.Y.I(j);
    }

    @Override // defpackage.e85
    public final c85 L0(int i, int i2, Map map, h13 h13Var, h13 h13Var2) {
        return this.Y.L0(i, i2, map, h13Var, h13Var2);
    }

    @Override // defpackage.r02
    public final int M0(float f) {
        return this.Y.M0(f);
    }

    @Override // defpackage.r02
    public final float Q(long j) {
        return this.Y.Q(j);
    }

    @Override // defpackage.r02
    public final long S0(long j) {
        return this.Y.S0(j);
    }

    @Override // defpackage.r02
    public final float W0(long j) {
        return this.Y.W0(j);
    }

    @Override // defpackage.r02
    public final float a() {
        return this.Y.a();
    }

    @Override // defpackage.e85
    public final c85 c0(int i, int i2, Map map, h13 h13Var) {
        return this.Y.c0(i, i2, map, h13Var);
    }

    public final List d(int i) {
        yp5 yp5Var = this.h0;
        List list = (List) yp5Var.b(i);
        if (list != null) {
            return list;
        }
        ja4 ja4Var = this.Z;
        Object objC = ja4Var.c(i);
        List listF = this.Y.F(this.X.a(objC, ja4Var.d(i), i), objC);
        yp5Var.i(i, listF);
        return listF;
    }

    @Override // defpackage.r02
    public final long d0(float f) {
        return this.Y.d0(f);
    }

    @Override // defpackage.kt3
    public final y64 getLayoutDirection() {
        return this.Y.getLayoutDirection();
    }

    @Override // defpackage.r02
    public final float j0(int i) {
        return this.Y.j0(i);
    }

    @Override // defpackage.r02
    public final float n0(float f) {
        return this.Y.n0(f);
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.Y.w0();
    }

    @Override // defpackage.kt3
    public final boolean y0() {
        return this.Y.y0();
    }
}
