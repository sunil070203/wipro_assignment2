import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sun.tools.javac.util.List;
import com.sunil.example.repo.CollegeRepository;
import com.sunil.student.entities.College;

@Service
public class CollegeServiceImpl implements CollegeService {
 
	@Autowired
	private CollegeRepository collegeRepository;
 
	@Override
	public List<College> getAll() {
		
		return collegeRepository.findAll();
	}
 
	@Override
	public void save(College college) {
		collegeRepository.save(college);
		
	}
}