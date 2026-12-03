package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fi9 extends ov6 {
    public long[] a;
    public int b;

    @Override // defpackage.ov6
    public final Object a() {
        return new ei9(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.ov6
    public final void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(jArr, i);
        }
    }

    @Override // defpackage.ov6
    public final int d() {
        return this.b;
    }
}
