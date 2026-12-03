package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u95 extends i95 {
    public static final int[] E2 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean F2;
    public static boolean G2;
    public long A2;
    public long B2;
    public boolean C2;
    public int D2;
    public final Context L1;
    public final boolean M1;
    public final ya4 N1;
    public final byte O1;
    public final boolean P1;
    public final fr9 Q1;
    public final ge0 R1;
    public final xd5 S1;
    public final long T1;
    public final gr9 U1;
    public final PriorityQueue V1;
    public t3 W1;
    public boolean X1;
    public boolean Y1;
    public ht9 Z1;
    public boolean a2;
    public int b2;
    public List c2;
    public Surface d2;
    public zd6 e2;
    public d68 f2;
    public boolean g2;
    public int h2;
    public int i2;
    public long j2;
    public int k2;
    public int l2;
    public int m2;
    public fr7 n2;
    public long o2;
    public boolean p2;
    public long q2;
    public int r2;
    public long s2;
    public it9 t2;
    public it9 u2;
    public int v2;
    public boolean w2;
    public int x2;
    public t95 y2;
    public uq9 z2;

    /* JADX WARN: Illegal instructions before constructor call */
    public u95(s95 s95Var) {
        Context context = s95Var.a;
        super(context.getApplicationContext(), 2, s95Var.d, s95Var.c, s95Var.f, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.L1 = applicationContext;
        this.O1 = s95Var.i;
        this.Z1 = null;
        Handler handler = s95Var.g;
        yk2 yk2Var = s95Var.h;
        ya4 ya4Var = new ya4();
        if (yk2Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        ya4Var.X = handler;
        ya4Var.Y = yk2Var;
        this.N1 = ya4Var;
        this.M1 = this.Z1 == null;
        this.Q1 = new fr9(applicationContext, this, s95Var.e);
        this.R1 = new ge0();
        this.P1 = "NVIDIA".equals(Build.MANUFACTURER);
        this.f2 = d68.c;
        this.h2 = 1;
        this.i2 = 0;
        this.t2 = it9.d;
        this.x2 = 0;
        this.u2 = null;
        this.v2 = -1000;
        this.A2 = -9223372036854775807L;
        this.B2 = -9223372036854775807L;
        this.S1 = new xd5((byte) 6);
        this.V1 = new PriorityQueue();
        this.T1 = -15000L;
        this.U1 = new gr9();
        this.n2 = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean E0(String str) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (u95.class) {
            try {
                if (!F2) {
                    int i = Build.VERSION.SDK_INT;
                    char c = 28;
                    if (i <= 28) {
                        String str2 = Build.DEVICE;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -1339091551:
                                if (!str2.equals("dangal")) {
                                    z2 = -1;
                                    break;
                                } else {
                                    z2 = false;
                                    break;
                                }
                            case -1220081023:
                                if (str2.equals("dangalFHD")) {
                                    z2 = true;
                                    break;
                                }
                                break;
                            case -1220066608:
                                if (str2.equals("dangalUHD")) {
                                    z2 = 2;
                                    break;
                                }
                                break;
                            case -1012436106:
                                if (str2.equals("oneday")) {
                                    z2 = 3;
                                    break;
                                }
                                break;
                            case -760312546:
                                if (str2.equals("aquaman")) {
                                    z2 = 4;
                                    break;
                                }
                                break;
                            case -64886864:
                                if (str2.equals("magnolia")) {
                                    z2 = 5;
                                    break;
                                }
                                break;
                            case 3415681:
                                if (str2.equals("once")) {
                                    z2 = 6;
                                    break;
                                }
                                break;
                            case 825323514:
                                if (str2.equals("machuca")) {
                                    z2 = 7;
                                    break;
                                }
                                break;
                        }
                        switch (z2) {
                            default:
                                if (i > 27 || !"HWEML".equals(Build.DEVICE)) {
                                    String str3 = Build.MODEL;
                                    str3.getClass();
                                    switch (str3.hashCode()) {
                                        case -349662828:
                                            if (!str3.equals("AFTJMST12")) {
                                                z = -1;
                                                break;
                                            } else {
                                                z = false;
                                                break;
                                            }
                                        case -321033677:
                                            if (str3.equals("AFTKMST12")) {
                                                z = true;
                                                break;
                                            }
                                            break;
                                        case 2006354:
                                            if (str3.equals("AFTA")) {
                                                z = 2;
                                                break;
                                            }
                                            break;
                                        case 2006367:
                                            if (str3.equals("AFTN")) {
                                                z = 3;
                                                break;
                                            }
                                            break;
                                        case 2006371:
                                            if (str3.equals("AFTR")) {
                                                z = 4;
                                                break;
                                            }
                                            break;
                                        case 1785421873:
                                            if (str3.equals("AFTEU011")) {
                                                z = 5;
                                                break;
                                            }
                                            break;
                                        case 1785421876:
                                            if (str3.equals("AFTEU014")) {
                                                z = 6;
                                                break;
                                            }
                                            break;
                                        case 1798172390:
                                            if (str3.equals("AFTSO001")) {
                                                z = 7;
                                                break;
                                            }
                                            break;
                                        case 2119412532:
                                            if (str3.equals("AFTEUFF014")) {
                                                z = 8;
                                                break;
                                            }
                                            break;
                                    }
                                    switch (z) {
                                        default:
                                            if (i <= 26) {
                                                String str4 = Build.DEVICE;
                                                str4.getClass();
                                                switch (str4.hashCode()) {
                                                    case -2144781245:
                                                        if (!str4.equals("GIONEE_SWW1609")) {
                                                            c = 65535;
                                                            break;
                                                        } else {
                                                            c = 0;
                                                            break;
                                                        }
                                                    case -2144781185:
                                                        if (str4.equals("GIONEE_SWW1627")) {
                                                            c = 1;
                                                            break;
                                                        }
                                                        break;
                                                    case -2144781160:
                                                        if (str4.equals("GIONEE_SWW1631")) {
                                                            c = 2;
                                                            break;
                                                        }
                                                        break;
                                                    case -2097309513:
                                                        if (str4.equals("K50a40")) {
                                                            c = 3;
                                                            break;
                                                        }
                                                        break;
                                                    case -2022874474:
                                                        if (str4.equals("CP8676_I02")) {
                                                            c = 4;
                                                            break;
                                                        }
                                                        break;
                                                    case -1978993182:
                                                        if (str4.equals("NX541J")) {
                                                            c = 5;
                                                            break;
                                                        }
                                                        break;
                                                    case -1978990237:
                                                        if (str4.equals("NX573J")) {
                                                            c = 6;
                                                            break;
                                                        }
                                                        break;
                                                    case -1936688988:
                                                        if (str4.equals("PGN528")) {
                                                            c = 7;
                                                            break;
                                                        }
                                                        break;
                                                    case -1936688066:
                                                        if (str4.equals("PGN610")) {
                                                            c = '\b';
                                                            break;
                                                        }
                                                        break;
                                                    case -1936688065:
                                                        if (str4.equals("PGN611")) {
                                                            c = '\t';
                                                            break;
                                                        }
                                                        break;
                                                    case -1931988508:
                                                        if (str4.equals("AquaPowerM")) {
                                                            c = '\n';
                                                            break;
                                                        }
                                                        break;
                                                    case -1885099851:
                                                        if (str4.equals("RAIJIN")) {
                                                            c = 11;
                                                            break;
                                                        }
                                                        break;
                                                    case -1696512866:
                                                        if (str4.equals("XT1663")) {
                                                            c = '\f';
                                                            break;
                                                        }
                                                        break;
                                                    case -1680025915:
                                                        if (str4.equals("ComioS1")) {
                                                            c = '\r';
                                                            break;
                                                        }
                                                        break;
                                                    case -1615810839:
                                                        if (str4.equals("Phantom6")) {
                                                            c = 14;
                                                            break;
                                                        }
                                                        break;
                                                    case -1600724499:
                                                        if (str4.equals("pacificrim")) {
                                                            c = 15;
                                                            break;
                                                        }
                                                        break;
                                                    case -1554255044:
                                                        if (str4.equals("vernee_M5")) {
                                                            c = 16;
                                                            break;
                                                        }
                                                        break;
                                                    case -1481772737:
                                                        if (str4.equals("panell_dl")) {
                                                            c = 17;
                                                            break;
                                                        }
                                                        break;
                                                    case -1481772730:
                                                        if (str4.equals("panell_ds")) {
                                                            c = 18;
                                                            break;
                                                        }
                                                        break;
                                                    case -1481772729:
                                                        if (str4.equals("panell_dt")) {
                                                            c = 19;
                                                            break;
                                                        }
                                                        break;
                                                    case -1320080169:
                                                        if (str4.equals("GiONEE_GBL7319")) {
                                                            c = 20;
                                                            break;
                                                        }
                                                        break;
                                                    case -1217592143:
                                                        if (str4.equals("BRAVIA_ATV2")) {
                                                            c = 21;
                                                            break;
                                                        }
                                                        break;
                                                    case -1180384755:
                                                        if (str4.equals("iris60")) {
                                                            c = 22;
                                                            break;
                                                        }
                                                        break;
                                                    case -1139198265:
                                                        if (str4.equals("Slate_Pro")) {
                                                            c = 23;
                                                            break;
                                                        }
                                                        break;
                                                    case -1052835013:
                                                        if (str4.equals("namath")) {
                                                            c = 24;
                                                            break;
                                                        }
                                                        break;
                                                    case -993250464:
                                                        if (str4.equals("A10-70F")) {
                                                            c = 25;
                                                            break;
                                                        }
                                                        break;
                                                    case -993250458:
                                                        if (str4.equals("A10-70L")) {
                                                            c = 26;
                                                            break;
                                                        }
                                                        break;
                                                    case -965403638:
                                                        if (str4.equals("s905x018")) {
                                                            c = 27;
                                                            break;
                                                        }
                                                        break;
                                                    case -958336948:
                                                        if (!str4.equals("ELUGA_Ray_X")) {
                                                        }
                                                        break;
                                                    case -879245230:
                                                        if (str4.equals("tcl_eu")) {
                                                            c = 29;
                                                            break;
                                                        }
                                                        break;
                                                    case -842500323:
                                                        if (str4.equals("nicklaus_f")) {
                                                            c = 30;
                                                            break;
                                                        }
                                                        break;
                                                    case -821392978:
                                                        if (str4.equals("A7000-a")) {
                                                            c = 31;
                                                            break;
                                                        }
                                                        break;
                                                    case -797483286:
                                                        if (str4.equals("SVP-DTV15")) {
                                                            c = ' ';
                                                            break;
                                                        }
                                                        break;
                                                    case -794946968:
                                                        if (str4.equals("watson")) {
                                                            c = '!';
                                                            break;
                                                        }
                                                        break;
                                                    case -788334647:
                                                        if (str4.equals("whyred")) {
                                                            c = '\"';
                                                            break;
                                                        }
                                                        break;
                                                    case -782144577:
                                                        if (str4.equals("OnePlus5T")) {
                                                            c = '#';
                                                            break;
                                                        }
                                                        break;
                                                    case -575125681:
                                                        if (str4.equals("GiONEE_CBL7513")) {
                                                            c = '$';
                                                            break;
                                                        }
                                                        break;
                                                    case -521118391:
                                                        if (str4.equals("GIONEE_GBL7360")) {
                                                            c = '%';
                                                            break;
                                                        }
                                                        break;
                                                    case -430914369:
                                                        if (str4.equals("Pixi4-7_3G")) {
                                                            c = '&';
                                                            break;
                                                        }
                                                        break;
                                                    case -290434366:
                                                        if (str4.equals("taido_row")) {
                                                            c = '\'';
                                                            break;
                                                        }
                                                        break;
                                                    case -282781963:
                                                        if (str4.equals("BLACK-1X")) {
                                                            c = '(';
                                                            break;
                                                        }
                                                        break;
                                                    case -277133239:
                                                        if (str4.equals("Z12_PRO")) {
                                                            c = ')';
                                                            break;
                                                        }
                                                        break;
                                                    case -173639913:
                                                        if (str4.equals("ELUGA_A3_Pro")) {
                                                            c = '*';
                                                            break;
                                                        }
                                                        break;
                                                    case -56598463:
                                                        if (str4.equals("woods_fn")) {
                                                            c = '+';
                                                            break;
                                                        }
                                                        break;
                                                    case 2126:
                                                        if (str4.equals("C1")) {
                                                            c = ',';
                                                            break;
                                                        }
                                                        break;
                                                    case 2564:
                                                        if (str4.equals("Q5")) {
                                                            c = '-';
                                                            break;
                                                        }
                                                        break;
                                                    case 2715:
                                                        if (str4.equals("V1")) {
                                                            c = '.';
                                                            break;
                                                        }
                                                        break;
                                                    case 2719:
                                                        if (str4.equals("V5")) {
                                                            c = '/';
                                                            break;
                                                        }
                                                        break;
                                                    case 3091:
                                                        if (str4.equals("b5")) {
                                                            c = '0';
                                                            break;
                                                        }
                                                        break;
                                                    case 3483:
                                                        if (str4.equals("mh")) {
                                                            c = '1';
                                                            break;
                                                        }
                                                        break;
                                                    case 73405:
                                                        if (str4.equals("JGZ")) {
                                                            c = '2';
                                                            break;
                                                        }
                                                        break;
                                                    case 75537:
                                                        if (str4.equals("M04")) {
                                                            c = '3';
                                                            break;
                                                        }
                                                        break;
                                                    case 75739:
                                                        if (str4.equals("M5c")) {
                                                            c = '4';
                                                            break;
                                                        }
                                                        break;
                                                    case 76779:
                                                        if (str4.equals("MX6")) {
                                                            c = '5';
                                                            break;
                                                        }
                                                        break;
                                                    case 78669:
                                                        if (str4.equals("P85")) {
                                                            c = '6';
                                                            break;
                                                        }
                                                        break;
                                                    case 79305:
                                                        if (str4.equals("PLE")) {
                                                            c = '7';
                                                            break;
                                                        }
                                                        break;
                                                    case 80618:
                                                        if (str4.equals("QX1")) {
                                                            c = '8';
                                                            break;
                                                        }
                                                        break;
                                                    case 88274:
                                                        if (str4.equals("Z80")) {
                                                            c = '9';
                                                            break;
                                                        }
                                                        break;
                                                    case 98846:
                                                        if (str4.equals("cv1")) {
                                                            c = ':';
                                                            break;
                                                        }
                                                        break;
                                                    case 98848:
                                                        if (str4.equals("cv3")) {
                                                            c = ';';
                                                            break;
                                                        }
                                                        break;
                                                    case 99329:
                                                        if (str4.equals("deb")) {
                                                            c = '<';
                                                            break;
                                                        }
                                                        break;
                                                    case 101481:
                                                        if (str4.equals("flo")) {
                                                            c = '=';
                                                            break;
                                                        }
                                                        break;
                                                    case 1513190:
                                                        if (str4.equals("1601")) {
                                                            c = '>';
                                                            break;
                                                        }
                                                        break;
                                                    case 1514184:
                                                        if (str4.equals("1713")) {
                                                            c = '?';
                                                            break;
                                                        }
                                                        break;
                                                    case 1514185:
                                                        if (str4.equals("1714")) {
                                                            c = '@';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133089:
                                                        if (str4.equals("F01H")) {
                                                            c = 'A';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133091:
                                                        if (str4.equals("F01J")) {
                                                            c = 'B';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133120:
                                                        if (str4.equals("F02H")) {
                                                            c = 'C';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133151:
                                                        if (str4.equals("F03H")) {
                                                            c = 'D';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133182:
                                                        if (str4.equals("F04H")) {
                                                            c = 'E';
                                                            break;
                                                        }
                                                        break;
                                                    case 2133184:
                                                        if (str4.equals("F04J")) {
                                                            c = 'F';
                                                            break;
                                                        }
                                                        break;
                                                    case 2436959:
                                                        if (str4.equals("P681")) {
                                                            c = 'G';
                                                            break;
                                                        }
                                                        break;
                                                    case 2463773:
                                                        if (str4.equals("Q350")) {
                                                            c = 'H';
                                                            break;
                                                        }
                                                        break;
                                                    case 2464648:
                                                        if (str4.equals("Q427")) {
                                                            c = 'I';
                                                            break;
                                                        }
                                                        break;
                                                    case 2689555:
                                                        if (str4.equals("XE2X")) {
                                                            c = 'J';
                                                            break;
                                                        }
                                                        break;
                                                    case 3154429:
                                                        if (str4.equals("fugu")) {
                                                            c = 'K';
                                                            break;
                                                        }
                                                        break;
                                                    case 3284551:
                                                        if (str4.equals("kate")) {
                                                            c = 'L';
                                                            break;
                                                        }
                                                        break;
                                                    case 3351335:
                                                        if (str4.equals("mido")) {
                                                            c = 'M';
                                                            break;
                                                        }
                                                        break;
                                                    case 3386211:
                                                        if (str4.equals("p212")) {
                                                            c = 'N';
                                                            break;
                                                        }
                                                        break;
                                                    case 41325051:
                                                        if (str4.equals("MEIZU_M5")) {
                                                            c = 'O';
                                                            break;
                                                        }
                                                        break;
                                                    case 51349633:
                                                        if (str4.equals("601LV")) {
                                                            c = 'P';
                                                            break;
                                                        }
                                                        break;
                                                    case 51350594:
                                                        if (str4.equals("602LV")) {
                                                            c = 'Q';
                                                            break;
                                                        }
                                                        break;
                                                    case 55178625:
                                                        if (str4.equals("Aura_Note_2")) {
                                                            c = 'R';
                                                            break;
                                                        }
                                                        break;
                                                    case 61542055:
                                                        if (str4.equals("A1601")) {
                                                            c = 'S';
                                                            break;
                                                        }
                                                        break;
                                                    case 65355429:
                                                        if (str4.equals("E5643")) {
                                                            c = 'T';
                                                            break;
                                                        }
                                                        break;
                                                    case 66214468:
                                                        if (str4.equals("F3111")) {
                                                            c = 'U';
                                                            break;
                                                        }
                                                        break;
                                                    case 66214470:
                                                        if (str4.equals("F3113")) {
                                                            c = 'V';
                                                            break;
                                                        }
                                                        break;
                                                    case 66214473:
                                                        if (str4.equals("F3116")) {
                                                            c = 'W';
                                                            break;
                                                        }
                                                        break;
                                                    case 66215429:
                                                        if (str4.equals("F3211")) {
                                                            c = 'X';
                                                            break;
                                                        }
                                                        break;
                                                    case 66215431:
                                                        if (str4.equals("F3213")) {
                                                            c = 'Y';
                                                            break;
                                                        }
                                                        break;
                                                    case 66215433:
                                                        if (str4.equals("F3215")) {
                                                            c = 'Z';
                                                            break;
                                                        }
                                                        break;
                                                    case 66216390:
                                                        if (str4.equals("F3311")) {
                                                            c = '[';
                                                            break;
                                                        }
                                                        break;
                                                    case 76402249:
                                                        if (str4.equals("PRO7S")) {
                                                            c = '\\';
                                                            break;
                                                        }
                                                        break;
                                                    case 76404105:
                                                        if (str4.equals("Q4260")) {
                                                            c = ']';
                                                            break;
                                                        }
                                                        break;
                                                    case 76404911:
                                                        if (str4.equals("Q4310")) {
                                                            c = '^';
                                                            break;
                                                        }
                                                        break;
                                                    case 80963634:
                                                        if (str4.equals("V23GB")) {
                                                            c = '_';
                                                            break;
                                                        }
                                                        break;
                                                    case 82882791:
                                                        if (str4.equals("X3_HK")) {
                                                            c = '`';
                                                            break;
                                                        }
                                                        break;
                                                    case 98715550:
                                                        if (str4.equals("i9031")) {
                                                            c = 'a';
                                                            break;
                                                        }
                                                        break;
                                                    case 101370885:
                                                        if (str4.equals("l5460")) {
                                                            c = 'b';
                                                            break;
                                                        }
                                                        break;
                                                    case 102844228:
                                                        if (str4.equals("le_x6")) {
                                                            c = 'c';
                                                            break;
                                                        }
                                                        break;
                                                    case 165221241:
                                                        if (str4.equals("A2016a40")) {
                                                            c = 'd';
                                                            break;
                                                        }
                                                        break;
                                                    case 182191441:
                                                        if (str4.equals("CPY83_I00")) {
                                                            c = 'e';
                                                            break;
                                                        }
                                                        break;
                                                    case 245388979:
                                                        if (str4.equals("marino_f")) {
                                                            c = 'f';
                                                            break;
                                                        }
                                                        break;
                                                    case 287431619:
                                                        if (str4.equals("griffin")) {
                                                            c = 'g';
                                                            break;
                                                        }
                                                        break;
                                                    case 307593612:
                                                        if (str4.equals("A7010a48")) {
                                                            c = 'h';
                                                            break;
                                                        }
                                                        break;
                                                    case 308517133:
                                                        if (str4.equals("A7020a48")) {
                                                            c = 'i';
                                                            break;
                                                        }
                                                        break;
                                                    case 316215098:
                                                        if (str4.equals("TB3-730F")) {
                                                            c = 'j';
                                                            break;
                                                        }
                                                        break;
                                                    case 316215116:
                                                        if (str4.equals("TB3-730X")) {
                                                            c = 'k';
                                                            break;
                                                        }
                                                        break;
                                                    case 316246811:
                                                        if (str4.equals("TB3-850F")) {
                                                            c = 'l';
                                                            break;
                                                        }
                                                        break;
                                                    case 316246818:
                                                        if (str4.equals("TB3-850M")) {
                                                            c = 'm';
                                                            break;
                                                        }
                                                        break;
                                                    case 407160593:
                                                        if (str4.equals("Pixi5-10_4G")) {
                                                            c = 'n';
                                                            break;
                                                        }
                                                        break;
                                                    case 507412548:
                                                        if (str4.equals("QM16XE_U")) {
                                                            c = 'o';
                                                            break;
                                                        }
                                                        break;
                                                    case 793982701:
                                                        if (str4.equals("GIONEE_WBL5708")) {
                                                            c = 'p';
                                                            break;
                                                        }
                                                        break;
                                                    case 794038622:
                                                        if (str4.equals("GIONEE_WBL7365")) {
                                                            c = 'q';
                                                            break;
                                                        }
                                                        break;
                                                    case 794040393:
                                                        if (str4.equals("GIONEE_WBL7519")) {
                                                            c = 'r';
                                                            break;
                                                        }
                                                        break;
                                                    case 835649806:
                                                        if (str4.equals("manning")) {
                                                            c = 's';
                                                            break;
                                                        }
                                                        break;
                                                    case 917340916:
                                                        if (str4.equals("A7000plus")) {
                                                            c = 't';
                                                            break;
                                                        }
                                                        break;
                                                    case 958008161:
                                                        if (str4.equals("j2xlteins")) {
                                                            c = 'u';
                                                            break;
                                                        }
                                                        break;
                                                    case 1060579533:
                                                        if (str4.equals("panell_d")) {
                                                            c = 'v';
                                                            break;
                                                        }
                                                        break;
                                                    case 1150207623:
                                                        if (str4.equals("LS-5017")) {
                                                            c = 'w';
                                                            break;
                                                        }
                                                        break;
                                                    case 1176899427:
                                                        if (str4.equals("itel_S41")) {
                                                            c = 'x';
                                                            break;
                                                        }
                                                        break;
                                                    case 1280332038:
                                                        if (str4.equals("hwALE-H")) {
                                                            c = 'y';
                                                            break;
                                                        }
                                                        break;
                                                    case 1306947716:
                                                        if (str4.equals("EverStar_S")) {
                                                            c = 'z';
                                                            break;
                                                        }
                                                        break;
                                                    case 1349174697:
                                                        if (str4.equals("htc_e56ml_dtul")) {
                                                            c = '{';
                                                            break;
                                                        }
                                                        break;
                                                    case 1522194893:
                                                        if (str4.equals("woods_f")) {
                                                            c = '|';
                                                            break;
                                                        }
                                                        break;
                                                    case 1691543273:
                                                        if (str4.equals("CPH1609")) {
                                                            c = '}';
                                                            break;
                                                        }
                                                        break;
                                                    case 1691544261:
                                                        if (str4.equals("CPH1715")) {
                                                            c = '~';
                                                            break;
                                                        }
                                                        break;
                                                    case 1709443163:
                                                        if (str4.equals("iball8735_9806")) {
                                                            c = 127;
                                                            break;
                                                        }
                                                        break;
                                                    case 1865889110:
                                                        if (str4.equals("santoni")) {
                                                            c = 128;
                                                            break;
                                                        }
                                                        break;
                                                    case 1906253259:
                                                        if (str4.equals("PB2-670M")) {
                                                            c = 129;
                                                            break;
                                                        }
                                                        break;
                                                    case 1977196784:
                                                        if (str4.equals("Infinix-X572")) {
                                                            c = 130;
                                                            break;
                                                        }
                                                        break;
                                                    case 2006372676:
                                                        if (str4.equals("BRAVIA_ATV3_4K")) {
                                                            c = 131;
                                                            break;
                                                        }
                                                        break;
                                                    case 2019281702:
                                                        if (str4.equals("DM-01K")) {
                                                            c = 132;
                                                            break;
                                                        }
                                                        break;
                                                    case 2029784656:
                                                        if (str4.equals("HWBLN-H")) {
                                                            c = 133;
                                                            break;
                                                        }
                                                        break;
                                                    case 2030379515:
                                                        if (str4.equals("HWCAM-H")) {
                                                            c = 134;
                                                            break;
                                                        }
                                                        break;
                                                    case 2033393791:
                                                        if (str4.equals("ASUS_X00AD_2")) {
                                                            c = 135;
                                                            break;
                                                        }
                                                        break;
                                                    case 2047190025:
                                                        if (str4.equals("ELUGA_Note")) {
                                                            c = 136;
                                                            break;
                                                        }
                                                        break;
                                                    case 2047252157:
                                                        if (str4.equals("ELUGA_Prim")) {
                                                            c = 137;
                                                            break;
                                                        }
                                                        break;
                                                    case 2048319463:
                                                        if (str4.equals("HWVNS-H")) {
                                                            c = 138;
                                                            break;
                                                        }
                                                        break;
                                                    case 2048855701:
                                                        if (str4.equals("HWWAS-H")) {
                                                            c = 139;
                                                            break;
                                                        }
                                                        break;
                                                }
                                                switch (c) {
                                                    default:
                                                        if (str3.equals("JSN-L21")) {
                                                        }
                                                        break;
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 7:
                                                    case '\b':
                                                    case '\t':
                                                    case DictionaryEntry.BASE_FORM /* 10 */:
                                                    case DictionaryEntry.READING /* 11 */:
                                                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                                                    case '\r':
                                                    case 14:
                                                    case 15:
                                                    case 16:
                                                    case 17:
                                                    case 18:
                                                    case 19:
                                                    case 20:
                                                    case 21:
                                                    case 22:
                                                    case 23:
                                                    case 24:
                                                    case 25:
                                                    case 26:
                                                    case 27:
                                                    case 28:
                                                    case 29:
                                                    case 30:
                                                    case 31:
                                                    case ' ':
                                                    case '!':
                                                    case '\"':
                                                    case '#':
                                                    case '$':
                                                    case '%':
                                                    case '&':
                                                    case '\'':
                                                    case '(':
                                                    case ')':
                                                    case '*':
                                                    case '+':
                                                    case ',':
                                                    case '-':
                                                    case '.':
                                                    case '/':
                                                    case '0':
                                                    case '1':
                                                    case '2':
                                                    case '3':
                                                    case '4':
                                                    case '5':
                                                    case '6':
                                                    case '7':
                                                    case '8':
                                                    case '9':
                                                    case ':':
                                                    case ';':
                                                    case '<':
                                                    case '=':
                                                    case '>':
                                                    case '?':
                                                    case '@':
                                                    case 'A':
                                                    case 'B':
                                                    case 'C':
                                                    case 'D':
                                                    case 'E':
                                                    case 'F':
                                                    case 'G':
                                                    case 'H':
                                                    case 'I':
                                                    case 'J':
                                                    case 'K':
                                                    case 'L':
                                                    case 'M':
                                                    case 'N':
                                                    case 'O':
                                                    case 'P':
                                                    case 'Q':
                                                    case 'R':
                                                    case 'S':
                                                    case 'T':
                                                    case 'U':
                                                    case 'V':
                                                    case 'W':
                                                    case 'X':
                                                    case 'Y':
                                                    case 'Z':
                                                    case '[':
                                                    case '\\':
                                                    case ']':
                                                    case '^':
                                                    case '_':
                                                    case '`':
                                                    case 'a':
                                                    case 'b':
                                                    case 'c':
                                                    case 'd':
                                                    case 'e':
                                                    case 'f':
                                                    case 'g':
                                                    case 'h':
                                                    case 'i':
                                                    case 'j':
                                                    case 'k':
                                                    case 'l':
                                                    case 'm':
                                                    case 'n':
                                                    case 'o':
                                                    case 'p':
                                                    case 'q':
                                                    case 'r':
                                                    case 's':
                                                    case 't':
                                                    case 'u':
                                                    case 'v':
                                                    case 'w':
                                                    case 'x':
                                                    case 'y':
                                                    case 'z':
                                                    case '{':
                                                    case '|':
                                                    case '}':
                                                    case '~':
                                                    case 127:
                                                    case 128:
                                                    case 129:
                                                    case 130:
                                                    case 131:
                                                    case 132:
                                                    case 133:
                                                    case 134:
                                                    case 135:
                                                    case 136:
                                                    case 137:
                                                    case 138:
                                                    case 139:
                                                        z3 = true;
                                                        break;
                                                }
                                            }
                                            break;
                                        case false:
                                        case true:
                                        case true:
                                        case true:
                                        case true:
                                        case true:
                                        case true:
                                        case true:
                                        case true:
                                            break;
                                    }
                                }
                                break;
                            case false:
                            case true:
                            case true:
                            case true:
                            case true:
                            case true:
                            case true:
                            case true:
                                break;
                        }
                        G2 = z3;
                        F2 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return G2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int F0(f95 f95Var, jx2 jx2Var) {
        int i = jx2Var.v;
        int i2 = jx2Var.w;
        if (i != -1 && i2 != -1) {
            String str = jx2Var.o;
            str.getClass();
            char c = 1;
            if ("video/dolby-vision".equals(str)) {
                Pair pairB = a71.b(jx2Var);
                if (pairB == null) {
                    str = "video/hevc";
                } else {
                    int iIntValue = ((Integer) pairB.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    }
                }
            }
            switch (str.hashCode()) {
                case -1664118616:
                    if (!str.equals("video/3gpp")) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case -1662735862:
                    if (!str.equals("video/av01")) {
                    }
                    break;
                case -1662541442:
                    if (str.equals("video/hevc")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1187890754:
                    if (str.equals("video/mp4v-es")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1599127256:
                    if (str.equals("video/x-vnd.on2.vp8")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 3:
                case 5:
                    return ((i * i2) * 3) / 4;
                case 2:
                    return Math.max(2097152, ((i * i2) * 3) / 4);
                case 4:
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !f95Var.f)))) {
                        return ((ao9.e(i2, 16) * ao9.e(i, 16)) * 768) / 4;
                    }
                    break;
                case 6:
                    return ((i * i2) * 3) / 8;
            }
        }
        return -1;
    }

    public static List G0(Context context, j95 j95Var, jx2 jx2Var, boolean z, boolean z2) {
        List listE;
        String str = jx2Var.o;
        if (str == null) {
            xt2 xt2Var = fm3.Y;
            return jd7.i0;
        }
        if ("video/dolby-vision".equals(str) && !v62.J(context)) {
            String strC = o95.c(jx2Var);
            if (strC == null) {
                xt2 xt2Var2 = fm3.Y;
                listE = jd7.i0;
            } else {
                listE = j95Var.e(strC, z, z2);
            }
            if (!listE.isEmpty()) {
                return listE;
            }
        }
        return o95.g(j95Var, jx2Var, z, z2);
    }

    public static int H0(f95 f95Var, jx2 jx2Var) {
        int i = jx2Var.p;
        List list = jx2Var.r;
        if (i == -1) {
            return F0(f95Var, jx2Var);
        }
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += ((byte[]) list.get(i2)).length;
        }
        return jx2Var.p + length;
    }

    @Override // defpackage.i95
    public final int A0(j95 j95Var, jx2 jx2Var) {
        boolean z;
        byte b = 0;
        if (!tj5.j(jx2Var.o)) {
            return ha0.c(0, 0, 0, 0);
        }
        boolean z2 = jx2Var.s != null;
        Context context = this.L1;
        List listG0 = G0(context, j95Var, jx2Var, z2, false);
        if (z2 && listG0.isEmpty()) {
            listG0 = G0(context, j95Var, jx2Var, false, false);
        }
        if (listG0.isEmpty()) {
            return ha0.c(1, 0, 0, 0);
        }
        int i = jx2Var.P;
        if (i != 0 && i != 2) {
            return ha0.c(2, 0, 0, 0);
        }
        f95 f95Var = (f95) listG0.get(0);
        boolean zE = f95Var.e(context, jx2Var);
        if (zE) {
            z = true;
        } else {
            for (int i2 = 1; i2 < listG0.size(); i2++) {
                f95 f95Var2 = (f95) listG0.get(i2);
                if (f95Var2.e(context, jx2Var)) {
                    z = false;
                    zE = true;
                    f95Var = f95Var2;
                    break;
                }
            }
            z = true;
        }
        byte b2 = 4;
        int i3 = zE ? 4 : 3;
        int i4 = f95Var.f(jx2Var) ? 16 : 8;
        int i5 = f95Var.g ? 64 : 0;
        int i6 = z ? 128 : 0;
        if ("video/dolby-vision".equals(jx2Var.o) && !v62.J(context)) {
            i6 = 256;
        }
        if (zE) {
            List listG02 = G0(context, j95Var, jx2Var, z2, true);
            if (!listG02.isEmpty()) {
                HashMap map = o95.a;
                ArrayList arrayList = new ArrayList(listG02);
                Collections.sort(arrayList, new dd1(new k95(context, jx2Var, b), b2));
                f95 f95Var3 = (f95) arrayList.get(0);
                if (f95Var3.e(context, jx2Var) && f95Var3.f(jx2Var)) {
                    b = 32;
                }
            }
        }
        return i3 | i4 | b | i5 | i6;
    }

    @Override // defpackage.i95, defpackage.ha0
    public final void C(float f, float f2) throws hk2 {
        super.C(f, f2);
        ht9 ht9Var = this.Z1;
        if (ht9Var != null) {
            ht9Var.g(f);
        } else {
            this.Q1.h(f);
        }
        gr9 gr9Var = this.U1;
        if (gr9Var != null) {
            gr9Var.c(f);
        }
    }

    @Override // defpackage.ha0
    public final boolean F(long j) {
        if (this.u1 == -9223372036854775807L || j < this.o2) {
            return false;
        }
        long j2 = this.C1;
        return j2 == -9223372036854775807L || j > j2;
    }

    @Override // defpackage.i95
    public final xt1 I(f95 f95Var, jx2 jx2Var, jx2 jx2Var2, boolean z) {
        int i;
        xt1 xt1VarB = f95Var.b(jx2Var, jx2Var2);
        float f = jx2Var.z;
        float f2 = jx2Var2.z;
        int i2 = xt1VarB.e;
        t3 t3Var = this.W1;
        t3Var.getClass();
        if (jx2Var2.v > t3Var.a || jx2Var2.w > t3Var.b) {
            i2 |= 256;
        }
        if (H0(f95Var, jx2Var2) > t3Var.c) {
            i2 |= 64;
        }
        if (this.i2 != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!f95Var.f || !z))) {
            if (Math.abs((Math.max(f2, f) / Math.min(f2, f)) - Math.round(r10)) > 0.01f) {
                i2 |= 65536;
            }
        }
        int i3 = i2;
        return new xt1(f95Var.a, jx2Var, jx2Var2, i3 != 0 ? 0 : xt1VarB.d, i3);
    }

    public final Surface I0(f95 f95Var) {
        ht9 ht9Var = this.Z1;
        if (ht9Var != null) {
            return ht9Var.getInputSurface();
        }
        Surface surface = this.d2;
        if (surface != null) {
            return surface;
        }
        zd6 zd6Var = null;
        if (Build.VERSION.SDK_INT >= 35 && f95Var.i) {
            return null;
        }
        w02.L(Q0(f95Var));
        zd6 zd6Var2 = this.e2;
        if (zd6Var2 != null && zd6Var2.X != f95Var.f) {
            if (zd6Var2 != null) {
                zd6Var2.release();
                this.e2 = null;
            } else {
                zd6Var = zd6Var2;
            }
            zd6Var2 = zd6Var;
        }
        if (zd6Var2 != null) {
            return zd6Var2;
        }
        zd6 zd6VarB = zd6.b(f95Var.f);
        this.e2 = zd6VarB;
        return zd6VarB;
    }

    @Override // defpackage.i95
    public final e95 J(IllegalStateException illegalStateException, f95 f95Var) {
        Surface surface = this.d2;
        p95 p95Var = new p95(illegalStateException, f95Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return p95Var;
    }

    public final boolean J0(f95 f95Var) {
        if (this.Z1 != null) {
            return true;
        }
        Surface surface = this.d2;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && f95Var.i) || Q0(f95Var);
        }
        return true;
    }

    public final boolean K0(ut1 ut1Var) {
        if (j() || ut1Var.c(536870912)) {
            return true;
        }
        long j = this.B2;
        return j == -9223372036854775807L || j - (ut1Var.k0 - this.B1.c) <= 100000;
    }

    public final void L0() {
        if (this.k2 > 0) {
            this.k0.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.j2;
            int i = this.k2;
            ya4 ya4Var = this.N1;
            Handler handler = (Handler) ya4Var.X;
            if (handler != null) {
                handler.post(new zs9(ya4Var, i, j));
            }
            this.k2 = 0;
            this.j2 = jElapsedRealtime;
        }
    }

    public final void M0() {
        b95 b95Var;
        if (this.w2 && (b95Var = this.R0) != null) {
            this.y2 = new t95(this, b95Var);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                b95Var.f(bundle);
            }
        }
    }

    public final void N0(b95 b95Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        b95Var.o(i, j);
        Trace.endSection();
        this.A1.e++;
        this.l2 = 0;
        if (this.Z1 == null) {
            it9 it9Var = this.t2;
            boolean zEquals = it9Var.equals(it9.d);
            ya4 ya4Var = this.N1;
            if (!zEquals && !it9Var.equals(this.u2)) {
                this.u2 = it9Var;
                ya4Var.U(it9Var);
            }
            fr9 fr9Var = this.Q1;
            boolean z = fr9Var.e != 3;
            fr9Var.e = 3;
            fr9Var.l.getClass();
            fr9Var.g = ao9.L(SystemClock.elapsedRealtime());
            if (!z || (surface = this.d2) == null) {
                return;
            }
            Handler handler = (Handler) ya4Var.X;
            if (handler != null) {
                handler.post(new um0(ya4Var, surface, SystemClock.elapsedRealtime(), (byte) 3));
            }
            this.g2 = true;
        }
    }

    public final void O0(Object obj) throws hk2 {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.d2;
        ya4 ya4Var = this.N1;
        if (surface2 == surface) {
            if (surface != null) {
                it9 it9Var = this.u2;
                if (it9Var != null) {
                    ya4Var.U(it9Var);
                }
                Surface surface3 = this.d2;
                if (surface3 == null || !this.g2 || (handler = (Handler) ya4Var.X) == null) {
                    return;
                }
                handler.post(new um0(ya4Var, surface3, SystemClock.elapsedRealtime(), (byte) 3));
                return;
            }
            return;
        }
        this.d2 = surface;
        ht9 ht9Var = this.Z1;
        fr9 fr9Var = this.Q1;
        if (ht9Var == null) {
            fr9Var.g(surface);
        }
        this.g2 = false;
        byte b = this.l0;
        b95 b95Var = this.R0;
        if (b95Var != null && this.Z1 == null) {
            f95 f95Var = this.Y0;
            f95Var.getClass();
            if (!J0(f95Var) || this.X1) {
                o0();
                Y();
            } else {
                Surface surfaceI0 = I0(f95Var);
                if (surfaceI0 != null) {
                    b95Var.w(surfaceI0);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        w57.m();
                        return;
                    }
                    b95Var.n();
                }
            }
        }
        if (surface != null) {
            it9 it9Var2 = this.u2;
            if (it9Var2 != null) {
                ya4Var.U(it9Var2);
            }
        } else {
            this.u2 = null;
            ht9 ht9Var2 = this.Z1;
            if (ht9Var2 != null) {
                ht9Var2.k();
            }
        }
        if (b == 2) {
            ht9 ht9Var3 = this.Z1;
            if (ht9Var3 != null) {
                ht9Var3.q(true);
            } else {
                fr9Var.c(true);
            }
        }
        M0();
    }

    @Override // defpackage.i95
    public final int P(ut1 ut1Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.n2 == null && !this.w2) || ut1Var.k0 >= this.p0 || K0(ut1Var)) ? 0 : 32;
        }
        return 0;
    }

    public final boolean P0(long j, long j2, boolean z, boolean z2) throws hk2 {
        if (this.Z1 != null && this.M1) {
            j2 -= -this.A2;
        }
        if (j < -500000 && !z) {
            in7 in7Var = this.m0;
            in7Var.getClass();
            int iM = in7Var.m(j2 - this.o0);
            if (iM != 0) {
                this.o2 = j2;
                rt1 rt1Var = this.A1;
                PriorityQueue priorityQueue = this.V1;
                if (z2) {
                    int i = rt1Var.d + iM;
                    rt1Var.d = i;
                    rt1Var.f += this.m2;
                    rt1Var.d = priorityQueue.size() + i;
                } else {
                    rt1Var.j++;
                    S0(priorityQueue.size() + iM, this.m2);
                }
                if (this.R0 != null) {
                    if (y0()) {
                        o0();
                        Y();
                    } else if (w0()) {
                        N();
                    } else {
                        this.F1 = true;
                    }
                }
                ht9 ht9Var = this.Z1;
                if (ht9Var != null) {
                    ht9Var.n(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.i95
    public final float Q(float f, jx2 jx2Var, jx2[] jx2VarArr) {
        f95 f95Var;
        float fMax = -1.0f;
        for (jx2 jx2Var2 : jx2VarArr) {
            float f2 = jx2Var2.z;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        float f3 = fMax == -1.0f ? -1.0f : fMax * f;
        if (this.n2 == null || (f95Var = this.Y0) == null) {
            return f3;
        }
        int i = jx2Var.v;
        int i2 = jx2Var.w;
        float f4 = -3.4028235E38f;
        if (f95Var.j) {
            float f5 = f95Var.m;
            if (f5 != -3.4028235E38f && f95Var.k == i && f95Var.l == i2) {
                f4 = f5;
            } else {
                f4 = 1024.0f;
                if (!f95Var.g(1024.0d, i, i2)) {
                    float f6 = 0.0f;
                    while (true) {
                        float f7 = f4 - f6;
                        if (Math.abs(f7) <= 5.0f) {
                            break;
                        }
                        float f8 = (f7 / 2.0f) + f6;
                        if (f95Var.g(f8, i, i2)) {
                            f6 = f8;
                        } else {
                            f4 = f8;
                        }
                    }
                    f4 = f6;
                }
                f95Var.m = f4;
                f95Var.k = i;
                f95Var.l = i2;
            }
        }
        return f3 != -1.0f ? Math.max(f3, f4) : f4;
    }

    public final boolean Q0(f95 f95Var) {
        if (this.w2 || E0(f95Var.a)) {
            return false;
        }
        return !f95Var.f || zd6.a();
    }

    @Override // defpackage.i95
    public final ArrayList R(j95 j95Var, jx2 jx2Var, boolean z) {
        boolean z2 = this.w2;
        Context context = this.L1;
        List listG0 = G0(context, j95Var, jx2Var, z, z2);
        HashMap map = o95.a;
        ArrayList arrayList = new ArrayList(listG0);
        Collections.sort(arrayList, new dd1(new k95(context, jx2Var, (byte) 0), (byte) 4));
        return arrayList;
    }

    public final void R0(b95 b95Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        b95Var.j(i);
        Trace.endSection();
        this.A1.f++;
    }

    public final void S0(int i, int i2) {
        rt1 rt1Var = this.A1;
        rt1Var.h += i;
        int i3 = i + i2;
        rt1Var.g += i3;
        this.k2 += i3;
        int i4 = this.l2 + i3;
        this.l2 = i4;
        rt1Var.i = Math.max(i4, rt1Var.i);
        byte b = this.O1;
        if (b <= 0 || this.k2 < b) {
            return;
        }
        L0();
    }

    public final void T0(tf5 tf5Var) {
        la9 la9Var = this.t0;
        if (la9Var.p()) {
            this.B2 = -9223372036854775807L;
            return;
        }
        int iB = la9Var.b(tf5Var.a);
        if (iB == -1) {
            this.B2 = -9223372036854775807L;
        } else {
            this.B2 = la9Var.f(iB, new ia9(), false).d;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0131, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0134, code lost:
    
        r15 = r9;
     */
    @Override // defpackage.i95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w30 U(f95 f95Var, jx2 jx2Var, MediaCrypto mediaCrypto, float f) {
        v81 v81Var;
        int i;
        t3 t3Var;
        Point point;
        int i2;
        int i3;
        char c;
        boolean z;
        Pair pairB;
        int iF0;
        String str = f95Var.c;
        jx2[] jx2VarArr = this.n0;
        jx2VarArr.getClass();
        int i4 = jx2Var.v;
        float f2 = jx2Var.z;
        v81 v81Var2 = jx2Var.E;
        int i5 = jx2Var.w;
        int iH0 = H0(f95Var, jx2Var);
        if (jx2VarArr.length == 1) {
            if (iH0 != -1 && (iF0 = F0(f95Var, jx2Var)) != -1) {
                iH0 = Math.min((int) (iH0 * 1.5f), iF0);
            }
            t3Var = new t3(i4, i5, iH0);
            v81Var = v81Var2;
            i = i5;
        } else {
            int length = jx2VarArr.length;
            int iMax = i4;
            int iMax2 = i5;
            int i6 = 0;
            boolean z2 = false;
            while (i6 < length) {
                jx2 jx2Var2 = jx2VarArr[i6];
                jx2[] jx2VarArr2 = jx2VarArr;
                if (v81Var2 != null && jx2Var2.E == null) {
                    ix2 ix2VarA = jx2Var2.a();
                    ix2VarA.D = v81Var2;
                    jx2Var2 = new jx2(ix2VarA);
                }
                xt1 xt1VarB = f95Var.b(jx2Var, jx2Var2);
                int i7 = length;
                int i8 = jx2Var2.w;
                if (xt1VarB.d != 0) {
                    int i9 = jx2Var2.v;
                    i3 = i6;
                    c = 65535;
                    z2 |= i9 == -1 || i8 == -1;
                    iMax = Math.max(iMax, i9);
                    iMax2 = Math.max(iMax2, i8);
                    iH0 = Math.max(iH0, H0(f95Var, jx2Var2));
                } else {
                    i3 = i6;
                    c = 65535;
                }
                length = i7;
                i6 = i3 + 1;
                jx2VarArr = jx2VarArr2;
            }
            if (z2) {
                r55.p0("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                boolean z3 = i5 > i4;
                int i10 = z3 ? i5 : i4;
                boolean z4 = z3;
                int i11 = z3 ? i4 : i5;
                float f3 = i11 / i10;
                int i12 = 0;
                while (true) {
                    v81Var = v81Var2;
                    if (i12 >= 9) {
                        break;
                    }
                    int i13 = E2[i12];
                    int i14 = i12;
                    int i15 = (int) (i13 * f3);
                    if (i13 <= i10 || i15 <= i11) {
                        break;
                    }
                    if (!z4) {
                        i15 = i13;
                    }
                    if (!z4) {
                        i13 = i15;
                    }
                    int i16 = i11;
                    MediaCodecInfo.VideoCapabilities videoCapabilities = f95Var.d.getVideoCapabilities();
                    if (videoCapabilities == null) {
                        i2 = i10;
                        point = null;
                    } else {
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        i2 = i10;
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        point = new Point(ao9.e(i15, widthAlignment) * widthAlignment, ao9.e(i13, heightAlignment) * heightAlignment);
                    }
                    if (point != null) {
                        i = i5;
                        if (f95Var.g(f2, point.x, point.y)) {
                            break;
                        }
                    } else {
                        i = i5;
                    }
                    i12 = i14 + 1;
                    i5 = i;
                    v81Var2 = v81Var;
                    i11 = i16;
                    i10 = i2;
                }
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    ix2 ix2VarA2 = jx2Var.a();
                    ix2VarA2.u = iMax;
                    ix2VarA2.v = iMax2;
                    iH0 = Math.max(iH0, F0(f95Var, new jx2(ix2VarA2)));
                    r55.p0("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                }
            } else {
                v81Var = v81Var2;
                i = i5;
            }
            t3Var = new t3(iMax, iMax2, iH0);
        }
        this.W1 = t3Var;
        int i17 = this.w2 ? this.x2 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i4);
        mediaFormat.setInteger("height", i);
        f72.W(mediaFormat, jx2Var.r);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        f72.N(mediaFormat, "rotation-degrees", jx2Var.A);
        f72.M(mediaFormat, v81Var);
        if ("video/dolby-vision".equals(jx2Var.o) && (pairB = a71.b(jx2Var)) != null) {
            f72.N(mediaFormat, "profile", ((Integer) pairB.first).intValue());
        }
        mediaFormat.setInteger("max-width", t3Var.a);
        mediaFormat.setInteger("max-height", t3Var.b);
        f72.N(mediaFormat, "max-input-size", t3Var.c);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (this.P1) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i17 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i17);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.v2));
        }
        G(mediaFormat);
        Surface surfaceI0 = I0(f95Var);
        if (this.Z1 != null && !ao9.F(this.L1)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new w30(f95Var, mediaFormat, jx2Var, surfaceI0, mediaCrypto, (ka4) null);
    }

    public final void U0(long j) {
        rt1 rt1Var = this.A1;
        rt1Var.k += j;
        rt1Var.l++;
        this.q2 += j;
        this.r2++;
    }

    @Override // defpackage.i95
    public final void V(ut1 ut1Var) {
        if (this.Y1) {
            ByteBuffer byteBuffer = ut1Var.l0;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        b95 b95Var = this.R0;
                        b95Var.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        b95Var.f(bundle);
                    }
                }
            }
        }
    }

    @Override // defpackage.i95, defpackage.ha0, defpackage.mi6
    public final void a(int i, Object obj) throws hk2 {
        if (i == 1) {
            O0(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            uq9 uq9Var = (uq9) obj;
            this.z2 = uq9Var;
            ht9 ht9Var = this.Z1;
            if (ht9Var != null) {
                ht9Var.s(uq9Var);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.x2 != iIntValue) {
                this.x2 = iIntValue;
                if (this.w2) {
                    o0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.h2 = iIntValue2;
            b95 b95Var = this.R0;
            if (b95Var != null) {
                b95Var.t(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.i2 = iIntValue3;
            ht9 ht9Var2 = this.Z1;
            if (ht9Var2 != null) {
                ht9Var2.j(iIntValue3);
                return;
            }
            lr9 lr9Var = this.Q1.b;
            if (lr9Var.j == iIntValue3) {
                return;
            }
            lr9Var.j = iIntValue3;
            lr9Var.d(true);
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(er9.a)) {
                ht9 ht9Var3 = this.Z1;
                if (ht9Var3 == null || !ht9Var3.u()) {
                    return;
                }
                this.Z1.d();
                return;
            }
            this.c2 = list;
            ht9 ht9Var4 = this.Z1;
            if (ht9Var4 != null) {
                ht9Var4.o(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            d68 d68Var = (d68) obj;
            if (d68Var.a == 0 || d68Var.b == 0) {
                return;
            }
            this.f2 = d68Var;
            ht9 ht9Var5 = this.Z1;
            if (ht9Var5 != null) {
                Surface surface = this.d2;
                surface.getClass();
                ht9Var5.t(surface, d68Var);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.v2 = ((Integer) obj).intValue();
                b95 b95Var2 = this.R0;
                if (b95Var2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.v2));
                    b95Var2.f(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.d2;
                O0(null);
                obj.getClass();
                ((u95) obj).a(1, surface2);
                break;
            case 18:
                boolean z = this.n2 != null;
                fr7 fr7Var = (fr7) obj;
                this.n2 = fr7Var;
                if (z != (fr7Var != null)) {
                    B0(this.S0);
                    break;
                }
                break;
            default:
                super.a(i, obj);
                break;
        }
    }

    @Override // defpackage.i95
    public final boolean a0(jx2 jx2Var) throws hk2 {
        ht9 ht9Var = this.Z1;
        if (ht9Var == null || ht9Var.u()) {
            return true;
        }
        try {
            return this.Z1.m(jx2Var);
        } catch (gt9 e) {
            throw this.e(e, jx2Var, false, 7000);
        }
    }

    @Override // defpackage.i95
    public final void b0(Exception exc) {
        r55.N("MediaCodecVideoRenderer", "Video codec error", exc);
        ya4 ya4Var = this.N1;
        Handler handler = (Handler) ya4Var.X;
        if (handler != null) {
            handler.post(new zs9(ya4Var, (Object) exc, (byte) 1));
        }
    }

    @Override // defpackage.i95
    public final void c0(long j, long j2, String str) {
        String str2;
        ya4 ya4Var = this.N1;
        Handler handler = (Handler) ya4Var.X;
        if (handler != null) {
            str2 = str;
            handler.post(new zs9(ya4Var, str2, j, j2));
        } else {
            str2 = str;
        }
        this.X1 = E0(str2);
        f95 f95Var = this.Y0;
        f95Var.getClass();
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(f95Var.b)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = f95Var.d.profileLevels;
            if (codecProfileLevelArr == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (codecProfileLevelArr[i].profile == 16384) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.Y1 = z;
        M0();
    }

    @Override // defpackage.i95
    public final void d0(z61 z61Var) {
        ya4 ya4Var = this.N1;
        Handler handler = (Handler) ya4Var.X;
        if (handler != null) {
            handler.post(new vl5((Object) ya4Var, (Object) z61Var, (byte) 24));
        }
    }

    @Override // defpackage.i95
    public final void e0(String str) {
        ya4 ya4Var = this.N1;
        Handler handler = (Handler) ya4Var.X;
        if (handler != null) {
            handler.post(new zs9(ya4Var, (Object) str, (byte) 2));
        }
    }

    @Override // defpackage.ha0
    public final void f() {
        ht9 ht9Var = this.Z1;
        if (ht9Var == null) {
            fr9 fr9Var = this.Q1;
            if (fr9Var.e == 0) {
                fr9Var.e = 1;
                return;
            }
            return;
        }
        int i = this.b2;
        if (i == 0 || i == 1) {
            this.b2 = 0;
        } else {
            ht9Var.w();
        }
    }

    @Override // defpackage.i95
    public final xt1 f0(yq3 yq3Var) throws MediaCryptoException, hk2 {
        xt1 xt1VarF0 = super.f0(yq3Var);
        jx2 jx2Var = (jx2) yq3Var.Z;
        jx2Var.getClass();
        ya4 ya4Var = this.N1;
        Handler handler = (Handler) ya4Var.X;
        if (handler != null) {
            handler.post(new zs9(ya4Var, jx2Var, xt1VarF0));
        }
        gr9 gr9Var = this.U1;
        if (gr9Var != null) {
            gr9Var.b();
        }
        return xt1VarF0;
    }

    @Override // defpackage.i95
    public final void g0(jx2 jx2Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        b95 b95Var = this.R0;
        if (b95Var != null) {
            b95Var.t(this.h2);
        }
        if (this.w2) {
            i = jx2Var.v;
            integer = jx2Var.w;
        } else {
            mediaFormat.getClass();
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i = integer2;
        }
        float f = jx2Var.B;
        int i2 = jx2Var.A;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.t2 = new it9(f, i, integer);
        ht9 ht9Var = this.Z1;
        if (ht9Var == null || !this.C2) {
            this.Q1.f(jx2Var.z);
        } else {
            ix2 ix2VarA = jx2Var.a();
            ix2VarA.u = i;
            ix2VarA.v = integer;
            ix2VarA.A = f;
            jx2 jx2Var2 = new jx2(ix2VarA);
            int i4 = this.b2;
            List list = this.c2;
            if (list == null) {
                xt2 xt2Var = fm3.Y;
                list = jd7.i0;
            }
            ht9Var.v(i4, this.B1.b, jx2Var2, list);
            this.b2 = 2;
        }
        this.C2 = false;
    }

    @Override // defpackage.ha0
    public final String i() {
        return "MediaCodecVideoRenderer";
    }

    @Override // defpackage.i95
    public final void i0(long j) {
        super.i0(j);
        if (this.w2) {
            return;
        }
        this.m2--;
    }

    @Override // defpackage.i95
    public final void j0() {
        ht9 ht9Var = this.Z1;
        if (ht9Var != null) {
            ht9Var.b();
            long j = this.A2;
            if (j == -9223372036854775807L) {
                j = this.B1.b;
                this.A2 = j;
            }
            this.Z1.i(-j);
        } else {
            this.Q1.e(2);
        }
        this.C2 = true;
        M0();
    }

    @Override // defpackage.ha0
    public final boolean k() {
        if (!this.w1) {
            return false;
        }
        ht9 ht9Var = this.Z1;
        return ht9Var == null || ht9Var.c();
    }

    @Override // defpackage.i95
    public final void k0(ut1 ut1Var) {
        ByteBuffer byteBuffer;
        xd5 xd5Var = this.S1;
        if (xd5Var != null) {
            f95 f95Var = this.Y0;
            f95Var.getClass();
            if (f95Var.b.equals("video/av01") && ut1Var.c(1) && (byteBuffer = ut1Var.i0) != null) {
                int iPosition = byteBuffer.position();
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, iPosition + 500));
                ByteBuffer byteBuffer2 = (ByteBuffer) xd5Var.Y;
                byteBuffer2.clear();
                byteBuffer2.put(byteBuffer);
                byteBuffer2.flip();
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }
        this.D2 = 0;
        int iP = P(ut1Var);
        if ((Build.VERSION.SDK_INT < 34 || (iP & 32) == 0) && !this.w2) {
            this.m2++;
        }
    }

    @Override // defpackage.ha0
    public final boolean m() {
        boolean z;
        boolean zH;
        if (this.J0 == null) {
            z = false;
        } else {
            if (j()) {
                zH = this.r0;
            } else {
                in7 in7Var = this.m0;
                in7Var.getClass();
                zH = in7Var.h();
            }
            if (!zH && this.h1 < 0) {
                if (this.f1 != -9223372036854775807L) {
                    this.k0.getClass();
                    if (SystemClock.elapsedRealtime() < this.f1) {
                    }
                }
                z = false;
            }
            z = true;
        }
        ht9 ht9Var = this.Z1;
        if (ht9Var != null) {
            return ht9Var.r(z);
        }
        if (z && (this.R0 == null || this.w2)) {
            return true;
        }
        return this.Q1.b(z);
    }

    @Override // defpackage.i95
    public final boolean m0(long j, long j2, b95 b95Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, jx2 jx2Var) {
        int i4;
        b95Var.getClass();
        long j4 = j3 - this.B1.c;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.V1;
            Long l = (Long) priorityQueue.peek();
            if (l == null || l.longValue() >= j3) {
                break;
            }
            i5++;
            priorityQueue.poll();
        }
        S0(i5, 0);
        ht9 ht9Var = this.Z1;
        if (ht9Var != null) {
            if (!z || z2) {
                return ht9Var.e(j3, new r95(this, b95Var, i, j4));
            }
            R0(b95Var, i);
            return true;
        }
        int iA = this.Q1.a(j3, j, j2, this.B1.b, z, z2, this.R1);
        ge0 ge0Var = this.R1;
        gr9 gr9Var = this.U1;
        if (gr9Var != null && iA != 5 && iA != 4) {
            gr9Var.a(j3, ge0Var.a);
        }
        if (iA == 0) {
            this.k0.getClass();
            long jNanoTime = System.nanoTime();
            uq9 uq9Var = this.z2;
            if (uq9Var != null) {
                uq9Var.b(j4, jNanoTime, jx2Var, this.T0);
            }
            N0(b95Var, i, jNanoTime);
            U0(ge0Var.a);
            return true;
        }
        if (iA == 1) {
            long j5 = ge0Var.b;
            long j6 = ge0Var.a;
            if (j5 == this.s2) {
                R0(b95Var, i);
            } else {
                uq9 uq9Var2 = this.z2;
                if (uq9Var2 != null) {
                    i4 = i;
                    uq9Var2.b(j4, j5, jx2Var, this.T0);
                } else {
                    i4 = i;
                }
                N0(b95Var, i4, j5);
            }
            U0(j6);
            this.s2 = j5;
            return true;
        }
        if (iA == 2) {
            Trace.beginSection("dropVideoBuffer");
            b95Var.j(i);
            Trace.endSection();
            S0(0, 1);
            U0(ge0Var.a);
            return true;
        }
        if (iA == 3) {
            R0(b95Var, i);
            U0(ge0Var.a);
            return true;
        }
        if (iA != 4 && iA != 5) {
            qi0.p(String.valueOf(iA));
        }
        return false;
    }

    @Override // defpackage.i95, defpackage.ha0
    public final void n() {
        ya4 ya4Var = this.N1;
        this.u2 = null;
        this.B2 = -9223372036854775807L;
        M0();
        this.g2 = false;
        this.y2 = null;
        this.p2 = true;
        byte b = 26;
        try {
            super.n();
            rt1 rt1Var = this.A1;
            ya4Var.getClass();
            synchronized (rt1Var) {
            }
            Handler handler = (Handler) ya4Var.X;
            if (handler != null) {
                handler.post(new vl5(ya4Var, rt1Var, b));
            }
            ya4Var.U(it9.d);
        } catch (Throwable th) {
            rt1 rt1Var2 = this.A1;
            ya4Var.getClass();
            synchronized (rt1Var2) {
                Handler handler2 = (Handler) ya4Var.X;
                if (handler2 != null) {
                    handler2.post(new vl5(ya4Var, rt1Var2, b));
                }
                ya4Var.U(it9.d);
                throw th;
            }
        }
    }

    @Override // defpackage.ha0
    public final void p(boolean z, boolean z2) {
        ht9 ht9Var;
        this.A1 = new rt1();
        qe7 qe7Var = this.h0;
        qe7Var.getClass();
        boolean z3 = qe7Var.b;
        w02.L((z3 && this.x2 == 0) ? false : true);
        if (this.w2 != z3) {
            this.w2 = z3;
            o0();
        }
        rt1 rt1Var = this.A1;
        ya4 ya4Var = this.N1;
        Handler handler = (Handler) ya4Var.X;
        if (handler != null) {
            handler.post(new zs9(ya4Var, (Object) rt1Var, (byte) 5));
        }
        boolean z4 = this.a2;
        fr9 fr9Var = this.Q1;
        if (!z4) {
            if (this.c2 != null && this.Z1 == null) {
                bh6 bh6Var = new bh6(this.L1, fr9Var);
                bh6Var.d = true;
                long j = this.T1;
                bh6Var.g = j != -9223372036854775807L ? -j : -9223372036854775807L;
                zw8 zw8Var = this.k0;
                zw8Var.getClass();
                bh6Var.e = zw8Var;
                w02.L(!bh6Var.f);
                if (bh6Var.c == null) {
                    bh6Var.c = new kp5();
                }
                hh6 hh6Var = new hh6(bh6Var);
                bh6Var.f = true;
                if (1 >= hh6Var.z) {
                    hh6Var.z = 1;
                }
                SparseArray sparseArray = hh6Var.c;
                if (ao9.j(sparseArray, 0)) {
                    ht9Var = (ht9) sparseArray.get(0);
                } else {
                    eh6 eh6Var = new eh6(hh6Var, hh6Var.a);
                    hh6Var.h.add(eh6Var);
                    sparseArray.put(0, eh6Var);
                    ht9Var = eh6Var;
                }
                this.Z1 = ht9Var;
            }
            this.a2 = true;
        }
        ht9 ht9Var2 = this.Z1;
        if (ht9Var2 == null) {
            zw8 zw8Var2 = this.k0;
            zw8Var2.getClass();
            fr9Var.l = zw8Var2;
            fr9Var.e(!z2 ? 1 : 0);
            return;
        }
        ht9Var2.l(new q95(this));
        uq9 uq9Var = this.z2;
        if (uq9Var != null) {
            this.Z1.s(uq9Var);
        }
        if (this.d2 != null && !this.f2.equals(d68.c)) {
            this.Z1.t(this.d2, this.f2);
        }
        this.Z1.j(this.i2);
        this.Z1.g(this.P0);
        List list = this.c2;
        if (list != null) {
            this.Z1.o(list);
        }
        this.b2 = !z2 ? 1 : 0;
        this.E1 = true;
    }

    @Override // defpackage.i95
    public final void p0() {
        ht9 ht9Var = this.Z1;
        if (ht9Var != null) {
            ht9Var.b();
        } else {
            long j = this.B1.f;
        }
    }

    @Override // defpackage.i95, defpackage.ha0
    public final void q(long j, boolean z, boolean z2) throws hk2 {
        ht9 ht9Var = this.Z1;
        if (ht9Var != null && !z) {
            ht9Var.n(true);
        }
        if (z2) {
            this.o2 = j;
        }
        super.q(j, z, z2);
        ht9 ht9Var2 = this.Z1;
        fr9 fr9Var = this.Q1;
        if (ht9Var2 == null) {
            fr9Var.b.b();
            fr9Var.h = -9223372036854775807L;
            fr9Var.f = -9223372036854775807L;
            fr9Var.e = Math.min(fr9Var.e, 1);
            fr9Var.i = -9223372036854775807L;
            fr9Var.n = false;
        }
        gr9 gr9Var = this.U1;
        if (gr9Var != null) {
            gr9Var.b();
        }
        if (z) {
            ht9 ht9Var3 = this.Z1;
            if (ht9Var3 != null) {
                ht9Var3.q(false);
            } else {
                fr9Var.c(false);
            }
        }
        M0();
        this.l2 = 0;
    }

    @Override // defpackage.ha0
    public final void r() {
        ht9 ht9Var = this.Z1;
        if (ht9Var == null || !this.M1) {
            return;
        }
        ht9Var.a();
    }

    @Override // defpackage.i95
    public final void r0() {
        super.r0();
        this.V1.clear();
        this.m2 = 0;
        this.D2 = 0;
        this.p2 = false;
        xd5 xd5Var = this.S1;
        if (xd5Var != null) {
            xd5Var.Z = null;
            ByteBuffer byteBuffer = (ByteBuffer) xd5Var.Y;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override // defpackage.ha0
    public final void t() {
        try {
            try {
                this.k1 = false;
                q0();
                o0();
                ba2 ba2Var = this.M0;
                if (ba2Var != null) {
                    ba2Var.c(null);
                }
                this.M0 = null;
            } catch (Throwable th) {
                ba2 ba2Var2 = this.M0;
                if (ba2Var2 != null) {
                    ba2Var2.c(null);
                }
                this.M0 = null;
                throw th;
            }
        } finally {
            this.a2 = false;
            this.A2 = -9223372036854775807L;
            zd6 zd6Var = this.e2;
            if (zd6Var != null) {
                zd6Var.release();
                this.e2 = null;
            }
        }
    }

    @Override // defpackage.ha0
    public final void u() {
        this.k2 = 0;
        this.k0.getClass();
        this.j2 = SystemClock.elapsedRealtime();
        this.q2 = 0L;
        this.r2 = 0;
        ht9 ht9Var = this.Z1;
        if (ht9Var != null) {
            ht9Var.h();
        } else {
            this.Q1.d();
        }
    }

    @Override // defpackage.ha0
    public final void v() {
        L0();
        int i = this.r2;
        if (i != 0) {
            long j = this.q2;
            ya4 ya4Var = this.N1;
            Handler handler = (Handler) ya4Var.X;
            if (handler != null) {
                handler.post(new zs9(ya4Var, j, i));
            }
            this.q2 = 0L;
            this.r2 = 0;
        }
        ht9 ht9Var = this.Z1;
        if (ht9Var != null) {
            ht9Var.f();
        } else {
            fr9 fr9Var = this.Q1;
            fr9Var.d = false;
            fr9Var.i = -9223372036854775807L;
            lr9 lr9Var = fr9Var.b;
            lr9Var.d = false;
            ir9 ir9Var = lr9Var.c;
            if (ir9Var != null) {
                ir9Var.b();
            }
            lr9Var.a();
        }
        gr9 gr9Var = this.U1;
        if (gr9Var != null) {
            gr9Var.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013e  */
    @Override // defpackage.i95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v0(ut1 ut1Var) {
        ByteBuffer byteBuffer;
        xx5 xx5Var;
        no3 no3Var;
        boolean z = false;
        if (!K0(ut1Var)) {
            boolean z2 = ut1Var.k0 < this.p0;
            gr9 gr9Var = this.U1;
            if (gr9Var != null) {
                long j = gr9Var.a == -9223372036854775807L ? -9223372036854775807L : (long) (((r2 - r6) * gr9Var.c) + gr9Var.b);
                boolean z3 = j != -9223372036854775807L && j < this.T1;
                if ((z2 || z3) && !ut1Var.c(268435456)) {
                    if (!ut1Var.c(67108864)) {
                        xd5 xd5Var = this.S1;
                        if (xd5Var != null) {
                            ByteBuffer byteBuffer2 = (ByteBuffer) xd5Var.Y;
                            f95 f95Var = this.Y0;
                            f95Var.getClass();
                            if (f95Var.b.equals("video/av01") && (byteBuffer = ut1Var.i0) != null) {
                                boolean z4 = z2 || this.D2 <= 0;
                                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                                byteBufferAsReadOnlyBuffer.flip();
                                if (byteBuffer2.hasRemaining()) {
                                    xd5Var.S(n72.Y(byteBuffer2));
                                    byteBuffer2.position(byteBuffer2.limit());
                                }
                                ArrayList arrayListY = n72.Y(byteBufferAsReadOnlyBuffer);
                                xd5Var.S(arrayListY);
                                int size = arrayListY.size() - 1;
                                int i = 0;
                                while (size >= 0) {
                                    wx5 wx5Var = (wx5) arrayListY.get(size);
                                    int i2 = wx5Var.a;
                                    if (i2 != 2 && i2 != 15) {
                                        if ((i2 == 3 && !z4) || ((i2 != 6 && i2 != 3) || (xx5Var = (xx5) xd5Var.Z) == null)) {
                                            break;
                                        }
                                        try {
                                            no3Var = new no3(xx5Var, wx5Var);
                                        } catch (vx5 unused) {
                                            no3Var = null;
                                        }
                                        if (no3Var == null || no3Var.Y) {
                                            break;
                                        }
                                    }
                                    if (((wx5) arrayListY.get(size)).a == 6 || ((wx5) arrayListY.get(size)).a == 3) {
                                        i++;
                                    }
                                    size--;
                                }
                                int iLimit = (i > 1 || size + 1 >= 8) ? byteBufferAsReadOnlyBuffer.limit() : size >= 0 ? ((wx5) arrayListY.get(size)).b.limit() : byteBufferAsReadOnlyBuffer.position();
                                if (iLimit == 0) {
                                    ut1Var.d();
                                } else if (iLimit != byteBufferAsReadOnlyBuffer.limit()) {
                                    t3 t3Var = this.W1;
                                    t3Var.getClass();
                                    if (t3Var.c + iLimit < byteBufferAsReadOnlyBuffer.capacity() && !ut1Var.c(1073741824)) {
                                        ByteBuffer byteBuffer3 = ut1Var.i0;
                                        byteBuffer3.getClass();
                                        byteBuffer3.position(iLimit);
                                    }
                                }
                            }
                        }
                        if (z) {
                            if (z2) {
                                this.A1.d++;
                            } else {
                                this.V1.add(Long.valueOf(ut1Var.k0));
                                this.D2++;
                            }
                        }
                        return z;
                    }
                    ut1Var.d();
                    z = true;
                    if (z) {
                    }
                    return z;
                }
            }
        }
        return false;
    }

    @Override // defpackage.i95, defpackage.ha0
    public final void w(jx2[] jx2VarArr, long j, long j2, tf5 tf5Var) {
        super.w(jx2VarArr, j, j2, tf5Var);
        T0(tf5Var);
        gr9 gr9Var = this.U1;
        if (gr9Var != null) {
            gr9Var.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // defpackage.i95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w0() {
        boolean z;
        jx2 jx2Var = this.S0;
        long j = this.B2;
        if (j != -9223372036854775807L) {
            z = this.G1 + (1 + j) > Long.MAX_VALUE - (this.B1.c + j);
        }
        return this.n2 == null || this.p2 || this.w2 || (jx2Var != null && jx2Var.q > 0) || z || this.B1.f != -9223372036854775807L;
    }

    @Override // defpackage.ha0
    public final void x() {
        tf5 tf5Var = this.u0;
        if (tf5Var != null) {
            T0(tf5Var);
        }
    }

    @Override // defpackage.i95
    public final boolean x0(f95 f95Var) {
        return J0(f95Var);
    }

    @Override // defpackage.i95
    public final boolean y0() {
        f95 f95Var = this.Y0;
        if (this.Z1 != null && f95Var != null) {
            String str = f95Var.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.y0();
    }

    @Override // defpackage.i95, defpackage.ha0
    public final void z(long j, long j2) throws MediaCryptoException, hk2 {
        ht9 ht9Var = this.Z1;
        if (ht9Var != null) {
            try {
                ht9Var.p(j, j2);
            } catch (gt9 e) {
                throw e(e, e.X, false, 7001);
            }
        }
        super.z(j, j2);
    }
}
