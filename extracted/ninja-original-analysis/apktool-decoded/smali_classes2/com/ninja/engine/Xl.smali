.class public interface abstract annotation Lcom/ninja/engine/Xl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Lcom/ninja/engine/Dl;
.end annotation

.annotation runtime Lcom/ninja/engine/Mx;
    allowedTargets = {
        .enum Lcom/ninja/engine/o00OO0O0;->OooOOoo:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoOO:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOo0O:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoO:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->Oooo00O:Lcom/ninja/engine/o00OO0O0;
    }
.end annotation

.annotation runtime Lcom/ninja/engine/gn;
    value = .enum Lcom/ninja/engine/o00OO0;->OooOOoo:Lcom/ninja/engine/o00OO0;
.end annotation

.annotation build Lcom/ninja/engine/qt;
    version = "1.2"
.end annotation

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lcom/ninja/engine/Xl;
        errorCode = -0x1
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = ""
        versionKind = .enum Lcom/ninja/engine/Yl;->OooOOoo:Lcom/ninja/engine/Yl;
    .end subannotation
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Xl$OooO00o;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Repeatable;
    value = Lcom/ninja/engine/Xl$OooO00o;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->CONSTRUCTOR:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract errorCode()I
.end method

.method public abstract level()Lcom/ninja/engine/oOO0OO0;
.end method

.method public abstract message()Ljava/lang/String;
.end method

.method public abstract version()Ljava/lang/String;
.end method

.method public abstract versionKind()Lcom/ninja/engine/Yl;
.end method
