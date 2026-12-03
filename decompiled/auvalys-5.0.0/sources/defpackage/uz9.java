package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class uz9 extends tz9 {
    public static final b0a w = b0a.c(WindowInsets.CONSUMED, null);

    public uz9(b0a b0aVar, WindowInsets windowInsets) {
        super(b0aVar, windowInsets);
    }

    @Override // defpackage.qz9, defpackage.yz9
    public lr3 i(int i) {
        return lr3.d(this.c.getInsets(zz9.a(i)));
    }

    @Override // defpackage.qz9, defpackage.yz9
    public lr3 j(int i) {
        return lr3.d(this.c.getInsetsIgnoringVisibility(zz9.a(i)));
    }

    @Override // defpackage.qz9, defpackage.yz9
    public boolean u(int i) {
        return this.c.isVisible(zz9.a(i));
    }

    public uz9(b0a b0aVar, uz9 uz9Var) {
        super(b0aVar, uz9Var);
    }

    @Override // defpackage.qz9, defpackage.yz9
    public final void d(View view) {
    }
}
