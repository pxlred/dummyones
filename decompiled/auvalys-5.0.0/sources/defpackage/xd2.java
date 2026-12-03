package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xd2 implements wd2 {
    public final int X;
    public int Y = -1;
    public int Z = -1;

    public xd2(int i) {
        this.X = i;
    }

    @Override // defpackage.wd2
    public final boolean I(CharSequence charSequence, int i, int i2, lh9 lh9Var) {
        int i3 = this.X;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.Y = i;
        this.Z = i2;
        return false;
    }

    @Override // defpackage.wd2
    public final Object r() {
        return this;
    }
}
