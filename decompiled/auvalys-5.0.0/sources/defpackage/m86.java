package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class m86 extends IOException {
    public final boolean X;
    public final boolean Y;

    /* JADX WARN: Multi-variable type inference failed */
    public m86(String str, Throwable th, boolean z, int i) {
        super(str, th);
        this.X = z;
        this.Y = i;
    }

    public static m86 a(RuntimeException runtimeException, String str) {
        return new m86(str, runtimeException, true, 1);
    }

    public static m86 b(String str) {
        return new m86(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder(message != null ? message.concat(" ") : "");
        sb.append("{contentIsMalformed=");
        sb.append(this.X);
        sb.append(", dataType=");
        return u06.p(sb, this.Y ? 1 : 0, "}");
    }
}
