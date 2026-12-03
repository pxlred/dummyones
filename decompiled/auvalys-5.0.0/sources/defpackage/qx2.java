package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qx2 implements nk3 {
    public final nk3 Y;
    public final Object X = new Object();
    public final HashSet Z = new HashSet();

    public qx2(nk3 nk3Var) {
        this.Y = nk3Var;
    }

    @Override // defpackage.nk3
    public ak3 Y() {
        return this.Y.Y();
    }

    @Override // defpackage.nk3
    public int a() {
        return this.Y.a();
    }

    @Override // defpackage.nk3
    public int b() {
        return this.Y.b();
    }

    @Override // defpackage.ll3, java.lang.AutoCloseable
    public void close() {
        HashSet hashSet;
        this.Y.close();
        synchronized (this.X) {
            hashSet = new HashSet(this.Z);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((px2) it.next()).d(this);
        }
    }

    public final void d(px2 px2Var) {
        synchronized (this.X) {
            this.Z.add(px2Var);
        }
    }

    @Override // defpackage.nk3, defpackage.tj9
    public Object e(Class cls) {
        return this.Y.e(cls);
    }

    @Override // defpackage.nk3
    public final int getFormat() {
        return this.Y.getFormat();
    }

    @Override // defpackage.nk3
    public mk3[] k() {
        return this.Y.k();
    }

    @Override // defpackage.nk3
    public List w0() {
        return this.Y.w0();
    }
}
