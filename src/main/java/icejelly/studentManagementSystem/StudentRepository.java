package icejelly.studentManagementSystem;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StudentRepository {
  @Select("SELECT * FROM student WHERE name = #{name}")
  Student searchByName(String name);

  @Select("SELECT * FROM student WHERE name = #{name} AND password = #{password}")
  Student login(String name, String password);
}
