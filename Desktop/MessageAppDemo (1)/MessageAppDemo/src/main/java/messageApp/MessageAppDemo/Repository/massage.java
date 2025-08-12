package messageApp.MessageAppDemo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import messageApp.MessageAppDemo.Model.Massage;

public interface massage  extends JpaRepository<Massage,Integer> {

}
