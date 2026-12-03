package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zk1 implements Iterable {
    public final Object X = new Object();
    public final HashMap Y = new HashMap();
    public Set Z = Collections.EMPTY_SET;
    public List h0 = Collections.EMPTY_LIST;

    public final int a(ea2 ea2Var) {
        int iIntValue;
        synchronized (this.X) {
            try {
                iIntValue = this.Y.containsKey(ea2Var) ? ((Integer) this.Y.get(ea2Var)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it;
        synchronized (this.X) {
            it = this.h0.iterator();
        }
        return it;
    }
}
