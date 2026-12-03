package defpackage;

import java.util.ArrayDeque;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pv1 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final mo9 c = new mo9();
    public cj4 d;
    public byte e;
    public int f;
    public long g;

    public final long a(en2 en2Var, int i) {
        en2Var.readFully(this.a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (r5[i2] & 255);
        }
        return j;
    }
}
