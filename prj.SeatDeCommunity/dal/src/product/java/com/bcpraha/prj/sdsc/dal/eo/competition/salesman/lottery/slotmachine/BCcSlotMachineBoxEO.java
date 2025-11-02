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
 * Title: {@link BCcSlotMachineBoxEO}
 * </p>
 * <p>
 * Description: Slot machine box EO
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
@Table(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.SEQUENCE_NAME)
})
public class BCcSlotMachineBoxEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.SLOT_MACHINE_BOX_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.SLOT_MACHINE_BOX_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.SLOT_MACHINE_BOX_ID_NULLABLE, unique = true)
	private BCcDataId slotMachineBoxId;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.X_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.X_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.X_NULLABLE)
	private Integer x;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.Y_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.Y_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.Y_NULLABLE)
	private Integer y;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.BACKGROUND_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	private BCcImageEO backgroundImage;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.START_DELAY_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.START_DELAY_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.START_DELAY_NULLABLE)
	private Integer startDelay;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_X_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_X_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_X_NULLABLE)
	private Integer leverX;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_Y_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_Y_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_Y_NULLABLE)
	private Integer leverY;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_IMAGE_ID_NULLABLE)
	private BCcImageEO leverImage;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_ANIMATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_ANIMATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_ANIMATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_ANIMATION_ID_NULLABLE)
	private BCcImageEO leverAnimation;

	@OrderBy(BCcgEntityMetadata.SLOT_MACHINE_IMAGE_EO.SORT_ORDER)
	@OneToMany(mappedBy = BCcgEntityMetadata.SLOT_MACHINE_IMAGE_EO.SLOT_MACHINE_BOX, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcSlotMachineImageEO> slotMachineImageCollection = new ArrayList<>();

	/**
	 * {@inheritDoc}
	 */
	@Override
	protected Object getBusinessKey() {
		return getSlotMachineBoxId();
	}

	/**
	 * Getter for property 'slotMachineBoxId'.
	 *
	 * @return Value for property 'slotMachineBoxId'.
	 */
	public BCcDataId getSlotMachineBoxId() {
		return slotMachineBoxId;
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
	 * Getter for property 'startDelay'.
	 *
	 * @return Value for property 'startDelay'.
	 */
	public Integer getStartDelay() {
		return startDelay;
	}

	/**
	 * Setter for property 'startDelay'.
	 *
	 * @param aStartDelay Value to set for property 'startDelay'.
	 */
	public void setStartDelay(Integer aStartDelay) {
		startDelay = aStartDelay;
	}

	/**
	 * Getter for property 'leverX'.
	 *
	 * @return Value for property 'leverX'.
	 */
	public Integer getLeverX() {
		return leverX;
	}

	/**
	 * Setter for property 'leverX'.
	 *
	 * @param aLeverX Value to set for property 'leverX'.
	 */
	public void setLeverX(Integer aLeverX) {
		leverX = aLeverX;
	}

	/**
	 * Getter for property 'leverY'.
	 *
	 * @return Value for property 'leverY'.
	 */
	public Integer getLeverY() {
		return leverY;
	}

	/**
	 * Setter for property 'leverY'.
	 *
	 * @param aLeverY Value to set for property 'leverY'.
	 */
	public void setLeverY(Integer aLeverY) {
		leverY = aLeverY;
	}

	/**
	 * Getter for property 'leverImage'.
	 *
	 * @return Value for property 'leverImage'.
	 */
	public BCcImageEO getLeverImage() {
		return leverImage;
	}

	/**
	 * Setter for property 'leverImage'.
	 *
	 * @param aLeverImage Value to set for property 'leverImage'.
	 */
	public void setLeverImage(BCcImageEO aLeverImage) {
		leverImage = aLeverImage;
	}

	/**
	 * Getter for property 'leverAnimation'.
	 *
	 * @return Value for property 'leverAnimation'.
	 */
	public BCcImageEO getLeverAnimation() {
		return leverAnimation;
	}

	/**
	 * Setter for property 'leverAnimation'.
	 *
	 * @param aLeverAnimation Value to set for property 'leverAnimation'.
	 */
	public void setLeverAnimation(BCcImageEO aLeverAnimation) {
		leverAnimation = aLeverAnimation;
	}

	/**
	 * Getter for property 'slotMachineImageCollection'.
	 *
	 * @return Value for property 'slotMachineImageCollection'.
	 */
	public Collection<BCcSlotMachineImageEO> getSlotMachineImageCollection() {
		return slotMachineImageCollection;
	}
}
