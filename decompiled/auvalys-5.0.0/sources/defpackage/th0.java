package defpackage;

import android.content.Context;
import java.util.ArrayDeque;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class th0 implements y33 {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public th0(List list) {
        this.b = fm3.k(list);
    }

    @Override // defpackage.y33
    public final g43 b(Context context, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                w02.z("HDR support not yet implemented.", !z);
                ph0 ph0Var = new ph0();
                ph0Var.c = (sh0) obj;
                ph0Var.d = new ArrayDeque();
                ph0Var.e = new ArrayDeque();
                ph0Var.f = new n85((byte) 17);
                ph0Var.a = -1;
                ph0Var.b = -1;
                return new z47(z, ph0Var);
            default:
                return new z36(context, z, (fm3) obj);
        }
    }

    public th0(sh0 sh0Var) {
        this.b = sh0Var;
    }
}
