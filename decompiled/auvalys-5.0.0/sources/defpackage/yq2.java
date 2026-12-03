package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yq2 {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final l78[] E;
    public final int F;
    public final float G;
    public final int H;
    public final l78[] I;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float[] e;
    public final float[] f;
    public final br2[] g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final int n;
    public final float o;
    public final float p;
    public final float q;
    public final int r;
    public final int s;
    public final byte t;
    public final float u;
    public final float v;
    public final int w;
    public final int x;
    public final float y;
    public final int z;

    /* JADX WARN: Multi-variable type inference failed */
    public yq2(float f, float f2, float f3, float f4, float[] fArr, float[] fArr2, br2[] br2VarArr, int i, int i2, int i3, int i4, int i5, float f5, int i6, float f6, float f7, float f8, int i7, int i8, int i9, float f9, float f10, int i10, int i11, float f11, int i12, int i13, l78[] l78VarArr, int i14, int i15) {
        int length;
        br2[] br2VarArr2;
        l78 l78Var;
        int i16 = (i14 & 1024) != 0 ? 0 : i4;
        int i17 = (i14 & 2048) != 0 ? 0 : i5;
        float f12 = (i14 & 4096) != 0 ? 0.0f : f5;
        int i18 = (i14 & 8192) != 0 ? 0 : i6;
        float f13 = (i14 & 16384) != 0 ? 1.0f : f6;
        float f14 = (32768 & i14) != 0 ? 1.0f : f7;
        float f15 = (65536 & i14) != 0 ? 0.0f : f8;
        int i19 = (131072 & i14) != 0 ? 0 : i7;
        int i20 = (262144 & i14) != 0 ? 0 : i8;
        float f16 = (1048576 & i14) != 0 ? 0.28f : f9;
        float f17 = (i14 & 2097152) != 0 ? 0.3f : f10;
        int i21 = (i14 & 4194304) != 0 ? 0 : i10;
        int i22 = (i14 & 16777216) != 0 ? 0 : i11;
        float f18 = (i14 & 33554432) != 0 ? 1.0f : f11;
        int i23 = (i14 & 67108864) != 0 ? 0 : i12;
        int i24 = (i14 & 134217728) != 0 ? 0 : 12;
        int i25 = (i14 & 268435456) != 0 ? 0 : -10138;
        int i26 = (i14 & 536870912) != 0 ? 0 : i13;
        int i27 = (i14 & 1073741824) != 0 ? 0 : -3613441;
        l78[] l78VarArr2 = (i14 & Integer.MIN_VALUE) != 0 ? new l78[0] : l78VarArr;
        int i28 = (i15 & 1) == 0 ? 2 : 0;
        float f19 = (i15 & 2) != 0 ? 0.0f : 1.6f;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = fArr;
        this.f = fArr2;
        this.g = br2VarArr;
        this.h = i;
        this.i = i2;
        this.j = i3;
        this.k = i16;
        this.l = i17;
        this.m = f12;
        this.n = i18;
        this.o = f13;
        this.p = f14;
        this.q = f15;
        this.r = i19;
        this.s = i20;
        this.t = i9;
        this.u = f16;
        this.v = f17;
        this.w = i21;
        this.x = i22;
        this.y = f18;
        this.z = i23;
        this.A = i24;
        this.B = i25;
        this.C = i26;
        this.D = i27;
        this.E = l78VarArr2;
        this.F = i28;
        this.G = f19;
        int length2 = fArr.length / 3;
        int i29 = 0;
        for (int i30 = 0; i30 < length2; i30++) {
            float[] fArr3 = this.e;
            if (fArr3[(i30 * 3) + 1] > fArr3[(i29 * 3) + 1]) {
                i29 = i30;
            }
        }
        this.H = i29;
        int length3 = this.E.length + 1;
        l78[] l78VarArr3 = new l78[length3];
        for (int i31 = 0; i31 < length3; i31++) {
            if (i31 > 0) {
                l78Var = this.E[i31 - 1];
            } else {
                int length4 = this.g.length;
                int[] iArr = new int[length4];
                int i32 = 0;
                while (true) {
                    br2VarArr2 = this.g;
                    if (i32 >= length4) {
                        break;
                    }
                    iArr[i32] = br2VarArr2[i32].a;
                    i32++;
                }
                int length5 = br2VarArr2.length;
                int[] iArr2 = new int[length5];
                for (int i33 = 0; i33 < length5; i33++) {
                    br2 br2Var = this.g[i33];
                    int i34 = br2Var.j;
                    if (i34 == 0) {
                        i34 = br2Var.a;
                    }
                    iArr2[i33] = i34;
                }
                int i35 = this.n;
                int i36 = this.k;
                int i37 = this.l;
                int i38 = this.w;
                l78Var = new l78(iArr, iArr2, i35, i36, i37, i38 == 0 ? i35 != 0 ? i35 : i36 : i38);
            }
            l78VarArr3[i31] = l78Var;
        }
        this.I = l78VarArr3;
        float[] fArr4 = this.e;
        if (fArr4.length % 3 != 0 || 1 > (length = fArr4.length / 3) || length >= 8) {
            qi0.n("tips");
            throw null;
        }
        if (this.f.length != ((fArr4.length / 3) - 1) * 2) {
            qi0.n("notches");
            throw null;
        }
        int length6 = this.g.length;
        if (1 > length6 || length6 >= 5) {
            qi0.n("layers");
            throw null;
        }
        int i39 = this.r;
        if (i39 < 0 || i39 >= 17) {
            qi0.n("embers");
            throw null;
        }
        int i40 = this.z;
        if (i40 < 0 || i40 >= 4) {
            qi0.n("wisps");
            throw null;
        }
        for (l78 l78Var2 : this.E) {
            int length7 = ((int[]) l78Var2.f).length;
            br2[] br2VarArr3 = this.g;
            if (length7 != br2VarArr3.length || ((int[]) l78Var2.g).length != br2VarArr3.length) {
                qi0.n("spin layers");
                throw null;
            }
        }
        if (this.E.length != 0 && this.F <= 0) {
            qi0.n("spin cycles");
            throw null;
        }
    }
}
