package com.example.exercise15service.Service;

import com.example.exercise15service.Model.NewsArticle;
import org.springframework.stereotype.Service;
import java.util.ArrayList;


@Service
public class NewsArticleService {

    ArrayList<NewsArticle> news = new ArrayList<>();

    public ArrayList<NewsArticle> getAll(){
        return news;
    }

    public void addNew(NewsArticle newArticle){
        news.add(newArticle);
    }


    public boolean update(String id , NewsArticle newsArticle){
        for (int i = 0 ; i<news.size();i++){
            if (news.get(i).getId().equals(id)){
                news.set(i,newsArticle);
                return true;
            }
        }
        return false;
    }


    public boolean delete(String id){
        for (NewsArticle newsArticle : news){
            if (newsArticle.getId().equals(id)){
                news.remove(id);
                return true;
            }
        }
        return false;
    }


    public boolean publish(String id){
        for (NewsArticle newsArticle:news){
            if (newsArticle.getId().equals(id)){
                if (!newsArticle.isPublished()){
                    newsArticle.setPublished(true);
                    return true;
                }
            }
        }
        return false;
    }

    public ArrayList<NewsArticle> getAllPublish(){
        ArrayList<NewsArticle> published = new ArrayList<>();

        for (NewsArticle newsArticle:news){
            if (newsArticle.isPublished()){
                published.add(newsArticle);
            }
        }
        return published;
    }




    public ArrayList<NewsArticle> getByCategory(String category){
        ArrayList<NewsArticle> byCategory = new ArrayList<>();
        if (category.equalsIgnoreCase("politics") || category.equalsIgnoreCase("sports")||category.equalsIgnoreCase("technology")) {
            for (NewsArticle newsArticle : news) {
                if (newsArticle.getCategory().equalsIgnoreCase(category)) {
                    byCategory.add(newsArticle);
                }
            }
            return byCategory;
        }
        return null;
    }
}
