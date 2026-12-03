package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class rq5 extends sq5 implements u44, v44 {
    public rq5(Class cls, String str, String str2, int i) {
        super(lj0.X, cls, str, str2, i);
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        return get(obj);
    }

    @Override // defpackage.mj0
    public final n44 e() {
        dd7.a.getClass();
        return this;
    }

    @Override // defpackage.u44
    public final void f() {
        if (this.k0) {
            w57.p("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return;
        }
        n44 n44VarH = h();
        if (n44VarH == this) {
            throw new mm1("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((rq5) ((v44) n44VarH)).f();
    }

    @Override // defpackage.u44
    public Object get(Object obj) {
        f();
        throw null;
    }
}
