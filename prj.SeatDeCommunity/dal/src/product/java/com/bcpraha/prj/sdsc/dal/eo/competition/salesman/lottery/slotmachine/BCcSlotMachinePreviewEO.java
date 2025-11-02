package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSlotMachinePreviewEO}
 * </p>
 * <p>
 * Description: Slot machine preview EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 31.10.2017 15:07
 */
@Entity
@Table(name = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.SEQUENCE_NAME)
})
public class BCcSlotMachinePreviewEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.SLOT_MACHINE_PREVIEW_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.SLOT_MACHINE_PREVIEW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.SLOT_MACHINE_PREVIEW_ID_NULLABLE, unique = true)
	private BCcDataId slotMachinePreviewId;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.LOTTERY_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	private BCcSlotMachinePeriodEO slotMachinePeriod;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.NEXT_SLOT_MACHINE_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.NEXT_SLOT_MACHINE_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.NEXT_SLOT_MACHINE_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.NEXT_SLOT_MACHINE_IMAGE_ID_NULLABLE)
	private BCcSlotMachineImageEO nextSlotMachineImage;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.CURRENT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.CURRENT_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.CURRENT_DATE_NULLABLE)
	private Date currentDate;

	@OneToMany(mappedBy = BCcgEntityMetadata.SLOT_MACHINE_PREVIEW_DRAW_EO.SLOT_MACHINE_PREVIEW, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcSlotMachinePreviewDrawEO> slotMachinePreviewDrawCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getSlotMachinePreviewId();
	}

	/**
	 * @return the identifier of the slot machine puzzle
	 */
	public BCcDataId getSlotMachinePreviewId() {
		return slotMachinePreviewId;
	}

	/**
	 * Getter for property 'slotMachinePeriod'.
	 *
	 * @return Value for property 'slotMachinePeriod'.
	 */
	public BCcSlotMachinePeriodEO getSlotMachinePeriod() {
		return slotMachinePeriod;
	}

	/**
	 * Setter for property 'slotMachinePeriod'.
	 *
	 * @param aSlotMachinePeriod Value to set for property 'slotMachinePeriod'.
	 */
	public void setSlotMachinePeriod(BCcSlotMachinePeriodEO aSlotMachinePeriod) {
		slotMachinePeriod = aSlotMachinePeriod;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * @return the next slot machine image
	 */
	public BCcSlotMachineImageEO getNextSlotMachineImage() {
		return nextSlotMachineImage;
	}

	/**
	 * @param aNextSlotMachineImage the next slot machine image
	 */
	public void setNextSlotMachineImage(BCcSlotMachineImageEO aNextSlotMachineImage) {
		nextSlotMachineImage = aNextSlotMachineImage;
	}

	/**
	 * @return the current date
	 */
	public Date getCurrentDate() {
		return currentDate;
	}

	/**
	 * @param aCurrentDate the current date
	 */
	public void setCurrentDate(Date aCurrentDate) {
		currentDate = aCurrentDate;
	}

	/**
	 * Getter for property 'slotMachinePreviewDrawCollection'.
	 *
	 * @return Value for property 'slotMachinePreviewDrawCollection'.
	 */
	public Collection<BCcSlotMachinePreviewDrawEO> getSlotMachinePreviewDrawCollection() {
		return slotMachinePreviewDrawCollection;
	}
}
