package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ee9 implements gx7 {
    public final gx7 a;
    public final h13 b;

    public ee9(gx7 gx7Var, h13 h13Var) {
        this.a = gx7Var;
        this.b = h13Var;
    }

    @Override // defpackage.gx7
    public final Iterator iterator() {
        return new de9(this);
    }
}
