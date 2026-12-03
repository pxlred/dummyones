package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bt5 extends sg7 implements v13 {
    public rn6 Z;
    public yi8 h0;
    public vc7 i0;
    public jp9 j0;
    public float k0;
    public byte l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ im1 n0;
    public final /* synthetic */ um o0;
    public final /* synthetic */ boolean p0;
    public final /* synthetic */ z83 q0;
    public final /* synthetic */ um r0;
    public final /* synthetic */ long s0;
    public final /* synthetic */ lx8 t0;
    public final /* synthetic */ zq5 u0;
    public final /* synthetic */ zq5 v0;
    public final /* synthetic */ um w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt5(im1 im1Var, um umVar, boolean z, z83 z83Var, um umVar2, long j, lx8 lx8Var, zq5 zq5Var, zq5 zq5Var2, um umVar3, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = im1Var;
        this.o0 = umVar;
        this.p0 = z;
        this.q0 = z83Var;
        this.r0 = umVar2;
        this.s0 = j;
        this.t0 = lx8Var;
        this.u0 = zq5Var;
        this.v0 = zq5Var2;
        this.w0 = umVar3;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017 A[PHI: r0
      0x0017: PHI (r0v9 float) = (r0v4 float), (r0v10 float) binds: [B:13:0x0028, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(float f, boolean z, xc7 xc7Var, float f2, im1 im1Var, yc7 yc7Var, z83 z83Var, um umVar) {
        float fB;
        float f3 = xc7Var.X;
        if (z) {
            f3 = -f3;
        }
        float f4 = (f3 / f2) + f;
        if (f4 < 0.0f) {
            f4 *= 0.45f;
            fB = -0.28f;
            if (f4 < -0.28f) {
                f4 = fB;
            }
        } else if (f4 > 3.0f) {
            fB = wl1.b(f4, 3.0f, 0.45f, 3.0f);
            if (fB > 3.28f) {
                f4 = 3.28f;
            }
        }
        rr5.Y(im1Var, null, null, new da0(umVar, f4, null, (byte) 4), 3);
        int iB = v62.B(k75.m0(f4), 0, 3);
        if (iB != yc7Var.X) {
            yc7Var.X = iB;
            ((de6) z83Var).a(9);
        }
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((bt5) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        bt5 bt5Var = new bt5(this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, ek1Var);
        bt5Var.m0 = obj;
        return bt5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x025b  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objB;
        float f;
        rn6 rn6Var;
        vc7 vc7Var;
        yi8 yi8VarY;
        rn6 rn6Var2;
        zq5 zq5Var;
        dj9 dj9Var;
        Object objH;
        rn6 rn6Var3;
        float f2;
        jp9 jp9Var;
        Object next;
        int iB;
        bu8 bu8Var = (bu8) this.m0;
        byte b = this.l0;
        im1 im1Var = this.n0;
        zq5 zq5Var2 = this.v0;
        dj9 dj9Var2 = dj9.a;
        um umVar = this.o0;
        boolean z = this.p0;
        um umVar2 = this.r0;
        zq5 zq5Var3 = this.u0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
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
                f2 = this.k0;
                jp9Var = this.j0;
                x32.R(obj);
                dj9Var = dj9Var2;
                zq5Var = zq5Var3;
                List list = ot5.a;
                zq5Var2.setValue(Boolean.FALSE);
                iB = v62.B(k75.m0((((gp9.b(jp9Var.b()) * (!z ? -1.0f : 1.0f)) / f2) * 0.18f) + ((Number) umVar.e()).floatValue()), 0, 3);
                ek1 ek1Var2 = null;
                rr5.Y(im1Var, null, null, new o60(this.w0, ek1Var2, (byte) 23), 3);
                rr5.Y(im1Var, null, null, new o60(umVar2, ek1Var2, (byte) 24), 3);
                rr5.Y(im1Var, null, null, new at5(umVar, iB, ek1Var2, (byte) 0), 3);
                if (iB != ((zt5) zq5Var.getValue()).c.h()) {
                    ((de6) this.q0).a(0);
                    ((zt5) zq5Var.getValue()).e(iB);
                }
                return dj9Var;
            }
            f = this.k0;
            vc7 vc7Var2 = this.i0;
            yi8VarY = this.h0;
            rn6 rn6Var4 = this.Z;
            x32.R(obj);
            dj9Var = dj9Var2;
            rn6Var2 = rn6Var4;
            zq5Var = zq5Var3;
            objH = obj;
            vc7Var = vc7Var2;
            final float f3 = f;
            rn6Var3 = (rn6) objH;
            ek1 ek1Var3 = null;
            if (yi8VarY != null) {
                yi8VarY.j(null);
            }
            if (rn6Var3 != null) {
                rr5.Y(im1Var, null, null, new o60(umVar2, ek1Var3, (byte) 22), 3);
                Iterator it = bu8Var.i0.x0.a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (qn6.a(((rn6) next).a, rn6Var2.a)) {
                        break;
                    }
                }
                rn6 rn6Var5 = (rn6) next;
                if (!vc7Var.X && rn6Var5 != null && !rn6Var5.d) {
                    List list2 = ot5.a;
                    zt5 zt5Var = (zt5) zq5Var.getValue();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (rn6Var2.c >> 32));
                    if (z) {
                        fIntBitsToFloat = ((int) (bu8Var.i0.C0 >> 32)) - fIntBitsToFloat;
                    }
                    zt5Var.e(v62.B((int) (fIntBitsToFloat / f3), 0, 3));
                    return dj9Var;
                }
                return dj9Var;
            }
            List list3 = ot5.a;
            zq5Var2.setValue(Boolean.TRUE);
            final jp9 jp9Var2 = new jp9();
            final float fFloatValue = ((Number) umVar.e()).floatValue();
            final xc7 xc7Var = new xc7();
            xc7Var.X = Float.intBitsToFloat((int) (rn6Var3.c >> 32)) - Float.intBitsToFloat((int) (rn6Var2.c >> 32));
            final yc7 yc7Var = new yc7();
            yc7Var.X = ((zt5) zq5Var.getValue()).c.h();
            s(fFloatValue, this.p0, xc7Var, f3, this.n0, yc7Var, this.q0, this.o0);
            long j = rn6Var3.a;
            final im1 im1Var2 = this.n0;
            final um umVar3 = this.w0;
            final boolean z2 = this.p0;
            final z83 z83Var = this.q0;
            final um umVar4 = this.o0;
            h13 h13Var = new h13() { // from class: zs5
                @Override // defpackage.h13
                public final Object b(Object obj2) {
                    rn6 rn6Var6 = (rn6) obj2;
                    rn6Var6.a();
                    xc7 xc7Var2 = xc7Var;
                    xc7Var2.X = Float.intBitsToFloat((int) (s22.Y(rn6Var6, false) >> 32)) + xc7Var2.X;
                    long j2 = rn6Var6.b;
                    long j3 = rn6Var6.c;
                    jp9 jp9Var3 = jp9Var2;
                    jp9Var3.a(j2, j3);
                    um umVar5 = umVar3;
                    float f4 = f3;
                    g3 g3Var = new g3(umVar5, Math.abs(gp9.b(jp9Var3.b())), f4, null, (byte) 1);
                    im1 im1Var3 = im1Var2;
                    rr5.Y(im1Var3, null, null, g3Var, 3);
                    bt5.s(fFloatValue, z2, xc7Var2, f4, im1Var3, yc7Var, z83Var, umVar4);
                    return dj9.a;
                }
            };
            this.m0 = null;
            this.Z = null;
            this.h0 = null;
            this.i0 = null;
            this.j0 = jp9Var2;
            this.k0 = f3;
            this.l0 = (byte) 3;
            if (kz7.i0(bu8Var, j, h13Var, this) != jm1Var) {
                f2 = f3;
                jp9Var = jp9Var2;
                List list4 = ot5.a;
                zq5Var2.setValue(Boolean.FALSE);
                iB = v62.B(k75.m0((((gp9.b(jp9Var.b()) * (!z ? -1.0f : 1.0f)) / f2) * 0.18f) + ((Number) umVar.e()).floatValue()), 0, 3);
                ek1 ek1Var22 = null;
                rr5.Y(im1Var, null, null, new o60(this.w0, ek1Var22, (byte) 23), 3);
                rr5.Y(im1Var, null, null, new o60(umVar2, ek1Var22, (byte) 24), 3);
                rr5.Y(im1Var, null, null, new at5(umVar, iB, ek1Var22, (byte) 0), 3);
                if (iB != ((zt5) zq5Var.getValue()).c.h()) {
                }
                return dj9Var;
            }
            return jm1Var;
        }
        x32.R(obj);
        objB = obj;
        rn6 rn6Var6 = (rn6) objB;
        rr5.Y(im1Var, null, null, new o60(umVar2, ek1Var, (byte) 21), 3);
        f = ((int) (bu8Var.i0.C0 >> 32)) / 4.0f;
        vc7 vc7Var3 = new vc7();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (rn6Var6.c >> 32));
        if (z) {
            rn6Var = rn6Var6;
            fIntBitsToFloat2 = ((int) (bu8Var.i0.C0 >> 32)) - fIntBitsToFloat2;
        } else {
            rn6Var = rn6Var6;
        }
        if (v62.B((int) (fIntBitsToFloat2 / f), 0, 3) == 1) {
            vc7Var = vc7Var3;
            yi8VarY = rr5.Y(im1Var, null, null, new sz0(this.s0, vc7Var3, this.q0, this.t0, (ek1) null), 3);
            zq5Var = zq5Var3;
            rn6Var2 = rn6Var;
        } else {
            vc7Var = vc7Var3;
            yi8VarY = null;
            rn6Var2 = rn6Var;
            zq5Var = zq5Var3;
        }
        long j2 = rn6Var2.a;
        dj9Var = dj9Var2;
        o84 o84Var = new o84((byte) 17);
        this.m0 = bu8Var;
        this.Z = rn6Var2;
        this.h0 = yi8VarY;
        this.i0 = vc7Var;
        this.k0 = f;
        this.l0 = (byte) 2;
        objH = kz7.H(bu8Var, j2, o84Var, this);
        if (objH != jm1Var) {
            final float f32 = f;
            rn6Var3 = (rn6) objH;
            ek1 ek1Var32 = null;
            if (yi8VarY != null) {
            }
            if (rn6Var3 != null) {
            }
        }
        return jm1Var;
    }
}
