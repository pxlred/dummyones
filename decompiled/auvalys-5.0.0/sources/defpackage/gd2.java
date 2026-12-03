package defpackage;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gd2 {
    public static final gd2 c;
    public final fm3 a;
    public final fm3 b;

    static {
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        c = new gd2(jd7Var, jd7Var);
    }

    public gd2(List list, List list2) {
        this.a = fm3.k(list);
        this.b = fm3.k(list2);
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        fm3 fm3Var = this.a;
        boolean zIsEmpty = fm3Var.isEmpty();
        fm3 fm3Var2 = this.b;
        if (zIsEmpty && fm3Var2.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < fm3Var.size(); i++) {
            jSONArray.put(((c00) fm3Var.get(i)).getClass().getSimpleName());
        }
        try {
            jSONObject.put("audio", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < fm3Var2.size(); i2++) {
                jSONArray2.put(((cd2) fm3Var2.get(i2)).getClass().getSimpleName());
            }
            jSONObject.put("video", jSONArray2);
            return jSONObject;
        } catch (JSONException e) {
            r55.q0("Effects", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return a().toString();
    }
}
