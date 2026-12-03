package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.compat.quirk.ZslDisablerQuirk;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j6a implements i6a {
    public final lp0 a;
    public final sw8 b;
    public final ka4 c;
    public boolean d;
    public final boolean e;
    public r77 f;
    public ul3 g;
    public final List h;

    public j6a(sp0 sp0Var) {
        lp0 lp0Var = sp0Var.b;
        this.a = lp0Var;
        this.b = new sw8(new qg8(this, (byte) 19));
        this.c = new ka4(new w57((byte) 25));
        this.e = w12.a().b(ZslDisablerQuirk.class) != null;
        this.h = r55.E(lp0Var);
    }

    @Override // defpackage.i6a
    public final void a() {
        g();
    }

    @Override // defpackage.i6a
    public final void b(hy7 hy7Var) {
        Object next;
        cd9 cd9Var = hy7Var.b;
        g();
        if (this.d) {
            cd9Var.Y = 1;
            return;
        }
        if (this.e) {
            cd9Var.Y = 1;
            return;
        }
        lp0.i.getClass();
        if (!kp0.b(this.a)) {
            if (o32.P(4, "CXCP")) {
                Log.i("CXCP", "ZslControlImpl: Private reprocessing isn't supported");
            }
            cd9Var.Y = 1;
            return;
        }
        Iterator it = this.h.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Size size = (Size) next;
                size.getClass();
                int height = size.getHeight() * size.getWidth();
                do {
                    Object next2 = it.next();
                    Size size2 = (Size) next2;
                    size2.getClass();
                    int height2 = size2.getHeight() * size2.getWidth();
                    if (height < height2) {
                        next = next2;
                        height = height2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Size size3 = (Size) next;
        if (size3 == null) {
            if (o32.P(5, "CXCP")) {
                Log.w("CXCP", "ZslControlImpl: Unable to find a supported size for ZSL");
                return;
            }
            return;
        }
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "ZslControlImpl: Selected ZSL size: " + size3);
        }
        int[] validOutputFormatsForInput = ((StreamConfigurationMap) this.b.getValue()).getValidOutputFormatsForInput(34);
        validOutputFormatsForInput.getClass();
        if (!rt.t0(256, validOutputFormatsForInput)) {
            if (o32.P(5, "CXCP")) {
                Log.w("CXCP", "ZslControlImpl: JPEG isn't valid output for ZSL format");
                return;
            }
            return;
        }
        ni5 ni5Var = new ni5(size3.getWidth(), size3.getHeight(), 34, 9);
        zm0 zm0Var = ni5Var.Y;
        zm0Var.getClass();
        r77 r77Var = new r77(ni5Var);
        ni5Var.p(new dp5(this, (byte) 13), nu3.a());
        Surface surface = r77Var.getSurface();
        if (surface == null) {
            qi0.p("Required value was null.");
            return;
        }
        ul3 ul3Var = new ul3(surface, new Size(r77Var.b(), r77Var.a()), 34);
        r55.c0(ul3Var.e).a(new yt0(r77Var, (byte) 3), s55.B());
        hy7Var.b(ul3Var, sb2.d, null, -1);
        cd9Var.e(zm0Var);
        ArrayList arrayList = hy7Var.e;
        if (!arrayList.contains(zm0Var)) {
            arrayList.add(zm0Var);
        }
        hy7Var.g = new InputConfiguration(r77Var.b(), r77Var.a(), r77Var.f());
        this.f = r77Var;
        this.g = ul3Var;
    }

    @Override // defpackage.i6a
    public final void d(boolean z) {
        if (this.d != z && z) {
            f();
        }
        this.d = z;
    }

    @Override // defpackage.i6a
    public final boolean e(oz1 oz1Var, ly7 ly7Var) {
        Size size = oz1Var.h;
        ly7Var.getClass();
        InputConfiguration inputConfiguration = ly7Var.i;
        return inputConfiguration != null && oz1Var.i == inputConfiguration.getFormat() && size.getWidth() == inputConfiguration.getWidth() && size.getHeight() == inputConfiguration.getHeight();
    }

    public final void f() {
        boolean zIsEmpty;
        ka4 ka4Var = this.c;
        while (true) {
            synchronized (ka4Var.Z) {
                zIsEmpty = ((ArrayDeque) ka4Var.Y).isEmpty();
            }
            if (zIsEmpty) {
                return;
            } else {
                ((nk3) ka4Var.R()).close();
            }
        }
    }

    public final void g() {
        ul3 ul3Var = this.g;
        if (ul3Var != null) {
            r77 r77Var = this.f;
            if (r77Var != null) {
                r55.c0(ul3Var.e).a(new yt0(r77Var, (byte) 4), s55.B());
                r77Var.g();
                this.f = null;
            }
            ul3Var.a();
            this.g = null;
        }
        f();
    }

    @Override // defpackage.i6a
    public final void c(boolean z) {
    }
}
