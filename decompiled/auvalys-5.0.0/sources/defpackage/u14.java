package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u14 extends CancellationException {
    public final transient g24 X;

    public u14(String str, Throwable th, g24 g24Var) {
        super(str);
        this.X = g24Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u14)) {
            return false;
        }
        u14 u14Var = (u14) obj;
        if (!tt3.o0(u14Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = u14Var.X;
        if (obj2 == null) {
            obj2 = ew5.Y;
        }
        Object obj3 = this.X;
        if (obj3 == null) {
            obj3 = ew5.Y;
        }
        return tt3.o0(obj2, obj3) && tt3.o0(u14Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        Object obj = this.X;
        if (obj == null) {
            obj = ew5.Y;
        }
        int iHashCode2 = (obj.hashCode() + iHashCode) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.X;
        if (obj == null) {
            obj = ew5.Y;
        }
        sb.append(obj);
        return sb.toString();
    }
}
