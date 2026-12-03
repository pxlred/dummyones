package defpackage;

import com.auvalys.music.feature.sync.SyncLinkActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uu8 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ SyncLinkActivity Y;

    public /* synthetic */ uu8(SyncLinkActivity syncLinkActivity, byte b) {
        this.X = b;
        this.Y = syncLinkActivity;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = 0;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = SyncLinkActivity.B0;
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    mp2 mp2Var = l68.c;
                    ll5 ll5VarH = bi1.h(mp2Var, ((k76) b33Var.k(i89.a)).a, oz.z);
                    nb0 nb0Var = t.j0;
                    b85 b85VarC = de0.c(nb0Var, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    SyncLinkActivity syncLinkActivity = this.Y;
                    b33Var.Z(859293122, Integer.valueOf(((Number) syncLinkActivity.A0.getValue()).intValue()));
                    bq bqVarD = y76.D(syncLinkActivity);
                    xu9 xu9Var = bi1.m;
                    ll5 ll5VarJ0 = rr5.j0(bi1.O(bi1.O(mp2Var, xu9Var), bi1.o), 0.0f, 48.0f, 0.0f, 0.0f, 13);
                    String str = (String) syncLinkActivity.z0.getValue();
                    boolean zI = b33Var.i(syncLinkActivity);
                    Object objP = b33Var.P();
                    zh0 zh0Var = kf1.a;
                    if (zI || objP == zh0Var) {
                        ir6 ir6Var = new ir6(0, syncLinkActivity, SyncLinkActivity.class, "finish", "finish()V", 0, (byte) 16);
                        b33Var.k0(ir6Var);
                        objP = ir6Var;
                    }
                    eh9.I(bqVarD, ll5VarJ0, str, true, false, null, (f13) ((h23) objP), b33Var, 3080, 48);
                    b33Var.q(false);
                    boolean zI2 = b33Var.i(syncLinkActivity);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        ir6 ir6Var2 = new ir6(0, syncLinkActivity, SyncLinkActivity.class, "finish", "finish()V", 0, (byte) 17);
                        b33Var.k0(ir6Var2);
                        objP2 = ir6Var2;
                    }
                    ah.f((f13) ((h23) objP2), pe0.a.a(rr5.j0(bi1.O(il5.b, xu9Var), 4.0f, 4.0f, 0.0f, 0.0f, 12), nb0Var), false, null, null, null, s55.i, b33Var, 1572864, 60);
                    b33Var.q(true);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = SyncLinkActivity.B0;
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    i89.a(rw.Y(-984013407, new uu8(this.Y, b2), b33Var2), b33Var2, 6);
                    break;
                }
        }
        return dj9Var;
    }
}
