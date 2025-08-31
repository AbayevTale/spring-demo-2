package az.edu.turing.springdemo2.exception.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ErrorCode {


    public static final String DATA_NOT_FOUND = "data_not_found";
    public static final String USER_NOT_FOUND = "user_not_found";
}
