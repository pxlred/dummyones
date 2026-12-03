package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ai implements i46 {
    public final r02 a;
    public long b = 9205357640488583168L;
    public final kc2 c;
    public final e86 d;
    public final boolean e;
    public boolean f;
    public long g;
    public long h;
    public final c02 i;

    public ai(Context context, r02 r02Var, z46 z46Var) {
        this.a = r02Var;
        kc2 kc2Var = new kc2(k75.v0(-43234558140743680L), context);
        this.c = kc2Var;
        this.d = new e86(dj9.a, js5.Z);
        this.e = true;
        this.g = 0L;
        this.h = -1L;
        cu8 cu8VarA = xt8.a(new zh(this, (byte) 0));
        this.i = Build.VERSION.SDK_INT >= 31 ? new m53(cu8VarA, this, kc2Var) : new m53(cu8VarA, this, kc2Var, z46Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x024f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0144 A[PHI: r7
      0x0144: PHI (r7v11 float) = (r7v10 float), (r7v14 float) binds: [B:73:0x0177, B:62:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x020b  */
    @Override // defpackage.i46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(long j, int i, nn5 nn5Var) {
        long j2;
        float fIntBitsToFloat;
        int i2;
        float fJ;
        float fIntBitsToFloat2;
        long jFloatToRawIntBits;
        long jE;
        long j3;
        boolean z;
        boolean zM;
        boolean z2;
        int i3;
        boolean z3;
        er7 er7Var = nn5Var.Y;
        if (f68.c(this.g)) {
            return new dy5(er7Var.d(er7Var.k, j, er7Var.j)).a;
        }
        boolean z4 = this.f;
        kc2 kc2Var = this.c;
        if (!z4) {
            if (kc2.n((EdgeEffect) kc2Var.f)) {
                i(0L);
            }
            if (kc2.n((EdgeEffect) kc2Var.g)) {
                j(0L);
            }
            if (kc2.n((EdgeEffect) kc2Var.d)) {
                k(0L);
            }
            if (kc2.n((EdgeEffect) kc2Var.e)) {
                h(0L);
            }
            this.f = true;
        }
        int i4 = kj.a;
        float f = i == 2 ? 4.0f : 1.0f;
        long jG = dy5.g(j, f);
        int i5 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i5) != 0.0f) {
            if (!kc2.n((EdgeEffect) kc2Var.d) || Float.intBitsToFloat(i5) >= 0.0f) {
                j2 = 4294967295L;
                if (kc2.n((EdgeEffect) kc2Var.e) && Float.intBitsToFloat(i5) > 0.0f) {
                    float fH = h(jG);
                    if (!kc2.n((EdgeEffect) kc2Var.e)) {
                        kc2Var.i().finish();
                    }
                    fIntBitsToFloat = fH == Float.intBitsToFloat((int) (jG & 4294967295L)) ? Float.intBitsToFloat(i5) : fH / f;
                }
            } else {
                float fK = k(jG);
                j2 = 4294967295L;
                if (!kc2.n((EdgeEffect) kc2Var.d)) {
                    kc2Var.l().finish();
                }
                fIntBitsToFloat = fK == Float.intBitsToFloat((int) (jG & 4294967295L)) ? Float.intBitsToFloat(i5) : fK / f;
            }
            i2 = (int) (j >> 32);
            if (Float.intBitsToFloat(i2) != 0.0f) {
                if (kc2.n((EdgeEffect) kc2Var.f) && Float.intBitsToFloat(i2) < 0.0f) {
                    fJ = i(jG);
                    if (!kc2.n((EdgeEffect) kc2Var.f)) {
                        kc2Var.j().finish();
                    }
                    if (fJ == Float.intBitsToFloat((int) (jG >> 32))) {
                        fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                    }
                } else if (!kc2.n((EdgeEffect) kc2Var.g) || Float.intBitsToFloat(i2) <= 0.0f) {
                    fIntBitsToFloat2 = 0.0f;
                } else {
                    fJ = j(jG);
                    if (!kc2.n((EdgeEffect) kc2Var.g)) {
                        kc2Var.k().finish();
                    }
                    fIntBitsToFloat2 = fJ == Float.intBitsToFloat((int) (jG >> 32)) ? Float.intBitsToFloat(i2) : fJ / f;
                }
            }
            jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & j2);
            if (!dy5.c(jFloatToRawIntBits, 0L)) {
                g();
            }
            jE = dy5.e(j, jFloatToRawIntBits);
            long j4 = new dy5(er7Var.d(er7Var.k, jE, er7Var.j)).a;
            long jE2 = dy5.e(jE, j4);
            if ((Float.intBitsToFloat((int) (jE >> 32)) == 0.0f || Float.intBitsToFloat((int) (jE & j2)) != 0.0f) && ((Float.intBitsToFloat((int) (j4 >> 32)) != 0.0f || Float.intBitsToFloat((int) (j4 & j2)) != 0.0f) && (kc2.n((EdgeEffect) kc2Var.f) || kc2.n((EdgeEffect) kc2Var.d) || kc2.n((EdgeEffect) kc2Var.g) || kc2.n((EdgeEffect) kc2Var.e)))) {
                e();
            }
            if (i != 1) {
                int i6 = (int) (jE2 >> 32);
                if (Float.intBitsToFloat(i6) > 0.5f) {
                    i(jE2);
                } else {
                    if (Float.intBitsToFloat(i6) >= -0.5f) {
                        j3 = j4;
                        z2 = false;
                        i3 = (int) (jE2 & j2);
                        if (Float.intBitsToFloat(i3) <= 0.5f) {
                            k(jE2);
                        } else {
                            if (Float.intBitsToFloat(i3) >= -0.5f) {
                                z3 = false;
                                z = !z2 || z3;
                                if (!dy5.c(jE, 0L)) {
                                    if (!kc2.m((EdgeEffect) kc2Var.f) || Float.intBitsToFloat(i2) >= 0.0f) {
                                        zM = false;
                                    } else {
                                        EdgeEffect edgeEffectJ = kc2Var.j();
                                        float fIntBitsToFloat3 = Float.intBitsToFloat(i2);
                                        if (edgeEffectJ instanceof l53) {
                                            l53 l53Var = (l53) edgeEffectJ;
                                            float f2 = l53Var.b + fIntBitsToFloat3;
                                            l53Var.b = f2;
                                            if (Math.abs(f2) > l53Var.a) {
                                                l53Var.onRelease();
                                            }
                                        } else {
                                            edgeEffectJ.onRelease();
                                        }
                                        zM = kc2.m((EdgeEffect) kc2Var.f);
                                    }
                                    if (kc2.m((EdgeEffect) kc2Var.g) && Float.intBitsToFloat(i2) > 0.0f) {
                                        EdgeEffect edgeEffectK = kc2Var.k();
                                        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
                                        if (edgeEffectK instanceof l53) {
                                            l53 l53Var2 = (l53) edgeEffectK;
                                            float f3 = l53Var2.b + fIntBitsToFloat4;
                                            l53Var2.b = f3;
                                            if (Math.abs(f3) > l53Var2.a) {
                                                l53Var2.onRelease();
                                            }
                                        } else {
                                            edgeEffectK.onRelease();
                                        }
                                        zM = zM || kc2.m((EdgeEffect) kc2Var.g);
                                    }
                                    if (kc2.m((EdgeEffect) kc2Var.d) && Float.intBitsToFloat(i5) < 0.0f) {
                                        EdgeEffect edgeEffectL = kc2Var.l();
                                        float fIntBitsToFloat5 = Float.intBitsToFloat(i5);
                                        if (edgeEffectL instanceof l53) {
                                            l53 l53Var3 = (l53) edgeEffectL;
                                            float f4 = l53Var3.b + fIntBitsToFloat5;
                                            l53Var3.b = f4;
                                            if (Math.abs(f4) > l53Var3.a) {
                                                l53Var3.onRelease();
                                            }
                                        } else {
                                            edgeEffectL.onRelease();
                                        }
                                        zM = zM || kc2.m((EdgeEffect) kc2Var.d);
                                    }
                                    if (kc2.m((EdgeEffect) kc2Var.e) && Float.intBitsToFloat(i5) > 0.0f) {
                                        EdgeEffect edgeEffectI = kc2Var.i();
                                        float fIntBitsToFloat6 = Float.intBitsToFloat(i5);
                                        if (edgeEffectI instanceof l53) {
                                            l53 l53Var4 = (l53) edgeEffectI;
                                            float f5 = l53Var4.b + fIntBitsToFloat6;
                                            l53Var4.b = f5;
                                            if (Math.abs(f5) > l53Var4.a) {
                                                l53Var4.onRelease();
                                            }
                                        } else {
                                            edgeEffectI.onRelease();
                                        }
                                        zM = zM || kc2.m((EdgeEffect) kc2Var.e);
                                    }
                                    z = zM || z;
                                }
                                if (z) {
                                    g();
                                }
                                return dy5.f(jFloatToRawIntBits, j3);
                            }
                            h(jE2);
                        }
                        z3 = true;
                        if (z2) {
                        }
                        if (!dy5.c(jE, 0L)) {
                        }
                        if (z) {
                        }
                        return dy5.f(jFloatToRawIntBits, j3);
                    }
                    j(jE2);
                }
                j3 = j4;
                z2 = true;
                i3 = (int) (jE2 & j2);
                if (Float.intBitsToFloat(i3) <= 0.5f) {
                }
                z3 = true;
                if (z2) {
                }
                if (!dy5.c(jE, 0L)) {
                }
                if (z) {
                }
                return dy5.f(jFloatToRawIntBits, j3);
            }
            j3 = j4;
            if (!dy5.c(jE, 0L)) {
            }
            if (z) {
            }
            return dy5.f(jFloatToRawIntBits, j3);
        }
        j2 = 4294967295L;
        fIntBitsToFloat = 0.0f;
        i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) != 0.0f) {
        }
        jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & j2);
        if (!dy5.c(jFloatToRawIntBits, 0L)) {
        }
        jE = dy5.e(j, jFloatToRawIntBits);
        long j42 = new dy5(er7Var.d(er7Var.k, jE, er7Var.j)).a;
        long jE22 = dy5.e(jE, j42);
        if (Float.intBitsToFloat((int) (jE >> 32)) == 0.0f) {
            e();
        } else {
            e();
        }
        if (i != 1) {
        }
        if (!dy5.c(jE, 0L)) {
        }
        if (z) {
        }
        return dy5.f(jFloatToRawIntBits, j3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x013f, code lost:
    
        if (r4 == r6) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // defpackage.i46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, dr7 dr7Var, fk1 fk1Var) {
        xh xhVar;
        long jD;
        if (fk1Var instanceof xh) {
            xhVar = (xh) fk1Var;
            int i = xhVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xhVar.k0 = i - Integer.MIN_VALUE;
            } else {
                xhVar = new xh(this, fk1Var);
            }
        }
        Object objQ = xhVar.i0;
        int i2 = xhVar.k0;
        dj9 dj9Var = dj9.a;
        kc2 kc2Var = this.c;
        if (i2 == 0) {
            x32.R(objQ);
            boolean zC = f68.c(this.g);
            jm1 jm1Var = jm1.X;
            if (zC) {
                xhVar.k0 = 1;
                dr7Var.getClass();
                dr7 dr7Var2 = new dr7(dr7Var.l0, xhVar);
                dr7Var2.k0 = j;
                if (dr7Var2.q(dj9Var) != jm1Var) {
                    return dj9Var;
                }
            } else {
                boolean zN = kc2.n((EdgeEffect) kc2Var.f);
                r02 r02Var = this.a;
                long jA = yr8.a((!zN || gp9.b(j) >= 0.0f) ? (!kc2.n((EdgeEffect) kc2Var.g) || gp9.b(j) <= 0.0f) ? 0.0f : -a52.m(kc2Var.k(), -gp9.b(j), Float.intBitsToFloat((int) (this.g >> 32)), r02Var) : a52.m(kc2Var.j(), gp9.b(j), Float.intBitsToFloat((int) (this.g >> 32)), r02Var), (!kc2.n((EdgeEffect) kc2Var.d) || gp9.c(j) >= 0.0f) ? (!kc2.n((EdgeEffect) kc2Var.e) || gp9.c(j) <= 0.0f) ? 0.0f : -a52.m(kc2Var.i(), -gp9.c(j), Float.intBitsToFloat((int) (this.g & 4294967295L)), r02Var) : a52.m(kc2Var.l(), gp9.c(j), Float.intBitsToFloat((int) (this.g & 4294967295L)), r02Var));
                if (jA != 0) {
                    g();
                }
                jD = gp9.d(j, jA);
                xhVar.h0 = jD;
                xhVar.k0 = 2;
                dr7Var.getClass();
                dr7 dr7Var3 = new dr7(dr7Var.l0, xhVar);
                dr7Var3.k0 = jD;
                objQ = dr7Var3.q(dj9Var);
            }
            return jm1Var;
        }
        if (i2 == 1) {
            x32.R(objQ);
            return dj9Var;
        }
        if (i2 != 2) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jD = xhVar.h0;
        x32.R(objQ);
        long jD2 = gp9.d(jD, ((gp9) objQ).a);
        this.f = false;
        if (gp9.b(jD2) > 0.0f) {
            EdgeEffect edgeEffectJ = kc2Var.j();
            int iM0 = k75.m0(gp9.b(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectJ.isFinished()) {
                edgeEffectJ.onAbsorb(iM0);
            }
        } else if (gp9.b(jD2) < 0.0f) {
            EdgeEffect edgeEffectK = kc2Var.k();
            int i3 = -k75.m0(gp9.b(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectK.isFinished()) {
                edgeEffectK.onAbsorb(i3);
            }
        }
        if (gp9.c(jD2) > 0.0f) {
            EdgeEffect edgeEffectL = kc2Var.l();
            int iM02 = k75.m0(gp9.c(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectL.isFinished()) {
                edgeEffectL.onAbsorb(iM02);
            }
        } else if (gp9.c(jD2) < 0.0f) {
            EdgeEffect edgeEffectI = kc2Var.i();
            int i4 = -k75.m0(gp9.c(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectI.isFinished()) {
                edgeEffectI.onAbsorb(i4);
            }
        }
        e();
        return dj9Var;
    }

    @Override // defpackage.i46
    public final b02 c() {
        return this.i;
    }

    @Override // defpackage.i46
    public final boolean d() {
        kc2 kc2Var = this.c;
        EdgeEffect edgeEffect = (EdgeEffect) kc2Var.d;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? eh.f(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = (EdgeEffect) kc2Var.e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? eh.f(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = (EdgeEffect) kc2Var.f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? eh.f(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = (EdgeEffect) kc2Var.g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? eh.f(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    public final void e() {
        boolean z;
        kc2 kc2Var = this.c;
        EdgeEffect edgeEffect = (EdgeEffect) kc2Var.d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = (EdgeEffect) kc2Var.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = (EdgeEffect) kc2Var.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = (EdgeEffect) kc2Var.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            g();
        }
    }

    public final long f() {
        long jV = this.b;
        if ((9223372034707292159L & jV) == 9205357640488583168L) {
            jV = w02.V(this.g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jV >> 32)) / Float.intBitsToFloat((int) (this.g >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jV & 4294967295L)) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final void g() {
        if (this.e) {
            this.d.setValue(dj9.a);
        }
    }

    public final float h(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (f() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectI = this.c.i();
        float fH = -fIntBitsToFloat2;
        float f = 1.0f - fIntBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fH = eh.h(edgeEffectI, fH, f);
        } else {
            edgeEffectI.onPull(fH, f);
        }
        return (i2 >= 31 ? eh.f(edgeEffectI) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (4294967295L & this.g)) * (-fH) : Float.intBitsToFloat(i);
    }

    public final float i(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (f() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectJ = this.c.j();
        float f = 1.0f - fIntBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fIntBitsToFloat2 = eh.h(edgeEffectJ, fIntBitsToFloat2, f);
        } else {
            edgeEffectJ.onPull(fIntBitsToFloat2, f);
        }
        return (i2 >= 31 ? eh.f(edgeEffectJ) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * fIntBitsToFloat2 : Float.intBitsToFloat(i);
    }

    public final float j(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (f() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectK = this.c.k();
        float fH = -fIntBitsToFloat2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fH = eh.h(edgeEffectK, fH, fIntBitsToFloat);
        } else {
            edgeEffectK.onPull(fH, fIntBitsToFloat);
        }
        return (i2 >= 31 ? eh.f(edgeEffectK) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * (-fH) : Float.intBitsToFloat(i);
    }

    public final float k(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (f() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectL = this.c.l();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fIntBitsToFloat2 = eh.h(edgeEffectL, fIntBitsToFloat2, fIntBitsToFloat);
        } else {
            edgeEffectL.onPull(fIntBitsToFloat2, fIntBitsToFloat);
        }
        return (i2 >= 31 ? eh.f(edgeEffectL) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g & 4294967295L)) * fIntBitsToFloat2 : Float.intBitsToFloat(i);
    }

    public final void l(long j) {
        boolean zA = f68.a(this.g, 0L);
        boolean zA2 = f68.a(j, this.g);
        this.g = j;
        if (!zA2) {
            long jM0 = (k75.m0(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (k75.m0(Float.intBitsToFloat((int) (j >> 32))) << 32);
            kc2 kc2Var = this.c;
            kc2Var.b = jM0;
            EdgeEffect edgeEffect = (EdgeEffect) kc2Var.d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jM0 >> 32), (int) (jM0 & 4294967295L));
            }
            EdgeEffect edgeEffect2 = (EdgeEffect) kc2Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jM0 >> 32), (int) (jM0 & 4294967295L));
            }
            EdgeEffect edgeEffect3 = (EdgeEffect) kc2Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jM0 & 4294967295L), (int) (jM0 >> 32));
            }
            EdgeEffect edgeEffect4 = (EdgeEffect) kc2Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jM0 & 4294967295L), (int) (jM0 >> 32));
            }
            EdgeEffect edgeEffect5 = (EdgeEffect) kc2Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jM0 >> 32), (int) (jM0 & 4294967295L));
            }
            EdgeEffect edgeEffect6 = (EdgeEffect) kc2Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jM0 >> 32), (int) (jM0 & 4294967295L));
            }
            EdgeEffect edgeEffect7 = (EdgeEffect) kc2Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jM0 & 4294967295L), (int) (jM0 >> 32));
            }
            EdgeEffect edgeEffect8 = (EdgeEffect) kc2Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & jM0), (int) (jM0 >> 32));
            }
        }
        if (zA || zA2) {
            return;
        }
        e();
    }
}
