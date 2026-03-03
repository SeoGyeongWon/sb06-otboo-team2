package codeit.sb06.otboo.comment.repository;

import codeit.sb06.otboo.comment.entity.Comment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping
public interface CommentRepository extends MongoRepository<Comment,String>{
}