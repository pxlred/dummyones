package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kt4 implements m33 {
    public static final kt4 a;
    private static final tx7 descriptor;

    static {
        kt4 kt4Var = new kt4();
        a = kt4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.live.LiveSong", kt4Var, 6);
        tm6Var.l("id", false);
        tm6Var.l("title", true);
        tm6Var.l("artists", true);
        tm6Var.l("thumb", true);
        tm6Var.l("dur", true);
        tm6Var.l("by", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = mt4.g;
        boolean z = true;
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        List list = null;
        String str = null;
        Integer num = null;
        du4 du4Var = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strJ = rf1VarS.j(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strJ2 = rf1VarS.j(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    list = (List) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    str = (String) rf1VarS.w(tx7Var, 3, np8.a, str);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) rf1VarS.w(tx7Var, 4, ss3.a, num);
                    i |= 16;
                    break;
                case 5:
                    du4Var = (du4) rf1VarS.w(tx7Var, 5, bu4.a, du4Var);
                    i |= 32;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new mt4(i, strJ, strJ2, list, str, num, du4Var);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        mt4 mt4Var = (mt4) obj;
        mt4Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = mt4.g;
        String str = mt4Var.a;
        du4 du4Var = mt4Var.f;
        Integer num = mt4Var.e;
        String str2 = mt4Var.d;
        List list = mt4Var.c;
        String str3 = mt4Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str3, "")) {
            ep8VarA.w(tx7Var, 1, str3);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 3, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || num != null) {
            ep8VarA.r(tx7Var, 4, ss3.a, num);
        }
        if (ep8VarA.y(tx7Var) || du4Var != null) {
            ep8VarA.r(tx7Var, 5, bu4.a, du4Var);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = mt4.g;
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, g84VarArr[2].getValue(), y76.F(np8Var), y76.F(ss3.a), y76.F(bu4.a)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
