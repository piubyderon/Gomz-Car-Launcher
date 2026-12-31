package com.gomz.carlauncher

import java.io.ByteArrayInputStream
import java.io.InputStream

object FrameHub {
    private val lock = Object()
    private var latest: ByteArray? = null
    private var sequence = 0L

    fun publish(jpeg: ByteArray) = synchronized(lock) {
        latest = jpeg
        sequence++
        lock.notifyAll()
    }

    fun stream(): InputStream = object : InputStream() {
        private var current = ByteArray(0)
        private var offset = 0
        private var seen = -1L
        private var closed = false

        override fun read(): Int {
            val one = ByteArray(1)
            val count = read(one, 0, 1)
            return if (count < 0) -1 else one[0].toInt() and 0xff
        }

        override fun read(b: ByteArray, off: Int, len: Int): Int {
            if (closed) return -1
            if (offset >= current.size) {
                synchronized(lock) {
                    while (!closed && sequence == seen) lock.wait(1500)
                    if (closed) return -1
                    val frame = latest ?: return 0
                    seen = sequence
                    val header = "--frame\\r\\nContent-Type: image/jpeg\\r\\nContent-Length: ${frame.size}\\r\\n\\r\\n".toByteArray()
                    current = header + frame + "\\r\\n".toByteArray()
                    offset = 0
                }
            }
            val n = minOf(len, current.size - offset)
            System.arraycopy(current, offset, b, off, n)
            offset += n
            return n
        }
        override fun close() { closed = true; synchronized(lock) { lock.notifyAll() } }
    }

    fun clear() = synchronized(lock) { latest = null; sequence++; lock.notifyAll() }
}
