package com.example.manulcollector.viewmodel

import com.example.manulcollector.data.entity.ManulPostEntity
import com.example.manulcollector.data.repository.ManulPostRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestWatcher
import org.junit.runner.Description

@OptIn(ExperimentalCoroutinesApi::class)
class PostEditorViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun save_withEmptyTitle_setsTitleError_andReturnsFalse() {
        val repo = FakeManulPostRepository()
        val vm = PostEditorViewModel(repo)

        val result = vm.save()

        assertFalse(result)
        assertEquals("Title is required", vm.state.value.titleError)
        assertEquals(0, repo.upserted.size)
    }

    @Test
    fun save_withValidTitle_returnsTrue_andCallsRepositoryUpsert() = runTest {
        val repo = FakeManulPostRepository()
        val vm = PostEditorViewModel(repo)

        vm.setTitle("Valid")
        val result = vm.save()
        advanceUntilIdle()

        assertTrue(result)
        assertEquals(1, repo.upserted.size)
        assertEquals("Valid", repo.upserted.first().title)
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    private val dispatcher: TestDispatcher = StandardTestDispatcher()
) : TestWatcher() {
    override fun starting(description: Description) {
        Dispatchers.setMain(dispatcher)
    }

    override fun finished(description: Description) {
        Dispatchers.resetMain()
    }
}

private class FakeManulPostRepository : ManulPostRepository {
    val upserted = mutableListOf<ManulPostEntity>()
    private val flow = MutableStateFlow<List<ManulPostEntity>>(emptyList())

    override fun observeActive(): Flow<List<ManulPostEntity>> = flow

    override suspend fun addPost(
        title: String,
        description: String,
        imageUrl: String,
        rating: Int
    ) {
        val post = ManulPostEntity(
            title = title,
            description = description,
            imageUrl = imageUrl,
            rating = rating,
            syncStatus = "LOCAL",
            isDeleted = false,
            createdAt = 1L
        )
        upserted.add(post)
        flow.value = flow.value + post
    }

    override suspend fun deletePost(post: ManulPostEntity) {
        flow.value = flow.value.filterNot { it.id == post.id }
    }

    override suspend fun getById(id: Int): ManulPostEntity? {
        return flow.value.firstOrNull { it.id == id }
    }

    override suspend fun upsert(post: ManulPostEntity) {
        upserted.add(post)
        flow.value = flow.value + post
    }

    override suspend fun deleteLocal(postId: Int) {
        flow.value = flow.value.filterNot { it.id == postId }
    }
}
