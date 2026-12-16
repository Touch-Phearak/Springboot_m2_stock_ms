package kh.edu.istad.restapi.dto;

public record UpdateCategoryName (
    Integer id,
    String name
){
    public static UpdateCategoryName of(Integer id, String name){
        return new UpdateCategoryName(id, name);
    }
}
