package org.somalley

import java.util.Random

object WallService {
    val generator: Random                   = Random()
    val wallPosts: MutableMap<Int, Post>    = mutableMapOf()

    fun add(post: Post): Post {
        val id = generator.nextInt()
        val postCopy = post.copy()
        postCopy.id = id
        wallPosts.put(id, postCopy)
        return postCopy
    }

    fun update(post: Post): Boolean {
        if (post.id !in wallPosts)
            return false
        wallPosts.put(post.id, post)
        return true
    }
}
