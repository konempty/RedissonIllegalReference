package com.github.konempty.redissonillegalreferenceapplication

import org.redisson.api.RClientSideCaching
import org.redisson.api.RScoredSortedSet
import org.redisson.api.RedissonClient
import org.redisson.api.options.ClientSideCachingOptions
import org.springframework.stereotype.Service

@Service
class TempService(
    private val redissonClient: RedissonClient,
) {
    private val ranking1: RScoredSortedSet<UserRank> = getCSCZSet()
    private val user1 = UserRank(1, "nickname1", "exaple.com/image1.jpg", 100, 2)

    private fun getCSCZSet(): RScoredSortedSet<UserRank> {
        val opts: ClientSideCachingOptions = ClientSideCachingOptions.defaults()
        val csc: RClientSideCaching = redissonClient.getClientSideCaching(opts)
        return csc.getScoredSortedSet("RANKING_KEY")
    }

    fun setRankData() {
        ranking1.clear()

        val data: List<UserRank> =
            listOf(
                user1,
                UserRank(2, "nickname2", "exaple.com/image2.jpg", 200, 3),
                UserRank(3, "nickname3", "exaple.com/image3.jpg", 150, 1),
            )
        ranking1.addAll(data.associateWith { it.runningLength.toDouble() })
    }

    fun getRankOfUser1(): Int? = ranking1.revRank(user1)
}
