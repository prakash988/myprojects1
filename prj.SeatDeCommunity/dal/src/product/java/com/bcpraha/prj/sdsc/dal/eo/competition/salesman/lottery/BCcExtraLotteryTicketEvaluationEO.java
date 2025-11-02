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
 * Title: {@link BCcExtraLotteryTicketEvaluationEO}
 * </p>
 * <p>
 * Description: Extra lottery ticket evaluation EO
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
 * @date 13.9.2012 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.SEQUENCE_NAME)
})
public class BCcExtraLotteryTicketEvaluationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.EXTRA_LT_EVALUATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.EXTRA_LT_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.EXTRA_LT_EVALUATION_ID_NULLABLE, unique = true)
	private BCcDataId extraLotteryTicketEvaluationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.EXTRA_LT_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.EXTRA_LT_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.EXTRA_LT_DEF_ID_NULLABLE)
	private BCcExtraLotteryTicketDefinitionEO extraLotteryTicketDefinition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Column(name = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.COINS_NULLABLE)
	private Integer coins;

	@Column(name = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.LOTTERY_TICKETS_NULLABLE)
	private Integer lotteryTickets;

	@Column(name = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.EVALUATION_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_EVALUATION_ENTITY.EVALUATION_COMMENT_NULLABLE)
	private String evaluationComment;

	/**
	 * Constructs {@link BCcExtraLotteryTicketEvaluationEO}
	 */
	public BCcExtraLotteryTicketEvaluationEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getExtraLotteryTicketEvaluationId();
	}

	/**
	 * @return the extraLotteryTicketEvaluationId
	 */
	public BCcDataId getExtraLotteryTicketEvaluationId() {
		return extraLotteryTicketEvaluationId;
	}

	/**
	 * @return the extraLotteryTicketDefinition
	 */
	public BCcExtraLotteryTicketDefinitionEO getExtraLotteryTicketDefinition() {
		return extraLotteryTicketDefinition;
	}

	/**
	 * @param aExtraLotteryTicketDefinition the extraLotteryTicketDefinition to set
	 */
	public void setExtraLotteryTicketDefinition(BCcExtraLotteryTicketDefinitionEO aExtraLotteryTicketDefinition) {
		extraLotteryTicketDefinition = aExtraLotteryTicketDefinition;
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

	/**
	 * @return the evaluationComment
	 */
	public String getEvaluationComment() {
		return evaluationComment;
	}

	/**
	 * @param aEvaluationComment the evaluationComment to set
	 */
	public void setEvaluationComment(String aEvaluationComment) {
		evaluationComment = aEvaluationComment;
	}

}
