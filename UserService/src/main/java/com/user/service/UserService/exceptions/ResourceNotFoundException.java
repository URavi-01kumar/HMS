package com.user.service.UserService.exceptions;

public class ResourceNotFoundException  extends RuntimeException{
    //iske ander ek constructer bana kkar and usme super ke ander ek message pass kar denge
    //taki jab bhi ham ResourceNotFoundException use karenge to super ke ander pass kiye hue message print ho jaye

    public ResourceNotFoundException(){
        super("Resource not found on server !!");
    }

    //when user want to pass own message us case me ham parametrise constructor  user karenge and super ke ander meassge pass kar denge

    public ResourceNotFoundException(String message){
        super(message);
    }
}
