package defpackage;

import java.math.RoundingMode;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pw9 implements qw9 {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final fn2 a;
    public final vc9 b;
    public final j86 c;
    public final int d;
    public final byte[] e;
    public final i86 f;
    public final int g;
    public final jx2 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public pw9(fn2 fn2Var, vc9 vc9Var, j86 j86Var) throws m86 {
        this.a = fn2Var;
        this.b = vc9Var;
        this.c = j86Var;
        int i = j86Var.b;
        int iMax = Math.max(1, i / 10);
        this.g = iMax;
        i86 i86Var = new i86(j86Var.e);
        i86Var.t();
        int iT = i86Var.t();
        this.d = iT;
        int i2 = j86Var.a;
        int i3 = j86Var.c;
        int i4 = (((i3 - (i2 * 4)) * 8) / (j86Var.d * i2)) + 1;
        if (iT != i4) {
            throw m86.a(null, "Expected frames per block: " + i4 + "; got: " + iT);
        }
        int iE = ao9.e(iMax, iT);
        this.e = new byte[iE * i3];
        this.f = new i86(iT * 2 * i2 * iE);
        int i5 = ((i3 * i) * 8) / iT;
        ix2 ix2Var = new ix2();
        ix2Var.n = tj5.k("audio/raw");
        ix2Var.h = i5;
        ix2Var.i = i5;
        ix2Var.o = iMax * 2 * i2;
        ix2Var.F = i2;
        ix2Var.G = i;
        ix2Var.H = 2;
        this.h = new jx2(ix2Var);
    }

    @Override // defpackage.qw9
    public final void a(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0045 A[ADDED_TO_REGION, EDGE_INSN: B:43:0x0045->B:14:0x0045 BREAK  A[LOOP:0: B:6:0x0023->B:13:0x003f], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:4:0x0020). Please report as a decompilation issue!!! */
    @Override // defpackage.qw9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(defpackage.en2 r25, long r26) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw9.b(en2, long):boolean");
    }

    @Override // defpackage.qw9
    public final void c(int i, long j) {
        tw9 tw9Var = new tw9(this.c, this.d, i, j);
        this.a.H(tw9Var);
        jx2 jx2Var = this.h;
        vc9 vc9Var = this.b;
        vc9Var.g(jx2Var);
        vc9Var.d(tw9Var.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        j86 j86Var = this.c;
        long j3 = j86Var.b;
        String str = ao9.a;
        long jS = j + ao9.S(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = i * 2 * j86Var.a;
        this.b.a(jS, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
