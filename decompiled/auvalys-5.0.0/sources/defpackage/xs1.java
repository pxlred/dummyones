package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xs1 implements is1 {
    public final vo2 X;
    public final im1 Y;
    public final m6 Z;
    public int i0;
    public yi8 j0;
    public final aj0 l0;
    public final sw8 m0;
    public final sw8 n0;
    public final aj0 o0;
    public final or5 h0 = new or5();
    public final ys1 k0 = new ys1();

    public xs1(vo2 vo2Var, List list, r24 r24Var, im1 im1Var) {
        this.X = vo2Var;
        this.Y = im1Var;
        ek1 ek1Var = null;
        this.Z = new m6(new gb((Object) this, ek1Var, (byte) 5), (byte) 8);
        aj0 aj0Var = new aj0();
        aj0Var.h0 = this;
        aj0Var.X = new or5();
        aj0Var.Y = new ed1();
        aj0Var.Z = i81.s1(list);
        this.l0 = aj0Var;
        final byte b = 0;
        this.m0 = new sw8(new f13(this) { // from class: js1
            public final /* synthetic */ xs1 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() throws IOException {
                byte b2 = b;
                xs1 xs1Var = this.Y;
                switch (b2) {
                    case 0:
                        vo2 vo2Var2 = xs1Var.X;
                        File canonicalFile = ((File) vo2Var2.b.a()).getCanonicalFile();
                        synchronized (vo2.d) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = vo2.c;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new yo2(canonicalFile, (n58) vo2Var2.a.b(canonicalFile), new il1(canonicalFile, (byte) 6));
                    default:
                        return ((yo2) xs1Var.m0.getValue()).b;
                }
            }
        });
        final byte b2 = 1;
        this.n0 = new sw8(new f13(this) { // from class: js1
            public final /* synthetic */ xs1 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() throws IOException {
                byte b22 = b2;
                xs1 xs1Var = this.Y;
                switch (b22) {
                    case 0:
                        vo2 vo2Var2 = xs1Var.X;
                        File canonicalFile = ((File) vo2Var2.b.a()).getCanonicalFile();
                        synchronized (vo2.d) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = vo2.c;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            absolutePath.getClass();
                            linkedHashSet.add(absolutePath);
                        }
                        return new yo2(canonicalFile, (n58) vo2Var2.a.b(canonicalFile), new il1(canonicalFile, (byte) 6));
                    default:
                        return ((yo2) xs1Var.m0.getValue()).b;
                }
            }
        });
        x41 x41Var = new x41((Object) this, (byte) 7);
        ne1 ne1Var = new ne1((byte) 16);
        kh1 kh1Var = new kh1((Object) this, ek1Var, (byte) 9);
        aj0 aj0Var2 = new aj0();
        aj0Var2.X = im1Var;
        aj0Var2.Y = kh1Var;
        aj0Var2.Z = rr5.c(Integer.MAX_VALUE, null, null, 6);
        aj0Var2.h0 = new n85((byte) 10);
        t14 t14Var = (t14) im1Var.H().k0(u02.t0);
        if (t14Var != null) {
            t14Var.n0(new zu7((Object) x41Var, (Object) aj0Var2, (Object) ne1Var, (byte) 4));
        }
        this.o0 = aj0Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        os1 os1Var;
        or5 or5Var;
        if (fk1Var instanceof os1) {
            os1Var = (os1) fk1Var;
            int i = os1Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                os1Var.k0 = i - Integer.MIN_VALUE;
            } else {
                os1Var = new os1(this, fk1Var);
            }
        }
        Object obj = os1Var.i0;
        int i2 = os1Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            or5 or5Var2 = this.h0;
            os1Var.h0 = or5Var2;
            os1Var.k0 = 1;
            Object objD = or5Var2.d(os1Var);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
            or5Var = or5Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            or5Var = os1Var.h0;
            x32.R(obj);
        }
        try {
            int i3 = this.i0 - 1;
            this.i0 = i3;
            if (i3 == 0) {
                yi8 yi8Var = this.j0;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                this.j0 = null;
            }
            or5Var.j(null);
            return dj9.a;
        } catch (Throwable th) {
            or5Var.j(null);
            throw th;
        }
    }

    public final n58 b() {
        return (n58) this.n0.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ci5 ci5Var, fk1 fk1Var) {
        ps1 ps1Var;
        ed1 ed1Var;
        zl1 zl1Var;
        Throwable thA;
        if (fk1Var instanceof ps1) {
            ps1Var = (ps1) fk1Var;
            int i = ps1Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ps1Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ps1Var = new ps1(this, fk1Var);
            }
        }
        Object tg7Var = ps1Var.i0;
        int i2 = ps1Var.k0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(tg7Var);
            ed1 ed1Var2 = ci5Var.b;
            try {
                zl1Var = ci5Var.d;
            } catch (Throwable th) {
                th = th;
            }
            try {
                zl1 zl1Var2 = ps1Var.Y;
                zl1Var2.getClass();
                zl1 zl1VarF0 = zl1Var.f0(zl1Var2);
                d7 d7Var = new d7(this, ci5Var, ek1Var, (byte) 7);
                ps1Var.h0 = ed1Var2;
                ps1Var.k0 = 1;
                Object objX0 = rr5.x0(zl1VarF0, d7Var, ps1Var);
                jm1 jm1Var = jm1.X;
                if (objX0 == jm1Var) {
                    return jm1Var;
                }
                tg7Var = objX0;
                ed1Var = ed1Var2;
            } catch (Throwable th2) {
                th = th2;
                ed1Var = ed1Var2;
                tg7Var = new tg7(th);
                thA = ug7.a(tg7Var);
                if (thA == null) {
                }
                return dj9.a;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ed1Var = ps1Var.h0;
            try {
                x32.R(tg7Var);
            } catch (Throwable th3) {
                th = th3;
                tg7Var = new tg7(th);
                thA = ug7.a(tg7Var);
                if (thA == null) {
                }
                return dj9.a;
            }
        }
        thA = ug7.a(tg7Var);
        if (thA == null) {
            ed1Var.X(tg7Var);
        } else {
            ed1Var.q0(thA);
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fk1 fk1Var) {
        qs1 qs1Var;
        or5 or5Var;
        if (fk1Var instanceof qs1) {
            qs1Var = (qs1) fk1Var;
            int i = qs1Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qs1Var.k0 = i - Integer.MIN_VALUE;
            } else {
                qs1Var = new qs1(this, fk1Var);
            }
        }
        Object obj = qs1Var.i0;
        int i2 = qs1Var.k0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            or5 or5Var2 = this.h0;
            qs1Var.h0 = or5Var2;
            qs1Var.k0 = 1;
            Object objD = or5Var2.d(qs1Var);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
            or5Var = or5Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            or5Var = qs1Var.h0;
            x32.R(obj);
        }
        try {
            int i3 = this.i0 + 1;
            this.i0 = i3;
            if (i3 == 1) {
                this.j0 = rr5.Y(this.Y, null, null, new rs1(this, ek1Var, (byte) 0), 3);
            }
            or5Var.j(null);
            return dj9.a;
        } catch (Throwable th) {
            or5Var.j(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r1.n1(r0) == r4) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fk1 fk1Var) throws Throwable {
        ss1 ss1Var;
        int iIntValue;
        int i;
        Throwable th;
        if (fk1Var instanceof ss1) {
            ss1Var = (ss1) fk1Var;
            int i2 = ss1Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ss1Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                ss1Var = new ss1(this, fk1Var);
            }
        }
        Object objA = ss1Var.i0;
        int i3 = ss1Var.k0;
        Object obj = jm1.X;
        try {
            if (i3 == 0) {
                x32.R(objA);
                n58 n58VarB = b();
                ss1Var.k0 = 1;
                objA = n58VarB.a();
                if (objA != obj) {
                }
                return obj;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = ss1Var.h0;
                try {
                    x32.R(objA);
                    return dj9.a;
                } catch (Throwable th2) {
                    th = th2;
                    this.k0.c(new r67(th, i));
                    throw th;
                }
            }
            x32.R(objA);
            aj0 aj0Var = this.l0;
            ss1Var.h0 = iIntValue;
            ss1Var.k0 = 2;
        } catch (Throwable th3) {
            i = iIntValue;
            th = th3;
            this.k0.c(new r67(th, i));
            throw th;
        }
        iIntValue = ((Number) objA).intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        if (r12 == r7) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        if (r12 == r7) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(boolean z, ek1 ek1Var) throws Throwable {
        ts1 ts1Var;
        lj8 lj8VarB;
        g76 g76Var;
        if (ek1Var instanceof ts1) {
            ts1Var = (ts1) ek1Var;
            int i = ts1Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ts1Var.l0 = i - Integer.MIN_VALUE;
            } else {
                ts1Var = new ts1(this, ek1Var);
            }
        }
        Object objA = ts1Var.j0;
        int i2 = ts1Var.l0;
        ys1 ys1Var = this.k0;
        byte b = 1;
        ek1 ek1Var2 = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objA);
            lj8VarB = ys1Var.b();
            if (lj8VarB instanceof ui9) {
                qi0.p("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                return null;
            }
            n58 n58VarB = b();
            ts1Var.i0 = lj8VarB;
            ts1Var.h0 = z;
            ts1Var.l0 = 1;
            objA = n58VarB.a();
            if (objA != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objA);
                g76Var = (g76) objA;
                lj8 lj8Var = (lj8) g76Var.X;
                if (((Boolean) g76Var.Y).booleanValue()) {
                }
                return lj8Var;
            }
            if (i2 != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA);
            g76Var = (g76) objA;
            lj8 lj8Var2 = (lj8) g76Var.X;
            if (((Boolean) g76Var.Y).booleanValue()) {
                ys1Var.c(lj8Var2);
            }
            return lj8Var2;
        }
        z = ts1Var.h0;
        lj8VarB = ts1Var.i0;
        x32.R(objA);
        int iIntValue = ((Number) objA).intValue();
        boolean z2 = lj8VarB instanceof sr1;
        int i3 = z2 ? ((sr1) lj8VarB).a : -1;
        if (z2 && iIntValue == i3) {
            return lj8VarB;
        }
        if (z) {
            n58 n58VarB2 = b();
            kd kdVar = new kd(this, ek1Var2, b);
            ts1Var.i0 = null;
            ts1Var.l0 = 2;
            objA = n58VarB2.b(kdVar, ts1Var);
        } else {
            n58 n58VarB3 = b();
            us1 us1Var = new us1(this, i3, ek1Var2, (byte) 0);
            ts1Var.i0 = null;
            ts1Var.l0 = 3;
            objA = n58VarB3.c(us1Var, ts1Var);
        }
        return jm1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x012d, code lost:
    
        if (r0 != r10) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00df A[Catch: nm1 -> 0x009f, TryCatch #2 {nm1 -> 0x009f, blocks: (B:37:0x009a, B:69:0x0130, B:42:0x00a6, B:66:0x0115, B:45:0x00b1, B:61:0x00fa, B:48:0x00b8, B:56:0x00df, B:57:0x00e3, B:52:0x00c3, B:63:0x0106), top: B:76:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(boolean z, fk1 fk1Var) {
        vs1 vs1Var;
        xs1 xs1Var;
        Integer numA;
        Object obj;
        int i;
        Throwable th;
        nm1 nm1Var;
        ad7 ad7Var;
        yc7 yc7Var;
        if (fk1Var instanceof vs1) {
            vs1Var = (vs1) fk1Var;
            int i2 = vs1Var.o0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vs1Var.o0 = i2 - Integer.MIN_VALUE;
            } else {
                vs1Var = new vs1(this, fk1Var);
            }
        }
        vs1 vs1Var2 = vs1Var;
        Object objA = vs1Var2.m0;
        int i3 = vs1Var2.o0;
        byte b = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            switch (i3) {
                case 0:
                    xs1Var = this;
                    x32.R(objA);
                    int i4 = 3;
                    if (!z) {
                        n58 n58VarB = xs1Var.b();
                        vs1Var2.h0 = z;
                        vs1Var2.o0 = 3;
                        objA = n58VarB.a();
                        if (objA != jm1Var) {
                            int iIntValue = ((Number) objA).intValue();
                            n58 n58VarB2 = xs1Var.b();
                            us1 us1Var = new us1(xs1Var, iIntValue, ek1Var, b);
                            vs1Var2.h0 = z;
                            vs1Var2.o0 = 4;
                            objA = n58VarB2.c(us1Var, vs1Var2);
                            break;
                        }
                    } else {
                        vs1Var2.h0 = z;
                        vs1Var2.o0 = 1;
                        objA = ((yo2) xs1Var.m0.getValue()).a(new pr(i4, ek1Var, (byte) 9), vs1Var2);
                        if (objA != jm1Var) {
                            int iHashCode = objA != null ? objA.hashCode() : 0;
                            n58 n58VarB3 = xs1Var.b();
                            vs1Var2.i0 = objA;
                            vs1Var2.h0 = z;
                            vs1Var2.l0 = iHashCode;
                            vs1Var2.o0 = 2;
                            numA = n58VarB3.a();
                            if (numA == jm1Var) {
                                obj = objA;
                                objA = numA;
                                i = iHashCode;
                                return new sr1(i, ((Number) objA).intValue(), obj);
                            }
                        }
                    }
                    return jm1Var;
                case 1:
                    xs1Var = this;
                    z = vs1Var2.h0;
                    x32.R(objA);
                    if (objA != null) {
                    }
                    n58 n58VarB32 = xs1Var.b();
                    vs1Var2.i0 = objA;
                    vs1Var2.h0 = z;
                    vs1Var2.l0 = iHashCode;
                    vs1Var2.o0 = 2;
                    numA = n58VarB32.a();
                    if (numA == jm1Var) {
                    }
                    break;
                case 2:
                    i = vs1Var2.l0;
                    boolean z2 = vs1Var2.h0;
                    obj = vs1Var2.i0;
                    x32.R(objA);
                    return new sr1(i, ((Number) objA).intValue(), obj);
                case 3:
                    xs1Var = this;
                    z = vs1Var2.h0;
                    x32.R(objA);
                    int iIntValue2 = ((Number) objA).intValue();
                    n58 n58VarB22 = xs1Var.b();
                    us1 us1Var2 = new us1(xs1Var, iIntValue2, ek1Var, b);
                    vs1Var2.h0 = z;
                    vs1Var2.o0 = 4;
                    objA = n58VarB22.c(us1Var2, vs1Var2);
                    break;
                case 4:
                    boolean z3 = vs1Var2.h0;
                    x32.R(objA);
                    return (sr1) objA;
                case 5:
                    boolean z4 = vs1Var2.h0;
                    ad7 ad7Var2 = (ad7) vs1Var2.k0;
                    ad7 ad7Var3 = vs1Var2.j0;
                    nm1 nm1Var2 = (nm1) vs1Var2.i0;
                    x32.R(objA);
                    ad7Var2.X = objA;
                    yc7 yc7Var2 = new yc7();
                    try {
                        f10 f10Var = new f10((Object) ad7Var3, (Object) this, (Object) yc7Var2, ek1Var, (byte) 2);
                        vs1Var2.i0 = nm1Var2;
                        vs1Var2.j0 = ad7Var3;
                        vs1Var2.k0 = yc7Var2;
                        vs1Var2.o0 = 6;
                        if ((z4 ? f10Var.b(vs1Var2) : b().b(new al0(f10Var, ek1Var, b), vs1Var2)) != jm1Var) {
                            ad7Var = ad7Var3;
                            yc7Var = yc7Var2;
                            Object obj2 = ad7Var.X;
                            return new sr1(obj2 != null ? obj2.hashCode() : 0, yc7Var.X, obj2);
                        }
                        return jm1Var;
                    } catch (Throwable th2) {
                        th = th2;
                        nm1Var = nm1Var2;
                        x32.e(nm1Var, th);
                        throw nm1Var;
                    }
                case 6:
                    yc7Var = (yc7) vs1Var2.k0;
                    ad7Var = vs1Var2.j0;
                    nm1Var = (nm1) vs1Var2.i0;
                    try {
                        x32.R(objA);
                        Object obj22 = ad7Var.X;
                        return new sr1(obj22 != null ? obj22.hashCode() : 0, yc7Var.X, obj22);
                    } catch (Throwable th3) {
                        th = th3;
                        x32.e(nm1Var, th);
                        throw nm1Var;
                    }
                default:
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (nm1 e) {
            ad7 ad7Var4 = new ad7();
            vs1Var2.i0 = e;
            vs1Var2.j0 = ad7Var4;
            vs1Var2.k0 = ad7Var4;
            vs1Var2.h0 = z;
            vs1Var2.o0 = 5;
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, boolean z, fk1 fk1Var) {
        ws1 ws1Var;
        yc7 yc7Var;
        if (fk1Var instanceof ws1) {
            ws1Var = (ws1) fk1Var;
            int i = ws1Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ws1Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ws1Var = new ws1(this, fk1Var);
            }
        }
        Object obj2 = ws1Var.i0;
        int i2 = ws1Var.k0;
        if (i2 == 0) {
            x32.R(obj2);
            yc7 yc7Var2 = new yc7();
            yo2 yo2Var = (yo2) this.m0.getValue();
            yn ynVar = new yn(yc7Var2, this, obj, z, (ek1) null);
            ws1Var.h0 = yc7Var2;
            ws1Var.k0 = 1;
            Object objB = yo2Var.b(ynVar, ws1Var);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
            yc7Var = yc7Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yc7Var = ws1Var.h0;
            x32.R(obj2);
        }
        return new Integer(yc7Var.X);
    }

    @Override // defpackage.is1
    public final js2 j() {
        return this.Z;
    }

    @Override // defpackage.is1
    public final Object t(v13 v13Var, fk1 fk1Var) {
        bl9 bl9Var = (bl9) fk1Var.z().k0(n69.l0);
        if (bl9Var != null) {
            bl9Var.a(this);
        }
        return rr5.x0(new bl9(bl9Var, this), new m0((Object) this, (Object) v13Var, (ek1) null, (byte) 21), fk1Var);
    }
}
