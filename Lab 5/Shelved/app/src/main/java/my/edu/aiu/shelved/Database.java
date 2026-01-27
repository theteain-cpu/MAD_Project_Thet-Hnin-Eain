package my.edu.aiu.shelved;

//SQLite

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.time.LocalDate;

public class Database extends SQLiteOpenHelper {

    public static final String DATABASE_NAME= "my book.db";
    public static final int DATABASE_VERSION=1;
    private String createTableBook = "CREATE TABLE IF NOT EXISTS`books`("+"`id` INTEGER PRIMARY KEY AUTOINCREMENT,"+"`title`TEXT NOT NULL,"+"`price` REAL NOT NULL,"+"`isEbook` INTEGER NOT NULL,"+"`bought` TEXT NOT NULL)";



    public Database(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(createTableBook);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) { }

    public void addBook(Book book){
        ContentValues cv = new ContentValues();
        cv.put("title", book.getTitle());
        cv.put("price", book.getPrice());
        cv.put("is_ebook",book.isEBook() ? 1 : 0);
        cv.put("bought",book.getCreated().toString());

        SQLiteDatabase db= getWritableDatabase();
        db.insert("books",null,cv);
        db.close();


    }
    public void updateBook(){

    }
    public void deleteBook(){

    }
    public Book getBook(int id){
        Book tempBookRecord=null;
        String[]columns={"id","title","price","is_ebook","bought"};
        String whereClause="id=?";
        SQLiteDatabase db=getReadableDatabase();
        Cursor cursor=db.query("books",columns,whereClause,null,null,null,null);

        if (cursor.getCount()==1 && cursor.moveToFirst()) {
            tempBookRecord = new Book(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getDouble(2),
                    cursor.getInt(3) == 1,
                    LocalDate.parse(cursor.getString(4))
            );
        }
        cursor.close();
        db.close();





        return tempBookRecord;


    }
}
