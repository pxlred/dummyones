package defpackage;

import android.view.autofill.AutofillValue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hy0 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ww7 Y;

    public /* synthetic */ hy0(ww7 ww7Var, byte b) {
        this.X = b;
        this.Y = ww7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Boolean boolValueOf;
        byte b = this.X;
        boolean z = false;
        ww7 ww7Var = this.Y;
        switch (b) {
            case 0:
                of9 of9Var = (of9) obj;
                of9Var.getClass();
                throw null;
            case 1:
                AutofillValue autofillValue = ((fi) obj).a;
                boolValueOf = autofillValue.isToggle() ? Boolean.valueOf(autofillValue.getToggleValue()) : null;
                if (boolValueOf != null) {
                    uw7.p(ww7Var, qp8.b(boolValueOf.booleanValue()));
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                AutofillValue autofillValue2 = ((fi) obj).a;
                boolValueOf = autofillValue2.isToggle() ? Boolean.valueOf(autofillValue2.getToggleValue()) : null;
                if (boolValueOf != null) {
                    uw7.p(ww7Var, qp8.b(boolValueOf.booleanValue()));
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
