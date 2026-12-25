setOnClickListener {
    Toast.makeText(
        this@MainActivity,
        "Button clicked!",
        Toast.LENGTH_SHORT
    ).show()

    try {
        val intent = android.content.Intent(
            this@MainActivity,
            LockActivity::class.java
        )
        startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(
            this@MainActivity,
            "Error: ${e.message}",
            Toast.LENGTH_LONG
        ).show()
    }
}
