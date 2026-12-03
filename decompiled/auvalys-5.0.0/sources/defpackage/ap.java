package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ap implements Appendable {
    public final StringBuilder X;
    public final ArrayList Y;
    public final ArrayList Z;

    public ap() {
        this.X = new StringBuilder(16);
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        new ArrayList();
    }

    public final void a(cp cpVar) {
        StringBuilder sb = this.X;
        int length = sb.length();
        sb.append(cpVar.Y);
        List list = cpVar.X;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                bp bpVar = (bp) list.get(i);
                this.Z.add(new zo(bpVar.a, bpVar.b + length, bpVar.c + length, bpVar.d));
            }
        }
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof cp) {
            a((cp) charSequence);
            return this;
        }
        this.X.append(charSequence);
        return this;
    }

    public final void b(cp cpVar, int i, int i2) {
        StringBuilder sb = this.X;
        int length = sb.length();
        sb.append((CharSequence) cpVar.Y, i, i2);
        List listA = dp.a(cpVar, i, i2, null);
        if (listA != null) {
            int size = listA.size();
            for (int i3 = 0; i3 < size; i3++) {
                bp bpVar = (bp) listA.get(i3);
                this.Z.add(new zo(bpVar.a, bpVar.b + length, bpVar.c + length, bpVar.d));
            }
        }
    }

    public final void c(String str) {
        this.X.append(str);
    }

    public final void d() {
        ArrayList arrayList = this.Y;
        if (arrayList.isEmpty()) {
            hq3.b("Nothing to pop.");
        }
        ((zo) arrayList.remove(arrayList.size() - 1)).c = this.X.length();
    }

    public final void e(int i) {
        ArrayList arrayList = this.Y;
        if (i >= arrayList.size()) {
            hq3.b(i + " should be less than " + arrayList.size());
        }
        while (arrayList.size() - 1 >= i) {
            d();
        }
    }

    public final int f(nj4 nj4Var) {
        zo zoVar = new zo(nj4Var, this.X.length(), 0, 12);
        this.Y.add(zoVar);
        this.Z.add(zoVar);
        return r5.size() - 1;
    }

    public final int g(ke8 ke8Var) {
        zo zoVar = new zo(ke8Var, this.X.length(), 0, 12);
        this.Y.add(zoVar);
        this.Z.add(zoVar);
        return r5.size() - 1;
    }

    public final cp h() {
        StringBuilder sb = this.X;
        String string = sb.toString();
        ArrayList arrayList = this.Z;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(((zo) arrayList.get(i)).a(sb.length()));
        }
        return new cp(string, arrayList2);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence instanceof cp) {
            b((cp) charSequence, i, i2);
            return this;
        }
        this.X.append(charSequence, i, i2);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.X.append(c);
        return this;
    }

    public ap(cp cpVar) {
        this();
        a(cpVar);
    }
}
