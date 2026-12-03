package defpackage;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class te6 extends vt8 implements v13 {
    public or5 i0;
    public ue6 j0;
    public long k0;
    public byte l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ CharSequence n0;
    public final /* synthetic */ long o0;
    public final /* synthetic */ ue6 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te6(long j, ek1 ek1Var, ue6 ue6Var, CharSequence charSequence) {
        super(2, ek1Var);
        this.n0 = charSequence;
        this.o0 = j;
        this.p0 = ue6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((te6) o((ek1) obj2, (TextClassifier) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        te6 te6Var = new te6(this.o0, ek1Var, this.p0, this.n0);
        te6Var.m0 = obj;
        return te6Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        long j;
        s39 s39Var;
        ue6 ue6Var;
        or5 or5Var;
        byte b = this.l0;
        if (b == 0) {
            x32.R(obj);
            TextClassifier textClassifier = (TextClassifier) this.m0;
            long j2 = this.o0;
            int iF = q79.f(j2);
            int iE = q79.e(j2);
            CharSequence charSequence = this.n0;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence, iF, iE);
            ue6 ue6Var2 = this.p0;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(ue6Var2.c());
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
            long jA = or8.a(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
            jm1 jm1Var = jm1.X;
            if (i < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                this.k0 = jA;
                this.l0 = (byte) 2;
                if (ue6Var2.a(this.n0, jA, textClassifier, this) != jm1Var) {
                    j = jA;
                }
            } else {
                TextClassification textClassification = textSelectionSuggestSelection.getTextClassification();
                textClassification.getClass();
                s39 s39VarB = ue6Var2.b(charSequence, jA, textClassification);
                or5 or5Var2 = ue6Var2.e;
                this.m0 = s39VarB;
                this.i0 = or5Var2;
                this.j0 = ue6Var2;
                this.k0 = jA;
                this.l0 = (byte) 1;
                if (or5Var2.d(this) != jm1Var) {
                    s39Var = s39VarB;
                    ue6Var = ue6Var2;
                    or5Var = or5Var2;
                    j = jA;
                    ue6Var.g.setValue(s39Var);
                }
            }
            return jm1Var;
        }
        if (b == 1) {
            j = this.k0;
            ue6Var = this.j0;
            or5Var = this.i0;
            s39Var = (s39) this.m0;
            x32.R(obj);
            try {
                ue6Var.g.setValue(s39Var);
            } finally {
                or5Var.j(null);
            }
        } else {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.k0;
            x32.R(obj);
        }
        return new q79(j);
    }
}
