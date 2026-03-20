
data class WebResponse(
    val statusCode: Int,
    val statusMessage: String,
    val body: String?
)


fun describeStatus(code: Int): String = when (code) {
    in 200..299 -> "Success: The request was fulfilled."
    in 400..499 -> "Client Error: Check your URL or parameters."
    in 500..599 -> "Server Error: The Lehman Server is having trouble."
    else        -> "Unknown status code."
}


fun routeRequest(path: String, user: String?): String = when (path) {
    "/home"   -> "Welcome to the Lehman Homepage, ${user ?: "Guest"}!"
    "/grades" -> if (user == null)
        "Error: Unauthorized access to grades."
    else
        "Loading grades for $user..."
    else      -> "404: Path $path not found."
}


fun main() {

    println("=== Exercise 1: WebResponse Data Class ===\n")

    val successResponse = WebResponse(
        statusCode    = 200,
        statusMessage = "OK",
        body          = """{"message": "Data loaded successfully"}"""
    )

    val notFoundResponse = WebResponse(
        statusCode    = 404,
        statusMessage = "Not Found",
        body          = null          // no body for this error
    )

    println("Success response : $successResponse")
    println("Not-found response: $notFoundResponse")

    println("\n=== Exercise 2: Status-Code Interpreter ===\n")

    listOf(201, 404, 503, 301).forEach { code ->
        println("Code $code → ${describeStatus(code)}")
    }

    println("\n=== Exercise 3: Request Router ===\n")

    println(routeRequest("/home",   user = null))

    println(routeRequest("/home",   user = "Neila"))

    println(routeRequest("/grades", user = null))

    println(routeRequest("/grades", user = "Neila"))

    println(routeRequest("/admin",  user = "Neila"))
}
