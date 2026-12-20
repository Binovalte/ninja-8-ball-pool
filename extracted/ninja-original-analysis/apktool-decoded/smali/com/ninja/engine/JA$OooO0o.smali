.class public final Lcom/ninja/engine/JA$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/xb;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/JA;->OooO0o0(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oo0OOo0;)Landroidx/lifecycle/LiveData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/xb<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public OooO00o:Landroidx/lifecycle/LiveData;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/LiveData<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooO0O0:Lcom/ninja/engine/oo0OOo0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OOo0<",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic OooO0OO:Lcom/ninja/engine/S5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/S5<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OOo0;Lcom/ninja/engine/S5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OOo0<",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/lang/Object;",
            ">;>;",
            "Lcom/ninja/engine/S5<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JA$OooO0o;->OooO0O0:Lcom/ninja/engine/oo0OOo0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/JA$OooO0o;->OooO0OO:Lcom/ninja/engine/S5;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final OooO00o()Landroidx/lifecycle/LiveData;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JA$OooO0o;->OooO00o:Landroidx/lifecycle/LiveData;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JA$OooO0o;->OooO0O0:Lcom/ninja/engine/oo0OOo0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oo0OOo0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/lifecycle/LiveData;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/JA$OooO0o;->OooO00o:Landroidx/lifecycle/LiveData;

    .line 10
    .line 11
    if-ne v0, p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/ninja/engine/JA$OooO0o;->OooO0OO:Lcom/ninja/engine/S5;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/ninja/engine/S5;->OooOo00(Landroidx/lifecycle/LiveData;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iput-object p1, p0, Lcom/ninja/engine/JA$OooO0o;->OooO00o:Landroidx/lifecycle/LiveData;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lcom/ninja/engine/JA$OooO0o;->OooO0OO:Lcom/ninja/engine/S5;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Lcom/ninja/engine/JA$OooO0o$OooO00o;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/ninja/engine/JA$OooO0o;->OooO0OO:Lcom/ninja/engine/S5;

    .line 36
    .line 37
    invoke-direct {v1, v2}, Lcom/ninja/engine/JA$OooO0o$OooO00o;-><init>(Lcom/ninja/engine/S5;)V

    .line 38
    .line 39
    .line 40
    new-instance v2, Lcom/ninja/engine/JA$OooO0Oo;

    .line 41
    .line 42
    invoke-direct {v2, v1}, Lcom/ninja/engine/JA$OooO0Oo;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p1, v2}, Lcom/ninja/engine/S5;->OooOOoo(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method public final OooO0OO(Landroidx/lifecycle/LiveData;)V
    .locals 0
    .param p1    # Landroidx/lifecycle/LiveData;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JA$OooO0o;->OooO00o:Landroidx/lifecycle/LiveData;

    .line 2
    .line 3
    return-void
.end method
