.class public Lcom/ninja/engine/vz;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/vz$OooO0OO;,
        Lcom/ninja/engine/vz$OooO0O0;,
        Lcom/ninja/engine/vz$OooO00o;
    }
.end annotation


# static fields
.field public static OooO00o:Lcom/ninja/engine/vz$OooO0OO;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o()V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-object v0, Lcom/ninja/engine/vz;->OooO00o:Lcom/ninja/engine/vz$OooO0OO;

    .line 3
    .line 4
    return-void
.end method

.method public static OooO0O0(Lcom/ninja/engine/vz$OooO0OO;)V
    .locals 0
    .param p0    # Lcom/ninja/engine/vz$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    sput-object p0, Lcom/ninja/engine/vz;->OooO00o:Lcom/ninja/engine/vz$OooO0OO;

    .line 2
    .line 3
    return-void
.end method

.method public static OooO0OO(Landroid/service/quicksettings/TileService;Lcom/ninja/engine/Of;)V
    .locals 2
    .param p0    # Landroid/service/quicksettings/TileService;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/Of;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    sget-object v0, Lcom/ninja/engine/vz;->OooO00o:Lcom/ninja/engine/vz$OooO0OO;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/Of;->OooO0o()Landroid/app/PendingIntent;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {v0, p0}, Lcom/ninja/engine/vz$OooO0OO;->OooO0O0(Landroid/app/PendingIntent;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/Of;->OooO0o()Landroid/app/PendingIntent;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p0, p1}, Lcom/ninja/engine/vz$OooO0O0;->OooO00o(Landroid/service/quicksettings/TileService;Landroid/app/PendingIntent;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/16 v1, 0x18

    .line 28
    .line 29
    if-lt v0, v1, :cond_3

    .line 30
    .line 31
    sget-object v0, Lcom/ninja/engine/vz;->OooO00o:Lcom/ninja/engine/vz$OooO0OO;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/ninja/engine/Of;->OooO0Oo()Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-interface {v0, p0}, Lcom/ninja/engine/vz$OooO0OO;->OooO00o(Landroid/content/Intent;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-virtual {p1}, Lcom/ninja/engine/Of;->OooO0Oo()Landroid/content/Intent;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p0, p1}, Lcom/ninja/engine/vz$OooO00o;->OooO00o(Landroid/service/quicksettings/TileService;Landroid/content/Intent;)V

    .line 48
    .line 49
    .line 50
    :cond_3
    :goto_0
    return-void
.end method
