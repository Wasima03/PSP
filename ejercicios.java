package psp.procesos;

import java.io.File;
import java.io.IOException;

public class EjcProceso {

    public void ejecutarPB (String comando){
        ProcessBuilder pb;
        Process process;

        try{
            // pb=new ProcessBuilder(comando);
            pb = new ProcessBuilder("bash","-c","ps");  //en windows: "cmd","/c","ipconfig"

            File log = new File("salida.log"); //crear fichero
            pb.redirectOutput(log);  //redirigir salida a un fichero
            pb.redirectError(log); //redirigir error a un ficehro

            process=pb.start();
            int retorno=process.waitFor();

            System.out.println("La ejecución de " + pb.command()+ " devuelve " + retorno); //si devuelve 0 se ha ejecutado correctamente
            System.out.println("La variables de entorno del proceso son: " + pb.environment());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void ejecutarRun (String[] comando){
        Runtime runtime;
        Process process;
        try{
            runtime=Runtime.getRuntime();
            process=runtime.exec(comando);

            synchronized (process) {
                process.wait(2000); //que el proceso espere 2 milisegundos
            } //sincronización del proceso

            //Matar un proceso
            process.destroy();

        }
        catch (IOException e){
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    public static void main (String[] args){
        String comando= "gnome-terminal";
        EjcProceso ep = new EjcProceso();
        ep.ejecutarPB(comando); //ejecutar el proceso

        //ep.ejecutarRun(args);  //destruir el proceso

    }
}