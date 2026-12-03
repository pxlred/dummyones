package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o97 {
    public static final Map b = q65.i0(new g76(m87.Z, new int[]{-13747201, -3342541, -50384}), new g76(m87.h0, new int[]{-50384, -13747201, -45149}), new g76(m87.i0, new int[]{-10742, -13747201, -50384}), new g76(m87.j0, new int[]{-3342541, -13747201, -50384}), new g76(m87.k0, new int[]{-16727297, -50384, -10742}), new g76(m87.l0, new int[]{-13747201, -10742, -45149}));
    public final int[] a;

    public o97(m87 m87Var, int[] iArr) {
        m87Var.getClass();
        iArr.getClass();
        this.a = iArr;
    }

    public static int c(int i) {
        return mj7.r0(-15856112, i) >= mj7.r0(-1, i) ? -15856112 : -1;
    }

    public final int a(int i, int i2) {
        int length = this.a.length;
        for (int i3 = 0; i3 < length; i3++) {
            int iB = b(i2 + i3);
            if (iB != i && mj7.r0(iB, i) >= 3.0d) {
                return iB;
            }
        }
        return c(i);
    }

    public final int b(int i) {
        int[] iArr = this.a;
        return iArr[((i % iArr.length) + iArr.length) % iArr.length];
    }
}
