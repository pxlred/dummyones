package defpackage;

import java.util.Arrays;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dz0 {
    public final ez0 a;
    public final byte[] b;
    public final float[] c;
    public long d;
    public long e;

    public dz0(ez0 ez0Var) {
        ez0Var.getClass();
        this.a = ez0Var;
        this.b = new byte[65536];
        this.c = new float[1440];
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x012a, code lost:
    
        r26.d = (java.lang.System.nanoTime() - r17) + r26.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013a, code lost:
    
        return new defpackage.fz0(r19, r15);
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e A[PHI: r15
      0x010e: PHI (r15v2 float[]) = (r15v1 float[]), (r15v1 float[]), (r15v4 float[]) binds: [B:46:0x00c2, B:48:0x00cd, B:61:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fz0 a(long j, long j2, boolean z, r4 r4Var) throws m26 {
        int i;
        float[] fArr;
        int i2;
        int i3;
        long j3 = j - 400000;
        if (j3 < 0) {
            j3 = 0;
        }
        ez0 ez0Var = this.a;
        ez0Var.q(j3);
        l26 l26Var = new l26();
        int i4 = 1440;
        short[] sArr = new short[1440];
        long j4 = 1000000;
        long j5 = 12000;
        int i5 = z ? -1 : (int) (((j2 - j) * 12000) / 1000000);
        float[] fArr2 = new float[i5 >= 0 ? i5 : 132000];
        int iMax = i5 < 0 ? 0 : i5;
        float[] fArrCopyOf = fArr2;
        int i6 = 0;
        while (true) {
            int i7 = i6 + 1;
            if (i7 % 32 == 0 && ((Boolean) r4Var.a()).booleanValue()) {
                throw new CancellationException("chord analysis stopped");
            }
            long jNanoTime = System.nanoTime();
            byte[] bArr = this.b;
            int i8 = iMax;
            int iQ0 = ez0Var.q0(bArr);
            long jX = ez0Var.x();
            if (iQ0 < 0 || jX >= j2) {
                break;
            }
            long jNanoTime2 = System.nanoTime();
            long j6 = j4;
            this.d = (jNanoTime2 - jNanoTime) + this.d;
            try {
                i = 1;
            } catch (ArithmeticException e) {
                e = e;
                i = 1;
            }
            try {
                int iB = l26Var.b(bArr, iQ0, sArr, i4, new bz(0));
                if (iB < 0) {
                    if (iB == -1) {
                        throw new IllegalArgumentException("OPUS_BAD_ARG while decoding");
                    }
                    throw new m26("An error occurred during decoding", iB);
                }
                int i9 = 0;
                while (true) {
                    fArr = this.c;
                    if (i9 >= iB) {
                        break;
                    }
                    fArr[i9] = sArr[i9] / 32768.0f;
                    i9++;
                }
                this.e = (System.nanoTime() - jNanoTime2) + this.e;
                if (iB <= 0 || (i3 = (i2 = (int) (((jX - j) * j5) / j6)) + iB) <= 0) {
                    iMax = i8;
                } else {
                    if (i5 < 0 && i3 > fArrCopyOf.length) {
                        fArrCopyOf = Arrays.copyOf(fArrCopyOf, Math.max(i3, (fArrCopyOf.length / 2) + fArrCopyOf.length));
                    }
                    int length = i5 >= 0 ? i5 : fArrCopyOf.length;
                    for (int iMax2 = Math.max(0, -i2); iMax2 < iB; iMax2++) {
                        int i10 = i2 + iMax2;
                        if (i10 >= length) {
                            break;
                        }
                        fArrCopyOf[i10] = fArr[iMax2];
                    }
                    if (i5 < 0) {
                        iMax = Math.max(i8, Math.min(i3, fArrCopyOf.length));
                    }
                }
                i6 = i7;
                j4 = j6;
                i4 = 1440;
                j5 = 12000;
            } catch (ArithmeticException e2) {
                e = e2;
                throw new m26("Internal error during decoding: " + e.getMessage(), i);
            }
        }
    }
}
