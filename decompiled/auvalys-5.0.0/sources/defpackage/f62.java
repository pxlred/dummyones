package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f62 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ String l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f62(bq bqVar, String str, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
        this.l0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        String str = this.l0;
        bq bqVar = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new f62(bqVar, str, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new f62(bqVar, str, ek1Var, (byte) 1).q(dj9Var);
            default:
                return new f62(bqVar, str, ek1Var, (byte) 2).q(dj9Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00c5  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object tg7Var;
        List list;
        g76 g76Var;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        String str = this.l0;
        jm1 jm1Var = jm1.X;
        bq bqVar = this.k0;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    l52 l52VarP = bqVar.a().p();
                    this.j0 = (byte) 1;
                    if (l52VarP.b(str, this) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                vb8 vb8VarA = bqVar.a().A();
                this.j0 = (byte) 2;
                if (vb8VarA.i(str, null, this) != jm1Var) {
                    return dj9Var;
                }
                return jm1Var;
            case 1:
                aj0 aj0Var = bqVar.f;
                byte b3 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (b3 == 0) {
                    x32.R(obj);
                    if (!((wq3) aj0Var.X).c()) {
                        list = null;
                        if (list == null) {
                            if (!str.equals("SE")) {
                                return ge2.X;
                            }
                            px1 px1Var = w32.a;
                            mw1 mw1Var = mw1.Z;
                            i6 i6Var = new i6(bqVar, ek1Var, (byte) 24);
                            this.j0 = (byte) 3;
                            obj = rr5.x0(mw1Var, i6Var, this);
                            if (obj == jm1Var) {
                                return jm1Var;
                            }
                            list = (List) obj;
                        }
                        return list;
                    }
                    if (str.equals("SE")) {
                        this.j0 = (byte) 1;
                        obj = aj0Var.X0("SE", 60, this);
                        if (obj == jm1Var) {
                            return jm1Var;
                        }
                        g76Var = (g76) obj;
                    } else {
                        this.j0 = (byte) 2;
                        obj = aj0Var.X0("RDPN", 5, this);
                        if (obj == jm1Var) {
                            return jm1Var;
                        }
                        g76Var = (g76) obj;
                    }
                } else if (b3 == 1) {
                    x32.R(obj);
                    g76Var = (g76) obj;
                } else {
                    if (b3 != 2) {
                        if (b3 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        list = (List) obj;
                        return list;
                    }
                    x32.R(obj);
                    g76Var = (g76) obj;
                }
                tg7Var = (List) g76Var.Y;
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                list = (List) tg7Var;
                if (list == null) {
                }
                return list;
            default:
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    f6 f6VarC = bqVar.a().C();
                    this.j0 = (byte) 1;
                    obj = sd0.V(this, new w5(str, (byte) 17), f6VarC.a, true, false);
                    if (obj != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                fk6 fk6Var = (fk6) obj;
                if (fk6Var == null || fk6Var.e == null) {
                    return dj9Var;
                }
                this.j0 = (byte) 2;
                if (rw8.a.g(bqVar, fk6Var, true, this) != jm1Var) {
                    return dj9Var;
                }
                return jm1Var;
        }
    }
}
