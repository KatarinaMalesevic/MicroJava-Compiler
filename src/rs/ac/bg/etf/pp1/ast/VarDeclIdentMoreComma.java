// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class VarDeclIdentMoreComma extends VarDeclIdentMore {

    private VarDeclIdentMore VarDeclIdentMore;
    private VarDeclIdentOnce VarDeclIdentOnce;

    public VarDeclIdentMoreComma (VarDeclIdentMore VarDeclIdentMore, VarDeclIdentOnce VarDeclIdentOnce) {
        this.VarDeclIdentMore=VarDeclIdentMore;
        if(VarDeclIdentMore!=null) VarDeclIdentMore.setParent(this);
        this.VarDeclIdentOnce=VarDeclIdentOnce;
        if(VarDeclIdentOnce!=null) VarDeclIdentOnce.setParent(this);
    }

    public VarDeclIdentMore getVarDeclIdentMore() {
        return VarDeclIdentMore;
    }

    public void setVarDeclIdentMore(VarDeclIdentMore VarDeclIdentMore) {
        this.VarDeclIdentMore=VarDeclIdentMore;
    }

    public VarDeclIdentOnce getVarDeclIdentOnce() {
        return VarDeclIdentOnce;
    }

    public void setVarDeclIdentOnce(VarDeclIdentOnce VarDeclIdentOnce) {
        this.VarDeclIdentOnce=VarDeclIdentOnce;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(VarDeclIdentMore!=null) VarDeclIdentMore.accept(visitor);
        if(VarDeclIdentOnce!=null) VarDeclIdentOnce.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(VarDeclIdentMore!=null) VarDeclIdentMore.traverseTopDown(visitor);
        if(VarDeclIdentOnce!=null) VarDeclIdentOnce.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(VarDeclIdentMore!=null) VarDeclIdentMore.traverseBottomUp(visitor);
        if(VarDeclIdentOnce!=null) VarDeclIdentOnce.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("VarDeclIdentMoreComma(\n");

        if(VarDeclIdentMore!=null)
            buffer.append(VarDeclIdentMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclIdentOnce!=null)
            buffer.append(VarDeclIdentOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [VarDeclIdentMoreComma]");
        return buffer.toString();
    }
}
