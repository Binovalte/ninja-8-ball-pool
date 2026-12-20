.class public Lcom/ninja/engine/ra$OooOOOO;
.super Lcom/ninja/engine/ra$OooOoO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ra;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOOOO"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ra$OooOOOO$OooO0o0;,
        Lcom/ninja/engine/ra$OooOOOO$OooO0OO;,
        Lcom/ninja/engine/ra$OooOOOO$OooO0o;,
        Lcom/ninja/engine/ra$OooOOOO$OooO0O0;,
        Lcom/ninja/engine/ra$OooOOOO$OooO0Oo;,
        Lcom/ninja/engine/ra$OooOOOO$OooO00o;,
        Lcom/ninja/engine/ra$OooOOOO$OooO0oO;
    }
.end annotation


# static fields
.field public static final OooOOOO:Ljava/lang/String; = "androidx.core.app.NotificationCompat$CallStyle"

.field public static final OooOOOo:I = 0x0

.field public static final OooOOo:I = 0x2

.field public static final OooOOo0:I = 0x1

.field public static final OooOOoo:I = 0x3

.field public static final OooOo00:Ljava/lang/String; = "key_action_priority"


# instance fields
.field public OooO:Landroid/app/PendingIntent;

.field public OooO0o:Lcom/ninja/engine/Xf;

.field public OooO0o0:I

.field public OooO0oO:Landroid/app/PendingIntent;

.field public OooO0oo:Landroid/app/PendingIntent;

.field public OooOO0:Z

.field public OooOO0O:Ljava/lang/Integer;

.field public OooOO0o:Ljava/lang/Integer;

.field public OooOOO:Ljava/lang/CharSequence;

.field public OooOOO0:Landroidx/core/graphics/drawable/IconCompat;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOoO0;-><init>()V

    return-void
.end method

.method public constructor <init>(ILcom/ninja/engine/Xf;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)V
    .locals 1
    .param p2    # Lcom/ninja/engine/Xf;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p5    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOoO0;-><init>()V

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iput p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o0:I

    iput-object p2, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    iput-object p5, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oO:Landroid/app/PendingIntent;

    iput-object p4, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oo:Landroid/app/PendingIntent;

    iput-object p3, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO:Landroid/app/PendingIntent;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "person must have a non-empty a name"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lcom/ninja/engine/ra$OooOOO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ra$OooOOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOoO0;-><init>()V

    invoke-virtual {p0, p1}, Lcom/ninja/engine/ra$OooOoO0;->OooOoO(Lcom/ninja/engine/ra$OooOOO;)V

    return-void
.end method

