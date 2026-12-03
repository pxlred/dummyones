package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class um2 {
    public static float a(float f, float f2, float f3, float f4, float f5) {
        return v62.A((f - f2) / f3, f4, f5);
    }

    public static int b(ArrayList arrayList, int i, int i2) {
        return (arrayList.hashCode() + i) * i2;
    }

    public static id1 c(String str) {
        jq3.b(str);
        return new id1();
    }

    public static hl3 d(hl3 hl3Var, String str) {
        return di3.a(str, new qy(hl3Var, (byte) 1));
    }

    public static w86 e(float f, float f2, float f3, float f4) {
        w86 w86Var = new w86();
        w86Var.j(f, f2);
        w86Var.i(f3, f4);
        return w86Var;
    }

    public static w86 f(h13 h13Var) {
        w86 w86Var = new w86();
        h13Var.b(w86Var);
        return w86Var;
    }

    public static ns8 g(ArrayList arrayList, ns8 ns8Var) {
        arrayList.add(ns8Var);
        return new ns8();
    }

    public static String h(b33 b33Var, int i, int i2, b33 b33Var2, boolean z) {
        b33Var.b0(i);
        String strI = un9.i(i2, b33Var2);
        b33Var.q(z);
        return strI;
    }

    public static String i(String str, long j) {
        return str + j;
    }

    public static String j(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String k(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String l(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static StringBuilder m(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder n(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder o(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void p(int i, ce1 ce1Var, b33 b33Var, boolean z) {
        ce1Var.l(b33Var, Integer.valueOf(i));
        b33Var.q(z);
    }

    public static void q(w86 w86Var, float f, float f2, float f3) {
        w86Var.getClass();
        w86Var.j(f, f2);
        w86Var.m(f3);
    }

    public static void r(w86 w86Var, float f, float f2, float f3, float f4) {
        w86Var.getClass();
        w86Var.j(f, f2);
        w86Var.h(f3, f4);
    }

    public static /* synthetic */ void s(Object obj) {
        if (obj == null) {
            return;
        }
        df5.b();
    }

    public static void t(String str, l0 l0Var) {
        l0Var.b(new kk7(str));
    }

    public static void u(String str, ArrayList arrayList) {
        arrayList.add(rp8.D0(str).toString());
    }

    public static void v(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static void w(w86 w86Var, float f, float f2, float f3) {
        w86Var.getClass();
        w86Var.j(f, f2);
        w86Var.f(f3);
    }

    public static void x(w86 w86Var, float f, float f2, float f3) {
        w86Var.c();
        w86Var.j(f, f2);
        w86Var.g(f3);
    }
}
