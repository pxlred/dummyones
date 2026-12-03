package defpackage;

import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class mc2 {
    public static final int a = Color.argb(230, 255, 255, 255);
    public static final int b = Color.argb(128, 27, 27, 27);
    public static nc2 c;

    public static final void a(td1 td1Var, yw8 yw8Var, yw8 yw8Var2) {
        View decorView = td1Var.getWindow().getDecorView();
        decorView.getClass();
        nc2 rc2Var = c;
        if (rc2Var == null) {
            int i = Build.VERSION.SDK_INT;
            rc2Var = i >= 35 ? new rc2() : i >= 30 ? new qc2() : i >= 29 ? new pc2() : i >= 28 ? new oc2() : new nc2();
            c = rc2Var;
        }
        nc2 nc2Var = rc2Var;
        dh1 dh1Var = new dh1(nc2Var, yw8Var, yw8Var2, td1Var, decorView, (byte) 1);
        ViewGroup viewGroup = (ViewGroup) decorView;
        int i2 = 0;
        while (true) {
            if (!(i2 < viewGroup.getChildCount())) {
                lc2 lc2Var = new lc2(dh1Var, viewGroup.getContext());
                lc2Var.setTag(nc2Var);
                lc2Var.setVisibility(8);
                lc2Var.setWillNotDraw(true);
                viewGroup.addView(lc2Var);
                break;
            }
            int i3 = i2 + 1;
            View childAt = viewGroup.getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getTag() instanceof nc2) {
                break;
            } else {
                i2 = i3;
            }
        }
        dh1Var.run();
        Window window = td1Var.getWindow();
        window.getClass();
        nc2Var.a(window);
    }
}
