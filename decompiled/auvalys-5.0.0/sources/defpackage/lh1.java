package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lh1 implements hh1 {
    public final eo6 X;
    public final eo6 Y;
    public final zh0 Z;
    public final ThreadLocal h0;
    public volatile boolean i0;
    public final long j0;

    public lh1(final yq3 yq3Var, final String str, int i) {
        str.getClass();
        this.Z = new zh0((byte) 14);
        this.h0 = new ThreadLocal();
        ww1 ww1Var = ta2.Y;
        this.j0 = o32.b0(30, xa2.SECONDS);
        if (i <= 0) {
            qi0.n("Maximum number of readers must be greater than 0");
            throw null;
        }
        final byte b = 0;
        this.X = new eo6(i, new f13() { // from class: ih1
            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                String str2 = str;
                yq3 yq3Var2 = yq3Var;
                switch (b2) {
                    case 0:
                        pm7 pm7VarS = yq3Var2.s(str2);
                        w02.Q(pm7VarS, "PRAGMA query_only = 1");
                        return pm7VarS;
                    default:
                        return yq3Var2.s(str2);
                }
            }
        });
        final byte b2 = 1;
        this.Y = new eo6(1, new f13() { // from class: ih1
            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                String str2 = str;
                yq3 yq3Var2 = yq3Var;
                switch (b22) {
                    case 0:
                        pm7 pm7VarS = yq3Var2.s(str2);
                        w02.Q(pm7VarS, "PRAGMA query_only = 1");
                        return pm7VarS;
                    default:
                        return yq3Var2.s(str2);
                }
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        this.X.c();
        this.Y.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014c A[Catch: all -> 0x01a3, TRY_LEAVE, TryCatch #2 {all -> 0x01a3, blocks: (B:66:0x0125, B:71:0x0141, B:73:0x014c), top: B:120:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a9  */
    @Override // defpackage.hh1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(boolean z, v13 v13Var, fk1 fk1Var) {
        jh1 jh1Var;
        ad7 ad7Var;
        String str;
        Throwable th;
        eo6 eo6Var;
        String str2;
        v13 v13Var2;
        zl1 zl1Var;
        zh0 zh0Var;
        eo6 eo6Var2;
        ad7 ad7Var2;
        Object obj;
        ad7 ad7Var3;
        mo6 mo6Var;
        boolean z2 = z;
        if (fk1Var instanceof jh1) {
            jh1Var = (jh1) fk1Var;
            int i = jh1Var.q0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jh1Var.q0 = i - Integer.MIN_VALUE;
            } else {
                jh1Var = new jh1(this, fk1Var);
            }
        }
        Object objX0 = jh1Var.o0;
        jm1 jm1Var = jm1.X;
        int i2 = jh1Var.q0;
        byte b = 0;
        boolean z3 = true;
        char c = 1;
        zl1 zl1Var2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (i2 == 0) {
            x32.R(objX0);
            if (this.i0) {
                w02.B0(21, "Connection pool is closed");
                throw null;
            }
            mo6 mo6Var2 = (mo6) this.h0.get();
            if (mo6Var2 == null) {
                zl1 zl1Var3 = jh1Var.Y;
                zl1Var3.getClass();
                gh1 gh1Var = (gh1) zl1Var3.k0(this.Z);
                mo6Var2 = gh1Var != null ? gh1Var.Y : null;
            }
            if (mo6Var2 == null) {
                eo6 eo6Var3 = z2 ? this.X : this.Y;
                ad7Var = new ad7();
                try {
                    zl1 zl1Var4 = jh1Var.Y;
                    zl1Var4.getClass();
                    zh0 zh0Var2 = this.Z;
                    str2 = "ROLLBACK TRANSACTION";
                    try {
                        long j = this.j0;
                        tq tqVar = new tq(this, z2, (byte) 1);
                        jh1Var.i0 = v13Var;
                        jh1Var.j0 = eo6Var3;
                        jh1Var.k0 = ad7Var;
                        jh1Var.l0 = zl1Var4;
                        jh1Var.m0 = ad7Var;
                        jh1Var.n0 = zh0Var2;
                        jh1Var.h0 = z2;
                        jh1Var.q0 = 3;
                        Object objB = eo6Var3.b(j, tqVar, jh1Var);
                        if (objB != jm1Var) {
                            v13Var2 = v13Var;
                            zl1Var = zl1Var4;
                            zh0Var = zh0Var2;
                            eo6Var2 = eo6Var3;
                            objX0 = objB;
                            ad7Var2 = ad7Var;
                            vh1 vh1Var = (vh1) objX0;
                            vh1Var.getClass();
                            zl1Var.getClass();
                            vh1Var.Z = zl1Var;
                            vh1Var.h0 = new Throwable();
                            if (this.X == this.Y) {
                                ad7Var2.X = new mo6(zh0Var, vh1Var, this.X == this.Y && z2);
                                obj = ad7Var.X;
                                if (obj != null) {
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = str2;
                        th = th;
                        eo6Var = eo6Var3;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = "ROLLBACK TRANSACTION";
                }
            } else {
                if (!z2 && mo6Var2.c) {
                    w02.B0(1, "Cannot upgrade connection from reader to writer");
                    throw null;
                }
                zl1 zl1Var5 = jh1Var.Y;
                zl1Var5.getClass();
                if (zl1Var5.k0(this.Z) == null) {
                    zl1 zl1VarI = bi1.I(new gh1(this.Z, mo6Var2), new p89(mo6Var2, this.h0));
                    kh1 kh1Var = new kh1(v13Var, mo6Var2, objArr == true ? 1 : 0, b);
                    jh1Var.q0 = 1;
                    Object objX02 = rr5.x0(zl1VarI, kh1Var, jh1Var);
                    if (objX02 != jm1Var) {
                        return objX02;
                    }
                } else {
                    jh1Var.q0 = 2;
                    Object objL = v13Var.l(mo6Var2, jh1Var);
                    if (objL != jm1Var) {
                        return objL;
                    }
                }
            }
            return jm1Var;
        }
        if (i2 == 1) {
            x32.R(objX0);
            return objX0;
        }
        if (i2 == 2) {
            x32.R(objX0);
            return objX0;
        }
        if (i2 == 3) {
            z2 = jh1Var.h0;
            zh0Var = jh1Var.n0;
            ad7 ad7Var4 = jh1Var.m0;
            zl1Var = jh1Var.l0;
            ad7 ad7Var5 = jh1Var.k0;
            eo6Var2 = (eo6) jh1Var.j0;
            v13Var2 = (v13) jh1Var.i0;
            try {
                x32.R(objX0);
                ad7Var2 = ad7Var4;
                str2 = "ROLLBACK TRANSACTION";
                ad7Var = ad7Var5;
                try {
                    vh1 vh1Var2 = (vh1) objX0;
                    vh1Var2.getClass();
                    zl1Var.getClass();
                    vh1Var2.Z = zl1Var;
                    vh1Var2.h0 = new Throwable();
                    ad7Var2.X = new mo6(zh0Var, vh1Var2, this.X == this.Y && z2);
                    obj = ad7Var.X;
                    if (obj != null) {
                        str = str2;
                        try {
                            throw new IllegalArgumentException("Required value was null.");
                        } catch (Throwable th4) {
                            th = th4;
                            th = th;
                            eo6Var = eo6Var2;
                            throw th;
                        }
                    }
                    mo6 mo6Var3 = (mo6) obj;
                    zl1 zl1VarI2 = bi1.I(new gh1(this.Z, mo6Var3), new p89(mo6Var3, this.h0));
                    kh1 kh1Var2 = new kh1(v13Var2, ad7Var, objArr2 == true ? 1 : 0, c == true ? 1 : 0);
                    jh1Var.i0 = eo6Var2;
                    jh1Var.j0 = ad7Var;
                    jh1Var.k0 = null;
                    jh1Var.l0 = null;
                    jh1Var.m0 = null;
                    jh1Var.n0 = null;
                    jh1Var.q0 = 4;
                    objX0 = rr5.x0(zl1VarI2, kh1Var2, jh1Var);
                    if (objX0 != jm1Var) {
                        ad7Var3 = ad7Var;
                        eo6Var = eo6Var2;
                        mo6Var = (mo6) ad7Var3.X;
                        if (mo6Var != null) {
                        }
                        return objX0;
                    }
                    return jm1Var;
                } catch (Throwable th5) {
                    th = th5;
                    str = str2;
                }
            } catch (Throwable th6) {
                th = th6;
                str = "ROLLBACK TRANSACTION";
                ad7Var = ad7Var5;
                eo6Var = eo6Var2;
                throw th;
            }
        } else {
            if (i2 != 4) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var3 = (ad7) jh1Var.j0;
            eo6Var = (eo6) jh1Var.i0;
            try {
                x32.R(objX0);
                str2 = "ROLLBACK TRANSACTION";
                mo6Var = (mo6) ad7Var3.X;
                if (mo6Var != null) {
                    if (!mo6Var.e) {
                        mo6Var.e = true;
                        if (mo6Var.b.X.i0()) {
                            w02.Q(mo6Var.b, str2);
                        }
                    }
                    vh1 vh1Var3 = mo6Var.b;
                    vh1Var3.Z = null;
                    vh1Var3.h0 = null;
                    eo6Var.e(vh1Var3);
                }
                return objX0;
            } catch (Throwable th7) {
                ad7Var = ad7Var3;
                str = "ROLLBACK TRANSACTION";
                th = th7;
            }
        }
        try {
            throw th;
        } finally {
        }
    }

    public lh1(yq3 yq3Var) {
        this.Z = new zh0((byte) 14);
        this.h0 = new ThreadLocal();
        ww1 ww1Var = ta2.Y;
        this.j0 = o32.b0(30, xa2.SECONDS);
        eo6 eo6Var = new eo6(1, new x6(yq3Var, (byte) 28));
        this.X = eo6Var;
        this.Y = eo6Var;
    }
}
