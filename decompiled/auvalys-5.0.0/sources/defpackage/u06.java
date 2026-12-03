package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class u06 {
    public static void A(StringBuilder sb, float f, String str, float f2, String str2) {
        sb.append(f);
        sb.append(str);
        sb.append(f2);
        sb.append(str2);
    }

    public static void B(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static void C(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }

    public static int a(double d, int i, int i2) {
        return (Double.hashCode(d) + i) * i2;
    }

    public static int b(float f, float f2, int i) {
        return Math.max(i, k75.m0(f * f2));
    }

    public static int c(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int d(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static int e(b89 b89Var, int i, int i2) {
        return (b89Var.hashCode() + i) * i2;
    }

    public static p81 f(b33 b33Var, boolean z, long j) {
        b33Var.q(z);
        return new p81(j);
    }

    public static w86 g(float f, float f2, float f3, float f4) {
        w86 w86Var = new w86();
        w86Var.j(f, f2);
        w86Var.h(f3, f4);
        return w86Var;
    }

    public static ns8 h(qs8 qs8Var, os8 os8Var, ns8 ns8Var, ArrayList arrayList, ns8 ns8Var2) {
        ns8Var.a(jm8.b(qs8Var, os8Var, rs8.e));
        arrayList.add(ns8Var2);
        return new ns8();
    }

    public static bh9 i(jk jkVar, kk kkVar, b33 b33Var) {
        bh9 bh9Var = new bh9(jkVar, kkVar);
        b33Var.k0(bh9Var);
        return bh9Var;
    }

    public static String j(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String k(int i, String str) {
        return str + i;
    }

    public static String l(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String m(String str, String str2) {
        return str + str2;
    }

    public static String n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String o(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String p(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String q(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String r(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
        return sb.toString();
    }

    public static String s(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String t(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder u(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static void v(int i, int i2, String str, String str2, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void w(b33 b33Var, boolean z, boolean z2, boolean z3) {
        b33Var.q(z);
        b33Var.q(z2);
        b33Var.q(z3);
    }

    public static void x(il5 il5Var, float f, b33 b33Var, boolean z) {
        d6.j(b33Var, l68.h(il5Var, f));
        b33Var.q(z);
    }

    public static void y(w86 w86Var, float f, float f2, float f3, float f4) {
        w86Var.c();
        w86Var.j(f, f2);
        w86Var.h(f3, f4);
    }

    public static void z(qs8 qs8Var, os8 os8Var, ns8 ns8Var, qs8 qs8Var2, os8 os8Var2) {
        bp8 bp8Var = rs8.e;
        ns8Var.a(jm8.b(qs8Var, os8Var, bp8Var));
        ns8Var.a(jm8.b(qs8Var2, os8Var2, bp8Var));
    }
}