.method public static OooOoOO(Lcom/ninja/engine/Xf;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOOO;
    .locals 7
    .param p0    # Lcom/ninja/engine/Xf;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/ra$OooOOOO;

    .line 2
    .line 3
    const-string v0, "declineIntent is required"

    .line 4
    .line 5
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const-string v0, "answerIntent is required"

    .line 9
    .line 10
    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, v6

    .line 16
    move-object v2, p0

    .line 17
    move-object v4, p1

    .line 18
    move-object v5, p2

    .line 19
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/ra$OooOOOO;-><init>(ILcom/ninja/engine/Xf;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)V

    .line 20
    .line 21
    .line 22
    return-object v6
.end method

.method public static OooOoo(Lcom/ninja/engine/Xf;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOOO;
    .locals 7
    .param p0    # Lcom/ninja/engine/Xf;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/ra$OooOOOO;

    .line 2
    .line 3
    const-string v0, "hangUpIntent is required"

    .line 4
    .line 5
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const-string v0, "answerIntent is required"

    .line 9
    .line 10
    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    const/4 v4, 0x0

    .line 15
    move-object v0, v6

    .line 16
    move-object v2, p0

    .line 17
    move-object v3, p1

    .line 18
    move-object v5, p2

    .line 19
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/ra$OooOOOO;-><init>(ILcom/ninja/engine/Xf;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)V

    .line 20
    .line 21
    .line 22
    return-object v6
.end method

.method public static OooOoo0(Lcom/ninja/engine/Xf;Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOOO;
    .locals 7
    .param p0    # Lcom/ninja/engine/Xf;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/ra$OooOOOO;

    .line 2
    .line 3
    const-string v0, "hangUpIntent is required"

    .line 4
    .line 5
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v1, 0x2

    .line 11
    move-object v0, v6

    .line 12
    move-object v2, p0

    .line 13
    move-object v3, p1

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/ra$OooOOOO;-><init>(ILcom/ninja/engine/Xf;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)V

    .line 15
    .line 16
    .line 17
    return-object v6
.end method


# virtual methods
.method public OooO00o(Landroid/os/Bundle;)V
    .locals 3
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
    invoke-super {p0, p1}, Lcom/ninja/engine/ra$OooOoO0;->OooO00o(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "android.callType"

    .line 5
    .line 6
    iget v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o0:I

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    const-string v0, "android.callIsVideo"

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0:Z

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v2, 0x1c

    .line 25
    .line 26
    if-lt v1, v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooOO0O()Landroid/app/Person;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOOOO$OooO0o0;->OooO0O0(Landroid/app/Person;)Landroid/os/Parcelable;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v1, "android.callPerson"

    .line 37
    .line 38
    :goto_0
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const-string v1, "android.callPersonCompat"

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooOOO0()Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOOO0:Landroidx/core/graphics/drawable/IconCompat;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 54
    .line 55
    const/16 v2, 0x17

    .line 56
    .line 57
    if-lt v1, v2, :cond_2

    .line 58
    .line 59
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 60
    .line 61
    iget-object v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroidx/core/graphics/drawable/IconCompat;->Oooo00O(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOOOO$OooO0OO;->OooO00o(Landroid/graphics/drawable/Icon;)Landroid/os/Parcelable;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const-string v1, "android.verificationIcon"

    .line 72
    .line 73
    :goto_2
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 74
    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_2
    const-string v1, "android.verificationIconCompat"

    .line 78
    .line 79
    invoke-virtual {v0}, Landroidx/core/graphics/drawable/IconCompat;->OooOooo()Landroid/os/Bundle;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    :goto_3
    const-string v0, "android.verificationText"

    .line 85
    .line 86
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOOO:Ljava/lang/CharSequence;

    .line 87
    .line 88
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 89
    .line 90
    .line 91
    const-string v0, "android.answerIntent"

    .line 92
    .line 93
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oO:Landroid/app/PendingIntent;

    .line 94
    .line 95
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 96
    .line 97
    .line 98
    const-string v0, "android.declineIntent"

    .line 99
    .line 100
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oo:Landroid/app/PendingIntent;

    .line 101
    .line 102
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 103
    .line 104
    .line 105
    const-string v0, "android.hangUpIntent"

    .line 106
    .line 107
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO:Landroid/app/PendingIntent;

    .line 108
    .line 109
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0O:Ljava/lang/Integer;

    .line 113
    .line 114
    if-eqz v0, :cond_4

    .line 115
    .line 116
    const-string v1, "android.answerColor"

    .line 117
    .line 118
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 123
    .line 124
    .line 125
    :cond_4
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0o:Ljava/lang/Integer;

    .line 126
    .line 127
    if-eqz v0, :cond_5

    .line 128
    .line 129
    const-string v1, "android.declineColor"

    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 136
    .line 137
    .line 138
    :cond_5
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/ma;)V
    .locals 4
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_7

    .line 7
    .line 8
    iget v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o0:I

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    if-eq v0, v1, :cond_2

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x3

    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    const-string v0, "NotifCompat"

    .line 20
    .line 21
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v1, "Unrecognized call type in CallStyle: "

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o0:I

    .line 38
    .line 39
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooOO0O()Landroid/app/Person;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO:Landroid/app/PendingIntent;

    .line 54
    .line 55
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oO:Landroid/app/PendingIntent;

    .line 56
    .line 57
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/ra$OooOOOO$OooO0o;->OooO0OO(Landroid/app/Person;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)Landroid/app/Notification$CallStyle;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooOO0O()Landroid/app/Person;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO:Landroid/app/PendingIntent;

    .line 69
    .line 70
    invoke-static {v0, v1}, Lcom/ninja/engine/ra$OooOOOO$OooO0o;->OooO0O0(Landroid/app/Person;Landroid/app/PendingIntent;)Landroid/app/Notification$CallStyle;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooOO0O()Landroid/app/Person;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oo:Landroid/app/PendingIntent;

    .line 82
    .line 83
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oO:Landroid/app/PendingIntent;

    .line 84
    .line 85
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/ra$OooOOOO$OooO0o;->OooO00o(Landroid/app/Person;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)Landroid/app/Notification$CallStyle;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    :cond_3
    :goto_0
    if-eqz v2, :cond_e

    .line 90
    .line 91
    invoke-interface {p1}, Lcom/ninja/engine/ma;->OooO00o()Landroid/app/Notification$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-static {v2, p1}, Lcom/ninja/engine/ua;->OooO00o(Landroid/app/Notification$CallStyle;Landroid/app/Notification$Builder;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0O:Ljava/lang/Integer;

    .line 99
    .line 100
    if-eqz p1, :cond_4

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    invoke-static {v2, p1}, Lcom/ninja/engine/ra$OooOOOO$OooO0o;->OooO0Oo(Landroid/app/Notification$CallStyle;I)Landroid/app/Notification$CallStyle;

    .line 107
    .line 108
    .line 109
    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0o:Ljava/lang/Integer;

    .line 110
    .line 111
    if-eqz p1, :cond_5

    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    invoke-static {v2, p1}, Lcom/ninja/engine/ra$OooOOOO$OooO0o;->OooO0o(Landroid/app/Notification$CallStyle;I)Landroid/app/Notification$CallStyle;

    .line 118
    .line 119
    .line 120
    :cond_5
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOOO:Ljava/lang/CharSequence;

    .line 121
    .line 122
    invoke-static {v2, p1}, Lcom/ninja/engine/ra$OooOOOO$OooO0o;->OooO(Landroid/app/Notification$CallStyle;Ljava/lang/CharSequence;)Landroid/app/Notification$CallStyle;

    .line 123
    .line 124
    .line 125
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOOO0:Landroidx/core/graphics/drawable/IconCompat;

    .line 126
    .line 127
    if-eqz p1, :cond_6

    .line 128
    .line 129
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 130
    .line 131
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 132
    .line 133
    invoke-virtual {p1, v0}, Landroidx/core/graphics/drawable/IconCompat;->Oooo00O(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-static {v2, p1}, Lcom/ninja/engine/ra$OooOOOO$OooO0o;->OooO0oo(Landroid/app/Notification$CallStyle;Landroid/graphics/drawable/Icon;)Landroid/app/Notification$CallStyle;

    .line 138
    .line 139
    .line 140
    :cond_6
    iget-boolean p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0:Z

    .line 141
    .line 142
    invoke-static {v2, p1}, Lcom/ninja/engine/ra$OooOOOO$OooO0o;->OooO0oO(Landroid/app/Notification$CallStyle;Z)Landroid/app/Notification$CallStyle;

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_7
    invoke-interface {p1}, Lcom/ninja/engine/ma;->OooO00o()Landroid/app/Notification$Builder;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    .line 151
    .line 152
    if-eqz v1, :cond_8

    .line 153
    .line 154
    invoke-virtual {v1}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    goto :goto_1

    .line 159
    :cond_8
    move-object v1, v2

    .line 160
    :goto_1
    invoke-virtual {p1, v1}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 161
    .line 162
    .line 163
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 164
    .line 165
    iget-object v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    .line 166
    .line 167
    if-eqz v1, :cond_9

    .line 168
    .line 169
    const-string v3, "android.text"

    .line 170
    .line 171
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-eqz v1, :cond_9

    .line 176
    .line 177
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 178
    .line 179
    iget-object v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    .line 180
    .line 181
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    :cond_9
    if-nez v2, :cond_a

    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOOOO;->OooOooo()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    :cond_a
    invoke-virtual {p1, v2}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 192
    .line 193
    .line 194
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    .line 195
    .line 196
    if-eqz v1, :cond_d

    .line 197
    .line 198
    const/16 v2, 0x17

    .line 199
    .line 200
    if-lt v0, v2, :cond_b

    .line 201
    .line 202
    invoke-virtual {v1}, Lcom/ninja/engine/Xf;->OooO0Oo()Landroidx/core/graphics/drawable/IconCompat;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    if-eqz v1, :cond_b

    .line 207
    .line 208
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    .line 209
    .line 210
    invoke-virtual {v1}, Lcom/ninja/engine/Xf;->OooO0Oo()Landroidx/core/graphics/drawable/IconCompat;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 215
    .line 216
    iget-object v2, v2, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 217
    .line 218
    invoke-virtual {v1, v2}, Landroidx/core/graphics/drawable/IconCompat;->Oooo00O(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-static {p1, v1}, Lcom/ninja/engine/ra$OooOOOO$OooO0OO;->OooO0OO(Landroid/app/Notification$Builder;Landroid/graphics/drawable/Icon;)V

    .line 223
    .line 224
    .line 225
    :cond_b
    const/16 v1, 0x1c

    .line 226
    .line 227
    if-lt v0, v1, :cond_c

    .line 228
    .line 229
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    .line 230
    .line 231
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooOO0O()Landroid/app/Person;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-static {p1, v0}, Lcom/ninja/engine/ra$OooOOOO$OooO0o0;->OooO00o(Landroid/app/Notification$Builder;Landroid/app/Person;)Landroid/app/Notification$Builder;

    .line 236
    .line 237
    .line 238
    goto :goto_2

    .line 239
    :cond_c
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    .line 240
    .line 241
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooO0oO()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-static {p1, v0}, Lcom/ninja/engine/ra$OooOOOO$OooO0O0;->OooO00o(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 246
    .line 247
    .line 248
    :cond_d
    :goto_2
    const-string v0, "call"

    .line 249
    .line 250
    invoke-static {p1, v0}, Lcom/ninja/engine/ra$OooOOOO$OooO0O0;->OooO0O0(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 251
    .line 252
    .line 253
    :cond_e
    :goto_3
    return-void
.end method

.method public OooOOo()Z
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooOo00()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-string v0, "androidx.core.app.NotificationCompat$CallStyle"

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoO0(Landroid/os/Bundle;)V
    .locals 3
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
    invoke-super {p0, p1}, Lcom/ninja/engine/ra$OooOoO0;->OooOoO0(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "android.callType"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o0:I

    .line 11
    .line 12
    const-string v0, "android.callIsVideo"

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput-boolean v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0:Z

    .line 19
    .line 20
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    const/16 v1, 0x1c

    .line 23
    .line 24
    if-lt v0, v1, :cond_0

    .line 25
    .line 26
    const-string v1, "android.callPerson"

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, Lcom/ninja/engine/qa;->OooO00o(Ljava/lang/Object;)Landroid/app/Person;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Lcom/ninja/engine/Xf;->OooO00o(Landroid/app/Person;)Lcom/ninja/engine/Xf;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :goto_0
    iput-object v1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o:Lcom/ninja/engine/Xf;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    const-string v1, "android.callPersonCompat"

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {v1}, Lcom/ninja/engine/Xf;->OooO0O0(Landroid/os/Bundle;)Lcom/ninja/engine/Xf;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    :goto_1
    const/16 v1, 0x17

    .line 67
    .line 68
    if-lt v0, v1, :cond_2

    .line 69
    .line 70
    const-string v0, "android.verificationIcon"

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0}, Lcom/ninja/engine/ta;->OooO00o(Ljava/lang/Object;)Landroid/graphics/drawable/Icon;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-static {v0}, Landroidx/core/graphics/drawable/IconCompat;->OooO0oO(Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    :goto_2
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOOO0:Landroidx/core/graphics/drawable/IconCompat;

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_2
    const-string v0, "android.verificationIconCompat"

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_3

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {v0}, Landroidx/core/graphics/drawable/IconCompat;->OooO0o0(Landroid/os/Bundle;)Landroidx/core/graphics/drawable/IconCompat;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    goto :goto_2

    .line 110
    :cond_3
    :goto_3
    const-string v0, "android.verificationText"

    .line 111
    .line 112
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOOO:Ljava/lang/CharSequence;

    .line 117
    .line 118
    const-string v0, "android.answerIntent"

    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Landroid/app/PendingIntent;

    .line 125
    .line 126
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oO:Landroid/app/PendingIntent;

    .line 127
    .line 128
    const-string v0, "android.declineIntent"

    .line 129
    .line 130
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Landroid/app/PendingIntent;

    .line 135
    .line 136
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oo:Landroid/app/PendingIntent;

    .line 137
    .line 138
    const-string v0, "android.hangUpIntent"

    .line 139
    .line 140
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Landroid/app/PendingIntent;

    .line 145
    .line 146
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO:Landroid/app/PendingIntent;

    .line 147
    .line 148
    const-string v0, "android.answerColor"

    .line 149
    .line 150
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    const/4 v2, 0x0

    .line 155
    if-eqz v1, :cond_4

    .line 156
    .line 157
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    goto :goto_4

    .line 166
    :cond_4
    move-object v0, v2

    .line 167
    :goto_4
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0O:Ljava/lang/Integer;

    .line 168
    .line 169
    const-string v0, "android.declineColor"

    .line 170
    .line 171
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-eqz v1, :cond_5

    .line 176
    .line 177
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    :cond_5
    iput-object v2, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0o:Ljava/lang/Integer;

    .line 186
    .line 187
    return-void
.end method

.method public OooOooO()Ljava/util/ArrayList;
    .locals 7
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x14
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/ra$OooO0O0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOOOO;->Oooo0()Lcom/ninja/engine/ra$OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOOOO;->Oooo00o()Lcom/ninja/engine/ra$OooO0O0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO0O0:Ljava/util/ArrayList;

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    const/4 v4, 0x2

    .line 24
    if-eqz v0, :cond_4

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_4

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    check-cast v5, Lcom/ninja/engine/ra$OooO0O0;

    .line 41
    .line 42
    invoke-virtual {v5}, Lcom/ninja/engine/ra$OooO0O0;->OooOO0o()Z

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-eqz v6, :cond_1

    .line 47
    .line 48
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p0, v5}, Lcom/ninja/engine/ra$OooOOOO;->Oooo000(Lcom/ninja/engine/ra$OooO0O0;)Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_2

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    if-le v4, v3, :cond_3

    .line 60
    .line 61
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    add-int/lit8 v4, v4, -0x1

    .line 65
    .line 66
    :cond_3
    :goto_1
    if-eqz v1, :cond_0

    .line 67
    .line 68
    if-ne v4, v3, :cond_0

    .line 69
    .line 70
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    add-int/lit8 v4, v4, -0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    if-eqz v1, :cond_5

    .line 77
    .line 78
    if-lt v4, v3, :cond_5

    .line 79
    .line 80
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :cond_5
    return-object v2
.end method

.method public final OooOooo()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0o0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget v1, Lcom/ninja/engine/ok$OooO0oo;->OooO0oO:I

    .line 23
    .line 24
    :goto_0
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 30
    .line 31
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget v1, Lcom/ninja/engine/ok$OooO0oo;->OooO0o:I

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 41
    .line 42
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sget v1, Lcom/ninja/engine/ok$OooO0oo;->OooO0o0:I

    .line 49
    .line 50
    goto :goto_0
.end method

.method public final Oooo0()Lcom/ninja/engine/ra$OooO0O0;
    .locals 6
    .annotation build Lcom/ninja/engine/am;
        value = 0x14
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v1, Lcom/ninja/engine/ok$OooO0Oo;->OooO0o0:I

    .line 2
    .line 3
    iget-object v5, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oo:Landroid/app/PendingIntent;

    .line 4
    .line 5
    if-nez v5, :cond_0

    .line 6
    .line 7
    sget v2, Lcom/ninja/engine/ok$OooO0oo;->OooO0Oo:I

    .line 8
    .line 9
    iget-object v3, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0o:Ljava/lang/Integer;

    .line 10
    .line 11
    sget v4, Lcom/ninja/engine/ok$OooO0O0;->OooO0Oo:I

    .line 12
    .line 13
    iget-object v5, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO:Landroid/app/PendingIntent;

    .line 14
    .line 15
    :goto_0
    move-object v0, p0

    .line 16
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/ra$OooOOOO;->Oooo00O(IILjava/lang/Integer;ILandroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooO0O0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_0
    sget v2, Lcom/ninja/engine/ok$OooO0oo;->OooO0OO:I

    .line 22
    .line 23
    iget-object v3, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0o:Ljava/lang/Integer;

    .line 24
    .line 25
    sget v4, Lcom/ninja/engine/ok$OooO0O0;->OooO0Oo:I

    .line 26
    .line 27
    goto :goto_0
.end method

.method public final Oooo000(Lcom/ninja/engine/ra$OooO0O0;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "key_action_priority"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method

.method public final Oooo00O(IILjava/lang/Integer;ILandroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooO0O0;
    .locals 2
    .annotation build Lcom/ninja/engine/am;
        value = 0x14
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    iget-object p3, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 4
    .line 5
    iget-object p3, p3, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {p3, p4}, Lcom/ninja/engine/oO0O0oO;->OooO0oO(Landroid/content/Context;I)I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    :cond_0
    new-instance p4, Landroid/text/SpannableStringBuilder;

    .line 16
    .line 17
    invoke-direct {p4}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p4, p2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 33
    .line 34
    .line 35
    new-instance p2, Landroid/text/style/ForegroundColorSpan;

    .line 36
    .line 37
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    invoke-direct {p2, p3}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    const/16 v0, 0x12

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {p4, p2, v1, p3, v0}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 52
    .line 53
    .line 54
    new-instance p2, Lcom/ninja/engine/ra$OooO0O0$OooO00o;

    .line 55
    .line 56
    iget-object p3, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 57
    .line 58
    iget-object p3, p3, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 59
    .line 60
    invoke-static {p3, p1}, Landroidx/core/graphics/drawable/IconCompat;->OooOOo0(Landroid/content/Context;I)Landroidx/core/graphics/drawable/IconCompat;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-direct {p2, p1, p4, p5}, Lcom/ninja/engine/ra$OooO0O0$OooO00o;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2}, Lcom/ninja/engine/ra$OooO0O0$OooO00o;->OooO0OO()Lcom/ninja/engine/ra$OooO0O0;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo()Landroid/os/Bundle;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    const-string p3, "key_action_priority"

    .line 76
    .line 77
    const/4 p4, 0x1

    .line 78
    invoke-virtual {p2, p3, p4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 79
    .line 80
    .line 81
    return-object p1
.end method

.method public final Oooo00o()Lcom/ninja/engine/ra$OooO0O0;
    .locals 8
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x14
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ok$OooO0Oo;->OooO0OO:I

    .line 2
    .line 3
    sget v1, Lcom/ninja/engine/ok$OooO0Oo;->OooO00o:I

    .line 4
    .line 5
    iget-object v7, p0, Lcom/ninja/engine/ra$OooOOOO;->OooO0oO:Landroid/app/PendingIntent;

    .line 6
    .line 7
    if-nez v7, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_3

    .line 11
    :cond_0
    iget-boolean v2, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0:Z

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    move v3, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    move v3, v1

    .line 18
    :goto_0
    if-eqz v2, :cond_2

    .line 19
    .line 20
    sget v0, Lcom/ninja/engine/ok$OooO0oo;->OooO0O0:I

    .line 21
    .line 22
    :goto_1
    move v4, v0

    .line 23
    goto :goto_2

    .line 24
    :cond_2
    sget v0, Lcom/ninja/engine/ok$OooO0oo;->OooO00o:I

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :goto_2
    iget-object v5, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0O:Ljava/lang/Integer;

    .line 28
    .line 29
    sget v6, Lcom/ninja/engine/ok$OooO0O0;->OooO0OO:I

    .line 30
    .line 31
    move-object v2, p0

    .line 32
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/ra$OooOOOO;->Oooo00O(IILjava/lang/Integer;ILandroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooO0O0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_3
    return-object v0
.end method

.method public Oooo0O0(I)Lcom/ninja/engine/ra$OooOOOO;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0O:Ljava/lang/Integer;

    .line 6
    .line 7
    return-object p0
.end method

.method public Oooo0OO(I)Lcom/ninja/engine/ra$OooOOOO;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0o:Ljava/lang/Integer;

    .line 6
    .line 7
    return-object p0
.end method

.method public Oooo0o(Landroid/graphics/Bitmap;)Lcom/ninja/engine/ra$OooOOOO;
    .locals 0
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p1}, Landroidx/core/graphics/drawable/IconCompat;->OooOOO0(Landroid/graphics/Bitmap;)Landroidx/core/graphics/drawable/IconCompat;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOOO0:Landroidx/core/graphics/drawable/IconCompat;

    .line 6
    .line 7
    return-object p0
.end method

.method public Oooo0o0(Z)Lcom/ninja/engine/ra$OooOOOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOO0:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo0oO(Landroid/graphics/drawable/Icon;)Lcom/ninja/engine/ra$OooOOOO;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Icon;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Landroidx/core/graphics/drawable/IconCompat;->OooO0oO(Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOOO0:Landroidx/core/graphics/drawable/IconCompat;

    .line 10
    .line 11
    return-object p0
.end method

.method public Oooo0oo(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOOOO;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOOO;->OooOOO:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method
