.class public final Lcom/ninja/engine/ra$OooOoOO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ra$OooOOo;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ra;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooOoOO"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ra$OooOoOO$OooO00o;,
        Lcom/ninja/engine/ra$OooOoOO$OooO0O0;,
        Lcom/ninja/engine/ra$OooOoOO$OooO0OO;,
        Lcom/ninja/engine/ra$OooOoOO$OooO0Oo;
    }
.end annotation


# static fields
.field public static final OooOOOO:I = -0x1

.field public static final OooOOOo:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOOo:I = 0x2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOOo0:I = 0x1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOOoo:I = 0x3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOo:Ljava/lang/String; = "android.wearable.EXTENSIONS"

.field public static final OooOo0:I = 0x5
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOo00:I = 0x4
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOo0O:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOo0o:I = -0x1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOoO:Ljava/lang/String; = "flags"

.field public static final OooOoO0:Ljava/lang/String; = "actions"

.field public static final OooOoOO:Ljava/lang/String; = "displayIntent"

.field public static final OooOoo:Ljava/lang/String; = "background"

.field public static final OooOoo0:Ljava/lang/String; = "pages"

.field public static final OooOooO:Ljava/lang/String; = "contentIcon"

.field public static final OooOooo:Ljava/lang/String; = "contentIconGravity"

.field public static final Oooo:I = 0x8

.field public static final Oooo0:Ljava/lang/String; = "gravity"

.field public static final Oooo000:Ljava/lang/String; = "contentActionIndex"

.field public static final Oooo00O:Ljava/lang/String; = "customSizePreset"

.field public static final Oooo00o:Ljava/lang/String; = "customContentHeight"

.field public static final Oooo0O0:Ljava/lang/String; = "hintScreenTimeout"

.field public static final Oooo0OO:Ljava/lang/String; = "dismissalId"

.field public static final Oooo0o:I = 0x1

.field public static final Oooo0o0:Ljava/lang/String; = "bridgeTag"

.field public static final Oooo0oO:I = 0x2

.field public static final Oooo0oo:I = 0x4

.field public static final OoooO:I = 0x1

.field public static final OoooO0:I = 0x20

.field public static final OoooO00:I = 0x10

.field public static final OoooO0O:I = 0x40

.field public static final OoooOO0:I = 0x800005

.field public static final o000oOoO:I = 0x50


# instance fields
.field public OooO:I

.field public OooO00o:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/ra$OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0O0:I

.field public OooO0OO:Landroid/app/PendingIntent;

.field public OooO0Oo:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/app/Notification;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o:I

.field public OooO0o0:Landroid/graphics/Bitmap;

.field public OooO0oO:I

.field public OooO0oo:I

.field public OooOO0:I

.field public OooOO0O:I

.field public OooOO0o:I

.field public OooOOO:Ljava/lang/String;

.field public OooOOO0:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    const/4 v0, 0x1

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    const v0, 0x800005

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oO:I

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oo:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO:I

    const/16 v0, 0x50

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0O:I

    return-void
.end method

