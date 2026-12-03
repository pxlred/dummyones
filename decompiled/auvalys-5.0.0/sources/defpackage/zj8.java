package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zj8 implements yj8 {
    public final ny X = new ny(0);

    public final boolean f(int i) {
        return (this.X.get() & i) != 0;
    }

    public final void g(int i) {
        ny nyVar;
        int i2;
        do {
            nyVar = this.X;
            i2 = nyVar.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!nyVar.compareAndSet(i2, i2 | i));
    }
}
