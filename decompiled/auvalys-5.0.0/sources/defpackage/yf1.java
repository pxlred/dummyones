package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yf1 {
    public final /* synthetic */ byte a = 0;
    public fm3 b;
    public n69 c;
    public gd2 d;
    public boolean e;
    public byte f;
    public boolean g;

    /* JADX WARN: Multi-variable type inference failed */
    public yf1(fm3 fm3Var, n69 n69Var, gd2 gd2Var, boolean z, int i, boolean z2) {
        boolean z3 = true;
        Iterator it = fm3Var.iterator();
        if (it.hasNext()) {
            ((wc2) it.next()).getClass();
        } else {
            z3 = false;
        }
        w02.z("Composition must have at least one non-looping sequence.", z3);
        this.b = fm3.k(fm3Var);
        this.c = n69Var;
        this.d = gd2Var;
        this.e = z;
        this.f = i;
        this.g = z2;
    }

    public yf1 a() {
        fm3 fm3Var = this.b;
        n69 n69Var = this.c;
        gd2 gd2Var = this.d;
        boolean z = this.e;
        byte b = this.f;
        return new yf1(fm3Var, n69Var, gd2Var, z, b, this.g && b == 0);
    }

    public String toString() throws JSONException {
        switch (this.a) {
            case 1:
                fm3 fm3Var = this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < fm3Var.size(); i++) {
                        jSONArray.put(((wc2) fm3Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", this.d.a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", (int) this.f);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.g);
                } catch (JSONException e) {
                    r55.q0("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public yf1(List list) {
        w02.z("The composition must contain at least one EditedMediaItemSequence.", !list.isEmpty());
        this.b = fm3.k(list);
        this.c = n69.n0;
        this.d = gd2.c;
    }

    public /* synthetic */ yf1() {
    }
}
