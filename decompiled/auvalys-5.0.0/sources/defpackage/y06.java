package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.text.format.DateFormat;
import android.view.TextureView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class y06 {
    public static final int[] A;
    public static hl3 B = null;
    public static final ce1 a = new ce1(759698998, false, new je1(23));
    public static final ce1 b;
    public static final ce1 c;
    public static final ce1 d;
    public static final ce1 e;
    public static final ce1 f;
    public static final ce1 g;
    public static final ce1 h;
    public static final ce1 i;
    public static final ce1 j;
    public static final ce1 k;
    public static final double[][] l;
    public static final double[][] m;
    public static final double[] n;
    public static final double[] o;
    public static final tg p;
    public static final w65 q;
    public static final float r = 30.0f;
    public static final int[] s;
    public static final int[] t;
    public static final short[] u;
    public static final vw7 v;
    public static final vw7 w;
    public static final vw7 x;
    public static final int[] y;
    public static final int[] z;

    static {
        new ce1(486633673, false, new je1((byte) 24));
        b = new ce1(1744527227, false, new ie1((byte) 26));
        c = new ce1(-1501498619, false, new ie1((byte) 27));
        d = new ce1(-1800394564, false, new ie1((byte) 28));
        e = new ce1(689069437, false, new ie1((byte) 29));
        f = new ce1(-1678711094, false, new le1((byte) 8));
        g = new ce1(-1936048127, false, new le1((byte) 9));
        h = new ce1(-1476392236, false, new le1((byte) 10));
        i = new ce1(-1784514343, false, new le1((byte) 11));
        byte b2 = 12;
        j = new ce1(697070698, false, new le1(b2));
        k = new ce1(1023770011, false, new ne1((byte) 1));
        l = new double[][]{new double[]{0.001200833568784504d, 0.002389694492170889d, 2.795742885861124E-4d}, new double[]{5.891086651375999E-4d, 0.0029785502573438758d, 3.270666104008398E-4d}, new double[]{1.0146692491640572E-4d, 5.364214359186694E-4d, 0.0032979401770712076d}};
        m = new double[][]{new double[]{1373.2198709594231d, -1100.4251190754821d, -7.278681089101213d}, new double[]{-271.815969077903d, 559.6580465940733d, -32.46047482791194d}, new double[]{1.9622899599665666d, -57.173814538844006d, 308.7233197812385d}};
        n = new double[]{0.2126d, 0.7152d, 0.0722d};
        o = new double[]{0.015176349177441876d, 0.045529047532325624d, 0.07588174588720938d, 0.10623444424209313d, 0.13658714259697685d, 0.16693984095186062d, 0.19729253930674434d, 0.2276452376616281d, 0.2579979360165119d, 0.28835063437139563d, 0.3188300904430532d, 0.350925934958123d, 0.3848314933096426d, 0.42057480301049466d, 0.458183274052838d, 0.4976837250274023d, 0.5391024159806381d, 0.5824650784040898d, 0.6277969426914107d, 0.6751227633498623d, 0.7244668422128921d, 0.775853049866786d, 0.829304845476233d, 0.8848452951698498d, 0.942497089126609d, 1.0022825574869039d, 1.0642236851973577d, 1.1283421258858297d, 1.1946592148522128d, 1.2631959812511864d, 1.3339731595349034d, 1.407011200216447d, 1.4823302800086415d, 1.5599503113873272d, 1.6398909516233677d, 1.7221716113234105d, 1.8068114625156377d, 1.8938294463134073d, 1.9832442801866852d, 2.075074464868551d, 2.1693382909216234d, 2.2660538449872063d, 2.36523901573795d, 2.4669114995532007d, 2.5710888059345764d, 2.6777882626779785d, 2.7870270208169257d, 2.898822059350997d, 3.0131901897720907d, 3.1301480604002863d, 3.2497121605402226d, 3.3718988244681087d, 3.4967242352587946d, 3.624204428461639d, 3.754355295633311d, 3.887192587735158d, 4.022731918402185d, 4.160988767090289d, 4.301978482107941d, 4.445716283538092d, 4.592217266055746d, 4.741496401646282d, 4.893568542229298d, 5.048448422192488d, 5.20615066083972d, 5.3666897647573375d, 5.5300801301023865d, 5.696336044816294d, 5.865471690767354d, 6.037501145825082d, 6.212438385869475d, 6.390297286737924d, 6.571091626112461d, 6.7548350853498045d, 6.941541251256611d, 7.131223617812143d, 7.323895587840543d, 7.5195704746346665d, 7.7182615035334345d, 7.919981813454504d, 8.124744458384042d, 8.332562408825165d, 8.543448553206703d, 8.757415699253682d, 8.974476575321063d, 9.194643831691977d, 9.417930041841839d, 9.644347703669503d, 9.873909240696694d, 10.106627003236781d, 10.342513269534024d, 10.58158024687427d, 10.8238400726681d, 11.069304815507364d, 11.317986476196008d, 11.569896988756009d, 11.825048221409341d, 12.083451977536606d, 12.345119996613247d, 12.610063955123938d, 12.878295467455942d, 13.149826086772048d, 13.42466730586372d, 13.702830557985108d, 13.984327217668513d, 14.269168601521828d, 14.55736596900856d, 14.848930523210871d, 15.143873411576273d, 15.44220572664832d, 15.743938506781891d, 16.04908273684337d, 16.35764934889634d, 16.66964922287304d, 16.985093187232053d, 17.30399201960269d, 17.62635644741625d, 17.95219714852476d, 18.281524751807332d, 18.614349837764564d, 18.95068293910138d, 19.290534541298456d, 19.633915083172692d, 19.98083495742689d, 20.331304511189067d, 20.685334046541502d, 21.042933821039977d, 21.404114048223256d, 21.76888489811322d, 22.137256497705877d, 22.50923893145328d, 22.884842241736916d, 23.264076429332462d, 23.6469514538663d, 24.033477234264016d, 24.42366364919083d, 24.817520537484558d, 25.21505769858089d, 25.61628489293138d, 26.021211842414342d, 26.429848230738664d, 26.842203703840827d, 27.258287870275353d, 27.678110301598522d, 28.10168053274597d, 28.529008062403893d, 28.96010235337422d, 29.39497283293396d, 29.83362889318845d, 30.276079891419332d, 30.722335150426627d, 31.172403958865512d, 31.62629557157785d, 32.08401920991837d, 32.54558406207592d, 33.010999283389665d, 33.4802739966603d, 33.953417292456834d, 34.430438229418264d, 34.911345834551085d, 35.39614910352207d, 35.88485700094671d, 36.37747846067349d, 36.87402238606382d, 37.37449765026789d, 37.87891309649659d, 38.38727753828926d, 38.89959975977785d, 39.41588851594697d, 39.93615253289054d, 40.460400508064545d, 40.98864111053629d, 41.520882981230194d, 42.05713473317016d, 42.597404951718396d, 43.141702194811224d, 43.6900349931913d, 44.24241185063697d, 44.798841244188324d, 45.35933162437017d, 45.92389141541209d, 46.49252901546552d, 47.065252796817916d, 47.64207110610409d, 48.22299226451468d, 48.808024568002054d, 49.3971762874833d, 49.9904556690408d, 50.587870934119984d, 51.189430279724725d, 51.79514187861014d, 52.40501387947288d, 53.0190544071392d, 53.637271562750364d, 54.259673423945976d, 54.88626804504493d, 55.517063457223934d, 56.15206766869424d, 56.79128866487574d, 57.43473440856916d, 58.08241284012621d, 58.734331877617365d, 59.39049941699807d, 60.05092333227251d, 60.715611475655585d, 61.38457167773311d, 62.057811747619894d, 62.7353394731159d, 63.417162620860914d, 64.10328893648692d, 64.79372614476921d, 65.48848194977529d, 66.18756403501224d, 66.89098006357258d, 67.59873767827808d, 68.31084450182222d, 69.02730813691093d, 69.74813616640164d, 70.47333615344107d, 71.20291564160104d, 71.93688215501312d, 72.67524319850172d, 73.41800625771542d, 74.16517879925733d, 74.9167682708136d, 75.67278210128072d, 76.43322770089146d, 77.1981124613393d, 77.96744375590167d, 78.74122893956174d, 79.51947534912904d, 80.30219030335869d, 81.08938110306934d, 81.88105503125999d, 82.67721935322541d, 83.4778813166706d, 84.28304815182372d, 85.09272707154808d, 85.90692527145302d, 86.72564993000343d, 87.54890820862819d, 88.3767072518277d, 89.2090541872801d, 90.04595612594655d, 90.88742016217518d, 91.73345337380438d, 92.58406282226491d, 93.43925555268066d, 94.29903859396902d, 95.16341895893969d, 96.03240364439274d, 96.9059996312159d, 97.78421388448044d, 98.6670533535366d, 99.55452497210776d};
        p = new tg((byte) 14);
        q = new w65((byte) 0);
        s = new int[]{29440, 26112, 21248, 16384};
        t = new int[]{30147, 22282, 12124, 6554};
        u = new short[]{2, 1, 0};
        v = new vw7("TestTagsAsResourceId", false, new hs7((byte) 20));
        w = new vw7("AccessibilityClassName", true, new hs7(b2));
        x = new vw7("CredentialRequest", false, new hs7((byte) 21));
        y = new int[]{0, 1, 3, 7, 14, 30, 50, 100, 365, 1000};
        z = new int[]{-7630695, -15253, -24006, -34273, -43992, -1034436, -11884289, -4879105, -11170, -1444097};
        A = new int[]{15, 10, 5};
    }

    public static double A(double d2) {
        double dPow = Math.pow(Math.abs(d2), 0.42d);
        return (((d2 < 0.0d ? -1 : d2 == 0.0d ? 0 : 1) * 400.0d) * dPow) / (dPow + 27.13d);
    }

    public static final float[] B(float[] fArr, float[] fArr2, float[] fArr3) {
        a0(fArr, fArr2);
        a0(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrT = T(fArr);
        float f2 = fArr4[0];
        float f3 = fArr[0] * f2;
        float f4 = fArr4[1];
        float f5 = fArr[1] * f4;
        float f6 = fArr4[2];
        return Z(fArrT, new float[]{f3, f5, fArr[2] * f6, fArr[3] * f2, fArr[4] * f4, fArr[5] * f6, f2 * fArr[6], f4 * fArr[7], f6 * fArr[8]});
    }

    public static final boolean C(yx9 yx9Var, yx9 yx9Var2) {
        if (yx9Var == yx9Var2) {
            return true;
        }
        return Math.abs(yx9Var.a - yx9Var2.a) < 0.001f && Math.abs(yx9Var.b - yx9Var2.b) < 0.001f;
    }

    public static final long D(int i2, int i3, e68 e68Var, zo7 zo7Var, e68 e68Var2) {
        int i4;
        int i5;
        if (!tt3.o0(e68Var, e68.c)) {
            i2 = j0(e68Var.a, zo7Var);
            i3 = j0(e68Var.b, zo7Var);
        }
        v22 v22Var = e68Var2.a;
        v22 v22Var2 = e68Var2.b;
        if ((v22Var instanceof t22) && i2 != Integer.MIN_VALUE && i2 != Integer.MAX_VALUE && i2 > (i5 = ((t22) v22Var).a)) {
            i2 = i5;
        }
        if ((v22Var2 instanceof t22) && i3 != Integer.MIN_VALUE && i3 != Integer.MAX_VALUE && i3 > (i4 = ((t22) v22Var2).a)) {
            i3 = i4;
        }
        return (i3 & 4294967295L) | (i2 << 32);
    }

    public static final double E(int i2, int i3, int i4, int i5, zo7 zo7Var, e68 e68Var) {
        double dMax;
        double d2 = i2;
        double d3 = i4 / d2;
        double d4 = i3;
        double d5 = i5 / d4;
        int iOrdinal = zo7Var.ordinal();
        if (iOrdinal == 0) {
            dMax = Math.max(d3, d5);
        } else {
            if (iOrdinal != 1) {
                k91.d();
                return 0.0d;
            }
            dMax = Math.min(d3, d5);
        }
        if (e68Var.a instanceof t22) {
            double d6 = ((t22) r9).a / d2;
            if (dMax > d6) {
                dMax = d6;
            }
        }
        if (e68Var.b instanceof t22) {
            double d7 = ((t22) r9).a / d4;
            if (dMax > d7) {
                return d7;
            }
        }
        return dMax;
    }

    public static xo0 F(String str) {
        str.getClass();
        return new xo0(r55.b0(new wo0(str, null)), null);
    }

    public static final ei1 G(h91 h91Var, h91 h91Var2) {
        return h91Var == h91Var2 ? new ci1(h91Var, h91Var, 1) : (rr5.I(h91Var.b, 12884901888L) && rr5.I(h91Var2.b, 12884901888L)) ? new di1((di7) h91Var, (di7) h91Var2) : new ei1(h91Var, h91Var2, 0);
    }

    public static String H(int i2, String str) {
        int i3;
        str.getClass();
        int i4 = 0;
        int i5 = 0;
        while (i4 < str.length()) {
            char cCharAt = str.charAt(i4);
            int i6 = 1;
            boolean z2 = Character.isHighSurrogate(cCharAt) && (i3 = i4 + 1) < str.length() && Character.isLowSurrogate(str.charAt(i3));
            i5 += cCharAt < 128 ? 1 : cCharAt < 2048 ? 2 : z2 ? 4 : 3;
            if (i5 > i2) {
                break;
            }
            if (z2) {
                i6 = 2;
            }
            i4 += i6;
        }
        return str.substring(0, i4);
    }

    public static String I(int i2, String str) {
        int i3;
        str.getClass();
        if (m0(str) <= i2) {
            return str;
        }
        List listR0 = rp8.r0(str, new char[]{'\n'});
        int iM0 = i2 - m0("\n\t... [cut] ...\n");
        if (iM0 <= 0) {
            return H(i2, str);
        }
        int i4 = (iM0 * 2) / 3;
        int i5 = iM0 - i4;
        int i6 = 0;
        int iM02 = 0;
        while (i6 < listR0.size() && (iM02 = iM02 + m0((String) listR0.get(i6)) + 1) <= i4) {
            i6++;
        }
        int size = listR0.size();
        int iM03 = 0;
        while (size > i6) {
            iM03 += m0((String) listR0.get(size - 1)) + 1;
            if (iM03 > i5) {
                break;
            }
            size--;
        }
        String strQ0 = i81.Q0(listR0.subList(0, i6), "\n", null, null, null, 62);
        String strQ02 = i81.Q0(listR0.subList(size, listR0.size()), "\n", null, null, null, 62);
        if (i6 == 0) {
            strQ0 = H(i4, (String) i81.J0(listR0));
        }
        if (size == listR0.size()) {
            String str2 = (String) i81.R0(listR0);
            str2.getClass();
            int length = str2.length();
            int i7 = 0;
            while (length > 0) {
                char cCharAt = str2.charAt(length - 1);
                boolean z2 = Character.isLowSurrogate(cCharAt) && (i3 = length + (-2)) >= 0 && Character.isHighSurrogate(str2.charAt(i3));
                int i8 = 2;
                i7 += cCharAt < 128 ? 1 : cCharAt < 2048 ? 2 : z2 ? 4 : 3;
                if (i7 > i5) {
                    break;
                }
                if (!z2) {
                    i8 = 1;
                }
                length -= i8;
            }
            strQ02 = str2.substring(length);
        }
        String strN = u06.n(strQ0, "\n\t... [cut] ...\n", strQ02);
        return m0(strN) <= i2 ? strN : H(i2, strN);
    }

    public static boolean J(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z2 = true;
        for (File file2 : fileArrListFiles) {
            z2 = J(file2) && z2;
        }
        return z2;
    }

    public static final ll5 K(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new i92(h13Var));
    }

    public static final ll5 L(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new q92(h13Var));
    }

    public static final ll5 M(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new r92(h13Var));
    }

    public static void N(int[] iArr, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        if (i6 * 2 >= i3 || i7 == 0) {
            return;
        }
        int i9 = 1;
        int iQ = sd0.q(32767 * i3, sd0.E((A[i7 - 1] * i6) + i3));
        int iN = sd0.n(iQ, iQ) >> 1;
        int iZ = sd0.z(iN);
        int iZ2 = sd0.z(32767 - iN);
        if (i3 >= i5 * 8) {
            while ((((i9 * i9) + i9) * i5) + (i5 >> 2) < i3) {
                i9++;
            }
            i8 = i9;
        } else {
            i8 = 0;
        }
        int iH = sd0.H(i3, i5);
        for (int i10 = 0; i10 < i5; i10++) {
            if (i4 < 0) {
                if (i8 != 0) {
                    int i11 = iZ2;
                    int i12 = iZ;
                    int i13 = i8;
                    O(iArr, (i10 * iH) + i2, iH, i13, i11, i12);
                    iZ2 = i11;
                    iZ = i12;
                    i8 = i13;
                }
                O(iArr, (i10 * iH) + i2, iH, 1, iZ, iZ2);
            } else {
                int i14 = iZ2;
                int i15 = (i10 * iH) + i2;
                O(iArr, i15, iH, 1, iZ, (short) (0 - i14));
                if (i8 != 0) {
                    O(iArr, i15, iH, i8, i14, (short) (0 - iZ));
                }
                iZ2 = i14;
            }
        }
    }

    public static void O(int[] iArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = 0 - i6;
        int i8 = i2;
        for (int i9 = 0; i9 < i3 - i4; i9++) {
            int i10 = iArr[i8];
            int i11 = i8 + i4;
            int i12 = iArr[i11];
            iArr[i11] = (short) sd0.t((i6 * i10) + (i5 * i12), 15);
            iArr[i8] = (short) sd0.t((i12 * i7) + (i10 * i5), 15);
            i8++;
        }
        int i13 = (i3 - (i4 * 2)) - 1;
        int i14 = i2 + i13;
        while (i13 >= 0) {
            int i15 = iArr[i14];
            int i16 = i14 + i4;
            int i17 = iArr[i16];
            iArr[i16] = (short) sd0.t((i6 * i15) + (i5 * i17), 15);
            iArr[i14] = (short) sd0.t((i17 * i7) + (i15 * i5), 15);
            i14--;
            i13--;
        }
    }

    public static final xo0 P(ja jaVar, ja jaVar2) {
        jk4 jk4VarI = r55.I();
        String strI = jaVar.X.i();
        strI.getClass();
        jk4VarI.add(new wo0(strI, jaVar.h0));
        if (jaVar2 != null) {
            String strI2 = jaVar2.X.i();
            strI2.getClass();
            jk4VarI.add(new wo0(strI2, jaVar2.h0));
        }
        jk4 jk4VarA = r55.A(jk4VarI);
        r30 r30Var = ((nn0) jaVar.Z).X;
        jk4VarA.getClass();
        return new xo0(jk4VarA, r30Var);
    }

    public static final hl3 Q() {
        hl3 hl3Var = B;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Abc", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(7.25f, 15.0f);
        w86VarD.e(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        w86VarD.m(13.5f);
        w86VarD.g(-2.0f);
        w86VarD.n(0.75f);
        w86VarD.d(4.5f, 14.66f, 4.16f, 15.0f, 3.75f, 15.0f);
        w86VarD.k(3.0f, 14.66f, 3.0f, 14.25f);
        w86VarD.m(10.0f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.g(3.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(4.25f);
        w86VarD.d(8.0f, 14.66f, 7.66f, 15.0f, 7.25f, 15.0f);
        w86VarD.c();
        w86VarD.j(6.5f, 10.5f);
        w86VarD.g(-2.0f);
        w86VarD.m(12.0f);
        w86VarD.g(2.0f);
        w86VarD.m(10.5f);
        w86VarD.c();
        w86VarD.j(13.5f, 12.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(1.0f);
        w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarD.g(-3.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.n(-4.0f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.g(3.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(1.0f);
        w86VarD.d(14.5f, 11.55f, 14.05f, 12.0f, 13.5f, 12.0f);
        w86VarD.c();
        w86VarD.j(11.0f, 10.5f);
        w86VarD.n(0.75f);
        w86VarD.g(2.0f);
        w86VarD.m(10.5f);
        w86VarD.f(11.0f);
        w86VarD.c();
        w86VarD.j(13.0f, 12.75f);
        w86VarD.g(-2.0f);
        w86VarD.n(0.75f);
        w86VarD.g(2.0f);
        w86VarD.m(12.75f);
        w86VarD.c();
        w86VarD.j(21.0f, 10.25f);
        w86VarD.e(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        w86VarD.e(-0.33f, 0.0f, -0.6f, -0.21f, -0.71f, -0.5f);
        w86VarD.i(-2.04f, 0.0f);
        w86VarD.n(3.0f);
        w86VarD.i(2.04f, 0.0f);
        w86VarD.e(0.1f, -0.29f, 0.38f, -0.5f, 0.71f, -0.5f);
        w86VarD.e(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        w86VarD.m(14.0f);
        w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarD.g(-3.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.n(-4.0f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.g(3.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.m(10.25f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        B = hl3VarD;
        return hl3VarD;
    }

    public static final String[] R(rj1 rj1Var) {
        rj1Var.getClass();
        return (String[]) ((ih) rj1Var).b.toArray(new String[0]);
    }

    public static double S(double[] dArr) {
        double d2 = dArr[0];
        double[][] dArr2 = l;
        double[] dArr3 = dArr2[0];
        double d3 = dArr3[0] * d2;
        double d4 = dArr[1];
        double d5 = (dArr3[1] * d4) + d3;
        double d6 = dArr[2];
        double d7 = (dArr3[2] * d6) + d5;
        double[] dArr4 = dArr2[1];
        double d8 = (dArr4[2] * d6) + (dArr4[1] * d4) + (dArr4[0] * d2);
        double[] dArr5 = dArr2[2];
        double d9 = (d6 * dArr5[2]) + (d4 * dArr5[1]) + (d2 * dArr5[0]);
        double dA = A(d7);
        double dA2 = A(d8);
        double dA3 = A(d9);
        return Math.atan2(fo0.c(dA3, 2.0d, dA + dA2, 9.0d), ((((-12.0d) * dA2) + (dA * 11.0d)) + dA3) / 11.0d);
    }

    public static final float[] T(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        float f11 = (f6 * f10) - (f7 * f9);
        float f12 = (f7 * f8) - (f5 * f10);
        float f13 = (f5 * f9) - (f6 * f8);
        float f14 = (f4 * f13) + (f3 * f12) + (f2 * f11);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f11 / f14;
        fArr2[1] = f12 / f14;
        fArr2[2] = f13 / f14;
        fArr2[3] = wl1.C(f3, f10, f4 * f9, f14);
        fArr2[4] = wl1.C(f4, f8, f10 * f2, f14);
        fArr2[5] = wl1.C(f2, f9, f8 * f3, f14);
        fArr2[6] = wl1.C(f4, f6, f3 * f7, f14);
        fArr2[7] = wl1.C(f2, f7, f4 * f5, f14);
        fArr2[8] = wl1.C(f3, f5, f2 * f6, f14);
        return fArr2;
    }

    public static double U(double d2) {
        double dAbs = Math.abs(d2);
        return Math.pow(Math.max(0.0d, (27.13d * dAbs) / (400.0d - dAbs)), 2.380952380952381d) * (d2 < 0.0d ? -1 : d2 == 0.0d ? 0 : 1);
    }

    public static boolean V(double d2) {
        return 0.0d <= d2 && d2 <= 100.0d;
    }

    public static String W(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strL = zp8.L(zp8.L(lowerCase, " - topic", ""), "vevo", "");
        String string = rp8.D0(ku.e.f(ku.d.f(strL, " "), "")).toString();
        if (string.length() != 0) {
            strL = string;
        }
        return rp8.D0(ku.g.f(ku.f.f(strL, " "), " ")).toString();
    }

    public static final float[] X(List list, List list2) {
        if (list != null) {
            return i81.p1(list);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
    
        if (defpackage.r55.G(r8, r2) == r7) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object Y(nt8 nt8Var, cp0 cp0Var, sm3 sm3Var, ev9 ev9Var, pj8 pj8Var, fk1 fk1Var) {
        os0 os0Var;
        cp0 cp0Var2;
        sm3 sm3Var2;
        ev9 ev9Var2;
        pj8 pj8Var2;
        AtomicBoolean atomicBoolean;
        nt8 nt8Var2;
        if (fk1Var instanceof os0) {
            os0Var = (os0) fk1Var;
            int i2 = os0Var.o0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                os0Var.o0 = i2 - Integer.MIN_VALUE;
            } else {
                os0Var = new os0(fk1Var);
            }
        }
        Object obj = os0Var.n0;
        int i3 = os0Var.o0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(obj);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            px1 px1Var = w32.a;
            q83 q83Var = q55.a.j0;
            ps0 ps0Var = new ps0(pj8Var, ek1Var, (byte) 0);
            os0Var.h0 = nt8Var;
            cp0Var2 = cp0Var;
            os0Var.i0 = cp0Var2;
            sm3Var2 = sm3Var;
            os0Var.j0 = sm3Var2;
            ev9Var2 = ev9Var;
            os0Var.k0 = ev9Var2;
            os0Var.l0 = pj8Var;
            os0Var.m0 = atomicBoolean2;
            os0Var.o0 = 1;
            if (rr5.x0(q83Var, ps0Var, os0Var) != jm1Var) {
                pj8Var2 = pj8Var;
                atomicBoolean = atomicBoolean2;
                nt8Var2 = nt8Var;
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AtomicBoolean atomicBoolean3 = os0Var.m0;
        pj8 pj8Var3 = os0Var.l0;
        ev9 ev9Var3 = os0Var.k0;
        sm3 sm3Var3 = os0Var.j0;
        cp0 cp0Var3 = os0Var.i0;
        nt8 nt8Var3 = os0Var.h0;
        x32.R(obj);
        cp0Var2 = cp0Var3;
        nt8Var2 = nt8Var3;
        atomicBoolean = atomicBoolean3;
        pj8Var2 = pj8Var3;
        ev9Var2 = ev9Var3;
        sm3Var2 = sm3Var3;
        is0 is0Var = new is0(nt8Var2, cp0Var2, sm3Var2, ev9Var2, atomicBoolean, pj8Var2, (ek1) null);
        os0Var.h0 = null;
        os0Var.i0 = null;
        os0Var.j0 = null;
        os0Var.k0 = null;
        os0Var.l0 = null;
        os0Var.m0 = null;
        os0Var.o0 = 2;
    }

    public static final float[] Z(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f2 = fArr[0] * fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        fArr3[0] = (f5 * f6) + (f3 * f4) + f2;
        float f7 = fArr[1];
        float f8 = fArr2[0];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = f10 * f6;
        fArr3[1] = f11 + (f4 * f9) + (f7 * f8);
        float f12 = fArr[2] * f8;
        float f13 = fArr[5];
        float f14 = (fArr2[1] * f13) + f12;
        float f15 = fArr[8];
        fArr3[2] = (f6 * f15) + f14;
        float f16 = fArr[0];
        float f17 = fArr2[3] * f16;
        float f18 = fArr2[4];
        float f19 = (f3 * f18) + f17;
        float f20 = fArr2[5];
        fArr3[3] = (f5 * f20) + f19;
        float f21 = fArr[1];
        float f22 = fArr2[3];
        float f23 = f9 * f18;
        fArr3[4] = (f10 * f20) + f23 + (f21 * f22);
        float f24 = fArr[2];
        float f25 = f20 * f15;
        fArr3[5] = f25 + (f13 * fArr2[4]) + (f22 * f24);
        float f26 = f16 * fArr2[6];
        float f27 = fArr[3];
        float f28 = fArr2[7];
        float f29 = (f27 * f28) + f26;
        float f30 = fArr2[8];
        fArr3[6] = (f5 * f30) + f29;
        float f31 = fArr2[6];
        float f32 = f10 * f30;
        fArr3[7] = f32 + (fArr[4] * f28) + (f21 * f31);
        float f33 = f15 * f30;
        fArr3[8] = f33 + (fArr[5] * fArr2[7]) + (f24 * f31);
        return fArr3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01fc  */
    /* JADX WARN: Type inference failed for: r10v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(qp5 qp5Var, boolean z2, ArrayList arrayList, List list, bq bqVar, f13 f13Var, h13 h13Var, lf1 lf1Var, int i2) {
        List list2;
        b33 b33Var;
        zq5 zq5Var;
        boolean z3;
        String str;
        String str2;
        Object objP;
        zq5 zq5Var2;
        boolean zG;
        ?? r1;
        Object obj;
        zq5 zq5Var3;
        zq5 zq5Var4;
        Object obj2;
        zq5 zq5Var5;
        Object obj3;
        fk6 fk6Var;
        String str3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2034359819);
        int i3 = i2 | (b33Var2.i(qp5Var) ? 4 : 2) | (b33Var2.h(z2) ? 32 : 16) | (b33Var2.g(arrayList) ? 256 : 128) | (b33Var2.g(list) ? 2048 : 1024) | (b33Var2.i(bqVar) ? 16384 : 8192) | (b33Var2.i(h13Var) ? 1048576 : 524288);
        if (b33Var2.S(i3 & 1, (599187 & i3) != 599186)) {
            Context context = (Context) b33Var2.k(ch.b);
            boolean zG2 = b33Var2.g(qp5Var.a);
            Object objP2 = b33Var2.P();
            zh0 zh0Var = kf1.a;
            Object obj4 = objP2;
            if (zG2 || objP2 == zh0Var) {
                e86 e86VarN = n62.N(qp5Var);
                b33Var2.k0(e86VarN);
                obj4 = e86VarN;
            }
            zq5 zq5Var6 = (zq5) obj4;
            Object objP3 = b33Var2.P();
            Object obj5 = objP3;
            if (objP3 == zh0Var) {
                e86 e86VarN2 = n62.N(Boolean.FALSE);
                b33Var2.k0(e86VarN2);
                obj5 = e86VarN2;
            }
            zq5 zq5Var7 = (zq5) obj5;
            Object objP4 = b33Var2.P();
            Object obj6 = objP4;
            if (objP4 == zh0Var) {
                e86 e86VarN3 = n62.N(Boolean.FALSE);
                b33Var2.k0(e86VarN3);
                obj6 = e86VarN3;
            }
            zq5 zq5Var8 = (zq5) obj6;
            if (arrayList.isEmpty()) {
                zq5Var = zq5Var8;
                z3 = false;
                str = ((qp5) zq5Var6.getValue()).e;
                if (str == null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            fk6Var = null;
                            break;
                        }
                        ?? next = it.next();
                        if (tt3.o0(((fk6) next).a, str)) {
                            fk6Var = next;
                            break;
                        }
                    }
                    fk6 fk6Var2 = fk6Var;
                    if (fk6Var2 == null || (str3 = fk6Var2.b) == null) {
                        str3 = ((qp5) zq5Var6.getValue()).f;
                    }
                    str2 = str3;
                } else {
                    str2 = null;
                }
                k76 k76Var = (k76) b33Var2.k(i89.a);
                String strI = un9.i(!z2 ? R.string.playback_alarm_new : R.string.playback_alarm_edit, b33Var2);
                String strI2 = un9.i(R.string.playback_alarm_cancel, b33Var2);
                objP = b33Var2.P();
                Object obj7 = objP;
                if (objP == zh0Var) {
                    w6 w6Var = new w6((byte) 4);
                    b33Var2.k0(w6Var);
                    obj7 = w6Var;
                }
                d22 d22Var = new d22(strI2, false, false, (f13) obj7, 126);
                String strI3 = un9.i(R.string.playback_alarm_save, b33Var2);
                boolean z4 = ((qp5) zq5Var6.getValue()).e == null && !z3;
                zq5Var2 = zq5Var;
                zG = ((3670016 & i3) != 1048576) | b33Var2.g(zq5Var6);
                Object objP5 = b33Var2.P();
                if (!zG || objP5 == zh0Var) {
                    r1 = 0;
                    ub ubVar = new ub(h13Var, zq5Var6, r1);
                    b33Var2.k0(ubVar);
                    obj = ubVar;
                } else {
                    r1 = 0;
                    obj = objP5;
                }
                boolean z5 = r1;
                int i4 = i3 >> 6;
                s22.a(strI, null, r55.Z(d22Var, new d22(strI3, false, z4, (f13) obj, 108)), f13Var, null, false, rw.Y(1389573412, new iw(zq5Var6, k76Var, list, context, z3, zq5Var7, zq5Var2, str2), b33Var2), b33Var2, 1575984, 48);
                b33 b33Var3 = b33Var2;
                if (((Boolean) zq5Var7.getValue()).booleanValue()) {
                    zq5Var3 = zq5Var6;
                    b33Var3.b0(-666345673);
                    b33Var3.q(z5);
                } else {
                    b33Var3.b0(-666575352);
                    String strI4 = un9.i(R.string.playback_alarm_time, b33Var3);
                    qp5 qp5Var2 = (qp5) zq5Var6.getValue();
                    int i5 = qp5Var2.c + (qp5Var2.b * 60);
                    Object objP6 = b33Var3.P();
                    if (objP6 == zh0Var) {
                        zq5Var5 = zq5Var7;
                        p pVar = new p(zq5Var5, (byte) 8);
                        b33Var3.k0(pVar);
                        obj3 = pVar;
                    } else {
                        zq5Var5 = zq5Var7;
                        obj3 = objP6;
                    }
                    f13 f13Var2 = (f13) obj3;
                    zq5Var3 = zq5Var6;
                    boolean zG3 = b33Var3.g(zq5Var3);
                    Object objP7 = b33Var3.P();
                    Object obj8 = objP7;
                    if (zG3 || objP7 == zh0Var) {
                        vb vbVar = new vb(zq5Var3, zq5Var5, z5 ? (byte) 1 : (byte) 0);
                        b33Var3.k0(vbVar);
                        obj8 = vbVar;
                    }
                    ym8.d(strI4, i5, f13Var2, (h13) obj8, b33Var3, 384);
                    b33Var3.q(z5);
                }
                if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                    list2 = list;
                    b33Var3.b0(-665938953);
                    b33Var3.q(z5);
                    b33Var = b33Var3;
                } else {
                    b33Var3.b0(-666310860);
                    list2 = list;
                    List listK1 = i81.k1(list2, new vv2((byte) 7));
                    String str4 = ((qp5) zq5Var3.getValue()).e;
                    Object objP8 = b33Var3.P();
                    if (objP8 == zh0Var) {
                        zq5Var4 = zq5Var2;
                        p pVar2 = new p(zq5Var4, (byte) 9);
                        b33Var3.k0(pVar2);
                        obj2 = pVar2;
                    } else {
                        zq5Var4 = zq5Var2;
                        obj2 = objP8;
                    }
                    f13 f13Var3 = (f13) obj2;
                    boolean zG4 = b33Var3.g(zq5Var3);
                    Object objP9 = b33Var3.P();
                    Object obj9 = objP9;
                    if (zG4 || objP9 == zh0Var) {
                        vb vbVar2 = new vb(zq5Var3, zq5Var4, (byte) 1);
                        b33Var3.k0(vbVar2);
                        obj9 = vbVar2;
                    }
                    s(listK1, str4, bqVar, f13Var3, (h13) obj9, b33Var3, (i4 & 896) | 3584);
                    b33 b33Var4 = b33Var3;
                    b33Var4.q(z5);
                    b33Var = b33Var4;
                }
            } else {
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj10 = arrayList.get(i6);
                    i6++;
                    qp5 qp5Var3 = (qp5) obj10;
                    if (qp5Var3.b == ((qp5) zq5Var6.getValue()).b && qp5Var3.c == ((qp5) zq5Var6.getValue()).c) {
                        zq5Var = zq5Var8;
                        z3 = true;
                        break;
                    }
                }
                zq5Var = zq5Var8;
                z3 = false;
                str = ((qp5) zq5Var6.getValue()).e;
                if (str == null) {
                }
                k76 k76Var2 = (k76) b33Var2.k(i89.a);
                String strI5 = un9.i(!z2 ? R.string.playback_alarm_new : R.string.playback_alarm_edit, b33Var2);
                String strI22 = un9.i(R.string.playback_alarm_cancel, b33Var2);
                objP = b33Var2.P();
                Object obj72 = objP;
                if (objP == zh0Var) {
                }
                d22 d22Var2 = new d22(strI22, false, false, (f13) obj72, 126);
                String strI32 = un9.i(R.string.playback_alarm_save, b33Var2);
                if (((qp5) zq5Var6.getValue()).e == null) {
                    zq5Var2 = zq5Var;
                    zG = ((3670016 & i3) != 1048576) | b33Var2.g(zq5Var6);
                    Object objP52 = b33Var2.P();
                    if (zG) {
                        r1 = 0;
                        ub ubVar2 = new ub(h13Var, zq5Var6, r1);
                        b33Var2.k0(ubVar2);
                        obj = ubVar2;
                        boolean z52 = r1;
                        int i42 = i3 >> 6;
                        s22.a(strI5, null, r55.Z(d22Var2, new d22(strI32, false, z4, (f13) obj, 108)), f13Var, null, false, rw.Y(1389573412, new iw(zq5Var6, k76Var2, list, context, z3, zq5Var7, zq5Var2, str2), b33Var2), b33Var2, 1575984, 48);
                        b33 b33Var32 = b33Var2;
                        if (((Boolean) zq5Var7.getValue()).booleanValue()) {
                        }
                        if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                        }
                    }
                }
            }
        } else {
            list2 = list;
            b33 b33Var5 = b33Var2;
            b33Var5.V();
            b33Var = b33Var5;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wb(qp5Var, z2, arrayList, list2, bqVar, f13Var, h13Var, i2);
        }
    }

    public static final float[] a0(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f2 = fArr2[0];
        float f3 = fArr2[1];
        float f4 = fArr2[2];
        fArr2[0] = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        fArr2[1] = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        fArr2[2] = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        return fArr2;
    }

    public static final void b(qp5 qp5Var, String str, boolean z2, f13 f13Var, h13 h13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        b33 b33Var;
        String strH;
        int i3;
        String string;
        String strJ;
        int i4 = qp5Var.c;
        int i5 = qp5Var.b;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1169663940);
        int i6 = i2 | (b33Var2.i(qp5Var) ? 4 : 2) | (b33Var2.g(str) ? 32 : 16) | (b33Var2.h(z2) ? 256 : 128) | (b33Var2.i(f13Var) ? 2048 : 1024) | (b33Var2.i(h13Var) ? 16384 : 8192) | (b33Var2.i(f13Var2) ? 131072 : 65536);
        if (b33Var2.S(i6 & 1, (74899 & i6) != 74898)) {
            Context context = (Context) b33Var2.k(ch.b);
            Locale locale = ((Configuration) b33Var2.k(ch.a)).getLocales().get(0);
            if (locale == null) {
                locale = Locale.getDefault();
                locale.getClass();
            }
            if (qp5Var.e == null) {
                strH = um2.h(b33Var2, 1234395283, R.string.playback_alarm_choose_playlist, b33Var2, false);
            } else if (str != null) {
                b33Var2.b0(1234398217);
                b33Var2.q(false);
                strH = str;
            } else if (z2) {
                strH = um2.h(b33Var2, 1234402867, R.string.playback_alarm_choose_playlist, b33Var2, false);
            } else {
                b33Var2.b0(-388314280);
                strH = qp5Var.f;
                if (strH == null) {
                    strH = um2.h(b33Var2, 1234400435, R.string.playback_alarm_choose_playlist, b33Var2, false);
                } else {
                    b33Var2.b0(1234399722);
                    b33Var2.q(false);
                }
                b33Var2.q(false);
            }
            String strJ2 = un9.j(R.string.playback_alarm_row_desc, new Object[]{strH, un9.i(qp5Var.g ? R.string.playback_alarm_random : R.string.playback_alarm_in_order, b33Var2)}, b33Var2);
            ZonedDateTime zonedDateTimeNow = ZonedDateTime.now(ZoneId.systemDefault());
            zonedDateTimeNow.getClass();
            ZonedDateTime zonedDateTimeN = t.n(qp5Var, zonedDateTimeNow);
            if (zonedDateTimeN == null) {
                string = context.getString(R.string.playback_alarm_next, context.getString(R.string.playback_alarm_not_scheduled));
                string.getClass();
                i3 = i4;
            } else {
                i3 = i4;
                String displayName = DayOfWeek.of(zonedDateTimeN.getDayOfWeek().getValue()).getDisplayName(TextStyle.SHORT, locale);
                displayName.getClass();
                String string2 = context.getString(R.string.playback_alarm_day_time, displayName, String.format(Locale.ROOT, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(zonedDateTimeN.getHour()), Integer.valueOf(zonedDateTimeN.getMinute())}, 2)));
                string2.getClass();
                string = context.getString(R.string.playback_alarm_next, string2);
                string.getClass();
            }
            if (qp5Var.d) {
                b33Var2.b0(1234414916);
                b33Var2.q(false);
                strJ = String.format(Locale.ROOT, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(i3)}, 2));
            } else {
                b33Var2.b0(1234415421);
                strJ = un9.j(R.string.playback_alarm_off_title, new Object[]{String.format(Locale.ROOT, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i5), Integer.valueOf(i3)}, 2))}, b33Var2);
                b33Var2.q(false);
            }
            String strJ3 = um2.j(strJ2, "\n", string);
            e86 e86Var = di3.a;
            b33Var = b33Var2;
            am7.i(strJ, strJ3, wl1.f(null, "moon"), false, f13Var, null, rw.Y(-2043555615, new t4((Object) qp5Var, (Object) h13Var, (Object) f13Var2, (byte) 3), b33Var2), null, 0, 0, 0L, false, null, b33Var, ((i6 << 3) & 57344) | 12582912, 0, 65384);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rb(qp5Var, str, z2, f13Var, h13Var, f13Var2, i2);
        }
    }

    public static String b0(String str) {
        int i2;
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\"');
        int i3 = 0;
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt < ' ' || cCharAt == 8232 || cCharAt == 8233) {
                sb.append("\\u");
                String hexString = Integer.toHexString(cCharAt | 0);
                hexString.getClass();
                sb.append(hexString.substring(1));
            } else if (Character.isHighSurrogate(cCharAt) && (i2 = i3 + 1) < str.length() && Character.isLowSurrogate(str.charAt(i2))) {
                sb.append(cCharAt);
                sb.append(str.charAt(i2));
                i3 = i2;
            } else if (Character.isSurrogate(cCharAt)) {
                sb.append((char) 65533);
            } else {
                sb.append(cCharAt);
            }
            i3++;
        }
        sb.append('\"');
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(fc5 fc5Var, ll5 ll5Var, String str, p08 p08Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        String str2;
        int i5;
        p08 p08Var2;
        String str3;
        zb7 zb7VarU;
        wc5 wc5Var;
        wc5 wc5Var2;
        bf3 bf3Var = oz.z;
        ll5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(770636217);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.i(fc5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else {
            if ((i2 & 384) == 0) {
                str2 = str;
                i4 |= b33Var.g(str2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    p08Var2 = p08Var;
                    i4 |= b33Var.g(p08Var2) ? 2048 : 1024;
                }
                if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
                    str3 = i6 != 0 ? "player" : str2;
                    if (i5 != 0) {
                        p08Var2 = bf3Var;
                    }
                    Context context = (Context) b33Var.k(ch.b);
                    Uri uri = null;
                    boolean zG = b33Var.g((fc5Var == null || (wc5Var2 = fc5Var.d) == null) ? null : wc5Var2.n);
                    Object objP = b33Var.P();
                    if (zG || objP == kf1.a) {
                        vk3 vk3Var = new vk3(context);
                        if (fc5Var != null && (wc5Var = fc5Var.d) != null) {
                            uri = wc5Var.n;
                        }
                        vk3Var.c = uri;
                        o4 o4Var = bl3.a;
                        vk3Var.b().a.put(bl3.a, new zp1(180));
                        objP = vk3Var.a();
                        b33Var.k0(objP);
                    }
                    yk3 yk3Var = (yk3) objP;
                    ll5 ll5VarB = rr5.B(ll5Var, p08Var2);
                    boolean zO0 = tt3.o0(p08Var2, bf3Var);
                    ll5 ll5VarH = il5.b;
                    if (zO0) {
                        b33Var.b0(1847047681);
                    } else {
                        b33Var.b0(1847048442);
                        ll5VarH = bi1.h(ll5VarH, ((k76) b33Var.k(i89.a)).c, bf3Var);
                    }
                    b33Var.q(false);
                    ll5 ll5VarC = ll5VarB.c(ll5VarH);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB2);
                    k02.a(yk3Var, l68.c, kj1.a, b33Var, 1573296);
                    if (fc5Var != null) {
                        b33Var.b0(1865544215);
                        p(fc5Var, str3, b33Var, (i4 & 14) | ((i4 >> 3) & 112));
                    } else {
                        b33Var.b0(1997318883);
                    }
                    b33Var.q(false);
                    b33Var.q(true);
                } else {
                    b33Var.V();
                    str3 = str2;
                }
                p08 p08Var3 = p08Var2;
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new fk((Object) fc5Var, (Object) ll5Var, (Object) str3, (Object) p08Var3, i2, i3, (byte) 1);
                    return;
                }
                return;
            }
            i4 |= 3072;
            p08Var2 = p08Var;
            if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            }
            p08 p08Var32 = p08Var2;
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        str2 = str;
        i5 = i3 & 8;
        if (i5 != 0) {
        }
        p08Var2 = p08Var;
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
        }
        p08 p08Var322 = p08Var2;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final l50 c0(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        k76 k76Var = (k76) b33Var.k(i89.a);
        int iV0 = k75.v0(k76Var.a);
        boolean z2 = k76Var.n;
        boolean zE = b33Var.e(iV0) | b33Var.h(z2);
        Object objP = b33Var.P();
        if (zE || objP == kf1.a) {
            objP = new l50(iV0, z2);
            b33Var.k0(objP);
        }
        return (l50) objP;
    }

    public static final void d(wp7 wp7Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1412971546);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var.a;
            Context context = (Context) b33Var.k(ch.b);
            q7 q7VarG0 = g0(b33Var);
            zq5 zq5VarN = m52.n(fb8.d, b33Var);
            p50 p50Var = p50.a;
            zq5 zq5VarN2 = m52.n(p50.d, b33Var);
            zq5 zq5VarN3 = m52.n(q41.c, b33Var);
            zq5 zq5VarN4 = m52.n(p50.f, b33Var);
            if (q7VarG0 == null && !p50.d()) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new h(wp7Var, i2, (byte) 6);
                    return;
                }
                return;
            }
            ek1 ek1Var = null;
            String str = q7VarG0 != null ? q7VarG0.a : null;
            boolean zI = b33Var.i(q7VarG0) | b33Var.i(bqVar);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new m0((Object) q7VarG0, (Object) bqVar, ek1Var, (byte) 9);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, str);
            wp7Var2 = wp7Var;
            am7.k(un9.i(R.string.account_auvalys_title, b33Var), 0.0f, rw.Y(-1576703685, new lb(q7VarG0, wp7Var2, bqVar, context, zq5VarN2, zq5VarN4, zq5VarN, zq5VarN3), b33Var), b33Var, 384, 2);
        } else {
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new h(wp7Var2, i2, (byte) 7);
        }
    }

    public static void d0(int[] iArr, int i2, int i3, int i4) {
        int iK = o42.K(i2, i2, i3, iArr, iArr) + 1;
        int iC = sd0.C(iK) >> 1;
        int iM = sd0.m(sd0.F(sd0.w(iK, (iC - 7) * 2)), i4);
        for (int i5 = 0; i5 < i3; i5++) {
            iArr[i2] = (short) sd0.t(iArr[i2] * iM, iC + 1);
            i2++;
        }
    }

    public static final void e(bq bqVar, lf1 lf1Var, int i2) {
        String string;
        String string2;
        int i3;
        bqVar.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(601344038);
        byte b2 = 4;
        int i4 = (b33Var.i(bqVar) ? 4 : 2) | i2;
        byte b3 = 1;
        byte b4 = 0;
        if (b33Var.S(i4 & 1, (i4 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            x51 x51Var = x51.a;
            t51 t51VarF = x51.f();
            if (tt3.o0(t51VarF, q51.a)) {
                b33Var.b0(331805210);
                b33Var.q(false);
            } else {
                boolean zO0 = tt3.o0(t51VarF, o51.a);
                zh0 zh0Var = kf1.a;
                if (zO0) {
                    b33Var.b0(-1928957699);
                    String strI = un9.i(R.string.account_auvalys_checking, b33Var);
                    Object objP = b33Var.P();
                    if (objP == zh0Var) {
                        objP = new w6((byte) 28);
                        b33Var.k0(objP);
                    }
                    v62.o(strI, null, null, (f13) objP, null, b33Var, 3504, 16);
                    b33Var.q(false);
                } else if (t51VarF instanceof r51) {
                    b33Var.b0(-1928952504);
                    r51 r51Var = (r51) t51VarF;
                    int i5 = i4 & 14;
                    boolean z2 = i5 == 4 || b33Var.i(bqVar);
                    Object objP2 = b33Var.P();
                    if (z2 || objP2 == zh0Var) {
                        objP2 = new t40(bqVar, b4);
                        b33Var.k0(objP2);
                    }
                    h13 h13Var = (h13) objP2;
                    if (i5 != 4 && !b33Var.i(bqVar)) {
                        b3 = 0;
                    }
                    Object objP3 = b33Var.P();
                    if (b3 != 0 || objP3 == zh0Var) {
                        objP3 = new p8(bqVar, b2);
                        b33Var.k0(objP3);
                    }
                    t(r51Var, h13Var, (f13) objP3, b33Var, 0);
                    b33Var.q(false);
                } else if (t51VarF instanceof s51) {
                    b33Var.b0(-1928946495);
                    String strI2 = un9.i(R.string.account_auvalys_restoring, b33Var);
                    s51 s51Var = (s51) t51VarF;
                    switch (s51Var.a.ordinal()) {
                        case 0:
                            i3 = R.string.migrate_step_preparing;
                            break;
                        case 1:
                        case 3:
                            i3 = R.string.migrate_step_songs;
                            break;
                        case 2:
                            i3 = R.string.migrate_step_playlists;
                            break;
                        case 4:
                            i3 = R.string.migrate_step_history;
                            break;
                        case 5:
                        case 6:
                        case 7:
                            i3 = R.string.migrate_step_lyrics;
                            break;
                        default:
                            k91.d();
                            return;
                    }
                    String strI3 = un9.i(i3, b33Var);
                    Float fValueOf = Float.valueOf(s51Var.b);
                    Object objP4 = b33Var.P();
                    if (objP4 == zh0Var) {
                        objP4 = new w6((byte) 29);
                        b33Var.k0(objP4);
                    }
                    v62.o(strI2, strI3, fValueOf, (f13) objP4, null, b33Var, 3072, 16);
                    b33Var.q(false);
                } else {
                    if (!(t51VarF instanceof p51)) {
                        throw yf9.c(b33Var, -1928960730, false);
                    }
                    b33Var.b0(-1928939656);
                    String strI4 = un9.i(R.string.migrate_done_title, b33Var);
                    y51 y51Var = ((p51) t51VarF).a;
                    context.getClass();
                    y51Var.getClass();
                    Resources resources = context.getResources();
                    jk4 jk4VarI = r55.I();
                    int i6 = y51Var.a;
                    if (i6 > 0) {
                        jk4VarI.add(e0(resources, R.plurals.migrate_n_playlists, i6));
                    }
                    int i7 = y51Var.b;
                    if (i7 > 0) {
                        jk4VarI.add(e0(resources, R.plurals.migrate_n_liked, i7));
                    }
                    int i8 = y51Var.c;
                    if (i8 > 0) {
                        jk4VarI.add(e0(resources, R.plurals.migrate_n_library, i8));
                    }
                    int i9 = y51Var.d;
                    if (i9 > 0) {
                        jk4VarI.add(e0(resources, R.plurals.migrate_n_history, i9));
                    }
                    int i10 = y51Var.e;
                    if (i10 > 0) {
                        jk4VarI.add(e0(resources, R.plurals.migrate_r_albums, i10));
                    }
                    int i11 = y51Var.f;
                    if (i11 > 0) {
                        jk4VarI.add(e0(resources, R.plurals.migrate_r_artists, i11));
                    }
                    int i12 = y51Var.g;
                    if (i12 > 0) {
                        jk4VarI.add(e0(resources, R.plurals.migrate_r_podcasts, i12));
                    }
                    int i13 = y51Var.h;
                    if (i13 > 0) {
                        jk4VarI.add(e0(resources, R.plurals.migrate_n_lyrics, i13));
                    }
                    int i14 = y51Var.i;
                    if (i14 > 0) {
                        jk4VarI.add(e0(resources, R.plurals.account_auvalys_n_settings, i14));
                    }
                    jk4 jk4VarA = r55.A(jk4VarI);
                    if (jk4VarA.isEmpty()) {
                        string2 = context.getString(R.string.account_auvalys_restore_nothing);
                        string2.getClass();
                    } else {
                        if (jk4VarA.Y == 1) {
                            string = (String) jk4VarA.get(0);
                        } else {
                            string = context.getString(R.string.migrate_list_and, i81.Q0(i81.G0(1, jk4VarA), ", ", null, null, null, 62), i81.R0(jk4VarA));
                            string.getClass();
                        }
                        string2 = context.getString(R.string.account_auvalys_restore_done, string);
                        string2.getClass();
                    }
                    String strI5 = un9.i(R.string.look_ok, b33Var);
                    Object objP5 = b33Var.P();
                    if (objP5 == zh0Var) {
                        objP5 = new v40(b4);
                        b33Var.k0(objP5);
                    }
                    List listY = r55.Y(new f22(strI5, true, false, false, false, (f13) objP5, 60));
                    Object objP6 = b33Var.P();
                    if (objP6 == zh0Var) {
                        objP6 = new v40(b3);
                        b33Var.k0(objP6);
                    }
                    w02.c(strI4, string2, listY, (f13) objP6, null, false, null, b33Var, 3072, 240);
                    b33Var = b33Var;
                    b33Var.q(false);
                }
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y6(bqVar, i2, (byte) 3);
        }
    }

    public static final String e0(Resources resources, int i2, int i3) throws Resources.NotFoundException {
        String quantityString = resources.getQuantityString(i2, i3, Integer.valueOf(i3));
        quantityString.getClass();
        return quantityString;
    }

    public static final void f(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(250845648);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            n72.e(0, b33Var);
            ll5 ll5VarJ0 = rr5.j0(st3.N(il5.b, st3.E(b33Var), false, 14), 0.0f, 0.0f, 0.0f, wp7Var.h.a() + 16.0f + 0.0f, 7);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            d(wp7Var, b33Var, (i3 & 14) | 8);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var, i2, (byte) 5);
        }
    }

    public static final Object f0(zl1 zl1Var, v13 v13Var) throws Throwable {
        yi2 yi2VarA;
        zl1 zl1VarV;
        long jJ0;
        yl1 yl1Var = t.U0;
        bm1 bm1Var = (bm1) zl1Var.k0(yl1Var);
        de2 de2Var = de2.X;
        if (bm1Var == null) {
            yi2VarA = q89.a();
            zl1VarV = dt1.V(de2Var, zl1Var.f0(yi2VarA), true);
            px1 px1Var = w32.a;
            if (zl1VarV != px1Var && zl1VarV.k0(yl1Var) == null) {
                zl1VarV = zl1VarV.f0(px1Var);
            }
        } else {
            yi2VarA = (yi2) q89.a.get();
            zl1VarV = dt1.V(de2Var, zl1Var, true);
            px1 px1Var2 = w32.a;
            if (zl1VarV != px1Var2 && zl1VarV.k0(yl1Var) == null) {
                zl1VarV = zl1VarV.f0(px1Var2);
            }
        }
        ed0 ed0Var = new ed0(zl1VarV, Thread.currentThread(), yi2VarA);
        ed0Var.s0(lm1.X, ed0Var, v13Var);
        yi2 yi2Var = ed0Var.j0;
        if (yi2Var != null) {
            int i2 = yi2.j0;
            yi2Var.I0(false);
        }
        while (true) {
            if (yi2Var != null) {
                try {
                    jJ0 = yi2Var.J0();
                } catch (Throwable th) {
                    if (yi2Var != null) {
                        int i3 = yi2.j0;
                        yi2Var.G0(false);
                    }
                    throw th;
                }
            } else {
                jJ0 = Long.MAX_VALUE;
            }
            if (ed0Var.V()) {
                break;
            }
            LockSupport.parkNanos(ed0Var, jJ0);
            if (Thread.interrupted()) {
                ed0Var.h(new InterruptedException());
            }
        }
        if (yi2Var != null) {
            int i4 = yi2.j0;
            yi2Var.G0(false);
        }
        Object objQ0 = dt1.q0(ed0Var.Q());
        hd1 hd1Var = objQ0 instanceof hd1 ? (hd1) objQ0 : null;
        if (hd1Var == null) {
            return objQ0;
        }
        throw hd1Var.a;
    }

    public static final void g(q7 q7Var, String str, String str2, String str3, f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        String str4 = str2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1536524356);
        int i4 = i2 | (b33Var.g(q7Var) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.g(str4) ? 256 : 128) | (b33Var.g(str3) ? 2048 : 1024) | (b33Var.i(f13Var) ? 16384 : 8192);
        if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            String strH = str == null ? q7Var.c : str;
            if (strH == null) {
                strH = um2.h(b33Var, 868849611, R.string.account_auvalys_google, b33Var, false);
            } else {
                b33Var.b0(868848836);
                b33Var.q(false);
            }
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarF0 = rr5.f0(eh9.Y(cw3.e(w(b33Var, l68.f(il5Var, 1.0f)), aq5Var, b33Var, 48), aq5Var, null, false, null, new zi7(0), f13Var, 12), 16.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarM = l68.m(il5Var, 48.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarM);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            String str5 = strH;
            vm9.a(str5, str3, 48.0f, null, q7Var.a, null, b33Var, ((i4 >> 6) & 112) | 384, 40);
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(sg0.b0(pe0.a.a(il5Var, t.r0), 3.0f, 3.0f), 24.0f), hk7.a), k76Var.b, oz.z);
            b85 b85VarC2 = de0.c(t.n0, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            j(20.0f, null, b33Var, 6, 2);
            b33Var.q(true);
            b33Var.q(true);
            d6.j(b33Var, l68.o(il5Var, 14.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode4 = Long.hashCode(b33Var.U);
            sb6 sb6VarM4 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM4);
            fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            rb2 rb2Var = i89.b;
            z69.b(str5, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).c, b33Var, 0, 24960, 110586);
            d6.j(b33Var, l68.h(il5Var, 2.0f));
            if (str2 != null) {
                b33Var.b0(-456303817);
                str4 = str2;
                z69.b("@".concat(str4), null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 24960, 110586);
                b33Var = b33Var;
                i3 = 0;
                b33Var.q(false);
            } else {
                str4 = str2;
                b33Var.b0(-456160783);
                z69.b(un9.i(R.string.account_auvalys_no_username, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 24960, 110586);
                b33Var = b33Var;
                i3 = 0;
                b33Var.q(false);
            }
            b33Var.q(true);
            am7.b(i3, b33Var);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(q7Var, str, str4, str3, f13Var, i2, (byte) 1);
        }
    }

    public static final q7 g0(lf1 lf1Var) {
        zq5 zq5VarN = m52.n(b8.d, lf1Var);
        zq5 zq5VarN2 = m52.n(fb8.d, lf1Var);
        q7 q7Var = (q7) zq5VarN.getValue();
        if (q7Var != null) {
            hb8 hb8Var = (hb8) zq5VarN2.getValue();
            if (tt3.o0(hb8Var != null ? hb8Var.a : null, q7Var.a)) {
                return q7Var;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(ll5 ll5Var, float f2, f50 f50Var, boolean z2, f13 f13Var, lf1 lf1Var, int i2, int i3) {
        ll5 ll5Var2;
        int i4;
        float f3;
        int i5;
        f13 f13Var2;
        float f4;
        boolean z3;
        zb7 zb7VarU;
        zq5 zq5Var;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1497666111);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
            ll5Var2 = ll5Var;
        } else if ((i2 & 6) == 0) {
            ll5Var2 = ll5Var;
            i4 = (b33Var.g(ll5Var2) ? 4 : 2) | i2;
        } else {
            ll5Var2 = ll5Var;
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                f3 = f2;
                i4 |= b33Var.d(f3) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i4 |= b33Var.e(f50Var.ordinal()) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    i4 |= b33Var.h(z2) ? 2048 : 1024;
                }
                if ((i2 & 24576) == 0) {
                    f13Var2 = f13Var;
                    i4 |= b33Var.i(f13Var2) ? 16384 : 8192;
                } else {
                    f13Var2 = f13Var;
                }
                if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
                    ll5 ll5Var3 = i6 != 0 ? il5.b : ll5Var2;
                    float f5 = i7 != 0 ? 52.0f : f3;
                    boolean z4 = i5 != 0 ? false : z2;
                    p50 p50Var = p50.a;
                    boolean z5 = p50.d() && !((Boolean) m52.n(p50.f, b33Var).getValue()).booleanValue();
                    Context context = (Context) b33Var.k(ch.b);
                    l50 l50VarC0 = c0(b33Var);
                    if (z5) {
                        b33Var.b0(-443074577);
                        n(0, b33Var);
                    } else {
                        b33Var.b0(-850396543);
                    }
                    b33Var.q(false);
                    zq5 zq5VarN = m52.n(p50.d, b33Var);
                    Object[] objArr = new Object[0];
                    Object objP = b33Var.P();
                    zh0 zh0Var = kf1.a;
                    if (objP == zh0Var) {
                        objP = new v40((byte) 3);
                        b33Var.k0(objP);
                    }
                    zq5 zq5Var2 = (zq5) f72.T(objArr, (f13) objP, b33Var, 48);
                    k50 k50Var = (k50) zq5VarN.getValue();
                    ll5 ll5Var4 = ll5Var3;
                    boolean zG = ((i4 & 57344) == 16384) | b33Var.g(zq5Var2) | b33Var.g(zq5VarN);
                    Object objP2 = b33Var.P();
                    if (zG || objP2 == zh0Var) {
                        zq5Var = zq5VarN;
                        as asVar = new as(f13Var2, zq5Var2, zq5Var, null, (byte) 2);
                        b33Var.k0(asVar);
                        objP2 = asVar;
                    } else {
                        zq5Var = zq5VarN;
                    }
                    mj7.W(b33Var, (v13) objP2, k50Var);
                    boolean z6 = ((Boolean) zq5Var2.getValue()).booleanValue() && (((k50) zq5Var.getValue()) instanceof i50);
                    boolean z7 = (((Boolean) zq5Var2.getValue()).booleanValue() && (((k50) zq5Var.getValue()) instanceof j50)) || z4;
                    int i8 = !z5 ? R.string.account_auvalys_unavailable : z7 ? R.string.account_auvalys_signing_in : z6 ? R.string.account_auvalys_waiting : R.string.account_auvalys_sign_in;
                    fk7 fk7Var = sy.a;
                    String strI = un9.i(i8, b33Var);
                    boolean z8 = z6 || z7;
                    boolean zI = b33Var.i(context) | b33Var.g(zq5Var2) | b33Var.i(l50VarC0) | ((i4 & 896) == 256);
                    Object objP3 = b33Var.P();
                    if (zI || objP3 == zh0Var) {
                        y40 y40Var = new y40((Object) context, (Object) l50VarC0, (Object) f50Var, (Object) zq5Var2, (byte) 0);
                        b33Var.k0(y40Var);
                        objP3 = y40Var;
                    }
                    m(ll5Var4, f5, fk7Var, strI, z8, z5, (f13) objP3, b33Var, i4 & 126);
                    z3 = z4;
                    ll5Var2 = ll5Var4;
                    f4 = f5;
                } else {
                    b33Var.V();
                    f4 = f3;
                    z3 = z2;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new z40(ll5Var2, f4, f50Var, z3, f13Var, i2, i3);
                    return;
                }
                return;
            }
            i4 |= 3072;
            if ((i2 & 24576) == 0) {
            }
            if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        f3 = f2;
        if ((i2 & 384) == 0) {
        }
        i5 = i3 & 8;
        if (i5 != 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static String h0(int i2, String str) {
        str.getClass();
        if (str.length() <= i2) {
            return str;
        }
        if (i2 > 0) {
            int i3 = i2 - 1;
            if (Character.isHighSurrogate(str.charAt(i3))) {
                i2 = i3;
            }
        }
        return str.substring(0, i2);
    }

    public static final void i(k50 k50Var, boolean z2, lf1 lf1Var, int i2) {
        k50 k50Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1290045457);
        int i3 = i2 | (b33Var.g(k50Var) ? 4 : 2) | (b33Var.h(z2) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Context context = (Context) b33Var.k(ch.b);
            l50 l50VarC0 = c0(b33Var);
            n(0, b33Var);
            boolean z3 = (k50Var instanceof i50) || (k50Var instanceof j50);
            il5 il5Var = il5.b;
            ll5 ll5VarF0 = rr5.f0(w(b33Var, l68.f(il5Var, 1.0f)), 16.0f);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z4 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z4) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            j(44.0f, null, b33Var, 6, 2);
            d6.j(b33Var, l68.o(il5Var, 14.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            String strI = un9.i(R.string.account_auvalys_card_title, b33Var);
            rb2 rb2Var = i89.b;
            z69.b(strI, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).c, b33Var, 0, 0, 131066);
            d6.j(b33Var, l68.h(il5Var, 2.0f));
            z69.b(un9.i(z2 ? R.string.account_auvalys_unavailable : R.string.account_auvalys_pitch, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 0, 131066);
            b33Var = b33Var;
            b33Var.q(true);
            b33Var.q(true);
            d6.j(b33Var, l68.h(il5Var, 14.0f));
            k50Var2 = k50Var;
            int i4 = k50Var2 instanceof j50 ? R.string.account_auvalys_signing_in : z3 ? R.string.account_auvalys_waiting : R.string.account_auvalys_sign_in;
            fk7 fk7VarB = hk7.b(12.0f);
            String strI2 = un9.i(i4, b33Var);
            boolean z5 = !z2;
            boolean zI = b33Var.i(context) | b33Var.i(l50VarC0);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new r4(context, l50VarC0, (byte) 9);
                b33Var.k0(objP);
            }
            m(il5Var, 46.0f, fk7VarB, strI2, z3, z5, (f13) objP, b33Var, 54);
            b33Var.q(true);
        } else {
            k50Var2 = k50Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lh(k50Var2, z2, i2, (byte) 2);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public static final defpackage.x21 i0(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r22v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:79)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:403)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:391)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:341)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public static final void j(final float f2, final ll5 ll5Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1404425341);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.d(f2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            il5 il5Var = il5.b;
            if (i5 != 0) {
                ll5Var = il5Var;
            }
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                List list = s50.a;
                objP = new q50(-4294967296L, -4294967296L);
                b33Var.k0(objP);
            }
            q50 q50Var = (q50) objP;
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(ll5Var, f2), hk7.b((0.28f * f2) + 0.0f)), -67252642325200896L, oz.z);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            ll5 ll5VarM = l68.m(il5Var, (0.66f * f2) + 0.0f);
            boolean zI = b33Var.i(q50Var);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new s40(q50Var, b2);
                b33Var.k0(objP2);
            }
            l80.a(ll5VarM, (h13) objP2, b33Var, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: u40
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i2 | 1);
                    y06.j(f2, ll5Var, (lf1) obj, iT0, i3);
                    return dj9.a;
                }
            };
        }
    }

    public static int j0(v22 v22Var, zo7 zo7Var) {
        if (v22Var instanceof t22) {
            return ((t22) v22Var).a;
        }
        int iOrdinal = zo7Var.ordinal();
        if (iOrdinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (iOrdinal == 1) {
            return Integer.MAX_VALUE;
        }
        k91.d();
        return 0;
    }

    public static final void k(final nt8 nt8Var, final ll5 ll5Var, sm3 sm3Var, qd qdVar, lj1 lj1Var, h13 h13Var, v13 v13Var, long j2, h13 h13Var2, h13 h13Var3, f13 f13Var, lf1 lf1Var, final int i2) {
        final sm3 sm3Var2;
        final qd qdVar2;
        final lj1 lj1Var2;
        final h13 h13Var4;
        final v13 v13Var2;
        final long j3;
        final h13 h13Var5;
        final h13 h13Var6;
        final f13 f13Var2;
        sm3 sm3VarE;
        int i3;
        qd qdVar3;
        h13 h13Var7;
        v13 v13Var3;
        h13 h13Var8;
        h13 h13Var9;
        f13 f13Var3;
        lj1 lj1Var3;
        long j4;
        h13 h13Var10;
        Object obj;
        zq5 zq5Var;
        ek1 ek1Var;
        h13 h13Var11;
        v13 v13Var4;
        qd qdVar4;
        boolean z2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2132198646);
        int i4 = i2 | (b33Var.i(nt8Var) ? 4 : 2) | 920349824;
        byte b2 = 0;
        if (b33Var.S(i4 & 1, (306783379 & i4) != 306783378)) {
            b33Var.X();
            int i5 = i2 & 1;
            byte b3 = 18;
            zh0 zh0Var = kf1.a;
            if (i5 == 0 || b33Var.B()) {
                sm3VarE = tt3.o0(nt8Var.d.b().x(), "androidx.camera.camera2.legacy") ? sm3.Y : un9.e();
                i3 = i4 & (-897);
                qdVar3 = t.n0;
                Object objP = b33Var.P();
                if (objP == zh0Var) {
                    objP = new qg0((byte) 17);
                    b33Var.k0(objP);
                }
                h13Var7 = (h13) objP;
                Object objP2 = b33Var.P();
                if (objP2 == zh0Var) {
                    objP2 = new n((byte) 29);
                    b33Var.k0(objP2);
                }
                v13Var3 = (v13) objP2;
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = new qg0(b3);
                    b33Var.k0(objP3);
                }
                h13Var8 = (h13) objP3;
                Object objP4 = b33Var.P();
                if (objP4 == zh0Var) {
                    objP4 = new qg0((byte) 19);
                    b33Var.k0(objP4);
                }
                h13Var9 = (h13) objP4;
                Object objP5 = b33Var.P();
                if (objP5 == zh0Var) {
                    objP5 = new gs0(b2);
                    b33Var.k0(objP5);
                }
                f13Var3 = (f13) objP5;
                lj1Var3 = kj1.a;
                j4 = 5000;
            } else {
                b33Var.V();
                i3 = i4 & (-897);
                sm3VarE = sm3Var;
                qdVar3 = qdVar;
                lj1Var3 = lj1Var;
                h13Var7 = h13Var;
                v13Var3 = v13Var;
                j4 = j2;
                h13Var8 = h13Var2;
                h13Var9 = h13Var3;
                f13Var3 = f13Var;
            }
            b33Var.r();
            Object objP6 = b33Var.P();
            ek1 ek1Var2 = null;
            if (objP6 == zh0Var) {
                objP6 = n62.N(null);
                b33Var.k0(objP6);
            }
            zq5 zq5Var2 = (zq5) objP6;
            Object objP7 = b33Var.P();
            if (objP7 == zh0Var) {
                objP7 = new ks0(zq5Var2);
                b33Var.k0(objP7);
            }
            ks0 ks0Var = (ks0) objP7;
            zq5 zq5VarT = n62.T(h13Var9, b33Var);
            int i6 = i3;
            zq5 zq5VarT2 = n62.T(f13Var3, b33Var);
            boolean zG = b33Var.g(zq5VarT) | b33Var.g(zq5VarT2);
            qd qdVar5 = qdVar3;
            Object objP8 = b33Var.P();
            if (zG || objP8 == zh0Var) {
                h13Var10 = h13Var8;
                objP8 = new s4((Object) ks0Var, (Object) zq5VarT, (Object) zq5VarT2, (byte) 8);
                b33Var.k0(objP8);
            } else {
                h13Var10 = h13Var8;
            }
            mj7.R(ks0Var, (h13) objP8, b33Var);
            zq5 zq5VarT3 = n62.T(sm3VarE, b33Var);
            zq5 zq5VarT4 = n62.T(h13Var7, b33Var);
            Object objP9 = b33Var.P();
            if (objP9 == zh0Var) {
                objP9 = n62.N(null);
                b33Var.k0(objP9);
            }
            zq5 zq5Var3 = (zq5) objP9;
            boolean zI = b33Var.i(nt8Var) | b33Var.g(zq5VarT3);
            Object objP10 = b33Var.P();
            if (zI || objP10 == zh0Var) {
                objP10 = new yb((Object) nt8Var, (Object) zq5Var3, (Object) zq5VarT3, ek1Var2, (byte) 3);
                obj = null;
                b33Var.k0(objP10);
            } else {
                obj = null;
            }
            sm3 sm3Var3 = sm3VarE;
            vu9 vu9Var = (vu9) i52.P(obj, nt8Var, (v13) objP10, b33Var, ((i6 << 3) & 112) | 6).getValue();
            if (vu9Var == null) {
                b33Var.b0(-2052623296);
                b33Var.q(false);
                qdVar4 = qdVar5;
                h13Var11 = h13Var7;
                v13Var4 = v13Var3;
            } else {
                b33Var.b0(-2052623295);
                zq5 zq5VarT5 = n62.T(vu9Var, b33Var);
                boolean zG2 = b33Var.g(zq5VarT5);
                Object objP11 = b33Var.P();
                if (zG2 || objP11 == zh0Var) {
                    zq5Var = zq5Var3;
                    ek1Var = null;
                    objP11 = new k0((Object) zq5VarT5, ek1Var, (byte) 23);
                    b33Var.k0(objP11);
                } else {
                    zq5Var = zq5Var3;
                    ek1Var = null;
                }
                zq5 zq5VarO = i52.O(b33Var, (v13) objP11, ek1Var);
                zq5 zq5VarT6 = n62.T(v13Var3, b33Var);
                b33Var.b0(-1788589786);
                Object objP12 = b33Var.P();
                if (objP12 == zh0Var) {
                    up5 up5Var = new up5(l75.a());
                    b33Var.k0(up5Var);
                    objP12 = up5Var;
                }
                up5 up5Var2 = (up5) objP12;
                b33Var.q(false);
                Object objP13 = b33Var.P();
                if (objP13 == zh0Var) {
                    objP13 = new js0();
                    b33Var.k0(objP13);
                }
                b33Var.b0(993778859);
                b33Var.q(false);
                b33Var.b0(-2022883539);
                b33Var.q(false);
                ot8 ot8Var = (ot8) zq5VarO.getValue();
                if (ot8Var == null) {
                    b33Var.b0(-1787325483);
                    b33Var.q(false);
                    qdVar4 = qdVar5;
                    v13Var4 = v13Var3;
                    z2 = false;
                    h13Var11 = h13Var7;
                } else {
                    b33Var.b0(-1787325482);
                    boolean zG3 = b33Var.g(ot8Var);
                    Object objP14 = b33Var.P();
                    if (zG3 || objP14 == zh0Var) {
                        objP14 = new t0(ot8Var, (byte) 18);
                        b33Var.k0(objP14);
                    }
                    mj7.R(ot8Var, (h13) objP14, b33Var);
                    b85 b85VarC = de0.c(t.j0, false);
                    h13Var11 = h13Var7;
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    v13Var4 = v13Var3;
                    ll5 ll5VarB = bi1.B(b33Var, ll5Var);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    lv9 lv9Var = ot8Var.a;
                    sd9 sd9Var = vu9Var.c;
                    ll5 ll5VarC = l68.c.c(il5.b);
                    boolean zG4 = b33Var.g(ot8Var) | b33Var.g(zq5VarT3) | b33Var.g(zq5VarT4);
                    Object objP15 = b33Var.P();
                    if (zG4 || objP15 == zh0Var) {
                        objP15 = new s4((Object) ot8Var, (Object) zq5VarT4, (Object) zq5VarT3, (byte) 9);
                        b33Var.k0(objP15);
                    }
                    ah.u(lv9Var, ll5VarC, sd9Var, up5Var2, qdVar5, lj1Var3, (h13) objP15, b33Var, 221184);
                    qdVar4 = qdVar5;
                    u(zq5Var2, b33Var, 6);
                    b33Var.q(true);
                    z2 = false;
                    b33Var.q(false);
                }
                b33Var.q(z2);
            }
            h13Var5 = h13Var10;
            qdVar2 = qdVar4;
            h13Var4 = h13Var11;
            h13Var6 = h13Var9;
            f13Var2 = f13Var3;
            lj1Var2 = lj1Var3;
            j3 = j4;
            v13Var2 = v13Var4;
            sm3Var2 = sm3Var3;
        } else {
            b33Var.V();
            sm3Var2 = sm3Var;
            qdVar2 = qdVar;
            lj1Var2 = lj1Var;
            h13Var4 = h13Var;
            v13Var2 = v13Var;
            j3 = j2;
            h13Var5 = h13Var2;
            h13Var6 = h13Var3;
            f13Var2 = f13Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(ll5Var, sm3Var2, qdVar2, lj1Var2, h13Var4, v13Var2, j3, h13Var5, h13Var6, f13Var2, i2) { // from class: hs0
                public final /* synthetic */ ll5 Y;
                public final /* synthetic */ sm3 Z;
                public final /* synthetic */ qd h0;
                public final /* synthetic */ lj1 i0;
                public final /* synthetic */ h13 j0;
                public final /* synthetic */ v13 k0;
                public final /* synthetic */ short l0;
                public final /* synthetic */ h13 m0;
                public final /* synthetic */ h13 n0;
                public final /* synthetic */ f13 o0;

                /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
                {
                    this.l0 = (int) j3;
                    this.m0 = h13Var5;
                    this.n0 = h13Var6;
                    this.o0 = f13Var2;
                }

                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    y06.k(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, (lf1) obj2, o42.t0(49));
                    return dj9.a;
                }
            };
        }
    }

    public static double k0(double d2) {
        double d3 = d2 / 100.0d;
        return (d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d;
    }

    public static final ih l(String str) {
        return new ih(kz7.z0(str));
    }

    public static final Object l0(ex7 ex7Var, Object obj) {
        Object objB = ex7Var.b(obj);
        if (!(objB instanceof hw0)) {
            return dj9.a;
        }
        return ((iw0) f0(de2.X, new m0((Object) ex7Var, obj, (ek1) null, (byte) 16))).a;
    }

    public static final void m(final ll5 ll5Var, final float f2, final p08 p08Var, final String str, final boolean z2, final boolean z3, final f13 f13Var, lf1 lf1Var, final int i2) {
        int i3;
        String str2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1822768138);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.g(p08Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            str2 = str;
            i3 |= b33Var.g(str2) ? 2048 : 1024;
        } else {
            str2 = str;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= b33Var.h(z3) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= b33Var.i(f13Var) ? 1048576 : 524288;
        }
        if (b33Var.S(i3 & 1, (599187 & i3) != 599186)) {
            boolean z4 = ((k76) b33Var.k(i89.a)).n;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            int i4 = i3;
            ll5 ll5VarN = k02.N(l68.h(l68.f(ll5Var, 1.0f), f2), aq5Var, 0.0f, 0.0f, b33Var, 48, 6);
            boolean z5 = (i4 & 458752) == 131072;
            Object objP2 = b33Var.P();
            if (z5 || objP2 == zh0Var) {
                objP2 = new x10((byte) 2, z3);
                b33Var.k0(objP2);
            }
            ll5 ll5VarH = bi1.h(rr5.B(yd5.C(ll5VarN, (h13) objP2), p08Var), -4294967296L, oz.z);
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(eh9.Y(ll5VarH.c(z4 ? il5Var : bi1.j(il5Var, 1.0f, -39275152344612864L, p08Var)), aq5Var, null, z3 && !z2, null, new zi7(0), f13Var, 8), 20.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            if (z2) {
                b33Var.b0(-946397558);
                o(54, b33Var);
                b33Var.q(false);
            } else {
                b33Var.b0(-946395272);
                o32.c(o42.i0(R.drawable.ic_google_g, b33Var), null, l68.m(il5Var, 20.0f), null, null, 0.0f, b33Var, 440, 120);
                b33Var = b33Var;
                b33Var.q(false);
            }
            d6.j(b33Var, l68.o(il5Var, 12.0f));
            b33 b33Var2 = b33Var;
            z69.b(str2, null, -63297651755450368L, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).k, b33Var2, ((i4 >> 9) & 14) | 384, 24960, 110586);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: p40
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    y06.m(ll5Var, f2, p08Var, str, z2, z3, f13Var, (lf1) obj, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static int m0(String str) {
        int i2;
        str.getClass();
        int i3 = 0;
        int i4 = 0;
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                i4++;
            } else if (cCharAt < 2048) {
                i4 += 2;
            } else if (Character.isHighSurrogate(cCharAt) && (i2 = i3 + 1) < str.length() && Character.isLowSurrogate(str.charAt(i2))) {
                i4 += 4;
                i3 = i2;
            } else {
                i4 += 3;
            }
            i3++;
        }
        return i4;
    }

    public static final void n(int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-269337636);
        byte b2 = 0;
        if (b33Var.S(i2 & 1, i2 != 0)) {
            Context context = (Context) b33Var.k(ch.b);
            boolean zI = b33Var.i(context);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new o40(context, b2);
                b33Var.k0(objP);
            }
            mj7.R(dj9.a, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n(i2, (byte) 25);
        }
    }

    public static final void n0(List list, List list2) {
        if (list2 == null) {
            if (list.size() >= 2) {
                return;
            }
            qi0.n("colors must have length of at least 2 if colorStops is omitted.");
        } else {
            if (list.size() == list2.size()) {
                return;
            }
            qi0.n("colors and colorStops arguments must have equal length.");
        }
    }

    public static final void o(int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-990304609);
        byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            up3 up3VarL = k02.l(k02.P("inkLoader", b33Var, 0), 0.0f, 1.0f, rw.J(rw.h0(1300, 0, ec2.c, 2), null, 0L, 6), "bars", b33Var, 29112, 0);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new float[3];
                b33Var.k0(objP);
            }
            float[] fArr = (float[]) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new q50(-63297651755450368L, -63297651755450368L);
                b33Var.k0(objP2);
            }
            q50 q50Var = (q50) objP2;
            ll5 ll5VarM = l68.m(il5.b, 20.0f);
            boolean zI = b33Var.i(q50Var) | b33Var.g(up3VarL) | b33Var.i(fArr);
            Object objP3 = b33Var.P();
            if (zI || objP3 == zh0Var) {
                objP3 = new r40(q50Var, up3VarL, fArr, b2);
                b33Var.k0(objP3);
            }
            l80.a(ll5VarM, (h13) objP3, b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n(i2, (byte) 26);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object o0(cp0 cp0Var, fk1 fk1Var) {
        qs0 qs0Var;
        if (fk1Var instanceof qs0) {
            qs0Var = (qs0) fk1Var;
            int i2 = qs0Var.i0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qs0Var.i0 = i2 - Integer.MIN_VALUE;
            } else {
                qs0Var = new qs0(fk1Var);
            }
        }
        Object obj = qs0Var.h0;
        int i3 = qs0Var.i0;
        if (i3 == 0) {
            x32.R(obj);
            qs0Var.i0 = 1;
            dt0 dt0Var = new dt0(1, a52.N(qs0Var));
            dt0Var.q();
            rs0 rs0Var = new rs0(cp0Var, dt0Var);
            dt0Var.s(new z8(cp0Var, rs0Var, (byte) 11));
            cp0Var.g(rs0Var);
            Object objO = dt0Var.o();
            jm1 jm1Var = jm1.X;
            if (objO == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v9 */
    public static final void p(fc5 fc5Var, final String str, lf1 lf1Var, final int i2) {
        int i3;
        b33 b33Var;
        zq5 zq5Var;
        fj6 fj6Var;
        boolean z2;
        String str2;
        boolean z3;
        int i4;
        final fc5 fc5Var2;
        char c2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object ckVar;
        TextureView textureView;
        b31 b31Var;
        File file;
        final fc5 fc5Var3 = fc5Var;
        Object obj5 = kf1.a;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(315600153);
        final byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (b33Var2.i(fc5Var3) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var2.g(str) ? 32 : 16;
        }
        int i5 = i3;
        final byte b3 = 1;
        final byte b4 = 0;
        if (b33Var2.S(i5 & 1, (i5 & 19) != 18)) {
            Context context = (Context) b33Var2.k(ch.b);
            aj0 aj0Var = y76.D(context).e;
            e86 e86Var = hb6.a;
            boolean z4 = hb6.a().d;
            pj8 pj8VarV1 = aj0Var.v1(st0.a, b33Var2, 0);
            zq5 zq5VarN = m52.n(rt0.a, b33Var2);
            if (!z4 || ((Boolean) zq5VarN.getValue()).booleanValue()) {
                zb7 zb7VarU = b33Var2.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: ym
                        @Override // defpackage.v13
                        public final Object l(Object obj6, Object obj7) {
                            byte b5 = b4;
                            dj9 dj9Var = dj9.a;
                            int i6 = i2;
                            String str3 = str;
                            fc5 fc5Var4 = fc5Var3;
                            lf1 lf1Var2 = (lf1) obj6;
                            ((Integer) obj7).intValue();
                            switch (b5) {
                                case 0:
                                    y06.p(fc5Var4, str3, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 1:
                                    y06.p(fc5Var4, str3, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 2:
                                    y06.p(fc5Var4, str3, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 3:
                                    y06.p(fc5Var4, str3, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                default:
                                    y06.p(fc5Var4, str3, lf1Var2, o42.t0(i6 | 1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            if (l6a.B(fc5Var3) == null) {
                zb7 zb7VarU2 = b33Var2.u();
                if (zb7VarU2 != null) {
                    zb7VarU2.d = new v13() { // from class: ym
                        @Override // defpackage.v13
                        public final Object l(Object obj6, Object obj7) {
                            byte b5 = b3;
                            dj9 dj9Var = dj9.a;
                            int i6 = i2;
                            String str3 = str;
                            fc5 fc5Var4 = fc5Var3;
                            lf1 lf1Var2 = (lf1) obj6;
                            ((Integer) obj7).intValue();
                            switch (b5) {
                                case 0:
                                    y06.p(fc5Var4, str3, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 1:
                                    y06.p(fc5Var4, str3, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 2:
                                    y06.p(fc5Var4, str3, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 3:
                                    y06.p(fc5Var4, str3, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                default:
                                    y06.p(fc5Var4, str3, lf1Var2, o42.t0(i6 | 1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            ig8 ig8Var = k.e;
            if (ig8Var == null) {
                qi0.p("Spotify not started");
                return;
            }
            y67 y67Var = ig8Var.a.e;
            zq5 zq5VarM = m52.m(y67Var, y67Var.getValue(), b33Var2, 0, 0);
            fj6 fj6Var2 = (fj6) b33Var2.k(bo2.a);
            boolean z5 = fj6Var2 != null && ((Boolean) fj6Var2.c.getValue()).booleanValue();
            boolean zBooleanValue = fj6Var2 != null ? ((Boolean) fj6Var2.b.getValue()).booleanValue() : true;
            boolean zG = b33Var2.g(fc5Var3.a);
            Object objP = b33Var2.P();
            if (zG || objP == obj5) {
                objP = n62.N(null);
                b33Var2.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            String str3 = fc5Var3.a;
            boolean zI = b33Var2.i(fj6Var2) | b33Var2.g(zq5Var2) | b33Var2.i(fc5Var3) | b33Var2.g(pj8VarV1) | b33Var2.g(zq5VarM);
            Object objP2 = b33Var2.P();
            if (zI || objP2 == obj5) {
                zq5Var = zq5Var2;
                fj6Var = fj6Var2;
                z2 = z5;
                str2 = str3;
                z3 = zBooleanValue;
                i4 = 1;
                Object bnVar = new bn(fj6Var, fc5Var3, pj8VarV1, zq5VarM, zq5Var, (ek1) null);
                fc5Var2 = fc5Var3;
                b33Var2.k0(bnVar);
                objP2 = bnVar;
            } else {
                zq5Var = zq5Var2;
                fj6Var = fj6Var2;
                str2 = str3;
                z2 = z5;
                z3 = zBooleanValue;
                i4 = 1;
                fc5Var2 = fc5Var3;
            }
            mj7.W(b33Var2, (v13) objP2, str2);
            File file2 = (File) zq5Var.getValue();
            if (file2 == null) {
                zb7 zb7VarU3 = b33Var2.u();
                if (zb7VarU3 != null) {
                    zb7VarU3.d = new v13() { // from class: ym
                        @Override // defpackage.v13
                        public final Object l(Object obj6, Object obj7) {
                            byte b5 = b2;
                            dj9 dj9Var = dj9.a;
                            int i6 = i2;
                            String str32 = str;
                            fc5 fc5Var4 = fc5Var2;
                            lf1 lf1Var2 = (lf1) obj6;
                            ((Integer) obj7).intValue();
                            switch (b5) {
                                case 0:
                                    y06.p(fc5Var4, str32, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 1:
                                    y06.p(fc5Var4, str32, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 2:
                                    y06.p(fc5Var4, str32, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 3:
                                    y06.p(fc5Var4, str32, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                default:
                                    y06.p(fc5Var4, str32, lf1Var2, o42.t0(i6 | 1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            boolean zG2 = b33Var2.g(file2);
            Object objP3 = b33Var2.P();
            if (zG2 || objP3 == obj5) {
                boolean[] zArr = new boolean[i4];
                c2 = 0;
                zArr[0] = false;
                b33Var2.k0(zArr);
                obj = zArr;
            } else {
                c2 = 0;
                obj = objP3;
            }
            boolean[] zArr2 = (boolean[]) obj;
            if (z3) {
                zArr2[c2] = i4;
            }
            if (!zArr2[c2]) {
                zb7 zb7VarU4 = b33Var2.u();
                if (zb7VarU4 != null) {
                    final byte b5 = 3;
                    zb7VarU4.d = new v13() { // from class: ym
                        @Override // defpackage.v13
                        public final Object l(Object obj6, Object obj7) {
                            byte b52 = b5;
                            dj9 dj9Var = dj9.a;
                            int i6 = i2;
                            String str32 = str;
                            fc5 fc5Var4 = fc5Var2;
                            lf1 lf1Var2 = (lf1) obj6;
                            ((Integer) obj7).intValue();
                            switch (b52) {
                                case 0:
                                    y06.p(fc5Var4, str32, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 1:
                                    y06.p(fc5Var4, str32, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 2:
                                    y06.p(fc5Var4, str32, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                case 3:
                                    y06.p(fc5Var4, str32, lf1Var2, o42.t0(i6 | 1));
                                    break;
                                default:
                                    y06.p(fc5Var4, str32, lf1Var2, o42.t0(i6 | 1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            zq5 zq5VarN2 = m52.n(ot0.d, b33Var2);
            zq5 zq5VarN3 = m52.n(rt0.b, b33Var2);
            Object objP4 = b33Var2.P();
            if (objP4 == obj5) {
                objP4 = n62.N(Boolean.TRUE);
                b33Var2.k0(objP4);
            }
            zq5 zq5Var3 = (zq5) objP4;
            Object objG = ((bi4) b33Var2.k(mv4.a)).g();
            boolean zI2 = b33Var2.i(objG);
            Object objP5 = b33Var2.P();
            if (zI2 || objP5 == obj5) {
                objP5 = new y(objG, zq5Var3, (byte) 18);
                b33Var2.k0(objP5);
            }
            mj7.R(objG, (h13) objP5, b33Var2);
            boolean z6 = ((Boolean) zq5VarN2.getValue()).booleanValue() && ((Boolean) zq5Var3.getValue()).booleanValue() && !(tt3.o0(str, "player") && ((Boolean) zq5VarN3.getValue()).booleanValue()) && z3;
            boolean zG3 = b33Var2.g(file2);
            Object objP6 = b33Var2.P();
            if (zG3 || objP6 == obj5) {
                objP6 = rr5.a(0.0f);
                b33Var2.k0(objP6);
            }
            um umVar = (um) objP6;
            boolean z7 = (i5 & 112) == 32;
            Object objP7 = b33Var2.P();
            if (z7 || objP7 == obj5) {
                HashMap map = c31.a;
                str.getClass();
                HashMap map2 = c31.a;
                Object b31Var2 = map2.get(str);
                if (b31Var2 == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    b31Var2 = new b31(applicationContext);
                    map2.put(str, b31Var2);
                }
                objP7 = (b31) b31Var2;
                b33Var2.k0(objP7);
            }
            b31 b31Var3 = (b31) objP7;
            Object objP8 = b33Var2.P();
            if (objP8 == obj5) {
                objP8 = n62.N(null);
                b33Var2.k0(objP8);
            }
            zq5 zq5Var4 = (zq5) objP8;
            boolean zG4 = b33Var2.g(file2);
            Object objP9 = b33Var2.P();
            if (zG4 || objP9 == obj5) {
                objP9 = n62.N(null);
                b33Var2.k0(objP9);
            }
            zq5 zq5Var5 = (zq5) objP9;
            Boolean bool = (Boolean) zq5Var5.getValue();
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zG5 = b33Var2.g(zq5Var5) | b33Var2.h(z3) | b33Var2.i(umVar) | b33Var2.i(fj6Var);
            fj6 fj6Var3 = fj6Var;
            Object objP10 = b33Var2.P();
            if (zG5 || objP10 == obj5) {
                objP10 = new c8(z3, umVar, fj6Var3, zq5Var5, null);
                obj2 = umVar;
                obj3 = fj6Var3;
                obj4 = zq5Var5;
                b33Var2.k0(objP10);
            } else {
                obj4 = zq5Var5;
                obj2 = umVar;
                obj3 = fj6Var3;
            }
            mj7.X(bool, boolValueOf, (v13) objP10, b33Var2);
            mp2 mp2Var = l68.c;
            boolean zI3 = b33Var2.i(obj3) | b33Var2.i(obj2);
            Object objP11 = b33Var2.P();
            if (zI3 || objP11 == obj5) {
                objP11 = new y(obj3, obj2, (byte) 19);
                b33Var2.k0(objP11);
            }
            ll5 ll5VarC = yd5.C(mp2Var, (h13) objP11);
            Object objP12 = b33Var2.P();
            if (objP12 == obj5) {
                objP12 = new q8(zq5Var4, (byte) 5);
                b33Var2.k0(objP12);
            }
            Object obj6 = zq5Var;
            yd5.a((h13) objP12, ll5VarC, null, b33Var2, 6, 4);
            TextureView textureView2 = (TextureView) zq5Var4.getValue();
            if (textureView2 != null) {
                b33Var2.b0(364673262);
                Object obj7 = obj4;
                boolean zI4 = b33Var2.i(b31Var3) | b33Var2.g(obj7) | b33Var2.i(fc5Var2) | b33Var2.i(file2) | b33Var2.g(obj6) | b33Var2.i(textureView2);
                Object objP13 = b33Var2.P();
                if (zI4 || objP13 == obj5) {
                    fc5 fc5Var4 = fc5Var2;
                    textureView = textureView2;
                    b31Var = b31Var3;
                    b33Var = b33Var2;
                    file = file2;
                    ckVar = new ck((Object) b31Var, obj7, (Object) fc5Var4, (Object) file, obj6, (Object) textureView, (byte) 1);
                    fc5Var3 = fc5Var4;
                    b33Var.k0(ckVar);
                } else {
                    fc5Var3 = fc5Var2;
                    textureView = textureView2;
                    b31Var = b31Var3;
                    b33Var = b33Var2;
                    ckVar = objP13;
                    file = file2;
                }
                mj7.S(textureView, file, (h13) ckVar, b33Var);
                Object[] objArr = {textureView, file, Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z6)};
                boolean z8 = z2;
                boolean zH = b33Var.h(z8) | b33Var.i(b31Var) | b33Var.h(z3) | b33Var.i(file) | b33Var.i(textureView) | b33Var.h(z6);
                Object objP14 = b33Var.P();
                if (zH || objP14 == obj5) {
                    objP14 = new zm(z8, b31Var, z3, file, textureView, z6, null);
                    b33Var.k0(objP14);
                }
                mj7.Z(objArr, (v13) objP14, b33Var);
                b33Var.q(false);
            } else {
                b33Var = b33Var2;
                fc5Var3 = fc5Var2;
                b33Var.b0(365498761);
                b33Var.q(false);
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU5 = b33Var.u();
        if (zb7VarU5 != null) {
            final byte b6 = 4;
            zb7VarU5.d = new v13() { // from class: ym
                @Override // defpackage.v13
                public final Object l(Object obj62, Object obj72) {
                    byte b52 = b6;
                    dj9 dj9Var = dj9.a;
                    int i6 = i2;
                    String str32 = str;
                    fc5 fc5Var42 = fc5Var3;
                    lf1 lf1Var2 = (lf1) obj62;
                    ((Integer) obj72).intValue();
                    switch (b52) {
                        case 0:
                            y06.p(fc5Var42, str32, lf1Var2, o42.t0(i6 | 1));
                            break;
                        case 1:
                            y06.p(fc5Var42, str32, lf1Var2, o42.t0(i6 | 1));
                            break;
                        case 2:
                            y06.p(fc5Var42, str32, lf1Var2, o42.t0(i6 | 1));
                            break;
                        case 3:
                            y06.p(fc5Var42, str32, lf1Var2, o42.t0(i6 | 1));
                            break;
                        default:
                            y06.p(fc5Var42, str32, lf1Var2, o42.t0(i6 | 1));
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p0(cp0 cp0Var, fk1 fk1Var) {
        ss0 ss0Var;
        if (fk1Var instanceof ss0) {
            ss0Var = (ss0) fk1Var;
            int i2 = ss0Var.i0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ss0Var.i0 = i2 - Integer.MIN_VALUE;
            } else {
                ss0Var = new ss0(fk1Var);
            }
        }
        Object obj = ss0Var.h0;
        int i3 = ss0Var.i0;
        byte b2 = 1;
        if (i3 == 0) {
            x32.R(obj);
            o50 o50Var = new o50(cp0Var, (ek1) null, b2);
            ss0Var.i0 = 1;
            if (r55.G(o50Var, ss0Var) == jm1.X) {
                return;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            x32.R(obj);
        }
        ju1.j();
    }

    public static final void q(zt5 zt5Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-56631658);
        int i3 = (b33Var.g(zt5Var) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            boolean z2 = ((Boolean) f13Var.a()).booleanValue() && ((List) zt5Var.b.get(zt5Var.c.h())).size() > 1;
            boolean z3 = (i3 & 14) == 4;
            Object objP = b33Var.P();
            if (z3 || objP == kf1.a) {
                objP = new yq(zt5Var, (byte) 11);
                b33Var.k0(objP);
            }
            sd0.a(z2, (f13) objP, b33Var, 0, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gm4(zt5Var, f13Var, i2, b2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object q0(ev9 ev9Var, fk1 fk1Var) {
        vs0 vs0Var;
        if (fk1Var instanceof vs0) {
            vs0Var = (vs0) fk1Var;
            int i2 = vs0Var.i0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vs0Var.i0 = i2 - Integer.MIN_VALUE;
            } else {
                vs0Var = new vs0(fk1Var);
            }
        }
        Object obj = vs0Var.h0;
        jm1 jm1Var = jm1.X;
        int i3 = vs0Var.i0;
        if (i3 == 0) {
            x32.R(obj);
            vs0Var.i0 = 1;
            dt0 dt0Var = new dt0(1, a52.N(vs0Var));
            dt0Var.q();
            ws0 ws0Var = new ws0(dt0Var);
            ArrayList arrayList = ev9Var.Z;
            kv9 kv9Var = ev9Var.h0;
            synchronized (arrayList) {
                arrayList.add(ws0Var);
                kv9Var.a(ws0Var);
            }
            dt0Var.s(new z8(ev9Var, ws0Var, (byte) 12));
            if (dt0Var.o() == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    public static final void r(zt5 zt5Var, boolean z2, f13 f13Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        ce1 ce1Var2;
        Object bnVar;
        int i3;
        d66 d66Var;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        nb0 nb0Var = t.j0;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2042817241);
        int i4 = i2 | (b33Var.g(zt5Var) ? 4 : 2) | (b33Var.h(z2) ? 32 : 16);
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new d66(zt5Var.c());
                b33Var.k0(objP);
            }
            d66 d66Var2 = (d66) objP;
            zq5 zq5VarT = n62.T(Boolean.valueOf(z2), b33Var);
            zf2 zf2VarC = zt5Var.c();
            String str = zf2VarC.b;
            int i5 = i4 & 14;
            boolean zI = b33Var.i(zf2VarC) | (i5 == 4) | b33Var.g(zq5VarT);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                i3 = i5;
                d66Var = d66Var2;
                bnVar = new bn(d66Var, zf2VarC, zt5Var, zq5VarT, (ek1) null);
                b33Var.k0(bnVar);
            } else {
                i3 = i5;
                bnVar = objP2;
                d66Var = d66Var2;
            }
            mj7.W(b33Var, (v13) bnVar, str);
            CopyOnWriteArraySet copyOnWriteArraySet = zt5.h;
            q(zt5Var, f13Var, b33Var, i3 | 48);
            mp2 mp2Var = l68.c;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, mp2Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, b85VarC);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB);
            List list = (List) d66Var.a.getValue();
            b33Var.b0(-607326055);
            Iterator it = list.iterator();
            int i6 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    r55.l0();
                    throw null;
                }
                zf2 zf2Var = (zf2) next;
                List list2 = list;
                boolean z4 = i6 == list.size() + (-1);
                b33Var.Z(241799919, zf2Var.b);
                mp2 mp2Var2 = l68.c;
                boolean zH = b33Var.h(z4);
                Iterator it2 = it;
                Object objP3 = b33Var.P();
                if (zH || objP3 == zh0Var) {
                    objP3 = new e60((Object) d66Var, z4, (byte) 10);
                    b33Var.k0(objP3);
                }
                ll5 ll5VarC = yd5.C(mp2Var2, (h13) objP3);
                b85 b85VarC2 = de0.c(nb0Var, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
                ff1.l.getClass();
                b33Var.e0();
                d66 d66Var3 = d66Var;
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, b85VarC2);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode2));
                nl8.y(b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB2);
                ce1Var.d(zf2Var, b33Var, 56);
                b33Var.q(true);
                b33Var.q(false);
                i6 = i7;
                it = it2;
                list = list2;
                d66Var = d66Var3;
            }
            ce1Var2 = ce1Var;
            b33Var.q(false);
            b33Var.q(true);
        } else {
            ce1Var2 = ce1Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zo1((byte) 7, i2, f13Var, (Object) zt5Var, (Object) ce1Var2, z2);
        }
    }

    public static final String r0(long j2, b33 b33Var) {
        String strJ;
        b33Var.b0(-987700561);
        Context context = (Context) b33Var.k(ch.b);
        Locale locale = ((Configuration) b33Var.k(ch.a)).getLocales().get(0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j3 = jCurrentTimeMillis - j2;
        if (0 > j3 || j3 >= 60001) {
            b33Var.b0(233785107);
            b33Var.q(false);
            String str = DateFormat.getTimeFormat(context).format(new Date(j2));
            if (Math.floorDiv(TimeZone.getDefault().getOffset(jCurrentTimeMillis) + jCurrentTimeMillis, 86400000L) == Math.floorDiv(TimeZone.getDefault().getOffset(j2) + j2, 86400000L)) {
                b33Var.b0(233915896);
                str.getClass();
                strJ = un9.j(R.string.account_auvalys_today, new Object[]{str}, b33Var);
                b33Var.q(false);
            } else {
                b33Var.b0(233972595);
                b33Var.q(false);
                String str2 = new SimpleDateFormat(tt3.o0(new SimpleDateFormat("yyyy", locale).format(new Date(jCurrentTimeMillis)), new SimpleDateFormat("yyyy", locale).format(new Date(j2))) ? "d MMM" : "d MMM yyyy", locale).format(new Date(j2));
                str2.getClass();
                str.getClass();
                strJ = un9.j(R.string.account_auvalys_date_time, new Object[]{str2, str}, b33Var);
            }
        } else {
            strJ = um2.h(b33Var, 233731291, R.string.account_auvalys_just_now, b33Var, false);
        }
        b33Var.q(false);
        return strJ;
    }

    public static final void s(List list, String str, bq bqVar, f13 f13Var, h13 h13Var, lf1 lf1Var, int i2) {
        int i3;
        String str2;
        h13 h13Var2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1924496176);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var2.g(list) : b33Var2.i(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            str2 = str;
            i3 |= b33Var2.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? b33Var2.g(bqVar) : b33Var2.i(bqVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var2.i(f13Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            h13Var2 = h13Var;
            i3 |= b33Var2.i(h13Var2) ? 16384 : 8192;
        } else {
            h13Var2 = h13Var;
        }
        int i4 = i3;
        byte b2 = 0;
        boolean z2 = true;
        if (b33Var2.S(i4 & 1, (i4 & 9363) != 9362)) {
            Context context = (Context) b33Var2.k(ch.b);
            k76 k76Var = (k76) b33Var2.k(i89.a);
            boolean z3 = (i4 & 896) == 256 || ((i4 & 512) != 0 && b33Var2.i(bqVar));
            if ((i4 & 14) != 4 && ((i4 & 8) == 0 || !b33Var2.i(list))) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (z4 || objP == zh0Var) {
                objP = new yb(bqVar, list, (ek1) null, b2);
                b33Var2.k0(objP);
            }
            zq5 zq5VarP = i52.P(he2.X, list, (v13) objP, b33Var2, ((i4 << 3) & 112) | 6);
            String strI = un9.i(R.string.playback_alarm_playlist, b33Var2);
            String strI2 = un9.i(R.string.playback_alarm_ok, b33Var2);
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = new w6((byte) 5);
                b33Var2.k0(objP2);
            }
            b33Var = b33Var2;
            s22.a(strI, null, r55.Y(new d22(strI2, false, false, (f13) objP2, 124)), f13Var, null, false, rw.Y(305220521, new sz7(list, k76Var, str2, h13Var2, zq5VarP, context), b33Var2), b33Var, 1572912 | (i4 & 7168), 48);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new sb(list, str, bqVar, f13Var, h13Var, i2, (byte) 0);
        }
    }

    public static final void t(r51 r51Var, h13 h13Var, f13 f13Var, lf1 lf1Var, int i2) {
        k76 k76Var;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(850199129);
        byte b2 = 2;
        int i3 = i2 | (b33Var.g(r51Var) ? 4 : 2) | (b33Var.i(h13Var) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            Object[] objArr = new Object[0];
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new v40(b2);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) f72.T(objArr, (f13) objP, b33Var, 48);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            d51 d51Var = r51Var.b.c;
            int i4 = d51Var.b;
            b33Var.b0(-1117898240);
            jk4 jk4VarI = r55.I();
            int i5 = d51Var.h;
            int i6 = d51Var.g;
            int i7 = d51Var.f;
            int i8 = d51Var.e;
            int i9 = d51Var.d;
            int i10 = d51Var.c;
            if (i4 > 0) {
                b33Var.b0(104971985);
                e86 e86Var = di3.a;
                k76Var = k76Var2;
                jk4VarI.add(new g76(wl1.g("queue_music", "queue_music"), un9.h(R.plurals.migrate_n_playlists, i4, new Object[]{Integer.valueOf(i4)}, b33Var)));
                z2 = false;
            } else {
                k76Var = k76Var2;
                z2 = false;
                b33Var.b0(-1040735815);
            }
            b33Var.q(z2);
            if (i10 > 0) {
                b33Var.b0(104976128);
                e86 e86Var2 = di3.a;
                jk4VarI.add(new g76(wl1.f(null, "heart"), un9.h(R.plurals.migrate_n_liked, i10, new Object[]{Integer.valueOf(i10)}, b33Var)));
                z3 = false;
            } else {
                z3 = false;
                b33Var.b0(-1040623719);
            }
            b33Var.q(z3);
            if (i9 > 0) {
                b33Var.b0(104979816);
                hl3 hl3Var = tq1.b;
                e86 e86Var3 = di3.a;
                jk4VarI.add(new g76(wl1.f(hl3Var, "library"), un9.h(R.plurals.migrate_n_library, i9, new Object[]{Integer.valueOf(i9)}, b33Var)));
                z4 = false;
            } else {
                z4 = false;
                b33Var.b0(-1040501703);
            }
            b33Var.q(z4);
            if (i8 > 0) {
                b33Var.b0(104983684);
                e86 e86Var4 = di3.a;
                jk4VarI.add(new g76(wl1.f(null, "history"), un9.h(R.plurals.migrate_n_history, i8, new Object[]{Integer.valueOf(i8)}, b33Var)));
                z5 = false;
            } else {
                z5 = false;
                b33Var.b0(-1040385639);
            }
            b33Var.q(z5);
            if (i7 > 0) {
                b33Var.b0(104987459);
                e86 e86Var5 = di3.a;
                jk4VarI.add(new g76(wl1.f(null, "album"), un9.h(R.plurals.migrate_r_albums, i7, new Object[]{Integer.valueOf(i7)}, b33Var)));
                z6 = false;
            } else {
                z6 = false;
                b33Var.b0(-1040269575);
            }
            b33Var.q(z6);
            if (i6 > 0) {
                b33Var.b0(104991239);
                e86 e86Var6 = di3.a;
                jk4VarI.add(new g76(wl1.f(null, "artist"), un9.h(R.plurals.migrate_r_artists, i6, new Object[]{Integer.valueOf(i6)}, b33Var)));
                z7 = false;
            } else {
                z7 = false;
                b33Var.b0(-1040148551);
            }
            b33Var.q(z7);
            if (i5 > 0) {
                b33Var.b0(104995175);
                e86 e86Var7 = di3.a;
                jk4VarI.add(new g76(wl1.f(null, "mic"), un9.h(R.plurals.migrate_r_podcasts, i5, new Object[]{Integer.valueOf(i5)}, b33Var)));
                z8 = false;
            } else {
                z8 = false;
                b33Var.b0(-1040026535);
            }
            b33Var.q(z8);
            jk4 jk4VarA = r55.A(jk4VarI);
            b33Var.q(z8);
            boolean z10 = (i3 & 896) == 256;
            Object objP3 = b33Var.P();
            if (z10 || objP3 == zh0Var) {
                z9 = false;
                objP3 = new w40(f13Var, zq5Var2, (byte) 0);
                b33Var.k0(objP3);
            } else {
                z9 = false;
            }
            rw.a((f13) objP3, z9, rw.Y(-1170586100, new x40(k76Var, r51Var, jk4VarA, zq5Var, h13Var, f13Var, zq5Var2), b33Var), b33Var, 3072);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 6, i2, (Object) r51Var, (Object) h13Var, (Object) f13Var);
        }
    }

    public static final void u(pj8 pj8Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(449780963);
        byte b2 = 2;
        boolean z2 = false;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            up7 up7Var = (up7) pj8Var.getValue();
            boolean zI = b33Var.i(context) | b33Var.h(false);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new e60(context, z2, b2);
                b33Var.k0(objP);
            }
            mj7.S(false, context, (h13) objP, b33Var);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = rr5.a(0.0f);
                b33Var.k0(objP2);
            }
            um umVar = (um) objP2;
            boolean zI2 = b33Var.i(up7Var) | b33Var.i(umVar);
            Object objP3 = b33Var.P();
            if (zI2 || objP3 == zh0Var) {
                objP3 = new ms0(up7Var, umVar, (ek1) null);
                b33Var.k0(objP3);
            }
            mj7.W(b33Var, (v13) objP3, up7Var);
            float fFloatValue = ((Number) umVar.e()).floatValue();
            if (fFloatValue > 0.0f) {
                b33Var.b0(-871517028);
                de0.a(bi1.h(l68.c, p81.c(-4294967296L, fFloatValue), oz.z), b33Var, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(-871329633);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fs0(pj8Var, i2);
        }
    }

    public static final void v(String str, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1817398783);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarY = eh9.Y(bi1.h(rr5.B(k02.N(l68.h(l68.f(rr5.h0(il5.b, 16.0f, 0.0f, 2), 1.0f), 50.0f), aq5Var, 0.0f, 0.0f, b33Var, 54, 6), hk7.b(14.0f)), k76Var.h, oz.z), aq5Var, null, false, null, new zi7(0), f13Var, 12);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            z69.b(str, null, k76Var.j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).k, 0L, hk8.h(17), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var, i3 & 14, 0, 131066);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q40(str, f13Var, i2, (byte) 0);
        }
    }

    public static final ll5 w(lf1 lf1Var, ll5 ll5Var) {
        k76 k76Var = (k76) ((b33) lf1Var).k(i89.a);
        return bi1.g(ll5Var, n69.F(r55.Z(new p81(p81.c(k76Var.h, k76Var.n ? 0.1f : 0.07f)), new p81(0L)), 0.0f, 0.0f, 14));
    }

    public static h91 x(h91 h91Var) {
        yx9 yx9Var = rw.z;
        n85 n85Var = n85.Z;
        if (rr5.I(h91Var.b, 12884901888L)) {
            di7 di7Var = (di7) h91Var;
            yx9 yx9Var2 = di7Var.d;
            if (!C(yx9Var2, yx9Var)) {
                return new di7(di7Var.a, di7Var.h, yx9Var, Z(B((float[]) n85Var.Y, yx9Var2.a(), yx9Var.a()), di7Var.i), di7Var.k, di7Var.n, di7Var.e, di7Var.f, di7Var.g, -1);
            }
        }
        return h91Var;
    }

    public static boolean y(double d2, double d3, double d4) {
        return ((d3 - d2) + 25.132741228718345d) % 6.283185307179586d < ((d4 - d2) + 25.132741228718345d) % 6.283185307179586d;
    }

    public static String z(to1 to1Var, String str, String str2) {
        StringBuilder sb = new StringBuilder("{\"v\":1,\"code\":");
        sb.append(v62.C(to1Var.a, 1L, 10000000L));
        sb.append(",\"name\":");
        String strH0 = h0(40, to1Var.b);
        if (strH0.length() == 0) {
            strH0 = "unknown";
        }
        sb.append(b0(strH0));
        sb.append(",\"pkg\":");
        String strH02 = h0(80, to1Var.c);
        if (strH02.length() == 0) {
            strH02 = "unknown";
        }
        sb.append(b0(strH02));
        sb.append(",\"device\":");
        String strH03 = h0(80, rp8.D0(zp8.K(to1Var.d, '\n', ' ')).toString());
        sb.append(b0(strH03.length() != 0 ? strH03 : "unknown"));
        sb.append(",\"sdk\":");
        sb.append(v62.B(to1Var.e, 1, 99));
        sb.append(",\"thread\":");
        sb.append(b0(str));
        sb.append(",\"at\":");
        long j2 = to1Var.f;
        if (j2 < 0) {
            j2 = 0;
        }
        sb.append(j2);
        sb.append(",\"trace\":");
        if (str2.length() == 0) {
            str2 = "(no details)";
        }
        sb.append(b0(str2));
        sb.append('}');
        return sb.toString();
    }
}
