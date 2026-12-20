.class final Lcom/ninja/engine/o0OOoOO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field final synthetic val$aClass:Ljava/lang/Class;

.field final synthetic val$weakCaller:Ljava/lang/ref/WeakReference;

.field final synthetic val$withException:Z


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;Ljava/lang/Class;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$weakCaller:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$aClass:Ljava/lang/Class;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$withException:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$weakCaller:Ljava/lang/ref/WeakReference;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    const/4 v4, 0x0

    if-eqz v3, :cond_1

    move-object v1, v4

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    :goto_1
    const-class v5, Lcom/ninja/engine/o0O0OoOo;

    invoke-virtual {p2, v5}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/o0O0OoOo;

    const-class v6, Lcom/ninja/engine/o0O0Ooo;

    invoke-virtual {p2, v6}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v6

    check-cast v6, Lcom/ninja/engine/o0O0Ooo;

    if-nez v5, :cond_c

    if-eqz v6, :cond_2

    goto/16 :goto_5

    :cond_2
    const-class v5, Lcom/ninja/engine/o0O0OooO;

    invoke-virtual {p2, v5}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/o0O0OooO;

    if-eqz v5, :cond_5

    const/4 p2, 0x5

    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$aClass:Ljava/lang/Class;

    invoke-static {p2}, Lcom/ninja/engine/ml;->on(Ljava/lang/Class;)Lcom/ninja/engine/ml;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/ninja/engine/ml;->field(Ljava/lang/String;)Lcom/ninja/engine/ml;

    move-result-object p1

    if-eqz v3, :cond_3

    aget-object p2, p3, v2

    invoke-virtual {p1, p2}, Lcom/ninja/engine/ml;->set(Ljava/lang/Object;)Lcom/ninja/engine/ml;

    goto :goto_2

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_3
    if-nez v1, :cond_4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_4
    aget-object p2, p3, v2

    invoke-virtual {p1, v1, p2}, Lcom/ninja/engine/ml;->set(Ljava/lang/Object;Ljava/lang/Object;)Lcom/ninja/engine/ml;

    :goto_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_5
    const-class v2, Lcom/ninja/engine/o0O0Ooo0;

    invoke-virtual {p2, v2}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/o0O0Ooo0;

    const/4 v5, 0x7

    if-eqz v2, :cond_6

    invoke-virtual {p1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object p2, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$aClass:Ljava/lang/Class;

    invoke-static {p2}, Lcom/ninja/engine/ml;->on(Ljava/lang/Class;)Lcom/ninja/engine/ml;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/ninja/engine/ml;->field(Ljava/lang/String;)Lcom/ninja/engine/ml;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/ml;->getField()Ljava/lang/reflect/Field;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-object p1

    :catchall_1
    return-object v4

    :cond_6
    :try_start_2
    invoke-static {p2}, Lcom/ninja/engine/o0OOoOO;->access$100(Ljava/lang/reflect/Method;)[Ljava/lang/Class;

    move-result-object v2

    const-class v6, Lcom/ninja/engine/o0O0o00o;

    invoke-virtual {p2, v6}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v6

    check-cast v6, Lcom/ninja/engine/o0O0o00o;

    if-eqz v6, :cond_7

    invoke-virtual {p1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object p2, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$aClass:Ljava/lang/Class;

    invoke-static {p2}, Lcom/ninja/engine/ml;->on(Ljava/lang/Class;)Lcom/ninja/engine/ml;

    move-result-object p2

    invoke-virtual {p2, p1, v2}, Lcom/ninja/engine/ml;->method(Ljava/lang/String;[Ljava/lang/Class;)Lcom/ninja/engine/ml;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/ml;->getMethod()Ljava/lang/reflect/Method;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    return-object p1

    :catchall_2
    return-object v4

    :cond_7
    :try_start_4
    const-class v4, Lcom/ninja/engine/oo0OOoo;

    invoke-virtual {p2, v4}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/oo0OOoo;

    const-class v5, Lcom/ninja/engine/o0O0OoO;

    invoke-virtual {p2, v5}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object p2

    check-cast p2, Lcom/ninja/engine/o0O0OoO;

    if-nez v4, :cond_b

    if-eqz p2, :cond_8

    goto :goto_4

    :cond_8
    iget-object p2, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$aClass:Ljava/lang/Class;

    invoke-static {p2}, Lcom/ninja/engine/ml;->on(Ljava/lang/Class;)Lcom/ninja/engine/ml;

    move-result-object p2

    invoke-virtual {p2, p1, v2}, Lcom/ninja/engine/ml;->method(Ljava/lang/String;[Ljava/lang/Class;)Lcom/ninja/engine/ml;

    move-result-object p1

    if-eqz v3, :cond_9

    invoke-virtual {p1, p3}, Lcom/ninja/engine/ml;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_3

    :cond_9
    if-nez v1, :cond_a

    invoke-static {v0}, Lcom/ninja/engine/o0OOoOO;->access$000(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_a
    invoke-virtual {p1, v1, p3}, Lcom/ninja/engine/ml;->callByCaller(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :goto_3
    return-object p1

    :cond_b
    :goto_4
    iget-object p1, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$aClass:Ljava/lang/Class;

    invoke-static {p1}, Lcom/ninja/engine/ml;->on(Ljava/lang/Class;)Lcom/ninja/engine/ml;

    move-result-object p1

    invoke-virtual {p1, v2}, Lcom/ninja/engine/ml;->constructor([Ljava/lang/Class;)Lcom/ninja/engine/ml;

    move-result-object p1

    invoke-virtual {p1, p3}, Lcom/ninja/engine/ml;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_c
    :goto_5
    iget-object p2, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$aClass:Ljava/lang/Class;

    invoke-static {p2}, Lcom/ninja/engine/ml;->on(Ljava/lang/Class;)Lcom/ninja/engine/ml;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/ninja/engine/ml;->field(Ljava/lang/String;)Lcom/ninja/engine/ml;

    move-result-object p1

    if-eqz v3, :cond_d

    invoke-virtual {p1}, Lcom/ninja/engine/ml;->get()Ljava/lang/Object;

    move-result-object p1

    goto :goto_6

    :cond_d
    if-nez v1, :cond_e

    invoke-static {v0}, Lcom/ninja/engine/o0OOoOO;->access$000(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_e
    invoke-virtual {p1, v1}, Lcom/ninja/engine/ml;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_6
    return-object p1

    :goto_7
    sget-boolean p2, Lcom/ninja/engine/o0OOoOO;->DEBUG:Z

    if-eqz p2, :cond_10

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p2

    if-eqz p2, :cond_f

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_8

    :cond_f
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_10
    :goto_8
    instance-of p2, p1, Lcom/ninja/engine/o0OOoO;

    if-nez p2, :cond_12

    iget-boolean p2, p0, Lcom/ninja/engine/o0OOoOO$OooO00o;->val$withException:Z

    if-nez p2, :cond_11

    invoke-static {v0}, Lcom/ninja/engine/o0OOoOO;->access$000(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_11
    throw p1

    :cond_12
    new-instance p2, Ljava/lang/NullPointerException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
