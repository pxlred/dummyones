package defpackage;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v83 extends c64 implements f13 {
    public final /* synthetic */ byte Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v83(Object obj, byte b) {
        super(0);
        this.Y = b;
        this.Z = obj;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                return (List) obj;
            default:
                try {
                    return (List) ((f13) obj).a();
                } catch (SSLPeerUnverifiedException unused) {
                    return ge2.X;
                }
        }
    }
}
