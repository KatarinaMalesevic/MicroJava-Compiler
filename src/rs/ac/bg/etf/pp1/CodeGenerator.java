package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import rs.ac.bg.etf.pp1.ast.AddopMinus;
import rs.ac.bg.etf.pp1.ast.AddopPlus;
import rs.ac.bg.etf.pp1.ast.AddopTermListYes;
import rs.ac.bg.etf.pp1.ast.CaseLabel;
import rs.ac.bg.etf.pp1.ast.CondFactExpr;
import rs.ac.bg.etf.pp1.ast.CondFactExprRelop;
import rs.ac.bg.etf.pp1.ast.CondTerm;
import rs.ac.bg.etf.pp1.ast.Condition;
import rs.ac.bg.etf.pp1.ast.ConditionOk;
import rs.ac.bg.etf.pp1.ast.ConditionOnceYes;
import rs.ac.bg.etf.pp1.ast.DesignatorArrayName;
import rs.ac.bg.etf.pp1.ast.DesignatorChain;
import rs.ac.bg.etf.pp1.ast.DesignatorEnumOrArrayName;
import rs.ac.bg.etf.pp1.ast.DesignatorMore;
import rs.ac.bg.etf.pp1.ast.DesignatorMoreDotLength;
import rs.ac.bg.etf.pp1.ast.DesignatorStatementActPar;
import rs.ac.bg.etf.pp1.ast.DesignatorStatementAssign;
import rs.ac.bg.etf.pp1.ast.DesignatorStatementDec;
import rs.ac.bg.etf.pp1.ast.DesignatorStatementInc;
import rs.ac.bg.etf.pp1.ast.DesignatorStatementOnceEpsilon;
import rs.ac.bg.etf.pp1.ast.DesignatorStatementOnceYes;
import rs.ac.bg.etf.pp1.ast.Else;
import rs.ac.bg.etf.pp1.ast.ElseOnceEpsilon;
import rs.ac.bg.etf.pp1.ast.ElseOnceYes;
import rs.ac.bg.etf.pp1.ast.ExprOptionsTernary;
import rs.ac.bg.etf.pp1.ast.Factor;
import rs.ac.bg.etf.pp1.ast.FactorOptionsBool;
import rs.ac.bg.etf.pp1.ast.FactorOptionsChar;
import rs.ac.bg.etf.pp1.ast.FactorOptionsDesActPars;
import rs.ac.bg.etf.pp1.ast.FactorOptionsDesignator;
import rs.ac.bg.etf.pp1.ast.FactorOptionsNew;
import rs.ac.bg.etf.pp1.ast.FactorOptionsNumber;
import rs.ac.bg.etf.pp1.ast.ForBodyStart;
import rs.ac.bg.etf.pp1.ast.ForConditionStart;
import rs.ac.bg.etf.pp1.ast.ForUpdateStart;
import rs.ac.bg.etf.pp1.ast.MethodDecl;
import rs.ac.bg.etf.pp1.ast.MethodRetAndNameType;
import rs.ac.bg.etf.pp1.ast.MethodRetAndNameVoid;
import rs.ac.bg.etf.pp1.ast.MulopDiv;
import rs.ac.bg.etf.pp1.ast.MulopFactorListMulop;
import rs.ac.bg.etf.pp1.ast.MulopMod;
import rs.ac.bg.etf.pp1.ast.MulopMul;
import rs.ac.bg.etf.pp1.ast.NumberOnceYes;
import rs.ac.bg.etf.pp1.ast.Relop;
import rs.ac.bg.etf.pp1.ast.RelopEquals;
import rs.ac.bg.etf.pp1.ast.RelopGreater;
import rs.ac.bg.etf.pp1.ast.RelopGreaterEq;
import rs.ac.bg.etf.pp1.ast.RelopLess;
import rs.ac.bg.etf.pp1.ast.RelopLessEq;
import rs.ac.bg.etf.pp1.ast.RelopNotEquals;
import rs.ac.bg.etf.pp1.ast.Statement;
import rs.ac.bg.etf.pp1.ast.StatementBreak;
import rs.ac.bg.etf.pp1.ast.StatementContinue;
import rs.ac.bg.etf.pp1.ast.StatementFor;
import rs.ac.bg.etf.pp1.ast.StatementPrint;
import rs.ac.bg.etf.pp1.ast.StatementRead;
import rs.ac.bg.etf.pp1.ast.StatementReturn;
import rs.ac.bg.etf.pp1.ast.StatementSwitch;
import rs.ac.bg.etf.pp1.ast.SwitchCase;
import rs.ac.bg.etf.pp1.ast.SwitchCaseEpsilon;
import rs.ac.bg.etf.pp1.ast.SwitchCaseYes;
import rs.ac.bg.etf.pp1.ast.SwitchStart;
import rs.ac.bg.etf.pp1.ast.TernaryExpr1;
import rs.ac.bg.etf.pp1.ast.TernaryExpr2;
import rs.ac.bg.etf.pp1.ast.UnaryMinus;
import rs.ac.bg.etf.pp1.ast.VisitorAdaptor;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;

