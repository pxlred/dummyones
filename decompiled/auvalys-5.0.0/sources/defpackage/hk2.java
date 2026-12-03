package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hk2 extends vf6 {
    public final byte n0;
    public final String o0;
    public final int p0;
    public final jx2 q0;
    public final int r0;
    public final tf5 s0;
    public final boolean t0;

    /* JADX WARN: Illegal instructions before constructor call */
    public hk2(int i, Throwable th, int i2, String str, int i3, jx2 jx2Var, int i4, tf5 tf5Var, boolean z) {
        String str2;
        int i5;
        jx2 jx2Var2;
        String string;
        String str3;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            jx2Var2 = jx2Var;
            string = "Source error";
        } else if (i != 1) {
            string = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            jx2Var2 = jx2Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            jx2Var2 = jx2Var;
            sb.append(jx2Var2);
            sb.append(", format_supported=");
            String str4 = ao9.a;
            if (i4 == 0) {
                str3 = "NO";
            } else if (i4 == 1) {
                str3 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i4 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i4 != 4) {
                    w57.m();
                    throw null;
                }
                str3 = "YES";
            }
            sb.append(str3);
            string = sb.toString();
        }
        this(TextUtils.isEmpty(null) ? string : string.concat(": null"), th, i2, i, str2, i5, jx2Var2, i4, tf5Var, SystemClock.elapsedRealtime(), z);
    }

    @Override // defpackage.vf6
    public final boolean a(vf6 vf6Var) {
        if (!super.a(vf6Var)) {
            return false;
        }
        String str = ao9.a;
        hk2 hk2Var = (hk2) vf6Var;
        return this.n0 == hk2Var.n0 && Objects.equals(this.o0, hk2Var.o0) && this.p0 == hk2Var.p0 && Objects.equals(this.q0, hk2Var.q0) && this.r0 == hk2Var.r0 && Objects.equals(this.s0, hk2Var.s0) && this.t0 == hk2Var.t0;
    }

    public final hk2 c(tf5 tf5Var) {
        String message = getMessage();
        String str = ao9.a;
        return new hk2(message, getCause(), this.X, this.n0, this.o0, this.p0, this.q0, this.r0, tf5Var, this.Y, this.t0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hk2(String str, Throwable th, int i, int i2, String str2, int i3, jx2 jx2Var, int i4, tf5 tf5Var, long j, boolean z) {
        super(str, th, i, Bundle.EMPTY, j);
        w02.A(!z || i2 == 1);
        w02.A(th != null || i2 == 3);
        this.n0 = i2;
        this.o0 = str2;
        this.p0 = i3;
        this.q0 = jx2Var;
        this.r0 = i4;
        this.s0 = tf5Var;
        this.t0 = z;
    }

    public hk2(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
