package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ps2 extends vt8 implements x13 {
    public rv0 i0;
    public ad7 j0;
    public zc7 k0;
    public byte l0;
    public /* synthetic */ im1 m0;
    public /* synthetic */ ks2 n0;
    public final /* synthetic */ ff4 o0;
    public final /* synthetic */ sj8 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps2(ff4 ff4Var, sj8 sj8Var, ek1 ek1Var) {
        super(3, ek1Var);
        this.o0 = ff4Var;
        this.p0 = sj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        ps2 ps2Var = new ps2(this.o0, this.p0, (ek1) obj3);
        ps2Var.m0 = (im1) obj;
        ps2Var.n0 = (ks2) obj2;
        return ps2Var.q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
    
        if (r1.h(r14, r13) == r6) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d8, code lost:
    
        if (defpackage.xt7.d(r7, r13) != r6) goto L7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097 A[PHI: r0 r2 r7
      0x0097: PHI (r0v3 zc7) = (r0v5 zc7), (r0v7 zc7), (r0v7 zc7) binds: [B:28:0x0095, B:15:0x0060, B:21:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r2v5 ad7) = (r2v7 ad7), (r2v8 ad7), (r2v8 ad7) binds: [B:28:0x0095, B:15:0x0060, B:21:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r7v4 rv0) = (r7v13 rv0), (r7v14 rv0), (r7v15 rv0) binds: [B:28:0x0095, B:15:0x0060, B:21:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00db  */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v7, types: [rv0] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00d8 -> B:7:0x0018). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ad7 ad7Var;
        rv0 rv0Var;
        zc7 zc7Var;
        ad7 ad7Var2;
        rv0 rv0Var2;
        rv0 rv0Var3;
        ?? r7;
        Object obj2;
        im1 im1Var = this.m0;
        ks2 ks2Var = this.n0;
        byte b = this.l0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            kh1 kh1Var = new kh1((Object) this.p0, ek1Var, (byte) 14);
            a1 gw6Var = new gw6(dt1.d0(im1Var, de2.X), rr5.c(0, xf0.X, null, 4));
            gw6Var.s0(lm1.X, gw6Var, kh1Var);
            ad7Var = new ad7();
            r7 = gw6Var;
            obj2 = ad7Var.X;
            if (obj2 != sd0.m) {
            }
        } else if (b == 1) {
            zc7Var = this.k0;
            ad7Var = this.j0;
            rv0 rv0Var4 = this.i0;
            x32.R(obj);
            rv0Var3 = rv0Var4;
            ad7Var.X = null;
            rv0Var = rv0Var3;
            zc7 zc7Var2 = zc7Var;
            ad7Var2 = ad7Var;
            rv0Var2 = rv0Var;
            zl1 zl1Var = this.Y;
            zl1Var.getClass();
            xt7 xt7Var = new xt7(zl1Var);
            if (ad7Var2.X != null) {
            }
            xt7Var.g(rv0Var2.k(), new yb((Object) ad7Var2, (Object) ks2Var, ek1Var, (byte) 12));
            this.m0 = null;
            this.n0 = ks2Var;
            this.i0 = rv0Var2;
            this.j0 = ad7Var2;
            this.k0 = null;
            this.l0 = (byte) 2;
        } else {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var2 = this.j0;
            rv0Var2 = this.i0;
            x32.R(obj);
            r7 = rv0Var2;
            ad7Var = ad7Var2;
            obj2 = ad7Var.X;
            if (obj2 != sd0.m) {
                zc7Var = new zc7();
                rv0Var = r7;
                if (obj2 != null) {
                    ln0 ln0Var = sd0.k;
                    if (obj2 == ln0Var) {
                        obj2 = null;
                    }
                    long jLongValue = ((Number) this.o0.b(obj2)).longValue();
                    zc7Var.X = jLongValue;
                    rv0Var = r7;
                    if (jLongValue < 0) {
                        qi0.n("Debounce timeout should not be negative");
                        return null;
                    }
                    if (jLongValue == 0) {
                        Object obj3 = ad7Var.X;
                        if (obj3 == ln0Var) {
                            obj3 = null;
                        }
                        this.m0 = null;
                        this.n0 = ks2Var;
                        this.i0 = r7;
                        this.j0 = ad7Var;
                        this.k0 = zc7Var;
                        this.l0 = (byte) 1;
                        rv0Var3 = r7;
                    }
                    return jm1Var;
                }
                zc7 zc7Var22 = zc7Var;
                ad7Var2 = ad7Var;
                rv0Var2 = rv0Var;
                zl1 zl1Var2 = this.Y;
                zl1Var2.getClass();
                xt7 xt7Var2 = new xt7(zl1Var2);
                if (ad7Var2.X != null) {
                    y12.o0(xt7Var2, zc7Var22.X, new ll(ks2Var, ad7Var2, ek1Var, (byte) 3));
                }
                xt7Var2.g(rv0Var2.k(), new yb((Object) ad7Var2, (Object) ks2Var, ek1Var, (byte) 12));
                this.m0 = null;
                this.n0 = ks2Var;
                this.i0 = rv0Var2;
                this.j0 = ad7Var2;
                this.k0 = null;
                this.l0 = (byte) 2;
                obj2 = ad7Var.X;
                if (obj2 != sd0.m) {
                    return dj9.a;
                }
            }
        }
    }
}
