package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lu0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ long k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu0(long j, r17 r17Var, lu1 lu1Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 4;
        this.k0 = j;
        this.l0 = r17Var;
        this.m0 = lu1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((lu0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        switch (b) {
            case 0:
                lu0 lu0Var = new lu0(this.k0, (nu0) obj2, ek1Var);
                lu0Var.l0 = obj;
                return lu0Var;
            case 1:
                return new lu0((byte) 1, this.k0, ek1Var, (v61) this.l0, (bq) obj2);
            case 2:
                lu0 lu0Var2 = new lu0(obj2, this.k0, ek1Var, (byte) 2);
                lu0Var2.l0 = obj;
                return lu0Var2;
            case 3:
                lu0 lu0Var3 = new lu0(obj2, this.k0, ek1Var, (byte) 3);
                lu0Var3.l0 = obj;
                return lu0Var3;
            case 4:
                return new lu0(this.k0, (r17) this.l0, (lu1) obj2, ek1Var);
            case 5:
                lu0 lu0Var4 = new lu0(obj2, this.k0, ek1Var, (byte) 5);
                lu0Var4.l0 = obj;
                return lu0Var4;
            case 6:
                return new lu0((byte) 6, this.k0, ek1Var, (i68) this.l0, (j68) obj2);
            default:
                return new lu0((x89) this.l0, (h13) obj2, this.k0, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Exception {
        Object objX0;
        Object tg7Var;
        Object objV;
        Object objB;
        byte b = this.i0;
        Object obj2 = dj9.a;
        long j = this.k0;
        Object obj3 = this.m0;
        jm1 jm1Var = jm1.X;
        byte b2 = 1;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                im1 im1Var = (im1) this.l0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    Log.d("CXCP", "Finalizing " + im1Var + " in " + ta2.k(j));
                    this.l0 = null;
                    this.j0 = true;
                    if (s38.A0(j, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                int i = nu0.D;
                ww1 ww1Var = ta2.Y;
                ((nu0) obj3).m(o32.b0(0, xa2.MILLISECONDS));
                return obj2;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    long jC = v62.C(((v61) this.l0).a - j, 1000L, 86400000L);
                    this.j0 = true;
                    if (s38.z0(jC, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                q41.a.c((bq) obj3);
                return obj2;
            case 2:
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return obj2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                im1 im1Var2 = (im1) this.l0;
                x13 x13Var = ((c92) obj3).Q0;
                dy5 dy5Var = new dy5(j);
                this.j0 = true;
                return x13Var.d(im1Var2, dy5Var, this) == jm1Var ? jm1Var : obj2;
            case 3:
                boolean z4 = this.j0;
                try {
                    if (!z4) {
                        x32.R(obj);
                        ua3 ua3VarR = ((bq) obj3).a().r();
                        this.l0 = null;
                        this.j0 = true;
                        Object objV2 = sd0.V(this, new y5(j, (byte) 8), ua3VarR.a, false, true);
                        if (objV2 != jm1Var) {
                            objV2 = obj2;
                        }
                        if (objV2 == jm1Var) {
                            obj2 = jm1Var;
                        }
                    } else {
                        if (!z4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return obj2;
                } catch (Throwable unused) {
                    return obj2;
                }
            case 4:
                r17 r17Var = (r17) this.l0;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    ys5 ys5Var = new ys5((Object) r17Var, obj3, ek1Var, (byte) 15);
                    this.j0 = true;
                    objX0 = rr5.x0(mw1Var, ys5Var, this);
                    if (objX0 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX0 = obj;
                }
                ax5 ax5Var = (ax5) objX0;
                if (j != r17Var.d) {
                    return obj2;
                }
                yf6.o.m(ax5Var);
                return obj2;
            case 5:
                boolean z6 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!z6) {
                    x32.R(obj);
                    ya7 ya7VarY = ((xa7) obj3).b.a().y();
                    this.l0 = null;
                    this.j0 = true;
                    objV = sd0.V(this, new y5(j, (byte) 19), ya7VarY.a, true, false);
                    if (objV == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objV = obj;
                }
                tg7Var = (za7) objV;
                if (!(tg7Var instanceof tg7)) {
                    return tg7Var;
                }
                return null;
            case 6:
                j68 j68Var = (j68) obj3;
                i68 i68Var = (i68) this.l0;
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    um umVar = i68Var.a;
                    us3 us3Var = new us3(j);
                    zg9 zg9Var = j68Var.t0;
                    this.j0 = true;
                    objB = um.b(umVar, us3Var, zg9Var, null, null, this, 12);
                    if (objB == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objB = obj;
                }
                mo moVar = ((oo) objB).b;
                return obj2;
            default:
                boolean z8 = this.j0;
                if (z8) {
                    if (z8) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                x89 x89Var = (x89) this.l0;
                n09 n09Var = new n09(rr5.v(x89Var.b, x89Var.d, new qg5((h13) obj3, ek1Var, (byte) 7), 2), ek1Var, b2);
                this.j0 = true;
                Object objX = c0a.x(s38.c1(j), n09Var, this);
                return objX == jm1Var ? jm1Var : objX;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu0(long j, nu0 nu0Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.k0 = j;
        this.m0 = nu0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lu0(byte b, long j, ek1 ek1Var, Object obj, Object obj2) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = j;
        this.m0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu0(x89 x89Var, h13 h13Var, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 7;
        this.l0 = x89Var;
        this.m0 = h13Var;
        this.k0 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lu0(Object obj, long j, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.k0 = j;
    }
}
