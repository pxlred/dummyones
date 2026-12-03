package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface bk3 extends s67 {
    public static final i30 q;
    public static final i30 r;
    public static final i30 s;

    static {
        Class cls = Integer.TYPE;
        q = new i30("camerax.core.imageInput.inputFormat", cls, null);
        r = new i30("camerax.core.imageInput.secondaryInputFormat", cls, null);
        s = new i30("camerax.core.imageInput.inputDynamicRange", sb2.class, null);
    }

    default int b() {
        return ((Integer) d(q)).intValue();
    }
}
