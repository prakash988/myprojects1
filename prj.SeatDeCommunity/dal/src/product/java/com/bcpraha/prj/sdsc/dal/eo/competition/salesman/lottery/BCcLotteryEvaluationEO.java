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
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLotteryEvaluationEO}
 * </p>
 * <p>
 * Description: Lottery evaluation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 25.1.2011 23:02:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryEvaluationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.LOTTERY_EVALUATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.LOTTERY_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.LOTTERY_EVALUATION_ID_NULLABLE, unique = true)
	private BCcDataId lotteryEvaluationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.LOTTERY_SE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.LOTTERY_SE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.LOTTERY_SE_GROUP_ID_NULLABLE)
	private BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroup;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Column(name = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.COINS_NULLABLE)
	private Integer coins;

	@Column(name = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.EXTRA_COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.EXTRA_COINS_NULLABLE)
	private Integer extraCoins;

	@Column(name = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.LOTTERY_TICKETS_NULLABLE)
	private Integer lotteryTickets;

	@Column(name = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.EXTRA_LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_EVALUATION_ENTITY.EXTRA_LOTTERY_TICKETS_NULLABLE)
	private Integer extraLotteryTickets;

	/**
	 * Constructs {@link BCcLotteryEvaluationEO}
	 */
	public BCcLotteryEvaluationEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getLotteryEvaluationId();
	}

	/**
	 * @return the trophyEvaluationId
	 */
	public BCcDataId getLotteryEvaluationId() {
		return lotteryEvaluationId;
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
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman to set
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}

	/**
	 * @return the salesmanId
	 */
	public BCcDataId getSalesmanId() {
		if (salesman == null) {
			return null;
		}
		else {
			return salesman.getSalesmanId();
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
	 * @return the extraCoins
	 */
	public Integer getExtraCoins() {
		return extraCoins;
	}

	/**
	 * @param aExtraCoins the extraCoins to set
	 */
	public void setExtraCoins(Integer aExtraCoins) {
		extraCoins = aExtraCoins;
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

	/**
	 * @return the extraLotteryTickets
	 */
	public Integer getExtraLotteryTickets() {
		return extraLotteryTickets;
	}

	/**
	 * @param aExtraLotteryTickets the extraLotteryTickets to set
	 */
	public void setExtraLotteryTickets(Integer aExtraLotteryTickets) {
		extraLotteryTickets = aExtraLotteryTickets;
	}

}