public class CodeGenerator extends VisitorAdaptor {
	
	private int mainPC;
	public int getMainPC() {
		return mainPC;
	}
	
	private void initPredeclaredMethods()
	{
		Obj ordMethod = Tab.find("ord");
        Obj chrMethod = Tab.find("chr");
        ordMethod.setAdr(Code.pc);
        chrMethod.setAdr(Code.pc);
        Code.put(Code.enter);
        Code.put(1);
        Code.put(1);
        Code.put(Code.load_n);//stavi prvi par
        Code.put(Code.exit);
        Code.put(Code.return_);
 
        Obj lenMethod = Tab.find("len");
        lenMethod.setAdr(Code.pc);
        Code.put(Code.enter);
        Code.put(1);
        Code.put(1);
        Code.put(Code.load_n);//referenca na niz
        Code.put(Code.arraylength);//s
        Code.put(Code.exit);
        Code.put(Code.return_);
		
	}
	CodeGenerator() {
		this.initPredeclaredMethods();
	}
	private Obj currentMethod = null;
	//method
	@Override
	public void visit(MethodRetAndNameVoid MethodRetAndNameVoid) {
		currentMethod = MethodRetAndNameVoid.obj;
		MethodRetAndNameVoid.obj.setAdr(Code.pc);//definicija metode, odnosno adresa se cuva
		if(MethodRetAndNameVoid.getI1().equals("main")) {
			this.mainPC = Code.pc;
		}
		Code.put(Code.enter);
		Code.put(MethodRetAndNameVoid.obj.getLevel());//b1
		Code.put(MethodRetAndNameVoid.obj.getLocalSymbols().size());
	}
	
	@Override
	public void visit(MethodRetAndNameType MethodRetAndNameType) {
		currentMethod = MethodRetAndNameType.obj;//dodato
		MethodRetAndNameType.obj.setAdr(Code.pc);
		if(MethodRetAndNameType.getI2().equals("main")) {
			this.mainPC = Code.pc;
		}
		Code.put(Code.enter);
		Code.put(MethodRetAndNameType.obj.getLevel());//b1
		Code.put(MethodRetAndNameType.obj.getLocalSymbols().size());
	}
	@Override
	public void visit(MethodDecl MethodDecl) {
		if(currentMethod.getType() == Tab.noType)
		{
			Code.put(Code.exit);
			Code.put(Code.return_);
		}
		else
		{
			//Code.put(Code.exit);//dodat, provera u rantajmu za non void return
			Code.put(Code.trap);
			Code.put(1);
		}
		currentMethod= null;
		
	}
	
	//single statements
	@Override
	public void visit(StatementPrint StatementPrint) {
		//number once, na koliko mesta se ispisuje
		if(StatementPrint.getNumberOnce() instanceof NumberOnceYes)
		{
			int width = ((NumberOnceYes) StatementPrint.getNumberOnce()).getN1();
	        Code.loadConst(width);
		}
		else
		{
			Code.loadConst(0);
		}
		if(StatementPrint.getExpr().struct.equals(Tab.charType))
		{
			Code.put(Code.bprint);
		}
		else
		{
			Code.put(Code.print);
		}
		
		
		
	}
	
