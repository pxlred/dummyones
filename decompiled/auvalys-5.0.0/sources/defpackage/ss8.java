package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ss8 {
    public final Long a;
    public final Long b;
    public final Integer c;
    public final Integer d;
    public final Long e;
    public final Integer f;
    public final Set g;

    public ss8(Long l, Long l2, Integer num, Integer num2, Long l3, Integer num3, Set set) {
        this.a = l;
        this.b = l2;
        this.c = num;
        this.d = num2;
        this.e = l3;
        this.f = num3;
        this.g = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ss8)) {
            return false;
        }
        ss8 ss8Var = (ss8) obj;
        return tt3.o0(this.a, ss8Var.a) && tt3.o0(this.b, ss8Var.b) && tt3.o0(this.c, ss8Var.c) && tt3.o0(this.d, ss8Var.d) && tt3.o0(this.e, ss8Var.e) && tt3.o0(this.f, ss8Var.f) && tt3.o0(this.g, ss8Var.g);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l3 = this.e;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Set set = this.g;
        return iHashCode6 + (set != null ? set.hashCode() : 0);
    }

    public final String toString() {
        return "SurfaceConfigOptions(streamUseCase=" + this.a + ", streamUseHint=" + this.b + ", surfaceGroupId=" + this.c + ", timestampBase=" + this.d + ", dynamicRangeProfile=" + this.e + ", mirrorMode=" + this.f + ", sensorPixelModes=" + this.g + ")";
    }
}
