.class public Lcom/ninja/engine/ra$OooOo0;
.super Lcom/ninja/engine/ra$OooOoO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ra;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOo0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ra$OooOo0$OooO0Oo;,
        Lcom/ninja/engine/ra$OooOo0$OooO0OO;,
        Lcom/ninja/engine/ra$OooOo0$OooO00o;,
        Lcom/ninja/engine/ra$OooOo0$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOO0:Ljava/lang/String; = "androidx.core.app.NotificationCompat$MessagingStyle"

.field public static final OooOO0O:I = 0x19


# instance fields
.field public OooO:Ljava/lang/Boolean;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/ra$OooOo0$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0o0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/ra$OooOo0$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oO:Lcom/ninja/engine/Xf;

.field public OooO0oo:Ljava/lang/CharSequence;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOoO0;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/Xf;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Xf;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOoO0;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    invoke-virtual {p1}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oO:Lcom/ninja/engine/Xf;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "User\'s name must not be empty."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/ra$OooOoO0;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    new-instance v0, Lcom/ninja/engine/Xf$OooO0OO;

    invoke-direct {v0}, Lcom/ninja/engine/Xf$OooO0OO;-><init>()V

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Xf$OooO0OO;->OooO0o(Ljava/lang/CharSequence;)Lcom/ninja/engine/Xf$OooO0OO;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/Xf$OooO0OO;->OooO00o()Lcom/ninja/engine/Xf;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oO:Lcom/ninja/engine/Xf;

    return-void
.end method

