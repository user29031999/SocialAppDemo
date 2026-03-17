package com.example.socialdemoapp.data

import com.example.socialdemoapp.data.remote.RetrofitClient
import com.example.socialdemoapp.data.remote.dto.user.UserDto
import com.example.socialdemoapp.model.UserDetails
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class UserRepository {
    suspend fun getUserById(userId: String): UserDetails = coroutineScope {
        val userDeferred = async { RetrofitClient.api.getUserById(userId) }
        val user = userDeferred.await()
        return@coroutineScope UserDetails(
            address = "${user.address.street} ${user.address.suite} ${user.address.zipcode} ${user.address.city}",
            companyName = user.company.name,
            companyBs = user.company.bs,
            companySlogan = user.company.catchPhrase,
            email = user.email,
            name = user.name,
            phone = user.phone,
            username = user.username,
            website = user.website,
        )
    }
}