package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.auvalys.music.AuvalysApp;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bq {
    public final Context a;
    public final ck1 b;
    public final sy5 c;
    public final sw8 d;
    public final aj0 e;
    public final aj0 f;
    public final ap8 g;

    public bq(AuvalysApp auvalysApp) {
        Context applicationContext = auvalysApp.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        this.b = r55.h(bi1.I(ur8.a(), w32.a));
        ig5 ig5Var = wq3.j;
        ry5 ry5VarA = s22.x().a();
        ry5VarA.d.add(wp.b);
        sy5 sy5Var = new sy5(ry5VarA);
        this.c = sy5Var;
        this.d = new sw8(new p8(this, (byte) 1));
        aj0 aj0Var = new aj0(applicationContext, (byte) 18);
        this.e = aj0Var;
        g5a g5aVar = new g5a("id", "ID");
        SharedPreferences sharedPreferences = auvalysApp.getSharedPreferences("engine", 0);
        sharedPreferences.getClass();
        wq3 wq3Var = new wq3(sy5Var, g5aVar, new fg2(sharedPreferences), 8);
        xi xiVar = new xi(wq3Var, (ArrayList) null, 6);
        aj0 aj0Var2 = new aj0();
        aj0Var2.X = wq3Var;
        aj0Var2.Y = xiVar;
        aj0Var2.Z = w21.a;
        aj0Var2.h0 = new xi(wq3Var, (ArrayList) null, 2);
        this.f = aj0Var2;
        this.g = new ap8(aj0Var2, sy5Var, aj0Var, new p8(this, (byte) 2));
    }

    public final AuvalysDatabase a() {
        return (AuvalysDatabase) this.d.getValue();
    }
}
