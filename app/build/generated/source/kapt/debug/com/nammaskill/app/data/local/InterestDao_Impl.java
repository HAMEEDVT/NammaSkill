package com.nammaskill.app.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class InterestDao_Impl implements InterestDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<InterestedCandidateEntity> __insertionAdapterOfInterestedCandidateEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public InterestDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfInterestedCandidateEntity = new EntityInsertionAdapter<InterestedCandidateEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `interest_pings` (`requestId`,`userName`,`phoneNumber`,`email`,`district`,`qualification`,`courseName`,`skillCenter`,`requestDate`,`status`,`trainerMessage`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final InterestedCandidateEntity entity) {
        statement.bindLong(1, entity.getRequestId());
        if (entity.getUserName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getUserName());
        }
        if (entity.getPhoneNumber() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getPhoneNumber());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getEmail());
        }
        if (entity.getDistrict() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDistrict());
        }
        if (entity.getQualification() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getQualification());
        }
        if (entity.getCourseName() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getCourseName());
        }
        if (entity.getSkillCenter() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getSkillCenter());
        }
        statement.bindLong(9, entity.getRequestDate());
        if (entity.getStatus() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getStatus());
        }
        if (entity.getTrainerMessage() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getTrainerMessage());
        }
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM interest_pings";
        return _query;
      }
    };
  }

  @Override
  public Object insertInterest(final InterestedCandidateEntity interest,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfInterestedCandidateEntity.insert(interest);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<InterestedCandidateEntity>> getAllInterests() {
    final String _sql = "SELECT * FROM interest_pings ORDER BY requestDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"interest_pings"}, new Callable<List<InterestedCandidateEntity>>() {
      @Override
      @NonNull
      public List<InterestedCandidateEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "requestId");
          final int _cursorIndexOfUserName = CursorUtil.getColumnIndexOrThrow(_cursor, "userName");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfQualification = CursorUtil.getColumnIndexOrThrow(_cursor, "qualification");
          final int _cursorIndexOfCourseName = CursorUtil.getColumnIndexOrThrow(_cursor, "courseName");
          final int _cursorIndexOfSkillCenter = CursorUtil.getColumnIndexOrThrow(_cursor, "skillCenter");
          final int _cursorIndexOfRequestDate = CursorUtil.getColumnIndexOrThrow(_cursor, "requestDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfTrainerMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "trainerMessage");
          final List<InterestedCandidateEntity> _result = new ArrayList<InterestedCandidateEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final InterestedCandidateEntity _item;
            final int _tmpRequestId;
            _tmpRequestId = _cursor.getInt(_cursorIndexOfRequestId);
            final String _tmpUserName;
            if (_cursor.isNull(_cursorIndexOfUserName)) {
              _tmpUserName = null;
            } else {
              _tmpUserName = _cursor.getString(_cursorIndexOfUserName);
            }
            final String _tmpPhoneNumber;
            if (_cursor.isNull(_cursorIndexOfPhoneNumber)) {
              _tmpPhoneNumber = null;
            } else {
              _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpQualification;
            if (_cursor.isNull(_cursorIndexOfQualification)) {
              _tmpQualification = null;
            } else {
              _tmpQualification = _cursor.getString(_cursorIndexOfQualification);
            }
            final String _tmpCourseName;
            if (_cursor.isNull(_cursorIndexOfCourseName)) {
              _tmpCourseName = null;
            } else {
              _tmpCourseName = _cursor.getString(_cursorIndexOfCourseName);
            }
            final String _tmpSkillCenter;
            if (_cursor.isNull(_cursorIndexOfSkillCenter)) {
              _tmpSkillCenter = null;
            } else {
              _tmpSkillCenter = _cursor.getString(_cursorIndexOfSkillCenter);
            }
            final long _tmpRequestDate;
            _tmpRequestDate = _cursor.getLong(_cursorIndexOfRequestDate);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpTrainerMessage;
            if (_cursor.isNull(_cursorIndexOfTrainerMessage)) {
              _tmpTrainerMessage = null;
            } else {
              _tmpTrainerMessage = _cursor.getString(_cursorIndexOfTrainerMessage);
            }
            _item = new InterestedCandidateEntity(_tmpRequestId,_tmpUserName,_tmpPhoneNumber,_tmpEmail,_tmpDistrict,_tmpQualification,_tmpCourseName,_tmpSkillCenter,_tmpRequestDate,_tmpStatus,_tmpTrainerMessage);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
