package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ah4 extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ ks2 k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ fh4 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ah4(ek1 ek1Var, fh4 fh4Var, byte b) {
        super(3, ek1Var);
        this.i0 = b;
        this.m0 = fh4Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        fh4 fh4Var = this.m0;
        ks2 ks2Var = (ks2) obj;
        ek1 ek1Var = (ek1) obj3;
        switch (b) {
            case 0:
                ah4 ah4Var = new ah4(ek1Var, fh4Var, (byte) 0);
                ah4Var.k0 = ks2Var;
                ah4Var.l0 = obj2;
                return ah4Var.q(dj9Var);
            default:
                ah4 ah4Var2 = new ah4(ek1Var, fh4Var, (byte) 1);
                ah4Var2.k0 = ks2Var;
                ah4Var2.l0 = obj2;
                return ah4Var2.q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        byte b;
        js2 idVar;
        byte b2 = this.i0;
        jm1 jm1Var = jm1.X;
        fh4 fh4Var = this.m0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        byte b3 = 1;
        byte b4 = 0;
        switch (b2) {
            case 0:
                AuvalysDatabase auvalysDatabase = fh4Var.a;
                ks2 ks2Var = this.k0;
                Object obj2 = this.l0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    String str = (String) obj2;
                    js2 m6Var = str.length() == 0 ? new m6(new g76(str, ge2.X), (byte) 4) : new lt2(auvalysDatabase.A().e(), t32.r(auvalysDatabase.A().a, new String[]{"song", "playlist_song"}, new tb8(b3)), new kg4(str, ek1Var, b4), (byte) 0);
                    this.k0 = null;
                    this.l0 = null;
                    this.j0 = true;
                    if (k02.s(ks2Var, m6Var, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var;
            default:
                aj0 aj0Var = fh4Var.b;
                AuvalysDatabase auvalysDatabase2 = fh4Var.a;
                ks2 ks2Var2 = this.k0;
                Object obj3 = this.l0;
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                zb8 zb8Var = (zb8) obj3;
                int iOrdinal = zb8Var.ordinal();
                byte b5 = 5;
                int i = 3;
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        idVar = new id(auvalysDatabase2.A().e(), (byte) 6);
                    } else if (iOrdinal == 2) {
                        idVar = new id(t32.r(auvalysDatabase2.A().a, new String[]{"song"}, new tb8((byte) 7)), (byte) 7);
                    } else {
                        if (iOrdinal != 3) {
                            k91.d();
                            return null;
                        }
                        idVar = new lt2(auvalysDatabase2.A().b(), auvalysDatabase2.p().a(), new d81(i, ek1Var, b5), (byte) 0);
                    }
                    b = 2;
                } else {
                    b = 2;
                    idVar = new id(t32.r(auvalysDatabase2.A().a, new String[]{"song"}, new tb8((byte) 8)), (byte) 5);
                }
                lt2 lt2Var = new lt2(aj0Var.q0(ce4.h), aj0Var.q0(ce4.i), new pr(3, null, (byte) 6), (byte) 0);
                lt2 lt2Var2 = new lt2(aj0Var.q0(ce4.C), aj0Var.q0(ce4.D), new lg4(3, null, (byte) 1), (byte) 0);
                m6 m6Var2 = fh4Var.h;
                tg4 tg4Var = new tg4(zb8Var, null);
                js2[] js2VarArr = new js2[4];
                js2VarArr[0] = idVar;
                js2VarArr[1] = lt2Var;
                js2VarArr[b] = lt2Var2;
                js2VarArr[3] = m6Var2;
                this.k0 = null;
                this.l0 = null;
                this.j0 = true;
                if (ks2Var2 instanceof a99) {
                    throw ((a99) ks2Var2).X;
                }
                Object objS = y76.s(this, ks2Var2, i40.i0, new ct2((ek1) null, tg4Var, b), js2VarArr);
                if (objS != jm1Var) {
                    objS = dj9Var;
                }
                if (objS != jm1Var) {
                    objS = dj9Var;
                }
                if (objS == jm1Var) {
                    return jm1Var;
                }
                return dj9Var;
        }
    }
}
