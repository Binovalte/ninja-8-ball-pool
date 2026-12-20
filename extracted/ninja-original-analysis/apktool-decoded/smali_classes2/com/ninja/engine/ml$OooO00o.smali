.class public Lcom/ninja/engine/ml$OooO00o;
.super Lcom/ninja/engine/ml;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ml;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field protected mIgnored:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/ml;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static on(Ljava/lang/Class;)Lcom/ninja/engine/ml$OooO00o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/ninja/engine/ml$OooO00o;"
        }
    .end annotation

    if-nez p0, :cond_0

    .line 1
    new-instance v0, Ljava/lang/Exception;

    const-string v1, "Type was null!"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {p0, v0}, Lcom/ninja/engine/ml$OooO00o;->on(Ljava/lang/Class;Ljava/lang/Throwable;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p0

    return-object p0
.end method

.method private static on(Ljava/lang/Class;Ljava/lang/Throwable;)Lcom/ninja/engine/ml$OooO00o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Throwable;",
            ")",
            "Lcom/ninja/engine/ml$OooO00o;"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/ninja/engine/ml$OooO00o;

    invoke-direct {v0}, Lcom/ninja/engine/ml$OooO00o;-><init>()V

    iput-object p0, v0, Lcom/ninja/engine/ml;->mType:Ljava/lang/Class;

    iput-object p1, v0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    return-object v0
.end method

.method public static on(Ljava/lang/String;)Lcom/ninja/engine/ml$OooO00o;
    .locals 2

    .line 3
    const-class v0, Lcom/ninja/engine/ml$OooO00o;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {p0, v1, v0}, Lcom/ninja/engine/ml$OooO00o;->on(Ljava/lang/String;ZLjava/lang/ClassLoader;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p0

    return-object p0
.end method

.method public static on(Ljava/lang/String;Z)Lcom/ninja/engine/ml$OooO00o;
    .locals 1

    .line 4
    const-class v0, Lcom/ninja/engine/ml$OooO00o;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lcom/ninja/engine/ml$OooO00o;->on(Ljava/lang/String;ZLjava/lang/ClassLoader;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p0

    return-object p0
.end method

.method public static on(Ljava/lang/String;ZLjava/lang/ClassLoader;)Lcom/ninja/engine/ml$OooO00o;
    .locals 1

    const/4 v0, 0x0

    .line 5
    :try_start_0
    invoke-static {p0, p1, p2}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-static {p0, v0}, Lcom/ninja/engine/ml$OooO00o;->on(Ljava/lang/Class;Ljava/lang/Throwable;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object p0

    :catchall_0
    move-exception p1

    move-object v0, p0

    goto :goto_0

    :catchall_1
    move-exception p1

    :goto_0
    invoke-static {v0, p1}, Lcom/ninja/engine/ml$OooO00o;->on(Ljava/lang/Class;Ljava/lang/Throwable;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p0

    return-object p0
.end method

.method public static with(Ljava/lang/Object;)Lcom/ninja/engine/ml$OooO00o;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    invoke-static {p0}, Lcom/ninja/engine/ml$OooO00o;->on(Ljava/lang/Class;)Lcom/ninja/engine/ml$OooO00o;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/ninja/engine/ml$OooO00o;->on(Ljava/lang/Class;)Lcom/ninja/engine/ml$OooO00o;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ml$OooO00o;->bind(Ljava/lang/Object;)Lcom/ninja/engine/ml$OooO00o;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method


# virtual methods
.method public bind(Ljava/lang/Object;)Lcom/ninja/engine/ml$OooO00o;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skipAlways()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    invoke-super {p0, p1}, Lcom/ninja/engine/ml;->bind(Ljava/lang/Object;)Lcom/ninja/engine/ml;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    iput-object p1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    :goto_0
    return-object p0
.end method

.method public bridge synthetic bind(Ljava/lang/Object;)Lcom/ninja/engine/ml;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ml$OooO00o;->bind(Ljava/lang/Object;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p1

    return-object p1
.end method

.method public varargs call([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">([",
            "Ljava/lang/Object;",
            ")TR;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skip()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    :try_start_0
    iput-object v1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    .line 10
    .line 11
    invoke-super {p0, p1}, Lcom/ninja/engine/ml;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    return-object p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    iput-object p1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    .line 18
    .line 19
    return-object v1
.end method

.method public varargs callByCaller(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "[",
            "Ljava/lang/Object;",
            ")TR;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skip()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    :try_start_0
    iput-object v1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    .line 10
    .line 11
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/ml;->callByCaller(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    return-object p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    iput-object p1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    .line 18
    .line 19
    return-object v1
.end method

.method public varargs constructor([Ljava/lang/Class;)Lcom/ninja/engine/ml$OooO00o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/ninja/engine/ml$OooO00o;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skipAlways()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    invoke-super {p0, p1}, Lcom/ninja/engine/ml;->constructor([Ljava/lang/Class;)Lcom/ninja/engine/ml;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    iput-object p1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    :goto_0
    return-object p0
.end method

.method public bridge synthetic constructor([Ljava/lang/Class;)Lcom/ninja/engine/ml;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ml$OooO00o;->constructor([Ljava/lang/Class;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p1

    return-object p1
.end method

.method public field(Ljava/lang/String;)Lcom/ninja/engine/ml$OooO00o;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skipAlways()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    invoke-super {p0, p1}, Lcom/ninja/engine/ml;->field(Ljava/lang/String;)Lcom/ninja/engine/ml;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    iput-object p1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    :goto_0
    return-object p0
.end method

.method public bridge synthetic field(Ljava/lang/String;)Lcom/ninja/engine/ml;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ml$OooO00o;->field(Ljava/lang/String;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p1

    return-object p1
.end method

.method public get()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">()TR;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skip()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return-object v1

    :cond_0
    :try_start_0
    iput-object v1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    invoke-super {p0}, Lcom/ninja/engine/ml;->get()Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    iput-object v0, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    return-object v1
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            ")TR;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skip()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return-object v1

    :cond_0
    :try_start_0
    iput-object v1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    invoke-super {p0, p1}, Lcom/ninja/engine/ml;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p1

    :catchall_0
    move-exception p1

    iput-object p1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    return-object v1
.end method

.method public getIgnored()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object v0
.end method

.method public varargs method(Ljava/lang/String;[Ljava/lang/Class;)Lcom/ninja/engine/ml$OooO00o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/ninja/engine/ml$OooO00o;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skipAlways()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    invoke-super {p0, p1, p2}, Lcom/ninja/engine/ml;->method(Ljava/lang/String;[Ljava/lang/Class;)Lcom/ninja/engine/ml;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    iput-object p1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    :goto_0
    return-object p0
.end method

.method public bridge synthetic method(Ljava/lang/String;[Ljava/lang/Class;)Lcom/ninja/engine/ml;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/ml$OooO00o;->method(Ljava/lang/String;[Ljava/lang/Class;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p1

    return-object p1
.end method

.method public varargs newInstance([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">([",
            "Ljava/lang/Object;",
            ")TR;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skip()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    :try_start_0
    iput-object v1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    .line 10
    .line 11
    invoke-super {p0, p1}, Lcom/ninja/engine/ml;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    return-object p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    iput-object p1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    .line 18
    .line 19
    return-object v1
.end method

.method public set(Ljava/lang/Object;)Lcom/ninja/engine/ml$OooO00o;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skip()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    invoke-super {p0, p1}, Lcom/ninja/engine/ml;->set(Ljava/lang/Object;)Lcom/ninja/engine/ml;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    iput-object p1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    :goto_0
    return-object p0
.end method

.method public set(Ljava/lang/Object;Ljava/lang/Object;)Lcom/ninja/engine/ml$OooO00o;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skip()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    invoke-super {p0, p1, p2}, Lcom/ninja/engine/ml;->set(Ljava/lang/Object;Ljava/lang/Object;)Lcom/ninja/engine/ml;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    iput-object p1, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    :goto_0
    return-object p0
.end method

.method public bridge synthetic set(Ljava/lang/Object;)Lcom/ninja/engine/ml;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ml$OooO00o;->set(Ljava/lang/Object;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic set(Ljava/lang/Object;Ljava/lang/Object;)Lcom/ninja/engine/ml;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/ml$OooO00o;->set(Ljava/lang/Object;Ljava/lang/Object;)Lcom/ninja/engine/ml$OooO00o;

    move-result-object p1

    return-object p1
.end method

.method public skip()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->skipAlways()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/ml$OooO00o;->mIgnored:Ljava/lang/Throwable;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public skipAlways()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ml;->mType:Ljava/lang/Class;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public unbind()Lcom/ninja/engine/ml$OooO00o;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/ml;->unbind()Lcom/ninja/engine/ml;

    return-object p0
.end method

.method public bridge synthetic unbind()Lcom/ninja/engine/ml;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/ml$OooO00o;->unbind()Lcom/ninja/engine/ml$OooO00o;

    move-result-object v0

    return-object v0
.end method
