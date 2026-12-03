package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface wg1 {
    static void k(mq5 mq5Var, wg1 wg1Var, wg1 wg1Var2, i30 i30Var) {
        if (!Objects.equals(i30Var, gk3.B)) {
            mq5Var.x(i30Var, wg1Var2.i(i30Var), wg1Var2.d(i30Var));
            return;
        }
        wf7 wf7Var = (wf7) wg1Var2.a(i30Var, null);
        wf7 wf7Var2 = (wf7) wg1Var.a(i30Var, null);
        vg1 vg1VarI = wg1Var2.i(i30Var);
        if (wf7Var == null) {
            wf7Var = wf7Var2;
        } else if (wf7Var2 != null) {
            t tVar = wf7Var2.a;
            xf7 xf7Var = wf7Var2.b;
            t tVar2 = wf7Var.a;
            if (tVar2 != null) {
                tVar = tVar2;
            }
            xf7 xf7Var2 = wf7Var.b;
            if (xf7Var2 != null) {
                xf7Var = xf7Var2;
            }
            wf7Var = new wf7(tVar, xf7Var);
        }
        mq5Var.x(i30Var, vg1VarI, wf7Var);
    }

    static k26 l(wg1 wg1Var, wg1 wg1Var2) {
        if (wg1Var == null && wg1Var2 == null) {
            return k26.Z;
        }
        mq5 mq5VarW = wg1Var2 != null ? mq5.w(wg1Var2) : mq5.v();
        if (wg1Var != null) {
            Iterator it = wg1Var.c().iterator();
            while (it.hasNext()) {
                k(mq5VarW, wg1Var2, wg1Var, (i30) it.next());
            }
        }
        return k26.m(mq5VarW);
    }

    Object a(i30 i30Var, Object obj);

    Set c();

    Object d(i30 i30Var);

    Set e(i30 i30Var);

    Object f(i30 i30Var, vg1 vg1Var);

    boolean g(i30 i30Var);

    void h(tc tcVar);

    vg1 i(i30 i30Var);
}
