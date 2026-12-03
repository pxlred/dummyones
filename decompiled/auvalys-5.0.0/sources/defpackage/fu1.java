package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fu1 implements bl4, lb5, ui1, pf5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;

    public /* synthetic */ fu1(String str, int i, int i2, hc5 hc5Var) {
        this.X = (byte) 8;
        this.Y = i2;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        byte b = this.X;
        int i = this.Y;
        jj6 jj6Var = (jj6) obj;
        switch (b) {
            case 5:
                jj6Var.d0(i);
                break;
            case 6:
                jj6Var.K(i);
                break;
            case 7:
                jj6Var.n0(i);
                break;
            default:
                jj6Var.E0(i);
                break;
        }
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        int i = this.Y;
        switch (b) {
            case 0:
                ze zeVar = (ze) obj;
                zeVar.getClass();
                zeVar.c(i);
                break;
            case 1:
                ((lh6) obj).e(i);
                break;
            case 2:
                ((lh6) obj).r(i);
                break;
            default:
                ((lh6) obj).e(i);
                break;
        }
    }

    @Override // defpackage.lb5
    public void c(db5 db5Var) {
        if (db5Var.Q0() && db5Var.l.get(this.Y) != null) {
            df5.b();
        }
    }

    @Override // defpackage.pf5
    public Object i(tc5 tc5Var, md5 md5Var, int i) {
        gg6 gg6Var = tc5Var.F;
        tc5Var.C(md5Var);
        gg6Var.getClass();
        tl3 tl3Var = new tl3(de4.b(-6));
        tl3Var.a(new pc5(tc5Var, tl3Var, md5Var, this.Y, (byte) 1), new qc5(tc5Var, (byte) 1));
        return tl3Var;
    }

    public /* synthetic */ fu1(int i, ey7 ey7Var, Bundle bundle, Bundle bundle2) {
        this.X = (byte) 4;
        this.Y = i;
    }

    public /* synthetic */ fu1(ye yeVar, int i, mh6 mh6Var, mh6 mh6Var2) {
        this.X = (byte) 0;
        this.Y = i;
    }

    public /* synthetic */ fu1(int i, byte b) {
        this.X = b;
        this.Y = i;
    }
}
