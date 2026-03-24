package com.adarsh.inkwell.Repository;

import com.adarsh.inkwell.entity.inkEntry;
//import org.springframework.data.mongodb.repository.MongoRepository;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  inkwellRepo extends MongoRepository<inkEntry, ObjectId> {

}