.method public constructor <init>(Landroid/app/Notification;)V
    .locals 10
    .param p1    # Landroid/app/Notification;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    const/4 v0, 0x1

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    const v1, 0x800005

    iput v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oO:I

    const/4 v2, -0x1

    iput v2, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oo:I

    const/4 v3, 0x0

    iput v3, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO:I

    const/16 v4, 0x50

    iput v4, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0O:I

    invoke-static {p1}, Lcom/ninja/engine/ra;->OooOOO(Landroid/app/Notification;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string v5, "android.wearable.EXTENSIONS"

    invoke-virtual {p1, v5}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_4

    const-string v5, "actions"

    invoke-virtual {p1, v5}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v5

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    new-array v7, v6, [Lcom/ninja/engine/ra$OooO0O0;

    const/4 v8, 0x0

    :goto_1
    if-ge v8, v6, :cond_1

    invoke-static {v5, v8}, Lcom/ninja/engine/ra$OooOoOO$OooO00o;->OooO0o0(Ljava/util/ArrayList;I)Lcom/ninja/engine/ra$OooO0O0;

    move-result-object v9

    aput-object v9, v7, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_1
    iget-object v5, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    invoke-static {v5, v7}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    :cond_2
    const-string v5, "flags"

    invoke-virtual {p1, v5, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    const-string v0, "displayIntent"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Landroid/app/PendingIntent;

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0OO:Landroid/app/PendingIntent;

    const-string v0, "pages"

    invoke-static {p1, v0}, Lcom/ninja/engine/ra;->OooOo0(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/app/Notification;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v5, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    invoke-static {v5, v0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    :cond_3
    const-string v0, "background"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o0:Landroid/graphics/Bitmap;

    const-string v0, "contentIcon"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o:I

    const-string v0, "contentIconGravity"

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oO:I

    const-string v0, "contentActionIndex"

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oo:I

    const-string v0, "customSizePreset"

    invoke-virtual {p1, v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO:I

    const-string v0, "customContentHeight"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0:I

    const-string v0, "gravity"

    invoke-virtual {p1, v0, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0O:I

    const-string v0, "hintScreenTimeout"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0o:I

    const-string v0, "dismissalId"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO0:Ljava/lang/String;

    const-string v0, "bridgeTag"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO:Ljava/lang/String;

    :cond_4
    return-void
.end method

.method public static OooO(Lcom/ninja/engine/ra$OooO0O0;)Landroid/app/Notification$Action;
    .locals 6
    .annotation build Lcom/ninja/engine/am;
        value = 0x14
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0o()Landroidx/core/graphics/drawable/IconCompat;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v1}, Landroidx/core/graphics/drawable/IconCompat;->Oooo000()Landroid/graphics/drawable/Icon;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooOO0()Ljava/lang/CharSequence;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO00o()Landroid/app/PendingIntent;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-static {v1, v3, v4}, Lcom/ninja/engine/ra$OooOoOO$OooO0O0;->OooO00o(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0o()Landroidx/core/graphics/drawable/IconCompat;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {v1}, Landroidx/core/graphics/drawable/IconCompat;->OooOo0o()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    const/4 v4, 0x2

    .line 44
    if-ne v3, v4, :cond_2

    .line 45
    .line 46
    invoke-virtual {v1}, Landroidx/core/graphics/drawable/IconCompat;->OooOo00()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    const/4 v1, 0x0

    .line 52
    :goto_1
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooOO0()Ljava/lang/CharSequence;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO00o()Landroid/app/PendingIntent;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-static {v1, v3, v4}, Lcom/ninja/engine/ra$OooOoOO$OooO00o;->OooO0Oo(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    :goto_2
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo()Landroid/os/Bundle;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-eqz v3, :cond_3

    .line 69
    .line 70
    new-instance v3, Landroid/os/Bundle;

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo()Landroid/os/Bundle;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-direct {v3, v4}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 77
    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    new-instance v3, Landroid/os/Bundle;

    .line 81
    .line 82
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 83
    .line 84
    .line 85
    :goto_3
    const-string v4, "android.support.allowGeneratedReplies"

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0O0()Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    invoke-virtual {v3, v4, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 92
    .line 93
    .line 94
    const/16 v4, 0x18

    .line 95
    .line 96
    if-lt v0, v4, :cond_4

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0O0()Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-static {v1, v4}, Lcom/ninja/engine/ra$OooOoOO$OooO0OO;->OooO00o(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 103
    .line 104
    .line 105
    :cond_4
    const/16 v4, 0x1f

    .line 106
    .line 107
    if-lt v0, v4, :cond_5

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooOO0O()Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-static {v1, v0}, Lcom/ninja/engine/ra$OooOoOO$OooO0Oo;->OooO00o(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 114
    .line 115
    .line 116
    :cond_5
    invoke-static {v1, v3}, Lcom/ninja/engine/ra$OooOoOO$OooO00o;->OooO00o(Landroid/app/Notification$Action$Builder;Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0oO()[Lcom/ninja/engine/yl;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    if-eqz p0, :cond_6

    .line 124
    .line 125
    invoke-static {p0}, Lcom/ninja/engine/yl;->OooO0Oo([Lcom/ninja/engine/yl;)[Landroid/app/RemoteInput;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    array-length v0, p0

    .line 130
    :goto_4
    if-ge v2, v0, :cond_6

    .line 131
    .line 132
    aget-object v3, p0, v2

    .line 133
    .line 134
    invoke-static {v1, v3}, Lcom/ninja/engine/ra$OooOoOO$OooO00o;->OooO0O0(Landroid/app/Notification$Action$Builder;Landroid/app/RemoteInput;)Landroid/app/Notification$Action$Builder;

    .line 135
    .line 136
    .line 137
    add-int/lit8 v2, v2, 0x1

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_6
    invoke-static {v1}, Lcom/ninja/engine/ra$OooOoOO$OooO00o;->OooO0OO(Landroid/app/Notification$Action$Builder;)Landroid/app/Notification$Action;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/ra$OooOOO;)Lcom/ninja/engine/ra$OooOOO;
    .locals 4
    .param p1    # Lcom/ninja/engine/ra$OooOOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Lcom/ninja/engine/ra$OooO0O0;

    .line 42
    .line 43
    invoke-static {v3}, Lcom/ninja/engine/ra$OooOoOO;->OooO(Lcom/ninja/engine/ra$OooO0O0;)Landroid/app/Notification$Action;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const-string v2, "actions"

    .line 52
    .line 53
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    if-eq v1, v2, :cond_2

    .line 60
    .line 61
    const-string v2, "flags"

    .line 62
    .line 63
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 64
    .line 65
    .line 66
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0OO:Landroid/app/PendingIntent;

    .line 67
    .line 68
    if-eqz v1, :cond_3

    .line 69
    .line 70
    const-string v2, "displayIntent"

    .line 71
    .line 72
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_4

    .line 82
    .line 83
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    new-array v2, v2, [Landroid/app/Notification;

    .line 90
    .line 91
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    check-cast v1, [Landroid/os/Parcelable;

    .line 96
    .line 97
    const-string v2, "pages"

    .line 98
    .line 99
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 100
    .line 101
    .line 102
    :cond_4
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o0:Landroid/graphics/Bitmap;

    .line 103
    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    const-string v2, "background"

    .line 107
    .line 108
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 109
    .line 110
    .line 111
    :cond_5
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o:I

    .line 112
    .line 113
    if-eqz v1, :cond_6

    .line 114
    .line 115
    const-string v2, "contentIcon"

    .line 116
    .line 117
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 118
    .line 119
    .line 120
    :cond_6
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oO:I

    .line 121
    .line 122
    const v2, 0x800005

    .line 123
    .line 124
    .line 125
    if-eq v1, v2, :cond_7

    .line 126
    .line 127
    const-string v2, "contentIconGravity"

    .line 128
    .line 129
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 130
    .line 131
    .line 132
    :cond_7
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oo:I

    .line 133
    .line 134
    const/4 v2, -0x1

    .line 135
    if-eq v1, v2, :cond_8

    .line 136
    .line 137
    const-string v2, "contentActionIndex"

    .line 138
    .line 139
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 140
    .line 141
    .line 142
    :cond_8
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO:I

    .line 143
    .line 144
    if-eqz v1, :cond_9

    .line 145
    .line 146
    const-string v2, "customSizePreset"

    .line 147
    .line 148
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 149
    .line 150
    .line 151
    :cond_9
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0:I

    .line 152
    .line 153
    if-eqz v1, :cond_a

    .line 154
    .line 155
    const-string v2, "customContentHeight"

    .line 156
    .line 157
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 158
    .line 159
    .line 160
    :cond_a
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0O:I

    .line 161
    .line 162
    const/16 v2, 0x50

    .line 163
    .line 164
    if-eq v1, v2, :cond_b

    .line 165
    .line 166
    const-string v2, "gravity"

    .line 167
    .line 168
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 169
    .line 170
    .line 171
    :cond_b
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0o:I

    .line 172
    .line 173
    if-eqz v1, :cond_c

    .line 174
    .line 175
    const-string v2, "hintScreenTimeout"

    .line 176
    .line 177
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 178
    .line 179
    .line 180
    :cond_c
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO0:Ljava/lang/String;

    .line 181
    .line 182
    if-eqz v1, :cond_d

    .line 183
    .line 184
    const-string v2, "dismissalId"

    .line 185
    .line 186
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    :cond_d
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO:Ljava/lang/String;

    .line 190
    .line 191
    if-eqz v1, :cond_e

    .line 192
    .line 193
    const-string v2, "bridgeTag"

    .line 194
    .line 195
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    :cond_e
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooOOO;->OooOo00()Landroid/os/Bundle;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    const-string v2, "android.wearable.EXTENSIONS"

    .line 203
    .line 204
    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 205
    .line 206
    .line 207
    return-object p1
.end method

.method public OooO0O0(Lcom/ninja/engine/ra$OooO0O0;)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .param p1    # Lcom/ninja/engine/ra$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0OO(Ljava/util/List;)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/ra$OooO0O0;",
            ">;)",
            "Lcom/ninja/engine/ra$OooOoOO;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0Oo(Landroid/app/Notification;)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .param p1    # Landroid/app/Notification;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0o()Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0o0(Ljava/util/List;)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/app/Notification;",
            ">;)",
            "Lcom/ninja/engine/ra$OooOoOO;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0oO()Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0oo()Lcom/ninja/engine/ra$OooOoOO;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ra$OooOoOO;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/ra$OooOoOO;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 11
    .line 12
    .line 13
    iput-object v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    .line 14
    .line 15
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 16
    .line 17
    iput v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0OO:Landroid/app/PendingIntent;

    .line 20
    .line 21
    iput-object v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooO0OO:Landroid/app/PendingIntent;

    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o0:Landroid/graphics/Bitmap;

    .line 33
    .line 34
    iput-object v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o0:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o:I

    .line 37
    .line 38
    iput v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o:I

    .line 39
    .line 40
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oO:I

    .line 41
    .line 42
    iput v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oO:I

    .line 43
    .line 44
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oo:I

    .line 45
    .line 46
    iput v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oo:I

    .line 47
    .line 48
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO:I

    .line 49
    .line 50
    iput v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooO:I

    .line 51
    .line 52
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0:I

    .line 53
    .line 54
    iput v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0:I

    .line 55
    .line 56
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0O:I

    .line 57
    .line 58
    iput v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0O:I

    .line 59
    .line 60
    iget v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0o:I

    .line 61
    .line 62
    iput v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0o:I

    .line 63
    .line 64
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO0:Ljava/lang/String;

    .line 65
    .line 66
    iput-object v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO0:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO:Ljava/lang/String;

    .line 69
    .line 70
    iput-object v1, v0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO:Ljava/lang/String;

    .line 71
    .line 72
    return-object v0
.end method

.method public OooOO0()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/ra$OooO0O0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0O()Landroid/graphics/Bitmap;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o0:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0o()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOO0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOO()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOo()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    return v1
.end method

.method public OooOOo()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOo0()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOoo()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x40

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooOo0()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0O:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOo00()Landroid/app/PendingIntent;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0OO:Landroid/app/PendingIntent;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo0O()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x20

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooOo0o()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooOoO()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOoO0()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooOoOO()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooOoo()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x8

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooOoo0()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/app/Notification;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0Oo:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOooO(Landroid/graphics/Bitmap;)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o0:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOooo(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo(Z)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOoOO;->Oooo0oO(IZ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public Oooo0(Z)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOoOO;->Oooo0oO(IZ)V

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public Oooo000(I)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oo:I

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo00O(I)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0o:I

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo00o(I)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0oO:I

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo0O0(I)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0:I

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo0OO(I)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO:I

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo0o(Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0OO:Landroid/app/PendingIntent;

    .line 2
    .line 3
    return-object p0
.end method

.method public Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOOO0:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final Oooo0oO(IZ)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget p2, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 4
    .line 5
    or-int/2addr p1, p2

    .line 6
    :goto_0
    iput p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget p2, p0, Lcom/ninja/engine/ra$OooOoOO;->OooO0O0:I

    .line 10
    .line 11
    not-int p1, p1

    .line 12
    and-int/2addr p1, p2

    .line 13
    goto :goto_0

    .line 14
    :goto_1
    return-void
.end method

.method public Oooo0oo(I)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0O:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OoooO(I)Lcom/ninja/engine/ra$OooOoOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOoOO;->OooOO0o:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OoooO0(Z)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/16 v0, 0x40

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOoOO;->Oooo0oO(IZ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OoooO00(Z)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOoOO;->Oooo0oO(IZ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OoooO0O(Z)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOoOO;->Oooo0oO(IZ)V

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public OoooOO0(Z)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOoOO;->Oooo0oO(IZ)V

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooOoOO;->OooO0oo()Lcom/ninja/engine/ra$OooOoOO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public o000oOoO(Z)Lcom/ninja/engine/ra$OooOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOoOO;->Oooo0oO(IZ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
