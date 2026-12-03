package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class q89 {
    public static final ThreadLocal a = new ThreadLocal();

    public static yi2 a() {
        ThreadLocal threadLocal = a;
        yi2 yi2Var = (yi2) threadLocal.get();
        if (yi2Var != null) {
            return yi2Var;
        }
        fd0 fd0Var = new fd0(Thread.currentThread());
        threadLocal.set(fd0Var);
        return fd0Var;
    }
}
