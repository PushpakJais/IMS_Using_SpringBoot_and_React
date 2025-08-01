package com.ritikjais.InventoryMgtSystem.services;

import com.ritikjais.InventoryMgtSystem.dtos.LoginRequest;
import com.ritikjais.InventoryMgtSystem.dtos.RegisterRequest;
import com.ritikjais.InventoryMgtSystem.dtos.Response;
import com.ritikjais.InventoryMgtSystem.dtos.UserDTO;
import com.ritikjais.InventoryMgtSystem.models.User;

public interface UserService {
    Response registerUser(RegisterRequest registerRequest);

    Response loginUser(LoginRequest loginRequest);

    Response getAllUsers();

    User getCurrentLoggedInUser();

    Response getUserById(Long id);

    Response updateUser(Long id, UserDTO userDTO);

    Response deleteUser(Long id);

    Response getUserTransactions(Long id);
}
