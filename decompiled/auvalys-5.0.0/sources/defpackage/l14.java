package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l14 extends jj9 {
    public final Object X;
    public boolean Y;

    public l14(Object obj) {
        this.X = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.Y;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.Y) {
            ju1.p();
            return null;
        }
        this.Y = true;
        return this.X;
    }
}
