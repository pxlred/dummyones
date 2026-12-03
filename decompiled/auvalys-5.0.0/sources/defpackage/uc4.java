package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uc4 implements io0 {
    public final int b;

    public uc4(int i) {
        this.b = i;
    }

    @Override // defpackage.io0
    public final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yo0 yo0Var = (yo0) it.next();
            d6.q("The camera info doesn't contain internal implementation.", yo0Var instanceof cp0);
            if (yo0Var.t() == this.b) {
                arrayList.add(yo0Var);
            }
        }
        return arrayList;
    }
}
