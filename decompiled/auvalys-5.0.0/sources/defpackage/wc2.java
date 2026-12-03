package defpackage;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wc2 {
    public static final qm3 e = qm3.j(2, 1, 2);
    public final jd7 a;
    public final qm3 b;
    public final boolean c;
    public final boolean d;

    public wc2(yq3 yq3Var) {
        jd7 jd7VarF = ((cm3) yq3Var.Y).f();
        this.a = jd7VarF;
        boolean z = true;
        w02.z("The sequence must contain at least one EditedMediaItem.", !jd7VarF.isEmpty());
        qm3 qm3Var = (qm3) yq3Var.Z;
        if (qm3Var.contains(-2)) {
            if (vc2.d(((vc2) jd7VarF.get(0)).a) && !qm3Var.contains(1) && !qm3Var.contains(2)) {
                z = false;
            }
            w02.z("If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set", z);
        }
        this.b = qm3Var;
        this.c = qm3Var.contains(1);
        this.d = qm3Var.contains(2);
    }

    public static wc2 c(List list) {
        int i = qm3.Z;
        yq3 yq3Var = new yq3(new b68(2));
        ((cm3) yq3Var.Y).d(list);
        return new wc2(yq3Var);
    }

    public final boolean a() {
        int i = 0;
        while (true) {
            jd7 jd7Var = this.a;
            if (i >= jd7Var.h0) {
                return false;
            }
            if (vc2.d(((vc2) jd7Var.get(i)).a)) {
                return true;
            }
            i++;
        }
    }

    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int i = 0;
            while (true) {
                jd7 jd7Var = this.a;
                if (i >= jd7Var.h0) {
                    jSONObject.put("mediaItems", jSONArray);
                    jSONObject.put("trackTypes", new JSONArray((Collection) this.b));
                    jSONObject.put("isLooping", false);
                    return jSONObject;
                }
                jSONArray.put(((vc2) jd7Var.get(i)).f());
                i++;
            }
        } catch (JSONException e2) {
            r55.q0("EditedSequence", "JSON conversion failed.", e2);
            return new JSONObject();
        }
    }

    public final String toString() {
        return b().toString();
    }
}
