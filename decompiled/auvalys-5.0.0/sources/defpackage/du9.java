package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class du9 extends km {
    public final View I0;
    public final ju5 J0;
    public pn7 K0;
    public h13 L0;
    public h13 M0;
    public h13 N0;

    public du9(Context context, h13 h13Var, z23 z23Var, qn7 qn7Var, int i, p46 p46Var) {
        View view = (View) h13Var.b(context);
        ju5 ju5Var = new ju5();
        super(context, z23Var, i, ju5Var, view, p46Var);
        this.I0 = view;
        this.J0 = ju5Var;
        setClipChildren(false);
        String strValueOf = String.valueOf(i);
        Object objE = qn7Var != null ? qn7Var.e(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objE instanceof SparseArray ? (SparseArray) objE : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (qn7Var != null) {
            setSavableRegistryEntry(qn7Var.a(strValueOf, new gm(this, (byte) 2)));
        }
        gk gkVar = yd5.a;
        this.L0 = gkVar;
        this.M0 = gkVar;
        this.N0 = gkVar;
    }

    public static final void h(du9 du9Var) {
        du9Var.N0.b(du9Var.I0);
        du9Var.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(pn7 pn7Var) {
        pn7 pn7Var2 = this.K0;
        if (pn7Var2 != null) {
            ((z44) pn7Var2).Q();
        }
        this.K0 = pn7Var;
    }

    public final ju5 getDispatcher() {
        return this.J0;
    }

    public final h13 getReleaseBlock() {
        return this.N0;
    }

    public final h13 getResetBlock() {
        return this.M0;
    }

    public /* bridge */ /* synthetic */ y0 getSubCompositionView() {
        return null;
    }

    public final h13 getUpdateBlock() {
        return this.L0;
    }

    public final void setReleaseBlock(h13 h13Var) {
        this.N0 = h13Var;
        setRelease(new gm(this, (byte) 3));
    }

    public final void setResetBlock(h13 h13Var) {
        this.M0 = h13Var;
        setReset(new gm(this, (byte) 4));
    }

    public final void setUpdateBlock(h13 h13Var) {
        this.L0 = h13Var;
        setUpdate(new gm(this, (byte) 5));
    }

    public View getViewRoot() {
        return this;
    }
}
