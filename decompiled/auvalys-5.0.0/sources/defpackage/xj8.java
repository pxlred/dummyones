package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xj8 extends s1 implements Iterator, o44 {
    public final /* synthetic */ byte k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xj8(t98 t98Var, Iterator it, byte b) {
        super(t98Var, it);
        this.k0 = b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.k0) {
            case 0:
                a();
                if (((Map.Entry) this.i0) == null) {
                    w57.m();
                    break;
                } else {
                    break;
                }
            case 1:
                Map.Entry entry = (Map.Entry) this.j0;
                if (entry == null) {
                    w57.m();
                    break;
                } else {
                    a();
                    break;
                }
            default:
                Map.Entry entry2 = (Map.Entry) this.j0;
                if (entry2 == null) {
                    w57.m();
                    break;
                } else {
                    a();
                    break;
                }
        }
        return null;
    }
}
