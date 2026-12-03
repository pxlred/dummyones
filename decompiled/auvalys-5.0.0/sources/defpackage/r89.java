package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r89 implements yl1 {
    public final ThreadLocal X;

    public r89(ThreadLocal threadLocal) {
        this.X = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r89) && tt3.o0(this.X, ((r89) obj).X);
    }

    public final int hashCode() {
        return this.X.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.X + ')';
    }
}
