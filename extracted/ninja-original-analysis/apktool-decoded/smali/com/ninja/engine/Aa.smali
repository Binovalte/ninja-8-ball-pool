.class public Lcom/ninja/engine/Aa;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO:Ljava/lang/String; = "dataOnlyRemoteInputs"

.field public static final OooO00o:Ljava/lang/String; = "NotificationCompat"

.field public static final OooO0O0:Ljava/lang/String; = "android.support.dataRemoteInputs"

.field public static final OooO0OO:Ljava/lang/String; = "android.support.allowGeneratedReplies"

.field public static final OooO0Oo:Ljava/lang/String; = "icon"

.field public static final OooO0o:Ljava/lang/String; = "actionIntent"

.field public static final OooO0o0:Ljava/lang/String; = "title"

.field public static final OooO0oO:Ljava/lang/String; = "extras"

.field public static final OooO0oo:Ljava/lang/String; = "remoteInputs"

.field public static final OooOO0:Ljava/lang/String; = "resultKey"

.field public static final OooOO0O:Ljava/lang/String; = "label"

.field public static final OooOO0o:Ljava/lang/String; = "choices"

.field public static final OooOOO:Ljava/lang/String; = "allowedDataTypes"

.field public static final OooOOO0:Ljava/lang/String; = "allowFreeFormInput"

.field public static final OooOOOO:Ljava/lang/String; = "semanticAction"

.field public static final OooOOOo:Ljava/lang/String; = "showsUserInterface"

.field public static OooOOo:Ljava/lang/reflect/Field;

.field public static final OooOOo0:Ljava/lang/Object;

.field public static OooOOoo:Z

.field public static OooOo:Ljava/lang/reflect/Field;

.field public static OooOo0:Ljava/lang/reflect/Field;

.field public static final OooOo00:Ljava/lang/Object;

.field public static OooOo0O:Ljava/lang/reflect/Field;

.field public static OooOo0o:Ljava/lang/reflect/Field;

