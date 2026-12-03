package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wf0 extends y1 {
    public final /* synthetic */ byte Z = 1;
    public final Object h0;

    public wf0(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.h0 = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.Z;
        Object obj = this.h0;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    ju1.p();
                    break;
                } else {
                    int i = this.X;
                    this.X = i + 1;
                    break;
                }
            default:
                if (!hasNext()) {
                    ju1.p();
                    break;
                } else {
                    this.X++;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.Z;
        Object obj = this.h0;
        switch (b) {
            case 0:
                if (!hasPrevious()) {
                    ju1.p();
                    break;
                } else {
                    int i = this.X - 1;
                    this.X = i;
                    break;
                }
            default:
                if (!hasPrevious()) {
                    ju1.p();
                    break;
                } else {
                    this.X--;
                    break;
                }
        }
        return null;
    }

    public wf0(int i, Object obj) {
        super(i, 1);
        this.h0 = obj;
    }
}
