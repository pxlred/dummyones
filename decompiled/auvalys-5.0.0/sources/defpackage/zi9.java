package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zi9 {
    public ya4 a;
    public ya4 b;
    public int c;
    public Long d;
    public boolean e;

    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(h69 h69Var) {
        ya4 ya4Var;
        h69 h69Var2;
        this.e = false;
        ya4 ya4Var2 = this.a;
        if (tt3.o0(h69Var, ya4Var2 != null ? (h69) ya4Var2.Y : null)) {
            return;
        }
        String str = h69Var.a.Y;
        ya4 ya4Var3 = this.a;
        boolean zO0 = tt3.o0(str, (ya4Var3 == null || (h69Var2 = (h69) ya4Var3.Y) == null) ? null : h69Var2.a.Y);
        ya4 ya4Var4 = this.a;
        if (zO0) {
            if (ya4Var4 != null) {
                ya4Var4.Y = h69Var;
                return;
            }
            return;
        }
        this.a = new ya4(ya4Var4, h69Var);
        this.b = null;
        int length = h69Var.a.Y.length() + this.c;
        this.c = length;
        if (length > 100000) {
            ya4 ya4Var5 = this.a;
            if ((ya4Var5 != null ? (ya4) ya4Var5.X : null) == null) {
                return;
            }
            while (true) {
                if (ya4Var5 == null) {
                    ya4Var = null;
                } else {
                    ya4 ya4Var6 = (ya4) ya4Var5.X;
                    if (ya4Var6 != null) {
                        ya4Var = (ya4) ya4Var6.X;
                    }
                }
                if (ya4Var == null) {
                    break;
                } else {
                    ya4Var5 = (ya4) ya4Var5.X;
                }
            }
            if (ya4Var5 != null) {
                ya4Var5.X = null;
            }
        }
    }
}
