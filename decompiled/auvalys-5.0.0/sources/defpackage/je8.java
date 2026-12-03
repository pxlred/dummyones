package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class je8 implements AutoCloseable {
    public final lg0 X;

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.X.close();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof je8) {
            return this.X.equals(((je8) obj).X);
        }
        return false;
    }

    public final int hashCode() {
        return this.X.hashCode();
    }

    public final String toString() {
        return "SourceResponseBody(source=" + this.X + ")";
    }
}
