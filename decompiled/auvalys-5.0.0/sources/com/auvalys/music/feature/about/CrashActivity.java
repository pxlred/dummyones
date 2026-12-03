package com.auvalys.music.feature.about;

import android.content.Intent;
import android.os.Bundle;
import defpackage.ce1;
import defpackage.cx0;
import defpackage.e86;
import defpackage.g60;
import defpackage.hr7;
import defpackage.kp2;
import defpackage.mc2;
import defpackage.mo1;
import defpackage.mp1;
import defpackage.mu8;
import defpackage.nn1;
import defpackage.np1;
import defpackage.rp8;
import defpackage.tc;
import defpackage.td1;
import defpackage.tg7;
import defpackage.tt3;
import defpackage.ud1;
import defpackage.yw8;
import defpackage.zh0;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class CrashActivity extends td1 {
    public static final /* synthetic */ int A0 = 0;
    public File z0;

    public final void i(File file, boolean z) {
        String strC;
        hr7 hr7Var = hr7.a;
        String strF = hr7Var.f();
        tc tcVar = null;
        if (strF != null) {
            String strC2 = hr7Var.c("server.crash");
            String strConcat = strC2 != null ? strF.concat(strC2) : null;
            if (strConcat != null && (strC = hr7Var.c("ua.plain")) != null) {
                tcVar = new tc(strConcat, strC, (byte) 3);
            }
        }
        if (tcVar == null) {
            return;
        }
        e86 e86Var = np1.a;
        if (np1.b) {
            return;
        }
        np1.b = true;
        np1.a.setValue(mp1.Y);
        new Thread(new nn1(z, getFilesDir(), file, tcVar), "crash-send").start();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        File file;
        tc tcVar;
        String strC;
        String stringExtra;
        Object obj = mo1.Y;
        zh0 zh0Var = mo1.X;
        boolean z = false;
        mc2.a(this, new yw8(0, 0, 0, new mu8((byte) 11)), new yw8(mc2.a, mc2.b, 0, new mu8((byte) 11)));
        super.onCreate(bundle);
        Intent intent = getIntent();
        mo1 mo1VarH = null;
        String stringExtra2 = intent != null ? intent.getStringExtra("report") : null;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        if (rp8.e0(stringExtra2)) {
            stringExtra2 = "Auvalys crash report\n(no details)";
        }
        try {
            Intent intent2 = getIntent();
            File filesDir = getFilesDir();
            filesDir.getClass();
            if (intent2 == null || (stringExtra = intent2.getStringExtra("pending")) == null) {
                tg7Var = null;
            } else {
                File file2 = new File(stringExtra);
                File parentFile = file2.getParentFile();
                if (tt3.o0(parentFile != null ? parentFile.getCanonicalPath() : null, new File(filesDir, "crash").getCanonicalPath())) {
                    boolean zIsFile = file2.isFile();
                    tg7Var = file2;
                    if (!zIsFile) {
                    }
                }
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        boolean z2 = tg7Var instanceof tg7;
        Object obj2 = tg7Var;
        if (z2) {
            obj2 = null;
        }
        File file3 = (File) obj2;
        if (file3 == null) {
            file3 = null;
        } else {
            hr7 hr7Var = hr7.a;
            String strF = hr7Var.f();
            if (strF == null) {
                tcVar = null;
                if (tcVar == null) {
                }
            } else {
                String strC2 = hr7Var.c("server.crash");
                String strConcat = strC2 != null ? strF.concat(strC2) : null;
                if (strConcat != null && (strC = hr7Var.c("ua.plain")) != null) {
                    tcVar = new tc(strConcat, strC, (byte) 3);
                }
                if (tcVar == null) {
                }
            }
        }
        this.z0 = file3;
        try {
            File filesDir2 = getFilesDir();
            filesDir2.getClass();
            try {
                file = new File(new File(filesDir2, "crash"), "consent.txt");
            } catch (Exception unused) {
            }
            if (!file.isFile() || file.length() > 64) {
                tg7Var2 = null;
            } else {
                String strA0 = kp2.A0(file, cx0.a);
                zh0Var.getClass();
                tg7Var2 = zh0.h(strA0);
            }
            if (tg7Var2 == null) {
                tg7Var2 = obj;
            }
        } catch (Throwable th2) {
            tg7Var2 = new tg7(th2);
        }
        if (tg7Var2 instanceof tg7) {
            tg7Var2 = obj;
        }
        Object obj3 = (mo1) tg7Var2;
        if (file3 != null && obj3 == obj) {
            i(file3, false);
        }
        boolean z3 = file3 != null && obj3 == mo1.Z;
        if (file3 != null && obj3 == obj) {
            try {
                File filesDir3 = getFilesDir();
                filesDir3.getClass();
                try {
                    File file4 = new File(new File(filesDir3, "crash"), "consent.txt");
                    if (file4.isFile() && file4.length() <= 64) {
                        String strA02 = kp2.A0(file4, cx0.a);
                        zh0Var.getClass();
                        mo1VarH = zh0.h(strA02);
                    }
                } catch (Exception unused2) {
                }
                tg7Var3 = Boolean.valueOf(mo1VarH == null);
            } catch (Throwable th3) {
                tg7Var3 = new tg7(th3);
            }
            Object obj4 = Boolean.TRUE;
            if (tg7Var3 instanceof tg7) {
                tg7Var3 = obj4;
            }
            if (((Boolean) tg7Var3).booleanValue()) {
                z = true;
            }
        }
        ud1.a(this, new ce1(980392019, true, new g60(z3, stringExtra2, z, this)));
    }
}
