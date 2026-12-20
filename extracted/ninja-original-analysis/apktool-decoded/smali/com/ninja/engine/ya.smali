.class public Lcom/ninja/engine/ya;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ma;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ya$OooO0o0;,
        Lcom/ninja/engine/ya$OooO0OO;,
        Lcom/ninja/engine/ya$OooO00o;,
        Lcom/ninja/engine/ya$OooO0O0;,
        Lcom/ninja/engine/ya$OooO0Oo;,
        Lcom/ninja/engine/ya$OooO0o;,
        Lcom/ninja/engine/ya$OooO0oO;,
        Lcom/ninja/engine/ya$OooO0oo;
    }
.end annotation


# instance fields
.field public OooO:Landroid/widget/RemoteViews;

.field public final OooO00o:Landroid/content/Context;

.field public final OooO0O0:Landroid/app/Notification$Builder;

.field public final OooO0OO:Lcom/ninja/engine/ra$OooOOO;

.field public OooO0Oo:Landroid/widget/RemoteViews;

.field public final OooO0o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o0:Landroid/widget/RemoteViews;

.field public final OooO0oO:Landroid/os/Bundle;

.field public OooO0oo:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ra$OooOOO;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v0, Lcom/ninja/engine/ya;->OooO0o:Ljava/util/List;

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iput-object v2, v0, Lcom/ninja/engine/ya;->OooO0oO:Landroid/os/Bundle;

    iput-object v1, v0, Lcom/ninja/engine/ya;->OooO0OO:Lcom/ninja/engine/ra$OooOOO;

    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    iput-object v2, v0, Lcom/ninja/engine/ya;->OooO00o:Landroid/content/Context;

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1a

    if-lt v3, v4, :cond_0

    iget-object v5, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0o0:Ljava/lang/String;

    invoke-static {v2, v5}, Lcom/ninja/engine/ya$OooO0o0;->OooO00o(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Notification$Builder;

    move-result-object v5

    :goto_0
    iput-object v5, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    goto :goto_1

    :cond_0
    new-instance v5, Landroid/app/Notification$Builder;

    iget-object v6, v1, Lcom/ninja/engine/ra$OooOOO;->OooO00o:Landroid/content/Context;

    invoke-direct {v5, v6}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    goto :goto_0

    :goto_1
    iget-object v5, v1, Lcom/ninja/engine/ra$OooOOO;->OoooOO0:Landroid/app/Notification;

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-wide v7, v5, Landroid/app/Notification;->when:J

    invoke-virtual {v6, v7, v8}, Landroid/app/Notification$Builder;->setWhen(J)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->icon:I

    iget v8, v5, Landroid/app/Notification;->iconLevel:I

    invoke-virtual {v6, v7, v8}, Landroid/app/Notification$Builder;->setSmallIcon(II)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v5, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setContent(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v5, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    iget-object v8, v1, Lcom/ninja/engine/ra$OooOOO;->OooO:Landroid/widget/RemoteViews;

    invoke-virtual {v6, v7, v8}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v5, Landroid/app/Notification;->vibrate:[J

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->ledARGB:I

    iget v8, v5, Landroid/app/Notification;->ledOnMS:I

    iget v9, v5, Landroid/app/Notification;->ledOffMS:I

    invoke-virtual {v6, v7, v8, v9}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->flags:I

    const/4 v8, 0x2

    and-int/2addr v7, v8

    const/4 v10, 0x0

    if-eqz v7, :cond_1

    const/4 v7, 0x1

    goto :goto_2

    :cond_1
    const/4 v7, 0x0

    :goto_2
    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->flags:I

    and-int/lit8 v7, v7, 0x8

    if-eqz v7, :cond_2

    const/4 v7, 0x1

    goto :goto_3

    :cond_2
    const/4 v7, 0x0

    :goto_3
    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->flags:I

    and-int/lit8 v7, v7, 0x10

    if-eqz v7, :cond_3

    const/4 v7, 0x1

    goto :goto_4

    :cond_3
    const/4 v7, 0x0

    :goto_4
    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->defaults:I

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0o0:Ljava/lang/CharSequence;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0o:Ljava/lang/CharSequence;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v1, Lcom/ninja/engine/ra$OooOOO;->OooOO0O:Ljava/lang/CharSequence;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setContentInfo(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0oO:Landroid/app/PendingIntent;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v5, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0oo:Landroid/app/PendingIntent;

    iget v11, v5, Landroid/app/Notification;->flags:I

    and-int/lit16 v11, v11, 0x80

    if-eqz v11, :cond_4

    const/4 v11, 0x1

    goto :goto_5

    :cond_4
    const/4 v11, 0x0

    :goto_5
    invoke-virtual {v6, v7, v11}, Landroid/app/Notification$Builder;->setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v1, Lcom/ninja/engine/ra$OooOOO;->OooOO0o:I

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setNumber(I)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v1, Lcom/ninja/engine/ra$OooOOO;->OooOo0:I

    iget v11, v1, Lcom/ninja/engine/ra$OooOOO;->OooOo0O:I

    iget-boolean v12, v1, Lcom/ninja/engine/ra$OooOOO;->OooOo0o:Z

    invoke-virtual {v6, v7, v11, v12}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    const/16 v6, 0x17

    const/4 v7, 0x0

    if-ge v3, v6, :cond_6

    iget-object v2, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v3, v1, Lcom/ninja/engine/ra$OooOOO;->OooOO0:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v3, :cond_5

    move-object v3, v7

    goto :goto_6

    :cond_5
    invoke-virtual {v3}, Landroidx/core/graphics/drawable/IconCompat;->OooOOoo()Landroid/graphics/Bitmap;

    move-result-object v3

    :goto_6
    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$Builder;

    goto :goto_8

    :cond_6
    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v11, v1, Lcom/ninja/engine/ra$OooOOO;->OooOO0:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v11, :cond_7

    move-object v2, v7

    goto :goto_7

    :cond_7
    invoke-virtual {v11, v2}, Landroidx/core/graphics/drawable/IconCompat;->Oooo00O(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    move-result-object v2

    :goto_7
    invoke-static {v3, v2}, Lcom/ninja/engine/ya$OooO0OO;->OooO0O0(Landroid/app/Notification$Builder;Landroid/graphics/drawable/Icon;)Landroid/app/Notification$Builder;

    :goto_8
    iget-object v2, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v3, v1, Lcom/ninja/engine/ra$OooOOO;->OooOOo:Ljava/lang/CharSequence;

    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v2

    iget-boolean v3, v1, Lcom/ninja/engine/ra$OooOOO;->OooOOOO:Z

    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setUsesChronometer(Z)Landroid/app/Notification$Builder;

    move-result-object v2

    iget v3, v1, Lcom/ninja/engine/ra$OooOOO;->OooOOO0:I

    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->OooOOo0:Lcom/ninja/engine/ra$OooOoO0;

    instance-of v3, v2, Lcom/ninja/engine/ra$OooOOOO;

    if-eqz v3, :cond_8

    check-cast v2, Lcom/ninja/engine/ra$OooOOOO;

    invoke-virtual {v2}, Lcom/ninja/engine/ra$OooOOOO;->OooOooO()Ljava/util/ArrayList;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/ra$OooO0O0;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/ya;->OooO0O0(Lcom/ninja/engine/ra$OooO0O0;)V

    goto :goto_9

    :cond_8
    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/ra$OooO0O0;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/ya;->OooO0O0(Lcom/ninja/engine/ra$OooO0O0;)V

    goto :goto_a

    :cond_9
    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    if-eqz v2, :cond_a

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0oO:Landroid/os/Bundle;

    invoke-virtual {v3, v2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    :cond_a
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v3, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0:Landroid/widget/RemoteViews;

    iput-object v3, v0, Lcom/ninja/engine/ya;->OooO0Oo:Landroid/widget/RemoteViews;

    iget-object v3, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0O0:Landroid/widget/RemoteViews;

    iput-object v3, v0, Lcom/ninja/engine/ya;->OooO0o0:Landroid/widget/RemoteViews;

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-boolean v11, v1, Lcom/ninja/engine/ra$OooOOO;->OooOOO:Z

    invoke-virtual {v3, v11}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-boolean v11, v1, Lcom/ninja/engine/ra$OooOOO;->OooOoOO:Z

    invoke-static {v3, v11}, Lcom/ninja/engine/ya$OooO00o;->OooO(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v11, v1, Lcom/ninja/engine/ra$OooOOO;->OooOo:Ljava/lang/String;

    invoke-static {v3, v11}, Lcom/ninja/engine/ya$OooO00o;->OooO0oO(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v11, v1, Lcom/ninja/engine/ra$OooOOO;->OooOoO:Ljava/lang/String;

    invoke-static {v3, v11}, Lcom/ninja/engine/ya$OooO00o;->OooOO0(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-boolean v11, v1, Lcom/ninja/engine/ra$OooOOO;->OooOoO0:Z

    invoke-static {v3, v11}, Lcom/ninja/engine/ya$OooO00o;->OooO0oo(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    iget v3, v1, Lcom/ninja/engine/ra$OooOOO;->OoooO00:I

    iput v3, v0, Lcom/ninja/engine/ya;->OooO0oo:I

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v11, v1, Lcom/ninja/engine/ra$OooOOO;->OooOooO:Ljava/lang/String;

    invoke-static {v3, v11}, Lcom/ninja/engine/ya$OooO0O0;->OooO0O0(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget v11, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo000:I

    invoke-static {v3, v11}, Lcom/ninja/engine/ya$OooO0O0;->OooO0OO(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget v11, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo00O:I

    invoke-static {v3, v11}, Lcom/ninja/engine/ya$OooO0O0;->OooO0o(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v11, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo00o:Landroid/app/Notification;

    invoke-static {v3, v11}, Lcom/ninja/engine/ya$OooO0O0;->OooO0Oo(Landroid/app/Notification$Builder;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v11, v5, Landroid/app/Notification;->sound:Landroid/net/Uri;

    iget-object v12, v5, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    invoke-static {v3, v11, v12}, Lcom/ninja/engine/ya$OooO0O0;->OooO0o0(Landroid/app/Notification$Builder;Landroid/net/Uri;Ljava/lang/Object;)Landroid/app/Notification$Builder;

    const/16 v3, 0x1c

    if-ge v2, v3, :cond_b

    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0OO:Ljava/util/ArrayList;

    invoke-static {v2}, Lcom/ninja/engine/ya;->OooO0oO(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iget-object v11, v1, Lcom/ninja/engine/ra$OooOOO;->OoooOOo:Ljava/util/ArrayList;

    invoke-static {v2, v11}, Lcom/ninja/engine/ya;->OooO0o0(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    goto :goto_b

    :cond_b
    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->OoooOOo:Ljava/util/ArrayList;

    :goto_b
    if-eqz v2, :cond_c

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_c

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    iget-object v12, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-static {v12, v11}, Lcom/ninja/engine/ya$OooO0O0;->OooO00o(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    goto :goto_c

    :cond_c
    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0OO:Landroid/widget/RemoteViews;

    iput-object v2, v0, Lcom/ninja/engine/ya;->OooO:Landroid/widget/RemoteViews;

    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0Oo:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lez v2, :cond_f

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ra$OooOOO;->OooOo00()Landroid/os/Bundle;

    move-result-object v2

    const-string v11, "android.car.EXTENSIONS"

    invoke-virtual {v2, v11}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    if-nez v2, :cond_d

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    :cond_d
    new-instance v12, Landroid/os/Bundle;

    invoke-direct {v12, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    new-instance v13, Landroid/os/Bundle;

    invoke-direct {v13}, Landroid/os/Bundle;-><init>()V

    const/4 v14, 0x0

    :goto_d
    iget-object v15, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0Oo:Ljava/util/ArrayList;

    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    move-result v15

    if-ge v14, v15, :cond_e

    invoke-static {v14}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v15

    iget-object v9, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0Oo:Ljava/util/ArrayList;

    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/ninja/engine/ra$OooO0O0;

    invoke-static {v9}, Lcom/ninja/engine/Aa;->OooOO0(Lcom/ninja/engine/ra$OooO0O0;)Landroid/os/Bundle;

    move-result-object v9

    invoke-virtual {v13, v15, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    add-int/lit8 v14, v14, 0x1

    goto :goto_d

    :cond_e
    const-string v9, "invisible_actions"

    invoke-virtual {v2, v9, v13}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-virtual {v12, v9, v13}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ra$OooOOO;->OooOo00()Landroid/os/Bundle;

    move-result-object v9

    invoke-virtual {v9, v11, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    iget-object v2, v0, Lcom/ninja/engine/ya;->OooO0oO:Landroid/os/Bundle;

    invoke-virtual {v2, v11, v12}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_f
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v2, v6, :cond_10

    iget-object v6, v1, Lcom/ninja/engine/ra$OooOOO;->OoooOOO:Ljava/lang/Object;

    if-eqz v6, :cond_10

    iget-object v9, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-static {v9, v6}, Lcom/ninja/engine/ya$OooO0OO;->OooO0OO(Landroid/app/Notification$Builder;Ljava/lang/Object;)Landroid/app/Notification$Builder;

    :cond_10
    const/16 v6, 0x18

    if-lt v2, v6, :cond_13

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v9, v1, Lcom/ninja/engine/ra$OooOOO;->OooOooo:Landroid/os/Bundle;

    invoke-virtual {v6, v9}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v9, v1, Lcom/ninja/engine/ra$OooOOO;->OooOo00:[Ljava/lang/CharSequence;

    invoke-static {v6, v9}, Lcom/ninja/engine/ya$OooO0Oo;->OooO0o0(Landroid/app/Notification$Builder;[Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    iget-object v6, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0:Landroid/widget/RemoteViews;

    if-eqz v6, :cond_11

    iget-object v9, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-static {v9, v6}, Lcom/ninja/engine/ya$OooO0Oo;->OooO0OO(Landroid/app/Notification$Builder;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    :cond_11
    iget-object v6, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0O0:Landroid/widget/RemoteViews;

    if-eqz v6, :cond_12

    iget-object v9, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-static {v9, v6}, Lcom/ninja/engine/ya$OooO0Oo;->OooO0O0(Landroid/app/Notification$Builder;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    :cond_12
    iget-object v6, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0OO:Landroid/widget/RemoteViews;

    if-eqz v6, :cond_13

    iget-object v9, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-static {v9, v6}, Lcom/ninja/engine/ya$OooO0Oo;->OooO0Oo(Landroid/app/Notification$Builder;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    :cond_13
    if-lt v2, v4, :cond_15

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget v9, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0o:I

    invoke-static {v6, v9}, Lcom/ninja/engine/ya$OooO0o0;->OooO0O0(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v9, v1, Lcom/ninja/engine/ra$OooOOO;->OooOOoo:Ljava/lang/CharSequence;

    invoke-static {v6, v9}, Lcom/ninja/engine/ya$OooO0o0;->OooO0o0(Landroid/app/Notification$Builder;Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v9, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0oO:Ljava/lang/String;

    invoke-static {v6, v9}, Lcom/ninja/engine/ya$OooO0o0;->OooO0o(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-wide v11, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo:J

    invoke-static {v6, v11, v12}, Lcom/ninja/engine/ya$OooO0o0;->OooO0oO(Landroid/app/Notification$Builder;J)Landroid/app/Notification$Builder;

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget v9, v1, Lcom/ninja/engine/ra$OooOOO;->OoooO00:I

    invoke-static {v6, v9}, Lcom/ninja/engine/ya$OooO0o0;->OooO0Oo(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    iget-boolean v6, v1, Lcom/ninja/engine/ra$OooOOO;->OooOoo:Z

    if-eqz v6, :cond_14

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-boolean v9, v1, Lcom/ninja/engine/ra$OooOOO;->OooOoo0:Z

    invoke-static {v6, v9}, Lcom/ninja/engine/ya$OooO0o0;->OooO0OO(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    :cond_14
    iget-object v6, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0o0:Ljava/lang/String;

    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_15

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    move-result-object v6

    invoke-virtual {v6, v10}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v6

    invoke-virtual {v6, v10, v10, v10}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v6

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    :cond_15
    if-lt v2, v3, :cond_16

    iget-object v2, v1, Lcom/ninja/engine/ra$OooOOO;->OooO0OO:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_16

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/Xf;

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-virtual {v3}, Lcom/ninja/engine/Xf;->OooOO0O()Landroid/app/Person;

    move-result-object v3

    invoke-static {v6, v3}, Lcom/ninja/engine/ya$OooO0o;->OooO00o(Landroid/app/Notification$Builder;Landroid/app/Person;)Landroid/app/Notification$Builder;

    goto :goto_e

    :cond_16
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v2, v3, :cond_17

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-boolean v6, v1, Lcom/ninja/engine/ra$OooOOO;->OoooO0O:Z

    invoke-static {v3, v6}, Lcom/ninja/engine/ya$OooO0oO;->OooO00o(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget-object v6, v1, Lcom/ninja/engine/ra$OooOOO;->OoooO:Lcom/ninja/engine/ra$OooOOO0;

    invoke-static {v6}, Lcom/ninja/engine/ra$OooOOO0;->OooOO0O(Lcom/ninja/engine/ra$OooOOO0;)Landroid/app/Notification$BubbleMetadata;

    move-result-object v6

    invoke-static {v3, v6}, Lcom/ninja/engine/ya$OooO0oO;->OooO0O0(Landroid/app/Notification$Builder;Landroid/app/Notification$BubbleMetadata;)Landroid/app/Notification$Builder;

    iget-object v3, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0oo:Lcom/ninja/engine/OOO00O;

    if-eqz v3, :cond_17

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-virtual {v3}, Lcom/ninja/engine/OOO00O;->OooO0OO()Landroid/content/LocusId;

    move-result-object v3

    invoke-static {v6, v3}, Lcom/ninja/engine/ya$OooO0oO;->OooO0Oo(Landroid/app/Notification$Builder;Ljava/lang/Object;)Landroid/app/Notification$Builder;

    :cond_17
    const/16 v3, 0x1f

    if-lt v2, v3, :cond_18

    iget v3, v1, Lcom/ninja/engine/ra$OooOOO;->OoooO0:I

    if-eqz v3, :cond_18

    iget-object v6, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-static {v6, v3}, Lcom/ninja/engine/ya$OooO0oo;->OooO0O0(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    :cond_18
    iget-boolean v1, v1, Lcom/ninja/engine/ra$OooOOO;->o000oOoO:Z

    if-eqz v1, :cond_1b

    iget-object v1, v0, Lcom/ninja/engine/ya;->OooO0OO:Lcom/ninja/engine/ra$OooOOO;

    iget-boolean v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooOoO0:Z

    if-eqz v1, :cond_19

    iput v8, v0, Lcom/ninja/engine/ya;->OooO0oo:I

    goto :goto_f

    :cond_19
    const/4 v1, 0x1

    iput v1, v0, Lcom/ninja/engine/ya;->OooO0oo:I

    :goto_f
    iget-object v1, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-virtual {v1, v7}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    iget-object v1, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-virtual {v1, v7}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    iget v1, v5, Landroid/app/Notification;->defaults:I

    and-int/lit8 v1, v1, -0x4

    iput v1, v5, Landroid/app/Notification;->defaults:I

    iget-object v3, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    invoke-virtual {v3, v1}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    if-lt v2, v4, :cond_1b

    iget-object v1, v0, Lcom/ninja/engine/ya;->OooO0OO:Lcom/ninja/engine/ra$OooOOO;

    iget-object v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooOo:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1a

    iget-object v1, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    const-string v2, "silent"

    invoke-static {v1, v2}, Lcom/ninja/engine/ya$OooO00o;->OooO0oO(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    :cond_1a
    iget-object v1, v0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    iget v2, v0, Lcom/ninja/engine/ya;->OooO0oo:I

    invoke-static {v1, v2}, Lcom/ninja/engine/ya$OooO0o0;->OooO0Oo(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    :cond_1b
    return-void
.end method

.method public static OooO0o0(Ljava/util/List;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .param p0    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    if-nez p1, :cond_1

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_1
    new-instance v0, Lcom/ninja/engine/o00ooooo;

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    add-int/2addr v1, v2

    .line 18
    invoke-direct {v0, v1}, Lcom/ninja/engine/o00ooooo;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o00ooooo;->addAll(Ljava/util/Collection;)Z

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00ooooo;->addAll(Ljava/util/Collection;)Z

    .line 25
    .line 26
    .line 27
    new-instance p0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 30
    .line 31
    .line 32
    return-object p0
.end method

.method public static OooO0oO(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .param p0    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/Xf;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/ninja/engine/Xf;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/ninja/engine/Xf;->OooOO0()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-object v0
.end method


# virtual methods
.method public OooO00o()Landroid/app/Notification$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0O0(Lcom/ninja/engine/ra$OooO0O0;)V
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0o()Landroidx/core/graphics/drawable/IconCompat;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/16 v2, 0x17

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-lt v0, v2, :cond_1

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Landroidx/core/graphics/drawable/IconCompat;->Oooo000()Landroid/graphics/drawable/Icon;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooOO0()Ljava/lang/CharSequence;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO00o()Landroid/app/PendingIntent;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/ya$OooO0OO;->OooO00o(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Landroidx/core/graphics/drawable/IconCompat;->OooOo00()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    const/4 v0, 0x0

    .line 41
    :goto_1
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooOO0()Ljava/lang/CharSequence;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO00o()Landroid/app/PendingIntent;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/ya$OooO00o;->OooO0o0(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_2
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0oO()[Lcom/ninja/engine/yl;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0oO()[Lcom/ninja/engine/yl;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1}, Lcom/ninja/engine/yl;->OooO0Oo([Lcom/ninja/engine/yl;)[Landroid/app/RemoteInput;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    array-length v2, v1

    .line 68
    :goto_3
    if-ge v3, v2, :cond_3

    .line 69
    .line 70
    aget-object v4, v1, v3

    .line 71
    .line 72
    invoke-static {v0, v4}, Lcom/ninja/engine/ya$OooO00o;->OooO0OO(Landroid/app/Notification$Action$Builder;Landroid/app/RemoteInput;)Landroid/app/Notification$Action$Builder;

    .line 73
    .line 74
    .line 75
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_3
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo()Landroid/os/Bundle;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-eqz v1, :cond_4

    .line 83
    .line 84
    new-instance v1, Landroid/os/Bundle;

    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo()Landroid/os/Bundle;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-direct {v1, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 91
    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    new-instance v1, Landroid/os/Bundle;

    .line 95
    .line 96
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 97
    .line 98
    .line 99
    :goto_4
    const-string v2, "android.support.allowGeneratedReplies"

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0O0()Z

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 106
    .line 107
    .line 108
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 109
    .line 110
    const/16 v3, 0x18

    .line 111
    .line 112
    if-lt v2, v3, :cond_5

    .line 113
    .line 114
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0O0()Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    invoke-static {v0, v3}, Lcom/ninja/engine/ya$OooO0Oo;->OooO00o(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 119
    .line 120
    .line 121
    :cond_5
    const-string v3, "android.support.action.semanticAction"

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0oo()I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    invoke-virtual {v1, v3, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    const/16 v3, 0x1c

    .line 131
    .line 132
    if-lt v2, v3, :cond_6

    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0oo()I

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    invoke-static {v0, v3}, Lcom/ninja/engine/ya$OooO0o;->OooO0O0(Landroid/app/Notification$Action$Builder;I)Landroid/app/Notification$Action$Builder;

    .line 139
    .line 140
    .line 141
    :cond_6
    const/16 v3, 0x1d

    .line 142
    .line 143
    if-lt v2, v3, :cond_7

    .line 144
    .line 145
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooOO0o()Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    invoke-static {v0, v3}, Lcom/ninja/engine/ya$OooO0oO;->OooO0OO(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 150
    .line 151
    .line 152
    :cond_7
    const/16 v3, 0x1f

    .line 153
    .line 154
    if-lt v2, v3, :cond_8

    .line 155
    .line 156
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooOO0O()Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    invoke-static {v0, v2}, Lcom/ninja/engine/ya$OooO0oo;->OooO00o(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 161
    .line 162
    .line 163
    :cond_8
    const-string v2, "android.support.action.showsUserInterface"

    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO()Z

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    invoke-virtual {v1, v2, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 170
    .line 171
    .line 172
    invoke-static {v0, v1}, Lcom/ninja/engine/ya$OooO00o;->OooO0O0(Landroid/app/Notification$Action$Builder;Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    .line 173
    .line 174
    .line 175
    iget-object p1, p0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    .line 176
    .line 177
    invoke-static {v0}, Lcom/ninja/engine/ya$OooO00o;->OooO0Oo(Landroid/app/Notification$Action$Builder;)Landroid/app/Notification$Action;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-static {p1, v0}, Lcom/ninja/engine/ya$OooO00o;->OooO00o(Landroid/app/Notification$Builder;Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 182
    .line 183
    .line 184
    return-void
.end method

.method public OooO0OO()Landroid/app/Notification;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ya;->OooO0OO:Lcom/ninja/engine/ra$OooOOO;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/ra$OooOOO;->OooOOo0:Lcom/ninja/engine/ra$OooOoO0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ra$OooOoO0;->OooO0O0(Lcom/ninja/engine/ma;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ra$OooOoO0;->OooOo0o(Lcom/ninja/engine/ma;)Landroid/widget/RemoteViews;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/ya;->OooO0Oo()Landroid/app/Notification;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    :goto_1
    iput-object v1, v2, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/ya;->OooO0OO:Lcom/ninja/engine/ra$OooOOO;

    .line 28
    .line 29
    iget-object v1, v1, Lcom/ninja/engine/ra$OooOOO;->Oooo0:Landroid/widget/RemoteViews;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_3
    :goto_2
    if-eqz v0, :cond_4

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ra$OooOoO0;->OooOo0O(Lcom/ninja/engine/ma;)Landroid/widget/RemoteViews;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_4

    .line 41
    .line 42
    iput-object v1, v2, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 43
    .line 44
    :cond_4
    if-eqz v0, :cond_5

    .line 45
    .line 46
    iget-object v1, p0, Lcom/ninja/engine/ya;->OooO0OO:Lcom/ninja/engine/ra$OooOOO;

    .line 47
    .line 48
    iget-object v1, v1, Lcom/ninja/engine/ra$OooOOO;->OooOOo0:Lcom/ninja/engine/ra$OooOoO0;

    .line 49
    .line 50
    invoke-virtual {v1, p0}, Lcom/ninja/engine/ra$OooOoO0;->OooOo(Lcom/ninja/engine/ma;)Landroid/widget/RemoteViews;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_5

    .line 55
    .line 56
    iput-object v1, v2, Landroid/app/Notification;->headsUpContentView:Landroid/widget/RemoteViews;

    .line 57
    .line 58
    :cond_5
    if-eqz v0, :cond_6

    .line 59
    .line 60
    invoke-static {v2}, Lcom/ninja/engine/ra;->OooOOO(Landroid/app/Notification;)Landroid/os/Bundle;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lcom/ninja/engine/ra$OooOoO0;->OooO00o(Landroid/os/Bundle;)V

    .line 67
    .line 68
    .line 69
    :cond_6
    return-object v2
.end method

.method public OooO0Oo()Landroid/app/Notification;
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/16 v1, 0x18

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    const/4 v3, 0x2

    .line 18
    if-lt v0, v1, :cond_3

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget v1, p0, Lcom/ninja/engine/ya;->OooO0oo:I

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-static {v0}, Lcom/ninja/engine/ya$OooO00o;->OooO0o(Landroid/app/Notification;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget v1, v0, Landroid/app/Notification;->flags:I

    .line 37
    .line 38
    and-int/lit16 v1, v1, 0x200

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget v1, p0, Lcom/ninja/engine/ya;->OooO0oo:I

    .line 43
    .line 44
    if-ne v1, v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lcom/ninja/engine/ya;->OooO0oo(Landroid/app/Notification;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/ya$OooO00o;->OooO0o(Landroid/app/Notification;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    iget v1, v0, Landroid/app/Notification;->flags:I

    .line 56
    .line 57
    and-int/lit16 v1, v1, 0x200

    .line 58
    .line 59
    if-nez v1, :cond_2

    .line 60
    .line 61
    iget v1, p0, Lcom/ninja/engine/ya;->OooO0oo:I

    .line 62
    .line 63
    if-ne v1, v2, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Lcom/ninja/engine/ya;->OooO0oo(Landroid/app/Notification;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    return-object v0

    .line 69
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    .line 70
    .line 71
    iget-object v1, p0, Lcom/ninja/engine/ya;->OooO0oO:Landroid/os/Bundle;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/ninja/engine/ya;->OooO0O0:Landroid/app/Notification$Builder;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object v1, p0, Lcom/ninja/engine/ya;->OooO0Oo:Landroid/widget/RemoteViews;

    .line 83
    .line 84
    if-eqz v1, :cond_4

    .line 85
    .line 86
    iput-object v1, v0, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 87
    .line 88
    :cond_4
    iget-object v1, p0, Lcom/ninja/engine/ya;->OooO0o0:Landroid/widget/RemoteViews;

    .line 89
    .line 90
    if-eqz v1, :cond_5

    .line 91
    .line 92
    iput-object v1, v0, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 93
    .line 94
    :cond_5
    iget-object v1, p0, Lcom/ninja/engine/ya;->OooO:Landroid/widget/RemoteViews;

    .line 95
    .line 96
    if-eqz v1, :cond_6

    .line 97
    .line 98
    iput-object v1, v0, Landroid/app/Notification;->headsUpContentView:Landroid/widget/RemoteViews;

    .line 99
    .line 100
    :cond_6
    iget v1, p0, Lcom/ninja/engine/ya;->OooO0oo:I

    .line 101
    .line 102
    if-eqz v1, :cond_8

    .line 103
    .line 104
    invoke-static {v0}, Lcom/ninja/engine/ya$OooO00o;->OooO0o(Landroid/app/Notification;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-eqz v1, :cond_7

    .line 109
    .line 110
    iget v1, v0, Landroid/app/Notification;->flags:I

    .line 111
    .line 112
    and-int/lit16 v1, v1, 0x200

    .line 113
    .line 114
    if-eqz v1, :cond_7

    .line 115
    .line 116
    iget v1, p0, Lcom/ninja/engine/ya;->OooO0oo:I

    .line 117
    .line 118
    if-ne v1, v3, :cond_7

    .line 119
    .line 120
    invoke-virtual {p0, v0}, Lcom/ninja/engine/ya;->OooO0oo(Landroid/app/Notification;)V

    .line 121
    .line 122
    .line 123
    :cond_7
    invoke-static {v0}, Lcom/ninja/engine/ya$OooO00o;->OooO0o(Landroid/app/Notification;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    if-eqz v1, :cond_8

    .line 128
    .line 129
    iget v1, v0, Landroid/app/Notification;->flags:I

    .line 130
    .line 131
    and-int/lit16 v1, v1, 0x200

    .line 132
    .line 133
    if-nez v1, :cond_8

    .line 134
    .line 135
    iget v1, p0, Lcom/ninja/engine/ya;->OooO0oo:I

    .line 136
    .line 137
    if-ne v1, v2, :cond_8

    .line 138
    .line 139
    invoke-virtual {p0, v0}, Lcom/ninja/engine/ya;->OooO0oo(Landroid/app/Notification;)V

    .line 140
    .line 141
    .line 142
    :cond_8
    return-object v0
.end method

.method public OooO0o()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ya;->OooO00o:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0oo(Landroid/app/Notification;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p1, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 3
    .line 4
    iput-object v0, p1, Landroid/app/Notification;->vibrate:[J

    .line 5
    .line 6
    iget v0, p1, Landroid/app/Notification;->defaults:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, -0x4

    .line 9
    .line 10
    iput v0, p1, Landroid/app/Notification;->defaults:I

    .line 11
    .line 12
    return-void
.end method
