package com.github.konempty.redissonillegalreferenceapplication

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/temp")
class TestController(
    private val tempService: TempService,
) {
    @PostMapping
    fun setRankData() {
        tempService.setRankData()
    }

    @GetMapping("/rank1")
    fun getRankOfUser1(): Int? = tempService.getRankOfUser1()
}
