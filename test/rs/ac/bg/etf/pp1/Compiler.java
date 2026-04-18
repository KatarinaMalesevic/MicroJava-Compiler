package rs.ac.bg.etf.pp1;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

import org.apache.log4j.Logger;
import org.apache.log4j.xml.DOMConfigurator;

import java_cup.runtime.Symbol;
import rs.ac.bg.etf.pp1.ast.Program;
import rs.ac.bg.etf.pp1.util.Log4JUtils;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;


public class Compiler {
	static {
		DOMConfigurator.configure(Log4JUtils.instance().findLoggerConfigFile());
		Log4JUtils.instance().prepareLogFile(Logger.getRootLogger());
	}
	
	public static void main(String[] args) throws Exception {
		
		Logger log = Logger.getLogger(Compiler.class);
		
		Reader br = null;
		try {
			File sourceCode = new File("test/program.mj");
			log.info("Compiling source file: " + sourceCode.getAbsolutePath());
			
			br = new BufferedReader(new FileReader(sourceCode));
			Yylex lexer = new Yylex(br);
			
			MJParser p = new MJParser(lexer);
	        Symbol s = p.parse();  //pocetak parsiranja i formiranja stabla
	        
	        
	        Program prog = (Program)(s.value); //jer je program nas koren
			// ispis sintaksnog stabla
			log.info(prog.toString(""));
			log.info("===================================");
			//inicijalizacija tabele simbola
			Tab.init();
			Struct boolType = new Struct(Struct.Bool);
			Obj boolObj = Tab.insert(Obj.Type, "bool", boolType);
			//boolObj.setAdr(-1);
			//boolObj.setLevel(-1);
			//semanticka analiza
			
			SemAnalyzer sa = new SemAnalyzer();
			prog.traverseBottomUp(sa);
			
			
			
			
			//ispis tabele simbola
			log.info("===================================");
			Tab.dump();
//			Struct boolType = new Struct(Struct.Bool);
//			Obj boolObj = Tab.insert(Obj.Type, "bool", boolType);
//			boolObj.setAdr(-1);
//			boolObj.setLevel(-1);
			
			
			
			

		if(p.greska || sa.isError()) {
			
				log.info("Parsiranje NIJE uspesno zavrseno");
			}else {
				/*File objFile = new File("test/program.obj");
				if(objFile.exists()) {
					objFile.delete();
				}*/
				//generisanje koda
				//u objektni fajl upisujemo bajt kod
				File objFile = new File("test/program.obj");
				if(objFile.exists()) {
					objFile.delete();
				}
				
				CodeGenerator codegenerator = new CodeGenerator();
				prog.traverseBottomUp(codegenerator);
				Code.dataSize = sa.nVars;
				Code.mainPc = codegenerator.getMainPC();
				
				Code.write(new FileOutputStream(objFile));
				
				
				
				
				log.info("Parsiranje je uspesno zavrseno");
			
			}
		} 
		finally {
			if (br != null) try { br.close(); } catch (IOException e1) { log.error(e1.getMessage(), e1); }
		}
	}
}