// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class EnumDeclIdentMoreComma extends EnumDeclIdentMore {

    private EnumDeclIdentMore EnumDeclIdentMore;
    private EnumDeclIdentOnce EnumDeclIdentOnce;

    public EnumDeclIdentMoreComma (EnumDeclIdentMore EnumDeclIdentMore, EnumDeclIdentOnce EnumDeclIdentOnce) {
        this.EnumDeclIdentMore=EnumDeclIdentMore;
        if(EnumDeclIdentMore!=null) EnumDeclIdentMore.setParent(this);
        this.EnumDeclIdentOnce=EnumDeclIdentOnce;
        if(EnumDeclIdentOnce!=null) EnumDeclIdentOnce.setParent(this);
    }

    public EnumDeclIdentMore getEnumDeclIdentMore() {
        return EnumDeclIdentMore;
    }

    public void setEnumDeclIdentMore(EnumDeclIdentMore EnumDeclIdentMore) {
        this.EnumDeclIdentMore=EnumDeclIdentMore;
    }

    public EnumDeclIdentOnce getEnumDeclIdentOnce() {
        return EnumDeclIdentOnce;
    }

    public void setEnumDeclIdentOnce(EnumDeclIdentOnce EnumDeclIdentOnce) {
        this.EnumDeclIdentOnce=EnumDeclIdentOnce;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(EnumDeclIdentMore!=null) EnumDeclIdentMore.accept(visitor);
        if(EnumDeclIdentOnce!=null) EnumDeclIdentOnce.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumDeclIdentMore!=null) EnumDeclIdentMore.traverseTopDown(visitor);
        if(EnumDeclIdentOnce!=null) EnumDeclIdentOnce.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumDeclIdentMore!=null) EnumDeclIdentMore.traverseBottomUp(visitor);
        if(EnumDeclIdentOnce!=null) EnumDeclIdentOnce.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDeclIdentMoreComma(\n");

        if(EnumDeclIdentMore!=null)
            buffer.append(EnumDeclIdentMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumDeclIdentOnce!=null)
            buffer.append(EnumDeclIdentOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumDeclIdentMoreComma]");
        return buffer.toString();
    }
}
