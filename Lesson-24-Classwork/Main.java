class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
   
   //encryption
   System.out.println("Please enter text:");
   String text = Input.readString();
   String result = encryptionlevel2(text);
   System.out.println("Your Encryption Result:" +result);
  
  //decryption
  System.out.println("Please enter text to decrypt:");
  String encryptedtext = Input.readString();
  String decoded = decryptionlevel2(encryptedtext);
  System.out.println("Your Decryption Result: " + decoded);
    
  }
  
   String encryptionlevel2(String s){
    String bld = "";

   for(int x = 0 ; x <= s.length()-1 ; x+=2){
      
    if(x + 1 < s.length()){
      bld += s.charAt(x + 1);
      bld += s.charAt(x);
    }

    else{
     bld += s.charAt(x);
    }
  }

   return bld;
}  
   
String decryptionlevel2(String s){
  return encryptionlevel2(s);
}
   
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }
}

//(1)ls //(2)cd "" //(3)javac Main.java //(4)java Main