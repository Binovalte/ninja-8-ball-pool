.class public final Lcom/ninja/engine/ooO0Oo00$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ooO0Oo00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# instance fields
.field public OooO00o:Z

.field public OooO0O0:Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0OO:Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/ooO0Oo00;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0OO;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/ooO0Oo00$OooO0OO;->OooO00o()Lcom/ninja/engine/ooO0Oo00;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/ooO0Oo00;->OooO0o0()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput-boolean v0, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO00o:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final OooO00o()Lcom/ninja/engine/ooO0Oo00;
    .locals 4
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO0Oo00;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO00o:Z

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO0O0:Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;->OooO00o()Lcom/ninja/engine/ooO0Oo00$OooO0O0;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    :cond_0
    sget-object v2, Lcom/ninja/engine/ooO0Oo00$OooO0O0;->OooO0oO:Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO0O0;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO0O0;->OooO00o()Lcom/ninja/engine/ooO0Oo00$OooO0O0;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    :cond_1
    iget-object v3, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO0OO:Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;

    .line 22
    .line 23
    if-eqz v3, :cond_2

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;->OooO00o()Lcom/ninja/engine/ooO0Oo00$OooO0Oo;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-nez v3, :cond_3

    .line 30
    .line 31
    :cond_2
    sget-object v3, Lcom/ninja/engine/ooO0Oo00$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO0O0;

    .line 32
    .line 33
    invoke-virtual {v3}, Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO0O0;->OooO00o()Lcom/ninja/engine/ooO0Oo00$OooO0Oo;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    :cond_3
    invoke-direct {v0, v1, v2, v3}, Lcom/ninja/engine/ooO0Oo00;-><init>(ZLcom/ninja/engine/ooO0Oo00$OooO0O0;Lcom/ninja/engine/ooO0Oo00$OooO0Oo;)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public final OooO0O0(Lcom/ninja/engine/oo0OO00;)V
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "builderAction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO0OO()Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final OooO0OO()Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO0O0:Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO0O0:Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO0O0:Lcom/ninja/engine/ooO0Oo00$OooO0O0$OooO00o;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final OooO0Oo()Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO0OO:Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO0OO:Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO0OO:Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final OooO0o(Lcom/ninja/engine/oo0OO00;)V
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "builderAction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO0Oo()Lcom/ninja/engine/ooO0Oo00$OooO0Oo$OooO00o;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final OooO0o0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO00o:Z

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0oO(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ooO0Oo00$OooO00o;->OooO00o:Z

    .line 2
    .line 3
    return-void
.end method
