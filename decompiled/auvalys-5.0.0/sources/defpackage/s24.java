package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s24 implements dn2 {
    public fn2 b;
    public byte c;
    public int d;
    public int e;
    public vm5 g;
    public en2 h;
    public uy0 i;
    public yn5 j;
    public final i86 a = new i86(2);
    public long f = -1;

    @Override // defpackage.dn2
    public final void a() {
        yn5 yn5Var = this.j;
        if (yn5Var != null) {
            yn5Var.getClass();
        }
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) throws EOFException, InterruptedIOException {
        String strV;
        aw1 aw1Var = (aw1) en2Var;
        i86 i86Var = this.a;
        i86Var.K(2);
        aw1Var.l(i86Var.a, 0, 2, false);
        if (i86Var.H() == 65496) {
            while (true) {
                i86Var.K(2);
                aw1Var.l(i86Var.a, 0, 2, false);
                int iH = i86Var.H();
                this.d = iH;
                if (iH == 65498) {
                    break;
                }
                i86Var.K(2);
                aw1Var.z(i86Var.a, 0, 2);
                int iH2 = i86Var.H() - 2;
                if (iH2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    aw1Var.a(iH2, false);
                } else {
                    i86Var.K(iH2);
                    aw1Var.l(i86Var.a, 0, iH2, false);
                    if (Objects.equals(i86Var.v(), "http://ns.adobe.com/xap/1.0/") && (strV = i86Var.v()) != null) {
                        String[] strArr = st3.s;
                        for (int i = 0; i < 4; i++) {
                            if (strV.contains(strArr[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0189  */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        String strV;
        uy0 uy0VarB;
        jd7 jd7Var;
        int i;
        vm5 vm5Var;
        long j;
        long j2;
        byte b = this.c;
        long j3 = -1;
        i86 i86Var = this.a;
        if (b == 0) {
            i86Var.K(2);
            en2Var.readFully(i86Var.a, 0, 2);
            int iH = i86Var.H();
            this.d = iH;
            if (iH == 65498) {
                if (this.f != -1) {
                    this.c = (byte) 4;
                    return 0;
                }
                g();
                return 0;
            }
            if ((iH < 65488 || iH > 65497) && iH != 65281) {
                this.c = (byte) 1;
            }
            return 0;
        }
        if (b == 1) {
            i86Var.K(2);
            en2Var.z(i86Var.a, 0, 2);
            this.e = i86Var.H() - 2;
            en2Var.w(2);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    w57.m();
                    return 0;
                }
                if (this.i == null || en2Var != this.h) {
                    this.h = en2Var;
                    this.i = new uy0(en2Var, this.f);
                }
                yn5 yn5Var = this.j;
                yn5Var.getClass();
                int iC = yn5Var.c(this.i, nkVar);
                if (iC == 1) {
                    nkVar.a += this.f;
                }
                return iC;
            }
            long position = en2Var.getPosition();
            long j4 = this.f;
            if (position != j4) {
                nkVar.a = j4;
                return 1;
            }
            if (!en2Var.l(i86Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            en2Var.v();
            if (this.j == null) {
                this.j = new yn5(hr8.J, 8);
            }
            uy0 uy0Var = new uy0(en2Var, this.f);
            this.i = uy0Var;
            if (!this.j.b(uy0Var)) {
                g();
                return 0;
            }
            yn5 yn5Var2 = this.j;
            long j5 = this.f;
            fn2 fn2Var = this.b;
            fn2Var.getClass();
            yn5Var2.f(new uy0(j5, fn2Var));
            vm5 vm5Var2 = this.g;
            vm5Var2.getClass();
            fn2 fn2Var2 = this.b;
            fn2Var2.getClass();
            vc9 vc9VarE = fn2Var2.E(1024, 4);
            ix2 ix2Var = new ix2();
            ix2Var.m = tj5.k("image/jpeg");
            ix2Var.k = new li5(vm5Var2);
            fo0.v(ix2Var, vc9VarE);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            i86 i86Var2 = new i86(this.e);
            en2Var.readFully(i86Var2.a, 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(i86Var2.v()) && (strV = i86Var2.v()) != null) {
                long jF = en2Var.f();
                if (jF == -1) {
                    vm5Var = null;
                    this.g = vm5Var;
                    if (vm5Var != null) {
                        this.f = vm5Var.d;
                    }
                } else {
                    try {
                        uy0VarB = st3.B(strV);
                    } catch (NumberFormatException | m86 | XmlPullParserException unused) {
                        r55.p0("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        uy0VarB = null;
                    }
                    if (uy0VarB != null && (i = (jd7Var = (jd7) uy0VarB.Y).h0) >= 2) {
                        int i2 = i - 1;
                        long j6 = -1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        while (i2 >= 0) {
                            um5 um5Var = (um5) jd7Var.get(i2);
                            String str = um5Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            if (i2 == 0) {
                                j = j3;
                                jF -= um5Var.c;
                                j2 = 0;
                            } else {
                                j = j3;
                                j2 = jF - um5Var.b;
                            }
                            long j10 = jF;
                            jF = j2;
                            if (z && jF != j10) {
                                j9 = j10 - jF;
                                j8 = jF;
                            }
                            if (i2 == 0) {
                                j7 = j10;
                                j6 = jF;
                            }
                            i2--;
                            j3 = j;
                        }
                        long j11 = j3;
                        if (j8 != j11 && j9 != j11 && j6 != j11 && j7 != j11) {
                            vm5Var = new vm5(j6, j7, uy0VarB.X, j8, j9);
                        }
                        this.g = vm5Var;
                        if (vm5Var != null) {
                        }
                    }
                }
            }
        } else {
            en2Var.w(this.e);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            yn5 yn5Var = this.j;
            yn5Var.getClass();
            yn5Var.d(j, j2);
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.b = fn2Var;
    }

    public final void g() {
        fn2 fn2Var = this.b;
        fn2Var.getClass();
        fn2Var.r();
        this.b.H(new h70(-9223372036854775807L));
        this.c = (byte) 6;
    }
}
