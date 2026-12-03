package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bb implements m33 {
    public static final bb a;
    private static final tx7 descriptor;

    static {
        bb bbVar = new bb();
        a = bbVar;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.playback.alarm.AlarmFile", bbVar, 2);
        tm6Var.l("version", true);
        tm6Var.l("alarms", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = db.c;
        boolean z = true;
        int i = 0;
        int iQ = 0;
        List list = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                iQ = rf1VarS.q(tx7Var, 0);
                i |= 1;
            } else {
                if (iF != 1) {
                    qi0.j(iF);
                    return null;
                }
                list = (List) rf1VarS.p(tx7Var, 1, (w44) g84VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new db(i, iQ, list);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        db dbVar = (db) obj;
        dbVar.getClass();
        List list = dbVar.b;
        int i = dbVar.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = db.c;
        if (ep8VarA.y(tx7Var) || i != 1) {
            ep8VarA.n(0, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 1, (w44) g84VarArr[1].getValue(), list);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{ss3.a, db.c[1].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
