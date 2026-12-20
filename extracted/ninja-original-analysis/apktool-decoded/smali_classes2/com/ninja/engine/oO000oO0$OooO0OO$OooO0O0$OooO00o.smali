.class public final Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oo0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oo0;"
    }
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oO0OoO;

.field public final synthetic OooOo0:Lcom/ninja/engine/Vk;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Vk<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Ljava/lang/Object;

.field public final synthetic OooOo0O:Lcom/ninja/engine/oo000oo0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo000oo0<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo0o:Lcom/ninja/engine/oo0OOO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OOO00<",
            "TT1;TT2;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oo0OOO00;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/Vk<",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oo000oo0<",
            "-TR;>;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-TT1;-TT2;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;->OooOo00:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;->OooOo0:Lcom/ninja/engine/Vk;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;->OooOo0O:Lcom/ninja/engine/oo000oo0;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;->OooOo0o:Lcom/ninja/engine/oo0OOO00;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 12
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT1;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0;->OooOo:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0;->OooOo:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0;-><init>(Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0;->OooOo0O:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0;->OooOo:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 54
    .line 55
    sget-object v2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 56
    .line 57
    iget-object v4, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;->OooOo00:Ljava/lang/Object;

    .line 58
    .line 59
    new-instance v11, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO00o;

    .line 60
    .line 61
    iget-object v6, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;->OooOo0:Lcom/ninja/engine/Vk;

    .line 62
    .line 63
    iget-object v7, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;->OooOo0O:Lcom/ninja/engine/oo000oo0;

    .line 64
    .line 65
    iget-object v8, p0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o;->OooOo0o:Lcom/ninja/engine/oo0OOO00;

    .line 66
    .line 67
    const/4 v10, 0x0

    .line 68
    move-object v5, v11

    .line 69
    move-object v9, p1

    .line 70
    invoke-direct/range {v5 .. v10}, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oo0OOO00;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 71
    .line 72
    .line 73
    iput v3, v0, Lcom/ninja/engine/oO000oO0$OooO0OO$OooO0O0$OooO00o$OooO0O0;->OooOo:I

    .line 74
    .line 75
    invoke-static {p2, v2, v4, v11, v0}, Lcom/ninja/engine/o0oOooOO;->OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    :goto_1
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 83
    .line 84
    return-object p1
.end method
