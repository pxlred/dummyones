package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y73 {
    public final int[] a;
    public final int b;
    public final int c;
    public final int d;

    public y73(int[] iArr, int i, int i2, int i3) {
        this.a = iArr;
        this.b = i;
        this.c = i2;
        this.d = i3;
        if (iArr.length == 6) {
            return;
        }
        qi0.n("Failed requirement.");
        throw null;
    }

    public final String toString() {
        int[] iArr = this.a;
        iArr.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int length = iArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr[i2];
            i++;
            if (i > 1) {
                sb.append((CharSequence) "");
            }
            sb.append((CharSequence) (i3 < 0 ? "x" : i3 > 9 ? u06.l("(", i3, ")") : String.valueOf(i3)));
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }
}