	@Override
	public void visit(StatementReturn StatementReturn) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(StatementRead StatementRead) {
		if(StatementRead.getDesignator().obj.getType().equals(Tab.charType))
		{
			Code.put(Code.bread);
		}
		else
		{
			Code.put(Code.read);
		}
		Code.store(StatementRead.getDesignator().obj);
	}
	@Override
	public void visit(FactorOptionsNumber FactorOptionsNumber) {
		Code.loadConst(FactorOptionsNumber.getN1());
	}
	
	@Override
	public void visit(FactorOptionsChar FactorOptionsChar) {
		Code.loadConst(FactorOptionsChar.getC1());
	}
	
	@Override
	public void visit(FactorOptionsBool FactorOptionsBool) {
		Code.loadConst(FactorOptionsBool.getB1());
	}
	
	@Override
	public void visit(FactorOptionsDesignator FactorOptionsDesignator) {
		Obj o = FactorOptionsDesignator.getDesignator().obj;
		if( o!= null && o.getName().endsWith(".length"))
		{
			return;
		}
		else
		{
			Code.load(o);
		}
		
	}
	@Override
	public void visit(FactorOptionsDesActPars FactorOptionsDesActPars) {
		int offset = FactorOptionsDesActPars.getDesignator().obj.getAdr() - Code.pc;
		Code.put(Code.call);
		Code.put2(offset);
	}
	
	
	@Override
	public void visit(FactorOptionsNew FactorOptionsNew) {
		Code.put(Code.newarray);
		if(FactorOptionsNew.getType().struct.equals(Tab.charType))
		{
			Code.put(0);
		}
		else
		{
			Code.put(1);
		}
	}
	
	@Override
	public void visit(DesignatorArrayName DesignatorArrayName) {
		Code.load(DesignatorArrayName.obj); //adresa niza
	}
	
	@Override
	public void visit(DesignatorStatementAssign DesignatorStatementAssign) {
		Code.store(DesignatorStatementAssign.getDesignator().obj);
	}
	
	@Override
	public void visit(DesignatorStatementActPar DesignatorStatementActPar) {
		int offset = DesignatorStatementActPar.getDesignator().obj.getAdr() - Code.pc;
		Code.put(Code.call);
		Code.put2(offset);
		
		if(DesignatorStatementActPar.getDesignator().obj.getType() != Tab.noType)
		{
			Code.put(Code.pop);
		}
		
		
	}
	@Override
	public void visit(Factor Factor) {
		if(Factor.getUnary() instanceof UnaryMinus)
		{
			Code.put(Code.neg);
		}
	}
	
	@Override
	public void visit(AddopTermListYes AddopTermListYes) {
		if(AddopTermListYes.getAddop() instanceof AddopPlus)
		{
			Code.put(Code.add);
		}
		else if(AddopTermListYes.getAddop() instanceof AddopMinus)
		{
			Code.put(Code.sub);
		}
	}
	
	@Override
	public void visit(MulopFactorListMulop MulopFactorListMulop) {
		if(MulopFactorListMulop.getMulop() instanceof MulopMul){
			Code.put(Code.mul);
		}
		else if(MulopFactorListMulop.getMulop() instanceof MulopDiv)
		{
			Code.put(Code.div);
		}
		else if(MulopFactorListMulop.getMulop() instanceof MulopMod)
		{
			Code.put(Code.rem);
		}
		
}
	
	//des statement
	
