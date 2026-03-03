package codeit.sb06.otboo.comment.entity;

import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 *  피드별로 샤드키를 나눠서 댓글을 관리하면 몽고의 수평확장 하기에 적합?
 *   여기서 인기 피드 하나에 댓글이 몰린다면?
 *   feedId 와 created_at을 묶어 샤드 키를 설정
 *   생성 날짜 범위에 따라 샤드 분리 하면
 * **/

@Document(collection = "comment")
@CompoundIndex(
    name = "feed_created_idx",
    def = "{'feedId':1, 'createdAt': -1, 'id':-1}"
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Comment {

  @Id
  private String id;

  private String content;

  @CreatedDate
  private LocalDateTime createdAt;

  @Indexed
  private String userId;

  private String feedId;

  @Builder
  public Comment(
      String content,
      String userId,
      String feedId
  ) {
    this.content = content;
    this.userId = userId;
    this.feedId = feedId;
  }
}