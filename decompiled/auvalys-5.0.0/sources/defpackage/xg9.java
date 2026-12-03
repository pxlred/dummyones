package defpackage;

import android.text.Layout;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xg9 {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public p49 r;
    public String t;
    public String u;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(xg9 xg9Var) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (xg9Var != null) {
            if (!this.c && xg9Var.c) {
                this.b = xg9Var.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = xg9Var.h;
            }
            if (this.i == -1) {
                this.i = xg9Var.i;
            }
            if (this.a == null && (str = xg9Var.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = xg9Var.f;
            }
            if (this.g == -1) {
                this.g = xg9Var.g;
            }
            if (this.n == -1) {
                this.n = xg9Var.n;
            }
            if (this.o == null && (alignment2 = xg9Var.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = xg9Var.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = xg9Var.q;
            }
            if (this.j == -1) {
                this.j = xg9Var.j;
                this.k = xg9Var.k;
            }
            if (this.r == null) {
                this.r = xg9Var.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = xg9Var.s;
            }
            if (this.t == null) {
                this.t = xg9Var.t;
            }
            if (this.u == null) {
                this.u = xg9Var.u;
            }
            if (!this.e && xg9Var.e) {
                this.d = xg9Var.d;
                this.e = true;
            }
            if (this.m != -1 || (i = xg9Var.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
