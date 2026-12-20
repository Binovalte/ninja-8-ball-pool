.class public final Landroidx/lifecycle/OooOo0O$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooOo0O$OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/OooOo0O$OooO00o$OooO00o$OooO00o;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Landroidx/lifecycle/OooOo0O$OooO00o$OooO00o;-><init>()V

    return-void
.end method


# virtual methods
.method public final OooO00o(Lcom/ninja/engine/GG;)Landroidx/lifecycle/OooOo0O$OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/GG;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Landroidx/lifecycle/OooO0oO;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, Landroidx/lifecycle/OooO0oO;

    .line 11
    .line 12
    invoke-interface {p1}, Landroidx/lifecycle/OooO0oO;->OooOOO0()Landroidx/lifecycle/OooOo0O$OooO0O0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object p1, Landroidx/lifecycle/OooOo0O$OooO0OO;->OooO0O0:Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;->OooO00o()Landroidx/lifecycle/OooOo0O$OooO0OO;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    return-object p1
.end method

.method public final OooO0O0(Landroid/app/Application;)Landroidx/lifecycle/OooOo0O$OooO00o;
    .locals 1
    .param p1    # Landroid/app/Application;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "application"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Landroidx/lifecycle/OooOo0O$OooO00o;->OooO0o()Landroidx/lifecycle/OooOo0O$OooO00o;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Landroidx/lifecycle/OooOo0O$OooO00o;

    invoke-direct {v0, p1}, Landroidx/lifecycle/OooOo0O$OooO00o;-><init>(Landroid/app/Application;)V

    invoke-static {v0}, Landroidx/lifecycle/OooOo0O$OooO00o;->OooO0oO(Landroidx/lifecycle/OooOo0O$OooO00o;)V

    :cond_0
    invoke-static {}, Landroidx/lifecycle/OooOo0O$OooO00o;->OooO0o()Landroidx/lifecycle/OooOo0O$OooO00o;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    return-object p1
.end method
