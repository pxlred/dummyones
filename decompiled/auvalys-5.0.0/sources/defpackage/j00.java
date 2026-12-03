package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j00 implements gy5 {
    public final int X;
    public final int Y;

    public j00(int i, int i2, int i3) {
        w02.A(i >= 0 && i2 >= 0);
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.gy5
    public int i(int i) {
        if (i >= 0 && i <= this.Y) {
            y76.Z(i, this.X, i);
        }
        return i;
    }

    @Override // defpackage.gy5
    public int n(int i) {
        if (i >= 0 && i <= this.X) {
            y76.Y(i, this.Y, i);
        }
        return i;
    }

    public j00(int i, int i2, int i3, int i4) {
        this.X = i3;
        this.Y = i4;
        mj7.I0(i2);
        mj7.I0(i);
    }

    public /* synthetic */ j00(int i, int i2) {
        this.X = i;
        this.Y = i2;
    }
}
