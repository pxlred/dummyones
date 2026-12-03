package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public enum bs9 {
    VIDEO("video/mp4", "mp4", false),
    PNG("image/png", "png", true),
    JPEG("image/jpeg", "jpg", true),
    MOTION_PHOTO("image/jpeg", "MP.jpg", true);

    public final String X;
    public final String Y;
    public final boolean Z;

    bs9(String str, String str2, boolean z) {
        this.X = str;
        this.Y = str2;
        this.Z = z;
    }
}
