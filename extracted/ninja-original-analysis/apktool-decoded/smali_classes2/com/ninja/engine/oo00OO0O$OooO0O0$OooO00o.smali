.class public final Lcom/ninja/engine/oo00OO0O$OooO0O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oo0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO0O$OooO0O0;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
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

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/FlowKt__ShareKt$launchSharingDeferred$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,426:1\n1#2:427\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/gl$OooO0oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gl$OooO0oo<",
            "Lcom/ninja/engine/C8<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo0:Lcom/ninja/engine/ooOOoOoO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/ooOOoOoO<",
            "Lcom/ninja/engine/fv<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/oO0o0O0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/gl$OooO0oo;Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/ooOOoOoO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/gl$OooO0oo<",
            "Lcom/ninja/engine/C8<",
            "TT;>;>;",
            "Lcom/ninja/engine/oO0o0O0;",
            "Lcom/ninja/engine/ooOOoOoO<",
            "Lcom/ninja/engine/fv<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/gl$OooO0oo;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00OO0O$OooO0O0$OooO00o;->OooOo00:Lcom/ninja/engine/oO0o0O0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/oo00OO0O$OooO0O0$OooO00o;->OooOo0:Lcom/ninja/engine/ooOOoOoO;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/oo00OO0O$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/gl$OooO0oo;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p2, Lcom/ninja/engine/C8;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, p1}, Lcom/ninja/engine/C8;->setValue(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :goto_0
    if-nez p2, :cond_1

    .line 17
    .line 18
    iget-object p2, p0, Lcom/ninja/engine/oo00OO0O$OooO0O0$OooO00o;->OooOo00:Lcom/ninja/engine/oO0o0O0;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/oo00OO0O$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/gl$OooO0oo;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/oo00OO0O$OooO0O0$OooO00o;->OooOo0:Lcom/ninja/engine/ooOOoOoO;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/ninja/engine/hv;->OooO00o(Ljava/lang/Object;)Lcom/ninja/engine/C8;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v2, Lcom/ninja/engine/Rk;

    .line 29
    .line 30
    invoke-interface {p2}, Lcom/ninja/engine/oO0o0O0;->o000oOoO()Lcom/ninja/engine/oO0OoO;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p2}, Lcom/ninja/engine/oooOO0oo;->OooOoo0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oooO;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-direct {v2, p1, p2}, Lcom/ninja/engine/Rk;-><init>(Lcom/ninja/engine/fv;Lcom/ninja/engine/oooO;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v1, v2}, Lcom/ninja/engine/ooOOoOoO;->o0OO00O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    iput-object p1, v0, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 45
    .line 46
    :cond_1
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 47
    .line 48
    return-object p1
.end method
