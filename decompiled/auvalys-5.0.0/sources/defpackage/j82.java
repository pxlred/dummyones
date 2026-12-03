package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j82 extends sg7 implements v13 {
    public final /* synthetic */ byte Z;
    public xc7 h0;
    public byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ h13 k0;
    public final /* synthetic */ v13 l0;
    public final /* synthetic */ f13 m0;
    public final /* synthetic */ f13 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j82(h13 h13Var, v13 v13Var, f13 f13Var, f13 f13Var2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.Z = b;
        this.k0 = h13Var;
        this.l0 = v13Var;
        this.m0 = f13Var;
        this.n0 = f13Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.Z;
        dj9 dj9Var = dj9.a;
        bu8 bu8Var = (bu8) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((j82) o(ek1Var, bu8Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.Z) {
            case 0:
                j82 j82Var = new j82(this.k0, this.l0, this.m0, this.n0, ek1Var, (byte) 0);
                j82Var.j0 = obj;
                return j82Var;
            default:
                j82 j82Var2 = new j82(this.k0, this.l0, this.m0, this.n0, ek1Var, (byte) 1);
                j82Var2.j0 = obj;
                return j82Var2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
    
        if (r0 == r10) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0148, code lost:
    
        if (r0 == r10) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0122  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        bu8 bu8Var;
        Object objB;
        Object objG;
        bu8 bu8Var2;
        xc7 xc7Var;
        rn6 rn6Var;
        Object objI0;
        bu8 bu8Var3;
        Object objB2;
        Object objK;
        bu8 bu8Var4;
        xc7 xc7Var2;
        rn6 rn6Var2;
        Object objG0;
        byte b = this.Z;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.n0;
        f13 f13Var2 = this.m0;
        h13 h13Var = this.k0;
        jm1 jm1Var = jm1.X;
        v13 v13Var = this.l0;
        switch (b) {
            case 0:
                byte b2 = this.i0;
                if (b2 == 0) {
                    x32.R(obj);
                    bu8Var = (bu8) this.j0;
                    this.j0 = bu8Var;
                    this.i0 = (byte) 1;
                    objB = ly8.b(bu8Var, this, 2);
                    if (objB != jm1Var) {
                    }
                    break;
                } else if (b2 == 1) {
                    bu8Var = (bu8) this.j0;
                    x32.R(obj);
                    objB = obj;
                } else if (b2 == 2) {
                    xc7Var = this.h0;
                    bu8 bu8Var5 = (bu8) this.j0;
                    x32.R(obj);
                    bu8Var2 = bu8Var5;
                    objG = obj;
                    rn6Var = (rn6) objG;
                    if (rn6Var == null) {
                        h13Var.b(new dy5(rn6Var.c));
                        v13Var.l(rn6Var, new Float(xc7Var.X));
                        long j = rn6Var.a;
                        i82 i82Var = new i82(v13Var, (byte) 0);
                        this.j0 = null;
                        this.h0 = null;
                        this.i0 = (byte) 3;
                        objI0 = kz7.i0(bu8Var2, j, i82Var, this);
                        break;
                    }
                } else if (b2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objI0 = obj;
                    if (!((Boolean) objI0).booleanValue()) {
                        f13Var.a();
                        break;
                    } else {
                        f13Var2.a();
                        break;
                    }
                }
                rn6 rn6Var3 = (rn6) objB;
                xc7 xc7Var3 = new xc7();
                long j2 = rn6Var3.a;
                int i = rn6Var3.i;
                sk1 sk1Var = new sk1(xc7Var3, (byte) 1);
                this.j0 = bu8Var;
                this.h0 = xc7Var3;
                this.i0 = (byte) 2;
                objG = kz7.G(bu8Var, j2, i, sk1Var, this);
                if (objG != jm1Var) {
                    bu8Var2 = bu8Var;
                    xc7Var = xc7Var3;
                    rn6Var = (rn6) objG;
                    if (rn6Var == null) {
                    }
                }
                break;
            default:
                byte b3 = this.i0;
                if (b3 == 0) {
                    x32.R(obj);
                    bu8Var3 = (bu8) this.j0;
                    this.j0 = bu8Var3;
                    this.i0 = (byte) 1;
                    objB2 = ly8.b(bu8Var3, this, 2);
                    if (objB2 != jm1Var) {
                    }
                    break;
                } else if (b3 == 1) {
                    bu8Var3 = (bu8) this.j0;
                    x32.R(obj);
                    objB2 = obj;
                } else if (b3 == 2) {
                    xc7Var2 = this.h0;
                    bu8 bu8Var6 = (bu8) this.j0;
                    x32.R(obj);
                    bu8Var4 = bu8Var6;
                    objK = obj;
                    rn6Var2 = (rn6) objK;
                    if (rn6Var2 == null) {
                        h13Var.b(new dy5(rn6Var2.c));
                        v13Var.l(rn6Var2, new Float(xc7Var2.X));
                        long j3 = rn6Var2.a;
                        i82 i82Var2 = new i82(v13Var, (byte) 1);
                        this.j0 = null;
                        this.h0 = null;
                        this.i0 = (byte) 3;
                        objG0 = kz7.G0(bu8Var4, j3, i82Var2, this);
                        break;
                    }
                } else if (b3 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objG0 = obj;
                    if (!((Boolean) objG0).booleanValue()) {
                        f13Var.a();
                        break;
                    } else {
                        f13Var2.a();
                        break;
                    }
                }
                rn6 rn6Var4 = (rn6) objB2;
                xc7 xc7Var4 = new xc7();
                long j4 = rn6Var4.a;
                int i2 = rn6Var4.i;
                sk1 sk1Var2 = new sk1(xc7Var4, (byte) 2);
                this.j0 = bu8Var3;
                this.h0 = xc7Var4;
                this.i0 = (byte) 2;
                objK = kz7.K(bu8Var3, j4, i2, sk1Var2, this);
                if (objK != jm1Var) {
                    bu8Var4 = bu8Var3;
                    xc7Var2 = xc7Var4;
                    rn6Var2 = (rn6) objK;
                    if (rn6Var2 == null) {
                    }
                }
                break;
        }
        return dj9Var;
    }
}
