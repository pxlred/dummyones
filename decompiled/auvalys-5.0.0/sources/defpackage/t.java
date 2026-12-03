package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.playback.alarm.AlarmReceiver;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t implements b30, yd0, gu0, yl1 {
    public final /* synthetic */ byte X;
    public static final t Y = new t(0);
    public static final t Z = new t(1);
    public static final t h0 = new t(2);
    public static final t i0 = new t(4);
    public static final nb0 j0 = new nb0(-1.0f, -1.0f);
    public static final nb0 k0 = new nb0(0.0f, -1.0f);
    public static final nb0 l0 = new nb0(1.0f, -1.0f);
    public static final nb0 m0 = new nb0(-1.0f, 0.0f);
    public static final nb0 n0 = new nb0(0.0f, 0.0f);
    public static final nb0 o0 = new nb0(1.0f, 0.0f);
    public static final nb0 p0 = new nb0(-1.0f, 1.0f);
    public static final nb0 q0 = new nb0(0.0f, 1.0f);
    public static final nb0 r0 = new nb0(1.0f, 1.0f);
    public static final mb0 s0 = new mb0(-1.0f);
    public static final mb0 t0 = new mb0(0.0f);
    public static final mb0 u0 = new mb0(1.0f);
    public static final lb0 v0 = new lb0(-1.0f);
    public static final lb0 w0 = new lb0(0.0f);
    public static final lb0 x0 = new lb0(1.0f);
    public static final t y0 = new t(6);
    public static final t z0 = new t(7);
    public static final t A0 = new t(9);
    public static final t B0 = new t(10);
    public static final t C0 = new t(11);
    public static final t D0 = new t(12);
    public static final t E0 = new t(14);
    public static final qi0 F0 = new qi0((byte) 22);
    public static final t G0 = new t(16);
    public static final t H0 = new t(17);
    public static final /* synthetic */ t I0 = new t(19);
    public static final t J0 = new t(20);
    public static final /* synthetic */ t K0 = new t(21);
    public static final gs0 L0 = new gs0(25);
    public static final ne1 M0 = new ne1(6);
    public static final ne1 N0 = new ne1(7);
    public static final ne1 O0 = new ne1(8);
    public static final ne1 P0 = new ne1(9);
    public static final aa1 Q0 = new aa1(7);
    public static final hh R0 = new hh(0);
    public static final hh S0 = new hh(1);
    public static final hh T0 = new hh(2);
    public static final /* synthetic */ t U0 = new t(23);
    public static final t V0 = new t(24);
    public static final /* synthetic */ t W0 = new t(25);
    public static final t X0 = new t(26);
    public static final t Y0 = new t(27);
    public static final t Z0 = new t(28);
    public static final t a1 = new t(29);

    public /* synthetic */ t(byte b) {
        this.X = b;
    }

    public static void A(File file, String str) {
        str.getClass();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file2 = new File(file.getParentFile(), file.getName() + "." + System.nanoTime() + ".tmp");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bytes = str.getBytes(cx0.a);
                bytes.getClass();
                fileOutputStream.write(bytes);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (!file2.renameTo(file)) {
                    file.delete();
                    if (!file2.renameTo(file)) {
                        throw new IOException("cannot replace " + file.getName());
                    }
                }
            } finally {
            }
        } finally {
            if (file2.exists()) {
                file2.delete();
            }
        }
    }

    public static boolean h(Context context) {
        Object tg7Var;
        context.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return true;
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        if (alarmManager == null) {
            return false;
        }
        try {
            tg7Var = Boolean.valueOf(alarmManager.canScheduleExactAlarms());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Object obj = Boolean.FALSE;
        if (tg7Var instanceof tg7) {
            tg7Var = obj;
        }
        return ((Boolean) tg7Var).booleanValue();
    }

    public static String l(long j, boolean z) {
        TimeZone timeZone = TimeZone.getDefault();
        timeZone.getClass();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US);
        simpleDateFormat.setTimeZone(timeZone);
        return u06.n("auvalys-crash-reports-", simpleDateFormat.format(new Date(j)), z ? ".json" : ".txt");
    }

    public static PendingIntent m(Context context, String str) {
        Intent intentPutExtra = new Intent(context, (Class<?>) AlarmReceiver.class).setAction("com.auvalys.music.action.MUSIC_ALARM").setData(Uri.parse("auvalys-alarm://" + str)).putExtra("alarm_id", str);
        intentPutExtra.getClass();
        PendingIntent broadcast = PendingIntent.getBroadcast(context, str.hashCode(), intentPutExtra, 201326592);
        broadcast.getClass();
        return broadcast;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.time.ZonedDateTime, java.time.chrono.ChronoZonedDateTime] */
    public static ZonedDateTime n(qp5 qp5Var, ZonedDateTime zonedDateTime) {
        qp5Var.getClass();
        if (!qp5Var.d || qp5Var.e == null) {
            return null;
        }
        LocalDate localDate = zonedDateTime.toLocalDate();
        for (int i = 0; i < 8; i++) {
            ?? AtZone = localDate.atTime(qp5Var.b, qp5Var.c).atZone(zonedDateTime.getZone());
            if (AtZone.isAfter(zonedDateTime)) {
                int value = localDate.getDayOfWeek().getValue();
                Set set = qp5Var.h;
                if (set.isEmpty() || set.contains(Integer.valueOf(value))) {
                    return AtZone;
                }
            }
            localDate = localDate.plusDays(1L);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void o(Context context, Intent intent) {
        Object tg7Var;
        try {
            try {
                context.startActivity(intent.addFlags(268435456));
            } catch (Throwable th) {
                tg7Var = new tg7(th);
                if (ug7.a(tg7Var) == null) {
                    Toast.makeText(context, R.string.playback_alarm_cannot_open, 0).show();
                }
            }
        } catch (Exception unused) {
            context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
            tg7Var = dj9.a;
            if (ug7.a(tg7Var) == null) {
            }
        }
    }

    public static void q(Canvas canvas, int i, int i2, Typeface typeface) {
        Paint paint = new Paint(129);
        paint.setTypeface(typeface);
        paint.setTextSize(44.0f);
        x33 x33Var = x33.a;
        paint.setColor(x33.r(0.97f, -854793));
        paint.setShadowLayer(10.0f, 0.0f, 3.0f, x33.r(0.55f, -16777216));
        float fMeasureText = (i - (paint.measureText("Auvalys") + 74.0f)) / 2.0f;
        float f = i2 - 92.0f;
        float f2 = f - 58.0f;
        float f3 = fMeasureText + 58.0f;
        RectF rectF = new RectF(fMeasureText, f2 + 3.0f, f3, f + 3.0f);
        Paint paint2 = new Paint(1);
        paint2.setColor(x33.r(0.35f, -16777216));
        paint2.setMaskFilter(new BlurMaskFilter(8.0f, BlurMaskFilter.Blur.NORMAL));
        canvas.drawRoundRect(rectF, 15.0f, 15.0f, paint2);
        x(canvas, fMeasureText, f2, 58.0f);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        canvas.drawText("Auvalys", f3 + 16.0f, (f2 + 29.0f) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint);
    }

    public static String r(File file) {
        Object tg7Var;
        try {
            tg7Var = file.isFile() ? kp2.A0(file, cx0.a) : null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        return (String) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01db A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List s(List list, String str, String str2, LocalDate localDate, Locale locale) {
        hx0 hx0Var;
        hx0 hx0Var2;
        HashMap map;
        boolean z;
        String str3;
        ZoneId zoneId;
        ArrayList arrayList;
        boolean[] zArr;
        jx0 jx0Var;
        int iA;
        String strConcat;
        jx0 jx0Var2;
        boolean[] zArr2;
        int i;
        hx0[] hx0VarArr;
        boolean z2;
        List<yp4> list2 = list;
        String str4 = str;
        String str5 = str2;
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        list2.getClass();
        if (list2.isEmpty()) {
            return ge2.X;
        }
        int size = list2.size();
        hx0[] hx0VarArr2 = new hx0[size];
        int i2 = 0;
        while (true) {
            hx0Var = hx0.X;
            hx0Var2 = hx0.Y;
            if (i2 >= size) {
                break;
            }
            yp4 yp4Var = (yp4) list2.get(i2);
            yp4Var.getClass();
            if (s38.P0(yp4Var) != null) {
                hx0Var = hx0.Z;
            } else if (yp4Var.e == null) {
                ps3 ps3Var = lx0.a;
                int iA2 = lx0.a(yp4Var.d);
                if (1 <= iA2 && iA2 < 4) {
                    hx0Var = hx0Var2;
                }
            }
            hx0VarArr2[i2] = hx0Var;
            i2++;
        }
        long[] jArr = new long[size];
        for (int i3 = 0; i3 < size; i3++) {
            jArr[i3] = Instant.ofEpochMilli(((yp4) list2.get(i3)).b).atZone(zoneIdSystemDefault).toLocalDate().toEpochDay();
        }
        boolean[] zArr3 = new boolean[size];
        int i4 = 0;
        while (i4 < size) {
            if (i4 != 0) {
                int i5 = i4 - 1;
                hx0VarArr = hx0VarArr2;
                if (((yp4) list2.get(i4)).b - ((yp4) list2.get(i5)).b < 600000 && jArr[i4] == jArr[i5]) {
                    z2 = false;
                }
                zArr3[i4] = z2;
                i4++;
                hx0VarArr2 = hx0VarArr;
            } else {
                hx0VarArr = hx0VarArr2;
            }
            z2 = true;
            zArr3[i4] = z2;
            i4++;
            hx0VarArr2 = hx0VarArr;
        }
        hx0[] hx0VarArr3 = hx0VarArr2;
        boolean[] zArr4 = new boolean[size];
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            if (i7 >= size || zArr3[i7] || !tt3.o0(((yp4) list2.get(i6)).c.a, ((yp4) list2.get(i7)).c.a)) {
                zArr2 = zArr4;
                i = i6;
            } else {
                zArr2 = zArr4;
                i = i6;
                boolean z3 = ((yp4) list2.get(i7)).b - ((yp4) list2.get(i6)).b <= 300000;
                zArr2[i] = z3;
                i6 = i7;
                zArr4 = zArr2;
            }
            zArr2[i] = z3;
            i6 = i7;
            zArr4 = zArr2;
        }
        boolean[] zArr5 = zArr4;
        HashMap map2 = new HashMap(size * 2);
        for (yp4 yp4Var2 : list2) {
            map2.put(yp4Var2.a, yp4Var2);
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern((tt3.o0(locale.getLanguage(), "in") || tt3.o0(locale.getLanguage(), "id")) ? "HH.mm" : "HH:mm", locale);
        dateTimeFormatterOfPattern.getClass();
        DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern("EEEE", locale);
        dateTimeFormatterOfPattern2.getClass();
        DateTimeFormatter dateTimeFormatterOfPattern3 = DateTimeFormatter.ofPattern("d MMM", locale);
        dateTimeFormatterOfPattern3.getClass();
        DateTimeFormatter dateTimeFormatterOfPattern4 = DateTimeFormatter.ofPattern("d MMM yyyy", locale);
        dateTimeFormatterOfPattern4.getClass();
        ArrayList arrayList2 = new ArrayList(size);
        int i8 = 0;
        while (i8 < size) {
            yp4 yp4Var3 = (yp4) list2.get(i8);
            boolean z4 = i8 == 0 || !zArr5[i8 + (-1)];
            boolean z5 = zArr5[i8];
            boolean z6 = !z5;
            int i9 = size;
            boolean z7 = hx0VarArr3[i8] == hx0Var;
            mr4 mr4Var = yp4Var3.e;
            String str6 = null;
            int i10 = i8;
            yp4 yp4Var4 = mr4Var != null ? (yp4) map2.get(mr4Var.a) : null;
            if (mr4Var != null) {
                if (yp4Var4 == null || str4 == null) {
                    map = map2;
                } else {
                    map = map2;
                    if (!tt3.o0(yp4Var4.c.a, str4)) {
                    }
                    z = true;
                    boolean z8 = str4 != null && tt3.o0(yp4Var3.c.a, str4);
                    hx0 hx0Var3 = hx0VarArr3[i10];
                    boolean z9 = !z4 && z7 && hx0VarArr3[i10 + (-1)] == hx0Var;
                    boolean z10 = z5 && z7 && hx0VarArr3[i10 + 1] == hx0Var;
                    if (zArr3[i10]) {
                        arrayList = arrayList2;
                        zArr = zArr5;
                        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(yp4Var3.b).atZone(zoneIdSystemDefault);
                        LocalDate localDate2 = zonedDateTimeAtZone.toLocalDate();
                        String str7 = zonedDateTimeAtZone.format(dateTimeFormatterOfPattern);
                        zoneId = zoneIdSystemDefault;
                        long jBetween = ChronoUnit.DAYS.between(localDate2, localDate);
                        if (jBetween <= 0) {
                            str7.getClass();
                            jx0Var2 = new jx0(gx0.X, "", str7);
                        } else if (jBetween == 1) {
                            str7.getClass();
                            jx0Var2 = new jx0(gx0.Y, "", str7);
                        } else {
                            if (jBetween <= 6) {
                                String string = localDate2.format(dateTimeFormatterOfPattern2);
                                string.getClass();
                                if (string.length() > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    str3 = "";
                                    sb.append((Object) y76.V(string.charAt(0), locale));
                                    sb.append(string.substring(1));
                                    string = sb.toString();
                                } else {
                                    str3 = "";
                                }
                                str7.getClass();
                                jx0Var2 = new jx0(gx0.Z, string, str7);
                            } else {
                                str3 = "";
                                int year = localDate2.getYear();
                                int year2 = localDate.getYear();
                                gx0 gx0Var = gx0.h0;
                                if (year == year2) {
                                    String str8 = localDate2.format(dateTimeFormatterOfPattern3);
                                    str8.getClass();
                                    str7.getClass();
                                    jx0Var2 = new jx0(gx0Var, str8, str7);
                                } else {
                                    String str9 = localDate2.format(dateTimeFormatterOfPattern4);
                                    str9.getClass();
                                    str7.getClass();
                                    jx0Var2 = new jx0(gx0Var, str9, str7);
                                }
                            }
                            jx0Var = jx0Var2;
                        }
                        str3 = "";
                        jx0Var = jx0Var2;
                    } else {
                        str3 = "";
                        zoneId = zoneIdSystemDefault;
                        arrayList = arrayList2;
                        zArr = zArr5;
                        jx0Var = null;
                    }
                    if (hx0VarArr3[i10] == hx0Var2) {
                        ps3 ps3Var2 = lx0.a;
                        iA = lx0.a(yp4Var3.d);
                    } else {
                        iA = 0;
                    }
                    if (mr4Var != null) {
                        if (yp4Var4 != null) {
                            vl4 vl4Var = yp4Var4.c;
                            vl4Var.getClass();
                            String str10 = vl4Var.c;
                            if (rp8.e0(str10)) {
                                strConcat = vl4Var.b;
                                if (strConcat == null) {
                                    strConcat = str3;
                                }
                            } else {
                                strConcat = str10;
                            }
                        } else {
                            String str11 = mr4Var.b;
                            if (str11 != null) {
                                strConcat = "@".concat(str11);
                            } else {
                                str6 = str3;
                            }
                        }
                        str6 = strConcat;
                    }
                    ix0 ix0Var = new ix0(yp4Var3, z8, hx0Var3, z4, z6, z9, z10, jx0Var, iA, str6, z);
                    ArrayList arrayList3 = arrayList;
                    arrayList3.add(ix0Var);
                    i8 = i10 + 1;
                    str4 = str;
                    str5 = str2;
                    arrayList2 = arrayList3;
                    zArr5 = zArr;
                    size = i9;
                    map2 = map;
                    zoneIdSystemDefault = zoneId;
                    list2 = list;
                }
                if (yp4Var4 == null && str5 != null && tt3.o0(mr4Var.b, str5)) {
                    z = true;
                }
                if (str4 != null) {
                }
                hx0 hx0Var32 = hx0VarArr3[i10];
                if (z4) {
                }
                if (z5) {
                }
                if (zArr3[i10]) {
                }
                if (hx0VarArr3[i10] == hx0Var2) {
                }
                if (mr4Var != null) {
                }
                ix0 ix0Var2 = new ix0(yp4Var3, z8, hx0Var32, z4, z6, z9, z10, jx0Var, iA, str6, z);
                ArrayList arrayList32 = arrayList;
                arrayList32.add(ix0Var2);
                i8 = i10 + 1;
                str4 = str;
                str5 = str2;
                arrayList2 = arrayList32;
                zArr5 = zArr;
                size = i9;
                map2 = map;
                zoneIdSystemDefault = zoneId;
                list2 = list;
            } else {
                map = map2;
            }
            z = false;
            if (str4 != null) {
            }
            hx0 hx0Var322 = hx0VarArr3[i10];
            if (z4) {
            }
            if (z5) {
            }
            if (zArr3[i10]) {
            }
            if (hx0VarArr3[i10] == hx0Var2) {
            }
            if (mr4Var != null) {
            }
            ix0 ix0Var22 = new ix0(yp4Var3, z8, hx0Var322, z4, z6, z9, z10, jx0Var, iA, str6, z);
            ArrayList arrayList322 = arrayList;
            arrayList322.add(ix0Var22);
            i8 = i10 + 1;
            str4 = str;
            str5 = str2;
            arrayList2 = arrayList322;
            zArr5 = zArr;
            size = i9;
            map2 = map;
            zoneIdSystemDefault = zoneId;
            list2 = list;
        }
        return arrayList2;
    }

    public static void t(Context context, qp5 qp5Var, ZonedDateTime zonedDateTime) {
        ZonedDateTime zonedDateTimeN;
        PendingIntent activity;
        context.getClass();
        qp5Var.getClass();
        String str = qp5Var.a;
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
            if (alarmManager == null) {
                return;
            }
            PendingIntent pendingIntentM = m(context, str);
            alarmManager.cancel(pendingIntentM);
            ZonedDateTime zonedDateTimeN2 = n(qp5Var, zonedDateTime);
            if (zonedDateTimeN2 == null) {
                return;
            }
            long epochMilli = zonedDateTimeN2.toInstant().toEpochMilli();
            if (!h(context)) {
                alarmManager.setAndAllowWhileIdle(0, epochMilli, pendingIntentM);
                return;
            }
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                activity = null;
            } else {
                launchIntentForPackage.addFlags(268435456);
                activity = PendingIntent.getActivity(context, 7001, launchIntentForPackage, 201326592);
            }
            if (activity != null) {
                alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(epochMilli, activity), pendingIntentM);
            } else {
                alarmManager.setExactAndAllowWhileIdle(0, epochMilli, pendingIntentM);
            }
        } catch (Exception e) {
            Log.w("AuvalysAlarm", "exact scheduling failed, trying inexact", e);
            try {
                AlarmManager alarmManager2 = (AlarmManager) context.getSystemService(AlarmManager.class);
                if (alarmManager2 != null && (zonedDateTimeN = n(qp5Var, zonedDateTime)) != null) {
                    alarmManager2.setAndAllowWhileIdle(0, zonedDateTimeN.toInstant().toEpochMilli(), m(context, str));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static /* synthetic */ void u(Context context, qp5 qp5Var) {
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now(ZoneId.systemDefault());
        zonedDateTimeNow.getClass();
        t(context, qp5Var, zonedDateTimeNow);
    }

    public static void w(File file) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                name.getClass();
                if (zp8.F(name, ".tmp", false) && jCurrentTimeMillis - file2.lastModified() > 60000) {
                    file2.delete();
                }
            }
        }
    }

    public static void x(Canvas canvas, float f, float f2, float f3) {
        canvas.save();
        canvas.translate(f, f2);
        lt0 lt0Var = new lt0();
        v02 v02VarG = w02.g();
        wf wfVarA = xf.a(canvas);
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L);
        kt0 kt0Var = lt0Var.X;
        r02 r02Var = kt0Var.a;
        y64 y64Var = kt0Var.b;
        it0 it0Var = kt0Var.c;
        long j = kt0Var.d;
        kt0Var.a = v02VarG;
        kt0Var.b = y64.X;
        kt0Var.c = wfVarA;
        kt0Var.d = jFloatToRawIntBits;
        wfVarA.i();
        mj7.x0(lt0Var);
        wfVarA.q();
        kt0Var.a = r02Var;
        kt0Var.b = y64Var;
        kt0Var.c = it0Var;
        kt0Var.d = j;
        canvas.restore();
    }

    public static File z(File file, String str, tt ttVar, long j) throws IOException {
        file.mkdirs();
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String name = file2.getName();
                    name.getClass();
                    long jLastModified = file2.lastModified();
                    if (zp8.N(name, "auvalys-crash-reports-", false) && ((zp8.F(name, ".txt", false) || zp8.F(name, ".json", false)) && j - jLastModified > 86400000)) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
        File file3 = new File(file, str);
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file3), cx0.a), 8192);
        try {
            kx7 kx7VarH = m52.H((v13) ttVar.b);
            while (kx7VarH.hasNext()) {
                bufferedWriter.write((String) kx7VarH.next());
            }
            bufferedWriter.close();
            return file3;
        } finally {
        }
    }

    @Override // defpackage.yd0
    public Rect a(Activity activity) throws Exception {
        byte b = this.X;
        xd0 xd0Var = yd0.b;
        DisplayCutout displayCutoutL = null;
        switch (b) {
            case DictionaryEntry.BASE_FORM /* 10 */:
                Rect rect = new Rect();
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                defaultDisplay.getRectSize(rect);
                if (!activity.isInMultiWindowMode()) {
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Resources resources = activity.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    int i = rect.bottom + dimensionPixelSize;
                    if (i == point.y) {
                        rect.bottom = i;
                    } else {
                        int i2 = rect.right + dimensionPixelSize;
                        if (i2 == point.x) {
                            rect.right = i2;
                        }
                    }
                }
                return rect;
            case DictionaryEntry.READING /* 11 */:
                Rect rect2 = new Rect();
                Configuration configuration = activity.getResources().getConfiguration();
                try {
                    Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(configuration);
                    if (activity.isInMultiWindowMode()) {
                        Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                        objInvoke.getClass();
                        rect2.set((Rect) objInvoke);
                    } else {
                        Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                        objInvoke2.getClass();
                        rect2.set((Rect) objInvoke2);
                    }
                } catch (Exception e) {
                    if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                        throw e;
                    }
                    xd0Var.getClass();
                    Log.w(xd0.b, e);
                    activity.getWindowManager().getDefaultDisplay().getRectSize(rect2);
                }
                Display defaultDisplay2 = activity.getWindowManager().getDefaultDisplay();
                Point point2 = new Point();
                defaultDisplay2.getRealSize(point2);
                if (!activity.isInMultiWindowMode()) {
                    Resources resources2 = activity.getResources();
                    int identifier2 = resources2.getIdentifier("navigation_bar_height", "dimen", "android");
                    int dimensionPixelSize2 = identifier2 > 0 ? resources2.getDimensionPixelSize(identifier2) : 0;
                    int i3 = rect2.bottom + dimensionPixelSize2;
                    if (i3 == point2.y) {
                        rect2.bottom = i3;
                    } else {
                        int i4 = rect2.right + dimensionPixelSize2;
                        if (i4 == point2.x) {
                            rect2.right = i4;
                        } else if (rect2.left == dimensionPixelSize2) {
                            rect2.left = 0;
                        }
                    }
                }
                if ((rect2.width() < point2.x || rect2.height() < point2.y) && !activity.isInMultiWindowMode()) {
                    try {
                        Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                        constructor.setAccessible(true);
                        Object objNewInstance = constructor.newInstance(null);
                        Method declaredMethod = defaultDisplay2.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(defaultDisplay2, objNewInstance);
                        Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                        declaredField2.setAccessible(true);
                        Object obj2 = declaredField2.get(objNewInstance);
                        if (v60.r(obj2)) {
                            displayCutoutL = v60.l(obj2);
                        }
                    } catch (Exception e2) {
                        if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof NoSuchFieldException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof InstantiationException)) {
                            throw e2;
                        }
                        xd0Var.getClass();
                        Log.w(xd0.b, e2);
                    }
                    if (displayCutoutL != null) {
                        if (rect2.left == displayCutoutL.getSafeInsetLeft()) {
                            rect2.left = 0;
                        }
                        if (point2.x - rect2.right == displayCutoutL.getSafeInsetRight()) {
                            rect2.right = displayCutoutL.getSafeInsetRight() + rect2.right;
                        }
                        if (rect2.top == displayCutoutL.getSafeInsetTop()) {
                            rect2.top = 0;
                        }
                        if (point2.y - rect2.bottom == displayCutoutL.getSafeInsetBottom()) {
                            rect2.bottom = displayCutoutL.getSafeInsetBottom() + rect2.bottom;
                        }
                    }
                }
                return rect2;
            default:
                Configuration configuration2 = activity.getResources().getConfiguration();
                try {
                    Field declaredField3 = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField3.setAccessible(true);
                    Object obj3 = declaredField3.get(configuration2);
                    Object objInvoke3 = obj3.getClass().getDeclaredMethod("getBounds", null).invoke(obj3, null);
                    objInvoke3.getClass();
                    return new Rect((Rect) objInvoke3);
                } catch (Exception e3) {
                    if (!(e3 instanceof NoSuchFieldException) && !(e3 instanceof NoSuchMethodException) && !(e3 instanceof IllegalAccessException) && !(e3 instanceof InvocationTargetException)) {
                        throw e3;
                    }
                    xd0Var.getClass();
                    Log.w(xd0.b, e3);
                    return C0.a(activity);
                }
        }
    }

    @Override // defpackage.b30
    public int b() {
        return 1;
    }

    public void c(th6 th6Var, fc5 fc5Var, long j, ll5 ll5Var, lf1 lf1Var, final int i) {
        int i2;
        final ll5 ll5Var2;
        final long j2;
        final fc5 fc5Var2;
        final th6 th6Var2;
        ll5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1818423255);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(fc5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.f(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(ll5Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            s55.e(th6Var, fc5Var, j, ll5Var, b33Var, (i2 & 14) | 8 | (i2 & 112) | (i2 & 896) | (i2 & 7168));
            th6Var2 = th6Var;
            fc5Var2 = fc5Var;
            j2 = j;
            ll5Var2 = ll5Var;
        } else {
            ll5Var2 = ll5Var;
            j2 = j;
            fc5Var2 = fc5Var;
            th6Var2 = th6Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: yz0
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.X.c(th6Var2, fc5Var2, j2, ll5Var2, (lf1) obj, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        yz7 yz7Var2;
        byte b;
        byte b2;
        zq5 zq5Var;
        boolean z;
        int i3;
        byte b3;
        byte b4 = this.X;
        ne1 ne1Var = M0;
        ne1 ne1Var2 = P0;
        ne1 ne1Var3 = N0;
        ne1 ne1Var4 = O0;
        f13 f13Var = p74.W0;
        lb0 lb0Var = v0;
        switch (b4) {
            case 0:
                b33 b33Var = (b33) lf1Var;
                b33Var.c0(1550530902);
                if ((i & 6) == 0) {
                    i2 = i | ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2);
                } else {
                    i2 = i;
                }
                if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
                    Context context = (Context) b33Var.k(ch.b);
                    k76 k76Var = (k76) b33Var.k(i89.a);
                    Object objP = b33Var.P();
                    Object obj = kf1.a;
                    if (objP == obj) {
                        objP = n62.N(Boolean.FALSE);
                        b33Var.k0(objP);
                    }
                    zq5 zq5Var2 = (zq5) objP;
                    ll5 ll5VarJ0 = rr5.j0(st3.N(l68.c, st3.E(b33Var), false, 14), 0.0f, 0.0f, 0.0f, yz7Var.a.h.a(), 7);
                    vs vsVar = rw.e;
                    ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, ka1VarA);
                    nl8.B(b33Var, ne1Var3, sb6VarM);
                    nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB);
                    am7.h(0, b33Var);
                    il5 il5Var = il5.b;
                    ll5 ll5VarB2 = rr5.B(l68.f(rr5.j0(il5Var, 16.0f, 16.0f, 16.0f, 0.0f, 8), 1.0f), am7.c);
                    long j = k76Var.b;
                    bf3 bf3Var = oz.z;
                    ll5 ll5VarF0 = rr5.f0(bi1.h(ll5VarB2, j, bf3Var), 20.0f);
                    us usVar = rw.c;
                    mb0 mb0Var = t0;
                    el7 el7VarA = cl7.a(usVar, mb0Var, b33Var, 48);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, ll5VarF0);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, el7VarA);
                    nl8.B(b33Var, ne1Var3, sb6VarM2);
                    fo0.t(iHashCode2, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB3);
                    ll5 ll5VarM = l68.m(il5Var, 64.0f);
                    boolean zG = b33Var.g(k76Var);
                    Object objP2 = b33Var.P();
                    if (zG || objP2 == obj) {
                        b2 = 0;
                        objP2 = new m(k76Var, b2);
                        b33Var.k0(objP2);
                    } else {
                        b2 = 0;
                    }
                    l80.a(ll5VarM, (h13) objP2, b33Var, 6);
                    d6.j(b33Var, l68.o(il5Var, 16.0f));
                    ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, b2);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB4 = bi1.B(b33Var, il5Var);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, ka1VarA2);
                    nl8.B(b33Var, ne1Var3, sb6VarM3);
                    fo0.t(iHashCode3, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB4);
                    xz6 xz6Var = i89.b;
                    b89 b89Var = ((dh9) b33Var.k(xz6Var)).a;
                    long jH = hk8.h(28);
                    long jH2 = hk8.h(34);
                    ax2 ax2Var = ax2.l0;
                    z69.b("Auvalys Music", null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(b89Var, 0L, jH, ax2Var, null, null, null, 0L, null, 0, jH2, null, 0, 16646137), b33Var, 6, 0, 131066);
                    z69.b(wl1.n(un9.j(R.string.look_version_line, new Object[]{"5.0.0"}, b33Var), ""), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, am7.p(b33Var), b33Var, 0, 0, 131066);
                    b33Var.q(true);
                    b33Var.q(true);
                    d6.j(b33Var, l68.h(il5Var, 12.0f));
                    ll5 ll5VarH0 = rr5.h0(il5Var, 16.0f, 0.0f, 2);
                    b85 b85VarC = de0.c(j0, false);
                    int iHashCode4 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM4 = b33Var.m();
                    ll5 ll5VarB5 = bi1.B(b33Var, ll5VarH0);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, b85VarC);
                    nl8.B(b33Var, ne1Var3, sb6VarM4);
                    fo0.t(iHashCode4, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB5);
                    yz7Var2 = yz7Var;
                    byte b5 = 0;
                    am7.g(null, rw.Y(-1790479335, new n(yz7Var2, b5), b33Var), b33Var, 48);
                    wl1.v(b33Var, true, il5Var, 24.0f, b33Var);
                    oz.l(0, b33Var);
                    d6.j(b33Var, l68.h(il5Var, 4.0f));
                    am7.k(un9.i(R.string.look_social, b33Var), 0.0f, rw.Y(788195435, new o(context, b5), b33Var), b33Var, 432, 0);
                    d6.j(b33Var, l68.h(il5Var, 20.0f));
                    ll5 ll5VarH = bi1.h(rr5.B(l68.h(l68.f(rr5.h0(il5Var, 16.0f, 0.0f, 2), 1.0f), 60.0f), ((ez4) b33Var.k(i89.c)).a ? hk7.a(50) : hk7.b(8.0f)), k76Var.h, bf3Var);
                    Object objP3 = b33Var.P();
                    if (objP3 == obj) {
                        zq5Var = zq5Var2;
                        objP3 = new p(zq5Var, (byte) 0);
                        b33Var.k0(objP3);
                    } else {
                        zq5Var = zq5Var2;
                    }
                    zq5 zq5Var3 = zq5Var;
                    ll5 ll5VarH02 = rr5.h0(eh9.Z(ll5VarH, false, null, null, (f13) objP3, 15), 20.0f, 0.0f, 2);
                    el7 el7VarA2 = cl7.a(rw.g, mb0Var, b33Var, 54);
                    int iHashCode5 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM5 = b33Var.m();
                    ll5 ll5VarB6 = bi1.B(b33Var, ll5VarH02);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, el7VarA2);
                    nl8.B(b33Var, ne1Var3, sb6VarM5);
                    fo0.t(iHashCode5, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB6);
                    e86 e86Var = di3.a;
                    fi3.a(wl1.f(null, "heart_filled"), null, l68.m(il5Var, 22.0f), k76Var.j, b33Var, 432, 0);
                    d6.j(b33Var, l68.o(il5Var, 12.0f));
                    ka1 ka1VarA3 = ia1.a(vsVar, lb0Var, b33Var, 0);
                    int iHashCode6 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM6 = b33Var.m();
                    ll5 ll5VarB7 = bi1.B(b33Var, il5Var);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, ka1VarA3);
                    nl8.B(b33Var, ne1Var3, sb6VarM6);
                    fo0.t(iHashCode6, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB7);
                    z69.b(un9.i(R.string.look_support, b33Var), null, k76Var.j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(xz6Var)).d, 0L, 0L, ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 131066);
                    z69.b(un9.i(R.string.look_support_line, b33Var), null, p81.c(k76Var.j, 0.8f), 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(xz6Var)).j, 0L, hk8.h(11), ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 0, 0, 131066);
                    byte b6 = 1;
                    b33Var.q(true);
                    b33Var.q(true);
                    am7.j(null, 0.0f, rw.Y(433042964, new q(yz7Var2, (byte) 0), b33Var), b33Var, 390);
                    d6.j(b33Var, l68.h(il5Var, 48.0f));
                    b33Var.q(true);
                    if (((Boolean) zq5Var3.getValue()).booleanValue()) {
                        b33Var.b0(-293330857);
                        Object objP4 = b33Var.P();
                        if (objP4 == obj) {
                            objP4 = new p(zq5Var3, b6);
                            b33Var.k0(objP4);
                        }
                        oz.F((f13) objP4, b33Var, 6);
                        z = 0;
                    } else {
                        z = 0;
                        b33Var.b0(-503290260);
                    }
                    b33Var.q(z);
                    b = z;
                } else {
                    yz7Var2 = yz7Var;
                    b = 0;
                    b33Var.V();
                }
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new r(this, yz7Var2, i, b);
                    break;
                }
                break;
            default:
                b33 b33Var2 = (b33) lf1Var;
                b33Var2.c0(1288040680);
                if ((i & 6) == 0) {
                    i3 = ((i & 8) == 0 ? b33Var2.g(yz7Var) : b33Var2.i(yz7Var) ? 4 : 2) | i;
                } else {
                    i3 = i;
                }
                if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
                    b3 = 8;
                    ll5 ll5VarJ02 = rr5.j0(st3.N(il5.b, st3.E(b33Var2), false, 14), 0.0f, 0.0f, 0.0f, yz7Var.a.h.a() + 16.0f + 0.0f, 7);
                    ka1 ka1VarA4 = ia1.a(rw.e, lb0Var, b33Var2, 0);
                    int iHashCode7 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM7 = b33Var2.m();
                    ll5 ll5VarB8 = bi1.B(b33Var2, ll5VarJ02);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(f13Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var4, ka1VarA4);
                    nl8.B(b33Var2, ne1Var3, sb6VarM7);
                    nl8.B(b33Var2, ne1Var2, Integer.valueOf(iHashCode7));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, ne1Var, ll5VarB8);
                    int i4 = i3 & 14;
                    um8.a.a(yz7Var, b33Var2, 56 | i4);
                    int i5 = 8 | i4;
                    a90.a(yz7Var, b33Var2, i5);
                    h2a.a(yz7Var, b33Var2, i5);
                    b33Var2.q(true);
                } else {
                    b3 = 8;
                    b33Var2.V();
                }
                zb7 zb7VarU2 = b33Var2.u();
                if (zb7VarU2 != null) {
                    zb7VarU2.d = new r(this, yz7Var, i, b3);
                    break;
                }
                break;
        }
    }

    public void e(v05 v05Var, long j, lf1 lf1Var, int i) {
        v05Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1810556803);
        int i2 = (b33Var.g(v05Var) ? 4 : 2) | i | (b33Var.f(j) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            tt3.h(v05Var, j, b33Var, i2 & 126);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kh(this, v05Var, j, i, (byte) 3);
        }
    }

    public void f(fc5 fc5Var, u45 u45Var, long j, ll5 ll5Var, lf1 lf1Var, final int i) {
        final ll5 ll5Var2;
        final long j2;
        final u45 u45Var2;
        final fc5 fc5Var2;
        u45Var.getClass();
        ll5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2082125919);
        int i2 = (b33Var.i(fc5Var) ? 4 : 2) | i | (b33Var.g(u45Var) ? 32 : 16) | (b33Var.f(j) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            s38.k(fc5Var, u45Var, j, ll5Var, b33Var, i2 & 8190);
            fc5Var2 = fc5Var;
            u45Var2 = u45Var;
            j2 = j;
            ll5Var2 = ll5Var;
        } else {
            ll5Var2 = ll5Var;
            j2 = j;
            u45Var2 = u45Var;
            fc5Var2 = fc5Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(fc5Var2, u45Var2, j2, ll5Var2, i) { // from class: zz0
                public final /* synthetic */ fc5 Y;
                public final /* synthetic */ u45 Z;
                public final /* synthetic */ long h0;
                public final /* synthetic */ ll5 i0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(3073);
                    this.X.f(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(yz7 yz7Var, lf1 lf1Var, int i) {
        im1 im1Var;
        boolean z;
        Object objP;
        boolean zI;
        Object objP2;
        Object tg7Var;
        boolean zBooleanValue;
        Object tg7Var2;
        boolean zBooleanValue2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(58823584);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i : i;
        byte b = 0;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            bq bqVar = yz7Var.a.a;
            Object objP3 = b33Var.P();
            Object obj = kf1.a;
            if (objP3 == obj) {
                objP3 = mj7.s0(b33Var);
                b33Var.k0(objP3);
            }
            im1 im1Var2 = (im1) objP3;
            boolean zI2 = b33Var.i(context);
            Object objP4 = b33Var.P();
            ek1 ek1Var = null;
            if (zI2 || objP4 == obj) {
                objP4 = new nb(context, ek1Var, b);
                b33Var.k0(objP4);
            }
            mj7.W(b33Var, (v13) objP4, dj9.a);
            zq5 zq5VarN = m52.n(jb.e, b33Var);
            boolean zG = b33Var.g(bqVar);
            Object objP5 = b33Var.P();
            if (zG || objP5 == obj) {
                objP5 = bqVar.a().w().a();
                b33Var.k0(objP5);
            }
            zq5 zq5VarM = m52.m((js2) objP5, ge2.X, b33Var, 48, 6);
            boolean zG2 = b33Var.g((List) zq5VarM.getValue());
            Object objP6 = b33Var.P();
            if (zG2 || objP6 == obj) {
                List<fk6> list = (List) zq5VarM.getValue();
                int iG0 = r65.g0(j81.r0(list, 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                for (fk6 fk6Var : list) {
                    linkedHashMap.put(fk6Var.a, fk6Var.b);
                }
                b33Var.k0(linkedHashMap);
                objP6 = linkedHashMap;
            }
            Map map = (Map) objP6;
            Object objP7 = b33Var.P();
            if (objP7 == obj) {
                objP7 = n62.N(null);
                b33Var.k0(objP7);
            }
            zq5 zq5Var = (zq5) objP7;
            Object objP8 = b33Var.P();
            if (objP8 == obj) {
                context.getClass();
                if (Build.VERSION.SDK_INT < 31) {
                    zBooleanValue2 = true;
                } else {
                    AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
                    if (alarmManager == null) {
                        zBooleanValue2 = false;
                    } else {
                        try {
                            tg7Var2 = Boolean.valueOf(alarmManager.canScheduleExactAlarms());
                        } catch (Throwable th) {
                            tg7Var2 = new tg7(th);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (tg7Var2 instanceof tg7) {
                            tg7Var2 = obj2;
                        }
                        zBooleanValue2 = ((Boolean) tg7Var2).booleanValue();
                    }
                }
                objP8 = n62.N(Boolean.valueOf(zBooleanValue2));
                b33Var.k0(objP8);
            }
            zq5 zq5Var2 = (zq5) objP8;
            Object objP9 = b33Var.P();
            if (objP9 == obj) {
                context.getClass();
                PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
                if (powerManager == null) {
                    zBooleanValue = true;
                } else {
                    try {
                        tg7Var = Boolean.valueOf(powerManager.isIgnoringBatteryOptimizations(context.getPackageName()));
                    } catch (Throwable th2) {
                        tg7Var = new tg7(th2);
                    }
                    Object obj3 = Boolean.TRUE;
                    if (tg7Var instanceof tg7) {
                        tg7Var = obj3;
                    }
                    zBooleanValue = ((Boolean) tg7Var).booleanValue();
                }
                objP9 = n62.N(Boolean.valueOf(zBooleanValue));
                b33Var.k0(objP9);
            }
            zq5 zq5Var3 = (zq5) objP9;
            boolean zI3 = b33Var.i(context) | b33Var.i(im1Var2);
            Object objP10 = b33Var.P();
            if (zI3 || objP10 == obj) {
                im1Var = im1Var2;
                kb kbVar = new kb((Object) context, (Object) im1Var, (Object) zq5Var2, (Object) zq5Var3, (byte) 0);
                b33Var.k0(kbVar);
                objP10 = kbVar;
            } else {
                im1Var = im1Var2;
            }
            f72.e(null, (h13) objP10, b33Var, 6);
            im1 im1Var3 = im1Var;
            am7.k(un9.i(R.string.playback_alarm_group, b33Var), 16.0f, rw.Y(505580085, new lb(context, zq5Var, zq5VarN, im1Var3, map, zq5VarM, zq5Var2, zq5Var3), b33Var), b33Var, 432, 0);
            qp5 qp5Var = (qp5) zq5Var.getValue();
            if (qp5Var == null) {
                b33Var.b0(70022595);
                b33Var.q(false);
            } else {
                String str = qp5Var.a;
                b33Var.b0(70022596);
                List list2 = (List) zq5VarN.getValue();
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (tt3.o0(((qp5) it.next()).a, str)) {
                            z = false;
                            break;
                        }
                    }
                    z = true;
                    List list3 = (List) zq5VarN.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list3) {
                        if (!tt3.o0(((qp5) obj4).a, str)) {
                            arrayList.add(obj4);
                        }
                    }
                    List list4 = (List) zq5VarM.getValue();
                    objP = b33Var.P();
                    if (objP == obj) {
                        objP = new p(zq5Var, (byte) 4);
                        b33Var.k0(objP);
                    }
                    f13 f13Var = (f13) objP;
                    zI = b33Var.i(im1Var3) | b33Var.i(context);
                    objP2 = b33Var.P();
                    if (!zI || objP2 == obj) {
                        objP2 = new mb(im1Var3, context, b);
                        b33Var.k0(objP2);
                    }
                    pp5 pp5Var = qp5.Companion;
                    y06.a(qp5Var, z, arrayList, list4, bqVar, f13Var, (h13) objP2, b33Var, 229384);
                    b33Var = b33Var;
                    b33Var.q(false);
                } else {
                    z = true;
                    List list32 = (List) zq5VarN.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    while (r7.hasNext()) {
                    }
                    List list42 = (List) zq5VarM.getValue();
                    objP = b33Var.P();
                    if (objP == obj) {
                    }
                    f13 f13Var2 = (f13) objP;
                    zI = b33Var.i(im1Var3) | b33Var.i(context);
                    objP2 = b33Var.P();
                    if (!zI) {
                        objP2 = new mb(im1Var3, context, b);
                        b33Var.k0(objP2);
                        pp5 pp5Var2 = qp5.Companion;
                        y06.a(qp5Var, z, arrayList2, list42, bqVar, f13Var2, (h13) objP2, b33Var, 229384);
                        b33Var = b33Var;
                        b33Var.q(false);
                    }
                }
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(this, yz7Var, i, (byte) 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object i(bq bqVar, long j, fk1 fk1Var) throws va8 {
        pn1 pn1Var;
        if (fk1Var instanceof pn1) {
            pn1Var = (pn1) fk1Var;
            int i = pn1Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pn1Var.j0 = i - Integer.MIN_VALUE;
            } else {
                pn1Var = new pn1(this, fk1Var);
            }
        }
        pn1 pn1Var2 = pn1Var;
        Object obj = pn1Var2.h0;
        int i2 = pn1Var2.j0;
        String str = null;
        if (i2 == 0) {
            x32.R(obj);
            ta8 ta8Var = ta8.a;
            p34 p34Var = tn1.a;
            String strC = hr7.a.c("server.admin.crashes");
            if (strC != null) {
                str = strC + "/" + j;
            }
            String str2 = str;
            if (str2 == null) {
                throw new va8(gb8.t0, 0, 14);
            }
            pn1Var2.j0 = 1;
            Object objA = ta8.a(bqVar, "DELETE", str2, null, null, pn1Var2, 56);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
    
        if (r6.e(r7, r0) == r5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
    
        if (r6.d(r7, r0) != r5) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object j(bq bqVar, fk1 fk1Var) throws g6 {
        d5 d5Var;
        if (fk1Var instanceof d5) {
            d5Var = (d5) fk1Var;
            int i = d5Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                d5Var.k0 = i - Integer.MIN_VALUE;
            } else {
                d5Var = new d5(this, fk1Var);
            }
        }
        Object obj = d5Var.i0;
        int i2 = d5Var.k0;
        jm1 jm1Var = jm1.X;
        try {
        } catch (g6 e) {
            if (e.X != m7.h0) {
                throw e;
            }
        }
        if (i2 == 0) {
            x32.R(obj);
            s5 s5Var = s5.a;
            d5Var.h0 = bqVar;
            d5Var.k0 = 1;
        } else if (i2 == 1) {
            bqVar = d5Var.h0;
            x32.R(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bqVar = d5Var.h0;
            x32.R(obj);
            fb8 fb8Var = fb8.a;
            Context context = bqVar.a;
            d5Var.h0 = null;
            d5Var.k0 = 3;
        }
        x51 x51Var = x51.a;
        x51.g();
        b8 b8Var = b8.a;
        Context context2 = bqVar.a;
        d5Var.h0 = bqVar;
        d5Var.k0 = 2;
        if (b8Var.a(context2, d5Var) != jm1Var) {
            fb8 fb8Var2 = fb8.a;
            Context context3 = bqVar.a;
            d5Var.h0 = null;
            d5Var.k0 = 3;
        }
        return jm1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v6, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v4, types: [h13] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0069 -> B:24:0x0070). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k(w50 w50Var, yn1 yn1Var, int i, fk1 fk1Var) {
        no1 no1Var;
        Long l;
        no1 no1Var2;
        ge2 ge2Var;
        ?? r14;
        HashSet hashSet;
        int i2;
        v13 v13Var;
        Object objL;
        jm1 jm1Var;
        if (fk1Var instanceof no1) {
            no1Var = (no1) fk1Var;
            int i3 = no1Var.p0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                no1Var.p0 = i3 - Integer.MIN_VALUE;
            } else {
                no1Var = new no1(this, fk1Var);
            }
        }
        Object obj = no1Var.n0;
        int i4 = no1Var.p0;
        if (i4 == 0) {
            x32.R(obj);
            HashSet hashSet2 = new HashSet();
            l = null;
            no1Var2 = no1Var;
            ge2Var = ge2.X;
            r14 = i;
            hashSet = hashSet2;
            i2 = 0;
            v13Var = w50Var;
            no1Var2.h0 = v13Var;
            no1Var2.i0 = yn1Var;
            no1Var2.j0 = ge2Var;
            no1Var2.k0 = hashSet;
            no1Var2.l0 = r14;
            no1Var2.m0 = i2;
            no1Var2.p0 = 1;
            objL = v13Var.l(l, no1Var2);
            jm1Var = jm1.X;
            if (objL != jm1Var) {
            }
        } else {
            if (i4 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = no1Var.m0;
            byte b = no1Var.l0;
            hashSet = no1Var.k0;
            List list = (List) no1Var.j0;
            ?? r2 = no1Var.i0;
            v13 v13Var2 = no1Var.h0;
            try {
                try {
                    x32.R(obj);
                    no1 no1Var3 = no1Var;
                    byte b2 = b;
                    yn1Var = r2;
                    no1Var2 = no1Var3;
                    xo1 xo1Var = (xo1) obj;
                    int i6 = i5 + 1;
                    ?? E = tn1.e(list, xo1Var);
                    int size = E.size() - list.size();
                    yn1Var.b(new Integer(E.size()));
                    Long l2 = xo1Var.b;
                    if (l2 == null) {
                        long jLongValue = l2.longValue();
                        if (!hashSet.add(new Long(jLongValue)) || size == 0 || i6 >= b2) {
                            return new qo1(E, true);
                        }
                        v13 v13Var3 = v13Var2;
                        l = new Long(jLongValue);
                        i2 = i6;
                        v13Var = v13Var3;
                        r14 = b2;
                        ge2Var = E;
                        try {
                            no1Var2.h0 = v13Var;
                            no1Var2.i0 = yn1Var;
                            no1Var2.j0 = ge2Var;
                            no1Var2.k0 = hashSet;
                            no1Var2.l0 = r14;
                            no1Var2.m0 = i2;
                            no1Var2.p0 = 1;
                            objL = v13Var.l(l, no1Var2);
                            jm1Var = jm1.X;
                            if (objL != jm1Var) {
                                return jm1Var;
                            }
                            v13 v13Var4 = v13Var;
                            i5 = i2;
                            obj = objL;
                            v13Var2 = v13Var4;
                            ge2 ge2Var2 = ge2Var;
                            b2 = r14;
                            list = ge2Var2;
                            xo1 xo1Var2 = (xo1) obj;
                            int i62 = i5 + 1;
                            ?? E2 = tn1.e(list, xo1Var2);
                            int size2 = E2.size() - list.size();
                            yn1Var.b(new Integer(E2.size()));
                            Long l22 = xo1Var2.b;
                            if (l22 == null) {
                                return new qo1(E2, false);
                            }
                        } catch (Exception e) {
                            e = e;
                            list = ge2Var;
                            list.size();
                            return new ro1(e);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    list.size();
                    return new ro1(e);
                }
            } catch (CancellationException e3) {
                throw e3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a4  */
    /* JADX WARN: Type inference failed for: r0v22, types: [xo1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p(bq bqVar, Long l, int i, fk1 fk1Var) throws va8 {
        qn1 qn1Var;
        String str;
        Object tg7Var;
        vo1 vo1Var;
        Long lValueOf;
        String strA;
        if (fk1Var instanceof qn1) {
            qn1Var = (qn1) fk1Var;
            int i2 = qn1Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qn1Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                qn1Var = new qn1(this, fk1Var);
            }
        }
        qn1 qn1Var2 = qn1Var;
        Object objA = qn1Var2.h0;
        int i3 = qn1Var2.j0;
        Long xo1Var = null;
        if (i3 == 0) {
            x32.R(objA);
            p34 p34Var = tn1.a;
            String strC = hr7.a.c("server.admin.crashes");
            if (strC != null) {
                str = strC + "?limit=" + v62.B(i, 1, 200) + (l != null ? um2.i("&before=", l.longValue()) : "");
            } else {
                str = null;
            }
            if (str == null) {
                throw new va8(gb8.t0, 0, 14);
            }
            ta8 ta8Var = ta8.a;
            qn1Var2.j0 = 1;
            objA = ta8.a(bqVar, "GET", str, null, null, qn1Var2, 56);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA);
        }
        pa8 pa8Var = (pa8) objA;
        p34 p34Var2 = tn1.a;
        try {
            Object objD = tn1.a.d(pa8Var.b);
            tg7Var = objD instanceof x34 ? (x34) objD : null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        x34 x34Var = (x34) tg7Var;
        if (x34Var != null) {
            Object obj = x34Var.get("items");
            w24 w24Var = obj instanceof w24 ? (w24) obj : null;
            if (w24Var != null) {
                ArrayList arrayList = new ArrayList();
                for (h34 h34Var : w24Var.X) {
                    x34 x34Var2 = h34Var instanceof x34 ? (x34) h34Var : null;
                    if (x34Var2 != null) {
                        Object obj2 = x34Var2.get("id");
                        c44 c44Var = obj2 instanceof c44 ? (c44) obj2 : null;
                        if (c44Var == null) {
                            vo1Var = null;
                        } else {
                            if (c44Var.b()) {
                                c44Var = null;
                            }
                            if (c44Var != null) {
                                try {
                                    lValueOf = Long.valueOf(i34.h(c44Var));
                                } catch (f34 unused) {
                                    lValueOf = null;
                                }
                                if (lValueOf != null) {
                                    long jLongValue = lValueOf.longValue();
                                    Object obj3 = x34Var2.get("devices");
                                    Iterable<h34> iterable = obj3 instanceof w24 ? (w24) obj3 : null;
                                    if (iterable == null) {
                                        iterable = ge2.X;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    for (h34 h34Var2 : iterable) {
                                        c44 c44Var2 = h34Var2 instanceof c44 ? (c44) h34Var2 : null;
                                        if (c44Var2 == null) {
                                            strA = null;
                                        } else {
                                            if (!c44Var2.b()) {
                                                c44Var2 = null;
                                            }
                                            if (c44Var2 != null) {
                                                strA = c44Var2.a();
                                            }
                                        }
                                        if (strA != null) {
                                            arrayList2.add(strA);
                                        }
                                    }
                                    int iC = (int) tn1.c(x34Var2, "code");
                                    String strD = tn1.d(x34Var2, "name");
                                    String strD2 = tn1.d(x34Var2, "pkg");
                                    int iC2 = (int) tn1.c(x34Var2, "sdk");
                                    String strD3 = tn1.d(x34Var2, "device");
                                    String strD4 = tn1.d(x34Var2, "thread");
                                    String strD5 = tn1.d(x34Var2, "trace");
                                    int iC3 = (int) tn1.c(x34Var2, "count");
                                    vo1Var = new vo1(jLongValue, iC, strD, strD2, iC2, strD3, strD4, strD5, iC3 < 1 ? 1 : iC3, tn1.c(x34Var2, "firstAt"), tn1.c(x34Var2, "lastAt"), arrayList2);
                                }
                            }
                        }
                    }
                    if (vo1Var != null) {
                        arrayList.add(vo1Var);
                    }
                }
                Object obj4 = x34Var.get("next");
                c44 c44Var3 = obj4 instanceof c44 ? (c44) obj4 : null;
                if (c44Var3 != null) {
                    if (c44Var3.b()) {
                        c44Var3 = null;
                    }
                    if (c44Var3 != null) {
                        try {
                            xo1Var = Long.valueOf(i34.h(c44Var3));
                        } catch (f34 unused2) {
                        }
                    }
                }
                xo1Var = new xo1(arrayList, xo1Var);
            }
        }
        if (xo1Var != null) {
            return xo1Var;
        }
        throw new va8(gb8.s0, pa8Var.a, 12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        if (r6.j(r7, r0) == r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (r6.d(r7, r0) != r5) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object v(bq bqVar, fk1 fk1Var) {
        e5 e5Var;
        if (fk1Var instanceof e5) {
            e5Var = (e5) fk1Var;
            int i = e5Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                e5Var.k0 = i - Integer.MIN_VALUE;
            } else {
                e5Var = new e5(this, fk1Var);
            }
        }
        Object obj = e5Var.i0;
        int i2 = e5Var.k0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            s5 s5Var = s5.a;
            e5Var.h0 = bqVar;
            e5Var.k0 = 1;
        } else if (i2 == 1) {
            bqVar = e5Var.h0;
            x32.R(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bqVar = e5Var.h0;
            x32.R(obj);
            fb8 fb8Var = fb8.a;
            Context context = bqVar.a;
            e5Var.h0 = null;
            e5Var.k0 = 3;
        }
        x51 x51Var = x51.a;
        x51.g();
        b8 b8Var = b8.a;
        Context context2 = bqVar.a;
        e5Var.h0 = bqVar;
        e5Var.k0 = 2;
        if (b8Var.a(context2, e5Var) != jm1Var) {
            fb8 fb8Var2 = fb8.a;
            Context context3 = bqVar.a;
            e5Var.h0 = null;
            e5Var.k0 = 3;
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object y(Context context, fk1 fk1Var) {
        f5 f5Var;
        q7 q7Var;
        Context context2;
        hb8 hb8Var;
        b8 b8Var;
        if (fk1Var instanceof f5) {
            f5Var = (f5) fk1Var;
            int i = f5Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                f5Var.l0 = i - Integer.MIN_VALUE;
            } else {
                f5Var = new f5(this, fk1Var);
            }
        }
        Object objC = f5Var.j0;
        int i2 = f5Var.l0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objC);
            b8 b8Var2 = b8.a;
            f5Var.h0 = context;
            f5Var.l0 = 1;
            objC = b8Var2.c(context, f5Var);
            if (objC != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(objC);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q7Var = f5Var.i0;
            context2 = f5Var.h0;
            x32.R(objC);
            hb8Var = (hb8) objC;
            if (hb8Var != null || !tt3.o0(hb8Var.a, q7Var.a)) {
                b8Var = b8.a;
                f5Var.h0 = null;
                f5Var.i0 = null;
                f5Var.l0 = 3;
                if (b8Var.a(context2, f5Var) != jm1Var) {
                    return jm1Var;
                }
            }
            return dj9Var;
        }
        context = f5Var.h0;
        x32.R(objC);
        q7 q7Var2 = (q7) objC;
        if (q7Var2 != null) {
            fb8 fb8Var = fb8.a;
            f5Var.h0 = context;
            f5Var.i0 = q7Var2;
            f5Var.l0 = 2;
            Object objB = fb8Var.b(context, f5Var);
            if (objB != jm1Var) {
                Context context3 = context;
                q7Var = q7Var2;
                objC = objB;
                context2 = context3;
                hb8Var = (hb8) objC;
                if (hb8Var != null) {
                }
                b8Var = b8.a;
                f5Var.h0 = null;
                f5Var.i0 = null;
                f5Var.l0 = 3;
                if (b8Var.a(context2, f5Var) != jm1Var) {
                }
            }
            return jm1Var;
        }
        return dj9Var;
    }
}
