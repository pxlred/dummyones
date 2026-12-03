package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ue6 implements qe6 {
    public final zl1 a;
    public final Context b;
    public final eu7 c;
    public final vw4 d;
    public TextClassifier f;
    public final or5 e = new or5();
    public final e86 g = n62.N(null);
    public final Object h = new Object();

    public ue6(zl1 zl1Var, Context context, eu7 eu7Var, vw4 vw4Var) {
        this.a = zl1Var;
        this.b = context;
        this.c = eu7Var;
        this.d = vw4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r6v3, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(CharSequence charSequence, long j, TextClassifier textClassifier, fk1 fk1Var) throws Throwable {
        re6 re6Var;
        long j2;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        or5 or5Var;
        Object obj;
        s39 s39Var;
        Object obj2;
        jm1 jm1Var;
        s39 s39VarB;
        Object obj3;
        or5 or5Var2;
        if (fk1Var instanceof re6) {
            re6Var = (re6) fk1Var;
            int i = re6Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                re6Var.n0 = i - Integer.MIN_VALUE;
            } else {
                re6Var = new re6(this, fk1Var);
            }
        }
        Object obj4 = re6Var.l0;
        int i2 = re6Var.n0;
        e86 e86Var = this.g;
        dj9 dj9Var = dj9.a;
        or5 or5Var3 = this.e;
        jm1 jm1Var2 = jm1.X;
        try {
            try {
                if (i2 == 0) {
                    x32.R(obj4);
                    re6Var.h0 = charSequence;
                    re6Var.i0 = textClassifier;
                    re6Var.j0 = or5Var3;
                    j2 = j;
                    re6Var.k0 = j2;
                    re6Var.n0 = 1;
                    if (or5Var3.d(re6Var) == jm1Var2) {
                        return jm1Var2;
                    }
                    charSequence2 = charSequence;
                    textClassifier2 = textClassifier;
                    or5Var = or5Var3;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r6 = (mr5) re6Var.i0;
                        s39VarB = (s39) re6Var.h0;
                        x32.R(obj4);
                        obj3 = null;
                        or5Var2 = r6;
                        e86Var.setValue(s39VarB);
                        return dj9Var;
                    }
                    j2 = re6Var.k0;
                    or5Var = re6Var.j0;
                    textClassifier2 = (TextClassifier) re6Var.i0;
                    charSequence2 = (CharSequence) re6Var.h0;
                    x32.R(obj4);
                }
                if (s39Var != null) {
                    jm1Var = jm1Var2;
                    try {
                        if (q79.b(j2, s39Var.b)) {
                            boolean z = tt3.o0(charSequence2, s39Var.a);
                            if (z) {
                                or5Var.j(null);
                                return dj9Var;
                            }
                            obj2 = null;
                        }
                        e86Var.setValue(s39VarB);
                        return dj9Var;
                    } catch (Throwable th) {
                        th = th;
                        obj = null;
                        throw th;
                    }
                }
                obj2 = null;
                jm1Var = jm1Var2;
                e86Var.setValue(s39VarB);
                return dj9Var;
            } finally {
                or5Var2.j(obj3);
            }
            s39Var = (s39) e86Var.getValue();
            or5Var.j(obj2);
            s39VarB = b(charSequence2, j2, textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, q79.f(j2), q79.e(j2)).setDefaultLocales(c()).build()));
            re6Var.h0 = s39VarB;
            re6Var.i0 = or5Var3;
            obj3 = null;
            re6Var.j0 = null;
            re6Var.n0 = 2;
            Object objD = or5Var3.d(re6Var);
            or5Var2 = or5Var3;
            if (objD == jm1Var) {
                return jm1Var;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
    }

    public final s39 b(CharSequence charSequence, long j, TextClassification textClassification) {
        Icon icon;
        int size = textClassification.getActions().size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            Object obj = textClassification.getActions().get(i);
            RemoteAction remoteAction = (RemoteAction) obj;
            Drawable drawableLoadDrawable = null;
            if (i != 0 && !remoteAction.shouldShowIcon()) {
                obj = null;
            }
            RemoteAction remoteAction2 = (RemoteAction) obj;
            if (remoteAction2 != null && (icon = remoteAction2.getIcon()) != null) {
                drawableLoadDrawable = icon.loadDrawable(this.b);
            }
            arrayList.add(drawableLoadDrawable);
        }
        return new s39(charSequence, j, textClassification, arrayList);
    }

    public final LocaleList c() {
        vw4 vw4Var = this.d;
        if (vw4Var == null) {
            return new LocaleList(((uw4) fe6.a.A().X.get(0)).a);
        }
        ArrayList arrayList = new ArrayList(j81.r0(vw4Var, 10));
        Iterator it = vw4Var.X.iterator();
        while (it.hasNext()) {
            arrayList.add(((uw4) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }

    public final Object d(CharSequence charSequence, long j, vt8 vt8Var) {
        if (charSequence.length() == 0 || q79.c(j)) {
            return dj9.a;
        }
        return rr5.x0(this.a, new re((Object) this, (Object) new sz0(j, (ek1) null, this, charSequence), (ek1) null, (byte) 12), vt8Var);
    }
}
