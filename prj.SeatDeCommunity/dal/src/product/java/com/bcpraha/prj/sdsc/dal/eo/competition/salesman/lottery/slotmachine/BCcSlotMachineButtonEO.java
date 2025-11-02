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
 * Title: {@link BCcSlotMachineButtonEO}
 * </p>
 * <p>
 * Description: Slot machine button EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.08.2017 10:53
 */
@Entity
@Table(name = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.SEQUENCE_NAME)
})
public class BCcSlotMachineButtonEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.SLOT_MACHINE_BUTTON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.SLOT_MACHINE_BUTTON_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.SLOT_MACHINE_BUTTON_ID_NULLABLE, unique = true)
	private BCcDataId slotMachineButtonId;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.X_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.X_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.X_NULLABLE)
	private Integer x;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.Y_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.Y_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.Y_NULLABLE)
	private Integer y;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.ENABLED_BUTTON_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.ENABLED_BUTTON_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.ENABLED_BUTTON_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.ENABLED_BUTTON_IMAGE_ID_NULLABLE)
	private BCcImageEO enabledButtonImage;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.DISABLED_BUTTON_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.DISABLED_BUTTON_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.DISABLED_BUTTON_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.DISABLED_BUTTON_IMAGE_ID_NULLABLE)
	private BCcImageEO disabledButtonImage;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.PRESSED_BUTTON_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.PRESSED_BUTTON_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.PRESSED_BUTTON_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BUTTON_ENTITY.PRESSED_BUTTON_IMAGE_ID_NULLABLE)
	private BCcImageEO pressedButtonImage;

	@Override
	protected Object getBusinessKey() {
		return getSlotMachineButtonId();
	}

	/**
	 * @return the identifier of the slot machine button
	 */
	public BCcDataId getSlotMachineButtonId() {
		return slotMachineButtonId;
	}

	/**
	 * Getter for property 'x'.
	 *
	 * @return Value for property 'x'.
	 */
	public Integer getX() {
		return x;
	}

	/**
	 * Setter for property 'x'.
	 *
	 * @param aX Value to set for property 'x'.
	 */
	public void setX(Integer aX) {
		x = aX;
	}

	/**
	 * Getter for property 'y'.
	 *
	 * @return Value for property 'y'.
	 */
	public Integer getY() {
		return y;
	}

	/**
	 * Setter for property 'y'.
	 *
	 * @param aY Value to set for property 'y'.
	 */
	public void setY(Integer aY) {
		y = aY;
	}

	/**
	 * @return the enabledButtonImage
	 */
	public BCcImageEO getEnabledButtonImage() {
		return enabledButtonImage;
	}

	/**
	 * @param aEnabledButtonImage the enabledButtonImage to set
	 */
	public void setEnabledButtonImage(BCcImageEO aEnabledButtonImage) {
		enabledButtonImage = aEnabledButtonImage;
	}

	/**
	 * @return the disabledButtonImage
	 */
	public BCcImageEO getDisabledButtonImage() {
		return disabledButtonImage;
	}

	/**
	 * @param aDisabledButtonImage the disabledButtonImage to set
	 */
	public void setDisabledButtonImage(BCcImageEO aDisabledButtonImage) {
		disabledButtonImage = aDisabledButtonImage;
	}

	/**
	 * @return the pressedButtonImage
	 */
	public BCcImageEO getPressedButtonImage() {
		return pressedButtonImage;
	}

	/**
	 * @param aPressedButtonImage the pressedButtonImage to set
	 */
	public void setPressedButtonImage(BCcImageEO aPressedButtonImage) {
		pressedButtonImage = aPressedButtonImage;
	}

}
