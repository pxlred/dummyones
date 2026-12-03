package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ey2 implements AutoCloseable {
    public final Object X = new Object();
    public final et Y = new et();
    public boolean Z;

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.X) {
            if (this.Z) {
                return;
            }
            this.Z = true;
            List listS1 = i81.s1(this.Y);
            this.Y.clear();
            Iterator it = listS1.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                df5.b();
            }
        }
    }

    public final ArrayList d() {
        ArrayList arrayList;
        synchronized (this.X) {
            try {
                et etVar = this.Y;
                arrayList = new ArrayList(j81.r0(etVar, 10));
                Iterator it = etVar.iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final void j(ef7 ef7Var) {
        ef7Var.getClass();
        synchronized (this.X) {
            try {
                if (this.Z) {
                    return;
                }
                Iterator it = this.Y.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
