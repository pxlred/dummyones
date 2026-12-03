package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ob0 extends oi3 {
    public final byte[] b;

    public ob0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ob0.class != obj.getClass()) {
            return false;
        }
        ob0 ob0Var = (ob0) obj;
        return this.a.equals(ob0Var.a) && Arrays.equals(this.b, ob0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + u06.c(527, 31, this.a);
    }
}
