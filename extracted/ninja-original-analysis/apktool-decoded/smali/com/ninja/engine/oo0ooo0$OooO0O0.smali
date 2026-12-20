.class public Lcom/ninja/engine/oo0ooo0$OooO0O0;
.super Lcom/ninja/engine/PB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo0ooo0;->OooO0oo(Z)Lcom/ninja/engine/PB;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/PB<",
        "Ljava/lang/Number;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oo0ooo0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0ooo0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0$OooO0O0;->OooO00o:Lcom/ninja/engine/oo0ooo0;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/PB;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0ooo0$OooO0O0;->OooOO0O(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Number;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooo0$OooO0O0;->OooOO0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Float;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOO0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Float;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->OooooOo()Lcom/ninja/engine/oooOoO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/ninja/engine/oooOoO0O;->OooOoOO:Lcom/ninja/engine/oooOoO0O;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->o000oOoO()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->OooOoo0()D

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    double-to-float p1, v0

    .line 19
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public OooOO0O(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Number;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oooOoOOo;->OooOoOO()Lcom/ninja/engine/oooOoOOo;

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    float-to-double v0, v0

    .line 12
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0ooo0;->OooO0Oo(D)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oooOoOOo;->o00o0O(Ljava/lang/Number;)Lcom/ninja/engine/oooOoOOo;

    .line 16
    .line 17
    .line 18
    return-void
.end method
