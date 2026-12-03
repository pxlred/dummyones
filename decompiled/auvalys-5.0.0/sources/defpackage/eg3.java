package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eg3 extends uy8 {
    public final /* synthetic */ fg3 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg3(String str, fg3 fg3Var, int i, long j) {
        super(str, true);
        this.e = fg3Var;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.uy8
    public final long a() throws IOException {
        fg3 fg3Var = this.e;
        try {
            fg3Var.B0.B(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            fg3Var.d(2, 2, e);
            return -1L;
        }
    }
}
