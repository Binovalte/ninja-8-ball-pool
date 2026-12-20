.class public interface abstract annotation Lcom/ninja/engine/ooOoOO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Lcom/ninja/engine/Mx;
    allowedTargets = {
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoOO:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoo0:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoo:Lcom/ninja/engine/o00OO0O0;
    }
.end annotation

.annotation runtime Lcom/ninja/engine/gn;
    value = .enum Lcom/ninja/engine/o00OO0;->OooOOoo:Lcom/ninja/engine/o00OO0;
.end annotation

.annotation runtime Lcom/ninja/engine/oOO0O0o;
    message = "Replaced by the androidx.resourceinpsection package."
.end annotation

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lcom/ninja/engine/ooOoOO0;
        attributeId = 0x0
        enumMapping = {}
        flagMapping = {}
        hasAttributeId = true
        name = ""
        valueType = .enum Lcom/ninja/engine/ooOoOO0$OooO0OO;->OooOo00:Lcom/ninja/engine/ooOoOO0$OooO0OO;
    .end subannotation
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ooOoOO0$OooO00o;,
        Lcom/ninja/engine/ooOoOO0$OooO0O0;,
        Lcom/ninja/engine/ooOoOO0$OooO0OO;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract attributeId()I
.end method

.method public abstract enumMapping()[Lcom/ninja/engine/ooOoOO0$OooO00o;
.end method

.method public abstract flagMapping()[Lcom/ninja/engine/ooOoOO0$OooO0O0;
.end method

.method public abstract hasAttributeId()Z
.end method

.method public abstract name()Ljava/lang/String;
.end method

.method public abstract valueType()Lcom/ninja/engine/ooOoOO0$OooO0OO;
.end method
