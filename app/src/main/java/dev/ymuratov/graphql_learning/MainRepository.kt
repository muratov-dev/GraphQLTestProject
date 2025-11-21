package dev.ymuratov.graphql_learning

import com.apollographql.apollo.ApolloClient
import javax.inject.Inject

class MainRepository @Inject constructor(private val apolloClient: ApolloClient) {

    suspend fun getCountries(): List<GetCountriesQuery.Country>? {
        return apolloClient.query(GetCountriesQuery()).execute().data?.countries
    }
}