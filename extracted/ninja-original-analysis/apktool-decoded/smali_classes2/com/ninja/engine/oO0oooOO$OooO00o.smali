.class public final Lcom/ninja/engine/oO0oooOO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOo00OOO;
.implements Lcom/ninja/engine/oO0o0O;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0oooOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oOo00OOO<",
        "TT;>;",
        "Lcom/ninja/engine/oO0o0O;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oOo00OOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00OOO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooOo0:Lcom/ninja/engine/oO0o0O;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/oO0ooOO0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oO0ooOO0;Lcom/ninja/engine/oO0o0O;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0ooOO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oO0o0O;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;",
            "Lcom/ninja/engine/oO0ooOO0;",
            "Lcom/ninja/engine/oO0o0O;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo00:Lcom/ninja/engine/oO0ooOO0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo0:Lcom/ninja/engine/oO0o0O;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/oO0OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOo00()Lcom/ninja/engine/oO0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo0:Lcom/ninja/engine/oO0o0O;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oO0o0O;->OooOo00()Lcom/ninja/engine/oO0o0O;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public OooOo0O(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/ninja/engine/oO0oooOO;->OooO0OO(Lcom/ninja/engine/oO0oooOO;Lcom/ninja/engine/oO0oooOO$OooO00o;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Oooo0OO()Ljava/lang/StackTraceElement;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo0:Lcom/ninja/engine/oO0o0O;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oO0o0O;->Oooo0OO()Ljava/lang/StackTraceElement;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
