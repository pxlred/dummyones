package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xs0 implements ev2 {
    public static final xs0 a = new xs0();
    public static Boolean b;

    @Override // defpackage.ev2
    public final boolean c() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw wl1.e("canFocus is read before it is written");
    }

    @Override // defpackage.ev2
    public final void e(boolean z) {
        b = Boolean.valueOf(z);
    }
}
