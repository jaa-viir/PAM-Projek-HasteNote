package com.example.hastenote

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.firebase.ui.firestore.FirestoreRecyclerOptions
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class SocialFeed : AppCompatActivity() {

    private val auth by lazy { FirebaseAuth.getInstance() }
    private val db by lazy { FirebaseFirestore.getInstance() }

    private lateinit var inputPost: EditText
    private lateinit var btnPost: Button
    private lateinit var recyclerPosts: RecyclerView
    private lateinit var adapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_social_feed)

        inputPost = findViewById(R.id.input_post)
        btnPost = findViewById(R.id.btn_post)
        recyclerPosts = findViewById(R.id.recycler_posts)

        val currentUser = auth.currentUser
        val currentEmail = currentUser?.email

        setupRecycler(currentEmail)

        btnPost.setOnClickListener {
            val text = inputPost.text.toString().trim()
            if (text.isEmpty()) return@setOnClickListener
            val email = currentEmail ?: return@setOnClickListener

            val docRef = db.collection("posts").document()
            val post = Post(
                docRef.id,
                email,
                text,
                Timestamp.now()
            )
            docRef.set(post).addOnSuccessListener {
                inputPost.setText("")
            }
        }
    }

    private fun setupRecycler(currentEmail: String?) {
        val query: Query = db.collection("posts").orderBy("timestamp", Query.Direction.DESCENDING)
        val options: FirestoreRecyclerOptions<Post> = FirestoreRecyclerOptions.Builder<Post>()
            .setQuery(query, Post::class.java)
            .build()

        adapter = PostAdapter(options, currentEmail, object : PostAdapter.OnDeleteListener {
            override fun onDelete(postId: String) {
                val doc = db.collection("posts").document(postId)
                doc.get().addOnSuccessListener { snap ->
                    val owner = snap.getString("authorEmail")
                    if (owner == currentEmail) {
                        doc.delete()
                    }
                }
            }
        })

        recyclerPosts.layoutManager = LinearLayoutManager(this)
        recyclerPosts.adapter = adapter
    }

    override fun onStart() {
        super.onStart()
        adapter.startListening()
    }

    override fun onStop() {
        super.onStop()
        adapter.stopListening()
    }
}
