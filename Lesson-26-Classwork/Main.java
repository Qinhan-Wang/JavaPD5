class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
    
    String file = Input.readFile("Original.txt");

    // Level 2 Encryption
    String encodedMsg = encryptLevel2(file);
    Input.writeFile("Encode.txt", encodedMsg);

    // Level 2 Decryption
    String encodedFile = Input.readFile("Encode.txt");
    String decodedMsg = decryptLevel2(encodedFile);
    Input.writeFile("Decode.txt", decodedMsg);

  }

  // Level 2 Encryption Function
  String encryptLevel2(String s){
    String bld = "";

    for(int x = 0; x <=  s.length() - 1; x += 2){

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

  
  // Level 2 Decryption Function
  String decryptLevel2(String s){
    return encryptLevel2(s);
  }

  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }


  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}