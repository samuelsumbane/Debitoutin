package com.samuelsumbane.deboutin.domain.model

import com.samuelsumbane.deboutin.R

enum class SortOption(
    val index: Int,
    val textId: Int
) {
    NewestDateFirst(0, R.string.newest_date_first),
    OldestDateFirst(1, R.string.oldest_date_first),
    LargestAmountFirst(2, R.string.largest_amount_first),
    LowestAmountFirst(3, R.string.lowest_amount_first),
    NameAToZ(4, R.string.name_a_to_z),
    NameZToA(5, R.string.name_z_to_a)
}