	@Override
	public void visit(DesignatorStatementInc DesignatorStatementInc) {
		
		if(DesignatorStatementInc.getDesignator().obj.getKind()== Obj.Elem)
		{
			Code.put(Code.dup2);
		}
		
		Code.load(DesignatorStatementInc.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.store(DesignatorStatementInc.getDesignator().obj);
	}
	
	
	@Override
	public void visit(DesignatorStatementDec DesignatorStatementDec) {
		if(DesignatorStatementDec.getDesignator().obj.getKind()== Obj.Elem)
		{
			Code.put(Code.dup2);
		}
		Code.load(DesignatorStatementDec.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.sub);
		Code.store(DesignatorStatementDec.getDesignator().obj);
	}
	
	
	
	
	@Override
	public void visit(DesignatorChain DesignatorChain) {
		DesignatorMore more = DesignatorChain.getDesignatorMore();
		if(more instanceof DesignatorMoreDotLength)
		{
			Code.load(DesignatorChain.getDesignatorEnumOrArrayName().obj);
			Code.put(Code.arraylength);
		}
	}
	
	//condition
	private int relop(Relop r)
	{
		if(r instanceof RelopEquals) {
			return Code.eq;
		}
		else if(r instanceof RelopNotEquals)
			return Code.ne;
		else if(r instanceof RelopLess)
			return Code.lt;
		else if(r instanceof RelopLessEq)
			return Code.le;
		else if(r instanceof RelopGreater)
			return Code.gt;
		else if(r instanceof RelopGreaterEq)
			return Code.ge;
		else
			return 0;
	}
	private Stack<Integer> skipCondFact = new Stack<>(); //punim adr u kojima se desio netacan uslov u condfactu
	private Stack<Integer> skipCondition = new Stack<>(); //punim adr u kojima se desio netacan uslov u condfactu
	//tacne, jer ne mora vise da radi sa cond
	private Stack<Integer> skipThen = new Stack<>(); //punim adr u kojima se desio netacan uslov u condfactu
	private Stack<Integer> skipElse = new Stack<>(); //punim adr u kojima se desio netacan uslov u condfactu
	private boolean inForCondition;
	
	@Override
	public void visit(CondFactExprRelop CondFactExprRelop) {

	    Code.putFalseJump(relop(CondFactExprRelop.getRelop()), 0);
	    skipCondFact.push(Code.pc - 2);
	    
	}
	@Override
	public void visit(CondFactExpr CondFactExpr) {

	    Code.loadConst(0);

	    Code.putFalseJump(Code.ne, 0);

	    
	        skipCondFact.push(Code.pc - 2);
	    
	}

	
	

	
	
	@Override
	public void visit(CondTerm CondTerm) {
		
		//tacni
	    Code.putJump(0);//tacne bacimo na then
	    skipCondition.push(Code.pc - 2);
	    //netacne vratim
	    while(!skipCondFact.empty()) {
	        Code.fixup(skipCondFact.pop());
	    }
		
		
	}
	
	@Override
	public void visit(ConditionOk ConditionOk) {
		

		//ovo je then zapravo
			//netacni
	        Code.putJump(0);//netacne na else
	        skipThen.push(Code.pc - 2);

	        while (!skipCondition.empty()) {
	            Code.fixup(skipCondition.pop());
	        }
	        //tacne
	    
	    
	}



	@Override
	public void visit(ElseOnceEpsilon ElseOnceEpsilon) {
		//tacne
		//vratiti netacne
		if (!skipThen.isEmpty()) {
	        Code.fixup(skipThen.pop());
	    }
		//tacne+netacne
	}
	
	@Override
	public void visit(ElseOnceYes ElseOnceYes) {
		//ovde su nam netacne
		Code.fixup(skipElse.pop());//vracamo sve tacne
		//tacne+netacne
	}
	
	@Override
	public void visit(Else Else) {
		//izbacujemo tacne
		Code.putJump(0);
		skipElse.push(Code.pc - 2);
		//vratimo netacne
		if (!skipThen.isEmpty()) {
	        Code.fixup(skipThen.pop());
	    }
	}
	
	//FOR SKOK
	
	
// ================= FOR =================

	private Stack<Integer> forCondStart = new Stack<>();      // adresa pocetka provere uslova
	private Stack<Integer> forUpdateStart = new Stack<>();    // adresa pocetka update koda
	private Stack<Integer> forSkipUpdate = new Stack<>();     // skok kojim preskacemo update prvi put
	private Stack<Boolean> forHasCond = new Stack<>();        // da li for ima Condition
	private Stack<Integer> forContinueTarget = new Stack<>();

	private Stack<List<Integer>> forBreaks = new Stack<>();
	private Stack<List<Integer>> forContinues = new Stack<>();

	@Override
	public void visit(ForConditionStart ForConditionStart) {
	    // ovde pocinje provera uslova (odmah posle prve ';' u for)
	    forCondStart.push(Code.pc);//ADRESA GDE POCINJE PROVERA USLOVA

	    forHasCond.push(false);//pretpostavka da uslova nema, dok ne dodjemo do ConditionYes

	    forBreaks.push(new ArrayList<>());
	    forContinues.push(new ArrayList<>());
	}

	
	@Override
	public void visit(ConditionOnceYes n) {
	    forHasCond.pop();
	    forHasCond.push(true);//postoji uslov za ovaj for
	}

	@Override
	public void visit(ForUpdateStart n) {
	    // preskoci UPDATE prvi put i idi na BODY
	    Code.putJump(0);
	    forSkipUpdate.push(Code.pc - 2);

	    // ovde pocinje UPDATE kod (generise se pre body-ja, ali se preskace prvi put)
	    forUpdateStart.push(Code.pc);
	}

	@Override
	public void visit(ForBodyStart n) {
		
	    // update je vec izgenerisan; nakon UPDATE treba da idemo nazad na uslov
	    int condStart = forCondStart.peek();

	    Code.putJump(condStart);

	    // sada smo tacno na pocetku BODY-ja  zakrpi skok koji je preskocio update
	    Code.fixup(forSkipUpdate.pop());
	    
	    forContinueTarget.push(forUpdateStart.peek());
	}

	@Override
	public void visit(StatementFor n) {
		//kraj jedne iteracije
	    int updateStart = forUpdateStart.pop();
	    int condStart = forCondStart.pop();

	    // kraj BODY-ja -> idi na UPDATE
	    Code.putJump(updateStart);

	    // ovde je izlaz iz for-a
	    int exitAddr = Code.pc;

	    // ako postoji uslov, njegov "false" skok je u skipThen (tvoj ConditionOk to radi)
	    boolean hasCond = forHasCond.pop();
	    if (hasCond) {
	        if (!skipThen.isEmpty()) {
	            Code.fixup(skipThen.pop());
	        }
	    }

	    // break -> izlaz iz petlje
	    List<Integer> breaks = forBreaks.pop();
	    for (int adr : breaks) {
	        Code.fixup(adr);
	    }

	 
	 // continue -> ide na UPDATE (ne na uslov)
	    int continueTarget = updateStart;

	    List<Integer> conts = forContinues.pop();
	    for (int adr : conts) {
	        int instrStart = adr - 1;                // opcode je ovde
	        int offset = continueTarget - instrStart; 

	        Code.buf[adr]     = (byte)(offset >> 8);
	        Code.buf[adr + 1] = (byte)(offset);
	    }




	}

	@Override
	public void visit(StatementBreak n) {
	    Code.putJump(0);

	    // Ako smo unutar switch-a – ovo je break za SWITCH
	    if (!switchBreaks.isEmpty()) {
	        switchBreaks.peek().add(Code.pc - 2);
	    }
	    // Inače je break za FOR
	    else if (!forBreaks.isEmpty()) {
	        forBreaks.peek().add(Code.pc - 2);
	    }
	}


	@Override
	public void visit(StatementContinue n) {
	    Code.putJump(0);
	    if (!forContinues.isEmpty()) {
	        // continue treba da skoci na UPDATE start
	        // ali updateStart znamo tek kasnije -> zato patch-ujemo na kraju
	        forContinues.peek().add(Code.pc - 2);
	    }
	}
	
	//SWITCH
	
	
	//adrese skokova kad case nije pogodjen
	private Stack<List<Integer>> switchFailJumps = new Stack<>();   // gde skacemo kad case NIJE pogođen -> sledeća PROVERA
	/*tu čuvaš adrese skokova koji služe za fall-through
	znači: kad se završi telo case-a i nema break, moraš da odeš u sledeći case bez provere, tačno na početak njegovog tela.
	pošto početak sledećeg tela još ne znaš (znaćeš tek kad dođe sledeći case), pamtiš jump ovde.*/
	private Stack<List<Integer>> switchFallJumps = new Stack<>();   // fall-through skokovi -> sledeće TELO (posle provere)
	/*tu čuvaš adrese skokova koje napravi break break treba da ide na kraj switch-a, a kraj znaš tek kad završiš switch → zato patchuješ na kraju.*/
	private Stack<List<Integer>> switchBreaks = new Stack<>();      // break skokovi -> kraj switch-a


	@Override
	public void visit(SwitchStart n) {
		//pocinje novi switch
	    switchFailJumps.push(new ArrayList<>());
	    switchFallJumps.push(new ArrayList<>());
	    switchBreaks.push(new ArrayList<>());
	}


	@Override
	public void visit(CaseLabel n) {

	    // 1) prvo: svi prethodni "fail" skokovi (neuspele provere) treba da dođu na POČETAK ove provere
	    List<Integer> fails = switchFailJumps.peek();
	    for (int adr : fails) {
	        Code.fixup(adr);
	    }
	    fails.clear();

	    // 2) sad generisemo proveru za ovaj case
	    int c = n.getN1();

	    Code.put(Code.dup);
	    Code.loadConst(c);
	    Code.putFalseJump(Code.eq, 0);

	    // ako nije jednak -> skok na sledecu PROVERU (patch  u sledećem CaseLabel)
	    fails.add(Code.pc - 2);

	    // 3) TEK SAD smo došli na početak TELA (posle provere),
	    // pa sve fall-through skokove iz prethodnog case-a patchujemo OVDE
	    List<Integer> falls = switchFallJumps.peek();
	    for (int adr : falls) {
	        Code.fixup(adr);
	    }
	    falls.clear();
	}


	@Override
	public void visit(SwitchCaseYes n) {
	    // Ako se case izvršavao i nema break na kraju, mora fall-through u sledeći case
	    // Zato ubacimo skok koji će se patchovati na početak sledećeg TELA (posle njegove provere)
	    Code.putJump(0);//ali ja nzm gde treba da fall thr jer sl caselabel jos nije obradjen
	    //mesto u bajtkodu gde treba upisati tu adresu
	    switchFallJumps.peek().add(Code.pc - 2);
	}

	
	@Override
	public void visit(StatementSwitch n) {

	    int end = Code.pc;

	    // 1) ako NIJEDAN case nije pogođen, poslednji fail jump ide na kraj
	    List<Integer> fails = switchFailJumps.pop();
	    for (int adr : fails) {
	        Code.fixup(adr);
	    }

	    // 2) fall-through iz poslednjeg case-a (ako nema break) ide na kraj
	    List<Integer> falls = switchFallJumps.pop();
	    for (int adr : falls) {
	        Code.fixup(adr);
	    }

	    // 3) break-ovi idu na kraj
	    List<Integer> brks = switchBreaks.pop();
	    for (int adr : brks) {
	        Code.fixup(adr);
	    }

	    // 4) skini expr sa steka
	    Code.put(Code.pop);
	}
	
	int adrElse;
	int adrEnd;
	private Stack<Integer> ternEnd = new Stack<>();

	
	//TERNARNI
	@Override
	public void visit(ExprOptionsTernary ExprOptionsTernary) {
		
		/*Code.loadConst(1);
		Code.putFalseJump(Code.eq, 0); //ako je uslov false, treba na expr2
		adrElse = Code.pc - 2*/;// offset jmp adr; pc nam je posle toga, adr ima 2bajta
		
		
	}
	
	
	
	@Override
	public void visit(TernaryExpr1 TernaryExpr1) {
		Code.putJump(0);
		ternEnd.push(Code.pc - 2);
		if(!skipThen.isEmpty())
		{
			Code.fixup(skipThen.pop());
		}
		//Code.fixup(adrElse);
	}
	@Override
	public void visit(TernaryExpr2 TernaryExpr2) {
		Code.fixup(ternEnd.pop());
	}
	
	
	
	


	



	
} 