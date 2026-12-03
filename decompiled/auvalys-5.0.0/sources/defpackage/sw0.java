package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class sw0 extends xw0 {
    public final /* synthetic */ byte X = 0;
    public final Object Y;

    public sw0(String str) {
        char[] charArray = str.toString().toCharArray();
        this.Y = charArray;
        Arrays.sort(charArray);
    }

    @Override // defpackage.tt6
    public final boolean apply(Object obj) {
        switch (this.X) {
        }
        return b(((Character) obj).charValue());
    }

    @Override // defpackage.xw0
    public final boolean b(char c) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((xw0) obj).b(c);
        }
    }

    @Override // defpackage.xw0
    public xw0 c() {
        switch (this.X) {
            case 1:
                return (xw0) this.Y;
            default:
                return super.c();
        }
    }

    public final String toString() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
                for (char c : (char[]) obj) {
                    sb.append(xw0.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((xw0) obj) + ".negate()";
        }
    }

    public sw0(xw0 xw0Var) {
        this.Y = xw0Var;
    }
}
