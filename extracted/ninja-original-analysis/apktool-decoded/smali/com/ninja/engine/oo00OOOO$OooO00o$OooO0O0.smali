.class public final Lcom/ninja/engine/oo00OOOO$OooO00o$OooO0O0;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OOOO$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00o<",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Lcom/ninja/engine/xb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/xb<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Landroidx/lifecycle/LiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/LiveData<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/LiveData<",
            "TT;>;",
            "Lcom/ninja/engine/xb<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO0O0;->OooOo00:Landroidx/lifecycle/LiveData;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO0O0;->OooOo0:Lcom/ninja/engine/xb;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final OooO0OO()V
    .locals 6

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0o0()Lcom/ninja/engine/n0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/ninja/engine/n0;->o0000o0O()Lcom/ninja/engine/n0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v3, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO0O0$OooO00o;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO0O0;->OooOo00:Landroidx/lifecycle/LiveData;

    .line 14
    .line 15
    iget-object v4, p0, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO0O0;->OooOo0:Lcom/ninja/engine/xb;

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    invoke-direct {v3, v2, v4, v5}, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO0O0$OooO00o;-><init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;Lcom/ninja/engine/oOo00OOO;)V

    .line 19
    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/o0OoO0Oo;->OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/oooO;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public bridge synthetic OooOO0O()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO0O0;->OooO0OO()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 5
    .line 6
    return-object v0
.end method
