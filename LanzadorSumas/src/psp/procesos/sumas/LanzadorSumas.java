package psp.procesos.sumas;

import java.io.*;

public class LanzadorSumas {

    private static String FILENAME="logsumagobal.txt";

    private void lanzarSumas(Integer n1,Integer n2,Integer proceso){

        ProcessBuilder pb;
        Process process;

        String classname="psp.procesos.sumas.Sumador";
        String classpath="/home/alumno/PROCESOS Y SERVICIOS/LanzadorSumas/out/production/LanzadorSumas";
        //String currentPath= System.getProperty("user.dir");
        //String classpath = currentPath + "/out/production/LanzadorSumas/";


        try{

            pb= new ProcessBuilder("java","-cp",classpath,classname,n1.toString(),n2.toString(),proceso.toString(),FILENAME);
            pb.inheritIO();
            process= pb.start();

            process.waitFor();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public static void main(String[] args) {

        try {
            File file = new File(FILENAME);

        }catch (Exception e){
            e.printStackTrace();
        }


        LanzadorSumas ls = new LanzadorSumas();
        ls.lanzarSumas(2,3,1);

        ls.lanzarSumas(23,31,2);
        ls.lanzarSumas(2,3,3);
        ls.lanzarSumas(233,45,4);
        ls.lanzarSumas(24,324,5);

        try{
            BufferedReader br = new BufferedReader(new FileReader(FILENAME));
            String output,linea;
            output="";

            while((linea=br.readLine())!= null){
                output += linea;

            }
            System.out.println(output);
            br.close();

        }catch (Exception f){
            throw new RuntimeException();
        }




    }
}
