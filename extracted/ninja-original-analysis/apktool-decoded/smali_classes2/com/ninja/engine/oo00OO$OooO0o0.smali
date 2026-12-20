.class public final Lcom/ninja/engine/oo00OO$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oO;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO;->OooO0oO([Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oO<",
        "TR;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,112:1\n238#2,2:113\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:[Lcom/ninja/engine/oo000oO;

.field public final synthetic OooOo00:Lcom/ninja/engine/oo0OO0oo;


# direct methods
.method public constructor <init>([Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OO$OooO0o0;->OooOOoo:[Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00OO$OooO0o0;->OooOo00:Lcom/ninja/engine/oo0OO0oo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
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
            "-TR;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00OO$OooO0o0;->OooOOoo:[Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/ooooo0;->OooOo0o()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/ninja/engine/oo00OO$OooO0oo;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/ninja/engine/oo00OO$OooO0o0;->OooOOoo:[Lcom/ninja/engine/oo000oO;

    .line 9
    .line 10
    invoke-direct {v1, v2}, Lcom/ninja/engine/oo00OO$OooO0oo;-><init>([Lcom/ninja/engine/oo000oO;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/ninja/engine/ooooo0;->OooOo0o()V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lcom/ninja/engine/oo00OO$OooO;

    .line 17
    .line 18
    iget-object v3, p0, Lcom/ninja/engine/oo00OO$OooO0o0;->OooOo00:Lcom/ninja/engine/oo0OO0oo;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-direct {v2, v3, v4}, Lcom/ninja/engine/oo00OO$OooO;-><init>(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p1, v0, v1, v2, p2}, Lcom/ninja/engine/oO000oO0;->OooO00o(Lcom/ninja/engine/oo000oo0;[Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    if-ne p1, p2, :cond_0

    .line 33
    .line 34
    return-object p1

    .line 35
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 36
    .line 37
    return-object p1
.end method

.method public OooO0o0(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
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

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oo00OO$OooO0o0$OooO00o;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/oo00OO$OooO0o0$OooO00o;-><init>(Lcom/ninja/engine/oo00OO$OooO0o0;Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/oo00OO$OooO0o0;->OooOOoo:[Lcom/ninja/engine/oo000oO;

    .line 15
    .line 16
    invoke-static {}, Lcom/ninja/engine/ooooo0;->OooOo0o()V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lcom/ninja/engine/oo00OO$OooO0oo;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/ninja/engine/oo00OO$OooO0o0;->OooOOoo:[Lcom/ninja/engine/oo000oO;

    .line 22
    .line 23
    invoke-direct {v1, v2}, Lcom/ninja/engine/oo00OO$OooO0oo;-><init>([Lcom/ninja/engine/oo000oO;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/ninja/engine/ooooo0;->OooOo0o()V

    .line 27
    .line 28
    .line 29
    new-instance v2, Lcom/ninja/engine/oo00OO$OooO;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/ninja/engine/oo00OO$OooO0o0;->OooOo00:Lcom/ninja/engine/oo0OO0oo;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-direct {v2, v3, v4}, Lcom/ninja/engine/oo00OO$OooO;-><init>(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 35
    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {p1, v0, v1, v2, p2}, Lcom/ninja/engine/oO000oO0;->OooO00o(Lcom/ninja/engine/oo000oo0;[Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    invoke-static {p1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 46
    .line 47
    .line 48
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 49
    .line 50
    return-object p1
.end method
