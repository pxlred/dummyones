package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hn implements b85 {
    public final pn a;
    public ud6[] b;
    public ud6[] c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final gn h;
    public final gn i;

    /* JADX WARN: Type inference failed for: r2v1, types: [gn] */
    /* JADX WARN: Type inference failed for: r2v2, types: [gn] */
    public hn(pn pnVar) {
        this.a = pnVar;
        final byte b = 0;
        this.h = new h13(this) { // from class: gn
            public final /* synthetic */ hn Y;

            {
                this.Y = this;
            }

            @Override // defpackage.h13
            public final Object b(Object obj) {
                char c;
                long j;
                byte b2 = b;
                dj9 dj9Var = dj9.a;
                int i = 0;
                char c2 = ' ';
                long j2 = 4294967295L;
                hn hnVar = this.Y;
                switch (b2) {
                    case 0:
                        td6 td6Var = (td6) obj;
                        ud6[] ud6VarArr = hnVar.b;
                        ud6VarArr.getClass();
                        int i2 = hnVar.d;
                        int i3 = hnVar.f;
                        int length = ud6VarArr.length;
                        while (i < length) {
                            ud6 ud6Var = ud6VarArr[i];
                            if (ud6Var != null) {
                                long j3 = (ud6Var.X << 32) | (ud6Var.Y & 4294967295L);
                                long j4 = (i2 << 32) | (i3 & 4294967295L);
                                float f = (1.0f - 1.0f) * ((((int) (j4 >> 32)) - ((int) (j3 >> 32))) / 2.0f);
                                float f2 = (1.0f - 1.0f) * ((((int) (j4 & 4294967295L)) - ((int) (j3 & 4294967295L))) / 2.0f);
                                long jRound = (Math.round(f) << 32) | (Math.round(f2) & 4294967295L);
                                td6Var.x(ud6Var, (int) (jRound >> 32), (int) (jRound & 4294967295L), 0.0f);
                            }
                            i++;
                        }
                        break;
                    default:
                        td6 td6Var2 = (td6) obj;
                        ud6[] ud6VarArr2 = hnVar.c;
                        ud6VarArr2.getClass();
                        int i4 = hnVar.e;
                        int i5 = hnVar.g;
                        int length2 = ud6VarArr2.length;
                        while (i < length2) {
                            ud6 ud6Var2 = ud6VarArr2[i];
                            if (ud6Var2 != null) {
                                long j5 = (ud6Var2.X << c2) | (ud6Var2.Y & j2);
                                c = c2;
                                j = j2;
                                long j6 = (i5 & j) | (i4 << c2);
                                float f3 = (((int) (j6 >> c)) - ((int) (j5 >> c))) / 2.0f;
                                float f4 = (1.0f - 1.0f) * ((((int) (j6 & j)) - ((int) (j5 & j))) / 2.0f);
                                int iRound = Math.round((1.0f - 1.0f) * f3);
                                long jRound2 = (Math.round(f4) & j) | (iRound << c);
                                td6Var2.x(ud6Var2, (int) (jRound2 >> c), (int) (jRound2 & j), 0.0f);
                            } else {
                                c = c2;
                                j = j2;
                            }
                            i++;
                            c2 = c;
                            j2 = j;
                        }
                        break;
                }
                return dj9Var;
            }
        };
        final byte b2 = 1;
        this.i = new h13(this) { // from class: gn
            public final /* synthetic */ hn Y;

            {
                this.Y = this;
            }

            @Override // defpackage.h13
            public final Object b(Object obj) {
                char c;
                long j;
                byte b22 = b2;
                dj9 dj9Var = dj9.a;
                int i = 0;
                char c2 = ' ';
                long j2 = 4294967295L;
                hn hnVar = this.Y;
                switch (b22) {
                    case 0:
                        td6 td6Var = (td6) obj;
                        ud6[] ud6VarArr = hnVar.b;
                        ud6VarArr.getClass();
                        int i2 = hnVar.d;
                        int i3 = hnVar.f;
                        int length = ud6VarArr.length;
                        while (i < length) {
                            ud6 ud6Var = ud6VarArr[i];
                            if (ud6Var != null) {
                                long j3 = (ud6Var.X << 32) | (ud6Var.Y & 4294967295L);
                                long j4 = (i2 << 32) | (i3 & 4294967295L);
                                float f = (1.0f - 1.0f) * ((((int) (j4 >> 32)) - ((int) (j3 >> 32))) / 2.0f);
                                float f2 = (1.0f - 1.0f) * ((((int) (j4 & 4294967295L)) - ((int) (j3 & 4294967295L))) / 2.0f);
                                long jRound = (Math.round(f) << 32) | (Math.round(f2) & 4294967295L);
                                td6Var.x(ud6Var, (int) (jRound >> 32), (int) (jRound & 4294967295L), 0.0f);
                            }
                            i++;
                        }
                        break;
                    default:
                        td6 td6Var2 = (td6) obj;
                        ud6[] ud6VarArr2 = hnVar.c;
                        ud6VarArr2.getClass();
                        int i4 = hnVar.e;
                        int i5 = hnVar.g;
                        int length2 = ud6VarArr2.length;
                        while (i < length2) {
                            ud6 ud6Var2 = ud6VarArr2[i];
                            if (ud6Var2 != null) {
                                long j5 = (ud6Var2.X << c2) | (ud6Var2.Y & j2);
                                c = c2;
                                j = j2;
                                long j6 = (i5 & j) | (i4 << c2);
                                float f3 = (((int) (j6 >> c)) - ((int) (j5 >> c))) / 2.0f;
                                float f4 = (1.0f - 1.0f) * ((((int) (j6 & j)) - ((int) (j5 & j))) / 2.0f);
                                int iRound = Math.round((1.0f - 1.0f) * f3);
                                long jRound2 = (Math.round(f4) & j) | (iRound << c);
                                td6Var2.x(ud6Var2, (int) (jRound2 >> c), (int) (jRound2 & j), 0.0f);
                            } else {
                                c = c2;
                                j = j2;
                            }
                            i++;
                            c2 = c;
                            j2 = j;
                        }
                        break;
                }
                return dj9Var;
            }
        };
    }

    @Override // defpackage.b85
    public final int a(kt3 kt3Var, List list, int i) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(((x75) list.get(0)).P(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((x75) list.get(i2)).P(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        g76 g76Var;
        int size = list.size();
        ud6[] ud6VarArr = new ud6[size];
        int size2 = list.size();
        long j2 = 0;
        for (int i = 0; i < size2; i++) {
            x75 x75Var = (x75) list.get(i);
            Object objZ = x75Var.Z();
            kn knVar = objZ instanceof kn ? (kn) objZ : null;
            if (knVar != null && ((Boolean) knVar.b.getValue()).booleanValue()) {
                ud6VarArr[i] = x75Var.S(j);
                j2 = (r8.Y & 4294967295L) | (r8.X << 32);
            }
        }
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            x75 x75Var2 = (x75) list.get(i2);
            if (ud6VarArr[i2] == null) {
                ud6VarArr[i2] = x75Var2.S(j);
            }
        }
        if (e85Var.y0()) {
            g76Var = new g76(Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)));
        } else {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                ud6 ud6Var = ud6VarArr[i5];
                if (ud6Var != null) {
                    Object objZ2 = ((x75) list.get(i5)).Z();
                    kn knVar2 = objZ2 instanceof kn ? (kn) objZ2 : null;
                    if (knVar2 == null || !((Boolean) knVar2.c.getValue()).booleanValue()) {
                        int i6 = ud6Var.X;
                        if (i6 > i3) {
                            i3 = i6;
                        }
                        int i7 = ud6Var.Y;
                        if (i7 > i4) {
                            i4 = i7;
                        }
                    }
                }
            }
            g76Var = new g76(Integer.valueOf(i3), Integer.valueOf(i4));
        }
        int iIntValue = ((Number) g76Var.X).intValue();
        int iIntValue2 = ((Number) g76Var.Y).intValue();
        boolean zY0 = e85Var.y0();
        he2 he2Var = he2.X;
        if (zY0) {
            this.b = ud6VarArr;
            this.d = iIntValue;
            this.f = iIntValue2;
            return e85Var.c0(iIntValue, iIntValue2, he2Var, this.h);
        }
        this.a.b.setValue(new us3((iIntValue << 32) | (iIntValue2 & 4294967295L)));
        this.c = ud6VarArr;
        this.e = iIntValue;
        this.g = iIntValue2;
        return e85Var.c0(iIntValue, iIntValue2, he2Var, this.i);
    }

    @Override // defpackage.b85
    public final int c(kt3 kt3Var, List list, int i) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(((x75) list.get(0)).E(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((x75) list.get(i2)).E(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.b85
    public final int d(kt3 kt3Var, List list, int i) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(((x75) list.get(0)).j(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((x75) list.get(i2)).j(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.b85
    public final int e(kt3 kt3Var, List list, int i) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(((x75) list.get(0)).s0(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((x75) list.get(i2)).s0(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
