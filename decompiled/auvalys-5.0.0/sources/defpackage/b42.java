package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.Display;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.compat.quirk.SmallDisplaySizeQuirk;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b42 {
    public static final ww1 h = new ww1();
    public static final Size i = new Size(1920, 1080);
    public static final Size j = new Size(320, 240);
    public static final Size k = new Size(640, 480);
    public static volatile b42 l;
    public final Context a;
    public final v75 b = new v75((byte) 0);
    public final or1 c = new or1((byte) 9);
    public final Object d = new Object();
    public volatile Display[] e;
    public final DisplayManager f;
    public volatile Size g;

    public b42(Context context) {
        this.a = context;
        a42 a42Var = new a42(this);
        Object systemService = context.getSystemService("display");
        systemService.getClass();
        DisplayManager displayManager = (DisplayManager) systemService;
        displayManager.registerDisplayListener(a42Var, new Handler(Looper.getMainLooper()));
        this.f = displayManager;
    }

    public final Size a() {
        Size sizeB;
        Size sizeE = y32.E(this.a, b(false));
        if (p68.a(sizeE) < p68.a(j)) {
            if (((SmallDisplaySizeQuirk) this.c.Y) != null) {
                Map map = SmallDisplaySizeQuirk.a;
                String str = Build.MODEL;
                str.getClass();
                String upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                Object obj = map.get(upperCase);
                obj.getClass();
                sizeE = (Size) obj;
            } else {
                sizeE = null;
            }
            if (sizeE == null) {
                sizeE = k;
            }
        }
        if (sizeE.getHeight() > sizeE.getWidth()) {
            sizeE = new Size(sizeE.getHeight(), sizeE.getWidth());
        }
        Size size = i;
        if (p68.a(size) < p68.a(sizeE)) {
            sizeE = size;
        }
        v75 v75Var = this.b;
        v75Var.getClass();
        if (v75Var.a != null && (sizeB = ExtraCroppingQuirk.b(qs8.X)) != null) {
            if (sizeB.getHeight() * sizeB.getWidth() > sizeE.getHeight() * sizeE.getWidth()) {
                return sizeB;
            }
        }
        return sizeE;
    }

    public final Display b(boolean z) {
        Display[] displays;
        synchronized (this.d) {
            displays = this.e;
            if (displays == null) {
                displays = this.f.getDisplays();
                this.e = displays;
                displays.getClass();
            }
        }
        if (displays.length == 1) {
            return displays[0];
        }
        int i2 = -1;
        int i3 = -1;
        Display display = null;
        Display display2 = null;
        for (Display display3 : displays) {
            Size sizeE = y32.E(this.a, display3);
            int height = sizeE.getHeight() * sizeE.getWidth();
            if (height > i2) {
                display = display3;
                i2 = height;
            }
            if (display3.getState() != 1 && height > i3) {
                display2 = display3;
                i3 = height;
            }
        }
        if (z && display2 != null) {
            display = display2;
        }
        if (display != null) {
            return display;
        }
        String string = Arrays.toString(displays);
        string.getClass();
        k91.e("No displays found from ", string, "!");
        return null;
    }

    public final Size c() {
        synchronized (this.d) {
            if (this.g != null) {
                Size size = this.g;
                size.getClass();
                return size;
            }
            this.g = a();
            Size size2 = this.g;
            size2.getClass();
            return size2;
        }
    }
}
