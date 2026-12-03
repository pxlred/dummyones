package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jm5 implements m33 {
    public static final jm5 a;
    private static final tx7 descriptor;

    static {
        jm5 jm5Var = new jm5();
        a = jm5Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.poster.MotionChoice", jm5Var, 5);
        tm6Var.l("output", true);
        tm6Var.l("lengthSec", true);
        tm6Var.l("sound", true);
        tm6Var.l("songIndex", true);
        tm6Var.l("songStartMs", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = lm5.f;
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        tm5 tm5Var = null;
        vr6 vr6Var = null;
        long jD = 0;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                tm5Var = (tm5) rf1VarS.p(tx7Var, 0, (w44) g84VarArr[0].getValue(), tm5Var);
                i |= 1;
            } else if (iF == 1) {
                iQ = rf1VarS.q(tx7Var, 1);
                i |= 2;
            } else if (iF == 2) {
                vr6Var = (vr6) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), vr6Var);
                i |= 4;
            } else if (iF == 3) {
                iQ2 = rf1VarS.q(tx7Var, 3);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                jD = rf1VarS.D(tx7Var, 4);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new lm5(i, tm5Var, iQ, vr6Var, iQ2, jD);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        lm5 lm5Var = (lm5) obj;
        lm5Var.getClass();
        long j = lm5Var.e;
        int i = lm5Var.d;
        vr6 vr6Var = lm5Var.c;
        int i2 = lm5Var.b;
        tm5 tm5Var = lm5Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = lm5.f;
        if (ep8VarA.y(tx7Var) || tm5Var != tm5.Y) {
            ep8VarA.s(tx7Var, 0, (w44) g84VarArr[0].getValue(), tm5Var);
        }
        if (ep8VarA.y(tx7Var) || i2 != 10) {
            ep8VarA.n(1, i2, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || vr6Var != vr6.Y) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), vr6Var);
        }
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(3, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || j != -1) {
            ep8VarA.p(tx7Var, 4, j);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = lm5.f;
        ss3 ss3Var = ss3.a;
        return new w44[]{g84VarArr[0].getValue(), ss3Var, g84VarArr[2].getValue(), ss3Var, qy4.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
