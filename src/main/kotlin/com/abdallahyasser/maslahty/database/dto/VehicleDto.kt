package com.abdallahyasser.com.abdallahyasser.dto

import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("vehicles")
data class VehicleDto(
    @Id
    val id: ObjectId= ObjectId.get(),
    val ownerId: ObjectId,
    val licensePlate: String,
    val chassisNumber: String,
    val engineNumber: String,
    val model: String,
    val manufacturingYear: Int,
    val color: String,
    val kilometers: Int,
    val condition: String,
    val licenseImageUrl: String?,
    val vehicleImageUrl: String?,
    val chassisImageUrl: String?,
    val engineImageUrl: String?,
    val createdAt: Long,
    val updatedAt: Long
)
