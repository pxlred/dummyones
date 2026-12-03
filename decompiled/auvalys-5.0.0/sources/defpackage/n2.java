package defpackage;

import java.util.Collection;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n2 extends k2 implements Set {
    public final /* synthetic */ e93 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(e93 e93Var, Object obj, Set set) {
        super(e93Var, obj, set, null);
        this.j0 = e93Var;
    }

    @Override // defpackage.k2, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zA0 = w02.A0((Set) this.Y, collection);
        if (zA0) {
            this.j0.j0 += this.Y.size() - size;
            c();
        }
        return zA0;
    }
}
