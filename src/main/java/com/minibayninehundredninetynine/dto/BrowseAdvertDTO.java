package com.minibayninehundredninetynine.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAdvertDTO {

	private Integer ownerId;

	private Integer advertId;

	private Integer advertStatus;
	
	private Integer nextOrPrevious;
}

