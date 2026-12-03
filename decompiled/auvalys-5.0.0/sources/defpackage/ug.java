package defpackage;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ug {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(qw7 qw7Var, AccessibilityNodeInfo accessibilityNodeInfo) {
        Integer numValueOf;
        cp cpVar;
        Object obj;
        ke8 ke8Var;
        p74 p74Var = qw7Var.c;
        lw7 lw7Var = qw7Var.d;
        p46 p46Var = p74Var.r0;
        Integer numValueOf2 = null;
        if ((p46Var instanceof rg ? (rg) p46Var : null) == null) {
            return;
        }
        AccessibilityNodeInfo.ExtraRenderingInfo.Builder builder = new AccessibilityNodeInfo.ExtraRenderingInfo.Builder();
        c79 c79VarJ = a52.J(lw7Var);
        if (c79VarJ != null) {
            long jB = c79VarJ.a.b.b();
            numValueOf = jB != 16 ? Integer.valueOf(k75.v0(jB)) : null;
        }
        if (numValueOf != null) {
            builder.setTextColor(numValueOf.intValue());
        }
        Object objG = lw7Var.X.g(tw7.D);
        if (objG == null) {
            objG = null;
        }
        List list = (List) objG;
        if (list != null && (cpVar = (cp) i81.L0(list)) != null) {
            List listA = cpVar.a(cpVar.Y.length());
            ArrayList arrayList = new ArrayList(listA.size());
            int size = listA.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                h79 h79VarB = ((nj4) ((bp) listA.get(i2)).a).b();
                p81 p81Var = (h79VarB == null || (ke8Var = h79VarB.a) == null) ? null : new p81(ke8Var.a.a());
                if (p81Var != null) {
                    arrayList.add(p81Var);
                }
            }
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i);
                if (((p81) obj).a != 16) {
                    break;
                } else {
                    i++;
                }
            }
            p81 p81Var2 = (p81) obj;
            if (p81Var2 != null) {
                numValueOf2 = Integer.valueOf(k75.v0(p81Var2.a));
            }
        }
        if (numValueOf2 != null) {
            builder.setLinkTextColor(numValueOf2.intValue());
        }
        accessibilityNodeInfo.setExtraRenderingInfo(builder.build());
    }

    public static final void b(qw7 qw7Var, AccessibilityEvent accessibilityEvent) {
        lw7 lw7Var = qw7Var.d;
        Object objG = lw7Var.X.g(tw7.N);
        if (objG == null) {
            objG = null;
        }
        if (objG != null) {
            df5.b();
        } else {
            Object objG2 = lw7Var.X.g(tw7.J);
            accessibilityEvent.setTextChangeTypes((((q79) (objG2 != null ? objG2 : null)) != null ? 1 : 0) | accessibilityEvent.getTextChangeTypes());
        }
    }
}
