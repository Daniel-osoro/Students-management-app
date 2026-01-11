package com.example.studentmanagement

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log

class DBHelper(context: Context) : SQLiteOpenHelper(context, "students.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "age TEXT," +
                    "course TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS students")
        onCreate(db)
    }

    // Add student
    fun add(name: String, age: String, course: String): Boolean {
        val db = writableDatabase
        val cv = ContentValues()
        cv.put("name", name)
        cv.put("age", age)
        cv.put("course", course)
        val result = db.insert("students", null, cv)
        Log.d("DB_DEBUG", "Add result=$result")
        return result != -1L
    }

    // View all students
    fun view(): Cursor {
        return readableDatabase.rawQuery("SELECT * FROM students", null)
    }

    // Update student by ID
    fun update(id: String, name: String, age: String, course: String): Boolean {
        val db = writableDatabase
        val cv = ContentValues()
        cv.put("name", name)
        cv.put("age", age)
        cv.put("course", course)
        val result = db.update("students", cv, "id=?", arrayOf(id))
        Log.d("DB_DEBUG", "Update id=$id result=$result")
        return result > 0
    }

    // Delete student by ID
    fun delete(id: String): Boolean {
        val db = writableDatabase
        val result = db.delete("students", "id=?", arrayOf(id))
        Log.d("DB_DEBUG", "Delete id=$id result=$result")
        return result > 0
    }

    // Check if ID exists
    fun exists(id: String): Boolean {
        val cursor = readableDatabase.rawQuery("SELECT * FROM students WHERE id=?", arrayOf(id))
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }
}
