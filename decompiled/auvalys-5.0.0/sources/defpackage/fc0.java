package defpackage;

import android.graphics.ImageDecoder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fc0 {
    public final /* synthetic */ byte a = 1;
    public final j26 b;
    public final bx7 c;
    public final Object d;
    public final Object e;

    public fc0(el3 el3Var, j26 j26Var, bx7 bx7Var, xj2 xj2Var) {
        this.d = el3Var;
        this.b = j26Var;
        this.c = bx7Var;
        this.e = xj2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) throws Throwable {
        ec0 ec0Var;
        bx7 bx7Var;
        x6 x6Var;
        ek8 ek8Var;
        byte b = this.a;
        bx7 bx7Var2 = this.c;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                if (fk1Var instanceof ec0) {
                    ec0Var = (ec0) fk1Var;
                    int i = ec0Var.k0;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ec0Var.k0 = i - Integer.MIN_VALUE;
                    } else {
                        ec0Var = new ec0(this, fk1Var);
                    }
                }
                Object objX0 = ec0Var.i0;
                int i2 = ec0Var.k0;
                try {
                    try {
                        if (i2 == 0) {
                            x32.R(objX0);
                            ec0Var.h0 = bx7Var2;
                            ec0Var.k0 = 1;
                            if (bx7Var2.a(ec0Var) == jm1Var) {
                                return jm1Var;
                            }
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                bx7Var = ec0Var.h0;
                                try {
                                    x32.R(objX0);
                                    return (nt1) objX0;
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            }
                            bx7Var2 = ec0Var.h0;
                            x32.R(objX0);
                        }
                        objX0 = rr5.x0(de2.X, new c7(x6Var, ek1Var, (byte) 20), ec0Var);
                        if (objX0 == jm1Var) {
                            return jm1Var;
                        }
                        bx7Var = bx7Var2;
                        return (nt1) objX0;
                    } catch (Throwable th2) {
                        th = th2;
                        bx7Var = bx7Var2;
                        throw th;
                    }
                    x6Var = new x6(this, (byte) 14);
                    ec0Var.h0 = bx7Var2;
                    ec0Var.k0 = 2;
                } catch (Throwable th3) {
                    th = th3;
                }
            default:
                if (fk1Var instanceof ek8) {
                    ek8Var = (ek8) fk1Var;
                    int i3 = ek8Var.k0;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        ek8Var.k0 = i3 - Integer.MIN_VALUE;
                    } else {
                        ek8Var = new ek8(this, fk1Var);
                    }
                }
                Object obj = ek8Var.i0;
                int i4 = ek8Var.k0;
                if (i4 == 0) {
                    x32.R(obj);
                    ek8Var.h0 = bx7Var2;
                    ek8Var.k0 = 1;
                    if (bx7Var2.a(ek8Var) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (i4 != 1) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bx7Var2 = ek8Var.h0;
                    x32.R(obj);
                }
                try {
                    AutoCloseable autoCloseable = (AutoCloseable) this.e;
                    try {
                        vc7 vc7Var = new vc7();
                        nt1 nt1Var = new nt1(new jc0(ImageDecoder.decodeBitmap((ImageDecoder.Source) this.d, new fk8(this, vc7Var))), vc7Var.X);
                        r55.D(autoCloseable, null);
                        return nt1Var;
                    } finally {
                    }
                } finally {
                    bx7Var2.c();
                }
        }
    }

    public fc0(ImageDecoder.Source source, AutoCloseable autoCloseable, j26 j26Var, bx7 bx7Var) {
        this.d = source;
        this.e = autoCloseable;
        this.b = j26Var;
        this.c = bx7Var;
    }
}
