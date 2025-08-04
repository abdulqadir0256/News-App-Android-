package com.abdulapps.newsapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.lifecycle.lifecycleScope
import com.abdulapps.newsapp.adapter.NewsAdapter
import com.abdulapps.newsapp.api.RetrofitClient
import com.abdulapps.newsapp.model.Article
import com.abdulapps.newsapp.model.NewsResponse
import kotlinx.coroutines.launch
import retrofit2.Response

class MainActivity : ComponentActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var newsAdapter: NewsAdapter
    private val articles = mutableListOf<Article>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.newsRecyclerView)
        newsAdapter = NewsAdapter(articles)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = newsAdapter

        fetchNews()
    }

    private fun fetchNews() {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.api.getTopHeadlines("us", Constants.API_KEY)
                if (response.isSuccessful && response.body() != null) {
                    articles.clear()
                    articles.addAll(response.body()!!.articles)
                    newsAdapter.notifyDataSetChanged()
                } else {
                    val errorMsg = "Failed: Code ${response.code()} - ${response.message()}"
                    Log.e("NewsAPI", "Response failed: ${response.errorBody()?.string()}")
                    Toast.makeText(this@MainActivity, errorMsg, Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                Log.e("NewsAPI", "Exception occurred", e)
            }
        }
    }

}
