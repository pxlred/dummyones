package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ch {
    public static final rb2 a = new rb2(new w6(10), (byte) 0);
    public static final rb2 b = new rb2(new bh("LocalContext", (byte) 0), (byte) 1);
    public static final ng1 c = new ng1(new a6((byte) 26));
    public static final rb2 d = new rb2(new bh("LocalImageVectorCache", (byte) 0), (byte) 1);
    public static final rb2 e = new rb2(new bh("LocalResourceIdCache", (byte) 0), (byte) 1);
    public static final rb2 f = new rb2(new bh("LocalView", (byte) 0), (byte) 1);

    public static final void a(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
