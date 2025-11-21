package com.ankush.service;

import java.util.List;

import com.ankush.VO.ActorVO;

public interface IActorMgmtService {

	public List<ActorVO> showAllActorDetails();
	public String saveActor(ActorVO actorVO);
	public ActorVO showActorById(Integer id);
	public String editActor(ActorVO actorVO);
	public String deleteById(Integer aid);
}
