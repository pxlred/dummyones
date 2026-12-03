package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c49 extends u39 {
    public final String b;
    public final int c;
    public final h13 d;

    public c49(Object obj, String str, int i, h13 h13Var) {
        super(obj);
        this.b = str;
        this.c = i;
        this.d = h13Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.a);
        sb.append(", label=\"");
        sb.append(this.b);
        sb.append("\", leadingIcon=");
        return u06.p(sb, this.c, ")");
    }
}
