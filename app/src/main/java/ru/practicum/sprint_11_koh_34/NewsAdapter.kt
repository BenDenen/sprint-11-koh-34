package ru.practicum.sprint_11_koh_34

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import ru.practicum.sprint_11_koh_31.R
import java.text.DateFormat

class NewsAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    var items: List<NewsItem> = emptyList()
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            SINCE_TYPE -> SinceItemViewHolder(parent)
            SPORT_TYPE -> SportItemViewHolder(parent)
            else -> throw IllegalArgumentException("Unknown view type: $viewType")

        }

    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is NewsItem.Since -> SINCE_TYPE
            is NewsItem.Sport -> SPORT_TYPE
            is NewsItem.Default -> DEFAULT_TYPE
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val result = items[position]) {
            is NewsItem.Since -> {
                (holder as SinceItemViewHolder).bind(result)

            }

            is NewsItem.Sport -> {
                (holder as SportItemViewHolder).bind(result)
            }
        }
    }

    companion object {

        private const val SPORT_TYPE = 0
        private const val SINCE_TYPE = 1
        private const val DEFAULT_TYPE = 2
    }
}

class SportItemViewHolder(
    parentView: ViewGroup
) : RecyclerView.ViewHolder(
    LayoutInflater.from(parentView.context)
        .inflate(R.layout.sport_news_item, parentView, false)
) {

    private val title: TextView = itemView.findViewById(R.id.title)
    private val created: TextView = itemView.findViewById(R.id.created)
    private val sportTeams: TextView = itemView.findViewById(R.id.sport_teams)

    fun bind(item: NewsItem.Sport) {
        title.text = item.title
        created.text =
            DateFormat.getDateTimeInstance(
                DateFormat.SHORT,
                DateFormat.SHORT
            ).format(item.created)
        sportTeams.text = item.specificPropertyForSport

    }
}

class SinceItemViewHolder(
    parentView: ViewGroup
) : RecyclerView.ViewHolder(
    LayoutInflater.from(parentView.context)
        .inflate(R.layout.since_news_item, parentView, false)
) {

    private val title: TextView = itemView.findViewById(R.id.title)
    private val created: TextView = itemView.findViewById(R.id.created)
    private val scienceImg: ImageView = itemView.findViewById(R.id.science_img)

    fun bind(item: NewsItem.Since) {
        title.text = item.title
        created.text =
            DateFormat.getDateTimeInstance(
                DateFormat.SHORT,
                DateFormat.SHORT
            ).format(item.created)
        Glide.with(scienceImg.context).load(item.specificPropertyForScience).into(scienceImg)

    }
}