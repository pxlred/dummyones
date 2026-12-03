package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ey6 implements m33 {
    public static final ey6 a;
    private static final tx7 descriptor;

    static {
        ey6 ey6Var = new ey6();
        a = ey6Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.profile.ProfileStatsData", ey6Var, 9);
        tm6Var.l("streak", true);
        tm6Var.l("best", true);
        tm6Var.l("minutesWeek", true);
        tm6Var.l("minutesMonth", true);
        tm6Var.l("minutesTotal", true);
        tm6Var.l("plays", true);
        tm6Var.l("topSongs", true);
        tm6Var.l("topArtists", true);
        tm6Var.l("at", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = gy6.j;
        Object obj = null;
        long jD = 0;
        long jD2 = 0;
        long jD3 = 0;
        long jD4 = 0;
        long jD5 = 0;
        List list = null;
        List list2 = null;
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iQ = rf1VarS.q(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    iQ2 = rf1VarS.q(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    jD = rf1VarS.D(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    jD2 = rf1VarS.D(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    jD3 = rf1VarS.D(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    jD4 = rf1VarS.D(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    list = (List) rf1VarS.p(tx7Var, 6, (w44) g84VarArr[6].getValue(), list);
                    i |= 64;
                    break;
                case 7:
                    list2 = (List) rf1VarS.p(tx7Var, 7, (w44) g84VarArr[7].getValue(), list2);
                    i |= 128;
                    break;
                case 8:
                    jD5 = rf1VarS.D(tx7Var, 8);
                    i |= 256;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new gy6(i, iQ, iQ2, jD, jD2, jD3, jD4, list, list2, jD5);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        long j;
        gy6 gy6Var = (gy6) obj;
        gy6Var.getClass();
        long j2 = gy6Var.i;
        List list = gy6Var.h;
        List list2 = gy6Var.g;
        long j3 = gy6Var.f;
        long j4 = gy6Var.e;
        long j5 = gy6Var.d;
        long j6 = gy6Var.c;
        int i = gy6Var.b;
        int i2 = gy6Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = gy6.j;
        if (!ep8VarA.y(tx7Var) && i2 == 0) {
            j = j2;
        } else {
            j = j2;
            ep8VarA.n(0, i2, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(1, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || j6 != 0) {
            ep8VarA.p(tx7Var, 2, j6);
        }
        if (ep8VarA.y(tx7Var) || j5 != 0) {
            ep8VarA.p(tx7Var, 3, j5);
        }
        if (ep8VarA.y(tx7Var) || j4 != 0) {
            ep8VarA.p(tx7Var, 4, j4);
        }
        if (ep8VarA.y(tx7Var) || j3 != 0) {
            ep8VarA.p(tx7Var, 5, j3);
        }
        boolean zY = ep8VarA.y(tx7Var);
        ge2 ge2Var = ge2.X;
        if (zY || !tt3.o0(list2, ge2Var)) {
            ep8VarA.s(tx7Var, 6, (w44) g84VarArr[6].getValue(), list2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2Var)) {
            ep8VarA.s(tx7Var, 7, (w44) g84VarArr[7].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 8, j);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = gy6.j;
        ss3 ss3Var = ss3.a;
        qy4 qy4Var = qy4.a;
        return new w44[]{ss3Var, ss3Var, qy4Var, qy4Var, qy4Var, qy4Var, g84VarArr[6].getValue(), g84VarArr[7].getValue(), qy4Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
