package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.*
import com.example.data.repository.CampusFoodRepository
import com.example.network.GeminiClient
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

enum class AppScreen {
    MAIN_MENU,
    DIET_SELECTION,
    VENDOR_SELECTION,
    RESTAURANT_MENU,
    ORDER_SUMMARY,
    RUNNER_HUB
}

data class WenetconUiState(
    val currentScreen: AppScreen = AppScreen.MAIN_MENU,
    val dietPreference: DietPreference = DietPreference(),
    val vendors: List<Vendor> = CampusFoodRepository.sampleVendors,
    val selectedVendor: Vendor? = null,
    val searchQuery: String = "",
    val selectedVendorCategoryFilter: String = "All",
    val cartItems: List<CartItem> = emptyList(),
    val selectedDeliveryMethod: DeliveryMethod = DeliveryMethod.RUNNER_DELIVERY,
    val deliveryLocation: String = "Jubilee Hall, Room 304",
    val runnerTip: Double = 5.0,
    val currentOrder: Order? = null,
    val pastOrders: List<Order> = emptyList(),
    val isOrderPlacedDialogVisible: Boolean = false,
    // Runner state
    val runnerTasks: List<RunnerTask> = CampusFoodRepository.sampleRunnerTasks,
    val runnerEarnings: Double = 145.0,
    val runnerCompletedCount: Int = 6,
    val isRunnerAvailable: Boolean = true,
    // AI Concierge
    val isAiDialogOpen: Boolean = false,
    val aiQuery: String = "",
    val aiResponse: String? = null,
    val isAiThinking: Boolean = false,
    val userNotification: String? = null
)

class WenetconViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(WenetconUiState())
    val uiState: StateFlow<WenetconUiState> = _uiState.asStateFlow()

    init {
        // Pre-select Plush Pen by default for instant delight if user opens menu
        _uiState.update { it.copy(selectedVendor = CampusFoodRepository.sampleVendors.firstOrNull()) }
    }

    fun navigateTo(screen: AppScreen) {
        _uiState.update { it.copy(currentScreen = screen) }
    }

    fun setDietaryRestriction(restriction: DietaryRestriction) {
        _uiState.update { state ->
            state.copy(
                dietPreference = state.dietPreference.copy(selectedDiet = restriction)
            )
        }
    }

    fun toggleAllergen(allergen: Allergen) {
        _uiState.update { state ->
            val current = state.dietPreference.selectedAllergens
            val updated = if (current.contains(allergen)) {
                current - allergen
            } else {
                current + allergen
            }
            state.copy(
                dietPreference = state.dietPreference.copy(selectedAllergens = updated)
            )
        }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setCategoryFilter(category: String) {
        _uiState.update { it.copy(selectedVendorCategoryFilter = category) }
    }

    fun selectVendor(vendor: Vendor) {
        _uiState.update { it.copy(selectedVendor = vendor, currentScreen = AppScreen.RESTAURANT_MENU) }
    }

    fun addToCart(menuItem: MenuItem, vendorName: String, quantityDelta: Int = 1) {
        _uiState.update { state ->
            val currentList = state.cartItems.toMutableList()
            val existingIndex = currentList.indexOfFirst { it.menuItem.id == menuItem.id }

            if (existingIndex >= 0) {
                val existing = currentList[existingIndex]
                val newQty = existing.quantity + quantityDelta
                if (newQty <= 0) {
                    currentList.removeAt(existingIndex)
                } else {
                    currentList[existingIndex] = existing.copy(quantity = newQty)
                }
            } else if (quantityDelta > 0) {
                currentList.add(CartItem(menuItem = menuItem, vendorName = vendorName, quantity = quantityDelta))
            }
            state.copy(cartItems = currentList)
        }
    }

    fun removeFromCart(menuItemId: String) {
        _uiState.update { state ->
            state.copy(cartItems = state.cartItems.filterNot { it.menuItem.id == menuItemId })
        }
    }

    fun setDeliveryMethod(method: DeliveryMethod) {
        _uiState.update { it.copy(selectedDeliveryMethod = method) }
    }

    fun setDeliveryLocation(location: String) {
        _uiState.update { it.copy(deliveryLocation = location) }
    }

    fun setRunnerTip(tip: Double) {
        _uiState.update { it.copy(runnerTip = tip) }
    }

    fun placeOrder() {
        val state = _uiState.value
        if (state.cartItems.isEmpty()) return

        val subtotal = state.cartItems.sumOf { it.menuItem.price * it.quantity }
        val deliveryFee = state.selectedDeliveryMethod.baseFee
        val total = subtotal + deliveryFee + state.runnerTip

        val newOrder = Order(
            orderId = "WNC-" + UUID.randomUUID().toString().take(6).uppercase(),
            items = state.cartItems,
            deliveryMethod = state.selectedDeliveryMethod,
            deliveryLocation = state.deliveryLocation,
            runnerTip = state.runnerTip,
            subtotal = subtotal,
            totalAmount = total,
            status = OrderStatus.PLACED,
            assignedRunnerName = if (state.selectedDeliveryMethod == DeliveryMethod.RUNNER_DELIVERY) "Thabo (2nd Year CS)" else null
        )

        // Also create a task for the runner hub if delivery requested!
        val newTask = if (state.selectedDeliveryMethod == DeliveryMethod.RUNNER_DELIVERY) {
            RunnerTask(
                taskId = "task_" + UUID.randomUUID().toString().take(5),
                orderId = newOrder.orderId,
                restaurantName = state.cartItems.firstOrNull()?.vendorName ?: "Campus Vendor",
                pickupLocation = "Vendor Stall / Pickup Window",
                dropoffLocation = state.deliveryLocation,
                itemCount = state.cartItems.sumOf { it.quantity },
                estimatedEarnings = 15.0 + state.runnerTip,
                customerNotes = "Live customer order from weNetCon app."
            )
        } else null

        _uiState.update { current ->
            current.copy(
                currentOrder = newOrder,
                cartItems = emptyList(),
                isOrderPlacedDialogVisible = true,
                runnerTasks = if (newTask != null) listOf(newTask) + current.runnerTasks else current.runnerTasks
            )
        }

        // Simulate order progression in background
        viewModelScope.launch {
            delay(2500)
            _uiState.update { s ->
                s.currentOrder?.let { o ->
                    s.copy(currentOrder = o.copy(status = OrderStatus.PREPARING))
                } ?: s
            }
            delay(3500)
            _uiState.update { s ->
                s.currentOrder?.let { o ->
                    s.copy(currentOrder = o.copy(status = OrderStatus.RUNNER_ASSIGNED))
                } ?: s
            }
            delay(4000)
            _uiState.update { s ->
                s.currentOrder?.let { o ->
                    s.copy(currentOrder = o.copy(status = OrderStatus.PICKED_UP))
                } ?: s
            }
            delay(4500)
            _uiState.update { s ->
                s.currentOrder?.let { o ->
                    s.copy(
                        currentOrder = o.copy(status = OrderStatus.DELIVERED),
                        userNotification = "🛵 Ding-dong! Your campus order has arrived. Enjoy your meal!"
                    )
                } ?: s
            }
        }
    }

    fun fastForwardOrderToDelivered() {
        _uiState.update { s ->
            s.currentOrder?.let { o ->
                s.copy(
                    currentOrder = o.copy(status = OrderStatus.DELIVERED),
                    userNotification = "Order marked as Delivered! Please rate your experience."
                )
            } ?: s
        }
    }

    fun submitOrderRating(
        orderId: String,
        runnerRating: Int,
        mealRating: Int,
        feedbackTags: List<String>,
        reviewComment: String
    ) {
        val ratingObj = OrderRating(
            runnerRating = runnerRating,
            mealRating = mealRating,
            feedbackTags = feedbackTags,
            reviewComment = reviewComment,
            isSubmitted = true
        )

        _uiState.update { state ->
            val updatedCurrent = if (state.currentOrder?.orderId == orderId) {
                state.currentOrder.copy(rating = ratingObj)
            } else state.currentOrder

            val updatedPast = state.pastOrders.map { order ->
                if (order.orderId == orderId) order.copy(rating = ratingObj) else order
            }

            state.copy(
                currentOrder = updatedCurrent,
                pastOrders = updatedPast,
                userNotification = "🌟 Rating submitted! Thank you for supporting our student community."
            )
        }
    }

    fun dismissOrderDialog() {
        _uiState.update { it.copy(isOrderPlacedDialogVisible = false) }
    }

    fun toggleRunnerStatus() {
        _uiState.update { it.copy(isRunnerAvailable = !it.isRunnerAvailable) }
    }

    fun claimRunnerTask(taskId: String) {
        _uiState.update { state ->
            val updatedTasks = state.runnerTasks.map { task ->
                if (task.taskId == taskId) {
                    task.copy(isClaimed = true, claimedByMe = true)
                } else task
            }
            state.copy(
                runnerTasks = updatedTasks,
                userNotification = "You claimed the run! Head to the pickup stall."
            )
        }
    }

    fun completeRunnerTask(taskId: String) {
        _uiState.update { state ->
            val task = state.runnerTasks.find { it.taskId == taskId }
            val reward = task?.estimatedEarnings ?: 20.0
            val updatedTasks = state.runnerTasks.map {
                if (it.taskId == taskId) it.copy(isCompleted = true) else it
            }
            state.copy(
                runnerTasks = updatedTasks,
                runnerEarnings = state.runnerEarnings + reward,
                runnerCompletedCount = state.runnerCompletedCount + 1,
                userNotification = "Delivery completed! +R${"%.2f".format(reward)} added to your student runner wallet 🎉"
            )
        }
    }

    fun dismissNotification() {
        _uiState.update { it.copy(userNotification = null) }
    }

    // AI Concierge
    fun openAiDialog(initialPrompt: String = "") {
        _uiState.update { it.copy(isAiDialogOpen = true, aiQuery = initialPrompt) }
    }

    fun closeAiDialog() {
        _uiState.update { it.copy(isAiDialogOpen = false) }
    }

    fun setAiQuery(query: String) {
        _uiState.update { it.copy(aiQuery = query) }
    }

    fun askAiConcierge() {
        val query = _uiState.value.aiQuery
        if (query.isBlank()) return

        _uiState.update { it.copy(isAiThinking = true, aiResponse = null) }

        viewModelScope.launch {
            val diet = _uiState.value.dietPreference
            val dietContext = "Diet: ${diet.selectedDiet.label}, Allergens to avoid: ${diet.selectedAllergens.joinToString { it.label }.ifEmpty { "None" }}"
            val vendorsContext = CampusFoodRepository.sampleVendors.joinToString("\n\n") { v ->
                "- ${v.name} (${v.location}) [${v.tagLine}], Caters for: ${v.catersFor.joinToString { it.label }}, Items: ${v.menuItems.joinToString { "${it.name} (R${it.price})" }}"
            }

            val result = GeminiClient.askCampusConcierge(query, dietContext, vendorsContext)
            _uiState.update { it.copy(isAiThinking = false, aiResponse = result) }
        }
    }
}