.field public static OooOoO0:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/Aa;->OooOOo0:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/Aa;->OooOo00:Ljava/lang/Object;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Bundle;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;)[Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, [Landroid/os/Bundle;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    array-length v1, v0

    .line 13
    const-class v2, [Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-static {v0, v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;ILjava/lang/Class;)[Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, [Landroid/os/Bundle;

    .line 20
    .line 21
    invoke-virtual {p0, p1, v0}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_1
    :goto_0
    check-cast v0, [Landroid/os/Bundle;

    .line 26
    .line 27
    return-object v0
.end method

.method public static OooO00o(Ljava/util/List;)Landroid/util/SparseArray;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/os/Bundle;",
            ">;)",
            "Landroid/util/SparseArray<",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v0, :cond_2

    .line 8
    .line 9
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    check-cast v3, Landroid/os/Bundle;

    .line 14
    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    new-instance v1, Landroid/util/SparseArray;

    .line 20
    .line 21
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-virtual {v1, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    return-object v1
.end method

.method public static OooO0O0()Z
    .locals 3

    .line 1
    sget-boolean v0, Lcom/ninja/engine/Aa;->OooOoO0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    :try_start_0
    sget-object v1, Lcom/ninja/engine/Aa;->OooOo0:Ljava/lang/reflect/Field;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    const-string v1, "android.app.Notification$Action"

    .line 13
    .line 14
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "icon"

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sput-object v2, Lcom/ninja/engine/Aa;->OooOo0O:Ljava/lang/reflect/Field;

    .line 25
    .line 26
    const-string v2, "title"

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    sput-object v2, Lcom/ninja/engine/Aa;->OooOo0o:Ljava/lang/reflect/Field;

    .line 33
    .line 34
    const-string v2, "actionIntent"

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    sput-object v1, Lcom/ninja/engine/Aa;->OooOo:Ljava/lang/reflect/Field;

    .line 41
    .line 42
    const-class v1, Landroid/app/Notification;

    .line 43
    .line 44
    const-string v2, "actions"

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    sput-object v1, Lcom/ninja/engine/Aa;->OooOo0:Ljava/lang/reflect/Field;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catch_0
    sput-boolean v0, Lcom/ninja/engine/Aa;->OooOoO0:Z

    .line 57
    .line 58
    :cond_1
    :goto_0
    sget-boolean v1, Lcom/ninja/engine/Aa;->OooOoO0:Z

    .line 59
    .line 60
    xor-int/2addr v0, v1

    .line 61
    return v0
.end method

.method public static OooO0OO(Landroid/os/Bundle;)Lcom/ninja/engine/yl;
    .locals 9

    .line 1
    const-string v0, "allowedDataTypes"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v8, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    invoke-interface {v8, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance v0, Lcom/ninja/engine/yl;

    .line 35
    .line 36
    const-string v1, "resultKey"

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const-string v1, "label"

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const-string v1, "choices"

    .line 49
    .line 50
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getCharSequenceArray(Ljava/lang/String;)[Ljava/lang/CharSequence;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    const-string v1, "allowFreeFormInput"

    .line 55
    .line 56
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    const-string v1, "extras"

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    const/4 v6, 0x0

    .line 67
    move-object v1, v0

    .line 68
    invoke-direct/range {v1 .. v8}, Lcom/ninja/engine/yl;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;[Ljava/lang/CharSequence;ZILandroid/os/Bundle;Ljava/util/Set;)V

    .line 69
    .line 70
    .line 71
    return-object v0
.end method

.method public static OooO0Oo([Landroid/os/Bundle;)[Lcom/ninja/engine/yl;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    array-length v0, p0

    .line 6
    new-array v0, v0, [Lcom/ninja/engine/yl;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    array-length v2, p0

    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    .line 12
    aget-object v2, p0, v1

    .line 13
    .line 14
    invoke-static {v2}, Lcom/ninja/engine/Aa;->OooO0OO(Landroid/os/Bundle;)Lcom/ninja/engine/yl;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    aput-object v2, v0, v1

    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return-object v0
.end method

.method public static OooO0o(Landroid/app/Notification;)I
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/Aa;->OooOo00:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0}, Lcom/ninja/engine/Aa;->OooO0oo(Landroid/app/Notification;)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    array-length p0, p0

    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    :goto_0
    monitor-exit v0

    .line 16
    return p0

    .line 17
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw p0
.end method

.method public static OooO0o0(Landroid/app/Notification;I)Lcom/ninja/engine/ra$OooO0O0;
    .locals 5

    .line 1
    sget-object v0, Lcom/ninja/engine/Aa;->OooOo00:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    invoke-static {p0}, Lcom/ninja/engine/Aa;->OooO0oo(Landroid/app/Notification;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    aget-object v2, v2, p1

    .line 12
    .line 13
    invoke-static {p0}, Lcom/ninja/engine/Aa;->OooOO0O(Landroid/app/Notification;)Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const-string v3, "android.support.actionExtras"

    .line 20
    .line 21
    invoke-virtual {p0, v3}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Landroid/os/Bundle;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    move-object p0, v1

    .line 37
    :goto_0
    sget-object p1, Lcom/ninja/engine/Aa;->OooOo0O:Ljava/lang/reflect/Field;

    .line 38
    .line 39
    invoke-virtual {p1, v2}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    sget-object v3, Lcom/ninja/engine/Aa;->OooOo0o:Ljava/lang/reflect/Field;

    .line 44
    .line 45
    invoke-virtual {v3, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Ljava/lang/CharSequence;

    .line 50
    .line 51
    sget-object v4, Lcom/ninja/engine/Aa;->OooOo:Ljava/lang/reflect/Field;

    .line 52
    .line 53
    invoke-virtual {v4, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Landroid/app/PendingIntent;

    .line 58
    .line 59
    invoke-static {p1, v3, v2, p0}, Lcom/ninja/engine/Aa;->OooOO0o(ILjava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;)Lcom/ninja/engine/ra$OooO0O0;

    .line 60
    .line 61
    .line 62
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    :try_start_1
    monitor-exit v0

    .line 64
    return-object p0

    .line 65
    :catch_0
    const/4 p0, 0x1

    .line 66
    sput-boolean p0, Lcom/ninja/engine/Aa;->OooOoO0:Z

    .line 67
    .line 68
    :cond_1
    monitor-exit v0

    .line 69
    return-object v1

    .line 70
    :goto_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    throw p0
.end method

.method public static OooO0oO(Landroid/os/Bundle;)Lcom/ninja/engine/ra$OooO0O0;
    .locals 15

    .line 1
    const-string v0, "extras"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const-string v3, "android.support.allowGeneratedReplies"

    .line 11
    .line 12
    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    move v10, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v10, 0x0

    .line 19
    :goto_0
    new-instance v1, Lcom/ninja/engine/ra$OooO0O0;

    .line 20
    .line 21
    const-string v2, "icon"

    .line 22
    .line 23
    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    const-string v2, "title"

    .line 28
    .line 29
    invoke-virtual {p0, v2}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const-string v2, "actionIntent"

    .line 34
    .line 35
    invoke-virtual {p0, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    move-object v6, v2

    .line 40
    check-cast v6, Landroid/app/PendingIntent;

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    const-string v0, "remoteInputs"

    .line 47
    .line 48
    invoke-static {p0, v0}, Lcom/ninja/engine/Aa;->OooO(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Bundle;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v0}, Lcom/ninja/engine/Aa;->OooO0Oo([Landroid/os/Bundle;)[Lcom/ninja/engine/yl;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    const-string v0, "dataOnlyRemoteInputs"

    .line 57
    .line 58
    invoke-static {p0, v0}, Lcom/ninja/engine/Aa;->OooO(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Bundle;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Lcom/ninja/engine/Aa;->OooO0Oo([Landroid/os/Bundle;)[Lcom/ninja/engine/yl;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    const-string v0, "semanticAction"

    .line 67
    .line 68
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v11

    .line 72
    const-string v0, "showsUserInterface"

    .line 73
    .line 74
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v12

    .line 78
    const/4 v13, 0x0

    .line 79
    const/4 v14, 0x0

    .line 80
    move-object v3, v1

    .line 81
    invoke-direct/range {v3 .. v14}, Lcom/ninja/engine/ra$OooO0O0;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lcom/ninja/engine/yl;[Lcom/ninja/engine/yl;ZIZZZ)V

    .line 82
    .line 83
    .line 84
    return-object v1
.end method

.method public static OooO0oo(Landroid/app/Notification;)[Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lcom/ninja/engine/Aa;->OooOo00:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Lcom/ninja/engine/Aa;->OooO0O0()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    return-object v2

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    :try_start_1
    sget-object v1, Lcom/ninja/engine/Aa;->OooOo0:Ljava/lang/reflect/Field;

    .line 16
    .line 17
    invoke-virtual {v1, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, [Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    :try_start_2
    monitor-exit v0

    .line 24
    return-object p0

    .line 25
    :catch_0
    const/4 p0, 0x1

    .line 26
    sput-boolean p0, Lcom/ninja/engine/Aa;->OooOoO0:Z

    .line 27
    .line 28
    monitor-exit v0

    .line 29
    return-object v2

    .line 30
    :goto_0
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    throw p0
.end method

.method public static OooOO0(Lcom/ninja/engine/ra$OooO0O0;)Landroid/os/Bundle;
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0o()Landroidx/core/graphics/drawable/IconCompat;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Landroidx/core/graphics/drawable/IconCompat;->OooOo00()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    const-string v2, "icon"

    .line 19
    .line 20
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    const-string v1, "title"

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooOO0()Ljava/lang/CharSequence;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "actionIntent"

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO00o()Landroid/app/PendingIntent;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo()Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    new-instance v1, Landroid/os/Bundle;

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo()Landroid/os/Bundle;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-direct {v1, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    new-instance v1, Landroid/os/Bundle;

    .line 58
    .line 59
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 60
    .line 61
    .line 62
    :goto_1
    const-string v2, "android.support.allowGeneratedReplies"

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0O0()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 69
    .line 70
    .line 71
    const-string v2, "extras"

    .line 72
    .line 73
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0oO()[Lcom/ninja/engine/yl;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-static {v1}, Lcom/ninja/engine/Aa;->OooOOO([Lcom/ninja/engine/yl;)[Landroid/os/Bundle;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const-string v2, "remoteInputs"

    .line 85
    .line 86
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 87
    .line 88
    .line 89
    const-string v1, "showsUserInterface"

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    const-string v1, "semanticAction"

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0;->OooO0oo()I

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 105
    .line 106
    .line 107
    return-object v0
.end method

.method public static OooOO0O(Landroid/app/Notification;)Landroid/os/Bundle;
    .locals 6

    .line 1
    sget-object v0, Lcom/ninja/engine/Aa;->OooOOo0:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-boolean v1, Lcom/ninja/engine/Aa;->OooOOoo:Z

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    return-object v2

    .line 11
    :catchall_0
    move-exception p0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x1

    .line 14
    :try_start_1
    sget-object v3, Lcom/ninja/engine/Aa;->OooOOo:Ljava/lang/reflect/Field;

    .line 15
    .line 16
    if-nez v3, :cond_2

    .line 17
    .line 18
    const-class v3, Landroid/app/Notification;

    .line 19
    .line 20
    const-string v4, "extras"

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-class v4, Landroid/os/Bundle;

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v4, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-nez v4, :cond_1

    .line 37
    .line 38
    sput-boolean v1, Lcom/ninja/engine/Aa;->OooOOoo:Z
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    return-object v2

    .line 42
    :cond_1
    :try_start_3
    invoke-virtual {v3, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 43
    .line 44
    .line 45
    sput-object v3, Lcom/ninja/engine/Aa;->OooOOo:Ljava/lang/reflect/Field;

    .line 46
    .line 47
    :cond_2
    sget-object v3, Lcom/ninja/engine/Aa;->OooOOo:Ljava/lang/reflect/Field;

    .line 48
    .line 49
    invoke-virtual {v3, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, Landroid/os/Bundle;

    .line 54
    .line 55
    if-nez v3, :cond_3

    .line 56
    .line 57
    new-instance v3, Landroid/os/Bundle;

    .line 58
    .line 59
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 60
    .line 61
    .line 62
    sget-object v4, Lcom/ninja/engine/Aa;->OooOOo:Ljava/lang/reflect/Field;

    .line 63
    .line 64
    invoke-virtual {v4, p0, v3}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 65
    .line 66
    .line 67
    :cond_3
    :try_start_4
    monitor-exit v0

    .line 68
    return-object v3

    .line 69
    :catch_0
    sput-boolean v1, Lcom/ninja/engine/Aa;->OooOOoo:Z

    .line 70
    .line 71
    monitor-exit v0

    .line 72
    return-object v2

    .line 73
    :goto_0
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 74
    throw p0
.end method

.method public static OooOO0o(ILjava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;)Lcom/ninja/engine/ra$OooO0O0;
    .locals 13

    .line 1
    move-object/from16 v4, p3

    .line 2
    .line 3
    if-eqz v4, :cond_0

    .line 4
    .line 5
    const-string v0, "android.support.remoteInputs"

    .line 6
    .line 7
    invoke-static {v4, v0}, Lcom/ninja/engine/Aa;->OooO(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/ninja/engine/Aa;->OooO0Oo([Landroid/os/Bundle;)[Lcom/ninja/engine/yl;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "android.support.dataRemoteInputs"

    .line 16
    .line 17
    invoke-static {v4, v1}, Lcom/ninja/engine/Aa;->OooO(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1}, Lcom/ninja/engine/Aa;->OooO0Oo([Landroid/os/Bundle;)[Lcom/ninja/engine/yl;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "android.support.allowGeneratedReplies"

    .line 26
    .line 27
    invoke-virtual {v4, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    move-object v5, v0

    .line 32
    move-object v6, v1

    .line 33
    move v7, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    const/4 v1, 0x0

    .line 37
    move-object v5, v0

    .line 38
    move-object v6, v5

    .line 39
    const/4 v7, 0x0

    .line 40
    :goto_0
    new-instance v12, Lcom/ninja/engine/ra$OooO0O0;

    .line 41
    .line 42
    const/4 v10, 0x0

    .line 43
    const/4 v11, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x1

    .line 46
    move-object v0, v12

    .line 47
    move v1, p0

    .line 48
    move-object v2, p1

    .line 49
    move-object v3, p2

    .line 50
    move-object/from16 v4, p3

    .line 51
    .line 52
    invoke-direct/range {v0 .. v11}, Lcom/ninja/engine/ra$OooO0O0;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lcom/ninja/engine/yl;[Lcom/ninja/engine/yl;ZIZZZ)V

    .line 53
    .line 54
    .line 55
    return-object v12
.end method

.method public static OooOOO([Lcom/ninja/engine/yl;)[Landroid/os/Bundle;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    array-length v0, p0

    .line 6
    new-array v0, v0, [Landroid/os/Bundle;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    array-length v2, p0

    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    .line 12
    aget-object v2, p0, v1

    .line 13
    .line 14
    invoke-static {v2}, Lcom/ninja/engine/Aa;->OooOOO0(Lcom/ninja/engine/yl;)Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    aput-object v2, v0, v1

    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return-object v0
.end method

.method public static OooOOO0(Lcom/ninja/engine/yl;)Landroid/os/Bundle;
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/yl;->OooOOOO()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "resultKey"

    .line 11
    .line 12
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "label"

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/ninja/engine/yl;->OooOOO()Ljava/lang/CharSequence;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "choices"

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/yl;->OooO0oo()[Ljava/lang/CharSequence;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putCharSequenceArray(Ljava/lang/String;[Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "allowFreeFormInput"

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/ninja/engine/yl;->OooO0o()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 40
    .line 41
    .line 42
    const-string v1, "extras"

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/ninja/engine/yl;->OooOOO0()Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/ninja/engine/yl;->OooO0oO()Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-eqz p0, :cond_1

    .line 56
    .line 57
    invoke-interface {p0}, Ljava/util/Set;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_1

    .line 62
    .line 63
    new-instance v1, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_0

    .line 81
    .line 82
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    const-string p0, "allowedDataTypes"

    .line 93
    .line 94
    invoke-virtual {v0, p0, v1}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 95
    .line 96
    .line 97
    :cond_1
    return-object v0
.end method

.method public static OooOOOO(Landroid/app/Notification$Builder;Lcom/ninja/engine/ra$OooO0O0;)Landroid/os/Bundle;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0o()Landroidx/core/graphics/drawable/IconCompat;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/core/graphics/drawable/IconCompat;->OooOo00()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooOO0()Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO00o()Landroid/app/PendingIntent;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p0, v0, v1, v2}, Landroid/app/Notification$Builder;->addAction(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 22
    .line 23
    .line 24
    new-instance p0, Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo()Landroid/os/Bundle;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-direct {p0, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0oO()[Lcom/ninja/engine/yl;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0oO()[Lcom/ninja/engine/yl;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lcom/ninja/engine/Aa;->OooOOO([Lcom/ninja/engine/yl;)[Landroid/os/Bundle;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "android.support.remoteInputs"

    .line 48
    .line 49
    invoke-virtual {p0, v1, v0}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0OO()[Lcom/ninja/engine/yl;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0OO()[Lcom/ninja/engine/yl;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Lcom/ninja/engine/Aa;->OooOOO([Lcom/ninja/engine/yl;)[Landroid/os/Bundle;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const-string v1, "android.support.dataRemoteInputs"

    .line 67
    .line 68
    invoke-virtual {p0, v1, v0}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    const-string v0, "android.support.allowGeneratedReplies"

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0O0()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    invoke-virtual {p0, v0, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 78
    .line 79
    .line 80
    return-object p0
.end method
