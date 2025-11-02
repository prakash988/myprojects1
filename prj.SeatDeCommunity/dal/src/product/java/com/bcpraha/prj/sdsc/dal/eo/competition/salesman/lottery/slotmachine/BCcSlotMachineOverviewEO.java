package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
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
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSlotMachineOverviewEO}
 * </p>
 * <p>
 * Description: Slot machine overview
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
@Table(name = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.SEQUENCE_NAME)
})
public class BCcSlotMachineOverviewEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.SLOT_MACHINE_OVERVIEW_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.SLOT_MACHINE_OVERVIEW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.SLOT_MACHINE_OVERVIEW_ID_NULLABLE, unique = true)
	private BCcDataId slotMachineOverviewId;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.TITLE_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.TITLE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.TITLE_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.TITLE_LENGTH)
	private String title;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	private BCcImageEO backgroundImage;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.IS_PUZZLE_ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.IS_PUZZLE_ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.IS_PUZZLE_ACTIVE_NULLABLE)
	private boolean isPuzzleActive;

	@OrderBy(BCcgEntityMetadata.SLOT_MACHINE_PUZZLE_EO.PUZZLE_POSITION)
	@OneToMany(mappedBy = BCcgEntityMetadata.SLOT_MACHINE_PUZZLE_EO.SLOT_MACHINE_OVERVIEW, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcSlotMachinePuzzleEO> slotMachinePuzzleCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getSlotMachineOverviewId();
	}

	/**
	 * Getter for property 'slotMachineOverviewId'.
	 *
	 * @return Value for property 'slotMachineOverviewId'.
	 */
	public BCcDataId getSlotMachineOverviewId() {
		return slotMachineOverviewId;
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

	/**
	 * @return the puzzle activity flag
	 */
	public boolean isPuzzleActive() {
		return isPuzzleActive;
	}

	/**
	 * @param aPuzzleActive the puzzle activity flag
	 */
	public void setPuzzleActive(boolean aPuzzleActive) {
		isPuzzleActive = aPuzzleActive;
	}

	/**
	 * Getter for property 'slotMachinePuzzleCollection'.
	 *
	 * @return Value for property 'slotMachinePuzzleCollection'.
	 */
	public Collection<BCcSlotMachinePuzzleEO> getSlotMachinePuzzleCollection() {
		return slotMachinePuzzleCollection;
	}
}
