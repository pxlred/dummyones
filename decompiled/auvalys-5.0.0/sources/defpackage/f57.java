package defpackage;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f57 {
    public static final e57 b = new e57(true, null, null);
    public static final f57 c = new f57();
    public final ar5 a;

    public f57() {
        ar5 ar5Var = new ar5();
        ar5Var.c = new Object();
        ar5Var.a = 0;
        ar5Var.b = false;
        ar5Var.e = new HashMap();
        ar5Var.f = new CopyOnWriteArraySet();
        ar5Var.d = new AtomicReference(b);
        this.a = ar5Var;
    }
}
