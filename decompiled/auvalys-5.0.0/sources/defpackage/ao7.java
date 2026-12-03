package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ao7 implements m33 {
    public static final ao7 a;
    private static final tx7 descriptor;

    static {
        ao7 ao7Var = new ao7();
        a = ao7Var;
        tm6 tm6Var = new tm6("com.auvalys.music.playback.SavedQueue", ao7Var, 5);
        tm6Var.l("items", false);
        tm6Var.l("order", true);
        tm6Var.l("title", true);
        tm6Var.l("feed", true);
        tm6Var.l("savedAt", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = co7.f;
        int i = 0;
        List list = null;
        List list2 = null;
        String str = null;
        wn7 wn7Var = null;
        long jD = 0;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                list = (List) rf1VarS.p(tx7Var, 0, (w44) g84VarArr[0].getValue(), list);
                i |= 1;
            } else if (iF == 1) {
                list2 = (List) rf1VarS.w(tx7Var, 1, (w44) g84VarArr[1].getValue(), list2);
                i |= 2;
            } else if (iF == 2) {
                str = (String) rf1VarS.w(tx7Var, 2, np8.a, str);
                i |= 4;
            } else if (iF == 3) {
                wn7Var = (wn7) rf1VarS.w(tx7Var, 3, un7.a, wn7Var);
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
        return new co7(i, list, list2, str, wn7Var, jD);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        co7 co7Var = (co7) obj;
        co7Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = co7.f;
        w44 w44Var = (w44) g84VarArr[0].getValue();
        List list = co7Var.a;
        long j = co7Var.e;
        wn7 wn7Var = co7Var.d;
        String str = co7Var.c;
        List list2 = co7Var.b;
        ep8VarA.s(tx7Var, 0, w44Var, list);
        if (ep8VarA.y(tx7Var) || list2 != null) {
            ep8VarA.r(tx7Var, 1, (w44) g84VarArr[1].getValue(), list2);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 2, np8.a, str);
        }
        if (ep8VarA.y(tx7Var) || wn7Var != null) {
            ep8VarA.r(tx7Var, 3, un7.a, wn7Var);
        }
        if (ep8VarA.y(tx7Var) || j != System.currentTimeMillis()) {
            ep8VarA.p(tx7Var, 4, j);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = co7.f;
        return new w44[]{g84VarArr[0].getValue(), y76.F((w44) g84VarArr[1].getValue()), y76.F(np8.a), y76.F(un7.a), qy4.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
