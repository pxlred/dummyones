package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mm3 extends yl3 {
    public ix5 a;
    public boolean b;

    @Override // defpackage.yl3
    public final yl3 a(Object obj) {
        c(1, obj);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003c -> B:9:0x001e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, Object obj) {
        Objects.requireNonNull(this.a);
        if (i == 0) {
            return;
        }
        if (this.b) {
            ix5 ix5Var = this.a;
            ix5 ix5Var2 = new ix5();
            ix5Var2.d(ix5Var.c);
            int i2 = ix5Var.c == 0 ? -1 : 0;
            while (i2 != -1) {
                w02.D(i2, ix5Var.c);
                Object obj2 = ix5Var.a[i2];
                w02.D(i2, ix5Var.c);
                ix5Var2.e(ix5Var.b[i2], obj2);
                i2++;
                if (i2 >= ix5Var.c) {
                    while (i2 != -1) {
                    }
                }
            }
            this.a = ix5Var2;
        }
        this.b = false;
        obj.getClass();
        ix5 ix5Var3 = this.a;
        ix5Var3.e(ix5Var3.b(obj) + i, obj);
    }
}
