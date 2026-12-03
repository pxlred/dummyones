package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jx2 {
    public static final String A0;
    public static final String B0;
    public static final String C0;
    public static final jx2 R = new jx2(new ix2());
    public static final String S = Integer.toString(0, 36);
    public static final String T = Integer.toString(1, 36);
    public static final String U = Integer.toString(2, 36);
    public static final String V = Integer.toString(3, 36);
    public static final String W = Integer.toString(4, 36);
    public static final String X = Integer.toString(5, 36);
    public static final String Y = Integer.toString(6, 36);
    public static final String Z = Integer.toString(7, 36);
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public static final String v0;
    public static final String w0;
    public static final String x0;
    public static final String y0;
    public static final String z0;
    public final int A;
    public final float B;
    public final byte[] C;
    public final int D;
    public final v81 E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public int Q;
    public final String a;
    public final String b;
    public final fm3 c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final String k;
    public final li5 l;
    public final String m;
    public final String n;
    public final String o;
    public final int p;
    public final int q;
    public final List r;
    public final z92 s;
    public final long t;
    public final boolean u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final float z;

    static {
        Integer.toString(8, 36);
        a0 = Integer.toString(9, 36);
        b0 = Integer.toString(10, 36);
        c0 = Integer.toString(11, 36);
        d0 = Integer.toString(12, 36);
        e0 = Integer.toString(13, 36);
        f0 = Integer.toString(14, 36);
        g0 = Integer.toString(15, 36);
        h0 = Integer.toString(16, 36);
        i0 = Integer.toString(17, 36);
        j0 = Integer.toString(18, 36);
        k0 = Integer.toString(19, 36);
        l0 = Integer.toString(20, 36);
        m0 = Integer.toString(21, 36);
        n0 = Integer.toString(22, 36);
        o0 = Integer.toString(23, 36);
        p0 = Integer.toString(24, 36);
        q0 = Integer.toString(25, 36);
        r0 = Integer.toString(26, 36);
        s0 = Integer.toString(27, 36);
        t0 = Integer.toString(28, 36);
        u0 = Integer.toString(29, 36);
        v0 = Integer.toString(30, 36);
        w0 = Integer.toString(31, 36);
        x0 = Integer.toString(32, 36);
        y0 = Integer.toString(33, 36);
        z0 = Integer.toString(34, 36);
        A0 = Integer.toString(35, 36);
        B0 = Integer.toString(36, 36);
        C0 = Integer.toString(37, 36);
    }

    public jx2(ix2 ix2Var) throws MissingResourceException {
        boolean z;
        String str;
        this.a = ix2Var.a;
        String strM = ao9.M(ix2Var.d);
        this.d = strM;
        if (ix2Var.c.isEmpty() && ix2Var.b != null) {
            this.c = fm3.n(new b64(strM, ix2Var.b));
            this.b = ix2Var.b;
        } else if (!ix2Var.c.isEmpty() && ix2Var.b == null) {
            fm3 fm3Var = ix2Var.c;
            this.c = fm3Var;
            int size = fm3Var.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    str = ((b64) fm3Var.get(0)).b;
                    break;
                }
                Object obj = fm3Var.get(i);
                i++;
                b64 b64Var = (b64) obj;
                if (TextUtils.equals(b64Var.a, strM)) {
                    str = b64Var.b;
                    break;
                }
            }
            this.b = str;
        } else if (ix2Var.c.isEmpty() && ix2Var.b == null) {
            z = true;
            w02.L(z);
            this.c = ix2Var.c;
            this.b = ix2Var.b;
        } else {
            for (int i2 = 0; i2 < ix2Var.c.size(); i2++) {
                if (((b64) ix2Var.c.get(i2)).b.equals(ix2Var.b)) {
                    z = true;
                    break;
                }
            }
            z = false;
            w02.L(z);
            this.c = ix2Var.c;
            this.b = ix2Var.b;
        }
        this.e = ix2Var.e;
        w02.K("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", ix2Var.g == 0 || (ix2Var.f & 32768) != 0);
        this.f = ix2Var.f;
        this.g = ix2Var.g;
        int i3 = ix2Var.h;
        this.h = i3;
        int i4 = ix2Var.i;
        this.i = i4;
        this.j = i4 != -1 ? i4 : i3;
        this.k = ix2Var.j;
        this.l = ix2Var.k;
        this.m = ix2Var.l;
        this.n = ix2Var.m;
        this.o = ix2Var.n;
        this.p = ix2Var.o;
        this.q = ix2Var.p;
        List list = ix2Var.q;
        this.r = list == null ? Collections.EMPTY_LIST : list;
        z92 z92Var = ix2Var.r;
        this.s = z92Var;
        this.t = ix2Var.s;
        this.u = ix2Var.t;
        this.v = ix2Var.u;
        this.w = ix2Var.v;
        this.x = ix2Var.w;
        this.y = ix2Var.x;
        this.z = ix2Var.y;
        int i5 = ix2Var.z;
        this.A = i5 == -1 ? 0 : i5;
        float f = ix2Var.A;
        this.B = f == -1.0f ? 1.0f : f;
        this.C = ix2Var.B;
        this.D = ix2Var.C;
        this.E = ix2Var.D;
        this.F = ix2Var.E;
        this.G = ix2Var.F;
        this.H = ix2Var.G;
        this.I = ix2Var.H;
        int i6 = ix2Var.I;
        this.J = i6 == -1 ? 0 : i6;
        int i7 = ix2Var.J;
        this.K = i7 != -1 ? i7 : 0;
        this.L = ix2Var.K;
        this.M = ix2Var.L;
        this.N = ix2Var.M;
        this.O = ix2Var.N;
        int i8 = ix2Var.O;
        if (i8 != 0 || z92Var == null) {
            this.P = i8;
        } else {
            this.P = 1;
        }
    }

    public static String d(jx2 jx2Var) {
        int i;
        String str;
        String strO;
        if (jx2Var == null) {
            return "null";
        }
        int i2 = jx2Var.e;
        fm3 fm3Var = jx2Var.c;
        String str2 = jx2Var.d;
        int i3 = jx2Var.H;
        int i4 = jx2Var.G;
        int i5 = jx2Var.F;
        float f = jx2Var.z;
        v81 v81Var = jx2Var.E;
        float f2 = jx2Var.B;
        int i6 = jx2Var.y;
        int i7 = jx2Var.x;
        int i8 = jx2Var.w;
        int i9 = jx2Var.v;
        z92 z92Var = jx2Var.s;
        String str3 = jx2Var.k;
        int i10 = jx2Var.j;
        String str4 = jx2Var.m;
        String str5 = jx2Var.n;
        int i11 = jx2Var.f;
        ln0 ln0Var = new ln0(String.valueOf(','), (byte) 3);
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(jx2Var.a);
        sb.append(", mimeType=");
        sb.append(jx2Var.o);
        if (str5 != null) {
            sb.append(", container=");
            sb.append(str5);
        }
        if (str4 != null) {
            sb.append(", primaryGroupId=");
            sb.append(str4);
        }
        if (i10 != -1) {
            sb.append(", bitrate=");
            sb.append(i10);
        }
        if (str3 != null) {
            sb.append(", codecs=");
            sb.append(str3);
        }
        if (z92Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i12 = 0; i12 < z92Var.h0; i12++) {
                UUID uuid = z92Var.X[i12].Y;
                if (uuid.equals(di0.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(di0.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(di0.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(di0.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(di0.b)) {
                    linkedHashSet.add("universal");
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
            }
            sb.append(", drm=[");
            ln0Var.a(sb, linkedHashSet.iterator());
            sb.append(']');
        }
        if (i9 != -1 && i8 != -1) {
            wl1.s(i9, i8, ", res=", "x", sb);
        }
        if (i7 != -1 && i6 != -1) {
            wl1.s(i7, i6, ", decRes=", "x", sb);
        }
        double d = f2;
        int i13 = g52.a;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
            sb.append(", par=");
            Object[] objArr = {Float.valueOf(f2)};
            String str6 = ao9.a;
            sb.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (v81Var != null) {
            int i14 = v81Var.f;
            int i15 = v81Var.e;
            if ((i15 != -1 && i14 != -1) || v81Var.f()) {
                sb.append(", color=");
                if (v81Var.f()) {
                    String strC = v81.c(v81Var.a);
                    String strB = v81.b(v81Var.b);
                    String strE = v81.e(v81Var.c);
                    String str7 = ao9.a;
                    Locale locale = Locale.US;
                    strO = u06.o(strC, "/", strB, "/", strE);
                } else {
                    strO = "NA/NA/NA";
                }
                sb.append(strO + "/" + ((i15 == -1 || i14 == -1) ? "NA/NA" : i15 + "/" + i14));
            }
        }
        if (f != -1.0f) {
            sb.append(", fps=");
            sb.append(f);
        }
        if (i5 != -1) {
            sb.append(", maxSubLayers=");
            sb.append(i5);
        }
        if (i4 != -1) {
            sb.append(", channels=");
            sb.append(i4);
        }
        if (i3 != -1) {
            sb.append(", sample_rate=");
            sb.append(i3);
        }
        if (str2 != null) {
            sb.append(", language=");
            sb.append(str2);
        }
        if (!fm3Var.isEmpty()) {
            sb.append(", labels=[");
            ln0Var.a(sb, x32.T(new xg0((byte) 5), fm3Var).iterator());
            sb.append("]");
        }
        if (i2 != 0) {
            sb.append(", selectionFlags=[");
            String str8 = ao9.a;
            ArrayList arrayList = new ArrayList();
            if ((i2 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i2 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i2 & 2) != 0) {
                arrayList.add("forced");
            }
            ln0Var.a(sb, arrayList.iterator());
            sb.append("]");
        }
        if (i11 != 0) {
            sb.append(", roleFlags=[");
            String str9 = ao9.a;
            ArrayList arrayList2 = new ArrayList();
            if ((i11 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i11 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i11 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i11 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i11 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i11 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i11 & 64) != 0) {
                arrayList2.add("caption");
            }
            i = i11;
            if ((i & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            ln0Var.a(sb, arrayList2.iterator());
            sb.append("]");
        } else {
            i = i11;
        }
        if ((i & 32768) != 0) {
            sb.append(", auxiliaryTrackType=");
            int i16 = jx2Var.g;
            String str10 = ao9.a;
            if (i16 == 0) {
                str = "undefined";
            } else if (i16 == 1) {
                str = "original";
            } else if (i16 == 2) {
                str = "depth-linear";
            } else if (i16 == 3) {
                str = "depth-inverse";
            } else {
                if (i16 != 4) {
                    qi0.p("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public final ix2 a() {
        ix2 ix2Var = new ix2();
        ix2Var.a = this.a;
        ix2Var.b = this.b;
        ix2Var.c = this.c;
        ix2Var.d = this.d;
        ix2Var.e = this.e;
        ix2Var.f = this.f;
        ix2Var.h = this.h;
        ix2Var.i = this.i;
        ix2Var.j = this.k;
        ix2Var.k = this.l;
        ix2Var.l = this.m;
        ix2Var.m = this.n;
        ix2Var.n = this.o;
        ix2Var.o = this.p;
        ix2Var.p = this.q;
        ix2Var.q = this.r;
        ix2Var.r = this.s;
        ix2Var.s = this.t;
        ix2Var.t = this.u;
        ix2Var.u = this.v;
        ix2Var.v = this.w;
        ix2Var.w = this.x;
        ix2Var.x = this.y;
        ix2Var.y = this.z;
        ix2Var.z = this.A;
        ix2Var.A = this.B;
        ix2Var.B = this.C;
        ix2Var.C = this.D;
        ix2Var.D = this.E;
        ix2Var.E = this.F;
        ix2Var.F = this.G;
        ix2Var.G = this.H;
        ix2Var.H = this.I;
        ix2Var.I = this.J;
        ix2Var.J = this.K;
        ix2Var.K = this.L;
        ix2Var.L = this.M;
        ix2Var.M = this.N;
        ix2Var.N = this.O;
        ix2Var.O = this.P;
        return ix2Var;
    }

    public final int b() {
        int i;
        int i2 = this.v;
        if (i2 == -1 || (i = this.w) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean c(jx2 jx2Var) {
        List list = this.r;
        if (list.size() != jx2Var.r.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) jx2Var.r.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || jx2.class != obj.getClass()) {
            return false;
        }
        jx2 jx2Var = (jx2) obj;
        int i2 = this.Q;
        return (i2 == 0 || (i = jx2Var.Q) == 0 || i2 == i) && this.e == jx2Var.e && this.f == jx2Var.f && this.g == jx2Var.g && this.h == jx2Var.h && this.i == jx2Var.i && this.p == jx2Var.p && this.t == jx2Var.t && this.v == jx2Var.v && this.w == jx2Var.w && this.x == jx2Var.x && this.y == jx2Var.y && this.A == jx2Var.A && this.D == jx2Var.D && this.F == jx2Var.F && this.G == jx2Var.G && this.H == jx2Var.H && this.I == jx2Var.I && this.J == jx2Var.J && this.K == jx2Var.K && this.L == jx2Var.L && this.N == jx2Var.N && this.O == jx2Var.O && this.P == jx2Var.P && Float.compare(this.z, jx2Var.z) == 0 && Float.compare(this.B, jx2Var.B) == 0 && Objects.equals(this.a, jx2Var.a) && Objects.equals(this.b, jx2Var.b) && this.c.equals(jx2Var.c) && Objects.equals(this.k, jx2Var.k) && Objects.equals(this.m, jx2Var.m) && Objects.equals(this.n, jx2Var.n) && Objects.equals(this.o, jx2Var.o) && Objects.equals(this.d, jx2Var.d) && Arrays.equals(this.C, jx2Var.C) && Objects.equals(this.l, jx2Var.l) && Objects.equals(this.E, jx2Var.E) && Objects.equals(this.s, jx2Var.s) && c(jx2Var);
    }

    public final int hashCode() {
        int i = this.Q;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.d;
        int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31;
        String str4 = this.k;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        li5 li5Var = this.l;
        int iHashCode5 = (iHashCode4 + (li5Var == null ? 0 : li5Var.hashCode())) * 961;
        String str5 = this.m;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.n;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.o;
        int iFloatToIntBits = ((((((((((((((((((((((Float.floatToIntBits(this.B) + ((((Float.floatToIntBits(this.z) + ((((((((((((((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.p) * 31) + ((int) this.t)) * 31) + this.v) * 31) + this.w) * 31) + this.x) * 31) + this.y) * 31)) * 31) + this.A) * 31)) * 31) + this.D) * 31) + this.F) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.N) * 31) + this.O) * 31) + this.P;
        this.Q = iFloatToIntBits;
        return iFloatToIntBits;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.n);
        sb.append(", ");
        sb.append(this.o);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.j);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.v);
        sb.append(", ");
        sb.append(this.w);
        sb.append(", ");
        sb.append(this.z);
        sb.append(", ");
        sb.append(this.E);
        sb.append("], [");
        sb.append(this.G);
        sb.append(", ");
        return u06.p(sb, this.H, "])");
    }
}
