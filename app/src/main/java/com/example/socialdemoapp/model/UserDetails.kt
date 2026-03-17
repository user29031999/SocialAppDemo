package com.example.socialdemoapp.model

import com.example.socialdemoapp.data.remote.dto.user.Address
import com.example.socialdemoapp.data.remote.dto.user.Company

data class UserDetails(
    val address: String,
    val companyName: String,
    val companyBs: String,
    val companySlogan: String,
    val email: String,
    val name: String,
    val phone: String,
    val username: String,
    val website: String
)
