package org.somalley


import kotlin.random.Random

interface Timed { val duration: Int }
interface Framed {
    val width: Int
    val height: Int
}

abstract class Attachment<Data> (
    val id:             Int         = Random.nextInt(),
    val ownerId:        Int         = 0,
    val attachmentData: Data?       = null,
) {
    abstract val type:  String
}

sealed class AttachmentData {

    class Photo (
        val thumbHash:  Int             = 0xC8C8C8,
        override val width:          
                        Int             = 1024,
        override val height:
                        Int             = 576,
        val sizes:      Array<Sizes>    = emptyArray(),
    ) : Framed {
        class Sizes (
            val url:                String,
            override val width:     Int,
            override val height:    Int,
        ) : Framed
    }

    class Video (
        val title:      String          = "Unknown",
        override val width:          
                        Int             = 1024,
        override val height:         
                        Int             = 576,
        override val duration:       
                        Int,
        val firstFrame: Photo.Sizes,
        val date:       Long,
        var views:      Int,
        var comments:   Int,
    ) : Framed, Timed
    
    class Audio (
        override val duration:
                        Int,
        val artist:     String,
        val title:      String,
        val url:        String,
    ) : Timed

    data class File (
        val title:      String,
        val size:       Long,
        val ext:        String,
        val url:        String,
        val date:       Long,
        val preview:    Photo.Sizes,
    ) {

        enum class FileType {
            TEXT,
            ARCHIVE,
            GIF,
            PICTURE,
            AUDIO,
            VIDEO,
            EBOOK,
            UNKNOWN,
        }

        val type: FileType = when (ext) {
            "txt" -> FileType.TEXT
            "zip", "rar", "bz2", "tar" -> FileType.ARCHIVE
            "gif" -> FileType.GIF
            "jpeg", "png" -> FileType.PICTURE
            "mp3" -> FileType.AUDIO
            "mp4" -> FileType.VIDEO
            "pdf", "djvu" -> FileType.EBOOK
            else -> FileType.UNKNOWN
        }
    }


    data class Sticker (
        val productId:  Int,
        val stickerId:  Int,
        val url:        String,
        var isAllowed:  Boolean,
    )
}

class PhotoAttachment () : Attachment<AttachmentData.Photo>() {
    override val type = "photo"
}

class VideoAttachment () : Attachment<AttachmentData.Video>() {
    override val type = "video"
}

class AudioAttachment () : Attachment<AttachmentData.Audio>() {
    override val type = "audio"
}

class FileAttachment () : Attachment<AttachmentData.File>() {
    override val type = "file"
}

class StickerAttachment () : Attachment<AttachmentData.Sticker>() {
    override val type = "sticker"
}
