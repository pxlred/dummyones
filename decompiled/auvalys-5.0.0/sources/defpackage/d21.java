package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d21 implements ht7 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public d21(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i = length - 1;
            this.f = jArr2[i] + jArr3[i];
        }
    }

    @Override // defpackage.ht7
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ht7
    public final gt7 e(long j) {
        long[] jArr = this.e;
        int iD = ao9.d(jArr, j, true);
        long j2 = jArr[iD];
        long[] jArr2 = this.c;
        jt7 jt7Var = new jt7(j2, jArr2[iD]);
        if (j2 >= j || iD == this.a - 1) {
            return new gt7(jt7Var, jt7Var);
        }
        int i = iD + 1;
        return new gt7(jt7Var, new jt7(jArr[i], jArr2[i]));
    }

    @Override // defpackage.ht7
    public final long g() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
