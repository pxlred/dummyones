package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jn5 extends vt8 implements v13 {
    public vc7 i0;
    public vc7 j0;
    public int k0;
    public byte l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ ln5 n0;
    public final /* synthetic */ ad7 o0;
    public final /* synthetic */ zc7 p0;
    public final /* synthetic */ ad7 q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ float s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn5(ln5 ln5Var, ad7 ad7Var, zc7 zc7Var, ad7 ad7Var2, float f, float f2, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = ln5Var;
        this.o0 = ad7Var;
        this.p0 = zc7Var;
        this.q0 = ad7Var2;
        this.r0 = f;
        this.s0 = f2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((jn5) o((ek1) obj2, (cr7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        jn5 jn5Var = new jn5(this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, ek1Var);
        jn5Var.m0 = obj;
        return jn5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e5 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0187 -> B:37:0x0188). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x019c -> B:13:0x007a). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        cr7 cr7Var;
        vc7 vc7Var;
        char c;
        jm1 jm1Var;
        cr7 cr7Var2;
        zc7 zc7Var;
        ad7 ad7Var;
        byte b;
        Object obj2;
        ad7 ad7Var2;
        jn5 jn5Var;
        int i;
        boolean z;
        jn5 jn5Var2 = this;
        byte b2 = jn5Var2.l0;
        Object obj3 = null;
        ad7 ad7Var3 = jn5Var2.q0;
        zc7 zc7Var2 = jn5Var2.p0;
        ad7 ad7Var4 = jn5Var2.o0;
        char c2 = 2;
        byte b3 = 1;
        jm1 jm1Var2 = jm1.X;
        if (b2 == 0) {
            x32.R(obj);
            cr7Var = (cr7) jn5Var2.m0;
            vc7 vc7Var2 = new vc7();
            vc7Var2.X = true;
            vc7Var = vc7Var2;
            z = vc7Var.X;
            dj9 dj9Var = dj9.a;
            if (!z) {
            }
        } else if (b2 == 1) {
            vc7 vc7Var3 = jn5Var2.j0;
            vc7 vc7Var4 = jn5Var2.i0;
            cr7 cr7Var3 = (cr7) jn5Var2.m0;
            x32.R(obj);
            c = 2;
            vc7Var3.X = ((Boolean) obj).booleanValue();
            jn5Var2 = this;
            vc7Var = vc7Var4;
            ad7Var4 = ad7Var4;
            jm1Var2 = jm1Var2;
            obj3 = null;
            b3 = 1;
            ad7Var3 = ad7Var3;
            cr7Var = cr7Var3;
            c2 = c;
            z = vc7Var.X;
            dj9 dj9Var2 = dj9.a;
            if (!z) {
            }
        } else if (b2 == 2) {
            i = jn5Var2.k0;
            vc7 vc7Var5 = jn5Var2.i0;
            cr7 cr7Var4 = (cr7) jn5Var2.m0;
            x32.R(obj);
            ad7Var = ad7Var3;
            zc7Var = zc7Var2;
            c = 2;
            jm1Var = jm1Var2;
            jn5Var = jn5Var2;
            vc7Var = vc7Var5;
            cr7Var2 = cr7Var4;
            b = 1;
            obj2 = null;
            ad7Var2 = ad7Var4;
            if (vc7Var.X) {
            }
        } else {
            if (b2 != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vc7 vc7Var6 = jn5Var2.j0;
            vc7 vc7Var7 = jn5Var2.i0;
            cr7 cr7Var5 = (cr7) jn5Var2.m0;
            x32.R(obj);
            vc7Var = vc7Var6;
            ad7Var = ad7Var3;
            c = 2;
            vc7 vc7Var8 = vc7Var7;
            cr7Var2 = cr7Var5;
            ad7 ad7Var5 = ad7Var4;
            Object objH = obj;
            b = 1;
            obj2 = null;
            char c3 = 3;
            jm1Var = jm1Var2;
            vc7Var.X = ((Boolean) objH).booleanValue();
            vc7Var = vc7Var8;
            obj3 = obj2;
            b3 = b;
            ad7Var3 = ad7Var;
            cr7Var = cr7Var2;
            jm1Var2 = jm1Var;
            ad7Var4 = ad7Var5;
            c2 = c;
            z = vc7Var.X;
            dj9 dj9Var22 = dj9.a;
            if (!z) {
                vc7Var.X = false;
                Object value = ((ro) ad7Var4.X).Y.getValue();
                ln5 ln5Var = jn5Var2.n0;
                vj1 vj1Var = ln5Var.f;
                vj1 vj1Var2 = ln5Var.f;
                long jD = vj1Var.d(value);
                ad7 ad7Var6 = ad7Var4;
                long jF = vj1Var2.f(zc7Var2.X, jD);
                if (((hn5) ad7Var3.X).c) {
                    c = c2;
                } else {
                    float fJ = vj1Var2.j(jF);
                    float f = jn5Var2.r0;
                    if (fJ >= f) {
                        long jK = vj1Var2.k(vj1Var2.h(jF), f);
                        long jL = vj1Var2.l(jK);
                        er7 er7Var = cr7Var.a;
                        vj1Var2.m(er7Var.d(er7Var.k, jL, b3));
                        long jI = vj1Var2.i(jD, jK);
                        ad7Var2 = ad7Var6;
                        ad7Var2.X = oz.g0((ro) ad7Var2.X, vj1Var2.b(jI), 30);
                        int iM0 = k75.m0(vj1Var2.j(vj1Var2.f(zc7Var2.X, jI)) / jn5Var2.s0);
                        if (iM0 > 100) {
                            iM0 = 100;
                        }
                        ro roVar = (ro) ad7Var2.X;
                        long j = zc7Var2.X;
                        jm1 jm1Var3 = jm1Var2;
                        ad7Var = ad7Var3;
                        zc7Var = zc7Var2;
                        kb kbVar = new kb((Object) ln5Var, (Object) ad7Var, (Object) zc7Var, (Object) vc7Var, (byte) 22);
                        jn5Var2.m0 = cr7Var;
                        jn5Var2.i0 = vc7Var;
                        obj2 = null;
                        jn5Var2.j0 = null;
                        jn5Var2.k0 = iM0;
                        jn5Var2.l0 = (byte) 2;
                        zc7 zc7Var3 = new zc7();
                        zc7Var3.X = jI;
                        Object objB = vj1Var2.b(j);
                        zg9 zg9VarH0 = rw.h0(iM0, 0, ec2.c, 2);
                        cr7 cr7Var6 = cr7Var;
                        kb kbVar2 = new kb((Object) ln5Var, (Object) zc7Var3, (Object) cr7Var6, (Object) kbVar, (byte) 21);
                        int i2 = iM0;
                        cr7Var2 = cr7Var6;
                        jn5Var = jn5Var2;
                        c = 2;
                        jm1Var = jm1Var3;
                        b = 1;
                        Object objF = ut8.f(roVar, objB, zg9VarH0, true, kbVar2, jn5Var);
                        if (objF != jm1Var) {
                            objF = dj9Var22;
                        }
                        if (objF != jm1Var) {
                            i = i2;
                            if (vc7Var.X) {
                                jn5Var.m0 = cr7Var2;
                                jn5Var.i0 = vc7Var;
                                jn5Var.j0 = vc7Var;
                                c3 = 3;
                                jn5Var.l0 = (byte) 3;
                                jn5Var2 = jn5Var;
                                ad7Var5 = ad7Var2;
                                zc7Var2 = zc7Var;
                                objH = ln5.H(jn5Var.n0, ad7Var, zc7Var2, ad7Var5, 50 - i, jn5Var2);
                                if (objH != jm1Var) {
                                    vc7Var8 = vc7Var;
                                    vc7Var.X = ((Boolean) objH).booleanValue();
                                    vc7Var = vc7Var8;
                                    obj3 = obj2;
                                    b3 = b;
                                    ad7Var3 = ad7Var;
                                    cr7Var = cr7Var2;
                                    jm1Var2 = jm1Var;
                                    ad7Var4 = ad7Var5;
                                    c2 = c;
                                    z = vc7Var.X;
                                    dj9 dj9Var222 = dj9.a;
                                    if (!z) {
                                        return dj9Var222;
                                    }
                                }
                            } else {
                                jn5Var2 = jn5Var;
                                ad7Var4 = ad7Var2;
                                obj3 = obj2;
                                b3 = b;
                                ad7Var3 = ad7Var;
                                zc7Var2 = zc7Var;
                                cr7Var = cr7Var2;
                                jm1Var2 = jm1Var;
                                c2 = c;
                                z = vc7Var.X;
                                dj9 dj9Var2222 = dj9.a;
                                if (!z) {
                                }
                            }
                        }
                        return jm1Var;
                    }
                    c = 2;
                }
                ad7 ad7Var7 = ad7Var3;
                byte b4 = b3;
                Object obj4 = obj3;
                cr7 cr7Var7 = cr7Var;
                jm1 jm1Var4 = jm1Var2;
                long jL2 = vj1Var2.l(jF);
                er7 er7Var2 = cr7Var7.a;
                vj1Var2.m(er7Var2.d(er7Var2.k, jL2, b4));
                jn5Var2.m0 = cr7Var7;
                jn5Var2.i0 = vc7Var;
                jn5Var2.j0 = vc7Var;
                jn5Var2.l0 = b4;
                Object objH2 = ln5.H(jn5Var2.n0, ad7Var7, zc7Var2, ad7Var6, 50L, jn5Var2);
                if (objH2 == jm1Var4) {
                    return jm1Var4;
                }
                vc7 vc7Var9 = vc7Var;
                vc7Var.X = ((Boolean) objH2).booleanValue();
                jn5Var2 = this;
                vc7Var = vc7Var9;
                ad7Var4 = ad7Var6;
                jm1Var2 = jm1Var4;
                obj3 = obj4;
                b3 = b4;
                ad7Var3 = ad7Var7;
                cr7Var = cr7Var7;
                c2 = c;
                z = vc7Var.X;
                dj9 dj9Var22222 = dj9.a;
                if (!z) {
                }
            }
        }
    }
}
