.class public final Landroidx/lifecycle/OooOO0o$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooOO0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooO00o:Landroidx/lifecycle/OooO0oo$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooO0O0:Landroidx/lifecycle/OooOO0O;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o0000O;Landroidx/lifecycle/OooO0oo$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0o0000O;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "initialState"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Landroidx/lifecycle/OooOOO0;->OooO0o(Ljava/lang/Object;)Landroidx/lifecycle/OooOO0O;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0O0:Landroidx/lifecycle/OooOO0O;

    .line 17
    .line 18
    iput-object p2, p0, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO00o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final OooO00o(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/OooO0oo$OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Landroidx/lifecycle/OooO0oo$OooO00o;->OooO0o()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Landroidx/lifecycle/OooOO0o;->OooOO0:Landroidx/lifecycle/OooOO0o$OooO00o;

    .line 11
    .line 12
    iget-object v2, p0, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO00o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 13
    .line 14
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/OooOO0o$OooO00o;->OooO0O0(Landroidx/lifecycle/OooO0oo$OooO0O0;Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO00o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 19
    .line 20
    iget-object v1, p0, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0O0:Landroidx/lifecycle/OooOO0O;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v1, p1, p2}, Landroidx/lifecycle/OooOO0O;->OooO0Oo(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO00o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 29
    .line 30
    return-void
.end method

.method public final OooO0O0()Landroidx/lifecycle/OooOO0O;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0O0:Landroidx/lifecycle/OooOO0O;

    return-object v0
.end method

.method public final OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO00o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-object v0
.end method

.method public final OooO0Oo(Landroidx/lifecycle/OooOO0O;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/OooOO0O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0O0:Landroidx/lifecycle/OooOO0O;

    return-void
.end method

.method public final OooO0o0(Landroidx/lifecycle/OooO0oo$OooO0O0;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO00o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-void
.end method
