.class public abstract Lcom/ninja/engine/ra$OooOoO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ra;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooOoO0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ra$OooOoO0$OooO00o;
    }
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/ra$OooOOO;
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation
.end field

.field public OooO0O0:Ljava/lang/CharSequence;

.field public OooO0OO:Ljava/lang/CharSequence;

.field public OooO0Oo:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO0Oo:Z

    .line 6
    .line 7
    return-void
.end method

.method public static OooO(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOoO0;
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-eqz p0, :cond_6

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    sparse-switch v0, :sswitch_data_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :sswitch_0
    const-string v0, "androidx.core.app.NotificationCompat$MessagingStyle"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x5

    .line 22
    goto :goto_0

    .line 23
    :sswitch_1
    const-string v0, "androidx.core.app.NotificationCompat$BigTextStyle"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v1, 0x4

    .line 33
    goto :goto_0

    .line 34
    :sswitch_2
    const-string v0, "androidx.core.app.NotificationCompat$InboxStyle"

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-nez p0, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const/4 v1, 0x3

    .line 44
    goto :goto_0

    .line 45
    :sswitch_3
    const-string v0, "androidx.core.app.NotificationCompat$CallStyle"

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-nez p0, :cond_3

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    const/4 v1, 0x2

    .line 55
    goto :goto_0

    .line 56
    :sswitch_4
    const-string v0, "androidx.core.app.NotificationCompat$BigPictureStyle"

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-nez p0, :cond_4

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_4
    const/4 v1, 0x1

    .line 66
    goto :goto_0

    .line 67
    :sswitch_5
    const-string v0, "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle"

    .line 68
    .line 69
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-nez p0, :cond_5

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_5
    const/4 v1, 0x0

    .line 77
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :pswitch_0
    new-instance p0, Lcom/ninja/engine/ra$OooOo0;

    .line 82
    .line 83
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOo0;-><init>()V

    .line 84
    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_1
    new-instance p0, Lcom/ninja/engine/ra$OooOO0o;

    .line 88
    .line 89
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOO0o;-><init>()V

    .line 90
    .line 91
    .line 92
    return-object p0

    .line 93
    :pswitch_2
    new-instance p0, Lcom/ninja/engine/ra$OooOo00;

    .line 94
    .line 95
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOo00;-><init>()V

    .line 96
    .line 97
    .line 98
    return-object p0

    .line 99
    :pswitch_3
    new-instance p0, Lcom/ninja/engine/ra$OooOOOO;

    .line 100
    .line 101
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOOOO;-><init>()V

    .line 102
    .line 103
    .line 104
    return-object p0

    .line 105
    :pswitch_4
    new-instance p0, Lcom/ninja/engine/ra$OooOO0O;

    .line 106
    .line 107
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOO0O;-><init>()V

    .line 108
    .line 109
    .line 110
    return-object p0

    .line 111
    :pswitch_5
    new-instance p0, Lcom/ninja/engine/ra$OooOOo0;

    .line 112
    .line 113
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOOo0;-><init>()V

    .line 114
    .line 115
    .line 116
    return-object p0

    .line 117
    :cond_6
    :goto_1
    const/4 p0, 0x0

    .line 118
    return-object p0

    .line 119
    :sswitch_data_0
    .sparse-switch
        -0x2ab80d9c -> :sswitch_5
        -0xa3fb04d -> :sswitch_4
        0x2a94ad33 -> :sswitch_3
        0x366a678b -> :sswitch_2
        0x36cfe824 -> :sswitch_1
        0x7c9f11cd -> :sswitch_0
    .end sparse-switch

    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static OooO0oo(FFF)F
    .locals 1

    .line 1
    cmpg-float v0, p0, p1

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    move p0, p1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    cmpl-float p1, p0, p2

    .line 8
    .line 9
    if-lez p1, :cond_1

    .line 10
    .line 11
    move p0, p2

    .line 12
    :cond_1
    :goto_0
    return p0
.end method

.method public static OooOO0(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOoO0;
    .locals 3
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const-class v1, Landroid/app/Notification$BigPictureStyle;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    new-instance p0, Lcom/ninja/engine/ra$OooOO0O;

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOO0O;-><init>()V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    const-class v1, Landroid/app/Notification$BigTextStyle;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    new-instance p0, Lcom/ninja/engine/ra$OooOO0o;

    .line 36
    .line 37
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOO0o;-><init>()V

    .line 38
    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_2
    const-class v1, Landroid/app/Notification$InboxStyle;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    new-instance p0, Lcom/ninja/engine/ra$OooOo00;

    .line 54
    .line 55
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOo00;-><init>()V

    .line 56
    .line 57
    .line 58
    return-object p0

    .line 59
    :cond_3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 60
    .line 61
    const/16 v2, 0x18

    .line 62
    .line 63
    if-lt v1, v2, :cond_5

    .line 64
    .line 65
    invoke-static {}, Lcom/ninja/engine/xa;->OooO00o()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    new-instance p0, Lcom/ninja/engine/ra$OooOo0;

    .line 80
    .line 81
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOo0;-><init>()V

    .line 82
    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_4
    invoke-static {}, Lcom/ninja/engine/va;->OooO00o()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    if-eqz p0, :cond_5

    .line 98
    .line 99
    new-instance p0, Lcom/ninja/engine/ra$OooOOo0;

    .line 100
    .line 101
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOOo0;-><init>()V

    .line 102
    .line 103
    .line 104
    return-object p0

    .line 105
    :cond_5
    return-object v0
.end method

.method public static OooOO0O(Landroid/os/Bundle;)Lcom/ninja/engine/ra$OooOoO0;
    .locals 1
    .param p0    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const-string v0, "androidx.core.app.extra.COMPAT_TEMPLATE"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOoO0;->OooO(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOoO0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    const-string v0, "android.selfDisplayName"

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_7

    .line 21
    .line 22
    const-string v0, "android.messagingStyleUser"

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const-string v0, "android.picture"

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_6

    .line 38
    .line 39
    const-string v0, "android.pictureIcon"

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const-string v0, "android.bigText"

    .line 49
    .line 50
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    new-instance p0, Lcom/ninja/engine/ra$OooOO0o;

    .line 57
    .line 58
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOO0o;-><init>()V

    .line 59
    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_3
    const-string v0, "android.textLines"

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_4

    .line 69
    .line 70
    new-instance p0, Lcom/ninja/engine/ra$OooOo00;

    .line 71
    .line 72
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOo00;-><init>()V

    .line 73
    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_4
    const-string v0, "android.callType"

    .line 77
    .line 78
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    new-instance p0, Lcom/ninja/engine/ra$OooOOOO;

    .line 85
    .line 86
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOOOO;-><init>()V

    .line 87
    .line 88
    .line 89
    return-object p0

    .line 90
    :cond_5
    const-string v0, "android.template"

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-static {p0}, Lcom/ninja/engine/ra$OooOoO0;->OooOO0(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOoO0;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :cond_6
    :goto_0
    new-instance p0, Lcom/ninja/engine/ra$OooOO0O;

    .line 102
    .line 103
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOO0O;-><init>()V

    .line 104
    .line 105
    .line 106
    return-object p0

    .line 107
    :cond_7
    :goto_1
    new-instance p0, Lcom/ninja/engine/ra$OooOo0;

    .line 108
    .line 109
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOo0;-><init>()V

    .line 110
    .line 111
    .line 112
    return-object p0
.end method

.method public static OooOO0o(Landroid/os/Bundle;)Lcom/ninja/engine/ra$OooOoO0;
    .locals 2
    .param p0    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ra$OooOoO0;->OooOO0O(Landroid/os/Bundle;)Lcom/ninja/engine/ra$OooOoO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    :try_start_0
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ra$OooOoO0;->OooOoO0(Landroid/os/Bundle;)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :catch_0
    return-object v1
.end method

.method public static OooOOoo(Landroid/app/Notification;)Lcom/ninja/engine/ra$OooOoO0;
    .locals 0
    .param p0    # Landroid/app/Notification;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ra;->OooOOO(Landroid/app/Notification;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/ra$OooOoO0;->OooOO0o(Landroid/os/Bundle;)Lcom/ninja/engine/ra$OooOoO0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method


# virtual methods
.method public OooO00o(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO0Oo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "android.summaryText"

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO0OO:Ljava/lang/CharSequence;

    .line 8
    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO0O0:Ljava/lang/CharSequence;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const-string v1, "android.title.big"

    .line 17
    .line 18
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOoO0;->OooOo00()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    const-string v1, "androidx.core.app.extra.COMPAT_TEMPLATE"

    .line 28
    .line 29
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/ma;)V
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooO0OO(ZIZ)Landroid/widget/RemoteViews;
    .locals 12
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v7, Landroid/widget/RemoteViews;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 12
    .line 13
    iget-object v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v7, v1, p2}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    iget-object p2, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/ninja/engine/ra$OooOOO;->OooOoO0()I

    .line 25
    .line 26
    .line 27
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 28
    .line 29
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 30
    .line 31
    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->OooOO0:Landroidx/core/graphics/drawable/IconCompat;

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    sget v1, Lcom/ninja/engine/ok$OooO0o0;->OoooO:I

    .line 37
    .line 38
    invoke-virtual {v7, v1, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 39
    .line 40
    .line 41
    sget v1, Lcom/ninja/engine/ok$OooO0o0;->OoooO:I

    .line 42
    .line 43
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 44
    .line 45
    iget-object v2, v2, Lcom/ninja/engine/ra$OooOOO;->OooOO0:Landroidx/core/graphics/drawable/IconCompat;

    .line 46
    .line 47
    invoke-virtual {p0, v2, v8}, Lcom/ninja/engine/ra$OooOoO0;->OooOOOO(Landroidx/core/graphics/drawable/IconCompat;I)Landroid/graphics/Bitmap;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v7, v1, v2}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 52
    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 57
    .line 58
    iget-object p1, p1, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 59
    .line 60
    iget p1, p1, Landroid/app/Notification;->icon:I

    .line 61
    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    sget p1, Lcom/ninja/engine/ok$OooO0OO;->OooOOOo:I

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    sget v1, Lcom/ninja/engine/ok$OooO0OO;->OooOOo:I

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    mul-int/lit8 v1, v1, 0x2

    .line 77
    .line 78
    sub-int v1, p1, v1

    .line 79
    .line 80
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 81
    .line 82
    iget-object v3, v2, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 83
    .line 84
    iget v3, v3, Landroid/app/Notification;->icon:I

    .line 85
    .line 86
    invoke-virtual {v2}, Lcom/ninja/engine/ra$OooOOO;->OooOOo()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-virtual {p0, v3, p1, v1, v2}, Lcom/ninja/engine/ra$OooOoO0;->OooOOo0(IIII)Landroid/graphics/Bitmap;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    sget v1, Lcom/ninja/engine/ok$OooO0o0;->OooooO0:I

    .line 95
    .line 96
    invoke-virtual {v7, v1, p1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 97
    .line 98
    .line 99
    sget p1, Lcom/ninja/engine/ok$OooO0o0;->OooooO0:I

    .line 100
    .line 101
    invoke-virtual {v7, p1, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_0
    if-eqz p1, :cond_1

    .line 106
    .line 107
    iget-object p1, v1, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 108
    .line 109
    iget p1, p1, Landroid/app/Notification;->icon:I

    .line 110
    .line 111
    if-eqz p1, :cond_1

    .line 112
    .line 113
    sget p1, Lcom/ninja/engine/ok$OooO0o0;->OoooO:I

    .line 114
    .line 115
    invoke-virtual {v7, p1, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 116
    .line 117
    .line 118
    sget p1, Lcom/ninja/engine/ok$OooO0OO;->OooOOO0:I

    .line 119
    .line 120
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    sget v1, Lcom/ninja/engine/ok$OooO0OO;->OooOO0:I

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    sub-int/2addr p1, v1

    .line 131
    sget v1, Lcom/ninja/engine/ok$OooO0OO;->OooOOoo:I

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 138
    .line 139
    iget-object v3, v2, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    .line 140
    .line 141
    iget v3, v3, Landroid/app/Notification;->icon:I

    .line 142
    .line 143
    invoke-virtual {v2}, Lcom/ninja/engine/ra$OooOOO;->OooOOo()I

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    invoke-virtual {p0, v3, p1, v1, v2}, Lcom/ninja/engine/ra$OooOoO0;->OooOOo0(IIII)Landroid/graphics/Bitmap;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    sget v1, Lcom/ninja/engine/ok$OooO0o0;->OoooO:I

    .line 152
    .line 153
    invoke-virtual {v7, v1, p1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 154
    .line 155
    .line 156
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 157
    .line 158
    iget-object p1, p1, Lcom/ninja/engine/ra$OooOOO;->OooO0o0:Ljava/lang/CharSequence;

    .line 159
    .line 160
    if-eqz p1, :cond_2

    .line 161
    .line 162
    sget v1, Lcom/ninja/engine/ok$OooO0o0;->o0ooOOo:I

    .line 163
    .line 164
    invoke-virtual {v7, v1, p1}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 165
    .line 166
    .line 167
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 168
    .line 169
    iget-object p1, p1, Lcom/ninja/engine/ra$OooOOO;->OooO0o:Ljava/lang/CharSequence;

    .line 170
    .line 171
    const/4 v9, 0x1

    .line 172
    if-eqz p1, :cond_3

    .line 173
    .line 174
    sget v1, Lcom/ninja/engine/ok$OooO0o0;->o00oO0o:I

    .line 175
    .line 176
    invoke-virtual {v7, v1, p1}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 177
    .line 178
    .line 179
    const/4 p1, 0x1

    .line 180
    goto :goto_1

    .line 181
    :cond_3
    const/4 p1, 0x0

    .line 182
    :goto_1
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 183
    .line 184
    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->OooOO0O:Ljava/lang/CharSequence;

    .line 185
    .line 186
    const/16 v10, 0x8

    .line 187
    .line 188
    if-eqz v2, :cond_4

    .line 189
    .line 190
    sget p1, Lcom/ninja/engine/ok$OooO0o0;->o000oOoO:I

    .line 191
    .line 192
    invoke-virtual {v7, p1, v2}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 193
    .line 194
    .line 195
    :goto_2
    sget p1, Lcom/ninja/engine/ok$OooO0o0;->o000oOoO:I

    .line 196
    .line 197
    invoke-virtual {v7, p1, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 198
    .line 199
    .line 200
    const/4 p1, 0x1

    .line 201
    const/4 v11, 0x1

    .line 202
    goto :goto_3

    .line 203
    :cond_4
    iget v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooOO0o:I

    .line 204
    .line 205
    if-lez v1, :cond_6

    .line 206
    .line 207
    sget p1, Lcom/ninja/engine/ok$OooO0o;->OooO00o:I

    .line 208
    .line 209
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 214
    .line 215
    iget v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooOO0o:I

    .line 216
    .line 217
    if-le v1, p1, :cond_5

    .line 218
    .line 219
    sget p1, Lcom/ninja/engine/ok$OooO0o0;->o000oOoO:I

    .line 220
    .line 221
    sget v1, Lcom/ninja/engine/ok$OooO0oo;->OooO0oo:I

    .line 222
    .line 223
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {v7, p1, v1}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 228
    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_5
    invoke-static {}, Ljava/text/NumberFormat;->getIntegerInstance()Ljava/text/NumberFormat;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    sget v1, Lcom/ninja/engine/ok$OooO0o0;->o000oOoO:I

    .line 236
    .line 237
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 238
    .line 239
    iget v2, v2, Lcom/ninja/engine/ra$OooOOO;->OooOO0o:I

    .line 240
    .line 241
    int-to-long v2, v2

    .line 242
    invoke-virtual {p1, v2, v3}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-virtual {v7, v1, p1}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 247
    .line 248
    .line 249
    goto :goto_2

    .line 250
    :cond_6
    sget v1, Lcom/ninja/engine/ok$OooO0o0;->o000oOoO:I

    .line 251
    .line 252
    invoke-virtual {v7, v1, v10}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 253
    .line 254
    .line 255
    const/4 v11, 0x0

    .line 256
    :goto_3
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 257
    .line 258
    iget-object v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooOOo:Ljava/lang/CharSequence;

    .line 259
    .line 260
    if-eqz v1, :cond_9

    .line 261
    .line 262
    sget v2, Lcom/ninja/engine/ok$OooO0o0;->o00oO0o:I

    .line 263
    .line 264
    invoke-virtual {v7, v2, v1}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 265
    .line 266
    .line 267
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 268
    .line 269
    iget-object v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0o:Ljava/lang/CharSequence;

    .line 270
    .line 271
    if-eqz v1, :cond_8

    .line 272
    .line 273
    sget v2, Lcom/ninja/engine/ok$OooO0o0;->o00oO0O:I

    .line 274
    .line 275
    invoke-virtual {v7, v2, v1}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 276
    .line 277
    .line 278
    sget v1, Lcom/ninja/engine/ok$OooO0o0;->o00oO0O:I

    .line 279
    .line 280
    invoke-virtual {v7, v1, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 281
    .line 282
    .line 283
    if-eqz p3, :cond_7

    .line 284
    .line 285
    sget p3, Lcom/ninja/engine/ok$OooO0OO;->OooOo00:I

    .line 286
    .line 287
    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 288
    .line 289
    .line 290
    move-result p3

    .line 291
    int-to-float p3, p3

    .line 292
    sget v0, Lcom/ninja/engine/ok$OooO0o0;->o00oO0o:I

    .line 293
    .line 294
    invoke-virtual {v7, v0, v8, p3}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 295
    .line 296
    .line 297
    :cond_7
    sget v2, Lcom/ninja/engine/ok$OooO0o0;->OoooOOo:I

    .line 298
    .line 299
    const/4 v5, 0x0

    .line 300
    const/4 v6, 0x0

    .line 301
    const/4 v3, 0x0

    .line 302
    const/4 v4, 0x0

    .line 303
    move-object v1, v7

    .line 304
    invoke-virtual/range {v1 .. v6}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 305
    .line 306
    .line 307
    goto :goto_4

    .line 308
    :cond_8
    sget p3, Lcom/ninja/engine/ok$OooO0o0;->o00oO0O:I

    .line 309
    .line 310
    invoke-virtual {v7, p3, v10}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 311
    .line 312
    .line 313
    :cond_9
    :goto_4
    iget-object p3, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 314
    .line 315
    invoke-virtual {p3}, Lcom/ninja/engine/ra$OooOOO;->OooOoO()J

    .line 316
    .line 317
    .line 318
    move-result-wide v0

    .line 319
    const-wide/16 v2, 0x0

    .line 320
    .line 321
    cmp-long p3, v0, v2

    .line 322
    .line 323
    if-eqz p3, :cond_b

    .line 324
    .line 325
    iget-object p3, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 326
    .line 327
    iget-boolean p3, p3, Lcom/ninja/engine/ra$OooOOO;->OooOOOO:Z

    .line 328
    .line 329
    if-eqz p3, :cond_a

    .line 330
    .line 331
    sget p3, Lcom/ninja/engine/ok$OooO0o0;->Oooo0oo:I

    .line 332
    .line 333
    invoke-virtual {v7, p3, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 334
    .line 335
    .line 336
    sget p3, Lcom/ninja/engine/ok$OooO0o0;->Oooo0oo:I

    .line 337
    .line 338
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 339
    .line 340
    invoke-virtual {v0}, Lcom/ninja/engine/ra$OooOOO;->OooOoO()J

    .line 341
    .line 342
    .line 343
    move-result-wide v0

    .line 344
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 345
    .line 346
    .line 347
    move-result-wide v2

    .line 348
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 349
    .line 350
    .line 351
    move-result-wide v4

    .line 352
    sub-long/2addr v2, v4

    .line 353
    add-long/2addr v0, v2

    .line 354
    const-string v2, "setBase"

    .line 355
    .line 356
    invoke-virtual {v7, p3, v2, v0, v1}, Landroid/widget/RemoteViews;->setLong(ILjava/lang/String;J)V

    .line 357
    .line 358
    .line 359
    sget p3, Lcom/ninja/engine/ok$OooO0o0;->Oooo0oo:I

    .line 360
    .line 361
    const-string v0, "setStarted"

    .line 362
    .line 363
    invoke-virtual {v7, p3, v0, v9}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 364
    .line 365
    .line 366
    iget-object p3, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 367
    .line 368
    iget-boolean p3, p3, Lcom/ninja/engine/ra$OooOOO;->OooOOOo:Z

    .line 369
    .line 370
    if-eqz p3, :cond_c

    .line 371
    .line 372
    const/16 v0, 0x18

    .line 373
    .line 374
    if-lt p2, v0, :cond_c

    .line 375
    .line 376
    sget p2, Lcom/ninja/engine/ok$OooO0o0;->Oooo0oo:I

    .line 377
    .line 378
    invoke-static {v7, p2, p3}, Lcom/ninja/engine/ra$OooOoO0$OooO00o;->OooO00o(Landroid/widget/RemoteViews;IZ)V

    .line 379
    .line 380
    .line 381
    goto :goto_5

    .line 382
    :cond_a
    sget p2, Lcom/ninja/engine/ok$OooO0o0;->o0ooOO0:I

    .line 383
    .line 384
    invoke-virtual {v7, p2, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 385
    .line 386
    .line 387
    sget p2, Lcom/ninja/engine/ok$OooO0o0;->o0ooOO0:I

    .line 388
    .line 389
    iget-object p3, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 390
    .line 391
    invoke-virtual {p3}, Lcom/ninja/engine/ra$OooOOO;->OooOoO()J

    .line 392
    .line 393
    .line 394
    move-result-wide v0

    .line 395
    const-string p3, "setTime"

    .line 396
    .line 397
    invoke-virtual {v7, p2, p3, v0, v1}, Landroid/widget/RemoteViews;->setLong(ILjava/lang/String;J)V

    .line 398
    .line 399
    .line 400
    goto :goto_5

    .line 401
    :cond_b
    move v9, v11

    .line 402
    :cond_c
    :goto_5
    sget p2, Lcom/ninja/engine/ok$OooO0o0;->OooooOO:I

    .line 403
    .line 404
    if-eqz v9, :cond_d

    .line 405
    .line 406
    const/4 p3, 0x0

    .line 407
    goto :goto_6

    .line 408
    :cond_d
    const/16 p3, 0x8

    .line 409
    .line 410
    :goto_6
    invoke-virtual {v7, p2, p3}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 411
    .line 412
    .line 413
    sget p2, Lcom/ninja/engine/ok$OooO0o0;->OoooOo0:I

    .line 414
    .line 415
    if-eqz p1, :cond_e

    .line 416
    .line 417
    goto :goto_7

    .line 418
    :cond_e
    const/16 v8, 0x8

    .line 419
    .line 420
    :goto_7
    invoke-virtual {v7, p2, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 421
    .line 422
    .line 423
    return-object v7
.end method

.method public OooO0Oo()Landroid/app/Notification;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/ra$OooOOO;->OooO0oo()Landroid/app/Notification;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public final OooO0o()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget v1, Lcom/ninja/engine/ok$OooO0OO;->OooOo0:I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sget v2, Lcom/ninja/engine/ok$OooO0OO;->OooOo0O:I

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget v0, v0, Landroid/content/res/Configuration;->fontScale:F

    .line 26
    .line 27
    const v3, 0x3fa66666    # 1.3f

    .line 28
    .line 29
    .line 30
    const/high16 v4, 0x3f800000    # 1.0f

    .line 31
    .line 32
    invoke-static {v0, v4, v3}, Lcom/ninja/engine/ra$OooOoO0;->OooO0oo(FFF)F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    sub-float/2addr v0, v4

    .line 37
    const v3, 0x3e999998    # 0.29999995f

    .line 38
    .line 39
    .line 40
    div-float/2addr v0, v3

    .line 41
    sub-float/2addr v4, v0

    .line 42
    int-to-float v1, v1

    .line 43
    mul-float v4, v4, v1

    .line 44
    .line 45
    int-to-float v1, v2

    .line 46
    mul-float v0, v0, v1

    .line 47
    .line 48
    add-float/2addr v4, v0

    .line 49
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    return v0
.end method

.method public OooO0o0(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V
    .locals 7
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ra$OooOoO0;->OooOo0(Landroid/widget/RemoteViews;)V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/ninja/engine/ok$OooO0o0;->Ooooo00:I

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 7
    .line 8
    .line 9
    sget v0, Lcom/ninja/engine/ok$OooO0o0;->Ooooo00:I

    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/widget/RemoteViews;->clone()Landroid/widget/RemoteViews;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p1, v0, p2}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 16
    .line 17
    .line 18
    sget p2, Lcom/ninja/engine/ok$OooO0o0;->Ooooo00:I

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, p2, v0}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOoO0;->OooO0o()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    sget v2, Lcom/ninja/engine/ok$OooO0o0;->Ooooo0o:I

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    move-object v1, p1

    .line 34
    invoke-virtual/range {v1 .. v6}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public OooO0oO(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const-string v0, "android.summaryText"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "android.title.big"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "androidx.core.app.extra.COMPAT_TEMPLATE"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final OooOOO(III)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v0, p1}, Landroidx/core/graphics/drawable/IconCompat;->OooOOo0(Landroid/content/Context;I)Landroidx/core/graphics/drawable/IconCompat;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/ra$OooOoO0;->OooOOOo(Landroidx/core/graphics/drawable/IconCompat;II)Landroid/graphics/Bitmap;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public OooOOO0(II)Landroid/graphics/Bitmap;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/ra$OooOoO0;->OooOOO(III)Landroid/graphics/Bitmap;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public OooOOOO(Landroidx/core/graphics/drawable/IconCompat;I)Landroid/graphics/Bitmap;
    .locals 1
    .param p1    # Landroidx/core/graphics/drawable/IconCompat;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/ra$OooOoO0;->OooOOOo(Landroidx/core/graphics/drawable/IconCompat;II)Landroid/graphics/Bitmap;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final OooOOOo(Landroidx/core/graphics/drawable/IconCompat;II)Landroid/graphics/Bitmap;
    .locals 3
    .param p1    # Landroidx/core/graphics/drawable/IconCompat;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroidx/core/graphics/drawable/IconCompat;->OooOoO(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v0, p3

    .line 17
    :goto_0
    if-nez p3, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    :cond_1
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 24
    .line 25
    invoke-static {v0, p3, v1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {p1, v2, v2, v0, p3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 31
    .line 32
    .line 33
    if-eqz p2, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    new-instance v0, Landroid/graphics/PorterDuffColorFilter;

    .line 40
    .line 41
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 42
    .line 43
    invoke-direct {v0, p2, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p3, v0}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    new-instance p2, Landroid/graphics/Canvas;

    .line 50
    .line 51
    invoke-direct {p2, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 55
    .line 56
    .line 57
    return-object v1
.end method

.method public OooOOo()Z
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final OooOOo0(IIII)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    sget v0, Lcom/ninja/engine/ok$OooO0Oo;->OooOOO:I

    .line 2
    .line 3
    if-nez p4, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, v0, p4, p2}, Lcom/ninja/engine/ra$OooOoO0;->OooOOO(III)Landroid/graphics/Bitmap;

    .line 7
    .line 8
    .line 9
    move-result-object p4

    .line 10
    new-instance v0, Landroid/graphics/Canvas;

    .line 11
    .line 12
    invoke-direct {v0, p4}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 16
    .line 17
    iget-object v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-virtual {p1, v1}, Landroid/graphics/drawable/Drawable;->setFilterBitmap(Z)V

    .line 33
    .line 34
    .line 35
    sub-int/2addr p2, p3

    .line 36
    div-int/lit8 p2, p2, 0x2

    .line 37
    .line 38
    add-int/2addr p3, p2

    .line 39
    invoke-virtual {p1, p2, p2, p3, p3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 40
    .line 41
    .line 42
    new-instance p2, Landroid/graphics/PorterDuffColorFilter;

    .line 43
    .line 44
    const/4 p3, -0x1

    .line 45
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 46
    .line 47
    invoke-direct {p2, p3, v1}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 54
    .line 55
    .line 56
    return-object p4
.end method

.method public OooOo(Lcom/ninja/engine/ma;)Landroid/widget/RemoteViews;
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final OooOo0(Landroid/widget/RemoteViews;)V
    .locals 2

    .line 1
    sget v0, Lcom/ninja/engine/ok$OooO0o0;->o0ooOOo:I

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/ninja/engine/ok$OooO0o0;->o00oO0O:I

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 11
    .line 12
    .line 13
    sget v0, Lcom/ninja/engine/ok$OooO0o0;->o00oO0o:I

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public OooOo00()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OooOo0O(Lcom/ninja/engine/ma;)Landroid/widget/RemoteViews;
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public OooOo0o(Lcom/ninja/engine/ma;)Landroid/widget/RemoteViews;
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public OooOoO(Lcom/ninja/engine/ra$OooOOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ra$OooOOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, p0}, Lcom/ninja/engine/ra$OooOOO;->o0OO00O(Lcom/ninja/engine/ra$OooOoO0;)Lcom/ninja/engine/ra$OooOOO;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public OooOoO0(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const-string v0, "android.summaryText"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO0OO:Ljava/lang/CharSequence;

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO0Oo:Z

    .line 17
    .line 18
    :cond_0
    const-string v0, "android.title.big"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO0O0:Ljava/lang/CharSequence;

    .line 25
    .line 26
    return-void
.end method
