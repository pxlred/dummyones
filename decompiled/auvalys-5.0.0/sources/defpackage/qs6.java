package defpackage;

import android.graphics.Paint;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qs6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ it6 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs6(it6 it6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = it6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((qs6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        it6 it6Var = this.k0;
        switch (b) {
            case 0:
                return new qs6(it6Var, ek1Var, (byte) 0);
            case 1:
                return new qs6(it6Var, ek1Var, (byte) 1);
            case 2:
                return new qs6(it6Var, ek1Var, (byte) 2);
            case 3:
                return new qs6(it6Var, ek1Var, (byte) 3);
            case 4:
                return new qs6(it6Var, ek1Var, (byte) 4);
            default:
                return new qs6(it6Var, ek1Var, (byte) 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x0241 -> B:127:0x0244). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Float fR;
        it6 it6Var;
        int i;
        h13 jr2Var;
        Object objO;
        Object objO2;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    it6 it6Var2 = this.k0;
                    this.j0 = true;
                    if (it6Var2.l0(this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 1:
                it6 it6Var3 = this.k0;
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(120L, this) == jm1Var2) {
                    }
                    fR = it6Var3.r();
                    if (fR != null) {
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    fR = it6Var3.r();
                    if (fR != null) {
                        float fFloatValue = fR.floatValue();
                        if (0.2f <= fFloatValue && fFloatValue <= 0.88f) {
                            float fB = wl1.b(0.9f, fFloatValue, 0.045f, fFloatValue);
                            if (fB > 0.89f) {
                                fB = 0.89f;
                            }
                            it6Var3.a0(new Float(fB));
                        }
                        this.j0 = true;
                        if (s38.z0(120L, this) == jm1Var2) {
                            return jm1Var2;
                        }
                        fR = it6Var3.r();
                        if (fR != null) {
                            return dj9.a;
                        }
                    }
                }
                break;
            case 2:
                dj9 dj9Var = dj9.a;
                it6 it6Var4 = this.k0;
                jm1 jm1Var3 = jm1.X;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(800L, this) == jm1Var3) {
                        return jm1Var3;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                if (it6Var4.q()) {
                    fp6 fp6VarS = it6Var4.s();
                    float f = ((Boolean) it6Var4.t.getValue()).booleanValue() ? 540.0f : 720.0f;
                    or6 or6Var = fp6VarS.a;
                    j80 j80Var = fp6VarS.f;
                    float fMin = Math.min(1.0f, f / Math.max((int) or6Var.X, (int) or6Var.Y));
                    int iMax = Math.max(2, (int) (or6Var.X * fMin));
                    int iMax2 = Math.max(2, (int) (or6Var.Y * fMin));
                    cs6 cs6Var = fp6VarS.n;
                    ls9 ls9VarV = it6Var4.v();
                    np7 np7Var = (cs6Var == null || ls9VarV == null) ? (cs6Var == null || j80Var != j80.Y) ? np7.Y : np7.h0 : j80Var == j80.Y ? np7.Z : np7.Y;
                    if (cs6Var == null || ls9VarV == null) {
                        it6Var = it6Var4;
                        i = iMax2;
                        jr2Var = null;
                    } else {
                        long jW = it6Var4.w() * 1000;
                        List list = cp6.a;
                        it6Var = it6Var4;
                        i = iMax2;
                        long jMin = Math.min(400L, Math.max(0L, cs6Var.f));
                        Integer numValueOf = Integer.valueOf(ls9VarV.i0.d);
                        if (jMin <= 0 || ls9VarV.Y.e != jMin) {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                        ad7 ad7Var = new ad7();
                        ad7 ad7Var2 = new ad7();
                        ad7 ad7Var3 = new ad7();
                        ad7Var3.X = new byte[65536];
                        js9 js9Var = new js9(ls9VarV, jW, ad7Var, jMin, iIntValue, ad7Var2, new Paint(2), ad7Var3);
                        iy2 iy2Var = new iy2(fp6VarS, iMax / or6Var.X);
                        iy2 iy2Var2 = (iy2Var.b == null || iy2Var.c <= 0 || iy2Var.d <= 0) ? null : iy2Var;
                        jr2Var = iy2Var2 == null ? js9Var : new jr2(js9Var, iy2Var2, (byte) 5);
                    }
                    it6 it6Var5 = it6Var;
                    an5 an5Var = it6Var5.W;
                    zm5 zm5Var = new zm5(fp6VarS, it6Var5.L(), iMax, i, ((Boolean) it6Var5.t.getValue()).booleanValue(), np7Var, it6Var5.w() * 1000, jr2Var);
                    synchronized (an5Var.c) {
                        if (zm5Var != an5Var.e) {
                            an5Var.e = zm5Var;
                            an5Var.c.notifyAll();
                        }
                    }
                }
                return dj9Var;
            case 3:
                it6 it6Var6 = this.k0;
                jm1 jm1Var4 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    this.j0 = true;
                    objO = it6Var6.O(this);
                    if (objO == jm1Var4) {
                        return jm1Var4;
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objO = obj;
                }
                if (((Boolean) objO).booleanValue()) {
                    it6Var6.u0();
                } else if (it6Var6.d0 != null || it6Var6.r() != null) {
                    it6Var6.m0();
                    it6Var6.m();
                    it6Var6.k();
                    it6Var6.R();
                }
                return dj9.a;
            case 4:
                it6 it6Var7 = this.k0;
                jm1 jm1Var5 = jm1.X;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    objO2 = it6Var7.O(this);
                    if (objO2 == jm1Var5) {
                        return jm1Var5;
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objO2 = obj;
                }
                if (((Boolean) objO2).booleanValue()) {
                    it6Var7.u0();
                } else if (it6Var7.d0 != null || it6Var7.r() != null) {
                    it6Var7.m0();
                    it6Var7.m();
                    it6Var7.k();
                    it6Var7.R();
                }
                return dj9.a;
            default:
                jm1 jm1Var6 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    it6 it6Var8 = this.k0;
                    List list2 = it6Var8.s().b;
                    this.j0 = true;
                    if (it6Var8.D(list2, this) == jm1Var6) {
                        return jm1Var6;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
        }
    }
}
