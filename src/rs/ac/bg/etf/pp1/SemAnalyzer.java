package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.log4j.Logger;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class SemAnalyzer extends VisitorAdaptor {
	//Visit svakog cvora, odnosno svakog neterminala koji smo uveli
	
	private boolean error = false;
	Logger log = Logger.getLogger(getClass());
	
	private Obj myProgram;
	private Struct myType;
	private int myConstant;
	private Struct myConType;
	private Struct boolType = Tab.find("bool").getType();
	private Obj currentMethod;
	private Obj mainMethod;
	private Struct currentEnumStruct;
	private Obj currentEnumObj;
	private int enumNextValue;
	private int loopDepth = 0;
	private boolean returnDone = false;

	private final Set<String> enumNames = new HashSet<>();
	private int switchDepth;
	private Set<Integer> caseConsts = new HashSet<>();
	private List<Struct> actParsList = new ArrayList<Struct>();
	int nVars;
	
	public void report_error(String message, SyntaxNode info) {
		error  = true;
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null)? 0: info.getLine();
		if(line !=0) {
			msg.append(" na linij ").append(line);
			
		}
		log.error(msg.toString());
	}
	
	public void report_info(String message, SyntaxNode info) {
		StringBuilder msg = new StringBuilder(message);
		
		int line = (info == null)? 0: info.getLine();
		
		if(line != 0) {
			msg.append(" na liniji ").append(line);
		}
		
		log.info(msg.toString());
	}
	
	public boolean isError() {
		return error;
	}
	
	/*SEMANTIC PASS CODE*/
	
	@Override
	public void visit(ProgramName programName)
	{
		myProgram = Tab.insert(Obj.Prog, programName.getI1(), Tab.noType);
		Tab.openScope();
		Tab.insert(Obj.Con, "eol", Tab.charType).setAdr('\n');

		

	}
	
	@Override
	public void visit(ProgramOk program)
	{
		nVars = Tab.currentScope().getnVars();
		Tab.chainLocalSymbols(myProgram);
		Tab.closeScope();
		myProgram = null;
		if (mainMethod == null) {
	        report_error("Nema main metode u programu!", program);
		}
		else 
		{
			if(mainMethod.getType() != Tab.noType) {
				report_error("Main metoda mora biti tipa void!", program);
			}
			//getLevel-broj formalnih argumenata metode
			if(mainMethod.getLevel()!=0)
			{
				report_error("Main metoda ne sme imati argumente", program);
			}
		}
	}
	
	@Override
	public void visit(Type Type) {
		Obj typeObj = Tab.find(Type.getI1());
		if(typeObj == Tab.noObj) {
			report_error("Nepostojeci tip podatka: " + Type.getI1(), Type);
			Type.struct=myType = Tab.noType;
		}
		else if(typeObj.getKind() != Obj.Type)
		{
			report_error("Neadekvatan tip podatka: " + Type.getI1(), Type);
			Type.struct=myType = Tab.noType;
		}
		else
		{
			Type.struct= myType = typeObj.getType();
		}
	}

	@Override
	public void visit(ConstDecl ConstDecl) {
		Obj conObj = Tab.find(ConstDecl.getI1());
		if(conObj != Tab.noObj)
		{
			report_error("Konstanta sa imenom " + ConstDecl.getI1() + " vec postoji!", ConstDecl);
		}
		else
		{
			if(myConType.assignableTo(myType))
			{
				conObj = Tab.insert(Obj.Con, ConstDecl.getI1(), myType);
				conObj.setAdr(myConstant);
			}
			else
			{
				report_error("Tip promenljive " +ConstDecl.getI1() + " nije adekvatan.", ConstDecl);
			}
			
		}
		
	}
	
	@Override
	public void visit(ConstDeclMoreIdent ConstDeclMoreIdent) {
		Obj conObj = Tab.find(ConstDeclMoreIdent.getI1());
		if(conObj != Tab.noObj)
		{
			report_error("Konstanta sa imenom " + ConstDeclMoreIdent.getI1() + " vec postoji!", ConstDeclMoreIdent);
		}
		else
		{
			if(myConType.assignableTo(myType))
			{
				conObj = Tab.insert(Obj.Con, ConstDeclMoreIdent.getI1(), myType);
				conObj.setAdr(myConstant);
			}
			else
			{
				report_error("Tip promenljive " +ConstDeclMoreIdent.getI1() + " nije adekvatan.", ConstDeclMoreIdent);
			}
			
		}
	}
	
	@Override
	public void visit(ConstTypeBool ConstTypeBool) {
		myConstant = ConstTypeBool.getB1();
		myConType = boolType;
	}
	
	@Override
	public void visit(ConstTypeNum ConstTypeNum) {
		myConstant =  ConstTypeNum.getN1();
		myConType = Tab.intType;
	}
	
	@Override
	public void visit(ConstTypeChar ConstTypeChar) {
		myConstant = ConstTypeChar.getC1();
		myConType = Tab.charType;
	}
	
	// VAR DECLARATIONS
	
	@Override
	public void visit(VarDeclIdentOnceVar VarDeclIdentOnceVar) {
		//ime ne sme da bude deklarisano vise puta unutar istog opsega
		Obj varObj = null;
		if(currentMethod == null)
		{
			varObj= Tab.find(VarDeclIdentOnceVar.getI1());
		}
		else
		{
			//trazim u opsegu metode
			varObj=Tab.currentScope().findSymbol(VarDeclIdentOnceVar.getI1());
		}
		if(varObj == null || varObj == Tab.noObj)
		{
			varObj = Tab.insert(Obj.Var, VarDeclIdentOnceVar.getI1(), myType);
			
		}
		else
		{
			
			report_error("Promenljiva sa imenom " + VarDeclIdentOnceVar.getI1() + " vec postoji!", VarDeclIdentOnceVar);
				
			
		}
	}
	
	@Override
	public void visit(VarDeclIdentOnceArray VarDeclIdentOnceArray) {
		Obj varObj = null;
		if(currentMethod == null)
		{
			varObj= Tab.find(VarDeclIdentOnceArray.getI1());
		}
		else
		{
			varObj=Tab.currentScope().findSymbol(VarDeclIdentOnceArray.getI1());
		}
		if(varObj == null || varObj == Tab.noObj)
		{
			varObj = Tab.insert(Obj.Var, VarDeclIdentOnceArray.getI1(), new Struct(Struct.Array, myType));
			
		}
		else
		{
			
			report_error("Promenljiva sa imenom " + VarDeclIdentOnceArray.getI1() + " vec postoji!", VarDeclIdentOnceArray);
				
			
		}
	}
	
	//METHOD DECLARATIONS
	
	@Override
	public void visit(MethodRetAndNameVoid MethodRetAndNameVoid) {
		MethodRetAndNameVoid.obj = currentMethod = Tab.insert(Obj.Meth, MethodRetAndNameVoid.getI1(), Tab.noType);
		Tab.openScope();
		
		if(MethodRetAndNameVoid.getI1().equalsIgnoreCase("main"))
		{
			mainMethod = currentMethod;
			mainMethod.setLevel(0);
		}
		returnDone=false;
	}
	
	@Override
	public void visit(MethodRetAndNameType MethodRetAndNameType) {
		MethodRetAndNameType.obj = currentMethod = Tab.insert(Obj.Meth, MethodRetAndNameType.getI2(), myType);
		Tab.openScope();
		returnDone=false;
		
	}
	
	@Override
	public void visit(MethodDecl MethodDecl) {
		/*if(currentMethod.getType()!=Tab.noType)
		{
			if(!returnDone)
			{
				report_error("Potrebno je da postoji return", MethodDecl);
			}
			
		}*/
		if (currentMethod != null) {
	        Tab.chainLocalSymbols(currentMethod);
	        Tab.closeScope();
	    }
	    currentMethod = null;
		currentMethod = null;
	}
	
	//form par declarations
	@Override
	public void visit(FormParsIdentOnceVar FormParsIdentOnceVar) {
	    if (currentMethod == null) {
	        report_error("Semanticka greska.[FormParsIdentOnceVar]", FormParsIdentOnceVar);
	        return;
	    }

	    Obj formVarObj = Tab.currentScope().findSymbol(FormParsIdentOnceVar.getI1());

	    if (formVarObj == null || formVarObj == Tab.noObj) {

	        // Ubacujemo novi formalni parametar
	        formVarObj = Tab.insert(Obj.Var, FormParsIdentOnceVar.getI1(), myType);

	        // Redni broj parametra je trenutni level
	        formVarObj.setFpPos(currentMethod.getLevel() + 1);
	        // Povećavamo broj parametara metode
	        currentMethod.setLevel(currentMethod.getLevel() + 1);

	    } else {
	        report_error("Promenljiva sa imenom " + FormParsIdentOnceVar.getI1() + " vec postoji!", FormParsIdentOnceVar);
	    }
	}

	
	@Override
	public void visit(FormParsIdentOnceArray FormParsIdentOnceArray) {
	    if (currentMethod == null) {
	        report_error("Semanticka greska.[FormParsIdentOnceArray]", FormParsIdentOnceArray);
	        return;
	    }

	    Obj formVarObj = Tab.currentScope().findSymbol(FormParsIdentOnceArray.getI1());

	    if (formVarObj == null || formVarObj == Tab.noObj) {

	        // Ubacujemo novi parametar tipa niz
	        formVarObj = Tab.insert(
	            Obj.Var,
	            FormParsIdentOnceArray.getI1(),
	            new Struct(Struct.Array, myType)
	        );

	        // Pozicija parametra
	        formVarObj.setFpPos(currentMethod.getLevel() + 1);

	        // Povećavamo broj parametara metode
	        currentMethod.setLevel(currentMethod.getLevel() + 1);

	    } else {
	        report_error("Promenljiva sa imenom " + FormParsIdentOnceArray.getI1() + " vec postoji!", FormParsIdentOnceArray);
	    }
	}

	
	@Override
	public void visit(FormParsIdentMoreComma FormParsIdentMoreComma) {
	

	    Struct type = myType;

	    if (FormParsIdentMoreComma.getSquareOnce() instanceof SquareOnceTrue) {
	        type = new Struct(Struct.Array, myType);
	    }

	    Obj obj = Tab.currentScope().findSymbol(FormParsIdentMoreComma.getI2());
	    if (obj == null || obj==Tab.noObj) {
	    	obj = Tab.insert(Obj.Var, FormParsIdentMoreComma.getI2(), type);
		    obj.setFpPos(currentMethod.getLevel()+1);
		    currentMethod.setLevel(currentMethod.getLevel() + 1);
	        
	    }
	    else
	    {
	    	report_error("Parametar vec postoji: " + FormParsIdentMoreComma.getI2(), FormParsIdentMoreComma);
	        
	    }

	    
	}
	
	@Override
	public void visit(EnumStart EnumStart) {
		
			String name = EnumStart.getI1();
			if(Tab.find(name)!=Tab.noObj)
			{
				report_error("Enum vec postoji: " + name, EnumStart);
			}
			enumNames.add(name);
			currentEnumStruct = Tab.intType;
			currentEnumObj = Tab.insert(Obj.Type, name, currentEnumStruct);
			
			Tab.openScope();
			enumNextValue = 0;
			
			
		
		
		
		
	}
	
	@Override
	public void visit(EnumDeclList EnumDeclList) {
		Tab.chainLocalSymbols(currentEnumObj);
		Tab.closeScope();
		
		currentEnumStruct = null;
		currentEnumObj = null;
	}
	
	@Override
	public void visit(EnumDeclIdentOnce EnumDeclIdentOnce) {
		if(currentEnumObj == null) return;
		
		String name = EnumDeclIdentOnce.getI1();
		
		if(Tab.currentScope().findSymbol(name)!= null)
		{
			report_error("Enum konstanta vec postoji: "+name, EnumDeclIdentOnce);
		}
		int value = enumNextValue;
		if(EnumDeclIdentOnce.getEnumEqualNum() instanceof EnumEqualNumTrue eq)
		{
			value = eq.getN1();
		}
		
		Obj con = Tab.insert(Obj.Con, name, currentEnumStruct);
		con.setAdr(value);
		enumNextValue = value+1;
	}
	
	@Override
	public void visit(DesignatorChain designatorChain) {
		Obj base = designatorChain.getDesignatorEnumOrArrayName().obj;
		DesignatorMore more = designatorChain.getDesignatorMore();
		if(base==Tab.noObj || base == null)
		
		{
			
			designatorChain.obj = Tab.noObj;
			return;
		}
		//ako je ".IDENT"  Enum.CONST 
	    if (more instanceof DesignatorMoreDotIdent m) {
	        if (base.getKind() != Obj.Type || !enumNames.contains(base.getName())) {
	            report_error("Nije enum: " + base.getName(), designatorChain);
	            designatorChain.obj = Tab.noObj;
	            return;
	        }

	        Obj found = null;
	        for (Obj o : base.getLocalSymbols()) {
	            if (o.getName().equals(m.getI1())) {
	                found = o;
	                break;
	            }
	        }

	        if (found == null) {
	            report_error("Ne postoji enum konstanta: " + m.getI1(), designatorChain);
	            designatorChain.obj = Tab.noObj;
	        } else {
	        	designatorChain.obj = found;
	            m.obj = found;
	        }
	        return;
	    }
	    if (more instanceof DesignatorMoreDotLength) {
	        if (base.getType().getKind() != Struct.Array || base.getKind() != Obj.Var) {
	            report_error("length se moze koristiti samo nad nizom", designatorChain);
	            designatorChain.obj = Tab.noObj;
	        } else {
	        	designatorChain.obj = new Obj(Obj.Var, base.getName() + ".length", Tab.intType);

	        }
	        return;
	    }


	    // ostalo zabranjeno
	    report_error("Nedozvoljen oblik designatora", designatorChain);
	    designatorChain.obj = Tab.noObj;
		
		
		
	}
	
	
	
	
	
	
	
	
	//kontekstni uslovi
	
	@Override
	public void visit(DesignatorVar DesignatorVar) {
		Obj varObj = Tab.find(DesignatorVar.getI1());
		if(varObj == Tab.noObj)
		{
			report_error("Promenljiva kojoj se pristupa nije definisana: "+DesignatorVar.getI1() , DesignatorVar);
			DesignatorVar.obj = Tab.noObj;
		}
		else if(varObj.getKind() != Obj.Var && varObj.getKind()!=Obj.Con && varObj.getKind()!=Obj.Elem && varObj.getKind()!=Obj.Meth )
		{
			report_error("Neadekvatna promenljiva: " + DesignatorVar.getI1(), DesignatorVar);
			DesignatorVar.obj=Tab.noObj;
		}
		else
		{
			DesignatorVar.obj = varObj;
		}
	}
	
	@Override
	public void visit(DesignatorArrayName DesignatorArrayName) {
		Obj arrObj = Tab.find(DesignatorArrayName.getI1());
		if(arrObj == Tab.noObj)
		{
			report_error("Promenljiva kojoj se pristupa nije definisana: "+DesignatorArrayName.getI1() , DesignatorArrayName);
			DesignatorArrayName.obj = Tab.noObj;
		}
		else if(arrObj.getKind() != Obj.Var || arrObj.getType().getKind()!=Struct.Array )
		{
			report_error("Neadekvatna promenljiva: " + DesignatorArrayName.getI1(), DesignatorArrayName);
			DesignatorArrayName.obj=Tab.noObj;
		}
		else
		{
			DesignatorArrayName.obj = arrObj;
		}
	}
	
	@Override
	public void visit(DesignatorEnumOrArrayName DesignatorEnumOrArrayName) {
		Obj obj = Tab.find(DesignatorEnumOrArrayName.getI1());
		if(obj == Tab.noObj)
		{
			report_error("Promenljiva kojoj se pristupa nije definisana: "+DesignatorEnumOrArrayName.getI1() , DesignatorEnumOrArrayName);
			DesignatorEnumOrArrayName.obj = Tab.noObj;
			
		}
		else {
			{
				DesignatorEnumOrArrayName.obj = obj;
			}
		}
	}
	
	
	
	
	
	@Override
	public void visit(DesignatorElem DesignatorElem) {
		Obj arrObj = DesignatorElem.getDesignatorArrayName().obj;
		
		if(arrObj==Tab.noObj || arrObj.getType().getKind() != Struct.Array)
		{
			report_error("Indeksiranje je dozvoljeno samo nad nizom", DesignatorElem);
			DesignatorElem.obj = Tab.noObj;
		}
		//provera da li je indeks niza int, expr mi je vec obidjen
		else if(!DesignatorElem.getExpr().struct.equals(Tab.intType)) {
			report_error("Indeks niza nije int vrednost.", DesignatorElem);
			DesignatorElem.obj = Tab.noObj;
		}
		else
		{
			//element niza je elem
			DesignatorElem.obj = new Obj(Obj.Elem, arrObj.getName()+"[$]", arrObj.getType().getElemType());
		}
	}
	@Override
	public void visit(FactorOptionsChar FactorOptionsChar) {
		FactorOptionsChar.struct = Tab.charType;
	}
	
	@Override
	public void visit(FactorOptionsBool FactorOptionsBool) {
		FactorOptionsBool.struct = boolType;
		
	}
	@Override
	public void visit(FactorOptionsNumber FactorOptionsNumber) {
		FactorOptionsNumber.struct =Tab.intType;
	}
	
	@Override
	public void visit(FactorOptionsDesignator FactorOptionsDesignator) {
		Obj o = FactorOptionsDesignator.getDesignator().obj;
		if(FactorOptionsDesignator.getDesignator().obj==null || FactorOptionsDesignator.getDesignator().obj == Tab.noObj)
		{
			FactorOptionsDesignator.struct = Tab.noType;
		}
		else
		{
			//tip u struct 
			FactorOptionsDesignator.struct = FactorOptionsDesignator.getDesignator().obj.getType();
		}
		
	}
	
	@Override
	public void visit(FactorOptionsNew FactorOptionsNew) {
		
			FactorOptionsNew.struct = new Struct(Struct.Array, myType);
	}
	
	@Override
	public void visit(FactorOptionsExpr FactorOptionsExpr) {
		FactorOptionsExpr.struct = FactorOptionsExpr.getExpr().struct;
	}
	
	@Override
	public void visit(FactorOptionsDesActPars FactorOptionsDesActPars) {
		if(FactorOptionsDesActPars.getDesignator().obj.getKind() != Obj.Meth)
		{
			report_error("Poziv neadekvatne metode " + FactorOptionsDesActPars.getDesignator().obj.getName(), FactorOptionsDesActPars);
			FactorOptionsDesActPars.struct = Tab.noType;
		}
		else
		{
			checkActPars(FactorOptionsDesActPars.getDesignator().obj, actParsList, FactorOptionsDesActPars);
			FactorOptionsDesActPars.struct = FactorOptionsDesActPars.getDesignator().obj.getType();
		}
		actParsList.clear();
	}
	
	
	@Override
	public void visit(Factor Factor) {
		if(Factor.getUnary() instanceof UnaryMinus)
		{
			if(Factor.getFactorOptions().struct.equals(Tab.intType))
			{
				Factor.struct = Tab.intType;
			}
			else
			{
				report_error("Negacija ne int vrednosti ", Factor);
				Factor.struct = Tab.noType;
			}
		}
		else
		{
			Factor.struct = Factor.getFactorOptions().struct;
		}
	}
	
	//expr
	@Override
	public void visit(Expr Expr) {
		Expr.struct=Expr.getExprOptions().struct;
	}
	
	@Override
	public void visit(ExprOptionsSimple ExprOptionsSimple) {
		ExprOptionsSimple.struct = ExprOptionsSimple.getSimpleExpr().struct;
	}
	
	@Override
	public void visit(ExprOptionsTernary ExprOptionsTernary) {
		Struct condType = ExprOptionsTernary.getCondition().struct;
		Struct expr1 = ExprOptionsTernary.getTernaryExpr1().getExpr().struct;
		Struct expr2 = ExprOptionsTernary.getTernaryExpr2().getExpr().struct;
		
		if(!condType.equals(boolType))
		{
			report_error("Uslov u ternarnom operatoru nije bool", ExprOptionsTernary);
			ExprOptionsTernary.struct = Tab.noType;
		}
		if(!expr1.equals(expr2))
		{
			report_error("Drugi i treci izraz ternarnog operatora nisu istog tipa", ExprOptionsTernary);
			ExprOptionsTernary.struct = Tab.noType;
		}
		else
			{
			ExprOptionsTernary.struct = expr1;
			}
	}
	@Override
	public void visit(SimpleExprTerm SimpleExprTerm) {
		SimpleExprTerm.struct = SimpleExprTerm.getAddopTermList().struct;
	}
	
	@Override
	public void visit(Term Term) {
		Term.struct = Term.getMulopFactorList().struct;
	}
	
	@Override
	public void visit(MulopFactorListMulop MulopFactorListMulop) {
		Struct left = MulopFactorListMulop.getMulopFactorList().struct;
		Struct right = MulopFactorListMulop.getFactor().struct;
		if(left.equals(Tab.intType) && right.equals(Tab.intType)) {
			MulopFactorListMulop.struct = Tab.intType;
		}
		else
		{
			report_error("Mulop operacija vrednosti koje nisu int", MulopFactorListMulop);
			MulopFactorListMulop.struct = Tab.noType;
		}
	}
	
	@Override
	public void visit(AddopTermListYes AddopTermListYes) {
		Struct left = AddopTermListYes.getAddopTermList().struct;
		Struct right = AddopTermListYes.getTerm().struct;
		if(left.equals(Tab.intType) && right.equals(Tab.intType)) {
			AddopTermListYes.struct = Tab.intType;
		}
		else
		{
			report_error("Addop operacija vrednosti koje nisu int", AddopTermListYes);
			AddopTermListYes.struct = Tab.noType;
		}
	}
	
	@Override
	public void visit(AddopTermListE AddopTermListE) {
		AddopTermListE.struct = AddopTermListE.getTerm().struct;
	}
	
	@Override
	public void visit(MulopFactorListE MulopFactorListE) {
	    MulopFactorListE.struct = MulopFactorListE.getFactor().struct;
	}

	
	//des stat
	
	@Override
	public void visit(DesignatorStatementAssign DesignatorStatementAssign) {
		int kind = DesignatorStatementAssign.getDesignator().obj.getKind();
		if(kind != Obj.Var && kind !=Obj.Fld && kind != Obj.Elem)
		{
			report_error("Dodela u neadekvatnu promenljivu " + DesignatorStatementAssign.getDesignator().obj.getName(), DesignatorStatementAssign);
		}
		else if(!DesignatorStatementAssign.getExpr().struct.assignableTo(DesignatorStatementAssign.getDesignator().obj.getType()))
		{
			report_error("Neadekvatna dodela vrednosti u promenljivu " + DesignatorStatementAssign.getDesignator().obj.getName(), DesignatorStatementAssign);
		}
	}
	
	@Override
	public void visit(DesignatorStatementInc DesignatorStatementInc) {
		int kind = DesignatorStatementInc.getDesignator().obj.getKind();
		if(kind != Obj.Var && kind !=Obj.Fld && kind != Obj.Elem)
		{
			report_error("Inkrement neadekvatne promenljive " + DesignatorStatementInc.getDesignator().obj.getName(), DesignatorStatementInc);
		}
		else if(!DesignatorStatementInc.getDesignator().obj.getType().equals(Tab.intType)){
			report_error("Inkrement ne int promenljive " + DesignatorStatementInc.getDesignator().obj.getName(), DesignatorStatementInc);
			
		}
	}
	
	@Override
	public void visit(DesignatorStatementDec DesignatorStatementDec) {
		int kind = DesignatorStatementDec.getDesignator().obj.getKind();
		if(kind != Obj.Var && kind !=Obj.Fld && kind != Obj.Elem)
		{
			report_error("Dekrement neadekvatne promenljive " + DesignatorStatementDec.getDesignator().obj.getName(), DesignatorStatementDec);
		}
		else if(!DesignatorStatementDec.getDesignator().obj.getType().equals(Tab.intType)){
			report_error("Dekrement ne int promenljive " + DesignatorStatementDec.getDesignator().obj.getName(), DesignatorStatementDec);
			
		}
		
		
	}
	
	@Override
	public void visit(DesignatorStatementActPar DesignatorStatementActPar) {
		if(DesignatorStatementActPar.getDesignator().obj.getKind() != Obj.Meth)
		{
			report_error("Poziv neadekvatne metode: " + DesignatorStatementActPar.getDesignator().obj.getName(), DesignatorStatementActPar);
		}
		else
		{
			checkActPars(DesignatorStatementActPar.getDesignator().obj, actParsList, DesignatorStatementActPar);
		}
		actParsList.clear();
	}
	
	
	//condition
	
	@Override
	public void visit(ConditionOk ConditionOk) {
		ConditionOk.struct = ConditionOk.getCondTermList().struct;
	}
	
	@Override
	public void visit(CondTermListMore CondTermListMore) {
		Struct left = CondTermListMore.getCondTermList().struct;
		Struct right = CondTermListMore.getCondTerm().struct;
		if(left.equals(boolType) && right.equals(boolType))
		{
			CondTermListMore.struct=boolType;
		}
		else
		{
			report_error("Or operacija ne bool vrednosti", CondTermListMore);
			CondTermListMore.struct=Tab.noType;
		}
	}
	
	@Override
	public void visit(CondTermListE CondTermListE) {
		CondTermListE.struct = CondTermListE.getCondTerm().struct;
	}
	
	@Override
	public void visit(CondTerm CondTerm) {
		CondTerm.struct = CondTerm.getCondFactList().struct;
	}
	
	@Override
	public void visit(CondFactListE CondFactListE) {
		CondFactListE.struct = CondFactListE.getCondFact().struct;
	}
	
	@Override
	public void visit(CondFactListMore CondFactListMore) {
		Struct left = CondFactListMore.getCondFactList().struct;
		Struct right = CondFactListMore.getCondFact().struct;
		if(left.equals(boolType) && right.equals(boolType))
		{
			CondFactListMore.struct=boolType;
		}
		else
		{
			report_error("And operacija ne bool vrednosti", CondFactListMore);
			CondFactListMore.struct=Tab.noType;
		}
	}
	
	@Override
	public void visit(CondFactExpr CondFactExpr) {
		if(!CondFactExpr.getSimpleExpr().struct.equals(boolType))
		{
			report_error("Operand nije tipa bool", CondFactExpr);
			CondFactExpr.struct=Tab.noType;
		}
		else
		{
			CondFactExpr.struct=boolType;
		}
	}
	
	@Override
	public void visit(CondFactExprRelop CondFactExprRelop) {
		Struct left = CondFactExprRelop.getSimpleExpr().struct;
		Struct right = CondFactExprRelop.getSimpleExpr1().struct;
		if(left.compatibleWith(right))
		{
			if(left.isRefType() || right.isRefType())
			{
				if(CondFactExprRelop.getRelop() instanceof RelopEquals || CondFactExprRelop.getRelop() instanceof RelopNotEquals){
					CondFactExprRelop.struct=boolType;
				}
				else
				{
					report_error("Poredjenje nizova/klasa sa neadekvatnim relacionim operatorom" , CondFactExprRelop);
					CondFactExprRelop.struct=Tab.noType;
				}
			}
			else
			{
				CondFactExprRelop.struct=boolType;
			}
		}
		else
		{
			report_error("Logicki operandi nisu kompatibilni", CondFactExprRelop);
			CondFactExprRelop.struct=Tab.noType;
		}
	}

	
	//statement
	
	@Override
	public void visit(StatementPrint StatementPrint) {
		if(StatementPrint.getExpr().struct!=Tab.intType && StatementPrint.getExpr().struct!=Tab.charType && StatementPrint.getExpr().struct!=boolType)
		{
			report_error("Promenljiva u print-u nije dobrog tipa", StatementPrint);
		}
	}
	
	
	@Override
	public void visit(StatementRead StatementRead) {
		Obj obj = StatementRead.getDesignator().obj;
		if(obj.getKind() != Obj.Elem && obj.getKind() != Obj.Fld && obj.getKind()!=Obj.Var)
		{
			report_error("Designator nije ni promenljiva ni polje ni element niza", StatementRead);
		}
		else
		{
			Struct objType = StatementRead.getDesignator().obj.getType();
			if(objType!=Tab.intType && objType != Tab.charType && objType != boolType)
			{
				report_error("Designator nije dobrog tipa", StatementRead);
			}
		}
	}
	
	@Override
	public void visit(StatementIf StatementIf) {
		//ovde mi je condition vec obidjen
		Struct condType = StatementIf.getCondition().struct;
		if(!condType.equals(boolType) )
		{
			report_error("Uslov u ternarnom operatoru nije bool", StatementIf);
			
		}
	}
	
	@Override
	public void visit(StatementFor StatementFor) {
		ConditionOnce condition = StatementFor.getConditionOnce();
		if(condition instanceof ConditionOnceYes)
		{
			Struct condType = ((ConditionOnceYes)condition).getCondition().struct;
			if(!condType.equals(boolType))
			{
				report_error("Uslov u for naredbi mora biti tipa bool", StatementFor);
			}
		}
		
		loopDepth++;
		
	}
	@Override
	public void visit(Statement Statement) {
		if(Statement instanceof StatementFor)
		{
			loopDepth--;
		}
		if(Statement instanceof StatementSwitch)
		{
			//switchDepth--;
		}
	}
	private boolean insideSwitch(SyntaxNode node) {
	    while (node != null) {
	        if (node instanceof StatementSwitch) return true;
	        node = node.getParent();
	    }
	    return false;
	}
	private boolean insideFor(SyntaxNode node) {
	    while (node != null) {
	        if (node instanceof StatementFor) return true;
	        node = node.getParent();
	    }
	    return false;
	}

	@Override
	public void visit(StatementBreak StatementBreak) {
		if(!insideFor(StatementBreak) && !insideSwitch(StatementBreak))
		{
			report_error("Break se ne nalazi u for/switch naredbi", StatementBreak);
		}
	}
	@Override
	public void visit(StatementContinue StatementContinue) {
		if(!insideFor(StatementContinue))
		{
			report_error("Continue se ne nalazi u for naredbi", StatementContinue);
		}
	}
	
	@Override
	public void visit(StatementSwitch StatementSwitch) {
		Struct exprType = StatementSwitch.getExpr().struct;
		
		if(!exprType.equals(Tab.intType))
		{
			report_error("Expr u switchu mora biti tipa int", StatementSwitch);
		}
		
		//switchDepth++;
		caseConsts.clear();
		
	}
	
	@Override
	public void visit(SwitchCaseEpsilon SwitchCaseEpsilon) {
		
	}
	
	@Override
	public void visit(SwitchCaseYes SwitchCaseYes) {
		int value = SwitchCaseYes.getCaseLabel().getN1();
		if(caseConsts.contains(value))
		{
			report_error("Duplirana case konstanta: "+value, SwitchCaseYes);
		}
		else
		{
			caseConsts.add(value);
		}
	}
	
	@Override
	public void visit(StatementReturn StatementReturn) {
		if(currentMethod == null)
		{
			report_error("Return mora biti unutar funkcije", StatementReturn);
		}
		/*else if(StatementReturn.getExprOnce() instanceof ExprOnceEpsilon)
		{
			if(currentMethod.getType().getKind() != Struct.None)
			{
				report_error("Ovo nije VOID metoda, mora da postoji povratna vrednost", StatementReturn);
			}
		}
		else if(StatementReturn.getExprOnce() instanceof ExprOnceYes)
		{
			if(currentMethod.getType().getKind() != StatementReturn.getExprOnce().struct.getKind())
			{
				report_error("Povratna vrednost ne odgovara zahtevanoj" , StatementReturn);
			}
		}
		else
		{
			if(currentMethod.getType()!=Tab.noType)
			{
				report_error("Metoda koja nije void mora vratiti vrednost" , StatementReturn);
			}
		}
		returnDone = true;*/
		
		Struct methodType = currentMethod.getType();

	    
	    if (StatementReturn.getExprOnce() instanceof ExprOnceYes e) {

	        Struct exprType = e.getExpr().struct;

	        if (methodType == Tab.noType) {
	            report_error("Void metoda ne sme imati return sa vrednoscu", StatementReturn);
	        }
	        else if (exprType == Tab.noType || !exprType.assignableTo(methodType)) {
	            report_error("Povratna vrednost nije kompatibilna sa tipom metode", StatementReturn);
	        }
	    }
	   
	    else {
	        if (methodType != Tab.noType) {
	            report_error("Metoda koja nije void mora vratiti vrednost", StatementReturn);
	        }
	    }

	    returnDone = true;
	}
	
	
	//act pars
	
	private void checkActPars(Obj method, List<Struct> actualArgs, SyntaxNode node )
	{
		List<Obj> formals = new ArrayList<Obj>();
		
		//i argumenti i lokalne promenljive metode
		List<Obj> locals = new ArrayList<>(method.getLocalSymbols());

		//broj formalnih argumenata
	    int paramCount = method.getLevel();

	    for (int i = 0; i < paramCount && i < locals.size(); i++) {
	        formals.add(locals.get(i));
	    }
		
		if(formals.size() != actualArgs.size())
		{
			report_error("Broj stvarnih i formalnih argumenata se ne poklapa", node);
			return;
					
		}
		
		for(int i=0;i<formals.size();i++)
		{
			Struct formalType = formals.get(i).getType();
			Struct actualType = actualArgs.get(i);
			
			if(!actualType.assignableTo(formalType))
			{
				report_error("Neodgovarajuci tip argumenta na poziciji " + (i+1), node);
			}
		}
	}
	
	@Override
	public void visit(ExprListE ExprListE) {
		
		actParsList.add(ExprListE.getExpr().struct);
	}
	
	@Override
	public void visit(ExprListYes ExprListYes) {
		actParsList.add(ExprListYes.getExpr().struct);
	}
	
	
	
	
}
