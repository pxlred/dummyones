package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class y58 {
    public static final /* synthetic */ AtomicReference a = new AtomicReference(null);

    /* JADX WARN: Multi-variable type inference failed */
    public static final p77 a(Context context) {
        p77 p77Var;
        p77 p77Var2;
        AtomicReference atomicReference = a;
        Object obj = atomicReference.get();
        p77 p77Var3 = obj instanceof p77 ? (p77) obj : null;
        if (p77Var3 != null) {
            return p77Var3;
        }
        p77 p77VarA = null;
        while (true) {
            Object obj2 = atomicReference.get();
            if (obj2 instanceof p77) {
                p77Var = (p77) obj2;
                p77Var2 = p77VarA;
            } else {
                if (p77VarA == null) {
                    Context applicationContext = context.getApplicationContext();
                    x58 x58Var = obj2 instanceof x58 ? (x58) obj2 : null;
                    if (x58Var != null) {
                        p77VarA = x58Var.a(applicationContext);
                    } else {
                        x58 x58Var2 = applicationContext instanceof x58 ? (x58) applicationContext : null;
                        p77VarA = x58Var2 != null ? x58Var2.a(applicationContext) : a68.a.a(applicationContext);
                    }
                }
                p77Var = p77VarA;
                p77Var2 = p77Var;
            }
            while (!atomicReference.compareAndSet(obj2, p77Var)) {
                if (atomicReference.get() != obj2) {
                    break;
                }
            }
            return p77Var;
            p77VarA = p77Var2;
        }
    }
}
