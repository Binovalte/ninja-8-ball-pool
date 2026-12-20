.class public Lcom/ninja/engine/ooO0oo0o$OooO0O0;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/ooO0oo0o;->o00Ooo00()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/ooO0oo0o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ooO0oo0o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/ooO0oo0o$OooO0O0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooO0O0()V

    return-void
.end method


# virtual methods
.method public final synthetic OooO0O0()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    const-wide/16 v2, 0x3e8

    .line 15
    .line 16
    div-long/2addr v0, v2

    .line 17
    iget-object v2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 18
    .line 19
    invoke-static {v2}, Lcom/ninja/engine/ooO0oo0o;->o00O0o0(Lcom/ninja/engine/ooO0oo0o;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    sub-long/2addr v2, v0

    .line 24
    const-wide/16 v0, 0x0

    .line 25
    .line 26
    cmp-long v4, v2, v0

    .line 27
    .line 28
    if-gez v4, :cond_1

    .line 29
    .line 30
    move-wide v2, v0

    .line 31
    :cond_1
    const-wide/32 v0, 0x15180

    .line 32
    .line 33
    .line 34
    div-long v0, v2, v0

    .line 35
    .line 36
    const-wide/16 v4, 0xe10

    .line 37
    .line 38
    div-long v4, v2, v4

    .line 39
    .line 40
    const-wide/16 v6, 0x18

    .line 41
    .line 42
    rem-long/2addr v4, v6

    .line 43
    const-wide/16 v6, 0x3c

    .line 44
    .line 45
    div-long/2addr v2, v6

    .line 46
    rem-long/2addr v2, v6

    .line 47
    iget-object v6, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 48
    .line 49
    invoke-static {v6}, Lcom/ninja/engine/ooO0oo0o;->o00O0o0O(Lcom/ninja/engine/ooO0oo0o;)Landroid/widget/TextView;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    if-eqz v6, :cond_2

    .line 54
    .line 55
    iget-object v6, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 56
    .line 57
    invoke-static {v6}, Lcom/ninja/engine/ooO0oo0o;->o00O0o0O(Lcom/ninja/engine/ooO0oo0o;)Landroid/widget/TextView;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    iget-object v7, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 62
    .line 63
    invoke-static {v7, v0, v1}, Lcom/ninja/engine/ooO0oo0o;->o00O0oOo(Lcom/ninja/engine/ooO0oo0o;J)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/ninja/engine/ooO0oo0o;->o00O0o0o(Lcom/ninja/engine/ooO0oo0o;)Landroid/widget/TextView;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 79
    .line 80
    invoke-static {v0}, Lcom/ninja/engine/ooO0oo0o;->o00O0o0o(Lcom/ninja/engine/ooO0oo0o;)Landroid/widget/TextView;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iget-object v1, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 85
    .line 86
    invoke-static {v1, v4, v5}, Lcom/ninja/engine/ooO0oo0o;->o00O0oOo(Lcom/ninja/engine/ooO0oo0o;J)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 94
    .line 95
    invoke-static {v0}, Lcom/ninja/engine/ooO0oo0o;->o00O0o(Lcom/ninja/engine/ooO0oo0o;)Landroid/widget/TextView;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_4

    .line 100
    .line 101
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 102
    .line 103
    invoke-static {v0}, Lcom/ninja/engine/ooO0oo0o;->o00O0o(Lcom/ninja/engine/ooO0oo0o;)Landroid/widget/TextView;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iget-object v1, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 108
    .line 109
    invoke-static {v1, v2, v3}, Lcom/ninja/engine/ooO0oo0o;->o00O0oOo(Lcom/ninja/engine/ooO0oo0o;J)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    :cond_4
    return-void
.end method

.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->OooOO0O()Lcom/ninja/engine/oo0O0000;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0O0;->OooOOoo:Lcom/ninja/engine/ooO0oo0o;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/ninja/engine/ooO0oo0o;->o00O0oO(Lcom/ninja/engine/ooO0oo0o;)Landroid/os/Handler;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lcom/ninja/engine/ooO0ooO0;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/ninja/engine/ooO0ooO0;-><init>(Lcom/ninja/engine/ooO0oo0o$OooO0O0;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method
