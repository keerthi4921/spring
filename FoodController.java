
package com.example;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.Food;

import java.util.ArrayList;
import java.util.List;

@RestController
public class FoodController {

    private List<Food> foods = new ArrayList<>();

    public FoodController() {
        foods.add(new Food(101, "Pizza", "Fast Food", 250));
        foods.add(new Food(102, "Burger", "Fast Food", 150));
        foods.add(new Food(103, "Biryani", "Indian Food", 200));
    }

    @GetMapping("/foods")
    public List<Food> getAllFoods() {
        return foods;
    }

    @GetMapping("/foods/{id}")
    public Object getFoodById(@PathVariable int id) {

        for (Food food : foods) {
            if (food.getFoodId() == id) {
                return food;
            }
        }

        return "Food not found";
    }

    @GetMapping("/foods/category")
    public List<Food> getFoodsByCategory(
            @RequestParam String category) {

        List<Food> result = new ArrayList<>();

        for (Food food : foods) {
            if (food.getCategory().equalsIgnoreCase(category)) {
                result.add(food);
            }
        }

        return result;
    }

    @PostMapping("/foods")
    public String addFood(@RequestBody Food food) {

        foods.add(food);

        return "Food added successfully: " + food.getFoodName();
    }

    @PutMapping("/foods/{id}")
    public String updateFood(
            @PathVariable int id,
            @RequestBody Food updatedFood) {

        for (Food food : foods) {
            if (food.getFoodId() == id) {

                food.setFoodName(updatedFood.getFoodName());
                food.setCategory(updatedFood.getCategory());
                food.setPrice(updatedFood.getPrice());

                return "Food updated successfully";
            }
        }

        return "Food not found";
    }

    @DeleteMapping("/foods/{id}")
    public String deleteFood(@PathVariable int id) {

        for (Food food : foods) {
            if (food.getFoodId() == id) {
                foods.remove(food);
                return "Food deleted successfully";
            }
        }

        return "Food not found";
    }
}
