package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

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
 * Title: {@link BCcSlotMachinePanelEO}
 * </p>
 * <p>
 * Description: Slot machine panel EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.08.2017 10:54
 */
@Entity
@Table(name = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.SEQUENCE_NAME)
})
public class BCcSlotMachinePanelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.SLOT_MACHINE_PANEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.SLOT_MACHINE_PANEL_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.SLOT_MACHINE_PANEL_ID_NULLABLE, unique = true)
	private BCcDataId slotMachinePanelId;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.SLOT_MACHINE_BOX_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.SLOT_MACHINE_BOX_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.SLOT_MACHINE_BOX_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.SLOT_MACHINE_BOX_ID_NULLABLE)
	private BCcSlotMachineBoxEO slotMachineBox;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.BACKGROUND_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	private BCcImageEO backgroundImage;

	@Override
	protected Object getBusinessKey() {
		return getSlotMachinePanelId();
	}

	/**
	 * Getter for property 'slotMachinePanelId'.
	 *
	 * @return Value for property 'slotMachinePanelId'.
	 */
	public BCcDataId getSlotMachinePanelId() {
		return slotMachinePanelId;
	}

	/**
	 * Getter for property 'slotMachineBox'.
	 *
	 * @return Value for property 'slotMachineBox'.
	 */
	public BCcSlotMachineBoxEO getSlotMachineBox() {
		return slotMachineBox;
	}

	/**
	 * Setter for property 'slotMachineBox'.
	 *
	 * @param aSlotMachineBox Value to set for property 'slotMachineBox'.
	 */
	public void setSlotMachineBox(BCcSlotMachineBoxEO aSlotMachineBox) {
		slotMachineBox = aSlotMachineBox;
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
