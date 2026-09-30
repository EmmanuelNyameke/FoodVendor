package com.app.foodvendor.data.local.database

// Imports Room's DAO annotation
import androidx.room.Dao

// Imports Room's insert annotation
import androidx.room.Insert

// Imports Room's query annotation
import androidx.room.Query
import androidx.room.Update

// Imports our order entity
import com.app.foodvendor.data.local.entity.OrderEntity
import com.app.foodvendor.data.local.entity.OrderItemEntity

// Imports Kotlin flow
import kotlinx.coroutines.flow.Flow

// Marks this interface as a Room DAO
@Dao
interface OrderDao {
    // Observes all orders belonging to one vendor
    @Query("""SELECT * FROM orders WHERE vendorId = :vendorId ORDER BY createdAt DESC""")
    fun observeOrders(vendorId: Long): Flow<List<OrderEntity>>

    // Observes orders belonging to one vendor and one status
    @Query("""SELECT * FROM orders WHERE vendorId = :vendorId AND status = :status""")
    fun observeOrdersByStatus(vendorId: Long, status: String): Flow<List<OrderEntity>>

    // Finds one order using its ID
    @Query("""SELECT * FROM orders WHERE id = :orderId AND vendorId = :vendorId LIMIT 1""")
    suspend fun getOrder(orderId: Long, vendorId: Long): OrderEntity?

    // Gets all items belonging to an order
    @Query("""SELECT * FROM order_items WHERE orderId = :orderId ORDER BY id ASC""")
    suspend fun getOrderItems(orderId: Long): List<OrderItemEntity>

    // Inserts an order
    @Insert
    suspend fun insertOrder(order: OrderEntity): Long

    // Inserts multiple items belonging to an order
    @Insert
    suspend fun insertOrderItems(items: List<OrderItemEntity>)

    // Updates an order
    @Update
    suspend fun updateOrder(order: OrderEntity)

    // Changes the status of an order
    @Query("""UPDATE orders SET status = :status WHERE id = :orderId AND vendorId = :vendorId""")
    suspend fun updateOrderStatus(orderId: Long, vendorId: Long, status: String)

    // Deletes an order
    @Query("""DELETE FROM orders WHERE id = :orderId AND vendorId = :vendorId""")
    suspend fun deleteOrder(orderId: Long, vendorId: Long)

    // observes the number of orders created today
    @Query("""SELECT COUNT(*) FROM orders WHERE vendorId = :vendorId AND createdAt >= :startOfDay""")
    fun observeTodayOrderCount(vendorId: Long, startOfDay: Long): Flow<Int>

    // Observes the number of pending orders created today
    @Query("""SELECT COUNT(*) FROM orders WHERE vendorId = :vendorId AND status = 'PENDING' AND createdAt >= :startOfDay""")
    fun observePendingOrderCount(vendorId: Long, startOfDay: Long): Flow<Int>

    // Observes the number of completed orders created today
    @Query("""SELECT COUNT(*) FROM orders WHERE vendorId = :vendorId AND status = 'COMPLETED' AND createdAt >= :startOfDay""")
    fun observeCompletedOrderCount(vendorId: Long, startOfDay: Long): Flow<Int>

    // Observes today's completed revenue
    @Query("""SELECT COALESCE(SUM(amount), 0.0) FROM orders WHERE vendorId = :vendorId AND status = 'COMPLETED' AND createdAt >= :startOfDay""")
    fun observeTodayRevenue(vendorId: Long, startOfDay: Long): Flow<Double>

    // Observes the five most recent orders
    @Query("""SELECT * FROM orders WHERE vendorId = :vendorId ORDER BY createdAt DESC LIMIT 5""")
    fun observeRecentOrders(vendorId: Long): Flow<List<OrderEntity>>

    @Query("""SELECT COUNT(*) FROM orders WHERE vendorId = :vendorId AND createdAt >= :startTime AND createdAt < :endTime""")
    suspend fun getOrderCountBetween(vendorId: Long, startTime: Long, endTime: Long): Int

    @Query("""SELECT COALESCE(SUM(amount), 0.0) FROM orders WHERE vendorId = :vendorId AND status = 'COMPLETED' AND createdAt >= :startTime AND createdAt < :endTime""")
    suspend fun getRevenueBetween(vendorId: Long, startTime: Long, endTime: Long): Double

    // Deletes all orders belonging to a vendor
    @Query("DELETE FROM orders WHERE vendorId = :vendorId")
    suspend fun deleteOrders(vendorId: Long)
}