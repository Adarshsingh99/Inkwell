package com.adarsh.inkwell.entity;

import lombok.Data;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Document( collection = "users")
@Data
public class user {
    @Id
    private ObjectId id;
    @Indexed(unique = true) // username unique rahega..
    @NonNull
    private String username;
    @NonNull
    private String password;
    @DBRef
    private ArrayList<inkEntry> entries = new ArrayList<>();

}
