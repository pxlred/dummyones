package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class do8 implements jy7 {
    public final /* synthetic */ eo8 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ im9 d;
    public final /* synthetic */ z30 e;
    public final /* synthetic */ z30 f;

    public /* synthetic */ do8(eo8 eo8Var, String str, String str2, im9 im9Var, z30 z30Var, z30 z30Var2) {
        this.a = eo8Var;
        this.b = str;
        this.c = str2;
        this.d = im9Var;
        this.e = z30Var;
        this.f = z30Var2;
    }

    @Override // defpackage.jy7
    public final void a(ly7 ly7Var) {
        eo8 eo8Var = this.a;
        if (eo8Var.d() == null) {
            return;
        }
        o32.e0("StreamSharing", "SessionConfig onError: error = SESSION_ERROR_SURFACE_NEEDS_RESET");
        eo8Var.K(this.b, this.c, this.d, this.e, this.f);
        eo8Var.p();
        qv9 qv9Var = eo8Var.v;
        qv9Var.getClass();
        kl8.h();
        Iterator it = qv9Var.X.iterator();
        while (it.hasNext()) {
            qv9Var.c((jl9) it.next());
        }
    }
}
