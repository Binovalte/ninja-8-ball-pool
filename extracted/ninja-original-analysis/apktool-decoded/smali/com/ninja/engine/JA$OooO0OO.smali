.class public final Lcom/ninja/engine/JA$OooO0OO;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/JA;->OooO0OO(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oo0OOo0;)Landroidx/lifecycle/LiveData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Lcom/ninja/engine/oo0OOo0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OOo0<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/S5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/S5<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/S5;Lcom/ninja/engine/oo0OOo0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/S5<",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oo0OOo0<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JA$OooO0OO;->OooOo00:Lcom/ninja/engine/S5;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/JA$OooO0OO;->OooOo0:Lcom/ninja/engine/oo0OOo0;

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
.method public final OooO0OO(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JA$OooO0OO;->OooOo00:Lcom/ninja/engine/S5;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/JA$OooO0OO;->OooOo0:Lcom/ninja/engine/oo0OOo0;

    .line 4
    .line 5
    invoke-interface {v1, p1}, Lcom/ninja/engine/oo0OOo0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/ninja/engine/c8;->OooOOo(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JA$OooO0OO;->OooO0OO(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 5
    .line 6
    return-object p1
.end method
