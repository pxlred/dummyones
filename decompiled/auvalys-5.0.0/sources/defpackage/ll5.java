package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface ll5 {
    boolean a(h13 h13Var);

    Object b(v13 v13Var, Object obj);

    default ll5 c(ll5 ll5Var) {
        return ll5Var == il5.b ? this : new ya1(this, ll5Var);
    }
}
