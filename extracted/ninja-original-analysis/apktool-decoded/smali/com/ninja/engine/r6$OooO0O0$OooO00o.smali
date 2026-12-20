.class public Lcom/ninja/engine/r6$OooO0O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/r6$OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/r6$OooO0O0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/r6$OooO0O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO0O0;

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
    .locals 8

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/r6$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO0O0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/r6$OooO0O0;->OooO00o:Lcom/ninja/engine/r6$OooO0OO;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/r6$OooO0OO;->OooO00o()Lcom/ninja/engine/r6$OooO0Oo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/r6$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO0O0;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/ninja/engine/r6$OooO0O0;->OooO0OO:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget v1, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0O0:I

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    if-eq v1, v2, :cond_4

    .line 24
    .line 25
    const/4 v2, 0x3

    .line 26
    const/4 v3, 0x2

    .line 27
    if-eq v1, v3, :cond_3

    .line 28
    .line 29
    if-eq v1, v2, :cond_2

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    if-eq v1, v2, :cond_1

    .line 33
    .line 34
    new-instance v1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v2, "Unsupported message, what="

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget v0, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0O0:I

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object v0, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0oo:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Lcom/ninja/engine/uz$OooO00o;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/ninja/engine/r6$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO0O0;

    .line 55
    .line 56
    iget-object v1, v1, Lcom/ninja/engine/r6$OooO0O0;->OooO0o0:Lcom/ninja/engine/iz$OooO00o;

    .line 57
    .line 58
    invoke-interface {v1, v0}, Lcom/ninja/engine/iz$OooO00o;->OooO0O0(Lcom/ninja/engine/uz$OooO00o;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/r6$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO0O0;

    .line 63
    .line 64
    iget-object v1, v1, Lcom/ninja/engine/r6$OooO0O0;->OooO0o0:Lcom/ninja/engine/iz$OooO00o;

    .line 65
    .line 66
    iget v2, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO:I

    .line 67
    .line 68
    iget v0, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0Oo:I

    .line 69
    .line 70
    invoke-interface {v1, v2, v0}, Lcom/ninja/engine/iz$OooO00o;->OooO0OO(II)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget-object v1, p0, Lcom/ninja/engine/r6$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO0O0;

    .line 75
    .line 76
    iget-object v1, v1, Lcom/ninja/engine/r6$OooO0O0;->OooO00o:Lcom/ninja/engine/r6$OooO0OO;

    .line 77
    .line 78
    invoke-virtual {v1, v3}, Lcom/ninja/engine/r6$OooO0OO;->OooO0O0(I)V

    .line 79
    .line 80
    .line 81
    iget-object v1, p0, Lcom/ninja/engine/r6$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO0O0;

    .line 82
    .line 83
    iget-object v1, v1, Lcom/ninja/engine/r6$OooO0O0;->OooO00o:Lcom/ninja/engine/r6$OooO0OO;

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Lcom/ninja/engine/r6$OooO0OO;->OooO0O0(I)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/ninja/engine/r6$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO0O0;

    .line 89
    .line 90
    iget-object v2, v1, Lcom/ninja/engine/r6$OooO0O0;->OooO0o0:Lcom/ninja/engine/iz$OooO00o;

    .line 91
    .line 92
    iget v3, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO:I

    .line 93
    .line 94
    iget v4, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0Oo:I

    .line 95
    .line 96
    iget v5, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0o0:I

    .line 97
    .line 98
    iget v6, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0o:I

    .line 99
    .line 100
    iget v7, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0oO:I

    .line 101
    .line 102
    invoke-interface/range {v2 .. v7}, Lcom/ninja/engine/iz$OooO00o;->OooO00o(IIIII)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_4
    iget-object v1, p0, Lcom/ninja/engine/r6$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO0O0;

    .line 107
    .line 108
    iget-object v1, v1, Lcom/ninja/engine/r6$OooO0O0;->OooO00o:Lcom/ninja/engine/r6$OooO0OO;

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Lcom/ninja/engine/r6$OooO0OO;->OooO0O0(I)V

    .line 111
    .line 112
    .line 113
    iget-object v1, p0, Lcom/ninja/engine/r6$OooO0O0$OooO00o;->OooOOoo:Lcom/ninja/engine/r6$OooO0O0;

    .line 114
    .line 115
    iget-object v1, v1, Lcom/ninja/engine/r6$OooO0O0;->OooO0o0:Lcom/ninja/engine/iz$OooO00o;

    .line 116
    .line 117
    iget v0, v0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO:I

    .line 118
    .line 119
    invoke-interface {v1, v0}, Lcom/ninja/engine/iz$OooO00o;->OooO0Oo(I)V

    .line 120
    .line 121
    .line 122
    goto :goto_0
.end method
