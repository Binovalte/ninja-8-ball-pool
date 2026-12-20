.class public final Lcom/ninja/engine/oOoOO000$OooO00o;
.super Lcom/ninja/engine/oOoOO000$OooO0OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOoOO000;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,550:1\n1#2:551\n*E\n"
.end annotation


# instance fields
.field public final OooOo0:Lcom/ninja/engine/o0o00o00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0o00o00<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooOo0O:Lcom/ninja/engine/oOoOO000;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOoOO000;JLcom/ninja/engine/o0o00o00;)V
    .locals 0
    .param p2    # J
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOoOO000$OooO00o;->OooOo0O:Lcom/ninja/engine/oOoOO000;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lcom/ninja/engine/oOoOO000$OooO0OO;-><init>(J)V

    .line 4
    .line 5
    .line 6
    iput-object p4, p0, Lcom/ninja/engine/oOoOO000$OooO00o;->OooOo0:Lcom/ninja/engine/o0o00o00;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000$OooO00o;->OooOo0:Lcom/ninja/engine/o0o00o00;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oOoOO000$OooO00o;->OooOo0O:Lcom/ninja/engine/oOoOO000;

    .line 4
    .line 5
    sget-object v2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lcom/ninja/engine/o0o00o00;->Oooooo0(Lcom/ninja/engine/oO0Ooo;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/ninja/engine/oOoOO000$OooO0OO;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/oOoOO000$OooO00o;->OooOo0:Lcom/ninja/engine/o0o00o00;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
