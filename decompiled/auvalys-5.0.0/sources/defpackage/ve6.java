package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ve6 {
    public static final rb2 a = new rb2(new ou5((byte) 15), (byte) 1);
    public static final de1 b = new de1(3);

    public static final void a(t39 t39Var, Context context, boolean z, CharSequence charSequence, q79 q79Var, qe6 qe6Var, h13 h13Var) {
        if (Build.VERSION.SDK_INT < 28 || charSequence == null || q79Var == null || qe6Var == null || !(qe6Var instanceof ue6)) {
            h13Var.b(t39Var);
            if (charSequence == null || q79Var == null) {
                return;
            }
            t32.j(t39Var, context, z, charSequence, q79Var.a);
            return;
        }
        ue6 ue6Var = (ue6) qe6Var;
        long j = q79Var.a;
        Object obj = ue6Var.h;
        or5 or5Var = ue6Var.e;
        s39 s39Var = null;
        if (or5Var.f()) {
            s39 s39Var2 = (s39) ue6Var.g.getValue();
            if (s39Var2 == null || !q79.b(j, s39Var2.b) || !tt3.o0(charSequence, s39Var2.a)) {
                s39Var2 = null;
            }
            or5Var.j(null);
            s39Var = s39Var2;
        }
        if (s39Var == null) {
            h13Var.b(t39Var);
        } else {
            ArrayList arrayList = s39Var.d;
            TextClassification textClassification = s39Var.c;
            if (!textClassification.getActions().isEmpty()) {
                t39Var.a.a(new i49(obj, textClassification, 0, (Drawable) arrayList.get(0)));
            } else if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
                t39Var.a.a(new i49(obj, textClassification, -1, textClassification.getIcon()));
            }
            h13Var.b(t39Var);
            List actions = textClassification.getActions();
            int size = actions.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    t39Var.a.a(new i49(obj, textClassification, i, (Drawable) arrayList.get(i)));
                }
            }
        }
        t32.j(t39Var, context, z, charSequence, q79Var.a);
    }

    public static final qe6 b(eu7 eu7Var, vw4 vw4Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(430530635);
        if (Build.VERSION.SDK_INT < 28) {
            b33Var.q(false);
            return null;
        }
        Context context = (Context) b33Var.k(ch.b);
        zl1 zl1Var = (zl1) b33Var.k(a);
        boolean zG = ((((i & 112) ^ 48) > 32 && b33Var.g(vw4Var)) || (i & 48) == 32) | b33Var.g(zl1Var) | b33Var.g(context);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            b.getClass();
            objP = new ue6(zl1Var, context, eu7Var, vw4Var);
            b33Var.k0(objP);
        }
        qe6 qe6Var = (qe6) objP;
        b33Var.q(false);
        return qe6Var;
    }
}
