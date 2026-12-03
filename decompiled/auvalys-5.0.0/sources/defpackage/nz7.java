package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nz7 {
    public final ArrayList a = new ArrayList();
    public Integer b;

    public final void a(Integer num, h13 h13Var) {
        Integer num2 = this.b;
        this.b = num;
        h13Var.b(this);
        this.b = num2;
    }

    public final void b(int i, Integer num) {
        this.a.add(new oz7(i, num, this.b));
    }
}
