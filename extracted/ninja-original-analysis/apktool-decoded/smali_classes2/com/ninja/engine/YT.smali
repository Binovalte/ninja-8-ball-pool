.class public Lcom/ninja/engine/YT;
.super Landroid/widget/TextView;
.source "SourceFile"


# annotations
.annotation build Lcom/yworks/util/annotation/Obfuscation;
    applyToMembers = false
.end annotation


# instance fields
.field public OooOOoo:Ljava/lang/Thread;

.field public final OooOo:[I

.field public final OooOo0:I

.field public OooOo00:Z

.field public final OooOo0O:I

.field public final OooOo0o:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/ninja/engine/YT;->OooOo00:Z

    const p1, 0xea60

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0:I

    const p1, 0x36ee80

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0O:I

    const p1, 0x5265c00

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0o:I

    const/16 p1, 0xe10

    const v0, 0x15180

    const/16 v1, 0x3c

    filled-new-array {v1, p1, v0}, [I

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/YT;->OooOo:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/ninja/engine/YT;->OooOo00:Z

    const p1, 0xea60

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0:I

    const p1, 0x36ee80

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0O:I

    const p1, 0x5265c00

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0o:I

    const/16 p1, 0xe10

    const p2, 0x15180

    const/16 v0, 0x3c

    filled-new-array {v0, p1, p2}, [I

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/YT;->OooOo:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/ninja/engine/YT;->OooOo00:Z

    const p1, 0xea60

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0:I

    const p1, 0x36ee80

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0O:I

    const p1, 0x5265c00

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0o:I

    const/16 p1, 0xe10

    const p2, 0x15180

    const/16 p3, 0x3c

    filled-new-array {p3, p1, p2}, [I

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/YT;->OooOo:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/ninja/engine/YT;->OooOo00:Z

    const p1, 0xea60

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0:I

    const p1, 0x36ee80

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0O:I

    const p1, 0x5265c00

    iput p1, p0, Lcom/ninja/engine/YT;->OooOo0o:I

    const/16 p1, 0xe10

    const p2, 0x15180

    const/16 p3, 0x3c

    filled-new-array {p3, p1, p2}, [I

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/YT;->OooOo:[I

    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/YT;J)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/YT;->OooO0o0(J)V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/YT;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/YT;->OooO0o(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public OooO0OO(J)V
    .locals 2
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/YT;->OooOo00:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/YT;->OooOOoo:Ljava/lang/Thread;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/Thread;

    .line 10
    .line 11
    new-instance v1, Lcom/ninja/engine/WT;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1, p2}, Lcom/ninja/engine/WT;-><init>(Lcom/ninja/engine/YT;J)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/ninja/engine/YT;->OooOOoo:Ljava/lang/Thread;

    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/YT;->OooOOoo:Ljava/lang/Thread;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lcom/ninja/engine/YT;->OooOo00:Z

    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public OooO0Oo()V
    .locals 1
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YT;->OooOOoo:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/YT;->OooOOoo:Ljava/lang/Thread;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/ninja/engine/YT;->OooOOoo:Ljava/lang/Thread;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lcom/ninja/engine/YT;->OooOo00:Z

    .line 21
    .line 22
    return-void
.end method

.method public final synthetic OooO0o(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic OooO0o0(J)V
    .locals 4

    .line 1
    :goto_0
    iget-boolean v0, p0, Lcom/ninja/engine/YT;->OooOo00:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0x1f4

    .line 6
    .line 7
    int-to-long v0, v0

    .line 8
    sub-long/2addr p1, v0

    .line 9
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/YT;->OooO0oO(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-boolean v3, p0, Lcom/ninja/engine/YT;->OooOo00:Z

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    new-instance v3, Lcom/ninja/engine/XT;

    .line 18
    .line 19
    invoke-direct {v3, p0, v2}, Lcom/ninja/engine/XT;-><init>(Lcom/ninja/engine/YT;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    :cond_1
    return-void
.end method

.method public final OooO0oO(J)Ljava/lang/String;
    .locals 8
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-wide/32 v0, 0x5265c00

    .line 2
    .line 3
    .line 4
    div-long v0, p1, v0

    .line 5
    .line 6
    long-to-float v0, v0

    .line 7
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-wide/32 v1, 0x36ee80

    .line 12
    .line 13
    .line 14
    div-long v1, p1, v1

    .line 15
    .line 16
    const-wide/16 v3, 0x18

    .line 17
    .line 18
    rem-long/2addr v1, v3

    .line 19
    long-to-float v1, v1

    .line 20
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const-wide/32 v2, 0xea60

    .line 25
    .line 26
    .line 27
    div-long v2, p1, v2

    .line 28
    .line 29
    const-wide/16 v4, 0x3c

    .line 30
    .line 31
    rem-long/2addr v2, v4

    .line 32
    long-to-float v2, v2

    .line 33
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const-wide/16 v6, 0x3e8

    .line 38
    .line 39
    div-long/2addr p1, v6

    .line 40
    rem-long/2addr p1, v4

    .line 41
    long-to-float p1, p1

    .line 42
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/4 v2, 0x4

    .line 63
    new-array v2, v2, [Ljava/lang/Object;

    .line 64
    .line 65
    const/4 v3, 0x0

    .line 66
    aput-object p2, v2, v3

    .line 67
    .line 68
    const/4 p2, 0x1

    .line 69
    aput-object v0, v2, p2

    .line 70
    .line 71
    const/4 p2, 0x2

    .line 72
    aput-object v1, v2, p2

    .line 73
    .line 74
    const/4 p2, 0x3

    .line 75
    aput-object p1, v2, p2

    .line 76
    .line 77
    const-string p1, "%d:%02d:%02d:%02d"

    .line 78
    .line 79
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    return-object p1
.end method

.method public onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/TextView;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/YT;->OooO0Oo()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/TextView;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/YT;->OooO0Oo()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method
