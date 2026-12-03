package defpackage;

import java.util.HashMap;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zf2 {
    public final tk7 a;
    public final String b;
    public final ck1 c;
    public final HashMap d;

    public zf2(tk7 tk7Var) {
        tk7Var.getClass();
        this.a = tk7Var;
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.b = string;
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        this.c = r55.h(bi1.I(tr8VarA, q55.a.j0));
        this.d = new HashMap();
    }

    public final Object a(h13 h13Var, String str) {
        h13Var.getClass();
        HashMap map = this.d;
        Object objB = map.get(str);
        if (objB == null) {
            objB = h13Var.b(this.c);
            map.put(str, objB);
        }
        objB.getClass();
        return objB;
    }
}
