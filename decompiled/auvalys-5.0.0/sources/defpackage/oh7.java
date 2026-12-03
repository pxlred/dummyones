package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oh7 {
    public static final oh7 d = new oh7(0, false, false);
    public static final oh7 e = new oh7(500, true, false);
    public static final oh7 f;
    public final short a;
    public final boolean b;
    public final boolean c;

    static {
        new oh7(100L, true, false);
        f = new oh7(0L, false, true);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public oh7(long j, boolean z, boolean z2) {
        this.b = z;
        this.a = (int) j;
        if (z2) {
            d6.q("shouldRetry must be false when completeWithoutFailure is set to true", !z);
        }
        this.c = z2;
    }
}
