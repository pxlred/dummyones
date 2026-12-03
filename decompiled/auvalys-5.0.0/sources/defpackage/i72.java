package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i72 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i72) && d72.b(10.0f, 10.0f) && d72.b(40.0f, 40.0f) && d72.b(10.0f, 10.0f) && d72.b(40.0f, 40.0f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + yf9.b(40.0f, yf9.b(10.0f, yf9.b(40.0f, Float.hashCode(10.0f) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strC = d72.c(10.0f);
        String strC2 = d72.c(40.0f);
        return um2.l(um2.o("DpTouchBoundsExpansion(start=", strC, ", top=", strC2, ", end="), d72.c(10.0f), ", bottom=", d72.c(40.0f), ", isLayoutDirectionAware=true)");
    }
}
