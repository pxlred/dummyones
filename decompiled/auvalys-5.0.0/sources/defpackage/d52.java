package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d52 implements b07 {
    public static final Object Z = new Object();
    public volatile b07 X;
    public volatile Object Y;

    public static b07 a(b07 b07Var) {
        if (b07Var instanceof d52) {
            return b07Var;
        }
        d52 d52Var = new d52();
        d52Var.Y = Z;
        d52Var.X = b07Var;
        return d52Var;
    }

    @Override // defpackage.a07
    public final Object get() {
        Object obj;
        Object obj2 = this.Y;
        Object obj3 = Z;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.Y;
            if (obj == obj3) {
                obj = this.X.get();
                Object obj4 = this.Y;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.Y = obj;
                this.X = null;
            }
        }
        return obj;
    }
}
