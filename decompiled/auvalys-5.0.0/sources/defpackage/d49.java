package defpackage;

import android.R;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public enum d49 {
    /* JADX INFO: Fake field, exist only in values array */
    Cut(sg0.s, R.string.cut, R.attr.actionModeCutDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    Copy(sg0.t, R.string.copy, R.attr.actionModeCopyDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    Paste(sg0.u, R.string.paste, R.attr.actionModePasteDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    SelectAll(sg0.v, R.string.selectAll, R.attr.actionModeSelectAllDrawable),
    Autofill(sg0.w, Build.VERSION.SDK_INT <= 26 ? ai.onnxruntime.R.string.androidx_compose_foundation_autofill : R.string.autofill, 0);

    public final Object X;
    public final int Y;
    public final int Z;

    d49(Object obj, int i, int i2) {
        this.X = obj;
        this.Y = i;
        this.Z = i2;
    }
}
