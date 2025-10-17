package com.leiyu.dao;

import com.leiyu.po.User;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.Reader;
import java.util.List;

// 去掉接口，直接用实体类实现数据操作
public class LoginDao {
    // 全局唯一的SqlSessionFactory（复用原有初始化逻辑）
    private static SqlSessionFactory sqlSessionFactory;

    // 静态初始化：加载MyBatis配置（与原有LoginServlet初始化逻辑一致）
    static {
        try {
            Reader reader = Resources.getResourceAsReader("mybatis-config.xml");
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("MyBatis初始化失败", e);
        }
    }

    // 1. 原有登录校验方法（不变）
    public boolean logincheck(String username, String password) {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            // 直接执行UserMapper.xml中的logincheck SQL（指定statement ID）
            User user = sqlSession.selectOne("com.leiyu.mapper.UserMapper.logincheck",
                    new User(username, password));
            return user != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. 新增用户（直接执行insert SQL）
    public boolean insertUser(User user) {
        try (SqlSession sqlSession = sqlSessionFactory.openSession(true)) { // 自动提交事务
            // 执行UserMapper中的insertUser SQL
            sqlSession.insert("com.leiyu.mapper.UserMapper.insertUser", user);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. 删除用户（根据ID）
    public boolean deleteUserById(Integer id) {
        try (SqlSession sqlSession = sqlSessionFactory.openSession(true)) {
            // 执行UserMapper中的deleteUserById SQL
            sqlSession.delete("com.leiyu.mapper.UserMapper.deleteUserById", id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. 更新用户
    public boolean updateUser(User user) {
        try (SqlSession sqlSession = sqlSessionFactory.openSession(true)) {
            // 执行UserMapper中的updateUser SQL
            sqlSession.update("com.leiyu.mapper.UserMapper.updateUser", user);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 5. 根据ID查询用户（回显编辑数据）
    public User selectUserById(Integer id) {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            // 执行UserMapper中的selectUserById SQL
            return sqlSession.selectOne("com.leiyu.mapper.UserMapper.selectUserById", id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 6. 根据用户名查询用户（校验唯一性）
    public User selectUserByUsername(String username) {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            // 执行UserMapper中的selectUserByUsername SQL
            return sqlSession.selectOne("com.leiyu.mapper.UserMapper.selectUserByUsername", username);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 7. 分页查询用户列表
    public List<User> selectUserList(String keyword, Integer start, Integer pageSize) {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            // 封装查询参数（MyBatis支持用HashMap传多参数）
            java.util.HashMap<String, Object> params = new java.util.HashMap<>();
            params.put("keyword", keyword);
            params.put("start", start);
            params.put("pageSize", pageSize);
            // 执行UserMapper中的selectUserList SQL
            return sqlSession.selectList("com.leiyu.mapper.UserMapper.selectUserList", params);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 8. 查询用户总数（分页计算用）
    public int selectUserCount(String keyword) {
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            // 执行UserMapper中的selectUserCount SQL
            Integer count = sqlSession.selectOne("com.leiyu.mapper.UserMapper.selectUserCount", keyword);
            return count == null ? 0 : count;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}