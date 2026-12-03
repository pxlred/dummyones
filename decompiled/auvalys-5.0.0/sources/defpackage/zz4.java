package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zz4 {
    public static final List a = r55.Z("synced by", "lyrics by", "music by", "arranged by");
    public static final Map b = q65.i0(new g76("amp", "&"), new g76("lt", "<"), new g76("gt", ">"), new g76("quot", "\""), new g76("apos", "'"), new g76("nbsp", " "), new g76("#39", "'"));

    public static String a(String str) {
        int iB0 = rp8.b0(str, ':', 0, 6);
        if (1 > iB0 || iB0 >= 6) {
            return str;
        }
        String strSubstring = str.substring(0, iB0);
        ya.Y.getClass();
        return n69.w(strSubstring) != null ? rp8.D0(str.substring(iB0 + 1)).toString() : str;
    }

    public static String b(String str) {
        int iIntValue;
        int iIntValue2;
        str.getClass();
        if (!rp8.S(str, '&')) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '&') {
                int iB0 = rp8.b0(str, ';', i, 4);
                int i2 = i + 2;
                if (iB0 <= i + 10 && i2 <= iB0) {
                    String strSubstring = str.substring(i + 1, iB0);
                    String str2 = null;
                    if (zp8.N(strSubstring, "#x", false) || zp8.N(strSubstring, "#X", false)) {
                        Integer numO = zp8.O(16, strSubstring.substring(2));
                        if (numO != null && 1 <= (iIntValue = numO.intValue()) && iIntValue < 1114112) {
                            char[] chars = Character.toChars(iIntValue);
                            chars.getClass();
                            str2 = new String(chars);
                        }
                    } else if (zp8.N(strSubstring, "#", false)) {
                        Integer numO2 = zp8.O(10, strSubstring.substring(1));
                        if (numO2 != null && 1 <= (iIntValue2 = numO2.intValue()) && iIntValue2 < 1114112) {
                            char[] chars2 = Character.toChars(iIntValue2);
                            chars2.getClass();
                            str2 = new String(chars2);
                        }
                    } else {
                        str2 = (String) b.get(strSubstring);
                    }
                    if (str2 != null) {
                        sb.append(str2);
                        i = iB0 + 1;
                    }
                }
            }
            sb.append(cCharAt);
            i++;
        }
        return sb.toString();
    }

    public static long c(String str) {
        Long lQ;
        if (str.length() == 0 || (lQ = zp8.Q(rp8.A0(3, str.concat("00")))) == null) {
            return 0L;
        }
        return lQ.longValue();
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public static defpackage.b15 d(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r47v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:79)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:403)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:391)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:341)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public static Long e(String str) {
        long jLongValue;
        String string = rp8.D0(str).toString();
        if (string.length() == 0 || !rp8.S(string, ':')) {
            return null;
        }
        int length = string.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = string.charAt(i);
            if (('0' > cCharAt || cCharAt >= ':') && cCharAt != ':' && cCharAt != '.') {
                return null;
            }
        }
        List listR0 = rp8.r0(string, new char[]{':'});
        if (!listR0.isEmpty()) {
            Iterator it = listR0.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() == 0) {
                    return null;
                }
            }
        }
        int size = listR0.size();
        if (size == 2) {
            Long lQ = zp8.Q((String) listR0.get(0));
            if (lQ == null) {
                return null;
            }
            long jLongValue2 = lQ.longValue();
            Long lG = g((String) listR0.get(1));
            if (lG != null) {
                return Long.valueOf((jLongValue2 * 60000) + lG.longValue());
            }
            return null;
        }
        if (size != 3) {
            return null;
        }
        if (rp8.S((CharSequence) listR0.get(2), '.') || ((String) listR0.get(2)).length() > 3 || rp8.S((CharSequence) listR0.get(1), '.')) {
            Long lQ2 = zp8.Q((String) listR0.get(0));
            if (lQ2 == null) {
                return null;
            }
            long jLongValue3 = lQ2.longValue();
            Long lQ3 = zp8.Q((String) listR0.get(1));
            if (lQ3 == null) {
                return null;
            }
            long jLongValue4 = lQ3.longValue();
            Long lG2 = g((String) listR0.get(2));
            if (lG2 == null) {
                return null;
            }
            jLongValue = lG2.longValue() + (jLongValue4 * 60000) + (jLongValue3 * 3600000);
        } else {
            Long lQ4 = zp8.Q((String) listR0.get(0));
            if (lQ4 == null) {
                return null;
            }
            long jLongValue5 = lQ4.longValue();
            Long lQ5 = zp8.Q((String) listR0.get(1));
            if (lQ5 == null) {
                return null;
            }
            jLongValue = c((String) listR0.get(2)) + (lQ5.longValue() * 1000) + (jLongValue5 * 60000);
        }
        return Long.valueOf(jLongValue);
    }

    public static ArrayList f(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String lowerCase = rp8.D0(((k05) obj).a).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            List list2 = a;
            if (list2 == null || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (zp8.N(lowerCase, (String) it.next(), false)) {
                        break;
                    }
                }
            }
            if (lowerCase.length() > 60 || (((!zp8.N(lowerCase, "(", false) || !zp8.F(lowerCase, ")", false)) && (!zp8.N(lowerCase, "[", false) || !zp8.F(lowerCase, "]", false))) || !rp8.R(lowerCase, "synced by", false))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Long g(String str) {
        int iB0 = rp8.b0(str, '.', 0, 6);
        if (iB0 < 0) {
            Long lQ = zp8.Q(str);
            if (lQ != null) {
                return Long.valueOf(lQ.longValue() * 1000);
            }
            return null;
        }
        Long lQ2 = zp8.Q(str.substring(0, iB0));
        if (lQ2 == null) {
            return null;
        }
        long jLongValue = lQ2.longValue();
        String strSubstring = str.substring(iB0 + 1);
        for (int i = 0; i < strSubstring.length(); i++) {
            char cCharAt = strSubstring.charAt(i);
            if ('0' > cCharAt || cCharAt >= ':') {
                return null;
            }
        }
        return Long.valueOf(c(strSubstring) + (jLongValue * 1000));
    }

    public static String h(long j) {
        if (j < 0) {
            j = 0;
        }
        long j2 = j / 60000;
        long j3 = (j / 1000) % 60;
        long j4 = j % 1000;
        StringBuilder sb = new StringBuilder();
        if (j2 < 10) {
            sb.append('0');
        }
        sb.append(j2);
        sb.append(':');
        if (j3 < 10) {
            sb.append('0');
        }
        sb.append(j3);
        sb.append('.');
        if (j4 < 100) {
            sb.append('0');
        }
        if (j4 < 10) {
            sb.append('0');
        }
        sb.append(j4);
        return sb.toString();
    }

    public static String i(b15 b15Var) {
        ya yaVar;
        b15Var.getClass();
        List<k05> list = b15Var.a;
        byte b2 = 0;
        if (b15Var.b == su8.Z) {
            return i81.Q0(list, "\n", null, null, new vz4(b2), 30);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((k05) obj).f) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            ya yaVar2 = ((k05) obj2).e;
            if (yaVar2 != null) {
                arrayList2.add(yaVar2);
            }
        }
        Set setX1 = i81.x1(arrayList2);
        boolean z = true;
        if (setX1.size() <= 1 && (setX1.size() != 1 || i81.I0(setX1) == ya.Z)) {
            if (list.isEmpty()) {
                z = false;
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((k05) it.next()).f) {
                        break;
                    }
                }
                z = false;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (k05 k05Var : list) {
            long j = k05Var.b;
            List<kd6> list2 = k05Var.d;
            String str = k05Var.a;
            if (j >= 0) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append('[');
                sb.append(h(k05Var.b));
                sb.append(']');
                if (k05Var.f) {
                    sb.append("bg:");
                }
                if (z && (yaVar = k05Var.e) != null) {
                    sb.append(yaVar.X);
                    sb.append(':');
                }
                if (list2.isEmpty()) {
                    sb.append(str);
                } else {
                    kd6 kd6Var = null;
                    int i2 = b2;
                    for (kd6 kd6Var2 : list2) {
                        int i3 = kd6Var2.a;
                        int i4 = kd6Var2.b;
                        long j2 = kd6Var2.c;
                        if (i2 > i3) {
                            i2 = i3;
                        }
                        String strSubstring = str.substring(i2, i3);
                        boolean z2 = z;
                        if (kd6Var != null) {
                            long j3 = kd6Var.d;
                            if (j3 < j2 - 10) {
                                sb.append('<');
                                sb.append(h(j3));
                                sb.append('>');
                            }
                        }
                        sb.append(strSubstring);
                        sb.append('<');
                        sb.append(h(j2));
                        sb.append('>');
                        sb.append((CharSequence) str, kd6Var2.a, i4);
                        kd6Var = kd6Var2;
                        z = z2;
                        i2 = i4;
                    }
                    boolean z3 = z;
                    sb.append('<');
                    sb.append(h(((kd6) i81.R0(list2)).d));
                    sb.append('>');
                    if (i2 < str.length()) {
                        sb.append(rp8.F0(str.substring(i2)).toString());
                    }
                    z = z3;
                    b2 = 0;
                }
            }
        }
        return sb.toString();
    }
}
