.class public final Lcom/ninja/engine/oO0Ooo0$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO0Ooo0;->OooO00o(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO;Z)Lcom/ninja/engine/oO0OoO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/oO0OoO;",
        "Lcom/ninja/engine/oO0OoO$OooO0O0;",
        "Lcom/ninja/engine/oO0OoO;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo00:Lcom/ninja/engine/oO0Ooo0$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0Ooo0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oO0Ooo0$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oO0Ooo0$OooO00o;->OooOo00:Lcom/ninja/engine/oO0Ooo0$OooO00o;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/oO0OoO;
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oO0OOo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p2, Lcom/ninja/engine/oO0OOo;

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/ninja/engine/oO0OOo;->oo000o()Lcom/ninja/engine/oO0OOo;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-interface {p1, p2}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-interface {p1, p2}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oO0Ooo0$OooO00o;->OooO0OO(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/oO0OoO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
