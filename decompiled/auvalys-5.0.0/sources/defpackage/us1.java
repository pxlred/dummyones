package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class us1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public /* synthetic */ boolean k0;
    public final /* synthetic */ xs1 l0;
    public final /* synthetic */ int m0;
    public Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ us1(xs1 xs1Var, int i, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = xs1Var;
        this.m0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((us1) o(ek1Var, bool)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        int i = this.m0;
        xs1 xs1Var = this.l0;
        switch (b) {
            case 0:
                us1 us1Var = new us1(xs1Var, i, ek1Var, (byte) 0);
                us1Var.k0 = ((Boolean) obj).booleanValue();
                return us1Var;
            default:
                us1 us1Var2 = new us1(xs1Var, i, ek1Var, (byte) 1);
                us1Var2.k0 = ((Boolean) obj).booleanValue();
                return us1Var2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Throwable th;
        lj8 r67Var;
        boolean z;
        boolean z2;
        Object obj2;
        byte b = this.i0;
        int iIntValue = this.m0;
        jm1 jm1Var = jm1.X;
        xs1 xs1Var = this.l0;
        switch (b) {
            case 0:
                boolean z3 = this.j0;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        n58 n58VarB = xs1Var.b();
                        this.n0 = th;
                        this.k0 = z3;
                        this.j0 = (byte) 2;
                        Integer numA = n58VarB.a();
                        if (numA == jm1Var) {
                            return jm1Var;
                        }
                        obj = numA;
                        th = th;
                        z3 = z3;
                    }
                }
                if (z3 == 0) {
                    x32.R(obj);
                    boolean z4 = this.k0;
                    this.k0 = z4;
                    this.j0 = (byte) 1;
                    obj = xs1Var.g(z4, this);
                    z3 = z4;
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.k0;
                        th = (Throwable) this.n0;
                        x32.R(obj);
                        z3 = z5;
                        iIntValue = ((Number) obj).intValue();
                        th = th;
                        r67Var = new r67(th, iIntValue);
                        z = z3;
                        return new g76(r67Var, Boolean.valueOf(z));
                    }
                    boolean z6 = this.k0;
                    x32.R(obj);
                    z3 = z6;
                }
                r67Var = (lj8) obj;
                z = z3;
                return new g76(r67Var, Boolean.valueOf(z));
            default:
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    z2 = this.k0;
                    this.k0 = z2;
                    this.j0 = (byte) 1;
                    obj = ((yo2) xs1Var.m0.getValue()).a(new pr(3, null, (byte) 9), this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.n0;
                        x32.R(obj);
                        iIntValue = ((Number) obj).intValue();
                        obj = obj2;
                        return new sr1(obj == null ? obj.hashCode() : 0, iIntValue, obj);
                    }
                    z2 = this.k0;
                    x32.R(obj);
                }
                if (z2) {
                    n58 n58VarB2 = xs1Var.b();
                    this.n0 = obj;
                    this.j0 = (byte) 2;
                    Integer numA2 = n58VarB2.a();
                    if (numA2 == jm1Var) {
                        return jm1Var;
                    }
                    Object obj3 = obj;
                    obj = numA2;
                    obj2 = obj3;
                    iIntValue = ((Number) obj).intValue();
                    obj = obj2;
                }
                return new sr1(obj == null ? obj.hashCode() : 0, iIntValue, obj);
        }
    }
}
