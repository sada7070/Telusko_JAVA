package com.example.QuizzApp.service;

import com.example.QuizzApp.Dao.QuestionDao;
import com.example.QuizzApp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public List<Question> getAllQuestions() {
        return questionDao.findAll();
    }

    public List<Question> getCategoryQuestions(String category) {
        return questionDao.findByCategory(category);
    }

    public void addQuestion(Question question) {
        questionDao.save(question);
    }

    public void deleteQuestion(Integer id) {
        questionDao.deleteById(id);
    }

    public void updateQuestion(Integer id, Question question) {
        Question existingQuestion = questionDao.findById(id).orElse(null);

        if(existingQuestion != null) {
            question.setId(id);
            questionDao.save(question);
        }
    }
}
