// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class EnumDeclList implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private EnumStart EnumStart;
    private EnumDeclIdentOnce EnumDeclIdentOnce;
    private EnumDeclIdentMore EnumDeclIdentMore;

    public EnumDeclList (EnumStart EnumStart, EnumDeclIdentOnce EnumDeclIdentOnce, EnumDeclIdentMore EnumDeclIdentMore) {
        this.EnumStart=EnumStart;
        if(EnumStart!=null) EnumStart.setParent(this);
        this.EnumDeclIdentOnce=EnumDeclIdentOnce;
        if(EnumDeclIdentOnce!=null) EnumDeclIdentOnce.setParent(this);
        this.EnumDeclIdentMore=EnumDeclIdentMore;
        if(EnumDeclIdentMore!=null) EnumDeclIdentMore.setParent(this);
    }

    public EnumStart getEnumStart() {
        return EnumStart;
    }

    public void setEnumStart(EnumStart EnumStart) {
        this.EnumStart=EnumStart;
    }

    public EnumDeclIdentOnce getEnumDeclIdentOnce() {
        return EnumDeclIdentOnce;
    }

    public void setEnumDeclIdentOnce(EnumDeclIdentOnce EnumDeclIdentOnce) {
        this.EnumDeclIdentOnce=EnumDeclIdentOnce;
    }

    public EnumDeclIdentMore getEnumDeclIdentMore() {
        return EnumDeclIdentMore;
    }

    public void setEnumDeclIdentMore(EnumDeclIdentMore EnumDeclIdentMore) {
        this.EnumDeclIdentMore=EnumDeclIdentMore;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(EnumStart!=null) EnumStart.accept(visitor);
        if(EnumDeclIdentOnce!=null) EnumDeclIdentOnce.accept(visitor);
        if(EnumDeclIdentMore!=null) EnumDeclIdentMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumStart!=null) EnumStart.traverseTopDown(visitor);
        if(EnumDeclIdentOnce!=null) EnumDeclIdentOnce.traverseTopDown(visitor);
        if(EnumDeclIdentMore!=null) EnumDeclIdentMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumStart!=null) EnumStart.traverseBottomUp(visitor);
        if(EnumDeclIdentOnce!=null) EnumDeclIdentOnce.traverseBottomUp(visitor);
        if(EnumDeclIdentMore!=null) EnumDeclIdentMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDeclList(\n");

        if(EnumStart!=null)
            buffer.append(EnumStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumDeclIdentOnce!=null)
            buffer.append(EnumDeclIdentOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumDeclIdentMore!=null)
            buffer.append(EnumDeclIdentMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumDeclList]");
        return buffer.toString();
    }
}
