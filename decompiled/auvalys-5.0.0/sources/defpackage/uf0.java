package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class uf0 {
    public final /* synthetic */ byte X = 0;
    public int Y;

    public uf0(int i) {
        this.Y = i;
    }

    public static String b(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public void a(int i) {
        this.Y = i | this.Y;
    }

    public boolean c(int i) {
        return (this.Y & i) == i;
    }

    public String toString() {
        switch (this.X) {
            case 1:
                return b(this.Y);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ uf0() {
    }
}
