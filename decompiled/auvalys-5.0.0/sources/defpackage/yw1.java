package defpackage;

import ai.onnxruntime.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.session.MediaSessionService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadLocalRandom;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yw1 {
    public static final vr8 i = yr8.f(new bs1((byte) 1));
    public final Context a;
    public final String b;
    public final int c;
    public final NotificationManager d;
    public xi e;
    public int f;
    public kc0 g;
    public yq3 h;

    public yw1(ev5 ev5Var) {
        Context context = (Context) ev5Var.Z;
        String str = (String) ev5Var.i0;
        int i2 = ev5Var.X;
        this.a = context;
        this.b = str;
        this.c = i2;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.getClass();
        this.d = notificationManager;
        this.f = R.drawable.media3_notification_small_icon;
    }

    public final cj4 a(jc5 jc5Var, fm3 fm3Var, du1 du1Var, vk2 vk2Var) {
        int i2;
        yw1 yw1Var;
        tc5 tc5Var;
        sw5 sw5Var;
        nh6 nh6Var;
        sw5 sw5Var2;
        z44 z44Var;
        tc5 tc5Var2;
        int i3;
        int i4 = this.c;
        Context context = this.a;
        String string = context.getString(i4);
        String str = ao9.a;
        NotificationManager notificationManager = this.d;
        String str2 = this.b;
        if (notificationManager.getNotificationChannel(str2) == null) {
            NotificationChannel notificationChannel = new NotificationChannel(str2, string, 2);
            if (Build.VERSION.SDK_INT <= 27) {
                notificationChannel.setShowBadge(false);
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
        nh6 nh6VarA = jc5Var.a();
        sw5 sw5Var3 = new sw5(context, str2);
        z44 z44Var2 = new z44(jc5Var);
        jh6 jh6VarQ = nh6VarA.q();
        tc5 tc5Var3 = jc5Var.a;
        boolean z = tc5Var3.p;
        String str3 = tc5Var3.i;
        boolean zV = ao9.V(nh6VarA, z);
        int i5 = 1;
        jd7 jd7VarI = ib1.i(fm3Var, true, true, 9);
        boolean zB = ib1.b(2, jd7VarI);
        boolean zB2 = ib1.b(3, jd7VarI);
        cm3 cm3Var = new cm3(4);
        if (zB) {
            cm3Var.c((ib1) jd7VarI.get(0));
            i2 = 1;
        } else {
            if (jh6VarQ.a.a(7, 6)) {
                hb1 hb1Var = new hb1(57413);
                hb1Var.c(6);
                hb1Var.f = context.getString(R.string.media3_controls_seek_to_previous_description);
                cm3Var.c(hb1Var.a());
            }
            i2 = 1;
            i5 = 0;
        }
        if (jh6VarQ.a(i2)) {
            if (zV) {
                hb1 hb1Var2 = new hb1(57399);
                hb1Var2.c(i2);
                hb1Var2.f = context.getString(R.string.media3_controls_play_description);
                cm3Var.c(hb1Var2.a());
            } else {
                hb1 hb1Var3 = new hb1(57396);
                hb1Var3.c(i2);
                hb1Var3.f = context.getString(R.string.media3_controls_pause_description);
                cm3Var.c(hb1Var3.a());
            }
        }
        if (zB2) {
            cm3Var.c((ib1) jd7VarI.get(i5));
            i5++;
        } else if (jh6VarQ.a.a(9, 8)) {
            hb1 hb1Var4 = new hb1(57412);
            hb1Var4.c(8);
            hb1Var4.f = context.getString(R.string.media3_controls_seek_to_next_description);
            cm3Var.c(hb1Var4.a());
        }
        while (i5 < jd7VarI.h0) {
            cm3Var.c((ib1) jd7VarI.get(i5));
            i5++;
        }
        jd7 jd7VarF = cm3Var.f();
        int[] iArrCopyOf = new int[3];
        int[] iArr = new int[3];
        Arrays.fill(iArrCopyOf, -1);
        Arrays.fill(iArr, -1);
        int i6 = 0;
        boolean z2 = false;
        while (i6 < jd7VarF.h0) {
            ib1 ib1Var = (ib1) jd7VarF.get(i6);
            ey7 ey7Var = ib1Var.a;
            int i7 = ib1Var.b;
            jd7 jd7Var = jd7VarF;
            CharSequence charSequence = ib1Var.f;
            int[] iArr2 = iArr;
            int i8 = ib1Var.d;
            int i9 = i6;
            bm3 bm3Var = ib1Var.h;
            boolean z3 = z2;
            ArrayList arrayList = sw5Var3.b;
            if (ey7Var != null) {
                int i10 = ey7Var.a;
                MediaSessionService mediaSessionService = du1Var.a;
                w02.A(i10 == 0);
                IconCompat iconCompatA = IconCompat.a(i8, mediaSessionService);
                tc5Var2 = tc5Var3;
                Class<?> cls = mediaSessionService.getClass();
                w02.A(i10 == 0);
                sw5Var2 = sw5Var3;
                int iNextInt = ThreadLocalRandom.current().nextInt();
                w02.A(i10 == 0);
                nh6Var = nh6VarA;
                z44Var = z44Var2;
                Intent intent = new Intent("androidx.media3.session.CUSTOM_NOTIFICATION_ACTION");
                intent.setData(tc5.b(str3));
                intent.setComponent(new ComponentName(mediaSessionService, cls));
                intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION", ey7Var.b);
                intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS", ey7Var.c);
                arrayList.add(new rw5(iconCompatA, charSequence, PendingIntent.getService(mediaSessionService, iNextInt, intent, 201326592)));
            } else {
                nh6Var = nh6VarA;
                sw5Var2 = sw5Var3;
                z44Var = z44Var2;
                tc5Var2 = tc5Var3;
                w02.L(i7 != -1);
                IconCompat iconCompatA2 = IconCompat.a(i8, context);
                MediaSessionService mediaSessionService2 = du1Var.a;
                Class<?> cls2 = mediaSessionService2.getClass();
                if (i7 == 1) {
                    i3 = 85;
                } else if (i7 == 3) {
                    i3 = 86;
                } else if (i7 == 11) {
                    i3 = 89;
                } else if (i7 != 12) {
                    switch (i7) {
                        case 6:
                        case 7:
                            i3 = 88;
                            break;
                        case 8:
                        case 9:
                            i3 = 87;
                            break;
                        default:
                            i3 = 0;
                            break;
                    }
                } else {
                    i3 = 90;
                }
                w02.A(y32.M(i3));
                Bundle bundle = Bundle.EMPTY;
                arrayList.add(new rw5(iconCompatA2, charSequence, (jc5Var.a().s() || i7 != 1) ? PendingIntent.getService(mediaSessionService2, i3, y32.v(mediaSessionService2, i3, bundle, str3, cls2), 201326592) : PendingIntent.getForegroundService(mediaSessionService2, i3, y32.v(mediaSessionService2, i3, bundle, str3, cls2), 201326592)));
            }
            int i11 = ib1Var.g.getInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
            if (i11 < 0 || i11 >= 3) {
                if (bm3Var.b(0) == 2) {
                    iArr2[0] = i9;
                } else if (bm3Var.b(0) == 1) {
                    iArr2[1] = i9;
                } else {
                    if (bm3Var.b(0) == 3) {
                        iArr2[2] = i9;
                    }
                    z2 = z3;
                }
                z2 = z3;
            } else {
                iArrCopyOf[i11] = i9;
                z2 = true;
            }
            i6 = i9 + 1;
            jd7VarF = jd7Var;
            iArr = iArr2;
            tc5Var3 = tc5Var2;
            nh6VarA = nh6Var;
            sw5Var3 = sw5Var2;
            z44Var2 = z44Var;
        }
        nh6 nh6Var2 = nh6VarA;
        sw5 sw5Var4 = sw5Var3;
        z44 z44Var3 = z44Var2;
        tc5 tc5Var4 = tc5Var3;
        int[] iArr3 = iArr;
        if (!z2) {
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 3; i12 < i14; i14 = 3) {
                int i15 = iArr3[i12];
                if (i15 != -1) {
                    iArrCopyOf[i13] = i15;
                    i13++;
                }
                i12++;
            }
        }
        int i16 = 0;
        while (true) {
            if (i16 < 3) {
                if (iArrCopyOf[i16] == -1) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                } else {
                    i16++;
                }
            }
        }
        z44Var3.h0 = iArrCopyOf;
        if (nh6Var2.Q0(18)) {
            wc5 wc5VarI0 = nh6Var2.I0();
            sw5Var = sw5Var4;
            sw5Var.e = sw5.c(wc5VarI0.a);
            sw5Var.f = sw5.c(wc5VarI0.b);
            tc5Var = tc5Var4;
            kc0 kc0Var = tc5Var.m;
            yw1Var = this;
            if (yw1Var.h == null || !kc0Var.equals(yw1Var.g)) {
                yw1Var.g = kc0Var;
                yw1Var.h = new yq3((Object) new jd1((Object) kc0Var, ((Integer) i.get()).intValue(), (byte) 10), (byte) 8);
            }
            tk4 tk4VarA = yw1Var.h.A(wc5VarI0);
            if (tk4VarA != null) {
                xi xiVar = yw1Var.e;
                if (xiVar != null) {
                    xiVar.Y = true;
                }
                if (tk4VarA.isDone()) {
                    try {
                        sw5Var.e((Bitmap) w22.u(tk4VarA));
                    } catch (CancellationException | ExecutionException e) {
                        r55.p0("NotificationProvider", "Failed to load bitmap: " + e.getMessage());
                    }
                } else {
                    xi xiVar2 = new xi((Object) sw5Var, (Object) vk2Var, (byte) 2);
                    yw1Var.e = xiVar2;
                    Handler handler = tc5Var.l;
                    Objects.requireNonNull(handler);
                    tk4VarA.a(new m23(tk4VarA, xiVar2, (byte) 0), new u00(handler, (byte) 1));
                }
            }
        } else {
            yw1Var = this;
            tc5Var = tc5Var4;
            sw5Var = sw5Var4;
        }
        long jCurrentTimeMillis = (!nh6Var2.h0() || nh6Var2.m() || nh6Var2.R0() || nh6Var2.d().a != 1.0f) ? -9223372036854775807L : System.currentTimeMillis() - nh6Var2.Y();
        boolean z4 = jCurrentTimeMillis != -9223372036854775807L;
        if (!z4) {
            jCurrentTimeMillis = 0;
        }
        Notification notification = sw5Var.u;
        notification.when = jCurrentTimeMillis;
        sw5Var.i = z4;
        sw5Var.j = z4;
        if (Build.VERSION.SDK_INT >= 31) {
            sw5Var.t = (byte) 1;
        }
        sw5Var.g = tc5Var.u;
        du1Var.getClass();
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", true);
        MediaSessionService mediaSessionService3 = du1Var.a;
        Class<?> cls3 = mediaSessionService3.getClass();
        w02.A(y32.M(86));
        Bundle bundle3 = Bundle.EMPTY;
        notification.deleteIntent = PendingIntent.getService(mediaSessionService3, 86, y32.v(mediaSessionService3, 86, bundle2, str3, cls3), 201326592);
        sw5Var.d(8, true);
        notification.icon = yw1Var.f;
        sw5Var.f(z44Var3);
        sw5Var.r = 1;
        sw5Var.d(2, false);
        sw5Var.o = "media3_group_key";
        return new cj4(sw5Var.b());
    }
}
