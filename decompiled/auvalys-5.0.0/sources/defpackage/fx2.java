package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fx2 extends sg7 implements v13 {
    public final /* synthetic */ byte Z;
    public byte h0;
    public /* synthetic */ Object i0;
    public Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fx2(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.Z = b;
        this.j0 = obj;
        this.k0 = obj2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.Z;
        dj9 dj9Var = dj9.a;
        bu8 bu8Var = (bu8) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((fx2) o(ek1Var, bu8Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.Z;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                fx2 fx2Var = new fx2((zl1) this.j0, (v13) obj2, ek1Var, (byte) 0);
                fx2Var.i0 = obj;
                return fx2Var;
            case 1:
                fx2 fx2Var2 = new fx2((o49) obj2, ek1Var);
                fx2Var2.i0 = obj;
                return fx2Var2;
            case 2:
                fx2 fx2Var3 = new fx2((pv7) this.j0, (ru7) obj2, ek1Var, (byte) 2);
                fx2Var3.i0 = obj;
                return fx2Var3;
            default:
                fx2 fx2Var4 = new fx2((kn6) this.j0, (ad7) obj2, ek1Var, (byte) 3);
                fx2Var4.i0 = obj;
                return fx2Var4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b0, code lost:
    
        if (r4 == r7) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012c, code lost:
    
        if (r0 == r7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0184, code lost:
    
        if (r4 == r7) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x019d, code lost:
    
        if (r5 != r7) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0205 A[PHI: r5
      0x0205: PHI (r5v4 ??) = (r5v36 ??), (r5v37 ??), (r5v6 ??), (r5v38 ??) binds: [B:119:0x0232, B:114:0x0221, B:107:0x0204, B:99:0x01ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x020b A[Catch: CancellationException -> 0x01f2, TRY_ENTER, TryCatch #0 {CancellationException -> 0x01f2, blocks: (B:110:0x020b, B:113:0x0219, B:99:0x01ee, B:104:0x01f9), top: B:124:0x01d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[PHI: r0 r5 r6
      0x0055: PHI (r0v45 bu8) = (r0v48 bu8), (r0v51 bu8) binds: [B:13:0x0052, B:10:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r5v25 java.lang.Object) = (r5v33 java.lang.Object), (r5v34 java.lang.Object) binds: [B:13:0x0052, B:10:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r6v3 java.lang.Object) = (r6v9 java.lang.Object), (r6v13 java.lang.Object) binds: [B:13:0x0052, B:10:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Type inference failed for: r5v0, types: [dj9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x0221 -> B:108:0x0205). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x0232 -> B:108:0x0205). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b0 -> B:35:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x019d -> B:81:0x01a1). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        bu8 bu8Var;
        Object objJ;
        bu8 bu8Var2;
        bu8 bu8Var3;
        Object objB;
        bu8 bu8Var4;
        rn6 rn6Var;
        Object objD;
        bu8 bu8Var5;
        Object objC;
        Object objF;
        bu8 bu8Var6;
        Object objD2;
        Object obj2;
        int size;
        int i;
        Object obj3;
        byte b = this.Z;
        kn6 kn6Var = kn6.Y;
        kn6 kn6Var2 = kn6.Z;
        bu8 bu8Var7 = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj4 = this.k0;
        switch (b) {
            case 0:
                zl1 zl1Var = (zl1) this.j0;
                byte b2 = this.h0;
                try {
                } catch (CancellationException e) {
                    if (!y12.k0(zl1Var)) {
                        throw e;
                    }
                    this.i0 = bu8Var7;
                    this.h0 = (byte) 3;
                    Object objJ2 = n72.j(bu8Var7, kn6Var2, this);
                    bu8Var7 = bu8Var7;
                    if (objJ2 != jm1Var) {
                    }
                }
                if (b2 == 0) {
                    x32.R(obj);
                    bu8Var2 = (bu8) this.i0;
                } else {
                    if (b2 == 1) {
                        bu8 bu8Var8 = (bu8) this.i0;
                        x32.R(obj);
                        bu8Var = bu8Var8;
                        this.i0 = bu8Var;
                        this.h0 = (byte) 2;
                        objJ = n72.j(bu8Var, kn6Var2, this);
                        bu8Var7 = bu8Var;
                        if (objJ != jm1Var) {
                        }
                        return jm1Var;
                    }
                    if (b2 == 2) {
                        bu8 bu8Var9 = (bu8) this.i0;
                        x32.R(obj);
                        bu8Var7 = bu8Var9;
                        if (y12.k0(zl1Var)) {
                            this.i0 = bu8Var7;
                            this.h0 = (byte) 1;
                            Object objL = ((v13) obj4).l(bu8Var7, this);
                            bu8Var = bu8Var7;
                            if (objL != jm1Var) {
                                this.i0 = bu8Var;
                                this.h0 = (byte) 2;
                                objJ = n72.j(bu8Var, kn6Var2, this);
                                bu8Var7 = bu8Var;
                                if (objJ != jm1Var) {
                                    if (y12.k0(zl1Var)) {
                                        return bu8Var7;
                                    }
                                }
                            }
                            return jm1Var;
                        }
                    } else {
                        if (b2 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        bu8Var2 = (bu8) this.i0;
                        x32.R(obj);
                    }
                }
                bu8Var7 = bu8Var2;
                if (y12.k0(zl1Var)) {
                }
            case 1:
                o49 o49Var = (o49) obj4;
                byte b3 = this.h0;
                if (b3 == 0) {
                    x32.R(obj);
                    bu8Var3 = (bu8) this.i0;
                    this.i0 = bu8Var3;
                    this.h0 = (byte) 1;
                    objB = ly8.b(bu8Var3, this, 2);
                    break;
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        rn6Var = (rn6) this.j0;
                        bu8Var4 = (bu8) this.i0;
                        x32.R(obj);
                        objD = obj;
                        List list = ((jn6) objD).a;
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            rn6 rn6Var2 = (rn6) list.get(i2);
                            if (qn6.a(rn6Var2.a, rn6Var.a) && rn6Var2.d) {
                                this.i0 = bu8Var4;
                                this.j0 = rn6Var;
                                this.h0 = (byte) 2;
                                objD = bu8Var4.d(kn6Var, this);
                                break;
                            }
                        }
                        o49Var.c();
                        return bu8Var7;
                    }
                    bu8Var3 = (bu8) this.i0;
                    x32.R(obj);
                    objB = obj;
                }
                rn6 rn6Var3 = (rn6) objB;
                long j = rn6Var3.c;
                o49Var.d();
                bu8Var4 = bu8Var3;
                rn6Var = rn6Var3;
                this.i0 = bu8Var4;
                this.j0 = rn6Var;
                this.h0 = (byte) 2;
                objD = bu8Var4.d(kn6Var, this);
                break;
            case 2:
                byte b4 = this.h0;
                if (b4 == 0) {
                    x32.R(obj);
                    bu8Var5 = (bu8) this.i0;
                    this.i0 = bu8Var5;
                    this.h0 = (byte) 1;
                    a92 a92Var = ly8.a;
                    objC = ly8.c(bu8Var5, kn6Var, this);
                    if (objC != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b4 != 1) {
                    if (b4 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objF = obj;
                    if (!((Boolean) objF).booleanValue() && ((pv7) this.j0).g() == null) {
                        ((ru7) obj4).a();
                    }
                    return bu8Var7;
                }
                bu8Var5 = (bu8) this.i0;
                x32.R(obj);
                objC = obj;
                this.i0 = null;
                this.h0 = (byte) 2;
                objF = kz7.F(bu8Var5, (rn6) objC, kn6.X, this);
                break;
            default:
                ad7 ad7Var = (ad7) obj4;
                byte b5 = this.h0;
                hy4 hy4Var = hy4.a;
                if (b5 == 0) {
                    x32.R(obj);
                    bu8Var6 = (bu8) this.i0;
                    obj3 = bu8Var7;
                    kn6 kn6Var3 = (kn6) this.j0;
                    this.i0 = bu8Var6;
                    this.h0 = (byte) 1;
                    objD2 = bu8Var6.d(kn6Var3, this);
                    obj2 = obj3;
                    if (objD2 != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b5 == 1) {
                    bu8Var6 = (bu8) this.i0;
                    x32.R(obj);
                    objD2 = obj;
                    obj2 = bu8Var7;
                    jn6 jn6Var = (jn6) objD2;
                    List list2 = jn6Var.a;
                    size = list2.size();
                    i = 0;
                    while (true) {
                        if (i >= size) {
                        }
                        i++;
                    }
                    return jm1Var;
                }
                if (b5 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bu8Var6 = (bu8) this.i0;
                x32.R(obj);
                Object objD3 = obj;
                Object obj5 = bu8Var7;
                List list3 = ((jn6) objD3).a;
                int size3 = list3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    if (((rn6) list3.get(i3)).c()) {
                        ad7Var.X = hy4Var;
                        return obj5;
                    }
                }
                obj3 = obj5;
                kn6 kn6Var32 = (kn6) this.j0;
                this.i0 = bu8Var6;
                this.h0 = (byte) 1;
                objD2 = bu8Var6.d(kn6Var32, this);
                obj2 = obj3;
                if (objD2 != jm1Var) {
                    jn6 jn6Var2 = (jn6) objD2;
                    List list22 = jn6Var2.a;
                    size = list22.size();
                    i = 0;
                    while (true) {
                        if (i >= size) {
                            obj5 = obj2;
                            ad7Var.X = new iy4((rn6) list22.get(0));
                        } else if (s22.r((rn6) list22.get(i))) {
                            i++;
                        } else if (jn6Var2.c != 2) {
                            int size4 = list22.size();
                            int i4 = 0;
                            Object obj6 = obj2;
                            while (i4 < size4) {
                                rn6 rn6Var4 = (rn6) list22.get(i4);
                                if (rn6Var4.c()) {
                                    obj5 = obj6;
                                } else {
                                    obj5 = obj6;
                                    if (!s22.P(rn6Var4, bu8Var6.i0.C0, bu8Var6.j())) {
                                        i4++;
                                        obj6 = obj5;
                                    }
                                }
                                ad7Var.X = hy4Var;
                            }
                            obj5 = obj6;
                            this.i0 = bu8Var6;
                            this.h0 = (byte) 2;
                            objD3 = bu8Var6.d(kn6Var2, this);
                            break;
                        } else {
                            ad7Var.X = jy4.a;
                            obj5 = obj2;
                        }
                    }
                }
                return jm1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx2(o49 o49Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.Z = (byte) 1;
        this.k0 = o49Var;
    }
}
