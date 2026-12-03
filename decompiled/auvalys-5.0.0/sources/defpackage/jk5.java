package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jk5 extends sg7 implements v13 {
    public final /* synthetic */ zq5 A0;
    public final /* synthetic */ zq5 B0;
    public final /* synthetic */ um C0;
    public rn6 Z;
    public gv6 h0;
    public jp9 i0;
    public yc7 j0;
    public xc7 k0;
    public zc7 l0;
    public xc7 m0;
    public int n0;
    public boolean o0;
    public long p0;
    public byte q0;
    public /* synthetic */ Object r0;
    public final /* synthetic */ aq5 s0;
    public final /* synthetic */ im1 t0;
    public final /* synthetic */ boolean u0;
    public final /* synthetic */ th6 v0;
    public final /* synthetic */ um w0;
    public final /* synthetic */ zq5 x0;
    public final /* synthetic */ zq5 y0;
    public final /* synthetic */ zq5 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk5(aq5 aq5Var, im1 im1Var, boolean z, th6 th6Var, um umVar, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4, zq5 zq5Var5, um umVar2, ek1 ek1Var) {
        super(2, ek1Var);
        this.s0 = aq5Var;
        this.t0 = im1Var;
        this.u0 = z;
        this.v0 = th6Var;
        this.w0 = umVar;
        this.x0 = zq5Var;
        this.y0 = zq5Var2;
        this.z0 = zq5Var3;
        this.A0 = zq5Var4;
        this.B0 = zq5Var5;
        this.C0 = umVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(xc7 xc7Var, boolean z, im1 im1Var, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, um umVar, float f) {
        float f2 = xc7Var.X + f;
        boolean z2 = ((f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1)) > 0) != z;
        if (Math.abs(f2) >= Math.abs(xc7Var.X)) {
            if (z2 ? ((Boolean) zq5Var.getValue()).booleanValue() : ((Boolean) zq5Var2.getValue()).booleanValue()) {
            }
        } else if (((Boolean) zq5Var3.getValue()).booleanValue()) {
            xc7Var.X = f2;
        } else if (Math.abs(f2) < Math.abs(xc7Var.X)) {
        }
        rr5.Y(im1Var, null, null, new ik5(umVar, xc7Var, null, (byte) 0), 3);
    }

    public static final void t(boolean z, aq5 aq5Var, gv6 gv6Var, im1 im1Var, um umVar, zq5 zq5Var, boolean z2) {
        if (z) {
            aq5Var.b(z2 ? new fv6(gv6Var) : new hv6(gv6Var));
        }
        rr5.Y(im1Var, null, null, new q60(umVar, zq5Var, null, (byte) 4), 3);
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((jk5) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        jk5 jk5Var = new jk5(this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, ek1Var);
        jk5Var.r0 = obj;
        return jk5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02b7  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2, types: [gv6, java.lang.Object, rn6] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v8, types: [ek1, lm1, zl1] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objB;
        rn6 rn6Var;
        zq5 zq5Var;
        yc7 yc7Var;
        Object objJ;
        jm1 jm1Var;
        jp9 jp9Var;
        int i;
        boolean z;
        gv6 gv6Var;
        rn6 rn6Var2;
        im1 im1Var;
        zc7 zc7Var;
        jm1 jm1Var2;
        xc7 xc7Var;
        xc7 xc7Var2;
        zq5 zq5Var2;
        zq5 zq5Var3;
        ?? r3;
        boolean z2;
        yc7 yc7Var2;
        int i2;
        zq5 zq5Var4;
        xc7 xc7Var3;
        zq5 zq5Var5;
        long j;
        zq5 zq5Var6;
        xc7 xc7Var4;
        zc7 zc7Var2;
        yc7 yc7Var3;
        jp9 jp9Var2;
        Object obj2;
        ?? r32;
        bu8 bu8Var = (bu8) this.r0;
        byte b = this.q0;
        im1 im1Var2 = this.t0;
        zq5 zq5Var7 = this.B0;
        zq5 zq5Var8 = this.A0;
        zq5 zq5Var9 = this.z0;
        zq5 zq5Var10 = this.x0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var11 = this.y0;
        jm1 jm1Var3 = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.r0 = bu8Var;
            this.q0 = (byte) 1;
            objB = ly8.b(bu8Var, this, 2);
            if (objB == jm1Var3) {
                return jm1Var3;
            }
        } else if (b == 1) {
            x32.R(obj);
            objB = obj;
        } else {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.p0;
                xc7Var3 = this.m0;
                zc7Var2 = this.l0;
                xc7Var4 = this.k0;
                yc7Var3 = this.j0;
                jp9Var2 = this.i0;
                x32.R(obj);
                im1Var = im1Var2;
                r32 = 0;
                zq5Var5 = zq5Var9;
                zq5Var6 = zq5Var11;
                z2 = false;
                if (yc7Var3.X == 1) {
                    ((yj5) zq5Var6.getValue()).c.b(new Float(-gp9.c(jp9Var2.b())));
                    return dj9Var;
                }
                float f = xc7Var4.X;
                long j2 = zc7Var2.X - j;
                if (j2 < 1) {
                    j2 = 1;
                }
                boolean z3 = (!((Boolean) zq5Var7.getValue()).booleanValue() || ((Math.abs(xc7Var3.X) <= 50.0f || f / ((float) j2) <= 2.4775f) && Math.abs(xc7Var3.X) <= ((float) Math.round(600.0d / (Math.exp(-0.692789381656647d) + 1.0d))))) ? z2 : true;
                boolean z4 = ((xc7Var3.X > 0.0f ? 1 : (xc7Var3.X == 0.0f ? 0 : -1)) > 0 ? true : z2) == this.u0 ? z2 : true;
                if (z3) {
                    th6 th6Var = this.v0;
                    if (z4 && ((Boolean) zq5Var5.getValue()).booleanValue()) {
                        th6Var.getClass();
                        y95 y95VarB = th6Var.b();
                        if (y95VarB != null && y95VarB.J()) {
                            y95VarB.B();
                        }
                    } else if (!z4 && ((Boolean) zq5Var8.getValue()).booleanValue()) {
                        th6Var.getClass();
                        y95 y95VarB2 = th6Var.b();
                        if (y95VarB2 != null && y95VarB2.f0()) {
                            y95VarB2.c0();
                        }
                    }
                }
                rr5.Y(im1Var, r32, r32, new o60(this.C0, r32, (byte) 18), 3);
                return dj9Var;
            }
            boolean z5 = this.o0;
            i = this.n0;
            yc7Var = this.j0;
            jp9 jp9Var3 = this.i0;
            gv6 gv6Var2 = this.h0;
            rn6Var = this.Z;
            x32.R(obj);
            jp9Var = jp9Var3;
            zq5Var = zq5Var9;
            jm1Var = jm1Var3;
            gv6Var = gv6Var2;
            z = z5;
            objJ = obj;
            yc7 yc7Var4 = yc7Var;
            rn6Var2 = (rn6) objJ;
            if (rn6Var2 != null) {
                Iterator it = bu8Var.i0.x0.a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    Object next = it.next();
                    if (qn6.a(((rn6) next).a, rn6Var.a)) {
                        obj2 = next;
                        break;
                    }
                }
                rn6 rn6Var3 = (rn6) obj2;
                boolean z6 = (rn6Var3 == null || rn6Var3.d || rn6Var3.c()) ? false : true;
                t(i != 0, this.s0, gv6Var, this.t0, this.w0, zq5Var10, !z6);
                if (z6) {
                    ((yj5) zq5Var11.getValue()).a.a();
                    return dj9Var;
                }
                int i3 = yc7Var4.X;
                if (z && i3 != 2) {
                    ((yj5) zq5Var11.getValue()).f.a();
                }
                return dj9Var;
            }
            long j3 = rn6Var2.c;
            t(i != 0, this.s0, gv6Var, this.t0, this.w0, zq5Var10, true);
            boolean z7 = z;
            long j4 = rn6Var.b;
            long j5 = rn6Var.c;
            xc7 xc7Var5 = new xc7();
            int i4 = (int) (j3 >> 32);
            float fIntBitsToFloat = Float.intBitsToFloat(i4);
            int i5 = (int) (j5 >> 32);
            float fAbs = Math.abs(fIntBitsToFloat - Float.intBitsToFloat(i5));
            int i6 = (int) (j3 & 4294967295L);
            int i7 = (int) (j5 & 4294967295L);
            xc7Var5.X = Math.abs(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i7)) + fAbs;
            zc7 zc7Var3 = new zc7();
            int i8 = i;
            zc7Var3.X = rn6Var2.b;
            xc7 xc7Var6 = new xc7();
            int i9 = yc7Var4.X;
            if (z7 && i9 != 2) {
                ((yj5) zq5Var11.getValue()).f.a();
            }
            if (yc7Var4.X == 1) {
                float fIntBitsToFloat2 = Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5);
                im1Var = im1Var2;
                zq5Var2 = zq5Var8;
                zc7Var = zc7Var3;
                jm1Var2 = jm1Var;
                i2 = i8;
                r3 = 0;
                z2 = false;
                xc7Var2 = xc7Var5;
                xc7Var = xc7Var6;
                zq5Var3 = zq5Var7;
                yc7Var2 = yc7Var4;
                zq5Var4 = zq5Var;
                s(xc7Var, this.u0, this.t0, zq5Var4, zq5Var2, zq5Var3, this.C0, fIntBitsToFloat2);
            } else {
                im1Var = im1Var2;
                zc7Var = zc7Var3;
                jm1Var2 = jm1Var;
                xc7Var = xc7Var6;
                xc7Var2 = xc7Var5;
                zq5Var2 = zq5Var8;
                zq5Var3 = zq5Var7;
                r3 = 0;
                z2 = false;
                yc7Var2 = yc7Var4;
                i2 = i8;
                zq5Var4 = zq5Var;
                ((yj5) zq5Var11.getValue()).b.b(new Float(-(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i7))));
            }
            long j6 = rn6Var2.a;
            int i10 = i2;
            zq5Var8 = zq5Var2;
            yc7 yc7Var5 = yc7Var2;
            zq5Var7 = zq5Var3;
            xc7 xc7Var7 = xc7Var;
            xc7 xc7Var8 = xc7Var2;
            jp9 jp9Var4 = jp9Var;
            zq5 zq5Var12 = zq5Var4;
            zc7 zc7Var4 = zc7Var;
            hk5 hk5Var = new hk5(xc7Var8, jp9Var4, zc7Var4, yc7Var5, xc7Var7, this.u0, this.t0, zq5Var11, zq5Var12, zq5Var8, zq5Var7, this.C0);
            xc7Var3 = xc7Var7;
            zq5Var5 = zq5Var12;
            this.r0 = r3;
            this.Z = r3;
            this.h0 = r3;
            this.i0 = jp9Var4;
            this.j0 = yc7Var5;
            this.k0 = xc7Var8;
            this.l0 = zc7Var4;
            this.m0 = xc7Var3;
            this.n0 = i10;
            this.o0 = z7;
            j = j4;
            this.p0 = j;
            this.q0 = (byte) 3;
            zq5Var6 = zq5Var11;
            jm1 jm1Var4 = jm1Var2;
            if (kz7.X(bu8Var, j6, hk5Var, this) == jm1Var4) {
                return jm1Var4;
            }
            xc7Var4 = xc7Var8;
            zc7Var2 = zc7Var4;
            yc7Var3 = yc7Var5;
            jp9Var2 = jp9Var4;
            r32 = r3;
            if (yc7Var3.X == 1) {
            }
        }
        rn6Var = (rn6) objB;
        gv6 gv6Var3 = new gv6(rn6Var.c);
        boolean zC = rn6Var.c();
        int i11 = !zC ? 1 : 0;
        if (!zC) {
            this.s0.b(gv6Var3);
            rr5.Y(im1Var2, null, null, new q60(this.w0, zq5Var10, null, (byte) 3), 3);
        }
        boolean zC2 = rn6Var.c();
        boolean z8 = !zC2;
        if (!zC2) {
            ((yj5) zq5Var11.getValue()).d.a();
        }
        jp9 jp9Var5 = new jp9();
        zq5Var = zq5Var9;
        jp9Var5.a(rn6Var.b, rn6Var.c);
        yc7Var = new yc7();
        long j7 = rn6Var.a;
        gk5 gk5Var = new gk5(yc7Var, (byte) 0);
        this.r0 = bu8Var;
        this.Z = rn6Var;
        this.h0 = gv6Var3;
        this.i0 = jp9Var5;
        this.j0 = yc7Var;
        this.n0 = i11;
        this.o0 = z8;
        this.q0 = (byte) 2;
        objJ = kz7.J(bu8Var, j7, gk5Var, this);
        jm1Var = jm1Var3;
        if (objJ == jm1Var) {
            return jm1Var;
        }
        jp9Var = jp9Var5;
        i = i11;
        z = z8;
        gv6Var = gv6Var3;
        yc7 yc7Var42 = yc7Var;
        rn6Var2 = (rn6) objJ;
        if (rn6Var2 != null) {
        }
    }
}
