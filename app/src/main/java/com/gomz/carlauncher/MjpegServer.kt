package com.gomz.carlauncher

import fi.iki.elonen.NanoHTTPD

class MjpegServer : NanoHTTPD("0.0.0.0", 8080) {
    override fun serve(session: IHTTPSession): Response {
        return when (session.uri) {
            "/stream" -> newChunkedResponse(Response.Status.OK, "multipart/x-mixed-replace; boundary=frame", FrameHub.stream())
            else -> newFixedLengthResponse(Response.Status.OK, "text/html; charset=utf-8", PAGE)
        }
    }

    companion object {
        private val PAGE = """
            <!doctype html><html><head><meta name="viewport" content="width=device-width,initial-scale=1">
            <title>Gomz Car Launcher</title><style>body{margin:0;background:#071827;color:#fff;font:16px sans-serif;text-align:center}
            h2{color:#20c7c7}img{width:100%;height:auto;max-height:90vh;object-fit:contain}</style></head>
            <body><h2>Gomz Car Launcher</h2><img src="/stream" alt="Phone screen projection"></body></html>
        """.trimIndent()
    }
}
