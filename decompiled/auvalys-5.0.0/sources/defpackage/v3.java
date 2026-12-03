package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v3 extends ClickableSpan {
    public final int X;
    public final p4 Y;
    public final int Z;

    public v3(int i, p4 p4Var, int i2) {
        this.X = i;
        this.Y = p4Var;
        this.Z = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.X);
        this.Y.a.performAction(this.Z, bundle);
    }
}
