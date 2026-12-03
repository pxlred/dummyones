package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ms1 {
    public final /* synthetic */ mr5 a;
    public final /* synthetic */ vc7 b;
    public final /* synthetic */ ad7 c;
    public final /* synthetic */ xs1 d;

    public ms1(mr5 mr5Var, vc7 vc7Var, ad7 ad7Var, xs1 xs1Var) {
        this.a = mr5Var;
        this.b = vc7Var;
        this.c = ad7Var;
        this.d = xs1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:35:0x00a8, B:37:0x00b0), top: B:52:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(o50 o50Var, fk1 fk1Var) throws Throwable {
        ls1 ls1Var;
        mr5 mr5Var;
        vc7 vc7Var;
        ad7 ad7Var;
        xs1 xs1Var;
        v13 v13Var;
        mr5 mr5Var2;
        mr5 mr5Var3;
        ad7 ad7Var2;
        Object obj;
        if (fk1Var instanceof ls1) {
            ls1Var = (ls1) fk1Var;
            int i = ls1Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ls1Var.o0 = i - Integer.MIN_VALUE;
            } else {
                ls1Var = new ls1(this, fk1Var);
            }
        }
        Object obj2 = ls1Var.m0;
        int i2 = ls1Var.o0;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(obj2);
                ls1Var.h0 = o50Var;
                mr5Var = this.a;
                ls1Var.i0 = mr5Var;
                vc7Var = this.b;
                ls1Var.j0 = vc7Var;
                ad7Var = this.c;
                ls1Var.k0 = ad7Var;
                xs1Var = this.d;
                ls1Var.l0 = xs1Var;
                ls1Var.o0 = 1;
                v13Var = o50Var;
                if (mr5Var.d(ls1Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = ls1Var.j0;
                    ad7Var2 = (ad7) ls1Var.i0;
                    mr5Var2 = (mr5) ls1Var.h0;
                    try {
                        x32.R(obj2);
                        ad7Var2.X = obj;
                        Object obj3 = ad7Var2.X;
                        mr5Var2.j(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        mr5Var2.j(null);
                        throw th;
                    }
                }
                xs1Var = (xs1) ls1Var.j0;
                ad7Var2 = (ad7) ls1Var.i0;
                mr5Var3 = (mr5) ls1Var.h0;
                try {
                    x32.R(obj2);
                    if (!tt3.o0(obj2, ad7Var2.X)) {
                        mr5Var2 = mr5Var3;
                        Object obj32 = ad7Var2.X;
                        mr5Var2.j(null);
                        return obj32;
                    }
                    ls1Var.h0 = mr5Var3;
                    ls1Var.i0 = ad7Var2;
                    ls1Var.j0 = obj2;
                    ls1Var.o0 = 3;
                    if (xs1Var.h(obj2, false, ls1Var) != jm1Var) {
                        obj = obj2;
                        mr5Var2 = mr5Var3;
                        ad7Var2.X = obj;
                        Object obj322 = ad7Var2.X;
                        mr5Var2.j(null);
                        return obj322;
                    }
                    return jm1Var;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var2 = mr5Var3;
                    mr5Var2.j(null);
                    throw th;
                }
            }
            xs1Var = ls1Var.l0;
            ad7 ad7Var3 = ls1Var.k0;
            vc7Var = (vc7) ls1Var.j0;
            mr5 mr5Var4 = (mr5) ls1Var.i0;
            v13 v13Var2 = (v13) ls1Var.h0;
            x32.R(obj2);
            ad7Var = ad7Var3;
            v13Var = v13Var2;
            mr5Var = mr5Var4;
            if (vc7Var.X) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj4 = ad7Var.X;
            ls1Var.h0 = mr5Var;
            ls1Var.i0 = ad7Var;
            ls1Var.j0 = xs1Var;
            ls1Var.k0 = null;
            ls1Var.l0 = null;
            ls1Var.o0 = 2;
            Object objL = v13Var.l(obj4, ls1Var);
            if (objL != jm1Var) {
                mr5Var3 = mr5Var;
                obj2 = objL;
                ad7Var2 = ad7Var;
                if (!tt3.o0(obj2, ad7Var2.X)) {
                }
            }
            return jm1Var;
        } catch (Throwable th3) {
            th = th3;
            mr5Var2 = mr5Var;
            mr5Var2.j(null);
            throw th;
        }
    }
}
