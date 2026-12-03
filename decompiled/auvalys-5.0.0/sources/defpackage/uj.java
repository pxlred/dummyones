package defpackage;

import android.graphics.PathMeasure;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uj {
    public final PathMeasure a;

    public uj(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final boolean a(float f, float f2, sj sjVar) {
        if (sjVar instanceof sj) {
            return this.a.getSegment(f, f2, sjVar.a, true);
        }
        w57.p("Unable to obtain android.graphics.Path");
        return false;
    }

    public final void b(sj sjVar) {
        this.a.setPath(sjVar.a, false);
    }
}
