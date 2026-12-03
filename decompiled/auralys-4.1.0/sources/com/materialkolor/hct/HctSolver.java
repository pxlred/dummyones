package com.materialkolor.hct;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import com.materialkolor.utils.MathUtils;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class HctSolver {
    public static final double[][] SCALED_DISCOUNT_FROM_LINRGB = {new double[]{0.001200833568784504d, 0.002389694492170889d, 2.795742885861124E-4d}, new double[]{5.891086651375999E-4d, 0.0029785502573438758d, 3.270666104008398E-4d}, new double[]{1.0146692491640572E-4d, 5.364214359186694E-4d, 0.0032979401770712076d}};
    public static final double[][] LINRGB_FROM_SCALED_DISCOUNT = {new double[]{1373.2198709594231d, -1100.4251190754821d, -7.278681089101213d}, new double[]{-271.815969077903d, 559.6580465940733d, -32.46047482791194d}, new double[]{1.9622899599665666d, -57.173814538844006d, 308.7233197812385d}};
    public static final double[] Y_FROM_LINRGB = {0.2126d, 0.7152d, 0.0722d};
    public static final double[] CRITICAL_PLANES = {0.015176349177441876d, 0.045529047532325624d, 0.07588174588720938d, 0.10623444424209313d, 0.13658714259697685d, 0.16693984095186062d, 0.19729253930674434d, 0.2276452376616281d, 0.2579979360165119d, 0.28835063437139563d, 0.3188300904430532d, 0.350925934958123d, 0.3848314933096426d, 0.42057480301049466d, 0.458183274052838d, 0.4976837250274023d, 0.5391024159806381d, 0.5824650784040898d, 0.6277969426914107d, 0.6751227633498623d, 0.7244668422128921d, 0.775853049866786d, 0.829304845476233d, 0.8848452951698498d, 0.942497089126609d, 1.0022825574869039d, 1.0642236851973577d, 1.1283421258858297d, 1.1946592148522128d, 1.2631959812511864d, 1.3339731595349034d, 1.407011200216447d, 1.4823302800086415d, 1.5599503113873272d, 1.6398909516233677d, 1.7221716113234105d, 1.8068114625156377d, 1.8938294463134073d, 1.9832442801866852d, 2.075074464868551d, 2.1693382909216234d, 2.2660538449872063d, 2.36523901573795d, 2.4669114995532007d, 2.5710888059345764d, 2.6777882626779785d, 2.7870270208169257d, 2.898822059350997d, 3.0131901897720907d, 3.1301480604002863d, 3.2497121605402226d, 3.3718988244681087d, 3.4967242352587946d, 3.624204428461639d, 3.754355295633311d, 3.887192587735158d, 4.022731918402185d, 4.160988767090289d, 4.301978482107941d, 4.445716283538092d, 4.592217266055746d, 4.741496401646282d, 4.893568542229298d, 5.048448422192488d, 5.20615066083972d, 5.3666897647573375d, 5.5300801301023865d, 5.696336044816294d, 5.865471690767354d, 6.037501145825082d, 6.212438385869475d, 6.390297286737924d, 6.571091626112461d, 6.7548350853498045d, 6.941541251256611d, 7.131223617812143d, 7.323895587840543d, 7.5195704746346665d, 7.7182615035334345d, 7.919981813454504d, 8.124744458384042d, 8.332562408825165d, 8.543448553206703d, 8.757415699253682d, 8.974476575321063d, 9.194643831691977d, 9.417930041841839d, 9.644347703669503d, 9.873909240696694d, 10.106627003236781d, 10.342513269534024d, 10.58158024687427d, 10.8238400726681d, 11.069304815507364d, 11.317986476196008d, 11.569896988756009d, 11.825048221409341d, 12.083451977536606d, 12.345119996613247d, 12.610063955123938d, 12.878295467455942d, 13.149826086772048d, 13.42466730586372d, 13.702830557985108d, 13.984327217668513d, 14.269168601521828d, 14.55736596900856d, 14.848930523210871d, 15.143873411576273d, 15.44220572664832d, 15.743938506781891d, 16.04908273684337d, 16.35764934889634d, 16.66964922287304d, 16.985093187232053d, 17.30399201960269d, 17.62635644741625d, 17.95219714852476d, 18.281524751807332d, 18.614349837764564d, 18.95068293910138d, 19.290534541298456d, 19.633915083172692d, 19.98083495742689d, 20.331304511189067d, 20.685334046541502d, 21.042933821039977d, 21.404114048223256d, 21.76888489811322d, 22.137256497705877d, 22.50923893145328d, 22.884842241736916d, 23.264076429332462d, 23.6469514538663d, 24.033477234264016d, 24.42366364919083d, 24.817520537484558d, 25.21505769858089d, 25.61628489293138d, 26.021211842414342d, 26.429848230738664d, 26.842203703840827d, 27.258287870275353d, 27.678110301598522d, 28.10168053274597d, 28.529008062403893d, 28.96010235337422d, 29.39497283293396d, 29.83362889318845d, 30.276079891419332d, 30.722335150426627d, 31.172403958865512d, 31.62629557157785d, 32.08401920991837d, 32.54558406207592d, 33.010999283389665d, 33.4802739966603d, 33.953417292456834d, 34.430438229418264d, 34.911345834551085d, 35.39614910352207d, 35.88485700094671d, 36.37747846067349d, 36.87402238606382d, 37.37449765026789d, 37.87891309649659d, 38.38727753828926d, 38.89959975977785d, 39.41588851594697d, 39.93615253289054d, 40.460400508064545d, 40.98864111053629d, 41.520882981230194d, 42.05713473317016d, 42.597404951718396d, 43.141702194811224d, 43.6900349931913d, 44.24241185063697d, 44.798841244188324d, 45.35933162437017d, 45.92389141541209d, 46.49252901546552d, 47.065252796817916d, 47.64207110610409d, 48.22299226451468d, 48.808024568002054d, 49.3971762874833d, 49.9904556690408d, 50.587870934119984d, 51.189430279724725d, 51.79514187861014d, 52.40501387947288d, 53.0190544071392d, 53.637271562750364d, 54.259673423945976d, 54.88626804504493d, 55.517063457223934d, 56.15206766869424d, 56.79128866487574d, 57.43473440856916d, 58.08241284012621d, 58.734331877617365d, 59.39049941699807d, 60.05092333227251d, 60.715611475655585d, 61.38457167773311d, 62.057811747619894d, 62.7353394731159d, 63.417162620860914d, 64.10328893648692d, 64.79372614476921d, 65.48848194977529d, 66.18756403501224d, 66.89098006357258d, 67.59873767827808d, 68.31084450182222d, 69.02730813691093d, 69.74813616640164d, 70.47333615344107d, 71.20291564160104d, 71.93688215501312d, 72.67524319850172d, 73.41800625771542d, 74.16517879925733d, 74.9167682708136d, 75.67278210128072d, 76.43322770089146d, 77.1981124613393d, 77.96744375590167d, 78.74122893956174d, 79.51947534912904d, 80.30219030335869d, 81.08938110306934d, 81.88105503125999d, 82.67721935322541d, 83.4778813166706d, 84.28304815182372d, 85.09272707154808d, 85.90692527145302d, 86.72564993000343d, 87.54890820862819d, 88.3767072518277d, 89.2090541872801d, 90.04595612594655d, 90.88742016217518d, 91.73345337380438d, 92.58406282226491d, 93.43925555268066d, 94.29903859396902d, 95.16341895893969d, 96.03240364439274d, 96.9059996312159d, 97.78421388448044d, 98.6670533535366d, 99.55452497210776d};

    public static boolean areInCyclicOrder(double d, double d2, double d3) {
        return ((d2 - d) + 25.132741228718345d) % 6.283185307179586d < ((d3 - d) + 25.132741228718345d) % 6.283185307179586d;
    }

    public static double chromaticAdaptation(double d) {
        double dPow = Math.pow(Math.abs(d), 0.42d);
        return (((d < 0.0d ? -1 : d == 0.0d ? 0 : 1) * 400.0d) * dPow) / (dPow + 27.13d);
    }

    public static Cam16 fromInt(int i) {
        double d;
        int i2;
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        viewingConditions.getClass();
        double dLinearized = MathUtils.linearized((16711680 & i) >> 16);
        double dLinearized2 = MathUtils.linearized((65280 & i) >> 8);
        double dLinearized3 = MathUtils.linearized(i & 255);
        double d2 = (0.18051042d * dLinearized3) + (0.35762064d * dLinearized2) + (0.41233895d * dLinearized);
        double d3 = (0.0722d * dLinearized3) + (0.7152d * dLinearized2) + (0.2126d * dLinearized);
        double d4 = (dLinearized3 * 0.95034478d) + (dLinearized2 * 0.11916382d) + (dLinearized * 0.01932141d);
        double d5 = viewingConditions.flRoot;
        double d6 = viewingConditions.c;
        double d7 = viewingConditions.aw;
        double[][] dArr = Cam16.XYZ_TO_CAM16RGB;
        double[] dArr2 = dArr[0];
        double d8 = (dArr2[2] * d4) + (dArr2[1] * d3) + (dArr2[0] * d2);
        double[] dArr3 = dArr[1];
        double d9 = (dArr3[2] * d4) + (dArr3[1] * d3) + (dArr3[0] * d2);
        double[] dArr4 = dArr[2];
        double d10 = (d4 * dArr4[2]) + (d3 * dArr4[1]) + (d2 * dArr4[0]);
        double[] dArr5 = viewingConditions.rgbD;
        double d11 = dArr5[0] * d8;
        double d12 = dArr5[1] * d9;
        double d13 = dArr5[2] * d10;
        double d14 = viewingConditions.fl;
        double dPow = Math.pow((Math.abs(d11) * d14) / 100.0d, 0.42d);
        double dPow2 = Math.pow((Math.abs(d12) * d14) / 100.0d, 0.42d);
        double dPow3 = Math.pow((Math.abs(d13) * d14) / 100.0d, 0.42d);
        if (d11 < 0.0d) {
            d = 0.0d;
            i2 = -1;
        } else if (d11 == 0.0d) {
            d = 0.0d;
            i2 = 0;
        } else {
            d = 0.0d;
            i2 = 1;
        }
        double d15 = ((i2 * 400.0d) * dPow) / (dPow + 27.13d);
        double d16 = (((d12 < d ? -1 : d12 == d ? 0 : 1) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double d17 = (((d13 < d ? -1 : d13 == d ? 0 : 1) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d18 = ((((-12.0d) * d16) + (d15 * 11.0d)) + d17) / 11.0d;
        double dM = IntIntPair$$ExternalSyntheticOutline0.m(d17, 2.0d, d15 + d16, 9.0d);
        double d19 = d16 * 20.0d;
        double d20 = ((21.0d * d17) + ((d15 * 20.0d) + d19)) / 20.0d;
        double d21 = (((d15 * 40.0d) + d19) + d17) / 20.0d;
        double dAtan2 = (Math.atan2(dM, d18) * 57.29577951308232d) % 360.0d;
        if (dAtan2 < d) {
            dAtan2 += 360.0d;
        }
        double d22 = dAtan2;
        double d23 = d22 * 0.017453292519943295d;
        double dPow4 = Math.pow((d21 * viewingConditions.nbb) / d7, viewingConditions.z * d6) * 100.0d;
        double d24 = dPow4 / 100.0d;
        Math.sqrt(d24);
        double d25 = d7 + 4.0d;
        double dPow5 = Math.pow((Math.hypot(d18, dM) * (((((Math.cos(((d22 < 20.14d ? d22 + 360.0d : d22) * 0.017453292519943295d) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * viewingConditions.nc) * viewingConditions.ncb)) / (d20 + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, viewingConditions.n), 0.73d);
        double dSqrt = Math.sqrt(d24) * dPow5;
        Math.sqrt((dPow5 * d6) / d25);
        double dLog1p = Math.log1p(dSqrt * d5 * 0.0228d) * 43.859649122807014d;
        return new Cam16(d22, dSqrt, dPow4, (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d), Math.cos(d23) * dLog1p, Math.sin(d23) * dLog1p);
    }

    public static double hueOf(double[] dArr) {
        dArr.getClass();
        double[] dArrMatrixMultiply = MathUtils.matrixMultiply(dArr, SCALED_DISCOUNT_FROM_LINRGB);
        double dChromaticAdaptation = chromaticAdaptation(dArrMatrixMultiply[0]);
        double dChromaticAdaptation2 = chromaticAdaptation(dArrMatrixMultiply[1]);
        double dChromaticAdaptation3 = chromaticAdaptation(dArrMatrixMultiply[2]);
        return Math.atan2(IntIntPair$$ExternalSyntheticOutline0.m(dChromaticAdaptation3, 2.0d, dChromaticAdaptation + dChromaticAdaptation2, 9.0d), ((((-12.0d) * dChromaticAdaptation2) + (dChromaticAdaptation * 11.0d)) + dChromaticAdaptation3) / 11.0d);
    }

    public static double inverseChromaticAdaptation(double d) {
        double dAbs = Math.abs(d);
        return Math.pow(Math.max(0.0d, (27.13d * dAbs) / (400.0d - dAbs)), 2.380952380952381d) * (d < 0.0d ? -1 : d == 0.0d ? 0 : 1);
    }

    public static boolean isBounded(double d) {
        return 0.0d <= d && d <= 100.0d;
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
    
        r0 = com.materialkolor.utils.MathUtils.argbFromRgb(com.materialkolor.utils.MathUtils.delinearized(r4), com.materialkolor.utils.MathUtils.delinearized(r0[1]), com.materialkolor.utils.MathUtils.delinearized(r0[2]));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int solveToInt(double d, double d2, double d3) {
        double[] dArr;
        double d4;
        double d5;
        int i;
        int iCeil;
        double dFloor;
        double[] dArr2;
        double d6;
        double d7 = d % 360.0d;
        if (d7 < 0.0d) {
            d7 += 360.0d;
        }
        if (d2 < 1.0E-4d || d3 < 1.0E-4d || d3 > 99.9999d) {
            int iDelinearized = MathUtils.delinearized(MathUtils.yFromLstar(d3));
            return MathUtils.argbFromRgb(iDelinearized, iDelinearized, iDelinearized);
        }
        double d8 = (d7 / 180.0d) * 3.141592653589793d;
        double d9 = (d3 + 16.0d) / 116.0d;
        double d10 = d9 * d9 * d9;
        if (d10 <= 0.008856451679035631d) {
            d10 = ((116.0d * d9) - 16.0d) / 903.2962962962963d;
        }
        double d11 = d10 * 100.0d;
        double dSqrt = Math.sqrt(d11) * 11.0d;
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        double d12 = 100.0d;
        double d13 = 1.0d;
        double dPow = 1.0d / Math.pow(1.64d - Math.pow(0.29d, viewingConditions.n), 0.73d);
        double dCos = (Math.cos(d8 + 2.0d) + 3.8d) * 0.25d * 3846.153846153846d * viewingConditions.nc * viewingConditions.ncb;
        double dSin = Math.sin(d8);
        double dCos2 = Math.cos(d8);
        int i2 = 0;
        while (true) {
            double d14 = d13;
            dArr = Y_FROM_LINRGB;
            d4 = d12;
            if (i2 >= 5) {
                d5 = d11;
                i = 1;
                break;
            }
            i = 1;
            double d15 = dSqrt / d4;
            d5 = d11;
            double dPow2 = Math.pow(((d2 == 0.0d || dSqrt == 0.0d) ? 0.0d : d2 / Math.sqrt(d15)) * dPow, 1.1111111111111112d);
            double d16 = dPow;
            ViewingConditions viewingConditions2 = viewingConditions;
            double dPow3 = (Math.pow(d15, (d14 / viewingConditions.c) / viewingConditions.z) * viewingConditions.aw) / viewingConditions2.nbb;
            double d17 = (((0.305d + dPow3) * 23.0d) * dPow2) / (((dPow2 * 108.0d) * dSin) + (((11.0d * dPow2) * dCos2) + (23.0d * dCos)));
            double d18 = d17 * dCos2;
            double d19 = d17 * dSin;
            double d20 = dPow3 * 460.0d;
            double[] dArrMatrixMultiply = MathUtils.matrixMultiply(new double[]{inverseChromaticAdaptation(((288.0d * d19) + ((451.0d * d18) + d20)) / 1403.0d), inverseChromaticAdaptation(IntIntPair$$ExternalSyntheticOutline0.m(d19, 261.0d, d20 - (891.0d * d18), 1403.0d)), inverseChromaticAdaptation(IntIntPair$$ExternalSyntheticOutline0.m(d19, 6300.0d, d20 - (d18 * 220.0d), 1403.0d))}, LINRGB_FROM_SCALED_DISCOUNT);
            double d21 = dArrMatrixMultiply[0];
            if (d21 < 0.0d) {
                break;
            }
            double d22 = dArrMatrixMultiply[1];
            if (d22 < 0.0d) {
                break;
            }
            double d23 = dArrMatrixMultiply[2];
            if (d23 >= 0.0d) {
                double d24 = (dArr[2] * d23) + (dArr[1] * d22) + (dArr[0] * d21);
                if (d24 <= 0.0d) {
                    break;
                }
                if (i2 == 4) {
                    break;
                }
                double d25 = d24 - d5;
                if (Math.abs(d25) < 0.002d) {
                    break;
                }
                dSqrt -= (d25 * dSqrt) / (d24 * 2.0d);
                i2++;
                d13 = d14;
                viewingConditions = viewingConditions2;
                d12 = d4;
                d11 = d5;
                dPow = d16;
            } else {
                break;
            }
        }
        int iArgbFromRgb = 0;
        if (iArgbFromRgb != 0) {
            return iArgbFromRgb;
        }
        double[] dArr3 = new double[3];
        double d26 = -1.0d;
        dArr3[0] = -1.0d;
        dArr3[i] = -1.0d;
        dArr3[2] = -1.0d;
        double[] dArr4 = dArr3;
        double d27 = 0.0d;
        double d28 = 0.0d;
        boolean z = false;
        int i3 = 0;
        int i4 = i;
        while (i3 < 12) {
            double d29 = dArr[0];
            double d30 = dArr[i];
            double d31 = dArr[2];
            double d32 = d26;
            double d33 = i3 % 4 <= i ? 0.0d : d4;
            double d34 = i3 % 2 == 0 ? 0.0d : d4;
            if (i3 < 4) {
                double dM = IntIntPair$$ExternalSyntheticOutline0.m(d34, d31, d5 - (d30 * d33), d29);
                dArr2 = isBounded(dM) ? new double[]{dM, d33, d34} : new double[]{d32, d32, d32};
            } else if (i3 < 8) {
                double dM2 = IntIntPair$$ExternalSyntheticOutline0.m(d33, d31, d5 - (d34 * d29), d30);
                dArr2 = isBounded(dM2) ? new double[]{d34, dM2, d33} : new double[]{d32, d32, d32};
            } else {
                double d35 = d33;
                double dM3 = IntIntPair$$ExternalSyntheticOutline0.m(d34, d30, d5 - (d35 * d29), d31);
                dArr2 = isBounded(dM3) ? new double[]{d35, d34, dM3} : new double[]{d32, d32, d32};
            }
            if (dArr2[0] < 0.0d) {
                d6 = d8;
            } else {
                double dHueOf = hueOf(dArr2);
                if (!z) {
                    d27 = dHueOf;
                    d28 = d27;
                    dArr3 = dArr2;
                    dArr4 = dArr3;
                    z = true;
                } else if (i4 != 0 || areInCyclicOrder(d27, dHueOf, d28)) {
                    double d36 = dHueOf;
                    double d37 = d8;
                    double d38 = d27;
                    d27 = d38;
                    d6 = d37;
                    double d39 = d36;
                    if (areInCyclicOrder(d38, d37, d36)) {
                        dArr4 = dArr2;
                        d28 = d39;
                    } else {
                        dArr3 = dArr2;
                        d27 = d39;
                    }
                    i4 = 0;
                }
                d6 = d8;
            }
            i3++;
            d8 = d6;
            d26 = d32;
            i = 1;
        }
        double d40 = d8;
        double[][] dArr5 = {dArr3, dArr4};
        double[] dArr6 = dArr5[0];
        double dHueOf2 = hueOf(dArr6);
        double[] dArr7 = dArr5[1];
        int i5 = 0;
        while (i5 < 3) {
            double d41 = dArr6[i5];
            double d42 = dArr7[i5];
            if (d41 != d42) {
                if (d41 < d42) {
                    iCeil = (int) Math.floor(trueDelinearized(d41) - 0.5d);
                    dFloor = Math.ceil(trueDelinearized(dArr7[i5]) - 0.5d);
                } else {
                    iCeil = (int) Math.ceil(trueDelinearized(d41) - 0.5d);
                    dFloor = Math.floor(trueDelinearized(dArr7[i5]) - 0.5d);
                }
                int i6 = (int) dFloor;
                int i7 = 0;
                while (i7 < 8 && Math.abs(i6 - iCeil) > 1) {
                    int iFloor = (int) Math.floor((iCeil + i6) / 2.0d);
                    double d43 = CRITICAL_PLANES[iFloor];
                    double d44 = dArr6[i5];
                    double d45 = (d43 - d44) / (dArr7[i5] - d44);
                    double d46 = dArr6[0];
                    double d47 = ((dArr7[0] - d46) * d45) + d46;
                    double d48 = dArr6[1];
                    double d49 = ((dArr7[1] - d48) * d45) + d48;
                    double d50 = dArr6[2];
                    double[] dArr8 = {d47, d49, ((dArr7[2] - d50) * d45) + d50};
                    double dHueOf3 = hueOf(dArr8);
                    double d51 = d40;
                    double d52 = dHueOf2;
                    boolean zAreInCyclicOrder = areInCyclicOrder(d52, d51, dHueOf3);
                    double d53 = d52;
                    if (zAreInCyclicOrder) {
                        i6 = iFloor;
                        dArr7 = dArr8;
                    } else {
                        iCeil = iFloor;
                        dArr6 = dArr8;
                        d53 = dHueOf3;
                    }
                    i7++;
                    d40 = d51;
                    dHueOf2 = d53;
                }
            }
            i5++;
            d40 = d40;
            dHueOf2 = dHueOf2;
        }
        double[] dArr9 = {(dArr6[0] + dArr7[0]) / 2.0d, (dArr6[1] + dArr7[1]) / 2.0d, (dArr6[2] + dArr7[2]) / 2.0d};
        return MathUtils.argbFromRgb(MathUtils.delinearized(dArr9[0]), MathUtils.delinearized(dArr9[1]), MathUtils.delinearized(dArr9[2]));
    }

    public static double trueDelinearized(double d) {
        double d2 = d / 100.0d;
        return (d2 <= 0.0031308d ? d2 * 12.92d : (Math.pow(d2, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d;
    }
}
