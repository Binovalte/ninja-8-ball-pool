.class public final Lcom/ninja/engine/JA$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/JA;->OooO00o(Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "TX;",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Lcom/ninja/engine/gl$OooO00o;

.field public final synthetic OooOo00:Lcom/ninja/engine/S5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/S5<",
            "TX;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/S5;Lcom/ninja/engine/gl$OooO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/S5<",
            "TX;>;",
            "Lcom/ninja/engine/gl$OooO00o;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JA$OooO00o;->OooOo00:Lcom/ninja/engine/S5;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/JA$OooO00o;->OooOo0:Lcom/ninja/engine/gl$OooO00o;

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
            "(TX;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JA$OooO00o;->OooOo00:Lcom/ninja/engine/S5;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/LiveData;->OooO0o()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/JA$OooO00o;->OooOo0:Lcom/ninja/engine/gl$OooO00o;

    .line 8
    .line 9
    iget-boolean v1, v1, Lcom/ninja/engine/gl$OooO00o;->OooOOoo:Z

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    :cond_0
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-static {v0, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/JA$OooO00o;->OooOo0:Lcom/ninja/engine/gl$OooO00o;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    iput-boolean v1, v0, Lcom/ninja/engine/gl$OooO00o;->OooOOoo:Z

    .line 29
    .line 30
    iget-object v0, p0, Lcom/ninja/engine/JA$OooO00o;->OooOo00:Lcom/ninja/engine/S5;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Lcom/ninja/engine/c8;->OooOOo(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JA$OooO00o;->OooO0OO(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 5
    .line 6
    return-object p1
.end method
