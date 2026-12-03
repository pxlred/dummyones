package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wf9 extends vf9 {
    public final /* synthetic */ byte h0;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.h0) {
            case 0:
                int i = this.Z;
                this.Z = i + 2;
                Object[] objArr = this.X;
                return new d65(objArr[i], objArr[i + 1], (byte) 0);
            case 1:
                int i2 = this.Z;
                this.Z = i2 + 2;
                return this.X[i2];
            default:
                int i3 = this.Z;
                this.Z = i3 + 2;
                return this.X[i3 + 1];
        }
    }
}
