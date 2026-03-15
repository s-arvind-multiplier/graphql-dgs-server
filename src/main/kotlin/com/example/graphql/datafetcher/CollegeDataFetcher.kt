package com.example.graphql.datafetcher

import com.example.graphql.model.College
import com.example.graphql.service.DataService
import com.netflix.graphql.dgs.DgsComponent
import com.netflix.graphql.dgs.DgsQuery

@DgsComponent
class CollegeDataFetcher(
    private val dataService: DataService
) {

    @DgsQuery
    fun colleges(): List<College> {
        return dataService.getAllColleges()
    }

    @DgsQuery
    fun college(id: String): College? {
        return dataService.getCollegeById(id)
    }
}

