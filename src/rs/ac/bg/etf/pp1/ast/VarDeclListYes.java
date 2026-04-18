// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class VarDeclListYes extends VarDeclList {

    private Type Type;
    private VarDeclIdentOnce VarDeclIdentOnce;
    private VarDeclIdentMore VarDeclIdentMore;

    public VarDeclListYes (Type Type, VarDeclIdentOnce VarDeclIdentOnce, VarDeclIdentMore VarDeclIdentMore) {
        this.Type=Type;
        if(Type!=null) Type.setParent(this);
        this.VarDeclIdentOnce=VarDeclIdentOnce;
        if(VarDeclIdentOnce!=null) VarDeclIdentOnce.setParent(this);
        this.VarDeclIdentMore=VarDeclIdentMore;
        if(VarDeclIdentMore!=null) VarDeclIdentMore.setParent(this);
    }

    public Type getType() {
        return Type;
    }

    public void setType(Type Type) {
        this.Type=Type;
    }

    public VarDeclIdentOnce getVarDeclIdentOnce() {
        return VarDeclIdentOnce;
    }

    public void setVarDeclIdentOnce(VarDeclIdentOnce VarDeclIdentOnce) {
        this.VarDeclIdentOnce=VarDeclIdentOnce;
    }

    public VarDeclIdentMore getVarDeclIdentMore() {
        return VarDeclIdentMore;
    }

    public void setVarDeclIdentMore(VarDeclIdentMore VarDeclIdentMore) {
        this.VarDeclIdentMore=VarDeclIdentMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Type!=null) Type.accept(visitor);
        if(VarDeclIdentOnce!=null) VarDeclIdentOnce.accept(visitor);
        if(VarDeclIdentMore!=null) VarDeclIdentMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Type!=null) Type.traverseTopDown(visitor);
        if(VarDeclIdentOnce!=null) VarDeclIdentOnce.traverseTopDown(visitor);
        if(VarDeclIdentMore!=null) VarDeclIdentMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Type!=null) Type.traverseBottomUp(visitor);
        if(VarDeclIdentOnce!=null) VarDeclIdentOnce.traverseBottomUp(visitor);
        if(VarDeclIdentMore!=null) VarDeclIdentMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("VarDeclListYes(\n");

        if(Type!=null)
            buffer.append(Type.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclIdentOnce!=null)
            buffer.append(VarDeclIdentOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclIdentMore!=null)
            buffer.append(VarDeclIdentMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [VarDeclListYes]");
        return buffer.toString();
    }
}
