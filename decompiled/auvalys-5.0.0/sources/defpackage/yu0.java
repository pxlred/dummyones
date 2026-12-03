package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yu0 extends fv0 {
    public final int i;
    public final boolean j;
    public final boolean k;
    public List o;
    public List p;
    public byte q;
    public byte r;
    public boolean s;
    public boolean t;
    public byte u;
    public byte v;
    public boolean x;
    public long y;
    public static final int[] z = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] A = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    public static final int[] D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    public static final int[] F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final i86 h = new i86();
    public final ArrayList m = new ArrayList();
    public xu0 n = new xu0(0, 4);
    public int w = 0;
    public final long l = 16000000;

    public yu0(String str, int i) {
        this.i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.k = false;
            this.j = false;
        } else if (i == 2) {
            this.k = true;
            this.j = false;
        } else if (i == 3) {
            this.k = false;
            this.j = true;
        } else if (i != 4) {
            r55.p0("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.k = false;
            this.j = false;
        } else {
            this.k = true;
            this.j = true;
        }
        m(0);
        l();
        this.x = true;
        this.y = -9223372036854775807L;
    }

    @Override // defpackage.fv0, defpackage.qt1
    public final void flush() {
        super.flush();
        this.o = null;
        this.p = null;
        m(0);
        this.r = (byte) 4;
        this.n.h = (byte) 4;
        l();
        this.s = false;
        this.t = false;
        this.u = (byte) 0;
        this.v = (byte) 0;
        this.w = 0;
        this.x = true;
        this.y = -9223372036854775807L;
    }

    @Override // defpackage.fv0
    public final gv0 g() {
        List list = this.o;
        this.p = list;
        list.getClass();
        return new gv0(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6 A[FALL_THROUGH] */
    @Override // defpackage.fv0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(dv0 dv0Var) {
        ByteBuffer byteBuffer = dv0Var.i0;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        i86 i86Var = this.h;
        i86Var.L(iLimit, bArrArray);
        boolean z2 = false;
        while (true) {
            int iA = i86Var.a();
            int i = this.i;
            if (iA < i) {
                if (z2) {
                    byte b = this.q;
                    if (b == 1 || b == 3) {
                        this.o = k();
                        this.y = this.e;
                        return;
                    }
                    return;
                }
                return;
            }
            int iA2 = i == 2 ? -4 : i86Var.A();
            int iA3 = i86Var.A();
            int iA4 = i86Var.A();
            if ((iA2 & 2) == 0 && (iA2 & 1) == this.j) {
                byte b2 = (byte) (iA3 & 127);
                byte b3 = (byte) (iA4 & 127);
                if (b2 != 0 || b3 != 0) {
                    boolean z3 = this.s;
                    if ((iA2 & 4) == 4) {
                        boolean[] zArr = G;
                        boolean z4 = zArr[iA3] && zArr[iA4];
                        this.s = z4;
                        if (!z4 || (b2 & 240) != 16) {
                            this.t = false;
                            if (!z4) {
                                if (1 <= b2 && b2 <= 15) {
                                    this.x = false;
                                } else if ((b2 & 246) == 20) {
                                    if (b3 != 32 && b3 != 47) {
                                        switch (b3) {
                                            default:
                                                switch (b3) {
                                                    case 42:
                                                    case 43:
                                                        this.x = false;
                                                        break;
                                                }
                                            case 37:
                                            case 38:
                                            case 39:
                                                break;
                                        }
                                    } else {
                                        this.x = true;
                                    }
                                }
                                if (this.x) {
                                    int i2 = b2 & 224;
                                    if (i2 == 0) {
                                        this.w = (b2 >> 3) & 1;
                                    }
                                    if (this.w == this.k) {
                                        if (i2 == 0) {
                                            int i3 = b2 & 247;
                                            if (i3 == 17 && (b3 & 240) == 48) {
                                                this.n.a((char) D[b3 & 15]);
                                            } else {
                                                int i4 = b2 & 246;
                                                if (i4 == 18 && (b3 & 224) == 32) {
                                                    this.n.b();
                                                    this.n.a((char) ((b2 & 1) == 0 ? E[b3 & 31] : F[b3 & 31]));
                                                } else if (i3 == 17 && (b3 & 240) == 32) {
                                                    this.n.a(' ');
                                                    boolean z5 = (b3 & 1) == 1;
                                                    xu0 xu0Var = this.n;
                                                    xu0Var.a.add(new wu0((b3 >> 1) & 7, xu0Var.c.length(), z5));
                                                } else if ((b2 & 240) == 16 && (b3 & 192) == 64) {
                                                    int i5 = z[b2 & 7];
                                                    if ((b3 & 32) != 0) {
                                                        i5++;
                                                    }
                                                    xu0 xu0Var2 = this.n;
                                                    if (i5 != xu0Var2.d) {
                                                        if (this.q != 1 && !xu0Var2.e()) {
                                                            xu0 xu0Var3 = new xu0(this.q, this.r);
                                                            this.n = xu0Var3;
                                                            this.m.add(xu0Var3);
                                                        }
                                                        xu0Var2 = this.n;
                                                        xu0Var2.d = i5;
                                                    }
                                                    boolean z6 = (b3 & 16) == 16;
                                                    int i6 = (b3 >> 1) & 7;
                                                    xu0Var2.a.add(new wu0(z6 ? 8 : i6, xu0Var2.c.length(), (b3 & 1) == 1));
                                                    if (z6) {
                                                        this.n.e = A[i6];
                                                    }
                                                } else if (i3 == 23 && b3 >= 33 && b3 <= 35) {
                                                    this.n.f = b3 - 32;
                                                } else if (i4 == 20 && (b3 & 240) == 32) {
                                                    if (b3 == 32) {
                                                        m(2);
                                                    } else if (b3 != 41) {
                                                        switch (b3) {
                                                            case 37:
                                                                m(1);
                                                                this.r = (byte) 2;
                                                                this.n.h = (byte) 2;
                                                                break;
                                                            case 38:
                                                                m(1);
                                                                this.r = (byte) 3;
                                                                this.n.h = (byte) 3;
                                                                break;
                                                            case 39:
                                                                m(1);
                                                                this.r = (byte) 4;
                                                                this.n.h = (byte) 4;
                                                                break;
                                                            default:
                                                                byte b4 = this.q;
                                                                if (b4 != 0) {
                                                                    if (b3 == 33) {
                                                                        this.n.b();
                                                                        break;
                                                                    } else {
                                                                        switch (b3) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (b4 == 1 || b4 == 3) {
                                                                                    l();
                                                                                    break;
                                                                                }
                                                                            case 45:
                                                                                if (b4 == 1 && !this.n.e()) {
                                                                                    xu0 xu0Var4 = this.n;
                                                                                    ArrayList arrayList = xu0Var4.b;
                                                                                    arrayList.add(xu0Var4.d());
                                                                                    xu0Var4.c.setLength(0);
                                                                                    xu0Var4.a.clear();
                                                                                    int iMin = Math.min((int) xu0Var4.h, xu0Var4.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                l();
                                                                                break;
                                                                            case 47:
                                                                                this.o = k();
                                                                                l();
                                                                                break;
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        m(3);
                                                    }
                                                }
                                            }
                                        } else {
                                            xu0 xu0Var5 = this.n;
                                            int[] iArr = C;
                                            xu0Var5.a((char) iArr[(b2 & 127) - 32]);
                                            if ((b3 & 224) != 0) {
                                                this.n.a((char) iArr[(b3 & 127) - 32]);
                                            }
                                        }
                                        z2 = true;
                                    }
                                }
                            } else if (z3) {
                                l();
                                z2 = true;
                            }
                        } else if (this.t && this.u == b2 && this.v == b3) {
                            this.t = false;
                        } else {
                            this.t = true;
                            this.u = b2;
                            this.v = b3;
                            if (!z4) {
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.fv0, defpackage.qt1
    /* renamed from: i */
    public final ev0 d() {
        ev0 ev0Var;
        ev0 ev0VarD = super.d();
        if (ev0VarD != null) {
            return ev0VarD;
        }
        long j = this.l;
        if (j == -9223372036854775807L) {
            return null;
        }
        long j2 = this.y;
        if (j2 == -9223372036854775807L || this.e - j2 < j || (ev0Var = (ev0) this.b.pollFirst()) == null) {
            return null;
        }
        this.o = Collections.EMPTY_LIST;
        this.y = -9223372036854775807L;
        gv0 gv0VarG = g();
        long j3 = this.e;
        ev0Var.Z = j3;
        ev0Var.i0 = gv0VarG;
        ev0Var.j0 = j3;
        return ev0Var;
    }

    @Override // defpackage.fv0
    public final boolean j() {
        return this.o != this.p;
    }

    public final ArrayList k() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            kq1 kq1VarC = ((xu0) arrayList.get(i)).c(Integer.MIN_VALUE);
            arrayList2.add(kq1VarC);
            if (kq1VarC != null) {
                iMin = Math.min(iMin, kq1VarC.i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            kq1 kq1VarC2 = (kq1) arrayList2.get(i2);
            if (kq1VarC2 != null) {
                if (kq1VarC2.i != iMin) {
                    kq1VarC2 = ((xu0) arrayList.get(i2)).c(iMin);
                    kq1VarC2.getClass();
                }
                arrayList3.add(kq1VarC2);
            }
        }
        return arrayList3;
    }

    public final void l() {
        xu0 xu0Var = this.n;
        xu0Var.g = this.q;
        xu0Var.a.clear();
        xu0Var.b.clear();
        xu0Var.c.setLength(0);
        xu0Var.d = 15;
        xu0Var.e = 0;
        xu0Var.f = 0;
        ArrayList arrayList = this.m;
        arrayList.clear();
        arrayList.add(this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(int i) {
        byte b = this.q;
        if (b == i) {
            return;
        }
        this.q = i;
        if (i != 3) {
            l();
            if (b == 3 || i == 1 || i == 0) {
                this.o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((xu0) arrayList.get(i2)).g = i;
            i2++;
        }
    }

    @Override // defpackage.fv0, defpackage.qt1
    public final void a() {
    }
}
