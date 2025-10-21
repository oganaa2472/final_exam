package com.example.survey.feature.productdetail.data


import com.example.survey.core.database.dao.ItemDao
import com.example.survey.core.database.entity.Item
import com.example.survey.feature.productdetail.domain.ItemRepository

import kotlinx.coroutines.flow.Flow

class ItemRepositoryImpl (
    private val itemDao: ItemDao
): ItemRepository {
    override suspend fun insertItem(item: Item): Result<Unit>  {
        return runCatching {
            itemDao.insertItem(item)
        }
    }

    override suspend fun updateItem(item: Item) = itemDao.updateItem(item)

    override suspend fun deleteItem(item: Item) = itemDao.deleteItem(item)

    override fun getAllItems(): Flow<List<Item>> = itemDao.getAllItems()

    override fun getItem(id: Int): Flow<Item> = itemDao.getItem(id)

}