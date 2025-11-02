package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcLotteryDrawStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLotteryDrawEO}
 * </p>
 * <p>
 * Description: Lottery draw EO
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
 * @date 11.9.2012 10:02:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryDrawEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_DRAW_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_DRAW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_DRAW_ID_NULLABLE, unique = true)
	private BCcDataId lotteryDrawId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	private BCcLotteryPeriodEO lotteryPeriod;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	private BCcLotteryPrizeCategoryEO lotteryPrizeCategory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PRIZE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PRIZE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PRIZE_ID_NULLABLE)
	private BCcLotteryPrizeEO lotteryPrize;

	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PRIZE_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PRIZE_COMMENT_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.LOTTERY_PRIZE_COMMENT_LENGTH)
	private String lotteryPrizeComment;

	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.NO_PRIZE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.NO_PRIZE_NULLABLE)
	private boolean noPrize;

	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.DRAW_STATE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.DRAW_STATE_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.DRAW_STATE_LENGTH)
	@Type(type = BCcLotteryDrawStateEnumUserType.PATH)
	private BCnLotteryDrawState drawState;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.DRAW_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.DRAW_DATE_NULLABLE)
	private Date drawDate;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.USED_COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.USED_COINS_NULLABLE)
	private Integer usedCoins;

	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.EXTRA_COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.EXTRA_COINS_NULLABLE)
	private Integer usedExtraCoins;

	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.USED_LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.USED_LOTTERY_TICKETS_NULLABLE)
	private Integer usedLotteryTickets;

	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.EXTRA_LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.EXTRA_LOTTERY_TICKETS_NULLABLE)
	private Integer usedExtraLotteryTickets;

	@Column(name = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_DRAW_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.LOTTERY_PRIZE_PARAMETER_VALUE_EO.LOTTERY_DRAW, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcLotteryPrizeParameterValueEO> lotteryPrizeParameterValueCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcLotteryDrawEO}
	 */
	public BCcLotteryDrawEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getLotteryDrawId();
	}

	/**
	 * @return the trophyDrawId
	 */
	public BCcDataId getLotteryDrawId() {
		return lotteryDrawId;
	}

	/**
	 * @return the lotteryPeriod
	 */
	public BCcLotteryPeriodEO getLotteryPeriod() {
		return lotteryPeriod;
	}

	/**
	 * @param aLotteryPeriod the lotteryPeriod to set
	 */
	public void setLotteryPeriod(BCcLotteryPeriodEO aLotteryPeriod) {
		lotteryPeriod = aLotteryPeriod;
	}

	/**
	 * @return identifier of the lottery period
	 */
	public BCcDataId getLotteryPeriodId() {
		if (lotteryPeriod == null) {
			return null;
		}
		else {
			return lotteryPeriod.getLotteryPeriodId();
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
	 * @return the lotteryPrizeComment
	 */
	public String getLotteryPrizeComment() {
		return lotteryPrizeComment;
	}

	/**
	 * @param aLotteryPrizeComment the lotteryPrizeComment to set
	 */
	public void setLotteryPrizeComment(String aLotteryPrizeComment) {
		lotteryPrizeComment = aLotteryPrizeComment;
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

	/**
	 * @return the drawState
	 */
	public BCnLotteryDrawState getDrawState() {
		return drawState;
	}

	/**
	 * @param aDrawState the drawState to set
	 */
	public void setDrawState(BCnLotteryDrawState aDrawState) {
		drawState = aDrawState;
	}

	/**
	 * @return the drawDate
	 */
	public Date getDrawDate() {
		return drawDate;
	}

	/**
	 * @param aDrawDate the drawDate to set
	 */
	public void setDrawDate(Date aDrawDate) {
		drawDate = aDrawDate;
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
	 * @return the usedCoins
	 */
	public Integer getUsedCoins() {
		return usedCoins;
	}

	/**
	 * @param aUsedCoins the usedCoins to set
	 */
	public void setUsedCoins(Integer aUsedCoins) {
		usedCoins = aUsedCoins;
	}

	/**
	 * @return the usedExtraCoins
	 */
	public Integer getUsedExtraCoins() {
		return usedExtraCoins;
	}

	/**
	 * @param aUsedExtraCoins the usedExtraCoins to set
	 */
	public void setUsedExtraCoins(Integer aUsedExtraCoins) {
		usedExtraCoins = aUsedExtraCoins;
	}

	/**
	 * @return the usedLotteryTickets
	 */
	public Integer getUsedLotteryTickets() {
		return usedLotteryTickets;
	}

	/**
	 * @param aUsedLotteryTickets the usedLotteryTickets to set
	 */
	public void setUsedLotteryTickets(Integer aUsedLotteryTickets) {
		usedLotteryTickets = aUsedLotteryTickets;
	}

	/**
	 * @return the usedExtraLotteryTickets
	 */
	public Integer getUsedExtraLotteryTickets() {
		return usedExtraLotteryTickets;
	}

	/**
	 * @param aUsedExtraLotteryTickets the usedExtraLotteryTickets to set
	 */
	public void setUsedExtraLotteryTickets(Integer aUsedExtraLotteryTickets) {
		usedExtraLotteryTickets = aUsedExtraLotteryTickets;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the lottery prize parameter value collection
	 */
	public Collection<BCcLotteryPrizeParameterValueEO> getLotteryPrizeParameterValueCollection() {
		return lotteryPrizeParameterValueCollection;
	}
}
