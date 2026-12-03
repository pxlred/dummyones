package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dt7 extends sg7 implements v13 {
    public rn6 Z;
    public vc7 h0;
    public float i0;
    public float j0;
    public float k0;
    public byte l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ float n0;
    public final /* synthetic */ boolean o0;
    public final /* synthetic */ a86 p0;
    public final /* synthetic */ zq5 q0;
    public final /* synthetic */ boolean r0;
    public final /* synthetic */ zq5 s0;
    public final /* synthetic */ j78 t0;
    public final /* synthetic */ im1 u0;
    public final /* synthetic */ boolean v0;
    public final /* synthetic */ um w0;
    public final /* synthetic */ um x0;
    public final /* synthetic */ zq5 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt7(float f, boolean z, a86 a86Var, zq5 zq5Var, boolean z2, zq5 zq5Var2, j78 j78Var, im1 im1Var, boolean z3, um umVar, um umVar2, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = f;
        this.o0 = z;
        this.p0 = a86Var;
        this.q0 = zq5Var;
        this.r0 = z2;
        this.s0 = zq5Var2;
        this.t0 = j78Var;
        this.u0 = im1Var;
        this.v0 = z3;
        this.w0 = umVar;
        this.x0 = umVar2;
        this.y0 = zq5Var3;
    }

    public static final float s(float f, float f2, boolean z, float f3) {
        float fA = um2.a(f3, f, f2, 0.0f, 1.0f);
        return z ? 1.0f - fA : fA;
    }

    public static final void t(boolean z, float f, boolean z2, xc7 xc7Var, float f2, a86 a86Var, float f3, zq5 zq5Var, float f4) {
        float fS;
        if (z) {
            float f5 = xc7Var.X;
            if (z2) {
                f5 = -f5;
            }
            fS = v62.A((f5 / f2) + f, 0.0f, 1.0f);
        } else {
            fS = s(f3, f2, z2, f4);
        }
        a86Var.i(fS);
        ((h13) zq5Var.getValue()).b(Float.valueOf(fS));
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((dt7) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        dt7 dt7Var = new dt7(this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, ek1Var);
        dt7Var.m0 = obj;
        return dt7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0199, code lost:
    
        if (r0 == r8) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x024d A[SYNTHETIC] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        char c;
        Object objB;
        rn6 rn6Var;
        float fD0;
        zq5 zq5Var;
        float f;
        dj9 dj9Var;
        zq5 zq5Var2;
        Object objJ;
        char c2;
        float f2;
        vc7 vc7Var;
        float f3;
        rn6 rn6Var2;
        Iterator it;
        zq5 zq5Var3;
        Object next;
        boolean z;
        a86 a86Var;
        Object obj2;
        long j;
        final boolean z2;
        final boolean z3;
        final a86 a86Var2;
        final float f4;
        final zq5 zq5Var4;
        Object objX;
        float fH;
        bu8 bu8Var = (bu8) this.m0;
        byte b = this.l0;
        dj9 dj9Var2 = dj9.a;
        boolean z4 = this.r0;
        zq5 zq5Var5 = this.y0;
        boolean z5 = this.o0;
        zq5 zq5Var6 = this.s0;
        a86 a86Var3 = this.p0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            c = ' ';
            x32.R(obj);
            this.m0 = bu8Var;
            this.l0 = (byte) 1;
            objB = ly8.b(bu8Var, this, 2);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                try {
                    x32.R(obj);
                    objX = obj;
                    dj9Var = dj9Var2;
                    zq5Var2 = zq5Var5;
                    f = 0.0f;
                    zq5Var = zq5Var6;
                    a86Var = a86Var3;
                    obj2 = null;
                    ((Boolean) objX).getClass();
                    float fH2 = a86Var.h();
                    a86Var.i(-1.0f);
                    w02.m(this.t0, this.u0, this.v0, this.w0, this.x0, false);
                    ((h13) zq5Var.getValue()).b(obj2);
                    if (fH2 >= f) {
                        ((h13) zq5Var2.getValue()).b(new Float(fH2));
                    }
                    return dj9Var;
                } catch (Throwable th) {
                    th = th;
                    zq5Var2 = zq5Var5;
                    f = 0.0f;
                    zq5Var = zq5Var6;
                    a86Var = a86Var3;
                    obj2 = null;
                    fH = a86Var.h();
                    a86Var.i(-1.0f);
                    w02.m(this.t0, this.u0, this.v0, this.w0, this.x0, false);
                    ((h13) zq5Var.getValue()).b(obj2);
                    if (fH >= f) {
                        ((h13) zq5Var2.getValue()).b(new Float(fH));
                    }
                    throw th;
                }
            }
            float f5 = this.k0;
            float f6 = this.j0;
            fD0 = this.i0;
            vc7 vc7Var2 = this.h0;
            rn6Var = this.Z;
            x32.R(obj);
            f3 = f5;
            vc7Var = vc7Var2;
            dj9Var = dj9Var2;
            zq5Var2 = zq5Var5;
            f = 0.0f;
            zq5Var = zq5Var6;
            c2 = ' ';
            f2 = f6;
            objJ = obj;
            final float f7 = fD0;
            rn6Var2 = (rn6) objJ;
            if (rn6Var2 != null) {
                long j2 = rn6Var2.c;
                if (!vc7Var.X) {
                    final float f8 = f3;
                    final xc7 xc7Var = new xc7();
                    int i = (int) (j2 >> c2);
                    xc7Var.X = Float.intBitsToFloat(i) - Float.intBitsToFloat((int) (rn6Var.c >> c2));
                    a86Var = a86Var3;
                    obj2 = null;
                    t(this.o0, f8, this.r0, xc7Var, f2, this.p0, f7, zq5Var, Float.intBitsToFloat(i));
                    try {
                        j = rn6Var2.a;
                        z2 = this.o0;
                        z3 = this.r0;
                        a86Var2 = this.p0;
                        f4 = f2;
                        zq5Var4 = zq5Var;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        h13 h13Var = new h13() { // from class: ct7
                            @Override // defpackage.h13
                            public final Object b(Object obj3) {
                                rn6 rn6Var3 = (rn6) obj3;
                                xc7 xc7Var2 = xc7Var;
                                xc7Var2.X = Float.intBitsToFloat((int) (s22.Y(rn6Var3, false) >> 32)) + xc7Var2.X;
                                dt7.t(z2, f8, z3, xc7Var2, f4, a86Var2, f7, zq5Var4, Float.intBitsToFloat((int) (rn6Var3.c >> 32)));
                                rn6Var3.a();
                                return dj9.a;
                            }
                        };
                        zq5Var = zq5Var4;
                        this.m0 = null;
                        this.Z = null;
                        this.h0 = null;
                        this.i0 = f7;
                        this.j0 = f4;
                        this.k0 = f8;
                        this.l0 = (byte) 3;
                        objX = kz7.X(bu8Var, j, h13Var, this);
                    } catch (Throwable th3) {
                        th = th3;
                        zq5Var = zq5Var4;
                        fH = a86Var.h();
                        a86Var.i(-1.0f);
                        w02.m(this.t0, this.u0, this.v0, this.w0, this.x0, false);
                        ((h13) zq5Var.getValue()).b(obj2);
                        if (fH >= f) {
                        }
                        throw th;
                    }
                }
            }
            float f9 = f3;
            float f10 = f2;
            char c3 = c2;
            w02.m(this.t0, this.u0, this.v0, this.w0, this.x0, false);
            it = bu8Var.i0.x0.a.iterator();
            while (true) {
                if (it.hasNext()) {
                    zq5Var3 = zq5Var2;
                    next = null;
                    break;
                }
                next = it.next();
                zq5Var3 = zq5Var2;
                if (qn6.a(((rn6) next).a, rn6Var.a)) {
                    break;
                }
                zq5Var2 = zq5Var3;
            }
            rn6 rn6Var3 = (rn6) next;
            z = (rn6Var2 == null || rn6Var3 == null || rn6Var3.d) ? false : true;
            float fS = !z5 ? s(f7, f10, z4, Float.intBitsToFloat((int) (rn6Var.c >> c3))) : f9;
            a86Var3.i(-1.0f);
            if (z) {
                ((h13) zq5Var.getValue()).b(null);
                return dj9Var;
            }
            ((h13) zq5Var.getValue()).b(null);
            ((h13) zq5Var3.getValue()).b(new Float(fS));
            return dj9Var;
        }
        c = ' ';
        x32.R(obj);
        objB = obj;
        rn6Var = (rn6) objB;
        fD0 = bu8Var.D0(this.n0);
        zq5Var = zq5Var6;
        float f11 = ((int) (bu8Var.i0.C0 >> c)) - (2.0f * fD0);
        if (f11 < 1.0f) {
            f11 = 1.0f;
        }
        float fA = z5 ? v62.A(((Number) ((f13) this.q0.getValue()).a()).floatValue(), 0.0f, 1.0f) : s(fD0, f11, z4, Float.intBitsToFloat((int) (rn6Var.c >> c)));
        if (z5) {
            f = 0.0f;
        } else {
            a86Var3.i(fA);
            f = 0.0f;
            ((h13) zq5Var.getValue()).b(new Float(fA));
        }
        dj9Var = dj9Var2;
        w02.m(this.t0, this.u0, this.v0, this.w0, this.x0, true);
        vc7 vc7Var3 = new vc7();
        zq5Var2 = zq5Var5;
        long j3 = rn6Var.a;
        gk5 gk5Var = new gk5(vc7Var3, (byte) 12);
        this.m0 = bu8Var;
        this.Z = rn6Var;
        this.h0 = vc7Var3;
        this.i0 = fD0;
        this.j0 = f11;
        this.k0 = fA;
        this.l0 = (byte) 2;
        objJ = kz7.J(bu8Var, j3, gk5Var, this);
        if (objJ != jm1Var) {
            c2 = c;
            f2 = f11;
            vc7Var = vc7Var3;
            f3 = fA;
            final float f72 = fD0;
            rn6Var2 = (rn6) objJ;
            if (rn6Var2 != null) {
            }
            float f92 = f3;
            float f102 = f2;
            char c32 = c2;
            w02.m(this.t0, this.u0, this.v0, this.w0, this.x0, false);
            it = bu8Var.i0.x0.a.iterator();
            while (true) {
                if (it.hasNext()) {
                }
                zq5Var2 = zq5Var3;
            }
            rn6 rn6Var32 = (rn6) next;
            if (rn6Var2 == null) {
            }
            if (!z5) {
            }
            a86Var3.i(-1.0f);
            if (z) {
            }
        }
        return jm1Var;
    }
}
