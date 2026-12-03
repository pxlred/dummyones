package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public byte k0;
    public final /* synthetic */ boolean l0;
    public Object m0;
    public Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(boolean z, um umVar, fj6 fj6Var, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = z;
        this.m0 = umVar;
        this.n0 = fj6Var;
        this.o0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((c8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        boolean z = this.l0;
        Object obj2 = this.o0;
        switch (b) {
            case 0:
                return new c8((bq) obj2, ek1Var, z);
            case 1:
                return new c8(this.l0, (um) this.m0, (fj6) this.n0, (zq5) obj2, ek1Var);
            default:
                return new c8((bq) obj2, this.j0, z, ek1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
    
        if (r2 == r8) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0105, code lost:
    
        if (r2.g(r13, r4) == r8) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0184  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        mr5 mr5Var;
        bq bqVar;
        mr5 mr5Var2;
        mr5 mr5Var3;
        g8 g8Var;
        boolean zBooleanValue;
        fb3 fb3Var;
        bq bqVar2;
        Object objV;
        Object objA;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        boolean z = this.l0;
        Object obj2 = this.o0;
        jm1 jm1Var = jm1.X;
        byte b2 = 2;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                byte b3 = this.k0;
                try {
                    try {
                        if (b3 == 0) {
                            x32.R(obj);
                            or5 or5Var = g8.b;
                            bq bqVar3 = (bq) obj2;
                            this.m0 = or5Var;
                            this.n0 = bqVar3;
                            this.j0 = z;
                            this.k0 = (byte) 1;
                            if (or5Var.d(this) != jm1Var) {
                                mr5Var = or5Var;
                                bqVar = bqVar3;
                            }
                            return jm1Var;
                        }
                        if (b3 != 1) {
                            if (b3 != 2) {
                                if (b3 != 3) {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                mr5Var2 = (mr5) this.m0;
                                try {
                                    x32.R(obj);
                                    mr5Var2.j(null);
                                    return dj9Var;
                                } catch (Throwable th) {
                                    th = th;
                                    mr5Var2.j(null);
                                    throw th;
                                }
                            }
                            bqVar = (bq) this.n0;
                            mr5Var3 = (mr5) this.m0;
                            try {
                                x32.R(obj);
                                g8Var = g8.a;
                                this.m0 = mr5Var3;
                                this.n0 = null;
                                this.k0 = (byte) 3;
                                if (g8Var.d(bqVar, this) != jm1Var) {
                                    mr5Var2 = mr5Var3;
                                    mr5Var2.j(null);
                                    return dj9Var;
                                }
                                return jm1Var;
                            } catch (Throwable th2) {
                                th = th2;
                                mr5Var2 = mr5Var3;
                                mr5Var2.j(null);
                                throw th;
                            }
                        }
                        z = this.j0;
                        bqVar = (bq) this.n0;
                        mr5Var = (mr5) this.m0;
                        x32.R(obj);
                        rw8 rw8Var = rw8.a;
                        this.m0 = mr5Var;
                        this.n0 = bqVar;
                        this.k0 = (byte) 2;
                        if (rw8Var.d(bqVar, z, this) != jm1Var) {
                            mr5Var3 = mr5Var;
                            g8Var = g8.a;
                            this.m0 = mr5Var3;
                            this.n0 = null;
                            this.k0 = (byte) 3;
                            if (g8Var.d(bqVar, this) != jm1Var) {
                            }
                        }
                        return jm1Var;
                    } catch (Throwable th3) {
                        th = th3;
                        mr5Var2 = mr5Var;
                        mr5Var2.j(null);
                        throw th;
                    }
                } finally {
                    g8.c.set(false);
                }
            case 1:
                zq5 zq5Var = (zq5) obj2;
                byte b4 = this.k0;
                if (b4 == 0) {
                    x32.R(obj);
                    Boolean bool = (Boolean) zq5Var.getValue();
                    if (bool == null) {
                        return dj9Var;
                    }
                    zBooleanValue = bool.booleanValue();
                    if (z) {
                        um umVar = (um) this.m0;
                        Float f = new Float(1.0f);
                        zg9 zg9VarH0 = rw.h0(zBooleanValue ? 160 : 700, 0, null, 6);
                        this.j0 = zBooleanValue;
                        this.k0 = (byte) 1;
                        if (um.b(umVar, f, zg9VarH0, null, null, this, 12) != jm1Var) {
                            return dj9Var;
                        }
                    } else {
                        fj6 fj6Var = (fj6) this.n0;
                        if (fj6Var == null) {
                            return dj9Var;
                        }
                        m6 m6VarO = m52.O(new an(fj6Var, (byte) 1));
                        b7 b7Var = new b7(b2, ek1Var, b2);
                        this.j0 = zBooleanValue;
                        this.k0 = (byte) 2;
                        if (y12.V(m6VarO, b7Var, this) != jm1Var) {
                        }
                    }
                    return jm1Var;
                }
                if (b4 == 1) {
                    x32.R(obj);
                    return dj9Var;
                }
                if (b4 != 2) {
                    if (b4 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    zq5Var.setValue(Boolean.TRUE);
                    return dj9Var;
                }
                zBooleanValue = this.j0;
                x32.R(obj);
                um umVar2 = (um) this.m0;
                Float f2 = new Float(0.0f);
                this.j0 = zBooleanValue;
                this.k0 = (byte) 3;
                break;
            default:
                byte b5 = this.k0;
                if (b5 == 0) {
                    x32.R(obj);
                    fb3Var = fb3.a;
                    bqVar2 = (bq) obj2;
                    if (!this.j0 && !z) {
                        f6 f6VarC = bqVar2.a().C();
                        this.m0 = fb3Var;
                        this.n0 = bqVar2;
                        this.k0 = (byte) 1;
                        objV = sd0.V(this, new a6((byte) 4), f6VarC.a, true, false);
                        break;
                    }
                    this.m0 = null;
                    this.n0 = null;
                    this.k0 = (byte) 2;
                    fb3 fb3Var2 = fb3.a;
                    objA = fb3Var.a(bqVar2, z, this);
                    if (objA != jm1Var) {
                        return objA;
                    }
                    return jm1Var;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bqVar2 = (bq) this.n0;
                fb3Var = (fb3) this.m0;
                x32.R(obj);
                objV = obj;
                z = ((Boolean) objV).booleanValue() ? false : true;
                this.m0 = null;
                this.n0 = null;
                this.k0 = (byte) 2;
                fb3 fb3Var22 = fb3.a;
                objA = fb3Var.a(bqVar2, z, this);
                if (objA != jm1Var) {
                }
                return jm1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(bq bqVar, boolean z, boolean z2, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = bqVar;
        this.j0 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(bq bqVar, ek1 ek1Var, boolean z) {
        super(2, ek1Var);
        this.o0 = bqVar;
        this.l0 = z;
    }
}
