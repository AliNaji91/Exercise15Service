package com.example.exercise15service.Controller;

import com.example.exercise15service.API.AbiResponse;
import com.example.exercise15service.Model.NewsArticle;
import com.example.exercise15service.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/newarticale")
public class NewsArticleController {

    private final NewsArticleService newsArticleService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAll(){
        ArrayList<NewsArticle> news = newsArticleService.getAll();
        return ResponseEntity.status(200).body(news);
    }


    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid NewsArticle newsArticle , Errors errors){
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        newsArticleService.addNew(newsArticle);
        return ResponseEntity.status(200).body(new AbiResponse("News added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable String id , @RequestBody @Valid NewsArticle newsArticle , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isupdated = newsArticleService.update(id, newsArticle);
        if (isupdated) {
            newsArticleService.update(id, newsArticle);
            return ResponseEntity.status(200).body(new AbiResponse("News updated"));
        }
        return ResponseEntity.status(400).body(new AbiResponse("News not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable String id){
        boolean isDeleted = newsArticleService.delete(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new AbiResponse("News is deleted"));
        }
        return ResponseEntity.status(400).body(new AbiResponse("News not found"));
    }



    @PutMapping("/publish/{id}")
    public ResponseEntity<?> published(@PathVariable String id){
        boolean ispublish = newsArticleService.publish(id);
        if (ispublish){
            return ResponseEntity.status(200).body(new AbiResponse("Done"));
        }
        return ResponseEntity.status(400).body(new AbiResponse("The is publish before"));
    }


    @GetMapping("/get/published")
    public ResponseEntity<?> getAllPublished(){
        ArrayList<NewsArticle> published = newsArticleService.getAllPublish();
        if (published.isEmpty()) {
            return ResponseEntity.status(400).body(new AbiResponse("No News published"));
        }
        return ResponseEntity.status(200).body(published);
    }



    @GetMapping("/get/{category}")
    public ResponseEntity<?> byCategory(@PathVariable String category){
        ArrayList<NewsArticle> byCategory = newsArticleService.getByCategory(category);
        if (byCategory==null){
            return ResponseEntity.status(400).body(new AbiResponse("category must be politics,sports or technology only"));
        }
        return ResponseEntity.status(200).body(byCategory);
    }

}
