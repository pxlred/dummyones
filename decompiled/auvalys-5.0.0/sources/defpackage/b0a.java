package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b0a {
    public static final b0a b;
    public final yz9 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = wz9.x;
        } else if (i >= 30) {
            b = uz9.w;
        } else {
            b = yz9.b;
        }
    }

    public b0a(b0a b0aVar) {
        if (b0aVar == null) {
            this.a = new yz9(this);
            return;
        }
        yz9 yz9Var = b0aVar.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && (yz9Var instanceof xz9)) {
            this.a = new xz9(this, (xz9) yz9Var);
        } else if (i >= 34 && (yz9Var instanceof wz9)) {
            this.a = new wz9(this, (wz9) yz9Var);
        } else if (i >= 31 && (yz9Var instanceof vz9)) {
            this.a = new vz9(this, (vz9) yz9Var);
        } else if (i >= 30 && (yz9Var instanceof uz9)) {
            this.a = new uz9(this, (uz9) yz9Var);
        } else if (i >= 29 && (yz9Var instanceof tz9)) {
            this.a = new tz9(this, (tz9) yz9Var);
        } else if (i >= 28 && (yz9Var instanceof sz9)) {
            this.a = new sz9(this, (sz9) yz9Var);
        } else if (yz9Var instanceof rz9) {
            this.a = new rz9(this, (rz9) yz9Var);
        } else if (yz9Var instanceof qz9) {
            this.a = new qz9(this, (qz9) yz9Var);
        } else {
            this.a = new yz9(this);
        }
        yz9Var.e(this);
    }

    public static lr3 a(lr3 lr3Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, lr3Var.a - i);
        int iMax2 = Math.max(0, lr3Var.b - i2);
        int iMax3 = Math.max(0, lr3Var.c - i3);
        int iMax4 = Math.max(0, lr3Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? lr3Var : lr3.c(iMax, iMax2, iMax3, iMax4);
    }

    public static b0a c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        b0a b0aVar = new b0a(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i = au9.a;
            b0a b0aVarA = wt9.a(view);
            yz9 yz9Var = b0aVar.a;
            yz9Var.y(b0aVarA);
            View rootView = view.getRootView();
            yz9Var.d(rootView);
            yz9Var.p(rootView);
            yz9Var.q();
            yz9Var.A(view.getWindowSystemUiVisibility());
        }
        return b0aVar;
    }

    public final WindowInsets b() {
        yz9 yz9Var = this.a;
        if (yz9Var instanceof qz9) {
            return ((qz9) yz9Var).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b0a) {
            return Objects.equals(this.a, ((b0a) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        yz9 yz9Var = this.a;
        if (yz9Var == null) {
            return 0;
        }
        return yz9Var.hashCode();
    }

    public b0a(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new xz9(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new wz9(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new vz9(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new uz9(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new tz9(this, windowInsets);
        } else if (i >= 28) {
            this.a = new sz9(this, windowInsets);
        } else {
            this.a = new rz9(this, windowInsets);
        }
    }
}
