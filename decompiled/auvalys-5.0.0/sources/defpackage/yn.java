package defpackage;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yn extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public byte j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ boolean l0;
    public Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn(yc7 yc7Var, xs1 xs1Var, Object obj, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = yc7Var;
        this.o0 = xs1Var;
        this.p0 = obj;
        this.l0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((yn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((yn) o((ek1) obj2, (jp2) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        switch (b) {
            case 0:
                kj6 kj6Var = (kj6) this.p0;
                yn ynVar = new yn(this.l0, (ao) obj3, (String) obj2, kj6Var, ek1Var);
                ynVar.k0 = obj;
                return ynVar;
            default:
                yn ynVar2 = new yn((yc7) obj3, (xs1) obj2, this.p0, this.l0, ek1Var);
                ynVar2.k0 = obj;
                return ynVar2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01d9, code lost:
    
        if (r15 == r5) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01df, code lost:
    
        if (r15 != null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0081, code lost:
    
        if (r15 == r8) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x012f, code lost:
    
        if (r15 == r5) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018d A[PHI: r1
      0x018d: PHI (r1v7 java.util.Iterator) = (r1v3 java.util.Iterator), (r1v5 java.util.Iterator), (r1v8 java.util.Iterator) binds: [B:84:0x0186, B:98:0x01bf, B:104:0x01df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01bc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x01d9 -> B:103:0x01dd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x01bf -> B:85:0x018d). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws NoSuchAlgorithmException, IOException {
        Object tg7Var;
        boolean z;
        Iterator it;
        File file;
        Object tg7Var2;
        jp2 jp2Var;
        yc7 yc7Var;
        boolean z2 = false;
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                im1 im1Var = (im1) this.k0;
                jm1 jm1Var = jm1.X;
                byte b = this.j0;
                byte b2 = 4;
                byte b3 = 5;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (b == 0) {
                    x32.R(obj);
                    if (this.l0) {
                        k0 k0Var = new k0((ao) this.n0, (kj6) this.p0, ek1Var, b3);
                        this.k0 = im1Var;
                        this.j0 = (byte) 1;
                        obj = c0a.x(6000L, k0Var, this);
                        if (obj != jm1Var) {
                        }
                    } else {
                        ao aoVar = (ao) this.n0;
                        kj6 kj6Var = (kj6) this.p0;
                        is isVar = (is) aoVar.k;
                        this.k0 = im1Var;
                        this.m0 = null;
                        this.j0 = (byte) 3;
                        obj = isVar.e(kj6Var, this);
                        if (obj == jm1Var) {
                        }
                        tg7Var = (List) obj;
                        ge2 ge2Var = ge2.X;
                        z = tg7Var instanceof tg7;
                        Object obj2 = tg7Var;
                        if (z) {
                        }
                        it = ((List) obj2).iterator();
                        if (it.hasNext()) {
                        }
                    }
                    return jm1Var;
                }
                if (b == 1) {
                    x32.R(obj);
                } else {
                    if (b == 2) {
                        x32.R(obj);
                        file = (File) obj;
                        if (file == null) {
                            ao aoVar2 = (ao) this.n0;
                            String str = (String) this.o0;
                            synchronized (aoVar2) {
                                ((HashMap) aoVar2.j).put(str, new Long(System.currentTimeMillis() + 600000));
                            }
                            ao aoVar3 = (ao) this.n0;
                            kj6 kj6Var2 = (kj6) this.p0;
                            is isVar2 = (is) aoVar3.k;
                            this.k0 = im1Var;
                            this.m0 = null;
                            this.j0 = (byte) 3;
                            obj = isVar2.e(kj6Var2, this);
                            if (obj == jm1Var) {
                                return jm1Var;
                            }
                            tg7Var = (List) obj;
                            ge2 ge2Var2 = ge2.X;
                            z = tg7Var instanceof tg7;
                            Object obj22 = tg7Var;
                            if (z) {
                            }
                            it = ((List) obj22).iterator();
                            if (it.hasNext()) {
                            }
                        }
                        return file;
                    }
                    if (b == 3) {
                        x32.R(obj);
                        tg7Var = (List) obj;
                        ge2 ge2Var22 = ge2.X;
                        z = tg7Var instanceof tg7;
                        Object obj222 = tg7Var;
                        if (z) {
                            obj222 = ge2Var22;
                        }
                        it = ((List) obj222).iterator();
                        if (it.hasNext()) {
                        }
                    } else {
                        if (b == 4) {
                            it = (Iterator) this.m0;
                            try {
                                x32.R(obj);
                            } catch (Throwable th2) {
                                tg7Var2 = new tg7(th2);
                            }
                            tg7Var2 = (String) obj;
                            boolean z3 = tg7Var2 instanceof tg7;
                            Object obj3 = tg7Var2;
                            if (z3) {
                                obj3 = null;
                            }
                            String str2 = (String) obj3;
                            if (str2 != null) {
                                if (it.hasNext()) {
                                    return ao.l;
                                }
                                String str3 = (String) it.next();
                                is isVar3 = (is) ((ao) this.n0).k;
                                this.k0 = im1Var;
                                this.m0 = it;
                                this.j0 = (byte) 4;
                                obj = isVar3.f(str3, this);
                                if (obj == jm1Var) {
                                }
                                tg7Var2 = (String) obj;
                                boolean z32 = tg7Var2 instanceof tg7;
                                Object obj32 = tg7Var2;
                                if (z32) {
                                }
                                String str22 = (String) obj32;
                                if (str22 != null) {
                                    ao aoVar4 = (ao) this.n0;
                                    String str4 = (String) this.o0;
                                    m0 m0Var = new m0(aoVar4, str22, ek1Var, b2);
                                    this.k0 = im1Var;
                                    this.m0 = it;
                                    this.j0 = (byte) 5;
                                    obj = aoVar4.c(str4, m0Var, this);
                                    break;
                                }
                            }
                            return jm1Var;
                        }
                        if (b != 5) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it = (Iterator) this.m0;
                        x32.R(obj);
                        file = (File) obj;
                        break;
                    }
                }
                String str5 = (String) obj;
                if (str5 != null) {
                    ao aoVar5 = (ao) this.n0;
                    String str6 = (String) this.o0;
                    xn xnVar = new xn(str5, ek1Var, z2 ? 1 : 0);
                    this.k0 = im1Var;
                    this.m0 = null;
                    this.j0 = (byte) 2;
                    obj = aoVar5.c(str6, xnVar, this);
                    break;
                }
                return jm1Var;
            default:
                dj9 dj9Var = dj9.a;
                Object obj4 = this.p0;
                xs1 xs1Var = (xs1) this.o0;
                yc7 yc7Var2 = (yc7) this.n0;
                jm1 jm1Var2 = jm1.X;
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    jp2Var = (jp2) this.k0;
                    n58 n58VarB = xs1Var.b();
                    this.k0 = jp2Var;
                    this.m0 = yc7Var2;
                    this.j0 = (byte) 1;
                    Integer num = new Integer(((AtomicInteger) n58VarB.b.Y).incrementAndGet());
                    if (num != jm1Var2) {
                        obj = num;
                        yc7Var = yc7Var2;
                    }
                    return jm1Var2;
                }
                if (b4 != 1) {
                    if (b4 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    if (this.l0) {
                        xs1Var.k0.c(new sr1(obj4 != null ? obj4.hashCode() : 0, yc7Var2.X, obj4));
                    }
                    return dj9Var;
                }
                yc7Var = (yc7) this.m0;
                jp2Var = (jp2) this.k0;
                x32.R(obj);
                yc7Var.X = ((Number) obj).intValue();
                this.k0 = null;
                this.m0 = null;
                this.j0 = (byte) 2;
                if (!jp2Var.b.get()) {
                    Object objJ = t32.J(jp2Var.a, new ip2(jp2Var, obj4, null), this);
                    if (objJ != jm1Var2) {
                        objJ = dj9Var;
                        break;
                    }
                } else {
                    qi0.p("This scope has already been closed.");
                    return null;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn(boolean z, ao aoVar, String str, kj6 kj6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = z;
        this.n0 = aoVar;
        this.o0 = str;
        this.p0 = kj6Var;
    }
}
