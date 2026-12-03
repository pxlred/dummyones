package defpackage;

import java.io.Serializable;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xb5 {
    public boolean a;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e;
    public Object f;
    public Serializable g;
    public Cloneable h;

    public xb5(qo7 qo7Var, vy5 vy5Var) {
        this.d = qo7Var;
        this.e = vy5Var;
        this.f = new jm8((byte) 6);
        this.g = new LinkedHashMap();
        this.c = true;
    }

    public void a() {
        qo7 qo7Var = (qo7) this.d;
        if (qo7Var.g().i != oh4.Y) {
            qi0.p("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.a) {
                qi0.p("SavedStateRegistry was already attached.");
                return;
            }
            ((vy5) this.e).a();
            qo7Var.g().a(new u((Object) this, (byte) 4));
            this.a = true;
        }
    }

    public xb5() {
        this.f = od7.k0;
        this.b = true;
        xt2 xt2Var = fm3.Y;
        this.g = jd7.i0;
    }
}
