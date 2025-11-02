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
 * <p>Title: {@link BCcLotteryDrawStrategyEO}</p>
 * <p>Description: Lottery draw strategy EO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2358 $
 * @date 26.5.2014 10:02:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryDrawStrategyEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.LOTTERY_DRAW_STRATEGY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.LOTTERY_DRAW_STRATEGY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.LOTTERY_DRAW_STRATEGY_ID_NULLABLE, unique = true)
	private BCcDataId lotteryDrawStrategyId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.LOTTERY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.LOTTERY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.LOTTERY_ID_NULLABLE)
	private BCcLotteryEO lottery;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.LOTTERY_DRAW_STRATEGY_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.LOTTERY_DRAW_STRATEGY_CODE_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_DRAW_STRATEGY_ENTITY.LOTTERY_DRAW_STRATEGY_CODE_LENGTH)
	private String lotteryDrawStrategyCode;

	/**
	 * Constructs {@link BCcLotteryDrawStrategyEO}
	 */
	public BCcLotteryDrawStrategyEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getLotteryDrawStrategyId();
	}

	/**
	 * @return the lotteryDrawStrategyId
	 */
	public BCcDataId getLotteryDrawStrategyId() {
		return lotteryDrawStrategyId;
	}

	/**
	 * @return the lottery
	 */
	public BCcLotteryEO getLottery() {
		return lottery;
	}

	/**
	 * @param aLottery the lottery to set
	 */
	public void setLottery(BCcLotteryEO aLottery) {
		lottery = aLottery;
	}

	/**
	 * @return identifier of the lottery
	 */
	public BCcDataId getLotteryId() {
		if (lottery == null) {
			return null;
		}
		else {
			return lottery.getLotteryId();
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
	 * @return identifier of the salesman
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
	 * @return the lottery draw strategy code
	 */
	public String getLotteryDrawStrategyCode() {
		return lotteryDrawStrategyCode;
	}

	/**
	 * @param aLotteryDrawStrategyCode the lotteryDrawStrategyCode to set
	 */
	public void setLotteryDrawStrategyCode(String aLotteryDrawStrategyCode) {
		lotteryDrawStrategyCode = aLotteryDrawStrategyCode;
	}

}
