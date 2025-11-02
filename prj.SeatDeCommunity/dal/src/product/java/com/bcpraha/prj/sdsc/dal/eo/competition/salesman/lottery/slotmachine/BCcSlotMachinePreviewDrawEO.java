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
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSlotMachinePreviewDrawEO}
 * </p>
 * <p>
 * Description: Slot machine preview draw EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 31.10.2012 15:22:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.SEQUENCE_NAME)
})
public class BCcSlotMachinePreviewDrawEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.SLOT_MACHINE_PREVIEW_DRAW_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.SLOT_MACHINE_PREVIEW_DRAW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.SLOT_MACHINE_PREVIEW_DRAW_ID_NULLABLE, unique = true)
	private BCcDataId slotMachinePreviewDrawId;

	@Nullable(BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.SLOT_MACHINE_PREVIEW_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.SLOT_MACHINE_PREVIEW_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.SLOT_MACHINE_PREVIEW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.SLOT_MACHINE_PREVIEW_ID_NULLABLE)
	private BCcSlotMachinePreviewEO slotMachinePreview;

	@Nullable(BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	private BCcLotteryPrizeCategoryEO lotteryPrizeCategory;

	@Nullable(BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.LOTTERY_PRIZE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.LOTTERY_PRIZE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.LOTTERY_PRIZE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.LOTTERY_PRIZE_ID_NULLABLE)
	private BCcLotteryPrizeEO lotteryPrize;

	@Column(name = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.NO_PRIZE_FIELD_NAME, nullable = BCcgMetadata.DSC_SM_PREVIEW_DRAW_ENTITY.NO_PRIZE_NULLABLE)
	private boolean noPrize;

	/**
	 * Constructs {@link BCcSlotMachinePreviewDrawEO}
	 */
	public BCcSlotMachinePreviewDrawEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSlotMachinePreviewDrawId();
	}

	/**
	 * @return the trophyDrawId
	 */
	public BCcDataId getSlotMachinePreviewDrawId() {
		return slotMachinePreviewDrawId;
	}

	/**
	 * @return the slotMachinePreview
	 */
	public BCcSlotMachinePreviewEO getSlotMachinePreview() {
		return slotMachinePreview;
	}

	/**
	 * @param aSlotMachinePreview the slotMachinePreview to set
	 */
	public void setSlotMachinePreview(BCcSlotMachinePreviewEO aSlotMachinePreview) {
		slotMachinePreview = aSlotMachinePreview;
	}

	/**
	 * @return identifier of the slot machine preview
	 */
	public BCcDataId getSlotMachinePreviewId() {
		if (slotMachinePreview == null) {
			return null;
		}
		else {
			return slotMachinePreview.getSlotMachinePreviewId();
		}
	}

	/**
	 * @return the lotteryPrizeCategory
	 */
	public BCcLotteryPrizeCategoryEO getLotteryPrizeCategory() {
		return lotteryPrizeCategory;
	}

	/**
	 * @param aLotteryPrizeCategory the lotteryPrizeCategory to set
	 */
	public void setLotteryPrizeCategory(BCcLotteryPrizeCategoryEO aLotteryPrizeCategory) {
		lotteryPrizeCategory = aLotteryPrizeCategory;
	}

	/**
	 * @return the lotteryPrize
	 */
	public BCcLotteryPrizeEO getLotteryPrize() {
		return lotteryPrize;
	}

	/**
	 * @param aLotteryPrize the lotteryPrize to set
	 */
	public void setLotteryPrize(BCcLotteryPrizeEO aLotteryPrize) {
		lotteryPrize = aLotteryPrize;
	}

	/**
	 * @return the identifier of the lotteryPrize
	 */
	public BCcDataId getLotteryPrizeId() {
		if (lotteryPrize == null) {
			return null;
		}
		else {
			return lotteryPrize.getLotteryPrizeId();
		}
	}

	/**
	 * @return the noPrize
	 */
	public boolean isNoPrize() {
		return noPrize;
	}

	/**
	 * @param aNoPrize the noPrize to set
	 */
	public void setNoPrize(boolean aNoPrize) {
		noPrize = aNoPrize;
	}

}
