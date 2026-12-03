package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vh9 extends ov6 {
    public byte[] a;
    public int b;

    @Override // defpackage.ov6
    public final Object a() {
        return new uh9(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.ov6
    public final void b(int i) {
        byte[] bArr = this.a;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(bArr, i);
        }
    }

    @Override // defpackage.ov6
    public final int d() {
        return this.b;
    }
}
