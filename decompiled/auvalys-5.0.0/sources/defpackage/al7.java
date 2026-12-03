package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class al7 {
    public float a = 0.0f;
    public boolean b = true;
    public tp1 c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof al7)) {
            return false;
        }
        al7 al7Var = (al7) obj;
        return Float.compare(this.a, al7Var.a) == 0 && this.b == al7Var.b && tt3.o0(this.c, al7Var.c);
    }

    public final int hashCode() {
        int iD = u06.d(Float.hashCode(this.a) * 31, 31, this.b);
        tp1 tp1Var = this.c;
        return (iD + (tp1Var == null ? 0 : tp1Var.w.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ", flowLayoutData=null)";
    }
}
