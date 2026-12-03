package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m26 extends Exception {
    public final String X;

    public m26(String str, int i) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(": ");
        sb.append((i > 0 || i < -7) ? "unknown error" : new String[]{"success", "invalid argument", "buffer too small", "error", "corrupted stream", "request not implemented", "invalid state", "memory allocation failed"}[-i]);
        this.X = sb.toString();
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.X;
    }
}
