package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l21 {
    public final String a;
    public List b = ge2.X;
    public final ArrayList c = new ArrayList();
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public l21(String str) {
        this.a = str;
    }

    public static void a(l21 l21Var, String str, tx7 tx7Var) {
        str.getClass();
        tx7Var.getClass();
        if (!l21Var.d.add(str)) {
            df5.n("Element with name '", str, "' is already registered in ", l21Var.a);
            return;
        }
        l21Var.c.add(str);
        l21Var.e.add(tx7Var);
        l21Var.f.add(ge2.X);
        l21Var.g.add(false);
    }
}
