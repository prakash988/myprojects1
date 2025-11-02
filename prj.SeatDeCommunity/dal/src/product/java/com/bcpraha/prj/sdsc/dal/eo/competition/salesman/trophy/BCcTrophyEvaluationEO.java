package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import java.math.BigDecimal;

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
 * Title: {@link BCcTrophyEvaluationEO}
 * </p>
 * <p>
 * Description: Trophy evaluation EO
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
@Table(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.SEQUENCE_NAME)
})
public class BCcTrophyEvaluationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.TROPHY_EVALUATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.TROPHY_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.TROPHY_EVALUATION_ID_NULLABLE, unique = true)
	private BCcDataId trophyEvaluationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.TROPHY_SE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.TROPHY_SE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.TROPHY_SE_GROUP_ID_NULLABLE)
	private BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroup;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.TROPHY_STEP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.TROPHY_STEP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.TROPHY_STEP_ID_NULLABLE)
	private BCcTrophyStepEO trophyStep;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Column(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.POINTS_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.POINTS_NULLABLE)
	private Integer points;

	@Column(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.COINS_NULLABLE)
	private Integer coins;

	@Column(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.BONUS_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.BONUS_NULLABLE)
	private BigDecimal bonus;

	@Column(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.PRESENT_AWARDED_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.PRESENT_AWARDED_NULLABLE)
	private Boolean presentAwarded;

	@Column(name = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_EVALUATION_ENTITY.LOTTERY_TICKETS_NULLABLE)
	private Integer lotteryTickets;

	/**
	 * Constructs {@link BCcTrophyEvaluationEO}
	 */
	public BCcTrophyEvaluationEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getTrophyEvaluationId();
	}

	/**
	 * @return the trophyEvaluationId
	 */
	public BCcDataId getTrophyEvaluationId() {
		return trophyEvaluationId;
	}

	/**
	 * @return the trophySaleEvaluationGroup
	 */
	public BCcTrophySaleEvaluationGroupEO getTrophySaleEvaluationGroup() {
		return trophySaleEvaluationGroup;
	}

	/**
	 * @param aTrophySaleEvaluationGroup the trophySaleEvaluationGroup to set
	 */
	public void setTrophySaleEvaluationGroup(BCcTrophySaleEvaluationGroupEO aTrophySaleEvaluationGroup) {
		trophySaleEvaluationGroup = aTrophySaleEvaluationGroup;
	}

	/**
	 * @return the trophySaleEvaluationGroupId
	 */
	public BCcDataId getTrophySaleEvaluationGroupId() {
		if (trophySaleEvaluationGroup == null) {
			return null;
		}
		else {
			return trophySaleEvaluationGroup.getTrophySaleEvaluationGroupId();
		}
	}

	/**
	 * @return the trophyStep
	 */
	public BCcTrophyStepEO getTrophyStep() {
		return trophyStep;
	}

	/**
	 * @param aTrophyStep the trophyStep to set
	 */
	public void setTrophyStep(BCcTrophyStepEO aTrophyStep) {
		trophyStep = aTrophyStep;
	}

	/**
	 * @return the trophyStepId
	 */
	public BCcDataId getTrophyStepId() {
		if (trophyStep == null) {
			return null;
		}
		else {
			return trophyStep.getTrophyStepId();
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
	 * @return the points
	 */
	public Integer getPoints() {
		return points;
	}

	/**
	 * @param aPoints the points to set
	 */
	public void setPoints(Integer aPoints) {
		points = aPoints;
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
	 * @return the bonus
	 */
	public BigDecimal getBonus() {
		return bonus;
	}

	/**
	 * @param aBonus the bonus to set
	 */
	public void setBonus(BigDecimal aBonus) {
		bonus = aBonus;
	}

	/**
	 * @return the presentAwarded
	 */
	public Boolean getPresentAwarded() {
		return presentAwarded;
	}

	/**
	 * @param aPresentAwarded the presentAwarded to set
	 */
	public void setPresentAwarded(Boolean aPresentAwarded) {
		presentAwarded = aPresentAwarded;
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
