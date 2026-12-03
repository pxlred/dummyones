package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Context j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v7(Context context, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 3:
                ((v7) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 4:
                ((v7) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 8:
                ((v7) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 9:
                ((v7) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((v7) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 13:
                ((v7) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 15:
                ((v7) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((v7) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Context context = this.j0;
        switch (b) {
            case 0:
                return new v7(context, ek1Var, (byte) 0);
            case 1:
                return new v7(context, ek1Var, (byte) 1);
            case 2:
                return new v7(context, ek1Var, (byte) 2);
            case 3:
                return new v7(context, ek1Var, (byte) 3);
            case 4:
                return new v7(context, ek1Var, (byte) 4);
            case 5:
                return new v7(context, ek1Var, (byte) 5);
            case 6:
                return new v7(context, ek1Var, (byte) 6);
            case 7:
                return new v7(context, ek1Var, (byte) 7);
            case 8:
                return new v7(context, ek1Var, (byte) 8);
            case 9:
                return new v7(context, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new v7(context, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new v7(context, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new v7(context, ek1Var, (byte) 12);
            case 13:
                return new v7(context, ek1Var, (byte) 13);
            case 14:
                return new v7(context, ek1Var, (byte) 14);
            case 15:
                return new v7(context, ek1Var, (byte) 15);
            case 16:
                return new v7(context, ek1Var, (byte) 16);
            default:
                return new v7(context, ek1Var, (byte) 17);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        Object tg7Var4;
        Object tg7Var5;
        Object tg7Var6;
        long j;
        Object tg7Var7;
        Object tg7Var8;
        byte b = 0;
        mo1 mo1VarH = null;
        mo1VarH = null;
        mo1VarH = null;
        switch (this.i0) {
            case 0:
                x32.R(obj);
                b8 b8Var = b8.a;
                Context context = this.j0;
                new File(b8.b(context), "account.json").delete();
                return Boolean.valueOf(new File(b8.b(context), "pending.json").delete());
            case 1:
                x32.R(obj);
                b8 b8Var2 = b8.a;
                return Boolean.valueOf(new File(b8.b(this.j0), "pending.json").delete());
            case 2:
                x32.R(obj);
                b8 b8Var3 = b8.a;
                File file = new File(b8.b(this.j0), "account.json");
                try {
                    tg7Var = file.isFile() ? kp2.A0(file, cx0.a) : null;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                boolean z = tg7Var instanceof tg7;
                Object obj2 = tg7Var;
                if (z) {
                    obj2 = null;
                }
                String str = (String) obj2;
                if (str == null || rp8.e0(str)) {
                    return null;
                }
                try {
                    tg7Var2 = (q7) b8.b.b(q7.Companion.serializer(), str);
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                boolean z2 = tg7Var2 instanceof tg7;
                Object obj3 = tg7Var2;
                if (z2) {
                    obj3 = null;
                }
                q7 q7Var = (q7) obj3;
                if (q7Var == null || rp8.e0(q7Var.a)) {
                    return null;
                }
                return q7Var;
            case 3:
                x32.R(obj);
                Context context2 = this.j0;
                context2.getClass();
                try {
                    Iterator it = jb.a.a(context2).iterator();
                    while (it.hasNext()) {
                        t.u(context2, (qp5) it.next());
                    }
                } catch (Exception e) {
                    Log.w("AuvalysAlarm", "rescheduling failed", e);
                }
                return dj9.a;
            case 4:
                x32.R(obj);
                Context context3 = this.j0;
                context3.getClass();
                try {
                    Iterator it2 = jb.a.a(context3).iterator();
                    while (it2.hasNext()) {
                        t.u(context3, (qp5) it2.next());
                    }
                } catch (Exception e2) {
                    Log.w("AuvalysAlarm", "rescheduling failed", e2);
                }
                return dj9.a;
            case 5:
                x32.R(obj);
                File filesDir = this.j0.getFilesDir();
                filesDir.getClass();
                try {
                    File file2 = new File(new File(filesDir, "crash"), "consent.txt");
                    if (file2.isFile() && file2.length() <= 64) {
                        zh0 zh0Var = mo1.X;
                        String strA0 = kp2.A0(file2, cx0.a);
                        zh0Var.getClass();
                        mo1VarH = zh0.h(strA0);
                    }
                } catch (Exception unused) {
                }
                return mo1VarH == null ? mo1.Y : mo1VarH;
            case 6:
                x32.R(obj);
                kh4 kh4Var = kh4.a;
                return kh4.c(this.j0);
            case 7:
                x32.R(obj);
                kh4 kh4Var2 = kh4.a;
                return kh4.c(this.j0);
            case 8:
                x32.R(obj);
                Context context4 = this.j0;
                st3.t(context4).execute(new mx4(((Boolean) y76.D(context4).e.T0(p25.m)).booleanValue(), context4, b));
                return dj9.a;
            case 9:
                x32.R(obj);
                rx4 rx4Var = rx4.a;
                Context applicationContext = this.j0.getApplicationContext();
                applicationContext.getClass();
                rx4.a(applicationContext);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                x32.R(obj);
                Toast.makeText(this.j0, R.string.share_failed, 0).show();
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                x32.R(obj);
                fb8 fb8Var = fb8.a;
                File file3 = new File(new File(this.j0.getFilesDir(), "social"), "identity.json");
                try {
                    tg7Var3 = file3.isFile() ? kp2.A0(file3, cx0.a) : null;
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                }
                boolean z3 = tg7Var3 instanceof tg7;
                Object obj4 = tg7Var3;
                if (z3) {
                    obj4 = null;
                }
                String str2 = (String) obj4;
                if (str2 == null || rp8.e0(str2)) {
                    return null;
                }
                try {
                    tg7Var4 = (ya8) fb8.b.b(ya8.Companion.serializer(), str2);
                } catch (Throwable th4) {
                    tg7Var4 = new tg7(th4);
                }
                boolean z4 = tg7Var4 instanceof tg7;
                Object obj5 = tg7Var4;
                if (z4) {
                    obj5 = null;
                }
                ya8 ya8Var = (ya8) obj5;
                if (ya8Var == null || rp8.e0(ya8Var.a) || rp8.e0(ya8Var.c)) {
                    return null;
                }
                String str3 = ya8Var.a;
                String str4 = ya8Var.b;
                String str5 = ya8Var.c;
                long j2 = ya8Var.d;
                String str6 = ya8Var.e;
                String str7 = (str6 == null || rp8.e0(str6)) ? null : str6;
                String str8 = ya8Var.f;
                if (rp8.e0(str8)) {
                    str8 = "user";
                }
                return new hb8(str3, str4, str5, j2, str7, str8, rw.C(ya8Var.g));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                x32.R(obj);
                l62 l62Var = l62.a;
                long jH = ym8.h(l62.f(this.j0));
                qb8 qb8Var = qb8.a;
                long j3 = 0;
                try {
                    b58 b58Var = qb8.b;
                    if (b58Var != null) {
                        synchronized (b58Var) {
                            j = b58Var.i;
                        }
                    } else {
                        j = 0;
                    }
                    tg7Var5 = Long.valueOf(j);
                } catch (Throwable th5) {
                    tg7Var5 = new tg7(th5);
                }
                if (tg7Var5 instanceof tg7) {
                    tg7Var5 = obj;
                }
                long jLongValue = ((Number) tg7Var5).longValue();
                try {
                    k77 k77Var = (k77) y58.a(this.j0).a.e.getValue();
                    if (k77Var != null) {
                        n32 n32Var = k77Var.b;
                        synchronized (n32Var.l0) {
                            n32Var.p();
                            j3 = n32Var.m0;
                        }
                    }
                    tg7Var6 = Long.valueOf(j3);
                } catch (Throwable th6) {
                    tg7Var6 = new tg7(th6);
                }
                return new q68(jH, jLongValue, ((Number) (tg7Var6 instanceof tg7 ? 0L : tg7Var6)).longValue());
            case 13:
                x32.R(obj);
                try {
                    p77 p77VarA = y58.a(this.j0);
                    s77 s77VarC = p77VarA.c();
                    if (s77VarC != null) {
                        s77VarC.a();
                    }
                    k77 k77Var2 = (k77) p77VarA.a.e.getValue();
                    if (k77Var2 != null) {
                        k77Var2.a();
                    }
                } catch (Throwable unused2) {
                }
                return dj9.a;
            case 14:
                x32.R(obj);
                Context context5 = this.j0;
                context5.getClass();
                File file4 = new File(new File(context5.getFilesDir(), "temu"), "upload.json");
                try {
                    tg7Var7 = file4.isFile() ? kp2.A0(file4, cx0.a) : null;
                } catch (Throwable th7) {
                    tg7Var7 = new tg7(th7);
                }
                boolean z5 = tg7Var7 instanceof tg7;
                Object obj6 = tg7Var7;
                if (z5) {
                    obj6 = null;
                }
                String str9 = (String) obj6;
                if (str9 == null) {
                    return null;
                }
                try {
                    tg7Var8 = (y29) z09.a.b(y29.Companion.serializer(), str9);
                } catch (Throwable th8) {
                    tg7Var8 = new tg7(th8);
                }
                return (y29) (tg7Var8 instanceof tg7 ? null : tg7Var8);
            case 15:
                x32.R(obj);
                Context context6 = this.j0;
                context6.getClass();
                try {
                    kp2.w0(new File(context6.getFilesDir(), "temu"));
                } catch (Throwable unused3) {
                }
                return dj9.a;
            case 16:
                x32.R(obj);
                Context context7 = this.j0;
                context7.getClass();
                ry5 ry5VarA = y76.D(context7).c.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ry5VarA.c(8L, timeUnit);
                ry5VarA.d(12L, timeUnit);
                sy5 sy5Var = new sy5(ry5VarA);
                hr7 hr7Var = hr7.a;
                String strF = hr7Var.f();
                String strB = hr7Var.b();
                if (strF == null || strB == null) {
                    return sx0.a;
                }
                String packageName = context7.getPackageName();
                packageName.getClass();
                return new aj0(sy5Var, strF, packageName, strB).d0(null);
            default:
                x32.R(obj);
                ry5 ry5VarA2 = y76.D(this.j0).c.a();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                ry5VarA2.c(8L, timeUnit2);
                ry5VarA2.d(12L, timeUnit2);
                sy5 sy5Var2 = new sy5(ry5VarA2);
                hr7 hr7Var2 = hr7.a;
                String strF2 = hr7Var2.f();
                String strB2 = hr7Var2.b();
                if (strF2 == null || strB2 == null) {
                    return sx0.a;
                }
                String packageName2 = this.j0.getPackageName();
                packageName2.getClass();
                aj0 aj0Var = new aj0(sy5Var2, strF2, packageName2, strB2);
                mk9 mk9Var = ek9.l;
                tx0 tx0VarD0 = aj0Var.d0(mk9Var != null ? ek9.m : null);
                if (!(tx0VarD0 instanceof ox0)) {
                    return tx0VarD0.equals(rx0.a) ? mk9Var != null ? new ox0(mk9Var, ek9.m) : px0.a : tx0VarD0;
                }
                ek9 ek9Var = ek9.a;
                ox0 ox0Var = (ox0) tx0VarD0;
                ek9.l = ox0Var.a;
                ek9.m = ox0Var.b;
                return tx0VarD0;
        }
    }
}
