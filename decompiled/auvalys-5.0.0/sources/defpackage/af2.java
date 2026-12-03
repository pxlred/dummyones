package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class af2 {
    public int A;
    public int B;
    public final pp2 a;
    public long b;
    public int[] c;
    public int[] d;
    public long e;
    public int[] f;
    public int[] g;
    public int[] h;
    public float[] i;
    public float[] j;
    public float[] k;
    public float[] l;
    public float[] m;
    public float[] n;
    public int[] o;
    public int[] p;
    public int[] q;
    public int[] r;
    public int[] s;
    public int[] t;
    public int[] u;
    public int[] v;
    public float[] w;
    public float[] x;
    public int[] y;
    public float[] z;

    public af2(pp2 pp2Var) {
        pp2Var.getClass();
        this.a = pp2Var;
        this.c = new int[0];
        this.d = new int[0];
        this.f = new int[0];
        this.g = new int[0];
        this.h = new int[0];
        this.i = new float[0];
        this.j = new float[0];
        this.k = new float[0];
        this.l = new float[0];
        this.m = new float[0];
        this.n = new float[0];
        this.o = new int[0];
        this.p = new int[0];
        this.q = new int[0];
        this.r = new int[0];
        this.s = new int[0];
        this.t = new int[0];
        this.u = new int[0];
        this.v = new int[0];
        this.w = new float[0];
        this.x = new float[0];
        this.y = new int[0];
        this.z = new float[0];
        this.A = 1;
        this.B = 1;
    }

    public final void a(int i, int i2, float[] fArr, float[] fArr2) {
        int i3;
        int i4 = 0;
        while (true) {
            i3 = -2;
            float f = 0.0f;
            if (i4 >= i2) {
                break;
            }
            int i5 = i4 * i;
            while (i3 < 3) {
                f += fArr[v62.B(i3, 0, i - 1) + i5];
                i3++;
            }
            for (int i6 = 0; i6 < i; i6++) {
                this.m[i5 + i6] = f * 0.2f;
                f += fArr[Math.min(i6 + 3, i - 1) + i5] - fArr[Math.max(i6 - 2, 0) + i5];
            }
            i4++;
        }
        float[] fArrG0 = w02.g0(i, this.n);
        this.n = fArrG0;
        Arrays.fill(fArrG0, 0, i, 0.0f);
        while (i3 < 3) {
            int iB = v62.B(i3, 0, i2 - 1) * i;
            for (int i7 = 0; i7 < i; i7++) {
                fArrG0[i7] = fArrG0[i7] + this.m[iB + i7];
            }
            i3++;
        }
        for (int i8 = 0; i8 < i2; i8++) {
            int i9 = i8 * i;
            for (int i10 = 0; i10 < i; i10++) {
                fArr2[i9 + i10] = fArrG0[i10] * 0.2f;
            }
            int iMin = Math.min(i8 + 3, i2 - 1) * i;
            int iMax = Math.max(i8 - 2, 0) * i;
            for (int i11 = 0; i11 < i; i11++) {
                float f2 = fArrG0[i11];
                float[] fArr3 = this.m;
                fArrG0[i11] = (fArr3[iMin + i11] - fArr3[iMax + i11]) + f2;
            }
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void b(defpackage.mc0 r59, defpackage.mc0 r60, int[] r61) {
        /*
            Method dump skipped, instructions count: 1935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af2.b(mc0, mc0, int[]):void");
    }

    public final void c(int i, int i2, boolean z) {
        int i3 = i2;
        long j = (i << 32) | i3;
        if (z && j == this.b) {
            return;
        }
        if (z || j != this.e) {
            int i4 = i3 * 4;
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            double d = i / i3;
            int i5 = 0;
            while (i5 < i3) {
                double d2 = ((i5 + 0.5d) * d) - 0.5d;
                int iFloor = (int) Math.floor(d2);
                double d3 = d2 - iFloor;
                double d4 = d3 * d3;
                int i6 = i5;
                double d5 = d4 * d3;
                double d6 = (((2.0d * d4) + (-d5)) - d3) / 2.0d;
                double d7 = (((3.0d * d5) - (5.0d * d4)) + 2.0d) / 2.0d;
                double d8 = (((4.0d * d4) + ((-3.0d) * d5)) + d3) / 2.0d;
                int iL0 = k75.l0(d6 * 4096.0d);
                int iL02 = k75.l0(d7 * 4096.0d);
                int iL03 = k75.l0(d8 * 4096.0d);
                int i7 = ((4096 - iL0) - iL02) - iL03;
                int i8 = 0;
                while (i8 < 4) {
                    iArr[(i6 * 4) + i8] = v62.B((iFloor - 1) + i8, 0, i - 1);
                    i8++;
                    iL02 = iL02;
                }
                int i9 = i6 * 4;
                iArr2[i9] = iL0;
                iArr2[i9 + 1] = iL02;
                iArr2[i9 + 2] = iL03;
                iArr2[i9 + 3] = i7;
                i5 = i6 + 1;
                i3 = i2;
            }
            if (z) {
                this.b = j;
                this.c = iArr;
                this.d = iArr2;
            } else {
                this.e = j;
                this.f = iArr;
                this.g = iArr2;
            }
        }
    }
}
