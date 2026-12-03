package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class c64 implements g23, Serializable {
    public final boolean X;

    /* JADX WARN: Multi-variable type inference failed */
    public c64(int i) {
        this.X = i;
    }

    @Override // defpackage.g23
    public final int c() {
        return this.X ? 1 : 0;
    }

    public final String toString() {
        dd7.a.getClass();
        return ed7.a(this);
    }
}
