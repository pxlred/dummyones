package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wg2 implements m33 {
    public static final wg2 a;
    private static final tx7 descriptor;

    static {
        wg2 wg2Var = new wg2();
        a = wg2Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.sound.eq.EqData", wg2Var, 4);
        tm6Var.l("sliderGains", true);
        tm6Var.l("active", true);
        tm6Var.l("userPresets", true);
        tm6Var.l("profiles", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = yg2.e;
        boolean z = true;
        int i = 0;
        List list = null;
        og2 og2Var = null;
        List list2 = null;
        List list3 = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                list = (List) rf1VarS.p(tx7Var, 0, (w44) g84VarArr[0].getValue(), list);
                i |= 1;
            } else if (iF == 1) {
                og2Var = (og2) rf1VarS.p(tx7Var, 1, (w44) g84VarArr[1].getValue(), og2Var);
                i |= 2;
            } else if (iF == 2) {
                list2 = (List) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), list2);
                i |= 4;
            } else {
                if (iF != 3) {
                    qi0.j(iF);
                    return null;
                }
                list3 = (List) rf1VarS.p(tx7Var, 3, (w44) g84VarArr[3].getValue(), list3);
                i |= 8;
            }
        }
        rf1VarS.m(tx7Var);
        return new yg2(i, list, og2Var, list2, list3);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    @Override // defpackage.w44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ep8 ep8Var, Object obj) {
        yg2 yg2Var = (yg2) obj;
        yg2Var.getClass();
        List list = yg2Var.d;
        List list2 = yg2Var.c;
        og2 og2Var = yg2Var.b;
        List list3 = yg2Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = yg2.e;
        if (ep8VarA.y(tx7Var)) {
            ep8VarA.s(tx7Var, 0, (w44) g84VarArr[0].getValue(), list3);
        } else {
            ArrayList arrayList = new ArrayList(10);
            for (int i = 0; i < 10; i++) {
                arrayList.add(Double.valueOf(0.0d));
            }
            if (!tt3.o0(list3, arrayList)) {
            }
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(og2Var, ng2.INSTANCE)) {
            ep8VarA.s(tx7Var, 1, (w44) g84VarArr[1].getValue(), og2Var);
        }
        boolean zY = ep8VarA.y(tx7Var);
        ge2 ge2Var = ge2.X;
        if (zY || !tt3.o0(list2, ge2Var)) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), list2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2Var)) {
            ep8VarA.s(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = yg2.e;
        return new w44[]{g84VarArr[0].getValue(), g84VarArr[1].getValue(), g84VarArr[2].getValue(), g84VarArr[3].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}
