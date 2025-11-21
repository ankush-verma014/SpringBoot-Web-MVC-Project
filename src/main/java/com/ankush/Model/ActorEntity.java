package com.ankush.Model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="Actors_Data")
@Data
//@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
public class ActorEntity
{
	//Data properties
  @Id
  @SequenceGenerator(name="gen1",sequenceName = "AID_SEQ",initialValue = 100, allocationSize = 1)
  @GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
  private Integer aid;
  
  @Column(length = 30)
  @NonNull
  private String aname;
  @Column(length = 30)
  @NonNull
  private String addrs;
  @Column(length = 30)
  @NonNull
  private String category;
  @NonNull
  private Double renumeration;
  
  //meta Data properties
  @Version
  private Integer updateCount;
  @CreationTimestamp
  private LocalDateTime createdOn;
  @UpdateTimestamp
  private LocalDateTime updateOn;
  @Column(length = 30)
  private String createdBy;
  @Column(length = 30)
  private String updatedBy;
  @Column(length = 30)
  private String active_SW="active";
  
}
