package defpackage;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zp {
    public static final int a;

    static {
        a = Build.VERSION.SDK_INT >= 28 ? 134217792 : 64;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yp a(PackageInfo packageInfo) {
        boolean z;
        ?? arrayList;
        xi xiVar;
        SigningInfo signingInfo;
        ?? arrayList2;
        ?? arrayList3;
        ?? arrayList4;
        int i = Build.VERSION.SDK_INT;
        long longVersionCode = i >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        String str = packageInfo.packageName;
        if (str == null) {
            str = "";
        }
        byte b = 1;
        ge2 ge2Var = ge2.X;
        if (i >= 28 && (signingInfo = packageInfo.signingInfo) != null) {
            if (signingInfo.hasMultipleSigners()) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                if (apkContentsSigners != null) {
                    arrayList4 = new ArrayList(apkContentsSigners.length);
                    for (Signature signature : apkContentsSigners) {
                        byte[] byteArray = signature.toByteArray();
                        byteArray.getClass();
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(byteArray);
                        bArrDigest.getClass();
                        arrayList4.add(rt.R0(bArrDigest, "", new nk9((byte) 1), 30));
                    }
                } else {
                    arrayList4 = 0;
                }
                if (arrayList4 == 0) {
                    arrayList4 = ge2Var;
                }
                xiVar = arrayList4.isEmpty() ? null : new xi((List) arrayList4, (List) ge2Var, true);
            } else {
                Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                if (signingCertificateHistory != null) {
                    arrayList2 = new ArrayList(signingCertificateHistory.length);
                    int length = signingCertificateHistory.length;
                    int i2 = 0;
                    while (i2 < length) {
                        byte[] byteArray2 = signingCertificateHistory[i2].toByteArray();
                        byteArray2.getClass();
                        byte[] bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(byteArray2);
                        bArrDigest2.getClass();
                        arrayList2.add(rt.R0(bArrDigest2, "", new nk9(b), 30));
                        i2++;
                        b = 1;
                    }
                } else {
                    arrayList2 = 0;
                }
                if (arrayList2 == 0) {
                    arrayList2 = ge2Var;
                }
                if (arrayList2.isEmpty()) {
                    Signature[] apkContentsSigners2 = signingInfo.getApkContentsSigners();
                    if (apkContentsSigners2 != null) {
                        arrayList3 = new ArrayList(apkContentsSigners2.length);
                        for (Signature signature2 : apkContentsSigners2) {
                            byte[] byteArray3 = signature2.toByteArray();
                            byteArray3.getClass();
                            byte[] bArrDigest3 = MessageDigest.getInstance("SHA-256").digest(byteArray3);
                            bArrDigest3.getClass();
                            arrayList3.add(rt.R0(bArrDigest3, "", new nk9((byte) 1), 30));
                        }
                    } else {
                        arrayList3 = 0;
                    }
                    if (arrayList3 == 0) {
                        arrayList3 = ge2Var;
                    }
                    if (!arrayList3.isEmpty()) {
                        xiVar = new xi((List) arrayList3, (List) arrayList3, arrayList3.size() > 1);
                    }
                } else {
                    xiVar = new xi(r55.Y(i81.R0(arrayList2)), (List) arrayList2, false);
                }
            }
            return new yp(str, longVersionCode, xiVar);
        }
        z = false;
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            arrayList = new ArrayList(signatureArr.length);
            int length2 = signatureArr.length;
            for (?? r9 = z; r9 < length2; r9++) {
                byte[] byteArray4 = signatureArr[r9].toByteArray();
                byteArray4.getClass();
                byte[] bArrDigest4 = MessageDigest.getInstance("SHA-256").digest(byteArray4);
                bArrDigest4.getClass();
                arrayList.add(rt.R0(bArrDigest4, "", new nk9((byte) 1), 30));
            }
        } else {
            arrayList = 0;
        }
        if (arrayList != 0) {
            ge2Var = arrayList;
        }
        if (!ge2Var.isEmpty()) {
            xiVar = new xi(ge2Var, ge2Var, ge2Var.size() > 1 ? true : z);
        }
        return new yp(str, longVersionCode, xiVar);
    }
}
