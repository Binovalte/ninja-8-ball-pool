.class public Lcom/ninja/engine/na;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/na$OooO00o;,
        Lcom/ninja/engine/na$OooO0OO;,
        Lcom/ninja/engine/na$OooO0O0;,
        Lcom/ninja/engine/na$OooO0Oo;
    }
.end annotation


# static fields
.field public static final OooOOoo:Ljava/lang/String; = "miscellaneous"

.field public static final OooOo0:I = 0x0

.field public static final OooOo00:Z = true


# instance fields
.field public OooO:Z

.field public final OooO00o:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0O0:Ljava/lang/CharSequence;

.field public OooO0OO:I

.field public OooO0Oo:Ljava/lang/String;

.field public OooO0o:Z

.field public OooO0o0:Ljava/lang/String;

.field public OooO0oO:Landroid/net/Uri;

.field public OooO0oo:Landroid/media/AudioAttributes;

.field public OooOO0:I

.field public OooOO0O:Z

.field public OooOO0o:[J

.field public OooOOO:Ljava/lang/String;

.field public OooOOO0:Ljava/lang/String;

.field public OooOOOO:Z

.field public OooOOOo:I

.field public OooOOo:Z

.field public OooOOo0:Z


# direct methods
.method public constructor <init>(Landroid/app/NotificationChannel;)V
    .locals 3
    .param p1    # Landroid/app/NotificationChannel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x1a
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooO(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooOO0(Landroid/app/NotificationChannel;)I

    move-result v1

    invoke-direct {p0, v0, v1}, Lcom/ninja/engine/na;-><init>(Ljava/lang/String;I)V

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooOOO0(Landroid/app/NotificationChannel;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/na;->OooO0O0:Ljava/lang/CharSequence;

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooO0oO(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/na;->OooO0Oo:Ljava/lang/String;

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooO0oo(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/na;->OooO0o0:Ljava/lang/String;

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooO0O0(Landroid/app/NotificationChannel;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/ninja/engine/na;->OooO0o:Z

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooOOO(Landroid/app/NotificationChannel;)Landroid/net/Uri;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/na;->OooO0oO:Landroid/net/Uri;

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooO0o(Landroid/app/NotificationChannel;)Landroid/media/AudioAttributes;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/na;->OooO0oo:Landroid/media/AudioAttributes;

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooOo0O(Landroid/app/NotificationChannel;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/ninja/engine/na;->OooO:Z

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooOO0O(Landroid/app/NotificationChannel;)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/na;->OooOO0:I

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooOo0o(Landroid/app/NotificationChannel;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/ninja/engine/na;->OooOO0O:Z

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooOOOO(Landroid/app/NotificationChannel;)[J

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/na;->OooOO0o:[J

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    invoke-static {p1}, Lcom/ninja/engine/na$OooO0OO;->OooO0O0(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lcom/ninja/engine/na;->OooOOO0:Ljava/lang/String;

    invoke-static {p1}, Lcom/ninja/engine/na$OooO0OO;->OooO00o(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lcom/ninja/engine/na;->OooOOO:Ljava/lang/String;

    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooO00o(Landroid/app/NotificationChannel;)Z

    move-result v2

    iput-boolean v2, p0, Lcom/ninja/engine/na;->OooOOOO:Z

    invoke-static {p1}, Lcom/ninja/engine/na$OooO00o;->OooOO0o(Landroid/app/NotificationChannel;)I

    move-result v2

    iput v2, p0, Lcom/ninja/engine/na;->OooOOOo:I

    const/16 v2, 0x1d

    if-lt v0, v2, :cond_1

    invoke-static {p1}, Lcom/ninja/engine/na$OooO0O0;->OooO00o(Landroid/app/NotificationChannel;)Z

    move-result v2

    iput-boolean v2, p0, Lcom/ninja/engine/na;->OooOOo0:Z

    :cond_1
    if-lt v0, v1, :cond_2

    invoke-static {p1}, Lcom/ninja/engine/na$OooO0OO;->OooO0OO(Landroid/app/NotificationChannel;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/ninja/engine/na;->OooOOo:Z

    :cond_2
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/na;->OooO0o:Z

    sget-object v0, Landroid/provider/Settings$System;->DEFAULT_NOTIFICATION_URI:Landroid/net/Uri;

    iput-object v0, p0, Lcom/ninja/engine/na;->OooO0oO:Landroid/net/Uri;

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/na;->OooOO0:I

    invoke-static {p1}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Lcom/ninja/engine/na;->OooO00o:Ljava/lang/String;

    iput p2, p0, Lcom/ninja/engine/na;->OooO0OO:I

    sget-object p1, Landroid/app/Notification;->AUDIO_ATTRIBUTES_DEFAULT:Landroid/media/AudioAttributes;

    iput-object p1, p0, Lcom/ninja/engine/na;->OooO0oo:Landroid/media/AudioAttributes;

    return-void
.end method


# virtual methods
.method public OooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/na;->OooO0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO00o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/na;->OooOOo0:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0O0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/na;->OooOOOO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/na;->OooO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()Landroid/media/AudioAttributes;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/na;->OooO0oo:Landroid/media/AudioAttributes;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/na;->OooO0Oo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/na;->OooOOO:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/na;->OooO0o0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/na;->OooO00o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/na;->OooOO0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/na;->OooOOOo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0o()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/na;->OooO0O0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/na;->OooOOO0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO0()Landroid/app/NotificationChannel;
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/na;->OooO00o:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/na;->OooO0O0:Ljava/lang/CharSequence;

    .line 12
    .line 13
    iget v3, p0, Lcom/ninja/engine/na;->OooO0OO:I

    .line 14
    .line 15
    invoke-static {v1, v2, v3}, Lcom/ninja/engine/na$OooO00o;->OooO0OO(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, Lcom/ninja/engine/na;->OooO0Oo:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v1, v2}, Lcom/ninja/engine/na$OooO00o;->OooOOOo(Landroid/app/NotificationChannel;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lcom/ninja/engine/na;->OooO0o0:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v1, v2}, Lcom/ninja/engine/na$OooO00o;->OooOOo0(Landroid/app/NotificationChannel;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-boolean v2, p0, Lcom/ninja/engine/na;->OooO0o:Z

    .line 30
    .line 31
    invoke-static {v1, v2}, Lcom/ninja/engine/na$OooO00o;->OooOOoo(Landroid/app/NotificationChannel;Z)V

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lcom/ninja/engine/na;->OooO0oO:Landroid/net/Uri;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/ninja/engine/na;->OooO0oo:Landroid/media/AudioAttributes;

    .line 37
    .line 38
    invoke-static {v1, v2, v3}, Lcom/ninja/engine/na$OooO00o;->OooOo00(Landroid/app/NotificationChannel;Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    .line 39
    .line 40
    .line 41
    iget-boolean v2, p0, Lcom/ninja/engine/na;->OooO:Z

    .line 42
    .line 43
    invoke-static {v1, v2}, Lcom/ninja/engine/na$OooO00o;->OooO0Oo(Landroid/app/NotificationChannel;Z)V

    .line 44
    .line 45
    .line 46
    iget v2, p0, Lcom/ninja/engine/na;->OooOO0:I

    .line 47
    .line 48
    invoke-static {v1, v2}, Lcom/ninja/engine/na$OooO00o;->OooOOo(Landroid/app/NotificationChannel;I)V

    .line 49
    .line 50
    .line 51
    iget-object v2, p0, Lcom/ninja/engine/na;->OooOO0o:[J

    .line 52
    .line 53
    invoke-static {v1, v2}, Lcom/ninja/engine/na$OooO00o;->OooOo0(Landroid/app/NotificationChannel;[J)V

    .line 54
    .line 55
    .line 56
    iget-boolean v2, p0, Lcom/ninja/engine/na;->OooOO0O:Z

    .line 57
    .line 58
    invoke-static {v1, v2}, Lcom/ninja/engine/na$OooO00o;->OooO0o0(Landroid/app/NotificationChannel;Z)V

    .line 59
    .line 60
    .line 61
    const/16 v2, 0x1e

    .line 62
    .line 63
    if-lt v0, v2, :cond_1

    .line 64
    .line 65
    iget-object v0, p0, Lcom/ninja/engine/na;->OooOOO0:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    iget-object v2, p0, Lcom/ninja/engine/na;->OooOOO:Ljava/lang/String;

    .line 70
    .line 71
    if-eqz v2, :cond_1

    .line 72
    .line 73
    invoke-static {v1, v0, v2}, Lcom/ninja/engine/na$OooO0OO;->OooO0Oo(Landroid/app/NotificationChannel;Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    return-object v1
.end method

.method public OooOOOO()Landroid/net/Uri;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/na;->OooO0oO:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOOo()[J
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/na;->OooOO0o:[J

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/na;->OooO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOOo0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/na;->OooOOo:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOOoo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/na;->OooOO0O:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOo00()Lcom/ninja/engine/na$OooO0Oo;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/na$OooO0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/na;->OooO00o:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/na;->OooO0OO:I

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/na$OooO0Oo;-><init>(Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/na;->OooO0O0:Ljava/lang/CharSequence;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/ninja/engine/na$OooO0Oo;->OooO0oo(Ljava/lang/CharSequence;)Lcom/ninja/engine/na$OooO0Oo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/ninja/engine/na;->OooO0Oo:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/ninja/engine/na$OooO0Oo;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/na$OooO0Oo;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/ninja/engine/na;->OooO0o0:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/ninja/engine/na$OooO0Oo;->OooO0Oo(Ljava/lang/String;)Lcom/ninja/engine/na$OooO0Oo;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-boolean v1, p0, Lcom/ninja/engine/na;->OooO0o:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/ninja/engine/na$OooO0Oo;->OooO(Z)Lcom/ninja/engine/na$OooO0Oo;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/ninja/engine/na;->OooO0oO:Landroid/net/Uri;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/ninja/engine/na;->OooO0oo:Landroid/media/AudioAttributes;

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/na$OooO0Oo;->OooOO0(Landroid/net/Uri;Landroid/media/AudioAttributes;)Lcom/ninja/engine/na$OooO0Oo;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-boolean v1, p0, Lcom/ninja/engine/na;->OooO:Z

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lcom/ninja/engine/na$OooO0Oo;->OooO0oO(Z)Lcom/ninja/engine/na$OooO0Oo;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget v1, p0, Lcom/ninja/engine/na;->OooOO0:I

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lcom/ninja/engine/na$OooO0Oo;->OooO0o(I)Lcom/ninja/engine/na$OooO0Oo;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-boolean v1, p0, Lcom/ninja/engine/na;->OooOO0O:Z

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lcom/ninja/engine/na$OooO0Oo;->OooOO0O(Z)Lcom/ninja/engine/na$OooO0Oo;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget-object v1, p0, Lcom/ninja/engine/na;->OooOO0o:[J

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lcom/ninja/engine/na$OooO0Oo;->OooOO0o([J)Lcom/ninja/engine/na$OooO0Oo;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-object v1, p0, Lcom/ninja/engine/na;->OooOOO0:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v2, p0, Lcom/ninja/engine/na;->OooOOO:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/na$OooO0Oo;->OooO0O0(Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/na$OooO0Oo;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    return-object v0
.end method
