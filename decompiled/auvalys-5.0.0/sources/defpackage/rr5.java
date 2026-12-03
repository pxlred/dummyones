package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Debug;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.os.Trace;
import android.provider.Settings;
import android.view.View;
import android.widget.Toast;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class rr5 {
    public static hl3 F;
    public static hl3 G;
    public static final ce1 n;
    public static final ce1 o;
    public static final so a = new so(Float.POSITIVE_INFINITY);
    public static final to b = new to(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final uo c = new uo(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final vo d = new vo(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final so e = new so(Float.NEGATIVE_INFINITY);
    public static final to f = new to(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final uo g = new uo(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final vo h = new vo(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final float[][] i = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] j = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] k = {95.047f, 100.0f, 108.883f};
    public static final double[][] l = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[][] m = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};
    public static final ce1 p = new ce1(-1480576269, false, new ie1(23));
    public static final ce1 q = new ce1(1084642076, false, new ie1(24));
    public static final ce1 r = new ce1(842944763, false, new ie1(25));
    public static final ce1 s = new ce1(243874053, false, new ke1(18));
    public static final ce1 t = new ce1(805616804, false, new ke1(19));
    public static final ce1 u = new ce1(-271009148, false, new me1(27));
    public static final ce1 v = new ce1(-1165315060, false, new me1(28));
    public static final ce1 w = new ce1(-323600363, false, new me1(29));
    public static final v02 x = new v02(1.0f, 1.0f);
    public static final double[][] y = {new double[]{0.001200833568784504d, 0.002389694492170889d, 2.795742885861124E-4d}, new double[]{5.891086651375999E-4d, 0.0029785502573438758d, 3.270666104008398E-4d}, new double[]{1.0146692491640572E-4d, 5.364214359186694E-4d, 0.0032979401770712076d}};
    public static final double[][] z = {new double[]{1373.2198709594231d, -1100.4251190754821d, -7.278681089101213d}, new double[]{-271.815969077903d, 559.6580465940733d, -32.46047482791194d}, new double[]{1.9622899599665666d, -57.173814538844006d, 308.7233197812385d}};
    public static final double[] A = {0.2126d, 0.7152d, 0.0722d};
    public static final double[] B = {0.015176349177441876d, 0.045529047532325624d, 0.07588174588720938d, 0.10623444424209313d, 0.13658714259697685d, 0.16693984095186062d, 0.19729253930674434d, 0.2276452376616281d, 0.2579979360165119d, 0.28835063437139563d, 0.3188300904430532d, 0.350925934958123d, 0.3848314933096426d, 0.42057480301049466d, 0.458183274052838d, 0.4976837250274023d, 0.5391024159806381d, 0.5824650784040898d, 0.6277969426914107d, 0.6751227633498623d, 0.7244668422128921d, 0.775853049866786d, 0.829304845476233d, 0.8848452951698498d, 0.942497089126609d, 1.0022825574869039d, 1.0642236851973577d, 1.1283421258858297d, 1.1946592148522128d, 1.2631959812511864d, 1.3339731595349034d, 1.407011200216447d, 1.4823302800086415d, 1.5599503113873272d, 1.6398909516233677d, 1.7221716113234105d, 1.8068114625156377d, 1.8938294463134073d, 1.9832442801866852d, 2.075074464868551d, 2.1693382909216234d, 2.2660538449872063d, 2.36523901573795d, 2.4669114995532007d, 2.5710888059345764d, 2.6777882626779785d, 2.7870270208169257d, 2.898822059350997d, 3.0131901897720907d, 3.1301480604002863d, 3.2497121605402226d, 3.3718988244681087d, 3.4967242352587946d, 3.624204428461639d, 3.754355295633311d, 3.887192587735158d, 4.022731918402185d, 4.160988767090289d, 4.301978482107941d, 4.445716283538092d, 4.592217266055746d, 4.741496401646282d, 4.893568542229298d, 5.048448422192488d, 5.20615066083972d, 5.3666897647573375d, 5.5300801301023865d, 5.696336044816294d, 5.865471690767354d, 6.037501145825082d, 6.212438385869475d, 6.390297286737924d, 6.571091626112461d, 6.7548350853498045d, 6.941541251256611d, 7.131223617812143d, 7.323895587840543d, 7.5195704746346665d, 7.7182615035334345d, 7.919981813454504d, 8.124744458384042d, 8.332562408825165d, 8.543448553206703d, 8.757415699253682d, 8.974476575321063d, 9.194643831691977d, 9.417930041841839d, 9.644347703669503d, 9.873909240696694d, 10.106627003236781d, 10.342513269534024d, 10.58158024687427d, 10.8238400726681d, 11.069304815507364d, 11.317986476196008d, 11.569896988756009d, 11.825048221409341d, 12.083451977536606d, 12.345119996613247d, 12.610063955123938d, 12.878295467455942d, 13.149826086772048d, 13.42466730586372d, 13.702830557985108d, 13.984327217668513d, 14.269168601521828d, 14.55736596900856d, 14.848930523210871d, 15.143873411576273d, 15.44220572664832d, 15.743938506781891d, 16.04908273684337d, 16.35764934889634d, 16.66964922287304d, 16.985093187232053d, 17.30399201960269d, 17.62635644741625d, 17.95219714852476d, 18.281524751807332d, 18.614349837764564d, 18.95068293910138d, 19.290534541298456d, 19.633915083172692d, 19.98083495742689d, 20.331304511189067d, 20.685334046541502d, 21.042933821039977d, 21.404114048223256d, 21.76888489811322d, 22.137256497705877d, 22.50923893145328d, 22.884842241736916d, 23.264076429332462d, 23.6469514538663d, 24.033477234264016d, 24.42366364919083d, 24.817520537484558d, 25.21505769858089d, 25.61628489293138d, 26.021211842414342d, 26.429848230738664d, 26.842203703840827d, 27.258287870275353d, 27.678110301598522d, 28.10168053274597d, 28.529008062403893d, 28.96010235337422d, 29.39497283293396d, 29.83362889318845d, 30.276079891419332d, 30.722335150426627d, 31.172403958865512d, 31.62629557157785d, 32.08401920991837d, 32.54558406207592d, 33.010999283389665d, 33.4802739966603d, 33.953417292456834d, 34.430438229418264d, 34.911345834551085d, 35.39614910352207d, 35.88485700094671d, 36.37747846067349d, 36.87402238606382d, 37.37449765026789d, 37.87891309649659d, 38.38727753828926d, 38.89959975977785d, 39.41588851594697d, 39.93615253289054d, 40.460400508064545d, 40.98864111053629d, 41.520882981230194d, 42.05713473317016d, 42.597404951718396d, 43.141702194811224d, 43.6900349931913d, 44.24241185063697d, 44.798841244188324d, 45.35933162437017d, 45.92389141541209d, 46.49252901546552d, 47.065252796817916d, 47.64207110610409d, 48.22299226451468d, 48.808024568002054d, 49.3971762874833d, 49.9904556690408d, 50.587870934119984d, 51.189430279724725d, 51.79514187861014d, 52.40501387947288d, 53.0190544071392d, 53.637271562750364d, 54.259673423945976d, 54.88626804504493d, 55.517063457223934d, 56.15206766869424d, 56.79128866487574d, 57.43473440856916d, 58.08241284012621d, 58.734331877617365d, 59.39049941699807d, 60.05092333227251d, 60.715611475655585d, 61.38457167773311d, 62.057811747619894d, 62.7353394731159d, 63.417162620860914d, 64.10328893648692d, 64.79372614476921d, 65.48848194977529d, 66.18756403501224d, 66.89098006357258d, 67.59873767827808d, 68.31084450182222d, 69.02730813691093d, 69.74813616640164d, 70.47333615344107d, 71.20291564160104d, 71.93688215501312d, 72.67524319850172d, 73.41800625771542d, 74.16517879925733d, 74.9167682708136d, 75.67278210128072d, 76.43322770089146d, 77.1981124613393d, 77.96744375590167d, 78.74122893956174d, 79.51947534912904d, 80.30219030335869d, 81.08938110306934d, 81.88105503125999d, 82.67721935322541d, 83.4778813166706d, 84.28304815182372d, 85.09272707154808d, 85.90692527145302d, 86.72564993000343d, 87.54890820862819d, 88.3767072518277d, 89.2090541872801d, 90.04595612594655d, 90.88742016217518d, 91.73345337380438d, 92.58406282226491d, 93.43925555268066d, 94.29903859396902d, 95.16341895893969d, 96.03240364439274d, 96.9059996312159d, 97.78421388448044d, 98.6670533535366d, 99.55452497210776d};
    public static final qc7 C = new qc7(0.0f, 0.0f, 10.0f, 10.0f);
    public static final Object D = new Object();
    public static final jm8 E = new jm8((byte) 16);

    static {
        byte b2 = 22;
        n = new ce1(-1514538447, false, new je1(b2));
        o = new ce1(-1748481166, false, new ie1(b2));
    }

    public static double A(double d2) {
        double dPow = Math.pow(Math.abs(d2), 0.42d);
        return (((d2 < 0.0d ? -1 : d2 == 0.0d ? 0 : 1) * 400.0d) * dPow) / (dPow + 27.13d);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File A0(Context context, Thread thread, String str) {
        mo1 mo1VarH;
        Object tg7Var;
        long longVersionCode;
        File file;
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        try {
            file = new File(new File(filesDir, "crash"), "consent.txt");
        } catch (Exception unused) {
        }
        if (!file.isFile() || file.length() > 64) {
            mo1VarH = null;
        } else {
            zh0 zh0Var = mo1.X;
            String strA0 = kp2.A0(file, cx0.a);
            zh0Var.getClass();
            mo1VarH = zh0.h(strA0);
        }
        if (mo1VarH == null) {
            mo1VarH = mo1.Y;
        }
        if (mo1VarH == mo1.h0) {
            return null;
        }
        int i2 = 0;
        try {
            tg7Var = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        PackageInfo packageInfo = (PackageInfo) tg7Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            longVersionCode = packageInfo != null ? packageInfo.getLongVersionCode() : 0L;
        } else if (packageInfo != null) {
            longVersionCode = packageInfo.versionCode;
        }
        String str2 = packageInfo != null ? packageInfo.versionName : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        String packageName = context.getPackageName();
        packageName.getClass();
        String string = rp8.D0(Build.MANUFACTURER + " " + Build.MODEL).toString();
        String name = thread.getName();
        name.getClass();
        to1 to1Var = new to1(longVersionCode, str3, packageName, string, i3, name, jCurrentTimeMillis, str);
        gd7 gd7Var = jp1.a;
        String strReplace = name.replace('\n', ' ');
        strReplace.getClass();
        String strReplace2 = strReplace.replace('\r', ' ');
        strReplace2.getClass();
        String string2 = rp8.D0(y06.h0(80, rp8.D0(rp8.m0(jp1.c("Thread: ".concat(strReplace2)), "Thread:")).toString())).toString();
        if (string2.length() == 0) {
            string2 = "unknown";
        }
        String strC = jp1.c(y06.I(96000, rp8.e0(str) ? "(no details)" : str));
        gd7 gd7Var2 = wo1.a;
        strC.getClass();
        if (strC.length() != 0) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = rp8.r0(strC, new char[]{'\n'}).iterator();
                boolean z2 = true;
                while (it.hasNext()) {
                    String strG0 = rp8.G0((String) it.next(), '\r');
                    if (rp8.e0(strG0) || wo1.a.d(strG0) || wo1.b.d(strG0)) {
                        arrayList.add(strG0);
                    } else {
                        String strA = wo1.a(strG0, z2);
                        if (strA != null) {
                            arrayList.add(strA);
                        } else if (z2) {
                            strA = "[text removed]";
                            arrayList.add(strA);
                        }
                    }
                    z2 = false;
                }
                strC = i81.Q0(arrayList, "\n", null, null, null, 62);
            } catch (Exception unused2) {
                strC = "[text removed]";
            }
        }
        int iMax = 24000;
        String strZ = y06.z(to1Var, string2, y06.I(24000, strC));
        while (y06.m0(strZ) > 32000) {
            int i4 = i2 + 1;
            if (i2 < 6) {
                iMax = Math.max(1000, (iMax - (y06.m0(strZ) - 32000)) - 200);
                strZ = y06.z(to1Var, string2, y06.I(iMax, strC));
                i2 = i4;
            }
        }
        try {
            File file2 = new File(filesDir, "crash");
            file2.mkdirs();
            long j2 = jCurrentTimeMillis;
            while (true) {
                if (!new File(file2, mj7.M0(j2)).exists()) {
                    if (!new File(file2, mj7.M0(j2) + ".sending").exists()) {
                        break;
                    }
                }
                j2++;
            }
            File file3 = new File(file2, mj7.M0(j2));
            kp2.B0(file3, strZ, cx0.a);
            try {
                mj7.N0(filesDir, jCurrentTimeMillis);
            } catch (Exception unused3) {
            }
            if (file3.exists()) {
                return file3;
            }
            return null;
        } catch (Exception unused4) {
            return null;
        }
    }

    public static final ll5 B(ll5 ll5Var, p08 p08Var) {
        return yd5.D(ll5Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, p08Var, true, 1042431);
    }

    public static final ll5 C(ll5 ll5Var) {
        return yd5.D(ll5Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 1044479);
    }

    public static final float D(long j2, long j3) {
        return Math.min(Float.intBitsToFloat((int) (j3 >> 32)) / Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)) / Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final lj3 E(ni0 ni0Var, float f2) {
        int iCeil = ((int) Math.ceil(f2)) * 2;
        ti tiVarE = v62.b;
        wf wfVar = v62.c;
        lt0 lt0Var = v62.d;
        if (tiVarE == null || wfVar == null) {
            tiVarE = y12.e(iCeil, iCeil, 1);
            v62.b = tiVarE;
            Canvas canvas = xf.a;
            wfVar = new wf();
            wfVar.a = new Canvas(tt3.p0(tiVarE));
            v62.c = wfVar;
        } else {
            Bitmap bitmap = tiVarE.a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
            }
        }
        ti tiVar = tiVarE;
        wf wfVar2 = wfVar;
        if (lt0Var == null) {
            lt0Var = new lt0();
            v62.d = lt0Var;
        }
        lt0 lt0Var2 = lt0Var;
        kt0 kt0Var = lt0Var2.X;
        y64 layoutDirection = ni0Var.X.getLayoutDirection();
        Bitmap bitmap2 = tiVar.a;
        float width = bitmap2.getWidth();
        float height = bitmap2.getHeight();
        r02 r02Var = kt0Var.a;
        y64 y64Var = kt0Var.b;
        it0 it0Var = kt0Var.c;
        long j2 = kt0Var.d;
        kt0Var.a = ni0Var;
        kt0Var.b = layoutDirection;
        kt0Var.c = wfVar2;
        kt0Var.d = (Float.floatToRawIntBits(width) << 32) | (Float.floatToRawIntBits(height) & 4294967295L);
        wfVar2.i();
        n92.I0(lt0Var2, -72057594037927936L, 0L, lt0Var2.b(), 0.0f, null, 0, 58);
        n92.I0(lt0Var2, -72057594037927936L, 0L, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), 0.0f, null, 0, 120);
        n92.X0(lt0Var2, -72057594037927936L, f2, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), 0.0f, null, 0, 120);
        wfVar2.q();
        kt0Var.a = r02Var;
        kt0Var.b = y64Var;
        kt0Var.c = it0Var;
        kt0Var.d = j2;
        return tiVar;
    }

    public static void F(Context context, String str) {
        File fileH = H(context);
        Iterator it = r55.Z(str.concat(".png"), str.concat(".orig.png"), str.concat(".orig.jpg"), str.concat(".mask")).iterator();
        while (it.hasNext()) {
            new File(fileH, (String) it.next()).delete();
        }
    }

    public static int G(double d2) {
        double d3 = d2 / 100.0d;
        int iRound = (int) Math.round((d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d);
        if (iRound < 0) {
            return 0;
        }
        if (iRound > 255) {
            return 255;
        }
        return iRound;
    }

    public static File H(Context context) {
        File file = new File(context.getFilesDir(), "poster_stickers");
        file.mkdirs();
        return file;
    }

    public static final boolean I(long j2, long j3) {
        return j2 == j3;
    }

    public static wa J(int i2) {
        Object next;
        Iterator it = wa.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((wa) next).a == i2) {
                break;
            }
        }
        return (wa) next;
    }

    public static final yp5 K(sw7 sw7Var, h13 h13Var) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            qw7 qw7VarA = sw7Var.a();
            p74 p74Var = qw7VarA.c;
            if (p74Var.I() && p74Var.H()) {
                qc7 qc7VarG = qw7VarA.g();
                yp5 yp5Var = new yp5(48);
                tc7 tc7Var = new tc7((byte) 2);
                tc7Var.J(x32.M(qc7VarG));
                N(h13Var, yp5Var, new tc7((byte) 2), tc7Var, qw7VarA, qw7VarA, false);
                return yp5Var;
            }
            yp5 yp5Var2 = ls3.a;
            yp5Var2.getClass();
            return yp5Var2;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void L(h13 h13Var, yp5 yp5Var, tc7 tc7Var, tc7 tc7Var2, qw7 qw7Var, qw7 qw7Var2, boolean z2) {
        boolean z3;
        tc7 tc7Var3 = tc7Var;
        Region region = (Region) tc7Var3.Y;
        tc7 tc7Var4 = tc7Var2;
        Region region2 = (Region) tc7Var4.Y;
        p74 p74Var = qw7Var2.c;
        lw7 lw7Var = qw7Var2.d;
        p74 p74Var2 = qw7Var2.c;
        if (!p74Var.I() || !p74Var2.H() || region2.isEmpty()) {
            if (qw7Var2.n()) {
                M(yp5Var, qw7Var, qw7Var2, z2);
                return;
            }
            return;
        }
        qc7 qc7VarM = qw7Var2.m();
        if (qc7VarM.g()) {
            b02 b02VarF = qw7Var2.f();
            if (b02VarF == null) {
                lq3 lq3Var = (lq3) p74Var2.J0.d;
                qc7VarM = w02.T(lq3Var).k0(lq3Var, false);
            } else {
                kl5 kl5Var = ((kl5) b02VarF).X;
                Object objG = lw7Var.X.g(kw7.b);
                if (objG == null) {
                    objG = null;
                }
                qc7VarM = y32.z(kl5Var, objG != null, false);
            }
        }
        qs3 qs3VarM = x32.M(qc7VarM);
        tc7Var3.J(qs3VarM);
        if (z2) {
            z3 = true;
        } else {
            if (lw7Var.Z) {
                if (lw7Var.X.c(tw7.q)) {
                }
            }
            z3 = false;
        }
        if (region.op(region2, Region.Op.INTERSECT)) {
            int i2 = qw7Var2.f;
            if (i2 == qw7Var.f) {
                i2 = -1;
            }
            Rect bounds = region.getBounds();
            yp5Var.i(i2, new sa(qw7Var2, new qs3(bounds.left, bounds.top, bounds.right, bounds.bottom), z3));
            List listI = qw7Var2.i((4 & 1) != 0 ? !qw7Var2.b : false, (4 & 2) == 0);
            int size = listI.size() - 1;
            while (-1 < size) {
                if (!((Boolean) h13Var.b(listI.get(size))).booleanValue()) {
                    L(h13Var, yp5Var, tc7Var3, tc7Var4, qw7Var, (qw7) listI.get(size), z3);
                }
                size--;
                tc7Var3 = tc7Var;
                tc7Var4 = tc7Var2;
            }
            if (W(qw7Var2)) {
                region2.op(qs3VarM.a, qs3VarM.b, qs3VarM.c, qs3VarM.d, Region.Op.DIFFERENCE);
            }
        }
    }

    public static final void M(yp5 yp5Var, qw7 qw7Var, qw7 qw7Var2, boolean z2) {
        p74 p74Var;
        qw7 qw7VarL = qw7Var2.l();
        qc7 qc7VarG = (qw7VarL == null || (p74Var = qw7VarL.c) == null || !p74Var.I()) ? C : qw7VarL.g();
        int i2 = qw7Var2.f;
        if (i2 == qw7Var.f) {
            i2 = -1;
        }
        yp5Var.i(i2, new sa(qw7Var2, x32.M(qc7VarG), z2));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void N(h13 h13Var, yp5 yp5Var, tc7 tc7Var, tc7 tc7Var2, qw7 qw7Var, qw7 qw7Var2, boolean z2) {
        boolean z3;
        boolean z4;
        qc7 qc7VarZ;
        boolean z5;
        yv5 yv5VarD;
        h13 h13Var2 = h13Var;
        int i2 = qw7Var.f;
        Region region = (Region) tc7Var.Y;
        tc7 tc7Var3 = tc7Var2;
        Region region2 = (Region) tc7Var3.Y;
        p74 p74Var = qw7Var2.c;
        p74 p74Var2 = qw7Var2.c;
        lw7 lw7Var = qw7Var2.d;
        int i3 = qw7Var2.f;
        boolean z6 = (p74Var.I() && p74Var2.H()) ? false : true;
        if (!region2.isEmpty() || i3 == i2) {
            if (!z6 || qw7Var2.n()) {
                qs3 qs3VarM = x32.M(qw7Var2.m());
                tc7Var.J(qs3VarM);
                if (i3 == i2) {
                    i3 = -1;
                }
                if (z2) {
                    z3 = true;
                } else {
                    if (lw7Var.Z) {
                        if (lw7Var.X.c(tw7.q)) {
                        }
                    }
                    z3 = false;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    boolean z7 = z3;
                    if (qw7Var2.n()) {
                        M(yp5Var, qw7Var, qw7Var2, z2);
                        return;
                    } else {
                        if (i3 == -1) {
                            Rect bounds = region.getBounds();
                            yp5Var.i(i3, new sa(qw7Var2, new qs3(bounds.left, bounds.top, bounds.right, bounds.bottom), z7));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                yp5Var.i(i3, new sa(qw7Var2, new qs3(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom), z3));
                List listI = qw7Var2.i((4 & 1) != 0 ? !qw7Var2.b : false, (4 & 2) == 0);
                if (lw7Var.Z) {
                    qw7 qw7VarL = qw7Var2.l();
                    while (true) {
                        if (qw7VarL == null) {
                            qw7VarL = null;
                            break;
                        }
                        tq5 tq5Var = qw7VarL.d.X;
                        if (tq5Var.c(tw7.x) || tq5Var.c(tw7.w)) {
                            break;
                        } else {
                            qw7VarL = qw7VarL.l();
                        }
                    }
                    if (qw7VarL == null) {
                        z4 = false;
                        if (z4) {
                            Object obj = null;
                            tc7 tc7Var4 = new tc7((byte) 2);
                            b02 b02VarF = qw7Var2.f();
                            if (b02VarF == null) {
                                lq3 lq3Var = (lq3) p74Var2.J0.d;
                                qc7VarZ = w02.T(lq3Var).k0(lq3Var, false);
                            } else {
                                kl5 kl5Var = ((kl5) b02VarF).X;
                                Object objG = lw7Var.X.g(kw7.b);
                                if (objG != null) {
                                    obj = objG;
                                }
                                qc7VarZ = y32.z(kl5Var, obj != null, false);
                            }
                            tc7Var4.J(x32.M(qc7VarZ));
                            int size = listI.size() - 1;
                            while (-1 < size) {
                                if (((Boolean) h13Var2.b(listI.get(size))).booleanValue()) {
                                    z5 = z3;
                                } else {
                                    z5 = z3;
                                    L(h13Var2, yp5Var, new tc7((byte) 2), tc7Var4, qw7Var, (qw7) listI.get(size), z5);
                                }
                                size--;
                                z3 = z5;
                            }
                        } else {
                            boolean z8 = z3;
                            int size2 = listI.size() - 1;
                            while (-1 < size2) {
                                if (!((Boolean) h13Var2.b(listI.get(size2))).booleanValue()) {
                                    N(h13Var2, yp5Var, tc7Var, tc7Var3, qw7Var, (qw7) listI.get(size2), z8);
                                }
                                size2--;
                                h13Var2 = h13Var;
                                tc7Var3 = tc7Var2;
                                z8 = z8;
                            }
                        }
                    } else {
                        yv5 yv5VarD2 = qw7Var2.d();
                        if (yv5VarD2 == null) {
                            yv5VarD2 = null;
                            yv5VarD = qw7VarL.d();
                            if (yv5VarD == null) {
                                yv5VarD = null;
                                if (yv5VarD2 == null && yv5VarD != null) {
                                    qc7 qc7VarK0 = yv5VarD.k0(yv5VarD2, false);
                                    z4 = !qc7VarK0.equals(qc7VarK0.f(n62.k(0L, y32.e0(yv5VarD.Z))));
                                }
                                if (z4) {
                                }
                            } else {
                                if (!yv5VarD.A1().r0) {
                                    yv5VarD = null;
                                }
                                if (yv5VarD == null) {
                                }
                                if (yv5VarD2 == null) {
                                    z4 = false;
                                    if (z4) {
                                    }
                                }
                            }
                        } else {
                            if (!yv5VarD2.A1().r0) {
                                yv5VarD2 = null;
                            }
                            if (yv5VarD2 == null) {
                            }
                            yv5VarD = qw7VarL.d();
                            if (yv5VarD == null) {
                            }
                        }
                    }
                }
                if (W(qw7Var2)) {
                    region2.op(qs3VarM.a, qs3VarM.b, qs3VarM.c, qs3VarM.d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final hl3 O() {
        hl3 hl3Var = G;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Bedtime", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new d96(11.65f, 3.46f));
        arrayList.add(new i96(0.27f, -0.71f, -0.36f, -1.45f, -1.12f, -1.34f));
        arrayList.add(new i96(-5.52f, 0.8f, -9.47f, 6.07f, -8.34f, 11.88f));
        arrayList.add(new i96(0.78f, 4.02f, 4.09f, 7.21f, 8.14f, 7.87f));
        arrayList.add(new i96(3.74f, 0.61f, 7.16f, -0.87f, 9.32f, -3.44f));
        arrayList.add(new i96(0.48f, -0.57f, 0.19f, -1.48f, -0.55f, -1.62f));
        arrayList.add(new a96(13.08f, 15.66f, 9.42f, 9.27f, 11.65f, 3.46f));
        arrayList.add(z86.c);
        gl3.c(gl3Var, arrayList, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        G = hl3VarD;
        return hl3VarD;
    }

    public static final Object P(x75 x75Var) {
        Object objZ = x75Var.Z();
        d74 d74Var = objZ instanceof d74 ? (d74) objZ : null;
        if (d74Var != null) {
            return d74Var.s0;
        }
        return null;
    }

    public static final b89 Q(int i2, lf1 lf1Var) {
        rh9 rh9Var = ((h75) ((b33) lf1Var).k(j75.b)).b;
        return i2 == 3 ? rh9Var.a : i2 == 4 ? rh9Var.b : i2 == 5 ? rh9Var.c : i2 == 6 ? rh9Var.d : i2 == 7 ? rh9Var.e : i2 == 8 ? rh9Var.f : i2 == 12 ? rh9Var.g : i2 == 13 ? rh9Var.h : i2 == 14 ? rh9Var.i : i2 == 0 ? rh9Var.j : i2 == 1 ? rh9Var.k : i2 == 2 ? rh9Var.l : i2 == 9 ? rh9Var.m : i2 == 10 ? rh9Var.n : i2 == 11 ? rh9Var.o : i2 == 18 ? rh9Var.p : i2 == 19 ? rh9Var.q : i2 == 20 ? rh9Var.r : i2 == 21 ? rh9Var.s : i2 == 22 ? rh9Var.t : i2 == 23 ? rh9Var.u : i2 == 27 ? rh9Var.v : i2 == 28 ? rh9Var.w : i2 == 29 ? rh9Var.x : i2 == 15 ? rh9Var.y : i2 == 16 ? rh9Var.z : i2 == 17 ? rh9Var.A : i2 == 24 ? rh9Var.B : i2 == 25 ? rh9Var.C : i2 == 26 ? rh9Var.D : rh9Var.j;
    }

    public static double R(double[] dArr) {
        dArr.getClass();
        double[] dArrE0 = o42.e0(dArr, y);
        double dA = A(dArrE0[0]);
        double dA2 = A(dArrE0[1]);
        double dA3 = A(dArrE0[2]);
        return Math.atan2(fo0.c(dA3, 2.0d, dA + dA2, 9.0d), ((((-12.0d) * dA2) + (dA * 11.0d)) + dA3) / 11.0d);
    }

    public static int S(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z2 = f5 > 0.008856452f;
        float f6 = z2 ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z2) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = k;
        return ea1.c(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static double T(double d2) {
        double dAbs = Math.abs(d2);
        return Math.pow(Math.max(0.0d, (27.13d * dAbs) / (400.0d - dAbs)), 2.380952380952381d) * (d2 < 0.0d ? -1 : d2 == 0.0d ? 0 : 1);
    }

    public static boolean U(double d2) {
        return 0.0d <= d2 && d2 <= 100.0d;
    }

    public static final boolean V(qw7 qw7Var) {
        yv5 yv5VarD = qw7Var.d();
        tq5 tq5Var = qw7Var.d.X;
        return (yv5VarD != null ? yv5VarD.J1() : false) || tq5Var.c(tw7.q) || tq5Var.c(tw7.p);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean W(qw7 qw7Var) {
        if (!V(qw7Var)) {
            lw7 lw7Var = qw7Var.d;
            if (lw7Var.Z) {
                return true;
            }
            tq5 tq5Var = lw7Var.X;
            Object[] objArr = tq5Var.b;
            Object[] objArr2 = tq5Var.c;
            long[] jArr = tq5Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                int i5 = (i2 << 3) + i4;
                                Object obj = objArr[i5];
                                Object obj2 = objArr2[i5];
                                if (((vw7) obj).c) {
                                    return true;
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return false;
    }

    public static final yi8 X(im1 im1Var, zl1 zl1Var, lm1 lm1Var, v13 v13Var) {
        zl1 zl1VarD0 = dt1.d0(im1Var, zl1Var);
        lm1Var.getClass();
        yi8 dc4Var = lm1Var == lm1.Y ? new dc4(zl1VarD0, v13Var) : new yi8(zl1VarD0, true);
        dc4Var.s0(lm1Var, dc4Var, v13Var);
        return dc4Var;
    }

    public static yi8 Y(im1 im1Var, zl1 zl1Var, lm1 lm1Var, v13 v13Var, int i2) {
        if ((i2 & 1) != 0) {
            zl1Var = de2.X;
        }
        if ((i2 & 2) != 0) {
            lm1Var = lm1.X;
        }
        return X(im1Var, zl1Var, lm1Var, v13Var);
    }

    public static final ll5 Z(ll5 ll5Var, Object obj) {
        return ll5Var.c(new c74(obj));
    }

    public static um a(float f2) {
        return new um(Float.valueOf(f2), mj7.n, Float.valueOf(0.01f), 8);
    }

    public static float a0(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final void b(boolean z2, ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        ll5 ll5Var2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-2003455584);
        byte b2 = 4;
        int i3 = (b33Var2.h(z2) ? 4 : 2) | i2 | (b33Var2.g(ll5Var) ? 32 : 16);
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            Object objP = b33Var2.P();
            byte b3 = 6;
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new n15(b3);
                b33Var2.k0(objP);
            }
            vf2 vf2VarA = qf2.h((h13) objP).a(qf2.c(null, 0.0f, 3));
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = new n15(b3);
                b33Var2.k0(objP2);
            }
            ll5Var2 = ll5Var;
            b33Var = b33Var2;
            mj7.G(z2, j0(ll5Var, 0.0f, 0.0f, 0.0f, 16.0f, 7), vf2VarA, qf2.i((h13) objP2).a(qf2.d(null, 0.0f, 3)), null, rw.Y(140873160, new ib3(ce1Var, b2), b33Var2), b33Var, (i3 & 14) | 200064);
        } else {
            ll5Var2 = ll5Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new je(z2, ll5Var2, ce1Var, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [tg7] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList] */
    public static ArrayList b0(Context context) {
        ?? tg7Var;
        ArrayList arrayList;
        context.getClass();
        synchronized (D) {
            try {
                JSONArray jSONArray = new JSONArray(kp2.A0(new File(H(context), "index.json"), cx0.a));
                int length = jSONArray.length();
                tg7Var = new ArrayList(length);
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String string = jSONObject.getString("id");
                    string.getClass();
                    tg7Var.add(new gm8(string, jSONObject.optLong("at")));
                }
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            ge2 ge2Var = ge2.X;
            boolean z2 = tg7Var instanceof tg7;
            ge2 ge2Var2 = tg7Var;
            if (z2) {
                ge2Var2 = ge2Var;
            }
            arrayList = new ArrayList();
            for (Object obj : ge2Var2) {
                if (new File(H(context), ((gm8) obj).a + ".png").isFile()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public static hg0 c(int i2, xf0 xf0Var, h13 h13Var, int i3) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        int i4 = i3 & 2;
        xf0 xf0Var2 = xf0.X;
        if (i4 != 0) {
            xf0Var = xf0Var2;
        }
        if ((i3 & 4) != 0) {
            h13Var = null;
        }
        if (i2 == -2) {
            if (xf0Var != xf0Var2) {
                return new yg1(1, xf0Var, h13Var);
            }
            rv0.j.getClass();
            return new hg0(qv0.b, h13Var);
        }
        if (i2 != -1) {
            return i2 != 0 ? i2 != Integer.MAX_VALUE ? xf0Var == xf0Var2 ? new hg0(i2, h13Var) : new yg1(i2, xf0Var, h13Var) : new hg0(Integer.MAX_VALUE, h13Var) : xf0Var == xf0Var2 ? new hg0(0, h13Var) : new yg1(1, xf0Var, h13Var);
        }
        if (xf0Var == xf0Var2) {
            return new yg1(1, xf0.Y, h13Var);
        }
        qi0.n("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }

    public static Bitmap c0(Context context, String str) {
        Object tg7Var;
        str.getClass();
        try {
            tg7Var = BitmapFactory.decodeFile(new File(H(context), str.concat(".png")).getAbsolutePath());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        return (Bitmap) tg7Var;
    }

    public static final void d(iy5 iy5Var, qd qdVar, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1090171650);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(iy5Var) : b33Var.i(iy5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(qdVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(ce1Var) ? 256 : 128;
        }
        boolean z2 = true;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            boolean z3 = (i3 & 112) == 32;
            if ((i3 & 14) != 4 && ((i3 & 8) == 0 || !b33Var.g(iy5Var))) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object objP = b33Var.P();
            if (z4 || objP == kf1.a) {
                objP = new n83(qdVar, iy5Var);
                b33Var.k0(objP);
            }
            mk.a((n83) objP, null, new wo6(false, xs7.X, false, 1920), ce1Var, b33Var, ((i3 << 3) & 7168) | 384, 2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) iy5Var, (Object) qdVar, (w13) ce1Var, i2, (byte) 1);
        }
    }

    public static final void d0(or5 or5Var, vt8 vt8Var) {
        if (a52.h0(qr5.l0, or5Var, vt8Var) != jm1.X) {
            a52.N(vt8Var).u(dj9.a);
        }
    }

    public static final void e(q15 q15Var, lf1 lf1Var, int i2) {
        long jC;
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(863459650);
        int i4 = (b33Var.g(q15Var) ? 4 : 2) | i2;
        if (b33Var.S(i4 & 1, (i4 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean z2 = ((ez4) b33Var.k(i89.c)).a;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                float[] fArr = new float[10];
                for (int i5 = 0; i5 < 10; i5++) {
                    fArr[i5] = (y57.Y.c() * 0.5f) + 0.25f;
                }
                b33Var.k0(fArr);
                objP = fArr;
            }
            float[] fArr2 = (float[]) objP;
            up3 up3VarL = k02.l(k02.P("shimmer", b33Var, 0), 0.0f, 1.0f, rw.J(rw.h0(1300, 0, ec2.c, 2), ve7.X, 0L, 4), "phase", b33Var, 29112, 0);
            if (z2) {
                boolean z3 = k76Var.n;
                long j2 = k76Var.h;
                jC = z3 ? p81.c(k75.Z(-4294967296L, j2, 0.22f), 0.55f) : p81.c(k75.Z(-72057594037927936L, j2, 0.35f), 0.26f);
            } else {
                jC = k76Var.c;
            }
            ll5 ll5VarJ0 = j0(l68.c, 0.0f, 100.0f, 0.0f, 0.0f, 13);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new n15((byte) 7);
                b33Var.k0(objP2);
            }
            ll5 ll5VarC = yd5.C(ll5VarJ0, (h13) objP2);
            boolean zG = ((i4 & 14) == 4) | b33Var.g(up3VarL) | b33Var.i(fArr2) | b33Var.f(jC) | b33Var.h(z2);
            Object objP3 = b33Var.P();
            if (zG || objP3 == zh0Var) {
                i3 = 0;
                c25 c25Var = new c25(up3VarL, fArr2, q15Var, jC, z2);
                b33Var.k0(c25Var);
                objP3 = c25Var;
            } else {
                i3 = 0;
            }
            de0.a(y06.K(ll5VarC, (h13) objP3), b33Var, i3);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w0(q15Var, i2, (byte) 29);
        }
    }

    public static final ll5 e0(ll5 ll5Var, x46 x46Var) {
        return ll5Var.c(new y46(x46Var));
    }

    public static final void f(th6 th6Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        int i3;
        th6 th6Var2;
        ll5 ll5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1375452307);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        byte b2 = 18;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            e86 e86Var = w05.a;
            boolean zA = w05.a();
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new bv4((byte) 13);
                b33Var.k0(objP);
            }
            th6Var2 = th6Var;
            ll5Var2 = ll5Var;
            g(th6Var2, ll5Var2, zA, (f13) objP, 0L, b33Var, (i3 & 14) | 3080 | (i3 & 112));
        } else {
            th6Var2 = th6Var;
            ll5Var2 = ll5Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(th6Var2, ll5Var2, i2, b2);
        }
    }

    public static final ll5 f0(ll5 ll5Var, float f2) {
        return ll5Var.c(new v46(f2, f2, f2, f2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0250 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x065a A[LOOP:0: B:258:0x0652->B:260:0x065a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x07df  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x090f  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0923 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0a00  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0a13  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0a79  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x066d A[EDGE_INSN: B:392:0x066d->B:261:0x066d BREAK  A[LOOP:0: B:258:0x0652->B:260:0x065a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cf  */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(final th6 th6Var, final ll5 ll5Var, final boolean z2, final f13 f13Var, long j2, lf1 lf1Var, final int i2) {
        int i3;
        long j3;
        b33 b33Var;
        zb7 zb7VarU;
        v13 v13Var;
        int i4;
        long j4;
        Boolean bool;
        boolean z3;
        boolean z4;
        u38 u38Var;
        boolean z5;
        rc8 rc8Var;
        boolean zG;
        Object obj;
        zq5 zq5Var;
        boolean zG2;
        Object obj2;
        boolean zG3;
        Object obj3;
        Long l2;
        final t tVar;
        bq bqVar;
        long j5;
        int i5;
        boolean z6;
        Context context;
        boolean zH;
        Object obj4;
        Object objP;
        final v05[] v05VarArr;
        boolean zH2;
        Object obj5;
        boolean zI;
        Object obj6;
        Object objP2;
        byte b2;
        Object obj7;
        boolean z7;
        u45 u45VarY0;
        Object objP3;
        zq5 zq5Var2;
        Object objP4;
        Object objP5;
        zq5 zq5Var3;
        Object objP6;
        Object objP7;
        zq5 zq5Var4;
        boolean zG4;
        Object obj8;
        zq5 zq5Var5;
        Object objP8;
        boolean zH3;
        Object obj9;
        boolean z8;
        boolean zH4;
        Object obj10;
        Object objP9;
        zq5 zq5Var6;
        Object obj11;
        int iH;
        Object objP10;
        int[] iArr;
        boolean zE;
        boolean z9;
        Object objP11;
        String str;
        boolean zI2;
        Object objP12;
        k35 k35Var;
        zq5 zq5Var7;
        u45 u45Var;
        String str2;
        zq5 zq5Var8;
        zq5 zq5Var9;
        rc8 rc8Var2;
        boolean z10;
        fc5 fc5Var;
        final boolean z11;
        final fc5 fc5Var2;
        pe0 pe0Var;
        t45 t45Var;
        int i6;
        Object objP13;
        final LinkedHashMap linkedHashMap;
        int i7;
        Object objP14;
        Object obj12;
        Object objP15;
        long j6;
        final zq5 zq5Var10;
        final boolean z12;
        pe0 pe0Var2;
        int i8;
        pe0 pe0Var3;
        rc8 rc8Var3;
        final zq5 zq5Var11;
        final long j7;
        final boolean z13;
        b33 b33Var2;
        il5 il5Var;
        long j8;
        fc5 fc5Var3;
        ?? r13;
        il5 il5Var2;
        pe0 pe0Var4;
        rc8 rc8Var4;
        boolean zG5;
        Object obj13;
        rc8 rc8Var5;
        boolean z14;
        boolean z15;
        zq5 zq5Var12;
        fc5 fc5Var4;
        zq5 zq5Var13;
        zq5 zq5Var14;
        List list;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18 = kf1.a;
        f13Var.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-2021570818);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var3.g(th6Var) : b33Var3.i(th6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var3.g(ll5Var) ? 32 : 16;
        }
        if ((i2 & 24576) == 0) {
            i3 |= 8192;
        }
        byte b3 = 1;
        if (b33Var3.S(i3 & 1, (i3 & 8211) != 8210)) {
            b33Var3.X();
            if ((i2 & 1) == 0 || b33Var3.B()) {
                i4 = i3 & (-57345);
                j4 = ((k76) b33Var3.k(i89.a)).e;
            } else {
                b33Var3.V();
                i4 = i3 & (-57345);
                j4 = j2;
            }
            int i9 = i4;
            b33Var3.r();
            rb2 rb2Var = ch.b;
            final Context context2 = (Context) b33Var3.k(rb2Var);
            bq bqVarD = y76.D(context2);
            Object objP16 = b33Var3.P();
            Object obj19 = objP16;
            if (objP16 == obj18) {
                Object objW = k35.i.w(bqVarD);
                b33Var3.k0(objW);
                obj19 = objW;
            }
            k35 k35Var2 = (k35) obj19;
            fc5 fc5VarC = th6Var.c();
            int i10 = 3;
            if (fc5VarC == null) {
                b33Var3.b0(-584409416);
                de0.a(ll5Var, b33Var3, (i9 >> 3) & 14);
                b33Var3.q(false);
                zb7VarU = b33Var3.u();
                if (zb7VarU != null) {
                    final byte b4 = 1;
                    final long j9 = j4;
                    v13Var = new v13() { // from class: x15
                        @Override // defpackage.v13
                        public final Object l(Object obj20, Object obj21) {
                            byte b5 = b4;
                            dj9 dj9Var = dj9.a;
                            int i11 = i2;
                            switch (b5) {
                                case 0:
                                    ((Integer) obj21).getClass();
                                    int iT0 = o42.t0(i11 | 1);
                                    rr5.g(th6Var, ll5Var, z2, f13Var, j9, (lf1) obj20, iT0);
                                    break;
                                default:
                                    ((Integer) obj21).getClass();
                                    int iT02 = o42.t0(i11 | 1);
                                    rr5.g(th6Var, ll5Var, z2, f13Var, j9, (lf1) obj20, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            long j10 = j4;
            b33Var3.b0(-584367132);
            b33Var3.q(false);
            e86 e86Var = w05.a;
            Boolean bool2 = (Boolean) w05.e.getValue();
            boolean zBooleanValue = bool2.booleanValue();
            fj6 fj6Var = (fj6) b33Var3.k(bo2.a);
            View view = (View) b33Var3.k(ch.f);
            boolean zH5 = b33Var3.h(zBooleanValue) | b33Var3.i(view);
            Object objP17 = b33Var3.P();
            Object obj20 = objP17;
            if (zH5 || objP17 == obj18) {
                Object tz2Var = new tz2(zBooleanValue, view, b3);
                b33Var3.k0(tz2Var);
                obj20 = tz2Var;
            }
            mj7.S(view, bool2, (h13) obj20, b33Var3);
            boolean zG6 = b33Var3.g(fc5VarC.a);
            Object objP18 = b33Var3.P();
            Object obj21 = objP18;
            if (zG6 || objP18 == obj18) {
                Object objN = k35Var2.n(fc5VarC, false);
                b33Var3.k0(objN);
                obj21 = objN;
            }
            p45 p45Var = p45.a;
            zq5 zq5VarM = m52.m((js2) obj21, p45Var, b33Var3, 48, 6);
            if (!zBooleanValue || (fj6Var != null && ((Boolean) fj6Var.c.getValue()).booleanValue())) {
                bool = bool2;
                z3 = zBooleanValue;
                z4 = false;
                b33Var3.b0(-583372156);
            } else {
                b33Var3.b0(-1404293545);
                String str3 = fc5VarC.a;
                boolean zI3 = b33Var3.i(k35Var2) | b33Var3.i(fc5VarC);
                bool = bool2;
                Object objP19 = b33Var3.P();
                if (zI3 || objP19 == obj18) {
                    z3 = zBooleanValue;
                    z4 = false;
                    Object g25Var = new g25(k35Var2, fc5VarC, null, false ? 1 : 0);
                    b33Var3.k0(g25Var);
                    obj17 = g25Var;
                } else {
                    z3 = zBooleanValue;
                    z4 = false;
                    obj17 = objP19;
                }
                mj7.W(b33Var3, (v13) obj17, str3);
            }
            b33Var3.q(z4);
            Object objP20 = b33Var3.P();
            Object obj22 = objP20;
            if (objP20 == obj18) {
                Object objN2 = n62.N(null);
                b33Var3.k0(objN2);
                obj22 = objN2;
            }
            zq5 zq5Var15 = (zq5) obj22;
            if (z3 && tt3.o0((t45) zq5VarM.getValue(), p45Var)) {
                u38 u38Var2 = (u38) zq5Var15.getValue();
                if ((u38Var2 != null ? u38Var2.b : null) instanceof s45) {
                    u38 u38Var3 = (u38) zq5Var15.getValue();
                    if (tt3.o0(u38Var3 != null ? u38Var3.a : null, fc5VarC.a)) {
                    }
                    u38Var = (u38) zq5Var15.getValue();
                    if (u38Var == null) {
                    }
                    u38 u38Var4 = u38Var;
                    boolean zO0 = tt3.o0(u38Var4.a, fc5VarC.a);
                    z5 = !zO0;
                    t45 t45Var2 = u38Var4.b;
                    if (t45Var2 instanceof s45) {
                    }
                    if (s45Var != null) {
                    }
                    zG = b33Var3.g(fc5VarC.a);
                    Object objP21 = b33Var3.P();
                    obj = objP21;
                    if (zG) {
                    }
                }
            } else {
                u38 u38Var5 = (u38) zq5Var15.getValue();
                if (tt3.o0(u38Var5 != null ? u38Var5.a : null, fc5VarC.a)) {
                    u38 u38Var6 = (u38) zq5Var15.getValue();
                    if (!tt3.o0(u38Var6 != null ? u38Var6.b : null, (t45) zq5VarM.getValue())) {
                    }
                    u38Var = (u38) zq5Var15.getValue();
                    if (u38Var == null) {
                    }
                    u38 u38Var42 = u38Var;
                    boolean zO02 = tt3.o0(u38Var42.a, fc5VarC.a);
                    z5 = !zO02;
                    t45 t45Var22 = u38Var42.b;
                    if (t45Var22 instanceof s45) {
                    }
                    if (s45Var != null) {
                    }
                    zG = b33Var3.g(fc5VarC.a);
                    Object objP212 = b33Var3.P();
                    obj = objP212;
                    if (zG) {
                        Object objN3 = n62.N(Boolean.FALSE);
                        b33Var3.k0(objN3);
                        obj = objN3;
                        zq5Var = (zq5) obj;
                        zG2 = b33Var3.g(fc5VarC.a);
                        Object objP22 = b33Var3.P();
                        obj2 = objP22;
                        if (!zG2) {
                            Object objN4 = n62.N(null);
                            b33Var3.k0(objN4);
                            obj2 = objN4;
                            final zq5 zq5Var16 = (zq5) obj2;
                            zG3 = b33Var3.g(fc5VarC.a);
                            Object objP23 = b33Var3.P();
                            obj3 = objP23;
                            if (!zG3) {
                                Object c86Var = new c86(0L);
                                b33Var3.k0(c86Var);
                                obj3 = c86Var;
                                final c86 c86Var2 = (c86) obj3;
                                if (rc8Var != null) {
                                }
                                l2 = (Long) zq5Var16.getValue();
                                if (l2 != null) {
                                }
                                tVar = u02.C0;
                                if (tVar == null) {
                                }
                                q15 q15VarL0 = l0(j10, b33Var3, i5);
                                if (z6) {
                                }
                                final q15 q15Var = q15VarL0;
                                context = (Context) b33Var3.k(rb2Var);
                                zH = b33Var3.h(w43.e(b33Var3)) | b33Var3.h(hb6.a().c);
                                Object objP24 = b33Var3.P();
                                obj4 = objP24;
                                if (!zH) {
                                    Object objValueOf = Boolean.valueOf(f72.y(context));
                                    b33Var3.k0(objValueOf);
                                    obj4 = objValueOf;
                                    final boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                                    objP = b33Var3.P();
                                    Object obj23 = objP;
                                    if (objP == obj18) {
                                    }
                                    v05VarArr = (v05[]) obj23;
                                    zH2 = b33Var3.h(z5);
                                    Object objP25 = b33Var3.P();
                                    obj5 = objP25;
                                    if (!zH2) {
                                        Object ln1Var = new ln1((byte) 1, z5);
                                        b33Var3.k0(ln1Var);
                                        obj5 = ln1Var;
                                        f13 f13Var2 = (f13) obj5;
                                        zI = b33Var3.i(v05VarArr);
                                        Object objP26 = b33Var3.P();
                                        obj6 = objP26;
                                        if (!zI) {
                                            Object gx4Var = new gx4(v05VarArr, (byte) 1);
                                            b33Var3.k0(gx4Var);
                                            obj6 = gx4Var;
                                            f13 f13Var3 = (f13) obj6;
                                            objP2 = b33Var3.P();
                                            if (objP2 != obj18) {
                                            }
                                            int i11 = i9 & 14;
                                            z7 = z3;
                                            final long j11 = j5;
                                            Boolean bool3 = bool;
                                            u45VarY0 = w02.y0(th6Var, j11, f13Var2, f13Var3, (f13) obj7, b33Var3, 24584 | i11, 0);
                                            objP3 = b33Var3.P();
                                            Object obj24 = objP3;
                                            if (objP3 == obj18) {
                                            }
                                            zq5Var2 = (zq5) obj24;
                                            objP4 = b33Var3.P();
                                            Object obj25 = objP4;
                                            if (objP4 == obj18) {
                                            }
                                            final zq5 zq5Var17 = (zq5) obj25;
                                            objP5 = b33Var3.P();
                                            Object obj26 = objP5;
                                            if (objP5 == obj18) {
                                            }
                                            zq5Var3 = (zq5) obj26;
                                            objP6 = b33Var3.P();
                                            Object obj27 = objP6;
                                            if (objP6 == obj18) {
                                            }
                                            zq5 zq5Var18 = (zq5) obj27;
                                            objP7 = b33Var3.P();
                                            Object obj28 = objP7;
                                            if (objP7 == obj18) {
                                            }
                                            zq5Var4 = (zq5) obj28;
                                            zG4 = b33Var3.g(fc5VarC.a);
                                            Object objP27 = b33Var3.P();
                                            obj8 = objP27;
                                            if (!zG4) {
                                                Object objN5 = n62.N(ge2.X);
                                                b33Var3.k0(objN5);
                                                obj8 = objN5;
                                                zq5Var5 = (zq5) obj8;
                                                objP8 = b33Var3.P();
                                                Object obj29 = objP8;
                                                if (objP8 == obj18) {
                                                }
                                                final im1 im1Var = (im1) obj29;
                                                zH3 = b33Var3.h(z7) | b33Var3.g(zq5Var5) | b33Var3.g(zq5Var);
                                                Object objP28 = b33Var3.P();
                                                obj9 = objP28;
                                                if (!zH3) {
                                                    Object sr4Var = new sr4(z7, zq5Var5, zq5Var, (ek1) null);
                                                    b33Var3.k0(sr4Var);
                                                    obj9 = sr4Var;
                                                    mj7.W(b33Var3, (v13) obj9, bool3);
                                                    if (rc8Var == null) {
                                                        zH4 = b33Var3.h(z8);
                                                        Object objP29 = b33Var3.P();
                                                        obj10 = objP29;
                                                        if (!zH4) {
                                                            Object ln1Var2 = new ln1(z8);
                                                            b33Var3.k0(ln1Var2);
                                                            obj10 = ln1Var2;
                                                            mj7.e0((f13) obj10, b33Var3);
                                                            dj9 dj9Var = dj9.a;
                                                            objP9 = b33Var3.P();
                                                            if (objP9 != obj18) {
                                                            }
                                                            mj7.R(dj9Var, (h13) obj11, b33Var3);
                                                            iH = w05.b.h();
                                                            objP10 = b33Var3.P();
                                                            Object obj30 = objP10;
                                                            if (objP10 == obj18) {
                                                            }
                                                            iArr = (int[]) obj30;
                                                            Integer numValueOf = Integer.valueOf(iH);
                                                            zE = b33Var3.e(iH) | b33Var3.i(iArr) | b33Var3.h(z8);
                                                            z9 = z8;
                                                            objP11 = b33Var3.P();
                                                            if (!zE) {
                                                                objP11 = new ub4(iH, iArr, z9, zq5Var2, (ek1) null);
                                                                b33Var3.k0(objP11);
                                                                mj7.W(b33Var3, (v13) objP11, numValueOf);
                                                                if (rc8Var == null) {
                                                                }
                                                                if (i11 != 4) {
                                                                    zI2 = b33Var3.i(rc8Var) | b33Var3.h(z7) | (i11 != 4 || ((i9 & 8) != 0 && b33Var3.i(th6Var))) | b33Var3.i(fc5VarC) | b33Var3.i(k35Var2);
                                                                    objP12 = b33Var3.P();
                                                                    if (zI2) {
                                                                        k35Var = k35Var2;
                                                                        zq5Var7 = zq5Var3;
                                                                        u45Var = u45VarY0;
                                                                        str2 = str;
                                                                        zq5Var8 = zq5Var4;
                                                                        rc8 rc8Var6 = rc8Var;
                                                                        zq5Var9 = zq5Var5;
                                                                        Object qvVar = new qv(rc8Var6, z7, th6Var, fc5VarC, k35Var, (ek1) null);
                                                                        rc8Var2 = rc8Var6;
                                                                        z10 = z7;
                                                                        fc5Var = fc5VarC;
                                                                        b33Var3.k0(qvVar);
                                                                        objP12 = qvVar;
                                                                        mj7.X(str2, bool3, (v13) objP12, b33Var3);
                                                                        b85 b85VarC = de0.c(t.j0, false);
                                                                        int iHashCode = Long.hashCode(b33Var3.U);
                                                                        sb6 sb6VarM = b33Var3.m();
                                                                        ll5 ll5VarB = bi1.B(b33Var3, ll5Var);
                                                                        ff1.l.getClass();
                                                                        z11 = z10;
                                                                        do3 do3Var = p74.W0;
                                                                        b33Var3.e0();
                                                                        fc5Var2 = fc5Var;
                                                                        if (b33Var3.T) {
                                                                        }
                                                                        nl8.B(b33Var3, t.O0, b85VarC);
                                                                        nl8.B(b33Var3, t.N0, sb6VarM);
                                                                        nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                                                                        nl8.y(b33Var3);
                                                                        nl8.B(b33Var3, t.M0, ll5VarB);
                                                                        pe0Var = pe0.a;
                                                                        String str4 = u38Var42.a;
                                                                        t45Var = u38Var42.b;
                                                                        if (!tt3.o0(t45Var, p45Var)) {
                                                                        }
                                                                        t45 t45Var3 = u38Var42.b;
                                                                        if (!(t45Var3 instanceof s45)) {
                                                                        }
                                                                        if (s45Var == null) {
                                                                        }
                                                                        final String str5 = str4 + "#" + i6 + "#" + (s45Var == null ? s45Var.a.k.hashCode() : 0);
                                                                        objP13 = b33Var3.P();
                                                                        Object obj31 = objP13;
                                                                        if (objP13 == obj18) {
                                                                        }
                                                                        linkedHashMap = (LinkedHashMap) obj31;
                                                                        linkedHashMap.put(str5, u38Var42.b);
                                                                        while (true) {
                                                                            i7 = i10;
                                                                            if (linkedHashMap.size() > i7) {
                                                                            }
                                                                            Set setKeySet = linkedHashMap.keySet();
                                                                            setKeySet.getClass();
                                                                            linkedHashMap.remove(i81.I0(setKeySet));
                                                                            i10 = i7;
                                                                        }
                                                                        objP14 = b33Var3.P();
                                                                        if (objP14 != obj18) {
                                                                        }
                                                                        String[] strArr = (String[]) obj12;
                                                                        objP15 = b33Var3.P();
                                                                        Object obj32 = objP15;
                                                                        if (objP15 == obj18) {
                                                                        }
                                                                        zq5 zq5Var19 = (zq5) obj32;
                                                                        if (z11) {
                                                                        }
                                                                        if (z11) {
                                                                            j6 = j10;
                                                                            zq5Var10 = zq5Var;
                                                                            z12 = true;
                                                                            if (z12) {
                                                                                pe0Var2 = pe0Var;
                                                                                i8 = 0;
                                                                                b33Var3.b0(749860714);
                                                                                b33Var3.q(false);
                                                                                pe0Var3 = pe0Var2;
                                                                                final u45 u45Var2 = u45Var;
                                                                                rc8Var3 = rc8Var2;
                                                                                zq5 zq5Var20 = zq5Var7;
                                                                                zq5 zq5Var21 = zq5Var8;
                                                                                zq5Var11 = zq5Var9;
                                                                                j7 = j6;
                                                                                final bq bqVar2 = bqVar;
                                                                                z13 = z6;
                                                                                zq5 zq5Var22 = zq5Var6;
                                                                                final k35 k35Var3 = k35Var;
                                                                                l6a.e(str5, null, !z11 ? rw.h0(220, i8, null, 6) : rw.e0(), "lyrics", rw.Y(2093508794, new x13() { // from class: y15
                                                                                    /* JADX WARN: Removed duplicated region for block: B:77:0x0230  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0234  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:81:0x025c  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:86:0x028c  */
                                                                                    /* JADX WARN: Removed duplicated region for block: B:96:0x02bd  */
                                                                                    @Override // defpackage.x13
                                                                                    /*
                                                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                                                    */
                                                                                    public final Object d(Object obj33, Object obj34, Object obj35) throws Throwable {
                                                                                        b33 b33Var4;
                                                                                        boolean z16;
                                                                                        rc8 rc8Var7;
                                                                                        v05 v05Var;
                                                                                        t tVar2;
                                                                                        b33 b33Var5;
                                                                                        u45 u45Var3;
                                                                                        boolean z17;
                                                                                        v05 v05Var2;
                                                                                        boolean z18;
                                                                                        b33 b33Var6;
                                                                                        ne1 ne1Var = t.M0;
                                                                                        ne1 ne1Var2 = t.P0;
                                                                                        ne1 ne1Var3 = t.N0;
                                                                                        ne1 ne1Var4 = t.O0;
                                                                                        String str6 = (String) obj33;
                                                                                        lf1 lf1Var2 = (lf1) obj34;
                                                                                        int iIntValue = ((Integer) obj35).intValue();
                                                                                        str6.getClass();
                                                                                        if ((iIntValue & 6) == 0) {
                                                                                            iIntValue |= ((b33) lf1Var2).g(str6) ? 4 : 2;
                                                                                        }
                                                                                        b33 b33Var7 = (b33) lf1Var2;
                                                                                        boolean zS = b33Var7.S(iIntValue & 1, (iIntValue & 19) != 18);
                                                                                        dj9 dj9Var2 = dj9.a;
                                                                                        if (!zS) {
                                                                                            b33Var7.V();
                                                                                            return dj9Var2;
                                                                                        }
                                                                                        t45 t45Var4 = (t45) linkedHashMap.get(str6);
                                                                                        p45 p45Var2 = p45.a;
                                                                                        if (t45Var4 == null) {
                                                                                            t45Var4 = p45Var2;
                                                                                        }
                                                                                        boolean zEquals = t45Var4.equals(p45Var2);
                                                                                        q15 q15Var2 = q15Var;
                                                                                        if (zEquals) {
                                                                                            b33Var7.b0(1817260153);
                                                                                            if (z11) {
                                                                                                b33Var7.b0(1817260587);
                                                                                                rr5.e(q15Var2, b33Var7, 0);
                                                                                            } else {
                                                                                                b33Var7.b0(500519688);
                                                                                            }
                                                                                            b33Var7.q(false);
                                                                                            b33Var7.q(false);
                                                                                            return dj9Var2;
                                                                                        }
                                                                                        boolean zEquals2 = t45Var4.equals(q45.a);
                                                                                        boolean z19 = z13;
                                                                                        t tVar3 = tVar;
                                                                                        fc5 fc5Var5 = fc5Var2;
                                                                                        u45 u45Var4 = u45Var2;
                                                                                        long j12 = j7;
                                                                                        Context context3 = context2;
                                                                                        zq5 zq5Var23 = zq5Var17;
                                                                                        do3 do3Var2 = p74.W0;
                                                                                        r45 r45Var = r45.a;
                                                                                        zh0 zh0Var = kf1.a;
                                                                                        if (zEquals2 || t45Var4.equals(r45Var)) {
                                                                                            b33Var7.b0(1817265698);
                                                                                            if (z19) {
                                                                                                b33Var7.b0(1817265706);
                                                                                                tVar3.getClass();
                                                                                                tVar3.f(fc5Var5, u45Var4, j12, l68.c, b33Var7, 3072);
                                                                                                b33Var4 = b33Var7;
                                                                                                b33Var4.q(false);
                                                                                                z16 = false;
                                                                                            } else {
                                                                                                b33Var4 = b33Var7;
                                                                                                if (t45Var4.equals(r45Var)) {
                                                                                                    b33Var4.b0(500753645);
                                                                                                    mp2 mp2Var = l68.c;
                                                                                                    b85 b85VarC2 = de0.c(t.n0, false);
                                                                                                    int iHashCode2 = Long.hashCode(b33Var4.U);
                                                                                                    sb6 sb6VarM2 = b33Var4.m();
                                                                                                    ll5 ll5VarB2 = bi1.B(b33Var4, mp2Var);
                                                                                                    ff1.l.getClass();
                                                                                                    b33Var4.e0();
                                                                                                    if (b33Var4.T) {
                                                                                                        b33Var4.l(do3Var2);
                                                                                                    } else {
                                                                                                        b33Var4.n0();
                                                                                                    }
                                                                                                    nl8.B(b33Var4, ne1Var4, b85VarC2);
                                                                                                    nl8.B(b33Var4, ne1Var3, sb6VarM2);
                                                                                                    fo0.t(iHashCode2, b33Var4, ne1Var2, b33Var4);
                                                                                                    nl8.B(b33Var4, ne1Var, ll5VarB2);
                                                                                                    z69.b(un9.i(R.string.lyrics_offline, b33Var4), null, p81.c(j12, 0.7f), 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var4.k(i89.b)).e, b33Var4, 0, 0, 130042);
                                                                                                    b33Var4.q(true);
                                                                                                    z16 = false;
                                                                                                    b33Var4.q(false);
                                                                                                } else {
                                                                                                    b33Var4.b0(501042348);
                                                                                                    Object objP30 = b33Var4.P();
                                                                                                    if (objP30 == zh0Var) {
                                                                                                        objP30 = new yv4(zq5Var23, (byte) 17);
                                                                                                        b33Var4.k0(objP30);
                                                                                                    }
                                                                                                    f13 f13Var4 = (f13) objP30;
                                                                                                    im1 im1Var2 = im1Var;
                                                                                                    boolean zI4 = b33Var4.i(im1Var2);
                                                                                                    k35 k35Var4 = k35Var3;
                                                                                                    boolean zI5 = zI4 | b33Var4.i(k35Var4) | b33Var4.i(fc5Var5) | b33Var4.i(context3);
                                                                                                    Object objP31 = b33Var4.P();
                                                                                                    if (zI5 || objP31 == zh0Var) {
                                                                                                        objP31 = new y40((Object) im1Var2, (Object) k35Var4, (Object) fc5Var5, context3, (byte) 25);
                                                                                                        b33Var4.k0(objP31);
                                                                                                    }
                                                                                                    rr5.h(j12, f13Var4, (f13) objP31, b33Var4, 48);
                                                                                                    z16 = false;
                                                                                                    b33Var4.q(false);
                                                                                                }
                                                                                            }
                                                                                            b33Var4.q(z16);
                                                                                            return dj9Var2;
                                                                                        }
                                                                                        if (!(t45Var4 instanceof s45)) {
                                                                                            throw yf9.c(b33Var7, 1817262791, false);
                                                                                        }
                                                                                        b33Var7.b0(501559149);
                                                                                        if (!z12 && str6.equals(str5)) {
                                                                                            b33Var7.q(false);
                                                                                            return dj9Var2;
                                                                                        }
                                                                                        rc8 rc8Var8 = ((s45) t45Var4).a;
                                                                                        if (z19 && !rc8Var8.b.b()) {
                                                                                            b33Var7.b0(501666998);
                                                                                            tVar3.getClass();
                                                                                            tVar3.f(fc5Var5, u45Var4, j12, l68.c, b33Var7, 3072);
                                                                                            b33Var7.q(false);
                                                                                            b33Var7.q(false);
                                                                                            return dj9Var2;
                                                                                        }
                                                                                        b33Var7.b0(501807304);
                                                                                        b33Var7.q(false);
                                                                                        v05 v05VarE0 = v62.e0(rc8Var8, q15Var2, u45Var4, zBooleanValue2, b33Var7, 8);
                                                                                        v05VarArr[0] = v05VarE0;
                                                                                        rr5.m(v05VarE0, rc8Var8, b33Var7, 64);
                                                                                        if9 if9Var = (if9) jf9.a.getValue();
                                                                                        List list2 = rc8Var8.h;
                                                                                        bq bqVar3 = bqVar2;
                                                                                        boolean zI6 = b33Var7.i(bqVar3) | b33Var7.i(rc8Var8) | b33Var7.g(v05VarE0) | b33Var7.i(if9Var);
                                                                                        Object objP32 = b33Var7.P();
                                                                                        if (zI6 || objP32 == zh0Var) {
                                                                                            rc8Var7 = rc8Var8;
                                                                                            objP32 = new h71(bqVar3, rc8Var7, v05VarE0, if9Var, null, (byte) 5);
                                                                                            v05Var = v05VarE0;
                                                                                            b33Var7.k0(objP32);
                                                                                        } else {
                                                                                            rc8Var7 = rc8Var8;
                                                                                            v05Var = v05VarE0;
                                                                                        }
                                                                                        mj7.Y(v05Var, list2, if9Var, (v13) objP32, b33Var7);
                                                                                        zq5 zq5Var24 = zq5Var11;
                                                                                        List list3 = (List) zq5Var24.getValue();
                                                                                        boolean zG7 = b33Var7.g(zq5Var24) | b33Var7.g(v05Var);
                                                                                        Object objP33 = b33Var7.P();
                                                                                        if (zG7 || objP33 == zh0Var) {
                                                                                            tVar2 = tVar3;
                                                                                            objP33 = new c7((Object) v05Var, (pj8) zq5Var24, (ek1) null, (byte) 28);
                                                                                            b33Var7.k0(objP33);
                                                                                        } else {
                                                                                            tVar2 = tVar3;
                                                                                        }
                                                                                        mj7.X(v05Var, list3, (v13) objP33, b33Var7);
                                                                                        boolean zG8 = b33Var7.g(v05Var);
                                                                                        Object objP34 = b33Var7.P();
                                                                                        if (zG8 || objP34 == zh0Var) {
                                                                                            objP34 = new h25(u45Var4, th6Var, zq5Var24, context3);
                                                                                            b33Var7.k0(objP34);
                                                                                        }
                                                                                        h25 h25Var = (h25) objP34;
                                                                                        if (z19) {
                                                                                            b33Var7.b0(1817393102);
                                                                                            tVar2.getClass();
                                                                                            v05 v05Var3 = v05Var;
                                                                                            u45Var3 = u45Var4;
                                                                                            tVar2.e(v05Var3, j11, b33Var7, 0);
                                                                                            v05Var = v05Var3;
                                                                                            b33Var5 = b33Var7;
                                                                                        } else {
                                                                                            b33Var5 = b33Var7;
                                                                                            u45Var3 = u45Var4;
                                                                                            if (((f01) v05Var.E.getValue()) == null) {
                                                                                                z17 = false;
                                                                                                b33Var5.b0(504694024);
                                                                                                b33Var5.q(z17);
                                                                                                mp2 mp2Var2 = l68.c;
                                                                                                b85 b85VarC3 = de0.c(t.j0, z17);
                                                                                                int iHashCode3 = Long.hashCode(b33Var5.U);
                                                                                                sb6 sb6VarM3 = b33Var5.m();
                                                                                                ll5 ll5VarB3 = bi1.B(b33Var5, mp2Var2);
                                                                                                ff1.l.getClass();
                                                                                                b33Var5.e0();
                                                                                                v05 v05Var4 = v05Var;
                                                                                                if (b33Var5.T) {
                                                                                                    b33Var5.n0();
                                                                                                } else {
                                                                                                    b33Var5.l(do3Var2);
                                                                                                }
                                                                                                nl8.B(b33Var5, ne1Var4, b85VarC3);
                                                                                                nl8.B(b33Var5, ne1Var3, sb6VarM3);
                                                                                                fo0.t(iHashCode3, b33Var5, ne1Var2, b33Var5);
                                                                                                nl8.B(b33Var5, ne1Var, ll5VarB3);
                                                                                                v62.i(v05Var4, h25Var, mp2Var2, false, b33Var5, 384, 8);
                                                                                                if (((List) zq5Var24.getValue()).isEmpty()) {
                                                                                                    v05Var2 = v05Var4;
                                                                                                    z18 = false;
                                                                                                    b33Var6 = b33Var5;
                                                                                                    b33Var6.b0(774828418);
                                                                                                } else {
                                                                                                    b33Var5.b0(-1083385804);
                                                                                                    Object objP35 = b33Var5.P();
                                                                                                    if (objP35 == zh0Var) {
                                                                                                        objP35 = new yv4(zq5Var23, (byte) 18);
                                                                                                        b33Var5.k0(objP35);
                                                                                                    }
                                                                                                    b33 b33Var8 = b33Var5;
                                                                                                    rr5.p(v05Var4, rc8Var7, j12, (f13) objP35, b33Var8, 3136);
                                                                                                    v05Var2 = v05Var4;
                                                                                                    b33Var6 = b33Var8;
                                                                                                    z18 = false;
                                                                                                }
                                                                                                b33Var6.q(z18);
                                                                                                b33Var6.q(true);
                                                                                                rr5.b(!v05Var2.f() && v05Var2.i().isEmpty() && v05Var2.h && !((Boolean) zq5Var10.getValue()).booleanValue(), pe0.a.a(il5.b, t.q0), rw.Y(-1068894542, new bo4(v05Var2, u45Var3, (byte) 11), b33Var6), b33Var6, 384);
                                                                                                b33Var6.q(false);
                                                                                                return dj9Var2;
                                                                                            }
                                                                                            b33Var5.b0(1817394747);
                                                                                            boolean zG9 = b33Var5.g(v05Var);
                                                                                            Object objP36 = b33Var5.P();
                                                                                            if (zG9 || objP36 == zh0Var) {
                                                                                                objP36 = new u05(v05Var, (byte) 1);
                                                                                                b33Var5.k0(objP36);
                                                                                            }
                                                                                            mj7.e0((f13) objP36, b33Var5);
                                                                                        }
                                                                                        z17 = false;
                                                                                        b33Var5.q(z17);
                                                                                        mp2 mp2Var22 = l68.c;
                                                                                        b85 b85VarC32 = de0.c(t.j0, z17);
                                                                                        int iHashCode32 = Long.hashCode(b33Var5.U);
                                                                                        sb6 sb6VarM32 = b33Var5.m();
                                                                                        ll5 ll5VarB32 = bi1.B(b33Var5, mp2Var22);
                                                                                        ff1.l.getClass();
                                                                                        b33Var5.e0();
                                                                                        v05 v05Var42 = v05Var;
                                                                                        if (b33Var5.T) {
                                                                                        }
                                                                                        nl8.B(b33Var5, ne1Var4, b85VarC32);
                                                                                        nl8.B(b33Var5, ne1Var3, sb6VarM32);
                                                                                        fo0.t(iHashCode32, b33Var5, ne1Var2, b33Var5);
                                                                                        nl8.B(b33Var5, ne1Var, ll5VarB32);
                                                                                        v62.i(v05Var42, h25Var, mp2Var22, false, b33Var5, 384, 8);
                                                                                        if (((List) zq5Var24.getValue()).isEmpty()) {
                                                                                        }
                                                                                        b33Var6.q(z18);
                                                                                        b33Var6.q(true);
                                                                                        if (v05Var2.f()) {
                                                                                        }
                                                                                        rr5.b(!v05Var2.f() && v05Var2.i().isEmpty() && v05Var2.h && !((Boolean) zq5Var10.getValue()).booleanValue(), pe0.a.a(il5.b, t.q0), rw.Y(-1068894542, new bo4(v05Var2, u45Var3, (byte) 11), b33Var6), b33Var6, 384);
                                                                                        b33Var6.q(false);
                                                                                        return dj9Var2;
                                                                                    }
                                                                                }, b33Var3), b33Var3, 27648, 2);
                                                                                b33Var2 = b33Var3;
                                                                                il5Var = il5.b;
                                                                                nb0 nb0Var = t.k0;
                                                                                r(rc8Var3, j0(pe0Var3.a(il5Var, nb0Var), 0.0f, 56.0f, 0.0f, 0.0f, 13), b33Var2, 8);
                                                                                if (z13) {
                                                                                    j8 = j7;
                                                                                    fc5Var3 = fc5Var2;
                                                                                    r13 = 0;
                                                                                    il5Var2 = il5Var;
                                                                                    pe0Var4 = pe0Var3;
                                                                                    rc8Var4 = rc8Var3;
                                                                                    b33Var2.b0(755886122);
                                                                                    b33Var2.q(r13);
                                                                                    if (((List) zq5Var11.getValue()).isEmpty()) {
                                                                                        nb0 nb0Var2 = t.q0;
                                                                                        b(z, pe0Var4.a(il5Var2, nb0Var2), rw.Y(1173855744, new hx4((Object) zq5Var11, (Object) rc8Var4, (Object) zq5Var21, (byte) 1), b33Var2), b33Var2, 384);
                                                                                        if (((Boolean) zq5Var10.getValue()).booleanValue()) {
                                                                                            boolean z16 = (((Boolean) zq5Var10.getValue()).booleanValue() || rc8Var4 == null) ? r13 : true;
                                                                                            vf2 vf2VarC = qf2.c(rw.h0(160, r13, null, 6), 0.0f, 2);
                                                                                            zj2 zj2VarD = qf2.d(rw.h0(160, r13, null, 6), 0.0f, 2);
                                                                                            ll5 ll5VarJ0 = j0(pe0Var4.a(il5Var2, nb0Var2), 0.0f, 0.0f, 0.0f, 4.0f, 7);
                                                                                            final zq5 zq5Var23 = zq5Var10;
                                                                                            final long j12 = j8;
                                                                                            final rc8 rc8Var7 = rc8Var4;
                                                                                            ce1 ce1VarY = rw.Y(-1205819040, new x13() { // from class: z15
                                                                                                @Override // defpackage.x13
                                                                                                public final Object d(Object obj33, Object obj34, Object obj35) {
                                                                                                    lf1 lf1Var2 = (lf1) obj34;
                                                                                                    int iIntValue = ((Integer) obj35).intValue();
                                                                                                    ((jo) obj33).getClass();
                                                                                                    b33 b33Var4 = (b33) lf1Var2;
                                                                                                    if (b33Var4.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                                                                        zq5 zq5Var24 = zq5Var16;
                                                                                                        boolean zG7 = b33Var4.g(zq5Var24);
                                                                                                        c86 c86Var3 = c86Var2;
                                                                                                        boolean zG8 = zG7 | b33Var4.g(c86Var3);
                                                                                                        rc8 rc8Var8 = rc8Var7;
                                                                                                        boolean zI4 = zG8 | b33Var4.i(rc8Var8);
                                                                                                        im1 im1Var2 = im1Var;
                                                                                                        boolean zI5 = zI4 | b33Var4.i(im1Var2);
                                                                                                        k35 k35Var4 = k35Var3;
                                                                                                        boolean zI6 = zI5 | b33Var4.i(k35Var4);
                                                                                                        Object objP30 = b33Var4.P();
                                                                                                        Object obj36 = kf1.a;
                                                                                                        if (zI6 || objP30 == obj36) {
                                                                                                            objP30 = new a25(rc8Var8, zq5Var24, c86Var3, im1Var2, k35Var4, (byte) 0);
                                                                                                            b33Var4.k0(objP30);
                                                                                                        }
                                                                                                        h13 h13Var = (h13) objP30;
                                                                                                        zq5 zq5Var25 = zq5Var23;
                                                                                                        boolean zG9 = b33Var4.g(zq5Var25);
                                                                                                        Object objP31 = b33Var4.P();
                                                                                                        if (zG9 || objP31 == obj36) {
                                                                                                            objP31 = new yv4(zq5Var25, (byte) 15);
                                                                                                            b33Var4.k0(objP31);
                                                                                                        }
                                                                                                        y12.A(j11, j12, h13Var, (f13) objP31, b33Var4, 0);
                                                                                                    } else {
                                                                                                        b33Var4.V();
                                                                                                    }
                                                                                                    return dj9.a;
                                                                                                }
                                                                                            }, b33Var2);
                                                                                            j3 = j12;
                                                                                            mj7.G(z16, ll5VarJ0, vf2VarC, zj2VarD, null, ce1VarY, b33Var2, 200064);
                                                                                            b33Var2.q(true);
                                                                                            u45Var2.e = j11;
                                                                                            u45Var2.f = ((Boolean) zq5Var23.getValue()).booleanValue();
                                                                                            zG5 = b33Var2.g(zq5Var16) | b33Var2.g(c86Var2) | b33Var2.i(rc8Var7) | b33Var2.i(im1Var) | b33Var2.i(k35Var3);
                                                                                            Object objP30 = b33Var2.P();
                                                                                            if (zG5) {
                                                                                            }
                                                                                            objP30 = new a25(rc8Var7, zq5Var16, c86Var2, im1Var, k35Var3, (byte) 1);
                                                                                            rc8Var5 = rc8Var7;
                                                                                            b33Var2.k0(objP30);
                                                                                            u45Var2.g = (h13) objP30;
                                                                                            if (((List) zq5Var11.getValue()).isEmpty()) {
                                                                                            }
                                                                                            b33Var2.q(z14);
                                                                                            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    String str6 = fc5VarC.a;
                    str6.getClass();
                    zq5Var15.setValue(new u38(str6, (t45) zq5VarM.getValue()));
                    u38Var = (u38) zq5Var15.getValue();
                    if (u38Var == null) {
                        String str7 = fc5VarC.a;
                        str7.getClass();
                        u38Var = new u38(str7, (t45) zq5VarM.getValue());
                    }
                    u38 u38Var422 = u38Var;
                    boolean zO022 = tt3.o0(u38Var422.a, fc5VarC.a);
                    z5 = !zO022;
                    t45 t45Var222 = u38Var422.b;
                    s45 s45Var = t45Var222 instanceof s45 ? (s45) t45Var222 : null;
                    rc8Var = s45Var != null ? s45Var.a : null;
                    zG = b33Var3.g(fc5VarC.a);
                    Object objP2122 = b33Var3.P();
                    obj = objP2122;
                    if (zG || objP2122 == obj18) {
                        Object objN32 = n62.N(Boolean.FALSE);
                        b33Var3.k0(objN32);
                        obj = objN32;
                    }
                    zq5Var = (zq5) obj;
                    zG2 = b33Var3.g(fc5VarC.a);
                    Object objP222 = b33Var3.P();
                    obj2 = objP222;
                    if (!zG2 || objP222 == obj18) {
                        Object objN42 = n62.N(null);
                        b33Var3.k0(objN42);
                        obj2 = objN42;
                    }
                    final zq5 zq5Var162 = (zq5) obj2;
                    zG3 = b33Var3.g(fc5VarC.a);
                    Object objP232 = b33Var3.P();
                    obj3 = objP232;
                    if (!zG3 || objP232 == obj18) {
                        Object c86Var3 = new c86(0L);
                        b33Var3.k0(c86Var3);
                        obj3 = c86Var3;
                    }
                    final c86 c86Var22 = (c86) obj3;
                    long jLongValue = rc8Var != null ? rc8Var.e : 0L;
                    l2 = (Long) zq5Var162.getValue();
                    if (l2 != null) {
                        long jLongValue2 = l2.longValue();
                        if (!((Boolean) zq5Var.getValue()).booleanValue() && jLongValue2 != jLongValue && System.currentTimeMillis() - c86Var22.h() >= 1500) {
                            l2 = null;
                        }
                        if (l2 != null) {
                            jLongValue = l2.longValue();
                        }
                    }
                    tVar = u02.C0;
                    if (tVar == null) {
                        b33Var3.b0(-1404254846);
                        b33Var3.b0(-975132363);
                        bqVar = bqVarD;
                        j5 = jLongValue;
                        i5 = 0;
                        boolean zBooleanValue3 = ((Boolean) y76.D((Context) b33Var3.k(rb2Var)).e.v1(w01.a, b33Var3, 0).getValue()).booleanValue();
                        b33Var3.q(false);
                        b33Var3.q(false);
                        z6 = zBooleanValue3;
                    } else {
                        bqVar = bqVarD;
                        j5 = jLongValue;
                        i5 = 0;
                        b33Var3.b0(-582226029);
                        b33Var3.q(false);
                        z6 = false;
                    }
                    q15 q15VarL02 = l0(j10, b33Var3, i5);
                    if (z6) {
                        tVar.getClass();
                        q15VarL02 = q15.a(q15VarL02, 8191);
                    }
                    final q15 q15Var2 = q15VarL02;
                    context = (Context) b33Var3.k(rb2Var);
                    zH = b33Var3.h(w43.e(b33Var3)) | b33Var3.h(hb6.a().c);
                    Object objP242 = b33Var3.P();
                    obj4 = objP242;
                    if (!zH || objP242 == obj18) {
                        Object objValueOf2 = Boolean.valueOf(f72.y(context));
                        b33Var3.k0(objValueOf2);
                        obj4 = objValueOf2;
                    }
                    final boolean zBooleanValue22 = ((Boolean) obj4).booleanValue();
                    objP = b33Var3.P();
                    Object obj232 = objP;
                    if (objP == obj18) {
                        Object obj33 = new v05[1];
                        b33Var3.k0(obj33);
                        obj232 = obj33;
                    }
                    v05VarArr = (v05[]) obj232;
                    zH2 = b33Var3.h(z5);
                    Object objP252 = b33Var3.P();
                    obj5 = objP252;
                    if (!zH2 || objP252 == obj18) {
                        Object ln1Var3 = new ln1((byte) 1, z5);
                        b33Var3.k0(ln1Var3);
                        obj5 = ln1Var3;
                    }
                    f13 f13Var22 = (f13) obj5;
                    zI = b33Var3.i(v05VarArr);
                    Object objP262 = b33Var3.P();
                    obj6 = objP262;
                    if (!zI || objP262 == obj18) {
                        Object gx4Var2 = new gx4(v05VarArr, (byte) 1);
                        b33Var3.k0(gx4Var2);
                        obj6 = gx4Var2;
                    }
                    f13 f13Var32 = (f13) obj6;
                    objP2 = b33Var3.P();
                    if (objP2 != obj18) {
                        b2 = 14;
                        Object bv4Var = new bv4(b2);
                        b33Var3.k0(bv4Var);
                        obj7 = bv4Var;
                    } else {
                        b2 = 14;
                        obj7 = objP2;
                    }
                    int i112 = i9 & 14;
                    z7 = z3;
                    final long j112 = j5;
                    Boolean bool32 = bool;
                    u45VarY0 = w02.y0(th6Var, j112, f13Var22, f13Var32, (f13) obj7, b33Var3, 24584 | i112, 0);
                    objP3 = b33Var3.P();
                    Object obj242 = objP3;
                    if (objP3 == obj18) {
                        Object objN6 = n62.N(Boolean.FALSE);
                        b33Var3.k0(objN6);
                        obj242 = objN6;
                    }
                    zq5Var2 = (zq5) obj242;
                    objP4 = b33Var3.P();
                    Object obj252 = objP4;
                    if (objP4 == obj18) {
                        Object objN7 = n62.N(Boolean.FALSE);
                        b33Var3.k0(objN7);
                        obj252 = objN7;
                    }
                    final zq5 zq5Var172 = (zq5) obj252;
                    objP5 = b33Var3.P();
                    Object obj262 = objP5;
                    if (objP5 == obj18) {
                        Object objN8 = n62.N(Boolean.FALSE);
                        b33Var3.k0(objN8);
                        obj262 = objN8;
                    }
                    zq5Var3 = (zq5) obj262;
                    objP6 = b33Var3.P();
                    Object obj272 = objP6;
                    if (objP6 == obj18) {
                        Object objN9 = n62.N(Boolean.FALSE);
                        b33Var3.k0(objN9);
                        obj272 = objN9;
                    }
                    zq5 zq5Var182 = (zq5) obj272;
                    objP7 = b33Var3.P();
                    Object obj282 = objP7;
                    if (objP7 == obj18) {
                        Object objN10 = n62.N(null);
                        b33Var3.k0(objN10);
                        obj282 = objN10;
                    }
                    zq5Var4 = (zq5) obj282;
                    zG4 = b33Var3.g(fc5VarC.a);
                    Object objP272 = b33Var3.P();
                    obj8 = objP272;
                    if (!zG4 || objP272 == obj18) {
                        Object objN52 = n62.N(ge2.X);
                        b33Var3.k0(objN52);
                        obj8 = objN52;
                    }
                    zq5Var5 = (zq5) obj8;
                    objP8 = b33Var3.P();
                    Object obj292 = objP8;
                    if (objP8 == obj18) {
                        Object objS0 = mj7.s0(b33Var3);
                        b33Var3.k0(objS0);
                        obj292 = objS0;
                    }
                    final im1 im1Var2 = (im1) obj292;
                    zH3 = b33Var3.h(z7) | b33Var3.g(zq5Var5) | b33Var3.g(zq5Var);
                    Object objP282 = b33Var3.P();
                    obj9 = objP282;
                    if (!zH3 || objP282 == obj18) {
                        Object sr4Var2 = new sr4(z7, zq5Var5, zq5Var, (ek1) null);
                        b33Var3.k0(sr4Var2);
                        obj9 = sr4Var2;
                    }
                    mj7.W(b33Var3, (v13) obj9, bool32);
                    z8 = rc8Var == null && zO022;
                    zH4 = b33Var3.h(z8);
                    Object objP292 = b33Var3.P();
                    obj10 = objP292;
                    if (!zH4 || objP292 == obj18) {
                        Object ln1Var22 = new ln1(z8);
                        b33Var3.k0(ln1Var22);
                        obj10 = ln1Var22;
                    }
                    mj7.e0((f13) obj10, b33Var3);
                    dj9 dj9Var2 = dj9.a;
                    objP9 = b33Var3.P();
                    if (objP9 != obj18) {
                        zq5Var6 = zq5Var182;
                        Object n15Var = new n15((byte) 5);
                        b33Var3.k0(n15Var);
                        obj11 = n15Var;
                    } else {
                        zq5Var6 = zq5Var182;
                        obj11 = objP9;
                    }
                    mj7.R(dj9Var2, (h13) obj11, b33Var3);
                    iH = w05.b.h();
                    objP10 = b33Var3.P();
                    Object obj302 = objP10;
                    if (objP10 == obj18) {
                        int[] iArr2 = {iH};
                        b33Var3.k0(iArr2);
                        obj302 = iArr2;
                    }
                    iArr = (int[]) obj302;
                    Integer numValueOf2 = Integer.valueOf(iH);
                    zE = b33Var3.e(iH) | b33Var3.i(iArr) | b33Var3.h(z8);
                    z9 = z8;
                    objP11 = b33Var3.P();
                    if (!zE || objP11 == obj18) {
                        objP11 = new ub4(iH, iArr, z9, zq5Var2, (ek1) null);
                        b33Var3.k0(objP11);
                    }
                    mj7.W(b33Var3, (v13) objP11, numValueOf2);
                    str = rc8Var == null ? rc8Var.a : null;
                    zI2 = b33Var3.i(rc8Var) | b33Var3.h(z7) | (i112 != 4 || ((i9 & 8) != 0 && b33Var3.i(th6Var))) | b33Var3.i(fc5VarC) | b33Var3.i(k35Var2);
                    objP12 = b33Var3.P();
                    if (!zI2 || objP12 == obj18) {
                        k35Var = k35Var2;
                        zq5Var7 = zq5Var3;
                        u45Var = u45VarY0;
                        str2 = str;
                        zq5Var8 = zq5Var4;
                        rc8 rc8Var62 = rc8Var;
                        zq5Var9 = zq5Var5;
                        Object qvVar2 = new qv(rc8Var62, z7, th6Var, fc5VarC, k35Var, (ek1) null);
                        rc8Var2 = rc8Var62;
                        z10 = z7;
                        fc5Var = fc5VarC;
                        b33Var3.k0(qvVar2);
                        objP12 = qvVar2;
                    } else {
                        fc5Var = fc5VarC;
                        z10 = z7;
                        zq5Var7 = zq5Var3;
                        zq5Var8 = zq5Var4;
                        u45Var = u45VarY0;
                        rc8Var2 = rc8Var;
                        str2 = str;
                        zq5Var9 = zq5Var5;
                        k35Var = k35Var2;
                    }
                    mj7.X(str2, bool32, (v13) objP12, b33Var3);
                    b85 b85VarC2 = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM2 = b33Var3.m();
                    ll5 ll5VarB2 = bi1.B(b33Var3, ll5Var);
                    ff1.l.getClass();
                    z11 = z10;
                    do3 do3Var2 = p74.W0;
                    b33Var3.e0();
                    fc5Var2 = fc5Var;
                    if (b33Var3.T) {
                        b33Var3.n0();
                    } else {
                        b33Var3.l(do3Var2);
                    }
                    nl8.B(b33Var3, t.O0, b85VarC2);
                    nl8.B(b33Var3, t.N0, sb6VarM2);
                    nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var3);
                    nl8.B(b33Var3, t.M0, ll5VarB2);
                    pe0Var = pe0.a;
                    String str42 = u38Var422.a;
                    t45Var = u38Var422.b;
                    if (!tt3.o0(t45Var, p45Var)) {
                        i6 = 0;
                    } else if (tt3.o0(t45Var, q45.a)) {
                        i6 = 1;
                    } else if (tt3.o0(t45Var, r45.a)) {
                        i6 = 2;
                    } else {
                        if (!(t45Var instanceof s45)) {
                            k91.d();
                            return;
                        }
                        i6 = 3;
                    }
                    t45 t45Var32 = u38Var422.b;
                    s45 s45Var2 = !(t45Var32 instanceof s45) ? (s45) t45Var32 : null;
                    final String str52 = str42 + "#" + i6 + "#" + (s45Var2 == null ? s45Var2.a.k.hashCode() : 0);
                    objP13 = b33Var3.P();
                    Object obj312 = objP13;
                    if (objP13 == obj18) {
                        Object linkedHashMap2 = new LinkedHashMap();
                        b33Var3.k0(linkedHashMap2);
                        obj312 = linkedHashMap2;
                    }
                    linkedHashMap = (LinkedHashMap) obj312;
                    linkedHashMap.put(str52, u38Var422.b);
                    while (true) {
                        i7 = i10;
                        if (linkedHashMap.size() > i7) {
                            break;
                        }
                        Set setKeySet2 = linkedHashMap.keySet();
                        setKeySet2.getClass();
                        linkedHashMap.remove(i81.I0(setKeySet2));
                        i10 = i7;
                    }
                    objP14 = b33Var3.P();
                    if (objP14 != obj18) {
                        Object obj34 = new String[1];
                        b33Var3.k0(obj34);
                        obj12 = obj34;
                    } else {
                        obj12 = objP14;
                    }
                    String[] strArr2 = (String[]) obj12;
                    objP15 = b33Var3.P();
                    Object obj322 = objP15;
                    if (objP15 == obj18) {
                        Object objN11 = n62.N(null);
                        b33Var3.k0(objN11);
                        obj322 = objN11;
                    }
                    zq5 zq5Var192 = (zq5) obj322;
                    if (z11) {
                        strArr2[0] = str52;
                    }
                    if (!z11 || tt3.o0(strArr2[0], str52) || tt3.o0((String) zq5Var192.getValue(), str52)) {
                        j6 = j10;
                        zq5Var10 = zq5Var;
                        z12 = true;
                    } else {
                        j6 = j10;
                        zq5Var10 = zq5Var;
                        z12 = false;
                    }
                    if (z12 && (u38Var422.b instanceof s45) && fj6Var != null) {
                        b33Var3.b0(749618542);
                        boolean zI4 = b33Var3.i(fj6Var) | b33Var3.g(str52);
                        pe0Var2 = pe0Var;
                        Object objP31 = b33Var3.P();
                        Object obj35 = objP31;
                        if (zI4 || objP31 == obj18) {
                            Object gbVar = new gb(str52, fj6Var, zq5Var192, (ek1) null);
                            b33Var3.k0(gbVar);
                            obj35 = gbVar;
                        }
                        mj7.W(b33Var3, (v13) obj35, str52);
                        i8 = 0;
                        b33Var3.q(false);
                    } else {
                        pe0Var2 = pe0Var;
                        i8 = 0;
                        b33Var3.b0(749860714);
                        b33Var3.q(false);
                    }
                    pe0Var3 = pe0Var2;
                    final u45 u45Var22 = u45Var;
                    rc8Var3 = rc8Var2;
                    zq5 zq5Var202 = zq5Var7;
                    zq5 zq5Var212 = zq5Var8;
                    zq5Var11 = zq5Var9;
                    j7 = j6;
                    final bq bqVar22 = bqVar;
                    z13 = z6;
                    zq5 zq5Var222 = zq5Var6;
                    final k35 k35Var32 = k35Var;
                    l6a.e(str52, null, !z11 ? rw.h0(220, i8, null, 6) : rw.e0(), "lyrics", rw.Y(2093508794, new x13() { // from class: y15
                        /* JADX WARN: Removed duplicated region for block: B:77:0x0230  */
                        /* JADX WARN: Removed duplicated region for block: B:78:0x0234  */
                        /* JADX WARN: Removed duplicated region for block: B:81:0x025c  */
                        /* JADX WARN: Removed duplicated region for block: B:86:0x028c  */
                        /* JADX WARN: Removed duplicated region for block: B:96:0x02bd  */
                        @Override // defpackage.x13
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object d(Object obj332, Object obj342, Object obj352) throws Throwable {
                            b33 b33Var4;
                            boolean z162;
                            rc8 rc8Var72;
                            v05 v05Var;
                            t tVar2;
                            b33 b33Var5;
                            u45 u45Var3;
                            boolean z17;
                            v05 v05Var2;
                            boolean z18;
                            b33 b33Var6;
                            ne1 ne1Var = t.M0;
                            ne1 ne1Var2 = t.P0;
                            ne1 ne1Var3 = t.N0;
                            ne1 ne1Var4 = t.O0;
                            String str62 = (String) obj332;
                            lf1 lf1Var2 = (lf1) obj342;
                            int iIntValue = ((Integer) obj352).intValue();
                            str62.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((b33) lf1Var2).g(str62) ? 4 : 2;
                            }
                            b33 b33Var7 = (b33) lf1Var2;
                            boolean zS = b33Var7.S(iIntValue & 1, (iIntValue & 19) != 18);
                            dj9 dj9Var22 = dj9.a;
                            if (!zS) {
                                b33Var7.V();
                                return dj9Var22;
                            }
                            t45 t45Var4 = (t45) linkedHashMap.get(str62);
                            p45 p45Var2 = p45.a;
                            if (t45Var4 == null) {
                                t45Var4 = p45Var2;
                            }
                            boolean zEquals = t45Var4.equals(p45Var2);
                            q15 q15Var22 = q15Var2;
                            if (zEquals) {
                                b33Var7.b0(1817260153);
                                if (z11) {
                                    b33Var7.b0(1817260587);
                                    rr5.e(q15Var22, b33Var7, 0);
                                } else {
                                    b33Var7.b0(500519688);
                                }
                                b33Var7.q(false);
                                b33Var7.q(false);
                                return dj9Var22;
                            }
                            boolean zEquals2 = t45Var4.equals(q45.a);
                            boolean z19 = z13;
                            t tVar3 = tVar;
                            fc5 fc5Var5 = fc5Var2;
                            u45 u45Var4 = u45Var22;
                            long j122 = j7;
                            Context context3 = context2;
                            zq5 zq5Var232 = zq5Var172;
                            do3 do3Var22 = p74.W0;
                            r45 r45Var = r45.a;
                            zh0 zh0Var = kf1.a;
                            if (zEquals2 || t45Var4.equals(r45Var)) {
                                b33Var7.b0(1817265698);
                                if (z19) {
                                    b33Var7.b0(1817265706);
                                    tVar3.getClass();
                                    tVar3.f(fc5Var5, u45Var4, j122, l68.c, b33Var7, 3072);
                                    b33Var4 = b33Var7;
                                    b33Var4.q(false);
                                    z162 = false;
                                } else {
                                    b33Var4 = b33Var7;
                                    if (t45Var4.equals(r45Var)) {
                                        b33Var4.b0(500753645);
                                        mp2 mp2Var = l68.c;
                                        b85 b85VarC22 = de0.c(t.n0, false);
                                        int iHashCode22 = Long.hashCode(b33Var4.U);
                                        sb6 sb6VarM22 = b33Var4.m();
                                        ll5 ll5VarB22 = bi1.B(b33Var4, mp2Var);
                                        ff1.l.getClass();
                                        b33Var4.e0();
                                        if (b33Var4.T) {
                                            b33Var4.l(do3Var22);
                                        } else {
                                            b33Var4.n0();
                                        }
                                        nl8.B(b33Var4, ne1Var4, b85VarC22);
                                        nl8.B(b33Var4, ne1Var3, sb6VarM22);
                                        fo0.t(iHashCode22, b33Var4, ne1Var2, b33Var4);
                                        nl8.B(b33Var4, ne1Var, ll5VarB22);
                                        z69.b(un9.i(R.string.lyrics_offline, b33Var4), null, p81.c(j122, 0.7f), 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var4.k(i89.b)).e, b33Var4, 0, 0, 130042);
                                        b33Var4.q(true);
                                        z162 = false;
                                        b33Var4.q(false);
                                    } else {
                                        b33Var4.b0(501042348);
                                        Object objP302 = b33Var4.P();
                                        if (objP302 == zh0Var) {
                                            objP302 = new yv4(zq5Var232, (byte) 17);
                                            b33Var4.k0(objP302);
                                        }
                                        f13 f13Var4 = (f13) objP302;
                                        im1 im1Var22 = im1Var2;
                                        boolean zI42 = b33Var4.i(im1Var22);
                                        k35 k35Var4 = k35Var32;
                                        boolean zI5 = zI42 | b33Var4.i(k35Var4) | b33Var4.i(fc5Var5) | b33Var4.i(context3);
                                        Object objP312 = b33Var4.P();
                                        if (zI5 || objP312 == zh0Var) {
                                            objP312 = new y40((Object) im1Var22, (Object) k35Var4, (Object) fc5Var5, context3, (byte) 25);
                                            b33Var4.k0(objP312);
                                        }
                                        rr5.h(j122, f13Var4, (f13) objP312, b33Var4, 48);
                                        z162 = false;
                                        b33Var4.q(false);
                                    }
                                }
                                b33Var4.q(z162);
                                return dj9Var22;
                            }
                            if (!(t45Var4 instanceof s45)) {
                                throw yf9.c(b33Var7, 1817262791, false);
                            }
                            b33Var7.b0(501559149);
                            if (!z12 && str62.equals(str52)) {
                                b33Var7.q(false);
                                return dj9Var22;
                            }
                            rc8 rc8Var8 = ((s45) t45Var4).a;
                            if (z19 && !rc8Var8.b.b()) {
                                b33Var7.b0(501666998);
                                tVar3.getClass();
                                tVar3.f(fc5Var5, u45Var4, j122, l68.c, b33Var7, 3072);
                                b33Var7.q(false);
                                b33Var7.q(false);
                                return dj9Var22;
                            }
                            b33Var7.b0(501807304);
                            b33Var7.q(false);
                            v05 v05VarE0 = v62.e0(rc8Var8, q15Var22, u45Var4, zBooleanValue22, b33Var7, 8);
                            v05VarArr[0] = v05VarE0;
                            rr5.m(v05VarE0, rc8Var8, b33Var7, 64);
                            if9 if9Var = (if9) jf9.a.getValue();
                            List list2 = rc8Var8.h;
                            bq bqVar3 = bqVar22;
                            boolean zI6 = b33Var7.i(bqVar3) | b33Var7.i(rc8Var8) | b33Var7.g(v05VarE0) | b33Var7.i(if9Var);
                            Object objP32 = b33Var7.P();
                            if (zI6 || objP32 == zh0Var) {
                                rc8Var72 = rc8Var8;
                                objP32 = new h71(bqVar3, rc8Var72, v05VarE0, if9Var, null, (byte) 5);
                                v05Var = v05VarE0;
                                b33Var7.k0(objP32);
                            } else {
                                rc8Var72 = rc8Var8;
                                v05Var = v05VarE0;
                            }
                            mj7.Y(v05Var, list2, if9Var, (v13) objP32, b33Var7);
                            zq5 zq5Var24 = zq5Var11;
                            List list3 = (List) zq5Var24.getValue();
                            boolean zG7 = b33Var7.g(zq5Var24) | b33Var7.g(v05Var);
                            Object objP33 = b33Var7.P();
                            if (zG7 || objP33 == zh0Var) {
                                tVar2 = tVar3;
                                objP33 = new c7((Object) v05Var, (pj8) zq5Var24, (ek1) null, (byte) 28);
                                b33Var7.k0(objP33);
                            } else {
                                tVar2 = tVar3;
                            }
                            mj7.X(v05Var, list3, (v13) objP33, b33Var7);
                            boolean zG8 = b33Var7.g(v05Var);
                            Object objP34 = b33Var7.P();
                            if (zG8 || objP34 == zh0Var) {
                                objP34 = new h25(u45Var4, th6Var, zq5Var24, context3);
                                b33Var7.k0(objP34);
                            }
                            h25 h25Var = (h25) objP34;
                            if (z19) {
                                b33Var7.b0(1817393102);
                                tVar2.getClass();
                                v05 v05Var3 = v05Var;
                                u45Var3 = u45Var4;
                                tVar2.e(v05Var3, j112, b33Var7, 0);
                                v05Var = v05Var3;
                                b33Var5 = b33Var7;
                            } else {
                                b33Var5 = b33Var7;
                                u45Var3 = u45Var4;
                                if (((f01) v05Var.E.getValue()) == null) {
                                    z17 = false;
                                    b33Var5.b0(504694024);
                                    b33Var5.q(z17);
                                    mp2 mp2Var22 = l68.c;
                                    b85 b85VarC32 = de0.c(t.j0, z17);
                                    int iHashCode32 = Long.hashCode(b33Var5.U);
                                    sb6 sb6VarM32 = b33Var5.m();
                                    ll5 ll5VarB32 = bi1.B(b33Var5, mp2Var22);
                                    ff1.l.getClass();
                                    b33Var5.e0();
                                    v05 v05Var42 = v05Var;
                                    if (b33Var5.T) {
                                        b33Var5.n0();
                                    } else {
                                        b33Var5.l(do3Var22);
                                    }
                                    nl8.B(b33Var5, ne1Var4, b85VarC32);
                                    nl8.B(b33Var5, ne1Var3, sb6VarM32);
                                    fo0.t(iHashCode32, b33Var5, ne1Var2, b33Var5);
                                    nl8.B(b33Var5, ne1Var, ll5VarB32);
                                    v62.i(v05Var42, h25Var, mp2Var22, false, b33Var5, 384, 8);
                                    if (((List) zq5Var24.getValue()).isEmpty()) {
                                        v05Var2 = v05Var42;
                                        z18 = false;
                                        b33Var6 = b33Var5;
                                        b33Var6.b0(774828418);
                                    } else {
                                        b33Var5.b0(-1083385804);
                                        Object objP35 = b33Var5.P();
                                        if (objP35 == zh0Var) {
                                            objP35 = new yv4(zq5Var232, (byte) 18);
                                            b33Var5.k0(objP35);
                                        }
                                        b33 b33Var8 = b33Var5;
                                        rr5.p(v05Var42, rc8Var72, j122, (f13) objP35, b33Var8, 3136);
                                        v05Var2 = v05Var42;
                                        b33Var6 = b33Var8;
                                        z18 = false;
                                    }
                                    b33Var6.q(z18);
                                    b33Var6.q(true);
                                    rr5.b(!v05Var2.f() && v05Var2.i().isEmpty() && v05Var2.h && !((Boolean) zq5Var10.getValue()).booleanValue(), pe0.a.a(il5.b, t.q0), rw.Y(-1068894542, new bo4(v05Var2, u45Var3, (byte) 11), b33Var6), b33Var6, 384);
                                    b33Var6.q(false);
                                    return dj9Var22;
                                }
                                b33Var5.b0(1817394747);
                                boolean zG9 = b33Var5.g(v05Var);
                                Object objP36 = b33Var5.P();
                                if (zG9 || objP36 == zh0Var) {
                                    objP36 = new u05(v05Var, (byte) 1);
                                    b33Var5.k0(objP36);
                                }
                                mj7.e0((f13) objP36, b33Var5);
                            }
                            z17 = false;
                            b33Var5.q(z17);
                            mp2 mp2Var222 = l68.c;
                            b85 b85VarC322 = de0.c(t.j0, z17);
                            int iHashCode322 = Long.hashCode(b33Var5.U);
                            sb6 sb6VarM322 = b33Var5.m();
                            ll5 ll5VarB322 = bi1.B(b33Var5, mp2Var222);
                            ff1.l.getClass();
                            b33Var5.e0();
                            v05 v05Var422 = v05Var;
                            if (b33Var5.T) {
                            }
                            nl8.B(b33Var5, ne1Var4, b85VarC322);
                            nl8.B(b33Var5, ne1Var3, sb6VarM322);
                            fo0.t(iHashCode322, b33Var5, ne1Var2, b33Var5);
                            nl8.B(b33Var5, ne1Var, ll5VarB322);
                            v62.i(v05Var422, h25Var, mp2Var222, false, b33Var5, 384, 8);
                            if (((List) zq5Var24.getValue()).isEmpty()) {
                            }
                            b33Var6.q(z18);
                            b33Var6.q(true);
                            if (v05Var2.f()) {
                            }
                            rr5.b(!v05Var2.f() && v05Var2.i().isEmpty() && v05Var2.h && !((Boolean) zq5Var10.getValue()).booleanValue(), pe0.a.a(il5.b, t.q0), rw.Y(-1068894542, new bo4(v05Var2, u45Var3, (byte) 11), b33Var6), b33Var6, 384);
                            b33Var6.q(false);
                            return dj9Var22;
                        }
                    }, b33Var3), b33Var3, 27648, 2);
                    b33Var2 = b33Var3;
                    il5Var = il5.b;
                    nb0 nb0Var3 = t.k0;
                    r(rc8Var3, j0(pe0Var3.a(il5Var, nb0Var3), 0.0f, 56.0f, 0.0f, 0.0f, 13), b33Var2, 8);
                    if (z13 || !z11) {
                        j8 = j7;
                        fc5Var3 = fc5Var2;
                        r13 = 0;
                        il5Var2 = il5Var;
                        pe0Var4 = pe0Var3;
                        rc8Var4 = rc8Var3;
                        b33Var2.b0(755886122);
                    } else {
                        b33Var2.b0(855665587);
                        tVar.getClass();
                        int i12 = 8 | i112;
                        rc8Var4 = rc8Var3;
                        pe0Var4 = pe0Var3;
                        il5Var2 = il5Var;
                        tVar.c(th6Var, fc5Var2, j7, pe0Var3.a(il5Var, nb0Var3), b33Var2, i12);
                        fc5Var3 = fc5Var2;
                        j8 = j7;
                        r13 = 0;
                    }
                    b33Var2.q(r13);
                    boolean z17 = (!((List) zq5Var11.getValue()).isEmpty() || ((Boolean) zq5Var10.getValue()).booleanValue()) ? r13 : true;
                    nb0 nb0Var22 = t.q0;
                    b(z17, pe0Var4.a(il5Var2, nb0Var22), rw.Y(1173855744, new hx4((Object) zq5Var11, (Object) rc8Var4, (Object) zq5Var212, (byte) 1), b33Var2), b33Var2, 384);
                    boolean z162 = (((Boolean) zq5Var10.getValue()).booleanValue() || rc8Var4 == null) ? r13 : true;
                    vf2 vf2VarC2 = qf2.c(rw.h0(160, r13, null, 6), 0.0f, 2);
                    zj2 zj2VarD2 = qf2.d(rw.h0(160, r13, null, 6), 0.0f, 2);
                    ll5 ll5VarJ02 = j0(pe0Var4.a(il5Var2, nb0Var22), 0.0f, 0.0f, 0.0f, 4.0f, 7);
                    final zq5 zq5Var232 = zq5Var10;
                    final long j122 = j8;
                    final rc8 rc8Var72 = rc8Var4;
                    ce1 ce1VarY2 = rw.Y(-1205819040, new x13() { // from class: z15
                        @Override // defpackage.x13
                        public final Object d(Object obj332, Object obj342, Object obj352) {
                            lf1 lf1Var2 = (lf1) obj342;
                            int iIntValue = ((Integer) obj352).intValue();
                            ((jo) obj332).getClass();
                            b33 b33Var4 = (b33) lf1Var2;
                            if (b33Var4.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                zq5 zq5Var24 = zq5Var162;
                                boolean zG7 = b33Var4.g(zq5Var24);
                                c86 c86Var32 = c86Var22;
                                boolean zG8 = zG7 | b33Var4.g(c86Var32);
                                rc8 rc8Var8 = rc8Var72;
                                boolean zI42 = zG8 | b33Var4.i(rc8Var8);
                                im1 im1Var22 = im1Var2;
                                boolean zI5 = zI42 | b33Var4.i(im1Var22);
                                k35 k35Var4 = k35Var32;
                                boolean zI6 = zI5 | b33Var4.i(k35Var4);
                                Object objP302 = b33Var4.P();
                                Object obj36 = kf1.a;
                                if (zI6 || objP302 == obj36) {
                                    objP302 = new a25(rc8Var8, zq5Var24, c86Var32, im1Var22, k35Var4, (byte) 0);
                                    b33Var4.k0(objP302);
                                }
                                h13 h13Var = (h13) objP302;
                                zq5 zq5Var25 = zq5Var232;
                                boolean zG9 = b33Var4.g(zq5Var25);
                                Object objP312 = b33Var4.P();
                                if (zG9 || objP312 == obj36) {
                                    objP312 = new yv4(zq5Var25, (byte) 15);
                                    b33Var4.k0(objP312);
                                }
                                y12.A(j112, j122, h13Var, (f13) objP312, b33Var4, 0);
                            } else {
                                b33Var4.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var2);
                    j3 = j122;
                    mj7.G(z162, ll5VarJ02, vf2VarC2, zj2VarD2, null, ce1VarY2, b33Var2, 200064);
                    b33Var2.q(true);
                    u45Var22.e = j112;
                    u45Var22.f = ((Boolean) zq5Var232.getValue()).booleanValue();
                    zG5 = b33Var2.g(zq5Var162) | b33Var2.g(c86Var22) | b33Var2.i(rc8Var72) | b33Var2.i(im1Var2) | b33Var2.i(k35Var32);
                    Object objP302 = b33Var2.P();
                    if (zG5) {
                        obj13 = obj18;
                        if (objP302 != obj13) {
                            rc8Var5 = rc8Var72;
                        }
                        u45Var22.g = (h13) objP302;
                        if (((List) zq5Var11.getValue()).isEmpty()) {
                            z14 = false;
                            b33Var2.b0(-570794588);
                        } else {
                            b33Var2.b0(-1403887259);
                            boolean zG7 = b33Var2.g(zq5Var11);
                            Object objP32 = b33Var2.P();
                            Object obj36 = objP32;
                            if (zG7 || objP32 == obj13) {
                                Object yv4Var = new yv4(zq5Var11, (byte) 19);
                                b33Var2.k0(yv4Var);
                                obj36 = yv4Var;
                            }
                            z14 = false;
                            sd0.a(false, (f13) obj36, b33Var2, 0, 1);
                        }
                        b33Var2.q(z14);
                        if (!((Boolean) zq5Var2.getValue()).booleanValue() || rc8Var5 == null) {
                            z15 = z14;
                            zq5Var12 = zq5Var172;
                            fc5Var4 = fc5Var3;
                            zq5Var13 = zq5Var202;
                            zq5Var14 = zq5Var222;
                            b33Var2.b0(-570277756);
                            b33Var2.q(z15);
                        } else {
                            b33Var2.b0(-570742880);
                            Object objP33 = b33Var2.P();
                            Object obj37 = objP33;
                            if (objP33 == obj13) {
                                Object yv4Var2 = new yv4(zq5Var2, (byte) 20);
                                b33Var2.k0(yv4Var2);
                                obj37 = yv4Var2;
                            }
                            f13 f13Var4 = (f13) obj37;
                            Object objP34 = b33Var2.P();
                            byte b5 = 21;
                            if (objP34 == obj13) {
                                zq5Var14 = zq5Var222;
                                Object yv4Var3 = new yv4(zq5Var14, b5);
                                b33Var2.k0(yv4Var3);
                                obj14 = yv4Var3;
                            } else {
                                zq5Var14 = zq5Var222;
                                obj14 = objP34;
                            }
                            f13 f13Var5 = (f13) obj14;
                            Object objP35 = b33Var2.P();
                            if (objP35 == obj13) {
                                zq5Var13 = zq5Var202;
                                Object yv4Var4 = new yv4(zq5Var13, (byte) 22);
                                b33Var2.k0(yv4Var4);
                                obj15 = yv4Var4;
                            } else {
                                zq5Var13 = zq5Var202;
                                obj15 = objP35;
                            }
                            f13 f13Var6 = (f13) obj15;
                            Object objP36 = b33Var2.P();
                            if (objP36 == obj13) {
                                zq5Var12 = zq5Var172;
                                Object yv4Var5 = new yv4(zq5Var12, (byte) 23);
                                b33Var2.k0(yv4Var5);
                                obj16 = yv4Var5;
                            } else {
                                zq5Var12 = zq5Var172;
                                obj16 = objP36;
                            }
                            f13 f13Var7 = (f13) obj16;
                            boolean zI5 = b33Var2.i(rc8Var5) | b33Var2.g(zq5Var232) | b33Var2.i(context2);
                            Object objP37 = b33Var2.P();
                            Object obj38 = objP37;
                            if (zI5 || objP37 == obj13) {
                                Object wz3Var = new wz3(rc8Var5, context2, zq5Var232, b5);
                                b33Var2.k0(wz3Var);
                                obj38 = wz3Var;
                            }
                            z15 = z14;
                            fc5Var4 = fc5Var3;
                            y12.g(fc5Var4, rc8Var5, j112, f13Var4, f13Var5, f13Var6, f13Var7, (f13) obj38, b33Var2, 1797184);
                            b33Var2.q(z15);
                        }
                        if (((Boolean) zq5Var12.getValue()).booleanValue()) {
                            b33Var2.b0(-570196412);
                        } else {
                            b33Var2.b0(-1403868645);
                            Object objP38 = b33Var2.P();
                            Object obj39 = objP38;
                            if (objP38 == obj13) {
                                Object yv4Var6 = new yv4(zq5Var12, (byte) 11);
                                b33Var2.k0(yv4Var6);
                                obj39 = yv4Var6;
                            }
                            y12.w(fc5Var4, rc8Var5, (f13) obj39, b33Var2, 448);
                        }
                        b33Var2.q(z15);
                        if (((Boolean) zq5Var13.getValue()).booleanValue()) {
                            b33Var2.b0(-570116060);
                        } else {
                            b33Var2.b0(-1403866022);
                            Object objP39 = b33Var2.P();
                            Object obj40 = objP39;
                            if (objP39 == obj13) {
                                Object yv4Var7 = new yv4(zq5Var13, (byte) 12);
                                b33Var2.k0(yv4Var7);
                                obj40 = yv4Var7;
                            }
                            y12.r(fc5Var4, (f13) obj40, b33Var2, 48);
                        }
                        b33Var2.q(z15);
                        if (((Boolean) zq5Var14.getValue()).booleanValue() || rc8Var5 == null) {
                            b33Var2.b0(-570023804);
                        } else {
                            b33Var2.b0(-1403862953);
                            Object objP40 = b33Var2.P();
                            Object obj41 = objP40;
                            if (objP40 == obj13) {
                                Object yv4Var8 = new yv4(zq5Var14, (byte) 13);
                                b33Var2.k0(yv4Var8);
                                obj41 = yv4Var8;
                            }
                            y12.c(rc8Var5, (f13) obj41, b33Var2, 56);
                        }
                        b33Var2.q(z15);
                        list = (List) zq5Var212.getValue();
                        if (list != null) {
                            b33Var2.b0(-570004802);
                        } else {
                            b33Var2.b0(-570004801);
                            Object objP41 = b33Var2.P();
                            Object obj42 = objP41;
                            if (objP41 == obj13) {
                                Object yv4Var9 = new yv4(zq5Var212, (byte) 14);
                                b33Var2.k0(yv4Var9);
                                obj42 = yv4Var9;
                            }
                            d6.g(fc5Var4, list, (f13) obj42, b33Var2, 384);
                        }
                        b33Var2.q(z15);
                        b33Var = b33Var2;
                    } else {
                        obj13 = obj18;
                    }
                    objP302 = new a25(rc8Var72, zq5Var162, c86Var22, im1Var2, k35Var32, (byte) 1);
                    rc8Var5 = rc8Var72;
                    b33Var2.k0(objP302);
                    u45Var22.g = (h13) objP302;
                    if (((List) zq5Var11.getValue()).isEmpty()) {
                    }
                    b33Var2.q(z14);
                    if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                        z15 = z14;
                        zq5Var12 = zq5Var172;
                        fc5Var4 = fc5Var3;
                        zq5Var13 = zq5Var202;
                        zq5Var14 = zq5Var222;
                        b33Var2.b0(-570277756);
                        b33Var2.q(z15);
                        if (((Boolean) zq5Var12.getValue()).booleanValue()) {
                        }
                        b33Var2.q(z15);
                        if (((Boolean) zq5Var13.getValue()).booleanValue()) {
                        }
                        b33Var2.q(z15);
                        if (((Boolean) zq5Var14.getValue()).booleanValue()) {
                            b33Var2.b0(-570023804);
                            b33Var2.q(z15);
                            list = (List) zq5Var212.getValue();
                            if (list != null) {
                            }
                            b33Var2.q(z15);
                            b33Var = b33Var2;
                        }
                    }
                }
            }
            zb7VarU.d = v13Var;
        }
        b33Var3.V();
        j3 = j2;
        b33Var = b33Var3;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b6 = 0;
            final long j13 = j3;
            v13Var = new v13() { // from class: x15
                @Override // defpackage.v13
                public final Object l(Object obj202, Object obj212) {
                    byte b52 = b6;
                    dj9 dj9Var3 = dj9.a;
                    int i113 = i2;
                    switch (b52) {
                        case 0:
                            ((Integer) obj212).getClass();
                            int iT0 = o42.t0(i113 | 1);
                            rr5.g(th6Var, ll5Var, z2, f13Var, j13, (lf1) obj202, iT0);
                            break;
                        default:
                            ((Integer) obj212).getClass();
                            int iT02 = o42.t0(i113 | 1);
                            rr5.g(th6Var, ll5Var, z2, f13Var, j13, (lf1) obj202, iT02);
                            break;
                    }
                    return dj9Var3;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static final ll5 g0(ll5 ll5Var, float f2, float f3) {
        return ll5Var.c(new v46(f2, f3, f2, f3));
    }

    public static final void h(long j2, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(906608645);
        int i3 = i2 | (b33Var.f(j2) ? 4 : 2) | (b33Var.i(f13Var2) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            ll5 ll5VarF0 = f0(l68.c, 24.0f);
            ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var, 54);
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
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            z69.b(un9.i(R.string.lyrics_not_found, b33Var), null, p81.c(j2, 0.6f), 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).e, 0L, hk8.h(20), null, null, null, null, 0L, null, 0, hk8.h(26), null, 0, 16646141), b33Var, 0, 0, 130042);
            il5 il5Var = il5.b;
            d6.j(b33Var, l68.h(il5Var, 8.0f));
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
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
            int i4 = (i3 << 3) & 112;
            int i5 = i4 | 384;
            b33Var = b33Var;
            q(un9.i(R.string.lyrics_choose_source, b33Var), j2, true, false, f13Var, b33Var, i4 | 24960, 8);
            String strI = un9.i(R.string.lyrics_try_again, b33Var);
            boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
            boolean z3 = (i3 & 896) == 256;
            Object objP2 = b33Var.P();
            if (z3 || objP2 == zh0Var) {
                objP2 = new w40(f13Var2, zq5Var, (byte) 5);
                b33Var.k0(objP2);
            }
            q(strI, j2, false, zBooleanValue, (f13) objP2, b33Var, i5, 0);
            b33Var.q(true);
            b33Var.q(true);
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(2024693722);
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = new te(zq5Var, null, (byte) 4);
                    b33Var.k0(objP3);
                }
                mj7.W(b33Var, (v13) objP3, dj9.a);
                b33Var.q(false);
            } else {
                b33Var.b0(2024788861);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kh(i2, j2, f13Var, f13Var2);
        }
    }

    public static ll5 h0(ll5 ll5Var, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return g0(ll5Var, f2, f3);
    }

    public static z46 i(float f2, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        return new z46(f2, 0.0f, f2, 0.0f);
    }

    public static final ll5 i0(ll5 ll5Var, float f2, float f3, float f4, float f5) {
        return ll5Var.c(new v46(f2, f3, f4, f5));
    }

    public static z46 j(float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f4 = 0.0f;
        }
        return new z46(f2, f3, f4, f5);
    }

    public static ll5 j0(ll5 ll5Var, float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f4 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f5 = 0.0f;
        }
        return i0(ll5Var, f2, f3, f4, f5);
    }

    public static final void k(String str, long j2, ll5 ll5Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        ll5 ll5Var2;
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(937427647);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2) | (b33Var2.f(j2) ? 32 : 16) | 3072 | (b33Var2.i(f13Var) ? 16384 : 8192);
        if (b33Var2.S(i3 & 1, (i3 & 9363) != 9362)) {
            b89 b89Var = ((dh9) b33Var2.k(i89.b)).k;
            b33Var2.b0(-1075156478);
            b33Var2.q(false);
            fk7 fk7VarA = hk7.a(50);
            il5 il5Var = il5.b;
            b33Var = b33Var2;
            z69.b(str, g0(eh9.Z(bi1.h(B(il5Var, fk7VarA), p81.c(j2, 0.08f), oz.z), false, null, null, f13Var, 15), 14.0f, 9.0f), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, i3 & 14, 0, 131064);
            ll5Var2 = il5Var;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new e25(str, j2, ll5Var2, f13Var, i2, (byte) 0);
        }
    }

    public static hm8 k0(File file) {
        Object tg7Var;
        DataInputStream dataInputStream;
        int i2;
        int i3;
        try {
            dataInputStream = new DataInputStream(new InflaterInputStream(new FileInputStream(file)));
            try {
                i2 = dataInputStream.readInt();
                i3 = dataInputStream.readInt();
            } finally {
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (1 > i2 || i2 >= 8193 || 1 > i3 || i3 >= 8193) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        byte[] bArr = new byte[i2 * i3];
        dataInputStream.readFully(bArr);
        tg7Var = new hm8(bArr, i2, i3);
        dataInputStream.close();
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        return (hm8) tg7Var;
    }

    public static final void l(h13 h13Var, f13 f13Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        boolean z2;
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1766146022);
        int i3 = i2 | (b33Var.i(h13Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) b33Var.k(ch.b);
            bi4 bi4Var = (bi4) b33Var.k(mv4.a);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(null);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            zq5 zq5VarT = n62.T(h13Var, b33Var);
            zq5 zq5VarT2 = n62.T(f13Var, b33Var);
            boolean zG = b33Var.g(zq5VarT) | b33Var.i(context) | b33Var.g(zq5VarT2) | b33Var.i(bi4Var);
            Object objP2 = b33Var.P();
            if (zG || objP2 == obj) {
                Object aaVar = new aa(context, zq5Var, zq5VarT, bi4Var, zq5VarT2);
                b33Var.k0(aaVar);
                objP2 = aaVar;
            }
            mj7.R(bi4Var, (h13) objP2, b33Var);
            ll5 ll5VarH = bi1.h(ll5Var, -72057594037927936L, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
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
            nt8 nt8Var = (nt8) zq5Var.getValue();
            if (nt8Var == null) {
                b33Var.b0(93027408);
                b33Var.q(false);
                z2 = true;
            } else {
                b33Var.b0(93027409);
                z2 = true;
                y06.k(nt8Var, l68.c, null, null, null, null, null, 0L, null, null, null, b33Var, 48);
                b33Var.q(false);
            }
            b33Var.q(z2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((byte) 15, i2, (Object) h13Var, (Object) f13Var, (Object) ll5Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final q15 l0(long j2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        Context context = (Context) b33Var.k(ch.b);
        aj0 aj0Var = y76.D(context).e;
        pj8 pj8VarV1 = aj0Var.v1(p25.c, b33Var, 0);
        pj8 pj8VarV12 = aj0Var.v1(p25.h, b33Var, 0);
        pj8 pj8VarV13 = aj0Var.v1(p25.d, b33Var, 0);
        pj8 pj8VarV14 = aj0Var.v1(p25.i, b33Var, 0);
        pj8 pj8VarV15 = aj0Var.v1(p25.e, b33Var, 0);
        pj8 pj8VarV16 = aj0Var.v1(p25.f, b33Var, 0);
        pj8 pj8VarV17 = aj0Var.v1(p25.j, b33Var, 0);
        pj8 pj8VarV18 = aj0Var.v1(p25.k, b33Var, 0);
        pj8 pj8VarV19 = aj0Var.v1(p25.n, b33Var, 0);
        b33Var.b0(1799799714);
        e86 e86Var = hb6.a;
        boolean z2 = hb6.a().e;
        boolean zH = b33Var.h(z2);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zH || objP == zh0Var) {
            if (z2) {
                boolean z3 = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) > 0.0f;
                objP = Boolean.valueOf(z3);
                b33Var.k0(objP);
            }
        }
        boolean zBooleanValue = ((Boolean) objP).booleanValue();
        b33Var.q(false);
        aw2 aw2Var = ((dh9) b33Var.k(i89.b)).b.a.f;
        long j3 = ((k76) b33Var.k(i89.a)).k;
        o79 o79Var = (o79) pj8VarV1.getValue();
        boolean zBooleanValue2 = ((Boolean) pj8VarV12.getValue()).booleanValue();
        boolean zH2 = b33Var.h(((Boolean) pj8VarV13.getValue()).booleanValue()) | b33Var.h(zBooleanValue2) | b33Var.e(o79Var.ordinal()) | b33Var.h(((Boolean) pj8VarV14.getValue()).booleanValue()) | b33Var.h(((Boolean) pj8VarV15.getValue()).booleanValue()) | b33Var.h(((Boolean) pj8VarV16.getValue()).booleanValue()) | b33Var.d(((Number) pj8VarV17.getValue()).floatValue()) | b33Var.d(((Number) pj8VarV18.getValue()).floatValue()) | b33Var.h(((Boolean) pj8VarV19.getValue()).booleanValue()) | ((((i2 & 14) ^ 6) > 4 && b33Var.f(j2)) || (i2 & 6) == 4) | b33Var.h(zBooleanValue) | b33Var.g(aw2Var) | b33Var.f(j3);
        Object objP2 = b33Var.P();
        if (zH2 || objP2 == zh0Var) {
            objP2 = new q15((o79) pj8VarV1.getValue(), ((Boolean) pj8VarV12.getValue()).booleanValue(), ((Boolean) pj8VarV13.getValue()).booleanValue(), ((Boolean) pj8VarV14.getValue()).booleanValue(), ((Boolean) pj8VarV15.getValue()).booleanValue(), ((Boolean) pj8VarV16.getValue()).booleanValue(), v62.A(((Number) pj8VarV17.getValue()).floatValue() / 24.0f, 0.75f, 1.35f), v62.A(((Number) pj8VarV18.getValue()).floatValue() / 1.2f, 0.85f, 1.3f), j2, zBooleanValue, ((Boolean) pj8VarV19.getValue()).booleanValue(), aw2Var, j3, 0.0f, false);
            b33Var.k0(objP2);
        }
        return (q15) objP2;
    }

    public static final void m(v05 v05Var, rc8 rc8Var, lf1 lf1Var, int i2) {
        Object f81Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-411766183);
        int i3 = (b33Var.g(v05Var) ? 4 : 2) | i2 | (b33Var.i(rc8Var) ? 32 : 16);
        boolean z2 = true;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            aj0 aj0Var = y76.D(context).e;
            pj8 pj8VarV1 = aj0Var.v1(p25.p, b33Var, 0);
            pj8 pj8VarV12 = aj0Var.v1(p25.o, b33Var, 0);
            Boolean boolValueOf = Boolean.valueOf(rc8Var.g);
            Set set = (Set) pj8VarV1.getValue();
            Boolean bool = (Boolean) pj8VarV12.getValue();
            bool.getClass();
            Object[] objArr = {v05Var, boolValueOf, set, bool};
            boolean z3 = (i3 & 14) == 4;
            if ((i3 & 112) != 32 && !b33Var.i(rc8Var)) {
                z2 = false;
            }
            boolean zG = z3 | z2 | b33Var.g(pj8VarV1) | b33Var.i(context) | b33Var.i(aj0Var);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                f81Var = new f81(v05Var, rc8Var, context, aj0Var, pj8VarV1, (ek1) null);
                b33Var.k0(f81Var);
            } else {
                f81Var = objP;
            }
            mj7.Z(objArr, (v13) f81Var, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bo4(v05Var, rc8Var, i2, (byte) 12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m0(Context context, Thread thread, Throwable th, String str) {
        Object tg7Var;
        long longVersionCode;
        boolean z2 = false;
        try {
            tg7Var = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Throwable th2) {
            tg7Var = new tg7(th2);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        PackageInfo packageInfo = (PackageInfo) tg7Var;
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = packageInfo != null ? packageInfo.getLongVersionCode() : 0L;
        } else if (packageInfo != null) {
            longVersionCode = packageInfo.versionCode;
        }
        Iterator it = nx7.h0(nx7.e0(th, new nj1((byte) 15)), 10).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((Throwable) it.next()) instanceof OutOfMemoryError) {
                z2 = true;
                break;
            }
        }
        StringBuilder sb = new StringBuilder("Auvalys crash report\n");
        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.US).format(new Date()));
        sb.append("\n\n");
        sb.append("Device: " + Build.MANUFACTURER + " " + Build.MODEL);
        sb.append('\n');
        sb.append("Android: " + Build.VERSION.RELEASE + " (SDK " + Build.VERSION.SDK_INT + ")");
        sb.append('\n');
        StringBuilder sbQ = wl1.q("App: ", packageInfo != null ? packageInfo.versionName : null, " (", longVersionCode);
        sbQ.append(")");
        sb.append(sbQ.toString());
        sb.append('\n');
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = (runtime.totalMemory() - runtime.freeMemory()) / 1048576;
        long jMaxMemory = runtime.maxMemory() / 1048576;
        StringBuilder sbM = um2.m(jFreeMemory, "Java heap: ", " MB used of ");
        sbM.append(jMaxMemory);
        sbM.append(" MB");
        sb.append(sbM.toString());
        sb.append('\n');
        sb.append("Native heap: " + (Debug.getNativeHeapAllocatedSize() / 1048576) + " MB");
        sb.append('\n');
        if (!z2) {
            try {
                Set<Thread> setKeySet = Thread.getAllStackTraces().keySet();
                sb.append("Threads: " + setKeySet.size() + " (" + i81.Q0(i81.m1(setKeySet, 6), null, null, null, new nj1((byte) 16), 31) + ")");
                sb.append('\n');
            } catch (Throwable unused) {
            }
        }
        sb.append("Thread: " + thread.getName());
        sb.append("\n\n");
        sb.append(str);
        return sb.toString();
    }

    public static final void n(final iy5 iy5Var, final boolean z2, final bg7 bg7Var, final boolean z3, long j2, final float f2, final ll5 ll5Var, lf1 lf1Var, final int i2) {
        int i3;
        final long j3;
        int i4;
        long j4;
        final boolean z4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-466280168);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(iy5Var) : b33Var.i(iy5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.e(bg7Var.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.h(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= 8192;
        }
        if ((1572864 & i2) == 0) {
            i3 |= b33Var.g(ll5Var) ? 1048576 : 524288;
        }
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (533651 & i3) != 533650)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                i4 = i3 & (-57345);
                j4 = 9205357640488583168L;
            } else {
                b33Var.V();
                i4 = i3 & (-57345);
                j4 = j2;
            }
            b33Var.r();
            bg7 bg7Var2 = bg7.Y;
            bg7 bg7Var3 = bg7.X;
            if (z2) {
                vw7 vw7Var = iv7.a;
                z4 = (bg7Var == bg7Var3 && !z3) || (bg7Var == bg7Var2 && z3);
            } else {
                vw7 vw7Var2 = iv7.a;
                z4 = (bg7Var != bg7Var3 || z3) && !(bg7Var == bg7Var2 && z3);
            }
            kb0 kb0Var = z4 ? l80.c : l80.b;
            int i5 = i4 & 14;
            boolean zH = ((i4 & 112) == 32) | (i5 == 4 || ((i4 & 8) != 0 && b33Var.i(iy5Var))) | b33Var.h(z4);
            Object objP = b33Var.P();
            if (zH || objP == kf1.a) {
                objP = new tk(b2, iy5Var, z2, z4);
                b33Var.k0(objP);
            }
            final ll5 ll5VarB = nw7.b(ll5Var, false, (h13) objP);
            final cu9 cu9Var = (cu9) b33Var.k(jg1.v);
            long j5 = j4;
            kb0 kb0Var2 = kb0Var;
            j3 = j5;
            d(iy5Var, kb0Var2, rw.Y(1365123137, new v13() { // from class: vk
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    lf1 lf1Var2 = (lf1) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        st3.d(jg1.v.a(cu9Var), rw.Y(1260045569, new xk(j3, z4, ll5VarB, iy5Var, (byte) 0), b33Var2), b33Var2, 56);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, i5 | 384);
        } else {
            b33Var.V();
            j3 = j2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final long j6 = j3;
            zb7VarU.d = new v13() { // from class: wk
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rr5.n(iy5Var, z2, bg7Var, z3, j6, f2, ll5Var, (lf1) obj, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static void n0(yf2 yf2Var, short[] sArr, int i2, int i3, int i4) {
        short s2;
        short s3;
        boolean z2;
        yf2 yf2Var2 = yf2Var;
        int[] iArr = new int[20];
        int[] iArr2 = new int[20];
        int iC = yf2Var2.c(w48.G[i2 >> 1], 8);
        int i5 = i4 >> 4;
        short s4 = 0;
        boolean z3 = true;
        if (i5 * 16 < i4) {
            sd0.s(i4 == 120);
            i5++;
        }
        int i6 = i5;
        for (int i7 = 0; i7 < i6; i7++) {
            iArr2[i7] = 0;
            iArr[i7] = yf2Var2.c(w48.F[iC], 8);
            while (iArr[i7] == 17) {
                int i8 = iArr2[i7] + 1;
                iArr2[i7] = i8;
                iArr[i7] = yf2Var2.d(w48.F[9], i8 == 10 ? 1 : 0);
            }
        }
        int i9 = 0;
        while (true) {
            s2 = 16;
            if (i9 >= i6) {
                break;
            }
            int i10 = iArr[i9];
            if (i10 > 0) {
                int i11 = ((short) i9) * 16;
                short[] sArr2 = new short[8];
                short[] sArr3 = new short[4];
                short[] sArr4 = new short[2];
                z2 = z3;
                n62.u(sArr4, 0, sArr4, 1, yf2Var2, i10, w48.K);
                short s5 = sArr4[0];
                short[] sArr5 = w48.J;
                yf2Var2 = yf2Var;
                n62.u(sArr3, 0, sArr3, 1, yf2Var2, s5, sArr5);
                short s6 = sArr3[0];
                short[] sArr6 = w48.I;
                n62.u(sArr2, 0, sArr2, 1, yf2Var2, s6, sArr6);
                short s7 = sArr2[0];
                short[] sArr7 = w48.H;
                n62.u(sArr, i11, sArr, i11 + 1, yf2Var2, s7, sArr7);
                n62.u(sArr, i11 + 2, sArr, i11 + 3, yf2Var2, sArr2[z2 ? 1 : 0], sArr7);
                n62.u(sArr2, 2, sArr2, 3, yf2Var2, sArr3[z2 ? 1 : 0], sArr6);
                n62.u(sArr, i11 + 4, sArr, i11 + 5, yf2Var2, sArr2[2], sArr7);
                n62.u(sArr, i11 + 6, sArr, i11 + 7, yf2Var2, sArr2[3], sArr7);
                n62.u(sArr3, 2, sArr3, 3, yf2Var2, sArr4[z2 ? 1 : 0], sArr5);
                n62.u(sArr2, 4, sArr2, 5, yf2Var2, sArr3[2], sArr6);
                n62.u(sArr, i11 + 8, sArr, i11 + 9, yf2Var2, sArr2[4], sArr7);
                n62.u(sArr, i11 + 10, sArr, i11 + 11, yf2Var2, sArr2[5], sArr7);
                n62.u(sArr2, 6, sArr2, 7, yf2Var2, sArr3[3], sArr6);
                n62.u(sArr, i11 + 12, sArr, i11 + 13, yf2Var2, sArr2[6], sArr7);
                n62.u(sArr, i11 + 14, sArr, i11 + 15, yf2Var2, sArr2[7], sArr7);
            } else {
                z2 = z3;
                int i12 = ((short) i9) * 16;
                Arrays.fill(sArr, i12, i12 + 16, (short) 0);
            }
            i9++;
            z3 = z2;
        }
        boolean z4 = z3;
        int i13 = 0;
        while (i13 < i6) {
            int i14 = iArr2[i13];
            if (i14 > 0) {
                int i15 = ((short) i13) * s2;
                int i16 = s4;
                while (i16 < s2) {
                    int i17 = i15 + i16;
                    short s8 = s4;
                    int iC2 = sArr[i17];
                    for (int i18 = s8; i18 < i14; i18++) {
                        iC2 = (iC2 << 1) + yf2Var2.c(w48.m, 8);
                    }
                    sArr[i17] = (short) iC2;
                    i16++;
                    s4 = s8;
                    s2 = 16;
                }
                s3 = s4;
                iArr[i13] = (i14 << 5) | iArr[i13];
            } else {
                s3 = s4;
            }
            i13++;
            s4 = s3;
            s2 = 16;
        }
        short s9 = s4;
        short[] sArr8 = new short[2];
        short[] sArr9 = w48.M;
        sArr8[z4 ? 1 : 0] = s9;
        int i19 = 7 * ((short) (i3 + (i2 << 1)));
        int i20 = (i4 + 8) >> 4;
        int i21 = s9;
        int i22 = i21;
        while (i21 < i20) {
            int i23 = iArr[i21];
            if (i23 > 0) {
                int i24 = i23 & 31;
                if (i24 >= 6) {
                    i24 = 6;
                }
                sArr8[s9] = sArr9[i24 + i19];
                for (int i25 = s9; i25 < 16; i25++) {
                    int i26 = i22 + i25;
                    short s10 = sArr[i26];
                    if (s10 > 0) {
                        sArr[i26] = (short) (s10 * ((short) ((yf2Var2.c(sArr8, 8) << 1) - 1)));
                    }
                }
            }
            i22 += 16;
            i21++;
        }
    }

    public static final void o(ll5 ll5Var, f13 f13Var, boolean z2, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2111672474);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.h(z2) ? 256 : 128);
        if (b33Var.S(i4 & 1, (i4 & 147) != 146)) {
            vw7 vw7Var = iv7.a;
            d6.j(b33Var, bi1.n(l68.n(ll5Var, 25.0f, 25.0f), new me(f13Var, z2)));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zk(ll5Var, f13Var, z2, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x01ba, code lost:
    
        r4 = r0[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01c3, code lost:
    
        if (r4 > 100.01d) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01c9, code lost:
    
        if (r0[1] > 100.01d) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01cf, code lost:
    
        if (r0[2] <= 100.01d) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01d2, code lost:
    
        r0 = defpackage.rw.r(defpackage.rw.E(r4), defpackage.rw.E(r0[1]), defpackage.rw.E(r0[2]));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int o0(double d2, double d3, double d4) {
        double[] dArr;
        double d5;
        double d6;
        int i2;
        int iCeil;
        double dFloor;
        double[] dArr2;
        double d7;
        double d8 = d2 % 360.0d;
        if (d8 < 0.0d) {
            d8 += 360.0d;
        }
        if (d3 < 1.0E-4d || d4 < 1.0E-4d || d4 > 99.9999d) {
            int iE = rw.E(rw.j0(d4));
            return rw.r(iE, iE, iE);
        }
        double d9 = (d8 / 180.0d) * 3.141592653589793d;
        double d10 = (d4 + 16.0d) / 116.0d;
        double d11 = d10 * d10 * d10;
        if (d11 <= 0.008856451679035631d) {
            d11 = ((116.0d * d10) - 16.0d) / 903.2962962962963d;
        }
        double d12 = d11 * 100.0d;
        double dSqrt = Math.sqrt(d12) * 11.0d;
        mv9 mv9Var = mv9.k;
        double d13 = 100.0d;
        double d14 = 1.0d;
        double dPow = 1.0d / Math.pow(1.64d - Math.pow(0.29d, mv9Var.a), 0.73d);
        double dCos = (Math.cos(d9 + 2.0d) + 3.8d) * 0.25d * 3846.153846153846d * mv9Var.f * mv9Var.d;
        double dSin = Math.sin(d9);
        double dCos2 = Math.cos(d9);
        int i3 = 0;
        while (true) {
            double d15 = d14;
            dArr = A;
            d5 = d13;
            if (i3 >= 5) {
                d6 = d12;
                i2 = 1;
                break;
            }
            i2 = 1;
            double d16 = dSqrt / d5;
            d6 = d12;
            double dPow2 = Math.pow(((d3 == 0.0d || dSqrt == 0.0d) ? 0.0d : d3 / Math.sqrt(d16)) * dPow, 1.1111111111111112d);
            double d17 = dPow;
            mv9 mv9Var2 = mv9Var;
            double dPow3 = (Math.pow(d16, (d15 / mv9Var.e) / mv9Var.j) * mv9Var.b) / mv9Var2.c;
            double d18 = (((0.305d + dPow3) * 23.0d) * dPow2) / (((dPow2 * 108.0d) * dSin) + (((11.0d * dPow2) * dCos2) + (23.0d * dCos)));
            double d19 = d18 * dCos2;
            double d20 = d18 * dSin;
            double d21 = dPow3 * 460.0d;
            double[] dArrE0 = o42.e0(new double[]{T(((288.0d * d20) + ((451.0d * d19) + d21)) / 1403.0d), T(fo0.c(d20, 261.0d, d21 - (891.0d * d19), 1403.0d)), T(fo0.c(d20, 6300.0d, d21 - (d19 * 220.0d), 1403.0d))}, z);
            double d22 = dArrE0[0];
            if (d22 < 0.0d) {
                break;
            }
            double d23 = dArrE0[1];
            if (d23 < 0.0d) {
                break;
            }
            double d24 = dArrE0[2];
            if (d24 >= 0.0d) {
                double d25 = (dArr[2] * d24) + (dArr[1] * d23) + (dArr[0] * d22);
                if (d25 <= 0.0d) {
                    break;
                }
                if (i3 == 4) {
                    break;
                }
                double d26 = d25 - d6;
                if (Math.abs(d26) < 0.002d) {
                    break;
                }
                dSqrt -= (d26 * dSqrt) / (d25 * 2.0d);
                i3++;
                d14 = d15;
                mv9Var = mv9Var2;
                d13 = d5;
                d12 = d6;
                dPow = d17;
            } else {
                break;
            }
        }
        int iR = 0;
        if (iR != 0) {
            return iR;
        }
        double[] dArr3 = new double[3];
        double d27 = -1.0d;
        dArr3[0] = -1.0d;
        dArr3[i2] = -1.0d;
        dArr3[2] = -1.0d;
        double[] dArr4 = dArr3;
        double d28 = 0.0d;
        double d29 = 0.0d;
        boolean z2 = false;
        int i4 = 0;
        int i5 = i2;
        while (i4 < 12) {
            double d30 = dArr[0];
            double d31 = dArr[i2];
            double d32 = dArr[2];
            double d33 = d27;
            double d34 = i4 % 4 <= i2 ? 0.0d : d5;
            double d35 = i4 % 2 == 0 ? 0.0d : d5;
            if (i4 < 4) {
                double dC = fo0.c(d35, d32, d6 - (d31 * d34), d30);
                dArr2 = U(dC) ? new double[]{dC, d34, d35} : new double[]{d33, d33, d33};
            } else if (i4 < 8) {
                double dC2 = fo0.c(d34, d32, d6 - (d35 * d30), d31);
                dArr2 = U(dC2) ? new double[]{d35, dC2, d34} : new double[]{d33, d33, d33};
            } else {
                double d36 = d34;
                double dC3 = fo0.c(d35, d31, d6 - (d36 * d30), d32);
                dArr2 = U(dC3) ? new double[]{d36, d35, dC3} : new double[]{d33, d33, d33};
            }
            if (dArr2[0] < 0.0d) {
                d7 = d9;
            } else {
                double dR = R(dArr2);
                if (!z2) {
                    d28 = dR;
                    d29 = d28;
                    dArr3 = dArr2;
                    dArr4 = dArr3;
                    z2 = true;
                } else if (i5 != 0 || s(d28, dR, d29)) {
                    double d37 = dR;
                    double d38 = d9;
                    double d39 = d28;
                    d28 = d39;
                    d7 = d38;
                    double d40 = d37;
                    if (s(d39, d38, d37)) {
                        dArr4 = dArr2;
                        d29 = d40;
                    } else {
                        dArr3 = dArr2;
                        d28 = d40;
                    }
                    i5 = 0;
                }
                d7 = d9;
            }
            i4++;
            d9 = d7;
            d27 = d33;
            i2 = 1;
        }
        double d41 = d9;
        double[][] dArr5 = {dArr3, dArr4};
        double[] dArr6 = dArr5[0];
        double dR2 = R(dArr6);
        double[] dArr7 = dArr5[1];
        int i6 = 0;
        while (i6 < 3) {
            double d42 = dArr6[i6];
            double d43 = dArr7[i6];
            if (d42 != d43) {
                if (d42 < d43) {
                    iCeil = (int) Math.floor(w0(d42) - 0.5d);
                    dFloor = Math.ceil(w0(dArr7[i6]) - 0.5d);
                } else {
                    iCeil = (int) Math.ceil(w0(d42) - 0.5d);
                    dFloor = Math.floor(w0(dArr7[i6]) - 0.5d);
                }
                int i7 = (int) dFloor;
                int i8 = 0;
                while (i8 < 8 && Math.abs(i7 - iCeil) > 1) {
                    int iFloor = (int) Math.floor((iCeil + i7) / 2.0d);
                    double d44 = B[iFloor];
                    double d45 = dArr6[i6];
                    double d46 = (d44 - d45) / (dArr7[i6] - d45);
                    double d47 = dArr6[0];
                    double d48 = ((dArr7[0] - d47) * d46) + d47;
                    double d49 = dArr6[1];
                    double d50 = ((dArr7[1] - d49) * d46) + d49;
                    double d51 = dArr6[2];
                    double[] dArr8 = {d48, d50, ((dArr7[2] - d51) * d46) + d51};
                    double dR3 = R(dArr8);
                    double d52 = d41;
                    double d53 = dR2;
                    boolean zS = s(d53, d52, dR3);
                    double d54 = d53;
                    if (zS) {
                        i7 = iFloor;
                        dArr7 = dArr8;
                    } else {
                        iCeil = iFloor;
                        dArr6 = dArr8;
                        d54 = dR3;
                    }
                    i8++;
                    d41 = d52;
                    dR2 = d54;
                }
            }
            i6++;
            d41 = d41;
            dR2 = dR2;
        }
        double[] dArr9 = {(dArr6[0] + dArr7[0]) / 2.0d, (dArr6[1] + dArr7[1]) / 2.0d, (dArr6[2] + dArr7[2]) / 2.0d};
        return rw.r(rw.E(dArr9[0]), rw.E(dArr9[1]), rw.E(dArr9[2]));
    }

    public static final void p(final v05 v05Var, final rc8 rc8Var, final long j2, final f13 f13Var, lf1 lf1Var, final int i2) {
        nb0 nb0Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(465708429);
        byte b2 = 2;
        int i3 = i2 | (b33Var.g(v05Var) ? 4 : 2) | (b33Var.i(rc8Var) ? 32 : 16) | (b33Var.f(j2) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            String strQ0 = q0(rc8Var.d, b33Var);
            if (strQ0 == null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b3 = 0;
                    zb7VarU.d = new v13(v05Var, rc8Var, j2, f13Var, i2, b3) { // from class: b25
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ v05 Y;
                        public final /* synthetic */ rc8 Z;
                        public final /* synthetic */ long h0;
                        public final /* synthetic */ f13 i0;

                        {
                            this.X = b3;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b4 = this.X;
                            dj9 dj9Var = dj9.a;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(3137);
                                    rr5.p(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT02 = o42.t0(3137);
                                    rr5.p(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            float fD0 = ((r02) b33Var.k(jg1.i)).D0(32.0f);
            ll5 ll5VarF = l68.f(il5.b, 1.0f);
            boolean zD = ((i3 & 14) == 4) | b33Var.d(fD0);
            Object objP = b33Var.P();
            if (zD || objP == kf1.a) {
                objP = new o82(v05Var, fD0, b2);
                b33Var.k0(objP);
            }
            ll5 ll5VarH0 = h0(yd5.C(ll5VarF, (h13) objP), 14.0f, 0.0f, 2);
            int iOrdinal = v05Var.b.a.ordinal();
            if (iOrdinal == 0) {
                nb0Var = t.m0;
            } else if (iOrdinal == 1) {
                nb0Var = t.n0;
            } else {
                if (iOrdinal != 2) {
                    k91.d();
                    return;
                }
                nb0Var = t.o0;
            }
            b85 b85VarC = de0.c(nb0Var, false);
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
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            q(un9.j(R.string.lyrics_from, new Object[]{strQ0}, b33Var), j2, true, false, f13Var, b33Var, ((i3 >> 3) & 112) | 24960, 8);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            final byte b4 = 1;
            zb7VarU2.d = new v13(v05Var, rc8Var, j2, f13Var, i2, b4) { // from class: b25
                public final /* synthetic */ byte X;
                public final /* synthetic */ v05 Y;
                public final /* synthetic */ rc8 Z;
                public final /* synthetic */ long h0;
                public final /* synthetic */ f13 i0;

                {
                    this.X = b4;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b42 = this.X;
                    dj9 dj9Var = dj9.a;
                    switch (b42) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT0 = o42.t0(3137);
                            rr5.p(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT02 = o42.t0(3137);
                            rr5.p(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }

    public static final String p0(fe8 fe8Var, lf1 lf1Var) {
        fe8Var.getClass();
        b33 b33Var = (b33) lf1Var;
        if (fe8Var == fe8.u0) {
            return um2.h(b33Var, 145076299, R.string.lyrics_src_yt_subtitles, b33Var, false);
        }
        b33Var.b0(145078086);
        b33Var.q(false);
        return fe8Var.Y;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(final String str, final long j2, final boolean z2, boolean z3, final f13 f13Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        final boolean z4;
        f13 f13Var2;
        zb7 zb7VarU;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1237920382);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var.f(j2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var.h(z2) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                z4 = z3;
                i4 |= b33Var.h(z4) ? 2048 : 1024;
            }
            if ((i2 & 24576) != 0) {
                f13Var2 = f13Var;
                i4 |= b33Var.i(f13Var2) ? 16384 : 8192;
            } else {
                f13Var2 = f13Var;
            }
            if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
                b33Var.V();
            } else {
                if (i5 != 0) {
                    z4 = false;
                }
                fk7 fk7VarA = hk7.a(50);
                il5 il5Var = il5.b;
                ll5 ll5VarG0 = g0(eh9.Z(B(il5Var, fk7VarA), false, null, null, f13Var2, 15), 10.0f, 6.0f);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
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
                z69.b(str, null, p81.c(j2, 0.6f), 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).l, b33Var, i4 & 14, 24576, 114682);
                b33Var = b33Var;
                if (z2) {
                    b33Var.b0(-916347112);
                    fi3.a(m52.v(), null, l68.m(il5Var, 16.0f), p81.c(j2, 0.6f), b33Var, 432, 0);
                } else {
                    b33Var.b0(-916251012);
                }
                b33Var.q(false);
                if (z4) {
                    fo0.s(6.0f, -916226739, b33Var, b33Var, il5Var);
                    dz6.a(l68.m(il5Var, 12.0f), p81.c(j2, 0.6f), 2.0f, 0, 0.0f, b33Var, 390, 56);
                    b33Var = b33Var;
                    b33Var.q(false);
                } else {
                    b33Var.b0(-916058564);
                    b33Var.q(false);
                }
                b33Var.q(true);
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: d25
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rr5.q(str, j2, z2, z4, f13Var, (lf1) obj, o42.t0(i2 | 1), i3);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 3072;
        z4 = z3;
        if ((i2 & 24576) != 0) {
        }
        if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final String q0(String str, lf1 lf1Var) {
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(16820301);
        fe8.i0.getClass();
        fe8 fe8VarQ = ww6.q(str);
        if (fe8VarQ == null) {
            b33Var.q(false);
            return null;
        }
        String strP0 = p0(fe8VarQ, b33Var);
        b33Var.q(false);
        return strP0;
    }

    public static final void r(rc8 rc8Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        ll5 ll5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1950068666);
        int i3 = (b33Var.i(rc8Var) ? 4 : 2) | i2 | (b33Var.g(ll5Var) ? 32 : 16);
        boolean z2 = false;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            if9 if9Var = (if9) jf9.a.getValue();
            if (rc8Var != null && if9Var != null && tt3.o0(if9Var.a, rc8Var.a)) {
                z2 = true;
            }
            ll5Var2 = ll5Var;
            mj7.G(z2, ll5Var2, qf2.c(null, 0.0f, 3), qf2.d(null, 0.0f, 3), null, rw.Y(-1966864238, new yf0((Object) if9Var, (byte) 13), b33Var), b33Var, (i3 & 112) | 200064);
        } else {
            ll5Var2 = ll5Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bo4(rc8Var, ll5Var2, i2, (byte) 10);
        }
    }

    public static final String r0(int i2) {
        if (i2 == 0) {
            return "0";
        }
        char[] cArr = ah.a;
        int i3 = 0;
        char[] cArr2 = {cArr[(i2 >> 28) & 15], cArr[(i2 >> 24) & 15], cArr[(i2 >> 20) & 15], cArr[(i2 >> 16) & 15], cArr[(i2 >> 12) & 15], cArr[(i2 >> 8) & 15], cArr[(i2 >> 4) & 15], cArr[i2 & 15]};
        while (i3 < 8 && cArr2[i3] == '0') {
            i3++;
        }
        return zp8.E(cArr2, i3, 8);
    }

    public static boolean s(double d2, double d3, double d4) {
        return ((d3 - d2) + 25.132741228718345d) % 6.283185307179586d < ((d4 - d2) + 25.132741228718345d) % 6.283185307179586d;
    }

    public static String s0(int i2) {
        return u06.l("OperatingMode(mode=", i2, ")");
    }

    public static int t(double d2) {
        double d3 = (d2 + 16.0d) / 116.0d;
        double d4 = d2 > 8.0d ? d3 * d3 * d3 : d2 / 903.2962962962963d;
        double d5 = d3 * d3 * d3;
        boolean z2 = d5 > 0.008856451679035631d;
        double d6 = z2 ? d5 : d2 / 903.2962962962963d;
        if (!z2) {
            d5 = d2 / 903.2962962962963d;
        }
        float[] fArr = k;
        double d7 = d6 * fArr[0];
        double d8 = d4 * fArr[1];
        double d9 = d5 * fArr[2];
        double[][] dArr = m;
        double[] dArr2 = dArr[0];
        double d10 = (dArr2[2] * d9) + (dArr2[1] * d8) + (dArr2[0] * d7);
        double[] dArr3 = dArr[1];
        double d11 = (dArr3[2] * d9) + (dArr3[1] * d8) + (dArr3[0] * d7);
        double[] dArr4 = dArr[2];
        return ((G(d10) & 255) << 16) | (-16777216) | ((G(d11) & 255) << 8) | (G((dArr4[2] * d9) + (dArr4[1] * d8) + (dArr4[0] * d7)) & 255);
    }

    public static String t0(long j2) {
        return I(j2, 12884901888L) ? "Rgb" : I(j2, 12884901889L) ? "Xyz" : I(j2, 12884901890L) ? "Lab" : I(j2, 17179869187L) ? "Cmyk" : "Unknown";
    }

    public static final boolean u(int i2, int i3, int i4, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i5 + i2] != bArr2[i5 + i3]) {
                return false;
            }
        }
        return true;
    }

    public static final void u0(Context context, pz4 pz4Var) {
        int i2;
        pz4Var.getClass();
        int iOrdinal = pz4Var.ordinal();
        if (iOrdinal == 0) {
            i2 = R.string.lyrics_updated;
        } else if (iOrdinal == 1) {
            i2 = R.string.lyrics_nothing_better;
        } else if (iOrdinal == 2) {
            i2 = R.string.lyrics_not_found;
        } else if (iOrdinal == 3) {
            i2 = R.string.lyrics_offline;
        } else {
            if (iOrdinal != 4) {
                k91.d();
                return;
            }
            i2 = R.string.lyrics_no_other_match;
        }
        Toast.makeText(context, i2, 0).show();
    }

    public static qz1 v(im1 im1Var, zl1 zl1Var, v13 v13Var, int i2) {
        if ((i2 & 1) != 0) {
            zl1Var = de2.X;
        }
        lm1 lm1Var = (i2 & 2) != 0 ? lm1.X : lm1.h0;
        zl1 zl1VarD0 = dt1.d0(im1Var, zl1Var);
        qz1 h84Var = lm1Var == lm1.Y ? new h84(zl1VarD0, v13Var) : new qz1(zl1VarD0, true);
        h84Var.s0(lm1Var, h84Var, v13Var);
        return h84Var;
    }

    public static final CharSequence v0(CharSequence charSequence) {
        return charSequence.length() <= 5000 ? charSequence : (Character.isHighSurrogate(charSequence.charAt(4999)) && Character.isLowSurrogate(charSequence.charAt(5000))) ? rp8.z0(charSequence, 4999) : rp8.z0(charSequence, 5000);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (r12.o() == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object w(fk1 fk1Var) {
        j25 j25Var;
        u02 u02Var;
        if (fk1Var instanceof j25) {
            j25Var = (j25) fk1Var;
            int i2 = j25Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j25Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                j25Var = new j25(fk1Var);
            }
        }
        Object obj = j25Var.i0;
        jm1 jm1Var = jm1.X;
        int i3 = j25Var.j0;
        if (i3 == 0) {
            x32.R(obj);
            u02Var = u02.x0;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u02Var = j25Var.h0;
            x32.R(obj);
        }
        while (true) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            u02Var.getClass();
            long j2 = jUptimeMillis - u02.y0;
            if (u02.z0 || j2 < 800) {
                long jC = v62.C(800 - j2, 100L, 800L);
                j25Var.h0 = u02Var;
                j25Var.j0 = 1;
                if (s38.z0(jC, j25Var) == jm1Var) {
                    break;
                }
            } else {
                j25Var.h0 = null;
                j25Var.j0 = 2;
                dt0 dt0Var = new dt0(1, a52.N(j25Var));
                dt0Var.q();
                MessageQueue messageQueueMyQueue = Looper.myQueue();
                messageQueueMyQueue.getClass();
                k25 k25Var = new k25(dt0Var, (byte) 0);
                messageQueueMyQueue.addIdleHandler(k25Var);
                dt0Var.s(new yf4(messageQueueMyQueue, k25Var, (byte) 16));
            }
        }
        return jm1Var;
    }

    public static double w0(double d2) {
        double d3 = d2 / 100.0d;
        return (d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d;
    }

    public static final float x(x46 x46Var, y64 y64Var) {
        return y64Var == y64.X ? x46Var.c(y64Var) : x46Var.b(y64Var);
    }

    public static final Object x0(zl1 zl1Var, v13 v13Var, ek1 ek1Var) {
        Unsafe unsafe;
        long j2;
        zl1 zl1VarZ = ek1Var.z();
        zl1 zl1VarF0 = !((Boolean) zl1Var.E(new ne1((byte) 13), Boolean.FALSE)).booleanValue() ? zl1VarZ.f0(zl1Var) : dt1.V(zl1VarZ, zl1Var, false);
        y12.T(zl1VarF0);
        if (zl1VarF0 == zl1VarZ) {
            rp7 rp7Var = new rp7(ek1Var, zl1VarF0);
            return ur8.h(rp7Var, true, rp7Var, v13Var);
        }
        t tVar = t.U0;
        if (tt3.o0(zl1VarF0.k0(tVar), zl1VarZ.k0(tVar))) {
            yi9 yi9Var = new yi9(ek1Var, zl1VarF0);
            zl1 zl1Var2 = yi9Var.h0;
            Object objO0 = r55.o0(zl1Var2, null);
            try {
                return ur8.h(yi9Var, true, yi9Var, v13Var);
            } finally {
                r55.g0(zl1Var2, objO0);
            }
        }
        r32 r32Var = new r32(ek1Var, zl1VarF0);
        try {
            k75.k0(a52.N(a52.u(r32Var, r32Var, v13Var)), dj9.a);
            do {
                unsafe = vt.a;
                j2 = r32.j0;
                int intVolatile = unsafe.getIntVolatile(r32Var, j2);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        qi0.p("Already suspended");
                        return null;
                    }
                    Object objQ0 = dt1.q0(r32Var.Q());
                    if (objQ0 instanceof hd1) {
                        throw ((hd1) objQ0).a;
                    }
                    return objQ0;
                }
            } while (!unsafe.compareAndSwapInt(r32Var, j2, 0, 1));
            return jm1.X;
        } catch (Throwable th) {
            Throwable th2 = th;
            if (th2 instanceof p32) {
                th2 = ((p32) th2).X;
            }
            r32Var.u(new tg7(th2));
            throw th2;
        }
    }

    public static final float y(x46 x46Var, y64 y64Var) {
        return y64Var == y64.X ? x46Var.b(y64Var) : x46Var.c(y64Var);
    }

    public static void y0(Context context, ArrayList arrayList) throws IOException {
        JSONArray jSONArray = new JSONArray();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gm8 gm8Var = (gm8) obj;
            jSONArray.put(new JSONObject().put("id", gm8Var.a).put("at", gm8Var.b));
        }
        File file = new File(H(context), "index.json.part");
        String string = jSONArray.toString();
        string.getClass();
        kp2.B0(file, string, cx0.a);
        File file2 = new File(H(context), "index.json");
        file2.delete();
        file.renameTo(file2);
    }

    public static final void z(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            StringBuilder sbM = um2.m(j2, "size=", " offset=");
            sbM.append(j3);
            sbM.append(" byteCount=");
            sbM.append(j4);
            throw new ArrayIndexOutOfBoundsException(sbM.toString());
        }
    }

    public static void z0(File file, hm8 hm8Var) throws IOException {
        File file2 = new File(file.getParentFile(), wl1.n(file.getName(), ".part"));
        DataOutputStream dataOutputStream = new DataOutputStream(new DeflaterOutputStream(new FileOutputStream(file2)));
        try {
            dataOutputStream.writeInt(hm8Var.a);
            dataOutputStream.writeInt(hm8Var.b);
            dataOutputStream.write(hm8Var.c);
            dataOutputStream.close();
            file.delete();
            file2.renameTo(file);
        } finally {
        }
    }
}
