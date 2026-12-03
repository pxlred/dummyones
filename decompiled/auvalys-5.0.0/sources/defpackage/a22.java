package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a22 extends RuntimeException {
    public final cf1 X;

    public a22(cf1 cf1Var) {
        this.X = cf1Var;
        if (cf1Var.b) {
            return;
        }
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = cf1Var.a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ef1 ef1Var = (ef1) list.get(i);
            if (!rt.t0(ef1Var.a, iArr)) {
                if (ef1Var.a == 100) {
                    int i3 = i + 2;
                    if (i3 < size && ((ef1) list.get(i3)).a == 1000) {
                        break;
                    } else {
                        n81.z0(arrayList);
                    }
                } else {
                    arrayList.add(ef1Var);
                }
            }
            i = i2;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            stackTraceElementArr[i4] = new StackTraceElement("$$compose", u06.k(((ef1) arrayList.get(i4)).a, "m$"), "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        cf1 cf1Var = this.X;
        if (!cf1Var.b) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        jk4 jk4VarI = r55.I();
        c75 c75VarA0 = i81.A0(cf1Var.a);
        int iA = c75VarA0.a();
        String str = null;
        String str2 = null;
        for (int i = 0; i < iA; i++) {
            ef1 ef1Var = (ef1) c75VarA0.get(i);
            fl flVar = ef1Var.b;
            Integer num = ef1Var.c;
            if (flVar != null) {
                boolean z = flVar.X;
                String str3 = (String) flVar.Y;
                if (str3 == null) {
                    String str4 = z ? "<lambda>" : null;
                    if (str4 != null) {
                        str = str4;
                    } else if (str == null) {
                        str = "<unknown function>";
                    }
                } else {
                    str = str3;
                }
                String str5 = (String) flVar.Z;
                if (str5 != null) {
                    str2 = str5;
                } else if (str2 == null) {
                    str2 = "<unknown file>";
                }
                List list = (List) flVar.i0;
                String str6 = str + '(' + str2 + ':' + ((num == null || num.intValue() >= list.size()) ? "<unknown line>" : String.valueOf(((yw4) list.get(num.intValue())).a)) + ')';
                if (!z) {
                }
                if (!tt3.o0(str3, "rememberCompositionContext") || !tt3.o0((String) flVar.h0, "9igjgp")) {
                    jk4VarI.add(str6);
                }
            }
        }
        c75 c75VarA02 = i81.A0(r55.A(jk4VarI));
        int iA2 = c75VarA02.a();
        for (int i2 = 0; i2 < iA2; i2++) {
            String str7 = (String) c75VarA02.get(i2);
            sb.append("\tat ");
            sb.append(str7);
            sb.append('\n');
        }
        return sb.toString();
    }
}
