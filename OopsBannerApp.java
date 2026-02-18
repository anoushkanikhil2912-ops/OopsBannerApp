public class OopsBannerApp {
    public static void main(String[] args) {
        String[] lines = new String[5]; 
       lines[0]= String.join(" ", " OOOO ", " OOOO ", "PPPP  ", " SSSS ");
       lines[1]= String.join(" ", "O    O", "O    O", "P   P ", "S     ");
       lines[2]= String.join(" ", "O    O", "O    O", "PPPP  ", " SSSS ");
       lines[3]= String.join(" ", "O    O", "O    O", "P     ", "    S ");
       lines[4]= String.join(" ", " OOOO ", " OOOO ", "P     ", "SSSS  ");
        for(String line: lines){
            System.out.println(line);
        }
    }
}