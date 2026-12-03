package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w50 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ bq l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w50(bq bqVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((w50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((w50) o((ek1) obj2, (Long) obj)).q(dj9Var);
            case 2:
                return ((w50) o((ek1) obj2, (List) obj)).q(dj9Var);
            case 3:
                return ((w50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((w50) o((ek1) obj2, (List) obj)).q(dj9Var);
            case 5:
                return ((w50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((w50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((w50) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((w50) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.l0;
        switch (b) {
            case 0:
                w50 w50Var = new w50(bqVar, ek1Var, (byte) 0);
                w50Var.k0 = obj;
                return w50Var;
            case 1:
                w50 w50Var2 = new w50(bqVar, ek1Var, (byte) 1);
                w50Var2.k0 = obj;
                return w50Var2;
            case 2:
                w50 w50Var3 = new w50(bqVar, ek1Var, (byte) 2);
                w50Var3.k0 = obj;
                return w50Var3;
            case 3:
                w50 w50Var4 = new w50(bqVar, ek1Var, (byte) 3);
                w50Var4.k0 = obj;
                return w50Var4;
            case 4:
                w50 w50Var5 = new w50(bqVar, ek1Var, (byte) 4);
                w50Var5.k0 = obj;
                return w50Var5;
            case 5:
                w50 w50Var6 = new w50(bqVar, ek1Var, (byte) 5);
                w50Var6.k0 = obj;
                return w50Var6;
            case 6:
                w50 w50Var7 = new w50(bqVar, ek1Var, (byte) 6);
                w50Var7.k0 = obj;
                return w50Var7;
            case 7:
                w50 w50Var8 = new w50(bqVar, ek1Var, (byte) 7);
                w50Var8.k0 = obj;
                return w50Var8;
            default:
                w50 w50Var9 = new w50(bqVar, ek1Var, (byte) 8);
                w50Var9.k0 = obj;
                return w50Var9;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws va8 {
        Object tg7Var;
        byte b = this.i0;
        byte b2 = 18;
        Object obj2 = dj9.a;
        jm1 jm1Var = jm1.X;
        bq bqVar = this.l0;
        byte b3 = 1;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                try {
                    if (!z) {
                        x32.R(obj);
                        oa8 oa8Var = oa8.a;
                        this.k0 = null;
                        this.j0 = true;
                        obj = oa8Var.f(bqVar, this);
                        if (obj == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return obj2;
                } catch (Throwable unused) {
                    return obj2;
                }
            case 1:
                Long l = (Long) this.k0;
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                t tVar = t.X0;
                this.k0 = null;
                this.j0 = true;
                Object objP = tVar.p(bqVar, l, 100, this);
                return objP == jm1Var ? jm1Var : objP;
            case 2:
                List list = (List) this.k0;
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                vb8 vb8VarA = bqVar.a().A();
                this.k0 = null;
                this.j0 = true;
                Object objD = vb8VarA.d(list, this);
                return objD == jm1Var ? jm1Var : objD;
            case 3:
                boolean z4 = this.j0;
                try {
                    if (!z4) {
                        x32.R(obj);
                        aj0 aj0Var = bqVar.e;
                        this.k0 = null;
                        this.j0 = true;
                        String str = dg6.a.a;
                        str.getClass();
                        Object objB1 = aj0Var.B1(new cu6(new gu6(str), b3), this);
                        if (objB1 != jm1Var) {
                            objB1 = obj2;
                        }
                        if (objB1 == jm1Var) {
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
                } catch (Throwable unused2) {
                    return obj2;
                }
            case 4:
                List list2 = (List) this.k0;
                boolean z5 = this.j0;
                if (z5) {
                    if (z5) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                tj6 tj6VarW = bqVar.a().w();
                this.k0 = null;
                this.j0 = true;
                tj6VarW.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT DISTINCT playlistId FROM playlist_song WHERE songId IN (");
                Object objV = sd0.V(this, new z5(fo0.q(list2, sb, ")"), list2, (byte) 13), tj6VarW.a, true, false);
                return objV == jm1Var ? jm1Var : objV;
            case 5:
                boolean z6 = this.j0;
                try {
                    if (!z6) {
                        x32.R(obj);
                        ya7 ya7VarY = bqVar.a().y();
                        this.k0 = null;
                        this.j0 = true;
                        Object objV2 = sd0.V(this, new n07(b2), ya7VarY.a, false, true);
                        if (objV2 != jm1Var) {
                            objV2 = obj2;
                        }
                        if (objV2 == jm1Var) {
                            obj2 = jm1Var;
                        }
                    } else {
                        if (!z6) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return obj2;
                } catch (Throwable unused3) {
                    return obj2;
                }
            case 6:
                boolean z7 = this.j0;
                try {
                    if (!z7) {
                        x32.R(obj);
                        this.k0 = null;
                        this.j0 = true;
                        px1 px1Var = w32.a;
                        Object objX0 = rr5.x0(mw1.Z, new qc3(bqVar, null), this);
                        if (objX0 != jm1Var) {
                            objX0 = obj2;
                        }
                        if (objX0 == jm1Var) {
                            obj2 = jm1Var;
                        }
                    } else {
                        if (!z7) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return obj2;
                } catch (Throwable unused4) {
                    return obj2;
                }
            case 7:
                boolean z8 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!z8) {
                    x32.R(obj);
                    f2a f2aVarG = bqVar.a().G();
                    this.k0 = null;
                    this.j0 = true;
                    obj = sd0.V(this, new xu9(b2), f2aVarG.a, true, false);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z8) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                tg7Var = (Long) obj;
                if (!(tg7Var instanceof tg7)) {
                    return tg7Var;
                }
                return null;
            default:
                im1 im1Var = (im1) this.k0;
                boolean z9 = this.j0;
                if (z9) {
                    if (z9) {
                        x32.R(obj);
                        return obj2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarW = w02.w(w22.p(t32.r(bqVar.a().G().a, new String[]{"play_event"}, new xu9((byte) 16)), bqVar.e.q0(i2a.e), new m6(new lv(2, ek1Var), (byte) 8), new an8(4, null)), -1);
                h6 h6Var = new h6(bqVar, im1Var);
                this.k0 = null;
                this.j0 = true;
                return js2VarW.a(h6Var, this) == jm1Var ? jm1Var : obj2;
        }
    }
}
