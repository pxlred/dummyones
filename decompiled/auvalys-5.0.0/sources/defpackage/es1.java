package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class es1 extends IOException {
    public final int X;

    public es1(int i) {
        this.X = i;
    }

    public es1(Exception exc, int i) {
        super(exc);
        this.X = i;
    }

    public es1(String str, int i) {
        super(str);
        this.X = i;
    }

    public es1(String str, Exception exc, int i) {
        super(str, exc);
        this.X = i;
    }
}
