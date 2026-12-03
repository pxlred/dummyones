package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vq9 extends Exception {
    public vq9(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : um2.i(" @", j), th);
    }

    public static vq9 a(long j, Exception exc) {
        return exc instanceof vq9 ? (vq9) exc : new vq9(exc, j);
    }

    public vq9(String str) {
        super(str.concat(" @UNSET"));
    }

    public vq9(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
