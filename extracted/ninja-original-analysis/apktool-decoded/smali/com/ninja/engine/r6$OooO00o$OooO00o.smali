.class public Lcom/ninja/engine/r6$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/r6$OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/r6$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/r6$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO00o$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO00o;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/r6$OooO00o$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/r6$OooO00o;->OooO00o:Lcom/ninja/engine/r6$OooO0OO;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/r6$OooO0OO;->OooO00o()Lcom/ninja/engine/r6$OooO0Oo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget v1, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0O0:I

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-eq v1, v2, :cond_2

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq v1, v2, :cond_1

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    if-eq v1, v2, :cond_0

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "Unsupported message, what="

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget v0, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0O0:I

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/r6$OooO00o$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO00o;

    .line 39
    .line 40
    iget-object v1, v1, Lcom/ninja/engine/r6$OooO00o;->OooO0Oo:Lcom/ninja/engine/iz$OooO0O0;

    .line 41
    .line 42
    iget v2, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO:I

    .line 43
    .line 44
    iget v0, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0Oo:I

    .line 45
    .line 46
    invoke-interface {v1, v2, v0}, Lcom/ninja/engine/iz$OooO0O0;->OooO0O0(II)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object v1, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0oo:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Lcom/ninja/engine/uz$OooO00o;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/ninja/engine/r6$OooO00o$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO00o;

    .line 55
    .line 56
    iget-object v2, v2, Lcom/ninja/engine/r6$OooO00o;->OooO0Oo:Lcom/ninja/engine/iz$OooO0O0;

    .line 57
    .line 58
    iget v0, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO:I

    .line 59
    .line 60
    invoke-interface {v2, v0, v1}, Lcom/ninja/engine/iz$OooO0O0;->OooO00o(ILcom/ninja/engine/uz$OooO00o;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/r6$OooO00o$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO00o;

    .line 65
    .line 66
    iget-object v1, v1, Lcom/ninja/engine/r6$OooO00o;->OooO0Oo:Lcom/ninja/engine/iz$OooO0O0;

    .line 67
    .line 68
    iget v2, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO:I

    .line 69
    .line 70
    iget v0, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0Oo:I

    .line 71
    .line 72
    invoke-interface {v1, v2, v0}, Lcom/ninja/engine/iz$OooO0O0;->OooO0OO(II)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    return-void
.end method
