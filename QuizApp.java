import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

class QuizApp extends Frame implements ActionListener, ItemListener {

 Label qLbl, oLbl;
 TextArea qArea, oArea;
 CheckboxGroup grp;
 Checkbox a,b,c,d;
 Button play,stop,exit;
 TestBank bank;
 int i=-1,score=0,attempt=0;
 boolean ans=true,show=false,stp=false;

 QuizApp(){
  super("Quiz App");
  setLayout(null);

  Label t=new Label("Simple Quiz",Label.CENTER);
  t.setBounds(120,50,250,20);
  add(t);

  qLbl=new Label("Question:");
  qLbl.setBounds(60,90,100,20);
  add(qLbl);

  qArea=new TextArea();
  qArea.setBounds(60,110,380,60);
  qArea.setEditable(false);
  add(qArea);

  Label optLbl=new Label("Options:");
  optLbl.setBounds(60,180,100,20);
  add(optLbl);

  grp=new CheckboxGroup();
  a=new Checkbox("",grp,false);
  b=new Checkbox("",grp,false);
  c=new Checkbox("",grp,false);
  d=new Checkbox("",grp,false);

  a.setBounds(100,205,250,20);
  b.setBounds(100,230,250,20);
  c.setBounds(100,255,250,20);
  d.setBounds(100,280,250,20);

  add(a); add(b); add(c); add(d);

  play=new Button("Play");
  stop=new Button("Stop");
  exit=new Button("Exit");

  play.setBounds(100,315,80,25);
  stop.setBounds(200,315,80,25);
  exit.setBounds(300,315,80,25);

  add(play); add(stop); add(exit);

  oLbl=new Label("Outcome:");
  oLbl.setBounds(60,350,100,20);
  add(oLbl);

  oArea=new TextArea();
  oArea.setBounds(60,370,380,80);
  oArea.setEditable(false);
  add(oArea);

  play.addActionListener(this);
  stop.addActionListener(this);
  exit.addActionListener(this);

  a.addItemListener(this);
  b.addItemListener(this);
  c.addItemListener(this);
  d.addItemListener(this);

  bank=new TestBank("TestBank.txt");

  setSize(520,500);
  setVisible(true);
 }

 public void actionPerformed(ActionEvent e){
  Object s=e.getSource();

  if(s==play){
   if(stp) return;
   if(!ans){
    oArea.setText("Answer current question first!");
    return;
   }
   if(i+1>=bank.total){
    showFinal();
    return;
   }
   nextQ();
  }
  else if(s==stop){
   showStop();
  }
  else if(s==exit){
   System.exit(0);
  }
 }

 public void itemStateChanged(ItemEvent e){
  if(e.getStateChange()!=ItemEvent.SELECTED) return;
  if(!show){
   grp.setSelectedCheckbox(null);
   oArea.setText("Click Play first");
   return;
  }

  ans=true;
  attempt++;

  char sel=getSel();
  char cor=bank.correct[i].charAt(0);
  if(sel==cor){
   score++;
  }

  if(i==bank.total-1){
   showFinal();
  }else{
   showNow();
  }
 }

 void nextQ(){
  i++;
  show=true;
  ans=false;

  qArea.setText(bank.q[i]);
  String opt[]=bank.opt[i];
  a.setLabel("(a) "+opt[0]);
  b.setLabel("(b) "+opt[1]);
  c.setLabel("(c) "+opt[2]);
  d.setLabel("(d) "+opt[3]);
  grp.setSelectedCheckbox(null);
  oArea.setText("");
 }

 void showNow(){
  double per;
  if(attempt==0){
   per=0;
  }else{
   per=(score*100.0)/attempt;
  }
  oArea.setText("Score: "+score+"/"+attempt+"\nPercent: "+per+"%");
 }

 void showFinal(){
  double per;
  if(attempt==0){
   per=0;
  }else{
   per=(score*100.0)/attempt;
  }
  oArea.setText("Quiz Completed!\nScore: "+score+"/"+attempt+"\nPercent: "+per+"%");
  qArea.setText("All questions done!");
  offAll();
 }

 void showStop(){
  stp=true;
  double per;
  if(attempt==0){
   per=0;
  }else{
   per=(score*100.0)/attempt;
  }
  oArea.setText("Quiz stopped!\nScore: "+score+"/"+attempt+"\nPercent: "+per+"%");
  offAll();
 }

 void offAll(){
  play.setEnabled(false);
  stop.setEnabled(false);
  a.setEnabled(false);
  b.setEnabled(false);
  c.setEnabled(false);
  d.setEnabled(false);
 }

 char getSel(){
  Checkbox s=grp.getSelectedCheckbox();
  if(s==a) return 'a';
  else if(s==b) return 'b';
  else if(s==c) return 'c';
  else if(s==d) return 'd';
  else return 'x';
 }

 public static void main(String args[]){
  new QuizApp();
 }
}

class TestBank{
 String q[];
 String opt[][];
 String correct[];
 int total;

 TestBank(String fname){
  ArrayList<String> qs=new ArrayList<String>();
  ArrayList<String[]> os=new ArrayList<String[]>();
  ArrayList<String> cs=new ArrayList<String>();
  try{
   BufferedReader br=new BufferedReader(new FileReader(fname));
   String line;
   while((line=br.readLine())!=null){
    String p[]=line.split(",");
    if(p.length==6){
     qs.add(p[0]);
     os.add(new String[]{p[1],p[2],p[3],p[4]});
     cs.add(p[5].replace("(","").replace(")","").trim());
    }
   }
   br.close();
  }catch(Exception e){
   System.out.println("file error");
  }

  total=qs.size();
  q=new String[total];
  opt=new String[total][4];
  correct=new String[total];
  for(int i=0;i<total;i++){
   q[i]=qs.get(i);
   opt[i]=os.get(i);
   correct[i]=cs.get(i);
  }
 }
}