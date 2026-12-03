package defpackage;

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s68 implements m33 {
    public static final s68 a;
    private static final tx7 descriptor;

    static {
        s68 s68Var = new s68();
        a = s68Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.playback.sleep.SleepSchedule", s68Var, 8);
        tm6Var.l("mode", true);
        tm6Var.l("daily", true);
        tm6Var.l("weekdays", true);
        tm6Var.l("weekends", true);
        tm6Var.l("customDays", true);
        tm6Var.l("custom", true);
        tm6Var.l("weekdaysOn", true);
        tm6Var.l("weekendsOn", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = u68.i;
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zY = false;
        boolean zY2 = false;
        a78 a78Var = null;
        h78 h78Var = null;
        h78 h78Var2 = null;
        h78 h78Var3 = null;
        Set set = null;
        Map map = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    a78Var = (a78) rf1VarS.p(tx7Var, 0, (w44) g84VarArr[0].getValue(), a78Var);
                    i |= 1;
                    break;
                case 1:
                    h78Var = (h78) rf1VarS.p(tx7Var, 1, f78.a, h78Var);
                    i |= 2;
                    break;
                case 2:
                    h78Var2 = (h78) rf1VarS.p(tx7Var, 2, f78.a, h78Var2);
                    i |= 4;
                    break;
                case 3:
                    h78Var3 = (h78) rf1VarS.p(tx7Var, 3, f78.a, h78Var3);
                    i |= 8;
                    break;
                case 4:
                    set = (Set) rf1VarS.p(tx7Var, 4, (w44) g84VarArr[4].getValue(), set);
                    i |= 16;
                    break;
                case 5:
                    map = (Map) rf1VarS.p(tx7Var, 5, (w44) g84VarArr[5].getValue(), map);
                    i |= 32;
                    break;
                case 6:
                    zY = rf1VarS.y(tx7Var, 6);
                    i |= 64;
                    continue;
                case 7:
                    zY2 = rf1VarS.y(tx7Var, 7);
                    i |= 128;
                    continue;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new u68(i, a78Var, h78Var, h78Var2, h78Var3, set, map, zY, zY2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        u68 u68Var = (u68) obj;
        u68Var.getClass();
        boolean z = u68Var.h;
        boolean z2 = u68Var.g;
        Map map = u68Var.f;
        Set set = u68Var.e;
        h78 h78Var = u68Var.d;
        h78 h78Var2 = u68Var.c;
        h78 h78Var3 = u68Var.b;
        a78 a78Var = u68Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = u68.i;
        if (ep8VarA.y(tx7Var) || a78Var != a78.Y) {
            ep8VarA.s(tx7Var, 0, (w44) g84VarArr[0].getValue(), a78Var);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(h78Var3, new h78())) {
            ep8VarA.s(tx7Var, 1, f78.a, h78Var3);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(h78Var2, new h78())) {
            ep8VarA.s(tx7Var, 2, f78.a, h78Var2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(h78Var, new h78())) {
            ep8VarA.s(tx7Var, 3, f78.a, h78Var);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(set, rt.i1(new Integer[]{1, 2, 3, 4, 5}))) {
            ep8VarA.s(tx7Var, 4, (w44) g84VarArr[4].getValue(), set);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(map, he2.X)) {
            ep8VarA.s(tx7Var, 5, (w44) g84VarArr[5].getValue(), map);
        }
        if (ep8VarA.y(tx7Var) || !z2) {
            ep8VarA.c(tx7Var, 6, z2);
        }
        if (ep8VarA.y(tx7Var) || !z) {
            ep8VarA.c(tx7Var, 7, z);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = u68.i;
        f78 f78Var = f78.a;
        ld0 ld0Var = ld0.a;
        return new w44[]{g84VarArr[0].getValue(), f78Var, f78Var, f78Var, g84VarArr[4].getValue(), g84VarArr[5].getValue(), ld0Var, ld0Var};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
