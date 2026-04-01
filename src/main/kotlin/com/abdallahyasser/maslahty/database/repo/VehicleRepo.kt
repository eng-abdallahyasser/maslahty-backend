package com.abdallahyasser.maslahty.database.repo

import com.abdallahyasser.com.abdallahyasser.dto.VehicleDto
import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository


interface VehicleRepo: MongoRepository<VehicleDto, ObjectId> {

    fun findByOwnerId(ownerId :ObjectId): List<VehicleDto>
}