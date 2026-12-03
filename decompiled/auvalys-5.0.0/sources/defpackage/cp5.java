package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cp5 extends t2 {
    public final t2 i0;
    public final cj4 j0;

    public cp5(t2 t2Var, cj4 cj4Var) {
        t2Var.getClass();
        this.i0 = t2Var;
        this.j0 = cj4Var;
    }

    @Override // defpackage.t2
    public final void b() {
        this.i0.b();
    }

    @Override // defpackage.t2
    public final Map e() {
        return new p65(this.i0.a(), new dp5(this, (byte) 0));
    }

    @Override // defpackage.t2
    public final Collection f() {
        return new r2(this, (byte) 0);
    }

    @Override // defpackage.t2
    public final Set g() {
        return this.i0.k();
    }

    @Override // defpackage.t2
    public final Iterator i() {
        return new h14(this.i0.h().iterator(), new m65(this.j0));
    }

    @Override // defpackage.t2
    public final Collection j(Object obj) {
        return x32.T(new k65(this.j0, obj), (List) this.i0.j(obj));
    }

    @Override // defpackage.t2
    public final boolean l(Object obj, Object obj2) {
        return j(obj).remove(obj2);
    }

    @Override // defpackage.t2
    public final int m() {
        return this.i0.m();
    }
}
