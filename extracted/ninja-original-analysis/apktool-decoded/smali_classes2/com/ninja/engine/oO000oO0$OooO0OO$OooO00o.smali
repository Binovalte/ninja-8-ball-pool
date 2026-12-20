.class public final Lcom/ninja/engine/oO000oO0$OooO0OO$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO000oO0$OooO0OO;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Ljava/lang/Throwable;",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Lcom/ninja/engine/oo000oo0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo000oo0<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/oO00OO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00OO;Lcom/ninja/engine/oo000oo0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO00OO;",
            "Lcom/ninja/engine/oo000oo0<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO00o;->OooOo00:Lcom/ninja/engine/oO00OO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO00o;->OooOo0:Lcom/ninja/engine/oo000oo0;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final OooO0OO(Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO00o;->OooOo00:Lcom/ninja/engine/oO00OO;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/ninja/engine/oooO;->OooO0o0()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO00o;->OooOo00:Lcom/ninja/engine/oO00OO;

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/OooOOOo;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO00o;->OooOo0:Lcom/ninja/engine/oo000oo0;

    .line 14
    .line 15
    invoke-direct {v0, v1}, Lcom/ninja/engine/OooOOOo;-><init>(Lcom/ninja/engine/oo000oo0;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0}, Lcom/ninja/engine/oooO;->OooO0Oo(Ljava/util/concurrent/CancellationException;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO00o;->OooO0OO(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 7
    .line 8
    return-object p1
.end method
