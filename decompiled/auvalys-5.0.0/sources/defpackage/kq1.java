package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kq1 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public final CharSequence a;
    public final Layout.Alignment b;
    public final Layout.Alignment c;
    public final Bitmap d;
    public final float e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final int m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;
    public final int r;

    static {
        new kq1("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
        String str = ao9.a;
        s = Integer.toString(0, 36);
        t = Integer.toString(17, 36);
        u = Integer.toString(1, 36);
        v = Integer.toString(2, 36);
        w = Integer.toString(3, 36);
        x = Integer.toString(18, 36);
        y = Integer.toString(4, 36);
        z = Integer.toString(5, 36);
        A = Integer.toString(6, 36);
        B = Integer.toString(7, 36);
        C = Integer.toString(8, 36);
        D = Integer.toString(9, 36);
        E = Integer.toString(10, 36);
        F = Integer.toString(11, 36);
        G = Integer.toString(12, 36);
        H = Integer.toString(13, 36);
        I = Integer.toString(14, 36);
        J = Integer.toString(15, 36);
        K = Integer.toString(16, 36);
        L = Integer.toString(19, 36);
    }

    public kq1(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z2, int i5, int i6, float f6, int i7) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            w02.A(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.a = charSequence.toString();
        } else {
            this.a = null;
        }
        this.b = alignment;
        this.c = alignment2;
        this.d = bitmap;
        this.e = f;
        this.f = i;
        this.g = i2;
        this.h = f2;
        this.i = i3;
        this.j = f4;
        this.k = f5;
        this.l = z2;
        this.m = i5;
        this.n = i4;
        this.o = f3;
        this.p = i6;
        this.q = f6;
        this.r = i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0151  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v31, types: [android.text.Spannable, android.text.SpannableString] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static kq1 a(Bundle bundle) {
        CharSequence charSequence;
        Bitmap bitmapDecodeByteArray;
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        ?? charSequence2 = bundle.getCharSequence(s);
        boolean z2 = true;
        if (charSequence2 != 0) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(t);
            if (parcelableArrayList != null) {
                charSequence2 = SpannableString.valueOf(charSequence2);
                int size = parcelableArrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = parcelableArrayList.get(i4);
                    i4++;
                    Bundle bundle2 = (Bundle) obj;
                    int i5 = bundle2.getInt(uq1.a);
                    int i6 = bundle2.getInt(uq1.b);
                    int i7 = bundle2.getInt(uq1.c);
                    int i8 = bundle2.getInt(uq1.d, -1);
                    Bundle bundle3 = bundle2.getBundle(uq1.e);
                    if (i8 == 1) {
                        bundle3.getClass();
                        String string = bundle3.getString(mm7.c);
                        string.getClass();
                        charSequence2.setSpan(new mm7(string, bundle3.getInt(mm7.d)), i5, i6, i7);
                    } else if (i8 == 2) {
                        bundle3.getClass();
                        charSequence2.setSpan(new q49(bundle3.getInt(q49.d), bundle3.getInt(q49.e), bundle3.getInt(q49.f)), i5, i6, i7);
                    } else if (i8 == 3) {
                        charSequence2.setSpan(new cf3(), i5, i6, i7);
                    } else if (i8 == 4) {
                        bundle3.getClass();
                        String string2 = bundle3.getString(zv9.b);
                        string2.getClass();
                        charSequence2.setSpan(new zv9(string2), i5, i6, i7);
                    }
                }
            }
        } else {
            charSequence2 = 0;
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(u);
        Layout.Alignment alignment2 = alignment != null ? alignment : null;
        Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(v);
        Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
        Bitmap bitmap = (Bitmap) bundle.getParcelable(w);
        if (bitmap != null) {
            charSequence = null;
            bitmapDecodeByteArray = bitmap;
        } else {
            byte[] byteArray = bundle.getByteArray(x);
            if (byteArray != null) {
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                charSequence = null;
            } else {
                charSequence = charSequence2;
                bitmapDecodeByteArray = null;
            }
        }
        String str = y;
        if (bundle.containsKey(str)) {
            String str2 = z;
            if (bundle.containsKey(str2)) {
                f = bundle.getFloat(str);
                i = bundle.getInt(str2);
            } else {
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
            }
        }
        String str3 = A;
        int i9 = bundle.containsKey(str3) ? bundle.getInt(str3) : Integer.MIN_VALUE;
        String str4 = B;
        float f3 = bundle.containsKey(str4) ? bundle.getFloat(str4) : -3.4028235E38f;
        String str5 = C;
        int i10 = bundle.containsKey(str5) ? bundle.getInt(str5) : Integer.MIN_VALUE;
        String str6 = E;
        if (bundle.containsKey(str6)) {
            String str7 = D;
            if (bundle.containsKey(str7)) {
                f2 = bundle.getFloat(str6);
                i2 = bundle.getInt(str7);
            } else {
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
            }
        }
        String str8 = F;
        float f4 = bundle.containsKey(str8) ? bundle.getFloat(str8) : -3.4028235E38f;
        String str9 = G;
        float f5 = bundle.containsKey(str9) ? bundle.getFloat(str9) : -3.4028235E38f;
        String str10 = H;
        if (bundle.containsKey(str10)) {
            i3 = bundle.getInt(str10);
        } else {
            i3 = -16777216;
            z2 = false;
        }
        int i11 = i3;
        boolean z3 = !bundle.getBoolean(I, false) ? false : z2;
        String str11 = J;
        int i12 = bundle.containsKey(str11) ? bundle.getInt(str11) : Integer.MIN_VALUE;
        String str12 = K;
        float f6 = bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
        String str13 = L;
        return new kq1(charSequence, alignment2, alignment4, bitmapDecodeByteArray, f, i, i9, f3, i10, i2, f2, f4, f5, z3, i11, i12, f6, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(s, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                String str = uq1.a;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (mm7 mm7Var : (mm7[]) spanned.getSpans(0, spanned.length(), mm7.class)) {
                    mm7Var.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(mm7.c, mm7Var.a);
                    bundle2.putInt(mm7.d, mm7Var.b);
                    arrayList.add(uq1.a(spanned, mm7Var, 1, bundle2));
                }
                for (q49 q49Var : (q49[]) spanned.getSpans(0, spanned.length(), q49.class)) {
                    q49Var.getClass();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(q49.d, q49Var.a);
                    bundle3.putInt(q49.e, q49Var.b);
                    bundle3.putInt(q49.f, q49Var.c);
                    arrayList.add(uq1.a(spanned, q49Var, 2, bundle3));
                }
                for (cf3 cf3Var : (cf3[]) spanned.getSpans(0, spanned.length(), cf3.class)) {
                    arrayList.add(uq1.a(spanned, cf3Var, 3, null));
                }
                for (zv9 zv9Var : (zv9[]) spanned.getSpans(0, spanned.length(), zv9.class)) {
                    zv9Var.getClass();
                    Bundle bundle4 = new Bundle();
                    bundle4.putString(zv9.b, zv9Var.a);
                    arrayList.add(uq1.a(spanned, zv9Var, 4, bundle4));
                }
                if (!arrayList.isEmpty()) {
                    bundle.putParcelableArrayList(t, arrayList);
                }
            }
        }
        bundle.putSerializable(u, this.b);
        bundle.putSerializable(v, this.c);
        bundle.putFloat(y, this.e);
        bundle.putInt(z, this.f);
        bundle.putInt(A, this.g);
        bundle.putFloat(B, this.h);
        bundle.putInt(C, this.i);
        bundle.putInt(D, this.n);
        bundle.putFloat(E, this.o);
        bundle.putFloat(F, this.j);
        bundle.putFloat(G, this.k);
        bundle.putBoolean(I, this.l);
        bundle.putInt(H, this.m);
        bundle.putInt(J, this.p);
        bundle.putFloat(K, this.q);
        bundle.putInt(L, this.r);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kq1.class == obj.getClass()) {
            kq1 kq1Var = (kq1) obj;
            if (TextUtils.equals(this.a, kq1Var.a) && this.b == kq1Var.b && this.c == kq1Var.c) {
                Bitmap bitmap = kq1Var.d;
                Bitmap bitmap2 = this.d;
                if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                    if (this.e == kq1Var.e && this.f == kq1Var.f && this.g == kq1Var.g && this.h == kq1Var.h && this.i == kq1Var.i && this.j == kq1Var.j && this.k == kq1Var.k && this.l == kq1Var.l && this.m == kq1Var.m && this.n == kq1Var.n && this.o == kq1Var.o && this.p == kq1Var.p && this.q == kq1Var.q && this.r == kq1Var.r) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, Float.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Float.valueOf(this.h), Integer.valueOf(this.i), Float.valueOf(this.j), Float.valueOf(this.k), Boolean.valueOf(this.l), Integer.valueOf(this.m), Integer.valueOf(this.n), Float.valueOf(this.o), Integer.valueOf(this.p), Float.valueOf(this.q), Integer.valueOf(this.r));
    }
}
