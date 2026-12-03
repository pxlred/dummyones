package defpackage;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ky9 {
    public static final List q = r55.Z(-8630785, -14059009, -16728155, -13710223, -19712, -37312, -49023, -1754827);
    public final iy9 a;
    public final Integer b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final gy9 h;
    public final jy9 i;
    public final hy9 j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;

    public ky9(iy9 iy9Var, Integer num, int i, int i2, int i3, int i4, int i5, gy9 gy9Var, jy9 jy9Var, hy9 hy9Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        iy9Var.getClass();
        gy9Var.getClass();
        jy9Var.getClass();
        hy9Var.getClass();
        this.a = iy9Var;
        this.b = num;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = gy9Var;
        this.i = jy9Var;
        this.j = hy9Var;
        this.k = z;
        this.l = z2;
        this.m = z3;
        this.n = z4;
        this.o = z5;
        this.p = z6;
    }

    public static ky9 a(ky9 ky9Var, iy9 iy9Var, Integer num, int i, int i2, int i3, int i4, int i5, gy9 gy9Var, jy9 jy9Var, hy9 hy9Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i6) {
        iy9 iy9Var2 = (i6 & 1) != 0 ? ky9Var.a : iy9Var;
        Integer num2 = (i6 & 2) != 0 ? ky9Var.b : num;
        int i7 = (i6 & 4) != 0 ? ky9Var.c : i;
        int i8 = (i6 & 8) != 0 ? ky9Var.d : i2;
        int i9 = (i6 & 16) != 0 ? ky9Var.e : i3;
        int i10 = (i6 & 32) != 0 ? ky9Var.f : i4;
        int i11 = (i6 & 64) != 0 ? ky9Var.g : i5;
        gy9 gy9Var2 = (i6 & 128) != 0 ? ky9Var.h : gy9Var;
        jy9 jy9Var2 = (i6 & 256) != 0 ? ky9Var.i : jy9Var;
        hy9 hy9Var2 = (i6 & 512) != 0 ? ky9Var.j : hy9Var;
        boolean z7 = (i6 & 1024) != 0 ? ky9Var.k : z;
        boolean z8 = (i6 & 2048) != 0 ? ky9Var.l : z2;
        boolean z9 = (i6 & 4096) != 0 ? ky9Var.m : z3;
        boolean z10 = (i6 & 8192) != 0 ? ky9Var.n : z4;
        iy9 iy9Var3 = iy9Var2;
        boolean z11 = (i6 & 16384) != 0 ? ky9Var.o : z5;
        boolean z12 = (i6 & 32768) != 0 ? ky9Var.p : z6;
        ky9Var.getClass();
        iy9Var3.getClass();
        gy9Var2.getClass();
        jy9Var2.getClass();
        hy9Var2.getClass();
        return new ky9(iy9Var3, num2, i7, i8, i9, i10, i11, gy9Var2, jy9Var2, hy9Var2, z7, z8, z9, z10, z11, z12);
    }

    public final String b() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("style", this.a.name());
        Object obj = this.b;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        String string = jSONObjectPut.put("accent", obj).put("opacity", this.c).put("shine", this.d).put("thickness", this.e).put("corners", this.f).put("frost", this.g).put("coverShape", this.h.name()).put("textSize", this.i.name()).put("playButton", this.j.name()).put("showCover", this.k).put("showProgress", this.l).put("showTime", this.m).put("showLike", this.n).put("showPrevNext", this.o).put("showStreak", this.p).toString();
        string.getClass();
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ky9)) {
            return false;
        }
        ky9 ky9Var = (ky9) obj;
        return this.a == ky9Var.a && tt3.o0(this.b, ky9Var.b) && this.c == ky9Var.c && this.d == ky9Var.d && this.e == ky9Var.e && this.f == ky9Var.f && this.g == ky9Var.g && this.h == ky9Var.h && this.i == ky9Var.i && this.j == ky9Var.j && this.k == ky9Var.k && this.l == ky9Var.l && this.m == ky9Var.m && this.n == ky9Var.n && this.o == ky9Var.o && this.p == ky9Var.p;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return Boolean.hashCode(this.p) + u06.d(u06.d(u06.d(u06.d(u06.d((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + fo0.d(this.g, fo0.d(this.f, fo0.d(this.e, fo0.d(this.d, fo0.d(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31), 31), 31)) * 31)) * 31)) * 31, 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WidgetOptions(style=");
        sb.append(this.a);
        sb.append(", accent=");
        sb.append(this.b);
        sb.append(", opacity=");
        u06.v(this.c, this.d, ", shine=", ", thickness=", sb);
        u06.v(this.e, this.f, ", corners=", ", frost=", sb);
        sb.append(this.g);
        sb.append(", coverShape=");
        sb.append(this.h);
        sb.append(", textSize=");
        sb.append(this.i);
        sb.append(", playButton=");
        sb.append(this.j);
        sb.append(", showCover=");
        u06.C(sb, this.k, ", showProgress=", this.l, ", showTime=");
        u06.C(sb, this.m, ", showLike=", this.n, ", showPrevNext=");
        sb.append(this.o);
        sb.append(", showStreak=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ ky9() {
        this(iy9.X, null, 100, 70, 60, 66, 40, gy9.X, jy9.MEDIUM, hy9.X, true, true, true, true, true, true);
    }
}
