package defpackage;

import ai.onnxruntime.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sw5 {
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public IconCompat h;
    public boolean j;
    public z44 k;
    public byte l;
    public int m;
    public boolean n;
    public String o;
    public String p;
    public Bundle q;
    public final String s;
    public final Notification u;
    public boolean v;
    public final ArrayList w;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean i = true;
    public int r = 0;
    public byte t = 0;

    public sw5(Context context, String str) {
        Notification notification = new Notification();
        this.u = notification;
        this.a = context;
        this.s = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.w = new ArrayList();
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(String str, PendingIntent pendingIntent) {
        this.b.add(new rw5(null, str, pendingIntent));
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024d  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.content.Context, android.content.res.Resources] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Notification b() {
        String str;
        ArrayList arrayList;
        byte b;
        ArrayList arrayList2;
        IconCompat iconCompatB;
        int i;
        Bundle bundle = new Bundle();
        Context context = this.a;
        String str2 = this.s;
        Notification.Builder builder = new Notification.Builder(context, str2);
        Notification notification = this.u;
        ?? r8 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.e).setContentText(this.f).setContentInfo(null).setContentIntent(this.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(this.l, this.m, this.n);
        IconCompat iconCompat = this.h;
        builder.setLargeIcon(iconCompat == null ? null : d6.d0(iconCompat, context));
        builder.setSubText(null).setUsesChronometer(this.j).setPriority(0);
        ArrayList arrayList3 = this.b;
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            rw5 rw5Var = (rw5) obj;
            IconCompat iconCompatB2 = rw5Var.b;
            if (iconCompatB2 == null && (i = rw5Var.e) != 0) {
                iconCompatB2 = IconCompat.b(r8, "", i);
                rw5Var.b = iconCompatB2;
            }
            boolean z = rw5Var.c;
            Bundle bundle2 = rw5Var.a;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompatB2 != null ? d6.d0(iconCompatB2, r8) : r8, rw5Var.f, rw5Var.g);
            Bundle bundle3 = bundle2 != null ? new Bundle(bundle2) : new Bundle();
            bundle3.putBoolean("android.support.allowGeneratedReplies", z);
            builder2.setAllowGeneratedReplies(z);
            bundle3.putInt("android.support.action.semanticAction", 0);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                tj1.o(builder2);
            }
            if (i3 >= 29) {
                fq.q(builder2);
            }
            if (i3 >= 31) {
                eh.i(builder2);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", rw5Var.d);
            builder2.addExtras(bundle3);
            builder.addAction(builder2.build());
            r8 = 0;
        }
        Bundle bundle4 = this.q;
        if (bundle4 != null) {
            bundle.putAll(bundle4);
        }
        builder.setShowWhen(this.i);
        builder.setLocalOnly(false);
        builder.setGroup(this.o);
        builder.setSortKey(null);
        builder.setGroupSummary(false);
        builder.setCategory(this.p);
        builder.setColor(0);
        builder.setVisibility(this.r);
        builder.setPublicVersion(null);
        builder.setSound(notification.sound, notification.audioAttributes);
        int i4 = Build.VERSION.SDK_INT;
        ArrayList arrayList4 = this.w;
        ArrayList arrayList5 = this.c;
        if (i4 < 28) {
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            Iterator it = arrayList5.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                df5.b();
                return null;
            }
            qt qtVar = new qt(arrayList4.size() + arrayList6.size());
            qtVar.addAll(arrayList6);
            qtVar.addAll(arrayList4);
            arrayList4 = new ArrayList(qtVar);
        }
        if (!arrayList4.isEmpty()) {
            int size2 = arrayList4.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList4.get(i5);
                i5++;
                builder.addPerson((String) obj2);
            }
        }
        ArrayList arrayList7 = this.d;
        if (arrayList7.size() > 0) {
            Bundle bundle5 = this.q;
            if (bundle5 == null) {
                bundle5 = new Bundle();
                this.q = bundle5;
            }
            Bundle bundle6 = bundle5.getBundle("android.car.EXTENSIONS");
            if (bundle6 == null) {
                bundle6 = new Bundle();
            }
            Bundle bundle7 = new Bundle(bundle6);
            Bundle bundle8 = new Bundle();
            int i6 = 0;
            while (i6 < arrayList7.size()) {
                String string = Integer.toString(i6);
                rw5 rw5Var2 = (rw5) arrayList7.get(i6);
                ArrayList arrayList8 = arrayList7;
                Bundle bundle9 = new Bundle();
                String str3 = str2;
                IconCompat iconCompat2 = rw5Var2.b;
                if (iconCompat2 == null) {
                    int i7 = rw5Var2.e;
                    arrayList2 = arrayList5;
                    if (i7 != 0) {
                        iconCompatB = IconCompat.b(null, "", i7);
                        rw5Var2.b = iconCompatB;
                    }
                    Bundle bundle10 = rw5Var2.a;
                    int i8 = i6;
                    bundle9.putInt("icon", iconCompatB == null ? iconCompatB.c() : 0);
                    bundle9.putCharSequence("title", rw5Var2.f);
                    bundle9.putParcelable("actionIntent", rw5Var2.g);
                    Bundle bundle11 = bundle10 == null ? new Bundle(bundle10) : new Bundle();
                    bundle11.putBoolean("android.support.allowGeneratedReplies", rw5Var2.c);
                    bundle9.putBundle("extras", bundle11);
                    bundle9.putParcelableArray("remoteInputs", null);
                    bundle9.putBoolean("showsUserInterface", rw5Var2.d);
                    bundle9.putInt("semanticAction", 0);
                    bundle8.putBundle(string, bundle9);
                    i6 = i8 + 1;
                    arrayList7 = arrayList8;
                    str2 = str3;
                    arrayList5 = arrayList2;
                } else {
                    arrayList2 = arrayList5;
                }
                iconCompatB = iconCompat2;
                Bundle bundle102 = rw5Var2.a;
                int i82 = i6;
                bundle9.putInt("icon", iconCompatB == null ? iconCompatB.c() : 0);
                bundle9.putCharSequence("title", rw5Var2.f);
                bundle9.putParcelable("actionIntent", rw5Var2.g);
                if (bundle102 == null) {
                }
                bundle11.putBoolean("android.support.allowGeneratedReplies", rw5Var2.c);
                bundle9.putBundle("extras", bundle11);
                bundle9.putParcelableArray("remoteInputs", null);
                bundle9.putBoolean("showsUserInterface", rw5Var2.d);
                bundle9.putInt("semanticAction", 0);
                bundle8.putBundle(string, bundle9);
                i6 = i82 + 1;
                arrayList7 = arrayList8;
                str2 = str3;
                arrayList5 = arrayList2;
            }
            str = str2;
            arrayList = arrayList5;
            bundle6.putBundle("invisible_actions", bundle8);
            bundle7.putBundle("invisible_actions", bundle8);
            Bundle bundle12 = this.q;
            if (bundle12 == null) {
                bundle12 = new Bundle();
                this.q = bundle12;
            }
            bundle12.putBundle("android.car.EXTENSIONS", bundle6);
            bundle.putBundle("android.car.EXTENSIONS", bundle7);
        } else {
            str = str2;
            arrayList = arrayList5;
        }
        builder.setExtras(this.q);
        builder.setRemoteInputHistory(null);
        builder.setBadgeIconType(0);
        builder.setSettingsText(null);
        builder.setShortcutId(null);
        builder.setTimeoutAfter(0L);
        builder.setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(str)) {
            builder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                df5.b();
                return null;
            }
        }
        if (i9 >= 29) {
            fq.o(builder);
            fq.p(builder);
        }
        if (i9 >= 31 && (b = this.t) != 0) {
            eh.j(builder, b);
        }
        if (i9 >= 36) {
            m4.f(builder);
        }
        if (this.v) {
            builder.setVibrate(null);
            builder.setSound(null);
            int i10 = notification.defaults & (-4);
            notification.defaults = i10;
            builder.setDefaults(i10);
            if (TextUtils.isEmpty(this.o)) {
                builder.setGroup("silent");
            }
            builder.setGroupAlertBehavior(1);
        }
        z44 z44Var = this.k;
        if (z44Var != null) {
            Notification.MediaStyle mediaStyle = new Notification.MediaStyle();
            jc5 jc5Var = (jc5) z44Var.Z;
            Notification.MediaStyle mediaSession = mediaStyle.setMediaSession(((sd5) jc5Var.a.h.m.Y).c.Y);
            int[] iArr = (int[]) z44Var.h0;
            if (iArr != null) {
                mediaSession.setShowActionsInCompactView(iArr);
            }
            builder.setStyle(mediaSession);
            Bundle bundle13 = new Bundle();
            bundle13.putBundle("androidx.media3.session", jc5Var.a.j.b());
            builder.addExtras(bundle13);
        }
        Notification notificationBuild = builder.build();
        if (z44Var != null) {
            this.k.getClass();
        }
        if (z44Var != null) {
            Bundle bundle14 = notificationBuild.extras;
        }
        return notificationBuild;
    }

    public final void d(int i, boolean z) {
        Notification notification = this.u;
        int i2 = notification.flags;
        if (z) {
            notification.flags = i | i2;
        } else {
            notification.flags = (~i) & i2;
        }
    }

    public final void e(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * dMin), (int) Math.ceil(bitmap.getHeight() * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.b = bitmap;
            iconCompat = iconCompat2;
        }
        this.h = iconCompat;
    }

    public final void f(z44 z44Var) {
        if (this.k != z44Var) {
            this.k = z44Var;
            if (((sw5) z44Var.Y) != this) {
                z44Var.Y = this;
                f(z44Var);
            }
        }
    }
}
