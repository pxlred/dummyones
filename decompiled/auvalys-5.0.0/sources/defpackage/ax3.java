package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ax3 {
    public static final hl3 a;

    static {
        gl3 gl3Var = new gl3("island", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        nb8 nb8Var = new nb8(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new d96(7.5f, 9.0f));
        arrayList.add(new b96(16.5f));
        arrayList.add(new h96(3.0f, 3.0f, 0.0f, false, true, 0.0f, 6.0f));
        arrayList.add(new b96(7.5f));
        arrayList.add(new h96(3.0f, 3.0f, 0.0f, false, true, 0.0f, -6.0f));
        arrayList.add(z86.c);
        gl3.c(gl3Var, arrayList, 0, null, nb8Var, 1.9f, 0, 0, 4.0f, 14336);
        a = gl3Var.d();
    }
}
