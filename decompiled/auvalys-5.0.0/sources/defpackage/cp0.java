package defpackage;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface cp0 extends yo0 {
    Object C();

    h57 D();

    List F(int i);

    boolean G(ArrayList arrayList);

    Set J();

    Set M();

    boolean O();

    void P(ym0 ym0Var);

    @Override // defpackage.yo0
    default oq0 d() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new io0() { // from class: bp0
            @Override // defpackage.io0
            public final List a(List list) {
                String strI = this.b.i();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    yo0 yo0Var = (yo0) it.next();
                    d6.r(yo0Var instanceof cp0);
                    if (((cp0) yo0Var).i().equals(strI)) {
                        return Collections.singletonList(yo0Var);
                    }
                }
                qi0.p(u06.n("Unable to find camera with id ", strI, " from list of available cameras."));
                return null;
            }
        });
        linkedHashSet.add(new uc4(t()));
        return new oq0(linkedHashSet, null, null);
    }

    void g(rs0 rs0Var);

    boolean h();

    String i();

    Rect o();

    default void q(aj0 aj0Var) {
        aj0Var.getClass();
        lo8.b = aj0Var;
    }

    void v(ss ssVar, us0 us0Var);

    void z(us0 us0Var);

    default cp0 m() {
        return this;
    }
}
