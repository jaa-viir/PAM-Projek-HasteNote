package com.example.hastenote;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.firebase.ui.firestore.FirestoreRecyclerAdapter;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;

public class PostAdapter extends FirestoreRecyclerAdapter<Post, PostAdapter.PostViewHolder> {

    public interface OnDeleteListener {
        void onDelete(String postId);
    }

    private final String currentUserEmail;
    private final OnDeleteListener deleteListener;

    public PostAdapter(@NonNull FirestoreRecyclerOptions<Post> options,
                       String currentUserEmail,
                       OnDeleteListener deleteListener) {
        super(options);
        this.currentUserEmail = currentUserEmail;
        this.deleteListener = deleteListener;
    }

    @Override
    protected void onBindViewHolder(@NonNull PostViewHolder holder, int position, @NonNull Post post) {
        String author = post.getAuthorEmail() != null
                ? "@" + post.getAuthorEmail().split("@")[0]
                : "@unknown";
        holder.authorText.setText(author);
        holder.contentText.setText(post.getContent() != null ? post.getContent() : "");
        holder.timeText.setText(Utility.timestampToString(post.getTimestamp()));

        String docId = getSnapshots().getSnapshot(position).getId();

        if (currentUserEmail != null && currentUserEmail.equals(post.getAuthorEmail())) {
            holder.btnDelete.setVisibility(View.VISIBLE);
            holder.btnDelete.setOnClickListener(v -> {
                if (deleteListener != null) deleteListener.onDelete(docId);
            });
        } else {
            holder.btnDelete.setVisibility(View.GONE);
            holder.btnDelete.setOnClickListener(null);
        }
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_post_item, parent, false);
        return new PostViewHolder(v);
    }

    static class PostViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        TextView authorText, contentText, timeText;
        ImageButton btnDelete;

        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            authorText = itemView.findViewById(R.id.post_author);
            contentText = itemView.findViewById(R.id.post_content);
            timeText = itemView.findViewById(R.id.post_time);
            btnDelete = itemView.findViewById(R.id.btn_delete_post);
        }
    }
}
