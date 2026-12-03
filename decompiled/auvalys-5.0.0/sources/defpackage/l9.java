package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l9 {
    public static final l9 b = new l9(new int[0]);
    public final int[] a;

    public l9(int[] iArr) {
        this.a = iArr;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l9) && Arrays.equals(((l9) obj).a, this.a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }
}
