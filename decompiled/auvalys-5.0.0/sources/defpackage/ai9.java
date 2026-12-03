package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ai9 extends ov6 {
    public int[] a;
    public int b;

    @Override // defpackage.ov6
    public final Object a() {
        return new zh9(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.ov6
    public final void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(iArr, i);
        }
    }

    @Override // defpackage.ov6
    public final int d() {
        return this.b;
    }
}
