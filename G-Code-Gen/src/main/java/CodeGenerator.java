import java.util.ArrayList;
import java.util.List;

public class CodeGenerator {
    public String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public GutscheinCode generiereCode(){
        String code = "";
        int[] codeInt = new int[7];
        boolean state= true;
        boolean doppelt = false;
        for(int i=0; i<7;i++){
            while(state){
                int random = (int) (Math.random() * 26);
                for(int x: codeInt){
                    if (x == random) {
                        doppelt = true;
                        break;
                    }
                }
                if(!doppelt){
                    state = false;
                }else{
                    code += alphabet.charAt(random);
                    codeInt[i]=random;
                }
            }
        }
        return new GutscheinCode(code, false);
    }
    public List<GutscheinCode> generiereViele(int anzahl){
        List<GutscheinCode> gutscheinCodeListe = new ArrayList<>();
        return gutscheinCodeListe;
    }
    public void pruefeEindeutigkeit(){

    }
}
