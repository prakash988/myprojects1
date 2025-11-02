package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLotterySaleEvaluationEO}
 * </p>
 * <p>
 * Description: Lottery sale evaluation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 10.09.2012 14:24:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.SEQUENCE_NAME)
})
public class BCcLotterySaleEvaluationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.LOTTERY_SALE_EVALUATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.LOTTERY_SALE_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.LOTTERY_SALE_EVALUATION_ID_NULLABLE, unique = true)
	private BCcDataId lotterySaleEvaluationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.LOTTERY_SE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.LOTTERY_SE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.LOTTERY_SE_GROUP_ID_NULLABLE)
	private BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroup;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_NULLABLE)
	private BCcSaleEvaluationEO saleEvaluation;

	@Column(name = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.COINS_NULLABLE)
	private Integer coins;

	@Column(name = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_SALE_EVALUATION_ENTITY.LOTTERY_TICKETS_NULLABLE)
	private Integer lotteryTickets;

	/**
	 * Constructs {@link BCcLotterySaleEvaluationEO}
	 */
	public BCcLotterySaleEvaluationEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getLotterySaleEvaluationId();
	}

	/**
	 * @return the trophySaleEvaluationId
	 */
	public BCcDataId getLotterySaleEvaluationId() {
		return lotterySaleEvaluationId;
	}

	/**
	 * @return the trophySaleEvaluationGroup
	 */
	public BCcLotterySaleEvaluationGroupEO getLotterySaleEvaluationGroup() {
		return lotterySaleEvaluationGroup;
	}

	/**
	 * @param aLotterySaleEvaluationGroup the trophySaleEvaluationGroup to set
	 */
	public void setLotterySaleEvaluationGroup(BCcLotterySaleEvaluationGroupEO aLotterySaleEvaluationGroup) {
		lotterySaleEvaluationGroup = aLotterySaleEvaluationGroup;
	}

	/**
	 * @return the trophySaleEvaluationGroupId
	 */
	public BCcDataId getLotterySaleEvaluationGroupId() {
		if (lotterySaleEvaluationGroup == null) {
			return null;
		}
		else {
			return lotterySaleEvaluationGroup.getLotterySaleEvaluationGroupId();
		}
	}

	/**
	 * @return the saleEvaluation
	 */
	public BCcSaleEvaluationEO getSaleEvaluation() {
		return saleEvaluation;
	}

	/**
	 * @param aSaleEvaluation the saleEvaluation to set
	 */
	public void setSaleEvaluation(BCcSaleEvaluationEO aSaleEvaluation) {
		saleEvaluation = aSaleEvaluation;
	}

	/**
	 * @return the saleEvaluationId
	 */
	public BCcDataId getSaleEvaluationId() {
		if (saleEvaluation == null) {
			return null;
		}
		else {
			return saleEvaluation.getSaleEvaluationId();
		}
	}

	/**
	 * @return the coins
	 */
	public Integer getCoins() {
		return coins;
	}

	/**
	 * @param aCoins the coins to set
	 */
	public void setCoins(Integer aCoins) {
		coins = aCoins;
	}

	/**
	 * @return the lotteryTickets
	 */
	public Integer getLotteryTickets() {
		return lotteryTickets;
	}

	/**
	 * @param aLotteryTickets the lotteryTickets to set
	 */
	public void setLotteryTickets(Integer aLotteryTickets) {
		lotteryTickets = aLotteryTickets;
	}

}
