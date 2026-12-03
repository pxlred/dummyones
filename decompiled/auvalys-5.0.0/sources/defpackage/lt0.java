package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lt0 implements n92 {
    public final kt0 X;
    public final eq Y;
    public cd9 Z;
    public cd9 h0;

    public lt0() {
        v02 v02Var = rr5.x;
        kt0 kt0Var = new kt0();
        kt0Var.a = v02Var;
        kt0Var.b = y64.X;
        kt0Var.c = ce2.a;
        kt0Var.d = 0L;
        this.X = kt0Var;
        this.Y = new eq(this);
    }

    public static cd9 d(lt0 lt0Var, long j, o92 o92Var, float f, int i) {
        cd9 cd9VarL = lt0Var.l(o92Var);
        if (f != 1.0f) {
            j = p81.c(j, p81.d(j) * f);
        }
        if (!di9.a(cd9VarL.i(), j)) {
            cd9VarL.t(j);
        }
        if (((Shader) cd9VarL.h0) != null) {
            cd9VarL.x(null);
        }
        if (!tt3.o0((s81) cd9VarL.i0, null)) {
            cd9VarL.u(null);
        }
        if (cd9VarL.Y != i) {
            cd9VarL.s(i);
        }
        if (((Paint) cd9VarL.Z).isFilterBitmap()) {
            return cd9VarL;
        }
        cd9VarL.v(1);
        return cd9VarL;
    }

    @Override // defpackage.n92
    public final void A(sj sjVar, long j, float f, o92 o92Var, int i) {
        this.X.c.b(sjVar, d(this, j, o92Var, f, i));
    }

    @Override // defpackage.n92
    public final void B(long j, long j2, long j3, float f, int i, tj tjVar, int i2) {
        it0 it0Var = this.X.c;
        cd9 cd9VarJ = this.h0;
        if (cd9VarJ == null) {
            cd9VarJ = yd5.j();
            cd9VarJ.C(1);
            this.h0 = cd9VarJ;
        }
        Paint paint = (Paint) cd9VarJ.Z;
        if (!di9.a(cd9VarJ.i(), j)) {
            cd9VarJ.t(j);
        }
        if (((Shader) cd9VarJ.h0) != null) {
            cd9VarJ.x(null);
        }
        if (!tt3.o0((s81) cd9VarJ.i0, null)) {
            cd9VarJ.u(null);
        }
        if (cd9VarJ.Y != i2) {
            cd9VarJ.s(i2);
        }
        if (paint.getStrokeWidth() != f) {
            cd9VarJ.B(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (cd9VarJ.m() != i) {
            cd9VarJ.z(i);
        }
        if (cd9VarJ.n() != 0) {
            cd9VarJ.A(0);
        }
        if (!tt3.o0((tj) cd9VarJ.j0, tjVar)) {
            cd9VarJ.w(tjVar);
        }
        if (!paint.isFilterBitmap()) {
            cd9VarJ.v(1);
        }
        it0Var.s(j2, j3, cd9VarJ);
    }

    @Override // defpackage.n92
    public final void C0(long j, long j2, long j3, long j4, o92 o92Var, float f) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.X.c.e(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), d(this, j, o92Var, f, 3));
    }

    @Override // defpackage.n92
    public final eq H0() {
        return this.Y;
    }

    @Override // defpackage.n92
    public final void L(long j, long j2, long j3, float f, o92 o92Var, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.X.c.g(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3), d(this, j, o92Var, f, i));
    }

    @Override // defpackage.n92
    public final void O(long j, float f, float f2, long j2, long j3, float f3, o92 o92Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.X.c.f(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, d(this, j, o92Var, f3, 3));
    }

    @Override // defpackage.n92
    public final void T(nf0 nf0Var, float f, long j, float f2, int i) {
        this.X.c.n(f, j, j(nf0Var, lp2.a, f2, null, i, 1));
    }

    @Override // defpackage.n92
    public final void V(lj3 lj3Var, s81 s81Var) {
        this.X.c.m(lj3Var, j(null, lp2.a, 1.0f, s81Var, 3, 1));
    }

    @Override // defpackage.r02
    public final float a() {
        return this.X.a.a();
    }

    @Override // defpackage.n92
    public final y64 getLayoutDirection() {
        return this.X.b;
    }

    public final cd9 j(nf0 nf0Var, o92 o92Var, float f, s81 s81Var, int i, int i2) {
        cd9 cd9VarL = l(o92Var);
        Paint paint = (Paint) cd9VarL.Z;
        if (nf0Var != null) {
            nf0Var.a(f, b(), cd9VarL);
        } else {
            if (((Shader) cd9VarL.h0) != null) {
                cd9VarL.x(null);
            }
            if (!di9.a(cd9VarL.i(), -72057594037927936L)) {
                cd9VarL.t(-72057594037927936L);
            }
            if (paint.getAlpha() / 255.0f != f) {
                cd9VarL.r(f);
            }
        }
        if (!tt3.o0((s81) cd9VarL.i0, s81Var)) {
            cd9VarL.u(s81Var);
        }
        if (cd9VarL.Y != i) {
            cd9VarL.s(i);
        }
        if (paint.isFilterBitmap() == i2) {
            return cd9VarL;
        }
        cd9VarL.v(i2);
        return cd9VarL;
    }

    public final cd9 l(o92 o92Var) {
        if (tt3.o0(o92Var, lp2.a)) {
            cd9 cd9Var = this.Z;
            if (cd9Var != null) {
                return cd9Var;
            }
            cd9 cd9VarJ = yd5.j();
            cd9VarJ.C(0);
            this.Z = cd9VarJ;
            return cd9VarJ;
        }
        if (!(o92Var instanceof bq8)) {
            k91.d();
            return null;
        }
        cd9 cd9VarJ2 = this.h0;
        if (cd9VarJ2 == null) {
            cd9VarJ2 = yd5.j();
            cd9VarJ2.C(1);
            this.h0 = cd9VarJ2;
        }
        Paint paint = (Paint) cd9VarJ2.Z;
        float strokeWidth = paint.getStrokeWidth();
        bq8 bq8Var = (bq8) o92Var;
        tj tjVar = bq8Var.e;
        float f = bq8Var.a;
        if (strokeWidth != f) {
            cd9VarJ2.B(f);
        }
        int iM = cd9VarJ2.m();
        int i = bq8Var.c;
        if (iM != i) {
            cd9VarJ2.z(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = bq8Var.b;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        int iN = cd9VarJ2.n();
        int i2 = bq8Var.d;
        if (iN != i2) {
            cd9VarJ2.A(i2);
        }
        if (!tt3.o0((tj) cd9VarJ2.j0, tjVar)) {
            cd9VarJ2.w(tjVar);
        }
        return cd9VarJ2;
    }

    @Override // defpackage.n92
    public final void p0(long j, float f, long j2, float f2, o92 o92Var, int i) {
        this.X.c.n(f, j2, d(this, j, o92Var, f2, i));
    }

    @Override // defpackage.n92
    public final void q0(nf0 nf0Var, long j, long j2, float f, o92 o92Var, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        this.X.c.g(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i3), j(nf0Var, o92Var, f, null, i, 1));
    }

    @Override // defpackage.n92
    public final void t0(lj3 lj3Var, long j, long j2, long j3, long j4, float f, s81 s81Var, int i) {
        this.X.c.a(lj3Var, j, j2, j3, j4, j(null, lp2.a, f, s81Var, 3, i));
    }

    @Override // defpackage.n92
    public final void w(sj sjVar, nf0 nf0Var, float f, o92 o92Var, int i) {
        this.X.c.b(sjVar, j(nf0Var, o92Var, f, null, i, 1));
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.X.a.w0();
    }

    @Override // defpackage.n92
    public final void z0(nf0 nf0Var, long j, long j2, long j3, float f, o92 o92Var) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.X.c.e(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), j(nf0Var, o92Var, f, null, 3, 1));
    }
}
