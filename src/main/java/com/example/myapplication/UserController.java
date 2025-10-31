package com.example.myapplication;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final Map<Long, User> userStore = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public UserController(){
        long id1 = idCounter.incrementAndGet();
        userStore.put(id1, new User(id1,"alice","alice@gmail.com"));

        long id2 = idCounter.incrementAndGet();
        userStore.put(id2, new User(id2,"bob","bobe@gmail.com"));
    }

    //1.getAll()

    @GetMapping
    public List<User> getAll(){
        return new ArrayList<>(userStore.values());
    }

    //2. /id -> gives u the info of user with given id

    @RequestMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable long id){
        User user = userStore.get(id);
        if(user==null){return new ResponseEntity<>(HttpStatus.NOT_FOUND);}
        return new ResponseEntity<>(user, HttpStatus.OK);

    }

    //3. / -> create user will create a user and return the object

    @PostMapping("/{id}")
    public ResponseEntity<User> createUser(@RequestBody User inputUser){
        long id = idCounter.getAndIncrement();
        inputUser.setId(id);
        userStore.put(id, inputUser);
        return new ResponseEntity<>(inputUser, HttpStatus.OK);
    }
    //4. /id -> update the user information

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable long id, @RequestBody User inputUser){
        User existingUser = userStore.get(id);
        if(existingUser==null){return new ResponseEntity<>(HttpStatus.NOT_FOUND);}

        existingUser.setName(inputUser.getName());
        existingUser.setEmail(inputUser.getEmail());
        return new ResponseEntity<>(inputUser, HttpStatus.OK);
    }
    //5. /id -> delete a user

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable long id){
        User existingUser= userStore.get(id);
        if(existingUser==null){
            return;
        }
        userStore.remove(id);
        return;
    }

}
