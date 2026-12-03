package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y29 {
    public static final x29 Companion = new x29();
    public final long a;
    public final String b;

    public /* synthetic */ y29(long j, int i, String str) {
        this.a = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
    }

    public y29(String str, long j) {
        str.getClass();
        this.a = j;
        this.b = str;
    }
}
