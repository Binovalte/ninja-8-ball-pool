.class public final Lcom/ninja/engine/YD$OooO0Oo;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/YD;->OooooOo(JLcom/ninja/engine/oo0OO00;)V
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
.field public final synthetic OooOo0:J

.field public final synthetic OooOo00:Lcom/ninja/engine/YD;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/YD<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo0O:Lcom/ninja/engine/oo0OO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/YD;JLcom/ninja/engine/oo0OO00;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/YD<",
            "-TR;>;J",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/YD$OooO0Oo;->OooOo00:Lcom/ninja/engine/YD;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/ninja/engine/YD$OooO0Oo;->OooOo0:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/ninja/engine/YD$OooO0Oo;->OooOo0O:Lcom/ninja/engine/oo0OO00;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final OooO0OO()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YD$OooO0Oo;->OooOo00:Lcom/ninja/engine/YD;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/YD;->OooO0O0()Lcom/ninja/engine/Ip;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v1, p0, Lcom/ninja/engine/YD$OooO0Oo;->OooOo0:J

    .line 8
    .line 9
    iget-object v3, p0, Lcom/ninja/engine/YD$OooO0Oo;->OooOo0O:Lcom/ninja/engine/oo0OO00;

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2, v3}, Lcom/ninja/engine/Ip;->OooooOo(JLcom/ninja/engine/oo0OO00;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic OooOO0O()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/YD$OooO0Oo;->OooO0OO()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 5
    .line 6
    return-object v0
.end method
