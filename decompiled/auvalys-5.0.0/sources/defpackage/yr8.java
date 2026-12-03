package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class yr8 {
    public static hl3 a;

    public static final long a(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final float b(long j) {
        if (Float.intBitsToFloat((int) (j >> 32)) == 0.0f && Float.intBitsToFloat((int) (j & 4294967295L)) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(Float.intBitsToFloat(r0), Float.intBitsToFloat((int) (j & 4294967295L))))) * 180.0f) / 3.1415927f;
    }

    public static final long c(jn6 jn6Var, boolean z) {
        List list = jn6Var.a;
        int size = list.size();
        long jF = 0;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            rn6 rn6Var = (rn6) list.get(i2);
            if (rn6Var.d && rn6Var.h) {
                jF = dy5.f(jF, z ? rn6Var.c : rn6Var.g);
                i++;
            }
        }
        if (i == 0) {
            return 9205357640488583168L;
        }
        return dy5.b(jF, i);
    }

    public static final float d(jn6 jn6Var, boolean z) {
        long jC = c(jn6Var, z);
        float fD = 0.0f;
        if (dy5.c(jC, 9205357640488583168L)) {
            return 0.0f;
        }
        List list = jn6Var.a;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            rn6 rn6Var = (rn6) list.get(i2);
            if (rn6Var.d && rn6Var.h) {
                i++;
                fD = dy5.d(dy5.e(z ? rn6Var.c : rn6Var.g, jC)) + fD;
            }
        }
        return fD / i;
    }

    public static final hl3 e() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(3.0f, 10.0f);
        w86Var.n(4.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(3.0f);
        w86Var.i(3.29f, 3.29f);
        w86Var.e(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        w86Var.h(12.0f, 6.41f);
        w86Var.e(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        w86Var.h(7.0f, 9.0f);
        w86Var.h(4.0f, 9.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.c();
        w86Var.j(16.5f, 12.0f);
        w86Var.e(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        w86Var.n(8.05f);
        w86Var.e(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        w86Var.c();
        w86Var.j(14.0f, 4.45f);
        w86Var.n(0.2f);
        w86Var.e(0.0f, 0.38f, 0.25f, 0.71f, 0.6f, 0.85f);
        w86Var.d(17.18f, 6.53f, 19.0f, 9.06f, 19.0f, 12.0f);
        w86Var.l(-1.82f, 5.47f, -4.4f, 6.5f);
        w86Var.e(-0.36f, 0.14f, -0.6f, 0.47f, -0.6f, 0.85f);
        w86Var.n(0.2f);
        w86Var.e(0.0f, 0.63f, 0.63f, 1.07f, 1.21f, 0.85f);
        w86Var.d(18.6f, 19.11f, 21.0f, 15.84f, 21.0f, 12.0f);
        w86Var.l(-2.4f, -7.11f, -5.79f, -8.4f);
        w86Var.e(-0.58f, -0.23f, -1.21f, 0.22f, -1.21f, 0.85f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static vr8 f(vr8 vr8Var) {
        return ((vr8Var instanceof xr8) || (vr8Var instanceof wr8)) ? vr8Var : vr8Var instanceof Serializable ? new wr8(vr8Var) : new xr8(vr8Var);
    }

    public static final String g(int i, int i2, Object[] objArr, lf1 lf1Var) throws Resources.NotFoundException {
        String quantityString = ((Context) ((b33) lf1Var).k(ch.b)).getResources().getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
        quantityString.getClass();
        return quantityString;
    }

    public static final String h(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i = reader.read(cArr);
        while (i >= 0) {
            stringWriter.write(cArr, 0, i);
            i = reader.read(cArr);
        }
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    public static void i(PendingIntent pendingIntent) {
        int i = Build.VERSION.SDK_INT;
        if (i < 34) {
            pendingIntent.send();
            return;
        }
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            if (i >= 36) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(4);
            } else {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            }
            pendingIntent.send(activityOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e);
        }
    }
}
