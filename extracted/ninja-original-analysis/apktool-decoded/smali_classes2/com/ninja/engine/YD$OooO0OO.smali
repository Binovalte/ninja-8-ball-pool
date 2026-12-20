.class public final Lcom/ninja/engine/YD$OooO0OO;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/YD;->Oooo00O(Lcom/ninja/engine/Lp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V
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
.field public final synthetic OooOo0:Lcom/ninja/engine/YD;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/YD<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/Lp;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Lp<",
            "TP;TQ;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo0O:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TP;"
        }
    .end annotation
.end field

.field public final synthetic OooOo0o:Lcom/ninja/engine/oo0OO0oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "TQ;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Lp;Lcom/ninja/engine/YD;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Lp<",
            "-TP;+TQ;>;",
            "Lcom/ninja/engine/YD<",
            "-TR;>;TP;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TQ;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/YD$OooO0OO;->OooOo00:Lcom/ninja/engine/Lp;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/YD$OooO0OO;->OooOo0:Lcom/ninja/engine/YD;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/YD$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/YD$OooO0OO;->OooOo0o:Lcom/ninja/engine/oo0OO0oo;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final OooO0OO()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YD$OooO0OO;->OooOo00:Lcom/ninja/engine/Lp;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/YD$OooO0OO;->OooOo0:Lcom/ninja/engine/YD;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/ninja/engine/YD;->OooO0O0()Lcom/ninja/engine/Ip;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/ninja/engine/YD$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/ninja/engine/YD$OooO0OO;->OooOo0o:Lcom/ninja/engine/oo0OO0oo;

    .line 12
    .line 13
    invoke-interface {v0, v1, v2, v3}, Lcom/ninja/engine/Lp;->OooOo(Lcom/ninja/engine/Mp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public bridge synthetic OooOO0O()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/YD$OooO0OO;->OooO0OO()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 5
    .line 6
    return-object v0
.end method
