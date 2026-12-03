package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface jl5 extends ll5 {
    @Override // defpackage.ll5
    default boolean a(h13 h13Var) {
        return ((Boolean) h13Var.b(this)).booleanValue();
    }

    @Override // defpackage.ll5
    default Object b(v13 v13Var, Object obj) {
        return v13Var.l(obj, this);
    }
}
