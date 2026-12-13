package br.edu.vendas.controller;
import br.edu.vendas.service.ImagemService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.nio.file.*;
@WebServlet("/imagens/*")
public class ImagemServlet extends HttpServlet {
 @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws IOException{
  String caminho=req.getPathInfo();Path arquivo;
  try{arquivo=ImagemService.arquivo(caminho==null?null:caminho.substring(1));}catch(RuntimeException ex){resp.sendError(404);return;}
  if(!Files.isRegularFile(arquivo,LinkOption.NOFOLLOW_LINKS)){resp.sendError(404);return;}
  resp.setContentType("image/png");resp.setHeader("X-Content-Type-Options","nosniff");resp.setHeader("Cache-Control","private, max-age=3600");resp.setContentLengthLong(Files.size(arquivo));Files.copy(arquivo,resp.getOutputStream());
 }
}
