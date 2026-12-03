package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class q09 implements m33 {
    public static final q09 a;
    private static final tx7 descriptor;

    static {
        q09 q09Var = new q09();
        a = q09Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.temu.TemuInfo", q09Var, 5);
        tm6Var.l("id", false);
        tm6Var.l("code", true);
        tm6Var.l("createdAt", true);
        tm6Var.l("createdBy", true);
        tm6Var.l("members", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = s09.f;
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        List list = null;
        long jD = 0;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                strJ2 = rf1VarS.j(tx7Var, 1);
                i |= 2;
            } else if (iF == 2) {
                jD = rf1VarS.D(tx7Var, 2);
                i |= 4;
            } else if (iF == 3) {
                strJ3 = rf1VarS.j(tx7Var, 3);
                i |= 8;
            } else {
                if (iF != 4) {
                    qi0.j(iF);
                    return null;
                }
                list = (List) rf1VarS.p(tx7Var, 4, (w44) g84VarArr[4].getValue(), list);
                i |= 16;
            }
        }
        rf1VarS.m(tx7Var);
        return new s09(i, strJ, strJ2, jD, strJ3, list);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        s09 s09Var = (s09) obj;
        s09Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = s09.f;
        String str = s09Var.a;
        List list = s09Var.e;
        String str2 = s09Var.d;
        long j = s09Var.c;
        String str3 = s09Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str3, "")) {
            ep8VarA.w(tx7Var, 1, str3);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 2, j);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str2, "")) {
            ep8VarA.w(tx7Var, 3, str2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 4, (w44) g84VarArr[4].getValue(), list);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = s09.f;
        np8 np8Var = np8.a;
        return new w44[]{np8Var, np8Var, qy4.a, np8Var, g84VarArr[4].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
