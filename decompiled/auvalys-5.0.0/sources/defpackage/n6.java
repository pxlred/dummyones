package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ bq k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n6(bq bqVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 3:
                ((n6) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((n6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.k0;
        switch (b) {
            case 0:
                return new n6(bqVar, ek1Var, (byte) 0);
            case 1:
                return new n6(bqVar, ek1Var, (byte) 1);
            case 2:
                return new n6(bqVar, ek1Var, (byte) 2);
            case 3:
                return new n6(bqVar, ek1Var, (byte) 3);
            case 4:
                return new n6(bqVar, ek1Var, (byte) 4);
            default:
                return new n6(bqVar, ek1Var, (byte) 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x021f, code lost:
    
        if (r13.a(r2, r12) == r1) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0077, code lost:
    
        if (r13.a(r2, r12) == r1) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d6, code lost:
    
        if (r12 == r10) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0149, code lost:
    
        if (r13.c(r1, false, r12) == r0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01cf, code lost:
    
        if (defpackage.s38.z0(15000, r12) == r0) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0117 -> B:52:0x0101). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        byte b = 8;
        byte b2 = 9;
        byte b3 = 0;
        byte b4 = 3;
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                bq bqVar = this.k0;
                jm1 jm1Var = jm1.X;
                byte b5 = this.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (s38.z0(3000L, this) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                g8 g8Var = g8.a;
                g8.c(bqVar);
                m6 m6Var = new m6(new p41(xh1.b, (byte) 1), (byte) 0);
                h6 h6Var = new h6(bqVar, (byte) 1);
                this.j0 = (byte) 2;
                break;
            case 1:
                jm1 jm1Var2 = jm1.X;
                byte b6 = this.j0;
                if (b6 == 0) {
                    x32.R(obj);
                    t tVar = t.Z;
                    Context context = this.k0.a;
                    this.j0 = (byte) 1;
                    if (tVar.y(context, this) != jm1Var2) {
                    }
                    return jm1Var2;
                }
                if (b6 != 1) {
                    if (b6 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    x51 x51Var = x51.a;
                    x51.j(this.k0);
                    return dj9.a;
                }
                x32.R(obj);
                q41 q41Var = q41.a;
                bq bqVar2 = this.k0;
                ck1 ck1Var = bqVar2.b;
                if (!q41.k) {
                    q41.k = true;
                    rr5.Y(ck1Var, null, null, new i6(bqVar2, ek1Var, b), 3);
                    rr5.Y(ck1Var, null, null, new i6(bqVar2, ek1Var, b2), 3);
                }
                ay6 ay6Var = ay6.a;
                bq bqVar3 = this.k0;
                if (!ay6.d) {
                    ay6.d = true;
                    ck1 ck1Var2 = bqVar3.b;
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    rr5.Y(ck1Var2, mw1Var, null, new n6(bqVar3, ek1Var, b4), 2);
                    rr5.Y(bqVar3.b, mw1Var, null, new n6(bqVar3, ek1Var, (byte) 4), 2);
                    rr5.Y(bqVar3.b, mw1Var, null, new i6(bqVar3, ek1Var, (byte) 27), 2);
                }
                this.j0 = (byte) 2;
                break;
            case 2:
                jm1 jm1Var3 = jm1.X;
                byte b7 = this.j0;
                if (b7 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (s38.z0(6000L, this) != jm1Var3) {
                    }
                    return jm1Var3;
                }
                if (b7 != 1) {
                    if (b7 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                fb3 fb3Var = fb3.a;
                bq bqVar4 = this.k0;
                this.j0 = (byte) 2;
                break;
            case 3:
                jm1 jm1Var4 = jm1.X;
                byte b8 = this.j0;
                if (b8 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (s38.z0(20000L, this) != jm1Var4) {
                    }
                    return jm1Var4;
                }
                if (b8 != 1) {
                    if (b8 == 2) {
                        x32.R(obj);
                        this.j0 = (byte) 3;
                        if (s38.z0(1800000L, this) != jm1Var4) {
                        }
                        return jm1Var4;
                    }
                    if (b8 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                x32.R(obj);
                ay6 ay6Var2 = ay6.a;
                bq bqVar5 = this.k0;
                this.j0 = (byte) 2;
                if (ay6Var2.a(bqVar5, this, false) != jm1Var4) {
                    this.j0 = (byte) 3;
                    if (s38.z0(1800000L, this) != jm1Var4) {
                        ay6 ay6Var22 = ay6.a;
                        bq bqVar52 = this.k0;
                        this.j0 = (byte) 2;
                        if (ay6Var22.a(bqVar52, this, false) != jm1Var4) {
                        }
                    }
                }
                return jm1Var4;
            case 4:
                dj9 dj9Var = dj9.a;
                bq bqVar6 = this.k0;
                jm1 jm1Var5 = jm1.X;
                byte b9 = this.j0;
                if (b9 == 0) {
                    x32.R(obj);
                    b8 b8Var = b8.a;
                    Context context2 = bqVar6.a;
                    this.j0 = (byte) 1;
                    if (b8Var.c(context2, this) != jm1Var5) {
                    }
                    return jm1Var5;
                }
                if (b9 != 1) {
                    if (b9 == 2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarF = l80.F(new p41(b8.d, (byte) 7));
                h6 h6Var2 = new h6(bqVar6, (byte) 9);
                this.j0 = (byte) 2;
                Object objA = js2VarF.a(new dk0(new yc7(), new l6(h6Var2, b), b4), this);
                if (objA != jm1Var5) {
                    objA = dj9Var;
                }
                if (objA != jm1Var5) {
                    objA = dj9Var;
                    break;
                }
                break;
            default:
                bq bqVar7 = this.k0;
                jm1 jm1Var6 = jm1.X;
                byte b10 = this.j0;
                if (b10 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (s38.z0(5000L, this) != jm1Var6) {
                    }
                    return jm1Var6;
                }
                if (b10 != 1) {
                    if (b10 == 2) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarW = w02.w(l80.F(new p41(new lt2(t32.r(bqVar7.a().D().a, new String[]{"play_event"}, new sc3(b4)), xh1.b, new pr(3, null, (byte) 7), b3), (byte) 2)), -1);
                h6 h6Var3 = new h6(bqVar7, (byte) 11);
                this.j0 = (byte) 2;
                break;
        }
    }
}
