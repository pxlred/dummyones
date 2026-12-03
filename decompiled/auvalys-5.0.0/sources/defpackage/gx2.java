package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gx2 implements Comparable {
    public final int X;
    public final int Y;
    public final String Z;
    public final String h0;

    public gx2(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.X = i;
        this.Y = i2;
        this.Z = str;
        this.h0 = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        gx2 gx2Var = (gx2) obj;
        gx2Var.getClass();
        int i = this.X - gx2Var.X;
        return i == 0 ? this.Y - gx2Var.Y : i;
    }
}
