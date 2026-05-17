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
public final class ApplicationDao_Impl implements ApplicationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ApplicationEntity> __insertionAdapterOfApplicationEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllApplications;

  public ApplicationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfApplicationEntity = new EntityInsertionAdapter<ApplicationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `applications` (`id`,`applicationId`,`courseTitle`,`district`,`skillCenter`,`duration`,`appliedDate`,`status`,`courseImageUrl`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ApplicationEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getApplicationId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getApplicationId());
        }
        if (entity.getCourseTitle() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getCourseTitle());
        }
        if (entity.getDistrict() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getDistrict());
        }
        if (entity.getSkillCenter() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getSkillCenter());
        }
        if (entity.getDuration() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDuration());
        }
        if (entity.getAppliedDate() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getAppliedDate());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getStatus());
        }
        if (entity.getCourseImageUrl() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getCourseImageUrl());
        }
      }
    };
    this.__preparedStmtOfDeleteAllApplications = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM applications";
        return _query;
      }
    };
  }

  @Override
  public Object insertApplications(final List<ApplicationEntity> applications,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfApplicationEntity.insert(applications);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAllApplications(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllApplications.acquire();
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
          __preparedStmtOfDeleteAllApplications.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ApplicationEntity>> getAllApplications() {
    final String _sql = "SELECT * FROM applications";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"applications"}, new Callable<List<ApplicationEntity>>() {
      @Override
      @NonNull
      public List<ApplicationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApplicationId = CursorUtil.getColumnIndexOrThrow(_cursor, "applicationId");
          final int _cursorIndexOfCourseTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "courseTitle");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfSkillCenter = CursorUtil.getColumnIndexOrThrow(_cursor, "skillCenter");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfAppliedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "appliedDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCourseImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "courseImageUrl");
          final List<ApplicationEntity> _result = new ArrayList<ApplicationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ApplicationEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpApplicationId;
            if (_cursor.isNull(_cursorIndexOfApplicationId)) {
              _tmpApplicationId = null;
            } else {
              _tmpApplicationId = _cursor.getString(_cursorIndexOfApplicationId);
            }
            final String _tmpCourseTitle;
            if (_cursor.isNull(_cursorIndexOfCourseTitle)) {
              _tmpCourseTitle = null;
            } else {
              _tmpCourseTitle = _cursor.getString(_cursorIndexOfCourseTitle);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpSkillCenter;
            if (_cursor.isNull(_cursorIndexOfSkillCenter)) {
              _tmpSkillCenter = null;
            } else {
              _tmpSkillCenter = _cursor.getString(_cursorIndexOfSkillCenter);
            }
            final String _tmpDuration;
            if (_cursor.isNull(_cursorIndexOfDuration)) {
              _tmpDuration = null;
            } else {
              _tmpDuration = _cursor.getString(_cursorIndexOfDuration);
            }
            final String _tmpAppliedDate;
            if (_cursor.isNull(_cursorIndexOfAppliedDate)) {
              _tmpAppliedDate = null;
            } else {
              _tmpAppliedDate = _cursor.getString(_cursorIndexOfAppliedDate);
            }
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpCourseImageUrl;
            if (_cursor.isNull(_cursorIndexOfCourseImageUrl)) {
              _tmpCourseImageUrl = null;
            } else {
              _tmpCourseImageUrl = _cursor.getString(_cursorIndexOfCourseImageUrl);
            }
            _item = new ApplicationEntity(_tmpId,_tmpApplicationId,_tmpCourseTitle,_tmpDistrict,_tmpSkillCenter,_tmpDuration,_tmpAppliedDate,_tmpStatus,_tmpCourseImageUrl);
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
