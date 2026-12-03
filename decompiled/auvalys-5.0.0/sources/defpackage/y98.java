package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y98 implements m33 {
    public static final y98 a;
    private static final tx7 descriptor;

    static {
        y98 y98Var = new y98();
        a = y98Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.social.SocialAccount.Availability", y98Var, 4);
        tm6Var.l("name", true);
        tm6Var.l("available", true);
        tm6Var.l("reason", true);
        tm6Var.l("suggestions", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = aa8.e;
        boolean z = true;
        int i = 0;
        boolean zY = false;
        String strJ = null;
        String str = null;
        List list = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                zY = rf1VarS.y(tx7Var, 1);
                i |= 2;
            } else if (iF == 2) {
                str = (String) rf1VarS.w(tx7Var, 2, np8.a, str);
                i |= 4;
            } else {
                if (iF != 3) {
                    qi0.j(iF);
                    return null;
                }
                list = (List) rf1VarS.w(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
                i |= 8;
            }
        }
        rf1VarS.m(tx7Var);
        return new aa8(i, strJ, zY, str, list);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        aa8 aa8Var = (aa8) obj;
        aa8Var.getClass();
        List list = aa8Var.d;
        String str = aa8Var.c;
        boolean z = aa8Var.b;
        String str2 = aa8Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = aa8.e;
        if (ep8VarA.y(tx7Var) || !tt3.o0(str2, "")) {
            ep8VarA.w(tx7Var, 0, str2);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 1, z);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 2, np8.a, str);
        }
        if (ep8VarA.y(tx7Var) || list != null) {
            ep8VarA.r(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = aa8.e;
        np8 np8Var = np8.a;
        return new w44[]{np8Var, ld0.a, y76.F(np8Var), y76.F((w44) g84VarArr[3].getValue())};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
