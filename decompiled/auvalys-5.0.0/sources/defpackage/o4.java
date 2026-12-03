package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o4 {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ o4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder("[Result: <");
                sb.append("Value: " + this.b);
                sb.append(">]");
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
