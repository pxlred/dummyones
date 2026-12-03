package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rw0 extends tw0 {
    public static final rw0 Z = new rw0("CharMatcher.any()", (byte) 0);
    public static final rw0 h0 = new rw0("CharMatcher.ascii()", (byte) 1);
    public static final rw0 i0 = new rw0("CharMatcher.javaIsoControl()", (byte) 2);
    public static final rw0 j0 = new rw0("CharMatcher.none()", (byte) 3);
    public final String X;
    public final /* synthetic */ byte Y;

    public rw0(String str, byte b) {
        this.Y = b;
        this.X = str;
    }

    @Override // defpackage.xw0
    public final boolean b(char c) {
        switch (this.Y) {
            case 0:
                return true;
            case 1:
                return c <= 127;
            case 2:
                return c <= 31 || (c >= 127 && c <= 159);
            default:
                return false;
        }
    }

    @Override // defpackage.tw0, defpackage.xw0
    public xw0 c() {
        switch (this.Y) {
            case 0:
                return j0;
            case 3:
                return Z;
            default:
                return super.c();
        }
    }

    public final String toString() {
        return this.X;
    }
}
