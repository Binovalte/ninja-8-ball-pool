.class public Lcom/ninja/engine/fu$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0oOo0$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/fu;->OooOO0(Lcom/ninja/engine/G6$OooO00o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oO0oOo0$OooO00o<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/G6$OooO00o;

.field public final synthetic OooOo00:Lcom/ninja/engine/fu;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/fu;Lcom/ninja/engine/G6$OooO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/fu$OooO00o;->OooOo00:Lcom/ninja/engine/fu;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/fu$OooO00o;->OooOOoo:Lcom/ninja/engine/G6$OooO00o;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0OO(Ljava/lang/Exception;)V
    .locals 2
    .param p1    # Ljava/lang/Exception;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/fu$OooO00o;->OooOo00:Lcom/ninja/engine/fu;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/fu$OooO00o;->OooOOoo:Lcom/ninja/engine/G6$OooO00o;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/fu;->OooO0oO(Lcom/ninja/engine/G6$OooO00o;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/fu$OooO00o;->OooOo00:Lcom/ninja/engine/fu;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/fu$OooO00o;->OooOOoo:Lcom/ninja/engine/G6$OooO00o;

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Lcom/ninja/engine/fu;->OooO(Lcom/ninja/engine/G6$OooO00o;Ljava/lang/Exception;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public OooO0o0(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/fu$OooO00o;->OooOo00:Lcom/ninja/engine/fu;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/fu$OooO00o;->OooOOoo:Lcom/ninja/engine/G6$OooO00o;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/fu;->OooO0oO(Lcom/ninja/engine/G6$OooO00o;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/fu$OooO00o;->OooOo00:Lcom/ninja/engine/fu;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/fu$OooO00o;->OooOOoo:Lcom/ninja/engine/G6$OooO00o;

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Lcom/ninja/engine/fu;->OooO0oo(Lcom/ninja/engine/G6$OooO00o;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
