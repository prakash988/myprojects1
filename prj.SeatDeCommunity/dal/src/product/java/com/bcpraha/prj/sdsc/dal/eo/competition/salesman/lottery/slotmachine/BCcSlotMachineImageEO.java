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
import com.bcpraha.prj.sdsc.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSlotMachineImageEO}
 * </p>
 * <p>
 * Description: Slot machine image EO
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
@Table(name = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcSlotMachineImageEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SLOT_MACHINE_IMAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SLOT_MACHINE_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SLOT_MACHINE_IMAGE_ID_NULLABLE, unique = true)
	private BCcDataId slotMachineImageId;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SLOT_MACHINE_BOX_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SLOT_MACHINE_BOX_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SLOT_MACHINE_BOX_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SLOT_MACHINE_BOX_ID_NULLABLE)
	private BCcSlotMachineBoxEO slotMachineBox;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	private BCcImageEO image;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.TITLE_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.TITLE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.TITLE_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.TITLE_LENGTH)
	private String title;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	private BCcLotteryPrizeCategoryEO lotteryPrizeCategory;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_IMAGE_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Override
	protected Object getBusinessKey() {
		return getSlotMachineImageId();
	}

	/**
	 * Getter for property 'slotMachineImageId'.
	 *
	 * @return Value for property 'slotMachineImageId'.
	 */
	public BCcDataId getSlotMachineImageId() {
		return slotMachineImageId;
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
	 * Getter for property 'image'.
	 *
	 * @return Value for property 'image'.
	 */
	public BCcImageEO getImage() {
		return image;
	}

	/**
	 * Setter for property 'image'.
	 *
	 * @param aImage Value to set for property 'image'.
	 */
	public void setImage(BCcImageEO aImage) {
		image = aImage;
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
	 * Getter for property 'lotteryPrizeCategory'.
	 *
	 * @return Value for property 'lotteryPrizeCategory'.
	 */
	public BCcLotteryPrizeCategoryEO getLotteryPrizeCategory() {
		return lotteryPrizeCategory;
	}

	/**
	 * Setter for property 'lotteryPrizeCategory'.
	 *
	 * @param aLotteryPrizeCategory Value to set for property 'lotteryPrizeCategory'.
	 */
	public void setLotteryPrizeCategory(BCcLotteryPrizeCategoryEO aLotteryPrizeCategory) {
		lotteryPrizeCategory = aLotteryPrizeCategory;
	}

	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Setter for property 'sortOrder'.
	 *
	 * @param aSortOrder Value to set for property 'sortOrder'.
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

}
