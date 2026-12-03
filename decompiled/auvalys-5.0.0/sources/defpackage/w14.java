package defpackage;

import android.content.Intent;
import android.os.Handler;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import com.auvalys.music.feature.widget.WidgetSettingsActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w14 extends h23 implements h13 {
    public final /* synthetic */ byte l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w14(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.l0 = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011d  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws NoSuchAlgorithmException, IOException {
        kb1 kb1Var;
        a54 a54VarB;
        Integer numValueOf;
        byte b = this.l0;
        boolean z = true;
        byte b2 = 2;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                ((x14) obj2).n((Throwable) obj);
                return dj9Var;
            case 1:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(((Set) obj2).contains(str));
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(((Set) obj2).contains(str2));
            case 3:
                String str3 = (String) obj;
                str3.getClass();
                it6 it6Var = (it6) obj2;
                it6Var.getClass();
                Set setN0 = it6Var.z().contains(str3) ? kz7.n0(it6Var.z(), str3) : it6Var.z().size() < 5 ? kz7.t0(it6Var.z(), str3) : it6Var.z();
                setN0.getClass();
                it6Var.f.setValue(setN0);
                return dj9Var;
            case 4:
                sp5 sp5Var = (sp5) obj;
                sp5Var.getClass();
                ((pr7) obj2).getClass();
                return Boolean.valueOf(pr7.d(sp5Var));
            case 5:
                m24 m24Var = (m24) obj;
                m24Var.getClass();
                o09 o09Var = (o09) obj2;
                o09Var.getClass();
                if (!o09Var.a()) {
                    o09Var.e(null);
                    o09Var.d(true);
                    rr5.Y(o09Var.b, null, null, new d7(o09Var, m24Var, ek1Var, (byte) 23), 3);
                }
                return dj9Var;
            case 6:
                long j = ((dy5) obj).a;
                a49 a49Var = (a49) obj2;
                a49Var.getClass();
                e49 e49Var = (e49) dt1.M(a49Var, f49.a);
                if (e49Var != null) {
                    rr5.Y(a49Var.f1(), null, null, new n0(a49Var, j, e49Var, new z39(a49Var, j), (ek1) null), 3);
                }
                return dj9Var;
            case 7:
                ((t39) obj2).b.a((h13) obj);
                return dj9Var;
            case 8:
                KeyEvent keyEvent = ((b54) obj).a;
                f59 f59Var = (f59) obj2;
                p79 p79Var = f59Var.f;
                boolean z2 = f59Var.d;
                if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
                    kb1Var = null;
                } else {
                    bt1 bt1Var = f59Var.i;
                    bt1Var.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        bt1Var.a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        numValueOf = null;
                    } else {
                        Integer num = bt1Var.a;
                        if (num != null) {
                            bt1Var.a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            Integer numValueOf2 = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null) {
                                unicodeChar = numValueOf2.intValue();
                            }
                            numValueOf = Integer.valueOf(unicodeChar);
                        } else {
                            numValueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (numValueOf != null) {
                        kb1Var = new kb1(new StringBuilder().appendCodePoint(numValueOf.intValue()).toString(), 1);
                    }
                }
                if (kb1Var != null) {
                    if (z2) {
                        f59Var.a(r55.Y(kb1Var));
                        p79Var.a = null;
                    } else {
                        z = false;
                    }
                } else if (i52.D(keyEvent) == 2 && (a54VarB = s55.l.B(keyEvent)) != null && (!a54VarB.X || z2)) {
                    vc7 vc7Var = new vc7();
                    vc7Var.X = true;
                    zu7 zu7Var = new zu7((Object) a54VarB, (Object) f59Var, (Object) vc7Var, (byte) 13);
                    h69 h69Var = f59Var.c;
                    p59 p59Var = new p59(h69Var, f59Var.g, f59Var.a.d(), p79Var);
                    zu7Var.b(p59Var);
                    boolean zB = q79.b(p59Var.f, h69Var.b);
                    cp cpVar = p59Var.g;
                    if (!zB || !tt3.o0(cpVar, h69Var.a)) {
                        f59Var.j.b(h69.a(h69Var, cpVar, p59Var.f, 4));
                    }
                    f59Var.h.e = true;
                    z = vc7Var.X;
                }
                return Boolean.valueOf(z);
            case 9:
                File file = (File) obj;
                file.getClass();
                ((al9) obj2).getClass();
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i < 0) {
                            fileInputStream.close();
                            byte[] bArrDigest = messageDigest.digest();
                            bArrDigest.getClass();
                            return rt.R0(bArrDigest, "", new nk9(b2), 30);
                        }
                        messageDigest.update(bArr, 0, i);
                    }
                } finally {
                }
            default:
                ky9 ky9Var = (ky9) obj;
                ky9Var.getClass();
                WidgetSettingsActivity widgetSettingsActivity = (WidgetSettingsActivity) obj2;
                int i2 = WidgetSettingsActivity.A0;
                widgetSettingsActivity.getApplicationContext().getSharedPreferences("widget_settings", 0).edit().putString(u06.k(widgetSettingsActivity.z0, "w_"), ky9Var.b()).apply();
                Handler handler = vy9.a;
                vy9.b(widgetSettingsActivity, new int[]{widgetSettingsActivity.z0});
                widgetSettingsActivity.setResult(-1, new Intent().putExtra("appWidgetId", widgetSettingsActivity.z0));
                widgetSettingsActivity.finish();
                return dj9Var;
        }
    }
}
