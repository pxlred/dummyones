package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hr0 {
    public final List a;

    public hr0(List list) {
        this.a = list;
        q36 q36Var = (q36) i81.J0(list);
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((q36) it.next()).b != q36Var.b) {
                qi0.p("All outputs must have the same format!");
                throw null;
            }
        }
    }

    public final String toString() {
        return "CameraStream.Config(outputs=" + this.a + ", imageSourceConfig=null)";
    }
}
