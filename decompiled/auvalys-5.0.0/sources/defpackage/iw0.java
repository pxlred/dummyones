package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iw0 {
    public static final hw0 b = new hw0();
    public final Object a;

    public /* synthetic */ iw0(Object obj) {
        this.a = obj;
    }

    public static final Object a(Object obj) {
        if (obj instanceof hw0) {
            return null;
        }
        return obj;
    }

    public static final void b(Object obj) {
        if (obj instanceof hw0) {
            if (!(obj instanceof gw0)) {
                qi0.p("Trying to call 'getOrThrow' on a failed result of a non-closed channel");
                return;
            }
            Throwable th = ((gw0) obj).a;
            if (th != null) {
                throw th;
            }
            qi0.p("Trying to call 'getOrThrow' on a channel closed without a cause");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iw0) {
            return tt3.o0(this.a, ((iw0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof gw0) {
            return ((gw0) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
