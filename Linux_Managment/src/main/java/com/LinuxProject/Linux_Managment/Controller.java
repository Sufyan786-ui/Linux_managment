package com.LinuxProject.Linux_Managment;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@CrossOrigin("*")
public class Controller {
    @Autowired
    private Service_s service;

    @GetMapping("/command/{type}")
    public ResponseEntity<String> getusername(@PathVariable String type){
    String ans=service.getInfo(type);
    return ResponseEntity.ok(ans);
 }
  @PostMapping("/folder")
public ResponseEntity<String> createFolder(
        @RequestParam String path,
        @RequestParam String foldername) {

    try {

        service.create(path, foldername);

        return ResponseEntity.ok("Folder created successfully");

    } catch (Exception e) {

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
@PostMapping("/file")
public ResponseEntity<String> createFile(
        @RequestParam String path,
        @RequestParam String foldername) {

    try {

        service.createfile(path, foldername);

        return ResponseEntity.ok("Folder created successfully");

    } catch (Exception e) {

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
     @DeleteMapping("/delete")
public ResponseEntity<String> delete(
        @RequestParam String path,
        @RequestParam String name) {

    try {

        service.delete(path, name);

        return ResponseEntity.ok("Deleted successfully");

    } catch (Exception e) {

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
@PutMapping("/rename")
public ResponseEntity<String> rename(
        @RequestParam String path,
        @RequestParam String oldname,
        @RequestParam String newname) {

    try {

        service.rename(path, oldname, newname);

        return ResponseEntity.ok("Renamed successfully");

    } catch (Exception e) {

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
@PostMapping("/copy")
public ResponseEntity<String> copy(
        @RequestParam String path,
        @RequestParam String source,
        @RequestParam String destination) {

    try {

        service.copy(path, source, destination);

        return ResponseEntity.ok("Copied successfully");

    } catch (Exception e) {

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
@PutMapping("/move")
public ResponseEntity<String> move(
        @RequestParam String path,
        @RequestParam String source,
        @RequestParam String destination) {

    try {

        service.move(path, source, destination);

        return ResponseEntity.ok("Moved successfully");

    } catch (Exception e) {

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
@GetMapping("/read")
public ResponseEntity<String> read(
        @RequestParam String path,
        @RequestParam String filename) {

    try {

        return ResponseEntity.ok(service.read(path, filename));

    } catch (Exception e) {

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
@PostMapping("/write")
public ResponseEntity<String> write(
        @RequestParam String path,
        @RequestParam String filename,
        @RequestParam String content) {

    try {

        service.write(path, filename, content);

        return ResponseEntity.ok("Content written successfully");

    } catch (Exception e) {

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
@GetMapping("/list")
public ResponseEntity<List<String>> list(
        @RequestParam String path) {

    try {

        return ResponseEntity.ok(service.list(path));

    } catch (Exception e) {

        return ResponseEntity.badRequest().build();

    }
}                                        
 public void print(){
    System.out.print("Hello world merge confilct");
}
  
}
