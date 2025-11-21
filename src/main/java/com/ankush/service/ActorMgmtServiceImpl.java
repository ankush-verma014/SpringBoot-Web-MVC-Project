package com.ankush.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ankush.Model.ActorEntity;
import com.ankush.VO.ActorVO;
import com.ankush.error.ActorNotFoundException;
import com.ankush.repository.IActorRepository;

@Service
public class ActorMgmtServiceImpl implements IActorMgmtService {

	@Autowired
	private IActorRepository actorRepo;
	
	@Override
	public List<ActorVO> showAllActorDetails() {
         //use Repo
		List<ActorEntity> listEntity = actorRepo.findAll();
		// convert List<ActorEntity> to List<ActorVo>
		List<ActorVO> listVO = new ArrayList<ActorVO>();
	    listEntity.forEach(entity->
	    {
	    	ActorVO vo = new ActorVO();
	    	BeanUtils.copyProperties(entity, vo);
	    	listVO.add(vo);
	    });
		return listVO;
	}

	@Override
	public String saveActor(ActorVO actorVO) {
		//convert VO to Entity
		ActorEntity entity = new ActorEntity();
		BeanUtils.copyProperties(actorVO, entity);
		entity.setCreatedBy(System.getProperty("user.name"));
		//use repo
		int idval = actorRepo.save(entity).getAid();
		return "Actor Object is saved with the id value "+idval;
	}

	@Override
	public ActorVO showActorById(Integer id) {
		//load the object 
		ActorEntity actorEntity =  actorRepo.findById(id).orElseThrow(()-> new ActorNotFoundException("Invalid actor Id"));
		//convert entity object to VO object
		ActorVO actorVO = new ActorVO();
		BeanUtils.copyProperties(actorEntity, actorVO);
		return actorVO;
	}

	@Override
	public String editActor(ActorVO actorVO) {
		//Load the Object
		ActorEntity actorEntity = actorRepo.findById(actorVO.getAid()).orElseThrow(()-> new IllegalArgumentException("Invalid id"));
		//Convert VO to Entity
		BeanUtils.copyProperties(actorVO, actorEntity);
		actorEntity.setUpdatedBy(System.getProperty("user.name"));
		//use Repo
		int idval = actorRepo.save(actorEntity).getAid();
		return "Actor is updated "+idval;
	}

	@Override
	public String deleteById(Integer aid) {
		//Load Object
		actorRepo.findById(aid).orElseThrow(()-> new IllegalArgumentException("Invalid Id"));
		//use Repo
		actorRepo.deleteById(aid);
		//reidrect the request
		return aid+" id is deleted";
	}

}
