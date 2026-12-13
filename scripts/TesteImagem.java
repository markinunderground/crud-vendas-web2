import br.edu.vendas.service.ImagemService;
import br.edu.vendas.service.RegraException;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;

public class TesteImagem {
 private static void verificar(boolean ok, String msg){if(!ok)throw new AssertionError(msg);}
 public static void main(String[] args)throws Exception{
  BufferedImage img=new BufferedImage(16,12,BufferedImage.TYPE_INT_RGB);
  for(String ext:new String[]{"png","jpg"}){
   ByteArrayOutputStream out=new ByteArrayOutputStream();ImageIO.write(img,ext,out);
   byte[] png=ImagemService.validar(new ByteArrayInputStream(out.toByteArray()),"teste."+ext);
   BufferedImage result=ImageIO.read(new ByteArrayInputStream(png));verificar(result!=null&&result.getWidth()==16&&result.getHeight()==12,"Falha na conversão "+ext);
  }
  try{ImagemService.validar(new ByteArrayInputStream("texto".getBytes()),"falso.png");throw new AssertionError("Aceitou conteúdo inválido");}catch(RegraException esperado){}
  try{ImagemService.validar(new ByteArrayInputStream(new byte[ImagemService.LIMITE+1]),"grande.png");throw new AssertionError("Aceitou tamanho inválido");}catch(RegraException esperado){}
  try{ImagemService.arquivo("../fora.png");throw new AssertionError("Aceitou caminho inválido");}catch(RegraException esperado){}
  String nome=ImagemService.gravar(new byte[]{1,2,3});verificar(java.nio.file.Files.isRegularFile(ImagemService.arquivo(nome)),"Falha ao gravar");ImagemService.apagar(nome);verificar(!java.nio.file.Files.exists(ImagemService.arquivo(nome)),"Falha ao excluir");
  System.out.println("OK: JPEG, PNG, conteúdo inválido, limite, caminho, gravação e exclusão.");
 }
}
