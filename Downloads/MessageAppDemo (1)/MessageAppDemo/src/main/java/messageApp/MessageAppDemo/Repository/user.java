package messageApp.MessageAppDemo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import messageApp.MessageAppDemo.Model.User;

public interface user extends JpaRepository<User,Integer>{

}
