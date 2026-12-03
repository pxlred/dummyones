package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ut0 {
    public static final i30 f;
    public final ArrayList a;
    public final k26 b;
    public final int c;
    public final List d;
    public final rx8 e;

    static {
        new i30("camerax.core.captureConfig.rotation", Integer.TYPE, null);
        new i30("camerax.core.captureConfig.jpegQuality", Integer.class, null);
        f = new i30("camerax.core.captureConfig.resolvedFrameRate", Range.class, null);
    }

    public ut0(ArrayList arrayList, k26 k26Var, int i, ArrayList arrayList2, rx8 rx8Var) {
        this.a = arrayList;
        this.b = k26Var;
        this.c = i;
        this.d = Collections.unmodifiableList(arrayList2);
        this.e = rx8Var;
    }

    public final Range a() {
        Range range = (Range) this.b.a(f, z30.h);
        Objects.requireNonNull(range);
        return range;
    }
}
