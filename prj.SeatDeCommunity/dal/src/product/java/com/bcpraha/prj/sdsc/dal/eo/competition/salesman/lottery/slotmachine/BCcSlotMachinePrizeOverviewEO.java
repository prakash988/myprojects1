package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSlotMachinePrizeOverviewEO}
 * </p>
 * <p>
 * Description: Slot machine prize overview EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.08.2017 10:57
 */
@Entity
@Table(name = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SEQUENCE_NAME)
})
public class BCcSlotMachinePrizeOverviewEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SLOT_MACHINE_PRIZE_OVERVIEW_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SLOT_MACHINE_PRIZE_OVERVIEW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SLOT_MACHINE_PRIZE_OVERVIEW_ID_NULLABLE, unique = true)
	private BCcDataId slotMachinePrizeOverviewId;

	@Nullable(BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.TITLE_LENGTH)
	@Column(name = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.TITLE_FIELD_NAME, nullable = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.TITLE_NULLABLE, length = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.TITLE_LENGTH)
	private String title;

	@Nullable(BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SUBTITLE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SUBTITLE_LENGTH)
	@Column(name = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SUBTITLE_FIELD_NAME, nullable = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SUBTITLE_NULLABLE, length = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.SUBTITLE_LENGTH)
	private String subTitle;

	@Nullable(BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.DESCRIPTION_LENGTH)
	private String description;

	@Nullable(BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	private BCcImageEO backgroundImage;

	@Override
	protected Object getBusinessKey() {
		return getSlotMachinePrizeOverviewId();
	}

	/**
	 * Getter for property 'slotMachinePrizeOverviewId'.
	 *
	 * @return Value for property 'slotMachinePrizeOverviewId'.
	 */
	public BCcDataId getSlotMachinePrizeOverviewId() {
		return slotMachinePrizeOverviewId;
	}

	/**
	 * Getter for property 'title'.
	 *
	 * @return Value for property 'title'.
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Setter for property 'title'.
	 *
	 * @param aTitle Value to set for property 'title'.
	 */
	public void setTitle(String aTitle) {
		title = aTitle;
	}

	/**
	 * Getter for property 'subTitle'.
	 *
	 * @return Value for property 'subTitle'.
	 */
	public String getSubTitle() {
		return subTitle;
	}

	/**
	 * Setter for property 'subTitle'.
	 *
	 * @param aSubTitle Value to set for property 'subTitle'.
	 */
	public void setSubTitle(String aSubTitle) {
		subTitle = aSubTitle;
	}

	/**
	 * Getter for property 'description'.
	 *
	 * @return Value for property 'description'.
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Setter for property 'description'.
	 *
	 * @param aDescription Value to set for property 'description'.
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	/**
	 * Getter for property 'backgroundImage'.
	 *
	 * @return Value for property 'backgroundImage'.
	 */
	public BCcImageEO getBackgroundImage() {
		return backgroundImage;
	}

	/**
	 * Setter for property 'backgroundImage'.
	 *
	 * @param aBackgroundImage Value to set for property 'backgroundImage'.
	 */
	public void setBackgroundImage(BCcImageEO aBackgroundImage) {
		backgroundImage = aBackgroundImage;
	}
}
