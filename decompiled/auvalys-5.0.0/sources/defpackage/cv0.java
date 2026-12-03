package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cv0 extends fv0 {
    public final i86 h = new i86();
    public final bv0 i = new bv0();
    public int j = -1;
    public final int k;
    public final av0[] l;
    public av0 m;
    public List n;
    public List o;
    public bv0 p;
    public int q;

    public cv0(int i, List list) {
        this.k = i == -1 ? 1 : i;
        if (list != null) {
            byte[] bArr = a71.a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b = ((byte[]) list.get(0))[0];
            }
        }
        this.l = new av0[8];
        int i2 = 0;
        while (true) {
            av0[] av0VarArr = this.l;
            if (i2 >= 8) {
                this.m = av0VarArr[0];
                return;
            } else {
                av0VarArr[i2] = new av0();
                i2++;
            }
        }
    }

    @Override // defpackage.fv0, defpackage.qt1
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[0];
        m();
        this.p = null;
    }

    @Override // defpackage.fv0
    public final gv0 g() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new gv0(list);
    }

    @Override // defpackage.fv0
    public final void h(dv0 dv0Var) {
        bv0 bv0Var;
        ByteBuffer byteBuffer = dv0Var.i0;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        i86 i86Var = this.h;
        i86Var.L(iLimit, bArrArray);
        while (i86Var.a() >= 3) {
            int iA = i86Var.A();
            int i = iA & 3;
            boolean z = (iA & 4) == 4;
            byte bA = (byte) i86Var.A();
            byte bA2 = (byte) i86Var.A();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        k();
                        int i2 = (bA & 192) >> 6;
                        int i3 = this.j;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            m();
                            r55.p0("Cea708Decoder", "Sequence number discontinuity. previous=" + this.j + " current=" + i2);
                        }
                        this.j = i2;
                        int i4 = bA & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        bv0Var = new bv0(i2, i4);
                        this.p = bv0Var;
                        byte[] bArr = bv0Var.b;
                        bv0Var.e = 1;
                        bArr[0] = bA2;
                    } else {
                        w02.A(i == 2);
                        bv0Var = this.p;
                        if (bv0Var == null) {
                            r55.M("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bv0Var.b;
                            int i5 = bv0Var.e;
                            int i6 = i5 + 1;
                            bv0Var.e = i6;
                            bArr2[i5] = bA;
                            bv0Var.e = i5 + 2;
                            bArr2[i6] = bA2;
                        }
                    }
                    if (bv0Var.e == (bv0Var.d * 2) - 1) {
                        k();
                    }
                }
            }
        }
    }

    @Override // defpackage.fv0
    public final boolean j() {
        return this.n != this.o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void k() {
        char c;
        int i;
        boolean z;
        bv0 bv0Var = this.p;
        if (bv0Var == null) {
            return;
        }
        int i2 = 2;
        if (bv0Var.e != (bv0Var.d * 2) - 1) {
            r55.J("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.p.d * 2) - 1) + ", but current index is " + this.p.e + " (sequence number " + this.p.c + ");");
        }
        bv0 bv0Var2 = this.p;
        byte[] bArr = bv0Var2.b;
        int i3 = bv0Var2.e;
        bv0 bv0Var3 = this.i;
        bv0Var3.k(i3, bArr);
        boolean z2 = false;
        while (true) {
            if (bv0Var3.b() > 0) {
                int i4 = 3;
                int iG = bv0Var3.g(3);
                int iG2 = bv0Var3.g(5);
                if (iG == 7) {
                    bv0Var3.o(i2);
                    iG = bv0Var3.g(6);
                    if (iG < 7) {
                        wl1.z("Invalid extended service number: ", iG, "Cea708Decoder");
                    }
                }
                if (iG2 == 0) {
                    if (iG != 0) {
                        r55.p0("Cea708Decoder", "serviceNumber is non-zero (" + iG + ") when blockSize is 0");
                    }
                } else if (iG != this.k) {
                    bv0Var3.p(iG2);
                } else {
                    int iE = (iG2 * 8) + bv0Var3.e();
                    while (bv0Var3.e() < iE) {
                        int iG3 = bv0Var3.g(8);
                        if (iG3 != 16) {
                            if (iG3 <= 31) {
                                if (iG3 != 0) {
                                    if (iG3 == i4) {
                                        this.n = l();
                                    } else if (iG3 != 8) {
                                        switch (iG3) {
                                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                                m();
                                                break;
                                            case 13:
                                                this.m.a('\n');
                                                break;
                                            case 14:
                                                break;
                                            default:
                                                if (iG3 < 17 || iG3 > 23) {
                                                    if (iG3 < 24 || iG3 > 31) {
                                                        wl1.z("Invalid C0 command: ", iG3, "Cea708Decoder");
                                                        break;
                                                    } else {
                                                        r55.p0("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + iG3);
                                                        bv0Var3.o(16);
                                                        break;
                                                    }
                                                } else {
                                                    r55.p0("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + iG3);
                                                    bv0Var3.o(8);
                                                    break;
                                                }
                                        }
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder = this.m.b;
                                        int length = spannableStringBuilder.length();
                                        if (length > 0) {
                                            spannableStringBuilder.delete(length - 1, length);
                                        }
                                    }
                                }
                                i = i2;
                            } else if (iG3 <= 127) {
                                av0 av0Var = this.m;
                                if (iG3 == 127) {
                                    av0Var.a((char) 9835);
                                } else {
                                    av0Var.a((char) (iG3 & 255));
                                }
                                i = i2;
                                z2 = true;
                            } else {
                                if (iG3 <= 159) {
                                    av0[] av0VarArr = this.l;
                                    switch (iG3) {
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                            z = true;
                                            int i5 = iG3 - 128;
                                            if (this.q != i5) {
                                                this.q = i5;
                                                this.m = av0VarArr[i5];
                                                break;
                                            }
                                            break;
                                        case 136:
                                            z = true;
                                            for (int i6 = 1; i6 <= 8; i6++) {
                                                if (bv0Var3.f()) {
                                                    av0 av0Var2 = av0VarArr[8 - i6];
                                                    av0Var2.a.clear();
                                                    av0Var2.b.clear();
                                                    av0Var2.o = -1;
                                                    av0Var2.p = -1;
                                                    av0Var2.q = -1;
                                                    av0Var2.s = -1;
                                                    av0Var2.u = 0;
                                                }
                                            }
                                            break;
                                        case 137:
                                            for (int i7 = 1; i7 <= 8; i7++) {
                                                if (bv0Var3.f()) {
                                                    av0VarArr[8 - i7].d = true;
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 138:
                                            for (int i8 = 1; i8 <= 8; i8++) {
                                                if (bv0Var3.f()) {
                                                    av0VarArr[8 - i8].d = false;
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 139:
                                            for (int i9 = 1; i9 <= 8; i9++) {
                                                if (bv0Var3.f()) {
                                                    av0VarArr[8 - i9].d = !r1.d;
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 140:
                                            for (int i10 = 1; i10 <= 8; i10++) {
                                                if (bv0Var3.f()) {
                                                    av0VarArr[8 - i10].d();
                                                }
                                            }
                                            z = true;
                                            break;
                                        case 141:
                                            bv0Var3.o(8);
                                            z = true;
                                            break;
                                        case 142:
                                            z = true;
                                            break;
                                        case 143:
                                            m();
                                            z = true;
                                            break;
                                        case 144:
                                            int i11 = i2;
                                            if (!this.m.c) {
                                                bv0Var3.o(16);
                                                z = true;
                                                i4 = 3;
                                                break;
                                            } else {
                                                bv0Var3.g(4);
                                                bv0Var3.g(i11);
                                                bv0Var3.g(i11);
                                                boolean zF = bv0Var3.f();
                                                boolean zF2 = bv0Var3.f();
                                                i4 = 3;
                                                bv0Var3.g(3);
                                                bv0Var3.g(3);
                                                this.m.e(zF, zF2);
                                                z = true;
                                            }
                                        case 145:
                                            if (this.m.c) {
                                                int iC = av0.c(bv0Var3.g(2), bv0Var3.g(2), bv0Var3.g(2), bv0Var3.g(2));
                                                int iC2 = av0.c(bv0Var3.g(2), bv0Var3.g(2), bv0Var3.g(2), bv0Var3.g(2));
                                                bv0Var3.o(2);
                                                av0.c(bv0Var3.g(2), bv0Var3.g(2), bv0Var3.g(2), 0);
                                                this.m.f(iC, iC2);
                                            } else {
                                                bv0Var3.o(24);
                                            }
                                            z = true;
                                            i4 = 3;
                                            break;
                                        case 146:
                                            if (this.m.c) {
                                                bv0Var3.o(4);
                                                int iG4 = bv0Var3.g(4);
                                                bv0Var3.o(2);
                                                bv0Var3.g(6);
                                                av0 av0Var3 = this.m;
                                                if (av0Var3.u != iG4) {
                                                    av0Var3.a('\n');
                                                }
                                                av0Var3.u = iG4;
                                            } else {
                                                bv0Var3.o(16);
                                            }
                                            z = true;
                                            i4 = 3;
                                            break;
                                        case 147:
                                        case 148:
                                        case 149:
                                        case 150:
                                        default:
                                            wl1.z("Invalid C1 command: ", iG3, "Cea708Decoder");
                                            z = true;
                                            break;
                                        case 151:
                                            if (this.m.c) {
                                                int iC3 = av0.c(bv0Var3.g(2), bv0Var3.g(2), bv0Var3.g(2), bv0Var3.g(2));
                                                bv0Var3.g(2);
                                                av0.c(bv0Var3.g(2), bv0Var3.g(2), bv0Var3.g(2), 0);
                                                bv0Var3.f();
                                                bv0Var3.f();
                                                bv0Var3.g(2);
                                                bv0Var3.g(2);
                                                int iG5 = bv0Var3.g(2);
                                                bv0Var3.o(8);
                                                av0 av0Var4 = this.m;
                                                av0Var4.n = iC3;
                                                av0Var4.k = iG5;
                                            } else {
                                                bv0Var3.o(32);
                                            }
                                            z = true;
                                            i4 = 3;
                                            break;
                                        case 152:
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                        case 159:
                                            int i12 = iG3 - 152;
                                            av0 av0Var5 = av0VarArr[i12];
                                            bv0Var3.o(i2);
                                            boolean zF3 = bv0Var3.f();
                                            bv0Var3.o(i2);
                                            int iG6 = bv0Var3.g(i4);
                                            boolean zF4 = bv0Var3.f();
                                            int iG7 = bv0Var3.g(7);
                                            int iG8 = bv0Var3.g(8);
                                            int iG9 = bv0Var3.g(4);
                                            int iG10 = bv0Var3.g(4);
                                            bv0Var3.o(i2);
                                            bv0Var3.o(6);
                                            bv0Var3.o(i2);
                                            int iG11 = bv0Var3.g(3);
                                            int iG12 = bv0Var3.g(3);
                                            ArrayList arrayList = av0Var5.a;
                                            av0Var5.c = true;
                                            av0Var5.d = zF3;
                                            av0Var5.e = iG6;
                                            av0Var5.f = zF4;
                                            av0Var5.g = iG7;
                                            av0Var5.h = iG8;
                                            av0Var5.i = iG9;
                                            int i13 = iG10 + 1;
                                            if (av0Var5.j != i13) {
                                                av0Var5.j = i13;
                                                while (true) {
                                                    if (arrayList.size() >= av0Var5.j || arrayList.size() >= 15) {
                                                        arrayList.remove(0);
                                                    }
                                                }
                                            }
                                            if (iG11 != 0 && av0Var5.l != iG11) {
                                                av0Var5.l = iG11;
                                                int i14 = iG11 - 1;
                                                int i15 = av0.B[i14];
                                                boolean z3 = av0.A[i14];
                                                int i16 = av0.y[i14];
                                                int i17 = av0.z[i14];
                                                int i18 = av0.x[i14];
                                                av0Var5.n = i15;
                                                av0Var5.k = i18;
                                            }
                                            if (iG12 != 0 && av0Var5.m != iG12) {
                                                av0Var5.m = iG12;
                                                int i19 = iG12 - 1;
                                                int i20 = av0.D[i19];
                                                int i21 = av0.C[i19];
                                                av0Var5.e(false, false);
                                                av0Var5.f(av0.v, av0.E[i19]);
                                            }
                                            if (this.q != i12) {
                                                this.q = i12;
                                                this.m = av0VarArr[i12];
                                            }
                                            z = true;
                                            i4 = 3;
                                            break;
                                    }
                                } else {
                                    z = true;
                                    if (iG3 <= 255) {
                                        this.m.a((char) (iG3 & 255));
                                    } else {
                                        wl1.z("Invalid base command: ", iG3, "Cea708Decoder");
                                        i = 2;
                                        c = 7;
                                    }
                                }
                                z2 = z;
                                i = 2;
                                c = 7;
                            }
                            c = 7;
                        } else {
                            int iG13 = bv0Var3.g(8);
                            if (iG13 <= 31) {
                                c = 7;
                                if (iG13 > 7) {
                                    if (iG13 <= 15) {
                                        bv0Var3.o(8);
                                    } else if (iG13 <= 23) {
                                        bv0Var3.o(16);
                                    } else if (iG13 <= 31) {
                                        bv0Var3.o(24);
                                    }
                                }
                            } else {
                                c = 7;
                                if (iG13 <= 127) {
                                    if (iG13 == 32) {
                                        this.m.a(' ');
                                    } else if (iG13 == 33) {
                                        this.m.a((char) 160);
                                    } else if (iG13 == 37) {
                                        this.m.a((char) 8230);
                                    } else if (iG13 == 42) {
                                        this.m.a((char) 352);
                                    } else if (iG13 == 44) {
                                        this.m.a((char) 338);
                                    } else if (iG13 == 63) {
                                        this.m.a((char) 376);
                                    } else if (iG13 == 57) {
                                        this.m.a((char) 8482);
                                    } else if (iG13 == 58) {
                                        this.m.a((char) 353);
                                    } else if (iG13 == 60) {
                                        this.m.a((char) 339);
                                    } else if (iG13 != 61) {
                                        switch (iG13) {
                                            case 48:
                                                this.m.a((char) 9608);
                                                break;
                                            case 49:
                                                this.m.a((char) 8216);
                                                break;
                                            case 50:
                                                this.m.a((char) 8217);
                                                break;
                                            case 51:
                                                this.m.a((char) 8220);
                                                break;
                                            case 52:
                                                this.m.a((char) 8221);
                                                break;
                                            case 53:
                                                this.m.a((char) 8226);
                                                break;
                                            default:
                                                switch (iG13) {
                                                    case 118:
                                                        this.m.a((char) 8539);
                                                        break;
                                                    case 119:
                                                        this.m.a((char) 8540);
                                                        break;
                                                    case 120:
                                                        this.m.a((char) 8541);
                                                        break;
                                                    case 121:
                                                        this.m.a((char) 8542);
                                                        break;
                                                    case 122:
                                                        this.m.a((char) 9474);
                                                        break;
                                                    case 123:
                                                        this.m.a((char) 9488);
                                                        break;
                                                    case 124:
                                                        this.m.a((char) 9492);
                                                        break;
                                                    case 125:
                                                        this.m.a((char) 9472);
                                                        break;
                                                    case 126:
                                                        this.m.a((char) 9496);
                                                        break;
                                                    case 127:
                                                        this.m.a((char) 9484);
                                                        break;
                                                    default:
                                                        wl1.z("Invalid G2 character: ", iG13, "Cea708Decoder");
                                                        break;
                                                }
                                        }
                                    } else {
                                        this.m.a((char) 8480);
                                    }
                                    i = 2;
                                    z2 = true;
                                } else if (iG13 > 159) {
                                    i = 2;
                                    if (iG13 <= 255) {
                                        if (iG13 == 160) {
                                            this.m.a((char) 13252);
                                        } else {
                                            wl1.z("Invalid G3 character: ", iG13, "Cea708Decoder");
                                            this.m.a('_');
                                        }
                                        z2 = true;
                                    } else {
                                        wl1.z("Invalid extended command: ", iG13, "Cea708Decoder");
                                    }
                                } else if (iG13 <= 135) {
                                    bv0Var3.o(32);
                                } else if (iG13 <= 143) {
                                    bv0Var3.o(40);
                                } else if (iG13 <= 159) {
                                    i = 2;
                                    bv0Var3.o(2);
                                    bv0Var3.o(bv0Var3.g(6) * 8);
                                }
                            }
                            i = 2;
                        }
                        i2 = i;
                    }
                }
            }
        }
        if (z2) {
            this.n = l();
        }
        this.p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List l() {
        zu0 zu0Var;
        Layout.Alignment alignment;
        boolean z;
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < 8; i4++) {
            av0[] av0VarArr = this.l;
            av0 av0Var = av0VarArr[i4];
            if (av0Var.c && (!av0Var.a.isEmpty() || av0Var.b.length() != 0)) {
                av0 av0Var2 = av0VarArr[i4];
                if (av0Var2.d) {
                    ArrayList arrayList2 = av0Var2.a;
                    if (!av0Var2.c || (arrayList2.isEmpty() && av0Var2.b.length() == 0)) {
                        zu0Var = null;
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i5));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) av0Var2.b());
                        int i6 = av0Var2.k;
                        if (i6 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            Layout.Alignment alignment2 = alignment;
                            z = av0Var2.f;
                            int i7 = av0Var2.h;
                            int i8 = av0Var2.g;
                            if (z) {
                                f = i7 / 209.0f;
                                f2 = i8 / 74.0f;
                            } else {
                                f = i7 / 99.0f;
                                f2 = i8 / 99.0f;
                            }
                            float f3 = (f * 0.9f) + 0.05f;
                            float f4 = (f2 * 0.9f) + 0.05f;
                            int i9 = av0Var2.i;
                            i = i9 / 3;
                            if (i != 0) {
                                i2 = i9;
                                i3 = 0;
                            } else if (i == 1) {
                                i2 = i9;
                                i3 = 1;
                            } else {
                                i2 = i9;
                                i3 = 2;
                            }
                            int i10 = i2 % 3;
                            int i11 = i10 != 0 ? 0 : i10 == 1 ? 1 : 2;
                            int i12 = av0Var2.n;
                            zu0Var = new zu0(spannableStringBuilder, alignment2, f4, i3, f3, i11, i12 == av0.w, i12, av0Var2.e);
                        } else {
                            if (i6 == 1) {
                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            } else if (i6 != 2) {
                                if (i6 != 3) {
                                    throw new IllegalArgumentException("Unexpected justification value: " + av0Var2.k);
                                }
                                alignment = Layout.Alignment.ALIGN_NORMAL;
                            } else {
                                alignment = Layout.Alignment.ALIGN_CENTER;
                            }
                            Layout.Alignment alignment22 = alignment;
                            z = av0Var2.f;
                            int i72 = av0Var2.h;
                            int i82 = av0Var2.g;
                            if (z) {
                            }
                            float f32 = (f * 0.9f) + 0.05f;
                            float f42 = (f2 * 0.9f) + 0.05f;
                            int i92 = av0Var2.i;
                            i = i92 / 3;
                            if (i != 0) {
                            }
                            int i102 = i2 % 3;
                            if (i102 != 0) {
                            }
                            int i122 = av0Var2.n;
                            zu0Var = new zu0(spannableStringBuilder, alignment22, f42, i3, f32, i11, i122 == av0.w, i122, av0Var2.e);
                        }
                    }
                    if (zu0Var != null) {
                        arrayList.add(zu0Var);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, zu0.c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            arrayList3.add(((zu0) arrayList.get(i13)).a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void m() {
        for (int i = 0; i < 8; i++) {
            this.l[i].d();
        }
    }
}
