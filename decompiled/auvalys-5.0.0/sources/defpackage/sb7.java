package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sb7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ za7 l0;
    public final /* synthetic */ bq m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb7(bq bqVar, za7 za7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = bqVar;
        this.l0 = za7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((sb7) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.m0;
        za7 za7Var = this.l0;
        switch (b) {
            case 0:
                sb7 sb7Var = new sb7(bqVar, za7Var, ek1Var);
                sb7Var.k0 = obj;
                return sb7Var;
            default:
                sb7 sb7Var2 = new sb7(za7Var, bqVar, ek1Var);
                sb7Var2.k0 = obj;
                return sb7Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object objV;
        byte b = this.i0;
        bq bqVar = this.m0;
        jm1 jm1Var = jm1.X;
        za7 za7Var = this.l0;
        za7 za7Var2 = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                dj9 dj9Var = dj9.a;
                try {
                    if (!z) {
                        x32.R(obj);
                        ya7 ya7VarY = bqVar.a().y();
                        long j = za7Var.a;
                        this.k0 = null;
                        this.j0 = true;
                        Object objV2 = sd0.V(this, new y5(j, (byte) 20), ya7VarY.a, false, true);
                        if (objV2 != jm1Var) {
                            objV2 = dj9Var;
                        }
                        if (objV2 == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable unused) {
                }
                return dj9Var;
            default:
                boolean z2 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!z2) {
                    x32.R(obj);
                    ya7 ya7VarY2 = bqVar.a().y();
                    this.k0 = null;
                    this.j0 = true;
                    objV = sd0.V(this, new y97(ya7VarY2, za7Var, (byte) 2), ya7VarY2.a, false, true);
                    if (objV == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return za7Var2;
                    }
                    x32.R(obj);
                    objV = obj;
                }
                tg7Var = new Long(((Number) objV).longValue());
                Object l = new Long(0L);
                if (tg7Var instanceof tg7) {
                    tg7Var = l;
                }
                long jLongValue = ((Number) tg7Var).longValue();
                long j2 = za7Var.b;
                String str = za7Var.c;
                String str2 = za7Var.d;
                String str3 = za7Var.e;
                String str4 = za7Var.f;
                String str5 = za7Var.g;
                String str6 = za7Var.h;
                String str7 = za7Var.i;
                String str8 = za7Var.j;
                String str9 = za7Var.k;
                String str10 = za7Var.l;
                String str11 = za7Var.m;
                String str12 = za7Var.n;
                String str13 = za7Var.o;
                str.getClass();
                str2.getClass();
                za7Var2 = new za7(jLongValue, j2, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13);
                return za7Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb7(za7 za7Var, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = za7Var;
        this.m0 = bqVar;
    }
}
