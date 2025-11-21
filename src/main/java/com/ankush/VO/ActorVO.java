package com.ankush.VO;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class ActorVO 
{
	  private Integer aid;
	  @NonNull
	  private String aname;
	  @NonNull
	  private String addrs;
	  @NonNull
	  private String category;
	  @NonNull
	  private Double renumeration;
}
