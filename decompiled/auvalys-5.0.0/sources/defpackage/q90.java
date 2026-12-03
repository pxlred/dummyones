package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class q90 {
    public static final o90 c = new o90(-1, false, false);
    public final boolean a;
    public final boolean b;

    static {
        new q90(-1, true, false);
        new q90(76, false, true);
        new q90(64, false, true);
    }

    public q90(int i, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        if (z && z2) {
            qi0.n("Failed requirement.");
            throw null;
        }
    }
}
