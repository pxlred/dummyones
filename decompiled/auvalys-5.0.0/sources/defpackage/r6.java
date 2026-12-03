package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 2;
    public byte j0;
    public boolean k0;
    public Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(bq bqVar, boolean z, f13 f13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = bqVar;
        this.k0 = z;
        this.m0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((r6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        switch (b) {
            case 0:
                return new r6((bq) this.l0, this.k0, (f13) obj2, ek1Var);
            case 1:
                return new r6(this.k0, (um) this.l0, (zq5) obj2, ek1Var);
            case 2:
                return new r6((aj0) obj2, ek1Var);
            default:
                return new r6((Context) this.l0, (mk9) obj2, this.k0, ek1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0237, code lost:
    
        if (r0 != r8) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01ce, code lost:
    
        if (defpackage.um.b(r0, r1, r2, null, null, r19, 12) != r8) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0226  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objB;
        boolean z;
        Object objE;
        boolean zBooleanValue;
        Iterator it;
        Object objX0;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj2 = this.m0;
        switch (b) {
            case 0:
                f13 f13Var = (f13) obj2;
                bq bqVar = (bq) this.l0;
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    x51 x51Var = x51.a;
                    this.j0 = (byte) 1;
                    if (x51Var.c(20000L, this) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b2 == 1) {
                    x32.R(obj);
                } else {
                    if (b2 != 2) {
                        if (b2 != 3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objE = obj;
                        if (((Boolean) objE).booleanValue()) {
                            u6 u6Var = u6.a;
                            if (u6.b() == null && !((Boolean) u6.c.getValue()).booleanValue()) {
                                u6.d(new p6(f13Var));
                                return dj9Var;
                            }
                        }
                        if (f13Var == null) {
                            return dj9Var;
                        }
                        f13Var.a();
                        return dj9Var;
                    }
                    x32.R(obj);
                    objB = obj;
                    hb8 hb8Var = (hb8) objB;
                    z = (hb8Var != null ? hb8Var.e : null) != null;
                    boolean z2 = this.k0;
                    if (!z && !z2) {
                        u6 u6Var2 = u6.a;
                        Context context = bqVar.a;
                        this.j0 = (byte) 3;
                        objE = u6Var2.e(context, this);
                        break;
                    }
                    if (f13Var == null) {
                    }
                }
                fb8 fb8Var = fb8.a;
                Context context2 = bqVar.a;
                this.j0 = (byte) 2;
                objB = fb8Var.b(context2, this);
                if (objB != jm1Var) {
                    hb8 hb8Var2 = (hb8) objB;
                    if ((hb8Var2 != null ? hb8Var2.e : null) != null) {
                    }
                    boolean z22 = this.k0;
                    if (!z) {
                        u6 u6Var22 = u6.a;
                        Context context3 = bqVar.a;
                        this.j0 = (byte) 3;
                        objE = u6Var22.e(context3, this);
                    }
                    if (f13Var == null) {
                    }
                }
                return jm1Var;
            case 1:
                zq5 zq5Var = (zq5) obj2;
                boolean z3 = this.k0;
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    if (z3 && !((Boolean) zq5Var.getValue()).booleanValue()) {
                        um umVar = (um) this.l0;
                        Float f = new Float(1.3f);
                        zg9 zg9VarH0 = rw.h0(90, 0, null, 6);
                        this.j0 = (byte) 1;
                        if (um.b(umVar, f, zg9VarH0, null, null, this, 12) != jm1Var) {
                            um umVar2 = (um) this.l0;
                            Float f2 = new Float(1.0f);
                            li8 li8VarF0 = rw.f0(0.35f, 500.0f, null, 4);
                            this.j0 = (byte) 2;
                        }
                        return jm1Var;
                    }
                    zq5Var.setValue(Boolean.valueOf(z3));
                    return dj9Var;
                }
                if (b3 == 1) {
                    x32.R(obj);
                    um umVar22 = (um) this.l0;
                    Float f22 = new Float(1.0f);
                    li8 li8VarF02 = rw.f0(0.35f, 500.0f, null, 4);
                    this.j0 = (byte) 2;
                    break;
                } else {
                    if (b3 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    zq5Var.setValue(Boolean.valueOf(z3));
                    return dj9Var;
                }
                break;
            case 2:
                aj0 aj0Var = (aj0) obj2;
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    zBooleanValue = ((Boolean) aj0Var.T0(vw3.a)).booleanValue();
                    it = vw3.U.iterator();
                } else {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zBooleanValue = this.k0;
                    it = (Iterator) this.l0;
                    x32.R(obj);
                }
                while (true) {
                    if (it.hasNext()) {
                        du6 du6Var = (du6) it.next();
                        du6 du6Var2 = vw3.a;
                        this.l0 = it;
                        this.k0 = zBooleanValue;
                        this.j0 = (byte) 1;
                        Object objQ1 = aj0Var.q1(du6Var, du6Var.b, this);
                        if (objQ1 != jm1Var) {
                            objQ1 = dj9Var;
                        }
                        if (objQ1 == jm1Var) {
                        }
                    } else {
                        du6 du6Var3 = vw3.a;
                        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                        this.l0 = null;
                        this.k0 = zBooleanValue;
                        this.j0 = (byte) 2;
                        if (aj0Var.q1(du6Var3, boolValueOf, this) != jm1Var) {
                            return dj9Var;
                        }
                    }
                }
                return jm1Var;
            default:
                boolean z4 = this.k0;
                mk9 mk9Var = (mk9) obj2;
                Context context4 = (Context) this.l0;
                byte b5 = this.j0;
                try {
                    try {
                        if (b5 == 0) {
                            x32.R(obj);
                            ry5 ry5VarA = y76.D(context4).c.a();
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            ry5VarA.c(15L, timeUnit);
                            ry5VarA.d(60L, timeUnit);
                            r81 r81Var = new r81(new sy5(ry5VarA), hr7.a.b());
                            ek9 ek9Var = ek9.a;
                            File fileH = ek9.h(context4);
                            gk5 gk5Var = new gk5(mk9Var, (byte) 26);
                            this.j0 = (byte) 1;
                            px1 px1Var = w32.a;
                            objX0 = rr5.x0(mw1.Z, new lk9(fileH, mk9Var, gk5Var, r81Var, null), this);
                            if (objX0 == jm1Var) {
                            }
                            return jm1Var;
                        }
                        if (b5 != 1) {
                            if (b5 == 2) {
                                x32.R(obj);
                                return dj9Var;
                            }
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objX0 = obj;
                        q62 q62Var = (q62) objX0;
                        if (q62Var instanceof p62) {
                            sj8 sj8Var = ek9.b;
                            ek9 ek9Var2 = ek9.a;
                            rk9 rk9Var = new rk9(mk9Var, ek9.g(mk9Var, z4, ((p62) q62Var).a != s62.X), ((p62) q62Var).a);
                            sj8Var.getClass();
                            sj8Var.n(null, rk9Var);
                            return dj9Var;
                        }
                        if (!(q62Var instanceof o62)) {
                            throw new id1();
                        }
                        ek9 ek9Var3 = ek9.a;
                        boolean z5 = this.k0;
                        File file = ((o62) q62Var).a;
                        this.j0 = (byte) 2;
                        try {
                            if (ek9Var3.i(context4, mk9Var, z5, file, this) != jm1Var) {
                                return dj9Var;
                            }
                            return jm1Var;
                        } catch (Exception e) {
                            e = e;
                            mk9Var = mk9Var;
                            Log.w("AuvalysUpdate", "update flow failed: ".concat(e.getClass().getSimpleName()));
                            sj8 sj8Var2 = ek9.b;
                            ek9 ek9Var4 = ek9.a;
                            rk9 rk9Var2 = new rk9(mk9Var, ek9.g(mk9Var, z4, true), s62.j0);
                            sj8Var2.getClass();
                            sj8Var2.n(null, rk9Var2);
                            return dj9Var;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (CancellationException e3) {
                    throw e3;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(aj0 aj0Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = aj0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(Context context, mk9 mk9Var, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = context;
        this.m0 = mk9Var;
        this.k0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(boolean z, um umVar, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = z;
        this.l0 = umVar;
        this.m0 = zq5Var;
    }
}
