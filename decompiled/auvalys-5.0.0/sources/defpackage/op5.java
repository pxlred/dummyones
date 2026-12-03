package defpackage;

import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class op5 implements m33 {
    public static final op5 a;
    private static final tx7 descriptor;

    static {
        op5 op5Var = new op5();
        a = op5Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.playback.alarm.MusicAlarm", op5Var, 8);
        tm6Var.l("id", true);
        tm6Var.l("hour", true);
        tm6Var.l("minute", true);
        tm6Var.l("enabled", true);
        tm6Var.l("playlistId", true);
        tm6Var.l("playlistTitle", true);
        tm6Var.l("random", true);
        tm6Var.l("days", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = qp5.i;
        Object obj = null;
        boolean z = true;
        Set set = null;
        String strJ = null;
        String str = null;
        String str2 = null;
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strJ = rf1VarS.j(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    iQ = rf1VarS.q(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iQ2 = rf1VarS.q(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    zY = rf1VarS.y(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) rf1VarS.w(tx7Var, 4, np8.a, str);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) rf1VarS.w(tx7Var, 5, np8.a, str2);
                    i |= 32;
                    break;
                case 6:
                    zY2 = rf1VarS.y(tx7Var, 6);
                    i |= 64;
                    break;
                case 7:
                    set = (Set) rf1VarS.p(tx7Var, 7, (w44) g84VarArr[7].getValue(), set);
                    i |= 128;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new qp5(i, strJ, iQ, iQ2, zY, str, str2, zY2, set);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    @Override // defpackage.w44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ep8 ep8Var, Object obj) {
        qp5 qp5Var = (qp5) obj;
        qp5Var.getClass();
        Set set = qp5Var.h;
        boolean z = qp5Var.g;
        String str = qp5Var.f;
        String str2 = qp5Var.e;
        boolean z2 = qp5Var.d;
        int i = qp5Var.c;
        int i2 = qp5Var.b;
        String str3 = qp5Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = qp5.i;
        if (ep8VarA.y(tx7Var)) {
            ep8VarA.w(tx7Var, 0, str3);
        } else {
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!tt3.o0(str3, string)) {
            }
        }
        if (ep8VarA.y(tx7Var) || i2 != 7) {
            ep8VarA.n(1, i2, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(2, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || !z2) {
            ep8VarA.c(tx7Var, 3, z2);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 5, np8.a, str);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 6, z);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(set, le2.X)) {
            ep8VarA.s(tx7Var, 7, (w44) g84VarArr[7].getValue(), set);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = qp5.i;
        np8 np8Var = np8.a;
        ss3 ss3Var = ss3.a;
        ld0 ld0Var = ld0.a;
        return new w44[]{np8Var, ss3Var, ss3Var, ld0Var, y76.F(np8Var), y76.F(np8Var), ld0Var, g84VarArr[7].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
