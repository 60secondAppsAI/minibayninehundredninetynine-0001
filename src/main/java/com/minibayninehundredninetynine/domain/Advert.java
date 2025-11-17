package com.minibayninehundredninetynine.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="adverts")
@Getter @Setter @NoArgsConstructor
public class Advert {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="advert_id")
	private Integer advertId;
    
  	@Column(name="creation_date")
	private Date creationDate;
    
  	@Column(name="end_date")
	private Date endDate;
    

}
