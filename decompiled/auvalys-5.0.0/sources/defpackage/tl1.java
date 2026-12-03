package defpackage;

import android.view.autofill.AutofillValue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tl1 extends c02 implements ow7 {
    public b69 A0;
    public ol3 B0;
    public kv2 C0;
    public wd9 u0;
    public h69 v0;
    public rc4 w0;
    public boolean x0;
    public boolean y0;
    public gy5 z0;

    public static void u1(rc4 rc4Var, String str, boolean z, boolean z2) {
        if (z || !z2) {
            return;
        }
        t69 t69Var = rc4Var.e;
        fl1 fl1Var = rc4Var.v;
        if (t69Var == null) {
            int length = str.length();
            fl1Var.b(new h69(or8.a(length, length), 4, str));
        } else {
            h69 h69VarA = rc4Var.d.a(r55.Z(new j02(), new kb1(str, 1)));
            t69Var.a(null, h69VarA);
            fl1Var.b(h69VarA);
        }
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        cp cpVar = this.v0.a;
        v44[] v44VarArr = uw7.a;
        vw7 vw7Var = tw7.G;
        v44[] v44VarArr2 = uw7.a;
        v44 v44Var = v44VarArr2[19];
        vw7Var.getClass();
        ww7Var.a(vw7Var, cpVar);
        cp cpVar2 = this.u0.a;
        vw7 vw7Var2 = tw7.H;
        v44 v44Var2 = v44VarArr2[20];
        vw7Var2.getClass();
        ww7Var.a(vw7Var2, cpVar2);
        long j = this.v0.b;
        vw7 vw7Var3 = tw7.I;
        v44 v44Var3 = v44VarArr2[21];
        q79 q79Var = new q79(j);
        vw7Var3.getClass();
        ww7Var.a(vw7Var3, q79Var);
        uw7.e(ww7Var, t.S0);
        uw7.h(ww7Var, new fi(AutofillValue.forText(rr5.v0(this.v0.a))));
        boolean z = false;
        uw7.c(ww7Var, new sl1(this, (byte) 0));
        int i = this.B0.d;
        if (i == 6) {
            rj1.a.getClass();
            uw7.g(ww7Var, qj1.c);
        } else if (i == 7 || i == 8) {
            rj1.a.getClass();
            uw7.g(ww7Var, qj1.b);
        } else if (i == 4) {
            rj1.a.getClass();
            uw7.g(ww7Var, qj1.d);
        }
        if (!this.y0) {
            ww7Var.a(tw7.j, dj9.a);
        }
        if (this.y0 && !this.x0) {
            z = true;
        }
        vw7 vw7Var4 = tw7.R;
        v44 v44Var4 = v44VarArr2[29];
        Boolean boolValueOf = Boolean.valueOf(z);
        vw7Var4.getClass();
        ww7Var.a(vw7Var4, boolValueOf);
        uw7.a(ww7Var, new sl1(this, (byte) 1));
        if (z) {
            ww7Var.a(kw7.k, new u3(null, new sl1(this, (byte) 2)));
            ww7Var.a(kw7.o, new u3(null, new sl1(this, ww7Var)));
        }
        ww7Var.a(kw7.j, new u3(null, new yf0(this, (byte) 2)));
        int i2 = this.B0.e;
        rl1 rl1Var = new rl1(this, (byte) 6);
        ww7Var.a(tw7.K, new nl3(i2));
        ww7Var.a(kw7.p, new u3(null, rl1Var));
        ww7Var.a(kw7.b, new u3(null, new rl1(this, (byte) 7)));
        uw7.d(ww7Var, null, new rl1(this, (byte) 1));
        if (!q79.c(this.v0.b)) {
            ww7Var.a(kw7.q, new u3(null, new rl1(this, (byte) 2)));
            if (this.y0 && !this.x0) {
                ww7Var.a(kw7.r, new u3(null, new rl1(this, (byte) 3)));
            }
        }
        if (!this.y0 || this.x0) {
            return;
        }
        ww7Var.a(kw7.s, new u3(null, new rl1(this, (byte) 5)));
    }

    @Override // defpackage.ow7
    public final boolean a1() {
        return true;
    }
}
