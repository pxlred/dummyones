package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class do7 implements m33 {
    public static final do7 a;
    private static final tx7 descriptor;

    static {
        do7 do7Var = new do7();
        a = do7Var;
        tm6 tm6Var = new tm6("com.auvalys.music.playback.SavedSimilar", do7Var, 1);
        tm6Var.l("items", false);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = fo7.b;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else {
                if (iF != 0) {
                    qi0.j(iF);
                    return null;
                }
                list = (List) rf1VarS.p(tx7Var, 0, (w44) g84VarArr[0].getValue(), list);
                i = 1;
            }
        }
        rf1VarS.m(tx7Var);
        return new fo7(i, list);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        fo7 fo7Var = (fo7) obj;
        fo7Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        ep8VarA.s(tx7Var, 0, (w44) fo7.b[0].getValue(), fo7Var.a);
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{fo7.b[0].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
