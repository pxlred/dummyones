package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xz1 implements ul9 {
    public final a07 a;
    public final rm9 b;
    public volatile am9 c;
    public final AtomicBoolean d;

    public xz1(a07 a07Var, rm9 rm9Var) {
        a07Var.getClass();
        rm9Var.getClass();
        this.a = a07Var;
        this.b = rm9Var;
        this.d = new AtomicBoolean(false);
    }

    @Override // defpackage.ul9
    public final pz1 a() {
        am9 am9Var = this.c;
        if (am9Var != null) {
            return am9Var.a();
        }
        return rr5.v(this.b.e, null, new wz1(this, null, (byte) 2), 3);
    }

    @Override // defpackage.ul9
    public final Object b(vt8 vt8Var) {
        am9 am9Var = this.c;
        return am9Var != null ? am9Var.b(vt8Var) : rr5.x0(q42.v(this.b.d), new wz1(this, null, (byte) 0), vt8Var);
    }

    @Override // defpackage.ul9
    public final pz1 c(hm0 hm0Var, Map map) {
        am9 am9Var = this.c;
        if (am9Var != null) {
            return am9Var.c(hm0Var, map);
        }
        return rr5.v(this.b.e, null, new m0(this, (ek1) null, (Object) hm0Var, (Object) map, (byte) 25), 3);
    }

    @Override // defpackage.ul9
    public final void close() {
        if (this.d.getAndSet(true)) {
            return;
        }
        rr5.Y(this.b.e, null, null, new hr((ek1) null, (Object) this, (byte) 4), 3);
    }

    @Override // defpackage.ul9
    public final pz1 d(int i) {
        am9 am9Var = this.c;
        return am9Var != null ? am9Var.d(i) : rr5.v(this.b.e, null, new ea0(this, null, i), 3);
    }

    @Override // defpackage.ul9
    public final pz1 e(List list) {
        am9 am9Var = this.c;
        return am9Var != null ? am9Var.e(list) : rr5.v(this.b.e, null, new kh1(this, (ek1) null, list), 3);
    }

    @Override // defpackage.ul9
    public final pz1 f(LinkedHashSet linkedHashSet, boolean z) {
        am9 am9Var = this.c;
        return am9Var != null ? am9Var.f(linkedHashSet, z) : rr5.v(this.b.e, null, new s6(this, (ek1) null, z, linkedHashSet), 3);
    }

    @Override // defpackage.ul9
    public final pz1 g(Map map, tl9 tl9Var, vg1 vg1Var) {
        tl9Var.getClass();
        vg1Var.getClass();
        am9 am9Var = this.c;
        return am9Var != null ? am9Var.g(map, tl9Var, vg1Var) : rr5.v(this.b.e, null, new yb(this, (ek1) null, map, tl9Var, vg1Var), 3);
    }

    @Override // defpackage.ul9
    public final pz1 h(Map map, vg1 vg1Var) {
        vg1Var.getClass();
        am9 am9Var = this.c;
        if (am9Var != null) {
            return am9Var.h(map, vg1Var);
        }
        return rr5.v(this.b.e, null, new m0(this, (ek1) null, (Object) map, (Object) vg1Var, (byte) 24), 3);
    }

    @Override // defpackage.ul9
    public final pz1 i() {
        am9 am9Var = this.c;
        if (am9Var != null) {
            return am9Var.i();
        }
        return rr5.v(this.b.e, null, new wz1(this, null, (byte) 1), 3);
    }

    public final am9 j() {
        if (this.d.get()) {
            throw new CancellationException("UseCaseCameraRequestControl is closed");
        }
        am9 am9Var = this.c;
        if (am9Var != null) {
            return am9Var;
        }
        am9 am9Var2 = (am9) this.a.get();
        if (this.d.get()) {
            am9Var2.close();
            throw new CancellationException("UseCaseCameraRequestControl closed during initialization");
        }
        this.c = am9Var2;
        am9Var2.getClass();
        return am9Var2;
    }
}
