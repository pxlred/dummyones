package defpackage;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vc2 {
    public final fc5 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final gd2 f;
    public final s57 g;
    public final fm3 h;
    public long i;

    public vc2(uc2 uc2Var) {
        s57 s57Var = s57.D0;
        boolean z = uc2Var.b;
        s57 s57Var2 = uc2Var.g;
        boolean z2 = false;
        w02.K("Audio and video cannot both be removed", (z && uc2Var.c) ? false : true);
        if (d(uc2Var.a)) {
            w02.A(uc2Var.d != -9223372036854775807L);
            w02.A(!uc2Var.b);
            w02.A(uc2Var.f.a.isEmpty());
            w02.A(s57Var2 == s57Var);
        }
        if (s57Var2 != s57Var) {
            gd2 gd2Var = uc2Var.f;
            int i = 0;
            while (true) {
                fm3 fm3Var = gd2Var.a;
                fm3 fm3Var2 = gd2Var.b;
                if (i >= fm3Var.size()) {
                    for (int i2 = 0; i2 < fm3Var2.size(); i2++) {
                    }
                } else if ((fm3Var.get(i) instanceof if8) || ((c00) fm3Var.get(i)).j(1000000000L) != 1000000000) {
                    break;
                } else {
                    i++;
                }
            }
            z2 = true;
            w02.L(!z2);
        }
        this.a = uc2Var.a;
        this.b = uc2Var.b;
        this.c = uc2Var.c;
        this.d = uc2Var.d;
        this.e = uc2Var.e;
        this.f = uc2Var.f;
        this.g = s57Var2;
        this.h = uc2Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean d(fc5 fc5Var) {
        return Objects.equals(fc5Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject e(fc5 fc5Var) throws JSONException {
        String string;
        int iLastIndexOf;
        JSONObject jSONObject = new JSONObject();
        bc5 bc5Var = fc5Var.b;
        wb5 wb5Var = fc5Var.e;
        jSONObject.put("extension", (bc5Var == null || (iLastIndexOf = (string = bc5Var.a.toString()).lastIndexOf(46)) <= 0 || iLastIndexOf >= string.length() + (-1)) ? "UNSET" : string.substring(iLastIndexOf + 1));
        if (wb5Var.equals(vb5.i)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = wb5Var.c;
        String strValueOf = j == Long.MIN_VALUE ? "END_OF_SOURCE" : String.valueOf(j);
        jSONObject.put("clippingStartMs", wb5Var.a);
        jSONObject.put("clippingEndMs", strValueOf);
        return jSONObject;
    }

    public final uc2 a() {
        uc2 uc2Var = new uc2();
        uc2Var.a = this.a;
        uc2Var.b = this.b;
        uc2Var.c = this.c;
        uc2Var.d = this.d;
        uc2Var.e = this.e;
        uc2Var.f = this.f;
        uc2Var.g = this.g;
        uc2Var.h = this.h;
        return uc2Var;
    }

    public final long b(long j) {
        long j2;
        boolean z = this.b;
        gd2 gd2Var = this.f;
        if (z) {
            j2 = -9223372036854775807L;
        } else {
            xt2 xt2VarListIterator = gd2Var.a.listIterator(0);
            j2 = j;
            while (xt2VarListIterator.hasNext()) {
                j2 = ((c00) xt2VarListIterator.next()).j(j2);
            }
        }
        if (this.c) {
            j = -9223372036854775807L;
        } else {
            xt2 xt2VarListIterator2 = gd2Var.b.listIterator(0);
            while (xt2VarListIterator2.hasNext()) {
                ((cd2) xt2VarListIterator2.next()).getClass();
            }
        }
        return Math.max(j2, j);
    }

    public final long c() {
        long j = this.d;
        w02.L(j != -9223372036854775807L);
        long j2 = this.i;
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        wb5 wb5Var = this.a.e;
        boolean zEquals = wb5Var.equals(vb5.i);
        long j3 = wb5Var.b;
        long j4 = wb5Var.d;
        if (!zEquals) {
            w02.A(!wb5Var.f);
            if (j4 == Long.MIN_VALUE) {
                j -= j3;
            } else {
                w02.A(j4 <= j);
                j = j4 - j3;
            }
        }
        this.i = j;
        s57 s57Var = s57.D0;
        s57 s57Var2 = this.g;
        if (s57Var2 != s57Var) {
            long jF = y32.F(s57Var2, j);
            this.i = jF;
            return jF;
        }
        long jB = b(j);
        this.i = jB;
        return jB;
    }

    public final JSONObject f() throws JSONException {
        long j = this.d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mediaItem", e(this.a));
            jSONObject.put("effects", this.f.a());
            jSONObject.put("removeAudio", this.b);
            jSONObject.put("removeVideo", this.c);
            jSONObject.put("durationUs", j);
            jSONObject.put("presentationDuration", j != -9223372036854775807L ? Long.valueOf(c()) : "N/A");
            return jSONObject;
        } catch (JSONException e) {
            r55.q0("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return f().toString();
    }
}
