package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vk1 extends sg7 implements v13 {
    public rn6 Z;
    public xc7 h0;
    public float i0;
    public float j0;
    public byte k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ zq5 m0;
    public final /* synthetic */ int n0;
    public final /* synthetic */ z83 o0;
    public final /* synthetic */ x31 p0;
    public final /* synthetic */ float q0;
    public final /* synthetic */ zq5 r0;
    public final /* synthetic */ zq5 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk1(zq5 zq5Var, int i, z83 z83Var, x31 x31Var, float f, zq5 zq5Var2, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = zq5Var;
        this.n0 = i;
        this.o0 = z83Var;
        this.p0 = x31Var;
        this.q0 = f;
        this.r0 = zq5Var2;
        this.s0 = zq5Var3;
    }

    public static final void s(xc7 xc7Var, int i, z83 z83Var, x31 x31Var, float f, float f2, float f3, zq5 zq5Var, float f4) {
        float fI = rw.i(x31Var, i, f3, (v62.A((f4 - (f / 2.0f)) / f2, 0.0f, 1.0f) * f3) + x31Var.a);
        if (fI == xc7Var.X) {
            return;
        }
        if (i > 0) {
            ((de6) z83Var).a(9);
        }
        xc7Var.X = fI;
        ((h13) zq5Var.getValue()).b(Float.valueOf(fI));
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((vk1) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        vk1 vk1Var = new vk1(this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, ek1Var);
        vk1Var.l0 = obj;
        return vk1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x015a, code lost:
    
        if (r0 == r10) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0107  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        f13 f13Var;
        Object objB;
        rn6 rn6Var;
        char c;
        Object objH;
        float f;
        float f2;
        xc7 xc7Var;
        rn6 rn6Var2;
        Object objI0;
        bu8 bu8Var = (bu8) this.l0;
        byte b = this.k0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.s0;
        Object obj2 = null;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                this.l0 = bu8Var;
                this.k0 = (byte) 1;
                objB = ly8.b(bu8Var, this, 2);
                if (objB != jm1Var) {
                }
                return jm1Var;
            }
            if (b == 1) {
                x32.R(obj);
                objB = obj;
            } else {
                if (b != 2) {
                    if (b != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objI0 = obj;
                    ((Boolean) objI0).getClass();
                    f13 f13Var2 = (f13) zq5Var.getValue();
                    if (f13Var2 != null) {
                        f13Var2.a();
                    }
                    return dj9Var;
                }
                float f3 = this.j0;
                float f4 = this.i0;
                xc7 xc7Var2 = this.h0;
                rn6Var = this.Z;
                x32.R(obj);
                f2 = f3;
                f = f4;
                xc7Var = xc7Var2;
                c = ' ';
                objH = obj;
                rn6Var2 = (rn6) objH;
                final zq5 zq5Var2 = this.r0;
                if (rn6Var2 != null) {
                    Iterator it = bu8Var.i0.x0.a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (qn6.a(((rn6) next).a, rn6Var.a)) {
                            obj2 = next;
                            break;
                        }
                    }
                    rn6 rn6Var3 = (rn6) obj2;
                    if (rn6Var3 != null && !rn6Var3.d && !rn6Var3.c()) {
                        s(xc7Var, this.n0, this.o0, this.p0, f, f2, this.q0, zq5Var2, Float.intBitsToFloat((int) (rn6Var3.c >> c)));
                        if (f13Var != null) {
                            return dj9Var;
                        }
                    }
                    return dj9Var;
                }
                s(xc7Var, this.n0, this.o0, this.p0, f, f2, this.q0, zq5Var2, Float.intBitsToFloat((int) (rn6Var2.c >> c)));
                long j = rn6Var2.a;
                final int i = this.n0;
                final z83 z83Var = this.o0;
                final x31 x31Var = this.p0;
                final float f5 = this.q0;
                final xc7 xc7Var3 = xc7Var;
                final float f6 = f2;
                final float f7 = f;
                h13 h13Var = new h13() { // from class: uk1
                    @Override // defpackage.h13
                    public final Object b(Object obj3) {
                        rn6 rn6Var4 = (rn6) obj3;
                        vk1.s(xc7Var3, i, z83Var, x31Var, f7, f6, f5, zq5Var2, Float.intBitsToFloat((int) (rn6Var4.c >> 32)));
                        rn6Var4.a();
                        return dj9.a;
                    }
                };
                this.l0 = null;
                this.Z = null;
                this.h0 = null;
                this.i0 = f7;
                this.j0 = f6;
                this.k0 = (byte) 3;
                objI0 = kz7.i0(bu8Var, j, h13Var, this);
            }
            rn6Var = (rn6) objB;
            float fD0 = bu8Var.D0(28.0f);
            float f8 = ((int) (bu8Var.i0.C0 >> 32)) - fD0;
            if (f8 < 1.0f) {
                f8 = 1.0f;
            }
            xc7 xc7Var4 = new xc7();
            xc7Var4.X = ((Number) this.m0.getValue()).floatValue();
            long j2 = rn6Var.a;
            c = ' ';
            ne1 ne1Var = new ne1((byte) 11);
            this.l0 = bu8Var;
            this.Z = rn6Var;
            this.h0 = xc7Var4;
            this.i0 = fD0;
            this.j0 = f8;
            this.k0 = (byte) 2;
            objH = kz7.H(bu8Var, j2, ne1Var, this);
            if (objH != jm1Var) {
                f = fD0;
                f2 = f8;
                xc7Var = xc7Var4;
                rn6Var2 = (rn6) objH;
                final zq5 zq5Var22 = this.r0;
                if (rn6Var2 != null) {
                }
            }
            return jm1Var;
        } finally {
            f13Var = (f13) zq5Var.getValue();
            if (f13Var != null) {
                f13Var.a();
            }
        }
    }
}
