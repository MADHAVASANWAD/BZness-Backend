package com.bzness.service;

import com.bzness.Mapper.Converter;
import com.bzness.DTO.CategoryDTO;
import com.bzness.entity.Category;
import com.bzness.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriService {

    @Autowired
    private CategoryRepository categoryRepository;


    public List<CategoryDTO> allCategories(){
        List<Category> all = categoryRepository.findAll();
        return all.stream().map(Converter::CategoryToCategoryDTO).toList();
    }

    public CategoryDTO insertCategory(CategoryDTO dto){
        Category category = Converter.categoryDtoToCategory(dto);
        return Converter.CategoryToCategoryDTO(categoryRepository.save(category));
    }

    public String deleteCategory(long id){
        categoryRepository.deleteById(id);
        return "Category Deleted";
    }


}
