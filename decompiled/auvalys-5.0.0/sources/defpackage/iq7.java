package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iq7 extends kl5 implements h74, ow7 {
    public lq7 s0;
    public boolean t0;

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        if (!this.t0) {
            i = Integer.MAX_VALUE;
        }
        return x75Var.s0(i);
    }

    @Override // defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        if (this.t0) {
            i = Integer.MAX_VALUE;
        }
        return x75Var.E(i);
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        uw7.q(ww7Var);
        final byte b = 0;
        final byte b2 = 1;
        yp7 yp7Var = new yp7(new f13(this) { // from class: hq7
            public final /* synthetic */ iq7 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                int iH;
                byte b3 = b;
                iq7 iq7Var = this.Y;
                switch (b3) {
                    case 0:
                        iH = iq7Var.s0.a.h();
                        break;
                    default:
                        iH = iq7Var.s0.f.h();
                        break;
                }
                return Float.valueOf(iH);
            }
        }, new f13(this) { // from class: hq7
            public final /* synthetic */ iq7 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                int iH;
                byte b3 = b2;
                iq7 iq7Var = this.Y;
                switch (b3) {
                    case 0:
                        iH = iq7Var.s0.a.h();
                        break;
                    default:
                        iH = iq7Var.s0.f.h();
                        break;
                }
                return Float.valueOf(iH);
            }
        }, false);
        if (this.t0) {
            vw7 vw7Var = tw7.x;
            v44 v44Var = uw7.a[14];
            vw7Var.getClass();
            ww7Var.a(vw7Var, yp7Var);
            return;
        }
        vw7 vw7Var2 = tw7.w;
        v44 v44Var2 = uw7.a[13];
        vw7Var2.getClass();
        ww7Var.a(vw7Var2, yp7Var);
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        l6a.q(j, this.t0 ? q26.X : q26.Y);
        ud6 ud6VarS = x75Var.S(qi1.a(0, this.t0 ? qi1.h(j) : Integer.MAX_VALUE, 0, this.t0 ? Integer.MAX_VALUE : qi1.g(j), 5, j));
        int i = ud6VarS.X;
        int iH = qi1.h(j);
        if (i > iH) {
            i = iH;
        }
        int i2 = ud6VarS.Y;
        int iG = qi1.g(j);
        if (i2 > iG) {
            i2 = iG;
        }
        int i3 = ud6VarS.Y - i2;
        int i4 = ud6VarS.X - i;
        if (!this.t0) {
            i3 = i4;
        }
        lq7 lq7Var = this.s0;
        b86 b86Var = lq7Var.f;
        b86 b86Var2 = lq7Var.a;
        b86Var.i(i3);
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            if (b86Var2.h() > i3) {
                b86Var2.i(i3);
            }
            ww6.v(z88VarC, z88VarG, h13VarE);
            this.s0.b.i(this.t0 ? i2 : i);
            this.s0.c.i(this.t0 ? ud6VarS.Y : ud6VarS.X);
            this.s0.d.setValue(Boolean.FALSE);
            return e85Var.c0(i, i2, he2.X, new yl2(this, i3, ud6VarS, (byte) 7));
        } catch (Throwable th) {
            ww6.v(z88VarC, z88VarG, h13VarE);
            throw th;
        }
    }

    @Override // defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        if (this.t0) {
            i = Integer.MAX_VALUE;
        }
        return x75Var.P(i);
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        if (!this.t0) {
            i = Integer.MAX_VALUE;
        }
        return x75Var.j(i);
    }
}
