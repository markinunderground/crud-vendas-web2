package br.edu.vendas.service;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import javax.imageio.*;
import javax.imageio.stream.ImageInputStream;
public final class ImagemService {
 public static final int LIMITE=3*1024*1024;
 private ImagemService(){}
 public static Path diretorio(){String valor=System.getenv("UPLOAD_DIR");return (valor==null||valor.isBlank()?Path.of(System.getProperty("user.home"),"crud-vendas-imagens"):Path.of(valor)).toAbsolutePath().normalize();}
 public static byte[] validar(InputStream entrada,String nome) throws IOException {
  if(nome==null||!nome.toLowerCase(Locale.ROOT).matches(".*\\.(jpg|jpeg|png|webp)$"))throw new RegraException("Use JPG, PNG ou WEBP.");
  byte[] dados=entrada.readNBytes(LIMITE+1);if(dados.length==0||dados.length>LIMITE)throw new RegraException("A imagem deve ter até 3 MB.");
  try(ImageInputStream in=ImageIO.createImageInputStream(new ByteArrayInputStream(dados))){
   if(in==null)throw new RegraException("Imagem inválida.");Iterator<ImageReader> leitores=ImageIO.getImageReaders(in);if(!leitores.hasNext())throw new RegraException("Imagem inválida ou formato não suportado.");
   ImageReader leitor=leitores.next();try{String formato=leitor.getFormatName().toLowerCase(Locale.ROOT);if(!Set.of("jpeg","jpg","png","webp").contains(formato))throw new RegraException("Formato de imagem inválido.");
    leitor.setInput(in,true,true);int largura=leitor.getWidth(0),altura=leitor.getHeight(0);if(largura<=0||altura<=0||largura>4096||altura>4096||(long)largura*altura>8_000_000L)throw new RegraException("Imagem muito grande: limite de 4096 px por lado e 8 megapixels.");
    BufferedImage imagem=leitor.read(0);if(imagem==null)throw new RegraException("Imagem inválida.");
    // Regrava os pixels em PNG, descartando metadados e conteúdo anexado.
    ByteArrayOutputStream out=new ByteArrayOutputStream();if(!ImageIO.write(imagem,"png",out))throw new IOException("Codificador PNG indisponível");return out.toByteArray();
   }finally{leitor.dispose();}
  }
 }
 public static Path arquivo(String nome){if(nome==null||!nome.matches("[0-9a-f-]{36}\\.png"))throw new RegraException("Imagem inválida.");return diretorio().resolve(nome);}
 public static String gravar(byte[] png){String nome=UUID.randomUUID()+".png";try{Files.createDirectories(diretorio());Files.write(arquivo(nome),png,StandardOpenOption.CREATE_NEW);return nome;}catch(IOException ex){apagar(nome);throw new RegraException("Não foi possível gravar a imagem. Confira a pasta de uploads.");}}
 public static void apagar(String nome){if(nome==null)return;try{Files.deleteIfExists(arquivo(nome));}catch(IOException|RuntimeException ex){System.getLogger(ImagemService.class.getName()).log(System.Logger.Level.WARNING,"Não foi possível limpar a imagem",ex);}}
}
