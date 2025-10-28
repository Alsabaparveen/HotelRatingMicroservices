package com.example.UserService.UserServiceImpl;
import com.example.UserService.Config.MyConfig;
import com.example.UserService.entities.Hotel;
import com.example.UserService.entities.Rating;
import com.example.UserService.entities.User;
import com.example.UserService.exception.ResourceNotFoundException;
import com.example.UserService.repositories.UserRepository;
import com.example.UserService.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
public class UserServiceImplementation implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;


    private static final Logger logger = LoggerFactory.getLogger(UserServiceImplementation.class);

    @Override
    public User create(User user) {
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        List<User> all = userRepository.findAll();
        return all;
    }
//get single user
    @Override
    public User getSingleUser(String userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User id is not available on server!" + userId));
        ResponseEntity<List<Rating>> ratingResponse = restTemplate.exchange(
                "http://RATING-SERVICE/ratings/user/" + userId,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Rating>>() {}
        );

        List<Rating> ratings = ratingResponse.getBody();
        if (ratings == null) ratings = new ArrayList<>();
        logger.info("Ratings fetched for user {}: {}", userId, ratings);



            List<Rating> ratingList = ratings.stream().map(rating -> {
                ResponseEntity<Hotel> hotelResponse = restTemplate.getForEntity(
                        "http://HOTEL-SERVICE/hotels/" + rating.getHotelId(), Hotel.class);
                Hotel hotel = hotelResponse.getBody();
                //Set rating to the hotel
                rating.setHotel(hotel);
            //return rating
            return rating;

        }).collect(Collectors.toList());
        user.setRatings(ratingList);
        return user;
    }

    @Override
    public void delete(User user) {
    userRepository.delete(user);
    }

    @Override
    public User update(String userId, User user) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setAbout(user.getAbout());

        return userRepository.save(existingUser);
    }

}
