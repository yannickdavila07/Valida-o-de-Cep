import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public void main(String[] args) throws IOException, InterruptedException {
        Scanner leitura = new Scanner(System.in);
        String busca = "";
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        List<Endereco> lista = new ArrayList<>();

        while (!busca.equalsIgnoreCase("sair")){
            System.out.println("Digite o seu cep (digite sair para sair): ");
            busca = leitura.nextLine();

            if(busca.equalsIgnoreCase("sair")){
                break;
            }
            try {
                Endereco meuEndereco = new Endereco();
                meuEndereco = meuEndereco.buscarEndereco(busca);
                System.out.println(meuEndereco);
                lista.add(meuEndereco);

            }catch (Exception e){
                System.out.println(e.getMessage());
            }

        }

        FileWriter escrita = new FileWriter("Endereços.json");
        escrita.write(gson.toJson(lista));
        escrita.close();



    }
}