package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xr8 implements vr8 {
    public static final bs1 h0 = new bs1((byte) 6);
    public final Object X = new Object();
    public volatile vr8 Y;
    public Object Z;

    public xr8(vr8 vr8Var) {
        this.Y = vr8Var;
    }

    @Override // defpackage.vr8
    public final Object get() {
        vr8 vr8Var = this.Y;
        bs1 bs1Var = h0;
        if (vr8Var != bs1Var) {
            synchronized (this.X) {
                try {
                    if (this.Y != bs1Var) {
                        Object obj = this.Y.get();
                        this.Z = obj;
                        this.Y = bs1Var;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.Z;
    }

    public final String toString() {
        Object obj = this.Y;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == h0) {
            obj = "<supplier that returned " + this.Z + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
