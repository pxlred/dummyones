package defpackage;

import java.util.Collection;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pm3 extends xl3 {
    @Override // defpackage.yl3
    public final /* bridge */ /* synthetic */ yl3 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final void g(Collection collection) {
        collection.getClass();
        d(collection);
    }

    public final qm3 h() {
        int i = this.b;
        if (i == 0) {
            int i2 = qm3.Z;
            return qd7.n0;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            qm3 qm3VarJ = qm3.j(i, objArr);
            this.b = qm3VarJ.size();
            this.c = true;
            return qm3VarJ;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = qm3.Z;
        return new b68(obj);
    }
}
