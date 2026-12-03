package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w55 implements fi5 {
    public fi5[] a;

    @Override // defpackage.fi5
    public final o67 a(Class cls) {
        for (fi5 fi5Var : this.a) {
            if (fi5Var.b(cls)) {
                return fi5Var.a(cls);
            }
        }
        w57.p("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.fi5
    public final boolean b(Class cls) {
        for (fi5 fi5Var : this.a) {
            if (fi5Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
