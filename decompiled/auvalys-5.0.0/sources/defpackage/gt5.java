package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gt5 extends sg7 implements v13 {
    public final /* synthetic */ zq5 A0;
    public final /* synthetic */ um B0;
    public final /* synthetic */ um C0;
    public final /* synthetic */ um D0;
    public final /* synthetic */ um E0;
    public final /* synthetic */ zq5 F0;
    public final /* synthetic */ long G0;
    public final /* synthetic */ z83 H0;
    public final /* synthetic */ lx8 I0;
    public final /* synthetic */ um J0;
    public final /* synthetic */ zq5 K0;
    public rn6 Z;
    public vc7 h0;
    public vc7 i0;
    public jp9 j0;
    public t14 k0;
    public float l0;
    public float m0;
    public float n0;
    public int o0;
    public byte p0;
    public /* synthetic */ Object q0;
    public final /* synthetic */ um r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ im1 t0;
    public final /* synthetic */ float u0;
    public final /* synthetic */ boolean v0;
    public final /* synthetic */ a86 w0;
    public final /* synthetic */ float x0;
    public final /* synthetic */ float y0;
    public final /* synthetic */ zq5 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt5(um umVar, float f, im1 im1Var, float f2, boolean z, a86 a86Var, float f3, float f4, zq5 zq5Var, zq5 zq5Var2, um umVar2, um umVar3, um umVar4, um umVar5, zq5 zq5Var3, long j, z83 z83Var, lx8 lx8Var, um umVar6, zq5 zq5Var4, ek1 ek1Var) {
        super(2, ek1Var);
        this.r0 = umVar;
        this.s0 = f;
        this.t0 = im1Var;
        this.u0 = f2;
        this.v0 = z;
        this.w0 = a86Var;
        this.x0 = f3;
        this.y0 = f4;
        this.z0 = zq5Var;
        this.A0 = zq5Var2;
        this.B0 = umVar2;
        this.C0 = umVar3;
        this.D0 = umVar4;
        this.E0 = umVar5;
        this.F0 = zq5Var3;
        this.G0 = j;
        this.H0 = z83Var;
        this.I0 = lx8Var;
        this.J0 = umVar6;
        this.K0 = zq5Var4;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((gt5) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        gt5 gt5Var = new gt5(this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, this.E0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, ek1Var);
        gt5Var.q0 = obj;
        return gt5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0084, code lost:
    
        if (r9 == r5) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v40, types: [t14] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0175 -> B:30:0x0179). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objA;
        dj9 dj9Var;
        jp9 jp9Var;
        boolean z;
        zq5 zq5Var;
        float f;
        rn6 rn6Var;
        int i;
        float f2;
        vc7 vc7Var;
        vc7 vc7Var2;
        float f3;
        yi8 yi8VarY;
        bu8 bu8Var;
        float f4;
        float f5;
        Object objD;
        kn6 kn6Var;
        float f6;
        vc7 vc7Var3;
        Object next;
        Iterator it;
        bu8 bu8Var2 = (bu8) this.q0;
        byte b = this.p0;
        kn6 kn6Var2 = kn6.X;
        im1 im1Var = this.t0;
        dj9 dj9Var2 = dj9.a;
        zq5 zq5Var2 = this.A0;
        float f7 = this.x0;
        boolean z2 = this.v0;
        zq5 zq5Var3 = this.F0;
        um umVar = this.r0;
        float f8 = this.s0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.q0 = bu8Var2;
            this.p0 = (byte) 1;
            objA = ly8.a(bu8Var2, false, kn6Var2, this);
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                float f9 = this.n0;
                int i2 = this.o0;
                float f10 = this.m0;
                float f11 = this.l0;
                ?? r2 = this.k0;
                jp9 jp9Var2 = this.j0;
                vc7 vc7Var4 = this.i0;
                vc7 vc7Var5 = this.h0;
                rn6 rn6Var2 = this.Z;
                x32.R(obj);
                f4 = f7;
                f5 = f11;
                i = i2;
                vc7Var2 = vc7Var4;
                f2 = f8;
                f3 = f9;
                f = f10;
                yi8VarY = r2;
                zq5Var = zq5Var3;
                z = z2;
                jp9Var = jp9Var2;
                bu8 bu8Var3 = bu8Var2;
                rn6 rn6Var3 = rn6Var2;
                dj9Var = dj9Var2;
                vc7Var = vc7Var5;
                objD = obj;
                Iterator it2 = ((jn6) objD).a.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        kn6Var = kn6Var2;
                        f6 = f5;
                        vc7Var3 = vc7Var2;
                        next = null;
                        break;
                    }
                    next = it2.next();
                    it = it2;
                    kn6Var = kn6Var2;
                    f6 = f5;
                    vc7Var3 = vc7Var2;
                    if (qn6.a(((rn6) next).a, rn6Var3.a)) {
                        break;
                    }
                    it2 = it;
                    kn6Var2 = kn6Var;
                    f5 = f6;
                    vc7Var2 = vc7Var3;
                }
                rn6 rn6Var4 = (rn6) next;
                a86 a86Var = this.w0;
                if (rn6Var4 != null) {
                    if (rn6Var4.d) {
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (s22.Y(rn6Var4, false) >> 32));
                        rn6Var4.a();
                        if (fIntBitsToFloat == 0.0f) {
                            rn6Var = rn6Var3;
                        } else {
                            f3 += fIntBitsToFloat;
                            if (Math.abs(f3) > this.u0) {
                                vc7Var.X = true;
                            }
                            rn6 rn6Var5 = rn6Var3;
                            jp9Var.a(rn6Var4.b, rn6Var4.c);
                            float fA = v62.A(((z ? -f3 : f3) / f2) + f, 0.0f, 3.0f);
                            a86Var.i((gp9.b(jp9Var.b()) / f2) * (z ? -1.0f : 1.0f));
                            rr5.Y(im1Var, null, null, new et5(this.r0, fA, this.J0, bu8Var3, v62.A(f3 / f4, -1.0f, 1.0f), null), 3);
                            rn6Var = rn6Var5;
                        }
                        kn6Var2 = kn6Var;
                        f5 = f6;
                        vc7Var2 = vc7Var3;
                        bu8Var = bu8Var3;
                        this.q0 = bu8Var;
                        this.Z = rn6Var;
                        this.h0 = vc7Var;
                        this.i0 = vc7Var2;
                        this.j0 = jp9Var;
                        this.k0 = yi8VarY;
                        this.l0 = f5;
                        this.m0 = f;
                        this.o0 = i;
                        this.n0 = f3;
                        rn6 rn6Var6 = rn6Var;
                        this.p0 = (byte) 2;
                        objD = bu8Var.d(kn6Var2, this);
                        if (objD != jm1Var) {
                            bu8Var3 = bu8Var;
                            rn6Var3 = rn6Var6;
                            Iterator it22 = ((jn6) objD).a.iterator();
                            while (true) {
                                if (it22.hasNext()) {
                                }
                                it22 = it;
                                kn6Var2 = kn6Var;
                                f5 = f6;
                                vc7Var2 = vc7Var3;
                            }
                            rn6 rn6Var42 = (rn6) next;
                            a86 a86Var2 = this.w0;
                            if (rn6Var42 != null) {
                            }
                        }
                        return jm1Var;
                    }
                    rn6Var42.a();
                }
                ek1 ek1Var = null;
                if (yi8VarY != null) {
                    yi8VarY.j(null);
                }
                List list = ot5.a;
                zq5Var2.setValue(Boolean.FALSE);
                a86Var2.i(0.0f);
                rr5.Y(im1Var, null, null, new o60(this.J0, ek1Var, (byte) 25), 3);
                if (!vc7Var.X) {
                    ot5.g(this.t0, this.B0, this.C0, this.D0, this.E0, false, false);
                    rr5.Y(im1Var, null, null, new at5(umVar, i, null, (byte) 1), 3);
                    if (vc7Var3.X) {
                        return dj9Var;
                    }
                    ((zt5) zq5Var.getValue()).e(i);
                    return dj9Var;
                }
                int iB = v62.B(k75.m0(((Number) umVar.e()).floatValue()), 0, 3);
                um umVar2 = this.E0;
                zq5 zq5Var4 = this.K0;
                um umVar3 = this.r0;
                zq5 zq5Var5 = this.A0;
                im1 im1Var2 = this.t0;
                ek1 ek1Var2 = null;
                rr5.Y(im1Var2, null, null, new xb(iB, zq5Var4, umVar3, zq5Var5, im1Var2, this.B0, this.C0, this.D0, umVar2, null), 3);
                if (iB == ((zt5) zq5Var.getValue()).c.h()) {
                    return dj9Var;
                }
                rr5.Y(im1Var, null, null, new qd3((byte) 2, iB, ek1Var2, zq5Var), 3);
                return dj9Var;
            }
            x32.R(obj);
            objA = obj;
        }
        rn6 rn6Var7 = (rn6) objA;
        float fE = ot5.e(f7, this.y0, f8, ((Number) umVar.e()).floatValue(), z2);
        long j = rn6Var7.c;
        if (Float.intBitsToFloat((int) (j >> 32)) < fE || Float.intBitsToFloat((int) (j >> 32)) > fE + f8) {
            return dj9Var2;
        }
        rn6Var7.a();
        t14 t14Var = (t14) this.z0.getValue();
        if (t14Var != null) {
            t14Var.j(null);
        }
        zq5Var2.setValue(Boolean.TRUE);
        dj9Var = dj9Var2;
        ot5.g(this.t0, this.B0, this.C0, this.D0, this.E0, true, true);
        float fFloatValue = ((Number) umVar.e()).floatValue();
        int iH = ((zt5) zq5Var3.getValue()).c.h();
        vc7 vc7Var6 = new vc7();
        vc7 vc7Var7 = new vc7();
        jp9Var = new jp9();
        z = z2;
        zq5Var = zq5Var3;
        jp9Var.a(rn6Var7.b, j);
        f = fFloatValue;
        rn6Var = rn6Var7;
        i = iH;
        f2 = f8;
        vc7Var = vc7Var6;
        vc7Var2 = vc7Var7;
        f3 = 0.0f;
        yi8VarY = iH == 1 ? rr5.Y(im1Var, null, null, new g81(this.G0, vc7Var6, vc7Var7, this.H0, this.I0, this.A0, null), 3) : null;
        bu8Var = bu8Var2;
        f4 = f7;
        f5 = fE;
        this.q0 = bu8Var;
        this.Z = rn6Var;
        this.h0 = vc7Var;
        this.i0 = vc7Var2;
        this.j0 = jp9Var;
        this.k0 = yi8VarY;
        this.l0 = f5;
        this.m0 = f;
        this.o0 = i;
        this.n0 = f3;
        rn6 rn6Var62 = rn6Var;
        this.p0 = (byte) 2;
        objD = bu8Var.d(kn6Var2, this);
        if (objD != jm1Var) {
        }
        return jm1Var;
    }
}
