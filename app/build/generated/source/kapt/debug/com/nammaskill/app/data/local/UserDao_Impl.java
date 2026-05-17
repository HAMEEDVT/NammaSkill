package com.nammaskill.app.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UserDao_Impl implements UserDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserEntity> __insertionAdapterOfUserEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdatePassword;

  private final SharedSQLiteStatement __preparedStmtOfLogoutAllUsers;

  public UserDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserEntity = new EntityInsertionAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `users` (`id`,`name`,`email`,`phone`,`district`,`password`,`otp`,`isLoggedIn`,`qualification`,`collegeName`,`passingYear`,`percentage`,`skillInterest`,`completedCourses`,`applications`,`profileImage`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmail());
        }
        if (entity.getPhone() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPhone());
        }
        if (entity.getDistrict() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDistrict());
        }
        if (entity.getPassword() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getPassword());
        }
        if (entity.getOtp() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getOtp());
        }
        final int _tmp = entity.isLoggedIn() ? 1 : 0;
        statement.bindLong(8, _tmp);
        if (entity.getQualification() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getQualification());
        }
        if (entity.getCollegeName() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getCollegeName());
        }
        if (entity.getPassingYear() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getPassingYear());
        }
        if (entity.getPercentage() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getPercentage());
        }
        if (entity.getSkillInterest() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getSkillInterest());
        }
        statement.bindLong(14, entity.getCompletedCourses());
        statement.bindLong(15, entity.getApplications());
        if (entity.getProfileImage() == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.getProfileImage());
        }
      }
    };
    this.__preparedStmtOfUpdatePassword = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET password = ? WHERE email = ?";
        return _query;
      }
    };
    this.__preparedStmtOfLogoutAllUsers = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET isLoggedIn = 0";
        return _query;
      }
    };
  }

  @Override
  public Object insertUser(final UserEntity user, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserEntity.insert(user);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePassword(final String email, final String newPassword,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdatePassword.acquire();
        int _argIndex = 1;
        if (newPassword == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, newPassword);
        }
        _argIndex = 2;
        if (email == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, email);
        }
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
          __preparedStmtOfUpdatePassword.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object logoutAllUsers(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfLogoutAllUsers.acquire();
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
          __preparedStmtOfLogoutAllUsers.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getUserByEmail(final String email,
      final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE email = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (email == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, email);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfOtp = CursorUtil.getColumnIndexOrThrow(_cursor, "otp");
          final int _cursorIndexOfIsLoggedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isLoggedIn");
          final int _cursorIndexOfQualification = CursorUtil.getColumnIndexOrThrow(_cursor, "qualification");
          final int _cursorIndexOfCollegeName = CursorUtil.getColumnIndexOrThrow(_cursor, "collegeName");
          final int _cursorIndexOfPassingYear = CursorUtil.getColumnIndexOrThrow(_cursor, "passingYear");
          final int _cursorIndexOfPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "percentage");
          final int _cursorIndexOfSkillInterest = CursorUtil.getColumnIndexOrThrow(_cursor, "skillInterest");
          final int _cursorIndexOfCompletedCourses = CursorUtil.getColumnIndexOrThrow(_cursor, "completedCourses");
          final int _cursorIndexOfApplications = CursorUtil.getColumnIndexOrThrow(_cursor, "applications");
          final int _cursorIndexOfProfileImage = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImage");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            final String _tmpOtp;
            if (_cursor.isNull(_cursorIndexOfOtp)) {
              _tmpOtp = null;
            } else {
              _tmpOtp = _cursor.getString(_cursorIndexOfOtp);
            }
            final boolean _tmpIsLoggedIn;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsLoggedIn);
            _tmpIsLoggedIn = _tmp != 0;
            final String _tmpQualification;
            if (_cursor.isNull(_cursorIndexOfQualification)) {
              _tmpQualification = null;
            } else {
              _tmpQualification = _cursor.getString(_cursorIndexOfQualification);
            }
            final String _tmpCollegeName;
            if (_cursor.isNull(_cursorIndexOfCollegeName)) {
              _tmpCollegeName = null;
            } else {
              _tmpCollegeName = _cursor.getString(_cursorIndexOfCollegeName);
            }
            final String _tmpPassingYear;
            if (_cursor.isNull(_cursorIndexOfPassingYear)) {
              _tmpPassingYear = null;
            } else {
              _tmpPassingYear = _cursor.getString(_cursorIndexOfPassingYear);
            }
            final String _tmpPercentage;
            if (_cursor.isNull(_cursorIndexOfPercentage)) {
              _tmpPercentage = null;
            } else {
              _tmpPercentage = _cursor.getString(_cursorIndexOfPercentage);
            }
            final String _tmpSkillInterest;
            if (_cursor.isNull(_cursorIndexOfSkillInterest)) {
              _tmpSkillInterest = null;
            } else {
              _tmpSkillInterest = _cursor.getString(_cursorIndexOfSkillInterest);
            }
            final int _tmpCompletedCourses;
            _tmpCompletedCourses = _cursor.getInt(_cursorIndexOfCompletedCourses);
            final int _tmpApplications;
            _tmpApplications = _cursor.getInt(_cursorIndexOfApplications);
            final String _tmpProfileImage;
            if (_cursor.isNull(_cursorIndexOfProfileImage)) {
              _tmpProfileImage = null;
            } else {
              _tmpProfileImage = _cursor.getString(_cursorIndexOfProfileImage);
            }
            _result = new UserEntity(_tmpId,_tmpName,_tmpEmail,_tmpPhone,_tmpDistrict,_tmpPassword,_tmpOtp,_tmpIsLoggedIn,_tmpQualification,_tmpCollegeName,_tmpPassingYear,_tmpPercentage,_tmpSkillInterest,_tmpCompletedCourses,_tmpApplications,_tmpProfileImage);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getLoggedInUser(final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE isLoggedIn = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfOtp = CursorUtil.getColumnIndexOrThrow(_cursor, "otp");
          final int _cursorIndexOfIsLoggedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isLoggedIn");
          final int _cursorIndexOfQualification = CursorUtil.getColumnIndexOrThrow(_cursor, "qualification");
          final int _cursorIndexOfCollegeName = CursorUtil.getColumnIndexOrThrow(_cursor, "collegeName");
          final int _cursorIndexOfPassingYear = CursorUtil.getColumnIndexOrThrow(_cursor, "passingYear");
          final int _cursorIndexOfPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "percentage");
          final int _cursorIndexOfSkillInterest = CursorUtil.getColumnIndexOrThrow(_cursor, "skillInterest");
          final int _cursorIndexOfCompletedCourses = CursorUtil.getColumnIndexOrThrow(_cursor, "completedCourses");
          final int _cursorIndexOfApplications = CursorUtil.getColumnIndexOrThrow(_cursor, "applications");
          final int _cursorIndexOfProfileImage = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImage");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            final String _tmpOtp;
            if (_cursor.isNull(_cursorIndexOfOtp)) {
              _tmpOtp = null;
            } else {
              _tmpOtp = _cursor.getString(_cursorIndexOfOtp);
            }
            final boolean _tmpIsLoggedIn;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsLoggedIn);
            _tmpIsLoggedIn = _tmp != 0;
            final String _tmpQualification;
            if (_cursor.isNull(_cursorIndexOfQualification)) {
              _tmpQualification = null;
            } else {
              _tmpQualification = _cursor.getString(_cursorIndexOfQualification);
            }
            final String _tmpCollegeName;
            if (_cursor.isNull(_cursorIndexOfCollegeName)) {
              _tmpCollegeName = null;
            } else {
              _tmpCollegeName = _cursor.getString(_cursorIndexOfCollegeName);
            }
            final String _tmpPassingYear;
            if (_cursor.isNull(_cursorIndexOfPassingYear)) {
              _tmpPassingYear = null;
            } else {
              _tmpPassingYear = _cursor.getString(_cursorIndexOfPassingYear);
            }
            final String _tmpPercentage;
            if (_cursor.isNull(_cursorIndexOfPercentage)) {
              _tmpPercentage = null;
            } else {
              _tmpPercentage = _cursor.getString(_cursorIndexOfPercentage);
            }
            final String _tmpSkillInterest;
            if (_cursor.isNull(_cursorIndexOfSkillInterest)) {
              _tmpSkillInterest = null;
            } else {
              _tmpSkillInterest = _cursor.getString(_cursorIndexOfSkillInterest);
            }
            final int _tmpCompletedCourses;
            _tmpCompletedCourses = _cursor.getInt(_cursorIndexOfCompletedCourses);
            final int _tmpApplications;
            _tmpApplications = _cursor.getInt(_cursorIndexOfApplications);
            final String _tmpProfileImage;
            if (_cursor.isNull(_cursorIndexOfProfileImage)) {
              _tmpProfileImage = null;
            } else {
              _tmpProfileImage = _cursor.getString(_cursorIndexOfProfileImage);
            }
            _result = new UserEntity(_tmpId,_tmpName,_tmpEmail,_tmpPhone,_tmpDistrict,_tmpPassword,_tmpOtp,_tmpIsLoggedIn,_tmpQualification,_tmpCollegeName,_tmpPassingYear,_tmpPercentage,_tmpSkillInterest,_tmpCompletedCourses,_tmpApplications,_tmpProfileImage);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<UserEntity> observeLoggedInUser() {
    final String _sql = "SELECT * FROM users WHERE isLoggedIn = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"users"}, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfOtp = CursorUtil.getColumnIndexOrThrow(_cursor, "otp");
          final int _cursorIndexOfIsLoggedIn = CursorUtil.getColumnIndexOrThrow(_cursor, "isLoggedIn");
          final int _cursorIndexOfQualification = CursorUtil.getColumnIndexOrThrow(_cursor, "qualification");
          final int _cursorIndexOfCollegeName = CursorUtil.getColumnIndexOrThrow(_cursor, "collegeName");
          final int _cursorIndexOfPassingYear = CursorUtil.getColumnIndexOrThrow(_cursor, "passingYear");
          final int _cursorIndexOfPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "percentage");
          final int _cursorIndexOfSkillInterest = CursorUtil.getColumnIndexOrThrow(_cursor, "skillInterest");
          final int _cursorIndexOfCompletedCourses = CursorUtil.getColumnIndexOrThrow(_cursor, "completedCourses");
          final int _cursorIndexOfApplications = CursorUtil.getColumnIndexOrThrow(_cursor, "applications");
          final int _cursorIndexOfProfileImage = CursorUtil.getColumnIndexOrThrow(_cursor, "profileImage");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            final String _tmpOtp;
            if (_cursor.isNull(_cursorIndexOfOtp)) {
              _tmpOtp = null;
            } else {
              _tmpOtp = _cursor.getString(_cursorIndexOfOtp);
            }
            final boolean _tmpIsLoggedIn;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsLoggedIn);
            _tmpIsLoggedIn = _tmp != 0;
            final String _tmpQualification;
            if (_cursor.isNull(_cursorIndexOfQualification)) {
              _tmpQualification = null;
            } else {
              _tmpQualification = _cursor.getString(_cursorIndexOfQualification);
            }
            final String _tmpCollegeName;
            if (_cursor.isNull(_cursorIndexOfCollegeName)) {
              _tmpCollegeName = null;
            } else {
              _tmpCollegeName = _cursor.getString(_cursorIndexOfCollegeName);
            }
            final String _tmpPassingYear;
            if (_cursor.isNull(_cursorIndexOfPassingYear)) {
              _tmpPassingYear = null;
            } else {
              _tmpPassingYear = _cursor.getString(_cursorIndexOfPassingYear);
            }
            final String _tmpPercentage;
            if (_cursor.isNull(_cursorIndexOfPercentage)) {
              _tmpPercentage = null;
            } else {
              _tmpPercentage = _cursor.getString(_cursorIndexOfPercentage);
            }
            final String _tmpSkillInterest;
            if (_cursor.isNull(_cursorIndexOfSkillInterest)) {
              _tmpSkillInterest = null;
            } else {
              _tmpSkillInterest = _cursor.getString(_cursorIndexOfSkillInterest);
            }
            final int _tmpCompletedCourses;
            _tmpCompletedCourses = _cursor.getInt(_cursorIndexOfCompletedCourses);
            final int _tmpApplications;
            _tmpApplications = _cursor.getInt(_cursorIndexOfApplications);
            final String _tmpProfileImage;
            if (_cursor.isNull(_cursorIndexOfProfileImage)) {
              _tmpProfileImage = null;
            } else {
              _tmpProfileImage = _cursor.getString(_cursorIndexOfProfileImage);
            }
            _result = new UserEntity(_tmpId,_tmpName,_tmpEmail,_tmpPhone,_tmpDistrict,_tmpPassword,_tmpOtp,_tmpIsLoggedIn,_tmpQualification,_tmpCollegeName,_tmpPassingYear,_tmpPercentage,_tmpSkillInterest,_tmpCompletedCourses,_tmpApplications,_tmpProfileImage);
          } else {
            _result = null;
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
