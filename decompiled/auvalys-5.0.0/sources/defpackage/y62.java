package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y62 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ bq l0;
    public final /* synthetic */ String m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y62(bq bqVar, ek1 ek1Var, String str) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.m0 = str;
        this.l0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((y62) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((y62) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((y62) o((ek1) obj2, (List) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.m0;
        bq bqVar = this.l0;
        switch (b) {
            case 0:
                y62 y62Var = new y62(bqVar, ek1Var, str);
                y62Var.k0 = obj;
                return y62Var;
            case 1:
                y62 y62Var2 = new y62(bqVar, str, ek1Var, (byte) 1);
                y62Var2.k0 = obj;
                return y62Var2;
            default:
                y62 y62Var3 = new y62(bqVar, str, ek1Var, (byte) 2);
                y62Var3.k0 = obj;
                return y62Var3;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Long lB;
        byte b = this.i0;
        Object obj2 = dj9.a;
        String str = this.m0;
        byte b2 = 0;
        bq bqVar = this.l0;
        Object obj3 = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                String str2 = this.m0;
                try {
                    if (!z) {
                        x32.R(obj);
                        qb8 qb8Var = qb8.a;
                        if (qb8.e() && (lB = qb8.b(str2)) != null) {
                            long jLongValue = lB.longValue();
                            l52 l52VarP = bqVar.a().p();
                            ej0 ej0Var = new ej0(System.currentTimeMillis(), jLongValue, str2);
                            this.k0 = null;
                            this.j0 = true;
                            Object objV = sd0.V(this, new p70((Object) l52VarP, (Object) ej0Var, (byte) 21), l52VarP.a, false, true);
                            if (objV != obj3) {
                                objV = obj2;
                            }
                            if (objV == obj3) {
                                return obj3;
                            }
                        }
                    } else {
                        if (!z) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    tg7Var = obj2;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA == null) {
                    return obj2;
                }
                wl1.A("marking ", str2, " cached failed", "AuvalysDownloads", thA);
                return obj2;
            case 1:
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        il6 il6Var = il6.a;
                        this.k0 = null;
                        this.j0 = true;
                        Object objT0 = mj7.T0(bqVar.a(), new sv(bqVar.a().w(), str, ek1Var, (byte) 4), this);
                        if (objT0 != obj3) {
                            objT0 = obj2;
                        }
                        if (objT0 == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return obj2;
                } catch (Throwable unused) {
                    return obj2;
                }
            default:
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
                tj6 tj6VarW = bqVar.a().w();
                this.k0 = null;
                this.j0 = true;
                tj6VarW.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT DISTINCT songId FROM playlist_song WHERE playlistId = ? AND songId IN (");
                Object objV2 = sd0.V(this, new qj6(fo0.q(list, sb, ")"), str, list, b2), tj6VarW.a, true, false);
                return objV2 == obj3 ? obj3 : objV2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y62(bq bqVar, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = bqVar;
        this.m0 = str;
    }
}
