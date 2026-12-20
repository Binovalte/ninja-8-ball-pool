.class public final Lcom/ninja/engine/oo00O00$OooO0O0;
.super Lcom/ninja/engine/oO0O0ooO;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt"
    f = "Channels.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1
    }
    l = {
        0x33,
        0x3e
    }
    m = "emitAllImpl$FlowKt__ChannelsKt"
    n = {
        "$this$emitAllImpl",
        "channel",
        "consume",
        "$this$emitAllImpl",
        "channel",
        "consume"
    }
    s = {
        "L$0",
        "L$1",
        "Z$0",
        "L$0",
        "L$1",
        "Z$0"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00O00;->OooO0o0(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/Vk;ZLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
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
        "Lcom/ninja/engine/oO0O0ooO;"
    }
.end annotation


# instance fields
.field public OooOo:Z

.field public OooOo0O:Ljava/lang/Object;

.field public OooOo0o:Ljava/lang/Object;

.field public OooOoO:I

.field public synthetic OooOoO0:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oo00O00$OooO0O0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oO0O0ooO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00O00$OooO0O0;->OooOoO0:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/ninja/engine/oo00O00$OooO0O0;->OooOoO:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/ninja/engine/oo00O00$OooO0O0;->OooOoO:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {p1, p1, v0, p0}, Lcom/ninja/engine/oo00O00;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/Vk;ZLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
