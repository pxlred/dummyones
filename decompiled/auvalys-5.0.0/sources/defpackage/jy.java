package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jy implements x98 {
    public final /* synthetic */ byte X = 1;
    public int Y;
    public long Z;
    public int h0;

    public jy(long j, int i, int i2) {
        this.Y = i;
        this.Z = j;
        this.h0 = i2;
    }

    public String toString() {
        switch (this.X) {
            case 0:
                StringBuilder sb = new StringBuilder("AtomSizeTooSmall{type=");
                sb.append(ao9.X(this.Y));
                sb.append(", size=");
                sb.append(this.Z);
                sb.append(", minHeaderSize=");
                return u06.p(sb, this.h0, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ jy() {
    }
}
