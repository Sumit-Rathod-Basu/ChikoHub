package messageApp.MessageAppDemo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import messageApp.MessageAppDemo.Model.FrendRequest;

public interface Friendrequest extends JpaRepository<FrendRequest,Integer> {

}
