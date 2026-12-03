package defpackage;

import android.os.Build;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wy2 {
    public static final boolean c;
    public final UUID a;
    public final byte[] b;

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    static {
        boolean z;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            z = "AFTM".equals(str) || "AFTB".equals(str);
        }
        c = z;
    }

    public wy2(UUID uuid, byte[] bArr) {
        this.a = uuid;
        this.b = bArr;
    }
}
