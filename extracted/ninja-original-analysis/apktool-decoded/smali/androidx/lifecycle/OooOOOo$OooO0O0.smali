.class public final Landroidx/lifecycle/OooOOOo$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooOOOo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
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
    invoke-direct {p0}, Landroidx/lifecycle/OooOOOo$OooO0O0;-><init>()V

    return-void
.end method

.method public static synthetic OooO0O0()V
    .locals 0
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public final OooO00o()Lcom/ninja/engine/O0O000O;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    invoke-static {}, Landroidx/lifecycle/OooOOOo;->OooO0Oo()Landroidx/lifecycle/OooOOOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final OooO0OO(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Landroidx/lifecycle/OooOOOo;->OooO0Oo()Landroidx/lifecycle/OooOOOo;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/lifecycle/OooOOOo;->OooOO0(Landroid/content/Context;)V

    return-void
.end method
