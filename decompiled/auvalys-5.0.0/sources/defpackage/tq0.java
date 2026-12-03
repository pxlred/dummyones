package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tq0 extends qq0 {
    public final String a;
    public final y31 b;
    public final Integer c;
    public final ta2 d;
    public final Throwable e;
    public final ta2 f;
    public final ta2 g;
    public final ta2 h;
    public final ao0 i;

    public tq0(String str, y31 y31Var, Integer num, ta2 ta2Var, Throwable th, ta2 ta2Var2, ta2 ta2Var3, ta2 ta2Var4, ao0 ao0Var) {
        str.getClass();
        this.a = str;
        this.b = y31Var;
        this.c = num;
        this.d = ta2Var;
        this.e = th;
        this.f = ta2Var2;
        this.g = ta2Var3;
        this.h = ta2Var4;
        this.i = ao0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tq0)) {
            return false;
        }
        tq0 tq0Var = (tq0) obj;
        return tt3.o0(this.a, tq0Var.a) && this.b == tq0Var.b && tt3.o0(this.c, tq0Var.c) && tt3.o0(this.d, tq0Var.d) && tt3.o0(this.e, tq0Var.e) && tt3.o0(this.f, tq0Var.f) && tt3.o0(this.g, tq0Var.g) && tt3.o0(this.h, tq0Var.h) && tt3.o0(this.i, tq0Var.i);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        ta2 ta2Var = this.d;
        int iHashCode3 = (iHashCode2 + (ta2Var == null ? 0 : Long.hashCode(ta2Var.X))) * 31;
        Throwable th = this.e;
        int iHashCode4 = (iHashCode3 + (th == null ? 0 : th.hashCode())) * 31;
        ta2 ta2Var2 = this.f;
        int iHashCode5 = (iHashCode4 + (ta2Var2 == null ? 0 : Long.hashCode(ta2Var2.X))) * 31;
        ta2 ta2Var3 = this.g;
        int iHashCode6 = (iHashCode5 + (ta2Var3 == null ? 0 : Long.hashCode(ta2Var3.X))) * 31;
        ta2 ta2Var4 = this.h;
        int iHashCode7 = (iHashCode6 + (ta2Var4 == null ? 0 : Long.hashCode(ta2Var4.X))) * 31;
        ao0 ao0Var = this.i;
        return iHashCode7 + (ao0Var != null ? Integer.hashCode(ao0Var.a) : 0);
    }

    public final String toString() {
        return "CameraStateClosed(cameraId=" + vo0.b(this.a) + ", cameraClosedReason=" + this.b + ", cameraRetryCount=" + this.c + ", cameraRetryDuration=" + this.d + ", cameraException=" + this.e + ", cameraOpenDuration=" + this.f + ", cameraActiveDuration=" + this.g + ", cameraClosingDuration=" + this.h + ", cameraErrorCode=" + this.i + ")";
    }
}
