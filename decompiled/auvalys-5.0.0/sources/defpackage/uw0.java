package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uw0 extends tw0 {
    public final /* synthetic */ byte X;
    public final char Y;

    public /* synthetic */ uw0(char c, byte b) {
        this.X = b;
        this.Y = c;
    }

    @Override // defpackage.xw0
    public final boolean b(char c) {
        switch (this.X) {
            case 0:
                if (c == this.Y) {
                }
                break;
            default:
                if (c != this.Y) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.tw0, defpackage.xw0
    public final xw0 c() {
        switch (this.X) {
            case 0:
                return new uw0(this.Y, (byte) 1);
            default:
                return new uw0(this.Y, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.X;
        char c = this.Y;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + xw0.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + xw0.d(c) + "')";
        }
    }
}
