.class public interface abstract Lcom/ninja/engine/nR;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/o0O0OoO0;
    value = "com.android.internal.net.VpnConfig"
.end annotation


# virtual methods
.method public abstract _check_allowedApplications()Ljava/lang/reflect/Field;
    .annotation runtime Lcom/ninja/engine/o0O0Ooo0;
    .end annotation
.end method

.method public abstract _check_disallowedApplications()Ljava/lang/reflect/Field;
    .annotation runtime Lcom/ninja/engine/o0O0Ooo0;
    .end annotation
.end method

.method public abstract _check_user()Ljava/lang/reflect/Field;
    .annotation runtime Lcom/ninja/engine/o0O0Ooo0;
    .end annotation
.end method

.method public abstract _set_allowedApplications(Ljava/lang/Object;)V
    .annotation runtime Lcom/ninja/engine/o0O0OooO;
    .end annotation
.end method

.method public abstract _set_disallowedApplications(Ljava/lang/Object;)V
    .annotation runtime Lcom/ninja/engine/o0O0OooO;
    .end annotation
.end method

.method public abstract _set_user(Ljava/lang/Object;)V
    .annotation runtime Lcom/ninja/engine/o0O0OooO;
    .end annotation
.end method

.method public abstract allowedApplications()Ljava/util/List;
    .annotation runtime Lcom/ninja/engine/o0O0Ooo;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract disallowedApplications()Ljava/util/List;
    .annotation runtime Lcom/ninja/engine/o0O0Ooo;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract user()Ljava/lang/String;
    .annotation runtime Lcom/ninja/engine/o0O0Ooo;
    .end annotation
.end method
