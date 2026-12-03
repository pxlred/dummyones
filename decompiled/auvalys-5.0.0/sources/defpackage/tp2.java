package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tp2 implements gx7 {
    public final gx7 a;
    public final boolean b;
    public final h13 c;

    public tp2(gx7 gx7Var, boolean z, h13 h13Var) {
        this.a = gx7Var;
        this.b = z;
        this.c = h13Var;
    }

    @Override // defpackage.gx7
    public final Iterator iterator() {
        return new sp2(this);
    }
}
