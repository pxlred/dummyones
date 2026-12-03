package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tf {
    public final y31 a;
    public final long b;
    public final ao0 c;
    public final Throwable d;

    public tf(y31 y31Var, ao0 ao0Var, Exception exc, int i) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        ao0Var = (i & 4) != 0 ? null : ao0Var;
        exc = (i & 8) != 0 ? null : exc;
        this.a = y31Var;
        this.b = jElapsedRealtimeNanos;
        this.c = ao0Var;
        this.d = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf)) {
            return false;
        }
        tf tfVar = (tf) obj;
        return this.a == tfVar.a && this.b == tfVar.b && tt3.o0(this.c, tfVar.c) && tt3.o0(this.d, tfVar.d);
    }

    public final int hashCode() {
        int iC = wl1.c(this.b, this.a.hashCode() * 31, 31);
        ao0 ao0Var = this.c;
        int iHashCode = (iC + (ao0Var == null ? 0 : Integer.hashCode(ao0Var.a))) * 31;
        Throwable th = this.d;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ClosingInfo(reason=" + this.a + ", closingTimestamp=" + fo0.p(this.b, "TimestampNs(value=", ")") + ", errorCode=" + this.c + ", exception=" + this.d + ")";
    }
}
