package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wp6 {
    public final long a;
    public final List b;
    public final int c;
    public final boolean d;
    public final float e;
    public final float f;
    public final float g;
    public final short h;
    public final short i;
    public final int j;
    public final int k;
    public final int l;
    public final int[] m;

    /* JADX WARN: Multi-variable type inference failed */
    public wp6(long j, List list, int i, int i2, int i3, boolean z) {
        list.getClass();
        this.a = j;
        this.b = list;
        this.c = i3;
        this.d = z;
        this.e = Math.min(i, i2) / 1080.0f;
        this.f = i / 2.0f;
        this.g = i2 / 2.0f;
        this.h = i;
        this.i = i2;
        this.j = Math.max(1, k75.l0(a() / 4.2d));
        this.k = Math.max(1, k75.l0(a() / 6.0d));
        this.l = Math.max(1, k75.l0(a() / 5.0d));
        List listK1 = i81.k1(r55.Q(list), new iu(this, (byte) 4));
        int[] iArr = new int[list.size()];
        int i4 = 0;
        for (Object obj : listK1) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                r55.l0();
                throw null;
            }
            iArr[((Number) obj).intValue()] = i4;
            i4 = i5;
        }
        this.m = iArr;
    }

    public final double a() {
        return this.a / 1000.0d;
    }

    public final wm5 b(double d, float f) {
        float f2;
        float f3 = 0.0f;
        float fA = v62.A(f, 0.0f, 1.0f);
        double d2 = this.a;
        double d3 = (((d % d2) + d2) % d2) / d2;
        int i = this.c;
        List list = this.b;
        if (fA <= 0.0f) {
            int iL0 = k75.l0((d / 1000.0d) * i);
            list.getClass();
            float[] fArr = new float[list.size() * 2];
            float[] fArr2 = new float[list.size()];
            int size = list.size();
            float[] fArr3 = new float[size];
            for (int i2 = 0; i2 < size; i2++) {
                fArr3[i2] = -1.0f;
            }
            return new wm5(iL0, 0.0f, list, fArr, fArr2, fArr3, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        }
        ArrayList arrayList = new ArrayList(list.size());
        float[] fArr4 = new float[list.size()];
        float[] fArr5 = new float[list.size() * 2];
        float[] fArr6 = new float[list.size()];
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            float f4 = this.e;
            if (!zHasNext) {
                float f5 = f3;
                float f6 = fA;
                boolean z = this.d;
                float fCos = ((z ? (float) (0.5d - (Math.cos(d3 * 6.283185307179586d) * 0.5d)) : f5) * 0.028f * f6) + 1.0f;
                float f7 = fCos - 1.0f;
                float f8 = ((this.h * f7) / 2.0f) * 0.85f;
                float f9 = ((f7 * this.i) / 2.0f) * 0.85f;
                float fSin = z ? f8 * ((float) Math.sin((d3 * 6.283185307179586d) + 0.9d)) : f5;
                float fSin2 = z ? 0.8f * f9 * ((float) Math.sin((12.566370614359172d * d3) + 0.3d)) : f5;
                return new wm5(k75.l0((d / 1000.0d) * i), f6, arrayList, fArr5, fArr4, fArr6, fCos, fSin, fSin2, this.f, this.g, (m52.Y(d3, 1, 2.0d) * 3.0f * f4 * f6) + (fSin * (-0.45f)), (m52.Y(d3, 2, 1.2d) * f4 * 2.5f * f6) + (fSin2 * (-0.45f)), (float) d3);
            }
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                r55.l0();
                throw null;
            }
            vu0 vu0Var = (vu0) next;
            double d4 = (i3 * 2.399963d) + 0.7d;
            int i5 = (i3 % 2) + this.j;
            float fY = m52.Y(d3, i5, d4) * 13.0f * f4 * fA;
            float f10 = fA;
            int i6 = this.k;
            float fY2 = m52.Y(d3, i6, d4 + 1.9d) * f4 * 5.0f * f10;
            float fY3 = m52.Y(d3, i6, d4 + 1.1d) * 5.5f * f10;
            float fY4 = m52.Y(d3, i6, d4 + 2.3d) * 4.0f * f10;
            float fY5 = m52.Y(d3, 1, 0.4d + d4) * 1.4f * f10;
            float fY6 = m52.Y(d3, i5, d4) * (-0.09f) * f10;
            arrayList.add(vu0.a(vu0Var, vu0Var.a + fY2, vu0Var.b + fY, 0.0f, vu0Var.d + fY5, v62.A(vu0Var.e + fY3, -64.0f, 64.0f), v62.A(vu0Var.f + fY4, -48.0f, 48.0f), v62.A(vu0Var.g + fY6, 0.0f, 1.0f), 132));
            fArr4[i3] = fY6;
            int i7 = i3 * 2;
            fArr5[i7] = fY2;
            fArr5[i7 + 1] = fY;
            int i8 = this.m[i3];
            list.size();
            int i9 = 0;
            while (true) {
                int i10 = this.l;
                if (i9 >= i10) {
                    f2 = -1.0f;
                    break;
                }
                double dA = ((a() * d3) - ((i8 * 0.17d) + (((a() * i9) / i10) + 0.55d))) % a();
                if (dA < 0.0d) {
                    dA = a() + dA;
                }
                if (dA < 1.5d) {
                    double d5 = dA / 1.5d;
                    f2 = (float) ((3.0d - (2.0d * d5)) * d5 * d5);
                    break;
                }
                i9++;
            }
            fArr6[i3] = f2;
            f3 = 0.0f;
            i3 = i4;
            fA = f10;
        }
    }
}
