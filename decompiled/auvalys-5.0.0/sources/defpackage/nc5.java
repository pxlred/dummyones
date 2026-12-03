package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nc5 implements ld5 {
    public final te5 Y;
    public final /* synthetic */ oc5 h0;
    public final Object X = new Object();
    public final ArrayList Z = new ArrayList();

    public nc5(oc5 oc5Var, te5 te5Var) {
        this.h0 = oc5Var;
        this.Y = te5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nc5) {
            return this.Y.equals(((nc5) obj).Y);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.Y);
    }

    @Override // defpackage.ld5
    public final void k(int i, String str, hc5 hc5Var) {
        Bundle bundle = hc5Var != null ? hc5Var.a : null;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        Bundle bundle2 = bundle;
        if (str == null) {
            qi0.n("parentId cannot be null in notifyChildrenChanged");
        } else {
            if (bundle2 == null) {
                qi0.n("options cannot be null in notifyChildrenChanged");
                return;
            }
            r81 r81Var = this.h0.X;
            r81Var.getClass();
            ((oc5) r81Var.h0).k0.post(new s85(r81Var, this.Y, str, bundle2, (byte) 0));
        }
    }
}
