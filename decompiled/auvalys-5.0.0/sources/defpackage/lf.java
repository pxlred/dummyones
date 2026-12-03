package defpackage;

import android.view.autofill.AutofillId;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lf implements g40 {
    public final rg a;
    public final l40 b;
    public final AutofillId c;

    public lf(rg rgVar, l40 l40Var) {
        this.a = rgVar;
        this.b = l40Var;
        rgVar.setImportantForAutofill(1);
        AutofillId autofillId = rgVar.getAutofillId();
        if (autofillId == null) {
            throw wl1.e("Required value was null.");
        }
        this.c = autofillId;
    }
}
