package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gq4 implements m33 {
    public static final gq4 a;
    private static final tx7 descriptor;

    static {
        gq4 gq4Var = new gq4();
        a = gq4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.live.LivePlay", gq4Var, 6);
        tm6Var.l("song", true);
        tm6Var.l("pos", true);
        tm6Var.l("playing", true);
        tm6Var.l("queue", true);
        tm6Var.l("at", true);
        tm6Var.l("by", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = iq4.g;
        Object obj = null;
        int i = 0;
        boolean zY = false;
        mt4 mt4Var = null;
        List list = null;
        long jD = 0;
        long jD2 = 0;
        boolean z = true;
        String str = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    mt4Var = (mt4) rf1VarS.w(tx7Var, 0, kt4.a, mt4Var);
                    i |= 1;
                    break;
                case 1:
                    jD = rf1VarS.D(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    zY = rf1VarS.y(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    list = (List) rf1VarS.p(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    jD2 = rf1VarS.D(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    str = (String) rf1VarS.w(tx7Var, 5, np8.a, str);
                    i |= 32;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new iq4(i, mt4Var, jD, zY, list, jD2, str);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        iq4 iq4Var = (iq4) obj;
        iq4Var.getClass();
        String str = iq4Var.f;
        long j = iq4Var.e;
        List list = iq4Var.d;
        boolean z = iq4Var.c;
        long j2 = iq4Var.b;
        mt4 mt4Var = iq4Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = iq4.g;
        if (ep8VarA.y(tx7Var) || mt4Var != null) {
            ep8VarA.r(tx7Var, 0, kt4.a, mt4Var);
        }
        if (ep8VarA.y(tx7Var) || j2 != 0) {
            ep8VarA.p(tx7Var, 1, j2);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 2, z);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 4, j);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 5, np8.a, str);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = iq4.g;
        qy4 qy4Var = qy4.a;
        return new w44[]{y76.F(kt4.a), qy4Var, ld0.a, g84VarArr[3].getValue(), qy4Var, y76.F(np8.a)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
