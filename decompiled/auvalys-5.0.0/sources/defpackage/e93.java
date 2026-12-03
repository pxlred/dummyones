package defpackage;

import java.util.Collection;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e93 extends o2 {
    public final transient byte k0;

    public e93() {
        super(tc1.b(12));
        this.k0 = (byte) 2;
    }

    @Override // defpackage.o2, defpackage.t2
    public final Collection h() {
        return (Set) super.h();
    }

    @Override // defpackage.o2, defpackage.t2
    public final Collection j(Object obj) {
        return (Set) super.j(obj);
    }

    @Override // defpackage.o2
    public final Collection n() {
        return vc1.a(this.k0);
    }

    @Override // defpackage.o2
    public final Collection p(Object obj, Collection collection) {
        return new n2(this, obj, (Set) collection);
    }
}
