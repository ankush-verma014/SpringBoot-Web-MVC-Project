package com.ankush.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ankush.Model.ActorEntity;

public interface IActorRepository extends JpaRepository<ActorEntity, Integer> {

}
