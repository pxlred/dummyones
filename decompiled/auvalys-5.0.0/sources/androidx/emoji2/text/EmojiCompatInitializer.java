package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.bi4;
import defpackage.bq3;
import defpackage.ei4;
import defpackage.eq;
import defpackage.ii;
import defpackage.lw2;
import defpackage.qd2;
import defpackage.rd2;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements bq3 {
    @Override // defpackage.bq3
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.bq3
    public final Object b(Context context) {
        Object objT;
        lw2 lw2Var = new lw2(new ii(context, (byte) 5));
        lw2Var.b = true;
        if (qd2.k == null) {
            synchronized (qd2.j) {
                try {
                    if (qd2.k == null) {
                        qd2.k = new qd2(lw2Var);
                    }
                } finally {
                }
            }
        }
        eq eqVarD = eq.D(context);
        eqVarD.getClass();
        synchronized (eq.j0) {
            try {
                objT = ((HashMap) eqVarD.Y).get(ProcessLifecycleInitializer.class);
                if (objT == null) {
                    objT = eqVarD.t(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        ei4 ei4VarG = ((bi4) objT).g();
        ei4VarG.a(new rd2(this, ei4VarG));
        return Boolean.TRUE;
    }
}
