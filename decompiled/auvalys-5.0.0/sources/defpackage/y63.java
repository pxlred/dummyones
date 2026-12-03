package defpackage;

import android.view.ViewParent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y63 implements o46 {
    public v63 X;
    public final t63 Y;
    public final rg Z;
    public v13 h0;
    public f13 i0;
    public boolean k0;
    public float[] m0;
    public boolean n0;
    public int r0;
    public m52 t0;
    public boolean u0;
    public boolean v0;
    public boolean x0;
    public long j0 = 9223372034707292159L;
    public final float[] l0 = l75.a();
    public r02 o0 = w02.g();
    public y64 p0 = y64.X;
    public final lt0 q0 = new lt0();
    public long s0 = ut8.a(0.5f, 0.5f);
    public boolean w0 = true;
    public final x41 y0 = new x41((Object) this, (byte) 22);

    public y63(v63 v63Var, t63 t63Var, rg rgVar, v13 v13Var, f13 f13Var) {
        this.X = v63Var;
        this.Y = t63Var;
        this.Z = rgVar;
        this.h0 = v13Var;
        this.i0 = f13Var;
    }

    public final float[] a() {
        float[] fArrA = this.m0;
        if (fArrA == null) {
            fArrA = l75.a();
            this.m0 = fArrA;
        }
        if (this.v0) {
            this.v0 = false;
            float[] fArrB = b();
            if (this.w0) {
                return fArrB;
            }
            if (!m52.D(fArrB, fArrA)) {
                fArrA[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrA[0])) {
            return null;
        }
        return fArrA;
    }

    public final float[] b() {
        boolean z = this.u0;
        float[] fArr = this.l0;
        if (z) {
            v63 v63Var = this.X;
            long jV = v63Var.z;
            x63 x63Var = v63Var.a;
            if ((9223372034707292159L & jV) == 9205357640488583168L) {
                jV = w02.V(y32.e0(this.j0));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jV >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jV & 4294967295L));
            float fO = x63Var.O();
            float fK = x63Var.K();
            float fP = x63Var.P();
            float fE = x63Var.E();
            float fG = x63Var.G();
            float fX = x63Var.x();
            float fT = x63Var.T();
            double d = fP * 0.017453292519943295d;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float f = -fSin;
            float f2 = (fK * fCos) - (0.0f * fSin);
            float f3 = (0.0f * fCos) + (fK * fSin);
            double d2 = fE * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d2);
            float fCos2 = (float) Math.cos(d2);
            float f4 = -fSin2;
            float f5 = fSin * fSin2;
            float f6 = fSin * fCos2;
            float f7 = fCos * fSin2;
            float f8 = fCos * fCos2;
            float f9 = (f3 * fSin2) + (fO * fCos2);
            float f10 = (f3 * fCos2) + ((-fO) * fSin2);
            double d3 = fG * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d3);
            float fCos3 = (float) Math.cos(d3);
            float f11 = -fSin3;
            float f12 = (fCos3 * f5) + (f11 * fCos2);
            float f13 = ((f5 * fSin3) + (fCos2 * fCos3)) * fX;
            float f14 = fSin3 * fCos * fX;
            float f15 = ((fSin3 * f6) + (fCos3 * f4)) * fX;
            float f16 = f12 * fT;
            float f17 = fCos * fCos3 * fT;
            float f18 = ((fCos3 * f6) + (f11 * f4)) * fT;
            float f19 = f7 * 1.0f;
            float f20 = f * 1.0f;
            float f21 = f8 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f13;
                fArr[1] = f14;
                fArr[2] = f15;
                fArr[3] = 0.0f;
                fArr[4] = f16;
                fArr[5] = f17;
                fArr[6] = f18;
                fArr[7] = 0.0f;
                fArr[8] = f19;
                fArr[9] = f20;
                fArr[10] = f21;
                fArr[11] = 0.0f;
                float f22 = -fIntBitsToFloat;
                fArr[12] = ((f13 * f22) - (fIntBitsToFloat2 * f16)) + f9 + fIntBitsToFloat;
                fArr[13] = ((f14 * f22) - (fIntBitsToFloat2 * f17)) + f2 + fIntBitsToFloat2;
                fArr[14] = ((f22 * f15) - (fIntBitsToFloat2 * f18)) + f10;
                fArr[15] = 1.0f;
            }
            this.u0 = false;
            this.w0 = i52.H(fArr);
        }
        return fArr;
    }

    public final void c() {
        if (this.n0 || this.k0) {
            return;
        }
        this.Z.invalidate();
        f(true);
    }

    public final void d(long j) {
        boolean zL = rg.l();
        rg rgVar = this.Z;
        if (zL) {
            rgVar.L(-4.0f);
        }
        v63 v63Var = this.X;
        if (!ms3.b(v63Var.t, j)) {
            v63Var.t = j;
            v63Var.a.N(v63Var.u, (int) (j >> 32), (int) (j & 4294967295L));
        }
        ViewParent parent = rgVar.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(rgVar, rgVar);
        }
    }

    public final void e(long j) {
        if (us3.a(j, this.j0)) {
            return;
        }
        if (rg.l()) {
            this.Z.L(-4.0f);
        }
        this.j0 = j;
        c();
    }

    public final void f(boolean z) {
        if (z != this.n0) {
            this.n0 = z;
            rg rgVar = this.Z;
            lq5 lq5Var = rgVar.I0;
            boolean z2 = rgVar.K0;
            if (!z) {
                if (z2) {
                    return;
                }
                lq5Var.k(this);
                lq5 lq5Var2 = rgVar.J0;
                if (lq5Var2 != null) {
                    lq5Var2.k(this);
                    return;
                }
                return;
            }
            if (!z2) {
                lq5Var.a(this);
                return;
            }
            lq5 lq5Var3 = rgVar.J0;
            if (lq5Var3 == null) {
                lq5Var3 = new lq5();
                rgVar.J0 = lq5Var3;
            }
            lq5Var3.a(this);
        }
    }

    public final void g() {
        rg.l();
        if (this.n0) {
            if (!qd9.a(this.s0, ut8.a(0.5f, 0.5f)) && !us3.a(this.X.u, this.j0)) {
                v63 v63Var = this.X;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.s0 >> 32)) * ((int) (this.j0 >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.s0 & 4294967295L)) * ((int) (this.j0 & 4294967295L));
                long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                if (!dy5.c(v63Var.z, jFloatToRawIntBits)) {
                    v63Var.z = jFloatToRawIntBits;
                    v63Var.a.H(jFloatToRawIntBits);
                }
            }
            this.X.e(this.o0, this.p0, this.j0, this.y0);
            f(false);
        }
    }
}
