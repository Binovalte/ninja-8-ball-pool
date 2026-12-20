.class public final Lcom/ninja/engine/sz$OooO00o;
.super Lcom/ninja/engine/oO0O0ooO;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.channels.TickerChannelsKt"
    f = "TickerChannels.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1,
        0x2,
        0x2
    }
    l = {
        0x6a,
        0x6c,
        0x6d
    }
    m = "fixedDelayTicker"
    n = {
        "channel",
        "delayMillis",
        "channel",
        "delayMillis",
        "channel",
        "delayMillis"
    }
    s = {
        "L$0",
        "J$0",
        "L$0",
        "J$0",
        "L$0",
        "J$0"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/sz;->OooO0OO(JJLcom/ninja/engine/Wp;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public synthetic OooOo:Ljava/lang/Object;

.field public OooOo0O:J

.field public OooOo0o:Ljava/lang/Object;

.field public OooOoO0:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/sz$OooO00o;",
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
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/sz$OooO00o;->OooOo:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/ninja/engine/sz$OooO00o;->OooOoO0:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/ninja/engine/sz$OooO00o;->OooOoO0:I

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    const-wide/16 v0, 0x0

    .line 14
    .line 15
    move-object v5, p0

    .line 16
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/sz;->OooO00o(JJLcom/ninja/engine/Wp;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
