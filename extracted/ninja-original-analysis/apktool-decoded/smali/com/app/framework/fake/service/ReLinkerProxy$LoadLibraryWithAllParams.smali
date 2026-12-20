.class public Lcom/app/framework/fake/service/ReLinkerProxy$LoadLibraryWithAllParams;
.super Lcom/app/framework/fake/hook/MethodHook;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "loadLibrary"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/ReLinkerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LoadLibraryWithAllParams"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/MethodHook;-><init>()V

    return-void
.end method


# virtual methods
.method public hook(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    if-eqz p3, :cond_0

    array-length p1, p3

    const/4 p2, 0x2

    if-le p1, p2, :cond_0

    const/4 p1, 0x1

    aget-object p1, p3, p1

    check-cast p1, Ljava/lang/String;

    aget-object p1, p3, p2

    check-cast p1, Ljava/lang/String;

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method
