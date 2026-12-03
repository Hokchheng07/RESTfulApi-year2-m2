package comspring.restfulapim2.exceptions;


import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestException<t> {

    private String message;

    private Integer statusCode;

    private LocalDateTime timestamp;

    private t detail;

}
