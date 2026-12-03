package defpackage;

import com.auvalys.music.MainActivity;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ju1 implements bl4, ha2, dc2, gn2, li3, t38, ui1, o9 {
    public final /* synthetic */ byte X;

    public /* synthetic */ ju1(byte b) {
        this.X = b;
    }

    public static /* synthetic */ void j() {
        throw new id1();
    }

    public static /* synthetic */ void k(int i, int i2) {
        throw new IndexOutOfBoundsException("position=" + i + ((Object) ", limit=") + i2);
    }

    public static /* synthetic */ void l(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append((Object) " is shutting down");
        throw new RejectedExecutionException(sb.toString());
    }

    public static /* synthetic */ void m(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void n(String str, Object obj) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void o(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void p() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void q(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void r(String str, Object obj) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void s(String str, Object obj) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        switch (this.X) {
            case 0:
                ((ze) obj).getClass();
                break;
            case 1:
                ((ze) obj).getClass();
                break;
            case 2:
                ((ze) obj).getClass();
                break;
            case 3:
                ((ze) obj).getClass();
                break;
            case 15:
                ((lh6) obj).d(new hk2(2, new pl2(1), 1003));
                break;
            default:
                ((lh6) obj).I();
                break;
        }
    }

    @Override // defpackage.o9
    public void c(Object obj) {
        ((Boolean) obj).getClass();
        int i = MainActivity.B0;
    }

    @Override // defpackage.t38
    public boolean d() {
        return false;
    }

    @Override // defpackage.gn2
    public dn2[] f() {
        switch (this.X) {
            case 18:
                return new dn2[]{new tq2()};
            default:
                return new dn2[]{new au2()};
        }
    }

    @Override // defpackage.li3
    public boolean g(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    public Constructor i() {
        switch (this.X) {
            case 5:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(dn2.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(dn2.class).getConstructor(null);
        }
    }

    @Override // defpackage.ha2
    public void a() {
    }

    @Override // defpackage.dc2
    public float e(float f) {
        return f;
    }
}
