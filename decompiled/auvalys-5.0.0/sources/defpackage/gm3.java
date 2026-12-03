package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class gm3 extends ba0 implements Serializable {
    public final transient od7 i0;
    public final transient int j0;

    public gm3(od7 od7Var, int i) {
        this.i0 = od7Var;
        this.j0 = i;
    }

    @Override // defpackage.t2
    public final boolean d(Object obj) {
        return obj != null && super.d(obj);
    }

    @Override // defpackage.t2
    public final Collection f() {
        return new km3(this);
    }

    @Override // defpackage.t2
    public final Collection h() {
        return (zl3) super.h();
    }

    @Override // defpackage.t2
    public final Iterator i() {
        return new jm3(this);
    }

    @Override // defpackage.t2
    public final Collection j(Object obj) {
        fm3 fm3Var = (fm3) this.i0.get(obj);
        if (fm3Var != null) {
            return fm3Var;
        }
        xt2 xt2Var = fm3.Y;
        return jd7.i0;
    }

    @Override // defpackage.t2
    public final Set k() {
        return this.i0.keySet();
    }

    @Override // defpackage.t2
    public final boolean l(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.t2
    public final int m() {
        return this.j0;
    }

    @Override // defpackage.t2
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public im3 a() {
        return this.i0;
    }
}
