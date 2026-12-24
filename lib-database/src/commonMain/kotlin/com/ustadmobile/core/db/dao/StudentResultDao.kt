package com.ustadmobile.core.db.dao

import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ustadmobile.lib.db.composites.StudentResultAndCourseBlockSourcedId
import com.ustadmobile.lib.db.entities.StudentResult

abstract class StudentResultDao {

    @Insert
    abstract suspend fun insertListAsync(list: List<StudentResult>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun upsertAsync(studentResult: StudentResult)


    @Query("""
        SELECT StudentResult.*,
               CourseBlock.cbSourcedId AS cbSourcedId
          FROM StudentResult
               LEFT JOIN CourseBlock
                         ON StudentResult.srCourseBlockUid = CourseBlock.cbUid 
         WHERE StudentResult.srClazzUid = :clazzUid
           AND StudentResult.srStudentPersonUid = :studentPersonUid
           AND :accountPersonUid = :accountPersonUid
    """)
    abstract suspend fun findByClazzAndStudent(
        clazzUid: Long,
        studentPersonUid: Long,
        accountPersonUid: Long
    ): List<StudentResultAndCourseBlockSourcedId>

    @Query("""
        SELECT COALESCE(
               (SELECT StudentResult.srUid  
                  FROM StudentResult 
                 WHERE srSourcedId = :sourcedId), 0)
    """)
    abstract suspend fun findUidBySourcedId(sourcedId: String): Long


    @Query("""
        SELECT EXISTS(
               SELECT StudentResult.srUid
                 FROM StudentResult
                WHERE StudentResult.srUid = :srUid)
    """)

    abstract suspend fun existsByUid(srUid: Long): Boolean


}