.method public static OooOooo(Landroid/app/Notification;)Lcom/ninja/engine/ra$OooOo0;
    .locals 1
    .param p0    # Landroid/app/Notification;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ra$OooOoO0;->OooOOoo(Landroid/app/Notification;)Lcom/ninja/engine/ra$OooOoO0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/ninja/engine/ra$OooOo0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/ninja/engine/ra$OooOo0;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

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

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/ra$OooOoO0;->OooO00o(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oO:Lcom/ninja/engine/Xf;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "android.selfDisplayName"

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oO:Lcom/ninja/engine/Xf;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooOOO0()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "android.messagingStyleUser"

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "android.hiddenConversationTitle"

    .line 27
    .line 28
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO:Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    const-string v0, "android.conversationTitle"

    .line 46
    .line 47
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 48
    .line 49
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO00o(Ljava/util/List;)[Landroid/os/Bundle;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const-string v1, "android.messages"

    .line 67
    .line 68
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    .line 80
    .line 81
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO00o(Ljava/util/List;)[Landroid/os/Bundle;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const-string v1, "android.messages.historic"

    .line 86
    .line 87
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO:Ljava/lang/Boolean;

    .line 91
    .line 92
    if-eqz v0, :cond_3

    .line 93
    .line 94
    const-string v1, "android.isGroupConversation"

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 101
    .line 102
    .line 103
    :cond_3
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/ma;)V
    .locals 7
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOo0;->Oooo0o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/ra$OooOo0;->OoooO00(Z)Lcom/ninja/engine/ra$OooOo0;

    .line 6
    .line 7
    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x18

    .line 11
    .line 12
    if-lt v0, v1, :cond_6

    .line 13
    .line 14
    const/16 v1, 0x1c

    .line 15
    .line 16
    if-lt v0, v1, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oO:Lcom/ninja/engine/Xf;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooOO0O()Landroid/app/Person;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOo0$OooO0OO;->OooO00o(Landroid/app/Person;)Landroid/app/Notification$MessagingStyle;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oO:Lcom/ninja/engine/Xf;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOo0$OooO00o;->OooO0O0(Ljava/lang/CharSequence;)Landroid/app/Notification$MessagingStyle;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_1

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/ninja/engine/wa;->OooO00o(Ljava/lang/Object;)Landroid/app/Notification$MessagingStyle;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v3}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooOO0o()Landroid/app/Notification$MessagingStyle$Message;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-static {v4, v3}, Lcom/ninja/engine/ra$OooOo0$OooO00o;->OooO00o(Landroid/app/Notification$MessagingStyle;Landroid/app/Notification$MessagingStyle$Message;)Landroid/app/Notification$MessagingStyle;

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 70
    .line 71
    const/16 v3, 0x1a

    .line 72
    .line 73
    if-lt v2, v3, :cond_2

    .line 74
    .line 75
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    .line 76
    .line 77
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_2

    .line 86
    .line 87
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;

    .line 92
    .line 93
    invoke-static {v0}, Lcom/ninja/engine/wa;->OooO00o(Ljava/lang/Object;)Landroid/app/Notification$MessagingStyle;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-virtual {v3}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooOO0o()Landroid/app/Notification$MessagingStyle$Message;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-static {v4, v3}, Lcom/ninja/engine/ra$OooOo0$OooO0O0;->OooO00o(Landroid/app/Notification$MessagingStyle;Landroid/app/Notification$MessagingStyle$Message;)Landroid/app/Notification$MessagingStyle;

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOo0;->OooO:Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-nez v2, :cond_3

    .line 112
    .line 113
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 114
    .line 115
    if-lt v2, v1, :cond_4

    .line 116
    .line 117
    :cond_3
    invoke-static {v0}, Lcom/ninja/engine/wa;->OooO00o(Ljava/lang/Object;)Landroid/app/Notification$MessagingStyle;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    iget-object v3, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 122
    .line 123
    invoke-static {v2, v3}, Lcom/ninja/engine/ra$OooOo0$OooO00o;->OooO0OO(Landroid/app/Notification$MessagingStyle;Ljava/lang/CharSequence;)Landroid/app/Notification$MessagingStyle;

    .line 124
    .line 125
    .line 126
    :cond_4
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 127
    .line 128
    if-lt v2, v1, :cond_5

    .line 129
    .line 130
    invoke-static {v0}, Lcom/ninja/engine/wa;->OooO00o(Ljava/lang/Object;)Landroid/app/Notification$MessagingStyle;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOo0;->OooO:Ljava/lang/Boolean;

    .line 135
    .line 136
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    invoke-static {v1, v2}, Lcom/ninja/engine/ra$OooOo0$OooO0OO;->OooO0O0(Landroid/app/Notification$MessagingStyle;Z)Landroid/app/Notification$MessagingStyle;

    .line 141
    .line 142
    .line 143
    :cond_5
    invoke-interface {p1}, Lcom/ninja/engine/ma;->OooO00o()Landroid/app/Notification$Builder;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {v0, p1}, Landroid/app/Notification$Style;->setBuilder(Landroid/app/Notification$Builder;)V

    .line 148
    .line 149
    .line 150
    goto/16 :goto_a

    .line 151
    .line 152
    :cond_6
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOo0;->Oooo000()Lcom/ninja/engine/ra$OooOo0$OooO0Oo;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 157
    .line 158
    if-eqz v1, :cond_7

    .line 159
    .line 160
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO:Ljava/lang/Boolean;

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    if-eqz v1, :cond_7

    .line 167
    .line 168
    invoke-interface {p1}, Lcom/ninja/engine/ma;->OooO00o()Landroid/app/Notification$Builder;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 173
    .line 174
    :goto_3
    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 175
    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_7
    if-eqz v0, :cond_8

    .line 179
    .line 180
    invoke-interface {p1}, Lcom/ninja/engine/ma;->OooO00o()Landroid/app/Notification$Builder;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    const-string v2, ""

    .line 185
    .line 186
    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO0oO()Lcom/ninja/engine/Xf;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    if-eqz v1, :cond_8

    .line 194
    .line 195
    invoke-interface {p1}, Lcom/ninja/engine/ma;->OooO00o()Landroid/app/Notification$Builder;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v0}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO0oO()Lcom/ninja/engine/Xf;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-virtual {v2}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    goto :goto_3

    .line 208
    :cond_8
    :goto_4
    if-eqz v0, :cond_a

    .line 209
    .line 210
    invoke-interface {p1}, Lcom/ninja/engine/ma;->OooO00o()Landroid/app/Notification$Builder;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 215
    .line 216
    if-eqz v2, :cond_9

    .line 217
    .line 218
    invoke-virtual {p0, v0}, Lcom/ninja/engine/ra$OooOo0;->Oooo0oo(Lcom/ninja/engine/ra$OooOo0$OooO0Oo;)Ljava/lang/CharSequence;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    goto :goto_5

    .line 223
    :cond_9
    invoke-virtual {v0}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO()Ljava/lang/CharSequence;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    :goto_5
    invoke-virtual {v1, v0}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 228
    .line 229
    .line 230
    :cond_a
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 231
    .line 232
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 233
    .line 234
    .line 235
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 236
    .line 237
    const/4 v2, 0x1

    .line 238
    const/4 v3, 0x0

    .line 239
    if-nez v1, :cond_c

    .line 240
    .line 241
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOo0;->Oooo0o0()Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    if-eqz v1, :cond_b

    .line 246
    .line 247
    goto :goto_6

    .line 248
    :cond_b
    const/4 v1, 0x0

    .line 249
    goto :goto_7

    .line 250
    :cond_c
    :goto_6
    const/4 v1, 0x1

    .line 251
    :goto_7
    iget-object v4, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 252
    .line 253
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    sub-int/2addr v4, v2

    .line 258
    :goto_8
    if-ltz v4, :cond_f

    .line 259
    .line 260
    iget-object v5, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 261
    .line 262
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    check-cast v5, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;

    .line 267
    .line 268
    if-eqz v1, :cond_d

    .line 269
    .line 270
    invoke-virtual {p0, v5}, Lcom/ninja/engine/ra$OooOo0;->Oooo0oo(Lcom/ninja/engine/ra$OooOo0$OooO0Oo;)Ljava/lang/CharSequence;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    goto :goto_9

    .line 275
    :cond_d
    invoke-virtual {v5}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO()Ljava/lang/CharSequence;

    .line 276
    .line 277
    .line 278
    move-result-object v5

    .line 279
    :goto_9
    iget-object v6, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 280
    .line 281
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 282
    .line 283
    .line 284
    move-result v6

    .line 285
    sub-int/2addr v6, v2

    .line 286
    if-eq v4, v6, :cond_e

    .line 287
    .line 288
    const-string v6, "\n"

    .line 289
    .line 290
    invoke-virtual {v0, v3, v6}, Landroid/text/SpannableStringBuilder;->insert(ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 291
    .line 292
    .line 293
    :cond_e
    invoke-virtual {v0, v3, v5}, Landroid/text/SpannableStringBuilder;->insert(ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 294
    .line 295
    .line 296
    add-int/lit8 v4, v4, -0x1

    .line 297
    .line 298
    goto :goto_8

    .line 299
    :cond_f
    invoke-interface {p1}, Lcom/ninja/engine/ma;->OooO00o()Landroid/app/Notification$Builder;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    new-instance v1, Landroid/app/Notification$BigTextStyle;

    .line 304
    .line 305
    invoke-direct {v1, p1}, Landroid/app/Notification$BigTextStyle;-><init>(Landroid/app/Notification$Builder;)V

    .line 306
    .line 307
    .line 308
    const/4 p1, 0x0

    .line 309
    invoke-virtual {v1, p1}, Landroid/app/Notification$BigTextStyle;->setBigContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$BigTextStyle;

    .line 310
    .line 311
    .line 312
    move-result-object p1

    .line 313
    invoke-virtual {p1, v0}, Landroid/app/Notification$BigTextStyle;->bigText(Ljava/lang/CharSequence;)Landroid/app/Notification$BigTextStyle;

    .line 314
    .line 315
    .line 316
    :goto_a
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
    invoke-super {p0, p1}, Lcom/ninja/engine/ra$OooOoO0;->OooO0oO(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "android.messagingStyleUser"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "android.selfDisplayName"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "android.conversationTitle"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "android.hiddenConversationTitle"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v0, "android.messages"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "android.messages.historic"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v0, "android.isGroupConversation"

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void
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
    const-string v0, "androidx.core.app.NotificationCompat$MessagingStyle"

    .line 2
    .line 3
    return-object v0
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
    invoke-super {p0, p1}, Lcom/ninja/engine/ra$OooOoO0;->OooOoO0(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    const-string v0, "android.messagingStyleUser"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lcom/ninja/engine/Xf;->OooO0O0(Landroid/os/Bundle;)Lcom/ninja/engine/Xf;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oO:Lcom/ninja/engine/Xf;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    new-instance v0, Lcom/ninja/engine/Xf$OooO0OO;

    .line 29
    .line 30
    invoke-direct {v0}, Lcom/ninja/engine/Xf$OooO0OO;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v1, "android.selfDisplayName"

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Xf$OooO0OO;->OooO0o(Ljava/lang/CharSequence;)Lcom/ninja/engine/Xf$OooO0OO;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/ninja/engine/Xf$OooO0OO;->OooO00o()Lcom/ninja/engine/Xf;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    goto :goto_0

    .line 48
    :goto_1
    const-string v0, "android.conversationTitle"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 55
    .line 56
    if-nez v0, :cond_1

    .line 57
    .line 58
    const-string v0, "android.hiddenConversationTitle"

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 65
    .line 66
    :cond_1
    const-string v0, "android.messages"

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;)[Landroid/os/Parcelable;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 75
    .line 76
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO0o([Landroid/os/Parcelable;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 81
    .line 82
    .line 83
    :cond_2
    const-string v0, "android.messages.historic"

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;)[Landroid/os/Parcelable;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-eqz v0, :cond_3

    .line 90
    .line 91
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    .line 92
    .line 93
    invoke-static {v0}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO0o([Landroid/os/Parcelable;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    :cond_3
    const-string v0, "android.isGroupConversation"

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_4

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO:Ljava/lang/Boolean;

    .line 117
    .line 118
    :cond_4
    return-void
.end method

.method public OooOoOO(Lcom/ninja/engine/ra$OooOo0$OooO0Oo;)Lcom/ninja/engine/ra$OooOo0;
    .locals 1
    .param p1    # Lcom/ninja/engine/ra$OooOo0$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/16 v0, 0x19

    .line 15
    .line 16
    if-le p1, v0, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-object p0
.end method

.method public OooOoo(Ljava/lang/CharSequence;JLcom/ninja/engine/Xf;)Lcom/ninja/engine/ra$OooOo0;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Xf;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;-><init>(Ljava/lang/CharSequence;JLcom/ninja/engine/Xf;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/ninja/engine/ra$OooOo0;->OooOoo0(Lcom/ninja/engine/ra$OooOo0$OooO0Oo;)Lcom/ninja/engine/ra$OooOo0;

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public OooOoo0(Lcom/ninja/engine/ra$OooOo0$OooO0Oo;)Lcom/ninja/engine/ra$OooOo0;
    .locals 1
    .param p1    # Lcom/ninja/engine/ra$OooOo0$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/16 v0, 0x19

    .line 15
    .line 16
    if-le p1, v0, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-object p0
.end method

.method public OooOooO(Ljava/lang/CharSequence;JLjava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOo0;
    .locals 3
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;

    .line 4
    .line 5
    new-instance v2, Lcom/ninja/engine/Xf$OooO0OO;

    .line 6
    .line 7
    invoke-direct {v2}, Lcom/ninja/engine/Xf$OooO0OO;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, p4}, Lcom/ninja/engine/Xf$OooO0OO;->OooO0o(Ljava/lang/CharSequence;)Lcom/ninja/engine/Xf$OooO0OO;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    invoke-virtual {p4}, Lcom/ninja/engine/Xf$OooO0OO;->OooO00o()Lcom/ninja/engine/Xf;

    .line 15
    .line 16
    .line 17
    move-result-object p4

    .line 18
    invoke-direct {v1, p1, p2, p3, p4}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;-><init>(Ljava/lang/CharSequence;JLcom/ninja/engine/Xf;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/16 p2, 0x19

    .line 31
    .line 32
    if-le p1, p2, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    invoke-interface {p1, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :cond_0
    return-object p0
.end method

.method public Oooo(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooOo0;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo0()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/ra$OooOo0$OooO0Oo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Oooo000()Lcom/ninja/engine/ra$OooOo0$OooO0Oo;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    :goto_0
    if-ltz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO0oO()Lcom/ninja/engine/Xf;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO0oO()Lcom/ninja/engine/Xf;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 52
    .line 53
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    add-int/lit8 v1, v1, -0x1

    .line 58
    .line 59
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;

    .line 64
    .line 65
    return-object v0

    .line 66
    :cond_2
    const/4 v0, 0x0

    .line 67
    return-object v0
.end method

.method public Oooo00O()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo00o()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/ra$OooOo0$OooO0Oo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo0O0()Lcom/ninja/engine/Xf;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oO:Lcom/ninja/engine/Xf;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo0OO()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oO:Lcom/ninja/engine/Xf;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Oooo0o()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 13
    .line 14
    const/16 v2, 0x1c

    .line 15
    .line 16
    if-ge v0, v2, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO:Ljava/lang/Boolean;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oo:Ljava/lang/CharSequence;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    :cond_0
    return v1

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO:Ljava/lang/Boolean;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    :cond_2
    return v1
.end method

.method public final Oooo0o0()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    sub-int/2addr v0, v1

    .line 9
    :goto_0
    if-ltz v0, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0o0:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO0oO()Lcom/ninja/engine/Xf;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO0oO()Lcom/ninja/engine/Xf;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    return v1

    .line 36
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v0, 0x0

    .line 40
    return v0
.end method

.method public final Oooo0oO(I)Landroid/text/style/TextAppearanceSpan;
    .locals 7
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v6, Landroid/text/style/TextAppearanceSpan;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    move-object v0, v6

    .line 12
    invoke-direct/range {v0 .. v5}, Landroid/text/style/TextAppearanceSpan;-><init>(Ljava/lang/String;IILandroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    .line 13
    .line 14
    .line 15
    return-object v6
.end method

.method public final Oooo0oo(Lcom/ninja/engine/ra$OooOo0$OooO0Oo;)Ljava/lang/CharSequence;
    .locals 7
    .param p1    # Lcom/ninja/engine/ra$OooOo0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {}, Lcom/ninja/engine/o0OOO0O0;->OooO0OO()Lcom/ninja/engine/o0OOO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroid/text/SpannableStringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO0oO()Lcom/ninja/engine/Xf;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, ""

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    move-object v2, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO0oO()Lcom/ninja/engine/Xf;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    :goto_0
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    const/high16 v5, -0x1000000

    .line 33
    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOo0;->OooO0oO:Lcom/ninja/engine/Xf;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/ninja/engine/Xf;->OooO0o()Ljava/lang/CharSequence;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget-object v4, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 43
    .line 44
    invoke-virtual {v4}, Lcom/ninja/engine/ra$OooOOO;->OooOOo()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    iget-object v4, p0, Lcom/ninja/engine/ra$OooOoO0;->OooO00o:Lcom/ninja/engine/ra$OooOOO;

    .line 51
    .line 52
    invoke-virtual {v4}, Lcom/ninja/engine/ra$OooOOO;->OooOOo()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    :cond_1
    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0OOO0O0;->OooOOO0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v1, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v5}, Lcom/ninja/engine/ra$OooOo0;->Oooo0oO(I)Landroid/text/style/TextAppearanceSpan;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v1}, Landroid/text/SpannableStringBuilder;->length()I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    sub-int/2addr v5, v2

    .line 76
    invoke-virtual {v1}, Landroid/text/SpannableStringBuilder;->length()I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    const/16 v6, 0x21

    .line 81
    .line 82
    invoke-virtual {v1, v4, v5, v2, v6}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO()Ljava/lang/CharSequence;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-nez v2, :cond_2

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooOo0$OooO0Oo;->OooO()Ljava/lang/CharSequence;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    :goto_1
    const-string p1, "  "

    .line 97
    .line 98
    invoke-virtual {v1, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {v0, v3}, Lcom/ninja/engine/o0OOO0O0;->OooOOO0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {p1, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 107
    .line 108
    .line 109
    return-object v1
.end method

.method public OoooO00(Z)Lcom/ninja/engine/ra$OooOo0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOo0;->OooO:Ljava/lang/Boolean;

    .line 6
    .line 7
    return-object p0
.end method
