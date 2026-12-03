package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class am8 {
    public final Context a;
    public final File b;
    public final List c;
    public final List d;
    public final String e;
    public final boolean f;

    public am8(Context context, File file, List list, List list2, String str, boolean z) {
        this.a = context;
        this.b = file;
        this.c = list;
        this.d = list2;
        this.e = str;
        this.f = z;
    }

    public final am8 a() {
        File file = this.b;
        new File(file, "current.png").delete();
        new File(file, "current.mask").delete();
        List list = this.d;
        if (list.isEmpty()) {
            new File(file, "meta.json").delete();
            return null;
        }
        new File(file, (String) i81.J0(list)).renameTo(new File(file, "current.png"));
        am8 am8Var = new am8(this.a, file, ge2.X, i81.F0(list, 1), null, true);
        am8Var.b();
        return am8Var;
    }

    public final void b() {
        try {
            JSONObject jSONObjectPut = new JSONObject().put("queue", new JSONArray((Collection) this.d));
            Object obj = this.e;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("replace", obj).put("fresh", this.f);
            File file = new File(this.b, "meta.json");
            String string = jSONObjectPut2.toString();
            string.getClass();
            kp2.B0(file, string, cx0.a);
        } catch (Throwable unused) {
        }
    }
}
