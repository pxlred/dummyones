package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class sz9 extends rz9 {
    public sz9(b0a b0aVar, WindowInsets windowInsets) {
        super(b0aVar, windowInsets);
    }

    @Override // defpackage.yz9
    public b0a a() {
        return b0a.c(this.c.consumeDisplayCutout(), null);
    }

    @Override // defpackage.qz9, defpackage.yz9
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sz9)) {
            return false;
        }
        sz9 sz9Var = (sz9) obj;
        return Objects.equals(this.c, sz9Var.c) && Objects.equals(this.g, sz9Var.g) && qz9.M(this.h, sz9Var.h);
    }

    @Override // defpackage.yz9
    public z32 h() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new z32(displayCutout);
    }

    @Override // defpackage.yz9
    public int hashCode() {
        return this.c.hashCode();
    }

    public sz9(b0a b0aVar, sz9 sz9Var) {
        super(b0aVar, sz9Var);
    }
}
