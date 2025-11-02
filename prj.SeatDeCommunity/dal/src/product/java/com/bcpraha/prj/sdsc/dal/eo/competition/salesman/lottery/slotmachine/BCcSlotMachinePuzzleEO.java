package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSlotMachinePuzzleEO}
 * </p>
 * <p>
 * Description: Slot machine puzzle EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.08.2017 10:56
 */
@Entity
@Table(name = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.SEQUENCE_NAME)
})
public class BCcSlotMachinePuzzleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.SLOT_MACHINE_PUZZLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.SLOT_MACHINE_PUZZLE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.SLOT_MACHINE_PUZZLE_ID_NULLABLE, unique = true)
	private BCcDataId slotMachinePuzzleId;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.SLOT_MACHINE_OVERVIEW_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.SLOT_MACHINE_OVERVIEW_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.SLOT_MACHINE_OVERVIEW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.SLOT_MACHINE_OVERVIEW_ID_NULLABLE)
	private BCcSlotMachineOverviewEO slotMachineOverview;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.TITLE_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.TITLE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.TITLE_NULLABLE)
	private String title;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_SINCE_NULLABLE)
	private Date activeSince;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_IMAGE_ID_NULLABLE)
	private BCcImageEO activeImage;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.DEFAULT_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.DEFAULT_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.DEFAULT_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.DEFAULT_IMAGE_ID_NULLABLE)
	private BCcImageEO defaultImage;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.PUZZLE_POSITION_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.PUZZLE_POSITION_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.PUZZLE_POSITION_NULLABLE)
	private Integer puzzlePosition;

	@Override
	protected Object getBusinessKey() {
		return getSlotMachinePuzzleId();
	}

	/**
	 * @return the identifier of the slot machine puzzle
	 */
	public BCcDataId getSlotMachinePuzzleId() {
		return slotMachinePuzzleId;
	}

	/**
	 * Getter for property 'slotMachineOverview'.
	 *
	 * @return Value for property 'slotMachineOverview'.
	 */
	public BCcSlotMachineOverviewEO getSlotMachineOverview() {
		return slotMachineOverview;
	}

	/**
	 * Setter for property 'slotMachineOverview'.
	 *
	 * @param aSlotMachineOverview Value to set for property 'slotMachineOverview'.
	 */
	public void setSlotMachineOverview(BCcSlotMachineOverviewEO aSlotMachineOverview) {
		slotMachineOverview = aSlotMachineOverview;
	}

	/**
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @param aTitle the title
	 */
	public void setTitle(String aTitle) {
		title = aTitle;
	}

	/**
	 * Getter for property 'activeSince'.
	 *
	 * @return Value for property 'activeSince'.
	 */
	public Date getActiveSince() {
		return activeSince;
	}

	/**
	 * Setter for property 'activeSince'.
	 *
	 * @param aActiveSince Value to set for property 'activeSince'.
	 */
	public void setActiveSince(Date aActiveSince) {
		activeSince = aActiveSince;
	}

	/**
	 * Getter for property 'activeImage'.
	 *
	 * @return Value for property 'activeImage'.
	 */
	public BCcImageEO getActiveImage() {
		return activeImage;
	}

	/**
	 * Setter for property 'activeImage'.
	 *
	 * @param aActiveImage Value to set for property 'activeImage'.
	 */
	public void setActiveImage(BCcImageEO aActiveImage) {
		activeImage = aActiveImage;
	}

	/**
	 * Getter for property 'defaultImage'.
	 *
	 * @return Value for property 'defaultImage'.
	 */
	public BCcImageEO getDefaultImage() {
		return defaultImage;
	}

	/**
	 * Setter for property 'defaultImage'.
	 *
	 * @param aDefaultImage Value to set for property 'defaultImage'.
	 */
	public void setDefaultImage(BCcImageEO aDefaultImage) {
		defaultImage = aDefaultImage;
	}

	/**
	 * @return the puzzle position
	 */
	public Integer getPuzzlePosition() {
		return puzzlePosition;
	}

	/**
	 * Setter for property 'puzzlePosition'.
	 *
	 * @param aPuzzlePosition Value to set for property 'puzzlePosition'.
	 */
	public void setPuzzlePosition(Integer aPuzzlePosition) {
		puzzlePosition = aPuzzlePosition;
	}

}
