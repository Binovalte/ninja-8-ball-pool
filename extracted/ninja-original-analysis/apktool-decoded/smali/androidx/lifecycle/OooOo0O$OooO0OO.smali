.class public Landroidx/lifecycle/OooOo0O$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/OooOo0O$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooOo0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0O0:Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static OooO0OO:Landroidx/lifecycle/OooOo0O$OooO0OO;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public static final OooO0Oo:Lcom/ninja/engine/oO0o0o0$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO0o0o0$OooO0O0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    sput-object v0, Landroidx/lifecycle/OooOo0O$OooO0OO;->OooO0O0:Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;

    sget-object v0, Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o$OooO00o;->OooO00o:Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o$OooO00o;

    sput-object v0, Landroidx/lifecycle/OooOo0O$OooO0OO;->OooO0Oo:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic OooO0OO()Landroidx/lifecycle/OooOo0O$OooO0OO;
    .locals 1

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOo0O$OooO0OO;->OooO0OO:Landroidx/lifecycle/OooOo0O$OooO0OO;

    return-object v0
.end method

.method public static final synthetic OooO0Oo(Landroidx/lifecycle/OooOo0O$OooO0OO;)V
    .locals 0

    .line 1
    sput-object p0, Landroidx/lifecycle/OooOo0O$OooO0OO;->OooO0OO:Landroidx/lifecycle/OooOo0O$OooO0OO;

    return-void
.end method

.method public static final OooO0o0()Landroidx/lifecycle/OooOo0O$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOo0O$OooO0OO;->OooO0O0:Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;

    invoke-virtual {v0}, Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;->OooO00o()Landroidx/lifecycle/OooOo0O$OooO0OO;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Class;)Lcom/ninja/engine/zG;
    .locals 4
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/ninja/engine/zG;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "Cannot create an instance of "

    .line 2
    .line 3
    const-string v1, "modelClass"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_0
    invoke-virtual {p1, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "{\n                modelC\u2026wInstance()\n            }"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast v1, Lcom/ninja/engine/zG;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    return-object v1

    .line 25
    :catch_0
    move-exception v1

    .line 26
    goto :goto_0

    .line 27
    :catch_1
    move-exception v1

    .line 28
    goto :goto_1

    .line 29
    :catch_2
    move-exception v1

    .line 30
    goto :goto_2

    .line 31
    :goto_0
    new-instance v2, Ljava/lang/RuntimeException;

    .line 32
    .line 33
    new-instance v3, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-direct {v2, p1, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    throw v2

    .line 52
    :goto_1
    new-instance v2, Ljava/lang/RuntimeException;

    .line 53
    .line 54
    new-instance v3, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-direct {v2, p1, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    throw v2

    .line 73
    :goto_2
    new-instance v2, Ljava/lang/RuntimeException;

    .line 74
    .line 75
    new-instance v3, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-direct {v2, p1, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    throw v2
.end method

.method public synthetic OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/oO0o0o0;)Lcom/ninja/engine/zG;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/DG;->OooO0O0(Landroidx/lifecycle/OooOo0O$OooO0O0;Ljava/lang/Class;Lcom/ninja/engine/oO0o0o0;)Lcom/ninja/engine/zG;

    move-result-object p1

    return-object p1
.end method
