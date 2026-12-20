.class public final Lcom/ninja/engine/oOOO0OOo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oO;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oO<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oo000oO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooOo0:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "TT;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOOO0OOo;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oOOO0OOo;->OooOo00:Lcom/ninja/engine/oo0OO00;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/oOOO0OOo;->OooOo0:Lcom/ninja/engine/oo0OO0oo;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/gl$OooO0oo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/gl$OooO0oo;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/ninja/engine/Ia;->OooO00o:Lcom/ninja/engine/dx;

    .line 7
    .line 8
    iput-object v1, v0, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/oOOO0OOo;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 11
    .line 12
    new-instance v2, Lcom/ninja/engine/oOOO0OOo$OooO00o;

    .line 13
    .line 14
    invoke-direct {v2, p0, v0, p1}, Lcom/ninja/engine/oOOO0OOo$OooO00o;-><init>(Lcom/ninja/engine/oOOO0OOo;Lcom/ninja/engine/gl$OooO0oo;Lcom/ninja/engine/oo000oo0;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v1, v2, p2}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-ne p1, p2, :cond_0

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 29
    .line 30
    return-object p1
.end method
