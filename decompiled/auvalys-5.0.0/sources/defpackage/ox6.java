package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ox6 {
    public static final sj8 a;
    public static final sj8 b;

    static {
        sj8 sj8VarK = k75.k(Boolean.FALSE);
        a = sj8VarK;
        b = sj8VarK;
    }

    public static int a(gb8 gb8Var) {
        gb8Var.getClass();
        int iOrdinal = gb8Var.ordinal();
        return iOrdinal != 2 ? iOrdinal != 5 ? iOrdinal != 12 ? iOrdinal != 13 ? ua8.b(gb8Var) : R.string.profile_photo_too_often : R.string.profile_photo_refused : R.string.profile_photo_unavailable : R.string.profile_photo_refused;
    }
}
