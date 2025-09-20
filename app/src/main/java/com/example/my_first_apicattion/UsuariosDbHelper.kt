package com.example.my_first_apicattion

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class UsuariosDbHelper(context: Context) :
    SQLiteOpenHelper(context, "usuarios.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE IF NOT EXISTS tb_usuarios (
                id_usuario INTEGER PRIMARY KEY AUTOINCREMENT,
                nombres TEXT NOT NULL,
                email TEXT NOT NULL UNIQUE,
                password_user TEXT NOT NULL
            );
        """.trimIndent()
        db.execSQL(createTable)

        //Se inserta Usuario admin
        db.execSQL(
            "INSERT OR IGNORE INTO tb_usuarios (nombres, email, password_user) VALUES ('Daniel', 'daniel@gmail.com', '1234')"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS tb_usuarios")
        onCreate(db)
    }
}