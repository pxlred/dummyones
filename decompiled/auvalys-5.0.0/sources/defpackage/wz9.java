package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class wz9 extends vz9 {
    public static final b0a x = b0a.c(WindowInsets.CONSUMED, null);

    public wz9(b0a b0aVar, WindowInsets windowInsets) {
        super(b0aVar, windowInsets);
    }

    @Override // defpackage.uz9, defpackage.qz9, defpackage.yz9
    public lr3 i(int i) {
        return lr3.d(this.c.getInsets(a0a.a(i)));
    }

    @Override // defpackage.uz9, defpackage.qz9, defpackage.yz9
    public lr3 j(int i) {
        return lr3.d(this.c.getInsetsIgnoringVisibility(a0a.a(i)));
    }

    @Override // defpackage.uz9, defpackage.qz9, defpackage.yz9
    public boolean u(int i) {
        return this.c.isVisible(a0a.a(i));
    }

    public wz9(b0a b0aVar, wz9 wz9Var) {
        super(b0aVar, wz9Var);
    }

    @Override // defpackage.qz9, defpackage.yz9
    public void p(View view) {
    }
}
