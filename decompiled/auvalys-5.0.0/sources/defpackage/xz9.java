package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xz9 extends wz9 {
    public xz9(b0a b0aVar, WindowInsets windowInsets) {
        super(b0aVar, windowInsets);
    }

    @Override // defpackage.qz9, defpackage.yz9
    public List<Rect> f(int i) {
        return this.c.getBoundingRects(a0a.a(i));
    }

    @Override // defpackage.qz9, defpackage.yz9
    public List<Rect> g(int i) {
        return this.c.getBoundingRectsIgnoringVisibility(a0a.a(i));
    }

    public xz9(b0a b0aVar, xz9 xz9Var) {
        super(b0aVar, xz9Var);
    }

    @Override // defpackage.qz9, defpackage.yz9
    public void q() {
    }
}
