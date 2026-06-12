package model;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class Message {
    private String senderUserId;
    private String content;
    private String conversationId;
    private LocalDateTime sentAt;
}
