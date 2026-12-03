package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h58 implements b07 {
    public static final Object Z = new Object();
    public volatile qr1 X;
    public volatile Object Y;

    @Override // defpackage.a07
    public final Object get() {
        Object obj = this.Y;
        if (obj != Z) {
            return obj;
        }
        qr1 qr1Var = this.X;
        if (qr1Var == null) {
            return this.Y;
        }
        Object obj2 = qr1Var.get();
        this.Y = obj2;
        this.X = null;
        return obj2;
    }
}
