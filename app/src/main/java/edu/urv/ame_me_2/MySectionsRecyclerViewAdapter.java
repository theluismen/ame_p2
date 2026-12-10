package edu.urv.ame_me_2;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import edu.urv.ame_me_2.placeholder.PlaceholderContent.PlaceholderItem;
import edu.urv.ame_me_2.databinding.SectionItemBinding;
import model.ModSection;

import java.util.List;

/**
 * {@link RecyclerView.Adapter} that can display a {@link PlaceholderItem}.
 * TODO: Replace the implementation with code for your data type.
 */
public class MySectionsRecyclerViewAdapter extends RecyclerView.Adapter<MySectionsRecyclerViewAdapter.ViewHolder> {

    // PDF 2
    private final List<ModSection> mValues;
    private SectionsActivity activity;

    public MySectionsRecyclerViewAdapter(List<ModSection> items, Activity activity) {
        mValues = items;
        this.activity = (SectionsActivity) activity;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        return new ViewHolder(SectionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));

    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        holder.mItem = mValues.get(position);
        holder.mContentView.setText(mValues.get(position).content);
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public final ImageView mIconSection;
        public final ImageView mIconLevel;
        public final CardView mCardView;
        public final TextView mContentView;
        public ModSection mItem;

        public ViewHolder(SectionItemBinding binding) {
            super(binding.getRoot());
            mContentView = binding.content;
            mIconSection = binding.iconSection;
            mIconLevel = binding.iconLevel;
            mCardView = binding.cardView;
        }

        @Override
        public String toString() {
            return super.toString() + " '" + mContentView.getText() + "'";
        }
    }
}